package com.bytedance.android.shopping.sku.params.schema;

import X.C599702Fk;
import android.net.Uri;
import android.os.SystemClock;
import com.bytedance.android.ec.model.sku.SkuSchemaModel;
import com.bytedance.android.shopping.sku.common.utils.SkuCommonLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class SkuSchemaParams extends SkuSchemaModel implements Serializable {

    @SerializedName("product_info")
    public final SkuProductInfo productInfo = new SkuProductInfo();

    @SerializedName("biz_context")
    public final SkuBizContext bizContext = new SkuBizContext();

    @SerializedName("user_info")
    public final SkuUserInfo userInfo = new SkuUserInfo();

    @SerializedName("client_params")
    public final SkuClientParams clientParams = new SkuClientParams();

    @SerializedName("chain_info")
    public final SkuChainInfo chainInfo = new SkuChainInfo();

    @SerializedName("custom_params")
    public final SkuCustomParams customParams = new SkuCustomParams();

    @SerializedName("pass_through")
    public final SkuPassThrough passThrough = new SkuPassThrough();

    @SerializedName("platform_params")
    public final SkuPlatformParams platformParams = new SkuPlatformParams();
    public final SkuProductContext productContext = new SkuProductContext();
    public final List<String> passThroughToKeys = new ArrayList();

    public final SkuBizContext getBizContext() {
        return this.bizContext;
    }

    public final SkuChainInfo getChainInfo() {
        return this.chainInfo;
    }

    public final SkuClientParams getClientParams() {
        return this.clientParams;
    }

    public final SkuCustomParams getCustomParams() {
        return this.customParams;
    }

    public final SkuPassThrough getPassThrough() {
        return this.passThrough;
    }

    public final List<String> getPassThroughToKeys() {
        return this.passThroughToKeys;
    }

    public final SkuPlatformParams getPlatformParams() {
        return this.platformParams;
    }

    public final SkuProductInfo getProductInfo() {
        return this.productInfo;
    }

    public final SkuUserInfo getUserInfo() {
        return this.userInfo;
    }

    public final JSONObject getJSONSchema() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(this.productInfo.getParamKey(), C599702Fk.LIZIZ(this.productInfo.getMap()));
        jSONObject.put(this.bizContext.getParamKey(), C599702Fk.LIZIZ(this.bizContext.getMap()));
        jSONObject.put(this.userInfo.getParamKey(), C599702Fk.LIZIZ(this.userInfo.getMap()));
        jSONObject.put(this.clientParams.getParamKey(), C599702Fk.LIZIZ(this.clientParams.getMap()));
        jSONObject.put(this.chainInfo.getParamKey(), C599702Fk.LIZIZ(this.chainInfo.getMap()));
        jSONObject.put(this.customParams.getParamKey(), C599702Fk.LIZIZ(this.customParams.getMap()));
        jSONObject.put(this.platformParams.getParamKey(), C599702Fk.LIZIZ(this.platformParams.getMap()));
        jSONObject.put(this.productContext.getParamKey(), C599702Fk.LIZIZ(this.productContext.getMap()));
        jSONObject.put(this.passThrough.getParamKey(), C599702Fk.LIZ(this.passThrough.getList()));
        return jSONObject;
    }

    public final SkuSchemaParams initData(Uri uri) {
        boolean z;
        String secAuthorId;
        String marketingChannel;
        String roomId;
        String orderUrl;
        String itemId;
        String str;
        String str2;
        String str3;
        String str4;
        Integer num;
        String authorId;
        Intrinsics.checkNotNullParameter(uri, "uri");
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.productInfo.initData(uri);
        this.bizContext.initData(uri);
        this.userInfo.initData(uri);
        this.clientParams.initData(uri);
        this.chainInfo.initData(uri);
        this.customParams.initData(uri);
        this.passThrough.initData(uri);
        this.platformParams.initData(uri);
        this.productContext.initData(uri);
        String authorId2 = this.bizContext.getAuthorId();
        if (authorId2 != null && authorId2.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z && (authorId = this.productContext.getAuthorId()) != null && authorId.length() > 0) {
            this.bizContext.appendOrReplaceParams("author_id", authorId);
        }
        String secAuthorId2 = this.bizContext.getSecAuthorId();
        if ((secAuthorId2 == null || secAuthorId2.length() == 0) && (secAuthorId = this.productContext.getSecAuthorId()) != null && secAuthorId.length() > 0) {
            this.bizContext.appendOrReplaceParams("sec_author_id", secAuthorId);
        }
        String marketingChannel2 = this.chainInfo.getMarketingChannel();
        if ((marketingChannel2 == null || marketingChannel2.length() == 0) && (marketingChannel = this.productContext.getMarketingChannel()) != null && marketingChannel.length() > 0) {
            this.chainInfo.appendOrReplaceParams("marketing_channel", marketingChannel);
        }
        String roomId2 = this.bizContext.getRoomId();
        if ((roomId2 == null || roomId2.length() == 0) && (roomId = this.productContext.getRoomId()) != null && roomId.length() > 0) {
            this.bizContext.appendOrReplaceParams("room_id", roomId);
        }
        Boolean boolIsGroupBuy = this.bizContext.isGroupBuy();
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(boolIsGroupBuy, bool) && Intrinsics.areEqual(this.productContext.isGroupBuy(), bool)) {
            this.bizContext.appendOrReplaceParams("is_group_buy", bool);
        }
        String orderUrl2 = this.bizContext.getOrderUrl();
        if ((orderUrl2 == null || orderUrl2.length() == 0) && (orderUrl = this.productContext.getOrderUrl()) != null && orderUrl.length() > 0) {
            this.bizContext.appendOrReplaceParams("order_url", orderUrl);
        }
        String itemId2 = this.bizContext.getItemId();
        if ((itemId2 == null || itemId2.length() == 0) && (itemId = this.productContext.getItemId()) != null && itemId.length() > 0) {
            this.bizContext.appendOrReplaceParams("item_id", itemId);
        }
        String actionType = this.bizContext.getActionType();
        if (actionType == null || actionType.length() == 0) {
            Object obj = this.chainInfo.getMap().get("action_type");
            if ((obj instanceof String) && (str = (String) obj) != null && str.length() > 0) {
                this.bizContext.appendOrReplaceParams("action_type", str);
            }
        }
        String sceneType = this.bizContext.getSceneType();
        if (sceneType == null || sceneType.length() == 0) {
            Object obj2 = this.chainInfo.getMap().get("scene_type");
            if ((obj2 instanceof String) && (str2 = (String) obj2) != null && str2.length() > 0) {
                this.bizContext.appendOrReplaceParams("scene_type", str2);
            }
        }
        String skuId = this.bizContext.getSkuId();
        if (skuId == null || skuId.length() == 0) {
            Object obj3 = this.clientParams.getMap().get("default_sku_id");
            if ((obj3 instanceof String) && (str3 = (String) obj3) != null && str3.length() > 0) {
                this.bizContext.appendOrReplaceParams("default_sku_id", str3);
            }
        }
        if (this.bizContext.getHotSaleType() == null) {
            Object obj4 = this.clientParams.getMap().get("hot_sale_type");
            if ((obj4 instanceof Integer) && (num = (Integer) obj4) != null) {
                this.bizContext.appendOrReplaceParams("hot_sale_type", Integer.valueOf(num.intValue()));
            }
        }
        String detailUrl = this.bizContext.getDetailUrl();
        if (detailUrl == null || detailUrl.length() == 0) {
            Object obj5 = this.clientParams.getMap().get("detail_url");
            if ((obj5 instanceof String) && (str4 = (String) obj5) != null && str4.length() > 0) {
                this.bizContext.appendOrReplaceParams("detail_url", str4);
            }
        }
        Lazy lazy = SkuCommonLog.LIZ;
        SkuCommonLog.LIZ("SkuSchemaParams", new Function0<String>() { // from class: com.bytedance.android.shopping.sku.params.schema.SkuSchemaParams.initData.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("cost time: ");
                sb.append(SystemClock.elapsedRealtime() - jElapsedRealtime);
                return StringBuilderCache.release(sb);
            }
        });
        return this;
    }
}
