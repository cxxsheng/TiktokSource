package com.ss.android.ugc.aweme.poi.share.business;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.BuildersKt;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class CouponShareInfoManager {
    public static final CouponShareInfoModel LIZ = new CouponShareInfoModel();

    public static Object LIZ(String str, Continuation continuation) {
        boolean z;
        Object objCreateFailure;
        JSONObject jSONObjectOptJSONObject;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        try {
            objCreateFailure = new JSONObject(str);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.sha.bu.cou18", "recou1shi", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            objCreateFailure = new JSONObject();
        }
        JSONObject jSONObject = (JSONObject) objCreateFailure;
        if (!jSONObject.optBoolean("need_request", false) || (jSONObjectOptJSONObject = jSONObject.optJSONObject("request_params")) == null) {
            return null;
        }
        return BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new CouponShareInfoManager$requestCouponShareInfo$2(jSONObjectOptJSONObject, null), continuation);
    }
}
