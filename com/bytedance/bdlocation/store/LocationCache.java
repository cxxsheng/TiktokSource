package com.bytedance.bdlocation.store;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.bdlocation.BDLocation;
import com.bytedance.bdlocation.LocationUtil;
import com.bytedance.bdlocation.client.BDLocationConfig;
import com.bytedance.bdlocation.entity.CacheConditionEntity;
import com.bytedance.bdlocation.log.Logger;
import com.bytedance.bdlocation.permission.PermissionManager;
import com.bytedance.bdlocation.utils.json.JsonUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;

/* loaded from: classes41.dex */
public class LocationCache {
    public static LocationCache sInstance;
    public Context mContext;
    public volatile LocationCacheInfo mLocationCacheInfo;
    public SharedPreferences mSharedPreferences;

    public long getLocationDenyTime() {
        return getLongValue("LocationDenyTime");
    }

    public String getLocationSettings() {
        return getStringValue("bd_location_settings");
    }

    public String getMockWifiName() {
        return getStringValue("MockWifiName");
    }

    public String getPreciseLatLng() {
        return getStringValue("PreciseLatLng");
    }

    public void clearLocalLocationCache() {
        removeKey("location_cache");
        this.mLocationCacheInfo = null;
    }

    public LocationCache() {
        if (this.mContext == null) {
            this.mContext = BDLocationConfig.getContext();
        }
        Context context = this.mContext;
        if (context != null) {
            this.mSharedPreferences = KevaSpAopHook.getSharedPreferences(context, "BDLocationCache", 0);
        }
    }

    public static LocationCache getInstance() {
        if (sInstance == null) {
            synchronized (LocationCache.class) {
                if (sInstance == null) {
                    sInstance = new LocationCache();
                }
            }
        }
        return sInstance;
    }

    private boolean checkCache() {
        if (this.mSharedPreferences == null && BDLocationConfig.getContext() != null) {
            Logger.i("checkCache: BDLocationConfig.getContext() is null");
            Context context = BDLocationConfig.getContext();
            this.mContext = context;
            this.mSharedPreferences = KevaSpAopHook.getSharedPreferences(context, "BDLocationCache", 0);
        }
        if (this.mSharedPreferences != null) {
            return true;
        }
        Logger.i("checkCache: mSharedPreferences is null");
        return false;
    }

    public LocationCacheInfo fastGetLocationCacheUnsafe() {
        Logger.i("fastGetLocationCacheUnsafe executed.");
        LocationCacheInfo locationCacheInfo = this.mLocationCacheInfo;
        if (locationCacheInfo != null) {
            return locationCacheInfo;
        }
        try {
            LocationCacheInfo locationCacheInfoFromCacheInfoJson = fromCacheInfoJson(getStringValue("location_cache"));
            if (locationCacheInfoFromCacheInfoJson == null) {
                return new LocationCacheInfo();
            }
            return locationCacheInfoFromCacheInfoJson;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bdl.sto.LocationCache", "fastGetLocationCacheUnsafe", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.e("fastGetLocationCacheUnsafe error: " + th, th);
            return new LocationCacheInfo();
        }
    }

    public LocationCacheInfo getLocationCache() {
        Logger.i("getLocationCache start");
        if (this.mLocationCacheInfo == null) {
            this.mLocationCacheInfo = fromCacheInfoJson(getStringValue("location_cache"));
            Logger.i("getLocationCache fromCacheInfoJson");
        }
        if (this.mLocationCacheInfo == null) {
            this.mLocationCacheInfo = new LocationCacheInfo();
        }
        return this.mLocationCacheInfo;
    }

    public void setLocateTime(long j) {
        setLongValue("LocateTime", j);
    }

    public void setLocationDenyTime(long j) {
        setLongValue("LocationDenyTime", j);
    }

    public void setMockWifiName(String str) {
        setStringValue("MockWifiName", str);
    }

    public void setPreciseLatLng(String str) {
        setStringValue("PreciseLatLng", str);
    }

    public boolean getBooleanValue(String str) {
        if (!checkCache()) {
            return false;
        }
        return this.mSharedPreferences.getBoolean(str, false);
    }

