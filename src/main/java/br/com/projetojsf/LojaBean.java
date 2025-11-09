package br.com.projetojsf;

import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import javax.faces.context.FacesContext;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@ManagedBean
@SessionScoped
public class LojaBean implements Serializable {

    private static final long serialVersionUID = 1L;

    // ---------------------------
    // Categorias da loja
    // ---------------------------
    private List<Categoria> categorias = Arrays.asList(
            new Categoria("Ação", "pi-bolt"),
            new Categoria("Romance", "pi-heart"),
            new Categoria("Comédia", "pi-face-smile"),
            new Categoria("Ciências", "pi-globe"),
            new Categoria("Jurídicos", "pi-balance-scale")
    );

    // ---------------------------
    // Lista de livros
    // ---------------------------
    private List<Livro> livros;

    // 🔹 Livro selecionado (para detalhes)
    private Livro livroSelecionado;

    // 🔹 Lista de livros no carrinho
    private List<Livro> carrinho = new ArrayList<>();

    // ---------------------------
    // Construtor
    // ---------------------------
    public LojaBean() {
        livros = new ArrayList<>();

        // Exemplos com imagem e autor
        livros.add(new Livro("1984", "George Orwell", 25.00, "resources/img/1984.jpg"));
        livros.add(new Livro("O Hobbit", "J.R.R. Tolkien", 29.90, "resources/img/hobbit.jpg"));
        livros.add(new Livro("O Pequeno Príncipe", "Antoine de Saint-Exupéry", 19.90, "resources/img/pequeno.jpg"));
        livros.add(new Livro("Dom Casmurro", "Machado de Assis", 22.50, "resources/img/domcasmurro.jpg"));
        livros.add(new Livro("A Revolução dos Bichos", "George Orwell", 27.50, "resources/img/revolucao.jpg"));
    }

    // ---------------------------
    // Métodos de ação
    // ---------------------------

    // Método original de compra (pode ser usado futuramente)
    public void comprar(Livro livro) {
        System.out.println("✅ Comprou: " + livro.getNome());
    }

    // 🔹 Adiciona livro ao carrinho
    public void adicionarAoCarrinho(Livro livro) {
        carrinho.add(livro);

        FacesContext.getCurrentInstance().addMessage(null,
            new FacesMessage(FacesMessage.SEVERITY_INFO,
                    "Adicionado ao carrinho!", livro.getNome()));
    }

    // 🔹 Remove livro do carrinho
    public void removerDoCarrinho(Livro livro) {
        carrinho.remove(livro);

        FacesContext.getCurrentInstance().addMessage(null,
            new FacesMessage(FacesMessage.SEVERITY_WARN,
                    "Removido do carrinho!", livro.getNome()));
    }

    // 🔹 Calcula total
    public double getTotalCarrinho() {
        return carrinho.stream().mapToDouble(Livro::getPreco).sum();
    }

    // 🔹 Navegar para a página de detalhes
    public String verDetalhes(Livro livro) {
        this.livroSelecionado = livro;
        return "livroDetalhe.xhtml?faces-redirect=true";
    }

    // 🔹 Navegar para o carrinho
    public String verCarrinho() {
        return "carrinho.xhtml?faces-redirect=true";
    }

    // ---------------------------
    // Getters e Setters
    // ---------------------------

    public List<Categoria> getCategorias() {
        return categorias;
    }

    public List<Livro> getLivros() {
        return livros;
    }

    public Livro getLivroSelecionado() {
        return livroSelecionado;
    }

    public void setLivroSelecionado(Livro livroSelecionado) {
        this.livroSelecionado = livroSelecionado;
    }

    public List<Livro> getCarrinho() {
        return carrinho;
    }

    public void setCarrinho(List<Livro> carrinho) {
        this.carrinho = carrinho;
    }

    // ---------------------------
    // Classes internas
    // ---------------------------
    public static class Categoria {
        private String nome;
        private String icone;

        public Categoria(String nome, String icone) {
            this.nome = nome;
            this.icone = icone;
        }

        public Categoria() {}

        public String getNome() {
            return nome;
        }

        public String getIcone() {
            return icone;
        }
    }

    public static class Livro {
        private String nome;
        private String autor;
        private double preco;
        private String imagem;

        public Livro(String nome, String autor, double preco, String imagem) {
            this.nome = nome;
            this.autor = autor;
            this.preco = preco;
            this.imagem = imagem;
        }

        public Livro() {}

        public String getNome() {
            return nome;
        }

        public String getAutor() {
            return autor;
        }

        public double getPreco() {
            return preco;
        }

        public String getImagem() {
            return imagem;
        }
    }
}



