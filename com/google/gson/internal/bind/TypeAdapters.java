package com.google.gson.internal.bind;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonIOException;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.annotations.SerializedName;
import com.google.gson.internal.LazilyParsedNumber;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.ss.android.ugc.aweme.json.JsonElementSortNameTypeAdapter;
import com.ss.android.ugc.aweme.lancet.GsonOptLancet;
import com.ss.android.ugc.aweme.lancet.miuiwidget.MiuiOptLancet;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.sql.Timestamp;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Currency;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;

/* loaded from: classes21.dex */
public final class TypeAdapters {
    public static final TypeAdapter<AtomicBoolean> ATOMIC_BOOLEAN;
    public static final TypeAdapterFactory ATOMIC_BOOLEAN_FACTORY;
    public static final TypeAdapter<AtomicInteger> ATOMIC_INTEGER;
    public static final TypeAdapter<AtomicIntegerArray> ATOMIC_INTEGER_ARRAY;
    public static final TypeAdapterFactory ATOMIC_INTEGER_ARRAY_FACTORY;
    public static final TypeAdapterFactory ATOMIC_INTEGER_FACTORY;
    public static final TypeAdapter<BigDecimal> BIG_DECIMAL;
    public static final TypeAdapter<BigInteger> BIG_INTEGER;
    public static final TypeAdapter<BitSet> BIT_SET;
    public static final TypeAdapterFactory BIT_SET_FACTORY;
    public static final TypeAdapter<Boolean> BOOLEAN;
    public static final TypeAdapter<Boolean> BOOLEAN_AS_STRING;
    public static final TypeAdapterFactory BOOLEAN_FACTORY;
    public static final TypeAdapter<Number> BYTE;
    public static final TypeAdapterFactory BYTE_FACTORY;
    public static final TypeAdapter<Calendar> CALENDAR;
    public static final TypeAdapterFactory CALENDAR_FACTORY;
    public static final TypeAdapter<Character> CHARACTER;
    public static final TypeAdapterFactory CHARACTER_FACTORY;
    public static final TypeAdapter<Class> CLASS;
    public static final TypeAdapterFactory CLASS_FACTORY;
    public static final TypeAdapter<Currency> CURRENCY;
    public static final TypeAdapterFactory CURRENCY_FACTORY;
    public static final TypeAdapter<Number> DOUBLE;
    public static final TypeAdapterFactory ENUM_FACTORY;
    public static final TypeAdapter<Number> FLOAT;
    public static final TypeAdapter<InetAddress> INET_ADDRESS;
    public static final TypeAdapterFactory INET_ADDRESS_FACTORY;
    public static final TypeAdapter<Number> INTEGER;
    public static final TypeAdapterFactory INTEGER_FACTORY;
    public static final TypeAdapter<JsonElement> JSON_ELEMENT;
    public static final TypeAdapterFactory JSON_ELEMENT_FACTORY;
    public static final TypeAdapter<Locale> LOCALE;
    public static final TypeAdapterFactory LOCALE_FACTORY;
    public static final TypeAdapter<Number> LONG;
    public static final TypeAdapter<Number> NUMBER;
    public static final TypeAdapterFactory NUMBER_FACTORY;
    public static final TypeAdapter<Number> SHORT;
    public static final TypeAdapterFactory SHORT_FACTORY;
    public static final TypeAdapter<String> STRING;
    public static final TypeAdapter<StringBuffer> STRING_BUFFER;
    public static final TypeAdapterFactory STRING_BUFFER_FACTORY;
    public static final TypeAdapter<StringBuilder> STRING_BUILDER;
    public static final TypeAdapterFactory STRING_BUILDER_FACTORY;
    public static final TypeAdapterFactory STRING_FACTORY;
    public static final TypeAdapterFactory TIMESTAMP_FACTORY;
    public static final TypeAdapter<URI> URI;
    public static final TypeAdapterFactory URI_FACTORY;
    public static final TypeAdapter<URL> URL;
    public static final TypeAdapterFactory URL_FACTORY;
    public static final TypeAdapter<UUID> UUID;
    public static final TypeAdapterFactory UUID_FACTORY;

    public TypeAdapters() {
        throw new UnsupportedOperationException();
    }

