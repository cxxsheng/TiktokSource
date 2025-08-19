package com.ss.android.ugc.aweme.comment.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class ImageChallengeCommentModel implements ICommentItem, Serializable {
    public final Aweme aweme;
    public String id;
    public int viewType;

    public final ImageChallengeCommentModel copy(Aweme aweme) {
        return new ImageChallengeCommentModel(aweme);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ImageChallengeCommentModel) && Intrinsics.areEqual(this.aweme, ((ImageChallengeCommentModel) obj).aweme);
    }

    public int hashCode() {
        Aweme aweme = this.aweme;
        if (aweme == null) {
            return 0;
        }
        return aweme.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImageChallengeCommentModel(aweme=");
        sb.append(this.aweme);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Aweme getAweme() {
        return this.aweme;
    }

    @Override // com.ss.android.ugc.aweme.comment.api.ICommentItem
    public String getId() {
        return this.id;
    }

    @Override // com.ss.android.ugc.aweme.comment.api.ICommentItem
    public int getViewType() {
        return this.viewType;
    }

    public ImageChallengeCommentModel() {
        this(null);
    }

    public void setViewType(int i) {
        this.viewType = i;
    }

    public void setId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.id = str;
    }

    public ImageChallengeCommentModel(Aweme aweme) {
        this.aweme = aweme;
        this.id = "";
        this.viewType = 503;
    }
}
