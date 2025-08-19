package com.ss.android.ttve.monitor;

import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public final class RuntimeInfoUtils {
    public static boolean LIZ;
    public static boolean LIZIZ;
    public static final List<String> LIZJ = new ArrayList<String>() { // from class: com.ss.android.ttve.monitor.RuntimeInfoUtils.1
        {
            add("os_sdk_int");
            add("external_storage");
            add("screen_height");
            add("screen_width");
            add("storage");
            add("memory");
            add("cpu_core");
            add("cpu_freq");
        }
    };
    public static String LIZLLL;
    public static String LJ;
    public static String LJFF;
    public static String LJI;
    public static String LJII;
    public static String LJIIIIZZ;
    public static String LJIIIZ;
    public static String LJIIJ;
    public static String LJIIJJI;
    public static String LJIIL;
    public static String LJIILIIL;
    public static String LJIILJJIL;
    public static String LJIILL;
    public static String LJIILLIIL;

    public static Map<String, String> LIZIZ() {
        HashMap map = new HashMap();
        map.put("model", LIZLLL);
        map.put("cpu", LJ);
        map.put("cpu_freq", LJFF);
        map.put("cpu_core", LJI);
        map.put("memory", LJII);
        map.put("storage", LJIIIIZZ);
        map.put("external_storage", LJIIIZ);
        map.put("screen_width", LJIIJ);
        map.put("screen_height", LJIIJJI);
        map.put("os_sdk_int", LJIIL);
        map.put("appid", LJIILIIL);
        map.put("abi", LJIILJJIL);
        map.put(Constants.PHONE_BRAND, LJIILL);
        if (!LIZIZ) {
            LJIILLIIL = "19.6.0.282";
            LIZIZ = true;
        }
        map.put("ve_version", LJIILLIIL);
        return map;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0164 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0157 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00aa A[Catch: IOException -> 0x00c3, all -> 0x021a, LOOP:0: B:34:0x00a4->B:36:0x00aa, LOOP_END, TRY_LEAVE, TryCatch #14 {IOException -> 0x00c3, blocks: (B:32:0x00a0, B:34:0x00a4, B:36:0x00aa), top: B:145:0x00a0 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0128 A[Catch: IOException -> 0x0145, all -> 0x01fc, LOOP:1: B:58:0x0126->B:59:0x0128, LOOP_END, TryCatch #11 {IOException -> 0x0145, blocks: (B:57:0x011a, B:59:0x0128, B:60:0x012b), top: B:141:0x011a }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01b2 A[LOOP:2: B:93:0x01b2->B:98:0x01c4, LOOP_START, PHI: r3
      0x01b2: PHI (r3v11 int) = (r3v10 int), (r3v12 int) binds: [B:92:0x01b0, B:98:0x01c4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(android.content.Context r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 569
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ttve.monitor.RuntimeInfoUtils.LIZ(android.content.Context):void");
    }
}
