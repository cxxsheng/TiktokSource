package com.bytedance.locallife.aweme.groupon.bizmodule.common.bubble.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class BubbleContent {

    @SerializedName("desc")
    public final List<TagDesc> desc;

    @SerializedName("img_url")
    public final UrlModel imageUrl;
    public boolean isTitleWrapContent;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final BubbleContent copy(UrlModel urlModel, String str, List<TagDesc> list) {
        return new BubbleContent(urlModel, str, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BubbleContent)) {
            return false;
        }
        BubbleContent bubbleContent = (BubbleContent) obj;
        return Intrinsics.areEqual(this.imageUrl, bubbleContent.imageUrl) && Intrinsics.areEqual(this.title, bubbleContent.title) && Intrinsics.areEqual(this.desc, bubbleContent.desc);
    }

    public int hashCode() {
        UrlModel urlModel = this.imageUrl;
        int iHashCode = (urlModel == null ? 0 : urlModel.hashCode()) * 31;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<TagDesc> list = this.desc;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BubbleContent(imageUrl=");
        sb.append(this.imageUrl);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", desc=");
        sb.append(this.desc);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<TagDesc> getDesc() {
        return this.desc;
    }

    public final UrlModel getImageUrl() {
        return this.imageUrl;
    }

    public final String getTitle() {
        return this.title;
    }

    public final boolean isTitleWrapContent() {
        return this.isTitleWrapContent;
    }

    public BubbleContent() {
        this(null, null, null);
    }

    public final void setTitleWrapContent(boolean z) {
        this.isTitleWrapContent = z;
    }

    public BubbleContent(UrlModel urlModel, String str, List<TagDesc> list) {
        this.imageUrl = urlModel;
        this.title = str;
        this.desc = list;
    }
}
