package es.etg.psp.dam;

public class Exposicion {
    private static final String ALFARERO_EXPONE = "Alfarero expone su obra número: ";
    private static final String VENDEDOR_VENDE = "Vendedor vende la obra número: ";
    private String obra = null;

    public synchronized void exponer(String nuevaObra) {
        while (obra != null) {
            try {
                wait();
            } catch (InterruptedException e) {
            }
        }

        obra = nuevaObra;
        System.out.println(ALFARERO_EXPONE + obra);

        notify();
    }

    public synchronized String vender(String nuevaObra) {
        while (obra == null) {
            try {
                wait();
            } catch (InterruptedException e) {
            }
        }

        String vendida = nuevaObra;
        obra = null;

        System.out.println(VENDEDOR_VENDE + vendida);

        notify();

        return vendida;
    }
}
