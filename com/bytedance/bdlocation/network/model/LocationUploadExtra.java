package com.bytedance.bdlocation.network.model;

import android.os.SystemClock;
import com.bytedance.bdlocation.LocationUtil;
import com.bytedance.bdlocation.client.BDLocationConfig;
import com.bytedance.bdlocation.client.LocationOption;
import com.bytedance.bdlocation.entity.LogIdCacheEntity;
import com.bytedance.bdlocation.log.Logger;
import com.bytedance.bdlocation.monitor.LocationTraceLogger;
import com.bytedance.bdlocation.scan.bluetooth.BDBleInfo;
import com.bytedance.bdlocation.scan.gps.BDGnssInfo;
import com.bytedance.bdlocation.scan.gps.BDGpsInfo;
import com.bytedance.bdlocation.scan.gps.BDScanLocationInfo;
import com.bytedance.bdlocation.scan.gps.GpsInfoManager;
import com.bytedance.bdlocation.service.BDLocationExtraDataServer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonArray;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes41.dex */
public class LocationUploadExtra {
    public volatile LocationOption locationOption;
    public LogIdCacheEntity logIdCacheEntity;
    public List<BDBleInfo> mBleInfoList;
    public Object mBpeaCert;
    public long mCurrentStationDuration;
    public String mExtra;
    public boolean mLatestAdminVersion;
    public long mLightSubmitDuration;
    public String mLocateId;
    public BDLocationExtraDataServer mLocationExtraDataServer;
    public LocationTraceLogger mLocationTraceLogger;
    public BDScanLocationInfo mScanLocationInfo;
    public long mStartLocationTime;
    public boolean mWifiCache;
    public JsonArray mWifiInfoJson;
    public int triggerType;
    public long uploadInterval;
    public String uploadSource;
    public String mGpsAndBleMark = "";
    public boolean mOnceLocation = true;
    public boolean mIsRecommendWifiResults = true;

    public List<BDBleInfo> getBleList() {
        return this.mBleInfoList;
    }

    public Object getBpeaCert() {
        return this.mBpeaCert;
    }

    public long getCurrentStationDuration() {
        return this.mCurrentStationDuration;
    }

    public String getExtra() {
        return this.mExtra;
    }

    public String getGpsAndBleMark() {
        return this.mGpsAndBleMark;
    }

    public long getLightSubmitDuration() {
        return this.mLightSubmitDuration;
    }

    public String getLocateId() {
        return this.mLocateId;
    }

    public BDLocationExtraDataServer getLocationExtraDataServer() {
        return this.mLocationExtraDataServer;
    }

    public LocationTraceLogger getLocationTraceLogger() {
        return this.mLocationTraceLogger;
    }

    public LogIdCacheEntity getLogIdCache() {
        return this.logIdCacheEntity;
    }

    public long getStartLocationTime() {
        return this.mStartLocationTime;
    }

    public int getTriggerType() {
        return this.triggerType;
    }

    public long getUploadInterval() {
        return this.uploadInterval;
    }

    public String getUploadSource() {
        return this.uploadSource;
    }

    public JsonArray getWifiData() {
        return this.mWifiInfoJson;
    }

    public boolean isLatestAdminVersion() {
        return this.mLatestAdminVersion;
    }

    public boolean isOnceLocation() {
        return this.mOnceLocation;
    }

    public boolean isRecommendWifiResults() {
        return this.mIsRecommendWifiResults;
    }

    public boolean isWifiCache() {
        return this.mWifiCache;
    }

    public boolean isContinuousGpsInfo() {
        BDScanLocationInfo bDScanLocationInfoWaitGpsFinishForSteal = waitGpsFinishForSteal(0L);
        if (bDScanLocationInfoWaitGpsFinishForSteal == null) {
            return false;
        }
        return bDScanLocationInfoWaitGpsFinishForSteal.isContinuousGps();
    }

