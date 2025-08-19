package com.google.gson;

import X.C1258560ikN;
import X.C1277060jED;
import X.C1277240jEV;
import X.C1277250jEW;
import X.C1290710jaE;
import X.C1290730jaG;
import android.util.LruCache;
import com.GlobalProxyLancet;
import com.bytedance.android.common.sonic.SonicJsonParser;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.internal.ConstructorConstructor;
import com.google.gson.internal.Excluder;
import com.google.gson.internal.Primitives;
import com.google.gson.internal.Streams;
import com.google.gson.internal.bind.ArrayTypeAdapter;
import com.google.gson.internal.bind.CollectionTypeAdapterFactory;
import com.google.gson.internal.bind.DateTypeAdapter;
import com.google.gson.internal.bind.JsonAdapterAnnotationTypeAdapterFactory;
import com.google.gson.internal.bind.JsonTreeReader;
import com.google.gson.internal.bind.JsonTreeWriter;
import com.google.gson.internal.bind.MapTypeAdapterFactory;
import com.google.gson.internal.bind.ObjectTypeAdapter;
import com.google.gson.internal.bind.ReflectiveTypeAdapterFactory;
import com.google.gson.internal.bind.SqlDateTypeAdapter;
import com.google.gson.internal.bind.TimeTypeAdapter;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.google.gson.stream.MalformedJsonException;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.experiment.ObjMemoryOptAB;
import com.ss.android.ugc.aweme.experiment.SonicGsonLenOpt;
import com.ss.android.ugc.aweme.json.JsonElementSortNameTypeAdapter;
import com.ss.android.ugc.aweme.lancet.GsonMonitorHelper;
import com.ss.android.ugc.aweme.lancet.GsonOptLancet;
import com.ss.android.ugc.aweme.lancet.MemoryOptLancet;
import com.ss.android.ugc.aweme.lancet.gson.sonic.SonicGsonOpt;
import com.ss.android.ugc.aweme.lancet.miuiwidget.MiuiOptLancet;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;

/* loaded from: classes21.dex */
public final class Gson {
    public static final TypeToken<?> NULL_KEY_SURROGATE = TypeToken.get(Object.class);
    public final List<TypeAdapterFactory> builderFactories;
    public final List<TypeAdapterFactory> builderHierarchyFactories;
    public final ThreadLocal<Map<TypeToken<?>, FutureTypeAdapter<?>>> calls;
    public final boolean complexMapKeySerialization;
    public final ConstructorConstructor constructorConstructor;
    public final String datePattern;
    public final int dateStyle;
    public final Excluder excluder;
    public final List<TypeAdapterFactory> factories;
    public final FieldNamingStrategy fieldNamingStrategy;
    public final boolean generateNonExecutableJson;
    public final boolean htmlSafe;
    public final Map<Type, InstanceCreator<?>> instanceCreators;
    public Object invokeProxy;
    public final JsonAdapterAnnotationTypeAdapterFactory jsonAdapterFactory;
    public final boolean lenient;
    public final LongSerializationPolicy longSerializationPolicy;
    public final boolean prettyPrinting;
    public final boolean serializeNulls;
    public final boolean serializeSpecialFloatingPointValues;
    public final int timeStyle;
    public Object typeAdapterLruCache;
    public final Map<TypeToken<?>, TypeAdapter<?>> typeTokenCache;

    public Object fromJson(JsonReader jsonReader, Type type) {
        return com_google_gson_Gson_com_ss_android_ugc_aweme_lancet_GsonOptLancet_fromJson(this, jsonReader, type);
    }

    public Object fromJson(String str, Class cls) {
        return com_google_gson_Gson_com_ss_android_ugc_aweme_lancet_GsonOptLancet_fromJson(this, str, cls);
    }

    public TypeAdapter getAdapter(TypeToken typeToken) {
        return com_google_gson_Gson_com_ss_android_ugc_aweme_lancet_GsonOptLancet_getAdapter(this, typeToken);
    }

    public JsonReader newJsonReader(Reader reader) {
        return com_google_gson_Gson_com_ss_android_ugc_aweme_lancet_GsonOptLancet_newJsonReader(this, reader);
    }

    public String toJson(JsonElement jsonElement) {
        return com_google_gson_Gson_com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toJson(this, jsonElement);
    }

    public String toJson(Object obj, Type type) {
        return com_google_gson_Gson_com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toJson(this, obj, type);
    }

    public void toJson(JsonElement jsonElement, JsonWriter jsonWriter) {
        com_google_gson_Gson_com_ss_android_ugc_aweme_lancet_GsonOptLancet_toJson(this, jsonElement, jsonWriter);
    }

    public void toJson(Object obj, Type type, JsonWriter jsonWriter) {
        com_google_gson_Gson_com_ss_android_ugc_aweme_lancet_GsonOptLancet_toJson(this, obj, type, jsonWriter);
    }

    public Excluder excluder() {
        return this.excluder;
    }

    public FieldNamingStrategy fieldNamingStrategy() {
        return this.fieldNamingStrategy;
    }

    public boolean htmlSafe() {
        return this.htmlSafe;
    }

    public boolean serializeNulls() {
        return this.serializeNulls;
    }

    public GsonBuilder newBuilder() {
        return new GsonBuilder(this);
    }

