package com.bytedance.im.core.internal.utils;

import X.C1291730jbs;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.annotations.SerializedName;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.ss.android.ugc.aweme.json.JsonElementSortNameTypeAdapter;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes21.dex */
public class EnumTypeAdapterFactory implements TypeAdapterFactory {

    public enum BasicType {
        INT("int"),
        STRING("java.lang.String"),
        LONG("long"),
        DOUBLE("double"),
        BOOLEAN("boolean");

        public String value;

        @Override // java.lang.Enum
        public String toString() {
            return this.value;
        }

        BasicType(String str) {
            this.value = str;
        }
    }

    /* loaded from: classes53.dex */
    public static class EnumTypeAdapter<T> extends TypeAdapter<T> {
        public final Map<T, ValueType> LIZ;

        public EnumTypeAdapter(Map<T, ValueType> map) {
            this.LIZ = map;
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: read */
        public final Object com_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___(JsonReader jsonReader) {
            if (this == TypeAdapters.JSON_ELEMENT) {
                return JsonElementSortNameTypeAdapter.INSTANCE.com_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___(jsonReader);
            }
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            String strNextString = jsonReader.nextString();
            for (Map.Entry<T, ValueType> entry : this.LIZ.entrySet()) {
                if (entry.getValue() != null && entry.getValue().LIZ != null && entry.getValue().LIZ.toString().equals(strNextString)) {
                    return entry.getKey();
                }
            }
            return null;
        }

        @Override // com.google.gson.TypeAdapter
        public final void write(JsonWriter jsonWriter, T t2) throws IOException {
            if (t2 == null) {
                jsonWriter.nullValue();
                return;
            }
            ValueType valueType = this.LIZ.get(t2);
            if (valueType == null) {
                return;
            }
            int i = C1291730jbs.LIZ[valueType.LIZIZ.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                jsonWriter.value((Boolean) valueType.LIZ);
                                return;
                            }
                            return;
                        }
                        jsonWriter.value(((Double) valueType.LIZ).doubleValue());
                        return;
                    }
                    jsonWriter.value(((Long) valueType.LIZ).longValue());
                    return;
                }
                jsonWriter.value((String) valueType.LIZ);
                return;
            }
            jsonWriter.value(((Integer) valueType.LIZ).intValue());
        }
    }

    /* loaded from: classes53.dex */
    public static class ValueType {
        public final Object LIZ;
        public final BasicType LIZIZ;

        public ValueType(Object obj, BasicType basicType) {
            this.LIZ = obj;
            this.LIZIZ = basicType;
        }
    }

    @Override // com.google.gson.TypeAdapterFactory
    public final <T> TypeAdapter<T> create(Gson gson, TypeToken<T> typeToken) {
        Class<? super T> rawType = typeToken.getRawType();
        if (!rawType.isEnum()) {
            return null;
        }
        HashMap map = new HashMap();
        try {
            Object[] enumConstants = rawType.getEnumConstants();
            for (Object obj : enumConstants) {
                LIZ(obj, map);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.i.co.in.ut.EnumTypeAdapterFactory", "c", "java/lang/Throwable", ProfileManager.VERSION);
            ILogger iLogger = ILogger.LIZIZ;
            if (iLogger == null) {
                iLogger = ILogger.LIZ;
            }
            iLogger.LIZ(th);
        }
        return new EnumTypeAdapter(map);
    }

    public static void LIZ(Object obj, Map map) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        BasicType basicType;
        Object objValueOf;
        if (obj == null) {
            return;
        }
        SerializedName serializedName = (SerializedName) obj.getClass().getField(obj.toString()).getAnnotation(SerializedName.class);
        if (serializedName != null) {
            ((HashMap) map).put(obj, new ValueType(serializedName.value(), BasicType.STRING));
            return;
        }
        Field[] declaredFields = obj.getClass().getDeclaredFields();
        int i = 0;
        if (declaredFields != null && declaredFields.length > 0) {
            for (Field field : declaredFields) {
                String name = field.getType().getName();
                for (int i2 = 0; i2 < BasicType.values().length; i2++) {
                    if (BasicType.values()[i2].value.equals(name)) {
                        field.setAccessible(true);
                        String name2 = field.getType().getName();
                        while (true) {
                            if (i < BasicType.values().length) {
                                basicType = BasicType.values()[i];
                                if (basicType.value.equals(name2)) {
                                    break;
                                } else {
                                    i++;
                                }
                            } else {
                                basicType = null;
                                break;
                            }
                        }
                        int i3 = C1291730jbs.LIZ[basicType.ordinal()];
                        if (i3 != 1) {
                            if (i3 != 2) {
                                if (i3 != 3) {
                                    if (i3 != 4) {
                                        if (i3 == 5) {
                                            objValueOf = Boolean.valueOf(field.getBoolean(obj));
                                        } else {
                                            return;
                                        }
                                    } else {
                                        objValueOf = Double.valueOf(field.getDouble(obj));
                                    }
                                } else {
                                    objValueOf = Long.valueOf(field.getLong(obj));
                                }
                            } else {
                                objValueOf = field.get(obj);
                            }
                        } else {
                            objValueOf = Integer.valueOf(field.getInt(obj));
                        }
                        if (objValueOf != null) {
                            ((HashMap) map).put(obj, new ValueType(objValueOf, basicType));
                            return;
                        }
                        return;
                    }
                }
            }
        }
        ((HashMap) map).put(obj, new ValueType(obj.toString(), BasicType.STRING));
    }
}
