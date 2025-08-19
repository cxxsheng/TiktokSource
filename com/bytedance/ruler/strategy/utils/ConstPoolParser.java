package com.bytedance.ruler.strategy.utils;

import X.C02AQ;
import X.C716302kA;
import X.C716602kD;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ruler.model.RuleModel;
import com.bytedance.ruler.strategy.store.StrategyStore;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes.dex */
public final class ConstPoolParser {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [T, com.google.gson.JsonElement] */
    public static void LIZ(JsonObject jsonObject) {
        String asString;
        Set<Map.Entry<String, JsonElement>> setEntrySet = jsonObject.entrySet();
        if (setEntrySet != null) {
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                try {
                    String name = (String) entry.getKey();
                    Object value = entry.getValue();
                    Intrinsics.checkExpressionValueIsNotNull(value, "it.value");
                    JsonObject asJsonObject = ((JsonElement) value).getAsJsonObject();
                    JsonElement jsonElement = asJsonObject.get("type");
                    if (jsonElement != null) {
                        asString = jsonElement.getAsString();
                    } else {
                        asString = null;
                    }
                    final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    objectRef.element = asJsonObject.get("value");
                    if (asString != null) {
                        int iHashCode = asString.hashCode();
                        if (iHashCode != -891985903) {
                            if (iHashCode != 315522569) {
                                if (iHashCode == 406856875 && asString.equals("string_array") && (((JsonElement) objectRef.element) instanceof JsonArray)) {
                                    Intrinsics.checkExpressionValueIsNotNull(name, "name");
                                    C02AQ.LIZIZ(new C716602kD(name, new Function0<ArrayList<?>>() { // from class: com.bytedance.ruler.strategy.utils.ConstPoolParser$parseConstPool$1$1$1
                                        {
                                            super(0);
                                        }

                                        /* JADX WARN: Multi-variable type inference failed */
                                        @Override // kotlin.jvm.functions.Function0
                                        public /* bridge */ /* synthetic */ ArrayList<?> invoke() {
                                            List<RuleModel> list = StrategyStore.LIZ;
                                            Object objFromJson = GsonProtectorUtils.fromJson(StrategyStore.LJI, (JsonElement) objectRef.element, new TypeToken<List<? extends String>>() { // from class: X.01mD
                                            }.getType());
                                            Intrinsics.checkExpressionValueIsNotNull(objFromJson, "StrategyStore.gson.fromJ…                        )");
                                            return (ArrayList) objFromJson;
                                        }
                                    }));
                                }
                            } else if (asString.equals("int_array") && (((JsonElement) objectRef.element) instanceof JsonArray)) {
                                Intrinsics.checkExpressionValueIsNotNull(name, "name");
                                C02AQ.LIZIZ(new C716602kD(name, new Function0<ArrayList<?>>() { // from class: com.bytedance.ruler.strategy.utils.ConstPoolParser$parseConstPool$1$1$3
                                    {
                                        super(0);
                                    }

                                    /* JADX WARN: Multi-variable type inference failed */
                                    @Override // kotlin.jvm.functions.Function0
                                    public /* bridge */ /* synthetic */ ArrayList<?> invoke() {
                                        List<RuleModel> list = StrategyStore.LIZ;
                                        Object objFromJson = GsonProtectorUtils.fromJson(StrategyStore.LJI, (JsonElement) objectRef.element, new TypeToken<List<? extends Integer>>() { // from class: X.01mE
                                        }.getType());
                                        Intrinsics.checkExpressionValueIsNotNull(objFromJson, "StrategyStore.gson.fromJ…                        )");
                                        return (ArrayList) objFromJson;
                                    }
                                }));
                            }
                        } else if (asString.equals("string") && (((JsonElement) objectRef.element) instanceof JsonPrimitive)) {
                            Intrinsics.checkExpressionValueIsNotNull(name, "name");
                            C02AQ.LIZIZ(new C716602kD(name, new Function0<String>() { // from class: com.bytedance.ruler.strategy.utils.ConstPoolParser$parseConstPool$1$1$2
                                {
                                    super(0);
                                }

                                /* JADX WARN: Multi-variable type inference failed */
                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ String invoke() {
                                    JsonElement jsonElement2 = (JsonElement) objectRef.element;
                                    if (jsonElement2 != null) {
                                        String asString2 = jsonElement2.getAsString();
                                        Intrinsics.checkExpressionValueIsNotNull(asString2, "(valueValue as JsonPrimitive).asString");
                                        return asString2;
                                    }
                                    throw new TypeCastException("null cannot be cast to non-null type com.google.gson.JsonPrimitive");
                                }
                            }));
                        }
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.rul3.str.ut.ConstPoolParser", "parseConstPool", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        }
    }

    public static void LIZIZ(JsonObject jsonObject) {
        Collection arrayList;
        Collection arrayList2;
        Set<Map.Entry<String, JsonElement>> setEntrySet = jsonObject.entrySet();
        if (setEntrySet != null) {
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                try {
                    Object value = entry.getValue();
                    Intrinsics.checkExpressionValueIsNotNull(value, "entry.value");
                    JsonElement valueObj = ((JsonElement) value).getAsJsonObject().get("value");
                    Object value2 = entry.getValue();
                    Intrinsics.checkExpressionValueIsNotNull(value2, "entry.value");
                    JsonElement jsonElement = ((JsonElement) value2).getAsJsonObject().get("type");
                    Intrinsics.checkExpressionValueIsNotNull(jsonElement, "entry.value.asJsonObject…ract.Key.CONST_POOL_TYPE)");
                    String asString = jsonElement.getAsString();
                    if (asString != null) {
                        int iHashCode = asString.hashCode();
                        if (iHashCode != -891985903) {
                            if (iHashCode != 315522569) {
                                if (iHashCode == 406856875 && asString.equals("string_array")) {
                                    Intrinsics.checkExpressionValueIsNotNull(valueObj, "valueObj");
                                    JsonArray asJsonArray = valueObj.getAsJsonArray();
                                    if (asJsonArray.size() > 32) {
                                        arrayList2 = new TreeSet();
                                    } else {
                                        arrayList2 = new ArrayList();
                                    }
                                    Iterator<JsonElement> it2 = asJsonArray.iterator();
                                    while (it2.hasNext()) {
                                        JsonElement it3 = it2.next();
                                        Intrinsics.checkExpressionValueIsNotNull(it3, "it");
                                        String asString2 = it3.getAsString();
                                        Intrinsics.checkExpressionValueIsNotNull(asString2, "it.asString");
                                        arrayList2.add(asString2);
                                    }
                                    Object key = entry.getKey();
                                    Intrinsics.checkExpressionValueIsNotNull(key, "entry.key");
                                    C02AQ.LIZIZ(new C716302kA(arrayList2, (String) key));
                                }
                            } else if (asString.equals("int_array")) {
                                Intrinsics.checkExpressionValueIsNotNull(valueObj, "valueObj");
                                JsonArray asJsonArray2 = valueObj.getAsJsonArray();
                                if (asJsonArray2.size() > 32) {
                                    arrayList = new TreeSet();
                                } else {
                                    arrayList = new ArrayList();
                                }
                                Iterator<JsonElement> it4 = asJsonArray2.iterator();
                                while (it4.hasNext()) {
                                    JsonElement it5 = it4.next();
                                    Intrinsics.checkExpressionValueIsNotNull(it5, "it");
                                    arrayList.add(Integer.valueOf(it5.getAsInt()));
                                }
                                Object key2 = entry.getKey();
                                Intrinsics.checkExpressionValueIsNotNull(key2, "entry.key");
                                C02AQ.LIZIZ(new C716302kA(arrayList, (String) key2));
                            }
                        } else if (asString.equals("string")) {
                            Object key3 = entry.getKey();
                            Intrinsics.checkExpressionValueIsNotNull(key3, "entry.key");
                            Intrinsics.checkExpressionValueIsNotNull(valueObj, "valueObj");
                            String asString3 = valueObj.getAsString();
                            Intrinsics.checkExpressionValueIsNotNull(asString3, "valueObj.asString");
                            C02AQ.LIZIZ(new C716302kA(asString3, (String) key3));
                        }
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.rul3.str.ut.ConstPoolParser", "parseConstPoolV2", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        }
    }
}
