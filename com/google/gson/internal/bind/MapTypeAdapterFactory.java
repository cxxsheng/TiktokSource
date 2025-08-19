package com.google.gson.internal.bind;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.internal.C$Gson$Types;
import com.google.gson.internal.ConstructorConstructor;
import com.google.gson.internal.JsonReaderInternalAccess;
import com.google.gson.internal.ObjectConstructor;
import com.google.gson.internal.Streams;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.ss.android.ugc.aweme.json.JsonElementSortNameTypeAdapter;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes21.dex */
public final class MapTypeAdapterFactory implements TypeAdapterFactory {
    public final boolean complexMapKeySerialization;
    public final ConstructorConstructor constructorConstructor;

    public final class Adapter<K, V> extends TypeAdapter<Map<K, V>> {
        public final ObjectConstructor<? extends Map<K, V>> constructor;
        public final TypeAdapter<K> keyTypeAdapter;
        public final TypeAdapter<V> valueTypeAdapter;

        @Override // com.google.gson.TypeAdapter
        /* renamed from: read */
        public /* bridge */ /* synthetic */ Object com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___(JsonReader jsonReader) {
            return com_google_gson_internal_bind_MapTypeAdapterFactory$Adapter_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(this, jsonReader);
        }

        private String keyToString(JsonElement jsonElement) {
            if (jsonElement.isJsonPrimitive()) {
                JsonPrimitive asJsonPrimitive = jsonElement.getAsJsonPrimitive();
                if (asJsonPrimitive.isNumber()) {
                    return String.valueOf(asJsonPrimitive.getAsNumber());
                }
                if (asJsonPrimitive.isBoolean()) {
                    return Boolean.toString(asJsonPrimitive.getAsBoolean());
                }
                if (asJsonPrimitive.isString()) {
                    return asJsonPrimitive.getAsString();
                }
                throw new AssertionError();
            }
            if (jsonElement.isJsonNull()) {
                return "null";
            }
            throw new AssertionError();
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: read, reason: merged with bridge method [inline-methods] */
        public Map<K, V> com_google_gson_internal_bind_MapTypeAdapterFactory$Adapter__read$___twin___(JsonReader jsonReader) {
            JsonToken jsonTokenPeek = jsonReader.peek();
            if (jsonTokenPeek == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            Map<K, V> mapConstruct = this.constructor.construct();
            if (jsonTokenPeek == JsonToken.BEGIN_ARRAY) {
                jsonReader.beginArray();
                while (jsonReader.hasNext()) {
                    jsonReader.beginArray();
                    K kCom_google_gson_internal_bind_MapTypeAdapterFactory$Adapter__read$___twin___ = this.keyTypeAdapter.com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___(jsonReader);
                    if (mapConstruct.put(kCom_google_gson_internal_bind_MapTypeAdapterFactory$Adapter__read$___twin___, this.valueTypeAdapter.com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___(jsonReader)) == null) {
                        jsonReader.endArray();
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("duplicate key: ");
                        sb.append(kCom_google_gson_internal_bind_MapTypeAdapterFactory$Adapter__read$___twin___);
                        throw new JsonSyntaxException(StringBuilderCache.release(sb));
                    }
                }
                jsonReader.endArray();
                return mapConstruct;
            }
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ConfigCenterRepoLancet_promoteNameToValue(JsonReaderInternalAccess.INSTANCE, jsonReader);
                K kCom_google_gson_internal_bind_MapTypeAdapterFactory$Adapter__read$___twin___2 = this.keyTypeAdapter.com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___(jsonReader);
                if (mapConstruct.put(kCom_google_gson_internal_bind_MapTypeAdapterFactory$Adapter__read$___twin___2, this.valueTypeAdapter.com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___(jsonReader)) != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("duplicate key: ");
                    sb2.append(kCom_google_gson_internal_bind_MapTypeAdapterFactory$Adapter__read$___twin___2);
                    throw new JsonSyntaxException(StringBuilderCache.release(sb2));
                }
            }
            jsonReader.endObject();
            return mapConstruct;
        }

        public static Object com_google_gson_internal_bind_MapTypeAdapterFactory$Adapter_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(Adapter adapter, JsonReader jsonReader) {
            if (adapter == TypeAdapters.JSON_ELEMENT) {
                return JsonElementSortNameTypeAdapter.INSTANCE.com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___(jsonReader);
            }
            return adapter.com_google_gson_internal_bind_MapTypeAdapterFactory$Adapter__read$___twin___(jsonReader);
        }

        @Override // com.google.gson.TypeAdapter
        public void write(JsonWriter jsonWriter, Map<K, V> map) {
            boolean z;
            if (map == null) {
                jsonWriter.nullValue();
                return;
            }
            if (!MapTypeAdapterFactory.this.complexMapKeySerialization) {
                jsonWriter.beginObject();
                for (Map.Entry<K, V> entry : map.entrySet()) {
                    jsonWriter.name(String.valueOf(entry.getKey()));
                    this.valueTypeAdapter.write(jsonWriter, entry.getValue());
                }
                jsonWriter.endObject();
                return;
            }
            ArrayList arrayList = new ArrayList(map.size());
            ArrayList arrayList2 = new ArrayList(map.size());
            int i = 0;
            boolean z2 = false;
            for (Map.Entry<K, V> entry2 : map.entrySet()) {
                JsonElement jsonTree = this.keyTypeAdapter.toJsonTree(entry2.getKey());
                arrayList.add(jsonTree);
                arrayList2.add(entry2.getValue());
                if (!jsonTree.isJsonArray() && !jsonTree.isJsonObject()) {
                    z = false;
                } else {
                    z = true;
                }
                z2 |= z;
            }
            if (z2) {
                jsonWriter.beginArray();
                int size = arrayList.size();
                while (i < size) {
                    jsonWriter.beginArray();
                    Streams.write((JsonElement) arrayList.get(i), jsonWriter);
                    this.valueTypeAdapter.write(jsonWriter, arrayList2.get(i));
                    jsonWriter.endArray();
                    i++;
                }
                jsonWriter.endArray();
                return;
            }
            jsonWriter.beginObject();
            int size2 = arrayList.size();
            while (i < size2) {
                jsonWriter.name(keyToString((JsonElement) arrayList.get(i)));
                this.valueTypeAdapter.write(jsonWriter, arrayList2.get(i));
                i++;
            }
            jsonWriter.endObject();
        }

        public Adapter(Gson gson, Type type, TypeAdapter<K> typeAdapter, Type type2, TypeAdapter<V> typeAdapter2, ObjectConstructor<? extends Map<K, V>> objectConstructor) {
            this.keyTypeAdapter = new TypeAdapterRuntimeTypeWrapper(gson, typeAdapter, type);
            this.valueTypeAdapter = new TypeAdapterRuntimeTypeWrapper(gson, typeAdapter2, type2);
            this.constructor = objectConstructor;
        }
    }

    public MapTypeAdapterFactory(ConstructorConstructor constructorConstructor, boolean z) {
        this.constructorConstructor = constructorConstructor;
        this.complexMapKeySerialization = z;
    }

    private TypeAdapter<?> getKeyAdapter(Gson gson, Type type) {
        if (type != Boolean.TYPE && type != Boolean.class) {
            return gson.getAdapter(TypeToken.get(type));
        }
        return TypeAdapters.BOOLEAN_AS_STRING;
    }

    @Override // com.google.gson.TypeAdapterFactory
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> typeToken) {
        Type type = typeToken.getType();
        if (!Map.class.isAssignableFrom(typeToken.getRawType())) {
            return null;
        }
        Type[] mapKeyAndValueTypes = C$Gson$Types.getMapKeyAndValueTypes(type, C$Gson$Types.getRawType(type));
        return new Adapter(gson, mapKeyAndValueTypes[0], getKeyAdapter(gson, mapKeyAndValueTypes[0]), mapKeyAndValueTypes[1], gson.getAdapter(TypeToken.get(mapKeyAndValueTypes[1])), this.constructorConstructor.get(typeToken));
    }
}
