package com.bytedance.bdlocation.client;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.bdlocation.BDLocation;
import com.bytedance.bdlocation.entity.LastLocationEntity;
import com.bytedance.bdlocation.entity.LocationExtraBean;
import com.bytedance.bdlocation.monitor.LBSLightLocationTraceLogger;
import com.bytedance.bdlocation.monitor.LocationExtraDataTraceLogger;
import com.bytedance.bdlocation.monitor.LocationTraceLogger;
import com.bytedance.bdlocation.scan.gps.BDGnssInfo;
import com.bytedance.bdlocation.scan.gps.BDGpsInfo;
import com.bytedance.bdlocation.scan.gps.BDScanLocationInfo;
import com.bytedance.bdlocation.scan.gps.GpsInfoManager;
import com.bytedance.bdlocation.service.BDLocationExtraDataServer;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes41.dex */
public class LocationOption {
    public boolean alreadyCallback;
    public boolean downGradeLocation;
    public int geocodeMode;
    public long interval;
    public volatile boolean isCallbackThroughLocateTrace;
    public boolean locationChanged;
    public LocationExtraBean locationExtraBean;
    public long locationTimeOutMs;
    public int mAccuracyLevel;
    public String mBpeaAction;
    public Object mBpeaCert;
    public boolean mCert;
    public boolean mChineseRegion;
    public String mExtra;
    public long mHostSwitchThreadDuration;
    public boolean mIsBackground;
    public boolean mIsIndoor;
    public LBSLightLocationTraceLogger mLBSLightLocationTraceLogger;
    public volatile LastLocationEntity mLastLocationEntity;
    public boolean mLatestAdminVersion;
    public volatile BDLocation mLightLocation;
    public volatile long mLightLocationWifiGap;
    public String mLocateId;
    public int mLocateType;
    public BDLocationExtraDataServer mLocationExtraDataServer;
    public LocationExtraDataTraceLogger mLocationExtraDataTraceLogger;
    public LocationTraceLogger mLocationTraceLogger;
    public int mTriggerType;
    public long mUploadInterval;
    public long maxCacheTime;
    public int mode;
    public boolean onceLocation;
    public boolean sIsUpload;
    public boolean scanBle;
    public long startLocationElapsedRealtimeMillis;
    public long startLocationTime;
    public long startLocationTimestampInMillis;
    public String uploadSource;

    public int getAccuracyLevel() {
        return this.mAccuracyLevel;
    }

    public String getBpeaAction() {
        return this.mBpeaAction;
    }

    public Object getBpeaCert() {
        return this.mBpeaCert;
    }

    public String getExtra() {
        return this.mExtra;
    }

    public int getGeocodeMode() {
        return this.geocodeMode;
    }

    public long getHostSwitchThreadDuration() {
        return this.mHostSwitchThreadDuration;
    }

    public long getInterval() {
        return this.interval;
    }

    public LBSLightLocationTraceLogger getLBSLightLocationTraceLogger() {
        return this.mLBSLightLocationTraceLogger;
    }

    public LastLocationEntity getLastLocationEntity() {
        return this.mLastLocationEntity;
    }

    public BDLocation getLightLocation() {
        return this.mLightLocation;
    }

    public long getLightLocationWifiGap() {
        return this.mLightLocationWifiGap;
    }

    public String getLocateId() {
        return this.mLocateId;
    }

    public int getLocateType() {
        return this.mLocateType;
    }

    public LocationExtraBean getLocationExtraBean() {
        return this.locationExtraBean;
    }

    public BDLocationExtraDataServer getLocationExtraDataServer() {
        return this.mLocationExtraDataServer;
    }

    public LocationExtraDataTraceLogger getLocationExtraDataTraceLogger() {
        return this.mLocationExtraDataTraceLogger;
    }

    public long getLocationTimeOutMs() {
        return this.locationTimeOutMs;
    }

    public LocationTraceLogger getLocationTraceLogger() {
        return this.mLocationTraceLogger;
    }

    public long getMaxCacheTime() {
        return this.maxCacheTime;
    }

    public int getMode() {
        return this.mode;
    }

    public long getStartLocationTime() {
        return this.startLocationTime;
    }

