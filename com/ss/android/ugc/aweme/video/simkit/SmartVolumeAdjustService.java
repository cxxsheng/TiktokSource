package com.ss.android.ugc.aweme.video.simkit;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.player.sdk.api.ISmartVolumeAdjustService;
import com.ss.android.ugc.aweme.video.experiment.EnableSmartAudioVolumeAdjusterExp;
import com.ss.android.ugc.aweme.video.experiment.EnableSmartVolumeBalanceLoudnessExp;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import java.util.Map;

/* loaded from: classes36.dex */
public class SmartVolumeAdjustService implements ISmartVolumeAdjustService {
    public SmartService service;

    private void checkInit() {
        if (this.service == null) {
            if (((Boolean) EnableSmartAudioVolumeAdjusterExp.LIZ.getValue()).booleanValue()) {
                this.service = SmartServiceManager.LIZJ().getService("smart_audio_volume_adjuster");
            } else {
                this.service = SmartServiceManager.LIZJ().getService("smart_volume_adjustment");
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.ISmartVolumeAdjustService
    public Float getTargetLoudnessBySmart(String str, String str2, String str3) {
        boolean z;
        Map<String, Object> map;
        checkInit();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getTargetLoudness ");
        sb.append(str);
        sb.append(" SmartService ");
        sb.append(this.service);
        sb.append(" enable ");
        SmartService smartService = this.service;
        boolean z2 = true;
        if (smartService != null && smartService.enable()) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        StringBuilderCache.release(sb);
        SmartService smartService2 = this.service;
        if (smartService2 == null || !smartService2.enable() || !((Boolean) EnableSmartVolumeBalanceLoudnessExp.LIZ.getValue()).booleanValue()) {
            return null;
        }
        SmartInputData smartInputData = new SmartInputData();
        smartInputData.importantMap().put("target_aid", str);
        smartInputData.importantMap().put("video_type", str2);
        smartInputData.importantMap().put("moment", str3);
        SmartOutputData smartOutputDataRunSync = this.service.runSync(smartInputData);
        if (smartOutputDataRunSync != null) {
            map = smartOutputDataRunSync.LIZLLL;
        } else {
            map = null;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getTargetLoudness ");
        sb2.append(str);
        sb2.append(" SmartService enable result ");
        sb2.append(smartOutputDataRunSync);
        sb2.append(" success ");
        if (smartOutputDataRunSync == null || !smartOutputDataRunSync.success()) {
            z2 = false;
        }
        sb2.append(z2);
        StringBuilderCache.release(sb2);
        if (smartOutputDataRunSync == null || !smartOutputDataRunSync.success() || map == null || !(map.get("success") instanceof Boolean) || !((Boolean) map.get("success")).booleanValue()) {
            return null;
        }
        Object obj = map.get("lufs");
        if (obj instanceof Double) {
            return Float.valueOf(((Double) obj).floatValue());
        }
        if (obj instanceof Float) {
            return (Float) obj;
        }
        if (!(obj instanceof Integer)) {
            return null;
        }
        return Float.valueOf(((Integer) obj).floatValue());
    }
}
