package com.ss.android.ugc.aweme.music.model.template;

import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.services.NewMvItemService;
import com.ss.android.ugc.aweme.tools.cutsamemv.data.MvEffect;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class UlikeMergedTemplateStruct implements Serializable {

    @SerializedName("ulike_info")
    public final TemplateResponseItem cutsameInfo;

    @SerializedName("mv_data")
    public final MvEffect mvData;

    @SerializedName("template_id")
    public final long templateId;

    @SerializedName("template_type")
    public final int templateType;

    @SerializedName("url_prefix")
    public final List<String> urlPrefix;

    public final UlikeMergedTemplateStruct copy(long j, int i, TemplateResponseItem templateResponseItem, List<String> list, MvEffect mvEffect) {
        return new UlikeMergedTemplateStruct(j, i, templateResponseItem, list, mvEffect);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UlikeMergedTemplateStruct)) {
            return false;
        }
        UlikeMergedTemplateStruct ulikeMergedTemplateStruct = (UlikeMergedTemplateStruct) obj;
        return this.templateId == ulikeMergedTemplateStruct.templateId && this.templateType == ulikeMergedTemplateStruct.templateType && Intrinsics.areEqual(this.cutsameInfo, ulikeMergedTemplateStruct.cutsameInfo) && Intrinsics.areEqual(this.urlPrefix, ulikeMergedTemplateStruct.urlPrefix) && Intrinsics.areEqual(this.mvData, ulikeMergedTemplateStruct.mvData);
    }

    public int hashCode() {
        long j = this.templateId;
        int i = ((((int) (j ^ (j >>> 32))) * 31) + this.templateType) * 31;
        TemplateResponseItem templateResponseItem = this.cutsameInfo;
        int iHashCode = (i + (templateResponseItem == null ? 0 : templateResponseItem.hashCode())) * 31;
        List<String> list = this.urlPrefix;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        MvEffect mvEffect = this.mvData;
        return iHashCode2 + (mvEffect != null ? mvEffect.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UlikeMergedTemplateStruct(templateId=");
        sb.append(this.templateId);
        sb.append(", templateType=");
        sb.append(this.templateType);
        sb.append(", cutsameInfo=");
        sb.append(this.cutsameInfo);
        sb.append(", urlPrefix=");
        sb.append(this.urlPrefix);
        sb.append(", mvData=");
        sb.append(this.mvData);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final TemplateResponseItem getCutsameInfo() {
        return this.cutsameInfo;
    }

    public final MvEffect getMvData() {
        return this.mvData;
    }

    public final long getTemplateId() {
        return this.templateId;
    }

    public final int getTemplateType() {
        return this.templateType;
    }

    public final List<String> getUrlPrefix() {
        return this.urlPrefix;
    }

    public UlikeMergedTemplateStruct() {
        this(-1L, -1, null, new ArrayList(), null);
    }

    public final NewMvItem toNewMvItem() {
        MvEffect mvEffect;
        List<String> list;
        NewMvItemService newMvItemService = (NewMvItemService) ServiceManagerExt.getOrNull(NewMvItemService.class);
        if (newMvItemService == null || (mvEffect = this.mvData) == null || (list = this.urlPrefix) == null) {
            return null;
        }
        return newMvItemService.toNewMvItem(mvEffect, list);
    }

    public UlikeMergedTemplateStruct(long j, int i, TemplateResponseItem templateResponseItem, List<String> list, MvEffect mvEffect) {
        this.templateId = j;
        this.templateType = i;
        this.cutsameInfo = templateResponseItem;
        this.urlPrefix = list;
        this.mvData = mvEffect;
    }
}
