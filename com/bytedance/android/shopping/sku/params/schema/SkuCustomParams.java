package com.bytedance.android.shopping.sku.params.schema;

import java.util.Map;

/* loaded from: classes53.dex */
public final class SkuCustomParams extends SkuSchemaMapParam {
    public SkuCustomParams() {
        super("custom_params");
    }

    public final Map<?, ?> getAdLogData() {
        Object obj = getMap().get("ad_params");
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    public final String getCpsTrack() {
        Object obj;
        Map map;
        Object obj2 = getMap().get("cps_params");
        if ((obj2 instanceof Map) && (map = (Map) obj2) != null) {
            obj = map.get("cps_track");
        } else {
            obj = null;
        }
        if (!(obj instanceof String)) {
            return null;
        }
        return (String) obj;
    }
}
