package com.bytedance.ruler.strategy.utils;

import X.C025X;
import X.C02AQ;
import X.C0HJB;
import X.C1F1H;
import X.C1F1J;
import X.C719202kd;
import X.C719502kg;
import X.C721202kx;
import X.C722602lB;
import X.InterfaceC719102kc;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.express.command.Instruction;
import com.bytedance.express.command.Primitive;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ruler.model.RuleModel;
import com.bytedance.ruler.quick.QuickAnalyzer;
import com.bytedance.ruler.utils.AsyncExecutorKt;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.NotImplementedError;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes.dex */
public final class RuleParseUtil {
    public static final Gson LIZ = new Gson();
    public static final QuickAnalyzer LIZIZ = new QuickAnalyzer();
    public static final ArrayList<RuleModel> LIZJ = new ArrayList<>();

    public static List LIZJ(JsonElement jsonElement) {
        if (jsonElement != null && jsonElement.isJsonArray()) {
            ArrayList arrayList = new ArrayList();
            JsonArray asJsonArray = jsonElement.getAsJsonArray();
            Intrinsics.checkExpressionValueIsNotNull(asJsonArray, "element.asJsonArray");
            Iterator<JsonElement> it = asJsonArray.iterator();
            while (it.hasNext()) {
                JsonElement it2 = it.next();
                Intrinsics.checkExpressionValueIsNotNull(it2, "it");
                RuleModel ruleModelLIZIZ = LIZIZ(it2.getAsJsonObject());
                if (ruleModelLIZIZ != null) {
                    arrayList.add(ruleModelLIZIZ);
                }
            }
            return arrayList;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static JsonElement LIZ(JsonElement jsonElement) {
        JsonPrimitive asJsonPrimitive;
        Object value;
        JsonArray jsonArray = null;
        if (jsonElement == 0) {
            return null;
        }
        if (!(jsonElement instanceof JsonNull) && !jsonElement.isJsonPrimitive()) {
            if (jsonElement instanceof JsonObject) {
                JsonObject jsonObject = new JsonObject();
                Set<Map.Entry<String, JsonElement>> setEntrySet = ((JsonObject) jsonElement).entrySet();
                Intrinsics.checkExpressionValueIsNotNull(setEntrySet, "conf.entrySet()");
                Iterator<T> it = setEntrySet.iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    String str = (String) entry.getKey();
                    JsonElement jsonElement2 = (JsonElement) entry.getValue();
                    if (jsonElement2 != null && jsonElement2.isJsonPrimitive() && (asJsonPrimitive = jsonElement2.getAsJsonPrimitive()) != null && asJsonPrimitive.isString()) {
                        String valueString = jsonElement2.getAsString();
                        Intrinsics.checkExpressionValueIsNotNull(valueString, "valueString");
                        if (StringsKt__StringsJVMKt.startsWith$default(valueString, "$", false, 2, null)) {
                            String strSubstring = valueString.substring(1, valueString.length());
                            Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                            C025X<?> c025xLIZ = C02AQ.LIZ(strSubstring);
                            if (c025xLIZ != null && (value = c025xLIZ.getValue()) != null) {
                                jsonObject.add(str, GsonProtectorUtils.toJsonTree(LIZ, value));
                            }
                        }
                    }
                    jsonObject.add(str, LIZ(jsonElement2));
                }
                return jsonObject;
            }
            if (jsonElement instanceof JsonArray) {
                jsonArray = new JsonArray();
                Iterator it2 = ((Iterable) jsonElement).iterator();
                while (it2.hasNext()) {
                    jsonArray.add(LIZ((JsonElement) it2.next()));
                }
            }
            return jsonArray;
        }
        return jsonElement;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.util.List<java.lang.String>] */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.util.ArrayList] */
    public static RuleModel LIZIZ(JsonElement jsonElement) {
        JsonObject asJsonObject;
        String asString;
        String asString2;
        ArrayList arrayList;
        int asInt;
        ArrayList arrayList2;
        ?? EmptyList;
        int asInt2;
        int asInt3;
        long asLong;
        Object objValueOf;
        if (jsonElement != null && jsonElement.isJsonObject() && (asJsonObject = jsonElement.getAsJsonObject()) != null) {
            JsonElement jsonElement2 = asJsonObject.get(MiPushMessage.KEY_TITLE);
            if (jsonElement2 != null) {
                asString = jsonElement2.getAsString();
            } else {
                asString = null;
            }
            JsonElement jsonElement3 = asJsonObject.get("conf");
            JsonElement jsonElement4 = asJsonObject.get("cel");
            if (jsonElement4 != null) {
                asString2 = jsonElement4.getAsString();
            } else {
                asString2 = null;
            }
            List listLIZJ = LIZJ(asJsonObject.get("children"));
            JsonElement jsonElement5 = asJsonObject.get("il");
            String str = "";
            if (C721202kx.LJIILL && jsonElement5 != null && jsonElement5.isJsonArray()) {
                arrayList = new ArrayList();
                JsonArray asJsonArray = jsonElement5.getAsJsonArray();
                Intrinsics.checkExpressionValueIsNotNull(asJsonArray, "element.asJsonArray");
                Iterator<JsonElement> it = asJsonArray.iterator();
                while (it.hasNext()) {
                    JsonElement it2 = it.next();
                    Intrinsics.checkExpressionValueIsNotNull(it2, "it");
                    JsonObject asJsonObject2 = it2.getAsJsonObject();
                    JsonElement jsonElement6 = asJsonObject2.get("i");
                    Intrinsics.checkExpressionValueIsNotNull(jsonElement6, "obj.get(\"i\")");
                    Primitive primitiveLIZ = C1F1J.LIZ((jsonElement6.getAsInt() << 18) >> 28);
                    JsonElement vObj = asJsonObject2.get("v");
                    switch (C1F1H.LIZ[primitiveLIZ.ordinal()]) {
                        case 2:
                            Intrinsics.checkExpressionValueIsNotNull(vObj, "vObj");
                            objValueOf = Boolean.valueOf(vObj.getAsBoolean());
                            break;
                        case 3:
                            Intrinsics.checkExpressionValueIsNotNull(vObj, "vObj");
                            objValueOf = Integer.valueOf(vObj.getAsInt());
                            break;
                        case 4:
                            Intrinsics.checkExpressionValueIsNotNull(vObj, "vObj");
                            objValueOf = Long.valueOf(vObj.getAsLong());
                            break;
                        case 5:
                            Intrinsics.checkExpressionValueIsNotNull(vObj, "vObj");
                            objValueOf = Float.valueOf(vObj.getAsFloat());
                            break;
                        case 6:
                            Intrinsics.checkExpressionValueIsNotNull(vObj, "vObj");
                            objValueOf = Double.valueOf(vObj.getAsDouble());
                            break;
                        case 7:
                            Intrinsics.checkExpressionValueIsNotNull(vObj, "vObj");
                            objValueOf = vObj.getAsString();
                            break;
                        case 8:
                            Intrinsics.checkExpressionValueIsNotNull(vObj, "vObj");
                            objValueOf = Character.valueOf(vObj.getAsCharacter());
                            break;
                        case 9:
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("An operation is not implemented: ");
                            sb.append("");
                            throw new NotImplementedError(StringBuilderCache.release(sb));
                        default:
                            objValueOf = "null";
                            break;
                    }
                    JsonElement jsonElement7 = asJsonObject2.get("i");
                    Intrinsics.checkExpressionValueIsNotNull(jsonElement7, "obj.get(\"i\")");
                    int asInt4 = jsonElement7.getAsInt();
                    if (objValueOf != null) {
                        arrayList.add(new Instruction(asInt4, objValueOf));
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.Any");
                    }
                }
            } else {
                arrayList = null;
            }
            JsonElement jsonElement8 = asJsonObject.get("type");
            if (jsonElement8 != null) {
                asInt = jsonElement8.getAsInt();
            } else {
                asInt = 0;
            }
            final RuleModel ruleModel = new RuleModel(asString, listLIZJ, jsonElement3, asString2, asInt, arrayList, 8080);
            if (ruleModel.h == 2) {
                JsonElement jsonElement9 = asJsonObject.get("c_para");
                if (jsonElement9 != null && jsonElement9.isJsonArray()) {
                    EmptyList = new ArrayList();
                    JsonArray asJsonArray2 = jsonElement9.getAsJsonArray();
                    Intrinsics.checkExpressionValueIsNotNull(asJsonArray2, "element.asJsonArray");
                    Iterator<JsonElement> it3 = asJsonArray2.iterator();
                    while (it3.hasNext()) {
                        JsonElement it4 = it3.next();
                        Intrinsics.checkExpressionValueIsNotNull(it4, "it");
                        String asString3 = it4.getAsString();
                        Intrinsics.checkExpressionValueIsNotNull(asString3, "it.asString");
                        EmptyList.add(asString3);
                    }
                } else {
                    EmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                ruleModel.l = EmptyList;
                JsonElement jsonElement10 = asJsonObject.get("c_type");
                if (jsonElement10 != null) {
                    asInt2 = jsonElement10.getAsInt();
                } else {
                    asInt2 = 1;
                }
                ruleModel.f8108m = asInt2;
                JsonElement jsonElement11 = asJsonObject.get("c_limi");
                if (jsonElement11 != null) {
                    asInt3 = jsonElement11.getAsInt();
                } else {
                    asInt3 = 0;
                }
                ruleModel.n = asInt3;
                JsonElement jsonElement12 = asJsonObject.get("c_ival");
                if (jsonElement12 != null) {
                    asLong = jsonElement12.getAsLong();
                } else {
                    asLong = 0;
                }
                ruleModel.o = asLong;
            }
            LIZJ.add(ruleModel);
            if (C721202kx.LJIILL) {
                try {
                    List<Instruction> list = ruleModel.i;
                    if (list == null || list.isEmpty()) {
                        String strLIZ = ruleModel.LIZ();
                        if (strLIZ == null) {
                            strLIZ = "";
                        }
                        ruleModel.i = (List) ((ConcurrentHashMap) C719202kd.LIZ).get(strLIZ);
                    }
                    if (ruleModel.i != null && (!r0.isEmpty())) {
                        List<Instruction> list2 = ruleModel.i;
                        if (list2 != null) {
                            arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                            Iterator it5 = list2.iterator();
                            while (it5.hasNext()) {
                                arrayList2.add(C719502kg.LIZ((Instruction) it5.next(), C721202kx.LIZIZ().LIZ));
                            }
                        } else {
                            arrayList2 = null;
                        }
                        ruleModel.e = arrayList2;
                    } else {
                        List<? extends InterfaceC719102kc> listLJIIIZ = C721202kx.LJIIIZ(ruleModel);
                        ruleModel.e = listLJIIIZ;
                        if (listLJIIIZ != null) {
                            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIIIZ, 10));
                            Iterator<? extends InterfaceC719102kc> it6 = listLJIIIZ.iterator();
                            while (it6.hasNext()) {
                                arrayList3.add(it6.next().LIZIZ());
                            }
                            ruleModel.i = arrayList3;
                            String strLIZ2 = ruleModel.LIZ();
                            if (strLIZ2 == null) {
                                strLIZ2 = "";
                            }
                            List<Instruction> list3 = ruleModel.i;
                            if (list3 == null) {
                                Intrinsics.throwNpe();
                            }
                            ((ConcurrentHashMap) C719202kd.LIZ).put(strLIZ2, list3);
                        }
                    }
                    if (ruleModel.i != null && (!r0.isEmpty())) {
                        String strLIZ3 = ruleModel.LIZ();
                        if (strLIZ3 != null) {
                            str = strLIZ3;
                        }
                        List<Instruction> list4 = ruleModel.i;
                        if (list4 == null) {
                            Intrinsics.throwNpe();
                        }
                        ((ConcurrentHashMap) C719202kd.LIZ).put(str, list4);
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.rul3.str.ut.RuleParseUtil", "parseRuleModel", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            } else {
                C722602lB c722602lB = C721202kx.LIZIZ;
                if (c722602lB != null && c722602lB.LJIIJ) {
                    if (Intrinsics.areEqual(AsyncExecutorKt.LIZIZ.get(), Boolean.TRUE)) {
                        AsyncExecutorKt.LIZ(new Function0<Unit>() { // from class: com.bytedance.ruler.strategy.utils.RuleParseUtil$$special$$inlined$runInBackground$1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                C721202kx.LJIIIIZZ(ruleModel);
                                return Unit.INSTANCE;
                            }
                        });
                    } else {
                        TransmitHandler transmitHandler = C0HJB.LIZ;
                        C0HJB.LIZ(0L, new Function0<Unit>() { // from class: com.bytedance.ruler.strategy.utils.RuleParseUtil$$special$$inlined$runInBackground$2
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                C721202kx.LJIIIIZZ(ruleModel);
                                return Unit.INSTANCE;
                            }
                        });
                    }
                }
            }
            ruleModel.LJ(LIZ(ruleModel.LIZIZ()));
            return ruleModel;
        }
        return null;
    }
}
