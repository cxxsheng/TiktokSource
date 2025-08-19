package com.ss.android.ugc.aweme.flowfeed.utils;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeed;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class k {
    public static final /* synthetic */ int LIZ = 0;

    public static Object LIZIZ(View view, Class type) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(type, "type");
        LinkedList linkedList = new LinkedList();
        while (!type.isAssignableFrom(view.getClass())) {
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    linkedList.offer(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i));
                }
            }
            view = (View) linkedList.poll();
            if (view == null) {
                return null;
            }
        }
        return view;
    }

    public static void LIZ(BaseFlowFeed flowFeed, Comment comment) {
        Intrinsics.checkNotNullParameter(flowFeed, "flowFeed");
        if (flowFeed.needUpdateComment() && comment != null && comment.getCommentAudio() == null) {
            if (flowFeed.getCommentList() == null) {
                flowFeed.setCommentList(new ArrayList());
            }
            if (flowFeed.getCommentList().contains(comment)) {
                return;
            }
            if (flowFeed instanceof FollowFeed) {
                FollowFeed followFeed = (FollowFeed) flowFeed;
                if (followFeed.isMomentStyle()) {
                    followFeed.getCommentList().add(comment);
                    return;
                }
            }
            flowFeed.getCommentList().add(0, comment);
        }
    }

    public static int LIZJ(BaseFlowFeed flowFeed, String str) {
        Intrinsics.checkNotNullParameter(flowFeed, "flowFeed");
        if (flowFeed.needUpdateComment() && !CollectionUtils.isEmpty(flowFeed.getCommentList())) {
            List<Comment> commentList = flowFeed.getCommentList();
            Intrinsics.checkNotNullExpressionValue(commentList, "getCommentList(...)");
            int i = 0;
            for (Object obj : commentList) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                Comment comment = (Comment) obj;
                if (comment != null && TextUtils.equals(comment.getCid(), str)) {
                    flowFeed.getCommentList().remove(i);
                    return i;
                }
                i = i2;
            }
            return -1;
        }
        return -1;
    }

    public static int LIZLLL(BaseFlowFeed flowFeed, String str, Boolean bool, int i) {
        Intrinsics.checkNotNullParameter(flowFeed, "flowFeed");
        if (flowFeed.needUpdateComment() && !CollectionUtils.isEmpty(flowFeed.getCommentList())) {
            List<Comment> commentList = flowFeed.getCommentList();
            Intrinsics.checkNotNullExpressionValue(commentList, "getCommentList(...)");
            int i2 = 0;
            for (Object obj : commentList) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                Comment comment = (Comment) obj;
                if (comment != null && TextUtils.equals(comment.getCid(), str)) {
                    if (bool == null || !bool.equals(Boolean.valueOf(comment.isUserDigged()))) {
                        CommentService.LIZ.getClass();
                        CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
                        flowFeed.getAwemeAuthorId();
                        commentServiceLLLL.LLLII(comment);
                        if (i > 0) {
                            comment.setDiggCount(i);
                            return i2;
                        }
                    }
                    return i2;
                }
                i2 = i3;
            }
            return -1;
        }
        return -1;
    }
}
