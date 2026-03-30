document.addEventListener("DOMContentLoaded", () => {
	const cadastroForm = document.getElementById("cadastroForm");

	const pesquisaForm = document.getElementById("pesquisaForm");

	cadastroForm.addEventListener("submit", cadastrarProdutos);

	pesquisaForm.addEventListener("submit", function(e) {
		e.preventDefault();
		pesquisarProdutos();
	});
});


function cadastrarProdutos(event) {
	event.preventDefault();

	const name = document.getElementById("name").value;
	const description = document.getElementById("description").value;
	const brand = document.getElementById("brand").value;
	const price = document.getElementById("price").value;
	const category = document.getElementById("category").value;
	const stock = document.getElementById("stock").value;
	const thumbnail = document.getElementById("thumbnail").files[0];

	const produtos = {
		name: name,
		description: description,
		brand: brand,
		price: price,
		category: category,
		stock: stock
	}

	const formData = new FormData();

	formData.append(
		"produtos",
		new Blob([JSON.stringify(produtos)], { type: "application/json" })
	);

	formData.append("thumbnail", thumbnail)

	fetch("http://localhost:8080/produtos", {
		method: "POST",
		body: formData
	})
		.then(data => {
			alert("Produto Cadastrado com Sucesso");
		})
		.catch(error => console.error(error))


}

function pesquisarProdutos() {

	const searchId = document.getElementById("searchId").value;

	if (searchId === "") {
		alert("Digite um ID");
		return;
	}

	fetch(`http://localhost:8080/produtos/${searchId}`)
		.then(response => {

			if (response.status === 404) {
				throw new Error("Produto não encontrado");
			}

			return response.json();

		})
		.then(data => {

			document.getElementById("name").value = data.name;
			document.getElementById("description").value = data.description;
			document.getElementById("brand").value = data.brand;
			document.getElementById("price").value = data.price;
			document.getElementById("category").value = data.category;
			document.getElementById("stock").value = data.stock;


			const resultadoPesquisa = document.getElementById("resultadoPesquisa");

			resultadoPesquisa.innerHTML = `
<h3>ID: ${data.id}</h3>
<img style="max-width:200px" src="data:image/jpeg;base64,${data.thumbnail}" alt="thumbnail do jogo">
`;

		})
		.catch(error => {

			console.error(error);

			const resultadoPesquisa = document.getElementById("resultadoPesquisa");

			resultadoPesquisa.innerHTML = "Produto não encontrado. Inserir ID válido";

		});

}

function excluirProdutos() {
	const searchId = document.getElementById("searchId").value;
	if (searchId === "") {
		alert("Digite um ID para exluir");
		return;
	}
	fetch(`http://localhost:8080/produtos/${searchId}`, {
		method: "DELETE"
	})
		.then(response => {
			if (!response.ok) {
				throw new Error("Erro ao exluir");
			}
			alert("Produto Excluido com sucesso");
			document.getElementById("pesquisaForm").reset();
			document.getElementById("resultadoPesquisa").innerHTML = "";
		}).catch(error => {
			console.error(error);
			alert("Erro ao excluir o Produto");
		});
}