    /* renamed from: com.google.gson.internal.bind.TypeAdapters$36, reason: invalid class name */
    /* loaded from: classes53.dex */
    public static /* synthetic */ class AnonymousClass36 {
        public static final /* synthetic */ int[] $SwitchMap$com$google$gson$stream$JsonToken;

        static {
            int[] iArr = new int[JsonToken.values().length];
            $SwitchMap$com$google$gson$stream$JsonToken = iArr;
            try {
                iArr[JsonToken.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$gson$stream$JsonToken[JsonToken.BOOLEAN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$google$gson$stream$JsonToken[JsonToken.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$google$gson$stream$JsonToken[JsonToken.NULL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$google$gson$stream$JsonToken[JsonToken.BEGIN_ARRAY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$google$gson$stream$JsonToken[JsonToken.BEGIN_OBJECT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$google$gson$stream$JsonToken[JsonToken.END_DOCUMENT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$google$gson$stream$JsonToken[JsonToken.NAME.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$google$gson$stream$JsonToken[JsonToken.END_OBJECT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$google$gson$stream$JsonToken[JsonToken.END_ARRAY.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    static {
        TypeAdapter<Class> typeAdapterNullSafe = new TypeAdapter<Class>() { // from class: com.google.gson.internal.bind.TypeAdapters.1
            /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Class, java.lang.Object] */
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read */
            public /* bridge */ /* synthetic */ Class com_google_gson_Gson$5__read$___twin___(JsonReader jsonReader) {
                return com_google_gson_internal_bind_TypeAdapters$1_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(this, jsonReader);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read, reason: merged with bridge method [inline-methods] */
            public Class com_google_gson_internal_bind_TypeAdapters$1__read$___twin___(JsonReader jsonReader) {
                throw new UnsupportedOperationException("Attempted to deserialize a java.lang.Class. Forgot to register a type adapter?");
            }

            public static Object com_google_gson_internal_bind_TypeAdapters$1_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(AnonymousClass1 anonymousClass1, JsonReader jsonReader) {
                if (anonymousClass1 == TypeAdapters.JSON_ELEMENT) {
                    return JsonElementSortNameTypeAdapter.INSTANCE.com_google_gson_Gson$5__read$___twin___(jsonReader);
                }
                return anonymousClass1.com_google_gson_internal_bind_TypeAdapters$1__read$___twin___(jsonReader);
            }

            @Override // com.google.gson.TypeAdapter
            public void write(JsonWriter jsonWriter, Class cls) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Attempted to serialize java.lang.Class: ");
                sb.append(cls.getName());
                sb.append(". Forgot to register a type adapter?");
                throw new UnsupportedOperationException(StringBuilderCache.release(sb));
            }
        }.nullSafe();
        CLASS = typeAdapterNullSafe;
        CLASS_FACTORY = newFactory(Class.class, typeAdapterNullSafe);
        TypeAdapter<BitSet> typeAdapterNullSafe2 = new TypeAdapter<BitSet>() { // from class: com.google.gson.internal.bind.TypeAdapters.2
            /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.BitSet] */
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read */
            public /* bridge */ /* synthetic */ BitSet com_google_gson_Gson$5__read$___twin___(JsonReader jsonReader) {
                return com_google_gson_internal_bind_TypeAdapters$2_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(this, jsonReader);
            }

            /* JADX WARN: Removed duplicated region for block: B:18:0x0034  */
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public java.util.BitSet com_google_gson_internal_bind_TypeAdapters$2__read$___twin___(com.google.gson.stream.JsonReader r7) throws java.io.IOException {
                /*
                    r6 = this;
                    java.util.BitSet r5 = new java.util.BitSet
                    r5.<init>()
                    r7.beginArray()
                    com.google.gson.stream.JsonToken r3 = r7.peek()
                    r4 = 0
                Ld:
                    com.google.gson.stream.JsonToken r0 = com.google.gson.stream.JsonToken.END_ARRAY
                    if (r3 == r0) goto L72
                    int[] r1 = com.google.gson.internal.bind.TypeAdapters.AnonymousClass36.$SwitchMap$com$google$gson$stream$JsonToken
                    int r0 = r3.ordinal()
                    r2 = r1[r0]
                    r1 = 1
                    if (r2 == r1) goto L2d
                    r0 = 2
                    if (r2 == r0) goto L36
                    r0 = 3
                    if (r2 != r0) goto L5c
                    java.lang.String r3 = r7.nextString()
                    int r0 = java.lang.Integer.parseInt(r3)     // Catch: java.lang.NumberFormatException -> L46
                    if (r0 == 0) goto L34
                    goto L3a
                L2d:
                    int r0 = r7.nextInt()
                    if (r0 == 0) goto L34
                    goto L3a
                L34:
                    r1 = 0
                    goto L3a
                L36:
                    boolean r1 = r7.nextBoolean()
                L3a:
                    if (r1 == 0) goto L3f
                    r5.set(r4)
                L3f:
                    int r4 = r4 + 1
                    com.google.gson.stream.JsonToken r3 = r7.peek()
                    goto Ld
                L46:
                    com.google.gson.JsonSyntaxException r2 = new com.google.gson.JsonSyntaxException
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "Error: Expecting: bitset number value (1, 0), Found: "
                    r1.append(r0)
                    r1.append(r3)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    r2.<init>(r0)
                    throw r2
                L5c:
                    com.google.gson.JsonSyntaxException r2 = new com.google.gson.JsonSyntaxException
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "Invalid bitset value type: "
                    r1.append(r0)
                    r1.append(r3)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    r2.<init>(r0)
                    throw r2
                L72:
                    r7.endArray()
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: com.google.gson.internal.bind.TypeAdapters.AnonymousClass2.com_google_gson_Gson$5__read$___twin___(com.google.gson.stream.JsonReader):java.util.BitSet");
            }

            public static Object com_google_gson_internal_bind_TypeAdapters$2_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(AnonymousClass2 anonymousClass2, JsonReader jsonReader) {
                if (anonymousClass2 == TypeAdapters.JSON_ELEMENT) {
                    return JsonElementSortNameTypeAdapter.INSTANCE.com_google_gson_Gson$5__read$___twin___(jsonReader);
                }
                return anonymousClass2.com_google_gson_internal_bind_TypeAdapters$2__read$___twin___(jsonReader);
            }

            @Override // com.google.gson.TypeAdapter
            public void write(JsonWriter jsonWriter, BitSet bitSet) throws IOException {
                jsonWriter.beginArray();
                int length = bitSet.length();
                for (int i = 0; i < length; i++) {
                    jsonWriter.value(bitSet.get(i) ? 1L : 0L);
                }
                jsonWriter.endArray();
            }
        }.nullSafe();
        BIT_SET = typeAdapterNullSafe2;
        BIT_SET_FACTORY = newFactory(BitSet.class, typeAdapterNullSafe2);
        TypeAdapter<Boolean> typeAdapter = new TypeAdapter<Boolean>() { // from class: com.google.gson.internal.bind.TypeAdapters.3
            /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Boolean, java.lang.Object] */
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read */
            public /* bridge */ /* synthetic */ Boolean com_google_gson_Gson$5__read$___twin___(JsonReader jsonReader) {
                return com_google_gson_internal_bind_TypeAdapters$3_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(this, jsonReader);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read, reason: merged with bridge method [inline-methods] */
            public Boolean com_google_gson_internal_bind_TypeAdapters$3__read$___twin___(JsonReader jsonReader) {
                JsonToken jsonTokenPeek = jsonReader.peek();
                if (jsonTokenPeek == JsonToken.NULL) {
                    jsonReader.nextNull();
                    return null;
                }
                if (jsonTokenPeek == JsonToken.STRING) {
                    return Boolean.valueOf(Boolean.parseBoolean(jsonReader.nextString()));
                }
                return Boolean.valueOf(jsonReader.nextBoolean());
            }

            @Override // com.google.gson.TypeAdapter
            public void write(JsonWriter jsonWriter, Boolean bool) {
                jsonWriter.value(bool);
            }

            public static Object com_google_gson_internal_bind_TypeAdapters$3_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(AnonymousClass3 anonymousClass3, JsonReader jsonReader) {
                if (anonymousClass3 == TypeAdapters.JSON_ELEMENT) {
                    return JsonElementSortNameTypeAdapter.INSTANCE.com_google_gson_Gson$5__read$___twin___(jsonReader);
                }
                return anonymousClass3.com_google_gson_internal_bind_TypeAdapters$3__read$___twin___(jsonReader);
            }
        };
        BOOLEAN = typeAdapter;
        BOOLEAN_AS_STRING = new TypeAdapter<Boolean>() { // from class: com.google.gson.internal.bind.TypeAdapters.4
            /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Boolean, java.lang.Object] */
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read */
            public /* bridge */ /* synthetic */ Boolean com_google_gson_Gson$5__read$___twin___(JsonReader jsonReader) {
                return com_google_gson_internal_bind_TypeAdapters$4_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(this, jsonReader);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read, reason: merged with bridge method [inline-methods] */
            public Boolean com_google_gson_internal_bind_TypeAdapters$4__read$___twin___(JsonReader jsonReader) {
                if (jsonReader.peek() == JsonToken.NULL) {
                    jsonReader.nextNull();
                    return null;
                }
                return Boolean.valueOf(jsonReader.nextString());
            }

            public static Object com_google_gson_internal_bind_TypeAdapters$4_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(AnonymousClass4 anonymousClass4, JsonReader jsonReader) {
                if (anonymousClass4 == TypeAdapters.JSON_ELEMENT) {
                    return JsonElementSortNameTypeAdapter.INSTANCE.com_google_gson_Gson$5__read$___twin___(jsonReader);
                }
                return anonymousClass4.com_google_gson_internal_bind_TypeAdapters$4__read$___twin___(jsonReader);
            }

            @Override // com.google.gson.TypeAdapter
            public void write(JsonWriter jsonWriter, Boolean bool) {
                String string;
                if (bool == null) {
                    string = "null";
                } else {
                    string = bool.toString();
                }
                jsonWriter.value(string);
            }
        };
        BOOLEAN_FACTORY = newFactory(Boolean.TYPE, Boolean.class, typeAdapter);
        TypeAdapter<Number> typeAdapter2 = new TypeAdapter<Number>() { // from class: com.google.gson.internal.bind.TypeAdapters.5
            /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Number, java.lang.Object] */
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read */
            public /* bridge */ /* synthetic */ Number com_google_gson_Gson$5__read$___twin___(JsonReader jsonReader) {
                return com_google_gson_internal_bind_TypeAdapters$5_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(this, jsonReader);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read, reason: merged with bridge method [inline-methods] */
            public Number com_google_gson_internal_bind_TypeAdapters$5__read$___twin___(JsonReader jsonReader) {
                if (jsonReader.peek() == JsonToken.NULL) {
                    jsonReader.nextNull();
                    return null;
                }
                try {
                    return Byte.valueOf((byte) jsonReader.nextInt());
                } catch (NumberFormatException e) {
                    throw new JsonSyntaxException(e);
                }
            }

            @Override // com.google.gson.TypeAdapter
            public void write(JsonWriter jsonWriter, Number number) {
                jsonWriter.value(number);
            }

            public static Object com_google_gson_internal_bind_TypeAdapters$5_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(AnonymousClass5 anonymousClass5, JsonReader jsonReader) {
                if (anonymousClass5 == TypeAdapters.JSON_ELEMENT) {
                    return JsonElementSortNameTypeAdapter.INSTANCE.com_google_gson_Gson$5__read$___twin___(jsonReader);
                }
                return anonymousClass5.com_google_gson_internal_bind_TypeAdapters$5__read$___twin___(jsonReader);
            }
        };
        BYTE = typeAdapter2;
        BYTE_FACTORY = newFactory(Byte.TYPE, Byte.class, typeAdapter2);
        TypeAdapter<Number> typeAdapter3 = new TypeAdapter<Number>() { // from class: com.google.gson.internal.bind.TypeAdapters.6
            /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Number, java.lang.Object] */
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read */
            public /* bridge */ /* synthetic */ Number com_google_gson_Gson$5__read$___twin___(JsonReader jsonReader) {
                return com_google_gson_internal_bind_TypeAdapters$6_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(this, jsonReader);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read, reason: merged with bridge method [inline-methods] */
            public Number com_google_gson_internal_bind_TypeAdapters$6__read$___twin___(JsonReader jsonReader) {
                if (jsonReader.peek() == JsonToken.NULL) {
                    jsonReader.nextNull();
                    return null;
                }
                try {
                    return Short.valueOf((short) jsonReader.nextInt());
                } catch (NumberFormatException e) {
                    throw new JsonSyntaxException(e);
                }
            }

            @Override // com.google.gson.TypeAdapter
            public void write(JsonWriter jsonWriter, Number number) {
                jsonWriter.value(number);
            }

            public static Object com_google_gson_internal_bind_TypeAdapters$6_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(AnonymousClass6 anonymousClass6, JsonReader jsonReader) {
                if (anonymousClass6 == TypeAdapters.JSON_ELEMENT) {
                    return JsonElementSortNameTypeAdapter.INSTANCE.com_google_gson_Gson$5__read$___twin___(jsonReader);
                }
                return anonymousClass6.com_google_gson_internal_bind_TypeAdapters$6__read$___twin___(jsonReader);
            }
        };
        SHORT = typeAdapter3;
        SHORT_FACTORY = newFactory(Short.TYPE, Short.class, typeAdapter3);
        TypeAdapter<Number> typeAdapter4 = new TypeAdapter<Number>() { // from class: com.google.gson.internal.bind.TypeAdapters.7
            /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Number, java.lang.Object] */
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read */
            public /* bridge */ /* synthetic */ Number com_google_gson_Gson$5__read$___twin___(JsonReader jsonReader) {
                return com_google_gson_internal_bind_TypeAdapters$7_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(this, jsonReader);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read, reason: merged with bridge method [inline-methods] */
            public Number com_google_gson_internal_bind_TypeAdapters$7__read$___twin___(JsonReader jsonReader) {
                if (jsonReader.peek() == JsonToken.NULL) {
                    jsonReader.nextNull();
                    return null;
                }
                try {
                    return Integer.valueOf(jsonReader.nextInt());
                } catch (NumberFormatException e) {
                    throw new JsonSyntaxException(e);
                }
            }

            @Override // com.google.gson.TypeAdapter
            public void write(JsonWriter jsonWriter, Number number) {
                jsonWriter.value(number);
            }

            public static Object com_google_gson_internal_bind_TypeAdapters$7_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(AnonymousClass7 anonymousClass7, JsonReader jsonReader) {
                if (anonymousClass7 == TypeAdapters.JSON_ELEMENT) {
                    return JsonElementSortNameTypeAdapter.INSTANCE.com_google_gson_Gson$5__read$___twin___(jsonReader);
                }
                return anonymousClass7.com_google_gson_internal_bind_TypeAdapters$7__read$___twin___(jsonReader);
            }
        };
        INTEGER = typeAdapter4;
        INTEGER_FACTORY = newFactory(Integer.TYPE, Integer.class, typeAdapter4);
        TypeAdapter<AtomicInteger> typeAdapterNullSafe3 = new TypeAdapter<AtomicInteger>() { // from class: com.google.gson.internal.bind.TypeAdapters.8
            /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.concurrent.atomic.AtomicInteger] */
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read */
            public /* bridge */ /* synthetic */ AtomicInteger com_google_gson_Gson$5__read$___twin___(JsonReader jsonReader) {
                return com_google_gson_internal_bind_TypeAdapters$8_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(this, jsonReader);
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: read, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public AtomicInteger com_google_gson_internal_bind_TypeAdapters$8__read$___twin___(JsonReader jsonReader) {
                try {
                    return new AtomicInteger(jsonReader.nextInt());
                } catch (NumberFormatException e) {
                    throw new JsonSyntaxException(e);
                }
            }

            public static Object com_google_gson_internal_bind_TypeAdapters$8_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(AnonymousClass8 anonymousClass8, JsonReader jsonReader) {
                if (anonymousClass8 == TypeAdapters.JSON_ELEMENT) {
                    return JsonElementSortNameTypeAdapter.INSTANCE.com_google_gson_Gson$5__read$___twin___(jsonReader);
                }
                return anonymousClass8.com_google_gson_internal_bind_TypeAdapters$8__read$___twin___(jsonReader);
            }

            @Override // com.google.gson.TypeAdapter
            public void write(JsonWriter jsonWriter, AtomicInteger atomicInteger) throws IOException {
                jsonWriter.value(atomicInteger.get());
            }
        }.nullSafe();
        ATOMIC_INTEGER = typeAdapterNullSafe3;
        ATOMIC_INTEGER_FACTORY = newFactory(AtomicInteger.class, typeAdapterNullSafe3);
        TypeAdapter<AtomicBoolean> typeAdapterNullSafe4 = new TypeAdapter<AtomicBoolean>() { // from class: com.google.gson.internal.bind.TypeAdapters.9
            /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.concurrent.atomic.AtomicBoolean] */
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read */
            public /* bridge */ /* synthetic */ AtomicBoolean com_google_gson_Gson$5__read$___twin___(JsonReader jsonReader) {
                return com_google_gson_internal_bind_TypeAdapters$9_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(this, jsonReader);
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: read, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public AtomicBoolean com_google_gson_internal_bind_TypeAdapters$9__read$___twin___(JsonReader jsonReader) {
                return new AtomicBoolean(jsonReader.nextBoolean());
            }

            public static Object com_google_gson_internal_bind_TypeAdapters$9_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(AnonymousClass9 anonymousClass9, JsonReader jsonReader) {
                if (anonymousClass9 == TypeAdapters.JSON_ELEMENT) {
                    return JsonElementSortNameTypeAdapter.INSTANCE.com_google_gson_Gson$5__read$___twin___(jsonReader);
                }
                return anonymousClass9.com_google_gson_internal_bind_TypeAdapters$9__read$___twin___(jsonReader);
            }

            @Override // com.google.gson.TypeAdapter
            public void write(JsonWriter jsonWriter, AtomicBoolean atomicBoolean) {
                jsonWriter.value(atomicBoolean.get());
            }
        }.nullSafe();
        ATOMIC_BOOLEAN = typeAdapterNullSafe4;
        ATOMIC_BOOLEAN_FACTORY = newFactory(AtomicBoolean.class, typeAdapterNullSafe4);
        TypeAdapter<AtomicIntegerArray> typeAdapterNullSafe5 = new TypeAdapter<AtomicIntegerArray>() { // from class: com.google.gson.internal.bind.TypeAdapters.10
            /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.concurrent.atomic.AtomicIntegerArray] */
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read */
            public /* bridge */ /* synthetic */ AtomicIntegerArray com_google_gson_Gson$5__read$___twin___(JsonReader jsonReader) {
                return com_google_gson_internal_bind_TypeAdapters$10_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(this, jsonReader);
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: read, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public AtomicIntegerArray com_google_gson_internal_bind_TypeAdapters$10__read$___twin___(JsonReader jsonReader) {
                ArrayList arrayList = new ArrayList();
                jsonReader.beginArray();
                while (jsonReader.hasNext()) {
                    try {
                        arrayList.add(Integer.valueOf(jsonReader.nextInt()));
                    } catch (NumberFormatException e) {
                        throw new JsonSyntaxException(e);
                    }
                }
                jsonReader.endArray();
                int size = arrayList.size();
                AtomicIntegerArray atomicIntegerArray = new AtomicIntegerArray(size);
                for (int i = 0; i < size; i++) {
                    atomicIntegerArray.set(i, ((Integer) arrayList.get(i)).intValue());
                }
                return atomicIntegerArray;
            }

            public static Object com_google_gson_internal_bind_TypeAdapters$10_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(AnonymousClass10 anonymousClass10, JsonReader jsonReader) {
                if (anonymousClass10 == TypeAdapters.JSON_ELEMENT) {
                    return JsonElementSortNameTypeAdapter.INSTANCE.com_google_gson_Gson$5__read$___twin___(jsonReader);
                }
                return anonymousClass10.com_google_gson_internal_bind_TypeAdapters$10__read$___twin___(jsonReader);
            }

            @Override // com.google.gson.TypeAdapter
            public void write(JsonWriter jsonWriter, AtomicIntegerArray atomicIntegerArray) throws IOException {
                jsonWriter.beginArray();
                int length = atomicIntegerArray.length();
                for (int i = 0; i < length; i++) {
                    jsonWriter.value(atomicIntegerArray.get(i));
                }
                jsonWriter.endArray();
            }
        }.nullSafe();
        ATOMIC_INTEGER_ARRAY = typeAdapterNullSafe5;
        ATOMIC_INTEGER_ARRAY_FACTORY = newFactory(AtomicIntegerArray.class, typeAdapterNullSafe5);
        LONG = new TypeAdapter<Number>() { // from class: com.google.gson.internal.bind.TypeAdapters.11
            /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Number, java.lang.Object] */
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read */
            public /* bridge */ /* synthetic */ Number com_google_gson_Gson$5__read$___twin___(JsonReader jsonReader) {
                return com_google_gson_internal_bind_TypeAdapters$11_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(this, jsonReader);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read, reason: merged with bridge method [inline-methods] */
            public Number com_google_gson_internal_bind_TypeAdapters$11__read$___twin___(JsonReader jsonReader) {
                if (jsonReader.peek() == JsonToken.NULL) {
                    jsonReader.nextNull();
                    return null;
                }
                try {
                    return Long.valueOf(jsonReader.nextLong());
                } catch (NumberFormatException e) {
                    throw new JsonSyntaxException(e);
                }
            }

            @Override // com.google.gson.TypeAdapter
            public void write(JsonWriter jsonWriter, Number number) {
                jsonWriter.value(number);
            }

            public static Object com_google_gson_internal_bind_TypeAdapters$11_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(AnonymousClass11 anonymousClass11, JsonReader jsonReader) {
                if (anonymousClass11 == TypeAdapters.JSON_ELEMENT) {
                    return JsonElementSortNameTypeAdapter.INSTANCE.com_google_gson_Gson$5__read$___twin___(jsonReader);
                }
                return anonymousClass11.com_google_gson_internal_bind_TypeAdapters$11__read$___twin___(jsonReader);
            }
        };
        FLOAT = new TypeAdapter<Number>() { // from class: com.google.gson.internal.bind.TypeAdapters.12
            /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Number, java.lang.Object] */
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read */
            public /* bridge */ /* synthetic */ Number com_google_gson_Gson$5__read$___twin___(JsonReader jsonReader) {
                return com_google_gson_internal_bind_TypeAdapters$12_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(this, jsonReader);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read, reason: merged with bridge method [inline-methods] */
            public Number com_google_gson_internal_bind_TypeAdapters$12__read$___twin___(JsonReader jsonReader) {
                if (jsonReader.peek() == JsonToken.NULL) {
                    jsonReader.nextNull();
                    return null;
                }
                return Float.valueOf((float) jsonReader.nextDouble());
            }

            @Override // com.google.gson.TypeAdapter
            public void write(JsonWriter jsonWriter, Number number) {
                jsonWriter.value(number);
            }

            public static Object com_google_gson_internal_bind_TypeAdapters$12_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(AnonymousClass12 anonymousClass12, JsonReader jsonReader) {
                if (anonymousClass12 == TypeAdapters.JSON_ELEMENT) {
                    return JsonElementSortNameTypeAdapter.INSTANCE.com_google_gson_Gson$5__read$___twin___(jsonReader);
                }
                return anonymousClass12.com_google_gson_internal_bind_TypeAdapters$12__read$___twin___(jsonReader);
            }
        };
        DOUBLE = new TypeAdapter<Number>() { // from class: com.google.gson.internal.bind.TypeAdapters.13
            /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Number, java.lang.Object] */
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read */
            public /* bridge */ /* synthetic */ Number com_google_gson_Gson$5__read$___twin___(JsonReader jsonReader) {
                return com_google_gson_internal_bind_TypeAdapters$13_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(this, jsonReader);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read, reason: merged with bridge method [inline-methods] */
            public Number com_google_gson_internal_bind_TypeAdapters$13__read$___twin___(JsonReader jsonReader) {
                if (jsonReader.peek() == JsonToken.NULL) {
                    jsonReader.nextNull();
                    return null;
                }
                return Double.valueOf(jsonReader.nextDouble());
            }

            @Override // com.google.gson.TypeAdapter
            public void write(JsonWriter jsonWriter, Number number) {
                jsonWriter.value(number);
            }

            public static Object com_google_gson_internal_bind_TypeAdapters$13_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(AnonymousClass13 anonymousClass13, JsonReader jsonReader) {
                if (anonymousClass13 == TypeAdapters.JSON_ELEMENT) {
                    return JsonElementSortNameTypeAdapter.INSTANCE.com_google_gson_Gson$5__read$___twin___(jsonReader);
                }
                return anonymousClass13.com_google_gson_internal_bind_TypeAdapters$13__read$___twin___(jsonReader);
            }
        };
        TypeAdapter<Number> typeAdapter5 = new TypeAdapter<Number>() { // from class: com.google.gson.internal.bind.TypeAdapters.14
            /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Number, java.lang.Object] */
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read */
            public /* bridge */ /* synthetic */ Number com_google_gson_Gson$5__read$___twin___(JsonReader jsonReader) {
                return com_google_gson_internal_bind_TypeAdapters$14_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(this, jsonReader);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read, reason: merged with bridge method [inline-methods] */
            public Number com_google_gson_internal_bind_TypeAdapters$14__read$___twin___(JsonReader jsonReader) {
                JsonToken jsonTokenPeek = jsonReader.peek();
                int i = AnonymousClass36.$SwitchMap$com$google$gson$stream$JsonToken[jsonTokenPeek.ordinal()];
                if (i != 1 && i != 3) {
                    if (i == 4) {
                        jsonReader.nextNull();
                        return null;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Expecting number, got: ");
                    sb.append(jsonTokenPeek);
                    throw new JsonSyntaxException(StringBuilderCache.release(sb));
                }
                return new LazilyParsedNumber(jsonReader.nextString());
            }

            @Override // com.google.gson.TypeAdapter
            public void write(JsonWriter jsonWriter, Number number) {
                jsonWriter.value(number);
            }

            public static Object com_google_gson_internal_bind_TypeAdapters$14_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(AnonymousClass14 anonymousClass14, JsonReader jsonReader) {
                if (anonymousClass14 == TypeAdapters.JSON_ELEMENT) {
                    return JsonElementSortNameTypeAdapter.INSTANCE.com_google_gson_Gson$5__read$___twin___(jsonReader);
                }
                return anonymousClass14.com_google_gson_internal_bind_TypeAdapters$14__read$___twin___(jsonReader);
            }
        };
        NUMBER = typeAdapter5;
        NUMBER_FACTORY = newFactory(Number.class, typeAdapter5);
        TypeAdapter<Character> typeAdapter6 = new TypeAdapter<Character>() { // from class: com.google.gson.internal.bind.TypeAdapters.15
            /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Character, java.lang.Object] */
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read */
            public /* bridge */ /* synthetic */ Character com_google_gson_Gson$5__read$___twin___(JsonReader jsonReader) {
                return com_google_gson_internal_bind_TypeAdapters$15_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(this, jsonReader);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read, reason: merged with bridge method [inline-methods] */
            public Character com_google_gson_internal_bind_TypeAdapters$15__read$___twin___(JsonReader jsonReader) {
                if (jsonReader.peek() == JsonToken.NULL) {
                    jsonReader.nextNull();
                    return null;
                }
                String strNextString = jsonReader.nextString();
                if (strNextString.length() == 1) {
                    return Character.valueOf(strNextString.charAt(0));
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Expecting character, got: ");
                sb.append(strNextString);
                throw new JsonSyntaxException(StringBuilderCache.release(sb));
            }

            public static Object com_google_gson_internal_bind_TypeAdapters$15_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(AnonymousClass15 anonymousClass15, JsonReader jsonReader) {
                if (anonymousClass15 == TypeAdapters.JSON_ELEMENT) {
                    return JsonElementSortNameTypeAdapter.INSTANCE.com_google_gson_Gson$5__read$___twin___(jsonReader);
                }
                return anonymousClass15.com_google_gson_internal_bind_TypeAdapters$15__read$___twin___(jsonReader);
            }

            @Override // com.google.gson.TypeAdapter
            public void write(JsonWriter jsonWriter, Character ch) {
                String strValueOf;
                if (ch == null) {
                    strValueOf = null;
                } else {
                    strValueOf = String.valueOf(ch);
                }
                jsonWriter.value(strValueOf);
            }
        };
        CHARACTER = typeAdapter6;
        CHARACTER_FACTORY = newFactory(Character.TYPE, Character.class, typeAdapter6);
        TypeAdapter<String> typeAdapter7 = new TypeAdapter<String>() { // from class: com.google.gson.internal.bind.TypeAdapters.16
            /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.lang.String] */
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read */
            public /* bridge */ /* synthetic */ String com_google_gson_Gson$5__read$___twin___(JsonReader jsonReader) {
                return com_google_gson_internal_bind_TypeAdapters$16_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(this, jsonReader);
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: read, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public String com_google_gson_internal_bind_TypeAdapters$16__read$___twin___(JsonReader jsonReader) {
                JsonToken jsonTokenPeek = jsonReader.peek();
                if (jsonTokenPeek == JsonToken.NULL) {
                    jsonReader.nextNull();
                    return null;
                }
                if (jsonTokenPeek == JsonToken.BOOLEAN) {
                    return Boolean.toString(jsonReader.nextBoolean());
                }
                return jsonReader.nextString();
            }

            @Override // com.google.gson.TypeAdapter
            public void write(JsonWriter jsonWriter, String str) {
                jsonWriter.value(str);
            }

            public static Object com_google_gson_internal_bind_TypeAdapters$16_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(AnonymousClass16 anonymousClass16, JsonReader jsonReader) {
                if (anonymousClass16 == TypeAdapters.JSON_ELEMENT) {
                    return JsonElementSortNameTypeAdapter.INSTANCE.com_google_gson_Gson$5__read$___twin___(jsonReader);
                }
                return anonymousClass16.com_google_gson_internal_bind_TypeAdapters$16__read$___twin___(jsonReader);
            }
        };
        STRING = typeAdapter7;
        BIG_DECIMAL = new TypeAdapter<BigDecimal>() { // from class: com.google.gson.internal.bind.TypeAdapters.17
            /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.math.BigDecimal] */
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read */
            public /* bridge */ /* synthetic */ BigDecimal com_google_gson_Gson$5__read$___twin___(JsonReader jsonReader) {
                return com_google_gson_internal_bind_TypeAdapters$17_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(this, jsonReader);
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: read, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public BigDecimal com_google_gson_internal_bind_TypeAdapters$17__read$___twin___(JsonReader jsonReader) {
                if (jsonReader.peek() == JsonToken.NULL) {
                    jsonReader.nextNull();
                    return null;
                }
                try {
                    return new BigDecimal(jsonReader.nextString());
                } catch (NumberFormatException e) {
                    throw new JsonSyntaxException(e);
                }
            }

            @Override // com.google.gson.TypeAdapter
            public void write(JsonWriter jsonWriter, BigDecimal bigDecimal) {
                jsonWriter.value(bigDecimal);
            }

            public static Object com_google_gson_internal_bind_TypeAdapters$17_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(AnonymousClass17 anonymousClass17, JsonReader jsonReader) {
                if (anonymousClass17 == TypeAdapters.JSON_ELEMENT) {
                    return JsonElementSortNameTypeAdapter.INSTANCE.com_google_gson_Gson$5__read$___twin___(jsonReader);
                }
                return anonymousClass17.com_google_gson_internal_bind_TypeAdapters$17__read$___twin___(jsonReader);
            }
        };
        BIG_INTEGER = new TypeAdapter<BigInteger>() { // from class: com.google.gson.internal.bind.TypeAdapters.18
            /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.math.BigInteger] */
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read */
            public /* bridge */ /* synthetic */ BigInteger com_google_gson_Gson$5__read$___twin___(JsonReader jsonReader) {
                return com_google_gson_internal_bind_TypeAdapters$18_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(this, jsonReader);
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: read, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public BigInteger com_google_gson_internal_bind_TypeAdapters$18__read$___twin___(JsonReader jsonReader) {
                if (jsonReader.peek() == JsonToken.NULL) {
                    jsonReader.nextNull();
                    return null;
                }
                try {
                    return new BigInteger(jsonReader.nextString());
                } catch (NumberFormatException e) {
                    throw new JsonSyntaxException(e);
                }
            }

            @Override // com.google.gson.TypeAdapter
            public void write(JsonWriter jsonWriter, BigInteger bigInteger) {
                jsonWriter.value(bigInteger);
            }

            public static Object com_google_gson_internal_bind_TypeAdapters$18_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(AnonymousClass18 anonymousClass18, JsonReader jsonReader) {
                if (anonymousClass18 == TypeAdapters.JSON_ELEMENT) {
                    return JsonElementSortNameTypeAdapter.INSTANCE.com_google_gson_Gson$5__read$___twin___(jsonReader);
                }
                return anonymousClass18.com_google_gson_internal_bind_TypeAdapters$18__read$___twin___(jsonReader);
            }
        };
        STRING_FACTORY = newFactory(String.class, typeAdapter7);
        TypeAdapter<StringBuilder> typeAdapter8 = new TypeAdapter<StringBuilder>() { // from class: com.google.gson.internal.bind.TypeAdapters.19
            /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.lang.StringBuilder] */
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read */
            public /* bridge */ /* synthetic */ StringBuilder com_google_gson_Gson$5__read$___twin___(JsonReader jsonReader) {
                return com_google_gson_internal_bind_TypeAdapters$19_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(this, jsonReader);
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: read, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public StringBuilder com_google_gson_internal_bind_TypeAdapters$19__read$___twin___(JsonReader jsonReader) {
                if (jsonReader.peek() == JsonToken.NULL) {
                    jsonReader.nextNull();
                    return null;
                }
                return new StringBuilder(jsonReader.nextString());
            }

            public static Object com_google_gson_internal_bind_TypeAdapters$19_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(AnonymousClass19 anonymousClass19, JsonReader jsonReader) {
                if (anonymousClass19 == TypeAdapters.JSON_ELEMENT) {
                    return JsonElementSortNameTypeAdapter.INSTANCE.com_google_gson_Gson$5__read$___twin___(jsonReader);
                }
                return anonymousClass19.com_google_gson_internal_bind_TypeAdapters$19__read$___twin___(jsonReader);
            }

            @Override // com.google.gson.TypeAdapter
            public void write(JsonWriter jsonWriter, StringBuilder sb) {
                String string;
                if (sb == null) {
                    string = null;
                } else {
                    string = sb.toString();
                }
                jsonWriter.value(string);
            }
        };
        STRING_BUILDER = typeAdapter8;
        STRING_BUILDER_FACTORY = newFactory(StringBuilder.class, typeAdapter8);
        TypeAdapter<StringBuffer> typeAdapter9 = new TypeAdapter<StringBuffer>() { // from class: com.google.gson.internal.bind.TypeAdapters.20
            /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.lang.StringBuffer] */
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read */
            public /* bridge */ /* synthetic */ StringBuffer com_google_gson_Gson$5__read$___twin___(JsonReader jsonReader) {
                return com_google_gson_internal_bind_TypeAdapters$20_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(this, jsonReader);
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: read, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public StringBuffer com_google_gson_internal_bind_TypeAdapters$20__read$___twin___(JsonReader jsonReader) {
                if (jsonReader.peek() == JsonToken.NULL) {
                    jsonReader.nextNull();
                    return null;
                }
                return new StringBuffer(jsonReader.nextString());
            }

            public static Object com_google_gson_internal_bind_TypeAdapters$20_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(AnonymousClass20 anonymousClass20, JsonReader jsonReader) {
                if (anonymousClass20 == TypeAdapters.JSON_ELEMENT) {
                    return JsonElementSortNameTypeAdapter.INSTANCE.com_google_gson_Gson$5__read$___twin___(jsonReader);
                }
                return anonymousClass20.com_google_gson_internal_bind_TypeAdapters$20__read$___twin___(jsonReader);
            }

            @Override // com.google.gson.TypeAdapter
            public void write(JsonWriter jsonWriter, StringBuffer stringBuffer) {
                String string;
                if (stringBuffer == null) {
                    string = null;
                } else {
                    string = stringBuffer.toString();
                }
                jsonWriter.value(string);
            }
        };
        STRING_BUFFER = typeAdapter9;
        STRING_BUFFER_FACTORY = newFactory(StringBuffer.class, typeAdapter9);
        TypeAdapter<URL> typeAdapter10 = new TypeAdapter<URL>() { // from class: com.google.gson.internal.bind.TypeAdapters.21
            /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.net.URL] */
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read */
            public /* bridge */ /* synthetic */ URL com_google_gson_Gson$5__read$___twin___(JsonReader jsonReader) {
                return com_google_gson_internal_bind_TypeAdapters$21_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(this, jsonReader);
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: read, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public URL com_google_gson_internal_bind_TypeAdapters$21__read$___twin___(JsonReader jsonReader) {
                if (jsonReader.peek() == JsonToken.NULL) {
                    jsonReader.nextNull();
                    return null;
                }
                String strNextString = jsonReader.nextString();
                if ("null".equals(strNextString)) {
                    return null;
                }
                return new URL(strNextString);
            }

            public static Object com_google_gson_internal_bind_TypeAdapters$21_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(AnonymousClass21 anonymousClass21, JsonReader jsonReader) {
                if (anonymousClass21 == TypeAdapters.JSON_ELEMENT) {
                    return JsonElementSortNameTypeAdapter.INSTANCE.com_google_gson_Gson$5__read$___twin___(jsonReader);
                }
                return anonymousClass21.com_google_gson_internal_bind_TypeAdapters$21__read$___twin___(jsonReader);
            }

            @Override // com.google.gson.TypeAdapter
            public void write(JsonWriter jsonWriter, URL url) {
                String externalForm;
                if (url == null) {
                    externalForm = null;
                } else {
                    externalForm = url.toExternalForm();
                }
                jsonWriter.value(externalForm);
            }
        };
        URL = typeAdapter10;
        URL_FACTORY = newFactory(URL.class, typeAdapter10);
        TypeAdapter<URI> typeAdapter11 = new TypeAdapter<URI>() { // from class: com.google.gson.internal.bind.TypeAdapters.22
            /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.net.URI] */
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read */
            public /* bridge */ /* synthetic */ URI com_google_gson_Gson$5__read$___twin___(JsonReader jsonReader) {
                return com_google_gson_internal_bind_TypeAdapters$22_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(this, jsonReader);
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: read, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public URI com_google_gson_internal_bind_TypeAdapters$22__read$___twin___(JsonReader jsonReader) {
                if (jsonReader.peek() == JsonToken.NULL) {
                    jsonReader.nextNull();
                    return null;
                }
                try {
                    String strNextString = jsonReader.nextString();
                    if ("null".equals(strNextString)) {
                        return null;
                    }
                    return new URI(strNextString);
                } catch (URISyntaxException e) {
                    throw new JsonIOException(e);
                }
            }

            public static Object com_google_gson_internal_bind_TypeAdapters$22_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(AnonymousClass22 anonymousClass22, JsonReader jsonReader) {
                if (anonymousClass22 == TypeAdapters.JSON_ELEMENT) {
                    return JsonElementSortNameTypeAdapter.INSTANCE.com_google_gson_Gson$5__read$___twin___(jsonReader);
                }
                return anonymousClass22.com_google_gson_internal_bind_TypeAdapters$22__read$___twin___(jsonReader);
            }

            @Override // com.google.gson.TypeAdapter
            public void write(JsonWriter jsonWriter, URI uri) {
                String aSCIIString;
                if (uri == null) {
                    aSCIIString = null;
                } else {
                    aSCIIString = uri.toASCIIString();
                }
                jsonWriter.value(aSCIIString);
            }
        };
        URI = typeAdapter11;
        URI_FACTORY = newFactory(URI.class, typeAdapter11);
        TypeAdapter<InetAddress> typeAdapter12 = new TypeAdapter<InetAddress>() { // from class: com.google.gson.internal.bind.TypeAdapters.23
            /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.net.InetAddress] */
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read */
            public /* bridge */ /* synthetic */ InetAddress com_google_gson_Gson$5__read$___twin___(JsonReader jsonReader) {
                return com_google_gson_internal_bind_TypeAdapters$23_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(this, jsonReader);
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: read, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public InetAddress com_google_gson_internal_bind_TypeAdapters$23__read$___twin___(JsonReader jsonReader) {
                if (jsonReader.peek() == JsonToken.NULL) {
                    jsonReader.nextNull();
                    return null;
                }
                return InetAddress.getByName(jsonReader.nextString());
            }

            public static Object com_google_gson_internal_bind_TypeAdapters$23_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(AnonymousClass23 anonymousClass23, JsonReader jsonReader) {
                if (anonymousClass23 == TypeAdapters.JSON_ELEMENT) {
                    return JsonElementSortNameTypeAdapter.INSTANCE.com_google_gson_Gson$5__read$___twin___(jsonReader);
                }
                return anonymousClass23.com_google_gson_internal_bind_TypeAdapters$23__read$___twin___(jsonReader);
            }

            @Override // com.google.gson.TypeAdapter
            public void write(JsonWriter jsonWriter, InetAddress inetAddress) {
                String hostAddress;
                if (inetAddress == null) {
                    hostAddress = null;
                } else {
                    hostAddress = inetAddress.getHostAddress();
                }
                jsonWriter.value(hostAddress);
            }
        };
        INET_ADDRESS = typeAdapter12;
        INET_ADDRESS_FACTORY = newTypeHierarchyFactory(InetAddress.class, typeAdapter12);
        TypeAdapter<UUID> typeAdapter13 = new TypeAdapter<UUID>() { // from class: com.google.gson.internal.bind.TypeAdapters.24
            /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.UUID] */
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read */
            public /* bridge */ /* synthetic */ UUID com_google_gson_Gson$5__read$___twin___(JsonReader jsonReader) {
                return com_google_gson_internal_bind_TypeAdapters$24_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(this, jsonReader);
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: read, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public UUID com_google_gson_internal_bind_TypeAdapters$24__read$___twin___(JsonReader jsonReader) {
                if (jsonReader.peek() == JsonToken.NULL) {
                    jsonReader.nextNull();
                    return null;
                }
                return UUID.fromString(jsonReader.nextString());
            }

            public static Object com_google_gson_internal_bind_TypeAdapters$24_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(AnonymousClass24 anonymousClass24, JsonReader jsonReader) {
                if (anonymousClass24 == TypeAdapters.JSON_ELEMENT) {
                    return JsonElementSortNameTypeAdapter.INSTANCE.com_google_gson_Gson$5__read$___twin___(jsonReader);
                }
                return anonymousClass24.com_google_gson_internal_bind_TypeAdapters$24__read$___twin___(jsonReader);
            }

            @Override // com.google.gson.TypeAdapter
            public void write(JsonWriter jsonWriter, UUID uuid) {
                String string;
                if (uuid == null) {
                    string = null;
                } else {
                    string = uuid.toString();
                }
                jsonWriter.value(string);
            }
        };
        UUID = typeAdapter13;
        UUID_FACTORY = newFactory(UUID.class, typeAdapter13);
        TypeAdapter<Currency> typeAdapterNullSafe6 = new TypeAdapter<Currency>() { // from class: com.google.gson.internal.bind.TypeAdapters.25
            /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.Currency] */
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read */
            public /* bridge */ /* synthetic */ Currency com_google_gson_Gson$5__read$___twin___(JsonReader jsonReader) {
                return com_google_gson_internal_bind_TypeAdapters$25_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(this, jsonReader);
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: read, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public Currency com_google_gson_internal_bind_TypeAdapters$25__read$___twin___(JsonReader jsonReader) {
                return Currency.getInstance(jsonReader.nextString());
            }

            public static Object com_google_gson_internal_bind_TypeAdapters$25_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(AnonymousClass25 anonymousClass25, JsonReader jsonReader) {
                if (anonymousClass25 == TypeAdapters.JSON_ELEMENT) {
                    return JsonElementSortNameTypeAdapter.INSTANCE.com_google_gson_Gson$5__read$___twin___(jsonReader);
                }
                return anonymousClass25.com_google_gson_internal_bind_TypeAdapters$25__read$___twin___(jsonReader);
            }

            @Override // com.google.gson.TypeAdapter
            public void write(JsonWriter jsonWriter, Currency currency) {
                jsonWriter.value(currency.getCurrencyCode());
            }
        }.nullSafe();
        CURRENCY = typeAdapterNullSafe6;
        CURRENCY_FACTORY = newFactory(Currency.class, typeAdapterNullSafe6);
        TIMESTAMP_FACTORY = new TypeAdapterFactory() { // from class: com.google.gson.internal.bind.TypeAdapters.26
            @Override // com.google.gson.TypeAdapterFactory
            public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> typeToken) {
                if (typeToken.getRawType() != Timestamp.class) {
                    return null;
                }
                final TypeAdapter<T> adapter = gson.getAdapter(Date.class);
                return (TypeAdapter<T>) new TypeAdapter<Timestamp>() { // from class: com.google.gson.internal.bind.TypeAdapters.26.1
                    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.sql.Timestamp] */
                    @Override // com.google.gson.TypeAdapter
                    /* renamed from: read */
                    public /* bridge */ /* synthetic */ Timestamp com_google_gson_Gson$5__read$___twin___(JsonReader jsonReader) {
                        return com_google_gson_internal_bind_TypeAdapters$26$1_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(this, jsonReader);
                    }

                    @Override // com.google.gson.TypeAdapter
                    /* renamed from: read, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                    public Timestamp com_google_gson_internal_bind_TypeAdapters$26$1__read$___twin___(JsonReader jsonReader) {
                        Date date = (Date) adapter.com_google_gson_Gson$5__read$___twin___(jsonReader);
                        if (date != null) {
                            return new Timestamp(date.getTime());
                        }
                        return null;
                    }

                    public static Object com_google_gson_internal_bind_TypeAdapters$26$1_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(AnonymousClass1 anonymousClass1, JsonReader jsonReader) {
                        if (anonymousClass1 == TypeAdapters.JSON_ELEMENT) {
                            return JsonElementSortNameTypeAdapter.INSTANCE.com_google_gson_Gson$5__read$___twin___(jsonReader);
                        }
                        return anonymousClass1.com_google_gson_internal_bind_TypeAdapters$26$1__read$___twin___(jsonReader);
                    }

                    @Override // com.google.gson.TypeAdapter
                    public void write(JsonWriter jsonWriter, Timestamp timestamp) {
                        adapter.write(jsonWriter, timestamp);
                    }
                };
            }
        };
        TypeAdapter<Calendar> typeAdapter14 = new TypeAdapter<Calendar>() { // from class: com.google.gson.internal.bind.TypeAdapters.27
            /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.Calendar] */
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read */
            public /* bridge */ /* synthetic */ Calendar com_google_gson_Gson$5__read$___twin___(JsonReader jsonReader) {
                return com_google_gson_internal_bind_TypeAdapters$27_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(this, jsonReader);
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: read, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public Calendar com_google_gson_internal_bind_TypeAdapters$27__read$___twin___(JsonReader jsonReader) {
                if (jsonReader.peek() == JsonToken.NULL) {
                    jsonReader.nextNull();
                    return null;
                }
                jsonReader.beginObject();
                int i = 0;
                int i2 = 0;
                int i3 = 0;
                int i4 = 0;
                int i5 = 0;
                int i6 = 0;
                while (jsonReader.peek() != JsonToken.END_OBJECT) {
                    String strNextName = jsonReader.nextName();
                    int iNextInt = jsonReader.nextInt();
                    if ("year".equals(strNextName)) {
                        i = iNextInt;
                    } else if ("month".equals(strNextName)) {
                        i2 = iNextInt;
                    } else if ("dayOfMonth".equals(strNextName)) {
                        i3 = iNextInt;
                    } else if ("hourOfDay".equals(strNextName)) {
                        i4 = iNextInt;
                    } else if ("minute".equals(strNextName)) {
                        i5 = iNextInt;
                    } else if ("second".equals(strNextName)) {
                        i6 = iNextInt;
                    }
                }
                jsonReader.endObject();
                return new GregorianCalendar(i, i2, i3, i4, i5, i6);
            }

            public static Object com_google_gson_internal_bind_TypeAdapters$27_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(AnonymousClass27 anonymousClass27, JsonReader jsonReader) {
                if (anonymousClass27 == TypeAdapters.JSON_ELEMENT) {
                    return JsonElementSortNameTypeAdapter.INSTANCE.com_google_gson_Gson$5__read$___twin___(jsonReader);
                }
                return anonymousClass27.com_google_gson_internal_bind_TypeAdapters$27__read$___twin___(jsonReader);
            }

            @Override // com.google.gson.TypeAdapter
            public void write(JsonWriter jsonWriter, Calendar calendar) throws IOException {
                if (calendar == null) {
                    jsonWriter.nullValue();
                    return;
                }
                jsonWriter.beginObject();
                jsonWriter.name("year");
                jsonWriter.value(calendar.get(1));
                jsonWriter.name("month");
                jsonWriter.value(calendar.get(2));
                jsonWriter.name("dayOfMonth");
                jsonWriter.value(calendar.get(5));
                jsonWriter.name("hourOfDay");
                jsonWriter.value(calendar.get(11));
                jsonWriter.name("minute");
                jsonWriter.value(calendar.get(12));
                jsonWriter.name("second");
                jsonWriter.value(calendar.get(13));
                jsonWriter.endObject();
            }
        };
        CALENDAR = typeAdapter14;
        CALENDAR_FACTORY = newFactoryForMultipleTypes(Calendar.class, GregorianCalendar.class, typeAdapter14);
        TypeAdapter<Locale> typeAdapter15 = new TypeAdapter<Locale>() { // from class: com.google.gson.internal.bind.TypeAdapters.28
            /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.Locale] */
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read */
            public /* bridge */ /* synthetic */ Locale com_google_gson_Gson$5__read$___twin___(JsonReader jsonReader) {
                return com_google_gson_internal_bind_TypeAdapters$28_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(this, jsonReader);
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: read, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public Locale com_google_gson_internal_bind_TypeAdapters$28__read$___twin___(JsonReader jsonReader) {
                String strNextToken;
                String strNextToken2;
                String strNextToken3 = null;
                if (jsonReader.peek() == JsonToken.NULL) {
                    jsonReader.nextNull();
                    return null;
                }
                StringTokenizer stringTokenizer = new StringTokenizer(jsonReader.nextString(), "_");
                if (stringTokenizer.hasMoreElements()) {
                    strNextToken = stringTokenizer.nextToken();
                } else {
                    strNextToken = null;
                }
                if (stringTokenizer.hasMoreElements()) {
                    strNextToken2 = stringTokenizer.nextToken();
                } else {
                    strNextToken2 = null;
                }
                if (stringTokenizer.hasMoreElements()) {
                    strNextToken3 = stringTokenizer.nextToken();
                }
                if (strNextToken2 == null) {
                    if (strNextToken3 == null) {
                        return new Locale(strNextToken);
                    }
                } else if (strNextToken3 == null) {
                    return new Locale(strNextToken, strNextToken2);
                }
                return new Locale(strNextToken, strNextToken2, strNextToken3);
            }

            public static Object com_google_gson_internal_bind_TypeAdapters$28_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(AnonymousClass28 anonymousClass28, JsonReader jsonReader) {
                if (anonymousClass28 == TypeAdapters.JSON_ELEMENT) {
                    return JsonElementSortNameTypeAdapter.INSTANCE.com_google_gson_Gson$5__read$___twin___(jsonReader);
                }
                return anonymousClass28.com_google_gson_internal_bind_TypeAdapters$28__read$___twin___(jsonReader);
            }

            @Override // com.google.gson.TypeAdapter
            public void write(JsonWriter jsonWriter, Locale locale) {
                String string;
                if (locale == null) {
                    string = null;
                } else {
                    string = locale.toString();
                }
                jsonWriter.value(string);
            }
        };
        LOCALE = typeAdapter15;
        LOCALE_FACTORY = newFactory(Locale.class, typeAdapter15);
        TypeAdapter<JsonElement> typeAdapter16 = new TypeAdapter<JsonElement>() { // from class: com.google.gson.internal.bind.TypeAdapters.29
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read, reason: merged with bridge method [inline-methods] */
            public JsonElement m684com_google_gson_internal_bind_TypeAdapters$29__read$___twin___(JsonReader jsonReader) {
                return com_google_gson_internal_bind_TypeAdapters$29_com_ss_android_ugc_aweme_lancet_GsonOptLancet_readJsonElement(this, jsonReader);
            }

            /* JADX WARN: Type inference failed for: r0v0, types: [com.google.gson.JsonElement, java.lang.Object] */
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read */
            public /* bridge */ /* synthetic */ JsonElement com_google_gson_Gson$5__read$___twin___(JsonReader jsonReader) {
                return com_google_gson_internal_bind_TypeAdapters$29_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(this, jsonReader);
            }

            public JsonElement com_google_gson_internal_bind_TypeAdapters$29__read$___twin___(JsonReader jsonReader) {
                switch (AnonymousClass36.$SwitchMap$com$google$gson$stream$JsonToken[jsonReader.peek().ordinal()]) {
                    case 1:
                        return new JsonPrimitive((Number) new LazilyParsedNumber(jsonReader.nextString()));
                    case 2:
                        return new JsonPrimitive(Boolean.valueOf(jsonReader.nextBoolean()));
                    case 3:
                        return new JsonPrimitive(jsonReader.nextString());
                    case 4:
                        jsonReader.nextNull();
                        return JsonNull.INSTANCE;
                    case 5:
                        JsonArray jsonArray = new JsonArray();
                        jsonReader.beginArray();
                        while (jsonReader.hasNext()) {
                            jsonArray.add(com_google_gson_Gson$5__read$___twin___(jsonReader));
                        }
                        jsonReader.endArray();
                        return jsonArray;
                    case 6:
                        JsonObject jsonObject = new JsonObject();
                        jsonReader.beginObject();
                        while (jsonReader.hasNext()) {
                            jsonObject.add(jsonReader.nextName(), com_google_gson_Gson$5__read$___twin___(jsonReader));
                        }
                        jsonReader.endObject();
                        return jsonObject;
                    default:
                        throw new IllegalArgumentException();
                }
            }

            public static Object com_google_gson_internal_bind_TypeAdapters$29_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(AnonymousClass29 anonymousClass29, JsonReader jsonReader) {
                if (anonymousClass29 == TypeAdapters.JSON_ELEMENT) {
                    return JsonElementSortNameTypeAdapter.INSTANCE.com_google_gson_Gson$5__read$___twin___(jsonReader);
                }
                return anonymousClass29.m684com_google_gson_internal_bind_TypeAdapters$29__read$___twin___(jsonReader);
            }

            public static JsonElement com_google_gson_internal_bind_TypeAdapters$29_com_ss_android_ugc_aweme_lancet_GsonOptLancet_readJsonElement(AnonymousClass29 anonymousClass29, JsonReader jsonReader) {
                String strNextName;
                boolean z;
                JsonElement jsonElementJsonTreeReader_nextJsonElement;
                if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
                    return anonymousClass29.com_google_gson_internal_bind_TypeAdapters$29__read$___twin___(jsonReader);
                }
                if (!GsonOptLancet.sIsObjectTypeAdapterOpt) {
                    return anonymousClass29.com_google_gson_internal_bind_TypeAdapters$29__read$___twin___(jsonReader);
                }
                if ((jsonReader instanceof JsonTreeReader) && GsonOptLancet.sPeekStackMethod != null && (jsonElementJsonTreeReader_nextJsonElement = GsonOptLancet.JsonTreeReader_nextJsonElement((JsonTreeReader) jsonReader)) != null) {
                    return jsonElementJsonTreeReader_nextJsonElement;
                }
                JsonToken jsonTokenPeek = jsonReader.peek();
                JsonElement jsonElementJsonElement_tryBeginNesting = GsonOptLancet.JsonElement_tryBeginNesting(jsonReader, jsonTokenPeek);
                if (jsonElementJsonElement_tryBeginNesting == null) {
                    return GsonOptLancet.JsonElement_readTerminal(jsonReader, jsonTokenPeek);
                }
                ArrayDeque arrayDeque = new ArrayDeque();
                while (true) {
                    if (jsonReader.hasNext()) {
                        if (jsonElementJsonElement_tryBeginNesting instanceof JsonObject) {
                            strNextName = jsonReader.nextName();
                        } else {
                            strNextName = null;
                        }
                        JsonToken jsonTokenPeek2 = jsonReader.peek();
                        JsonElement jsonElementJsonElement_tryBeginNesting2 = GsonOptLancet.JsonElement_tryBeginNesting(jsonReader, jsonTokenPeek2);
                        if (jsonElementJsonElement_tryBeginNesting2 != null) {
                            z = true;
                        } else {
                            z = false;
                            jsonElementJsonElement_tryBeginNesting2 = GsonOptLancet.JsonElement_readTerminal(jsonReader, jsonTokenPeek2);
                        }
                        if (jsonElementJsonElement_tryBeginNesting instanceof JsonArray) {
                            ((JsonArray) jsonElementJsonElement_tryBeginNesting).add(jsonElementJsonElement_tryBeginNesting2);
                        } else {
                            ((JsonObject) jsonElementJsonElement_tryBeginNesting).add(strNextName, jsonElementJsonElement_tryBeginNesting2);
                        }
                        if (z) {
                            arrayDeque.addLast(jsonElementJsonElement_tryBeginNesting);
                            jsonElementJsonElement_tryBeginNesting = jsonElementJsonElement_tryBeginNesting2;
                        }
                    } else {
                        if (jsonElementJsonElement_tryBeginNesting instanceof JsonArray) {
                            jsonReader.endArray();
                        } else {
                            jsonReader.endObject();
                        }
                        if (arrayDeque.isEmpty()) {
                            return jsonElementJsonElement_tryBeginNesting;
                        }
                        jsonElementJsonElement_tryBeginNesting = (JsonElement) arrayDeque.removeLast();
                    }
                }
            }

            @Override // com.google.gson.TypeAdapter
            public void write(JsonWriter jsonWriter, JsonElement jsonElement) {
                if (jsonElement != null && !jsonElement.isJsonNull()) {
                    if (jsonElement.isJsonPrimitive()) {
                        JsonPrimitive asJsonPrimitive = jsonElement.getAsJsonPrimitive();
                        if (asJsonPrimitive.isNumber()) {
                            jsonWriter.value(asJsonPrimitive.getAsNumber());
                            return;
                        } else if (asJsonPrimitive.isBoolean()) {
                            jsonWriter.value(asJsonPrimitive.getAsBoolean());
                            return;
                        } else {
                            jsonWriter.value(asJsonPrimitive.getAsString());
                            return;
                        }
                    }
                    if (jsonElement.isJsonArray()) {
                        jsonWriter.beginArray();
                        Iterator<JsonElement> it = jsonElement.getAsJsonArray().iterator();
                        while (it.hasNext()) {
                            write(jsonWriter, it.next());
                        }
                        jsonWriter.endArray();
                        return;
                    }
                    if (jsonElement.isJsonObject()) {
                        jsonWriter.beginObject();
                        for (Map.Entry<String, JsonElement> entry : jsonElement.getAsJsonObject().entrySet()) {
                            jsonWriter.name(entry.getKey());
                            write(jsonWriter, entry.getValue());
                        }
                        jsonWriter.endObject();
                        return;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Couldn't write ");
                    sb.append(jsonElement.getClass());
                    throw new IllegalArgumentException(StringBuilderCache.release(sb));
                }
                jsonWriter.nullValue();
            }
        };
        JSON_ELEMENT = typeAdapter16;
        JSON_ELEMENT_FACTORY = newTypeHierarchyFactory(JsonElement.class, typeAdapter16);
        ENUM_FACTORY = new TypeAdapterFactory() { // from class: com.google.gson.internal.bind.TypeAdapters.30
            @Override // com.google.gson.TypeAdapterFactory
            public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> typeToken) {
                Class<? super T> rawType = typeToken.getRawType();
                if (Enum.class.isAssignableFrom(rawType) && rawType != Enum.class) {
                    if (!rawType.isEnum()) {
                        rawType = rawType.getSuperclass();
                    }
                    return new EnumTypeAdapter(rawType);
                }
                return null;
            }
        };
    }

    public static final class EnumTypeAdapter<T extends Enum<T>> extends TypeAdapter<T> {
        public final Map<String, T> nameToConstant = new HashMap();
        public final Map<T, String> constantToName = new HashMap();

        @Override // com.google.gson.TypeAdapter
        /* renamed from: read */
        public /* bridge */ /* synthetic */ Object com_google_gson_Gson$5__read$___twin___(JsonReader jsonReader) {
            return com_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(this, jsonReader);
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: read, reason: merged with bridge method [inline-methods] */
        public T com_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___(JsonReader jsonReader) {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            return this.nameToConstant.get(jsonReader.nextString());
        }

        public EnumTypeAdapter(Class<T> cls) {
            try {
                for (T t2 : cls.getEnumConstants()) {
                    String strName = t2.name();
                    SerializedName serializedName = (SerializedName) cls.getField(strName).getAnnotation(SerializedName.class);
                    if (serializedName != null) {
                        strName = serializedName.value();
                        for (String str : serializedName.alternate()) {
                            this.nameToConstant.put(str, t2);
                        }
                    }
                    this.nameToConstant.put(strName, t2);
                    this.constantToName.put(t2, strName);
                }
            } catch (NoSuchFieldException e) {
                throw new AssertionError(e);
            }
        }

        public static Object com_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(EnumTypeAdapter enumTypeAdapter, JsonReader jsonReader) {
            if (enumTypeAdapter == TypeAdapters.JSON_ELEMENT) {
                return JsonElementSortNameTypeAdapter.INSTANCE.com_google_gson_Gson$5__read$___twin___(jsonReader);
            }
            return enumTypeAdapter.com_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___(jsonReader);
        }

        @Override // com.google.gson.TypeAdapter
        public void write(JsonWriter jsonWriter, T t2) {
            String str;
            if (t2 == null) {
                str = null;
            } else {
                str = this.constantToName.get(t2);
            }
            jsonWriter.value(str);
        }
    }

    public static <TT> TypeAdapterFactory newFactory(final TypeToken<TT> typeToken, final TypeAdapter<TT> typeAdapter) {
        return new TypeAdapterFactory() { // from class: com.google.gson.internal.bind.TypeAdapters.31
            @Override // com.google.gson.TypeAdapterFactory
            public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> typeToken2) {
                if (typeToken2.equals(typeToken)) {
                    return typeAdapter;
                }
                return null;
            }
        };
    }

    public static <T1> TypeAdapterFactory newTypeHierarchyFactory(final Class<T1> cls, final TypeAdapter<T1> typeAdapter) {
        return new TypeAdapterFactory() { // from class: com.google.gson.internal.bind.TypeAdapters.35
            public String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Factory[typeHierarchy=");
                sb.append(cls.getName());
                sb.append(",adapter=");
                sb.append(typeAdapter);
                sb.append("]");
                return StringBuilderCache.release(sb);
            }

            @Override // com.google.gson.TypeAdapterFactory
            public <T2> TypeAdapter<T2> create(Gson gson, TypeToken<T2> typeToken) {
                final Class<? super T2> rawType = typeToken.getRawType();
                if (!cls.isAssignableFrom(rawType)) {
                    return null;
                }
                return (TypeAdapter<T2>) new TypeAdapter<T1>() { // from class: com.google.gson.internal.bind.TypeAdapters.35.1
                    @Override // com.google.gson.TypeAdapter
                    /* renamed from: read */
                    public Object com_google_gson_Gson$5__read$___twin___(JsonReader jsonReader) {
                        return com_google_gson_internal_bind_TypeAdapters$35$1_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(this, jsonReader);
                    }

                    public T1 com_google_gson_internal_bind_TypeAdapters$35$1__read$___twin___(JsonReader jsonReader) {
                        T1 t1 = (T1) typeAdapter.com_google_gson_Gson$5__read$___twin___(jsonReader);
                        if (t1 != null && !rawType.isInstance(t1)) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("Expected a ");
                            sb.append(rawType.getName());
                            sb.append(" but was ");
                            sb.append(t1.getClass().getName());
                            throw new JsonSyntaxException(StringBuilderCache.release(sb));
                        }
                        return t1;
                    }

                    @Override // com.google.gson.TypeAdapter
                    public void write(JsonWriter jsonWriter, T1 t1) {
                        typeAdapter.write(jsonWriter, t1);
                    }

                    public static Object com_google_gson_internal_bind_TypeAdapters$35$1_com_ss_android_ugc_aweme_lancet_GsonOptLancet_read2(AnonymousClass1 anonymousClass1, JsonReader jsonReader) {
                        if (anonymousClass1 == TypeAdapters.JSON_ELEMENT) {
                            return JsonElementSortNameTypeAdapter.INSTANCE.com_google_gson_Gson$5__read$___twin___(jsonReader);
                        }
                        return anonymousClass1.com_google_gson_internal_bind_TypeAdapters$35$1__read$___twin___(jsonReader);
                    }
                };
            }
        };
    }

    public static <TT> TypeAdapterFactory newFactory(final Class<TT> cls, final TypeAdapter<TT> typeAdapter) {
        return new TypeAdapterFactory() { // from class: com.google.gson.internal.bind.TypeAdapters.32
            public String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Factory[type=");
                sb.append(cls.getName());
                sb.append(",adapter=");
                sb.append(typeAdapter);
                sb.append("]");
                return StringBuilderCache.release(sb);
            }

            @Override // com.google.gson.TypeAdapterFactory
            public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> typeToken) {
                if (typeToken.getRawType() == cls) {
                    return typeAdapter;
                }
                return null;
            }
        };
    }

    public static <TT> TypeAdapterFactory newFactoryForMultipleTypes(final Class<TT> cls, final Class<? extends TT> cls2, final TypeAdapter<? super TT> typeAdapter) {
        return new TypeAdapterFactory() { // from class: com.google.gson.internal.bind.TypeAdapters.34
            public String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Factory[type=");
                sb.append(cls.getName());
                sb.append("+");
                sb.append(cls2.getName());
                sb.append(",adapter=");
                sb.append(typeAdapter);
                sb.append("]");
                return StringBuilderCache.release(sb);
            }

            @Override // com.google.gson.TypeAdapterFactory
            public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> typeToken) {
                Class<? super T> rawType = typeToken.getRawType();
                if (rawType != cls && rawType != cls2) {
                    return null;
                }
                return typeAdapter;
            }
        };
    }

    public static <TT> TypeAdapterFactory newFactory(final Class<TT> cls, final Class<TT> cls2, final TypeAdapter<? super TT> typeAdapter) {
        return new TypeAdapterFactory() { // from class: com.google.gson.internal.bind.TypeAdapters.33
            public String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Factory[type=");
                sb.append(cls2.getName());
                sb.append("+");
                sb.append(cls.getName());
                sb.append(",adapter=");
                sb.append(typeAdapter);
                sb.append("]");
                return StringBuilderCache.release(sb);
            }

            @Override // com.google.gson.TypeAdapterFactory
            public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> typeToken) {
                Class<? super T> rawType = typeToken.getRawType();
                if (rawType != cls && rawType != cls2) {
                    return null;
                }
                return typeAdapter;
            }
        };
    }
}
