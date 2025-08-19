package com.bytedance.sdk.xbridge.cn.utils;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class XBridgeInjectLogger {
    public static final XBridgeInjectLogger LIZ = new XBridgeInjectLogger();

    @JvmStatic
    public static final void d(String methodName, String msg, String bridgeStatus, String str) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(bridgeStatus, "bridgeStatus");
        try {
            LIZ.getClass();
            String strLIZ = LIZ(methodName, msg, bridgeStatus, str);
            XBridgeInject.INSTANCE.getClass();
            XBridgeInject.LIZ.d(strLIZ);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.xb.cn.ut.xbr1", "d", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @JvmStatic
    public static final void i(String methodName, String msg, String bridgeStatus, String str) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(bridgeStatus, "bridgeStatus");
        try {
            LIZ.getClass();
            String strLIZ = LIZ(methodName, msg, bridgeStatus, str);
            XBridgeInject.INSTANCE.getClass();
            XBridgeInject.LIZ.i(strLIZ);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.xb.cn.ut.xbr1", "i", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static String LIZ(String str, String str2, String str3, String str4) {
        boolean z;
        StringBuilder sb = new StringBuilder();
        if (str4 != null && str4.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            sb.append("[bulletSession-unknown]");
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[bulletSession-");
            sb2.append(str4);
            sb2.append(']');
            sb.append(StringBuilderCache.release(sb2));
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("[bullet-bridge][");
        sb3.append(str);
        sb3.append(']');
        sb.append(StringBuilderCache.release(sb3));
        if (str3 != null && str3.length() != 0) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append('[');
            sb4.append(str3);
            sb4.append(']');
            sb.append(StringBuilderCache.release(sb4));
        }
        sb.append(str2);
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "sb.toString()");
        return string;
    }
}
