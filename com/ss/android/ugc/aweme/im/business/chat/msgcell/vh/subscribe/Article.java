package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.subscribe;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class Article implements Serializable {

    @SerializedName("article_id")
    public long articleId;

    @SerializedName("article_img")
    public UrlModel articleImg;

    @SerializedName("jump_url")
    public String jumpUrl;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    public final Article copy(long j, String str, String str2, UrlModel urlModel) {
        return new Article(j, str, str2, urlModel);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Article)) {
            return false;
        }
        Article article = (Article) obj;
        return this.articleId == article.articleId && Intrinsics.areEqual(this.title, article.title) && Intrinsics.areEqual(this.jumpUrl, article.jumpUrl) && Intrinsics.areEqual(this.articleImg, article.articleImg);
    }

    public int hashCode() {
        long j = this.articleId;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.title;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.jumpUrl;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        UrlModel urlModel = this.articleImg;
        return iHashCode2 + (urlModel != null ? urlModel.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Article(articleId=");
        sb.append(this.articleId);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", jumpUrl=");
        sb.append(this.jumpUrl);
        sb.append(", articleImg=");
        sb.append(this.articleImg);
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

    public final String getTitle() {
        return this.title;
    }

    public Article() {
        this(0L, null, null, null);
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

    public final void setTitle(String str) {
        this.title = str;
    }

    public Article(long j, String str, String str2, UrlModel urlModel) {
        this.articleId = j;
        this.title = str;
        this.jumpUrl = str2;
        this.articleImg = urlModel;
    }
}
