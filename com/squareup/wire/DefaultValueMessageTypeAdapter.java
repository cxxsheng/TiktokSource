package com.squareup.wire;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.bind.JsonTreeReader;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.squareup.wire.Message;
import com.squareup.wire.Message.Builder;
import com.squareup.wire.WireField;
import com.ss.android.ugc.aweme.json.JsonElementSortNameTypeAdapter;
import java.io.EOFException;
import java.io.IOException;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes21.dex */
public class DefaultValueMessageTypeAdapter<M extends Message<M, B>, B extends Message.Builder<M, B>> extends TypeAdapter<M> {
    public static final BigInteger POWER_64 = new BigInteger("18446744073709551616");
    public final M defaultValue;
    public final Map<String, FieldBinding<M, B>> fieldBindings;
    public final Gson gson;
    public final WireDeserializeErrorListener listener;
    public final RuntimeMessageAdapter<M, B> messageAdapter;
    public final String path;
    public final TypeToken<M> type;

    @Override // com.google.gson.TypeAdapter
    /* renamed from: read */
    public /* bridge */ /* synthetic */ Object com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___(JsonReader jsonReader) {
        return com_squareup_wire_DefaultValueMessageTypeAdapter_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(this, jsonReader);
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: read, reason: merged with bridge method [inline-methods] */
    public M com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___(JsonReader jsonReader) throws Exception {
        if (jsonReader.peek() == JsonToken.NULL) {
            jsonReader.nextNull();
            return null;
        }
        TypeAdapter adapter = this.gson.getAdapter(JsonElement.class);
        Message.Builder<M, B> builderNewBuilder = this.defaultValue.newBuilder();
        jsonReader.beginObject();
        while (jsonReader.peek() != JsonToken.END_OBJECT) {
            String strNextName = jsonReader.nextName();
            FieldBinding<M, B> fieldBinding = this.fieldBindings.get(strNextName);
            if (fieldBinding == null) {
                jsonReader.skipValue();
            } else {
                try {
                    Object value = parseValue(fieldBinding, (JsonElement) adapter.com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___(jsonReader), strNextName, fieldBinding.getFromBuilder(builderNewBuilder));
                    if (value == null && fieldBinding.label == WireField.Label.REQUIRED) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(strNextName);
                        sb.append(" is null");
                        onDeserializeError(new IllegalStateException(StringBuilderCache.release(sb)), strNextName);
                    } else {
                        fieldBinding.set(builderNewBuilder, value);
                    }
                } catch (Throwable th) {
                    onDeserializeError(th, strNextName);
                }
            }
        }
        jsonReader.endObject();
        try {
            return (M) builderNewBuilder.build();
        } catch (Exception e) {
            onDeserializeError(e, null);
            throw e;
        }
    }

    public static Object com_squareup_wire_DefaultValueMessageTypeAdapter_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(DefaultValueMessageTypeAdapter defaultValueMessageTypeAdapter, JsonReader jsonReader) {
        if (defaultValueMessageTypeAdapter == TypeAdapters.JSON_ELEMENT) {
            return JsonElementSortNameTypeAdapter.INSTANCE.com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___(jsonReader);
        }
        return defaultValueMessageTypeAdapter.com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___(jsonReader);
    }

    private void emitUint64(Long l, JsonWriter jsonWriter) {
        if (l.longValue() < 0) {
            jsonWriter.value(POWER_64.add(BigInteger.valueOf(l.longValue())));
        } else {
            jsonWriter.value(l);
        }
    }

    private void onDeserializeError(Throwable th, String str) {
        if (this.listener != null) {
            if (!TextUtils.isEmpty(this.path)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.path);
                sb.append(".");
                sb.append(str);
                str = StringBuilderCache.release(sb);
            }
            this.listener.onError(this.type.getRawType(), str, th);
        }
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

    private <T> Object fromJson(JsonElement jsonElement, Class<T> cls, String str, Object obj) {
        String strRelease = str;
        TypeAdapter<T> adapter = this.gson.getAdapter(cls);
        if (obj == null || !Message.class.isAssignableFrom(cls) || (!(adapter instanceof MessageTypeAdapter) && !(adapter instanceof DefaultValueMessageTypeAdapter))) {
            return GsonProtectorUtils.fromJson(this.gson, jsonElement, (Class) cls);
        }
        Message message = (Message) obj;
        JsonTreeReader jsonTreeReader = new JsonTreeReader(jsonElement);
        boolean zIsLenient = jsonTreeReader.isLenient();
        boolean z = true;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ConfigCenterRepoLancet_setLenient(jsonTreeReader, true);
        try {
            try {
                try {
                    jsonTreeReader.peek();
                    z = false;
                    TypeToken typeToken = TypeToken.get((Class) cls);
                    Gson gson = this.gson;
                    if (!TextUtils.isEmpty(this.path)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(this.path);
                        sb.append(".");
                        sb.append(strRelease);
                        strRelease = StringBuilderCache.release(sb);
                    }
                    return new DefaultValueMessageTypeAdapter(gson, typeToken, strRelease, message, this.listener).com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___((JsonReader) jsonTreeReader);
                } catch (EOFException e) {
                    if (z) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ConfigCenterRepoLancet_setLenient(jsonTreeReader, zIsLenient);
                        return null;
                    }
                    throw new JsonSyntaxException(e);
                } catch (IOException e2) {
                    throw new JsonSyntaxException(e2);
                }
            } catch (AssertionError e3) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("AssertionError (GSON 2.8.5): ");
                sb2.append(e3.getMessage());
                throw new JsonSyntaxException(StringBuilderCache.release(sb2), e3);
            } catch (IllegalStateException e4) {
                throw new JsonSyntaxException(e4);
            }
        } finally {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ConfigCenterRepoLancet_setLenient(jsonTreeReader, zIsLenient);
        }
    }

    private Object parseValue(FieldBinding<?, ?> fieldBinding, JsonElement jsonElement, String str, Object obj) {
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
        return fromJson(jsonElement, fieldBinding.singleAdapter().javaType, str, obj);
    }

    public DefaultValueMessageTypeAdapter(Gson gson, TypeToken<M> typeToken, String str, M m2, WireDeserializeErrorListener wireDeserializeErrorListener) {
        this.gson = gson;
        RuntimeMessageAdapter<M, B> runtimeMessageAdapterCreate = WireFiledWorkaround.create(typeToken.getRawType());
        this.messageAdapter = runtimeMessageAdapterCreate;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (FieldBinding<M, B> fieldBinding : runtimeMessageAdapterCreate.fieldBindings().values()) {
            linkedHashMap.put(fieldBinding.name, fieldBinding);
        }
        this.fieldBindings = Collections.unmodifiableMap(linkedHashMap);
        this.type = typeToken;
        this.defaultValue = m2;
        this.path = str;
        this.listener = wireDeserializeErrorListener;
    }
}
