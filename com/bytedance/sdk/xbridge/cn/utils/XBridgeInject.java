package com.bytedance.sdk.xbridge.cn.utils;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class XBridgeInject {
    public static final XBridgeInject INSTANCE = new XBridgeInject();
    public static Logger LIZ = new Logger() { // from class: X.0p5E
        @Override // com.bytedance.sdk.xbridge.cn.utils.Logger
        public final void d(String msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
        }

        @Override // com.bytedance.sdk.xbridge.cn.utils.Logger
        public final void e(String msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
        }

        @Override // com.bytedance.sdk.xbridge.cn.utils.Logger
        public final void i(String msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
        }

        @Override // com.bytedance.sdk.xbridge.cn.utils.Logger
        public final void w(String msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
        }
    };

    public final void inject(Logger logger) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        LIZ = logger;
    }
}
