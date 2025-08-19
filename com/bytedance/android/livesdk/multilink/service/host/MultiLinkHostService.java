package com.bytedance.android.livesdk.multilink.service.host;

import X.C0QEX;
import X.C0QEZ;
import com.bytedance.android.live.base.abtest.ClientABTestKey;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes8.dex */
public class MultiLinkHostService implements IMultiLinkHostService {
    public final Map<String, Object> mABCaches = new ConcurrentHashMap();

    @Override // com.bytedance.android.livesdk.multilink.service.host.IMultiLinkHostService
    public <T> T getClientABValue(ClientABTestKey<T> key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (T) C0QEX.LIZ(key);
    }

    @Override // com.bytedance.android.livesdk.multilink.service.host.IMultiLinkHostService
    public <T> T getClientABValue(ClientABTestKey<T> key, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (T) C0QEX.LIZIZ(key, z);
    }

    private final <T> void saveCache(ClientABTestKey<String> clientABTestKey, T t2) {
        C0QEZ c0qez;
        String str = clientABTestKey.LIZ;
        if (str != null && !StringsKt__StringsKt.isBlank(str) && (c0qez = clientABTestKey.LJ) != null && c0qez.LIZ == 1) {
            this.mABCaches.put(str, t2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0037  */
    @Override // com.bytedance.android.livesdk.multilink.service.host.IMultiLinkHostService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public <T> T getClientABValueByJsonString(com.bytedance.android.live.base.abtest.ClientABTestKey<java.lang.String> r10, java.lang.Class<T> r11) {
        /*
            r9 = this;
            java.lang.String r5 = "MultiLinkHostService"
            java.lang.String r0 = "key"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "clazz"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            r8 = 0
            long r6 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L65
            java.lang.String r0 = r10.LIZ     // Catch: java.lang.Exception -> L65
            r2 = 0
            r1 = 1
            if (r0 == 0) goto L1f
            boolean r0 = kotlin.text.StringsKt.isBlank(r0)     // Catch: java.lang.Exception -> L65
            if (r0 != 0) goto L1f
            r0 = 0
            goto L20
        L1f:
            r0 = 1
        L20:
            if (r0 != 0) goto L37
            X.0QEZ r0 = r10.LJ     // Catch: java.lang.Exception -> L65
            if (r0 == 0) goto L2b
            int r0 = r0.LIZ     // Catch: java.lang.Exception -> L65
            if (r0 != r1) goto L2b
            r2 = 1
        L2b:
            if (r2 == 0) goto L37
            java.util.Map<java.lang.String, java.lang.Object> r1 = r9.mABCaches     // Catch: java.lang.Exception -> L65
            java.lang.String r0 = r10.LIZ     // Catch: java.lang.Exception -> L65
            java.lang.Object r0 = r1.get(r0)     // Catch: java.lang.Exception -> L65
            if (r0 != 0) goto L38
        L37:
            r0 = r8
        L38:
            if (r0 == 0) goto L3b
            return r0
        L3b:
            com.google.gson.Gson r1 = com.bytedance.android.live.GsonHelper.get()     // Catch: java.lang.Exception -> L65
            java.lang.Object r0 = X.C0QEX.LIZ(r10)     // Catch: java.lang.Exception -> L65
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Exception -> L65
            java.lang.Object r3 = r1.fromJson(r0, r11)     // Catch: java.lang.Exception -> L65
            r9.saveCache(r10, r3)     // Catch: java.lang.Exception -> L65
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> L65
            java.lang.String r0 = "cost time == "
            r2.append(r0)     // Catch: java.lang.Exception -> L65
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L65
            long r0 = r0 - r6
            r2.append(r0)     // Catch: java.lang.Exception -> L65
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)     // Catch: java.lang.Exception -> L65
            com.bytedance.android.live.core.log.ALogger.d(r5, r0)     // Catch: java.lang.Exception -> L65
            return r3
        L65:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.li.mul3.se.hos.mul78"
            java.lang.String r2 = "gcliabvabjstr"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.String r0 = r4.getMessage()
            if (r0 != 0) goto L79
            java.lang.String r0 = "null"
        L79:
            com.bytedance.android.live.core.log.ALogger.e(r5, r0)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.multilink.service.host.MultiLinkHostService.getClientABValueByJsonString(com.bytedance.android.live.base.abtest.ClientABTestKey, java.lang.Class):java.lang.Object");
    }
}
