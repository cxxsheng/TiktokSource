package com.ss.android.ugc.aweme.di;

import X.C1047160dFP;
import android.content.Context;
import com.ss.android.ugc.aweme.comment.list.ICommentPostingManager;
import com.ss.android.ugc.aweme.comment.model.Comment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes18.dex */
public class CommentPostingManagerImpl implements ICommentPostingManager {
    public static volatile CommentPostingManagerImpl LIZIZ;
    public final C1047160dFP LIZ = C1047160dFP.LIZ;

    public static CommentPostingManagerImpl LIZ() {
        if (LIZIZ == null) {
            synchronized (CommentPostingManagerImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new CommentPostingManagerImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.comment.list.ICommentPostingManager
    public final void commentRetrySendMob(Integer num) {
        this.LIZ.commentRetrySendMob(num);
    }

    @Override // com.ss.android.ugc.aweme.comment.list.ICommentPostingManager
    public final Comment getFakeComment(String str) {
        return this.LIZ.getFakeComment(str);
    }

    @Override // com.ss.android.ugc.aweme.comment.list.ICommentPostingManager
    public final int getPosition(Comment comment) {
        return this.LIZ.getPosition(comment);
    }

    @Override // com.ss.android.ugc.aweme.comment.list.ICommentPostingManager
    public final boolean isDuringPosting(Comment comment) {
        return this.LIZ.isDuringPosting(comment);
    }

    @Override // com.ss.android.ugc.aweme.comment.list.ICommentPostingManager
    public final boolean isRetrying(Comment comment) {
        return this.LIZ.isRetrying(comment);
    }

    @Override // com.ss.android.ugc.aweme.comment.list.ICommentPostingManager
    public final void remove(Comment comment) {
        this.LIZ.remove(comment);
    }

    @Override // com.ss.android.ugc.aweme.comment.list.ICommentPostingManager
    public final void setComment(Comment comment) {
        this.LIZ.setComment(comment);
    }

    @Override // com.ss.android.ugc.aweme.comment.list.ICommentPostingManager
    public final void setFailed(Comment comment) {
        this.LIZ.setFailed(comment);
    }

    @Override // com.ss.android.ugc.aweme.comment.list.ICommentPostingManager
    public final void setPosted(Comment comment) {
        this.LIZ.setPosted(comment);
    }

    @Override // com.ss.android.ugc.aweme.comment.list.ICommentPostingManager
    public final void setPosting(Comment comment) {
        this.LIZ.setPosting(comment);
    }

    @Override // com.ss.android.ugc.aweme.comment.list.ICommentPostingManager
    public final long publishFailDelayTime(Comment comment, Exception exc) {
        return this.LIZ.publishFailDelayTime(comment, exc);
    }

    @Override // com.ss.android.ugc.aweme.comment.list.ICommentPostingManager
    public final void setPosition(Comment comment, int i) {
        this.LIZ.setPosition(comment, i);
    }

    @Override // com.ss.android.ugc.aweme.comment.list.ICommentPostingManager
    public final boolean isDuringPostingAndRetryOrToast(Comment comment, Context context, Function0<Unit> function0) {
        return this.LIZ.isDuringPostingAndRetryOrToast(comment, context, function0);
    }
}
