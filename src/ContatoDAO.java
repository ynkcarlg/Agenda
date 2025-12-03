import java.io.*;
import java.nio.file.*;
import java.util.*;

public class ContatoDAO {

    private static final String ARQUIVO = "contatos.csv";

    // Retorna lista completa

    public List<Contato> listarContatos() {
        List<Contato> lista = new ArrayList<>();

        try {
            if (!Files.exists(Paths.get(ARQUIVO))) {
                return lista;
            }

            BufferedReader br = new BufferedReader(new FileReader(ARQUIVO));
            String linha;

            while ((linha = br.readLine()) != null) {
                String[] dados = linha.split(",");
                int id = Integer.parseInt(dados[0]);
                String nome = dados[1];
                String telefone = dados[2];
                String email = dados[3];

                lista.add(new Contato(id, nome, telefone, email));
            }

            br.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }

    // Gera próximo ID automaticamente

    private int gerarProximoId() {
        List<Contato> contatos = listarContatos();
        if (contatos.isEmpty()) return 1;

        return contatos.get(contatos.size() - 1).getId() + 1;
    }

    // Salvar contato

    public void salvarContato(Contato contato) {
        try {
            contato.setId(gerarProximoId());

            BufferedWriter bw = new BufferedWriter(new FileWriter(ARQUIVO, true));
            bw.write(contato.getId() + "," + contato.getNome() + "," +
                    contato.getTelefone() + "," + contato.getEmail());
            bw.newLine();
            bw.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Atualizar contato

    public void atualizarContato(Contato contatoAtualizado) {
        List<Contato> contatos = listarContatos();

        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(ARQUIVO));

            for (Contato c : contatos) {
                if (c.getId() == contatoAtualizado.getId()) {
                    c = contatoAtualizado;
                }

                bw.write(c.getId() + "," + c.getNome() + "," +
                        c.getTelefone() + "," + c.getEmail());
                bw.newLine();
            }

            bw.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Excluir contato por ID
    public void excluirContato(int id) {
        List<Contato> contatos = listarContatos();

        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(ARQUIVO));

            for (Contato c : contatos) {
                if (c.getId() != id) {
                    bw.write(c.getId() + "," + c.getNome() + "," +
                            c.getTelefone() + "," + c.getEmail());
                    bw.newLine();
                }
            }

            bw.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
