package com.google.gson.internal.bind;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.FieldNamingStrategy;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.annotations.SerializedName;
import com.google.gson.internal.C$Gson$Types;
import com.google.gson.internal.ConstructorConstructor;
import com.google.gson.internal.Excluder;
import com.google.gson.internal.ObjectConstructor;
import com.google.gson.internal.reflect.ReflectionAccessor;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.experiment.GsonReflectiveCacheOptAB;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.json.JsonElementSortNameTypeAdapter;
import com.ss.android.ugc.aweme.lancet.miuiwidget.MiuiOptLancet;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes21.dex */
public final class ReflectiveTypeAdapterFactory implements TypeAdapterFactory {
    public final ReflectionAccessor accessor = ReflectionAccessor.getInstance();
    public final ConstructorConstructor constructorConstructor;
    public final Excluder excluder;
    public Object factoryProxy;
    public final FieldNamingStrategy fieldNamingPolicy;
    public final JsonAdapterAnnotationTypeAdapterFactory jsonAdapterFactory;

    private List getFieldNames(Field field) {
        return com_google_gson_internal_bind_ReflectiveTypeAdapterFactory_com_ss_android_ugc_aweme_lancet_network_GsonLancet_getFieldNames(this, field);
    }

    @Override // com.google.gson.TypeAdapterFactory
    public TypeAdapter create(Gson gson, TypeToken typeToken) {
        return com_google_gson_internal_bind_ReflectiveTypeAdapterFactory_com_ss_android_ugc_aweme_lancet_GsonOptLancet_create(this, gson, typeToken);
    }

    public List<String> com_google_gson_internal_bind_ReflectiveTypeAdapterFactory__getFieldNames$___twin___(Field field) {
        SerializedName serializedName = (SerializedName) field.getAnnotation(SerializedName.class);
        if (serializedName == null) {
            return Collections.singletonList(this.fieldNamingPolicy.translateName(field));
        }
        String strValue = serializedName.value();
        String[] strArrAlternate = serializedName.alternate();
        if (strArrAlternate.length == 0) {
            return Collections.singletonList(strValue);
        }
        ArrayList arrayList = new ArrayList(strArrAlternate.length + 1);
        arrayList.add(strValue);
        for (String str : strArrAlternate) {
            arrayList.add(str);
        }
        return arrayList;
    }

    public static final class Adapter<T> extends TypeAdapter<T> {
        public final Map<String, BoundField> boundFields;
        public final ObjectConstructor<T> constructor;

        @Override // com.google.gson.TypeAdapter
        /* renamed from: read */
        public Object com_squareup_wire_ByteStringTypeAdapter__read$___twin___(JsonReader jsonReader) {
            return com_google_gson_internal_bind_ReflectiveTypeAdapterFactory$Adapter_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(this, jsonReader);
        }

        public T com_google_gson_internal_bind_ReflectiveTypeAdapterFactory$Adapter__read$___twin___(JsonReader jsonReader) {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            T tConstruct = this.constructor.construct();
            try {
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    BoundField boundField = this.boundFields.get(jsonReader.nextName());
                    if (boundField != null && boundField.deserialized) {
                        boundField.read(jsonReader, tConstruct);
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
                return tConstruct;
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            } catch (IllegalStateException e2) {
                throw new JsonSyntaxException(e2);
            }
        }

        public Adapter(ObjectConstructor<T> objectConstructor, Map<String, BoundField> map) {
            this.constructor = objectConstructor;
            this.boundFields = map;
        }

        public static Object com_google_gson_internal_bind_ReflectiveTypeAdapterFactory$Adapter_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(Adapter adapter, JsonReader jsonReader) {
            if (adapter == TypeAdapters.JSON_ELEMENT) {
                return JsonElementSortNameTypeAdapter.INSTANCE.com_squareup_wire_ByteStringTypeAdapter__read$___twin___(jsonReader);
            }
            return adapter.com_google_gson_internal_bind_ReflectiveTypeAdapterFactory$Adapter__read$___twin___(jsonReader);
        }

        @Override // com.google.gson.TypeAdapter
        public void write(JsonWriter jsonWriter, T t2) {
            if (t2 == null) {
                jsonWriter.nullValue();
                return;
            }
            jsonWriter.beginObject();
            try {
                for (BoundField boundField : this.boundFields.values()) {
                    if (boundField.writeField(t2)) {
                        jsonWriter.name(boundField.name);
                        boundField.write(jsonWriter, t2);
                    }
                }
                jsonWriter.endObject();
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            }
        }
    }

