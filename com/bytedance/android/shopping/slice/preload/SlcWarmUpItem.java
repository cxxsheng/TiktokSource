package com.bytedance.android.shopping.slice.preload;

import com.bytedance.android.ecom.arch.slice.render.SlcElement;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SlcWarmUpItem implements Serializable {

    @SerializedName("data_list")
    public final List<HashMap<String, Object>> dataList;

    @SerializedName("template")
    public final SlcElement template;

    @SerializedName("template_name")
    public final String templateName;

    public final SlcWarmUpItem copy(String str, SlcElement slcElement, List<? extends HashMap<String, Object>> list) {
        return new SlcWarmUpItem(str, slcElement, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SlcWarmUpItem)) {
            return false;
        }
        SlcWarmUpItem slcWarmUpItem = (SlcWarmUpItem) obj;
        return Intrinsics.areEqual(this.templateName, slcWarmUpItem.templateName) && Intrinsics.areEqual(this.template, slcWarmUpItem.template) && Intrinsics.areEqual(this.dataList, slcWarmUpItem.dataList);
    }

    public int hashCode() {
        String str = this.templateName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        SlcElement slcElement = this.template;
        int iHashCode2 = (iHashCode + (slcElement == null ? 0 : slcElement.hashCode())) * 31;
        List<HashMap<String, Object>> list = this.dataList;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SlcWarmUpItem(templateName=");
        sb.append(this.templateName);
        sb.append(", template=");
        sb.append(this.template);
        sb.append(", dataList=");
        sb.append(this.dataList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<HashMap<String, Object>> getDataList() {
        return this.dataList;
    }

    public final SlcElement getTemplate() {
        return this.template;
    }

    public final String getTemplateName() {
        return this.templateName;
    }

    public SlcWarmUpItem() {
        this(null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SlcWarmUpItem(String str, SlcElement slcElement, List<? extends HashMap<String, Object>> list) {
        this.templateName = str;
        this.template = slcElement;
        this.dataList = list;
    }
}
