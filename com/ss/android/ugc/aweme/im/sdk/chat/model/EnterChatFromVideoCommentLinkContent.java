package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.AbstractC575740MbJ;
import X.C1711500uWv;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.enterprise.messagecard.model.video.enterchat.CoverUrl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class EnterChatFromVideoCommentLinkContent extends EnterpriseIMBaseContent {

    @SerializedName("cover_url")
    public final CoverUrl coverUrl;

    @SerializedName("item_id")
    public final String itemId;

    @SerializedName("item_title")
    public final String itemTitle;

    public final EnterChatFromVideoCommentLinkContent copy(CoverUrl coverUrl, String str, String str2) {
        return new EnterChatFromVideoCommentLinkContent(coverUrl, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EnterChatFromVideoCommentLinkContent)) {
            return false;
        }
        EnterChatFromVideoCommentLinkContent enterChatFromVideoCommentLinkContent = (EnterChatFromVideoCommentLinkContent) obj;
        return Intrinsics.areEqual(this.coverUrl, enterChatFromVideoCommentLinkContent.coverUrl) && Intrinsics.areEqual(this.itemId, enterChatFromVideoCommentLinkContent.itemId) && Intrinsics.areEqual(this.itemTitle, enterChatFromVideoCommentLinkContent.itemTitle);
    }

    public int hashCode() {
        CoverUrl coverUrl = this.coverUrl;
        int iHashCode = (coverUrl == null ? 0 : coverUrl.hashCode()) * 31;
        String str = this.itemId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.itemTitle;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EnterChatFromVideoCommentLinkContent(coverUrl=");
        sb.append(this.coverUrl);
        sb.append(", itemId=");
        sb.append(this.itemId);
        sb.append(", itemTitle=");
        sb.append(this.itemTitle);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final CoverUrl getCoverUrl() {
        return this.coverUrl;
    }

    public final String getItemId() {
        return this.itemId;
    }

    public final String getItemTitle() {
        return this.itemTitle;
    }

    public EnterChatFromVideoCommentLinkContent() {
        this(null, null, null);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.EnterpriseIMBaseContent
    public AbstractC575740MbJ fromIMContent() {
        return new C1711500uWv(this.coverUrl, this.itemId, this.itemTitle);
    }

    public EnterChatFromVideoCommentLinkContent(CoverUrl coverUrl, String str, String str2) {
        this.coverUrl = coverUrl;
        this.itemId = str;
        this.itemTitle = str2;
    }
}
