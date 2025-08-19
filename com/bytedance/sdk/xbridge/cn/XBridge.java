package com.bytedance.sdk.xbridge.cn;

import X.C1430060nCz;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod;
import com.bytedance.sdk.xbridge.cn.utils.XBridgeLogger;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class XBridge {
    public static volatile boolean LIZ;
    public static volatile boolean LIZIZ;
    public static XBridgeInitListener LIZLLL;
    public static final XBridge INSTANCE = new XBridge();
    public static XBridgeConfig LIZJ = new XBridgeConfig();
    public static boolean LJ = true;

    public final XBridgeConfig getConfig() {
        return LIZJ;
    }

    public final void setInitListener(XBridgeInitListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LIZLLL = listener;
    }

    @JvmStatic
    public static final void LIZ(CharSequence msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (LIZIZ) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("##BDXBridge: ");
        sb.append((Object) msg);
        String strRelease = StringBuilderCache.release(sb);
        XBridgeLogger xBridgeLoggerLIZIZ = LIZJ.LIZIZ();
        if (xBridgeLoggerLIZIZ != null) {
            xBridgeLoggerLIZIZ.log(strRelease);
        }
    }

    @JvmStatic
    public static final void LIZIZ(XCoreIDLBridgeMethod method) {
        Intrinsics.checkNotNullParameter(method, "method");
        if (method instanceof StatefulMethod) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("不能提前加载stateful method: ");
            sb.append(method.getName());
            sb.append('[');
            sb.append(method.getClass());
            sb.append(']');
            LIZ(StringBuilderCache.release(sb));
            return;
        }
        C1430060nCz.LIZJ.put("", method);
    }

    public final synchronized void init(XBridgeConfig config) {
        XBridgeConfig xBridgeConfigOnInit;
        Intrinsics.checkNotNullParameter(config, "config");
        config.getClass();
        if (!LIZ) {
            XBridgeInitListener xBridgeInitListener = LIZLLL;
            if (xBridgeInitListener != null && (xBridgeConfigOnInit = xBridgeInitListener.onInit(config)) != null) {
                config = xBridgeConfigOnInit;
            }
            LIZJ = config;
            LIZ = true;
        }
    }

    @JvmStatic
    public static final void log(String methodName, String msg, String bridgeStatus, String str) {
        boolean z;
        String str2;
        String str3;
        Unit unit;
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(bridgeStatus, "bridgeStatus");
        if (LIZIZ) {
            return;
        }
        try {
            if (bridgeStatus.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                str2 = "[bullet-bridge][" + methodName + "][" + bridgeStatus + "] " + msg;
            } else {
                str2 = "[bullet-bridge][" + methodName + "] " + msg;
            }
            if (str != null && str.length() != 0) {
                str3 = "[bulletSession-" + str + ']' + str2;
            } else {
                str3 = "[bulletSession-unknown]" + str2;
            }
            XBridgeLogger xBridgeLoggerLIZIZ = LIZJ.LIZIZ();
            if (xBridgeLoggerLIZIZ != null) {
                xBridgeLoggerLIZIZ.log(str3);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.xb.cn.xbr8", "l", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
