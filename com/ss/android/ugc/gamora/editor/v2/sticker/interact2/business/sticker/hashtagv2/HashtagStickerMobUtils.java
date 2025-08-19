package com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.hashtagv2;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.services.IAVMobService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;

/* loaded from: classes10.dex */
public final class HashtagStickerMobUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(555));

    public static IAVMobService LIZ() {
        return (IAVMobService) LIZ.getValue();
    }

    public static void LIZIZ(int i, Long l, Integer num) {
        IAVMobService iAVMobServiceLIZ = LIZ();
        if (iAVMobServiceLIZ != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("success", i);
            eventMapBuilderNewBuilder.appendParam("error_msg", (String) null);
            eventMapBuilderNewBuilder.appendParam("error_code", (Object) null);
            eventMapBuilderNewBuilder.appendParam("duration", l);
            eventMapBuilderNewBuilder.appendParam("is_ugc_challenge", num);
            iAVMobServiceLIZ.onEventV3("hashtag_sticker_check_performance", eventMapBuilderNewBuilder.builder());
        }
    }

    public static void LJ(int i, String str, String str2) {
        IAVMobService iAVMobServiceLIZ = LIZ();
        if (iAVMobServiceLIZ != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "video_edit_page");
            eventMapBuilderNewBuilder.appendParam("enter_method", str2);
            eventMapBuilderNewBuilder.appendParam("search_word", str);
            eventMapBuilderNewBuilder.appendParam("is_result", i);
            iAVMobServiceLIZ.onEventV3("hashtag_sticker_search", eventMapBuilderNewBuilder.builder());
        }
    }

    public static void LIZLLL(long j, int i, Integer num, String str, Integer num2) {
        IAVMobService iAVMobServiceLIZ = LIZ();
        if (iAVMobServiceLIZ != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("success", i);
            eventMapBuilderNewBuilder.appendParam("error_msg", str);
            eventMapBuilderNewBuilder.appendParam("error_code", num);
            eventMapBuilderNewBuilder.appendParam("duration", j);
            eventMapBuilderNewBuilder.appendParam("result", num2);
            iAVMobServiceLIZ.onEventV3("hashtag_sticker_search_performance", eventMapBuilderNewBuilder.builder());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0012  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(int r8, java.lang.String r9, java.lang.Integer r10, long r11, java.lang.Integer r13, X.C738400Sr5 r14) {
        /*
            r6 = 0
            if (r14 == 0) goto La1
            java.lang.String r1 = r14.LJII
            if (r1 == 0) goto La2
            int r0 = r1.length()
            if (r0 == 0) goto La2
            r0 = 0
        Le:
            java.lang.String r5 = "cloud_result"
            if (r0 == 0) goto L6f
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r2.<init>(r0, r0)
        L19:
            java.lang.Object r0 = r2.getFirst()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r4 = r0.booleanValue()
            java.lang.Object r0 = r2.getSecond()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r7 = r0.booleanValue()
            com.ss.android.ugc.aweme.services.IAVMobService r2 = LIZ()
            if (r2 == 0) goto L6e
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r3 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r0 = "success"
            r3.appendParam(r0, r8)
            java.lang.String r0 = "error_msg"
            r3.appendParam(r0, r9)
            java.lang.String r0 = "error_code"
            r3.appendParam(r0, r10)
            java.lang.String r0 = "duration"
            r3.appendParam(r0, r11)
            if (r14 == 0) goto L4f
            java.lang.String r6 = r14.LIZLLL
        L4f:
            boolean r1 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r6)
            java.lang.String r0 = "zip_uri"
            r3.appendParam(r0, r1)
            java.lang.String r0 = "local_result"
            r3.appendParam(r0, r4)
            r3.appendParam(r5, r7)
            java.lang.String r0 = "result"
            r3.appendParam(r0, r13)
            java.util.Map r1 = r3.builder()
            java.lang.String r0 = "hashtag_sticker_recommend_performance"
            r2.onEventV3(r0, r1)
        L6e:
            return
        L6f:
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Exception -> L8c
            r2.<init>(r1)     // Catch: java.lang.Exception -> L8c
            java.lang.String r0 = "bach_result"
            boolean r1 = r2.has(r0)     // Catch: java.lang.Exception -> L8c
            boolean r0 = r2.has(r5)     // Catch: java.lang.Exception -> L8c
            kotlin.Pair r2 = new kotlin.Pair     // Catch: java.lang.Exception -> L8c
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)     // Catch: java.lang.Exception -> L8c
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)     // Catch: java.lang.Exception -> L8c
            r2.<init>(r1, r0)     // Catch: java.lang.Exception -> L8c
            goto L19
        L8c:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.ga.ed.v2.st.int9.bu.st.hashtagv2.HashtagStickerMobUtils"
            java.lang.String r0 = "checkUnderstandingInfo"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r2.<init>(r0, r0)
            goto L19
        La1:
            r1 = r6
        La2:
            r0 = 1
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.hashtagv2.HashtagStickerMobUtils.LIZJ(int, java.lang.String, java.lang.Integer, long, java.lang.Integer, X.0Sr5):void");
    }
}