    public int getTriggerType() {
        return this.mTriggerType;
    }

    public long getUploadInterval() {
        return this.mUploadInterval;
    }

    public String getUploadSource() {
        return this.uploadSource;
    }

    public boolean isBackground() {
        return this.mIsBackground;
    }

    public boolean isCert() {
        return this.mCert;
    }

    public boolean isChineseRegion() {
        return this.mChineseRegion;
    }

    public boolean isDownGradeLocation() {
        return this.downGradeLocation;
    }

    public boolean isIndoor() {
        return this.mIsIndoor;
    }

    public boolean isLatestAdminVersion() {
        return this.mLatestAdminVersion;
    }

    public boolean isLocationChanged() {
        return this.locationChanged;
    }

    public boolean isOnceLocation() {
        return this.onceLocation;
    }

    public boolean isUpload() {
        return this.sIsUpload;
    }

    public boolean scanBle() {
        return this.scanBle;
    }

    public long timeToStartLocationInMillis() {
        return SystemClock.elapsedRealtime() - this.startLocationElapsedRealtimeMillis;
    }

    public BDLocation getGpsLocation() {
        GpsInfoManager gpsInfoManager;
        BDScanLocationInfo scanLocationInfo;
        BDLocationExtraDataServer bDLocationExtraDataServer = this.mLocationExtraDataServer;
        if (bDLocationExtraDataServer == null || (gpsInfoManager = bDLocationExtraDataServer.getGpsInfoManager()) == null || (scanLocationInfo = gpsInfoManager.getScanLocationInfo()) == null) {
            return null;
        }
        return scanLocationInfo.takeGpsLocation(BDScanLocationInfo.TakeStrategy.lastResult);
    }

    public BDLocation getSysLocation() {
        GpsInfoManager gpsInfoManager;
        BDScanLocationInfo scanLocationInfo;
        BDLocationExtraDataServer bDLocationExtraDataServer = this.mLocationExtraDataServer;
        if (bDLocationExtraDataServer == null || (gpsInfoManager = bDLocationExtraDataServer.getGpsInfoManager()) == null || (scanLocationInfo = gpsInfoManager.getScanLocationInfo()) == null) {
            return null;
        }
        return scanLocationInfo.getSysLocation();
    }

    public LocationOption() {
        this.mAccuracyLevel = 4;
        this.uploadSource = "";
        this.mBpeaAction = "";
        this.mLocateType = -1;
        this.sIsUpload = true;
        this.mTriggerType = 1;
        this.locationTimeOutMs = 30000L;
        this.onceLocation = true;
        this.mHostSwitchThreadDuration = -1L;
        this.mode = 2;
        this.maxCacheTime = 600000L;
        this.geocodeMode = 1;
        this.scanBle = true;
        this.mChineseRegion = true;
        this.mLocateId = GeckoXAdapter.INVALID_BUCKET_ID;
        this.mLightLocationWifiGap = -1L;
    }

