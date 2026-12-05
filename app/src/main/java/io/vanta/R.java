package io.vanta;

/**
 * Runtime stub matching the resource classes referenced by the prebuilt
 * VantaCore classes.jar. Real resource ids are resolved reflectively from
 * the module R class at class-load time.
 */
public final class R {

    private static int resolve(String cls, String field, int def) {
        try {
            Class<?> c = Class.forName(cls);
            return c.getField(field).getInt(null);
        } catch (Throwable t) {
            return def;
        }
    }

    public static final class string {
        public static int black_box_service_name = resolve(
                "top.niunaijun.blackbox.R$string", "black_box_service_name", android.R.string.ok);
    }

    public static final class layout {
        public static int activity_launcher = resolve(
                "top.niunaijun.blackbox.R$layout", "activity_launcher", 0);
    }

    public static final class id {
        public static int iv_icon = resolve(
                "top.niunaijun.blackbox.R$id", "iv_icon", 0);
        public static int tv_app_name = resolve(
                "top.niunaijun.blackbox.R$id", "tv_app_name", 0);
    }
}
