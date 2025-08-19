package com.tt.miniapphost.ad.ctrl.draw;

import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.mannor_data.model.AdData;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class AdInfoHelper {
    public static final AdInfoHelper INSTANCE = new AdInfoHelper();

    public final ArrayList<String> getLivePlayDowngradeInfo(JSONObject jSONObject) {
        if (jSONObject != null) {
            ArrayList<String> arrayList = new ArrayList<>();
            arrayList.add(jSONObject.optString("name", " "));
            arrayList.add(jSONObject.optString(MiPushMessage.KEY_TITLE, " "));
            return arrayList;
        }
        return null;
    }

    private final JSONObject toJSONObjectOrNull(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                return new JSONObject(str);
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.min1.ad.ct.dra3.adi2", "tjsonobornu", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("AdInfoHelper", e);
            return null;
        }
    }

    public final String getLivePlayAddr(String rawLive) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObjectOptJSONObject3;
        String strOptString;
        JSONObject jSONObjectOrNull;
        JSONObject jSONObjectOptJSONObject4;
        JSONObject jSONObjectOptJSONObject5;
        JSONObject jSONObjectOptJSONObject6;
        Intrinsics.checkNotNullParameter(rawLive, "rawLive");
        JSONObject jSONObjectOrNull2 = toJSONObjectOrNull(rawLive);
        if (jSONObjectOrNull2 != null && (jSONObjectOptJSONObject = jSONObjectOrNull2.optJSONObject("stream_url")) != null && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("live_core_sdk_data")) != null && (jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("pull_data")) != null && (strOptString = jSONObjectOptJSONObject3.optString("stream_data")) != null && (jSONObjectOrNull = toJSONObjectOrNull(strOptString)) != null && (jSONObjectOptJSONObject4 = jSONObjectOrNull.optJSONObject("data")) != null && (jSONObjectOptJSONObject5 = jSONObjectOptJSONObject4.optJSONObject("origin")) != null && (jSONObjectOptJSONObject6 = jSONObjectOptJSONObject5.optJSONObject("main")) != null) {
            return jSONObjectOptJSONObject6.optString("hls");
        }
        return null;
    }

    public final String createLiveSchema(AdInfoData adInfo) {
        Object objCreateFailure;
        String str;
        String string;
        boolean z;
        boolean z2;
        JSONObject jSONObjectOptJSONObject;
        boolean z3;
        boolean z4;
        Long creativeId;
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        JSONObject jSONObject = adInfo.componentData1439;
        Object obj = null;
        if (jSONObject == null) {
            return null;
        }
        Uri.Builder builderBuildUpon = Uri.parse("sslocal://webcast_room").buildUpon();
        builderBuildUpon.appendQueryParameter("is_other_channel", "effective_ad");
        builderBuildUpon.appendQueryParameter("enter_method", "live_cell");
        builderBuildUpon.appendQueryParameter("enter_from_merge", "ad_link");
        try {
            AdData adData = adInfo.adData;
            str = "";
            if (adData == null || (creativeId = adData.getCreativeId()) == null || (string = creativeId.toString()) == null) {
                string = "";
            }
            z = true;
            if (string.length() > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                builderBuildUpon.appendQueryParameter("creative_id", string);
            }
            jSONObjectOptJSONObject = jSONObject.optJSONObject("live_room");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.min1.ad.ct.dra3.adi2", "clivsc", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (jSONObjectOptJSONObject == null) {
            return null;
        }
        String strOptString = jSONObjectOptJSONObject.optString("id_str", "");
        if (strOptString == null) {
            strOptString = "";
        }
        if (strOptString.length() == 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            return null;
        }
        builderBuildUpon.appendQueryParameter("room_id", strOptString);
        String strOptString2 = jSONObjectOptJSONObject.optString("owner_id", "");
        if (strOptString2 == null) {
            strOptString2 = "";
        }
        if (strOptString2.length() > 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z4) {
            builderBuildUpon.appendQueryParameter("owner_open_id", strOptString2);
            builderBuildUpon.appendQueryParameter("user_id", strOptString2);
        }
        JSONObject jSONObject2 = new JSONObject(adInfo.logExtraStr);
        jSONObject2.put("room_id", strOptString);
        jSONObject2.put("anchor_id", strOptString2);
        String strOptString3 = jSONObject2.optString("req_id", "");
        if (strOptString3 != null) {
            str = strOptString3;
        }
        if (str.length() <= 0) {
            z = false;
        }
        if (z) {
            builderBuildUpon.appendQueryParameter("request_id", str);
        }
        builderBuildUpon.appendQueryParameter("log_extra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
        objCreateFailure = builderBuildUpon.build().toString();
        Result.m1866constructorimpl(objCreateFailure);
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (String) obj;
    }
}
