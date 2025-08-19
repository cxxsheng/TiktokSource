package com.bytedance.common.jato.boost;

import java.util.LinkedList;
import java.util.TreeMap;

/* loaded from: classes3.dex */
public class CpuFreqFetcher {
    public static int[] bigCoreNum = null;
    public static TreeMap<Long, LinkedList<Integer>> coreMap = new TreeMap<>();
    public static volatile boolean sIsFetched = false;
    public static volatile boolean sIsWorked = false;
    public static long sMaxFreq = -1;
    public static int[] smallCoreNum;

    public static int[] getBigCoreNum() {
        return bigCoreNum;
    }

    public static int[] getSmallCoreNum() {
        return smallCoreNum;
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x0155 A[Catch: all -> 0x0185, LOOP:3: B:69:0x014f->B:71:0x0155, LOOP_END, TryCatch #3 {all -> 0x0185, blocks: (B:68:0x0146, B:69:0x014f, B:71:0x0155, B:72:0x0166, B:73:0x016e, B:75:0x0174), top: B:104:0x0146 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0174 A[Catch: all -> 0x0185, LOOP:4: B:73:0x016e->B:75:0x0174, LOOP_END, TRY_LEAVE, TryCatch #3 {all -> 0x0185, blocks: (B:68:0x0146, B:69:0x014f, B:71:0x0155, B:72:0x0166, B:73:0x016e, B:75:0x0174), top: B:104:0x0146 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static synchronized boolean fetch() {
        /*
            Method dump skipped, instructions count: 437
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.common.jato.boost.CpuFreqFetcher.fetch():boolean");
    }
}
