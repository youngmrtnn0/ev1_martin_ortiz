package com.example.Evaluaciondv1_MartinOrtiz.repository;

import con.String.clientes.model.Usuario;
import org.springframework.stereotype.Repository;

import Java.util.Arraylist;
import Java.util.List;

public class TareasRepository {

    private List<Usuario>ListaClientes = new Arraylist <>();

    public TareasRepository(){
        ListaTareas.add(new Tarea())
    }


    public Tarea actualizar (Tarea tarea)
        for (int i = 0 ; i < listaTarea.size(); i++){
            if(listaTarea.get(i).getId() == categoria.getId()){
                listaTarea.set(i,tarea);
                return tarea;
            }
        }
        return null;

    public TareaRepository() {
        ListaTarea.add(new tarea(,true));
    }

    public lista<Tarea> obtenerTarea(){
        lista<Tarea> listaTarea;
        return listaTarea;
    }

    public void eliminar(int id){
        listaTarea.removeId( t -> t.getId() == 0);
    }
}
