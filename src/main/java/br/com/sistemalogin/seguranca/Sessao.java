package br.com.sistemalogin.seguranca;

import br.com.sistemalogin.modelo.Usuario;
 
public final class Sessao { 
 
    private static Usuario usuarioLogado; 
 
    private Sessao() { 
    } 
 
    public static void iniciar(Usuario usuario) { 
        usuarioLogado = usuario; 
    } 
 
    public static void encerrar() { 
        usuarioLogado = null; 
    } 
 
    public static Usuario getUsuarioLogado() { 
        return usuarioLogado; 
    } 
 
    public static boolean estaLogado() { 
        return usuarioLogado != null; 
    } 
}