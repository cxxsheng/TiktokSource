package com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.bubble;

import X.C1027390cjW;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class BubbleInfo implements Serializable {

    @SerializedName("head_pic")
    public final UrlModel headPic;

    @SerializedName("last_second")
    public final Long lastSecond;

    @SerializedName("product_id")
    public final String productId;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final BubbleInfo copy(String str, String str2, UrlModel urlModel, Long l) {
        return new BubbleInfo(str, str2, urlModel, l);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BubbleInfo)) {
            return false;
        }
        BubbleInfo bubbleInfo = (BubbleInfo) obj;
        return Intrinsics.areEqual(this.productId, bubbleInfo.productId) && Intrinsics.areEqual(this.title, bubbleInfo.title) && Intrinsics.areEqual(this.headPic, bubbleInfo.headPic) && Intrinsics.areEqual(this.lastSecond, bubbleInfo.lastSecond);
    }

    public int hashCode() {
        String str = this.productId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.title;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        UrlModel urlModel = this.headPic;
        int iHashCode3 = (iHashCode2 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        Long l = this.lastSecond;
        return iHashCode3 + (l != null ? l.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BubbleInfo(productId=");
        sb.append(this.productId);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", headPic=");
        sb.append(this.headPic);
        sb.append(", lastSecond=");
        sb.append(this.lastSecond);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final UrlModel getHeadPic() {
        return this.headPic;
    }

    public final Long getLastSecond() {
        return this.lastSecond;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final String getTitle() {
        return this.title;
    }

    public BubbleInfo() {
        this(null, null, null, null);
    }

    public final int getBubbleShowTime() {
        Long l = this.lastSecond;
        if (l != null) {
            return (int) l.longValue();
        }
        return 5;
    }

    public final boolean valid() {
        UrlModel urlModel;
        List<String> urlList;
        String str;
        String str2 = this.title;
        if (str2 != null && C1027390cjW.LIZ(str2) && (urlModel = this.headPic) != null && (urlList = urlModel.getUrlList()) != null && (str = (String) CollectionsKt___CollectionsKt.getOrNull(urlList, 0)) != null && C1027390cjW.LIZ(str)) {
            return true;
        }
        return false;
    }

    public BubbleInfo(String str, String str2, UrlModel urlModel, Long l) {
        this.productId = str;
        this.title = str2;
        this.headPic = urlModel;
        this.lastSecond = l;
    }
}
