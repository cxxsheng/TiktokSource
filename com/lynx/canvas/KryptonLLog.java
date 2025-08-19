package com.lynx.canvas;

import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.canvas.Krypton;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes30.dex */
public class KryptonLLog {
    public static void d(String str, String str2) {
        Iterator<Map.Entry<String, Krypton.IKryptonJavaLogger>> it = Krypton.inst().LIZLLL.entrySet().iterator();
        while (it.hasNext()) {
            Krypton.IKryptonJavaLogger value = it.next().getValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[Krypton]");
            sb.append(str);
            value.d(StringBuilderCache.release(sb), str2);
        }
    }

    public static void e(String str, String str2) {
        Iterator<Map.Entry<String, Krypton.IKryptonJavaLogger>> it = Krypton.inst().LIZLLL.entrySet().iterator();
        while (it.hasNext()) {
            Krypton.IKryptonJavaLogger value = it.next().getValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[Krypton]");
            sb.append(str);
            value.e(StringBuilderCache.release(sb), str2);
        }
    }

    public static void i(String str, String str2) {
        Iterator<Map.Entry<String, Krypton.IKryptonJavaLogger>> it = Krypton.inst().LIZLLL.entrySet().iterator();
        while (it.hasNext()) {
            Krypton.IKryptonJavaLogger value = it.next().getValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[Krypton]");
            sb.append(str);
            value.i(StringBuilderCache.release(sb), str2);
        }
    }

    public static void v(String str, String str2) {
        Iterator<Map.Entry<String, Krypton.IKryptonJavaLogger>> it = Krypton.inst().LIZLLL.entrySet().iterator();
        while (it.hasNext()) {
            Krypton.IKryptonJavaLogger value = it.next().getValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[Krypton]");
            sb.append(str);
            value.v(StringBuilderCache.release(sb), str2);
        }
    }

    public static void w(String str, String str2) {
        Iterator<Map.Entry<String, Krypton.IKryptonJavaLogger>> it = Krypton.inst().LIZLLL.entrySet().iterator();
        while (it.hasNext()) {
            Krypton.IKryptonJavaLogger value = it.next().getValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[Krypton]");
            sb.append(str);
            value.w(StringBuilderCache.release(sb), str2);
        }
    }
}
