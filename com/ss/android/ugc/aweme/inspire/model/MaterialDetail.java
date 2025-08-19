package com.ss.android.ugc.aweme.inspire.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.TemplateResponseItem;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class MaterialDetail implements Serializable {

    @SerializedName("aweme")
    public final Aweme aweme;

    @SerializedName("effect")
    public final NewFaceStickerBean effect;

    @SerializedName("generic_template")
    public final Object genericTemplate;

    @SerializedName("logid")
    public String logid;

    @SerializedName("search_transparent_data")
    public final String searchTransparentData;

    @SerializedName("source")
    public int source;

    @SerializedName("template")
    public final TemplateResponseItem template;

    @SerializedName("material_type")
    public final int type;

    public final MaterialDetail copy(int i, NewFaceStickerBean newFaceStickerBean, TemplateResponseItem templateResponseItem, Aweme aweme, String str, Object obj, String str2, int i2) {
        return new MaterialDetail(i, newFaceStickerBean, templateResponseItem, aweme, str, obj, str2, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MaterialDetail)) {
            return false;
        }
        MaterialDetail materialDetail = (MaterialDetail) obj;
        return this.type == materialDetail.type && Intrinsics.areEqual(this.effect, materialDetail.effect) && Intrinsics.areEqual(this.template, materialDetail.template) && Intrinsics.areEqual(this.aweme, materialDetail.aweme) && Intrinsics.areEqual(this.logid, materialDetail.logid) && Intrinsics.areEqual(this.genericTemplate, materialDetail.genericTemplate) && Intrinsics.areEqual(this.searchTransparentData, materialDetail.searchTransparentData) && this.source == materialDetail.source;
    }

    public int hashCode() {
        int i = this.type * 31;
        NewFaceStickerBean newFaceStickerBean = this.effect;
        int iHashCode = (i + (newFaceStickerBean == null ? 0 : newFaceStickerBean.hashCode())) * 31;
        TemplateResponseItem templateResponseItem = this.template;
        int iHashCode2 = (iHashCode + (templateResponseItem == null ? 0 : templateResponseItem.hashCode())) * 31;
        Aweme aweme = this.aweme;
        int iHashCode3 = (iHashCode2 + (aweme == null ? 0 : aweme.hashCode())) * 31;
        String str = this.logid;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        Object obj = this.genericTemplate;
        int iHashCode5 = (iHashCode4 + (obj == null ? 0 : obj.hashCode())) * 31;
        String str2 = this.searchTransparentData;
        return ((iHashCode5 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.source;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MaterialDetail(type=");
        sb.append(this.type);
        sb.append(", effect=");
        sb.append(this.effect);
        sb.append(", template=");
        sb.append(this.template);
        sb.append(", aweme=");
        sb.append(this.aweme);
        sb.append(", logid=");
        sb.append(this.logid);
        sb.append(", genericTemplate=");
        sb.append(this.genericTemplate);
        sb.append(", searchTransparentData=");
        sb.append(this.searchTransparentData);
        sb.append(", source=");
        sb.append(this.source);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Aweme getAweme() {
        return this.aweme;
    }

    public final NewFaceStickerBean getEffect() {
        return this.effect;
    }

    public final Object getGenericTemplate() {
        return this.genericTemplate;
    }

    public final String getLogid() {
        return this.logid;
    }

    public final String getSearchTransparentData() {
        return this.searchTransparentData;
    }

    public final int getSource() {
        return this.source;
    }

    public final TemplateResponseItem getTemplate() {
        return this.template;
    }

    public final int getType() {
        return this.type;
    }

    public MaterialDetail() {
        this(-1, null, null, null, null, null, null, -1);
    }

    public final void setLogid(String str) {
        this.logid = str;
    }

    public final void setSource(int i) {
        this.source = i;
    }

    public MaterialDetail(int i, NewFaceStickerBean newFaceStickerBean, TemplateResponseItem templateResponseItem, Aweme aweme, String str, Object obj, String str2, int i2) {
        this.type = i;
        this.effect = newFaceStickerBean;
        this.template = templateResponseItem;
        this.aweme = aweme;
        this.logid = str;
        this.genericTemplate = obj;
        this.searchTransparentData = str2;
        this.source = i2;
    }
}
