package com.bytedance.android.shopping.anchorv3.repository.dto;

import com.bytedance.android.ec.model.ECUrlModel;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ProductFormat implements Serializable {

    @SerializedName("certification_icon")
    public final ECUrlModel certificationIcon;

    @SerializedName("certification_url")
    public final String certificationUrl;

    @SerializedName("context")
    public final String context;

    @SerializedName("logo")
    public final ECUrlModel logo;

    @SerializedName("max_lines")
    public final Integer maxLines;

    @SerializedName("message")
    public final List<AttrItem> message;

    @SerializedName("name")
    public final String name;

    @SerializedName("new_design")
    public final Boolean newDesign;

    @SerializedName("page_title")
    public final String pageTitle;

    @SerializedName("pic_urls")
    public final List<ECUrlModel> picUrls;

    @SerializedName("type")
    public final String type;

    public final ProductFormat copy(String name, List<AttrItem> message, ECUrlModel eCUrlModel, List<? extends ECUrlModel> list, String str, String str2, String str3, ECUrlModel eCUrlModel2, String str4, Boolean bool, Integer num) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(message, "message");
        return new ProductFormat(name, message, eCUrlModel, list, str, str2, str3, eCUrlModel2, str4, bool, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductFormat)) {
            return false;
        }
        ProductFormat productFormat = (ProductFormat) obj;
        return Intrinsics.areEqual(this.name, productFormat.name) && Intrinsics.areEqual(this.message, productFormat.message) && Intrinsics.areEqual(this.logo, productFormat.logo) && Intrinsics.areEqual(this.picUrls, productFormat.picUrls) && Intrinsics.areEqual(this.context, productFormat.context) && Intrinsics.areEqual(this.type, productFormat.type) && Intrinsics.areEqual(this.pageTitle, productFormat.pageTitle) && Intrinsics.areEqual(this.certificationIcon, productFormat.certificationIcon) && Intrinsics.areEqual(this.certificationUrl, productFormat.certificationUrl) && Intrinsics.areEqual(this.newDesign, productFormat.newDesign) && Intrinsics.areEqual(this.maxLines, productFormat.maxLines);
    }

    public int hashCode() {
        int iHashCode = ((this.name.hashCode() * 31) + this.message.hashCode()) * 31;
        ECUrlModel eCUrlModel = this.logo;
        int iHashCode2 = (iHashCode + (eCUrlModel == null ? 0 : eCUrlModel.hashCode())) * 31;
        List<ECUrlModel> list = this.picUrls;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.context;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.type;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.pageTitle;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        ECUrlModel eCUrlModel2 = this.certificationIcon;
        int iHashCode7 = (iHashCode6 + (eCUrlModel2 == null ? 0 : eCUrlModel2.hashCode())) * 31;
        String str4 = this.certificationUrl;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool = this.newDesign;
        int iHashCode9 = (iHashCode8 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num = this.maxLines;
        return iHashCode9 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "ProductFormat(name=" + this.name + ", message=" + this.message + ", logo=" + this.logo + ", picUrls=" + this.picUrls + ", context=" + this.context + ", type=" + this.type + ", pageTitle=" + this.pageTitle + ", certificationIcon=" + this.certificationIcon + ", certificationUrl=" + this.certificationUrl + ", newDesign=" + this.newDesign + ", maxLines=" + this.maxLines + ')';
    }

    public final ECUrlModel getCertificationIcon() {
        return this.certificationIcon;
    }

    public final String getCertificationUrl() {
        return this.certificationUrl;
    }

    public final String getContext() {
        return this.context;
    }

    public final ECUrlModel getLogo() {
        return this.logo;
    }

    public final Integer getMaxLines() {
        return this.maxLines;
    }

    public final List<AttrItem> getMessage() {
        return this.message;
    }

    public final String getName() {
        return this.name;
    }

    public final Boolean getNewDesign() {
        return this.newDesign;
    }

    public final String getPageTitle() {
        return this.pageTitle;
    }

    public final List<ECUrlModel> getPicUrls() {
        return this.picUrls;
    }

    public final String getType() {
        return this.type;
    }

    public ProductFormat() {
        this("", CollectionsKt__CollectionsKt.emptyList(), null, null, null, null, null, null, null, Boolean.FALSE, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ProductFormat(String name, List<AttrItem> message, ECUrlModel eCUrlModel, List<? extends ECUrlModel> list, String str, String str2, String str3, ECUrlModel eCUrlModel2, String str4, Boolean bool, Integer num) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(message, "message");
        this.name = name;
        this.message = message;
        this.logo = eCUrlModel;
        this.picUrls = list;
        this.context = str;
        this.type = str2;
        this.pageTitle = str3;
        this.certificationIcon = eCUrlModel2;
        this.certificationUrl = str4;
        this.newDesign = bool;
        this.maxLines = num;
    }
}
