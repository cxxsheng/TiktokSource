package com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model;

import O.O;
import X.C02QB;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class ExtraMapTypeAdapterFactory implements TypeAdapterFactory {
    @Override // com.google.gson.TypeAdapterFactory
    public final <T> TypeAdapter<T> create(final Gson gson, TypeToken<T> type) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(type, "type");
        if (!C02QB.class.isAssignableFrom(type.getRawType())) {
            return null;
        }
        final TypeAdapter<T> delegateAdapter = gson.getDelegateAdapter(this, type);
        return new TypeAdapter<T>() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.ExtraMapTypeAdapterFactory.create.1
            /* JADX WARN: Type inference failed for: r5v1, types: [T, X.02QB] */
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read */
            public final T com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___(JsonReader reader) {
                boolean zContains;
                Intrinsics.checkNotNullParameter(reader, "reader");
                if (reader.peek() == JsonToken.NULL) {
                    reader.nextNull();
                    return null;
                }
                SystemClock.elapsedRealtimeNanos();
                JsonElement jsonElement = (JsonElement) GsonProtectorUtils.fromJson(gson, reader, JsonElement.class);
                T tFromJsonTree = delegateAdapter.fromJsonTree(jsonElement);
                Intrinsics.checkNotNull(tFromJsonTree, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.ExtraFieldModel");
                ?? r5 = (T) ((C02QB) tFromJsonTree);
                try {
                    if (jsonElement instanceof JsonObject) {
                        Set<Map.Entry<String, JsonElement>> setEntrySet = ((JsonObject) jsonElement).entrySet();
                        Intrinsics.checkNotNullExpressionValue(setEntrySet, "entrySet(...)");
                        Iterator<T> it = setEntrySet.iterator();
                        while (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            Intrinsics.checkNotNull(entry);
                            String fieldName = (String) entry.getKey();
                            JsonElement value = (JsonElement) entry.getValue();
                            Intrinsics.checkNotNull(fieldName);
                            Intrinsics.checkNotNullParameter(fieldName, "fieldName");
                            Set<String> set = r5.LIZIZ;
                            if (set != null) {
                                zContains = set.contains(fieldName);
                            } else {
                                synchronized (r5) {
                                    r5.LIZIZ = r5.LIZ();
                                }
                                Set<String> set2 = r5.LIZIZ;
                                if (set2 != null) {
                                    zContains = set2.contains(fieldName);
                                }
                            }
                            if (!zContains) {
                                Intrinsics.checkNotNull(value);
                                Intrinsics.checkNotNullParameter(value, "value");
                                HashMap<String, JsonElement> map = r5.LIZ;
                                if (map == null) {
                                    map = new HashMap<>();
                                    r5.LIZ = map;
                                }
                                map.put(fieldName, value);
                            }
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.petai.mem.mo.ExtraMapTypeAdapterFactory$create$1", "rea", "java/lang/Exception", ProfileManager.VERSION);
                    IMLog2.LIZJ(IMModuleTag.PETAI, O.C("ExtraMapTypeAdapterFactory error,e=", e.getMessage()));
                }
                return r5;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.gson.TypeAdapter
            public final void write(JsonWriter out, T t2) {
                C02QB c02qb;
                HashMap<String, JsonElement> map;
                Intrinsics.checkNotNullParameter(out, "out");
                if (t2 == 0) {
                    out.nullValue();
                    return;
                }
                JsonObject asJsonObject = delegateAdapter.toJsonTree(t2).getAsJsonObject();
                if ((t2 instanceof C02QB) && (c02qb = (C02QB) t2) != null && (map = c02qb.LIZ) != null) {
                    for (Map.Entry<String, JsonElement> entry : map.entrySet()) {
                        asJsonObject.add(entry.getKey(), entry.getValue());
                    }
                }
                gson.toJson(asJsonObject, out);
            }
        };
    }
}
