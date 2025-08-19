package io.noties.markwon.syntax;

import X.C2377341Hv7;
import X.InterfaceC2377151Huo;
import X.InterfaceC2377191Hus;
import android.text.SpannableStringBuilder;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import java.util.HashMap;

/* loaded from: classes49.dex */
public abstract class Prism4jThemeBase implements InterfaceC2377191Hus {
    public final ColorHashMap LIZ;

    public abstract void LIZJ(String str, String str2, String str3, int i, SpannableStringBuilder spannableStringBuilder, int i2, int i3);

    public Prism4jThemeBase() {
        ColorHashMap colorHashMap = new ColorHashMap();
        colorHashMap.add(-9404272, UGCMonitor.EVENT_COMMENT, "prolog", "doctype", "cdata");
        colorHashMap.add(-6710887, "punctuation");
        colorHashMap.add(-6750123, "property", "tag", "boolean", "number", "constant", "symbol", "deleted");
        colorHashMap.add(-10053376, "selector", "attr-name", "string", "char", "builtin", "inserted");
        colorHashMap.add(-6656454, "operator", "entity", "url");
        colorHashMap.add(-16746582, "atrule", "attr-value", "keyword");
        colorHashMap.add(-2274712, "function", "class-name");
        colorHashMap.add(-1140480, "regex", "important", "variable");
        this.LIZ = colorHashMap;
    }

    public static class ColorHashMap extends HashMap<String, C2377341Hv7> {
        public ColorHashMap add(int i, String str) {
            put(str, new C2377341Hv7(i));
            return this;
        }

        public ColorHashMap add(int i, String... strArr) {
            C2377341Hv7 c2377341Hv7 = new C2377341Hv7(i);
            for (String str : strArr) {
                put(str, c2377341Hv7);
            }
            return this;
        }

        public ColorHashMap add(int i, String str, String str2) {
            C2377341Hv7 c2377341Hv7 = new C2377341Hv7(i);
            put(str, c2377341Hv7);
            put(str2, c2377341Hv7);
            return this;
        }

        public ColorHashMap add(int i, String str, String str2, String str3) {
            C2377341Hv7 c2377341Hv7 = new C2377341Hv7(i);
            put(str, c2377341Hv7);
            put(str2, c2377341Hv7);
            put(str3, c2377341Hv7);
            return this;
        }
    }

    public static boolean LIZLLL(String str, String str2, String str3) {
        if (!str.equals(str2) && !str.equals(str3)) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC2377191Hus
    public final void LIZIZ(String str, InterfaceC2377151Huo interfaceC2377151Huo, SpannableStringBuilder spannableStringBuilder, int i, int i2) {
        int i3;
        String strType = interfaceC2377151Huo.type();
        String strAlias = interfaceC2377151Huo.alias();
        C2377341Hv7 c2377341Hv7 = this.LIZ.get(strType);
        if ((c2377341Hv7 != null || (strAlias != null && (c2377341Hv7 = this.LIZ.get(strAlias)) != null)) && (i3 = c2377341Hv7.LIZ) != 0) {
            LIZJ(str, strType, strAlias, i3, spannableStringBuilder, i, i2);
        }
    }
}
