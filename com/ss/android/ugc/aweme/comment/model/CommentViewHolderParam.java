package com.ss.android.ugc.aweme.comment.model;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "ViewHolder状态对应的字段应放在View层通用数据CommentItemViewState中")
/* loaded from: classes18.dex */
public final class CommentViewHolderParam {
    public int commentAudioCurrentPlaybackTime;
    public int commentAudioDuration;
    public final List<Long> commentPublishRetryTime;
    public Boolean forceFolded;
    public Boolean isFolded;
    public boolean isFoldedByBury;
    public boolean isFromDiggGuide;
    public Boolean isLongComment;
    public Function0<Unit> onSpanClick;
    public Boolean singleLineFold;
    public String truncatedText;

    public CommentViewHolderParam() {
        this(null);
    }

    public final int LIZ() {
        return this.commentAudioCurrentPlaybackTime;
    }

    public final int LIZIZ() {
        return this.commentAudioDuration;
    }

    public final List<Long> LIZJ() {
        return this.commentPublishRetryTime;
    }

    public final Function0<Unit> LIZLLL() {
        return this.onSpanClick;
    }

    public final Boolean LJ() {
        return this.singleLineFold;
    }

    public final String LJFF() {
        return this.truncatedText;
    }

    public final boolean LJI() {
        return this.isFromDiggGuide;
    }

    public final Boolean getForceFolded() {
        return this.forceFolded;
    }

    public final Boolean isFolded() {
        return this.isFolded;
    }

    public final Boolean isLongComment() {
        return this.isLongComment;
    }

    public final void LJII(int i) {
        this.commentAudioCurrentPlaybackTime = i;
    }

    public final void LJIIIIZZ(int i) {
        this.commentAudioDuration = i;
    }

    public final void LJIIIZ(boolean z) {
        this.isFoldedByBury = z;
    }

    public final void LJIIJ(Boolean bool) {
        this.forceFolded = bool;
    }

    public final void LJIIJJI(boolean z) {
        this.isFromDiggGuide = z;
    }

    public final void setFolded(Boolean bool) {
        this.isFolded = bool;
    }

    public final void setLongComment(Boolean bool) {
        this.isLongComment = bool;
    }

    public final void setOnSpanClick(Function0<Unit> function0) {
        this.onSpanClick = function0;
    }

    public final void setSingleLineFold(Boolean bool) {
        this.singleLineFold = bool;
    }

    public final void setTruncatedText(String str) {
        this.truncatedText = str;
    }

    public CommentViewHolderParam(Object obj) {
        List<Long> commentPublishRetryTime = CollectionsKt__CollectionsKt.mutableListOf(0L, 1000L, 2000L, 5000L, Long.valueOf(ImSdkSlowDbOpCostLimitSettings.DEFAULT));
        Intrinsics.checkNotNullParameter(commentPublishRetryTime, "commentPublishRetryTime");
        this.isFolded = null;
        this.truncatedText = null;
        this.isLongComment = null;
        this.singleLineFold = null;
        this.onSpanClick = null;
        this.forceFolded = null;
        this.isFoldedByBury = false;
        this.isFromDiggGuide = false;
        this.commentAudioCurrentPlaybackTime = 0;
        this.commentAudioDuration = 0;
        this.commentPublishRetryTime = commentPublishRetryTime;
    }
}
