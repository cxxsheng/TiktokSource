package com.ss.android.ugc.aweme.im.sdk.module.session.session.subscription;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class SubscriptionArticle implements Serializable {

    @SerializedName("article_id")
    public long articleId;

    @SerializedName("article_img")
    public UrlModel articleImg;

    @SerializedName("jump_url")
    public String jumpUrl;

    @SerializedName("read_count")
    public long readCount;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    public final SubscriptionArticle copy(String str, String str2, UrlModel urlModel, long j, long j2) {
        return new SubscriptionArticle(str, str2, urlModel, j, j2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SubscriptionArticle)) {
            return false;
        }
        SubscriptionArticle subscriptionArticle = (SubscriptionArticle) obj;
        return Intrinsics.areEqual(this.title, subscriptionArticle.title) && Intrinsics.areEqual(this.jumpUrl, subscriptionArticle.jumpUrl) && Intrinsics.areEqual(this.articleImg, subscriptionArticle.articleImg) && this.readCount == subscriptionArticle.readCount && this.articleId == subscriptionArticle.articleId;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.jumpUrl;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        UrlModel urlModel = this.articleImg;
        int iHashCode3 = (iHashCode2 + (urlModel != null ? urlModel.hashCode() : 0)) * 31;
        long j = this.readCount;
        int i = (iHashCode3 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.articleId;
        return i + ((int) (j2 ^ (j2 >>> 32)));
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SubscriptionArticle(title=");
        sb.append(this.title);
        sb.append(", jumpUrl=");
        sb.append(this.jumpUrl);
        sb.append(", articleImg=");
        sb.append(this.articleImg);
        sb.append(", readCount=");
        sb.append(this.readCount);
        sb.append(", articleId=");
        sb.append(this.articleId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long getArticleId() {
        return this.articleId;
    }

    public final UrlModel getArticleImg() {
        return this.articleImg;
    }

    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    public final long getReadCount() {
        return this.readCount;
    }

    public final String getTitle() {
        return this.title;
    }

    public SubscriptionArticle() {
        this("", "", null, 0L, 0L);
    }

    public final void setArticleId(long j) {
        this.articleId = j;
    }

    public final void setArticleImg(UrlModel urlModel) {
        this.articleImg = urlModel;
    }

    public final void setJumpUrl(String str) {
        this.jumpUrl = str;
    }

    public final void setReadCount(long j) {
        this.readCount = j;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public SubscriptionArticle(String str, String str2, UrlModel urlModel, long j, long j2) {
        this.title = str;
        this.jumpUrl = str2;
        this.articleImg = urlModel;
        this.readCount = j;
        this.articleId = j2;
    }
}
