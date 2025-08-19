package com.bytedance.bdp.appbase.settings;

import android.os.Build;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes4.dex */
public class SettingsRequest {
    public String appId;
    public String appName;
    public int bdpVersionCode;
    public String callerName;
    public String channel;
    public String ctxInfo;
    public String deviceBrand;
    public String deviceId;
    public String devicePlatform;
    public String deviceType;
    public boolean dyeTagType;
    public String installId;
    public String isAndroidPad;
    public int osApi;
    public String osVersion;
    public String pluginVersion;
    public Map<String, String> queryParams;
    public long settingsTime;
    public String settingsUrl;
    public String updateVersionCode;
    public String versionCode;
    public String versionName;

    public static class Builder {
        public String appId;
        public String appName;
        public int bdpVersionCode;
        public String channel;
        public String ctxInfo;
        public String deviceId;
        public String devicePlatform;
        public boolean dyeTagType;
        public String installId;
        public String isAndroidPad;
        public int osApi;
        public String osVersion;
        public String pluginVersion;
        public Map<String, String> queryParams;
        public long settingsTime;
        public String updateVersionCode;
        public String versionCode;
        public String versionName;
        public String settingsUrl = "https://ib.snssdk.com/service/settings/v3/";
        public String callerName = "iron_man";
        public String deviceType = Build.MODEL;
        public String deviceBrand = Build.BRAND;

        public String getAppId() {
            return this.appId;
        }

        public String getAppName() {
            return this.appName;
        }

        public String getCallerName() {
            return this.callerName;
        }

        public String getCtxInfo() {
            return this.ctxInfo;
        }

        public String getDeviceBrand() {
            return this.deviceBrand;
        }

        public String getDeviceId() {
            return this.deviceId;
        }

        public String getDevicePlatform() {
            return this.devicePlatform;
        }

        public String getDeviceType() {
            return this.deviceType;
        }

        public boolean getDyeTagType() {
            return this.dyeTagType;
        }

        public String getIsAndroidPad() {
            return this.isAndroidPad;
        }

        public String getPluginVersion() {
            return this.pluginVersion;
        }

        public Map<String, String> getQueryParams() {
            return this.queryParams;
        }

        public long getSettingsTime() {
            return this.settingsTime;
        }

        public String getSettingsUrl() {
            return this.settingsUrl;
        }

        public String getVersionCode() {
            return this.versionCode;
        }

        public Builder() {
            String str;
            BdpInfoService bdpInfoService = (BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class);
            if (bdpInfoService == null) {
                return;
            }
            this.pluginVersion = bdpInfoService.getHostInfo().getPluginVersion();
            this.appId = bdpInfoService.getHostInfo().getAppId();
            this.appName = bdpInfoService.getHostInfo().getAppName();
            this.versionCode = bdpInfoService.getHostInfo().getVersionCode();
            this.devicePlatform = bdpInfoService.getHostInfo().getDevicePlatform();
            this.deviceId = bdpInfoService.getHostInfo().getDeviceId("");
            this.bdpVersionCode = BdpManager.getInst().getSDKInfo().getBdpSDKVersionCode();
            if (bdpInfoService.isAndroidPad()) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            this.isAndroidPad = str;
        }

        public SettingsRequest build() {
            SettingsRequest settingsRequest = new SettingsRequest();
            settingsRequest.settingsUrl = this.settingsUrl;
            settingsRequest.callerName = this.callerName;
            settingsRequest.pluginVersion = this.pluginVersion;
            settingsRequest.appId = this.appId;
            settingsRequest.appName = this.appName;
            settingsRequest.versionCode = this.versionCode;
            settingsRequest.devicePlatform = this.devicePlatform;
            settingsRequest.deviceType = this.deviceType;
            settingsRequest.deviceBrand = this.deviceBrand;
            settingsRequest.deviceId = this.deviceId;
            settingsRequest.bdpVersionCode = this.bdpVersionCode;
            settingsRequest.ctxInfo = this.ctxInfo;
            settingsRequest.settingsTime = this.settingsTime;
            settingsRequest.osVersion = this.osVersion;
            settingsRequest.osApi = this.osApi;
            settingsRequest.channel = this.channel;
            settingsRequest.queryParams = this.queryParams;
            settingsRequest.updateVersionCode = this.updateVersionCode;
            settingsRequest.versionName = this.versionName;
            settingsRequest.installId = this.installId;
            settingsRequest.dyeTagType = this.dyeTagType;
            settingsRequest.isAndroidPad = this.isAndroidPad;
            return settingsRequest;
        }

        public Builder setAppId(String str) {
            this.appId = str;
            return this;
        }

        public Builder setAppName(String str) {
            this.appName = str;
            return this;
        }

        public Builder setBdpVersionCode(int i) {
            this.bdpVersionCode = i;
            return this;
        }

        public Builder setCallerName(String str) {
            this.callerName = str;
            return this;
        }

        public Builder setChannel(String str) {
            this.channel = str;
            return this;
        }

        public Builder setCtxInfo(String str) {
            this.ctxInfo = str;
            return this;
        }

        public Builder setDeviceBrand(String str) {
            this.deviceBrand = str;
            return this;
        }

        public Builder setDeviceId(String str) {
            this.deviceId = str;
            return this;
        }

