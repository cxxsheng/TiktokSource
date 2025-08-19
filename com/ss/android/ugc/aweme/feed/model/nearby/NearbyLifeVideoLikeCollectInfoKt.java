package com.ss.android.ugc.aweme.feed.model.nearby;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class NearbyLifeVideoLikeCollectInfoKt {
    public static final String LIZ(Aweme aweme, String str) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        if (aweme != null) {
            aweme.hasLifeSpuPoi();
            try {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("group_id", aweme.getAid());
                jSONObject2.put("enter_from", str);
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject.put("favourite_video_info", jSONObject2));
                return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.mo.nea.nea46", "gnealifvicol1i", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public static final String LIZIZ(Aweme aweme, String str) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        if (aweme != null) {
            aweme.hasLifeSpuPoi();
            try {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("group_id", aweme.getAid());
                jSONObject2.put("enter_from", str);
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject.put("like_info", jSONObject2));
                return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.mo.nea.nea46", "gnealifviliki", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }
}
