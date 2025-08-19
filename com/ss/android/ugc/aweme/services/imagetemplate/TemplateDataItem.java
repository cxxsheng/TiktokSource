package com.ss.android.ugc.aweme.services.imagetemplate;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes5.dex */
public final class TemplateDataItem {

    @SerializedName("list")
    public List<ResourceItem> list;

    @SerializedName("template_id")
    public String templateID;

    public final List<ResourceItem> getList() {
        return this.list;
    }

    public final String getTemplateID() {
        return this.templateID;
    }

    public TemplateDataItem() {
        this("", CollectionsKt__CollectionsKt.emptyList());
    }

    public final void setList(List<ResourceItem> list) {
        this.list = list;
    }

    public final void setTemplateID(String str) {
        this.templateID = str;
    }

    public TemplateDataItem(String str, List<ResourceItem> list) {
        this.templateID = str;
        this.list = list;
    }
}
