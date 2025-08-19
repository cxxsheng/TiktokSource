package com.bytedance.android.shopping.abscontainer.arch.core.data;

import X.C02MT;
import X.C0DZ4;
import com.bytedance.android.ec.yata.common.protocol.data.DownLinkData;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.Transient;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes.dex */
public final class ResponseExtraFieldsDeserializer implements JsonDeserializer<C02MT> {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new Function0<Set<? extends String>>() { // from class: com.bytedance.android.shopping.abscontainer.arch.core.data.ResponseExtraFieldsDeserializer$explicitFieldNamesCache$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Set<? extends String> invoke() {
            String name;
            this.this$0.getClass();
            Field[] declaredFields = C02MT.class.getDeclaredFields();
            Intrinsics.checkNotNullExpressionValue(declaredFields, "getDeclaredFields(...)");
            ArrayList arrayList = new ArrayList();
            for (Field field : declaredFields) {
                if (!Modifier.isPublic(field.getModifiers())) {
                    arrayList.add(field);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (!((Field) next).isAnnotationPresent(Transient.class)) {
                    arrayList2.add(next);
                }
            }
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                Field field2 = (Field) it2.next();
                SerializedName serializedName = (SerializedName) field2.getAnnotation(SerializedName.class);
                if (serializedName == null || (name = serializedName.value()) == null) {
                    name = field2.getName();
                }
                arrayList3.add(name);
            }
            return CollectionsKt___CollectionsKt.toSet(arrayList3);
        }
    });

    public static Object LIZJ(String str) {
        long jLongValue;
        Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str);
        if (longOrNull != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = (long) Double.parseDouble(str);
        }
        if (jLongValue <= 2147483647L && jLongValue >= -2147483648L) {
            return Integer.valueOf((int) jLongValue);
        }
        return Long.valueOf(jLongValue);
    }

    public static Object LIZLLL(String str) {
        if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) ".", false, 2, (Object) null)) {
            if (StringsKt__StringsJVMKt.endsWith$default(str, ".0", false, 2, null)) {
                return LIZJ(str);
            }
            return Double.valueOf(Double.parseDouble(str));
        }
        return LIZJ(str);
    }

    public static void LIZ(List list) {
        Object objLIZLLL;
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            if (obj instanceof Double) {
                String strLJIILL = C0DZ4.LJIILL(obj);
                if (strLJIILL != null && (objLIZLLL = LIZLLL(strLJIILL)) != null) {
                    obj = objLIZLLL;
                }
                list.set(i, obj);
            } else if (obj instanceof Map) {
                LIZIZ(TypeIntrinsics.asMutableMap(obj));
            } else if (obj instanceof List) {
                LIZ(TypeIntrinsics.asMutableList(obj));
            }
            i = i2;
        }
    }

    public static void LIZIZ(Map map) {
        Object objLIZLLL;
        for (Object obj : map.keySet()) {
            Object obj2 = map.get(obj);
            if (obj2 instanceof Double) {
                String strLJIILL = C0DZ4.LJIILL(obj2);
                if (strLJIILL != null && (objLIZLLL = LIZLLL(strLJIILL)) != null) {
                    obj2 = objLIZLLL;
                }
                map.put(obj, obj2);
            } else if (obj2 instanceof Map) {
                LIZIZ(TypeIntrinsics.asMutableMap(obj2));
            } else if (obj2 instanceof List) {
                LIZ(TypeIntrinsics.asMutableList(obj2));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.gson.JsonDeserializer
    public final C02MT deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(typeOfT, "typeOfT");
        Intrinsics.checkNotNullParameter(context, "context");
        C02MT c02mt = new C02MT(null);
        Set<Map.Entry<String, JsonElement>> setEntrySet = json.getAsJsonObject().entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "entrySet(...)");
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Intrinsics.checkNotNull(entry);
            Object key = entry.getKey();
            JsonElement jsonElement = (JsonElement) entry.getValue();
            if (Intrinsics.areEqual(key, "yata_data")) {
                c02mt.LJFF((DownLinkData) context.deserialize(jsonElement, DownLinkData.class));
            } else if (Intrinsics.areEqual(key, "status_code")) {
                c02mt.LIZJ((Integer) context.deserialize(jsonElement, Integer.TYPE));
            } else if (Intrinsics.areEqual(key, "status_msg")) {
                c02mt.LIZLLL((String) context.deserialize(jsonElement, String.class));
            } else if (!((Set) this.LIZ.getValue()).contains(key)) {
                if (jsonElement.isJsonPrimitive() && jsonElement.getAsJsonPrimitive().isNumber()) {
                    Map<String, Object> map = c02mt.LIZLLL;
                    String asString = jsonElement.getAsString();
                    Intrinsics.checkNotNullExpressionValue(asString, "getAsString(...)");
                    map.put(key, LIZLLL(asString));
                } else if (jsonElement.isJsonObject()) {
                    Object objDeserialize = context.deserialize(jsonElement, new TypeToken<Map<String, Object>>() { // from class: X.01l7
                    }.getType());
                    Intrinsics.checkNotNullExpressionValue(objDeserialize, "deserialize(...)");
                    Map map2 = (Map) objDeserialize;
                    LIZIZ(map2);
                    c02mt.LIZLLL.put(key, map2);
                } else if (jsonElement.isJsonArray()) {
                    Object objDeserialize2 = context.deserialize(jsonElement, new TypeToken<List<? extends Object>>() { // from class: X.01l6
                    }.getType());
                    Intrinsics.checkNotNullExpressionValue(objDeserialize2, "deserialize(...)");
                    List list = (List) objDeserialize2;
                    LIZ(list);
                    c02mt.LIZLLL.put(key, list);
                } else {
                    c02mt.LIZLLL.put(key, context.deserialize(jsonElement, Object.class));
                }
            }
        }
        return c02mt;
    }
}