    public Gson() {
        this(Excluder.DEFAULT, FieldNamingPolicy.IDENTITY, Collections.emptyMap(), false, false, false, true, false, false, false, LongSerializationPolicy.DEFAULT, null, 2, 2, Collections.emptyList(), Collections.emptyList(), Collections.emptyList());
    }

    public String toString() {
        return "{serializeNulls:" + this.serializeNulls + ",factories:" + this.factories + ",instanceCreators:" + this.constructorConstructor + "}";
    }

    /* loaded from: classes53.dex */
    public static class FutureTypeAdapter<T> extends TypeAdapter<T> {
        public TypeAdapter<T> delegate;

        @Override // com.google.gson.TypeAdapter
        /* renamed from: read */
        public Object com_google_gson_internal_bind_TimeTypeAdapter__read$___twin___(JsonReader jsonReader) {
            return com_google_gson_Gson$FutureTypeAdapter_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(this, jsonReader);
        }

        public T com_google_gson_Gson$FutureTypeAdapter__read$___twin___(JsonReader jsonReader) {
            TypeAdapter<T> typeAdapter = this.delegate;
            if (typeAdapter != null) {
                return typeAdapter.com_google_gson_internal_bind_TimeTypeAdapter__read$___twin___(jsonReader);
            }
            throw new IllegalStateException();
        }

        public void setDelegate(TypeAdapter<T> typeAdapter) {
            if (this.delegate == null) {
                this.delegate = typeAdapter;
                return;
            }
            throw new AssertionError();
        }

        public static Object com_google_gson_Gson$FutureTypeAdapter_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(FutureTypeAdapter futureTypeAdapter, JsonReader jsonReader) {
            if (futureTypeAdapter == TypeAdapters.JSON_ELEMENT) {
                return JsonElementSortNameTypeAdapter.INSTANCE.com_google_gson_internal_bind_TimeTypeAdapter__read$___twin___(jsonReader);
            }
            return futureTypeAdapter.com_google_gson_Gson$FutureTypeAdapter__read$___twin___(jsonReader);
        }

        @Override // com.google.gson.TypeAdapter
        public void write(JsonWriter jsonWriter, T t2) {
            TypeAdapter<T> typeAdapter = this.delegate;
            if (typeAdapter != null) {
                typeAdapter.write(jsonWriter, t2);
                return;
            }
            throw new IllegalStateException();
        }
    }

    public static TypeAdapter<AtomicLong> atomicLongAdapter(final TypeAdapter<Number> typeAdapter) {
        return new TypeAdapter<AtomicLong>() { // from class: com.google.gson.Gson.4
            /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.concurrent.atomic.AtomicLong] */
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read */
            public /* bridge */ /* synthetic */ AtomicLong com_google_gson_internal_bind_TimeTypeAdapter__read$___twin___(JsonReader jsonReader) {
                return com_google_gson_Gson$4_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(this, jsonReader);
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: read, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public AtomicLong com_google_gson_Gson$4__read$___twin___(JsonReader jsonReader) {
                return new AtomicLong(((Number) typeAdapter.com_google_gson_internal_bind_TimeTypeAdapter__read$___twin___(jsonReader)).longValue());
            }

            public static Object com_google_gson_Gson$4_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(AnonymousClass4 anonymousClass4, JsonReader jsonReader) {
                if (anonymousClass4 == TypeAdapters.JSON_ELEMENT) {
                    return JsonElementSortNameTypeAdapter.INSTANCE.com_google_gson_internal_bind_TimeTypeAdapter__read$___twin___(jsonReader);
                }
                return anonymousClass4.com_google_gson_Gson$4__read$___twin___(jsonReader);
            }

            @Override // com.google.gson.TypeAdapter
            public void write(JsonWriter jsonWriter, AtomicLong atomicLong) {
                typeAdapter.write(jsonWriter, Long.valueOf(atomicLong.get()));
            }
        }.nullSafe();
    }

    public static TypeAdapter<AtomicLongArray> atomicLongArrayAdapter(final TypeAdapter<Number> typeAdapter) {
        return new TypeAdapter<AtomicLongArray>() { // from class: com.google.gson.Gson.5
            /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.concurrent.atomic.AtomicLongArray] */
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read */
            public /* bridge */ /* synthetic */ AtomicLongArray com_google_gson_internal_bind_TimeTypeAdapter__read$___twin___(JsonReader jsonReader) {
                return com_google_gson_Gson$5_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(this, jsonReader);
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: read, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public AtomicLongArray com_google_gson_Gson$5__read$___twin___(JsonReader jsonReader) {
                ArrayList arrayList = new ArrayList();
                jsonReader.beginArray();
                while (jsonReader.hasNext()) {
                    arrayList.add(Long.valueOf(((Number) typeAdapter.com_google_gson_internal_bind_TimeTypeAdapter__read$___twin___(jsonReader)).longValue()));
                }
                jsonReader.endArray();
                int size = arrayList.size();
                AtomicLongArray atomicLongArray = new AtomicLongArray(size);
                for (int i = 0; i < size; i++) {
                    atomicLongArray.set(i, ((Long) arrayList.get(i)).longValue());
                }
                return atomicLongArray;
            }

            public static Object com_google_gson_Gson$5_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(AnonymousClass5 anonymousClass5, JsonReader jsonReader) {
                if (anonymousClass5 == TypeAdapters.JSON_ELEMENT) {
                    return JsonElementSortNameTypeAdapter.INSTANCE.com_google_gson_internal_bind_TimeTypeAdapter__read$___twin___(jsonReader);
                }
                return anonymousClass5.com_google_gson_Gson$5__read$___twin___(jsonReader);
            }

            @Override // com.google.gson.TypeAdapter
            public void write(JsonWriter jsonWriter, AtomicLongArray atomicLongArray) {
                jsonWriter.beginArray();
                int length = atomicLongArray.length();
                for (int i = 0; i < length; i++) {
                    typeAdapter.write(jsonWriter, Long.valueOf(atomicLongArray.get(i)));
                }
                jsonWriter.endArray();
            }
        }.nullSafe();
    }

