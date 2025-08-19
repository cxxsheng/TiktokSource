package com.bytedance.android.shopping.sku.params.schema;

/* loaded from: classes53.dex */
public final class SkuProductInfo extends SkuSchemaMapParam {
    public SkuProductInfo() {
        super("product_info");
    }

    public final Long getPromotionSource() {
        return getLong("promotion_source");
    }

    public final String getCombinationId() {
        Object obj = getMap().get("combination_id");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public final String getHotSaleSkuId() {
        Object obj = getMap().get("hot_sale_sku_id");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public final String getProductId() {
        Object obj = getMap().get("product_id");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public final String getPromotionId() {
        Object obj = getMap().get("promotion_id");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public final String getShopId() {
        Object obj = getMap().get("shop_id");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public final Boolean isMulti() {
        Object obj = getMap().get("is_multi");
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        return null;
    }
}
