package com.ss.android.ugc.bytex.async.stack;

import kotlin.jvm.JvmStatic;

/* loaded from: classes21.dex */
public final class ConfigCenter {
    public static volatile boolean enableFixAB;
    public static volatile boolean enableNodeMode;
    public static volatile boolean enableStack;
    public static volatile boolean enableTestMode;
    public static volatile boolean isLocalTest;
    public static volatile int lastStackSize;
    public static volatile boolean releaseUnusedWeakRef;
    public static final ConfigCenter INSTANCE = new ConfigCenter();
    public static volatile boolean enable = true;
    public static volatile boolean enableThrowableStack = true;
    public static volatile boolean enableLinkStack = true;
    public static volatile boolean enableCompress = true;
    public static volatile int compressCount = 100;

    public interface AsyncConfig {

        public static final class DefaultImpls {
            public static int compressCount(AsyncConfig asyncConfig) {
                return 100;
            }

            public static boolean enableCompress(AsyncConfig asyncConfig) {
                return true;
            }

            public static boolean enableFixAB(AsyncConfig asyncConfig) {
                return true;
            }

            public static boolean enableLinkStack(AsyncConfig asyncConfig) {
                return true;
            }

            public static boolean enableNodeMode(AsyncConfig asyncConfig) {
                return false;
            }

            public static boolean enableTestMode(AsyncConfig asyncConfig) {
                return false;
            }

            public static boolean enableThrowableStack(AsyncConfig asyncConfig) {
                return true;
            }

            public static boolean handlerObjCount(AsyncConfig asyncConfig) {
                return false;
            }

            public static boolean isLocalTest(AsyncConfig asyncConfig) {
                return false;
            }
        }

        int compressCount();

        boolean enable();

        boolean enableCompress();

        boolean enableFixAB();

        boolean enableLinkStack();

        boolean enableNodeMode();

        boolean enableStack();

        boolean enableTestMode();

        boolean enableThrowableStack();

        boolean handlerObjCount();

        boolean isLocalTest();

        int lastStackSize();
    }

    @JvmStatic
    public static final boolean testMode() {
        if (enableNodeMode && enableTestMode) {
            return true;
        }
        return false;
    }

    public final void init(AsyncConfig asyncConfig) {
        enable = asyncConfig.enable();
        enableStack = asyncConfig.enableStack();
        lastStackSize = asyncConfig.lastStackSize();
        enableThrowableStack = asyncConfig.enableThrowableStack();
        enableLinkStack = asyncConfig.enableLinkStack();
        enableNodeMode = asyncConfig.enableNodeMode();
        enableCompress = asyncConfig.enableCompress();
        compressCount = asyncConfig.compressCount();
        enableFixAB = asyncConfig.enableFixAB();
        enableTestMode = asyncConfig.enableTestMode();
        isLocalTest = asyncConfig.isLocalTest();
        if (!enable) {
            return;
        }
        DelegateManager.startReleaseUnusedWeakRef();
    }
}