    private TypeAdapter<Number> doubleAdapter(boolean z) {
        if (z) {
            return TypeAdapters.DOUBLE;
        }
        return new TypeAdapter<Number>() { // from class: com.google.gson.Gson.1
            /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Number, java.lang.Object] */
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read, reason: avoid collision after fix types in other method */
            public /* bridge */ /* synthetic */ Number com_google_gson_internal_bind_TimeTypeAdapter__read$___twin___(JsonReader jsonReader) {
                return com_google_gson_Gson$1_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(this, jsonReader);
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: read, reason: merged with bridge method [inline-methods] */
            public Number com_google_gson_Gson$1__read$___twin___(JsonReader jsonReader) {
                if (jsonReader.peek() == JsonToken.NULL) {
                    jsonReader.nextNull();
                    return null;
                }
                return Double.valueOf(jsonReader.nextDouble());
            }

            public static Object com_google_gson_Gson$1_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(AnonymousClass1 anonymousClass1, JsonReader jsonReader) {
                if (anonymousClass1 == TypeAdapters.JSON_ELEMENT) {
                    return JsonElementSortNameTypeAdapter.INSTANCE.com_google_gson_internal_bind_TimeTypeAdapter__read$___twin___(jsonReader);
                }
                return anonymousClass1.com_google_gson_Gson$1__read$___twin___(jsonReader);
            }

            @Override // com.google.gson.TypeAdapter
            public void write(JsonWriter jsonWriter, Number number) {
                if (number == null) {
                    jsonWriter.nullValue();
                } else {
                    Gson.checkValidFloatingPoint(number.doubleValue());
                    jsonWriter.value(number);
                }
            }
        };
    }

    private TypeAdapter<Number> floatAdapter(boolean z) {
        if (z) {
            return TypeAdapters.FLOAT;
        }
        return new TypeAdapter<Number>() { // from class: com.google.gson.Gson.2
            /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Number, java.lang.Object] */
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read, reason: avoid collision after fix types in other method */
            public /* bridge */ /* synthetic */ Number com_google_gson_internal_bind_TimeTypeAdapter__read$___twin___(JsonReader jsonReader) {
                return com_google_gson_Gson$2_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(this, jsonReader);
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: read, reason: merged with bridge method [inline-methods] */
            public Number com_google_gson_Gson$2__read$___twin___(JsonReader jsonReader) {
                if (jsonReader.peek() == JsonToken.NULL) {
                    jsonReader.nextNull();
                    return null;
                }
                return Float.valueOf((float) jsonReader.nextDouble());
            }

            public static Object com_google_gson_Gson$2_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(AnonymousClass2 anonymousClass2, JsonReader jsonReader) {
                if (anonymousClass2 == TypeAdapters.JSON_ELEMENT) {
                    return JsonElementSortNameTypeAdapter.INSTANCE.com_google_gson_internal_bind_TimeTypeAdapter__read$___twin___(jsonReader);
                }
                return anonymousClass2.com_google_gson_Gson$2__read$___twin___(jsonReader);
            }

            @Override // com.google.gson.TypeAdapter
            public void write(JsonWriter jsonWriter, Number number) {
                if (number == null) {
                    jsonWriter.nullValue();
                } else {
                    Gson.checkValidFloatingPoint(number.floatValue());
                    jsonWriter.value(number);
                }
            }
        };
    }

    public static TypeAdapter<Number> longAdapter(LongSerializationPolicy longSerializationPolicy) {
        if (longSerializationPolicy == LongSerializationPolicy.DEFAULT) {
            return TypeAdapters.LONG;
        }
        return new TypeAdapter<Number>() { // from class: com.google.gson.Gson.3
            /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Number, java.lang.Object] */
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read */
            public /* bridge */ /* synthetic */ Number com_google_gson_internal_bind_TimeTypeAdapter__read$___twin___(JsonReader jsonReader) {
                return com_google_gson_Gson$3_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(this, jsonReader);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read, reason: merged with bridge method [inline-methods] */
            public Number com_google_gson_Gson$3__read$___twin___(JsonReader jsonReader) {
                if (jsonReader.peek() == JsonToken.NULL) {
                    jsonReader.nextNull();
                    return null;
                }
                return Long.valueOf(jsonReader.nextLong());
            }

            public static Object com_google_gson_Gson$3_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(AnonymousClass3 anonymousClass3, JsonReader jsonReader) {
                if (anonymousClass3 == TypeAdapters.JSON_ELEMENT) {
                    return JsonElementSortNameTypeAdapter.INSTANCE.com_google_gson_internal_bind_TimeTypeAdapter__read$___twin___(jsonReader);
                }
                return anonymousClass3.com_google_gson_Gson$3__read$___twin___(jsonReader);
            }

            @Override // com.google.gson.TypeAdapter
            public void write(JsonWriter jsonWriter, Number number) {
                if (number == null) {
                    jsonWriter.nullValue();
                } else {
                    jsonWriter.value(number.toString());
                }
            }
        };
    }

