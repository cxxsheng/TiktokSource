package com.oplus.pantanal.seedling.convertor;

import X.C2214691BfM;
import com.oplus.pantanal.seedling.bean.SeedlingCard;
import com.oplus.pantanal.seedling.bean.SeedlingCardSizeEnum;
import com.oplus.pantanal.seedling.bean.SeedlingHostEnum;
import com.oplus.pantanal.seedling.bean.SeedlingSubscribeTypeEnum;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class JsonToSeedlingCardConvertor implements IConvertor<JSONObject, SeedlingCard> {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    @Override // com.oplus.pantanal.seedling.convertor.IConvertor
    public JSONObject from(SeedlingCard data) throws JSONException {
        Intrinsics.checkNotNullParameter(data, "data");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("service_id", data.getServiceId());
        jSONObject.put("cardType", data.getCardId());
        jSONObject.put("cardId", data.getCardIndex());
        jSONObject.put("hostId", data.getHostId$seedling_support_liteRelease());
        jSONObject.put("seedling_entrance", data.getHost().getHostId());
        jSONObject.put("card_create_type", data.getSubscribeType().getTypeCode());
        jSONObject.put("card_size", data.getSize().getSizeCode());
        jSONObject.put("page_id", data.getPageId());
        jSONObject.put("upk_version_code", data.getUpkVersionCode());
        return jSONObject;
    }

    @Override // com.oplus.pantanal.seedling.convertor.IConvertor
    public SeedlingCard to(JSONObject data) throws JSONException {
        Intrinsics.checkNotNullParameter(data, "data");
        String serviceId = data.optString("service_id");
        int iOptInt = data.optInt("cardType");
        int iOptInt2 = data.optInt("cardId");
        int iOptInt3 = data.optInt("hostId");
        int iOptInt4 = data.optInt("card_create_type");
        int iOptInt5 = data.optInt("card_size");
        int iOptInt6 = data.optInt("seedling_entrance");
        String pageId = data.optString("page_id");
        long jOptLong = data.optLong("upk_version_code");
        String serviceInstanceId = data.optString("service_instance_id");
        Intrinsics.checkNotNullExpressionValue(serviceId, "serviceId");
        SeedlingHostEnum seedlingHostEnumCreate = SeedlingHostEnum.Companion.create(iOptInt6);
        SeedlingSubscribeTypeEnum seedlingSubscribeTypeEnumCreate = SeedlingSubscribeTypeEnum.Companion.create(iOptInt4);
        SeedlingCardSizeEnum seedlingCardSizeEnumCreate = SeedlingCardSizeEnum.Companion.create(iOptInt5);
        Intrinsics.checkNotNullExpressionValue(pageId, "pageId");
        SeedlingCard seedlingCard = new SeedlingCard(serviceId, iOptInt, iOptInt2, iOptInt3, seedlingHostEnumCreate, seedlingSubscribeTypeEnumCreate, seedlingCardSizeEnumCreate, pageId, jOptLong);
        Intrinsics.checkNotNullExpressionValue(serviceInstanceId, "serviceInstanceId");
        seedlingCard.setServiceInstanceId(serviceInstanceId);
        C2214691BfM.LJFF(seedlingCard.getExtraData(), data, "SecondTermTraceContext");
        return seedlingCard;
    }
}
