package com.ss.avframework.utils;

import com.ss.avframework.engine.MediaEngineFactory;

/* loaded from: classes8.dex */
public class UnitTest {
    public static native int nativeUnitTest(String str, TEBundle tEBundle);

    public static void run(String str, TEBundle tEBundle) {
    }

    public static void init() {
        MediaEngineFactory.getVersion();
    }
}
