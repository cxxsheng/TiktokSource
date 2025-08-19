package com.ss.android.ugc.aweme.im.security.detectors.skyeye.dialogs;

import X.C11A7;
import X.InterfaceC20541715Jk;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.List;
import java.util.Map;

/* loaded from: classes44.dex */
public final class IMSecuritySchemeHelper {
    public static final IMSecuritySchemeHelper LIZ = new IMSecuritySchemeHelper();

    public final synchronized void LIZ(Map<String, C11A7> map, List<String> list, InterfaceC20541715Jk interfaceC20541715Jk) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("securityHelper checkAllDone done size: ");
        sb.append(map);
        sb.append(".size totalSize:");
        sb.append(list.size());
        IMLog.i(StringBuilderCache.release(sb));
        if (map.size() >= list.size()) {
            interfaceC20541715Jk.LIZ(map);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(java.lang.String r8, final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof com.ss.android.ugc.aweme.im.security.detectors.skyeye.dialogs.IMSecuritySchemeHelper$recallMsg$1
            if (r0 == 0) goto L6d
            r6 = r10
            com.ss.android.ugc.aweme.im.security.detectors.skyeye.dialogs.IMSecuritySchemeHelper$recallMsg$1 r6 = (com.ss.android.ugc.aweme.im.security.detectors.skyeye.dialogs.IMSecuritySchemeHelper$recallMsg$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L6d
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r2 = r6.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r4 = 0
            r3 = 1
            if (r0 == 0) goto L3a
            if (r0 != r3) goto L82
            java.lang.Object r9 = r6.L$0
            kotlin.jvm.functions.Function1 r9 = (kotlin.jvm.functions.Function1) r9
            kotlin.ResultKt.throwOnFailure(r2)
        L27:
            com.bytedance.im.core.model.Message r2 = (com.bytedance.im.core.model.Message) r2
            if (r2 != 0) goto L73
            java.lang.String r0 = "securityHelper recallMsg failed msg is null"
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r0)
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r4)
            r9.invoke(r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L3a:
            kotlin.ResultKt.throwOnFailure(r2)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "securityHelper recallMsg mid: "
            r1.append(r0)
            r1.append(r8)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r0)
            if (r8 == 0) goto L8a
            int r0 = r8.length()
            if (r0 == 0) goto L8a
            kotlinx.coroutines.CoroutineDispatcher r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            com.ss.android.ugc.aweme.im.security.detectors.skyeye.dialogs.IMSecuritySchemeHelper$recallMsg$msg$1 r1 = new com.ss.android.ugc.aweme.im.security.detectors.skyeye.dialogs.IMSecuritySchemeHelper$recallMsg$msg$1
            r0 = 0
            r1.<init>(r8, r0)
            r6.L$0 = r9
            r6.label = r3
            java.lang.Object r2 = kotlinx.coroutines.BuildersKt.withContext(r2, r1, r6)
            if (r2 != r5) goto L27
            return r5
        L6d:
            com.ss.android.ugc.aweme.im.security.detectors.skyeye.dialogs.IMSecuritySchemeHelper$recallMsg$1 r6 = new com.ss.android.ugc.aweme.im.security.detectors.skyeye.dialogs.IMSecuritySchemeHelper$recallMsg$1
            r6.<init>(r7, r10)
            goto L12
        L73:
            com.bytedance.ies.im.core.client.MessageOperatorImpl r1 = X.C1745320vPT.LIZ()
            X.05OB r0 = new X.05OB
            r0.<init>()
            r1.LJIIIZ(r2, r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L82:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L8a:
            java.lang.String r0 = "securityHelper recallMsg failed mid is empty!"
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r0)
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r4)
            r9.invoke(r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.security.detectors.skyeye.dialogs.IMSecuritySchemeHelper.LIZJ(java.lang.String, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0037, code lost:
    
        r8.invoke(java.lang.Boolean.FALSE);
        com.ss.android.ugc.aweme.im.service.utils.IMLog.i("securityHelper blockUser failed uid isEmpty!");
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0037, code lost:
    
        com.ss.android.ugc.aweme.im.service.utils.IMLog.i("securityHelper deleteConversation failed conversationId is empty!");
        r7.invoke(java.lang.Boolean.FALSE);
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0037, code lost:
    
        r4 = com.bytedance.memoryx.StringBuilderCache.get();
        r4.append("securityHelper default open scheme: ");
        r4.append(r10);
        com.ss.android.ugc.aweme.im.service.utils.IMLog.i(com.bytedance.memoryx.StringBuilderCache.release(r4));
        r9.put(r10, new X.C11A7(r10, true, false));
        X.C1726060uuP.LIZIZ(r10, "sky_eye");
        r5.LIZ(r9, r11, r12);
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Path cross not found for [B:20:0x007c, B:22:0x0083], limit reached: 63 */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x023f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0083 -> B:11:0x0037). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00d9 -> B:11:0x0037). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x010a -> B:11:0x0037). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x011e -> B:11:0x0037). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x0167 -> B:11:0x0037). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x01de -> B:11:0x0037). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x01ea -> B:11:0x0037). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(java.util.List<java.lang.String> r15, X.InterfaceC20541715Jk r16, kotlin.coroutines.Continuation<? super kotlin.Unit> r17) {
        /*
            Method dump skipped, instructions count: 604
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.security.detectors.skyeye.dialogs.IMSecuritySchemeHelper.LIZIZ(java.util.List, X.15Jk, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
