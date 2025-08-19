package com.google.gson.internal.bind;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.FieldNamingPolicy;
import com.google.gson.FieldNamingStrategy;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.gson.internal.C$Gson$Types;
import com.google.gson.internal.ConstructorConstructor;
import com.google.gson.internal.Excluder;
import com.google.gson.internal.ObjectConstructor;
import com.google.gson.internal.bind.IReflectiveInfoPool;
import com.google.gson.internal.reflect.ReflectionAccessor;
import com.google.gson.patch.GsonPatchMerger;
import com.google.gson.patch.PatchTree;
import com.google.gson.patch.PatchTypeAdapter;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.ss.android.ugc.aweme.experiment.GsonInnerOptAB;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.json.JsonElementSortNameTypeAdapter;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes21.dex */
public final class OptReflectiveTypeAdapterFactory implements TypeAdapterFactory {
    public static boolean sCreateAdapterOpt = ((Boolean) GsonInnerOptAB.LJIIIZ.getValue()).booleanValue();
    public ConstructorConstructor constructorConstructor;
    public Excluder excluder;
    public FieldNamingStrategy fieldNamingPolicy;
    public JsonAdapterAnnotationTypeAdapterFactory jsonAdapterFactory;
    public final IReflectiveInfoPool mReflectiveInfoPool = ReflectiveInfoPool.get();
    public final ReflectionAccessor accessor = ReflectionAccessor.getInstance();

    public interface EnsureCallback<T> {
        T call(Object obj);
    }

    public static class DelegateObjectConstructor<T> implements ObjectConstructor<T> {
        public T cached;
        public final ObjectConstructor<T> constructor;

        @Override // com.google.gson.internal.ObjectConstructor
        public T construct() {
            T t2 = null;
            if (this.cached != null) {
                synchronized (this) {
                    T t3 = this.cached;
                    if (t3 != null) {
                        this.cached = null;
                        t2 = t3;
                    }
                }
            }
            if (t2 == null) {
                return this.constructor.construct();
            }
            return t2;
        }

        public DelegateObjectConstructor(ObjectConstructor<T> objectConstructor, T t2) {
            this.constructor = objectConstructor;
            this.cached = t2;
        }
    }

    public static final class Adapter<T> extends PatchTypeAdapter<T> {
        public volatile Map<String, BoundField> boundFields;
        public final EnsureCallback<Map<String, BoundField>> callable;
        public final ObjectConstructor<T> constructor;
        public final Gson gson;

        @Override // com.google.gson.TypeAdapter
        /* renamed from: read */
        public Object com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___(JsonReader jsonReader) {
            return com_google_gson_internal_bind_OptReflectiveTypeAdapterFactory$Adapter_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(this, jsonReader);
        }

        private void ensure(T t2) {
            if (this.boundFields == null) {
                this.boundFields = this.callable.call(t2);
            }
        }

