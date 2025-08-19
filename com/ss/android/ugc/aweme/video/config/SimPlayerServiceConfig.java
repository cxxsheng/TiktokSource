package com.ss.android.ugc.aweme.video.config;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import com.bytedance.bpea.basics.Cert;
import com.ss.android.ugc.aweme.simkit.config.builder.PlayerType;
import com.ss.android.ugc.aweme.simkit.config.player.DefaultSimPlayerConfig;
import com.ss.android.ugc.aweme.simkit.config.player.DefaultSimPlayerExperiment;
import com.ss.android.ugc.playerkit.config.DefaultGlobalConfig;
import com.ss.android.ugc.playerkit.simapicommon.ComponentCommonConfig;
import com.ss.android.ugc.playerkit.simapicommon.IAppConfig;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public class SimPlayerServiceConfig extends ComponentCommonConfig {
    public ISimPlayerConfig LJ = new DefaultSimPlayerConfig();
    public final DefaultSimPlayerExperiment LJFF = new DefaultSimPlayerExperiment();

    public static Builder withBuilder() {
        return new Builder();
    }

    public static class Builder {
        public boolean LIZLLL;
        public final String LIZ = "";
        public final String LIZIZ = "";
        public final String LIZJ = "";
        public PlayerType LJ = PlayerType.TTPlayer;

        public SimPlayerServiceConfig build() {
            SimPlayerServiceConfig simPlayerServiceConfig = new SimPlayerServiceConfig();
            simPlayerServiceConfig.LIZIZ = new IAppConfig() { // from class: com.ss.android.ugc.aweme.video.config.SimPlayerServiceConfig.Builder.1
                @Override // com.ss.android.ugc.playerkit.simapicommon.IAppConfig
                public final /* synthetic */ Sensor createBpeaLightSensor(SensorManager sensorManager) {
                    return IAppConfig.CC.$default$createBpeaLightSensor(this, sensorManager);
                }

                @Override // com.ss.android.ugc.playerkit.simapicommon.IAppConfig
                public final /* synthetic */ String defaultHost() {
                    return IAppConfig.CC.$default$defaultHost(this);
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
                public final /* synthetic */ String getNetworkTypeDetail(Context context) {
                    return IAppConfig.CC.$default$getNetworkTypeDetail(this, context);
                }

                @Override // com.ss.android.ugc.playerkit.simapicommon.IAppConfig
                public final /* synthetic */ List redirectHosts() {
                    return IAppConfig.CC.$default$redirectHosts(this);
                }

                @Override // com.ss.android.ugc.playerkit.simapicommon.IAppConfig
                public final int getAppID() {
                    Builder.this.getClass();
                    return 0;
                }

                @Override // com.ss.android.ugc.playerkit.simapicommon.IAppConfig
                public final String getAppName() {
                    return Builder.this.LIZJ;
                }

                @Override // com.ss.android.ugc.playerkit.simapicommon.IAppConfig
                public final String getAppVersion() {
                    return Builder.this.LIZ;
                }

                @Override // com.ss.android.ugc.playerkit.simapicommon.IAppConfig
                public final String getChannel() {
                    return Builder.this.LIZIZ;
                }

                @Override // com.ss.android.ugc.playerkit.simapicommon.IAppConfig
                public final boolean isDebug() {
                    return Builder.this.LIZLLL;
                }
            };
            simPlayerServiceConfig.LIZLLL = new DefaultGlobalConfig() { // from class: com.ss.android.ugc.aweme.video.config.SimPlayerServiceConfig.Builder.2
                @Override // com.ss.android.ugc.playerkit.config.DefaultGlobalConfig, com.ss.android.ugc.playerkit.model.PlayerGlobalConfig
                public final int getPreloadType() {
                    if (Builder.this.LJ == PlayerType.ExoPlayer) {
                        return 0;
                    }
                    return 2;
                }
            };
            simPlayerServiceConfig.LJ = new DefaultSimPlayerConfig(this.LJ) { // from class: com.ss.android.ugc.aweme.video.config.SimPlayerServiceConfig.Builder.3
                @Override // com.ss.android.ugc.aweme.simkit.config.player.DefaultSimPlayerConfig, com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
                public final void recordMiscLog(Context context, String str, JSONObject jSONObject) {
                    Builder.this.getClass();
                }
            };
            return simPlayerServiceConfig;
        }

        public Builder setDebug(boolean z) {
            this.LIZLLL = z;
            return this;
        }

        public Builder setPlayerType(PlayerType playerType) {
            this.LJ = playerType;
            return this;
        }
    }
}
