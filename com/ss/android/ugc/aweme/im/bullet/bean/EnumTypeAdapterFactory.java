package com.ss.android.ugc.aweme.im.bullet.bean;

import X.C1291690jbo;
import X.C1291700jbp;
import X.C1291710jbq;
import X.C1291720jbr;
import X.InterfaceC1750510vXq;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.im.platform.PlatformAbility;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class EnumTypeAdapterFactory implements TypeAdapterFactory {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class BasicType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ BasicType[] $VALUES;
        public static final BasicType BOOLEAN;
        public static final C1291720jbr Companion;
        public static final BasicType DOUBLE;
        public static final BasicType INT;
        public static final BasicType LONG;
        public static final BasicType STRING;
        public String value;

        public static EnumEntries<BasicType> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }

        public static BasicType[] values() {
            return (BasicType[]) $VALUES.clone();
        }

        /* JADX WARN: Type inference failed for: r0v8, types: [X.0jbr] */
        static {
            BasicType basicType = new BasicType("INT", 0, "int");
            INT = basicType;
            BasicType basicType2 = new BasicType("STRING", 1, "java.lang.String");
            STRING = basicType2;
            BasicType basicType3 = new BasicType("LONG", 2, "long");
            LONG = basicType3;
            BasicType basicType4 = new BasicType("DOUBLE", 3, "double");
            DOUBLE = basicType4;
            BasicType basicType5 = new BasicType("BOOLEAN", 4, "boolean");
            BOOLEAN = basicType5;
            BasicType[] basicTypeArr = {basicType, basicType2, basicType3, basicType4, basicType5};
            $VALUES = basicTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(basicTypeArr);
            Companion = new Object() { // from class: X.0jbr
            };
        }

        public final void setValue(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.value = str;
        }

        public static BasicType valueOf(String str) {
            return (BasicType) Enum.valueOf(BasicType.class, str);
        }

        public BasicType(String str, int i, String str2) {
            this.value = str2;
        }
    }

    @Override // com.google.gson.TypeAdapterFactory
    public final <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        Object objValueOf;
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(type, "type");
        if (!type.getRawType().isEnum()) {
            return null;
        }
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        Object[] enumConstants = type.getRawType().getEnumConstants();
        Intrinsics.checkNotNullExpressionValue(enumConstants, "getEnumConstants(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : enumConstants) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            Intrinsics.checkNotNull(next);
            SerializedName serializedName = (SerializedName) next.getClass().getField(next.toString()).getAnnotation(SerializedName.class);
            if (serializedName != null) {
                linkedHashMap.put(next, new C1291690jbo(serializedName.value(), BasicType.STRING));
            } else {
                Field[] declaredFields = next.getClass().getDeclaredFields();
                Intrinsics.checkNotNullExpressionValue(declaredFields, "getDeclaredFields(...)");
                int length = declaredFields.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        Field field = declaredFields[i];
                        C1291720jbr c1291720jbr = BasicType.Companion;
                        String name = field.getType().getName();
                        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                        c1291720jbr.getClass();
                        for (BasicType basicType : BasicType.values()) {
                            if (Intrinsics.areEqual(basicType.getValue(), name)) {
                                field.setAccessible(true);
                                C1291720jbr c1291720jbr2 = BasicType.Companion;
                                String name2 = field.getType().getName();
                                Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                                c1291720jbr2.getClass();
                                for (BasicType basicType2 : BasicType.values()) {
                                    if (Intrinsics.areEqual(basicType2.getValue(), name2)) {
                                        int i2 = C1291700jbp.LIZ[basicType2.ordinal()];
                                        if (i2 != 1) {
                                            if (i2 != 2) {
                                                if (i2 != 3) {
                                                    if (i2 != 4) {
                                                        if (i2 == 5) {
                                                            objValueOf = Boolean.valueOf(field.getBoolean(next));
                                                        } else {
                                                            throw new NoWhenBranchMatchedException();
                                                        }
                                                    } else {
                                                        objValueOf = Double.valueOf(field.getDouble(next));
                                                    }
                                                } else {
                                                    objValueOf = Long.valueOf(field.getLong(next));
                                                }
                                            } else {
                                                objValueOf = field.get(next);
                                                Intrinsics.checkNotNull(objValueOf, "null cannot be cast to non-null type kotlin.String");
                                            }
                                        } else {
                                            objValueOf = Integer.valueOf(field.getInt(next));
                                        }
                                        linkedHashMap.put(next, new C1291690jbo(objValueOf, basicType2));
                                    }
                                }
                                throw new NoSuchElementException("Array contains no element matching the predicate.");
                            }
                        }
                        i++;
                    } else {
                        linkedHashMap.put(next, new C1291690jbo(next.toString(), BasicType.STRING));
                        break;
                    }
                }
            }
        }
        return new TypeAdapter<T>() { // from class: com.ss.android.ugc.aweme.im.bullet.bean.EnumTypeAdapterFactory.create.3
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read */
            public final T com_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___(JsonReader reader) {
                Intrinsics.checkNotNullParameter(reader, "reader");
                T t2 = null;
                if (reader.peek() == JsonToken.NULL) {
                    reader.nextNull();
                    return null;
                }
                String strNextString = reader.nextString();
                for (Map.Entry<T, C1291690jbo> entry : linkedHashMap.entrySet()) {
                    T key = entry.getKey();
                    if (Intrinsics.areEqual(entry.getValue().LIZ.toString(), strNextString)) {
                        t2 = key;
                    }
                }
                return t2;
            }

            @Override // com.google.gson.TypeAdapter
            public final void write(JsonWriter out, T t2) throws IOException {
                BasicType basicType3;
                int i3;
                Intrinsics.checkNotNullParameter(out, "out");
                if (t2 == null) {
                    out.nullValue();
                    return;
                }
                C1291690jbo c1291690jbo = linkedHashMap.get(t2);
                if (c1291690jbo != null && (basicType3 = c1291690jbo.LIZIZ) != null && (i3 = C1291710jbq.LIZ[basicType3.ordinal()]) != -1) {
                    if (i3 != 1) {
                        if (i3 != 2) {
                            if (i3 != 3) {
                                if (i3 != 4) {
                                    if (i3 == 5) {
                                        Object obj2 = c1291690jbo.LIZ;
                                        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Boolean");
                                        out.value(((Boolean) obj2).booleanValue());
                                        return;
                                    }
                                    throw new NoWhenBranchMatchedException();
                                }
                                Object obj3 = c1291690jbo.LIZ;
                                Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Double");
                                out.value(((Double) obj3).doubleValue());
                                return;
                            }
                            Object obj4 = c1291690jbo.LIZ;
                            Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.Long");
                            out.value(((Long) obj4).longValue());
                            return;
                        }
                        Object obj5 = c1291690jbo.LIZ;
                        Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type kotlin.String");
                        out.value((String) obj5);
                        return;
                    }
                    Object obj6 = c1291690jbo.LIZ;
                    Intrinsics.checkNotNull(obj6, "null cannot be cast to non-null type kotlin.Int");
                    out.value((Number) obj6);
                    return;
                }
                InterfaceC1750510vXq logger = PlatformAbility.LIZIZ.getLogger();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("valueType=");
                sb.append(c1291690jbo);
                logger.log(new NullPointerException(StringBuilderCache.release(sb)).toString());
            }
        };
    }
}
