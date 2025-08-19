package com.bytedance.bdp.app.miniapp.se.video.model;

import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.se.video.anchor.VideoMicroAppAnchorInfo;
import com.bytedance.bdp.app.miniapp.se.video.model.VideoExtraInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public abstract class VideoExtraInfo<T extends VideoExtraInfo<T>> implements Serializable {

    @SerializedName("appInfo")
    public final VideoAppInfo appInfo;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String extra;
    public final VideoMicroAppAnchorInfo microAppAnchorInfo;

    public abstract T copy(String str);

    public final VideoAppInfo getAppInfo() {
        return this.appInfo;
    }

    public final String getExtra() {
        return this.extra;
    }

    public final VideoMicroAppAnchorInfo getMicroAppAnchorInfo() {
        return this.microAppAnchorInfo;
    }

    public final JSONObject toJSON() {
        return getExtraJson();
    }

    public String toString() {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(getExtraJson());
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "extraJson.toString()");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public final T dismissMicroAppAnchor() throws JSONException {
        JSONObject jSONObjectOptJSONObject = optJSONObject("anchor");
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        jSONObjectOptJSONObject.put("show", false);
        return (T) put("anchor", jSONObjectOptJSONObject);
    }

    public final JSONObject getExtraJson() {
        Object objCreateFailure;
        try {
            objCreateFailure = new JSONObject(this.extra);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.se.vi.mo.VideoExtraInfo", "gexj", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        JSONObject jSONObject = (JSONObject) objCreateFailure;
        if (jSONObject == null) {
            return new JSONObject();
        }
        return jSONObject;
    }

    public final boolean has(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return getExtraJson().has(key);
    }

    public final Object opt(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return getExtraJson().opt(key);
    }

    public final JSONArray optJSONArray(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return getExtraJson().optJSONArray(key);
    }

    public final JSONObject optJSONObject(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return getExtraJson().optJSONObject(key);
    }

    public final T remove(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        JSONObject extraJson = getExtraJson();
        extraJson.remove(key);
        return (T) copy(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(extraJson));
    }

    public final T setMicroAppAnchorPath(String path) throws JSONException {
        Intrinsics.checkNotNullParameter(path, "path");
        JSONObject jSONObjectOptJSONObject = optJSONObject("anchor");
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        jSONObjectOptJSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, path);
        return (T) put("anchor", jSONObjectOptJSONObject);
    }

    public final boolean optBoolean(String key, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        return getExtraJson().optBoolean(key, z);
    }

    public final int optInt(String key, int i) {
        Intrinsics.checkNotNullParameter(key, "key");
        return getExtraJson().optInt(key, i);
    }

    public final String optString(String key, String fallback) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(fallback, "fallback");
        String strOptString = getExtraJson().optString(key, fallback);
        Intrinsics.checkNotNullExpressionValue(strOptString, "extraJson.optString(key, fallback)");
        return strOptString;
    }

    public final T put(String key, Object obj) throws JSONException {
        Intrinsics.checkNotNullParameter(key, "key");
        JSONObject extraJson = getExtraJson();
        extraJson.put(key, obj);
        return (T) copy(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(extraJson));
    }

    public VideoExtraInfo(String str, VideoAppInfo appInfo) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Intrinsics.checkNotNullParameter(appInfo, "appInfo");
        this.extra = str;
        this.appInfo = appInfo;
        JSONObject jSONObjectOptJSONObject = getExtraJson().optJSONObject("anchor");
        if (jSONObjectOptJSONObject != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        }
        this.microAppAnchorInfo = new VideoMicroAppAnchorInfo(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, appInfo);
    }

    public static /* synthetic */ boolean optBoolean$default(VideoExtraInfo videoExtraInfo, String str, boolean z, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                z = false;
            }
            return videoExtraInfo.optBoolean(str, z);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: optBoolean");
    }

    public static /* synthetic */ String optString$default(VideoExtraInfo videoExtraInfo, String str, String str2, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                str2 = "";
            }
            return videoExtraInfo.optString(str, str2);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: optString");
    }
}
