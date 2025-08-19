package com.ss.android.ugc.aweme.compliance.protection.teenintropage.guide.datamodel;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class TeenGuidePageRecommendItem {

    @SerializedName("background_image")
    public final UrlModel bgImage;

    @SerializedName("label")
    public final String label;

    @SerializedName("sub_title")
    public final String subTitle;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final TeenGuidePageRecommendItem copy(UrlModel urlModel, String str, String str2, String str3) {
        return new TeenGuidePageRecommendItem(urlModel, str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TeenGuidePageRecommendItem)) {
            return false;
        }
        TeenGuidePageRecommendItem teenGuidePageRecommendItem = (TeenGuidePageRecommendItem) obj;
        return Intrinsics.areEqual(this.bgImage, teenGuidePageRecommendItem.bgImage) && Intrinsics.areEqual(this.label, teenGuidePageRecommendItem.label) && Intrinsics.areEqual(this.subTitle, teenGuidePageRecommendItem.subTitle) && Intrinsics.areEqual(this.title, teenGuidePageRecommendItem.title);
    }

    public int hashCode() {
        UrlModel urlModel = this.bgImage;
        int iHashCode = (urlModel == null ? 0 : urlModel.hashCode()) * 31;
        String str = this.label;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.subTitle;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.title;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TeenGuidePageRecommendItem(bgImage=");
        sb.append(this.bgImage);
        sb.append(", label=");
        sb.append(this.label);
        sb.append(", subTitle=");
        sb.append(this.subTitle);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final UrlModel getBgImage() {
        return this.bgImage;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public TeenGuidePageRecommendItem() {
        this(null, "", "", "");
    }

    public TeenGuidePageRecommendItem(UrlModel urlModel, String str, String str2, String str3) {
        this.bgImage = urlModel;
        this.label = str;
        this.subTitle = str2;
        this.title = str3;
    }
}
