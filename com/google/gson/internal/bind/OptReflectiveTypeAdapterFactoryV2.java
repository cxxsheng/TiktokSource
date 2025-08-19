package com.google.gson.internal.bind;

import X.C328820Co1;
import X.InterfaceC1290850jaS;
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
import com.google.gson.patch.GsonPatchMerger;
import com.google.gson.patch.PatchTree;
import com.google.gson.patch.PatchTypeAdapter;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.ss.android.ugc.aweme.experiment.GsonInnerOptAB;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.json.JsonElementSortNameTypeAdapter;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class OptReflectiveTypeAdapterFactoryV2 implements TypeAdapterFactory {
    public static final boolean sCreateAdapterOpt = ((Boolean) GsonInnerOptAB.LJIIIZ.getValue()).booleanValue();
    public final ReflectionAccessor accessor = ReflectionAccessor.getInstance();
    public final ConstructorConstructor constructorConstructor;
    public final Excluder excluder;
    public final FieldNamingStrategy fieldNamingPolicy;
    public final JsonAdapterAnnotationTypeAdapterFactory jsonAdapterFactory;

    public interface EnsureCallback<T> {
        T call(Object obj);
    }

    public static final class Adapter<T> extends PatchTypeAdapter<T> {
        public volatile Map<String, BoundField> boundFields;
        public final EnsureCallback<Map<String, BoundField>> callable;
        public final ObjectConstructor<T> constructor;
        public final Gson gson;

        @Override // com.google.gson.TypeAdapter
        /* renamed from: read */
        public Object com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___(JsonReader jsonReader) {
            return com_google_gson_internal_bind_OptReflectiveTypeAdapterFactoryV2$Adapter_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(this, jsonReader);
        }

        private void ensure(T t2) {
            if (this.boundFields == null) {
                this.boundFields = this.callable.call(t2);
            }
        }

        public T com_google_gson_internal_bind_OptReflectiveTypeAdapterFactoryV2$Adapter__read$___twin___(JsonReader jsonReader) {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            T tConstruct = this.constructor.construct();
            ensure(tConstruct);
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

        public static Object com_google_gson_internal_bind_OptReflectiveTypeAdapterFactoryV2$Adapter_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(Adapter adapter, JsonReader jsonReader) {
            if (adapter == TypeAdapters.JSON_ELEMENT) {
                return JsonElementSortNameTypeAdapter.INSTANCE.com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___(jsonReader);
            }
            return adapter.com_google_gson_internal_bind_OptReflectiveTypeAdapterFactoryV2$Adapter__read$___twin___(jsonReader);
        }

        @Override // com.google.gson.TypeAdapter
        public void write(JsonWriter jsonWriter, T t2) {
            if (t2 == null) {
                jsonWriter.nullValue();
                return;
            }
            ensure(t2);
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

        public Adapter(Gson gson, ObjectConstructor<T> objectConstructor, EnsureCallback<Map<String, BoundField>> ensureCallback) {
            this.gson = gson;
            this.constructor = objectConstructor;
            this.callable = ensureCallback;
        }

        @Override // com.google.gson.patch.PatchTypeAdapter
        public T apply(PatchTree patchTree, T t2, Map<Object, Set<String>> map) {
            ensure(t2);
            GsonPatchMerger.applyPatchToObject(this.gson, this.boundFields, patchTree, t2, map);
            return t2;
        }

        public Adapter(Gson gson, ObjectConstructor<T> objectConstructor, Map<String, BoundField> map) {
            this.gson = gson;
            this.constructor = objectConstructor;
            this.boundFields = map;
        }
    }

    private List<String> getFieldNames(Field field) {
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

    public boolean excludeField(Field field, boolean z) {
        return excludeField(field, z, this.excluder);
    }

    @Override // com.google.gson.TypeAdapterFactory
    public <T> TypeAdapter<T> create(final Gson gson, final TypeToken<T> typeToken) {
        final Class<? super T> type = typeToken.getRawType();
        if (!Object.class.isAssignableFrom(type)) {
            return null;
        }
        ObjectConstructor<T> objectConstructor = this.constructorConstructor.get(typeToken);
        Intrinsics.checkNotNullParameter(type, "type");
        Class<?> cls = C328820Co1.LIZ;
        if (cls != null && cls.isAssignableFrom(type)) {
            GsonReflectExperiment gsonReflectExperiment = GsonReflectExperiment.INSTANCE;
            boolean forcePreloadAdapter = gsonReflectExperiment.getForcePreloadAdapter();
            gsonReflectExperiment.setForcePreloadAdapter(true);
            Adapter adapter = new Adapter(gson, objectConstructor, getBoundFields(gson, typeToken, type));
            gsonReflectExperiment.setForcePreloadAdapter(forcePreloadAdapter);
            return adapter;
        }
        GsonReflectExperiment gsonReflectExperiment2 = GsonReflectExperiment.INSTANCE;
        if (gsonReflectExperiment2.isDemandTypeAdapter() && (!gsonReflectExperiment2.isEnable(32) || !InterfaceC1290850jaS.class.isAssignableFrom(type))) {
            return new Adapter(gson, objectConstructor, new EnsureCallback<Map<String, BoundField>>() { // from class: com.google.gson.internal.bind.OptReflectiveTypeAdapterFactoryV2.1
                @Override // com.google.gson.internal.bind.OptReflectiveTypeAdapterFactoryV2.EnsureCallback
                public Map<String, BoundField> call(Object obj) {
                    return OptReflectiveTypeAdapterFactoryV2.this.getBoundFields(gson, typeToken, type);
                }
            });
        }
        return new Adapter(gson, objectConstructor, getBoundFields(gson, typeToken, type));
    }

    public static boolean excludeField(Field field, boolean z, Excluder excluder) {
        if (!excluder.excludeClass(field.getType(), z) && !excluder.excludeField(field, z)) {
            return true;
        }
        return false;
    }

    public Map<String, BoundField> getBoundFields(Gson gson, TypeToken<?> typeToken, Class<?> cls) {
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
                    List<String> fieldNames = getFieldNames(field);
                    int size = fieldNames.size();
                    BoundField boundField = null;
                    int i2 = 0;
                    while (i2 < size) {
                        String str = fieldNames.get(i2);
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

    public OptReflectiveTypeAdapterFactoryV2(Object obj, Object obj2, Object obj3, Object obj4) {
        this.constructorConstructor = (ConstructorConstructor) obj;
        this.fieldNamingPolicy = (FieldNamingStrategy) obj2;
        this.excluder = (Excluder) obj3;
        this.jsonAdapterFactory = (JsonAdapterAnnotationTypeAdapterFactory) obj4;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.google.gson.internal.bind.BoundField createBoundField(final com.google.gson.Gson r14, final java.lang.reflect.Field r15, java.lang.String r16, final com.google.gson.reflect.TypeToken<?> r17, boolean r18, boolean r19) {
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
            com.google.gson.internal.bind.OptReflectiveTypeAdapterFactoryV2$2 r2 = new com.google.gson.internal.bind.OptReflectiveTypeAdapterFactoryV2$2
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.internal.bind.OptReflectiveTypeAdapterFactoryV2.createBoundField(com.google.gson.Gson, java.lang.reflect.Field, java.lang.String, com.google.gson.reflect.TypeToken, boolean, boolean):com.google.gson.internal.bind.BoundField");
    }
}