        public T com_google_gson_internal_bind_OptReflectiveTypeAdapterFactory$Adapter__read$___twin___(JsonReader jsonReader) {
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

        public static Object com_google_gson_internal_bind_OptReflectiveTypeAdapterFactory$Adapter_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(Adapter adapter, JsonReader jsonReader) {
            if (adapter == TypeAdapters.JSON_ELEMENT) {
                return JsonElementSortNameTypeAdapter.INSTANCE.com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___(jsonReader);
            }
            return adapter.com_google_gson_internal_bind_OptReflectiveTypeAdapterFactory$Adapter__read$___twin___(jsonReader);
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

    private SerializedName getSerializedName(Field field) {
        try {
            return (SerializedName) field.getAnnotation(SerializedName.class);
        } catch (IncompatibleClassChangeError e) {
            CrashlyticsWrapper.logException(e);
            return null;
        }
    }

    private Field[] getFields(Class<?> cls) {
        Field[] fieldArrFindFieldsByType = this.mReflectiveInfoPool.findFieldsByType(cls);
        if (fieldArrFindFieldsByType != null) {
            return fieldArrFindFieldsByType;
        }
        synchronized (cls) {
            Field[] fieldArrFindFieldsByType2 = this.mReflectiveInfoPool.findFieldsByType(cls);
            if (fieldArrFindFieldsByType2 != null) {
                return fieldArrFindFieldsByType2;
            }
            Field[] declaredFields = cls.getDeclaredFields();
            this.mReflectiveInfoPool.saveFields(cls, declaredFields);
            return declaredFields;
        }
    }

    private List<String> getFieldNames(Field field, FieldNamingStrategy fieldNamingStrategy) {
        return Collections.singletonList(fieldNamingStrategy.translateName(field));
    }

    private List<String> getFieldNamesByAnnotation(Field field, SerializedName serializedName) {
        try {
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
        } catch (IncompatibleClassChangeError e) {
            CrashlyticsWrapper.logException(e);
            return getFieldNames(field, FieldNamingPolicy.IDENTITY);
        }
    }

    private List<ReflectiveInfo> getOrCreateReflectiveIfs(TypeToken<?> typeToken, Class<?> cls) {
        List<ReflectiveInfo> listFindReflectiveIfsByType = this.mReflectiveInfoPool.findReflectiveIfsByType(typeToken);
        if (listFindReflectiveIfsByType != null) {
            return listFindReflectiveIfsByType;
        }
        this.mReflectiveInfoPool.entrance(typeToken);
        ArrayList arrayList = new ArrayList();
        for (Field field : getFields(cls)) {
            arrayList.add(getReflectiveInfoWithCache(typeToken, cls, field));
        }
        this.mReflectiveInfoPool.saveReflectiveIfs(typeToken, arrayList);
        this.mReflectiveInfoPool.appearance(typeToken);
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0057 A[PHI: r2
      0x0057: PHI (r2v3 com.google.gson.internal.ObjectConstructor<T>) = 
      (r2v0 com.google.gson.internal.ObjectConstructor<T>)
      (r2v0 com.google.gson.internal.ObjectConstructor<T>)
      (r2v0 com.google.gson.internal.ObjectConstructor<T>)
      (r2v0 com.google.gson.internal.ObjectConstructor<T>)
      (r2v1 com.google.gson.internal.ObjectConstructor<T>)
     binds: [B:14:0x003d, B:24:0x0057, B:16:0x0043, B:18:0x0049, B:20:0x0055] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.gson.TypeAdapterFactory
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public <T> com.google.gson.TypeAdapter<T> create(final com.google.gson.Gson r5, final com.google.gson.reflect.TypeToken<T> r6) {
        /*
            r4 = this;
            java.lang.Class r3 = r6.getRawType()
            java.lang.Class<java.lang.Object> r0 = java.lang.Object.class
            boolean r1 = r0.isAssignableFrom(r3)
            r0 = 0
            if (r1 != 0) goto Le
            return r0
        Le:
            com.google.gson.internal.ConstructorConstructor r0 = r4.constructorConstructor
            com.google.gson.internal.ObjectConstructor r2 = r0.get(r6)
            com.ss.android.ugc.aweme.experiment.GsonReflectExperiment r1 = com.ss.android.ugc.aweme.experiment.GsonReflectExperiment.INSTANCE
            boolean r0 = r1.isDemandTypeAdapter()
            if (r0 == 0) goto L37
            r0 = 32
            boolean r0 = r1.isEnable(r0)
            if (r0 == 0) goto L2c
            java.lang.Class<X.0jaS> r0 = X.InterfaceC1290850jaS.class
            boolean r0 = r0.isAssignableFrom(r3)
            if (r0 != 0) goto L37
        L2c:
            com.google.gson.internal.bind.OptReflectiveTypeAdapterFactory$Adapter r1 = new com.google.gson.internal.bind.OptReflectiveTypeAdapterFactory$Adapter
            com.google.gson.internal.bind.OptReflectiveTypeAdapterFactory$1 r0 = new com.google.gson.internal.bind.OptReflectiveTypeAdapterFactory$1
            r0.<init>()
            r1.<init>(r5, r2, r0)
            return r1
        L37:
            r0 = 16
            boolean r0 = r1.isEnable(r0)
            if (r0 == 0) goto L57
            boolean r0 = r3.isInterface()     // Catch: java.lang.Throwable -> L57
            if (r0 != 0) goto L57
            java.lang.Object r1 = r2.construct()     // Catch: java.lang.Throwable -> L57
            if (r1 == 0) goto L57
            com.google.gson.internal.bind.OptReflectiveTypeAdapterFactory$DelegateObjectConstructor r0 = new com.google.gson.internal.bind.OptReflectiveTypeAdapterFactory$DelegateObjectConstructor
            r0.<init>(r2, r1)
            java.util.Map r1 = r4.getBoundFieldsProxy(r5, r6, r3, r1)
            r2 = r0
            if (r1 != 0) goto L5b
        L57:
            java.util.Map r1 = r4.getBoundFields(r5, r6, r3)
        L5b:
            com.google.gson.internal.bind.OptReflectiveTypeAdapterFactory$Adapter r0 = new com.google.gson.internal.bind.OptReflectiveTypeAdapterFactory$Adapter
            r0.<init>(r5, r2, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.internal.bind.OptReflectiveTypeAdapterFactory.create(com.google.gson.Gson, com.google.gson.reflect.TypeToken):com.google.gson.TypeAdapter");
    }

    public static boolean excludeField(Field field, boolean z, Excluder excluder) {
        if (!excluder.excludeClass(field.getType(), z) && !excluder.excludeField(field, z)) {
            return true;
        }
        return false;
    }

    private ReflectiveInfo getReflectiveInfoWithCache(TypeToken<?> typeToken, Class<?> cls, Field field) {
        IReflectiveInfoPool.CreateResult createResultObtainOrCreate = this.mReflectiveInfoPool.obtainOrCreate(typeToken, field);
        if (createResultObtainOrCreate.isCreator) {
            createResultObtainOrCreate.info.updateField(field);
            updateReflectiveInfo(createResultObtainOrCreate.info, typeToken, cls);
        }
        return createResultObtainOrCreate.info;
    }

    private void retryIfNotComplete(ReflectiveInfo reflectiveInfo, TypeToken<?> typeToken, Class<?> cls) {
        if (reflectiveInfo.getStatus() != 2) {
            synchronized (reflectiveInfo) {
                if (reflectiveInfo.getStatus() != 2) {
                    updateReflectiveInfo(reflectiveInfo, typeToken, cls);
                }
            }
        }
    }

    private void updateReflectiveInfo(ReflectiveInfo reflectiveInfo, TypeToken<?> typeToken, Class<?> cls) {
        try {
            Field field = reflectiveInfo.getField();
            Excluder excluder = Excluder.DEFAULT;
            boolean zExcludeField = excludeField(field, true, excluder);
            boolean zExcludeField2 = excludeField(field, false, excluder);
            if (zExcludeField || zExcludeField2) {
                fillNonExcludeInfo(reflectiveInfo, field, typeToken, cls);
            }
            reflectiveInfo.updateExcludeInfo(zExcludeField, zExcludeField2);
            reflectiveInfo.notifyAllWaiter(true);
        } catch (Throwable th) {
            reflectiveInfo.notifyAllWaiter(false);
            throw th;
        }
    }

    public Map<String, BoundField> getBoundFields(Gson gson, TypeToken<?> typeToken, Class<?> cls) {
        boolean z;
        boolean zExcludeField;
        boolean zExcludeField2;
        List<String> fieldNames;
        Class<?> rawType = cls;
        TypeToken<?> typeToken2 = typeToken;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (rawType.isInterface()) {
            return linkedHashMap;
        }
        boolean z2 = true;
        if (this.excluder == Excluder.DEFAULT) {
            z = true;
        } else {
            z = false;
        }
        Type type = typeToken2.getType();
        while (rawType != Object.class) {
            for (ReflectiveInfo reflectiveInfo : getOrCreateReflectiveIfs(typeToken2, rawType)) {
                reflectiveInfo.waitFinish();
                retryIfNotComplete(reflectiveInfo, typeToken2, rawType);
                if (z) {
                    zExcludeField = reflectiveInfo.isSerialize();
                    zExcludeField2 = reflectiveInfo.isDeserialize();
                } else {
                    zExcludeField = excludeField(reflectiveInfo.getField(), z2, this.excluder);
                    zExcludeField2 = excludeField(reflectiveInfo.getField(), false, this.excluder);
                }
                if (zExcludeField || zExcludeField2) {
                    if (!z && reflectiveInfo.getFieldType() == null) {
                        fillNonExcludeInfo(reflectiveInfo, reflectiveInfo.getField(), typeToken2, rawType);
                    }
                    Type fieldType = reflectiveInfo.getFieldType();
                    if (reflectiveInfo.getAnnotationFieldNames() != null) {
                        fieldNames = reflectiveInfo.getAnnotationFieldNames();
                    } else if (this.fieldNamingPolicy == FieldNamingPolicy.IDENTITY) {
                        fieldNames = reflectiveInfo.getIdentityFieldNames();
                    } else {
                        fieldNames = getFieldNames(reflectiveInfo.getField(), this.fieldNamingPolicy);
                    }
                    int size = fieldNames.size();
                    BoundField boundField = null;
                    for (int i = 0; i < size; i++) {
                        String str = fieldNames.get(i);
                        if (i != 0) {
                            zExcludeField = false;
                        }
                        BoundField boundField2 = (BoundField) linkedHashMap.put(str, createBoundField(gson, reflectiveInfo.getField(), str, TypeToken.get(fieldType), zExcludeField, zExcludeField2, reflectiveInfo.getAnnotation()));
                        if (boundField == null) {
                            boundField = boundField2;
                        }
                    }
                    if (boundField == null) {
                        z2 = true;
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(type);
                        sb.append(" declares multiple JSON fields named ");
                        sb.append(boundField.name);
                        throw new IllegalArgumentException(StringBuilderCache.release(sb));
                    }
                }
            }
            TypeToken<?> typeTokenFindSuperType = this.mReflectiveInfoPool.findSuperType(typeToken2);
            if (typeTokenFindSuperType == null) {
                typeTokenFindSuperType = TypeToken.get(C$Gson$Types.resolve(typeToken2.getType(), rawType, rawType.getGenericSuperclass()));
                this.mReflectiveInfoPool.saveSuperType(typeToken2, typeTokenFindSuperType);
            }
            typeToken2 = typeTokenFindSuperType;
            rawType = typeTokenFindSuperType.getRawType();
        }
        return linkedHashMap;
    }

    public OptReflectiveTypeAdapterFactory(Object obj, Object obj2, Object obj3, Object obj4) {
        this.constructorConstructor = (ConstructorConstructor) obj;
        this.fieldNamingPolicy = (FieldNamingStrategy) obj2;
        this.excluder = (Excluder) obj3;
        this.jsonAdapterFactory = (JsonAdapterAnnotationTypeAdapterFactory) obj4;
    }

    private void fillNonExcludeInfo(ReflectiveInfo reflectiveInfo, Field field, TypeToken<?> typeToken, Class<?> cls) {
        List<String> fieldNamesByAnnotation;
        this.accessor.makeAccessible(field);
        Type typeResolve = C$Gson$Types.resolve(typeToken.getType(), cls, field.getGenericType());
        SerializedName serializedName = getSerializedName(field);
        List<String> fieldNames = null;
        if (serializedName != null) {
            fieldNamesByAnnotation = getFieldNamesByAnnotation(field, serializedName);
        } else {
            fieldNamesByAnnotation = null;
            fieldNames = getFieldNames(field, FieldNamingPolicy.IDENTITY);
        }
        reflectiveInfo.fillInfo(typeResolve, fieldNames, fieldNamesByAnnotation, (JsonAdapter) field.getAnnotation(JsonAdapter.class));
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.Map<java.lang.String, com.google.gson.internal.bind.BoundField> getBoundFieldsProxy(com.google.gson.Gson r9, com.google.gson.reflect.TypeToken<?> r10, java.lang.Class<?> r11, java.lang.Object r12) {
        /*
            r8 = this;
            int r0 = X.C1277050jEC.LIZ
            if (r0 <= 0) goto L37
            r7 = 1
        L5:
            java.lang.String r1 = "clazz"
            r5 = r11
            if (r7 == 0) goto L35
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r1)
            X.0jEF r0 = X.C1277050jEC.LIZIZ
            if (r0 == 0) goto L35
            java.lang.Object r6 = r0.get(r5)
            X.0jEG r6 = (X.C1277090jEG) r6
        L17:
            if (r6 != 0) goto L23
            boolean r0 = r12 instanceof X.InterfaceC1290840jaR
            if (r0 == 0) goto L23
            X.0jaR r12 = (X.InterfaceC1290840jaR) r12
            X.0jEG r6 = r12.LIZ()
        L23:
            r4 = r10
            r3 = r9
            r2 = r8
            if (r6 == 0) goto L3e
            if (r7 == 0) goto L39
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r1)
            X.0jEF r0 = X.C1277050jEC.LIZIZ
            if (r0 == 0) goto L39
            r0.put(r5, r6)
            goto L39
        L35:
            r6 = 0
            goto L17
        L37:
            r7 = 0
            goto L5
        L39:
            java.util.Map r0 = r2.getBoundFields(r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L3e
            return r0
        L3e:
            java.util.Map r0 = r2.getBoundFields(r3, r4, r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.internal.bind.OptReflectiveTypeAdapterFactory.getBoundFieldsProxy(com.google.gson.Gson, com.google.gson.reflect.TypeToken, java.lang.Class, java.lang.Object):java.util.Map");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0128 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.util.Map<java.lang.String, com.google.gson.internal.bind.BoundField> getBoundFields(com.google.gson.Gson r29, com.google.gson.reflect.TypeToken<?> r30, java.lang.Class<?> r31, X.C1277090jEG r32, boolean r33) {
        /*
            Method dump skipped, instructions count: 326
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.internal.bind.OptReflectiveTypeAdapterFactory.getBoundFields(com.google.gson.Gson, com.google.gson.reflect.TypeToken, java.lang.Class, X.0jEG, boolean):java.util.Map");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.google.gson.internal.bind.BoundField createBoundField(final com.google.gson.Gson r14, final java.lang.reflect.Field r15, java.lang.String r16, final com.google.gson.reflect.TypeToken<?> r17, boolean r18, boolean r19, com.google.gson.annotations.JsonAdapter r20) {
        /*
            r13 = this;
            r11 = r17
            java.lang.Class r0 = r11.getRawType()
            boolean r12 = com.google.gson.internal.Primitives.isPrimitive(r0)
            r2 = r20
            r10 = r14
            r3 = r13
            if (r2 == 0) goto L2e
            com.google.gson.internal.bind.JsonAdapterAnnotationTypeAdapterFactory r1 = r3.jsonAdapterFactory
            com.google.gson.internal.ConstructorConstructor r0 = r3.constructorConstructor
            com.google.gson.TypeAdapter r9 = r1.getTypeAdapter(r0, r10, r11, r2)
            if (r9 == 0) goto L2f
            r8 = 1
        L1b:
            if (r9 != 0) goto L21
            com.google.gson.TypeAdapter r9 = r10.getAdapter(r11)
        L21:
            com.google.gson.internal.bind.OptReflectiveTypeAdapterFactory$2 r2 = new com.google.gson.internal.bind.OptReflectiveTypeAdapterFactory$2
            r6 = r19
            r5 = r18
            r4 = r16
            r7 = r15
            r2.<init>(r4, r5, r6)
            return r2
        L2e:
            r9 = 0
        L2f:
            r8 = 0
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.internal.bind.OptReflectiveTypeAdapterFactory.createBoundField(com.google.gson.Gson, java.lang.reflect.Field, java.lang.String, com.google.gson.reflect.TypeToken, boolean, boolean, com.google.gson.annotations.JsonAdapter):com.google.gson.internal.bind.BoundField");
    }
}
