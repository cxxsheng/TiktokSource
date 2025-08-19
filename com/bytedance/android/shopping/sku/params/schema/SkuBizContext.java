package com.bytedance.android.shopping.sku.params.schema;

/* loaded from: classes53.dex */
public final class SkuBizContext extends SkuSchemaMapParam {
    public SkuBizContext() {
        super("biz_context");
    }

    public final Integer getHotSaleType() {
        return getInt("hot_sale_type");
    }

    public final String getActionType() {
        Object obj = getMap().get("action_type");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public final String getAuthorId() {
        Object obj = getMap().get("author_id");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public final String getBizIdentifier() {
        Object obj = getMap().get("biz_identifier");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public final String getCarId() {
        Object obj = getMap().get("car_id");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public final String getDetailUrl() {
        Object obj = getMap().get("detail_url");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public final String getFoodTakeoutCustomPropertyList() {
        Object obj = getMap().get("custom_property_list");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public final String getFoodTakeoutSalePackageList() {
        Object obj = getMap().get("sale_package_list");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public final String getItemId() {
        Object obj = getMap().get("item_id");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public final String getNGroupBuyToken() {
        Object obj = getMap().get("ngroup_buy_token");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public final String getOrderUrl() {
        Object obj = getMap().get("order_url");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public final String getRoomId() {
        Object obj = getMap().get("live_room_id");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public final String getSceneType() {
        Object obj = getMap().get("scene_type");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public final String getSecAuthorId() {
        Object obj = getMap().get("sec_author_id");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public final String getSkuId() {
        Object obj = getMap().get("sku_id");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public final Boolean isGroupBuy() {
        Object obj = getMap().get("is_group_buy");
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        return null;
    }
}
