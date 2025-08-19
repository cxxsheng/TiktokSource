package com.bytedance.android.shopping.sku.params.schema;

/* loaded from: classes53.dex */
public final class SkuUserInfo extends SkuSchemaMapParam {
    public SkuUserInfo() {
        super("user_info");
    }

    public final String getUserAddrId() {
        Object obj = getMap().get("user_addr_id");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }
}
