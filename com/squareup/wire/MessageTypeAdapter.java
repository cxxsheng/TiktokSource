package com.squareup.wire;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.squareup.wire.Message;
import com.squareup.wire.Message.Builder;
import com.squareup.wire.WireField;
import com.ss.android.ugc.aweme.json.JsonElementSortNameTypeAdapter;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes21.dex */
public class MessageTypeAdapter<M extends Message<M, B>, B extends Message.Builder<M, B>> extends TypeAdapter<M> {
    public static final BigInteger POWER_64 = new BigInteger("18446744073709551616");
    public final Map<String, FieldBinding<M, B>> fieldBindings;
    public final Gson gson;
    public final RuntimeMessageAdapter<M, B> messageAdapter;

    @Override // com.google.gson.TypeAdapter
    /* renamed from: read */
    public /* bridge */ /* synthetic */ Object com_squareup_wire_MessageTypeAdapter__read$___twin___(JsonReader jsonReader) {
        return com_squareup_wire_MessageTypeAdapter_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(this, jsonReader);
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: read, reason: merged with bridge method [inline-methods] */
    public M com_squareup_wire_MessageTypeAdapter__read$___twin___(JsonReader jsonReader) {
        if (jsonReader.peek() == JsonToken.NULL) {
            jsonReader.nextNull();
            return null;
        }
        TypeAdapter adapter = this.gson.getAdapter(JsonElement.class);
        Message.Builder builderNewBuilder = this.messageAdapter.newBuilder();
        jsonReader.beginObject();
        while (jsonReader.peek() != JsonToken.END_OBJECT) {
            FieldBinding<M, B> fieldBinding = this.fieldBindings.get(jsonReader.nextName());
            if (fieldBinding == null) {
                jsonReader.skipValue();
            } else {
                fieldBinding.set(builderNewBuilder, parseValue(fieldBinding, (JsonElement) adapter.com_squareup_wire_MessageTypeAdapter__read$___twin___(jsonReader)));
            }
        }
        jsonReader.endObject();
        return (M) builderNewBuilder.build();
    }

    public static Object com_squareup_wire_MessageTypeAdapter_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(MessageTypeAdapter messageTypeAdapter, JsonReader jsonReader) {
        if (messageTypeAdapter == TypeAdapters.JSON_ELEMENT) {
            return JsonElementSortNameTypeAdapter.INSTANCE.com_squareup_wire_MessageTypeAdapter__read$___twin___(jsonReader);
        }
        return messageTypeAdapter.com_squareup_wire_MessageTypeAdapter__read$___twin___(jsonReader);
    }

    private void emitUint64(Long l, JsonWriter jsonWriter) {
        if (l.longValue() < 0) {
            jsonWriter.value(POWER_64.add(BigInteger.valueOf(l.longValue())));
        } else {
            jsonWriter.value(l);
        }
    }

    public MessageTypeAdapter(Gson gson, TypeToken<M> typeToken) {
        this.gson = gson;
        RuntimeMessageAdapter<M, B> runtimeMessageAdapterCreate = WireFiledWorkaround.create(typeToken.getRawType());
        this.messageAdapter = runtimeMessageAdapterCreate;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (FieldBinding<M, B> fieldBinding : runtimeMessageAdapterCreate.fieldBindings().values()) {
            linkedHashMap.put(fieldBinding.name, fieldBinding);
        }
        this.fieldBindings = Collections.unmodifiableMap(linkedHashMap);
    }

    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, M m2) {
        if (m2 == null) {
            jsonWriter.nullValue();
            return;
        }
        jsonWriter.beginObject();
        for (FieldBinding<M, B> fieldBinding : this.messageAdapter.fieldBindings().values()) {
            Object obj = fieldBinding.get(m2);
            if (obj != null) {
                jsonWriter.name(fieldBinding.name);
                emitJson(jsonWriter, obj, fieldBinding.singleAdapter(), fieldBinding.label);
            }
        }
        jsonWriter.endObject();
    }

    private Object parseValue(FieldBinding<?, ?> fieldBinding, JsonElement jsonElement) {
        if (fieldBinding.label.isRepeated()) {
            if (jsonElement.isJsonNull()) {
                return Collections.emptyList();
            }
            Class<?> cls = fieldBinding.singleAdapter().javaType;
            JsonArray asJsonArray = jsonElement.getAsJsonArray();
            ArrayList arrayList = new ArrayList(asJsonArray.size());
            Iterator<JsonElement> it = asJsonArray.iterator();
            while (it.hasNext()) {
                arrayList.add(GsonProtectorUtils.fromJson(this.gson, it.next(), (Class) cls));
            }
            return arrayList;
        }
        if (fieldBinding.isMap()) {
            if (jsonElement.isJsonNull()) {
                return Collections.emptyMap();
            }
            Class<?> cls2 = fieldBinding.keyAdapter().javaType;
            Class<?> cls3 = fieldBinding.singleAdapter().javaType;
            JsonObject asJsonObject = jsonElement.getAsJsonObject();
            LinkedHashMap linkedHashMap = new LinkedHashMap(asJsonObject.size());
            for (Map.Entry<String, JsonElement> entry : asJsonObject.entrySet()) {
                linkedHashMap.put(GsonProtectorUtils.fromJson(this.gson, entry.getKey(), (Class) cls2), GsonProtectorUtils.fromJson(this.gson, entry.getValue(), (Class) cls3));
            }
            return linkedHashMap;
        }
        return GsonProtectorUtils.fromJson(this.gson, jsonElement, (Class) fieldBinding.singleAdapter().javaType);
    }

    private void emitJson(JsonWriter jsonWriter, Object obj, ProtoAdapter<?> protoAdapter, WireField.Label label) {
        if (protoAdapter == ProtoAdapter.UINT64) {
            if (label.isRepeated()) {
                List list = (List) obj;
                jsonWriter.beginArray();
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    emitUint64((Long) list.get(i), jsonWriter);
                }
                jsonWriter.endArray();
                return;
            }
            emitUint64((Long) obj, jsonWriter);
            return;
        }
        GsonProtectorUtils.toJson(this.gson, obj, obj.getClass(), jsonWriter);
    }
}
