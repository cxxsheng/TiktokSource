package com.ss.avframework.codec;

import android.media.MediaFormat;
import android.os.Build;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.avframework.utils.AVLog;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class MTKChipset extends Chipset {
    public final String TAG = "MTKClip";

    @Override // com.ss.avframework.codec.Chipset
    public void setupQPConfig(MediaFormat mediaFormat, String str) {
        try {
            JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(new JSONObject(str), "mtk");
            if (JSONObjectProtectorUtils.getInt(jSONObject, "qp_i_min") >= 0 && JSONObjectProtectorUtils.getInt(jSONObject, "qp_i_max") <= 51 && JSONObjectProtectorUtils.getInt(jSONObject, "qp_b_min") >= 0 && JSONObjectProtectorUtils.getInt(jSONObject, "qp_b_max") <= 51 && JSONObjectProtectorUtils.getInt(jSONObject, "qp_p_min") >= 0 && JSONObjectProtectorUtils.getInt(jSONObject, "qp_p_max") <= 51) {
                if (JSONObjectProtectorUtils.getInt(jSONObject, "qp_i_max") >= JSONObjectProtectorUtils.getInt(jSONObject, "qp_i_min") && JSONObjectProtectorUtils.getInt(jSONObject, "qp_b_max") >= JSONObjectProtectorUtils.getInt(jSONObject, "qp_b_min") && JSONObjectProtectorUtils.getInt(jSONObject, "qp_p_max") >= JSONObjectProtectorUtils.getInt(jSONObject, "qp_p_min")) {
                    if (Build.VERSION.SDK_INT >= 31) {
                        mediaFormat.setInteger("video-qp-i-min", JSONObjectProtectorUtils.getInt(jSONObject, "qp_i_min"));
                        mediaFormat.setInteger("video-qp-i-max", JSONObjectProtectorUtils.getInt(jSONObject, "qp_i_max"));
                        mediaFormat.setInteger("video-qp-b-min", JSONObjectProtectorUtils.getInt(jSONObject, "qp_b_min"));
                        mediaFormat.setInteger("video-qp-b-max", JSONObjectProtectorUtils.getInt(jSONObject, "qp_b_max"));
                        mediaFormat.setInteger("video-qp-p-min", JSONObjectProtectorUtils.getInt(jSONObject, "qp_p_min"));
                        mediaFormat.setInteger("video-qp-p-max", JSONObjectProtectorUtils.getInt(jSONObject, "qp_p_max"));
                        AVLog.ioi("MTKClip", "set up qp config success. cfg:" + jSONObject);
                        return;
                    }
                    return;
                }
                AVLog.ioe("MTKClip", "setup qp range error. qp range should be qp_max >= qp_min");
                return;
            }
            AVLog.ioe("MTKClip", "setup qp range error. qp range should be in [0,51]");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.av.cod1.MTKChipset", "setupQPConfig", "org/json/JSONException", ProfileManager.VERSION);
            AVLog.logKibana(6, "MTKClip", "setup encode qp config error. qpCfg:" + str, e);
        }
    }
}
