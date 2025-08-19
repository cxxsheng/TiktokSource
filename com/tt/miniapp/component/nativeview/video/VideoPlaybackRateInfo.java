package com.tt.miniapp.component.nativeview.video;

import java.util.HashMap;
import java.util.HashSet;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* loaded from: classes16.dex */
public final class VideoPlaybackRateInfo {
    public static final HashSet<Double> DEFAULT;
    public static final VideoPlaybackRateInfo INSTANCE = new VideoPlaybackRateInfo();
    public static final Double[] PLAYBACK_RATE_ARRAY;
    public static final HashMap<String, HashSet<Double>> map;

    static {
        Double dValueOf = Double.valueOf(0.75d);
        Double dValueOf2 = Double.valueOf(1.0d);
        Double dValueOf3 = Double.valueOf(1.25d);
        Double dValueOf4 = Double.valueOf(1.5d);
        Double dValueOf5 = Double.valueOf(2.0d);
        PLAYBACK_RATE_ARRAY = new Double[]{Double.valueOf(0.25d), Double.valueOf(0.5d), dValueOf, dValueOf2, dValueOf3, dValueOf4, Double.valueOf(1.75d), dValueOf5, Double.valueOf(2.5d), Double.valueOf(2.75d), Double.valueOf(3.0d)};
        DEFAULT = SetsKt__SetsKt.hashSetOf(dValueOf, dValueOf2, dValueOf3, dValueOf4, dValueOf5);
        map = new HashMap<>();
    }

    public final HashSet<Double> checkAndConvert(JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() == 0) {
            return null;
        }
        HashSet<Double> hashSet = new HashSet<>();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            double dOptDouble = jSONArray.optDouble(i);
            if (ArraysKt___ArraysKt.contains(PLAYBACK_RATE_ARRAY, Double.valueOf(dOptDouble))) {
                hashSet.add(Double.valueOf(dOptDouble));
            }
        }
        if (jSONArray.length() != 5 || hashSet.size() != 5 || !hashSet.contains(Double.valueOf(1.0d)) || !hashSet.contains(Double.valueOf(2.0d))) {
            return null;
        }
        return hashSet;
    }

    public final boolean isValid(String str, double d) {
        if (str == null) {
            return true;
        }
        HashSet<Double> hashSet = map.get(str);
        if (hashSet != null) {
            return hashSet.contains(Double.valueOf(d));
        }
        return false;
    }

    public final void save(String str, JSONArray jSONArray) {
        HashSet<Double> hashSetCheckAndConvert;
        if (str == null || jSONArray == null || (hashSetCheckAndConvert = checkAndConvert(jSONArray)) == null) {
            return;
        }
        map.put(str, hashSetCheckAndConvert);
    }

    public final boolean isChanged(String str, JSONArray jSONArray) {
        if (str == null) {
            return false;
        }
        HashSet<Double> hashSet = map.get(str);
        if (hashSet == null) {
            hashSet = DEFAULT;
        }
        Intrinsics.checkNotNullExpressionValue(hashSet, "map[videoId] ?: DEFAULT");
        HashSet<Double> hashSetCheckAndConvert = checkAndConvert(jSONArray);
        if (hashSetCheckAndConvert == null) {
            hashSetCheckAndConvert = DEFAULT;
        }
        return !Intrinsics.areEqual(hashSet, hashSetCheckAndConvert);
    }
}
