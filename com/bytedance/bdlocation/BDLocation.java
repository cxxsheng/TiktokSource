package com.bytedance.bdlocation;

import android.location.Location;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.bdlocation.client.BDPoint;
import com.bytedance.bdlocation.entity.GeoPoiEntity;
import com.bytedance.bdlocation.entity.PoiInfoEntity;
import com.bytedance.bdlocation.exception.BDLocationException;
import com.bytedance.bdlocation.log.Logger;
import com.bytedance.bdlocation.network.model.BdLBSResult;
import com.bytedance.bdlocation.network.model.LocationResult;
import com.bytedance.bdlocation.network.response.LocInfoRspData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;

/* loaded from: classes41.dex */
public class BDLocation extends Location {
    public BDLocationException exception;
    public transient boolean isCache;
    public int mAccuracyLevel;
    public String mAdCode;
    public String mAddress;
    public String mAdministrativeArea;
    public String mAoi;
    public List<PoiInfoEntity> mAoiEntities;
    public BdLBSResult mBdLBSResult;
    public float mBearing;
    public String mBuildingId;
    public String mCity;
    public String mCityAsciName;
    public String mCityCode;
    public long mCityId;
    public String mCoordinateSystem;
    public String mCountry;
    public String mCountryAsciName;
    public String mCountryCode;
    public long mCountryId;
    public String mCountryLocalID;
    public String mDistrict;
    public String mDistrictAsciName;
    public long mDistrictId;
    public String mDistrictLocalID;
    public String mExtra;
    public String mFloor;
    public BDPoint mGCJ02;
    public List<GeoPoiEntity> mGeoAoiList;
    public String mGeoFormattedAddress;
    public String mGeoNameID;
    public List<GeoPoiEntity> mGeoPoiList;
    public String mGeocodeSDKName;
    public boolean mHasServerLatLng;
    public boolean mIsCompliance;
    public boolean mIsDisputed;
    public boolean mIsMock;
    public boolean mIsRecommendWifiResults;
    public boolean mIsServerLocateSuccess;
    public double mLatitude;
    public LocInfoRspData mLocInfoRsp;
    public String mLocalID;
    public String mLocationDetail;
    public BDLocationException mLocationException;
    public long mLocationMs;
    public LocationResult mLocationResult;
    public String mLocationSDKName;
    public int mLocationType;
    public double mLongitude;
    public long mMockDuration;
    public String mPoi;
    public List<PoiInfoEntity> mPoiEntities;
    public int mSatellites;
    public String mServerLocateMethod;
    public float mSpeed;
    public String mStreet;
    public String mStreetNum;
    public String mSubAdministrativeArea;
    public String mSubdivisionAsciName;
    public long mSubdivisionId;
    public String mSubmitLogId;
    public transient Location mThirdPartLocation;
    public String mTown;
    public String mTownAsciName;
    public long mTownId;
    public int mTrustedLevel;
    public String mVillage;
    public String mVillageAsciName;
    public long mVillageId;

    public int getAccuracyLevel() {
        return this.mAccuracyLevel;
    }

    public String getAdCode() {
        return this.mAdCode;
    }

    public String getAddress() {
        return this.mAddress;
    }

    public String getAdministrativeArea() {
        return this.mAdministrativeArea;
    }

    public String getAoi() {
        return this.mAoi;
    }

    public List<PoiInfoEntity> getAoiEntities() {
        return this.mAoiEntities;
    }

    public BdLBSResult getBdLBSResult() {
        return this.mBdLBSResult;
    }

    @Override // android.location.Location
    public float getBearing() {
        return this.mBearing;
    }

    public String getBuildingId() {
        return this.mBuildingId;
    }

    public String getCity() {
        return this.mCity;
    }

    public String getCityAsciName() {
        return this.mCityAsciName;
    }

    public String getCityCode() {
        return this.mCityCode;
    }

    public long getCityId() {
        return this.mCityId;
    }

    public String getCoordinateSystem() {
        return this.mCoordinateSystem;
    }

    public String getCountry() {
        return this.mCountry;
    }

    public String getCountryAsciName() {
        return this.mCountryAsciName;
    }

    public String getCountryCode() {
        return this.mCountryCode;
    }

    public long getCountryId() {
        return this.mCountryId;
    }

    public String getCountryLocalID() {
        return this.mCountryLocalID;
    }