    public boolean excludeField(Field field, boolean z) {
        return excludeField(field, z, this.excluder);
    }

    public static List com_google_gson_internal_bind_ReflectiveTypeAdapterFactory_com_ss_android_ugc_aweme_lancet_network_GsonLancet_getFieldNames(ReflectiveTypeAdapterFactory reflectiveTypeAdapterFactory, Field field) {
        try {
            return reflectiveTypeAdapterFactory.com_google_gson_internal_bind_ReflectiveTypeAdapterFactory__getFieldNames$___twin___(field);
        } catch (IncompatibleClassChangeError e) {
            CrashlyticsWrapper.logException(e);
            return Collections.singletonList(reflectiveTypeAdapterFactory.fieldNamingPolicy.translateName(field));
        }
    }

    public <T> TypeAdapter<T> com_google_gson_internal_bind_ReflectiveTypeAdapterFactory__create$___twin___(Gson gson, TypeToken<T> typeToken) {
        Class<? super T> rawType = typeToken.getRawType();
        if (!Object.class.isAssignableFrom(rawType)) {
            return null;
        }
        return new Adapter(this.constructorConstructor.get(typeToken), getBoundFields(gson, typeToken, rawType));
    }

    public static abstract class BoundField {
        public final boolean deserialized;
        public final String name;
        public final boolean serialized;

        public abstract void read(JsonReader jsonReader, Object obj);

        public abstract void write(JsonWriter jsonWriter, Object obj);

        public abstract boolean writeField(Object obj);

        public BoundField(String str, boolean z, boolean z2) {
            this.name = str;
            this.serialized = z;
            this.deserialized = z2;
        }
    }

    public static boolean excludeField(Field field, boolean z, Excluder excluder) {
        if (!excluder.excludeClass(field.getType(), z) && !excluder.excludeField(field, z)) {
            return true;
        }
        return false;
    }

    public static TypeAdapter com_google_gson_internal_bind_ReflectiveTypeAdapterFactory_com_ss_android_ugc_aweme_lancet_GsonOptLancet_create(ReflectiveTypeAdapterFactory reflectiveTypeAdapterFactory, Gson gson, TypeToken typeToken) {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return reflectiveTypeAdapterFactory.com_google_gson_internal_bind_ReflectiveTypeAdapterFactory__create$___twin___(gson, typeToken);
        }
        boolean zIsEnable = GsonReflectExperiment.INSTANCE.isEnable(2);
        TypeAdapterFactory patchReflectiveTypeAdapterFactory = (TypeAdapterFactory) reflectiveTypeAdapterFactory.factoryProxy;
        if (patchReflectiveTypeAdapterFactory == null) {
            ConstructorConstructor constructorConstructor = reflectiveTypeAdapterFactory.constructorConstructor;
            FieldNamingStrategy fieldNamingStrategy = reflectiveTypeAdapterFactory.fieldNamingPolicy;
            Excluder excluder = reflectiveTypeAdapterFactory.excluder;
            JsonAdapterAnnotationTypeAdapterFactory jsonAdapterAnnotationTypeAdapterFactory = reflectiveTypeAdapterFactory.jsonAdapterFactory;
            boolean zBooleanValue = ((Boolean) GsonReflectiveCacheOptAB.LIZ.getValue()).booleanValue();
            if (zIsEnable) {
                if (zBooleanValue) {
                    patchReflectiveTypeAdapterFactory = new OptReflectiveTypeAdapterFactoryV2(constructorConstructor, fieldNamingStrategy, excluder, jsonAdapterAnnotationTypeAdapterFactory);
                } else {
                    patchReflectiveTypeAdapterFactory = new OptReflectiveTypeAdapterFactory(constructorConstructor, fieldNamingStrategy, excluder, jsonAdapterAnnotationTypeAdapterFactory);
                }
            } else {
                patchReflectiveTypeAdapterFactory = new PatchReflectiveTypeAdapterFactory(constructorConstructor, fieldNamingStrategy, excluder, jsonAdapterAnnotationTypeAdapterFactory);
            }
            reflectiveTypeAdapterFactory.factoryProxy = patchReflectiveTypeAdapterFactory;
        }
        return patchReflectiveTypeAdapterFactory.create(gson, typeToken);
    }

