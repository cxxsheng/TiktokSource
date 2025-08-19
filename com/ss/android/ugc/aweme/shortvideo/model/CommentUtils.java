package com.ss.android.ugc.aweme.shortvideo.model;

import android.text.TextUtils;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class CommentUtils {
    public static final CommentUtils INSTANCE = new CommentUtils();

    @JvmStatic
    public static final boolean LIZJ(ShortVideoContext shortVideoContext) {
        if (shortVideoContext == null) {
            return false;
        }
        if ((!Intrinsics.areEqual("comment_reply", shortVideoContext.getEditReportModel().getShootWay()) && !Intrinsics.areEqual(UGCMonitor.TYPE_WENDA_ANSWER, shortVideoContext.getEditReportModel().getShootWay()) && !Intrinsics.areEqual("video_reply", shortVideoContext.getEditReportModel().getShootWay())) || shortVideoContext.s == null) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LIZLLL(VideoPublishEditModel videoPublishEditModel) {
        if (videoPublishEditModel == null) {
            return false;
        }
        if ((!Intrinsics.areEqual("comment_reply", videoPublishEditModel.getEditReportModel().getShootWay()) && !Intrinsics.areEqual(UGCMonitor.TYPE_WENDA_ANSWER, videoPublishEditModel.getEditReportModel().getShootWay()) && !Intrinsics.areEqual("video_reply", videoPublishEditModel.getEditReportModel().getShootWay())) || videoPublishEditModel.commentVideoModel == null) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LIZIZ(CommentVideoModel commentVideoModel) {
        if (commentVideoModel == null || 2 == commentVideoModel.getReplyAwemeVersion()) {
            return false;
        }
        if ((TextUtils.isEmpty(commentVideoModel.getUserName()) || ((TextUtils.isEmpty(commentVideoModel.getCommentMsg()) && commentVideoModel.getEmoji() == null) || TextUtils.isEmpty(commentVideoModel.getAwemeId()) || TextUtils.isEmpty(commentVideoModel.getUserId()))) && !commentVideoModel.isVideoReply()) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final void LIZ(CommentVideoModel commentVideoModel, EventMapBuilder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        if (commentVideoModel != null && commentVideoModel.getType() == 5) {
            builder.appendParam("from_group_id", commentVideoModel.getAwemeId());
            builder.appendParam("is_author", commentVideoModel.getCommentSelf());
            builder.appendParam("relation_tag", commentVideoModel.getCommentRelationTag());
            builder.appendParam("enter_method", commentVideoModel.getEnterMethod());
        }
    }
}
