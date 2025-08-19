package com.ss.android.ugc.playerkit.simapicommon;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import com.bytedance.bpea.basics.Cert;
import com.ss.android.ugc.playerkit.config.DefaultGlobalConfig;
import com.ss.android.ugc.playerkit.exp.PlayerSettingService;
import com.ss.android.ugc.playerkit.model.PlayerGlobalConfig;
import com.ss.android.ugc.playerkit.simapicommon.IAppConfig;
import com.ss.android.ugc.playerkit.simapicommon.reporter.IALog;
import com.ss.android.ugc.playerkit.simapicommon.reporter.IEvent;
import com.ss.android.ugc.playerkit.simapicommon.reporter.IMonitor;
import com.ss.android.ugc.playerkit.simapicommon.reporter.IReporter;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public class ComponentCommonConfig {
    public IReporter LIZ = new IReporter() { // from class: com.ss.android.ugc.playerkit.simapicommon.ComponentCommonConfig.1
        @Override // com.ss.android.ugc.playerkit.simapicommon.reporter.IALog
        public final /* synthetic */ void d(String str) {
            IALog.CC.$default$d(this, str);
        }

        @Override // com.ss.android.ugc.playerkit.simapicommon.reporter.IALog
        public final /* synthetic */ void d(String str, JSONObject jSONObject) {
            IALog.CC.$default$d(this, str, jSONObject);
        }

        @Override // com.ss.android.ugc.playerkit.simapicommon.reporter.IALog
        public final /* synthetic */ void e(String str, String str2) {
            IALog.CC.$default$e(this, str, str2);
        }

        @Override // com.ss.android.ugc.playerkit.simapicommon.reporter.IALog
        public final /* synthetic */ void e(String str, JSONObject jSONObject) {
            IALog.CC.$default$e(this, str, jSONObject);
        }

        @Override // com.ss.android.ugc.playerkit.simapicommon.reporter.IMonitor
        public final /* synthetic */ void ensureNotReachHere(Throwable th) {
            IMonitor.CC.$default$ensureNotReachHere(this, th);
        }

        @Override // com.ss.android.ugc.playerkit.simapicommon.reporter.IMonitor
        public final /* synthetic */ void ensureNotReachHere(Throwable th, String str) {
            IMonitor.CC.$default$ensureNotReachHere(this, th, str);
        }

        @Override // com.ss.android.ugc.playerkit.simapicommon.reporter.IALog
        public final /* synthetic */ void i(String str, JSONObject jSONObject) {
            IALog.CC.$default$i(this, str, jSONObject);
        }

        @Override // com.ss.android.ugc.playerkit.simapicommon.reporter.IALog
        public final /* synthetic */ boolean isEnabled() {
            return IALog.CC.$default$isEnabled(this);
        }

        @Override // com.ss.android.ugc.playerkit.simapicommon.reporter.IMonitor
        public final /* synthetic */ void monitorCommonLog(String str, String str2, JSONObject jSONObject) {
            IMonitor.CC.$default$monitorCommonLog(this, str, str2, jSONObject);
        }

        @Override // com.ss.android.ugc.playerkit.simapicommon.reporter.IMonitor
        public final /* synthetic */ void monitorCommonLog(String str, JSONObject jSONObject) {
            IMonitor.CC.$default$monitorCommonLog(this, str, jSONObject);
        }

        @Override // com.ss.android.ugc.playerkit.simapicommon.reporter.IMonitor
        public final /* synthetic */ void monitorEvent(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
            IMonitor.CC.$default$monitorEvent(this, str, jSONObject, jSONObject2, jSONObject3);
        }

        @Override // com.ss.android.ugc.playerkit.simapicommon.reporter.IMonitor
        public final /* synthetic */ void monitorStatusRate(String str, int i, JSONObject jSONObject) {
            IMonitor.CC.$default$monitorStatusRate(this, str, i, jSONObject);
        }

        @Override // com.ss.android.ugc.playerkit.simapicommon.reporter.IEvent
        public final /* synthetic */ void onEvent(String str, String str2, long j) {
            IEvent.CC.$default$onEvent(this, str, str2, j);
        }

        @Override // com.ss.android.ugc.playerkit.simapicommon.reporter.IEvent
        public final /* synthetic */ void onEvent(String str, String str2, String str3) {
            IEvent.CC.$default$onEvent(this, str, str2, str3);
        }

        @Override // com.ss.android.ugc.playerkit.simapicommon.reporter.IEvent
        public final /* synthetic */ void onEvent(String str, JSONObject jSONObject) {
            IEvent.CC.$default$onEvent(this, str, jSONObject);
        }

        @Override // com.ss.android.ugc.playerkit.simapicommon.reporter.IReporter
        public final /* synthetic */ void recordMiscLog(Context context, String str, JSONObject jSONObject) {
            IReporter.CC.$default$recordMiscLog(this, context, str, jSONObject);
        }

        @Override // com.ss.android.ugc.playerkit.simapicommon.reporter.IALog
        public final /* synthetic */ void v(String str, JSONObject jSONObject) {
            IALog.CC.$default$v(this, str, jSONObject);
        }

        @Override // com.ss.android.ugc.playerkit.simapicommon.reporter.IALog
        public final /* synthetic */ void w(String str, JSONObject jSONObject) {
            IALog.CC.$default$w(this, str, jSONObject);
        }
    };
    public IAppConfig LIZIZ = new IAppConfig() { // from class: com.ss.android.ugc.playerkit.simapicommon.ComponentCommonConfig.2
        @Override // com.ss.android.ugc.playerkit.simapicommon.IAppConfig
        public final /* synthetic */ Sensor createBpeaLightSensor(SensorManager sensorManager) {
            return IAppConfig.CC.$default$createBpeaLightSensor(this, sensorManager);
        }

        @Override // com.ss.android.ugc.playerkit.simapicommon.IAppConfig
        public final /* synthetic */ String defaultHost() {
            return IAppConfig.CC.$default$defaultHost(this);
        }

        @Override // com.ss.android.ugc.playerkit.simapicommon.IAppConfig
        public final /* synthetic */ int getAppID() {
            return IAppConfig.CC.$default$getAppID(this);
        }

        @Override // com.ss.android.ugc.playerkit.simapicommon.IAppConfig
        public final /* synthetic */ String getAppName() {
            return IAppConfig.CC.$default$getAppName(this);
        }

        @Override // com.ss.android.ugc.playerkit.simapicommon.IAppConfig
        public final /* synthetic */ String getAppVersion() {
            return IAppConfig.CC.$default$getAppVersion(this);
        }

        @Override // com.ss.android.ugc.playerkit.simapicommon.IAppConfig
        public final /* synthetic */ String getChannel() {
            return IAppConfig.CC.$default$getChannel(this);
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
        public final /* synthetic */ boolean isDebug() {
            return IAppConfig.CC.$default$isDebug(this);
        }

        @Override // com.ss.android.ugc.playerkit.simapicommon.IAppConfig
        public final /* synthetic */ List redirectHosts() {
            return IAppConfig.CC.$default$redirectHosts(this);
        }
    };
    public final PlayerSettingService LIZJ = new PlayerSettingService();
    public PlayerGlobalConfig LIZLLL = new DefaultGlobalConfig();
}