    public String getDistrict() {
        return this.mDistrict;
    }

    public String getDistrictAsciName() {
        return this.mDistrictAsciName;
    }

    public long getDistrictId() {
        return this.mDistrictId;
    }

    public String getDistrictLocalID() {
        return this.mDistrictLocalID;
    }

    public BDLocationException getException() {
        return this.exception;
    }

    public String getExtra() {
        return this.mExtra;
    }

    public String getFloor() {
        return this.mFloor;
    }

    public BDPoint getGCJ02() {
        return this.mGCJ02;
    }

    public List<GeoPoiEntity> getGeoAoiList() {
        return this.mGeoAoiList;
    }

    public String getGeoFormattedAddress() {
        return this.mGeoFormattedAddress;
    }

    public String getGeoNameID() {
        return this.mGeoNameID;
    }

    public List<GeoPoiEntity> getGeoPoiList() {
        return this.mGeoPoiList;
    }

    public String getGeocodeSDKName() {
        return this.mGeocodeSDKName;
    }

    public boolean getIsCompliance() {
        return this.mIsCompliance;
    }

    public boolean getIsDisputed() {
        return this.mIsDisputed;
    }

    @Override // android.location.Location
    public double getLatitude() {
        return this.mLatitude;
    }

    public LocInfoRspData getLocInfoRsp() {
        return this.mLocInfoRsp;
    }

    public String getLocalID() {
        return this.mLocalID;
    }

    public String getLocationDetail() {
        return this.mLocationDetail;
    }

    public BDLocationException getLocationException() {
        return this.mLocationException;
    }

    public long getLocationMs() {
        return this.mLocationMs;
    }

    public LocationResult getLocationResult() {
        return this.mLocationResult;
    }

    public String getLocationSDKName() {
        return this.mLocationSDKName;
    }

    public int getLocationType() {
        return this.mLocationType;
    }

    @Override // android.location.Location
    public double getLongitude() {
        return this.mLongitude;
    }

    public long getMockDuration() {
        return this.mMockDuration;
    }

    public String getPoi() {
        return this.mPoi;
    }

    public List<PoiInfoEntity> getPoiEntities() {
        return this.mPoiEntities;
    }

    public int getSatellites() {
        return this.mSatellites;
    }

    public String getServerLocateMethod() {
        return this.mServerLocateMethod;
    }

    @Override // android.location.Location
    public float getSpeed() {
        return this.mSpeed;
    }

    public String getStreet() {
        return this.mStreet;
    }

    public String getStreetNum() {
        return this.mStreetNum;
    }

    public String getSubAdministrativeArea() {
        return this.mSubAdministrativeArea;
    }

    public String getSubdivisionAsciName() {
        return this.mSubdivisionAsciName;
    }

    public long getSubdivisionId() {
        return this.mSubdivisionId;
    }

    public String getSubmitLogId() {
        return this.mSubmitLogId;
    }

    public Location getThirdPartLocation() {
        return this.mThirdPartLocation;
    }

    public String getTown() {
        return this.mTown;
    }

    public String getTownAsciName() {
        return this.mTownAsciName;
    }

    public long getTownId() {
        return this.mTownId;
    }

    public int getTrustedLevel() {
        return this.mTrustedLevel;
    }

    public String getVillage() {
        return this.mVillage;
    }

    public String getVillageAsciName() {
        return this.mVillageAsciName;
    }

    public long getVillageId() {
        return this.mVillageId;
    }

    public boolean hasServerLatLng() {
        return this.mHasServerLatLng;
    }

    public boolean isCache() {
        return this.isCache;
    }

    @Override // android.location.Location
    public boolean isMock() {
        return this.mIsMock;
    }

    public boolean isRecommendWifiResults() {
        return this.mIsRecommendWifiResults;
    }

    public boolean isServerLocateSuccess() {
        return this.mIsServerLocateSuccess;
    }

    public boolean hasLBSResult() {
        if (this.mBdLBSResult != null) {
            return true;
        }
        return false;
    }

    public boolean hasAddress() {
        if (TextUtils.isEmpty(this.mAddress) && TextUtils.isEmpty(this.mCountry) && TextUtils.isEmpty(this.mAdministrativeArea) && TextUtils.isEmpty(this.mSubAdministrativeArea) && TextUtils.isEmpty(this.mCity) && TextUtils.isEmpty(this.mDistrict)) {
            return false;
        }
        return true;
    }

