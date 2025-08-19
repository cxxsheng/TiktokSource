package com.ss.android.ugc.aweme.comment.list;

import android.content.Context;
import com.ss.android.ugc.aweme.comment.model.Comment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes18.dex */
public interface ICommentPostingManager {
    void commentRetrySendMob(Integer num);

    Comment getFakeComment(String str);

    int getPosition(Comment comment);

    boolean isDuringPosting(Comment comment);

    boolean isDuringPostingAndRetryOrToast(Comment comment, Context context, Function0<Unit> function0);

    boolean isRetrying(Comment comment);

    long publishFailDelayTime(Comment comment, Exception exc);

    void remove(Comment comment);

    void setComment(Comment comment);

    void setFailed(Comment comment);

    void setPosition(Comment comment, int i);

    void setPosted(Comment comment);

    void setPosting(Comment comment);
}
