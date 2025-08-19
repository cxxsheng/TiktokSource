package com.ss.android.ugc.aweme.sticker.image;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class DefaultTemplates implements Serializable {

    @SerializedName("cursor")
    public Integer cursor;

    @SerializedName("template")
    public List<TemplateItem> templateItemList;

    public final DefaultTemplates copy(Integer num, List<TemplateItem> list) {
        return new DefaultTemplates(num, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DefaultTemplates)) {
            return false;
        }
        DefaultTemplates defaultTemplates = (DefaultTemplates) obj;
        return Intrinsics.areEqual(this.cursor, defaultTemplates.cursor) && Intrinsics.areEqual(this.templateItemList, defaultTemplates.templateItemList);
    }

    public int hashCode() {
        Integer num = this.cursor;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        List<TemplateItem> list = this.templateItemList;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DefaultTemplates(cursor=");
        sb.append(this.cursor);
        sb.append(", templateItemList=");
        sb.append(this.templateItemList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getCursor() {
        return this.cursor;
    }

    public final List<TemplateItem> getTemplateItemList() {
        return this.templateItemList;
    }

    public DefaultTemplates() {
        this(-1, CollectionsKt__CollectionsKt.emptyList());
    }

    public final void setCursor(Integer num) {
        this.cursor = num;
    }

    public final void setTemplateItemList(List<TemplateItem> list) {
        this.templateItemList = list;
    }

    public DefaultTemplates(Integer num, List<TemplateItem> list) {
        this.cursor = num;
        this.templateItemList = list;
    }
}
