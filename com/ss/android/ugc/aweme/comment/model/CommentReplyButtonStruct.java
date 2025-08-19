package com.ss.android.ugc.aweme.comment.model;

import X.InterfaceC1043920dAB;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.experiment.CommentFeatureSettingsForForceReplyList;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes18.dex */
public final class CommentReplyButtonStruct implements ICommentItem, InterfaceC1043920dAB {
    public static final Companion Companion = new Companion();
    public int buttonStatus;
    public boolean clicked;
    public long cursor;
    public String id;
    public boolean isHasMore;
    public boolean isPreload;
    public int mExpandSize;
    public int mTopSize;
    public Comment parentComment;
    public ReplyRequestType preloadType;
    public long replyCommentTotal;
    public List<Comment> replyComments;
    public int replyListCursor;
    public String sortLogId;
    public String topIds;
    public int viewType;

    public static final class Companion {
    }

    public final void LJIIZILJ() {
        this.clicked = true;
    }

    public final int LIZIZ() {
        return this.buttonStatus;
    }

    public final boolean LIZJ() {
        return this.clicked;
    }

    public final long LIZLLL() {
        return this.cursor;
    }

    public final int LJ() {
        return this.mExpandSize;
    }

    public final Comment LJFF() {
        return this.parentComment;
    }

    public final ReplyRequestType LJIIIIZZ() {
        return this.preloadType;
    }

    public final long LJIIIZ() {
        return this.replyCommentTotal;
    }

    public final int LJIIJ() {
        return this.replyListCursor;
    }

    public final String LJIIJJI() {
        return this.sortLogId;
    }

    public final String LJIIL() {
        return this.topIds;
    }

    public final int LJIILIIL() {
        return this.mTopSize;
    }

    public final boolean LJIILJJIL() {
        return this.isHasMore;
    }

    public final boolean LJIILL() {
        return this.isPreload;
    }

    @Override // com.ss.android.ugc.aweme.comment.api.ICommentItem
    public final String getId() {
        return this.id;
    }

    @Override // com.ss.android.ugc.aweme.comment.api.ICommentItem
    public final int getViewType() {
        return this.viewType;
    }

    public final int hashCode() {
        return this.id.hashCode();
    }

    public final String LJI() {
        String cid;
        Comment comment = this.parentComment;
        if (comment == null || (cid = comment.getCid()) == null) {
            return "";
        }
        return cid;
    }

    public final String LJII() {
        Comment comment = this.parentComment;
        if (comment != null) {
            return comment.getSortTags();
        }
        return null;
    }

    @Deprecated(message = "")
    public CommentReplyButtonStruct() {
        this.viewType = 11;
        this.id = "";
        this.topIds = "";
        this.isHasMore = true;
    }

    public final void LJIILLIIL(int i) {
        this.buttonStatus = i;
    }

    public final void LJIJ(long j) {
        this.cursor = j;
    }

    public final void LJIJJ(boolean z) {
        this.isHasMore = z;
    }

    public final void LJIJJLI(boolean z) {
        this.isPreload = z;
    }

    public final void LJIL(ReplyRequestType replyRequestType) {
        this.preloadType = replyRequestType;
    }

    public final void LJJ(long j) {
        this.replyCommentTotal = j;
    }

    public final void LJJI(String str) {
        this.sortLogId = str;
    }

    public final void LIZ(int i) {
        this.mExpandSize += i;
    }

    public final void LJIJI(int i) {
        this.mExpandSize = RangesKt___RangesKt.coerceAtLeast(i, 0);
    }

    public final void LJJIFFI(int i) {
        this.mTopSize = RangesKt___RangesKt.coerceAtLeast(i, 0);
    }

    @Override // X.InterfaceC1043920dAB
    public final void setId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.id = str;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(CommentReplyButtonStruct.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.comment.model.CommentReplyButtonStruct");
        CommentReplyButtonStruct commentReplyButtonStruct = (CommentReplyButtonStruct) obj;
        if (Intrinsics.areEqual(this.id, commentReplyButtonStruct.id) && this.buttonStatus == commentReplyButtonStruct.buttonStatus) {
            return true;
        }
        return false;
    }

    public CommentReplyButtonStruct(int i, Comment comment, String cid) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(comment, "comment");
        Intrinsics.checkNotNullParameter(cid, "cid");
        this.viewType = 11;
        this.id = "";
        this.topIds = "";
        this.isHasMore = true;
        this.parentComment = comment;
        if (StringUtilsKt.isNonNullOrEmpty(cid)) {
            this.id = cid;
        } else {
            setId(String.valueOf(i));
        }
        List<Comment> replyComments = comment.getReplyComments();
        if (replyComments != null) {
            int size = replyComments.size();
            StringBuilder sb = new StringBuilder();
            for (int i2 = 0; i2 < size; i2++) {
                if (i2 > 0) {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
                sb.append(replyComments.get(i2).getCid());
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            this.topIds = string;
            Integer topCount = comment.getTopCount();
            if (topCount != null) {
                iIntValue = topCount.intValue();
            } else {
                iIntValue = size;
            }
            this.mTopSize = iIntValue;
            this.mExpandSize = size;
            if (((Boolean) CommentFeatureSettingsForForceReplyList.LIZ.getValue()).booleanValue()) {
                this.cursor = comment.getReplyListCursor() != null ? r0.intValue() : 0L;
                Integer replyListCursor = comment.getReplyListCursor();
                this.replyListCursor = replyListCursor != null ? replyListCursor.intValue() : 0;
            } else {
                this.cursor = 0L;
            }
        }
        this.replyCommentTotal = comment.getReplyCommentTotal();
    }
}