    private Map<String, BoundField> getBoundFields(Gson gson, TypeToken<?> typeToken, Class<?> cls) {
        Class<?> rawType = cls;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (rawType.isInterface()) {
            return linkedHashMap;
        }
        Type type = typeToken.getType();
        while (rawType != Object.class) {
            Field[] declaredFields = rawType.getDeclaredFields();
            int length = declaredFields.length;
            boolean z = false;
            int i = 0;
            while (i < length) {
                Field field = declaredFields[i];
                boolean zExcludeField = excludeField(field, true);
                boolean zExcludeField2 = excludeField(field, z);
                if (zExcludeField || zExcludeField2) {
                    this.accessor.makeAccessible(field);
                    Type typeResolve = C$Gson$Types.resolve(typeToken.getType(), rawType, field.getGenericType());
                    List fieldNames = getFieldNames(field);
                    int size = fieldNames.size();
                    BoundField boundField = null;
                    int i2 = 0;
                    while (i2 < size) {
                        String str = (String) fieldNames.get(i2);
                        if (i2 != 0) {
                            zExcludeField = false;
                        }
                        Field field2 = field;
                        BoundField boundField2 = (BoundField) linkedHashMap.put(str, createBoundField(gson, field2, str, TypeToken.get(typeResolve), zExcludeField, zExcludeField2));
                        if (boundField == null) {
                            boundField = boundField2;
                        }
                        i2++;
                        field = field2;
                    }
                    if (boundField != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(type);
                        sb.append(" declares multiple JSON fields named ");
                        sb.append(boundField.name);
                        throw new IllegalArgumentException(StringBuilderCache.release(sb));
                    }
                }
                i++;
                z = false;
            }
            typeToken = TypeToken.get(C$Gson$Types.resolve(typeToken.getType(), rawType, rawType.getGenericSuperclass()));
            rawType = typeToken.getRawType();
        }
        return linkedHashMap;
    }

    public ReflectiveTypeAdapterFactory(ConstructorConstructor constructorConstructor, FieldNamingStrategy fieldNamingStrategy, Excluder excluder, JsonAdapterAnnotationTypeAdapterFactory jsonAdapterAnnotationTypeAdapterFactory) {
        this.constructorConstructor = constructorConstructor;
        this.fieldNamingPolicy = fieldNamingStrategy;
        this.excluder = excluder;
        this.jsonAdapterFactory = jsonAdapterAnnotationTypeAdapterFactory;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.BoundField createBoundField(final com.google.gson.Gson r14, final java.lang.reflect.Field r15, java.lang.String r16, final com.google.gson.reflect.TypeToken<?> r17, boolean r18, boolean r19) {
        /*
            r13 = this;
            r11 = r17
            java.lang.Class r0 = r11.getRawType()
            boolean r12 = com.google.gson.internal.Primitives.isPrimitive(r0)
            java.lang.Class<com.google.gson.annotations.JsonAdapter> r0 = com.google.gson.annotations.JsonAdapter.class
            r7 = r15
            java.lang.annotation.Annotation r2 = r7.getAnnotation(r0)
            com.google.gson.annotations.JsonAdapter r2 = (com.google.gson.annotations.JsonAdapter) r2
            r10 = r14
            r3 = r13
            if (r2 == 0) goto L34
            com.google.gson.internal.bind.JsonAdapterAnnotationTypeAdapterFactory r1 = r3.jsonAdapterFactory
            com.google.gson.internal.ConstructorConstructor r0 = r3.constructorConstructor
            com.google.gson.TypeAdapter r9 = r1.getTypeAdapter(r0, r10, r11, r2)
            if (r9 == 0) goto L35
            r8 = 1
        L22:
            if (r9 != 0) goto L28
            com.google.gson.TypeAdapter r9 = r10.getAdapter(r11)
        L28:
            com.google.gson.internal.bind.ReflectiveTypeAdapterFactory$1 r2 = new com.google.gson.internal.bind.ReflectiveTypeAdapterFactory$1
            r6 = r19
            r5 = r18
            r4 = r16
            r2.<init>(r4, r5, r6)
            return r2
        L34:
            r9 = 0
        L35:
            r8 = 0
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.createBoundField(com.google.gson.Gson, java.lang.reflect.Field, java.lang.String, com.google.gson.reflect.TypeToken, boolean, boolean):com.google.gson.internal.bind.ReflectiveTypeAdapterFactory$BoundField");
    }
}
