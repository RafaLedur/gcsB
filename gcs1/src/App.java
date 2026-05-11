import java.util.Scanner;
import java.util.ArrayList;

public class App {

    public void executar() {

        int opcao;
        ArrayList<Usuario> usuarios = new ArrayList<Usuario>();
        CatalogoAutorizacoes catalogo = new CatalogoAutorizacoes();
        Scanner in = new Scanner(System.in);

        do {
            System.out.println("[0] Sair");
            System.out.println("[1] Cadastrar usuario");
            System.out.println("[2] Listar usuarios");
            System.out.println("[3] Criar Autorização (Médico)");
            System.out.println("[4] Validar/Realizar Exame");

            opcao = in.nextInt();
            switch (opcao) {
                case 0:
                    break;
                case 1:
                    cadastraUsuario(usuarios);
                    break;
                case 2:
                    listarUsuarios(usuarios);
                    break;
                case 3:
                    criarAutorizacao();
                    break;
                case 4:
                    validarAutorizacao();
                    break;
                default:
                    System.out.println("opcao invalida");
                    break;
            }
        } while (opcao != 0);

    }

    public void cadastraUsuario(ArrayList<Usuario> usuarios) {
        Scanner in = new Scanner(System.in);

        System.out.println("Digite o id do usuario");
        int id = in.nextInt();
        in.nextLine();
        System.out.println("Digite o nome do usuario");
        String nome = in.nextLine();
        System.out.println("Selecione o tipo de usuario a ser adicionado:");
        System.out.println("[0] Sair");
        System.out.println("[1] Paciente");
        System.out.println("[2] Medico");
        System.out.println("[3] Administrador");
        int opcao = in.nextInt();
        in.nextLine();

        switch (opcao) {
            case 0:
                break;
            case 1:
                System.out.println("Digite o cpf do paciente:");
                String cpf = in.nextLine();
                Usuario p = new Paciente(tipoUsuario.PACIENTE, id, nome, cpf);
                usuarios.add(p);
                break;
            case 2:
                System.out.println("Digite o crm do medico:");
                String crm = in.nextLine();
                Usuario m = new Medico(tipoUsuario.MEDICO, id, nome, crm);
                usuarios.add(m);
                break;
            case 3:
                System.out.println("Digite o cracha do administrador:");
                String cracha = in.nextLine();
                Usuario a = new Administrador(tipoUsuario.ADMINISTRADOR, id, nome, cracha);
                usuarios.add(a);
                break;
            default:
                System.out.println("tipo inexistente");
                break;
        }
    }

    public void listarUsuarios(ArrayList<Usuario> usuarios) {
        for (Usuario u : usuarios) {
            if (u.getTipo() == tipoUsuario.PACIENTE) {
                System.out.println("Tipo: " + u.getTipo());
                System.out.println("Nome: " + u.getNome());
                System.out.println("id: " + u.getId());
                Paciente p = (Paciente) u;
                System.out.println("CPF: " + p.getCpf());
            } else if (u.getTipo() == tipoUsuario.MEDICO) {
                System.out.println("Tipo: " + u.getTipo());
                System.out.println("Nome: " + u.getNome());
                System.out.println("id: " + u.getId());
                Medico m = (Medico) u;
                System.out.println("crm: " + m.getCrm());
            } else if (u.getTipo() == tipoUsuario.ADMINISTRADOR) {
                System.out.println("Tipo: " + u.getTipo());
                System.out.println("Nome: " + u.getNome());
                System.out.println("id: " + u.getId());
                Administrador a = (Administrador) u;
                System.out.println("Cracha: " + a.getCracha());
            }
        }
    }
    public void criarAutorizacao() {
        System.out.println("ID do Médico:");
        int idMed = in.nextInt();
        Medico medico = (Medico) buscarUsuarioPorId(idMed, tipoUsuario.MEDICO);

        System.out.println("ID do Paciente:");
        int idPac = in.nextInt();
        Paciente paciente = (Paciente) buscarUsuarioPorId(idPac, tipoUsuario.PACIENTE);

        if (medico == null || paciente == null) {
            System.out.println("Erro: Médico ou Paciente não encontrados.");
            return;
        }

        System.out.println("Escolha o Exame:");
        Exame[] examesDisponiveis = Exame.values();
        for (int i = 0; i < disponiveis.length; i++) {
            System.out.println("[" + i + "] " + disponiveis[i]);
        }
        int escolha = in.nextInt();
        Exame exameEscolhido = disponiveis[escolha];

        AutorizacaoExame nova = new AutorizacaoExame(medico, paciente, exameEscolhido);
        catalogo.adicionar(nova);
        System.out.println("Autorização gerada! Código: " + nova.getCodigo());
    }

    public void validarAutorizacao() {
        System.out.println("Digite o código da autorização:");
        int codigo = in.nextInt();
        in.nextLine();

        AutorizacaoExame aut = catalogo.buscarPorCodigo(codigo);
        if (aut == null) {
            System.out.println("Autorização inexistente.");
            return;
        }

        System.out.println("Digite a data do exame (dd/MM/yyyy):");
        String dataInput = in.nextLine();
        
        try {
            LocalDate dataRealizacao = LocalDate.parse(dataInput, DateTimeFormatter.ofPattern("dd/MM/yyyy"));
            aut.realizarExame(dataRealizacao);
            System.out.println("Exame validado e realizado com sucesso!");
        } catch (Exception e) {
            System.out.println("Erro na validação: " + e.getMessage());
        }
    }
    private Usuario buscarUsuarioPorId(int id, tipoUsuario tipo) {
        for (int i = 0; i < usuarios.size(); i++) {
            Usuario u = usuarios.get(i);
            if (u.getId() == id && u.getTipo() == tipo) {
                return u;
            }
        }
        return null;
    }
}
