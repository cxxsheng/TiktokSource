package com.ss.android.ugc.aweme.video.simcommon;

import X.C2177091A2e;
import X.C814190Vq2;
import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.device.info.SensorEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.portrait.api.PortraitCenterService;
import com.ss.android.portrait.api.PortraitType;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.simapicommon.IAppConfig;
import java.util.List;

/* loaded from: classes36.dex */
public class SimAppConfig implements IAppConfig {
    @Override // com.ss.android.ugc.playerkit.simapicommon.IAppConfig
    public String defaultHost() {
        return "i.snssdk.com";
    }

    @Override // com.ss.android.ugc.playerkit.simapicommon.IAppConfig
    public final /* synthetic */ Cert getLightSensorCert(boolean z) {
        return IAppConfig.CC.$default$getLightSensorCert(this, z);
    }

    @Override // com.ss.android.ugc.playerkit.simapicommon.IAppConfig
    public boolean isDebug() {
        return false;
    }

    @Override // com.ss.android.ugc.playerkit.simapicommon.IAppConfig
    public int getAppID() {
        return AppContextManager.INSTANCE.getAppId();
    }

    @Override // com.ss.android.ugc.playerkit.simapicommon.IAppConfig
    public String getAppName() {
        return AppContextManager.INSTANCE.getAppName();
    }

    @Override // com.ss.android.ugc.playerkit.simapicommon.IAppConfig
    public String getAppVersion() {
        return AppContextManager.INSTANCE.getVersionName();
    }

    @Override // com.ss.android.ugc.playerkit.simapicommon.IAppConfig
    public String getChannel() {
        return AppContextManager.INSTANCE.getChannel();
    }

    @Override // com.ss.android.ugc.playerkit.simapicommon.IAppConfig
    public List<String> redirectHosts() {
        List<String> list = C814190Vq2.LIZ;
        return C814190Vq2.LIZ;
    }

    @Override // com.ss.android.ugc.playerkit.simapicommon.IAppConfig
    public float getDeviceScore() {
        try {
            return PortraitCenterService.LJIIJJI().LJII("play.startup_portraits", "device_score_raw", -1.0f, PortraitType.USER, null);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.vi.sim24.SimAppConfig", "getDeviceScore", "java/lang/Throwable", ProfileManager.VERSION);
            return -1.0f;
        }
    }

    @Override // com.ss.android.ugc.playerkit.simapicommon.IAppConfig
    public Sensor createBpeaLightSensor(SensorManager sensorManager) {
        return SensorEntry.Companion.getDefaultSensor(sensorManager, 5, TokenCert.with("bpea-player_play_video_light_sensor"));
    }

    @Override // com.ss.android.ugc.playerkit.simapicommon.IAppConfig
    public String getNetworkTypeDetail(Context context) {
        if (PlayerSettingCenter.INSTANCE.getEnableNetworkTypeFast()) {
            return getNetworkAccessType(NetworkUtils.getNetworkTypeFast(context));
        }
        return com.ss.android.common.util.NetworkUtils.getNetworkAccessTypeWithCert(AppContextManager.INSTANCE.getApplicationContext(), TokenCert.with("bpea-player_report_net_type"));
    }

    private String getNetworkAccessType(NetworkUtils.NetworkType networkType) {
        try {
            switch (C2177091A2e.LIZ[networkType.ordinal()]) {
            }
            return "";
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.sim24.SimAppConfig", "gnetacc2ty", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }
}