    public boolean isEmpty() {
        if (Double.compare(this.mLatitude, 0.0d) == 0 && Double.compare(this.mLongitude, 0.0d) == 0 && TextUtils.isEmpty(this.mAddress) && TextUtils.isEmpty(this.mCountry) && TextUtils.isEmpty(this.mAdministrativeArea) && TextUtils.isEmpty(this.mSubAdministrativeArea) && TextUtils.isEmpty(this.mCity) && TextUtils.isEmpty(this.mDistrict)) {
            return true;
        }
        return false;
    }

    @Override // android.location.Location
    public String toString() {
        String string;
        try {
            string = this.mThirdPartLocation.toString();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.BDLocation", "tstr", "java/lang/Exception", ProfileManager.VERSION);
            string = "error toString()";
        }
        return "BDLocation{mAddress='" + this.mAddress + "', mCountry='" + this.mCountry + "', mAdministrativeArea='" + this.mAdministrativeArea + "', mSubAdministrativeArea='" + this.mSubAdministrativeArea + "', mCity='" + this.mCity + "', mDistrict='" + this.mDistrict + "', mTown='" + this.mTown + "', mVillage='" + this.mVillage + "', mCityCode='" + this.mCityCode + "', mAdCode='" + this.mAdCode + "', mLatitude=" + this.mLatitude + ", mLongitude=" + this.mLongitude + ", mStreet='" + this.mStreet + "', mStreetNum='" + this.mStreetNum + "', mFloor='" + this.mFloor + "', mLocationMs=" + this.mLocationMs + ", mThirdPartLocation=" + string + ", mLocationSDKName='" + this.mLocationSDKName + "', mPoi='" + this.mPoi + "', mGCJ02=" + this.mGCJ02 + ", mLocationType=" + this.mLocationType + ", isCache=" + this.isCache + ", mCountryCode=" + this.mCountryCode + ", mCountryLocalID='" + this.mCountryLocalID + "', mLocalID='" + this.mLocalID + "', mDistrictLocalID='" + this.mDistrictLocalID + "', mGeoNameID='" + this.mGeoNameID + "', mSubdivisionId='" + this.mSubdivisionId + "', mBdLBSResult=" + this.mBdLBSResult + ", mLocationResult=" + this.mLocationResult + ", mGeocodeSDKName='" + this.mGeocodeSDKName + "', mAoi='" + this.mAoi + "', mIsDisputed='" + this.mIsDisputed + "', mIsCompliance='" + this.mIsCompliance + "', mCoordinateSystem='" + this.mCoordinateSystem + "', mBearing='" + this.mBearing + "', mSpeed='" + this.mSpeed + "', mTrustedLevel='" + this.mTrustedLevel + "', mLocationDetail='" + this.mLocationDetail + "', mSatellites='" + this.mSatellites + "', mPoiEntities='" + this.mPoiEntities + "', mAoiEntities='" + this.mAoiEntities + "', mBuildingId='" + this.mBuildingId + "'}";
    }

    public void setAdCode(String str) {
        this.mAdCode = str;
    }

    public void setAddress(String str) {
        this.mAddress = str;
    }

    public void setAdministrativeArea(String str) {
        this.mAdministrativeArea = str;
    }

    public void setAoi(String str) {
        this.mAoi = str;
    }

    public void setAoiEntities(List<PoiInfoEntity> list) {
        this.mAoiEntities = list;
    }

    public void setBdLBSResult(BdLBSResult bdLBSResult) {
        this.mBdLBSResult = bdLBSResult;
    }

    @Override // android.location.Location
    public void setBearing(float f) {
        this.mBearing = f;
    }

    public void setBuildingId(String str) {
        this.mBuildingId = str;
    }

    public void setCache(boolean z) {
        this.isCache = z;
    }

    public void setCity(String str) {
        this.mCity = str;
    }

    public void setCityAsciName(String str) {
        this.mCityAsciName = str;
    }

    public void setCityCode(String str) {
        this.mCityCode = str;
    }

    public void setCityId(long j) {
        this.mCityId = j;
    }

    public void setCoordinateSystem(String str) {
        this.mCoordinateSystem = str;
    }

    public void setCountry(String str) {
        this.mCountry = str;
    }

    public void setCountryAsciName(String str) {
        this.mCountryAsciName = str;
    }

    public void setCountryCode(String str) {
        this.mCountryCode = str;
    }

