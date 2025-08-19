package com.ss.android.ugc.bytex.coverage_lib;

/* loaded from: classes4.dex */
public class CoverageHandler {
    public static volatile boolean hasInit;
    public static CoveragePlugin plugin;

    public static void addData(int i) {
        if (hasInit) {
            plugin.addData(i);
        }
    }

    public static void init(CoveragePlugin coveragePlugin) {
        if (!hasInit) {
            plugin = coveragePlugin;
            hasInit = true;
        }
    }
}
