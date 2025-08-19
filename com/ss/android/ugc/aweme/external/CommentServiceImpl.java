package com.ss.android.ugc.aweme.external;

import X.C0RZI;
import X.InterfaceC1056080dTn;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.comment.list.ICommentListPageContainer;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.comment.param.PublishMobParam;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.external.ICommentService;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentServiceImpl implements ICommentService {
    public static final Lazy<CommentServiceImpl> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(355));
    public Class<? extends FragmentActivity> LIZ;

    @Override // com.ss.android.ugc.aweme.services.external.ICommentService
    public final Class<? extends FragmentActivity> getCommentActivityClass() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.external.ICommentService
    public final boolean isRecording() {
        if (C0RZI.LIZ() && !C0RZI.LIZ) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.external.ICommentService
    public final void setCommentActivityClass(Class<? extends FragmentActivity> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        this.LIZ = clazz;
    }

    @Override // com.ss.android.ugc.aweme.services.external.ICommentService
    public final boolean isCommentListPageFragment(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (!(fragment instanceof InterfaceC1056080dTn) && !(fragment instanceof ICommentListPageContainer)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.services.external.ICommentService
    public final boolean isPublishInCommentPanel(PublishModel publishModel) {
        Intrinsics.checkNotNullParameter(publishModel, "publishModel");
        CommentVideoModel commentVideoModel = getCommentVideoModel(publishModel);
        if (commentVideoModel == null || !commentVideoModel.getPublishInCommentPanel() || publishModel.getEditModel().fromDraft()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.services.external.ICommentService
    public final CommentVideoModel getCommentVideoModel(PublishModel publishModel) {
        Intrinsics.checkNotNullParameter(publishModel, "publishModel");
        if (publishModel.getEditModel() instanceof VideoPublishEditModel) {
            BaseShortVideoContext editModel = publishModel.getEditModel();
            Intrinsics.checkNotNull(editModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel");
            return ((VideoPublishEditModel) editModel).commentVideoModel;
        }
        if (publishModel.getEditModel() instanceof CreationData) {
            BaseShortVideoContext editModel2 = publishModel.getEditModel();
            Intrinsics.checkNotNull(editModel2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.infini.CreationData");
            return ((CreationData) editModel2).getCommentVideoModel();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.services.external.ICommentService
    public final boolean isCommentListPageFragmentShowing(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (fragment instanceof InterfaceC1056080dTn) {
            InterfaceC1056080dTn interfaceC1056080dTn = (InterfaceC1056080dTn) fragment;
            if (interfaceC1056080dTn.isShowing() || interfaceC1056080dTn.ji()) {
                return true;
            }
        }
        if ((fragment instanceof ICommentListPageContainer) && ((ICommentListPageContainer) fragment).isShowing()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.external.ICommentService
    public final boolean isPublishInCommentPanel(Object args) {
        CreationData creationData;
        CommentVideoModel commentVideoModel;
        Intrinsics.checkNotNullParameter(args, "args");
        if (args instanceof VideoPublishEditModel) {
            VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) args;
            CommentVideoModel commentVideoModel2 = videoPublishEditModel.commentVideoModel;
            if (commentVideoModel2 != null && commentVideoModel2.getPublishInCommentPanel() && !videoPublishEditModel.fromDraft()) {
                return true;
            }
            return false;
        }
        if ((args instanceof CreationData) && (commentVideoModel = (creationData = (CreationData) args).getCommentVideoModel()) != null && commentVideoModel.getPublishInCommentPanel() && !creationData.fromDraft()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.external.ICommentService
    public final void sendPostCommentEvent(CommentVideoModel commentVideoModel) {
        Aweme awemeById;
        String str;
        if (commentVideoModel != null) {
            CommentService commentServiceLLLL = com.ss.android.ugc.aweme.comment.CommentServiceImpl.LLLL();
            PublishMobParam publishMobParam = new PublishMobParam();
            IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
            if (iAwemeServiceLJIJI != null) {
                awemeById = iAwemeServiceLJIJI.getAwemeById(commentVideoModel.getAwemeId());
            } else {
                awemeById = null;
            }
            publishMobParam.LJ = awemeById;
            publishMobParam.LJIJI = commentVideoModel.getCommentMsg();
            publishMobParam.LJIIJJI = commentVideoModel.getEnterMethod();
            publishMobParam.LJJLIIIJ = "click_video_reply";
            publishMobParam.LJIIIZ = 2;
            String replyId = commentVideoModel.getReplyId();
            if (replyId != null && StringUtilsKt.isNonNullOrEmpty(replyId)) {
                str = "reply_to_reply";
            } else {
                str = "reply";
            }
            publishMobParam.LJJLI = str;
            publishMobParam.LJJZ.put("comment_type", UGCMonitor.TYPE_VIDEO);
            Comment comment = new Comment();
            comment.setCid(commentVideoModel.getCommentId());
            User user = new User();
            user.setUid(commentVideoModel.getUserId());
            user.setFollowerStatus(commentVideoModel.getFollowerStatus());
            user.setFollowStatus(commentVideoModel.getFollowStatus());
            comment.setUser(user);
            publishMobParam.LJI = comment;
            commentServiceLLLL.LJJLJLI(publishMobParam);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.ICommentService
    public final void updateVideoReplyPublishProgress(Context context, CommentVideoModel commentVideoModel, String str, Aweme aweme, int i, Comment comment) {
        Context currentActivity = context;
        CommentService commentServiceLLLL = com.ss.android.ugc.aweme.comment.CommentServiceImpl.LLLL();
        if (currentActivity == null && (currentActivity = AppMonitor.INSTANCE.getCurrentActivity()) == null) {
            currentActivity = ActivityStack.getTopActivity();
        }
        commentServiceLLLL.LJLIL(currentActivity, commentVideoModel, str, aweme, i, comment);
    }
}