    public void setCountryId(long j) {
        this.mCountryId = j;
    }

    public void setCountryLocalID(String str) {
        this.mCountryLocalID = str;
    }

    public void setDistrict(String str) {
        this.mDistrict = str;
    }

    public void setDistrictAsciName(String str) {
        this.mDistrictAsciName = str;
    }

    public void setDistrictId(long j) {
        this.mDistrictId = j;
    }

    public void setDistrictLocalID(String str) {
        this.mDistrictLocalID = str;
    }

    public void setException(BDLocationException bDLocationException) {
        this.exception = bDLocationException;
    }

    public void setExtra(String str) {
        this.mExtra = str;
    }

    public void setFloor(String str) {
        this.mFloor = str;
    }

    public void setGCJ02(BDPoint bDPoint) {
        this.mGCJ02 = bDPoint;
    }

    public void setGeoAoiList(List<GeoPoiEntity> list) {
        this.mGeoAoiList = list;
    }

    public void setGeoFormattedAddress(String str) {
        this.mGeoFormattedAddress = str;
    }

    public void setGeoNameID(String str) {
        this.mGeoNameID = str;
    }

    public void setGeoPoiList(List<GeoPoiEntity> list) {
        this.mGeoPoiList = list;
    }

    public void setGeocodeSDKName(String str) {
        this.mGeocodeSDKName = str;
    }

    public void setHasServerLatLng(boolean z) {
        this.mHasServerLatLng = z;
    }

    public void setIsCompliance(boolean z) {
        this.mIsCompliance = z;
    }

    public void setIsDisputed(boolean z) {
        this.mIsDisputed = z;
    }

    public void setLocInfoRsp(LocInfoRspData locInfoRspData) {
        this.mLocInfoRsp = locInfoRspData;
    }

    public void setLocalID(String str) {
        this.mLocalID = str;
    }

    public void setLocationDetail(String str) {
        this.mLocationDetail = str;
    }

    public void setLocationException(BDLocationException bDLocationException) {
        this.mLocationException = bDLocationException;
    }

    public void setLocationMs(long j) {
        this.mLocationMs = j;
    }

    public void setLocationResult(LocationResult locationResult) {
        this.mLocationResult = locationResult;
    }

    public void setLocationSDKName(String str) {
        this.mLocationSDKName = str;
    }

    public void setLocationType(int i) {
        this.mLocationType = i;
    }

    @Override // android.location.Location
    public void setMock(boolean z) {
        this.mIsMock = z;
    }

    public void setMockDuration(long j) {
        this.mMockDuration = j;
    }

    public void setPoi(String str) {
        this.mPoi = str;
    }

    public void setPoiEntities(List<PoiInfoEntity> list) {
        this.mPoiEntities = list;
    }

    public void setRecommendWifiResults(boolean z) {
        this.mIsRecommendWifiResults = z;
    }

    public void setSatellites(int i) {
        this.mSatellites = i;
    }

    public void setServerLocateMethod(String str) {
        this.mServerLocateMethod = str;
    }

    public void setServerLocateSuccess(boolean z) {
        this.mIsServerLocateSuccess = z;
    }

    @Override // android.location.Location
    public void setSpeed(float f) {
        this.mSpeed = f;
    }

    public void setStreet(String str) {
        this.mStreet = str;
    }

    public void setStreetNum(String str) {
        this.mStreetNum = str;
    }

    public void setSubAdministrativeArea(String str) {
        this.mSubAdministrativeArea = str;
    }

    public void setSubdivisionAsciName(String str) {
        this.mSubdivisionAsciName = str;
    }

    public void setSubdivisionId(long j) {
        this.mSubdivisionId = j;
    }

    public void setSubmitLogId(String str) {
        this.mSubmitLogId = str;
    }

    public void setThirdPartLocation(Location location) {
        this.mThirdPartLocation = location;
    }

    public void setTown(String str) {
        this.mTown = str;
    }

    public void setTownAsciName(String str) {
        this.mTownAsciName = str;
    }

    public void setTownId(long j) {
        this.mTownId = j;
    }

    public void setTrustedLevel(int i) {
        this.mTrustedLevel = i;
    }

    public void setVillage(String str) {
        this.mVillage = str;
    }

    public void setVillageAsciName(String str) {
        this.mVillageAsciName = str;
    }

    public void setVillageId(long j) {
        this.mVillageId = j;
    }

