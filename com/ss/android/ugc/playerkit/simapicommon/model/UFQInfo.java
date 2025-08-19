package com.ss.android.ugc.playerkit.simapicommon.model;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public class UFQInfo implements Serializable {
    public final double mUFQEnh;
    public final double mUFQPlaybackOri;
    public final double mUFQPlaybackSR;
    public final double mUFQSrc;
    public final double mUFQTrans;

    public double getUFQEnh() {
        return this.mUFQEnh;
    }

    public double getUFQPlaybackOri() {
        return this.mUFQPlaybackOri;
    }

    public double getUFQPlaybackSR() {
        return this.mUFQPlaybackSR;
    }

    public double getUFQSrc() {
        return this.mUFQSrc;
    }

    public double getUFQTrans() {
        return this.mUFQTrans;
    }

    public UFQInfo() {
        this(null);
    }

    public Map<String, String> toMap() {
        HashMap map = new HashMap();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.mUFQSrc);
        sb.append("");
        map.put("ufq_src", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.mUFQEnh);
        sb2.append("");
        map.put("ufq_enh", StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(this.mUFQTrans);
        sb3.append("");
        map.put("ufq_trans", StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(this.mUFQPlaybackOri);
        sb4.append("");
        map.put("ufq_playback_ori", StringBuilderCache.release(sb4));
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(this.mUFQPlaybackSR);
        sb5.append("");
        map.put("ufq_playback_srv1", StringBuilderCache.release(sb5));
        return map;
    }

    public static UFQInfo fromJson(String str) {
        UFQInfo uFQInfo = new UFQInfo();
        if (!TextUtils.isEmpty(str)) {
            try {
                return new UFQInfo(new JSONObject(str));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.pla3.sim5.mo.uf", "fj", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return uFQInfo;
    }

    public UFQInfo(JSONObject jSONObject) {
        if (jSONObject == null) {
            this.mUFQSrc = -1.0d;
            this.mUFQEnh = -1.0d;
            this.mUFQTrans = -1.0d;
            this.mUFQPlaybackOri = -1.0d;
            this.mUFQPlaybackSR = -1.0d;
            return;
        }
        this.mUFQSrc = jSONObject.optDouble("src", 0.0d);
        this.mUFQEnh = jSONObject.optDouble("enh", 0.0d);
        this.mUFQTrans = jSONObject.optDouble("trans", 0.0d);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("playback");
        if (jSONObjectOptJSONObject != null) {
            this.mUFQPlaybackOri = jSONObjectOptJSONObject.optDouble("ori", 0.0d);
            this.mUFQPlaybackSR = jSONObjectOptJSONObject.optDouble("srv1", 0.0d);
        } else {
            this.mUFQPlaybackOri = -1.0d;
            this.mUFQPlaybackSR = -1.0d;
        }
    }
}