    public BDGpsInfo getGpsInfo() {
        GpsInfoManager gpsInfoManager;
        BDScanLocationInfo scanLocationInfo;
        BDLocationExtraDataServer bDLocationExtraDataServer = this.mLocationExtraDataServer;
        if (bDLocationExtraDataServer == null || (gpsInfoManager = bDLocationExtraDataServer.getGpsInfoManager()) == null || (scanLocationInfo = gpsInfoManager.getScanLocationInfo()) == null) {
            return null;
        }
        BDGpsInfo bDGpsInfoTakeGpsInfo = scanLocationInfo.takeGpsInfo(BDScanLocationInfo.TakeStrategy.lastResult);
        BDGnssInfo bDGnssInfoFindNearbyGnssInfo = scanLocationInfo.findNearbyGnssInfo(bDGpsInfoTakeGpsInfo);
        if (bDGpsInfoTakeGpsInfo != null && bDGnssInfoFindNearbyGnssInfo != null) {
            return new BDGpsInfo(bDGpsInfoTakeGpsInfo, bDGnssInfoFindNearbyGnssInfo);
        }
        return bDGpsInfoTakeGpsInfo;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int i;
        long j = this.locationTimeOutMs;
        int i2 = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.interval;
        int i3 = (i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.mHostSwitchThreadDuration;
        int i4 = (((((((((((i3 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + this.mode) * 31) + this.mTriggerType) * 31) + this.mAccuracyLevel) * 31) + this.mLocateType) * 31) + this.geocodeMode) * 31;
        long j4 = this.maxCacheTime;
        int i5 = (((((((((((((i4 + ((int) (j4 ^ (j4 >>> 32)))) * 31) + (this.mIsIndoor ? 1 : 0)) * 31) + (this.sIsUpload ? 1 : 0)) * 31) + (this.mCert ? 1 : 0)) * 31) + (this.onceLocation ? 1 : 0)) * 31) + (this.downGradeLocation ? 1 : 0)) * 31) + (this.mLatestAdminVersion ? 1 : 0)) * 31;
        String str = this.uploadSource;
        int iHashCode4 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i6 = (i5 + iHashCode) * 31;
        Object obj = this.mBpeaCert;
        if (obj != null) {
            iHashCode2 = obj.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i7 = (i6 + iHashCode2) * 31;
        String str2 = this.mBpeaAction;
        if (str2 != null) {
            iHashCode3 = str2.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i8 = (i7 + iHashCode3) * 31;
        String str3 = this.mExtra;
        if (str3 != null) {
            iHashCode4 = str3.hashCode();
        }
        int i9 = (i8 + iHashCode4) * 31;
        long j5 = this.startLocationTime;
        int i10 = (i9 + ((int) (j5 ^ (j5 >>> 32)))) * 31;
        long j6 = this.startLocationElapsedRealtimeMillis;
        long j7 = this.startLocationTimestampInMillis;
        int i11 = (((i10 + ((int) (j6 ^ (j6 >>> 32)))) * 31) + ((int) ((j7 >>> 32) ^ j7))) * 31;
        int i12 = 1231;
        if (this.isCallbackThroughLocateTrace) {
            i = 1231;
        } else {
            i = 1237;
        }
        int i13 = (i11 + i) * 31;
        if (!this.alreadyCallback) {
            i12 = 1237;
        }
        return i13 + i12;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LocationOption{sIsUpload=");
        sb.append(this.sIsUpload);
        sb.append(", locationTimeOutMs=");
        sb.append(this.locationTimeOutMs);
        sb.append(", interval=");
        sb.append(this.interval);
        sb.append(", hostSwitchThreadDuration: ");
        sb.append(this.mHostSwitchThreadDuration);
        sb.append(", mode=");
        sb.append(this.mode);
        sb.append(", triggerType=");
        sb.append(this.mTriggerType);
        sb.append(", triggerType=");
        sb.append(this.mLocateType);
        sb.append(", maxCacheTime=");
        sb.append(this.maxCacheTime);
        sb.append(", getGeocodeMode=");
        sb.append(this.geocodeMode);
        sb.append(", mIsIndoor=");
        sb.append(this.mIsIndoor);
        sb.append(", mCert=");
        sb.append(this.mCert);
        sb.append(", onceLocation=");
        sb.append(this.onceLocation);
        sb.append(", downGradeLocation=");
        sb.append(this.downGradeLocation);
        sb.append(", mLatestAdminVersion=");
        sb.append(this.mLatestAdminVersion);
        sb.append(", mBpeaAction=");
        sb.append(this.mBpeaAction);
        sb.append(", mExtra=");
        sb.append(this.mExtra);
        sb.append(", startLocationTime=");
        sb.append(this.startLocationTime);
        sb.append(", startLocationTimestampInMillis=");
        sb.append(this.startLocationElapsedRealtimeMillis);
        sb.append(", startLocationTimestampInMillis=");
        sb.append(this.startLocationTimestampInMillis);
        sb.append(", isCallbackThroughLocateTrace=");
        sb.append(this.isCallbackThroughLocateTrace);
        sb.append(", alreadyCallback=");
        sb.append(this.alreadyCallback);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setAccuracyLevel(int i) {
        this.mAccuracyLevel = i;
    }

    public void setBackground(boolean z) {
        this.mIsBackground = z;
    }

    public void setBpeaAction(String str) {
        this.mBpeaAction = str;
    }

    public void setBpeaCert(Object obj) {
        this.mBpeaCert = obj;
    }

    public void setCert(boolean z) {
        this.mCert = z;
    }

    public void setChineseRegion(boolean z) {
        this.mChineseRegion = z;
    }

    public void setDownGradeLocation(boolean z) {
        this.downGradeLocation = z;
    }

    public void setExtra(String str) {
        this.mExtra = str;
    }

    public void setGeocodeMode(int i) {
        this.geocodeMode = i;
    }

    public void setHostSwitchThreadDuration(long j) {
        this.mHostSwitchThreadDuration = j;
    }

    public void setIndoor(boolean z) {
        this.mIsIndoor = z;
    }

    public void setInterval(long j) {
        this.interval = j;
    }

    public void setLBSLightLocationTraceLogger(LBSLightLocationTraceLogger lBSLightLocationTraceLogger) {
        this.mLBSLightLocationTraceLogger = lBSLightLocationTraceLogger;
    }

    public void setLastLocationEntity(LastLocationEntity lastLocationEntity) {
        this.mLastLocationEntity = lastLocationEntity;
    }

    public void setLatestAdminVersion(boolean z) {
        this.mLatestAdminVersion = z;
    }

    public void setLightLocation(BDLocation bDLocation) {
        this.mLightLocation = bDLocation;
    }

    public void setLightLocationWifiGap(long j) {
        this.mLightLocationWifiGap = j;
    }

    public void setLocateId(String str) {
        this.mLocateId = str;
    }

    public void setLocateType(int i) {
        this.mLocateType = i;
    }

    public void setLocationChanged(boolean z) {
        this.locationChanged = z;
    }

    public void setLocationExtraBean(LocationExtraBean locationExtraBean) {
        this.locationExtraBean = locationExtraBean;
    }

    public void setLocationExtraDataServer(BDLocationExtraDataServer bDLocationExtraDataServer) {
        this.mLocationExtraDataServer = bDLocationExtraDataServer;
    }

    public void setLocationExtraDataTraceLogger(LocationExtraDataTraceLogger locationExtraDataTraceLogger) {
        this.mLocationExtraDataTraceLogger = locationExtraDataTraceLogger;
    }

    public void setLocationTraceLogger(LocationTraceLogger locationTraceLogger) {
        this.mLocationTraceLogger = locationTraceLogger;
    }

    public void setMaxCacheTime(long j) {
        this.maxCacheTime = j;
    }

    public void setMode(int i) {
        this.mode = i;
    }

    public void setOnceLocation(boolean z) {
        this.onceLocation = z;
    }

    public void setScanBle(boolean z) {
        this.scanBle = z;
    }

    public void setStartLocationTime(long j) {
        this.startLocationTime = j;
    }

    public void setTriggerType(int i) {
        this.mTriggerType = i;
    }

    public void setUpload(boolean z) {
        this.sIsUpload = z;
    }

    public void setUploadInterval(long j) {
        this.mUploadInterval = j;
    }

    public void setUploadSource(String str) {
        this.uploadSource = str;
    }

    public void setLocationTimeOutMs(long j) {
        if (j < 5000) {
            j = 5000;
        }
        this.locationTimeOutMs = j;
    }

    public LocationOption(LocationOption locationOption) {
        this.mAccuracyLevel = 4;
        this.uploadSource = "";
        this.mBpeaAction = "";
        this.mLocateType = -1;
        this.sIsUpload = true;
        this.mTriggerType = 1;
        this.locationTimeOutMs = 30000L;
        this.onceLocation = true;
        this.mHostSwitchThreadDuration = -1L;
        this.mode = 2;
        this.maxCacheTime = 600000L;
        this.geocodeMode = 1;
        this.scanBle = true;
        this.mChineseRegion = true;
        this.mLocateId = GeckoXAdapter.INVALID_BUCKET_ID;
        this.mLightLocationWifiGap = -1L;
        if (locationOption == null) {
            return;
        }
        this.mLightLocationWifiGap = locationOption.mLightLocationWifiGap;
        this.mLastLocationEntity = locationOption.mLastLocationEntity;
        this.locationTimeOutMs = locationOption.locationTimeOutMs;
        this.interval = locationOption.interval;
        this.mHostSwitchThreadDuration = locationOption.mHostSwitchThreadDuration;
        this.mode = locationOption.mode;
        this.maxCacheTime = locationOption.maxCacheTime;
        this.geocodeMode = locationOption.geocodeMode;
        this.mIsIndoor = locationOption.mIsIndoor;
        this.uploadSource = locationOption.uploadSource;
        this.mBpeaCert = locationOption.mBpeaCert;
        this.mBpeaAction = locationOption.mBpeaAction;
        this.mAccuracyLevel = locationOption.mAccuracyLevel;
        this.mTriggerType = locationOption.mTriggerType;
        this.mLocateType = locationOption.mLocateType;
        this.sIsUpload = locationOption.sIsUpload;
        this.onceLocation = locationOption.onceLocation;
        this.downGradeLocation = locationOption.downGradeLocation;
        this.mLatestAdminVersion = locationOption.mLatestAdminVersion;
        this.locationChanged = locationOption.locationChanged;
        this.mCert = locationOption.mCert;
        this.mUploadInterval = locationOption.mUploadInterval;
        this.startLocationTime = locationOption.startLocationTime;
        this.locationExtraBean = locationOption.locationExtraBean;
        this.scanBle = locationOption.scanBle;
        this.mChineseRegion = locationOption.mChineseRegion;
        this.mExtra = locationOption.mExtra;
        this.mLocationTraceLogger = locationOption.mLocationTraceLogger;
        this.mLocationExtraDataTraceLogger = locationOption.mLocationExtraDataTraceLogger;
        this.mIsBackground = locationOption.mIsBackground;
        this.mLocateId = locationOption.mLocateId;
        this.mLBSLightLocationTraceLogger = locationOption.mLBSLightLocationTraceLogger;
        this.mLocationExtraDataServer = locationOption.mLocationExtraDataServer;
        this.mLightLocation = locationOption.mLightLocation;
        this.startLocationElapsedRealtimeMillis = locationOption.startLocationElapsedRealtimeMillis;
        this.startLocationTimestampInMillis = locationOption.startLocationTimestampInMillis;
        this.isCallbackThroughLocateTrace = locationOption.isCallbackThroughLocateTrace;
        this.alreadyCallback = locationOption.alreadyCallback;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocationOption)) {
            return false;
        }
        LocationOption locationOption = (LocationOption) obj;
        if (this.locationTimeOutMs == locationOption.locationTimeOutMs && this.interval == locationOption.interval && this.mHostSwitchThreadDuration == locationOption.mHostSwitchThreadDuration && this.geocodeMode == locationOption.geocodeMode && this.mIsIndoor == locationOption.mIsIndoor && this.sIsUpload == locationOption.sIsUpload && this.onceLocation == locationOption.onceLocation && this.downGradeLocation == locationOption.downGradeLocation && this.mLatestAdminVersion == locationOption.mLatestAdminVersion && this.mCert == locationOption.mCert && this.mTriggerType == locationOption.mTriggerType && this.mLocateType == locationOption.mLocateType && this.mAccuracyLevel == locationOption.mAccuracyLevel && TextUtils.equals(this.uploadSource, locationOption.uploadSource) && this.mBpeaCert == locationOption.mBpeaCert && TextUtils.equals(this.mBpeaAction, locationOption.mBpeaAction) && TextUtils.equals(this.mExtra, locationOption.mExtra) && this.startLocationTime == locationOption.startLocationTime && this.mLastLocationEntity == locationOption.mLastLocationEntity && this.mLightLocationWifiGap == locationOption.mLightLocationWifiGap && this.startLocationElapsedRealtimeMillis == locationOption.startLocationElapsedRealtimeMillis && this.startLocationTimestampInMillis == locationOption.startLocationTimestampInMillis && this.isCallbackThroughLocateTrace == locationOption.isCallbackThroughLocateTrace && this.alreadyCallback == locationOption.alreadyCallback && this.mode == locationOption.mode) {
            return true;
        }
        return false;
    }
}