    public void setAccuracyLevel(int i) {
        this.mAccuracyLevel = i;
        transformLocationForLevel(i);
    }

    @Override // android.location.Location
    public void setLatitude(double d) {
        super.setLatitude(d);
        this.mLatitude = d;
    }

    @Override // android.location.Location
    public void setLongitude(double d) {
        super.setLongitude(d);
        this.mLongitude = d;
    }

    private int transProvider(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        if ("gps".equalsIgnoreCase(str)) {
            return 1;
        }
        if (!"network".equalsIgnoreCase(str) && !"bd_lbs".equalsIgnoreCase(str) && !"lbs".equalsIgnoreCase(str)) {
            return 0;
        }
        return 4;
    }

    public void transformLocationForLevel(int i) {
        if (i == 4) {
            return;
        }
        setLatitude(0.0d);
        setLongitude(0.0d);
        setTown("");
        setTownId(0L);
        setTownAsciName("");
        setAddress("");
        if (i == 0) {
            setAdministrativeArea("");
            setSubdivisionId(0L);
            setSubdivisionAsciName("");
            setCity("");
            setCityId(0L);
            setCityAsciName("");
            setCityCode("");
            setDistrict("");
            setDistrictId(0L);
            setDistrictLocalID("");
            setDistrictAsciName("");
            return;
        }
        if (i == 1) {
            setCity("");
            setCityId(0L);
            setCityAsciName("");
            setCityCode("");
            setDistrict("");
            setDistrictId(0L);
            setDistrictLocalID("");
            setDistrictAsciName("");
            return;
        }
        if (i != 2) {
            return;
        }
        setDistrict("");
        setDistrictId(0L);
        setDistrictLocalID("");
        setDistrictAsciName("");
    }