    public JsonReader com_google_gson_Gson__newJsonReader$___twin___(Reader reader) {
        JsonReader jsonReader = new JsonReader(reader);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ConfigCenterRepoLancet_setLenient(jsonReader, this.lenient);
        return jsonReader;
    }

    public <T> TypeAdapter<T> getAdapter(Class<T> cls) {
        return getAdapter(TypeToken.get((Class) cls));
    }

    public JsonElement toJsonTree(Object obj) {
        if (obj == null) {
            return JsonNull.INSTANCE;
        }
        return toJsonTree(obj, obj.getClass());
    }

    public String com_google_gson_Gson__toJson$___twin___(JsonElement jsonElement) {
        StringWriter stringWriter = new StringWriter();
        toJson(jsonElement, (Appendable) stringWriter);
        return stringWriter.toString();
    }

    public JsonWriter newJsonWriter(Writer writer) throws IOException {
        if (this.generateNonExecutableJson) {
            writer.write(")]}'\n");
        }
        JsonWriter jsonWriter = new JsonWriter(writer);
        if (this.prettyPrinting) {
            jsonWriter.setIndent("  ");
        }
        jsonWriter.setSerializeNulls(this.serializeNulls);
        return jsonWriter;
    }

    public static void checkValidFloatingPoint(double d) {
        if (!Double.isNaN(d) && !Double.isInfinite(d)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(d);
        sb.append(" is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public String toJson(Object obj) {
        if (obj == null) {
            return toJson((JsonElement) JsonNull.INSTANCE);
        }
        return toJson(obj, obj.getClass());
    }

    public <T> TypeAdapter<T> com_google_gson_Gson__getAdapter$___twin___(TypeToken<T> typeToken) {
        Object obj;
        boolean z;
        Map<TypeToken<?>, TypeAdapter<?>> map = this.typeTokenCache;
        if (typeToken == null) {
            obj = NULL_KEY_SURROGATE;
        } else {
            obj = typeToken;
        }
        TypeAdapter<T> typeAdapter = (TypeAdapter) map.get(obj);
        if (typeAdapter != null) {
            return typeAdapter;
        }
        Map<TypeToken<?>, FutureTypeAdapter<?>> map2 = this.calls.get();
        if (map2 == null) {
            map2 = new HashMap<>();
            this.calls.set(map2);
            z = true;
        } else {
            z = false;
        }
        FutureTypeAdapter<?> futureTypeAdapter = map2.get(typeToken);
        if (futureTypeAdapter != null) {
            return futureTypeAdapter;
        }
        try {
            FutureTypeAdapter<?> futureTypeAdapter2 = new FutureTypeAdapter<>();
            map2.put(typeToken, futureTypeAdapter2);
            Iterator<TypeAdapterFactory> it = this.factories.iterator();
            while (it.hasNext()) {
                TypeAdapter<T> typeAdapterCreate = it.next().create(this, typeToken);
                if (typeAdapterCreate != null) {
                    futureTypeAdapter2.setDelegate(typeAdapterCreate);
                    this.typeTokenCache.put(typeToken, typeAdapterCreate);
                    return typeAdapterCreate;
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("GSON (2.8.5) cannot handle ");
            sb.append(typeToken);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        } finally {
            map2.remove(typeToken);
            if (z) {
                this.calls.remove();
            }
        }
    }

    public <T> T com_google_gson_Gson__fromJson$___twin___(String str, Class<T> cls) {
        return (T) Primitives.wrap(cls).cast(fromJson(str, (Type) cls));
    }

    public String com_google_gson_Gson__toJson$___twin___(Object obj, Type type) {
        StringWriter stringWriter = new StringWriter();
        toJson(obj, type, stringWriter);
        return stringWriter.toString();
    }

    public <T> T fromJson(Reader reader, Type type) {
        JsonReader jsonReaderNewJsonReader = newJsonReader(reader);
        T t2 = (T) fromJson(jsonReaderNewJsonReader, type);
        assertFullConsumption(t2, jsonReaderNewJsonReader);
        return t2;
    }

    public JsonElement toJsonTree(Object obj, Type type) {
        JsonTreeWriter jsonTreeWriter = new JsonTreeWriter();
        toJson(obj, type, jsonTreeWriter);
        return jsonTreeWriter.get();
    }

    public static void assertFullConsumption(Object obj, JsonReader jsonReader) {
        if (obj != null) {
            try {
                if (jsonReader.peek() != JsonToken.END_DOCUMENT) {
                    throw new JsonIOException("JSON document was not fully consumed.");
                }
            } catch (MalformedJsonException e) {
                throw new JsonSyntaxException(e);
            } catch (IOException e2) {
                throw new JsonIOException(e2);
            }
        }
    }

    public static JsonReader com_google_gson_Gson_com_ss_android_ugc_aweme_lancet_GsonOptLancet_newJsonReader(Gson gson, Reader reader) {
        if (C1290710jaE.LIZ && C1290710jaE.LIZIZ.get() > 0 && Boolean.TRUE.equals(C1290710jaE.LIZJ.get())) {
            C1290730jaG c1290730jaG = new C1290730jaG(reader);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ConfigCenterRepoLancet_setLenient(c1290730jaG, GsonUtil.readLenient(gson));
            return c1290730jaG;
        }
        return gson.com_google_gson_Gson__newJsonReader$___twin___(reader);
    }

    public static String com_google_gson_Gson_com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toJson(Gson gson, JsonElement jsonElement) {
        StringBuilder sb;
        if (C1258560ikN.LIZ == 1) {
            if (!ObjMemoryOptAB.LIZ()) {
                sb = C1277250jEW.LIZ();
            } else {
                sb = new StringBuilder(MemoryOptLancet.stringBuilderInitSize);
            }
            C1277240jEV c1277240jEV = new C1277240jEV(sb);
            gson.toJson(jsonElement, (Appendable) c1277240jEV);
            String string = c1277240jEV.toString();
            if (!ObjMemoryOptAB.LIZ()) {
                C1277250jEW.LIZIZ(sb);
            }
            return string;
        }
        return gson.com_google_gson_Gson__toJson$___twin___(jsonElement);
    }

    public <T> T fromJson(String str, Type type) {
        if (str == null) {
            return null;
        }
        return (T) fromJson(new StringReader(str), type);
    }

    public <T> TypeAdapter<T> getDelegateAdapter(TypeAdapterFactory typeAdapterFactory, TypeToken<T> typeToken) {
        if (!this.factories.contains(typeAdapterFactory)) {
            typeAdapterFactory = this.jsonAdapterFactory;
        }
        boolean z = false;
        for (TypeAdapterFactory typeAdapterFactory2 : this.factories) {
            if (!z) {
                if (typeAdapterFactory2 == typeAdapterFactory) {
                    z = true;
                }
            } else {
                TypeAdapter<T> typeAdapterCreate = typeAdapterFactory2.create(this, typeToken);
                if (typeAdapterCreate != null) {
                    return typeAdapterCreate;
                }
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GSON cannot serialize ");
        sb.append(typeToken);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public void toJson(Object obj, Appendable appendable) {
        if (obj != null) {
            toJson(obj, obj.getClass(), appendable);
        } else {
            toJson((JsonElement) JsonNull.INSTANCE, appendable);
        }
    }

    public <T> T com_google_gson_Gson__fromJson$___twin___(JsonReader jsonReader, Type type) {
        boolean zIsLenient = jsonReader.isLenient();
        boolean z = true;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ConfigCenterRepoLancet_setLenient(jsonReader, true);
        try {
            try {
                try {
                    try {
                        jsonReader.peek();
                        z = false;
                        return (T) getAdapter(TypeToken.get(type)).com_google_gson_internal_bind_TimeTypeAdapter__read$___twin___(jsonReader);
                    } catch (AssertionError e) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("AssertionError (GSON 2.8.5): ");
                        sb.append(e.getMessage());
                        throw new AssertionError(StringBuilderCache.release(sb), e);
                    }
                } catch (EOFException e2) {
                    if (z) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ConfigCenterRepoLancet_setLenient(jsonReader, zIsLenient);
                        return null;
                    }
                    throw new JsonSyntaxException(e2);
                }
            } catch (IOException e3) {
                throw new JsonSyntaxException(e3);
            } catch (IllegalStateException e4) {
                throw new JsonSyntaxException(e4);
            }
        } finally {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ConfigCenterRepoLancet_setLenient(jsonReader, zIsLenient);
        }
    }

    public <T> T fromJson(JsonElement jsonElement, Type type) {
        if (jsonElement == null) {
            return null;
        }
        return (T) fromJson(new JsonTreeReader(jsonElement), type);
    }

    public static TypeAdapter com_google_gson_Gson_com_google_gson_GsonPackageLancet_getAdapter(Gson gson, TypeToken typeToken) {
        boolean z;
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return gson.com_google_gson_Gson__getAdapter$___twin___(typeToken);
        }
        if (!GsonPackageLancet.isOpenGsonAdapterOpt) {
            return gson.com_google_gson_Gson__getAdapter$___twin___(typeToken);
        }
        if (typeToken != null) {
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) gson.typeTokenCache;
            TypeAdapter typeAdapter = (TypeAdapter) concurrentHashMap.get(typeToken);
            if (typeAdapter != null) {
                return typeAdapter;
            }
            ThreadLocal<Map<TypeToken<?>, FutureTypeAdapter<?>>> threadLocal = gson.calls;
            Map<TypeToken<?>, FutureTypeAdapter<?>> map = threadLocal.get();
            if (map == null) {
                map = new HashMap<>();
                threadLocal.set(map);
                z = true;
            } else {
                z = false;
            }
            FutureTypeAdapter<?> futureTypeAdapter = map.get(typeToken);
            if (futureTypeAdapter != null) {
                return futureTypeAdapter;
            }
            try {
                FutureTypeAdapter<?> futureTypeAdapter2 = new FutureTypeAdapter<>();
                map.put(typeToken, futureTypeAdapter2);
                Iterator<TypeAdapterFactory> it = gson.factories.iterator();
                while (it.hasNext()) {
                    TypeAdapter<?> typeAdapterCreate = it.next().create(gson, typeToken);
                    if (typeAdapterCreate != null) {
                        TypeAdapter<?> typeAdapter2 = (TypeAdapter) concurrentHashMap.putIfAbsent(typeToken, typeAdapterCreate);
                        if (typeAdapter2 != null) {
                            typeAdapterCreate = typeAdapter2;
                        }
                        futureTypeAdapter2.setDelegate(typeAdapterCreate);
                        return typeAdapterCreate;
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("GSON (2.8.5) cannot handle ");
                sb.append(typeToken);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            } finally {
                map.remove(typeToken);
                if (z) {
                    threadLocal.remove();
                }
            }
        }
        throw new NullPointerException("type must not be null");
    }

    public static TypeAdapter com_google_gson_Gson_com_ss_android_ugc_aweme_lancet_GsonOptLancet_getAdapter(Gson gson, TypeToken typeToken) {
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return com_google_gson_Gson_com_google_gson_GsonPackageLancet_getAdapter(gson, typeToken);
        }
        if (GsonReflectExperiment.INSTANCE.isEnable(1)) {
            Gson gson2 = (Gson) gson.invokeProxy;
            if (gson2 == null) {
                if (GsonOptLancet.isDefaultConfig(gson.excluder, gson.fieldNamingStrategy, gson.instanceCreators, Boolean.valueOf(gson.serializeNulls).booleanValue(), Boolean.valueOf(gson.complexMapKeySerialization).booleanValue(), Boolean.valueOf(gson.generateNonExecutableJson).booleanValue(), Boolean.valueOf(gson.htmlSafe).booleanValue(), Boolean.valueOf(gson.prettyPrinting).booleanValue(), Boolean.valueOf(gson.lenient).booleanValue(), Boolean.valueOf(gson.serializeSpecialFloatingPointValues).booleanValue(), gson.longSerializationPolicy, gson.datePattern, Integer.valueOf(gson.dateStyle).intValue(), Integer.valueOf(gson.timeStyle).intValue(), gson.builderFactories, gson.builderHierarchyFactories)) {
                    if (GsonOptLancet.sGlobalGson == null) {
                        GsonOptLancet.sGlobalGson = gson;
                    }
                    gson2 = GsonOptLancet.sGlobalGson;
                } else {
                    gson2 = gson;
                }
                gson.invokeProxy = gson2;
            }
            if (gson2 != gson) {
                return gson2.getAdapter(typeToken);
            }
        }
        int i = C1277060jED.LIZ;
        if (i > 0) {
            LruCache lruCache = (LruCache) gson.typeAdapterLruCache;
            if (lruCache == null) {
                synchronized (gson) {
                    lruCache = (LruCache) gson.typeAdapterLruCache;
                    if (lruCache == null) {
                        lruCache = new LruCache(i);
                        gson.typeAdapterLruCache = lruCache;
                    }
                }
            }
            return GsonCacheHelper.getAdapter(typeToken, gson, gson.calls, gson.factories, lruCache);
        }
        return com_google_gson_Gson_com_google_gson_GsonPackageLancet_getAdapter(gson, typeToken);
    }

    public void com_google_gson_Gson__toJson$___twin___(JsonElement jsonElement, JsonWriter jsonWriter) {
        boolean zIsLenient = jsonWriter.isLenient();
        jsonWriter.setLenient(true);
        boolean zIsHtmlSafe = jsonWriter.isHtmlSafe();
        jsonWriter.setHtmlSafe(this.htmlSafe);
        boolean serializeNulls = jsonWriter.getSerializeNulls();
        jsonWriter.setSerializeNulls(this.serializeNulls);
        try {
            try {
                try {
                    Streams.write(jsonElement, jsonWriter);
                } catch (IOException e) {
                    throw new JsonIOException(e);
                }
            } catch (AssertionError e2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("AssertionError (GSON 2.8.5): ");
                sb.append(e2.getMessage());
                throw new AssertionError(StringBuilderCache.release(sb), e2);
            }
        } finally {
            jsonWriter.setLenient(zIsLenient);
            jsonWriter.setHtmlSafe(zIsHtmlSafe);
            jsonWriter.setSerializeNulls(serializeNulls);
        }
    }

    public <T> T fromJson(JsonElement jsonElement, Class<T> cls) {
        return (T) Primitives.wrap(cls).cast(fromJson(jsonElement, (Type) cls));
    }

    public void toJson(JsonElement jsonElement, Appendable appendable) {
        try {
            toJson(jsonElement, newJsonWriter(Streams.writerForAppendable(appendable)));
        } catch (IOException e) {
            throw new JsonIOException(e);
        }
    }

    public <T> T fromJson(Reader reader, Class<T> cls) {
        JsonReader jsonReaderNewJsonReader = newJsonReader(reader);
        Object objFromJson = fromJson(jsonReaderNewJsonReader, cls);
        assertFullConsumption(objFromJson, jsonReaderNewJsonReader);
        return (T) Primitives.wrap(cls).cast(objFromJson);
    }

    public static Object com_google_gson_Gson_com_ss_android_ugc_aweme_lancet_GsonOptLancet_fromJson(Gson gson, JsonReader jsonReader, Type type) {
        long jCurrentTimeMillis;
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return gson.com_google_gson_Gson__fromJson$___twin___(jsonReader, type);
        }
        if (GsonOptLancet.isOpenMonitor) {
            jCurrentTimeMillis = System.currentTimeMillis();
        } else {
            jCurrentTimeMillis = 0;
        }
        try {
            GsonReflectExperiment gsonReflectExperiment = GsonReflectExperiment.INSTANCE;
            gsonReflectExperiment.openDemandTypeAdapter();
            Object objCom_google_gson_Gson__fromJson$___twin___ = gson.com_google_gson_Gson__fromJson$___twin___(jsonReader, type);
            if (GsonOptLancet.isOpenMonitor) {
                GsonMonitorHelper.reportCostIfNeeded(type, jCurrentTimeMillis, "main_gson_from_json");
            }
            gsonReflectExperiment.closeDemandTypeAdapter();
            return objCom_google_gson_Gson__fromJson$___twin___;
        } catch (Throwable th) {
            GsonReflectExperiment.INSTANCE.closeDemandTypeAdapter();
            throw th;
        }
    }

    public static void com_google_gson_Gson_com_ss_android_ugc_aweme_lancet_GsonOptLancet_toJson(Gson gson, JsonElement jsonElement, JsonWriter jsonWriter) {
        long jCurrentTimeMillis;
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            gson.com_google_gson_Gson__toJson$___twin___(jsonElement, jsonWriter);
            return;
        }
        if (GsonOptLancet.isOpenMonitor) {
            jCurrentTimeMillis = System.currentTimeMillis();
        } else {
            jCurrentTimeMillis = 0;
        }
        gson.com_google_gson_Gson__toJson$___twin___(jsonElement, jsonWriter);
        if (GsonOptLancet.isOpenMonitor) {
            GsonMonitorHelper.reportCostIfNeeded(jsonElement, jCurrentTimeMillis, "main_gson_to_json");
        }
    }

    public static Object com_google_gson_Gson_com_ss_android_ugc_aweme_lancet_GsonOptLancet_fromJson(Gson gson, String str, Class cls) {
        Object json;
        if (SonicGsonOpt.Companion.getSonicEnable() && str != null && str.length() > ((Number) SonicGsonLenOpt.LIZ.getValue()).intValue() && ((str.startsWith("{") && str.endsWith("}")) || (str.startsWith("[") && str.endsWith("]")))) {
            try {
                json = SonicJsonParser.parseJson(gson, str, cls);
            } catch (Throwable unused) {
                json = null;
            }
            if (json != null) {
                return json;
            }
        }
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return gson.com_google_gson_Gson__fromJson$___twin___(str, cls);
        }
        return gson.com_google_gson_Gson__fromJson$___twin___(str, cls);
    }

    public static String com_google_gson_Gson_com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toJson(Gson gson, Object obj, Type type) {
        StringBuilder sb;
        if (C1258560ikN.LIZ == 1) {
            if (!ObjMemoryOptAB.LIZ()) {
                sb = C1277250jEW.LIZ();
            } else {
                sb = new StringBuilder(MemoryOptLancet.stringBuilderInitSize);
            }
            C1277240jEV c1277240jEV = new C1277240jEV(sb);
            gson.toJson(obj, type, c1277240jEV);
            String string = c1277240jEV.toString();
            if (!ObjMemoryOptAB.LIZ()) {
                C1277250jEW.LIZIZ(sb);
            }
            return string;
        }
        return gson.com_google_gson_Gson__toJson$___twin___(obj, type);
    }

    public void com_google_gson_Gson__toJson$___twin___(Object obj, Type type, JsonWriter jsonWriter) {
        TypeAdapter adapter = getAdapter(TypeToken.get(type));
        boolean zIsLenient = jsonWriter.isLenient();
        jsonWriter.setLenient(true);
        boolean zIsHtmlSafe = jsonWriter.isHtmlSafe();
        jsonWriter.setHtmlSafe(this.htmlSafe);
        boolean serializeNulls = jsonWriter.getSerializeNulls();
        jsonWriter.setSerializeNulls(this.serializeNulls);
        try {
            try {
                try {
                    adapter.write(jsonWriter, obj);
                } catch (IOException e) {
                    throw new JsonIOException(e);
                }
            } catch (AssertionError e2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("AssertionError (GSON 2.8.5): ");
                sb.append(e2.getMessage());
                throw new AssertionError(StringBuilderCache.release(sb), e2);
            }
        } finally {
            jsonWriter.setLenient(zIsLenient);
            jsonWriter.setHtmlSafe(zIsHtmlSafe);
            jsonWriter.setSerializeNulls(serializeNulls);
        }
    }

    public void toJson(Object obj, Type type, Appendable appendable) {
        try {
            toJson(obj, type, newJsonWriter(Streams.writerForAppendable(appendable)));
        } catch (IOException e) {
            throw new JsonIOException(e);
        }
    }

    public static void com_google_gson_Gson_com_ss_android_ugc_aweme_lancet_GsonOptLancet_toJson(Gson gson, Object obj, Type type, JsonWriter jsonWriter) {
        long jCurrentTimeMillis;
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            gson.com_google_gson_Gson__toJson$___twin___(obj, type, jsonWriter);
            return;
        }
        if (GsonOptLancet.isOpenMonitor) {
            jCurrentTimeMillis = System.currentTimeMillis();
        } else {
            jCurrentTimeMillis = 0;
        }
        try {
            GsonReflectExperiment gsonReflectExperiment = GsonReflectExperiment.INSTANCE;
            gsonReflectExperiment.openDemandTypeAdapter();
            gson.com_google_gson_Gson__toJson$___twin___(obj, type, jsonWriter);
            if (GsonOptLancet.isOpenMonitor) {
                GsonMonitorHelper.reportCostIfNeeded(obj, jCurrentTimeMillis, "main_gson_to_json");
            }
            gsonReflectExperiment.closeDemandTypeAdapter();
        } catch (Throwable th) {
            GsonReflectExperiment.INSTANCE.closeDemandTypeAdapter();
            throw th;
        }
    }

