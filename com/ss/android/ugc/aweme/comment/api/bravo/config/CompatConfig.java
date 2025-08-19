package com.ss.android.ugc.aweme.comment.api.bravo.config;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.param.CommentPublishScene;
import com.ss.android.ugc.aweme.comment.statistics.CommentMobParameters;
import java.io.Serializable;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CompatConfig implements Serializable {
    public transient CommentMobParameters a;
    public String customKeyBoardTag;
    public boolean needNotifyPublishComment;
    public final CommentPublishScene publishScene;
    public final int viewType;

    @Deprecated(message = "历史遗留字段，后续可直接移除")
    public static /* synthetic */ void getPublishScene$annotations() {
    }

    public final CompatConfig copy(String str, boolean z, CommentMobParameters commentMobParameters, CommentPublishScene commentPublishScene, int i) {
        return new CompatConfig(str, z, commentMobParameters, commentPublishScene, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CompatConfig)) {
            return false;
        }
        CompatConfig compatConfig = (CompatConfig) obj;
        return Intrinsics.areEqual(this.customKeyBoardTag, compatConfig.customKeyBoardTag) && this.needNotifyPublishComment == compatConfig.needNotifyPublishComment && Intrinsics.areEqual(this.a, compatConfig.a) && this.publishScene == compatConfig.publishScene && this.viewType == compatConfig.viewType;
    }

    public int hashCode() {
        String str = this.customKeyBoardTag;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + (this.needNotifyPublishComment ? 1231 : 1237)) * 31;
        CommentMobParameters commentMobParameters = this.a;
        int iHashCode2 = (iHashCode + (commentMobParameters == null ? 0 : commentMobParameters.hashCode())) * 31;
        CommentPublishScene commentPublishScene = this.publishScene;
        return ((iHashCode2 + (commentPublishScene != null ? commentPublishScene.hashCode() : 0)) * 31) + this.viewType;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CompatConfig(customKeyBoardTag=");
        sb.append(this.customKeyBoardTag);
        sb.append(", needNotifyPublishComment=");
        sb.append(this.needNotifyPublishComment);
        sb.append(", commentMobParameters=");
        sb.append(this.a);
        sb.append(", publishScene=");
        sb.append(this.publishScene);
        sb.append(", viewType=");
        sb.append(this.viewType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final CommentMobParameters getCommentMobParameters() {
        return this.a;
    }

    public final String getCustomKeyBoardTag() {
        return this.customKeyBoardTag;
    }

    public final boolean getNeedNotifyPublishComment() {
        return this.needNotifyPublishComment;
    }

    public final CommentPublishScene getPublishScene() {
        return this.publishScene;
    }

    public final int getViewType() {
        return this.viewType;
    }

    public CompatConfig() {
        this(null, true, null, null, 32);
    }

    public final void setCommentMobParameters(CommentMobParameters commentMobParameters) {
        this.a = commentMobParameters;
    }

    public final void setCustomKeyBoardTag(String str) {
        this.customKeyBoardTag = str;
    }

    public final void setNeedNotifyPublishComment(boolean z) {
        this.needNotifyPublishComment = z;
    }

    public CompatConfig(String str, boolean z, CommentMobParameters commentMobParameters, CommentPublishScene commentPublishScene, int i) {
        this.customKeyBoardTag = str;
        this.needNotifyPublishComment = z;
        this.a = commentMobParameters;
        this.publishScene = commentPublishScene;
        this.viewType = i;
    }
}
