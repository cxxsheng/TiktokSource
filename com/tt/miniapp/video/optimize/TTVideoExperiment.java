package com.tt.miniapp.video.optimize;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class TTVideoExperiment {
    public static final TTVideoExperiment INSTANCE = new TTVideoExperiment();
    public static final JSONObject jsonExperiment;

    public final boolean enableCodecPool() {
        JSONObject jSONObject = jsonExperiment;
        if (jSONObject == null || jSONObject.optInt("enable_codec_pool", 0) != 1) {
            return false;
        }
        return true;
    }

    public final boolean enableCreateAudioTraceEarly() {
        JSONObject jSONObject = jsonExperiment;
        if (jSONObject == null || jSONObject.optInt("enable_create_audiotrace_early", 0) != 1) {
            return false;
        }
        return true;
    }

    public final boolean enableGetCodecCount() {
        JSONObject jSONObject = jsonExperiment;
        if (jSONObject == null || jSONObject.optInt("enable_get_codec_count", 0) != 1) {
            return false;
        }
        return true;
    }

    public final boolean enablePreConnect() {
        JSONObject jSONObject = jsonExperiment;
        if (jSONObject == null || jSONObject.optInt("enable_preconnect", 0) != 1) {
            return false;
        }
        return true;
    }

    public final boolean enablePrivCodecName() {
        JSONObject jSONObject = jsonExperiment;
        if (jSONObject == null || jSONObject.optInt("enable_priv_codec_name", 0) != 1) {
            return false;
        }
        return true;
    }

    public final boolean enablePts() {
        JSONObject jSONObject = jsonExperiment;
        if (jSONObject == null || jSONObject.optInt("enable_pts", 0) != 1) {
            return false;
        }
        return true;
    }

    public final boolean enableSocketReuse() {
        JSONObject jSONObject = jsonExperiment;
        if (jSONObject == null || jSONObject.optInt("enable_socket_reuse", 0) != 1) {
            return false;
        }
        return true;
    }

    static {
        JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_video_experiment");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("jsonExperiment = ");
        sb.append(settingJson);
        BdpLogger.i("TTVideoExperiment", StringBuilderCache.release(sb));
        jsonExperiment = settingJson;
    }
}
