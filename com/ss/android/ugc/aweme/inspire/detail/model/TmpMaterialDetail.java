package com.ss.android.ugc.aweme.inspire.detail.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.TemplateResponseItem;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class TmpMaterialDetail implements Serializable {

    @SerializedName("awemeId")
    public final String awemeId;

    @SerializedName("effect")
    public final NewFaceStickerBean effect;

    @SerializedName("logid")
    public final String logid;

    @SerializedName("template")
    public final TemplateResponseItem template;

    @SerializedName("material_type")
    public final int type;

    public final TmpMaterialDetail copy(int i, NewFaceStickerBean newFaceStickerBean, TemplateResponseItem templateResponseItem, String str, String str2) {
        return new TmpMaterialDetail(i, newFaceStickerBean, templateResponseItem, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TmpMaterialDetail)) {
            return false;
        }
        TmpMaterialDetail tmpMaterialDetail = (TmpMaterialDetail) obj;
        return this.type == tmpMaterialDetail.type && Intrinsics.areEqual(this.effect, tmpMaterialDetail.effect) && Intrinsics.areEqual(this.template, tmpMaterialDetail.template) && Intrinsics.areEqual(this.logid, tmpMaterialDetail.logid) && Intrinsics.areEqual(this.awemeId, tmpMaterialDetail.awemeId);
    }

    public int hashCode() {
        int i = this.type * 31;
        NewFaceStickerBean newFaceStickerBean = this.effect;
        int iHashCode = (i + (newFaceStickerBean == null ? 0 : newFaceStickerBean.hashCode())) * 31;
        TemplateResponseItem templateResponseItem = this.template;
        int iHashCode2 = (iHashCode + (templateResponseItem == null ? 0 : templateResponseItem.hashCode())) * 31;
        String str = this.logid;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.awemeId;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TmpMaterialDetail(type=");
        sb.append(this.type);
        sb.append(", effect=");
        sb.append(this.effect);
        sb.append(", template=");
        sb.append(this.template);
        sb.append(", logid=");
        sb.append(this.logid);
        sb.append(", awemeId=");
        sb.append(this.awemeId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAwemeId() {
        return this.awemeId;
    }

    public final NewFaceStickerBean getEffect() {
        return this.effect;
    }

    public final String getLogid() {
        return this.logid;
    }

    public final TemplateResponseItem getTemplate() {
        return this.template;
    }

    public final int getType() {
        return this.type;
    }

    public TmpMaterialDetail() {
        this(-1, null, null, null, null);
    }

    public TmpMaterialDetail(int i, NewFaceStickerBean newFaceStickerBean, TemplateResponseItem templateResponseItem, String str, String str2) {
        this.type = i;
        this.effect = newFaceStickerBean;
        this.template = templateResponseItem;
        this.logid = str;
        this.awemeId = str2;
    }
}
