package com.bytedance.geckox.logger;

import X.C1554940qSP;
import com.bytedance.iesgurd.core.ReportNode;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Deprecated;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class GeckoLogger {
    public static final GeckoLogger LIZJ = new GeckoLogger();
    public static final List<Logger> LIZ = new CopyOnWriteArrayList();
    public static final C1554940qSP LIZIZ = new C1554940qSP();

    @Deprecated(message = "")
    @JvmStatic
    public static final void enable() {
    }

    @JvmStatic
    public static final void addLogger(Logger logger) {
        ((CopyOnWriteArrayList) LIZ).add(logger);
    }

    @JvmStatic
    public static final void LIZ(String str) {
        List<Logger> list = LIZ;
        if (((CopyOnWriteArrayList) list).size() == 0) {
            LIZIZ.d("gecko-debug-tag", str);
            return;
        }
        Iterator it = ((CopyOnWriteArrayList) list).iterator();
        while (it.hasNext()) {
            ((Logger) it.next()).d("gecko-debug-tag", str);
        }
    }

    @JvmStatic
    public static final void LJFF(String str) {
        List<Logger> list = LIZ;
        if (((CopyOnWriteArrayList) list).size() == 0) {
            LIZIZ.w("gecko-debug-tag", str);
            return;
        }
        Iterator it = ((CopyOnWriteArrayList) list).iterator();
        while (it.hasNext()) {
            ((Logger) it.next()).w("gecko-debug-tag", str);
        }
    }

    @Deprecated(message = "")
    @JvmStatic
    public static final void LIZIZ(String str, String str2) {
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) LIZ;
        if (copyOnWriteArrayList.size() == 0) {
            LIZIZ.d(str, str2);
            return;
        }
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            ((Logger) it.next()).d(str, str2);
        }
    }

    @JvmStatic
    public static final void LJ(String str, Throwable th) {
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) LIZ;
        if (copyOnWriteArrayList.size() == 0) {
            LIZIZ.e("gecko-debug-tag", str, th);
            return;
        }
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            ((Logger) it.next()).e("gecko-debug-tag", str, th);
        }
    }

    @JvmStatic
    public static final void LJII(String str, Throwable th) {
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) LIZ;
        if (copyOnWriteArrayList.size() == 0) {
            LIZIZ.getClass();
            return;
        }
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            ((Logger) it.next()).w("gecko-debug-tag", str, th);
        }
    }

    public static void LIZJ(ReportNode reportNode, String str) {
        String str2 = String.format("%s|xParam:{\"name\":\"%s\",\"message\":\"%s\"}", Arrays.copyOf(new Object[]{reportNode.getTag(), reportNode.getTag(), str}, 3));
        Intrinsics.checkExpressionValueIsNotNull(str2, "java.lang.String.format(format, *args)");
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) LIZ;
        if (copyOnWriteArrayList.size() == 0) {
            LIZIZ.d("gecko-debug-tag", str2);
            return;
        }
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            ((Logger) it.next()).d("gecko-debug-tag", str2);
        }
    }

    @Deprecated(message = "")
    @JvmStatic
    public static final void LIZLLL(String str, String str2, Throwable th) {
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) LIZ;
        if (copyOnWriteArrayList.size() == 0) {
            LIZIZ.e(str, str2, th);
            return;
        }
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            ((Logger) it.next()).e(str, str2, th);
        }
    }

    @Deprecated(message = "")
    @JvmStatic
    public static final void LJI(String str, String str2, Throwable th) {
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) LIZ;
        if (copyOnWriteArrayList.size() == 0) {
            LIZIZ.getClass();
            return;
        }
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            ((Logger) it.next()).w(str, str2, th);
        }
    }
}
