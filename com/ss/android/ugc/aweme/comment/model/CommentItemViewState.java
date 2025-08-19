package com.ss.android.ugc.aweme.comment.model;

import X.InterfaceC1040120d43;
import X.InterfaceC1043920dAB;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.param.PublishGuideType;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentItemViewState implements ICommentItem, InterfaceC1040120d43, InterfaceC1043920dAB, Cloneable {
    public final Comment comment;
    public int commentAudioCurrentPlaybackTime;
    public int commentImageLoadState;
    public CommentTranslateParam commentTranslateParam;
    public int diggCmtGuideStatus;
    public Boolean forceFolded;
    public int imageCmtPublishProgress;
    public boolean isDiggCmtGuideShowing;
    public boolean isDisplayReplyGuideBox;
    public boolean isFirstCmtPublishCheck;
    public Boolean isFolded;
    public boolean isFoldedByBury;
    public boolean isHintShowing;
    public Boolean isLongComment;
    public boolean isNeedHint;
    public boolean isUnBurying;
    public boolean needPublishModelGuide;
    public Function0<Unit> onSpanClick;
    public Long originReplyCmtCount;
    public String parentSortTags;
    public PublishGuideType publishGuideShownType;
    public String publishModelGuideToast;
    public PublishGuideType publishModelGuideToastType;
    public int replyCommentType;
    public Boolean singleLineFold;
    public String timeFormat;
    public String truncatedText;

    public final void LJJ() {
        this.commentAudioCurrentPlaybackTime = 0;
    }

    public final int LIZ() {
        return this.commentImageLoadState;
    }

    public final CommentTranslateParam LIZIZ() {
        return this.commentTranslateParam;
    }

    public final int LIZJ() {
        return this.diggCmtGuideStatus;
    }

    public final int LJFF() {
        return this.imageCmtPublishProgress;
    }

    public final boolean LJII() {
        return this.needPublishModelGuide;
    }

    public final PublishGuideType LJIIIIZZ() {
        return this.publishGuideShownType;
    }

    public final String LJIIIZ() {
        return this.publishModelGuideToast;
    }

    public final PublishGuideType LJIIJJI() {
        return this.publishModelGuideToastType;
    }

    public final boolean LJIILIIL() {
        return this.isDiggCmtGuideShowing;
    }

    public final boolean LJIILL() {
        return this.isDisplayReplyGuideBox;
    }

    public final boolean LJIIZILJ() {
        return this.isFirstCmtPublishCheck;
    }

    public final boolean LJIJJ() {
        return this.isFoldedByBury;
    }

    public final boolean LJIJJLI() {
        return this.isHintShowing;
    }

    public final boolean LJIL() {
        return this.isNeedHint;
    }

    @Override // X.InterfaceC1040120d43
    public final Comment getComment() {
        return this.comment;
    }

    public CommentItemViewState() {
        this(null);
    }

    public final Object clone() {
        Comment commentM814clone;
        Comment comment = this.comment;
        if (comment != null) {
            commentM814clone = comment.m814clone();
        } else {
            commentM814clone = null;
        }
        return new CommentItemViewState(commentM814clone);
    }

    @Override // com.ss.android.ugc.aweme.comment.api.ICommentItem
    public final String getId() {
        String cid;
        Comment comment = this.comment;
        if (comment == null || (cid = comment.getCid()) == null) {
            return "";
        }
        return cid;
    }

    @Override // com.ss.android.ugc.aweme.comment.api.ICommentItem
    public final int getViewType() {
        Comment comment = this.comment;
        if (comment != null) {
            return comment.getCommentType();
        }
        return 0;
    }

    public final int hashCode() {
        String cid;
        String cid2;
        Comment comment = this.comment;
        if (comment != null) {
            cid = comment.getCid();
        } else {
            cid = null;
        }
        if (cid == null || (cid2 = this.comment.getCid()) == null) {
            return 0;
        }
        return cid2.hashCode();
    }

    public final void LJJI(int i) {
        this.commentImageLoadState = i;
    }

    public final void LJJIIJ(boolean z) {
        this.isDiggCmtGuideShowing = z;
    }

    public final void LJJIIZ(int i) {
        this.diggCmtGuideStatus = i;
    }

    public final void LJJIIZI(boolean z) {
        this.isDisplayReplyGuideBox = z;
    }

    public final void LJJIJIIJIL(boolean z) {
        this.isFirstCmtPublishCheck = z;
    }

    public final void LJJIJIL(boolean z) {
        this.isFoldedByBury = z;
    }

    public final void LJJIJL(boolean z) {
        this.isHintShowing = z;
    }

    public final void LJJIL(boolean z) {
        this.isNeedHint = z;
    }

    public final void LJJIZ(boolean z) {
        this.needPublishModelGuide = z;
    }

    public final void LJJJIL(String str) {
        this.publishModelGuideToast = str;
    }

    public final void LJJJJI(boolean z) {
        this.isUnBurying = z;
    }

    public final void LJJII(CommentTranslateParam commentTranslateParam) {
        Intrinsics.checkNotNullParameter(commentTranslateParam, "<set-?>");
        this.commentTranslateParam = commentTranslateParam;
    }

    public final void LJJJ(PublishGuideType publishGuideType) {
        Intrinsics.checkNotNullParameter(publishGuideType, "<set-?>");
        this.publishGuideShownType = publishGuideType;
    }

    public final void LJJJJ(PublishGuideType publishGuideType) {
        Intrinsics.checkNotNullParameter(publishGuideType, "<set-?>");
        this.publishModelGuideToastType = publishGuideType;
    }

    public final void LJJJJIZL(int i) {
        Comment comment = this.comment;
        if (comment != null) {
            comment.setCommentType(i);
        }
    }

    @Override // X.InterfaceC1043920dAB
    public final void setId(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        Comment comment = this.comment;
        if (comment != null) {
            comment.setCid(value);
        }
    }

    public CommentItemViewState(Comment comment) {
        this.comment = comment;
        this.isFirstCmtPublishCheck = true;
        this.timeFormat = "";
        this.originReplyCmtCount = 0L;
        this.imageCmtPublishProgress = -1000;
        this.commentTranslateParam = new CommentTranslateParam(null);
        PublishGuideType publishGuideType = PublishGuideType.NO;
        this.publishModelGuideToastType = publishGuideType;
        this.publishGuideShownType = publishGuideType;
    }

    public final boolean equals(Object obj) {
        Comment comment;
        String fakeId;
        String cid;
        if (this == obj) {
            return true;
        }
        if (obj != null && Intrinsics.areEqual(CommentItemViewState.class, obj.getClass())) {
            CommentItemViewState commentItemViewState = (CommentItemViewState) obj;
            Comment comment2 = this.comment;
            String fakeId2 = null;
            if ((comment2 == null || comment2.getCid() == null) && ((comment = commentItemViewState.comment) == null || comment.getCid() == null)) {
                Comment comment3 = this.comment;
                if (comment3 != null) {
                    fakeId = comment3.getFakeId();
                } else {
                    fakeId = null;
                }
                Comment comment4 = commentItemViewState.comment;
                if (comment4 != null) {
                    fakeId2 = comment4.getFakeId();
                }
                return TextUtils.equals(fakeId, fakeId2);
            }
            Comment comment5 = this.comment;
            if (comment5 != null) {
                cid = comment5.getCid();
            } else {
                cid = null;
            }
            Comment comment6 = commentItemViewState.comment;
            if (comment6 != null) {
                fakeId2 = comment6.getCid();
            }
            return TextUtils.equals(cid, fakeId2);
        }
        return false;
    }

    public CommentItemViewState(int i, Comment comment) {
        this(comment);
        LJJJJIZL(i);
    }
}
