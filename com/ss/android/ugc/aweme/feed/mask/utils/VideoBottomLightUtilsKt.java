package com.ss.android.ugc.aweme.feed.mask.utils;

import X.C20101313eC;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MainArchCommon;
import com.ss.android.ugc.aweme.feed.model.MessageLightInfo;
import com.ss.android.ugc.aweme.feed.model.Video;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class VideoBottomLightUtilsKt {
    public static final Map<String, Float> LIZ;

    static {
        Map<String, Float> mapSynchronizedMap = Collections.synchronizedMap(new LinkedHashMap<String, Float>() { // from class: com.ss.android.ugc.aweme.feed.mask.utils.VideoBottomLightUtilsKt$videoBrightNess$1
            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<Map.Entry<String, Float>> entrySet() {
                return getEntries();
            }

            public /* bridge */ Set<Map.Entry<String, Float>> getEntries() {
                return super.entrySet();
            }

            public /* bridge */ Set<String> getKeys() {
                return super.keySet();
            }

            public /* bridge */ int getSize() {
                return super.size();
            }

            public /* bridge */ Collection<Float> getValues() {
                return super.values();
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<String> keySet() {
                return getKeys();
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ int size() {
                return getSize();
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Collection<Float> values() {
                return getValues();
            }

            public /* bridge */ boolean containsKey(String str) {
                return super.containsKey((Object) str);
            }

            public /* bridge */ boolean containsValue(Float f) {
                return super.containsValue((Object) f);
            }

            public /* bridge */ Float get(String str) {
                return (Float) super.get((Object) str);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsKey(Object obj) {
                if (!(obj instanceof String)) {
                    return false;
                }
                return containsKey((String) obj);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsValue(Object obj) {
                if (!(obj instanceof Float)) {
                    return false;
                }
                return containsValue((Float) obj);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object get(Object obj) {
                if (!(obj instanceof String)) {
                    return null;
                }
                return get((String) obj);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Float remove(Object obj) {
                if (!(obj instanceof String)) {
                    return null;
                }
                return remove((String) obj);
            }

            @Override // java.util.LinkedHashMap
            public boolean removeEldestEntry(Map.Entry<String, Float> entry) {
                if (size() > 50) {
                    return true;
                }
                return false;
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Float get(Object obj) {
                if (!(obj instanceof String)) {
                    return null;
                }
                return get((String) obj);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object remove(Object obj) {
                if (!(obj instanceof String)) {
                    return null;
                }
                return remove((String) obj);
            }

            public /* bridge */ Float remove(String str) {
                return (Float) super.remove((Object) str);
            }

            public /* bridge */ Float getOrDefault(String str, Float f) {
                return (Float) super.getOrDefault((Object) str, (String) f);
            }

            public /* bridge */ boolean remove(String str, Float f) {
                return super.remove((Object) str, (Object) f);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
                if (!(obj instanceof String)) {
                    return obj2;
                }
                return getOrDefault((String) obj, (Float) obj2);
            }

            public final /* bridge */ Float getOrDefault(Object obj, Float f) {
                if (!(obj instanceof String)) {
                    return f;
                }
                return getOrDefault((String) obj, f);
            }

            @Override // java.util.HashMap, java.util.Map
            public final /* bridge */ boolean remove(Object obj, Object obj2) {
                if (!(obj instanceof String) || !(obj2 instanceof Float)) {
                    return false;
                }
                return remove((String) obj, (Float) obj2);
            }
        });
        Intrinsics.checkNotNullExpressionValue(mapSynchronizedMap, "synchronizedMap(...)");
        LIZ = mapSynchronizedMap;
    }

    public static final Pair<Float, Float> LIZ(Aweme aweme) {
        float fDoubleValue;
        float f;
        int duration;
        MainArchCommon mainArchCommon;
        MessageLightInfo messageLightInfo;
        List<Double> lightInfoIn60;
        double dDoubleValue;
        MainArchCommon mainArchCommon2;
        MessageLightInfo messageLightInfo2;
        List<Double> lightInfoIn30;
        if (aweme != null) {
            Integer num = aweme.duration;
            if (num != null) {
                duration = num.intValue();
            } else {
                Video video = aweme.getVideo();
                if (video != null) {
                    duration = video.getDuration();
                } else {
                    duration = 0;
                }
            }
            if (duration <= 30000) {
                if (aweme != null && (mainArchCommon2 = aweme.mainArchCommon) != null && (messageLightInfo2 = mainArchCommon2.messageLightInfo) != null && (lightInfoIn30 = messageLightInfo2.getLightInfoIn30()) != null && lightInfoIn30.size() >= 2) {
                    Intrinsics.checkNotNull(lightInfoIn30);
                    fDoubleValue = (float) lightInfoIn30.get(0).doubleValue();
                    dDoubleValue = lightInfoIn30.get(1).doubleValue();
                    f = (float) dDoubleValue;
                }
                fDoubleValue = -1.0f;
                f = -1.0f;
            } else {
                if (aweme != null && (mainArchCommon = aweme.mainArchCommon) != null && (messageLightInfo = mainArchCommon.messageLightInfo) != null && (lightInfoIn60 = messageLightInfo.getLightInfoIn60()) != null && lightInfoIn60.size() >= 2) {
                    Intrinsics.checkNotNull(lightInfoIn60);
                    fDoubleValue = (float) lightInfoIn60.get(0).doubleValue();
                    dDoubleValue = lightInfoIn60.get(1).doubleValue();
                    f = (float) dDoubleValue;
                }
                fDoubleValue = -1.0f;
                f = -1.0f;
            }
        } else {
            fDoubleValue = -1.0f;
            f = -1.0f;
        }
        return new Pair<>(Float.valueOf(fDoubleValue), Float.valueOf(f));
    }

    public static final Float LIZIZ(String key, Aweme aweme, int i) {
        String meta;
        Intrinsics.checkNotNullParameter(key, "key");
        Float fValueOf = null;
        if (aweme == null) {
            return null;
        }
        String aid = aweme.getAid();
        if (aid != null) {
            String str = aid + key + i;
            Map<String, Float> map = LIZ;
            if (map.containsKey(str)) {
                return map.get(str);
            }
        }
        Video video = aweme.getVideo();
        float fFloatValue = -1.0f;
        if (video != null && (meta = video.getMeta()) != null) {
            if (!(!TextUtils.isEmpty(meta))) {
                meta = null;
            }
            if (meta != null) {
                try {
                    String strOptString = new JSONObject(meta).optString("title_info");
                    if (!(!TextUtils.isEmpty(strOptString))) {
                        strOptString = null;
                    }
                    if (strOptString != null) {
                        try {
                            JSONArray jSONArrayOptJSONArray = new JSONObject(strOptString).optJSONArray(key);
                            if (jSONArrayOptJSONArray != null) {
                                fValueOf = Float.valueOf((float) jSONArrayOptJSONArray.optDouble(i, -1.0d));
                            }
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.mas.ut.VideoBottomLightUtilsKt", "getVideoBottomLightInfo", "org/json/JSONException", ProfileManager.VERSION);
                            C20101313eC.LIZ("VideoBottomLightUtils", "Error parsing titleInfo JSON: " + Log.getStackTraceString(e));
                            fValueOf = Float.valueOf(-1.0f);
                        }
                        if (fValueOf != null) {
                            fFloatValue = fValueOf.floatValue();
                        }
                    }
                } catch (JSONException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.mas.ut.VideoBottomLightUtilsKt", "getVideoBottomLightInfo", "org/json/JSONException", ProfileManager.VERSION);
                    C20101313eC.LIZ("VideoBottomLightUtils", "Error parsing meta JSON: " + Log.getStackTraceString(e2));
                }
            }
        }
        String aid2 = aweme.getAid();
        if (aid2 != null) {
            LIZ.put(aid2 + key + i, Float.valueOf(fFloatValue));
        }
        return Float.valueOf(fFloatValue);
    }
}
