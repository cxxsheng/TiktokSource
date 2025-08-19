package com.ss.android.ugc.aweme.commercialize.search.service;

import X.C1554350qRS;
import X.C1554520qRj;
import X.C1554560qRn;
import X.C21400218iD;
import X.C345870DaQ;
import X.C879300YUr;
import android.content.Context;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.LuckyDogSDK;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class ISearchAdServiceImpl implements ISearchAdService {
    public static volatile ISearchAdServiceImpl LIZ;

    public static ISearchAdServiceImpl LIZJ() {
        if (LIZ == null) {
            synchronized (ISearchAdServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new ISearchAdServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.service.ISearchAdService
    public final void LIZIZ(FrameLayout layout) {
        Intrinsics.checkNotNullParameter(layout, "layout");
        LuckyDogSDK.startTaskTimer("lite_search_incentive", 30);
        LuckyDogSDK.showTimerTaskPendant("lite_search_incentive", layout, null, -1);
    }

    public static C1554520qRj LIZLLL(Aweme aweme) {
        String lynxRawData;
        Object objCreateFailure;
        String strOptString;
        Object objCreateFailure2;
        String strOptString2;
        C21400218iD.LIZJ();
        C1554520qRj c1554520qRjLIZ = C1554350qRS.LIZ.LIZ(aweme, "", "result_ad");
        C1554560qRn c1554560qRn = c1554520qRjLIZ.LJ;
        c1554560qRn.getClass();
        c1554560qRn.LIZ = "result_ad";
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ != null && (lynxRawData = awemeRawAdLIZIZ.getLynxRawData()) != null && lynxRawData.length() > 0 && 1 != 0) {
            try {
                objCreateFailure = new JSONObject(lynxRawData);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.sea.se.ISearchAdServiceImpl", "gadrou1p", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            JSONObject jSONObject = (JSONObject) objCreateFailure;
            if (jSONObject != null && (strOptString = jSONObject.optString("card_data")) != null && strOptString.length() > 0) {
                try {
                    objCreateFailure2 = new JSONObject(strOptString);
                    Result.m1866constructorimpl(objCreateFailure2);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.com1.sea.se.ISearchAdServiceImpl", "gadrou1p", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure2 = ResultKt.createFailure(th2);
                    Result.m1866constructorimpl(objCreateFailure2);
                }
                if (Result.m1872isFailureimpl(objCreateFailure2)) {
                    objCreateFailure2 = null;
                }
                JSONObject jSONObject2 = (JSONObject) objCreateFailure2;
                if (jSONObject2 != null && (strOptString2 = jSONObject2.optString("compliance_data")) != null && strOptString2.length() > 0) {
                    c1554520qRjLIZ.LJFF.LJIILIIL = strOptString2;
                }
            }
        }
        return c1554520qRjLIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.service.ISearchAdService
    public final boolean LIZ(Context context, String params, String schema) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(schema, "schema");
        try {
            JSONObject jSONObject = new JSONObject(params);
            if (schema.length() == 0) {
                return false;
            }
            try {
                AwemeRawAd awemeRawAd = (AwemeRawAd) C345870DaQ.LIZIZ.LIZ.fromJson(schema, AwemeRawAd.class);
                new JSONObject(params);
                awemeRawAd.setCreativeId(Long.valueOf(jSONObject.optLong("creative_id")));
                awemeRawAd.setLogExtra(jSONObject.optString("log_extra"));
                awemeRawAd.setGroupId(Long.valueOf(jSONObject.optLong("group_id")));
                Aweme aweme = new Aweme();
                AwemeRawAdExtensions.LJIJI(aweme, awemeRawAd);
                aweme.setAd(true);
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                if (awemeRawAdLIZIZ != null) {
                    awemeRawAdLIZIZ.setRealUserProfileAdType(0);
                }
                C879300YUr.LIZIZ.LJIIJJI(context, LIZLLL(aweme), aweme);
                return true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.sea.se.ISearchAdServiceImpl", "openSearchLandingPage", "java/lang/Exception", ProfileManager.VERSION);
                return false;
            }
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com1.sea.se.ISearchAdServiceImpl", "openSearchLandingPage", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            return false;
        }
    }
}
