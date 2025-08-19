package com.ss.android.ugc.aweme.simkit.config.common;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import com.bytedance.bpea.basics.Cert;
import com.ss.android.ugc.playerkit.simapicommon.IAppConfig;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes36.dex */
public class DefaultAppConfig implements IAppConfig {
    @Override // com.ss.android.ugc.playerkit.simapicommon.IAppConfig
    public final /* synthetic */ Sensor createBpeaLightSensor(SensorManager sensorManager) {
        return IAppConfig.CC.$default$createBpeaLightSensor(this, sensorManager);
    }

    @Override // com.ss.android.ugc.playerkit.simapicommon.IAppConfig
    public final String defaultHost() {
        return "";
    }

    @Override // com.ss.android.ugc.playerkit.simapicommon.IAppConfig
    public final int getAppID() {
        return 0;
    }

    @Override // com.ss.android.ugc.playerkit.simapicommon.IAppConfig
    public final String getAppName() {
        return "";
    }

    @Override // com.ss.android.ugc.playerkit.simapicommon.IAppConfig
    public final String getAppVersion() {
        return null;
    }

    @Override // com.ss.android.ugc.playerkit.simapicommon.IAppConfig
    public final String getChannel() {
        return "";
    }

    @Override // com.ss.android.ugc.playerkit.simapicommon.IAppConfig
    public final /* synthetic */ float getDeviceScore() {
        return IAppConfig.CC.$default$getDeviceScore(this);
    }

    @Override // com.ss.android.ugc.playerkit.simapicommon.IAppConfig
    public final /* synthetic */ Cert getLightSensorCert(boolean z) {
        return IAppConfig.CC.$default$getLightSensorCert(this, z);
    }

    @Override // com.ss.android.ugc.playerkit.simapicommon.IAppConfig
    public final String getNetworkTypeDetail(Context context) {
        return null;
    }

    @Override // com.ss.android.ugc.playerkit.simapicommon.IAppConfig
    public final boolean isDebug() {
        return false;
    }

    @Override // com.ss.android.ugc.playerkit.simapicommon.IAppConfig
    public final List<String> redirectHosts() {
        return new ArrayList();
    }
}
