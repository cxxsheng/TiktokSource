package com.ss.android.ugc.aweme.share.command;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class CommandArticleInfo implements Serializable {

    @SerializedName("article_id")
    public final String articleId;

    @SerializedName("author_name")
    public final String authorName;

    @SerializedName("cover")
    public final UrlModel cover;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final CommandArticleInfo copy(UrlModel urlModel, String str, String str2, String str3) {
        return new CommandArticleInfo(urlModel, str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommandArticleInfo)) {
            return false;
        }
        CommandArticleInfo commandArticleInfo = (CommandArticleInfo) obj;
        return Intrinsics.areEqual(this.cover, commandArticleInfo.cover) && Intrinsics.areEqual(this.title, commandArticleInfo.title) && Intrinsics.areEqual(this.articleId, commandArticleInfo.articleId) && Intrinsics.areEqual(this.authorName, commandArticleInfo.authorName);
    }

    public int hashCode() {
        UrlModel urlModel = this.cover;
        int iHashCode = (urlModel == null ? 0 : urlModel.hashCode()) * 31;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.articleId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.authorName;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommandArticleInfo(cover=");
        sb.append(this.cover);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", articleId=");
        sb.append(this.articleId);
        sb.append(", authorName=");
        sb.append(this.authorName);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getArticleId() {
        return this.articleId;
    }

    public final String getAuthorName() {
        return this.authorName;
    }

    public final UrlModel getCover() {
        return this.cover;
    }

    public final String getTitle() {
        return this.title;
    }

    public CommandArticleInfo() {
        this(null, "", "", "");
    }

    public CommandArticleInfo(UrlModel urlModel, String str, String str2, String str3) {
        this.cover = urlModel;
        this.title = str;
        this.articleId = str2;
        this.authorName = str3;
    }
}
