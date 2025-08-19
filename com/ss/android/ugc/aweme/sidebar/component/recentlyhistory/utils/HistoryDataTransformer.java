package com.ss.android.ugc.aweme.sidebar.component.recentlyhistory.utils;

import X.C831100WcD;
import X.C831110WcE;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class HistoryDataTransformer {
    public static ArrayList<Aweme> LIZIZ;
    public static final JsonDeserializer<C831100WcD> LIZLLL;
    public static final Gson LJ;
    public static final Map<Integer, Class<?>> LIZ = MapsKt__MapsKt.mapOf(TuplesKt.to(Integer.valueOf(HistoryCardDataType.AWEME.getValue()), Aweme.class), TuplesKt.to(Integer.valueOf(HistoryCardDataType.LONG_VIDEO.getValue()), C831110WcE.class));
    public static final ArrayList<String> LIZJ = new ArrayList<>();

    static {
        JsonDeserializer jsonDeserializer = new JsonDeserializer() { // from class: com.ss.android.ugc.aweme.sidebar.component.recentlyhistory.utils.HistoryDataTransformer$mDeserializer$1
            @Override // com.google.gson.JsonDeserializer
            public final Object deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
                int asInt;
                JsonElement jsonElement2;
                JsonElement jsonElement3;
                JsonObject asJsonObject = jsonElement.getAsJsonObject();
                if (asJsonObject != null && (jsonElement3 = asJsonObject.get("data_type")) != null) {
                    asInt = jsonElement3.getAsInt();
                } else {
                    asInt = -1;
                }
                Object objFromJson = null;
                if (asJsonObject != null && (jsonElement2 = asJsonObject.get("card_data")) != null) {
                    Map<Integer, Class<?>> map = HistoryDataTransformer.LIZ;
                    if (map.containsKey(Integer.valueOf(asInt))) {
                        Class<?> cls = map.get(Integer.valueOf(asInt));
                        if (cls != null) {
                            objFromJson = GsonProtectorUtils.fromJson(GsonUtil.getGson(), jsonElement2, (Class<Object>) cls);
                        }
                        return new C831100WcD(asInt, objFromJson);
                    }
                }
                ALog.e("HistoryDataTransformer", "deserializer error");
                return new C831100WcD(asInt, null);
            }
        };
        LIZLLL = jsonDeserializer;
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.registerTypeAdapter(C831100WcD.class, jsonDeserializer);
        Gson gsonCreate = gsonBuilder.create();
        Intrinsics.checkNotNullExpressionValue(gsonCreate, "create(...)");
        LJ = gsonCreate;
    }

    public static void LIZ(ArrayList awemeList) {
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
        LIZIZ = awemeList;
        LIZJ.clear();
        Iterator it = awemeList.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            ArrayList<String> arrayList = LIZJ;
            String aid = ((Aweme) next).getAid();
            if (aid == null) {
                aid = "";
            }
            arrayList.add(aid);
        }
    }
}
