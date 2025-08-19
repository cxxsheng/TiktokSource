package com.ss.android.ugc.aweme.comment.ui;

import X.C1056400dUJ;
import X.InterfaceC1053180dP7;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;

/* loaded from: classes18.dex */
public final class CommentListPageRouter {
    public static long LIZ;
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(207));

    public static CommentListPageFragment LIZJ(Context context) {
        CommentListPageFragment commentListPageFragmentLIZIZ = LIZIZ(context);
        if (commentListPageFragmentLIZIZ != null && commentListPageFragmentLIZIZ.isShowing()) {
            return commentListPageFragmentLIZIZ;
        }
        return null;
    }

    @JvmStatic
    public static final boolean LJ(Context context) {
        CommentListPageFragment commentListPageFragmentLIZIZ = LIZIZ(context);
        if (commentListPageFragmentLIZIZ != null && commentListPageFragmentLIZIZ.isShowing()) {
            return true;
        }
        return false;
    }

    public static FragmentActivity LIZLLL(Context context) {
        if (context == null) {
            return null;
        }
        if (context instanceof FragmentActivity) {
            return (FragmentActivity) context;
        }
        if (!(context instanceof ContextWrapper)) {
            return null;
        }
        return LIZLLL(((ContextWrapper) context).getBaseContext());
    }

    public static boolean LJFF(Context context) {
        InterfaceC1053180dP7 interfaceC1053180dP7 = (InterfaceC1053180dP7) C1056400dUJ.LIZ(InterfaceC1053180dP7.class, LIZJ(context));
        if (interfaceC1053180dP7 != null && interfaceC1053180dP7.tX0()) {
            return true;
        }
        return false;
    }

    public static CommentListPageFragment LJI(VideoCommentPageParam videoCommentPageParam) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("id", videoCommentPageParam);
        CommentListPageFragment commentListPageFragment = new CommentListPageFragment();
        commentListPageFragment.setArguments(bundle);
        return commentListPageFragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.comment.ui.CommentListPageFragment LIZIZ(android.content.Context r5) {
        /*
            androidx.fragment.app.FragmentActivity r5 = LIZLLL(r5)
            r3 = 0
            if (r5 == 0) goto L33
            boolean r0 = r5 instanceof X.InterfaceC1053130dP2
            java.lang.String r4 = "comment_page"
            if (r0 == 0) goto L34
            r2 = r5
            X.0dP2 r2 = (X.InterfaceC1053130dP2) r2
            com.ss.android.ugc.aweme.live.ShortVideoRoomType r1 = r2.LLJJIJI()
            com.ss.android.ugc.aweme.live.ShortVideoRoomType r0 = com.ss.android.ugc.aweme.live.ShortVideoRoomType.ACQUAINTANCE_PUBLIC
            if (r1 != r0) goto L34
            X.0dP3 r0 = r2.K()
            if (r0 == 0) goto L34
            X.0dP3 r0 = r2.K()
            if (r0 == 0) goto L5a
            androidx.fragment.app.FragmentManager r0 = r0.LIZ
            if (r0 == 0) goto L5a
            androidx.fragment.app.Fragment r1 = r0.findFragmentByTag(r4)
        L2c:
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.comment.ui.CommentListPageFragment
            if (r0 == 0) goto L33
            r3 = r1
            com.ss.android.ugc.aweme.comment.ui.CommentListPageFragment r3 = (com.ss.android.ugc.aweme.comment.ui.CommentListPageFragment) r3
        L33:
            return r3
        L34:
            com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate r1 = com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate.INSTANCE
            java.lang.String r0 = "compilation_comment_split_container"
            boolean r0 = r1.LJIILL(r5, r0)
            if (r0 != 0) goto L4f
            java.lang.String r0 = "profile_split_container_comment"
            boolean r0 = r1.LJIILL(r5, r0)
            if (r0 != 0) goto L4f
            androidx.fragment.app.FragmentManager r0 = r5.getSupportFragmentManager()
            androidx.fragment.app.Fragment r1 = r0.findFragmentByTag(r4)
            goto L2c
        L4f:
            androidx.fragment.app.Fragment r1 = r1.LJIIL(r5)
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.comment.ui.CommentListPageFragment
            if (r0 == 0) goto L5a
            com.ss.android.ugc.aweme.comment.ui.CommentListPageFragment r1 = (com.ss.android.ugc.aweme.comment.ui.CommentListPageFragment) r1
            goto L2c
        L5a:
            r1 = r3
            goto L2c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.ui.CommentListPageRouter.LIZIZ(android.content.Context):com.ss.android.ugc.aweme.comment.ui.CommentListPageFragment");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0508  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0512  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x056d  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x057a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Pair LIZ(androidx.fragment.app.FragmentActivity r30, com.ss.android.ugc.aweme.comment.root.CommentRoot r31, X.InterfaceC2238708j8 r32, com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam r33, boolean r34) {
        /*
            Method dump skipped, instructions count: 1535
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.ui.CommentListPageRouter.LIZ(androidx.fragment.app.FragmentActivity, com.ss.android.ugc.aweme.comment.root.CommentRoot, X.08j8, com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam, boolean):kotlin.Pair");
    }
}
