package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo;

import X.C05I4;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class AuthorInfoState extends C05I4 {
    public final String authorSecUid;
    public final String authorUid;
    public final ShareAwemeContent content;
    public final String contentName;
    public final UrlModel contentThumb;

    public final AuthorInfoState copy(String str, UrlModel urlModel, String str2, String str3, ShareAwemeContent shareAwemeContent) {
        return new AuthorInfoState(str, urlModel, str2, str3, shareAwemeContent);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AuthorInfoState)) {
            return false;
        }
        AuthorInfoState authorInfoState = (AuthorInfoState) obj;
        return Intrinsics.areEqual(this.contentName, authorInfoState.contentName) && Intrinsics.areEqual(this.contentThumb, authorInfoState.contentThumb) && Intrinsics.areEqual(this.authorUid, authorInfoState.authorUid) && Intrinsics.areEqual(this.authorSecUid, authorInfoState.authorSecUid) && Intrinsics.areEqual(this.content, authorInfoState.content);
    }

    public int hashCode() {
        String str = this.contentName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        UrlModel urlModel = this.contentThumb;
        int iHashCode2 = (iHashCode + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        String str2 = this.authorUid;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.authorSecUid;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        ShareAwemeContent shareAwemeContent = this.content;
        return iHashCode4 + (shareAwemeContent != null ? shareAwemeContent.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AuthorInfoState(contentName=");
        sb.append(this.contentName);
        sb.append(", contentThumb=");
        sb.append(this.contentThumb);
        sb.append(", authorUid=");
        sb.append(this.authorUid);
        sb.append(", authorSecUid=");
        sb.append(this.authorSecUid);
        sb.append(", content=");
        sb.append(this.content);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAuthorSecUid() {
        return this.authorSecUid;
    }

    public final String getAuthorUid() {
        return this.authorUid;
    }

    public final ShareAwemeContent getContent() {
        return this.content;
    }

    public final String getContentName() {
        return this.contentName;
    }

    public final UrlModel getContentThumb() {
        return this.contentThumb;
    }

    public AuthorInfoState() {
        this(null, null, null, null, null);
    }

    public AuthorInfoState(String str, UrlModel urlModel, String str2, String str3, ShareAwemeContent shareAwemeContent) {
        this.contentName = str;
        this.contentThumb = urlModel;
        this.authorUid = str2;
        this.authorSecUid = str3;
        this.content = shareAwemeContent;
    }
}