    public int getIntValue(String str) {
        if (!checkCache()) {
            return 0;
        }
        return this.mSharedPreferences.getInt(str, 0);
    }

    public long getLongValue(String str) {
        if (!checkCache()) {
            return 0L;
        }
        return this.mSharedPreferences.getLong(str, 0L);
    }

    public String getStringValue(String str) {
        if (!checkCache()) {
            return "";
        }
        return this.mSharedPreferences.getString(str, "");
    }

    private void setLocationCache(LocationCacheInfo locationCacheInfo) {
        if (locationCacheInfo == null) {
            return;
        }
        String cacheInfoJson = toCacheInfoJson(locationCacheInfo);
        if (!TextUtils.isEmpty(cacheInfoJson)) {
            setStringValue("location_cache", cacheInfoJson);
            setLocateTime(System.currentTimeMillis());
        }
        this.mLocationCacheInfo = locationCacheInfo;
    }

    private String toCacheInfoJson(LocationCacheInfo locationCacheInfo) {
        if (locationCacheInfo != null) {
            try {
                return JsonUtil.sGson.toJson(locationCacheInfo);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.bdl.sto.LocationCache", "toCacheInfoJson", "java/lang/Throwable", ProfileManager.VERSION);
                Logger.e("BDLocation", th);
            }
        }
        return null;
    }

    public void removeKey(String str) {
        if (!checkCache()) {
            return;
        }
        SharedPreferences.Editor editorEdit = this.mSharedPreferences.edit();
        editorEdit.remove(str);
        editorEdit.commit();
    }

    public void setMockLocation(BDLocation bDLocation) {
        if (this.mLocationCacheInfo == null) {
            this.mLocationCacheInfo = getLocationCache();
        }
        if (this.mLocationCacheInfo == null) {
            this.mLocationCacheInfo = new LocationCacheInfo();
        }
        this.mLocationCacheInfo.setMockLocation(bDLocation);
        setLocationCache(this.mLocationCacheInfo);
    }

    private LocationCacheInfo fromCacheInfoJson(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return (LocationCacheInfo) JsonUtil.sGson.fromJson(str, LocationCacheInfo.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bdl.sto.LocationCache", "fromCacheInfoJson", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.e("BDLocation", th);
            return null;
        }
    }

    public void performLocationChangeNotificationIfNeed(BDLocation bDLocation) {
        LocationCacheInfo locationCacheInfoFromCacheInfoJson = this.mLocationCacheInfo;
        if (locationCacheInfoFromCacheInfoJson == null) {
            locationCacheInfoFromCacheInfoJson = fromCacheInfoJson(getStringValue("location_cache"));
        }
        if (locationCacheInfoFromCacheInfoJson != null) {
            int iCompareLocation = LocationUtil.compareLocation(locationCacheInfoFromCacheInfoJson.getLatestLocation(), bDLocation);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("location-trace-core executeLocationCache:compareLocation range:");
            sb.append(iCompareLocation);
            Logger.d("BDLocationCache", StringBuilderCache.release(sb));
            if (iCompareLocation != -1) {
                BDLocationConfig.notificationLocationChange(iCompareLocation, bDLocation);
                return;
            }
            return;
        }
        Logger.d("BDLocationCache", "location-trace-core executeLocationCache:mLocationCacheInfo==null");
        BDLocationConfig.notificationLocationChange(0, bDLocation);
    }

