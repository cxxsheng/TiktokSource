package com.bytedance.xbridge.cn.gen;

import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ug.sdk.luckydog.api.jsb.BaseLuckyDogXBridgeMethod;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckycatGetSettingsInfo {
    public static XBridgeMethod create() {
        return new BaseLuckyDogXBridgeMethod() { // from class: X.0g1B
            public final String a = "luckycatGetSettingsInfo";

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            /* JADX WARN: Can't wrap try/catch for region: R(9:(9:7|(1:9)|10|(1:12)(1:14)|13|22|17|20|21)(1:15)|16|10|(0)(0)|13|22|17|20|21) */
            /* JADX WARN: Code restructure failed: missing block: B:18:0x0067, code lost:
            
                r4 = move-exception;
             */
            /* JADX WARN: Code restructure failed: missing block: B:19:0x0068, code lost:
            
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, "c.b.ug.sd.luc.api.js.luc78", "h", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
                com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger.d("luckydog_js_tag", r4.getMessage());
             */
            /* JADX WARN: Removed duplicated region for block: B:12:0x0046  */
            /* JADX WARN: Removed duplicated region for block: B:14:0x005c  */
            @Override // com.bytedance.ug.sdk.luckydog.api.jsb.BaseLuckyDogXBridgeMethod
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void handle(com.bytedance.ies.xbridge.XReadableMap r12, com.bytedance.ug.sdk.luckydog.api.jsb.LuckyDogXBridgeCallbackProxy r13, com.bytedance.ies.xbridge.XBridgePlatformType r14) {
                /*
                    r11 = this;
                    java.lang.String r1 = "LuckyDogXBridge"
                    java.lang.String r0 = "LuckycatGetSettingsInfo on call"
                    com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger.i(r1, r0)
                    java.lang.String r1 = "activity_id"
                    r10 = 0
                    r4 = 2
                    java.lang.String r0 = ""
                    java.lang.String r3 = com.bytedance.ies.xbridge.XCollectionsKt.optString(r12, r1, r0)
                    java.lang.String r1 = "key"
                    java.lang.String r0 = ""
                    java.lang.String r5 = com.bytedance.ies.xbridge.XCollectionsKt.optString(r12, r1, r0)
                    boolean r0 = android.text.TextUtils.isEmpty(r5)
                    if (r0 == 0) goto L2b
                    r2 = 0
                    java.lang.String r1 = "key_is_null"
                    org.json.JSONObject r0 = new org.json.JSONObject
                    r0.<init>()
                    r13.invoke(r2, r0, r1)
                    return
                L2b:
                    if (r5 == 0) goto L5e
                    java.lang.String r0 = "."
                    java.lang.String[] r6 = new java.lang.String[]{r0}
                    r7 = 0
                    r9 = 6
                    r8 = r7
                    java.util.List r2 = kotlin.text.StringsKt.split$default(r5, r6, r7, r8, r9, r10)
                    if (r2 == 0) goto L5f
                    r0 = 0
                    java.lang.Object r1 = kotlin.collections.CollectionsKt.getOrNull(r2, r0)
                    java.lang.String r1 = (java.lang.String) r1
                L43:
                    r6 = 1
                    if (r2 == 0) goto L5c
                    java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r2, r6)
                    java.lang.String r0 = (java.lang.String) r0
                    java.lang.Object r10 = kotlin.collections.CollectionsKt.getOrNull(r2, r4)
                    java.lang.String r10 = (java.lang.String) r10
                L52:
                    java.lang.Object r1 = X.C1153710g1G.LIZJ(r3, r1, r0, r10)
                    org.json.JSONObject r5 = new org.json.JSONObject
                    r5.<init>()
                    goto L61
                L5c:
                    r0 = r10
                    goto L52
                L5e:
                    r2 = r10
                L5f:
                    r1 = r10
                    goto L43
                L61:
                    java.lang.String r0 = "setting"
                    r5.put(r0, r1)     // Catch: java.lang.Throwable -> L67
                    goto L7c
                L67:
                    r4 = move-exception
                    java.lang.String r3 = "java/lang/Throwable"
                    java.lang.String r2 = "1"
                    java.lang.String r1 = "c.b.ug.sd.luc.api.js.luc78"
                    java.lang.String r0 = "h"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                    java.lang.String r1 = "luckydog_js_tag"
                    java.lang.String r0 = r4.getMessage()
                    com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger.d(r1, r0)
                L7c:
                    java.lang.String r0 = "success"
                    r13.invoke(r6, r5, r0)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1153660g1B.handle(com.bytedance.ies.xbridge.XReadableMap, com.bytedance.ug.sdk.luckydog.api.jsb.LuckyDogXBridgeCallbackProxy, com.bytedance.ies.xbridge.XBridgePlatformType):void");
            }
        };
    }
}
