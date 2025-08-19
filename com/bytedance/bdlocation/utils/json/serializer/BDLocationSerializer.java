package com.bytedance.bdlocation.utils.json.serializer;

import android.os.Build;
import com.bytedance.bdlocation.BDLocation;
import com.bytedance.bdlocation.log.Logger;
import com.bytedance.bdlocation.utils.json.JsonUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;

/* loaded from: classes41.dex */
public class BDLocationSerializer implements JsonSerializer<BDLocation> {
    @Override // com.google.gson.JsonSerializer
    public JsonElement serialize(BDLocation bDLocation, Type type, JsonSerializationContext jsonSerializationContext) {
        JsonObject jsonObject = new JsonObject();
        try {
            jsonObject.addProperty("mProvider", bDLocation.getProvider());
            jsonObject.addProperty("mAccuracy", Float.valueOf(bDLocation.getAccuracy()));
            jsonObject.addProperty("mAltitude", Double.valueOf(bDLocation.getAltitude()));
            jsonObject.addProperty("mBearing", Float.valueOf(bDLocation.getBearing()));
            int i = Build.VERSION.SDK_INT;
            if (i >= 26) {
                jsonObject.addProperty("mBearingAccuracyDegrees", Float.valueOf(bDLocation.getBearingAccuracyDegrees()));
            }
            jsonObject.addProperty("mElapsedRealtimeNanos", Long.valueOf(bDLocation.getElapsedRealtimeNanos()));
            jsonObject.addProperty("mLatitude", Double.valueOf(bDLocation.getLatitude()));
            jsonObject.addProperty("mLongitude", Double.valueOf(bDLocation.getLongitude()));
            jsonObject.addProperty("mProvider", bDLocation.getProvider());
            jsonObject.addProperty("mSpeed", Float.valueOf(bDLocation.getSpeed()));
            if (i >= 26) {
                jsonObject.addProperty("mSpeedAccuracyMetersPerSecond", Float.valueOf(bDLocation.getSpeedAccuracyMetersPerSecond()));
            }
            jsonObject.addProperty("mTime", Long.valueOf(bDLocation.getTime()));
            if (i >= 26) {
                jsonObject.addProperty("mVerticalAccuracyMeters", Float.valueOf(bDLocation.getVerticalAccuracyMeters()));
            }
            jsonObject.addProperty("mAddress", bDLocation.getAddress());
            jsonObject.addProperty("mCountry", bDLocation.getCountry());
            jsonObject.addProperty("mAdministrativeArea", bDLocation.getAdministrativeArea());
            jsonObject.addProperty("mSubAdministrativeArea", bDLocation.getSubAdministrativeArea());
            jsonObject.addProperty("mCity", bDLocation.getCity());
            jsonObject.addProperty("mDistrict", bDLocation.getDistrict());
            jsonObject.addProperty("mCityCode", bDLocation.getCityCode());
            jsonObject.addProperty("mStreet", bDLocation.getStreet());
            jsonObject.addProperty("mStreetNum", bDLocation.getStreetNum());
            jsonObject.addProperty("mFloor", bDLocation.getFloor());
            jsonObject.addProperty("mLocationMs", Long.valueOf(bDLocation.getLocationMs()));
            jsonObject.addProperty("mLocationSDKName", bDLocation.getLocationSDKName());
            jsonObject.addProperty("mCoordinateSystem", bDLocation.getCoordinateSystem());
            jsonObject.addProperty("mPoi", bDLocation.getPoi());
            jsonObject.addProperty("mLocationType", Integer.valueOf(bDLocation.getLocationType()));
            jsonObject.addProperty("mCountryCode", bDLocation.getCountryCode());
            jsonObject.addProperty("mCountryLocalID", bDLocation.getCountryLocalID());
            jsonObject.addProperty("mLocalID", bDLocation.getLocalID());
            jsonObject.addProperty("mDistrictLocalID", bDLocation.getDistrictLocalID());
            jsonObject.addProperty("mGeoNameID", bDLocation.getGeoNameID());
            jsonObject.addProperty("mGeocodeSDKName", bDLocation.getGeocodeSDKName());
            jsonObject.addProperty("mAoi", bDLocation.getAoi());
            jsonObject.addProperty("mMockDuration", Long.valueOf(bDLocation.getMockDuration()));
            jsonObject.addProperty("mTown", bDLocation.getTown());
            jsonObject.addProperty("mVillage", bDLocation.getVillage());
            jsonObject.addProperty("mCountryId", Long.valueOf(bDLocation.getCountryId()));
            jsonObject.addProperty("mSubdivisionId", Long.valueOf(bDLocation.getSubdivisionId()));
            jsonObject.addProperty("mCityId", Long.valueOf(bDLocation.getCityId()));
            jsonObject.addProperty("mDistrictId", Long.valueOf(bDLocation.getDistrictId()));
            jsonObject.addProperty("mTownId", Long.valueOf(bDLocation.getTownId()));
            jsonObject.addProperty("mVillageId", Long.valueOf(bDLocation.getVillageId()));
            jsonObject.addProperty("mCountryAsciName", bDLocation.getCountryAsciName());
            jsonObject.addProperty("mSubdivisionAsciName", bDLocation.getSubdivisionAsciName());
            jsonObject.addProperty("mCityAsciName", bDLocation.getCityAsciName());
            jsonObject.addProperty("mDistrictAsciName", bDLocation.getDistrictAsciName());
            jsonObject.addProperty("mTownAsciName", bDLocation.getTownAsciName());
            jsonObject.addProperty("mVillageAsciName", bDLocation.getVillageAsciName());
            jsonObject.addProperty("mAdCode", bDLocation.getAdCode());
            jsonObject.addProperty("mIsDisputed", Boolean.valueOf(bDLocation.getIsDisputed()));
            jsonObject.addProperty("mIsCompliance", Boolean.valueOf(bDLocation.getIsCompliance()));
            jsonObject.addProperty("mTrustedLevel", Integer.valueOf(bDLocation.getTrustedLevel()));
            jsonObject.addProperty("mLocationDetail", bDLocation.getLocationDetail());
            jsonObject.addProperty("mSatellites", Integer.valueOf(bDLocation.getSatellites()));
            jsonObject.addProperty("mBuildingId", bDLocation.getBuildingId());
            jsonObject.add("mBdLBSResult", JsonUtil.safeToJsonTree(bDLocation.getBdLBSResult()));
            jsonObject.add("mLocationResult", JsonUtil.safeToJsonTree(bDLocation.getLocationResult()));
            jsonObject.add("mGCJ02", JsonUtil.safeToJsonTree(bDLocation.getGCJ02()));
            jsonObject.add("mPoiEntities", JsonUtil.safeToJsonTree(bDLocation.getPoiEntities()));
            jsonObject.add("mAoiEntities", JsonUtil.safeToJsonTree(bDLocation.getAoiEntities()));
            return jsonObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.ut.jso.serializer.BDLocationSerializer", "ser6", "java/lang/Exception", ProfileManager.VERSION);
            Logger.i(e.getMessage());
            return jsonObject;
        }
    }
}
