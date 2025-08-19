package com.bytedance.bdlocation.utils.json.serializer;

import android.location.Location;
import android.os.Build;
import com.bytedance.bdlocation.log.Logger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;

/* loaded from: classes41.dex */
public class LocationSerializer implements JsonSerializer<Location> {
    @Override // com.google.gson.JsonSerializer
    public JsonElement serialize(Location location, Type type, JsonSerializationContext jsonSerializationContext) {
        JsonObject jsonObject = new JsonObject();
        try {
            jsonObject.addProperty("mProvider", location.getProvider());
            jsonObject.addProperty("mAccuracy", Float.valueOf(location.getAccuracy()));
            jsonObject.addProperty("mAltitude", Double.valueOf(location.getAltitude()));
            jsonObject.addProperty("mBearing", Float.valueOf(location.getBearing()));
            int i = Build.VERSION.SDK_INT;
            if (i >= 26) {
                jsonObject.addProperty("mBearingAccuracyDegrees", Float.valueOf(location.getBearingAccuracyDegrees()));
            }
            jsonObject.addProperty("mElapsedRealtimeNanos", Long.valueOf(location.getElapsedRealtimeNanos()));
            jsonObject.addProperty("mLatitude", Double.valueOf(location.getLatitude()));
            jsonObject.addProperty("mLongitude", Double.valueOf(location.getLongitude()));
            jsonObject.addProperty("mProvider", location.getProvider());
            jsonObject.addProperty("mSpeed", Float.valueOf(location.getSpeed()));
            if (i >= 26) {
                jsonObject.addProperty("mSpeedAccuracyMetersPerSecond", Float.valueOf(location.getSpeedAccuracyMetersPerSecond()));
            }
            jsonObject.addProperty("mTime", Long.valueOf(location.getTime()));
            if (i >= 26) {
                jsonObject.addProperty("mVerticalAccuracyMeters", Float.valueOf(location.getVerticalAccuracyMeters()));
                return jsonObject;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.ut.jso.serializer.LocationSerializer", "ser6", "java/lang/Exception", ProfileManager.VERSION);
            Logger.i(e.getMessage());
        }
        return jsonObject;
    }
}
