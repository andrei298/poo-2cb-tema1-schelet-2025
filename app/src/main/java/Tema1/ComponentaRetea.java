package Tema1;

abstract class ComponentaRetea {
    protected String id;
    protected boolean statusOperational;
    public ComponentaRetea (String id) {
        this.id = id;
        statusOperational = true;
    }
}
