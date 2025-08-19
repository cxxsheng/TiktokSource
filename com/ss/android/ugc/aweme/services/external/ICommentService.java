package com.ss.android.ugc.aweme.services.external;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;

/* loaded from: classes5.dex */
public interface ICommentService {
    Class<? extends FragmentActivity> getCommentActivityClass();

    CommentVideoModel getCommentVideoModel(PublishModel publishModel);

    boolean isCommentListPageFragment(Fragment fragment);

    boolean isCommentListPageFragmentShowing(Fragment fragment);

    boolean isPublishInCommentPanel(PublishModel publishModel);

    boolean isPublishInCommentPanel(Object obj);

    boolean isRecording();

    void sendPostCommentEvent(CommentVideoModel commentVideoModel);

    void setCommentActivityClass(Class<? extends FragmentActivity> cls);

    void updateVideoReplyPublishProgress(Context context, CommentVideoModel commentVideoModel, String str, Aweme aweme, int i, Comment comment);

    public static final class DefaultImpls {
        public static /* synthetic */ void updateVideoReplyPublishProgress$default(ICommentService iCommentService, Context context, CommentVideoModel commentVideoModel, String str, Aweme aweme, int i, Comment comment, int i2, Object obj) {
            if (obj == null) {
                if ((i2 & 32) != 0) {
                    comment = null;
                }
                iCommentService.updateVideoReplyPublishProgress(context, commentVideoModel, str, aweme, i, comment);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateVideoReplyPublishProgress");
        }
    }
}
