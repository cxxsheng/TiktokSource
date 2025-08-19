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
public class HisiChipset extends Chipset {
    public final String TAG = "HisiClip";

    @Override // com.ss.avframework.codec.Chipset
    public void setupQPConfig(MediaFormat mediaFormat, String str) {
        try {
            JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(new JSONObject(str), "hisi");
            if (JSONObjectProtectorUtils.getInt(jSONObject, "qp_min") >= 0 && JSONObjectProtectorUtils.getInt(jSONObject, "qp_max") <= 51) {
                if (JSONObjectProtectorUtils.getInt(jSONObject, "qp_max") - JSONObjectProtectorUtils.getInt(jSONObject, "qp_min") <= 6) {
                    AVLog.ioe("HisiClip", "setup qp range error. qp range max - min <= 6");
                    return;
                }
                if (Build.VERSION.SDK_INT < 31) {
                    mediaFormat.setInteger("vendor.hisi.hisi-ext-codec-qp-regulation-supported", 1);
                    mediaFormat.setInteger("vendor.hisi.hisi-ext-codec-min-qp", JSONObjectProtectorUtils.getInt(jSONObject, "qp_min"));
                    mediaFormat.setInteger("vendor.hisi.hisi-ext-codec-max-qp", JSONObjectProtectorUtils.getInt(jSONObject, "qp_max"));
                } else {
                    mediaFormat.setInteger("vendor.hisi.hisi-ext-codec-qp-regulation-supported", 1);
                    mediaFormat.setInteger("video-qp-min", JSONObjectProtectorUtils.getInt(jSONObject, "qp_min"));
                    mediaFormat.setInteger("video-qp-max", JSONObjectProtectorUtils.getInt(jSONObject, "qp_max"));
                    mediaFormat.setInteger("vendor.hisi.hisi-ext-codec-min-qp", JSONObjectProtectorUtils.getInt(jSONObject, "qp_min"));
                    mediaFormat.setInteger("vendor.hisi.hisi-ext-codec-max-qp", JSONObjectProtectorUtils.getInt(jSONObject, "qp_max"));
                }
                AVLog.ioi("HisiClip", "set up qp config success. cfg:" + jSONObject);
                return;
            }
            AVLog.ioe("HisiClip", "setup qp range error. qp range should be in [0,51]");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.av.cod1.HisiChipset", "setupQPConfig", "org/json/JSONException", ProfileManager.VERSION);
            AVLog.logKibana(6, "HisiClip", "setup encode qp config error. qpCfg:" + str, e);
        }
    }
}
