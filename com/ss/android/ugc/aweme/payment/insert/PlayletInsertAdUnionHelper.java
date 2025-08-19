package com.ss.android.ugc.aweme.payment.insert;

import X.C1695730u7U;
import X.C1697090u9g;
import X.C20028713Ic;
import com.bytedance.android.ug.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.commercialize.model.AdPlayletExtraInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.payment.api.EntertainmentPredictResponse;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class PlayletInsertAdUnionHelper {
    public static final PlayletInsertAdUnionHelper LIZ = new PlayletInsertAdUnionHelper();

    /* JADX WARN: Removed duplicated region for block: B:29:0x0096 A[PHI: r5
      0x0096: PHI (r5v3 java.lang.Long) = (r5v1 java.lang.Long), (r5v6 java.lang.Long) binds: [B:26:0x0089, B:12:0x0024] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ(X.C20028713Ic r6) throws org.json.JSONException {
        /*
            com.ss.android.ugc.aweme.feed.model.Aweme r4 = r6.LJ
            if (r4 != 0) goto L7
            java.lang.String r0 = ""
            return r0
        L7:
            java.lang.String r1 = r6.LJFF
            java.lang.String r0 = "playlet"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r2 = 0
            if (r0 == 0) goto L77
            com.ss.android.ugc.aweme.commercialize.model.AdPlayletExtraInfo r0 = r4.getAdPlayletExtraInfo()
            if (r0 == 0) goto L75
            long r0 = r0.getLastAdRequestIndex()
            java.lang.Long r5 = java.lang.Long.valueOf(r0)
        L20:
            com.ss.android.ugc.aweme.commercialize.model.AdPlayletExtraInfo r0 = r4.getAdPlayletExtraInfo()
            if (r0 == 0) goto L96
            long r0 = r0.getLastAdRequestTime()
            java.lang.Long r1 = java.lang.Long.valueOf(r0)
        L2e:
            org.json.JSONObject r3 = new org.json.JSONObject
            r3.<init>()
            java.lang.String r0 = "last_req_series_idx"
            r3.put(r0, r5)
            java.lang.String r0 = "last_ad_req_time"
            r3.put(r0, r1)
            com.ss.ugc.aweme.SeriesStructV2 r0 = r4.seriesInfo
            if (r0 == 0) goto L4b
            com.ss.ugc.aweme.SeriesStatsStruct r0 = r0.stats
            if (r0 == 0) goto L4b
            long r0 = r0.totalEpisode
            java.lang.Long r2 = java.lang.Long.valueOf(r0)
        L4b:
            java.lang.String r0 = "series_count"
            r3.put(r0, r2)
            java.lang.String r2 = "current_series_idx"
            long r0 = r4.getSeriesCurrentEpisode()
            r3.put(r2, r0)
            float r0 = r6.LIZLLL
            java.lang.Float r1 = java.lang.Float.valueOf(r0)
            java.lang.String r0 = "current_speed_ratio"
            r3.put(r0, r1)
            java.lang.String r1 = r6.LJIIIIZZ
            java.lang.String r0 = "fast_or_slow"
            r3.put(r0, r1)
            java.lang.String r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r3)
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        L75:
            r5 = r2
            goto L20
        L77:
            com.ss.android.ugc.aweme.commercialize.model.AdPlayletExtraInfo r0 = r4.getAdPlayletExtraInfo()
            if (r0 == 0) goto L94
            long r0 = r0.getLastContinueAdRequestIndex()
            java.lang.Long r5 = java.lang.Long.valueOf(r0)
        L85:
            com.ss.android.ugc.aweme.commercialize.model.AdPlayletExtraInfo r0 = r4.getAdPlayletExtraInfo()
            if (r0 == 0) goto L96
            long r0 = r0.getLastContinueAdRequestTime()
            java.lang.Long r1 = java.lang.Long.valueOf(r0)
            goto L2e
        L94:
            r5 = r2
            goto L85
        L96:
            r1 = r2
            goto L2e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.insert.PlayletInsertAdUnionHelper.LIZ(X.13Ic):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJ(X.C20028713Ic r13, kotlin.coroutines.Continuation<? super com.ss.android.ugc.aweme.feed.model.Aweme> r14) {
        /*
            r12 = this;
            boolean r0 = r14 instanceof com.ss.android.ugc.aweme.payment.insert.PlayletInsertAdUnionHelper$requestAd$1
            if (r0 == 0) goto Lae
            r2 = r14
            com.ss.android.ugc.aweme.payment.insert.PlayletInsertAdUnionHelper$requestAd$1 r2 = (com.ss.android.ugc.aweme.payment.insert.PlayletInsertAdUnionHelper$requestAd$1) r2
            int r3 = r2.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r3 & r1
            if (r0 == 0) goto Lae
            int r3 = r3 - r1
            r2.label = r3
        L12:
            java.lang.Object r5 = r2.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r2.label
            r0 = 1
            if (r1 == 0) goto L29
            if (r1 != r0) goto Lb5
            java.lang.Object r4 = r2.L$0
            kotlin.jvm.internal.Ref$ObjectRef r4 = (kotlin.jvm.internal.Ref.ObjectRef) r4
            kotlin.ResultKt.throwOnFailure(r5)
        L26:
            T r0 = r4.element
            return r0
        L29:
            kotlin.ResultKt.throwOnFailure(r5)
            r7 = r13
            com.ss.android.ugc.aweme.feed.model.Aweme r10 = r7.LJ
            if (r10 != 0) goto L3a
            java.lang.String r1 = "PlayletInsertAdUnionHelper"
            java.lang.String r0 = "requestAd() --> currentAweme is null, return null"
            com.bytedance.android.ug.Log.i(r1, r0)
            r0 = 0
            return r0
        L3a:
            kotlin.jvm.internal.Ref$LongRef r8 = new kotlin.jvm.internal.Ref$LongRef
            r8.<init>()
            com.ss.ugc.aweme.SeriesStructV2 r0 = r10.seriesInfo     // Catch: java.lang.Exception -> L5d
            if (r0 == 0) goto L6e
            java.lang.String r0 = r0.extra     // Catch: java.lang.Exception -> L5d
            if (r0 == 0) goto L6e
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Exception -> L5d
            r1.<init>(r0)     // Catch: java.lang.Exception -> L5d
            java.lang.String r0 = "charge_strategy_new"
            org.json.JSONObject r1 = r1.optJSONObject(r0)     // Catch: java.lang.Exception -> L5d
            if (r1 == 0) goto L6e
            java.lang.String r0 = "product_id"
            long r0 = r1.optLong(r0)     // Catch: java.lang.Exception -> L5d
            r8.element = r0     // Catch: java.lang.Exception -> L5d
            goto L6e
        L5d:
            r6 = move-exception
            java.lang.String r5 = "c.s.a.u.aw.pay.ins32.PlayletInsertAdUnionHelper"
            java.lang.String r4 = "read"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, r5, r4, r1, r0)
            java.lang.String r0 = "requestAd extra parse error"
            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r6, r0)
        L6e:
            kotlin.jvm.internal.Ref$IntRef r9 = new kotlin.jvm.internal.Ref$IntRef
            r9.<init>()
            kotlin.jvm.internal.Ref$ObjectRef r4 = new kotlin.jvm.internal.Ref$ObjectRef
            r4.<init>()
            com.ss.android.ugc.aweme.payment.insert.PlayletInsertAdUnionHelper$requestAd$3 r6 = new com.ss.android.ugc.aweme.payment.insert.PlayletInsertAdUnionHelper$requestAd$3
            r11 = 0
            r6.<init>(r7, r8, r9, r10, r11)
            kotlinx.coroutines.flow.Flow r5 = kotlinx.coroutines.flow.FlowKt.flow(r6)
            X.13Id r0 = com.ss.android.ugc.aweme.exp.PlayletInsertAdUnionExp.LIZ()
            long r0 = r0.LJFF()
            com.ss.android.ugc.aweme.payment.insert.PlayletInsertAdUnionHelper$requestAd$4 r6 = new com.ss.android.ugc.aweme.payment.insert.PlayletInsertAdUnionHelper$requestAd$4
            r11 = 0
            r6.<init>(r7, r8, r9, r10, r11)
            kotlinx.coroutines.flow.Flow r0 = kotlinx.coroutines.flow.FlowKt.retry(r5, r0, r6)
            com.ss.android.ugc.aweme.payment.insert.PlayletInsertAdUnionHelper$requestAd$5 r6 = new com.ss.android.ugc.aweme.payment.insert.PlayletInsertAdUnionHelper$requestAd$5
            r6.<init>(r7, r8, r9, r10, r11)
            kotlinx.coroutines.flow.Flow r5 = kotlinx.coroutines.flow.FlowKt.m3542catch(r0, r6)
            X.05QH r1 = new X.05QH
            r1.<init>()
            r2.L$0 = r4
            r0 = 1
            r2.label = r0
            java.lang.Object r0 = r5.collect(r1, r2)
            if (r0 != r3) goto L26
            return r3
        Lae:
            com.ss.android.ugc.aweme.payment.insert.PlayletInsertAdUnionHelper$requestAd$1 r2 = new com.ss.android.ugc.aweme.payment.insert.PlayletInsertAdUnionHelper$requestAd$1
            r2.<init>(r12, r14)
            goto L12
        Lb5:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.insert.PlayletInsertAdUnionHelper.LJ(X.13Ic, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static void LIZIZ(Aweme aweme, String eventType, boolean z, String reason) {
        String str;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (z) {
            str = "playlet_adinsert_insert_error";
        } else {
            str = "playlet_insert_frisbee_error";
        }
        C1697090u9g.LJIILJJIL(eventType, str, MapsKt__MapsJVMKt.mapOf(TuplesKt.to(MiPushCommandMessage.KEY_REASON, reason)), aweme, null);
    }

    public static void LIZJ(Throwable th, C20028713Ic c20028713Ic, long j, int i, Aweme aweme) {
        Pair pair;
        String str;
        BaseResponse baseResponse;
        Integer numValueOf;
        Integer numValueOf2;
        String str2;
        String str3;
        if (th instanceof ApiServerException) {
            ApiServerException apiServerException = (ApiServerException) th;
            Object rawResponse = apiServerException.getRawResponse();
            String str4 = null;
            if (rawResponse instanceof BaseResponse) {
                baseResponse = (BaseResponse) rawResponse;
            } else {
                baseResponse = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(apiServerException.getErrorCode());
            sb.append('_');
            if (baseResponse != null) {
                numValueOf = Integer.valueOf(baseResponse.status_code);
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append('_');
            if (baseResponse != null) {
                numValueOf2 = Integer.valueOf(baseResponse.error_code);
            } else {
                numValueOf2 = null;
            }
            sb.append(numValueOf2);
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(apiServerException.getErrorMsg());
            sb2.append('_');
            if (baseResponse != null) {
                str2 = baseResponse.message;
            } else {
                str2 = null;
            }
            sb2.append(str2);
            sb2.append('_');
            if (baseResponse != null) {
                str3 = baseResponse.status_msg;
            } else {
                str3 = null;
            }
            sb2.append(str3);
            sb2.append('_');
            if (baseResponse != null) {
                str4 = baseResponse.prompts;
            }
            sb2.append(str4);
            pair = new Pair(strRelease, StringBuilderCache.release(sb2));
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("request_error_");
            sb3.append(th.getMessage());
            pair = new Pair("-99", StringBuilderCache.release(sb3));
        }
        String str5 = (String) pair.getFirst();
        String str6 = (String) pair.getSecond();
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("reportRequestError() --> targetProgress: ");
        sb4.append(c20028713Ic.LIZJ);
        sb4.append(", errorCode: ");
        sb4.append(str5);
        sb4.append(", errorMsg: ");
        sb4.append(str6);
        Log.i("PlayletInsertAdUnionHelper", StringBuilderCache.release(sb4));
        Pair[] pairArr = new Pair[6];
        if (c20028713Ic.LIZ) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        pairArr[0] = TuplesKt.to("use_inspire", str);
        pairArr[1] = TuplesKt.to("error_code", str5);
        pairArr[2] = TuplesKt.to("error_msg", str6);
        pairArr[3] = TuplesKt.to("extracted_product_id", String.valueOf(j));
        pairArr[4] = TuplesKt.to("retry_time", String.valueOf(i));
        pairArr[5] = TuplesKt.to("target_progress", String.valueOf(c20028713Ic.LIZJ));
        C1697090u9g.LJIILJJIL(c20028713Ic.LJFF, "playlet_adinsert_request_error", MapsKt__MapsKt.mapOf(pairArr), aweme, null);
    }

    public static void LIZLLL(C20028713Ic c20028713Ic, long j, int i, EntertainmentPredictResponse entertainmentPredictResponse, String str, Aweme aweme) {
        Aweme adAweme;
        boolean z;
        Object obj;
        Object obj2;
        String string;
        AdPlayletExtraInfo adPlayletExtraInfo;
        String string2;
        if (c20028713Ic.LIZ) {
            ArrayList<Aweme> awemeList = entertainmentPredictResponse.getAwemeList();
            if (awemeList != null) {
                adAweme = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) awemeList);
            } else {
                adAweme = null;
            }
        } else {
            adAweme = entertainmentPredictResponse.getAdAweme();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reportRequestSuccess() --> targetProgress: ");
        sb.append(c20028713Ic.LIZJ);
        sb.append(", need_insert: ");
        sb.append(entertainmentPredictResponse.LJJLIIJ());
        sb.append(", has_ad_model: ");
        if (adAweme != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(", log_id: ");
        sb.append(str);
        Log.i("PlayletInsertAdUnionHelper", StringBuilderCache.release(sb));
        Pair[] pairArr = new Pair[8];
        boolean z2 = c20028713Ic.LIZ;
        String str2 = ProfileManager.VERSION;
        if (!z2) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        pairArr[0] = TuplesKt.to("use_inspire", obj);
        if ((!c20028713Ic.LIZ || entertainmentPredictResponse.getCode() != 0) && (c20028713Ic.LIZ || !entertainmentPredictResponse.LJJLIIJ())) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        pairArr[1] = TuplesKt.to("need_insert", obj2);
        if (adAweme == null) {
            str2 = "0";
        }
        pairArr[2] = TuplesKt.to("has_ad_model", str2);
        String str3 = "N/A";
        if (adAweme == null || (string = Integer.valueOf(C1695730u7U.LJJIJIIJIL(adAweme) ? 1 : 0).toString()) == null) {
            string = "N/A";
        }
        pairArr[3] = TuplesKt.to("block_type", string);
        if (adAweme != null && (adPlayletExtraInfo = adAweme.getAdPlayletExtraInfo()) != null && (string2 = Integer.valueOf(adPlayletExtraInfo.getForcePlayTime()).toString()) != null) {
            str3 = string2;
        }
        pairArr[4] = TuplesKt.to("block_time", str3);
        pairArr[5] = TuplesKt.to("extracted_product_id", String.valueOf(j));
        pairArr[6] = TuplesKt.to("retry_time", String.valueOf(i));
        pairArr[7] = TuplesKt.to("target_progress", String.valueOf(c20028713Ic.LIZJ));
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (c20028713Ic.LIZ && entertainmentPredictResponse.getCode() != 0) {
            mapMutableMapOf.put("code", String.valueOf(entertainmentPredictResponse.getCode()));
            mapMutableMapOf.put("msg", String.valueOf(entertainmentPredictResponse.message));
        }
        if (!c20028713Ic.LIZ) {
            mapMutableMapOf.put("log_id", String.valueOf(str));
        }
        C1697090u9g.LJIILJJIL(c20028713Ic.LJFF, "playlet_adinsert_request_success", mapMutableMapOf, aweme, null);
    }
}
