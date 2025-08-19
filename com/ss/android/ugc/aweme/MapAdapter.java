package com.ss.android.ugc.aweme;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.C$Gson$Types;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class MapAdapter extends TypeAdapter<ConcurrentHashMap<String, Object>> {
    public final Gson LIZ;
    public final Lazy LIZIZ;

    public MapAdapter(Gson gson) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        this.LIZ = gson;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 131));
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: read */
    public final ConcurrentHashMap<String, Object> com_squareup_wire_ByteStringTypeAdapter__read$___twin___(JsonReader reader) {
        Class<Object> clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
        Class<Object> clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2;
        Intrinsics.checkNotNullParameter(reader, "reader");
        ConcurrentHashMap<String, Object> concurrentHashMap = new ConcurrentHashMap<>();
        reader.beginObject();
        while (reader.hasNext()) {
            try {
                String strNextName = reader.nextName();
                if (reader.peek() == JsonToken.BEGIN_OBJECT) {
                    JsonObject asJsonObject = ((JsonElement) ((TypeAdapter) this.LIZIZ.getValue()).com_squareup_wire_ByteStringTypeAdapter__read$___twin___(reader)).getAsJsonObject();
                    try {
                        clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(asJsonObject.get("commonModelType").getAsString());
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.map4", "rea", "java/lang/Exception", ProfileManager.VERSION);
                        clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = Object.class;
                    }
                    Object objFromJson = this.LIZ.fromJson((JsonElement) asJsonObject, clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName);
                    if (objFromJson != null) {
                        concurrentHashMap.put(strNextName, objFromJson);
                    }
                } else if (reader.peek() == JsonToken.BEGIN_ARRAY) {
                    JsonArray asJsonArray = ((JsonElement) ((TypeAdapter) this.LIZIZ.getValue()).com_squareup_wire_ByteStringTypeAdapter__read$___twin___(reader)).getAsJsonArray();
                    Intrinsics.checkNotNull(asJsonArray);
                    try {
                        clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(((JsonElement) CollectionsKt___CollectionsKt.last(asJsonArray)).getAsString());
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.map4", "rea", "java/lang/Exception", ProfileManager.VERSION);
                        clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2 = Object.class;
                    }
                    ArrayList arrayList = new ArrayList();
                    Iterator<JsonElement> it = asJsonArray.iterator();
                    while (it.hasNext()) {
                        JsonElement next = it.next();
                        if (next.isJsonObject()) {
                            arrayList.add(this.LIZ.fromJson(next, (Class) clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2));
                        }
                    }
                    concurrentHashMap.put(strNextName, arrayList);
                } else {
                    String strNextString = reader.nextString();
                    String strNextName2 = reader.nextName();
                    try {
                        Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName3 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(reader.nextString());
                        if (Intrinsics.areEqual(strNextName2, "list")) {
                            concurrentHashMap.put(strNextName, this.LIZ.fromJson(strNextString, C$Gson$Types.newParameterizedTypeWithOwner(null, List.class, clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName3)));
                        } else {
                            concurrentHashMap.put(strNextName, this.LIZ.fromJson(strNextString, clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName3));
                        }
                    } catch (Exception e3) {
                        CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.map4", "rea", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            } catch (Exception e4) {
                CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.map4", "rea", "java/lang/Exception", ProfileManager.VERSION);
                reader.skipValue();
            }
        }
        reader.endObject();
        return concurrentHashMap;
    }

    @Override // com.google.gson.TypeAdapter
    public final void write(JsonWriter out, ConcurrentHashMap<String, Object> concurrentHashMap) {
        String name;
        ConcurrentHashMap<String, Object> map = concurrentHashMap;
        Intrinsics.checkNotNullParameter(out, "out");
        Intrinsics.checkNotNullParameter(map, "map");
        out.beginObject();
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof List) {
                out.name(key);
                out.value(GsonProtectorUtils.toJson(this.LIZ, value));
                out.name("list");
                Object obj = ((List) value).get(0);
                if (obj != null) {
                    name = obj.getClass().getName();
                } else {
                    name = "java.lang.Object";
                }
                out.value(name);
            } else {
                out.name(key);
                out.value(GsonProtectorUtils.toJson(this.LIZ, value));
                out.name("field");
                out.value(value.getClass().getName());
            }
        }
        out.endObject();
    }
}