        public Builder setDevicePlatform(String str) {
            this.devicePlatform = str;
            return this;
        }

        public Builder setDeviceType(String str) {
            this.deviceType = str;
            return this;
        }

        public Builder setDyeTagType(boolean z) {
            this.dyeTagType = z;
            return this;
        }

        public Builder setInstallId(String str) {
            this.installId = str;
            return this;
        }

        public Builder setIsAndroidPad(String str) {
            this.isAndroidPad = str;
            return this;
        }

        public Builder setOsApi(int i) {
            this.osApi = i;
            return this;
        }

        public Builder setOsVersion(String str) {
            this.osVersion = str;
            return this;
        }

        public Builder setPluginVersion(String str) {
            this.pluginVersion = str;
            return this;
        }

        public Builder setQueryParams(Map<String, String> map) {
            this.queryParams = map;
            return this;
        }

        public Builder setSettingsTime(long j) {
            this.settingsTime = j;
            return this;
        }

        public Builder setSettingsUrl(String str) {
            this.settingsUrl = str;
            return this;
        }

        public Builder setUpdateVersionCode(String str) {
            this.updateVersionCode = str;
            return this;
        }

        public Builder setVersionCode(String str) {
            this.versionCode = str;
            return this;
        }

        public Builder setVersionName(String str) {
            this.versionName = str;
            return this;
        }
    }

    public SettingsRequest() {
    }

    public boolean getDyeTagType() {
        return this.dyeTagType;
    }

    public String toString() {
        return toUrl();
    }

    public String toUrl() {
        StringBuilder sb = new StringBuilder(this.settingsUrl);
        HashMap map = new HashMap();
        Map<String, String> map2 = this.queryParams;
        if (map2 != null) {
            map.putAll(map2);
        }
        appendParamsIfNotEmpty(sb, "caller_name", this.callerName, map, true);
        appendParamsIfNotEmpty(sb, Constants.APP_ID, this.appId, map, false);
        appendParamsIfNotEmpty(sb, "app_name", this.appName, map, false);
        appendParamsIfNotEmpty(sb, "version_code", this.versionCode, map, false);
        appendParamsIfNotEmpty(sb, "device_platform", this.devicePlatform, map, false);
        appendParamsIfNotEmpty(sb, "device_type", this.deviceType, map, false);
        appendParamsIfNotEmpty(sb, "device_brand", this.deviceBrand, map, false);
        appendParamsIfNotEmpty(sb, "device_id", this.deviceId, map, false);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.bdpVersionCode);
        sb2.append("");
        appendParamsIfNotEmpty(sb, "bdp_version_code", StringBuilderCache.release(sb2), map, false);
        appendParamsIfNotEmpty(sb, "plugin_version", this.pluginVersion, map, false);
        appendParamsIfNotEmpty(sb, "ctx_infos", this.ctxInfo, map, false);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("");
        sb3.append(this.settingsTime);
        appendParamsIfNotEmpty(sb, "settings_time", StringBuilderCache.release(sb3), map, false);
        appendParamsIfNotEmpty(sb, "os_version", this.osVersion, map, false);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("");
        sb4.append(this.osApi);
        appendParamsIfNotEmpty(sb, "os_api", StringBuilderCache.release(sb4), map, false);
        appendParamsIfNotEmpty(sb, "channel", this.channel, map, false);
        appendParamsIfNotEmpty(sb, "update_version_code", this.updateVersionCode, map, false);
        appendParamsIfNotEmpty(sb, "version_name", this.versionName, map, false);
        appendParamsIfNotEmpty(sb, "iid", this.installId, map, false);
        appendParamsIfNotEmpty(sb, "is_android_pad", this.isAndroidPad, map, false);
        for (Map.Entry entry : map.entrySet()) {
            appendParamsIfNotEmpty(sb, (String) entry.getKey(), (String) entry.getValue(), null, false);
        }
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void appendParamsIfNotEmpty(java.lang.StringBuilder r3, java.lang.String r4, java.lang.String r5, java.util.Map<java.lang.String, java.lang.String> r6, boolean r7) {
        /*
            r2 = this;
            boolean r0 = android.text.TextUtils.isEmpty(r5)
            if (r0 == 0) goto Lf
            if (r6 == 0) goto Le
            boolean r0 = r6.containsKey(r4)
            if (r0 != 0) goto L11
        Le:
            return
        Lf:
            if (r6 == 0) goto L20
        L11:
            boolean r0 = r6.containsKey(r4)
            if (r0 == 0) goto L20
            java.lang.Object r5 = r6.get(r4)
            java.lang.String r5 = (java.lang.String) r5
            r6.remove(r4)
        L20:
            java.lang.String r1 = "="
            if (r7 == 0) goto L33
            java.lang.String r0 = "?"
            r3.append(r0)
            r3.append(r4)
            r3.append(r1)
            r3.append(r5)
            return
        L33:
            java.lang.String r0 = "&"
            r3.append(r0)
            r3.append(r4)
            r3.append(r1)
            r3.append(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.appbase.settings.SettingsRequest.appendParamsIfNotEmpty(java.lang.StringBuilder, java.lang.String, java.lang.String, java.util.Map, boolean):void");
    }
}
