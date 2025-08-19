package com.ss.videoarch.strategy.dataCenter.config.model.settingsmodel;

import com.GlobalProxyLancet;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.ss.videoarch.strategy.dataCenter.config.LSSettings;
import com.ss.videoarch.strategy.strategy.networkStrategy.SettingsManager;
import com.xiaomi.mipush.sdk.Constants;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class LSStrategySDKSettings {
    public int mCheckIPValid;
    public int mDisableResetSDKInfo;
    public int mEnableCheckHttpDnsAndLocalIntersection;
    public int mEnableDefaultReturnIPv4;
    public int mEnableIPV6Probe;
    public int mEnableIPv6ProbeLoop;
    public int mEnableSuggestQuic;
    public int mEnableSupportIpOnlyMode;
    public int mEnableUploadStrategyMonitorLog;
    public int mFirstDnsDelay;
    public int mPerfOptAsync;
    public int mPerfOptIpValid;
    public int mPerfOptNotExeFunc;
    public JSONObject mPitayaABSettingsJSON;
    public JSONArray mUDPProbeInfos;
    public final int DEFAULT_TIME_OUT = 5000;
    public int mUDPProbePort = 8000;
    public int mDomainTTL = 300000;
    public int mEnableCollectTime = -1;
    public int mEnableDeviceFeatureData = -1;
    public long mDeviceFeatureEffectiveTime = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
    public int mEnableBandWidthAvg = -1;
    public long mDelayTimeForFirstDns = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
    public int mRecommendSettingsRequestInterval = 1;
    public int mNodeLocalDnsRequestInterval = 1;
    public int mNodeHttpDnsRequestInterval = 1;
    public int mEnableRtmProbe = -1;
    public int mEnableSimulateLocalDNSFail = -1;
    public long mSimulateLocalDNSTimeout = 5000;
    public int mEnableDomainType = 2;
    public long mLocalDnsTimeOut = 5000;
    public int mEnableStaticConfigDecision = -1;
    public int mEnableStartPlayBuffer = 1;
    public int mEnableNetConnectionTypeStrategy = 1;
    public String mTransParamsDefaultBandWidth = "";
    public String mUDPProbeHostName = "";
    public int mEnableUpdateCharToLiveIO = -1;
    public int mUpdateCharToLiveIOTimer = -1;
    public int mDataBundleCount = 10;
    public int mEnableHttpDns = -1;
    public int mEnableUseIpv6 = -1;
    public int mForbidUseIpv6InWiFi = -1;
    public int mForbidUseIpv6InWWAN = -1;
    public int mEnableDnsOptimizer = -1;
    public int mSendHttpDnsByLocalDnsTimeout = -1;
    public int mRequiredIpv6IpCount = -1;
    public int mRequiredIpv4IpCount = -1;
    public int mRequiredHttpIpCount = -1;
    public int mRequiredLocalIpCount = -1;
    public int mEnableStaticConfigDecison = -1;
    public int mEnableListenerThread = 1;
    public int mEnableRefresh = 1;
    public int mEnableTransParams = -1;
    public int mEnableUsePTY = -1;
    public int mEnableInitPtyByStrategy = -1;
    public int mEnableNodePersistence = -1;
    public int mEnableRegisterPtyFeatureCenter = -1;
    public String mPitayaABSettingsParams = "";
    public double mRunPtyPackageWaitTime = -1.0d;
    public int mUDPProbeInterval = 30;
    public int mUDPProbePackageSize = 1400;
    public int mUDPProbeResultVaildTime = 5;
    public int mEnableUseNewOptRecordStruct = -1;
    public int mBasePostRequestInterval = 300;
    public int mEnablePreferParsingPushNode = -1;
    public int mEnablePreferParsingPullNode = -1;
    public int mPreferParsingPushNodeByPushDaysIn7Days = 8;
    public int mPreferParsingPullNodeByPushDaysIn7Days = -1;
    public int mEnableNativeStrategyCenter = -1;
    public int mEnableSetConfigToLiveIO = -1;
    public int mEnableSetNetworkStatus = -1;
    public int mEnableIpRace = -1;
    public int mEnableSetSDKParams = -1;
    public int mUseH2QByDefault = -1;
    public int mHotDomainTTL = 60;

    public LSStrategySDKSettings() {
    }

    public LSStrategySDKSettings(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject == null) {
            return;
        }
        SettingsManager.getInstance().getStrategySDKSettings(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LSSettings.inst().mCommonConfigJSON), this);
        LSSettings.inst().mBasePostRequestInterval = this.mBasePostRequestInterval;
        if (LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettingsJSON.has("PitayaABSettingsParams") && (jSONObjectOptJSONObject = LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettingsJSON.optJSONObject("PitayaABSettingsParams")) != null && jSONObjectOptJSONObject.has("pitaya_ab_settings")) {
            this.mPitayaABSettingsJSON = jSONObjectOptJSONObject.optJSONObject("pitaya_ab_settings");
        }
        if (LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettingsJSON.has("UdpProbeConfig")) {
            this.mUDPProbeInfos = LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettingsJSON.optJSONArray("UdpProbeConfig");
        }
    }

    public <T> T getValue(String str, T t2) {
        if (t2 != null && LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettingsJSON.has(str)) {
            if (t2.getClass() == Integer.class) {
                return (T) Integer.valueOf(LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettingsJSON.optInt(str));
            }
            if (t2.getClass() == Long.class) {
                return (T) Long.valueOf(LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettingsJSON.optLong(str));
            }
            if (t2.getClass() == String.class) {
                return (T) LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettingsJSON.optString(str);
            }
            if (t2.getClass() == JSONObject.class) {
                return (T) LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettingsJSON.optJSONObject(str);
            }
            if (t2.getClass() != Double.class) {
                return t2;
            }
            return (T) Double.valueOf(LSSettings.inst().mCommonConfigInfo.mLSStrategySDKSettingsJSON.optDouble(str));
        }
        return t2;
    }
}
