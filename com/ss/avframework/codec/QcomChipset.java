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
public class QcomChipset extends Chipset {
    public final String TAG = "QcomClip";

    @Override // com.ss.avframework.codec.Chipset
    public void setupQPConfig(MediaFormat mediaFormat, String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (mediaFormat != null && str != null) {
                JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "qcom");
                try {
                    if (JSONObjectProtectorUtils.getInt(jSONObject2, "qp_i_min") >= 1 && JSONObjectProtectorUtils.getInt(jSONObject2, "qp_i_max") <= 51 && JSONObjectProtectorUtils.getInt(jSONObject2, "qp_b_min") >= 1 && JSONObjectProtectorUtils.getInt(jSONObject2, "qp_b_max") <= 51 && JSONObjectProtectorUtils.getInt(jSONObject2, "qp_p_min") >= 1 && JSONObjectProtectorUtils.getInt(jSONObject2, "qp_p_max") <= 51) {
                        if (JSONObjectProtectorUtils.getInt(jSONObject2, "qp_i_max") >= JSONObjectProtectorUtils.getInt(jSONObject2, "qp_i_min") && JSONObjectProtectorUtils.getInt(jSONObject2, "qp_b_max") >= JSONObjectProtectorUtils.getInt(jSONObject2, "qp_b_min") && JSONObjectProtectorUtils.getInt(jSONObject2, "qp_p_max") >= JSONObjectProtectorUtils.getInt(jSONObject2, "qp_p_min")) {
                            try {
                                if (Build.VERSION.SDK_INT < 31) {
                                    mediaFormat.setInteger("vendor.qti-ext-enc-qp-range.qp-i-min", JSONObjectProtectorUtils.getInt(jSONObject2, "qp_i_min"));
                                    mediaFormat.setInteger("vendor.qti-ext-enc-qp-range.qp-i-max", JSONObjectProtectorUtils.getInt(jSONObject2, "qp_i_max"));
                                    mediaFormat.setInteger("vendor.qti-ext-enc-qp-range.qp-b-min", JSONObjectProtectorUtils.getInt(jSONObject2, "qp_b_min"));
                                    mediaFormat.setInteger("vendor.qti-ext-enc-qp-range.qp-b-max", JSONObjectProtectorUtils.getInt(jSONObject2, "qp_b_max"));
                                    mediaFormat.setInteger("vendor.qti-ext-enc-qp-range.qp-p-min", JSONObjectProtectorUtils.getInt(jSONObject2, "qp_p_min"));
                                    mediaFormat.setInteger("vendor.qti-ext-enc-qp-range.qp-p-max", JSONObjectProtectorUtils.getInt(jSONObject2, "qp_p_max"));
                                } else {
                                    mediaFormat.setInteger("video-qp-i-min", JSONObjectProtectorUtils.getInt(jSONObject2, "qp_i_min"));
                                    mediaFormat.setInteger("video-qp-i-max", JSONObjectProtectorUtils.getInt(jSONObject2, "qp_i_max"));
                                    mediaFormat.setInteger("video-qp-b-min", JSONObjectProtectorUtils.getInt(jSONObject2, "qp_b_min"));
                                    mediaFormat.setInteger("video-qp-b-max", JSONObjectProtectorUtils.getInt(jSONObject2, "qp_b_max"));
                                    mediaFormat.setInteger("video-qp-p-min", JSONObjectProtectorUtils.getInt(jSONObject2, "qp_p_min"));
                                    mediaFormat.setInteger("video-qp-p-max", JSONObjectProtectorUtils.getInt(jSONObject2, "qp_p_max"));
                                    mediaFormat.setInteger("vendor.qti-ext-enc-qp-range.qp-i-min", JSONObjectProtectorUtils.getInt(jSONObject2, "qp_i_min"));
                                    mediaFormat.setInteger("vendor.qti-ext-enc-qp-range.qp-i-max", JSONObjectProtectorUtils.getInt(jSONObject2, "qp_i_max"));
                                    mediaFormat.setInteger("vendor.qti-ext-enc-qp-range.qp-b-min", JSONObjectProtectorUtils.getInt(jSONObject2, "qp_b_min"));
                                    mediaFormat.setInteger("vendor.qti-ext-enc-qp-range.qp-b-max", JSONObjectProtectorUtils.getInt(jSONObject2, "qp_b_max"));
                                    mediaFormat.setInteger("vendor.qti-ext-enc-qp-range.qp-p-min", JSONObjectProtectorUtils.getInt(jSONObject2, "qp_p_min"));
                                    mediaFormat.setInteger("vendor.qti-ext-enc-qp-range.qp-p-max", JSONObjectProtectorUtils.getInt(jSONObject2, "qp_p_max"));
                                }
                                AVLog.ioi("QcomClip", "set up qp config success. cfg:" + jSONObject2);
                                return;
                            } catch (JSONException e) {
                                e = e;
                                CatcherTrace.reportThrowable(e, "c.s.av.cod1.QcomChipset", "setupQPConfig", "org/json/JSONException", ProfileManager.VERSION);
                                AVLog.logKibana(6, "QcomClip", "setup encode qp config error. qpCfg:" + str, e);
                                return;
                            }
                        }
                        AVLog.ioe("QcomClip", "setup qp range error. qp range should be qp_max >= qp_min");
                        return;
                    }
                    AVLog.ioe("QcomClip", "setup qp range error. qp range should be in [0,51]");
                } catch (JSONException e2) {
                    e = e2;
                }
            }
        } catch (JSONException e3) {
            e = e3;
        }
    }
}