    public String getContinuousGpsConfigCategory() {
        GpsInfoManager gpsInfoManager;
        BDLocationExtraDataServer bDLocationExtraDataServer = this.mLocationExtraDataServer;
        if (bDLocationExtraDataServer == null || (gpsInfoManager = bDLocationExtraDataServer.getGpsInfoManager()) == null) {
            return "";
        }
        return gpsInfoManager.getContinuousGpsConfigCategory();
    }

    public List<BDGnssInfo> getGnssInfoList() {
        BDScanLocationInfo bDScanLocationInfoWaitGpsFinishForSteal = waitGpsFinishForSteal(0L);
        if (bDScanLocationInfoWaitGpsFinishForSteal == null) {
            return new ArrayList();
        }
        return bDScanLocationInfoWaitGpsFinishForSteal.getGnssInfoList();
    }

    public List<BDGpsInfo> getGpsInfoList() {
        BDScanLocationInfo bDScanLocationInfoWaitGpsFinishForSteal = waitGpsFinishForSteal(0L);
        if (bDScanLocationInfoWaitGpsFinishForSteal == null) {
            return new ArrayList();
        }
        return bDScanLocationInfoWaitGpsFinishForSteal.getGpsInfo();
    }

    public LocationInfo getAMapLocation() {
        GpsInfoManager gpsInfoManager;
        BDScanLocationInfo scanLocationInfo;
        BDLocationExtraDataServer bDLocationExtraDataServer = this.mLocationExtraDataServer;
        if (bDLocationExtraDataServer == null || (gpsInfoManager = bDLocationExtraDataServer.getGpsInfoManager()) == null || (scanLocationInfo = gpsInfoManager.getScanLocationInfo()) == null || scanLocationInfo.getAMapLocation() == null) {
            return null;
        }
        return LocationUtil.bdLocationToLocationInfo(scanLocationInfo.getAMapLocation(), BDLocationConfig.isUploadGPS());
    }

    public LocationInfo getSysLocation() {
        GpsInfoManager gpsInfoManager;
        BDScanLocationInfo scanLocationInfo;
        BDLocationExtraDataServer bDLocationExtraDataServer = this.mLocationExtraDataServer;
        if (bDLocationExtraDataServer == null || (gpsInfoManager = bDLocationExtraDataServer.getGpsInfoManager()) == null || (scanLocationInfo = gpsInfoManager.getScanLocationInfo()) == null || scanLocationInfo.getSysLocation() == null) {
            return null;
        }
        return LocationUtil.bdLocationToLocationInfo(scanLocationInfo.getSysLocation(), BDLocationConfig.isUploadGPS());
    }

    public void setBleList(List<BDBleInfo> list) {
        this.mBleInfoList = list;
    }

    public void setBpeaCert(Object obj) {
        this.mBpeaCert = obj;
    }

    public void setCurrentStationDuration(long j) {
        this.mCurrentStationDuration = j;
    }

    public void setExtra(String str) {
        this.mExtra = str;
    }

    public void setGpsAndBleMark(String str) {
        this.mGpsAndBleMark = str;
    }

    public void setLatestAdminVersion(boolean z) {
        this.mLatestAdminVersion = z;
    }

    public void setLightSubmitDuration(long j) {
        this.mLightSubmitDuration = j;
    }

    public void setLocateId(String str) {
        this.mLocateId = str;
    }

    public void setLocationExtraDataServer(BDLocationExtraDataServer bDLocationExtraDataServer) {
        this.mLocationExtraDataServer = bDLocationExtraDataServer;
    }

    public void setLocationTraceLogger(LocationTraceLogger locationTraceLogger) {
        this.mLocationTraceLogger = locationTraceLogger;
    }

    public void setLogIdCache(LogIdCacheEntity logIdCacheEntity) {
        this.logIdCacheEntity = logIdCacheEntity;
    }

    public void setOnceLocation(boolean z) {
        this.mOnceLocation = z;
    }

    public void setRecommendWifiResults(boolean z) {
        this.mIsRecommendWifiResults = z;
    }

    public void setStartLocationTime(long j) {
        this.mStartLocationTime = j;
    }

    public void setTriggerType(int i) {
        this.triggerType = i;
    }

    public void setUploadInterval(long j) {
        this.uploadInterval = j;
    }

