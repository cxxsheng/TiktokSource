package com.ss.android.ugc.aweme.feed.model;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class CommentBrowseRecordListParams {
    public final String CommentTabTitlePre;
    public final Aweme aweme;
    public final String browseRecordStatus;
    public final boolean isFromVideoAnalPanel = false;
    public final String enterMethod = "click_comment_icon";

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommentBrowseRecordListParams)) {
            return false;
        }
        CommentBrowseRecordListParams commentBrowseRecordListParams = (CommentBrowseRecordListParams) obj;
        return Intrinsics.areEqual(this.aweme, commentBrowseRecordListParams.aweme) && Intrinsics.areEqual(this.browseRecordStatus, commentBrowseRecordListParams.browseRecordStatus) && Intrinsics.areEqual(this.CommentTabTitlePre, commentBrowseRecordListParams.CommentTabTitlePre) && this.isFromVideoAnalPanel == commentBrowseRecordListParams.isFromVideoAnalPanel && Intrinsics.areEqual(this.enterMethod, commentBrowseRecordListParams.enterMethod);
    }

    public final int hashCode() {
        Aweme aweme = this.aweme;
        int iHashCode = (aweme == null ? 0 : aweme.hashCode()) * 31;
        String str = this.browseRecordStatus;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.CommentTabTitlePre;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.isFromVideoAnalPanel ? 1231 : 1237)) * 31;
        String str3 = this.enterMethod;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentBrowseRecordListParams(aweme=");
        sb.append(this.aweme);
        sb.append(", browseRecordStatus=");
        sb.append(this.browseRecordStatus);
        sb.append(", CommentTabTitlePre=");
        sb.append(this.CommentTabTitlePre);
        sb.append(", isFromVideoAnalPanel=");
        sb.append(this.isFromVideoAnalPanel);
        sb.append(", enterMethod=");
        sb.append(this.enterMethod);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Aweme LIZ() {
        return this.aweme;
    }

    public final String LIZIZ() {
        return this.browseRecordStatus;
    }

    public final String LIZJ() {
        return this.CommentTabTitlePre;
    }

    public final String LIZLLL() {
        return this.enterMethod;
    }

    public final boolean LJ() {
        return this.isFromVideoAnalPanel;
    }

    public CommentBrowseRecordListParams(Aweme aweme, String str, String str2) {
        this.aweme = aweme;
        this.browseRecordStatus = str;
        this.CommentTabTitlePre = str2;
    }
}
