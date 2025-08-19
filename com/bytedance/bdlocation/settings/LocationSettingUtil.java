package com.bytedance.bdlocation.settings;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.bdlocation.client.BDLocationConfig;
import com.bytedance.bdlocation.log.Logger;
import com.bytedance.bdlocation.store.LocationCache;
import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public final class LocationSettingUtil {
    public static LocationSettingModel sLocationSettingModel;

    public static LocationSettingModel getLocationConfig() {
        return sLocationSettingModel;
    }

    public static void setLocationConfig() {
        if (sLocationSettingModel == null) {
            String locationSettings = LocationCache.getInstance().getLocationSettings();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LocationSettings:::");
            sb.append(locationSettings);
            Logger.i(StringBuilderCache.release(sb));
            sLocationSettingModel = LocationSettingModel.toModel(locationSettings);
        }
        LocationSettingModel locationSettingModel = sLocationSettingModel;
        if (locationSettingModel != null) {
            BDLocationConfig.setUpload(locationSettingModel.collectConfig);
            BDLocationConfig.setPollingUpload(sLocationSettingModel.pollingUpload);
            BDLocationConfig.setIndependentThreadGetScanResults(sLocationSettingModel.independentThreadGetScanResults);
            BDLocationConfig.setAMapGPSCollectAlwaysUseNewAMapClient(sLocationSettingModel.amapGPSCollectAlwaysUseNewAMapClient);
            BDLocationConfig.setEnableLocationOptBpeaList(sLocationSettingModel.enableLocationOptBpeaList);
            BDLocationConfig.setEnableLocationOptEncrypt(sLocationSettingModel.enableLocationOptEncrypt);
            BDLocationConfig.setUploadInterval(sLocationSettingModel.reportIntervalSeconds * 1000);
            BDLocationConfig.setReportAtStart(sLocationSettingModel.reportAtStart);
            BDLocationConfig.setReportLocationAtStart(sLocationSettingModel.reportLocationAtStart);
            BDLocationConfig.setIsUploadGPS(sLocationSettingModel.reportGps);
            BDLocationConfig.setBssNum(sLocationSettingModel.reportBssMax);
            BDLocationConfig.setWifiNum(sLocationSettingModel.reportWifiMax);
            BDLocationConfig.setEnableHARCollect(sLocationSettingModel.reportHar);
            BDLocationConfig.setHARStatusRange(sLocationSettingModel.reportHarRange);
            BDLocationConfig.setShakeConfig(sLocationSettingModel.shakeConfig);
            BDLocationConfig.setEnableTraceroute(sLocationSettingModel.enableTraceroute);
            BDLocationConfig.setLocateType(sLocationSettingModel.locateType);
            BDLocationConfig.setColdBootABTest(sLocationSettingModel.coldBootABTest);
            BDLocationConfig.setUploadBleNum(sLocationSettingModel.uploadBleNum);
            BDLocationConfig.setScanBleInterval(sLocationSettingModel.scanBleInterval);
            BDLocationConfig.setEnableScanBle(sLocationSettingModel.scanBle);
            BDLocationConfig.setCheckLocationBpea(sLocationSettingModel.checkLocationBpea);
            BDLocationConfig.setLocationMode(sLocationSettingModel.locationMode);
            BDLocationConfig.setOpenWifiListMonitor(sLocationSettingModel.openWifiListMonitor);
            BDLocationConfig.setUseGpsCheckRegion(sLocationSettingModel.useGpsCheckRegion);
            BDLocationConfig.setNeedDownGradeLocationInOverseas(sLocationSettingModel.needDowngradeLocationInOverseas);
            BDLocationConfig.setRedGeoNameIds(sLocationSettingModel.redGeoNameIds);
            BDLocationConfig.setOverseasGetLocationFailedUseCacheValidity(sLocationSettingModel.overseasGetLocationFailedCacheValidityTime);
            BDLocationConfig.setUseNewCacheStrategy(sLocationSettingModel.useNewCacheStrategy);
            BDLocationConfig.setEnableLightLocation(sLocationSettingModel.enableLightLocation);
            BDLocationConfig.setCollectLightInfo(sLocationSettingModel.collectLightInfo);
            BDLocationConfig.setLightInfoInterval(sLocationSettingModel.lightInfoInterval);
            BDLocationConfig.setMaxLightCount(sLocationSettingModel.maxLightCount);
            BDLocationConfig.setMaxLightDuration(sLocationSettingModel.maxLightDuration);
            BDLocationConfig.setEnableGpsScan(sLocationSettingModel.enableGpsScan);
            BDLocationConfig.setAsyncScanWifi(sLocationSettingModel.asyncScanWifi);
            BDLocationConfig.setEnableCheckConnectWifi(sLocationSettingModel.enableCheckConnectWifi);
            BDLocationConfig.setCheckConnectWifiRssi(sLocationSettingModel.checkConnectWifiRssi);
            BDLocationConfig.setEnableCheckRefreshWifiTime(sLocationSettingModel.enableCheckWifiCache);
            BDLocationConfig.setCheckRefreshWifiTimeInterval(sLocationSettingModel.checkWifiCacheDuration);
            BDLocationConfig.setEnableScanWifi(sLocationSettingModel.enableScanWifi);
            BDLocationConfig.setUseNewReverseGeoLocationApi(sLocationSettingModel.useNewReverseGeoLocationApi);
            BDLocationConfig.setNoLocReqCgiEnable(sLocationSettingModel.enableNoLocReqCgi);
            BDLocationConfig.setSysNetworkLocEnable(sLocationSettingModel.enableSysNetworkLoc);
            BDLocationConfig.setEnableLightLocationNewPolicy(sLocationSettingModel.enableLightLocationNewPolicy);
            BDLocationConfig.setEnableBackgroundLocation(sLocationSettingModel.enableBackgroundLocation);
            BDLocationConfig.setInfoRequestKeyParamsMaxCacheTime(sLocationSettingModel.infoRequestKeyParamsMaxCacheTime);
            BDLocationConfig.setEnableInfoRequestOpt(sLocationSettingModel.enableInfoRequestOpt);
            BDLocationConfig.setMaxWaitGpsTimeMillis(sLocationSettingModel.maxWaitGPSTimeMillis);
            BDLocationConfig.setPreLocationCallback(sLocationSettingModel.preLocationCallback);
            BDLocationConfig.setByteLocationLibraParam(sLocationSettingModel.byteLocationLibraParam);
            BDLocationConfig.setSearchLocationCacheTime(sLocationSettingModel.searchLocationCacheTime);
            BDLocationConfig.setByteLocationWhiteList(sLocationSettingModel.byteLocationWhiteList);
            BDLocationConfig.setCollectGpsType(sLocationSettingModel.collectGpsType);
            BDLocationConfig.setWifiScanInterval(sLocationSettingModel.wifiScanInterval);
            BDLocationConfig.setBeaconConfig(sLocationSettingModel.beaconConfig);
            BDLocationConfig.setEnableMonitor(sLocationSettingModel.enableMonitor);
            BDLocationConfig.setMonitorStrategy(sLocationSettingModel.monitorStrategy);
            BDLocationConfig.setMonitorStrategyInterval(sLocationSettingModel.monitorStrategyInterval);
            BDLocationConfig.setMonitorStrategyClassMemberList(sLocationSettingModel.monitorStrategyClassMember);
            BDLocationConfig.setMonitorBusinessStartLocationClassMemberList(sLocationSettingModel.monitorBusinessStartLocationClassMember);
            BDLocationConfig.setMonitorBusinessStopLocationClassMemberList(sLocationSettingModel.monitorBusinessStopLocationClassMember);
            BDLocationConfig.setEnableRescanWifi(sLocationSettingModel.sEnableRescanWifi);
            BDLocationConfig.setRescanWifiCount(sLocationSettingModel.sRescanWifiCount);
            BDLocationConfig.setUseCacheCondition(sLocationSettingModel.useCacheCondition);
            BDLocationConfig.setDisableCollectAMapLocationSource(sLocationSettingModel.disableCollectAMapLocationSource);
            BDLocationConfig.setHotBootLocToken(sLocationSettingModel.hotBootLocToken);
            BDLocationConfig.setHotBootCacheTime(sLocationSettingModel.hotBootCacheTime);
            BDLocationConfig.setColdBootCollectGpsStrategy(sLocationSettingModel.coldBootCollectGpsStrategy);
            BDLocationConfig.setColdBootCollectGps(sLocationSettingModel.coldBootCollectGps);
            BDLocationConfig.setEnableCollectGPSLocationInBatterySavingMode(sLocationSettingModel.enableCollectGPSLocationInBatterySavingMode);
            BDLocationConfig.setEnableCollectNetworkLocationInBatterySavingMode(sLocationSettingModel.enableCollectNetworkLocationInBatterySavingMode);
            BDLocationConfig.setEnableCollectAMapLocationInBatterySavingMode(sLocationSettingModel.enableCollectAMapLocationInBatterySavingMode);
            BDLocationConfig.setEnableCollectBleInBatterySavingMode(sLocationSettingModel.enableCollectBleInBatterySavingMode);
            BDLocationConfig.setEnableUploadLastLogId(sLocationSettingModel.enableUploadLastLogId);
            BDLocationConfig.setEnableDestroyAMapSingleClient(sLocationSettingModel.enableDestroyAMapSingleClient);
            BDLocationConfig.setEnableDestroyAMapContinuousClient(sLocationSettingModel.enableDestroyAMapContinuousClient);
            BDLocationConfig.setNetworkSignatureMode(sLocationSettingModel.networkSignatureMode);
            BDLocationConfig.setDefaultGpsScanInterval(sLocationSettingModel.defaultGpsScanInterval);
            BDLocationConfig.setEnableCheckUploadCompliance(sLocationSettingModel.enableCheckUploadCompliance);
            BDLocationConfig.setEnableBackgroundUploadLocationn(sLocationSettingModel.enableBackgroundUploadLocation);
            BDLocationConfig.setEnableCheckLastLogId(sLocationSettingModel.enableCheckLastLogId);
            BDLocationConfig.setEnableCollectContinuousGPSLocation(sLocationSettingModel.enableCollectContinuousGps);
            BDLocationConfig.setCollectContinuousGPSInterval(sLocationSettingModel.collectContinuousGpsInterval);
            BDLocationConfig.setCollectContinuousGPSDuration(sLocationSettingModel.collectContinuousGpsDuration);
            BDLocationConfig.setCollectContinuousTokenBlacklist(sLocationSettingModel.collectContinuousGpsLocTokenBlacklist);
            BDLocationConfig.setCollectContinuousGpsDisableGnssUpload(sLocationSettingModel.collectContinuousGpsDisableGnssUpload);
            BDLocationConfig.setCollectContinuousGpsOnlyLast(sLocationSettingModel.collectContinuousGpsOnlyLast);
            BDLocationConfig.setEnableUseCoarseLocation(sLocationSettingModel.enableUseCoarseLocation);
            BDLocationConfig.setEnableDimLocationCheck(sLocationSettingModel.enableDimLocationCheck);
            BDLocationConfig.setEnableTailLocateOptimize(sLocationSettingModel.enableTailLocateOptimize);
            BDLocationConfig.setTailAccuracyThreshold(sLocationSettingModel.tailAccuracyThreshold);
            BDLocationConfig.setTailWifiTimeThreshold(sLocationSettingModel.tailWifiTimeThreshold);
            BDLocationConfig.setDisableTailLocateOptimizeSource(sLocationSettingModel.disableTailLocateOptimizeSource);
            BDLocationConfig.setUploadFreshBaseStation(sLocationSettingModel.isUploadFreshBaseStation);
            BDLocationConfig.setFreshBaseStationTimeout(sLocationSettingModel.freshBaseStationTimeout);
            BDLocationConfig.setBaseStationInfoType(sLocationSettingModel.baseStationInfoType);
            BDLocationConfig.setEnableUploadLastLocationInfo(sLocationSettingModel.enableUploadLastLocationInfo);
        }
    }

    public static void updateSettings(Context context, JSONObject jSONObject) {
        if (context != null && jSONObject != null) {
            if (!jSONObject.has("sdk_key_BDUGLocationKit") || (jSONObject = jSONObject.optJSONObject("sdk_key_BDUGLocationKit")) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateSettings:::");
                sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                Logger.i(StringBuilderCache.release(sb));
                sLocationSettingModel = LocationSettingModel.toModel(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                LocationCache.getInstance().setLocationSettings(context, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            }
        }
    }
}
