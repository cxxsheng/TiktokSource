package com.bytedance.bdlocation.utils.json.deserializer;

import android.location.Location;
import android.os.Build;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.reflect.Type;

/* loaded from: classes41.dex */
public class LocationDeserializer implements JsonDeserializer<Location> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.gson.JsonDeserializer
    public Location deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        JsonObject asJsonObject = jsonElement.getAsJsonObject();
        Location location = new Location(asJsonObject.getAsJsonPrimitive("mProvider").getAsString());
        location.setAccuracy(asJsonObject.getAsJsonPrimitive("mAccuracy").getAsFloat());
        location.setAltitude(asJsonObject.getAsJsonPrimitive("mAltitude").getAsFloat());
        location.setBearing(asJsonObject.getAsJsonPrimitive("mBearing").getAsFloat());
        int i = Build.VERSION.SDK_INT;
        if (i >= 26) {
            location.setBearingAccuracyDegrees(asJsonObject.getAsJsonPrimitive("mBearingAccuracyDegrees").getAsFloat());
        }
        location.setElapsedRealtimeNanos(asJsonObject.getAsJsonPrimitive("mElapsedRealtimeNanos").getAsLong());
        location.setLatitude(asJsonObject.getAsJsonPrimitive("mLatitude").getAsDouble());
        location.setLongitude(asJsonObject.getAsJsonPrimitive("mLongitude").getAsDouble());
        location.setProvider(asJsonObject.getAsJsonPrimitive("mProvider").getAsString());
        location.setSpeed(asJsonObject.getAsJsonPrimitive("mSpeed").getAsFloat());
        if (i >= 26) {
            location.setSpeedAccuracyMetersPerSecond(asJsonObject.getAsJsonPrimitive("mSpeedAccuracyMetersPerSecond").getAsFloat());
        }
        location.setTime(asJsonObject.getAsJsonPrimitive("mTime").getAsLong());
        if (i >= 26) {
            location.setVerticalAccuracyMeters(asJsonObject.getAsJsonPrimitive("mVerticalAccuracyMeters").getAsFloat());
        }
        return location;
    }
}
