package com.bytedance.caijing.sdk.infra.base.impl.jsb.h5jsb;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* loaded from: classes14.dex */
public final class JSBBridgeResultAdapter {
    public static final JSBBridgeResultAdapter LIZ = new JSBBridgeResultAdapter();
    public static Method LIZIZ;
    public static Boolean LIZJ;
    public static Field LIZLLL;

    /* JADX WARN: Removed duplicated region for block: B:20:0x0067 A[Catch: IllegalAccessException -> 0x006f, TryCatch #0 {IllegalAccessException -> 0x006f, blocks: (B:18:0x0063, B:20:0x0067), top: B:25:0x0063 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZ(com.bytedance.sdk.bridge.model.BridgeResult r9, boolean r10) {
        /*
            java.lang.String r0 = "result"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            com.bytedance.caijing.sdk.infra.base.impl.jsb.h5jsb.JSBBridgeResultAdapter r0 = com.bytedance.caijing.sdk.infra.base.impl.jsb.h5jsb.JSBBridgeResultAdapter.LIZ
            r0.getClass()
            java.lang.Boolean r0 = com.bytedance.caijing.sdk.infra.base.impl.jsb.h5jsb.JSBBridgeResultAdapter.LIZJ
            java.lang.String r6 = "1"
            java.lang.String r5 = "c.b.cai.sd.inf1.ba.im.js.h5.JSBBridgeResultAdapter"
            if (r0 == 0) goto L1c
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r8 = r0.booleanValue()
        L19:
            if (r8 == 0) goto L7a
            goto L63
        L1c:
            r8 = 1
            java.lang.Class<com.bytedance.sdk.bridge.model.BridgeResult> r1 = com.bytedance.sdk.bridge.model.BridgeResult.class
            java.lang.String r0 = "isRaw"
            java.lang.reflect.Field r0 = r1.getDeclaredField(r0)     // Catch: java.lang.NoSuchFieldException -> L2f
            r0.setAccessible(r8)     // Catch: java.lang.NoSuchFieldException -> L2f
            com.bytedance.caijing.sdk.infra.base.impl.jsb.h5jsb.JSBBridgeResultAdapter.LIZLLL = r0     // Catch: java.lang.NoSuchFieldException -> L2f
            java.lang.Boolean r0 = java.lang.Boolean.TRUE     // Catch: java.lang.NoSuchFieldException -> L2f
            com.bytedance.caijing.sdk.infra.base.impl.jsb.h5jsb.JSBBridgeResultAdapter.LIZJ = r0     // Catch: java.lang.NoSuchFieldException -> L2f
            goto L63
        L2f:
            r2 = move-exception
            java.lang.String r1 = "checkIsRawExists"
            java.lang.String r0 = "java/lang/NoSuchFieldException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r5, r1, r0, r6)
            r7 = 0
            java.lang.Class<com.bytedance.sdk.bridge.model.BridgeResult> r2 = com.bytedance.sdk.bridge.model.BridgeResult.class
            java.lang.String r1 = "isRaw"
            java.lang.Class[] r0 = new java.lang.Class[r7]     // Catch: java.lang.NoSuchMethodException -> L45
            r2.getMethod(r1, r0)     // Catch: java.lang.NoSuchMethodException -> L45
            r0 = 0
            com.bytedance.caijing.sdk.infra.base.impl.jsb.h5jsb.JSBBridgeResultAdapter.LIZLLL = r0     // Catch: java.lang.NoSuchMethodException -> L45
            goto L5c
        L45:
            r0 = move-exception
            java.lang.String r4 = "checkViaGetterMethod"
            java.lang.String r3 = "java/lang/NoSuchMethodException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r5, r4, r3, r6)
            java.lang.Class<com.bytedance.sdk.bridge.model.BridgeResult> r2 = com.bytedance.sdk.bridge.model.BridgeResult.class
            java.lang.String r1 = "getIsRaw"
            java.lang.Class[] r0 = new java.lang.Class[r7]     // Catch: java.lang.NoSuchMethodException -> L57
            r2.getMethod(r1, r0)     // Catch: java.lang.NoSuchMethodException -> L57
            goto L5c
        L57:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r5, r4, r3, r6)
            r8 = 0
        L5c:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r8)
            com.bytedance.caijing.sdk.infra.base.impl.jsb.h5jsb.JSBBridgeResultAdapter.LIZJ = r0
            goto L19
        L63:
            java.lang.reflect.Field r1 = com.bytedance.caijing.sdk.infra.base.impl.jsb.h5jsb.JSBBridgeResultAdapter.LIZLLL     // Catch: java.lang.IllegalAccessException -> L6f
            if (r1 == 0) goto L7a
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r10)     // Catch: java.lang.IllegalAccessException -> L6f
            r1.set(r9, r0)     // Catch: java.lang.IllegalAccessException -> L6f
            return
        L6f:
            r2 = move-exception
            java.lang.String r1 = "setIsRaw"
            java.lang.String r0 = "java/lang/IllegalAccessException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r5, r1, r0, r6)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r2)
        L7a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.caijing.sdk.infra.base.impl.jsb.h5jsb.JSBBridgeResultAdapter.LIZ(com.bytedance.sdk.bridge.model.BridgeResult, boolean):void");
    }
}
