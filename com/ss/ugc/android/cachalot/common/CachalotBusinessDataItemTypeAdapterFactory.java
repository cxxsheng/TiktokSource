package com.ss.ugc.android.cachalot.common;

import X.C1291260jb7;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.internal.LinkedTreeMap;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class CachalotBusinessDataItemTypeAdapterFactory implements TypeAdapterFactory {
    public static final C1291260jb7 Companion = new Object() { // from class: X.0jb7
    };
    public final Map<String, CachalotCardDataType> dataTypeMap = new LinkedHashMap();

    public CachalotBusinessDataItemTypeAdapterFactory() {
        ServiceManager.get();
        Set<CachalotCardDataType> setCom_ss_ugc_android_cachalot_common_CachalotCardDataType = MonsterSingleTon.com_ss_ugc_android_cachalot_common_CachalotCardDataType(true);
        Intrinsics.checkNotNullExpressionValue(setCom_ss_ugc_android_cachalot_common_CachalotCardDataType, "getServices(...)");
        for (CachalotCardDataType cachalotCardDataType : setCom_ss_ugc_android_cachalot_common_CachalotCardDataType) {
            this.dataTypeMap.put(cachalotCardDataType.getType(), cachalotCardDataType);
        }
    }

    private final void initTypeAdapters(Gson gson) {
        Iterator<CachalotCardDataType> it = this.dataTypeMap.values().iterator();
        while (it.hasNext()) {
            gson.getAdapter(it.next().getDataType());
        }
    }

    public static final class Adapter extends TypeAdapter<BusinessDataItem> {
        public final Gson LIZ;
        public final Map<String, CachalotCardDataType> LIZIZ;
        public final TypeAdapter<JsonObject> LIZJ;

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @Override // com.google.gson.TypeAdapter
        /* renamed from: read */
        public final BusinessDataItem com_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___(JsonReader reader) {
            CachalotCardDataType cachalotCardDataType;
            Class<?> dataType;
            String string;
            Class<?> dataType2;
            Intrinsics.checkNotNullParameter(reader, "reader");
            if (reader.peek() == JsonToken.NULL) {
                reader.nextNull();
                return null;
            }
            BusinessDataItem businessDataItem = new BusinessDataItem();
            reader.beginObject();
            while (reader.hasNext()) {
                String strNextName = reader.nextName();
                if (strNextName != null) {
                    switch (strNextName.hashCode()) {
                        case 107332:
                            if (!strNextName.equals("log")) {
                                break;
                            } else if (reader.peek() != JsonToken.NULL) {
                                businessDataItem.setLog(this.LIZJ.com_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___(reader));
                            } else {
                                reader.nextNull();
                            }
                        case 3076010:
                            if (!strNextName.equals("data")) {
                                break;
                            } else {
                                Integer type = businessDataItem.getType();
                                if (type != null) {
                                    string = type.toString();
                                } else {
                                    string = null;
                                }
                                CachalotCardDataType cachalotCardDataType2 = this.LIZIZ.get(string);
                                if (cachalotCardDataType2 == null || (dataType2 = cachalotCardDataType2.getDataType()) == null) {
                                    dataType2 = Object.class;
                                }
                                TypeAdapter adapter = this.LIZ.getAdapter(dataType2);
                                if (adapter != null) {
                                    businessDataItem.setData(adapter.com_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___(reader));
                                } else {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("No TypeAdapter for data type ");
                                    sb.append(string);
                                    sb.append(". ");
                                    throw new RuntimeException(StringBuilderCache.release(sb));
                                }
                            }
                            break;
                        case 3575610:
                            if (!strNextName.equals("type")) {
                                break;
                            } else {
                                businessDataItem.setType(Integer.valueOf(reader.nextInt()));
                            }
                        case 553933994:
                            if (!strNextName.equals("card_id")) {
                                break;
                            } else {
                                businessDataItem.setCardId(reader.nextString());
                            }
                        case 1443195344:
                            if (!strNextName.equals("data_id")) {
                                break;
                            } else {
                                businessDataItem.setDataId(reader.nextString());
                            }
                    }
                }
                reader.skipValue();
            }
            if ((businessDataItem.getData() instanceof LinkedTreeMap) && businessDataItem.getType() != null && (cachalotCardDataType = this.LIZIZ.get(String.valueOf(businessDataItem.getType()))) != null && (dataType = cachalotCardDataType.getDataType()) != null) {
                Gson gson = this.LIZ;
                businessDataItem.setData(GsonProtectorUtils.fromJson(gson, GsonProtectorUtils.toJsonTree(gson, businessDataItem.getData()), (Class) dataType));
            }
            reader.endObject();
            return businessDataItem;
        }

        public Adapter(Gson gson, Map<String, CachalotCardDataType> dataTypeMap) {
            Intrinsics.checkNotNullParameter(gson, "gson");
            Intrinsics.checkNotNullParameter(dataTypeMap, "dataTypeMap");
            this.LIZ = gson;
            this.LIZIZ = dataTypeMap;
            this.LIZJ = gson.getAdapter(JsonObject.class);
        }

        @Override // com.google.gson.TypeAdapter
        public final void write(JsonWriter jsonWriter, BusinessDataItem businessDataItem) throws IOException {
            BusinessDataItem businessDataItem2 = businessDataItem;
            if (businessDataItem2 != null) {
                if (jsonWriter != null) {
                    jsonWriter.beginObject();
                    jsonWriter.name("data_id");
                    jsonWriter.value(businessDataItem2.getDataId());
                    jsonWriter.name("card_id");
                    jsonWriter.value(businessDataItem2.getCardId());
                    jsonWriter.name("type");
                    jsonWriter.value(businessDataItem2.getType());
                    jsonWriter.name("log");
                    this.LIZJ.write(jsonWriter, businessDataItem2.getLog());
                    jsonWriter.name("data");
                    if (businessDataItem2.getData() == null) {
                        jsonWriter.nullValue();
                    } else {
                        jsonWriter.jsonValue(GsonProtectorUtils.toJson(this.LIZ, businessDataItem2.getData()));
                    }
                    jsonWriter.endObject();
                    return;
                }
                return;
            }
            if (jsonWriter == null) {
                return;
            }
            jsonWriter.nullValue();
        }
    }

    @Override // com.google.gson.TypeAdapterFactory
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> typeToken) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(typeToken, "typeToken");
        Class<? super T> rawType = typeToken.getRawType();
        Intrinsics.checkNotNullExpressionValue(rawType, "getRawType(...)");
        if (!BusinessDataItem.class.isAssignableFrom(rawType)) {
            return null;
        }
        initTypeAdapters(gson);
        return new Adapter(gson, this.dataTypeMap);
    }
}
