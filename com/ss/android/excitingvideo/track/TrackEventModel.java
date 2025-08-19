package com.ss.android.excitingvideo.track;

import X.C21433218nX;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.excitingvideo.utils.RewardLogUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class TrackEventModel {
    public long mAdId;
    public JSONObject mExtraJson;
    public String mLogExtra;
    public String mTrackLabel;
    public List<String> mUrls;

    public long getAdId() {
        return this.mAdId;
    }

    public JSONObject getExtraJson() {
        return this.mExtraJson;
    }

    public String getLogExtra() {
        return this.mLogExtra;
    }

    public String getTrackLabel() {
        return this.mTrackLabel;
    }

    public List<String> getUrls() {
        return this.mUrls;
    }

    public JSONObject toJson() throws JSONException {
        JSONArray jSONArray;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("ad_id", this.mAdId);
            List<String> list = this.mUrls;
            if (list != null && !list.isEmpty()) {
                jSONArray = new JSONArray();
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next());
                }
            } else {
                jSONArray = null;
            }
            jSONObject.put("track_url_list", jSONArray);
            jSONObject.put("log_extra", this.mLogExtra);
            jSONObject.put("extra_json", this.mExtraJson);
            jSONObject.put("track_label", this.mTrackLabel);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.exc.tr.TrackEventModel", "tj", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TrackEventModel{mAdId=");
        sb.append(this.mAdId);
        sb.append(", mUrls=");
        sb.append(this.mUrls);
        sb.append(", mLogExtra='");
        sb.append(this.mLogExtra);
        sb.append('\'');
        sb.append(", mExtraJson=");
        sb.append(this.mExtraJson);
        sb.append(", mTrackLabel='");
        sb.append(this.mTrackLabel);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public TrackEventModel(C21433218nX c21433218nX) {
        this.mAdId = c21433218nX.LIZ;
        this.mUrls = c21433218nX.LIZIZ;
        this.mLogExtra = c21433218nX.LIZJ;
        this.mExtraJson = c21433218nX.LIZLLL;
        this.mTrackLabel = c21433218nX.LJ;
    }

    public static TrackEventModel fromJson(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        C21433218nX c21433218nX = new C21433218nX();
        c21433218nX.LIZ = jSONObject.optLong("ad_id");
        try {
            if (jSONObject.has("track_url_list")) {
                JSONArray jSONArray = new JSONArray(jSONObject.optString("track_url_list"));
                int length = jSONArray.length();
                ArrayList arrayList = new ArrayList(length);
                for (int i = 0; i < length; i++) {
                    try {
                        arrayList.add(jSONArray.optString(i));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.exc.ut.JsonUtils", "jsonArrayToList", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
                c21433218nX.LIZIZ = arrayList;
            }
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.exc.tr.TrackEventModel", "fj", "org/json/JSONException", ProfileManager.VERSION);
            RewardLogUtils.error("parse track_url_list failed: " + e2);
        }
        c21433218nX.LIZJ = jSONObject.optString("log_extra");
        c21433218nX.LIZLLL = (JSONObject) jSONObject.opt("extra_json");
        c21433218nX.LJ = jSONObject.optString("track_label");
        return new TrackEventModel(c21433218nX);
    }
}