    private void superLocation(Location location) {
        try {
            setProvider(location.getProvider());
            setTime(location.getTime());
            int i = Build.VERSION.SDK_INT;
            setElapsedRealtimeNanos(location.getElapsedRealtimeNanos());
            setLatitude(location.getLatitude());
            setLongitude(location.getLongitude());
            setAltitude(location.getAltitude());
            setSpeed(location.getSpeed());
            setBearing(location.getBearing());
            setAccuracy(location.getAccuracy());
            if (i >= 26) {
                setVerticalAccuracyMeters(location.getVerticalAccuracyMeters());
                setSpeedAccuracyMetersPerSecond(location.getSpeedAccuracyMetersPerSecond());
                setBearingAccuracyDegrees(location.getBearingAccuracyDegrees());
                if (i >= 29) {
                    setElapsedRealtimeUncertaintyNanos(location.getElapsedRealtimeUncertaintyNanos());
                }
            }
            setExtras(location.getExtras());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.BDLocation", "superLocation", "java/lang/Exception", ProfileManager.VERSION);
            Logger.i(e.getMessage());
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BDLocation(BDLocation bDLocation) {
        String provider;
        if (bDLocation == null) {
            provider = "";
        } else {
            provider = bDLocation.getProvider();
        }
        super(provider);
        this.exception = null;
        this.mCoordinateSystem = "wgs84";
        this.mAccuracyLevel = 4;
        this.mExtra = "";
        this.mServerLocateMethod = "unknown";
        this.mIsRecommendWifiResults = true;
        if (bDLocation == null) {
            return;
        }
        superLocation(bDLocation);
        this.mThirdPartLocation = bDLocation.mThirdPartLocation;
        this.mAddress = bDLocation.mAddress;
        this.mCountry = bDLocation.mCountry;
        this.mCountryId = bDLocation.mCountryId;
        this.mAdministrativeArea = bDLocation.mAdministrativeArea;
        this.mSubdivisionId = bDLocation.mSubdivisionId;
        this.mSubAdministrativeArea = bDLocation.mSubAdministrativeArea;
        this.mCity = bDLocation.mCity;
        this.mCityId = bDLocation.mCityId;
        this.mDistrict = bDLocation.mDistrict;
        this.mDistrictId = bDLocation.mDistrictId;
        this.mTown = bDLocation.mTown;
        this.mTownId = bDLocation.mTownId;
        this.mVillage = bDLocation.mVillage;
        this.mVillageId = bDLocation.mVillageId;
        this.mCountryAsciName = bDLocation.mCountryAsciName;
        this.mSubdivisionAsciName = bDLocation.mSubdivisionAsciName;
        this.mCityAsciName = bDLocation.mCityAsciName;
        this.mDistrictAsciName = bDLocation.mDistrictAsciName;
        this.mTownAsciName = bDLocation.mTownAsciName;
        this.mVillageAsciName = bDLocation.mVillageAsciName;
        this.mCityCode = bDLocation.mCityCode;
        this.mAdCode = bDLocation.mAdCode;
        setLatitude(bDLocation.getLatitude());
        setLongitude(bDLocation.getLongitude());
        this.mLocationMs = bDLocation.mLocationMs;
        this.mStreet = bDLocation.mStreet;
        this.mStreetNum = bDLocation.mStreetNum;
        this.mFloor = bDLocation.mFloor;
        this.mLocationSDKName = bDLocation.mLocationSDKName;
        this.mGCJ02 = bDLocation.mGCJ02;
        this.mPoi = bDLocation.mPoi;
        this.mLocationType = bDLocation.mLocationType;
        this.isCache = bDLocation.isCache;
        this.mCountryCode = bDLocation.mCountryCode;
        this.mCountryLocalID = bDLocation.mCountryLocalID;
        this.mLocalID = bDLocation.mLocalID;
        this.mDistrictLocalID = bDLocation.mDistrictLocalID;
        this.mGeoNameID = bDLocation.mGeoNameID;
        this.mBdLBSResult = bDLocation.mBdLBSResult;
        this.mLocationResult = bDLocation.mLocationResult;
        this.mGeocodeSDKName = bDLocation.mGeocodeSDKName;
        this.mAoi = bDLocation.mAoi;
        this.mIsDisputed = bDLocation.mIsDisputed;
        this.mIsCompliance = bDLocation.mIsCompliance;
        this.mCoordinateSystem = bDLocation.mCoordinateSystem;
        this.mLocationException = bDLocation.mLocationException;
        this.mPoiEntities = bDLocation.mPoiEntities;
        this.mAoiEntities = bDLocation.mAoiEntities;
        this.mBearing = bDLocation.mBearing;
        this.mSpeed = bDLocation.mSpeed;
        this.mTrustedLevel = bDLocation.mTrustedLevel;
        this.mLocationDetail = bDLocation.mLocationDetail;
        this.mSatellites = bDLocation.mSatellites;
        this.mBuildingId = bDLocation.mBuildingId;
        this.mMockDuration = bDLocation.mMockDuration;
        this.mSubmitLogId = bDLocation.mSubmitLogId;
        this.mExtra = bDLocation.mExtra;
        this.mIsMock = bDLocation.mIsMock;
        this.mServerLocateMethod = bDLocation.mServerLocateMethod;
        this.mHasServerLatLng = bDLocation.mHasServerLatLng;
        this.mIsServerLocateSuccess = bDLocation.mIsServerLocateSuccess;
        this.mIsRecommendWifiResults = bDLocation.mIsRecommendWifiResults;
        this.mGeoAoiList = bDLocation.mGeoAoiList;
        this.mGeoPoiList = bDLocation.mGeoPoiList;
        this.mGeoFormattedAddress = bDLocation.mGeoFormattedAddress;
    }

    public BDLocation(String str, String str2) {
        super(str);
        this.mCoordinateSystem = "wgs84";
        this.mAccuracyLevel = 4;
        this.mExtra = "";
        this.mServerLocateMethod = "unknown";
        this.mIsRecommendWifiResults = true;
        this.mLocationSDKName = str2;
        this.mLocationType = transProvider(str);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BDLocation(Location location, String str) {
        String provider;
        if (location == null) {
            provider = "";
        } else {
            provider = location.getProvider();
        }
        super(provider);
        this.exception = null;
        this.mCoordinateSystem = "wgs84";
        this.mAccuracyLevel = 4;
        this.mExtra = "";
        this.mServerLocateMethod = "unknown";
        this.mIsRecommendWifiResults = true;
        if (location == null) {
            return;
        }
        superLocation(location);
        this.mLatitude = location.getLatitude();
        this.mLongitude = location.getLongitude();
        this.mLocationMs = System.currentTimeMillis();
        this.mThirdPartLocation = location;
        this.mLocationSDKName = str;
        this.mLocationType = transProvider(location.getProvider());
        this.mBearing = location.getBearing();
        this.mSpeed = location.getSpeed();
    }
}
