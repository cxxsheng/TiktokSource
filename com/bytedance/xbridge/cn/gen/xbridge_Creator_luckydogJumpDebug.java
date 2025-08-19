package com.bytedance.xbridge.cn.gen;

import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ug.sdk.luckydog.api.jsb.BaseLuckyDogXBridgeMethod;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckydogJumpDebug {
    public static XBridgeMethod create() {
        return new BaseLuckyDogXBridgeMethod() { // from class: X.0gEX
            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return "luckydogJumpDebug";
            }

            /* JADX WARN: Removed duplicated region for block: B:17:0x0030  */
            /* JADX WARN: Removed duplicated region for block: B:34:0x0043 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            @Override // com.bytedance.ug.sdk.luckydog.api.jsb.BaseLuckyDogXBridgeMethod
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void handle(com.bytedance.ies.xbridge.XReadableMap r14, com.bytedance.ug.sdk.luckydog.api.jsb.LuckyDogXBridgeCallbackProxy r15, com.bytedance.ies.xbridge.XBridgePlatformType r16) {
                /*
                    r13 = this;
                    com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager r2 = com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager.INSTANCE
                    boolean r0 = r2.isDebug()
                    r7 = r15
                    r6 = r13
                    if (r0 == 0) goto L7d
                    java.lang.String r0 = "debug_page"
                    java.lang.String r1 = r14.getString(r0)
                    com.bytedance.ug.sdk.luckydog.debug.api.ILuckyDogSDKDebugApi r0 = X.C1161950gEY.LIZ
                    r4 = 1
                    if (r1 == 0) goto L35
                    int r0 = r1.length()
                    if (r0 == 0) goto L35
                    org.json.JSONObject r0 = X.C1161950gEY.LIZJ
                    if (r0 == 0) goto L6f
                    java.lang.String r3 = r0.optString(r1)
                    if (r3 == 0) goto L70
                    int r0 = r3.length()
                    if (r0 == 0) goto L70
                    r0 = 0
                L2c:
                    java.lang.String r5 = "LuckydogDebugHelper"
                    if (r0 == 0) goto L43
                    java.lang.String r0 = "未找到测试页类名"
                    com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger.i(r5, r0)
                L35:
                    r4 = 0
                L36:
                    java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
                    r1.<init>()
                    if (r4 == 0) goto L72
                    java.lang.String r0 = "success"
                    r6.onSuccess(r7, r1, r0)
                    return
                L43:
                    android.content.Context r2 = r2.getAppContext()     // Catch: java.lang.Throwable -> L5b
                    android.content.Intent r1 = new android.content.Intent     // Catch: java.lang.Throwable -> L5b
                    java.lang.Class r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(r3)     // Catch: java.lang.Throwable -> L5b
                    r1.<init>(r2, r0)     // Catch: java.lang.Throwable -> L5b
                    r0 = 268435456(0x10000000, float:2.5243549E-29)
                    r1.setFlags(r0)     // Catch: java.lang.Throwable -> L5b
                    if (r2 == 0) goto L36
                    com.GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(r2, r1)     // Catch: java.lang.Throwable -> L5b
                    goto L36
                L5b:
                    r4 = move-exception
                    java.lang.String r3 = "c.b.ug.sd.luc.api.man.LuckyDogDebugHelper"
                    java.lang.String r2 = "tryJumpDebugPage"
                    java.lang.String r1 = "java/lang/Throwable"
                    java.lang.String r0 = "1"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                    java.lang.String r0 = r4.getLocalizedMessage()
                    com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger.e(r5, r0, r4)
                    goto L35
                L6f:
                    r3 = 0
                L70:
                    r0 = 1
                    goto L2c
                L72:
                    r8 = -5
                    java.lang.String r9 = "fail"
                    r10 = 0
                    r11 = 8
                    r12 = r10
                    com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod.onFailure$default(r6, r7, r8, r9, r10, r11, r12)
                    return
                L7d:
                    r8 = -5
                    java.lang.String r9 = "fail"
                    r10 = 0
                    r11 = 8
                    r12 = r10
                    com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod.onFailure$default(r6, r7, r8, r9, r10, r11, r12)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1161940gEX.handle(com.bytedance.ies.xbridge.XReadableMap, com.bytedance.ug.sdk.luckydog.api.jsb.LuckyDogXBridgeCallbackProxy, com.bytedance.ies.xbridge.XBridgePlatformType):void");
            }
        };
    }
}