    public Gson(Excluder excluder, FieldNamingStrategy fieldNamingStrategy, Map<Type, InstanceCreator<?>> map, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, LongSerializationPolicy longSerializationPolicy, String str, int i, int i2, List<TypeAdapterFactory> list, List<TypeAdapterFactory> list2, List<TypeAdapterFactory> list3) {
        this.calls = new ThreadLocal<>();
        this.typeTokenCache = new ConcurrentHashMap();
        this.excluder = excluder;
        this.fieldNamingStrategy = fieldNamingStrategy;
        this.instanceCreators = map;
        ConstructorConstructor constructorConstructor = new ConstructorConstructor(map);
        this.constructorConstructor = constructorConstructor;
        this.serializeNulls = z;
        this.complexMapKeySerialization = z2;
        this.generateNonExecutableJson = z3;
        this.htmlSafe = z4;
        this.prettyPrinting = z5;
        this.lenient = z6;
        this.serializeSpecialFloatingPointValues = z7;
        this.longSerializationPolicy = longSerializationPolicy;
        this.datePattern = str;
        this.dateStyle = i;
        this.timeStyle = i2;
        this.builderFactories = list;
        this.builderHierarchyFactories = list2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(TypeAdapters.JSON_ELEMENT_FACTORY);
        arrayList.add(ObjectTypeAdapter.FACTORY);
        arrayList.add(excluder);
        arrayList.addAll(list3);
        arrayList.add(TypeAdapters.STRING_FACTORY);
        arrayList.add(TypeAdapters.INTEGER_FACTORY);
        arrayList.add(TypeAdapters.BOOLEAN_FACTORY);
        arrayList.add(TypeAdapters.BYTE_FACTORY);
        arrayList.add(TypeAdapters.SHORT_FACTORY);
        TypeAdapter<Number> typeAdapterLongAdapter = longAdapter(longSerializationPolicy);
        arrayList.add(TypeAdapters.newFactory(Long.TYPE, Long.class, typeAdapterLongAdapter));
        arrayList.add(TypeAdapters.newFactory(Double.TYPE, Double.class, doubleAdapter(z7)));
        arrayList.add(TypeAdapters.newFactory(Float.TYPE, Float.class, floatAdapter(z7)));
        arrayList.add(TypeAdapters.NUMBER_FACTORY);
        arrayList.add(TypeAdapters.ATOMIC_INTEGER_FACTORY);
        arrayList.add(TypeAdapters.ATOMIC_BOOLEAN_FACTORY);
        arrayList.add(TypeAdapters.newFactory(AtomicLong.class, atomicLongAdapter(typeAdapterLongAdapter)));
        arrayList.add(TypeAdapters.newFactory(AtomicLongArray.class, atomicLongArrayAdapter(typeAdapterLongAdapter)));
        arrayList.add(TypeAdapters.ATOMIC_INTEGER_ARRAY_FACTORY);
        arrayList.add(TypeAdapters.CHARACTER_FACTORY);
        arrayList.add(TypeAdapters.STRING_BUILDER_FACTORY);
        arrayList.add(TypeAdapters.STRING_BUFFER_FACTORY);
        arrayList.add(TypeAdapters.newFactory(BigDecimal.class, TypeAdapters.BIG_DECIMAL));
        arrayList.add(TypeAdapters.newFactory(BigInteger.class, TypeAdapters.BIG_INTEGER));
        arrayList.add(TypeAdapters.URL_FACTORY);
        arrayList.add(TypeAdapters.URI_FACTORY);
        arrayList.add(TypeAdapters.UUID_FACTORY);
        arrayList.add(TypeAdapters.CURRENCY_FACTORY);
        arrayList.add(TypeAdapters.LOCALE_FACTORY);
        arrayList.add(TypeAdapters.INET_ADDRESS_FACTORY);
        arrayList.add(TypeAdapters.BIT_SET_FACTORY);
        arrayList.add(DateTypeAdapter.FACTORY);
        arrayList.add(TypeAdapters.CALENDAR_FACTORY);
        arrayList.add(TimeTypeAdapter.FACTORY);
        arrayList.add(SqlDateTypeAdapter.FACTORY);
        arrayList.add(TypeAdapters.TIMESTAMP_FACTORY);
        arrayList.add(ArrayTypeAdapter.FACTORY);
        arrayList.add(TypeAdapters.CLASS_FACTORY);
        arrayList.add(new CollectionTypeAdapterFactory(constructorConstructor));
        arrayList.add(new MapTypeAdapterFactory(constructorConstructor, z2));
        JsonAdapterAnnotationTypeAdapterFactory jsonAdapterAnnotationTypeAdapterFactory = new JsonAdapterAnnotationTypeAdapterFactory(constructorConstructor);
        this.jsonAdapterFactory = jsonAdapterAnnotationTypeAdapterFactory;
        arrayList.add(jsonAdapterAnnotationTypeAdapterFactory);
        arrayList.add(TypeAdapters.ENUM_FACTORY);
        arrayList.add(new ReflectiveTypeAdapterFactory(constructorConstructor, fieldNamingStrategy, excluder, jsonAdapterAnnotationTypeAdapterFactory));
        this.factories = Collections.unmodifiableList(arrayList);
    }
}
