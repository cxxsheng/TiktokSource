package com.ss.android.ugc.aweme.lancet.ssretrofitchain;

import X.C802800VUl;
import X.C802810VUm;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.ss.android.ugc.aweme.lancet.ssretrofitchain.ChainNode;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class UserBannedNode extends ChainNode {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserBannedNode(ChainNode next) {
        super(next);
        Intrinsics.checkNotNullParameter(next, "next");
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x000f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void mobForForceLogout(com.bytedance.retrofit2.client.Request r12) {
        /*
            r11 = this;
            r10 = 9
            java.lang.String r8 = "errorCode"
            java.lang.String r6 = "request_force_logout_log"
            java.lang.String r9 = "URL"
            java.lang.String r7 = ""
            r5 = 0
            r4 = 0
            if (r12 == 0) goto Lf
            goto L11
        Lf:
            r3 = r4
            goto L31
        L11:
            java.util.List r0 = r12.getHeaders()     // Catch: java.lang.Exception -> L8b
            if (r0 == 0) goto Lf
            kotlin.sequences.Sequence r1 = kotlin.collections.CollectionsKt.asSequence(r0)     // Catch: java.lang.Exception -> L8b
            if (r1 == 0) goto Lf
            r0 = 390(0x186, float:5.47E-43)
            kotlin.jvm.internal.AFLambdaS377S0000000_19 r0 = kotlin.jvm.internal.AFLambdaS377S0000000_19.get$arr$(r0)     // Catch: java.lang.Exception -> L8b
            kotlin.jvm.internal.AFLambdaS377S0000000_19 r0 = (kotlin.jvm.internal.AFLambdaS377S0000000_19) r0     // Catch: java.lang.Exception -> L8b
            kotlin.sequences.Sequence r0 = kotlin.sequences.SequencesKt.filter(r1, r0)     // Catch: java.lang.Exception -> L8b
            if (r0 == 0) goto Lf
            java.lang.Object r3 = kotlin.sequences.SequencesKt.elementAtOrNull(r0, r5)     // Catch: java.lang.Exception -> L8b
            com.bytedance.retrofit2.client.Header r3 = (com.bytedance.retrofit2.client.Header) r3     // Catch: java.lang.Exception -> L8b
        L31:
            com.ss.android.ugc.aweme.app.event.EventJsonBuilder r2 = com.ss.android.ugc.aweme.app.event.EventJsonBuilder.newBuilder()     // Catch: java.lang.Exception -> L8b
            if (r12 == 0) goto L3d
            java.lang.String r0 = r12.getPath()     // Catch: java.lang.Exception -> L8b
            if (r0 != 0) goto L3e
        L3d:
            r0 = r7
        L3e:
            r2.addValuePair(r9, r0)     // Catch: java.lang.Exception -> L8b
            java.lang.Integer r0 = java.lang.Integer.valueOf(r10)     // Catch: java.lang.Exception -> L8b
            r2.addValuePair(r8, r0)     // Catch: java.lang.Exception -> L8b
            java.lang.String r1 = "x-tt-logid"
            if (r3 == 0) goto L52
            java.lang.String r0 = r3.getValue()     // Catch: java.lang.Exception -> L8b
            if (r0 != 0) goto L53
        L52:
            r0 = r7
        L53:
            r2.addValuePair(r1, r0)     // Catch: java.lang.Exception -> L8b
            org.json.JSONObject r0 = r2.build()     // Catch: java.lang.Exception -> L8b
            com.ss.android.ugc.aweme.base.TerminalMonitor.monitorStatusRate(r6, r5, r0)     // Catch: java.lang.Exception -> L8b
            java.lang.String r2 = "UserBannedNode"
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> L8b
            java.lang.String r0 = "trigger user ban url = "
            r1.append(r0)     // Catch: java.lang.Exception -> L8b
            if (r12 == 0) goto L6b
            goto L6d
        L6b:
            r0 = r4
            goto L71
        L6d:
            java.lang.String r0 = r12.getPath()     // Catch: java.lang.Exception -> L8b
        L71:
            r1.append(r0)     // Catch: java.lang.Exception -> L8b
            java.lang.String r0 = " logid = "
            r1.append(r0)     // Catch: java.lang.Exception -> L8b
            if (r3 == 0) goto L7f
            java.lang.String r4 = r3.getValue()     // Catch: java.lang.Exception -> L8b
        L7f:
            r1.append(r4)     // Catch: java.lang.Exception -> L8b
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Exception -> L8b
            r0 = 4
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r0, r2, r1)     // Catch: java.lang.Exception -> L8b
            return
        L8b:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.la.ssr.use89"
            java.lang.String r0 = "mfofor2log4"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
            com.ss.android.ugc.aweme.app.event.EventJsonBuilder r2 = com.ss.android.ugc.aweme.app.event.EventJsonBuilder.newBuilder()
            if (r12 == 0) goto La7
            java.lang.String r0 = r12.getPath()
            if (r0 == 0) goto La7
            r7 = r0
        La7:
            r2.addValuePair(r9, r7)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r10)
            r2.addValuePair(r8, r0)
            java.lang.String r1 = "error_desc"
            java.lang.String r0 = android.util.Log.getStackTraceString(r4)
            r2.addValuePair(r1, r0)
            org.json.JSONObject r0 = r2.build()
            com.ss.android.ugc.aweme.base.TerminalMonitor.monitorStatusRate(r6, r5, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.lancet.ssretrofitchain.UserBannedNode.mobForForceLogout(com.bytedance.retrofit2.client.Request):void");
    }

    @Override // com.ss.android.ugc.aweme.lancet.ssretrofitchain.ChainNode
    public ChainNode.Result doSelf(C802800VUl c802800VUl, Request request, SsResponse<?> ssResponse) {
        if (c802800VUl != null) {
            C802810VUm c802810VUm = c802800VUl.LIZ;
            if (c802810VUm != null && c802810VUm.LIZ == 9) {
                EventBusWrapper.post(new Object() { // from class: X.0UFP
                });
                mobForForceLogout(request);
                return new ChainNode.Result(true, false);
            }
            C802810VUm c802810VUm2 = c802800VUl.LIZ;
            if (c802810VUm2 != null && c802810VUm2.LIZ == 14) {
                return new ChainNode.Result(true, false);
            }
        }
        ChainNode.Result IGNORE_RESULT = ChainManager.IGNORE_RESULT;
        Intrinsics.checkNotNullExpressionValue(IGNORE_RESULT, "IGNORE_RESULT");
        return IGNORE_RESULT;
    }
}
