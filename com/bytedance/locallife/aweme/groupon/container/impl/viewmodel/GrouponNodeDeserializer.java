package com.bytedance.locallife.aweme.groupon.container.impl.viewmodel;

import X.C021T;
import X.C970840bGJ;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardSubType;
import com.bytedance.locallife.aweme.groupon.container.impl.model.GrouponNodeSubtype;
import com.bytedance.locallife.aweme.groupon.container.impl.model.ditoprotocol.GrouponNode;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.GrouponFeedUsingSaasExperiment;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.lang.reflect.Type;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class GrouponNodeDeserializer implements JsonDeserializer<GrouponNode> {
    public static final /* synthetic */ int LIZJ = 0;
    public final NearbyPageType LIZ;
    public final Gson LIZIZ;

    public GrouponNodeDeserializer(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = pageType;
        this.LIZIZ = C021T.LIZIZ();
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [com.bytedance.locallife.aweme.groupon.container.impl.model.ditoprotocol.GrouponNode, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v4, types: [com.bytedance.locallife.aweme.groupon.container.impl.model.ditoprotocol.GrouponNode, java.lang.Object] */
    @Override // com.google.gson.JsonDeserializer
    public final GrouponNode deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) {
        String asString;
        JsonObject asJsonObject;
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(typeOfT, "typeOfT");
        Intrinsics.checkNotNullParameter(context, "context");
        JsonObject asJsonObject2 = json.getAsJsonObject();
        if (asJsonObject2 == null) {
            ?? FromJson = GsonProtectorUtils.fromJson(this.LIZIZ, json, (Class<??>) GrouponNode.class);
            Intrinsics.checkNotNullExpressionValue(FromJson, "fromJson(...)");
            return FromJson;
        }
        JsonElement jsonElement = asJsonObject2.get("subType");
        String asString2 = null;
        if (jsonElement != null) {
            asString = jsonElement.getAsString();
        } else {
            asString = null;
        }
        JsonElement jsonElement2 = asJsonObject2.get("type");
        if (jsonElement2 != null) {
            asString2 = jsonElement2.getAsString();
        }
        JsonElement jsonElement3 = asJsonObject2.get("data");
        if (jsonElement3 != null && (asJsonObject = jsonElement3.getAsJsonObject()) != null && Intrinsics.areEqual(asString2, "component") && (CollectionsKt___CollectionsKt.contains(GrouponNodeSubtype.LIZ(), asString) || Intrinsics.areEqual(asString, NearbyC2CardSubType.FeedTabType.getSubType()))) {
            Gson gson = this.LIZIZ;
            JsonObject jsonObject = new JsonObject();
            for (Map.Entry<String, JsonElement> entry : asJsonObject2.entrySet()) {
                Intrinsics.checkNotNull(entry);
                String key = entry.getKey();
                JsonElement value = entry.getValue();
                if (!Intrinsics.areEqual(key, "data")) {
                    jsonObject.add(key, value);
                }
            }
            GrouponNode grouponNode = (GrouponNode) GsonProtectorUtils.fromJson(gson, (JsonElement) jsonObject, GrouponNode.class);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, JsonElement> entry2 : asJsonObject.entrySet()) {
                Intrinsics.checkNotNull(entry2);
                String key2 = entry2.getKey();
                JsonElement value2 = entry2.getValue();
                if (Intrinsics.areEqual(key2, "aweme_info")) {
                    linkedHashMap.put(key2, value2.toString());
                } else {
                    if (Intrinsics.areEqual(asString, NearbyC2CardSubType.FeedTabType.getSubType()) && Intrinsics.areEqual(key2, "dito_data")) {
                        C970840bGJ c970840bGJ = GrouponFeedUsingSaasExperiment.LIZ;
                        if (GrouponFeedUsingSaasExperiment.LIZ(this.LIZ)) {
                            linkedHashMap.put(key2, value2.toString());
                        }
                    }
                    linkedHashMap.put(key2, GsonProtectorUtils.fromJson(this.LIZIZ, value2, Object.class));
                }
            }
            grouponNode.LJIIIZ(linkedHashMap);
            Intrinsics.checkNotNull(grouponNode);
            return grouponNode;
        }
        ?? FromJson2 = GsonProtectorUtils.fromJson(this.LIZIZ, json, (Class<??>) GrouponNode.class);
        Intrinsics.checkNotNull(FromJson2);
        return FromJson2;
    }
}