    public boolean isRecommendLocation(BDLocation bDLocation) {
        if (bDLocation == null) {
            Logger.i("isRecommendLocation location is null");
            return false;
        }
        if (PermissionManager.isApproximateLocation(BDLocationConfig.getContext())) {
            Logger.i("isRecommendLocation is approximate location");
            return true;
        }
        if (bDLocation.getLocationType() == 3) {
            Logger.i("isRecommendLocation location type is BASE_STATION");
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isRecommendLocation location.getAccuracy = ");
        sb.append(bDLocation.getAccuracy());
        Logger.i(StringBuilderCache.release(sb));
        if (bDLocation.getAccuracy() > BDLocationConfig.getTailAccuracyThreshold()) {
            Logger.i("isRecommendLocation accuracy exceeds threshold");
            return false;
        }
        if (bDLocation.isRecommendWifiResults()) {
            return true;
        }
        Logger.i("isRecommendLocation wifi cache time exceeds threshold");
        return false;
    }

    public void setBooleanValue(String str, boolean z) {
        if (!checkCache()) {
            return;
        }
        SharedPreferences.Editor editorEdit = this.mSharedPreferences.edit();
        editorEdit.putBoolean(str, z);
        editorEdit.apply();
    }

    public void setIntValue(String str, int i) {
        if (!checkCache()) {
            return;
        }
        SharedPreferences.Editor editorEdit = this.mSharedPreferences.edit();
        editorEdit.putInt(str, i);
        editorEdit.apply();
    }

    public void setLocationSettings(Context context, String str) {
        if (context == null) {
            return;
        }
        if (this.mSharedPreferences == null) {
            this.mSharedPreferences = KevaSpAopHook.getSharedPreferences(context, "BDLocationCache", 0);
        }
        setStringValue("bd_location_settings", str);
    }

    public void setLongValue(String str, long j) {
        if (!checkCache()) {
            return;
        }
        SharedPreferences.Editor editorEdit = this.mSharedPreferences.edit();
        editorEdit.putLong(str, j);
        editorEdit.apply();
    }

    public void setStringValue(String str, String str2) {
        if (!checkCache()) {
            return;
        }
        SharedPreferences.Editor editorEdit = this.mSharedPreferences.edit();
        editorEdit.putString(str, str2);
        editorEdit.apply();
    }

    public void executeLocationCache(BDLocation bDLocation, boolean z, boolean z2) {
        executeLocationCache(bDLocation, null, z, z2);
    }

    public void executeWithoutLocationCache(long j, CacheConditionEntity cacheConditionEntity, boolean z) {
        if (!BDLocationConfig.isUseCacheCondition()) {
            return;
        }
        if (this.mLocationCacheInfo == null) {
            this.mLocationCacheInfo = getLocationCache();
        }
        this.mLocationCacheInfo.setLatestLocationCacheCondition(cacheConditionEntity.getConditionCode());
        this.mLocationCacheInfo.setLatestLocationCacheTime(j);
        if (z) {
            this.mLocationCacheInfo.setNextGpsScanInterval(BDLocationConfig.getGpsScanInterval());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("executeWithoutLocationCache: nextGpsScanInterval = ");
            sb.append(BDLocationConfig.getGpsScanInterval());
            Logger.i(StringBuilderCache.release(sb));
        }
        Logger.d("BDLocationCache", "executeWithoutLocationCache");
        setLocationCache(this.mLocationCacheInfo);
    }

    public void executeLocationCache(BDLocation bDLocation, CacheConditionEntity cacheConditionEntity, boolean z, boolean z2) {
        String address;
        if (this.mLocationCacheInfo == null) {
            this.mLocationCacheInfo = getLocationCache();
        }
        if (z2) {
            performLocationChangeNotificationIfNeed(bDLocation);
        }
        if (this.mLocationCacheInfo == null) {
            this.mLocationCacheInfo = new LocationCacheInfo();
        }
        this.mLocationCacheInfo.setLatestLocation(bDLocation);
        if (BDLocationConfig.isUseCacheCondition() && cacheConditionEntity != null) {
            this.mLocationCacheInfo.setLatestLocationCacheCondition(cacheConditionEntity.getConditionCode());
            this.mLocationCacheInfo.setLatestLocationCacheTime(bDLocation.getLocationMs());
        }
        if (z) {
            this.mLocationCacheInfo.setNextGpsScanInterval(BDLocationConfig.getGpsScanInterval());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("executeLocationCache: nextGpsScanInterval = ");
            sb.append(BDLocationConfig.getGpsScanInterval());
            Logger.i(StringBuilderCache.release(sb));
        }
        if (BDLocationConfig.enableTailLocateOptimize()) {
            this.mLocationCacheInfo.setRecommendLocation(isRecommendLocation(bDLocation));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("ConnectManager:setLatestLocation is executed and location is ");
        if (bDLocation == null) {
            address = "";
        } else {
            address = bDLocation.getAddress();
        }
        sb2.append(address);
        Logger.d(StringBuilderCache.release(sb2));
        setLocationCache(this.mLocationCacheInfo);
    }
}
