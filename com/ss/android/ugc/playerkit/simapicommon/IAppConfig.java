package com.ss.android.ugc.playerkit.simapicommon;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import com.bytedance.bpea.basics.Cert;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes36.dex */
public interface IAppConfig {
    public static final IAppConfig DEF = new IAppConfig() { // from class: com.ss.android.ugc.playerkit.simapicommon.IAppConfig.1
        @Override // com.ss.android.ugc.playerkit.simapicommon.IAppConfig
        public final /* synthetic */ Sensor createBpeaLightSensor(SensorManager sensorManager) {
            return CC.$default$createBpeaLightSensor(this, sensorManager);
        }

        @Override // com.ss.android.ugc.playerkit.simapicommon.IAppConfig
        public final /* synthetic */ String defaultHost() {
            return CC.$default$defaultHost(this);
        }

        @Override // com.ss.android.ugc.playerkit.simapicommon.IAppConfig
        public final /* synthetic */ int getAppID() {
            return CC.$default$getAppID(this);
        }

        @Override // com.ss.android.ugc.playerkit.simapicommon.IAppConfig
        public final /* synthetic */ String getAppName() {
            return CC.$default$getAppName(this);
        }

        @Override // com.ss.android.ugc.playerkit.simapicommon.IAppConfig
        public final /* synthetic */ String getAppVersion() {
            return CC.$default$getAppVersion(this);
        }

        @Override // com.ss.android.ugc.playerkit.simapicommon.IAppConfig
        public final /* synthetic */ String getChannel() {
            return CC.$default$getChannel(this);
        }

        @Override // com.ss.android.ugc.playerkit.simapicommon.IAppConfig
        public final /* synthetic */ float getDeviceScore() {
            return CC.$default$getDeviceScore(this);
        }

        @Override // com.ss.android.ugc.playerkit.simapicommon.IAppConfig
        public final /* synthetic */ Cert getLightSensorCert(boolean z) {
            return CC.$default$getLightSensorCert(this, z);
        }

        @Override // com.ss.android.ugc.playerkit.simapicommon.IAppConfig
        public final /* synthetic */ String getNetworkTypeDetail(Context context) {
            return CC.$default$getNetworkTypeDetail(this, context);
        }

        @Override // com.ss.android.ugc.playerkit.simapicommon.IAppConfig
        public final /* synthetic */ boolean isDebug() {
            return CC.$default$isDebug(this);
        }

        @Override // com.ss.android.ugc.playerkit.simapicommon.IAppConfig
        public final /* synthetic */ List redirectHosts() {
            return CC.$default$redirectHosts(this);
        }
    };

    Sensor createBpeaLightSensor(SensorManager sensorManager);

    String defaultHost();

    int getAppID();

    String getAppName();

    String getAppVersion();

    String getChannel();

    float getDeviceScore();

    Cert getLightSensorCert(boolean z);

    String getNetworkTypeDetail(Context context);

    boolean isDebug();

    List<String> redirectHosts();

    /* renamed from: com.ss.android.ugc.playerkit.simapicommon.IAppConfig$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static Sensor $default$createBpeaLightSensor(IAppConfig iAppConfig, SensorManager sensorManager) {
            return null;
        }

        public static String $default$defaultHost(IAppConfig iAppConfig) {
            return "";
        }

        public static int $default$getAppID(IAppConfig iAppConfig) {
            return 0;
        }

        public static String $default$getAppName(IAppConfig iAppConfig) {
            return "";
        }

        public static String $default$getAppVersion(IAppConfig iAppConfig) {
            return null;
        }

        public static String $default$getChannel(IAppConfig iAppConfig) {
            return "";
        }

        public static float $default$getDeviceScore(IAppConfig iAppConfig) {
            return -1.0f;
        }

        public static Cert $default$getLightSensorCert(IAppConfig iAppConfig, boolean z) {
            return null;
        }

        public static String $default$getNetworkTypeDetail(IAppConfig iAppConfig, Context context) {
            return "";
        }

        public static boolean $default$isDebug(IAppConfig iAppConfig) {
            return false;
        }

        public static List $default$redirectHosts(IAppConfig iAppConfig) {
            return new ArrayList();
        }
    }
}
