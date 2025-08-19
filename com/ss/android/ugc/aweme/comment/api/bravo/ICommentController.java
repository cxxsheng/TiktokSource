package com.ss.android.ugc.aweme.comment.api.bravo;

import X.C1058920dYN;
import X.InterfaceC1056080dTn;
import X.InterfaceC1058130dX6;
import X.InterfaceC1058140dX7;
import X.InterfaceC2209508eQ;
import android.app.Activity;
import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoCommentConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoConfig;
import com.ss.android.ugc.aweme.comment.bravo.comment.CommentControllerImpl;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.ui.CommentListFragment;

/* loaded from: classes18.dex */
public interface ICommentController {
    InterfaceC1056080dTn LIZ();

    C1058920dYN LIZIZ();

    CommentListFragment LIZJ(BravoConfig bravoConfig, BravoCommentConfig bravoCommentConfig);

    CommentControllerImpl LIZLLL(Activity activity, BravoConfig bravoConfig, BravoCommentConfig bravoCommentConfig, Comment comment);

    CommentControllerImpl LJ(Activity activity, BravoConfig bravoConfig, BravoCommentConfig bravoCommentConfig, InterfaceC2209508eQ interfaceC2209508eQ, InterfaceC1058130dX6 interfaceC1058130dX6, InterfaceC1058140dX7 interfaceC1058140dX7);

    /* loaded from: classes6.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ ICommentController showCommentPanel$default(ICommentController iCommentController, Activity activity, BravoConfig bravoConfig, BravoCommentConfig bravoCommentConfig, Comment comment, int i, Object obj) {
            if (obj == null) {
                if ((i & 8) != 0) {
                    comment = null;
                }
                return iCommentController.LIZLLL(activity, bravoConfig, bravoCommentConfig, comment);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showCommentPanel");
        }
    }
}