    public void setUploadSource(String str) {
        this.uploadSource = str;
    }

    public void setWifiCache(boolean z) {
        this.mWifiCache = z;
    }

    public void setWifiDate(JsonArray jsonArray) {
        this.mWifiInfoJson = jsonArray;
    }

    public BDGpsInfo getGpsInfo(BDScanLocationInfo.TakeStrategy takeStrategy) {
        return waitGpsInfo(0L, takeStrategy);
    }

    public BDGnssInfo findNearbyGnssInfo(BDGpsInfo bDGpsInfo) {
        BDScanLocationInfo bDScanLocationInfoWaitGpsFinishForSteal = waitGpsFinishForSteal(0L);
        if (bDScanLocationInfoWaitGpsFinishForSteal == null) {
            return null;
        }
        return bDScanLocationInfoWaitGpsFinishForSteal.findNearbyGnssInfo(bDGpsInfo);
    }

    private BDScanLocationInfo waitGpsFinishForSteal(long j) {
        BDLocationExtraDataServer bDLocationExtraDataServer = this.mLocationExtraDataServer;
        if (bDLocationExtraDataServer == null) {
            Logger.i("location-trace-core wait gps info, mLocationExtraDataServer == null, return null.");
            return null;
        }
        GpsInfoManager gpsInfoManager = bDLocationExtraDataServer.getGpsInfoManager();
        if (gpsInfoManager == null) {
            Logger.i("location-trace-core wait gps info, gpsInfoManager == null, return null.");
            return null;
        }
        BDScanLocationInfo scanLocationInfo = gpsInfoManager.getScanLocationInfo();
        if (scanLocationInfo == null) {
            Logger.i("location-trace-core wait gps info, scanLocationInfo == null.");
            return null;
        }
        if (j > 0 && !gpsInfoManager.isCollectGpsFinishedForSteal()) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            synchronized (gpsInfoManager) {
                while (!gpsInfoManager.isCollectGpsFinishedForSteal()) {
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                    if (jElapsedRealtime2 >= j) {
                        break;
                    }
                    try {
                        gpsInfoManager.wait(j - jElapsedRealtime2);
                    } catch (InterruptedException e) {
                        CatcherTrace.reportThrowable(e, "c.b.bdl.n.mo.LocationUploadExtra", "waitGpsFinishForSteal", "java/lang/InterruptedException", ProfileManager.VERSION);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("wait gps result error: ");
                        sb.append(e.getMessage());
                        Logger.e(StringBuilderCache.release(sb), e);
                    }
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("location-trace-core wait gps info, wait finished, isCollectedFinished: ");
                sb2.append(gpsInfoManager.isCollectGpsFinishedForSteal());
                Logger.i(StringBuilderCache.release(sb2));
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("location-trace-core wait gps info, before get gps info, gps collect finished: ");
        sb3.append(gpsInfoManager.isCollectGpsFinishedForSteal());
        Logger.i(StringBuilderCache.release(sb3));
        return scanLocationInfo;
    }

    public BDGpsInfo waitGpsInfo(long j, BDScanLocationInfo.TakeStrategy takeStrategy) {
        BDScanLocationInfo bDScanLocationInfoWaitGpsFinishForSteal = waitGpsFinishForSteal(j);
        if (bDScanLocationInfoWaitGpsFinishForSteal == null) {
            return null;
        }
        BDGpsInfo bDGpsInfoTakeGpsInfo = bDScanLocationInfoWaitGpsFinishForSteal.takeGpsInfo(takeStrategy);
        BDGnssInfo bDGnssInfoFindNearbyGnssInfo = bDScanLocationInfoWaitGpsFinishForSteal.findNearbyGnssInfo(bDGpsInfoTakeGpsInfo);
        if (bDGpsInfoTakeGpsInfo != null && bDGnssInfoFindNearbyGnssInfo != null) {
            return new BDGpsInfo(bDGpsInfoTakeGpsInfo, bDGnssInfoFindNearbyGnssInfo);
        }
        return bDGpsInfoTakeGpsInfo;
    }
}
