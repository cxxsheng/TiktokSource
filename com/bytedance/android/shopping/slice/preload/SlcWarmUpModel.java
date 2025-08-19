package com.bytedance.android.shopping.slice.preload;

import com.bytedance.android.ecom.arch.slice.render.SlcElement;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SlcWarmUpModel implements Serializable {

    @SerializedName("items")
    public final List<SlcWarmUpItem> items;

    public final SlcWarmUpModel copy(List<SlcWarmUpItem> list) {
        return new SlcWarmUpModel(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SlcWarmUpModel) && Intrinsics.areEqual(this.items, ((SlcWarmUpModel) obj).items);
    }

    public int hashCode() {
        List<SlcWarmUpItem> list = this.items;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SlcWarmUpModel(items=");
        sb.append(this.items);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<SlcWarmUpItem> getItems() {
        return this.items;
    }

    public SlcWarmUpModel() {
        this(null);
    }

    public SlcWarmUpModel(List<SlcWarmUpItem> list) {
        this.items = list;
    }

    public final List<HashMap<String, Object>> getDataList(String templateName) {
        String templateName2;
        Intrinsics.checkNotNullParameter(templateName, "templateName");
        List<SlcWarmUpItem> list = this.items;
        if (list != null) {
            for (SlcWarmUpItem slcWarmUpItem : list) {
                if (slcWarmUpItem != null) {
                    templateName2 = slcWarmUpItem.getTemplateName();
                } else {
                    templateName2 = null;
                }
                if (Intrinsics.areEqual(templateName2, templateName)) {
                    return slcWarmUpItem.getDataList();
                }
            }
        }
        return null;
    }

    public final SlcElement getTemplate(String templateName) {
        String templateName2;
        Intrinsics.checkNotNullParameter(templateName, "templateName");
        List<SlcWarmUpItem> list = this.items;
        if (list != null) {
            for (SlcWarmUpItem slcWarmUpItem : list) {
                if (slcWarmUpItem != null) {
                    templateName2 = slcWarmUpItem.getTemplateName();
                } else {
                    templateName2 = null;
                }
                if (Intrinsics.areEqual(templateName2, templateName)) {
                    return slcWarmUpItem.getTemplate();
                }
            }
        }
        return null;
    }
}
