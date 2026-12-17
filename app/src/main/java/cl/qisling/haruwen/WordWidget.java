package cl.qisling.haruwen;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.widget.RemoteViews;
import java.util.TimeZone;

public class WordWidget extends AppWidgetProvider {

    static final String[][] WORDS = {
        {"Yowen", "Guanaco", "animales", "Beauvoir 1915, p. 145"},
        {"Kren", "Sol", "naturaleza", "Beauvoir 1915, p. 167"},
        {"haruwen", "Territorio", "territorio", "Memoria Chilena"},
        {"Mam", "Madre", "familia", "Beauvoir 1915, p. 152"},
        {"Chalp", "Arco iris", "naturaleza", "Beauvoir 1915, p. 124"},
        {"Uuash", "Zorro", "animales", "Beauvoir 1915, p. 173"},
        {"Kau", "Casa", "vida", "Beauvoir 1915, p. 130"},
        {"Holpen", "Verano", "tiempo", "Beauvoir 1915, p. 172"},
        {"xo'on", "Chamán", "personas", "Wikipedia"},
        {"Tel", "Estrella", "naturaleza", "Beauvoir 1915, p. 141"},
        {"Hochin", "Ballena", "animales", "Beauvoir 1915, p. 126"},
        {"Karten", "Comer", "acciones", "Beauvoir 1915, p. 132"},
        {"Chon", "Hombre", "personas", "Beauvoir 1915, p. 147"},
        {"Krencheyaik", "Invierno", "tiempo", "Beauvoir 1915, p. 149"},
        {"Chown", "Agua", "naturaleza", "Beauvoir 1915, p. 121"},
        {"Tol", "Corazón", "cuerpo", "Beauvoir 1915, p. 134"},
        {"Wuisn", "Perro", "animales", "Beauvoir 1915, p. 160"},
        {"sho'on", "Cielo", "cosmos", "Memoria Chilena"},
        {"Shenrr", "Viento", "naturaleza", "Beauvoir 1915, p. 172"},
        {"Mysten", "Dormir", "acciones", "Beauvoir 1915, p. 137"},
        {"Kain", "Padre", "familia", "Beauvoir 1915, p. 159"},
        {"Josh", "Nieve", "naturaleza", "Beauvoir 1915, p. 155"},
        {"Okrichen", "Lechuza", "animales", "Beauvoir 1915, p. 150"},
        {"Hothl", "Cuero", "vida", "Beauvoir 1915, p. 135"},
        {"kloketen", "Joven iniciado", "ceremonia", "Memoria Chilena"},
        {"Yar", "Piedra", "naturaleza", "Beauvoir 1915, p. 161"},
        {"Chen", "Mano", "cuerpo", "Beauvoir 1915, p. 152"},
        {"Yewrr", "Cantar", "acciones", "Beauvoir 1915, p. 130"},
        {"Telk'n", "Niño", "familia", "Beauvoir 1915, p. 155"},
        {"Shikén", "Río", "naturaleza", "Beauvoir 1915, p. 165"},
        {"Apén", "Cururo", "animales", "Beauvoir 1915, p. 135"},
        {"Jauje", "Fuego, leña", "vida", "Beauvoir 1915, p. 143"},
        {"Xol", "Blanco", "colores", "Beauvoir 1915, p. 127"},
        {"k'meyu", "Canto propio", "ceremonia", "Memoria Chilena"},
        {"Hourr", "Lluvia", "naturaleza", "Beauvoir 1915, p. 151"},
        {"Otrr", "Ojo", "cuerpo", "Beauvoir 1915, p. 157"},
        {"Hoohi", "Abuelo", "familia", "Beauvoir 1915, p. 120"},
        {"Vuatente", "Pintar", "acciones", "Beauvoir 1915, p. 161"},
        {"Wansh", "Bosque", "naturaleza", "Beauvoir 1915, p. 127"},
        {"Yotkenkash", "Lobo marino", "animales", "Beauvoir 1915, p. 150"},
        {"Oont", "Rojo", "colores", "Beauvoir 1915, p. 165"},
        {"Vahj", "Camino", "vida", "Beauvoir 1915, p. 129"},
        {"howenh", "Antepasados", "cosmos", "Wikipedia"},
        {"Harnechon", "Árbol", "naturaleza", "Beauvoir 1915, p. 124"},
        {"Keshé", "Bueno", "palabras", "Beauvoir 1915, p. 128"},
        {"Chachen", "Pájaro", "animales", "Beauvoir 1915, p. 159"},
        {"Ahál", "Cabello", "cuerpo", "Beauvoir 1915, p. 160"},
        {"Párn", "Negro", "colores", "Beauvoir 1915, p. 155"},
        {"Tel-hüm", "Estrella polar", "naturaleza", "Beauvoir 1915, p. 141"},
        {"Warren", "Correr", "acciones", "Beauvoir 1915, p. 134"},
        {"Kashken", "Boca", "cuerpo", "Beauvoir 1915, p. 127"},
        {"Keysh", "Marido", "familia", "Beauvoir 1915, p. 153"},
        {"Thol", "Arena", "naturaleza", "Beauvoir 1915, p. 124"},
        {"Karray", "Hambre", "palabras", "Beauvoir 1915, p. 146"},
        {"Kárwkènká", "Isla Grande", "territorio", "Wikipedia"}
    };

    static String[] today() {
        long now = System.currentTimeMillis();
        long day = Math.floorDiv(now + TimeZone.getDefault().getOffset(now), 86400000L);
        int i = (int) Math.floorMod(day, (long) WORDS.length);
        return WORDS[i];
    }

    @Override
    public void onUpdate(Context ctx, AppWidgetManager mgr, int[] ids) {
        String[] w = today();
        Intent open = new Intent(ctx, MainActivity.class);
        open.putExtra("hash", "palabras");
        PendingIntent pi = PendingIntent.getActivity(ctx, 0, open, PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
        for (int id : ids) {
            RemoteViews v = new RemoteViews(ctx.getPackageName(), R.layout.widget_word);
            v.setTextViewText(R.id.w_label, "Selk'nam · " + w[2]);
            v.setTextViewText(R.id.w_word, w[0]);
            v.setTextViewText(R.id.w_meaning, w[1]);
            v.setTextViewText(R.id.w_source, "Fuente: " + w[3]);
            v.setOnClickPendingIntent(R.id.w_root, pi);
            mgr.updateAppWidget(id, v);
        }
    }

    @Override
    public void onReceive(Context ctx, Intent intent) {
        super.onReceive(ctx, intent);
        String a = intent.getAction();
        if (Intent.ACTION_DATE_CHANGED.equals(a) || Intent.ACTION_TIME_CHANGED.equals(a) || Intent.ACTION_TIMEZONE_CHANGED.equals(a)) {
            AppWidgetManager mgr = AppWidgetManager.getInstance(ctx);
            onUpdate(ctx, mgr, mgr.getAppWidgetIds(new ComponentName(ctx, WordWidget.class)));
        }
    }
}
