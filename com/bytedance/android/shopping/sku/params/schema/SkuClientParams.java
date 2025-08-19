package com.bytedance.android.shopping.sku.params.schema;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;

/* loaded from: classes53.dex */
public final class SkuClientParams extends SkuSchemaMapParam {
    public SkuClientParams() {
        super("client_params");
    }

    public final Long getDefaultCount() {
        return getLong("default_count");
    }

    public final Integer getForceYataSku() {
        return getInt("force_yata_sku");
    }

    public final Integer getHeightPercent() {
        return getInt("height_percent");
    }

    public final Float getMaskAlpha() {
        return getFloat("mask_alpha");
    }

    public final Integer getStandardAddCartToastType() {
        return getInt("add_cart_toast_type");
    }

    public final Integer getTermCount() {
        return getInt("dou_installment_term");
    }

    public final Boolean getCreateNewActivity() {
        Object obj = getMap().get("create_new_activity");
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        return null;
    }

    public final String getMaskBackgroundColor() {
        Object obj = getMap().get("mask_background_color");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public final Boolean getScrollToInstallment() {
        Object obj = getMap().get("scroll_to_installment");
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        return null;
    }

    public final String getSkuSessionId() {
        Object obj = getMap().get("sku_session_id");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public final List<String> getDefaultSpecId() {
        List list;
        Object obj = getMap().get("default_spec_id");
        ArrayList arrayList = null;
        if ((obj instanceof List) && (list = (List) obj) != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(String.valueOf(it.next()));
            }
        }
        return arrayList;
    }
}
