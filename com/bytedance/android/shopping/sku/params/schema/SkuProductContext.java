package com.bytedance.android.shopping.sku.params.schema;

/* loaded from: classes53.dex */
public final class SkuProductContext extends SkuSchemaMapParam {
    public SkuProductContext() {
        super("product_context");
    }

    public final String getAuthorId() {
        Object obj = getMap().get("author_id");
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

    public final String getMarketingChannel() {
        Object obj = getMap().get("marketing_channel");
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
        Object obj = getMap().get("room_id");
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

    public final Boolean isGroupBuy() {
        Object obj = getMap().get("is_group_buy");
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        return null;
    }
}
