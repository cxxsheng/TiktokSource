package com.bytedance.sdk.xbridge.cn.registry.core;

import X.C1505930pBM;
import java.util.Map;

/* loaded from: classes26.dex */
public interface IDLXBridgeMethod {
    public static final C1505930pBM Companion = new Object() { // from class: X.0pBM
    };

    /* loaded from: classes7.dex */
    public interface Callback {
        void invoke(Map<String, ? extends Object> map);
    }

    boolean canRunInBackground();

    Access getAccess();

    Compatibility getCompatibility();

    String getName();

    void realHandle(IBDXBridgeContext iBDXBridgeContext, Map<String, ? extends Object> map, Callback callback);

    public enum Access {
        PUBLIC("public"),
        PROTECT("protected"),
        PRIVATE("private"),
        SECURE("secure");

        public final String value;

        public final String getValue() {
            return this.value;
        }

        Access(String str) {
            this.value = str;
        }
    }

    public enum Compatibility {
        Compatible(true),
        InCompatible(false);

        public final boolean value;

        public final boolean getValue() {
            return this.value;
        }

        Compatibility(boolean z) {
            this.value = z;
        }
    }

    public enum XBridgeThreadType {
        SYNC_THREAD("sync_thread"),
        MAIN_THREAD("main_thread"),
        ASYNC_THREAD("async_thread"),
        MAIN_THREAD_OPT("main_thread_opt");

        public final String value;

        public final String getValue() {
            return this.value;
        }

        XBridgeThreadType(String str) {
            this.value = str;
        }
    }

    /* loaded from: classes7.dex */
    public static final class DefaultImpls {
        public static Access getAccess(IDLXBridgeMethod iDLXBridgeMethod) {
            return Access.PRIVATE;
        }
    }
}
