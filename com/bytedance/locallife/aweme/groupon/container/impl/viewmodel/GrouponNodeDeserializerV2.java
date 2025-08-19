package com.bytedance.locallife.aweme.groupon.container.impl.viewmodel;

import X.C021T;
import X.C284450Aye;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.container.impl.model.ditoprotocol.GrouponNode;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2DitoDataDeserializerOptExp;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.lang.reflect.Type;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class GrouponNodeDeserializerV2 implements JsonDeserializer<GrouponNode> {
    public final NearbyPageType LIZ;
    public final Gson LIZIZ = C021T.LIZIZ();

    public GrouponNodeDeserializerV2(NearbyPageType nearbyPageType) {
        this.LIZ = nearbyPageType;
    }

    public static JsonObject LIZ(JsonElement jsonElement) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(jsonElement, "<this>");
        Object obj = null;
        try {
            if (jsonElement instanceof JsonObject) {
                objCreateFailure = ((JsonObject) jsonElement).getAsJsonObject();
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.con.im.vie1.GrouponNodeDeserializerV2", "asJsonObjectSafe", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (JsonObject) obj;
    }

    public final JsonObject LIZIZ(JsonObject jsonObject) {
        JsonObject jsonObject2 = new JsonObject();
        for (Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
            Intrinsics.checkNotNull(entry);
            String key = entry.getKey();
            JsonElement value = entry.getValue();
            if (!Intrinsics.areEqual(key, "data")) {
                jsonObject2.add(key, value);
            }
        }
        return jsonObject2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.gson.JsonDeserializer
    public final GrouponNode deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) {
        GrouponNode grouponNode;
        Object objCreateFailure;
        Object objCreateFailure2;
        C284450Aye c284450Aye;
        List<String> listLIZJ;
        GrouponNode grouponNode2;
        boolean z;
        GrouponNode grouponNode3;
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(typeOfT, "typeOfT");
        Intrinsics.checkNotNullParameter(context, "context");
        JsonObject jsonObjectLIZ = LIZ(json);
        GrouponNode grouponNode4 = null;
        if (jsonObjectLIZ == null) {
            try {
                GrouponNode grouponNode5 = (GrouponNode) this.LIZIZ.fromJson(json, GrouponNode.class);
                Result.m1866constructorimpl(grouponNode5);
                grouponNode = grouponNode5;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.con.im.vie1.GrouponNodeDeserializerV2", "des2", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure3 = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure3);
                grouponNode = objCreateFailure3;
            }
            if (!Result.m1872isFailureimpl(grouponNode)) {
                grouponNode4 = grouponNode;
            }
            if (grouponNode4 == null) {
                return new GrouponNode(null, null, "refresh", null, null, null, null, null, null, null);
            }
            return grouponNode4;
        }
        try {
            JsonElement jsonElement = jsonObjectLIZ.get("subType");
            if ((jsonElement instanceof JsonPrimitive) && ((JsonPrimitive) jsonElement).isString()) {
                objCreateFailure = ((JsonPrimitive) jsonElement).getAsString();
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.lo.aw.groupon.con.im.vie1.GrouponNodeDeserializerV2", "optstr", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        String str = (String) objCreateFailure;
        try {
            JsonElement jsonElement2 = jsonObjectLIZ.get("data");
            Intrinsics.checkNotNull(jsonElement2);
            objCreateFailure2 = LIZ(jsonElement2);
            Result.m1866constructorimpl(objCreateFailure2);
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.b.lo.aw.groupon.con.im.vie1.GrouponNodeDeserializerV2", "optJsonObject", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure2 = ResultKt.createFailure(th3);
            Result.m1866constructorimpl(objCreateFailure2);
        }
        if (Result.m1872isFailureimpl(objCreateFailure2)) {
            objCreateFailure2 = null;
        }
        C284450Aye c284450Aye2 = NearbyC2DitoDataDeserializerOptExp.LIZ;
        if (!NearbyC2DitoDataDeserializerOptExp.LIZ(this.LIZ)) {
            c284450Aye = null;
        } else {
            c284450Aye = (C284450Aye) NearbyC2DitoDataDeserializerOptExp.LIZIZ.getValue();
        }
        if (c284450Aye != null) {
            listLIZJ = c284450Aye.LIZJ();
        } else {
            listLIZJ = null;
        }
        if (objCreateFailure2 != null) {
            boolean z2 = false;
            if (str != null && str.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                if (listLIZJ == null || listLIZJ.isEmpty()) {
                    z2 = true;
                }
                if (!z2 && listLIZJ.contains(str)) {
                    try {
                        GrouponNode grouponNode6 = (GrouponNode) this.LIZIZ.fromJson((JsonElement) LIZIZ(jsonObjectLIZ), GrouponNode.class);
                        Result.m1866constructorimpl(grouponNode6);
                        grouponNode3 = grouponNode6;
                    } catch (Throwable th4) {
                        CatcherTrace.reportThrowable(th4, "c.b.lo.aw.groupon.con.im.vie1.GrouponNodeDeserializerV2", "des2", "java/lang/Throwable", ProfileManager.VERSION);
                        Object objCreateFailure4 = ResultKt.createFailure(th4);
                        Result.m1866constructorimpl(objCreateFailure4);
                        grouponNode3 = objCreateFailure4;
                    }
                    if (!Result.m1872isFailureimpl(grouponNode3)) {
                        grouponNode4 = grouponNode3;
                    }
                    GrouponNode grouponNode7 = grouponNode4;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("version", 2);
                    linkedHashMap.put("card_rawdata", objCreateFailure2);
                    if (grouponNode7 != null) {
                        grouponNode7.LJIIIZ(linkedHashMap);
                    }
                    if (grouponNode7 == null) {
                        return new GrouponNode(null, null, "refresh", null, null, null, null, null, null, null);
                    }
                    return grouponNode7;
                }
            }
        }
        try {
            GrouponNode grouponNode8 = (GrouponNode) this.LIZIZ.fromJson(json, GrouponNode.class);
            Result.m1866constructorimpl(grouponNode8);
            grouponNode2 = grouponNode8;
        } catch (Throwable th5) {
            CatcherTrace.reportThrowable(th5, "c.b.lo.aw.groupon.con.im.vie1.GrouponNodeDeserializerV2", "des2", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure5 = ResultKt.createFailure(th5);
            Result.m1866constructorimpl(objCreateFailure5);
            grouponNode2 = objCreateFailure5;
        }
        if (!Result.m1872isFailureimpl(grouponNode2)) {
            grouponNode4 = grouponNode2;
        }
        if (grouponNode4 == null) {
            return new GrouponNode(null, null, "refresh", null, null, null, null, null, null, null);
        }
        return grouponNode4;
    }
}
