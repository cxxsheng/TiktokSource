package com.bytedance.android.shopping.sku.params.schema;

/* loaded from: classes53.dex */
public final class SkuChainInfo extends SkuSchemaMapParam {
    public SkuChainInfo() {
        super("chain_info");
    }

    public final Integer getChannelType() {
        return getInt("channel_type");
    }

    public final Integer getTouTiaoAppId() {
        return getInt("toutiao_app_id");
    }

    public final String getBizCampaignType() {
        Object obj = getMap().get("biz_campaign_type");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public final String getChannelId() {
        Object obj = getMap().get("channel_id");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public final String getEcomEntranceForm() {
        Object obj = getMap().get("ecom_entrance_form");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public final String getEnterFrom() {
        Object obj = getMap().get("enter_from");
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
}
