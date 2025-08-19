package com.ss.android.ugc.aweme.ad;

import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.live.ILiveFilterTopLive;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class TopLiveFilterServiceImp implements ILiveFilterTopLive {
    public static volatile TopLiveFilterServiceImp LIZIZ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(350));

    public static TopLiveFilterServiceImp LIZLLL() {
        if (LIZIZ == null) {
            synchronized (TopLiveFilterServiceImp.class) {
                if (LIZIZ == null) {
                    LIZIZ = new TopLiveFilterServiceImp();
                }
            }
        }
        return LIZIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0052  */
    @Override // com.ss.android.ugc.aweme.live.ILiveFilterTopLive
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> r10) {
        /*
            r9 = this;
            r8 = 0
            if (r10 == 0) goto Lac
            java.util.Iterator r4 = r10.iterator()
            if (r4 == 0) goto Lac
        L9:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto Lac
            java.lang.Object r5 = r4.next()
            com.ss.android.ugc.aweme.feed.model.Aweme r5 = (com.ss.android.ugc.aweme.feed.model.Aweme) r5
            boolean r0 = com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils.LJJLIIJ(r5)
            if (r0 == 0) goto L9
            boolean r0 = com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils.LJJLIIIJLJLI(r5)
            java.lang.String r7 = ""
            if (r0 == 0) goto L56
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r5.getLiveRoom()
            if (r0 == 0) goto L54
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r5.getLiveRoom()
            if (r0 == 0) goto L54
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r0.getOwner()
            if (r0 == 0) goto L54
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r5.getLiveRoom()
            if (r0 == 0) goto L52
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r0.getOwner()
            if (r0 == 0) goto L52
            com.bytedance.tools.kcp.modelx.runtime.FlexModel r1 = com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt.getFlexOriginInstance(r0)
            boolean r0 = r1 instanceof com.bytedance.android.live.base.model.user.User
            if (r0 == 0) goto L52
            com.bytedance.android.live.base.model.user.User r1 = (com.bytedance.android.live.base.model.user.User) r1
            if (r1 == 0) goto L52
            java.lang.String r0 = r1.getIdString()
            goto L5a
        L52:
            r0 = r8
            goto L5a
        L54:
            r0 = r7
            goto L5a
        L56:
            java.lang.String r0 = r5.getAuthorUid()
        L5a:
            long r0 = java.lang.Long.parseLong(r0)     // Catch: java.lang.NumberFormatException -> L63
            java.lang.Long r0 = java.lang.Long.valueOf(r0)     // Catch: java.lang.NumberFormatException -> L63
            goto L78
        L63:
            r6 = move-exception
            java.lang.String r3 = "java/lang/NumberFormatException"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.ad.adu2"
            java.lang.String r0 = "con1tlon"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, r1, r0, r3, r2)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r6)
            r0 = 0
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
        L78:
            X.0aQb r2 = X.C934390aJW.LIZ(r5, r7)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            long r0 = r0.longValue()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r2.LIZ = r0
            r0 = 0
            r2.LJI = r0
            kotlin.Lazy r0 = r9.LIZ
            java.lang.Object r3 = r0.getValue()
            X.0UnI r3 = (X.InterfaceC787010UnI) r3
            X.0aQa r2 = r2.LIZ()
            kotlin.jvm.internal.ALambdaS245S0300000_22 r1 = new kotlin.jvm.internal.ALambdaS245S0300000_22
            r0 = 31
            r1.<init>(r5, r4, r9, r0)
            r0 = 272(0x110, float:3.81E-43)
            kotlin.jvm.internal.AFLambdaS377S0000000_19 r0 = kotlin.jvm.internal.AFLambdaS377S0000000_19.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS377S0000000_19 r0 = (kotlin.jvm.internal.AFLambdaS377S0000000_19) r0
            r3.LJII(r2, r1, r0)
            goto L9
        Lac:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ad.TopLiveFilterServiceImp.LIZ(java.util.List):void");
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveFilterTopLive
    public final void LIZIZ(Aweme aweme, String dropExtra) throws JSONException {
        String logExtra;
        String string;
        Long creativeId;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(dropExtra, "dropExtra");
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("drop_occasion", dropExtra);
        jSONObject.put("refer", "splash");
        jSONObject.put("ad_extra_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ == null || (logExtra = awemeRawAdLIZIZ.getLogExtra()) == null) {
            logExtra = "";
        }
        jSONObject.put("log_extra", logExtra);
        AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
        Long groupId = null;
        if (awemeRawAdLIZIZ2 != null && (creativeId = awemeRawAdLIZIZ2.getCreativeId()) != null) {
            string = creativeId.toString();
        } else {
            string = null;
            if (awemeRawAdLIZIZ2 != null) {
            }
            LIZJ(groupId, string, jSONObject);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("toplive_drop", jSONObject, "com.ss.android.ugc.aweme.ad.TopLiveFilterServiceImp", "com.ss.android.ugc.aweme.ad.TopLiveFilterServiceImp", "sendDropPoint", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;)V", "0");
        }
        groupId = awemeRawAdLIZIZ2.getGroupId();
        LIZJ(groupId, string, jSONObject);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("toplive_drop", jSONObject, "com.ss.android.ugc.aweme.ad.TopLiveFilterServiceImp", "com.ss.android.ugc.aweme.ad.TopLiveFilterServiceImp", "sendDropPoint", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;)V", "0");
    }

    public static void LIZJ(Long l, String str, JSONObject jSONObject) throws JSONException {
        String string;
        jSONObject.put("tag", "draw_ad");
        jSONObject.put("value", str);
        if (l != null) {
            string = l.toString();
        } else {
            string = null;
        }
        jSONObject.put("group_id", string);
        jSONObject.put("category", "umeng");
    }
}
