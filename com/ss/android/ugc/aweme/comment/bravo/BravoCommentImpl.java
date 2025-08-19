package com.ss.android.ugc.aweme.comment.bravo;

import X.C1058910dYM;
import com.ss.android.ugc.aweme.comment.api.bravo.BravoComment;
import com.ss.android.ugc.aweme.comment.api.bravo.ICommentController;
import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoConfig;
import com.ss.android.ugc.aweme.comment.bravo.comment.CommentControllerImpl;
import com.ss.android.ugc.aweme.comment.bravo.input.InputControllerImpl;
import com.ss.android.ugc.aweme.comment.bravo.longpanel.CommentLongPanelControllerImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class BravoCommentImpl implements BravoComment {
    public static volatile BravoCommentImpl LIZ;

    public static BravoCommentImpl LIZLLL() {
        if (LIZ == null) {
            synchronized (BravoCommentImpl.class) {
                if (LIZ == null) {
                    LIZ = new BravoCommentImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.comment.api.bravo.BravoComment
    public final InputControllerImpl LIZ() {
        return new InputControllerImpl();
    }

    @Override // com.ss.android.ugc.aweme.comment.api.bravo.BravoComment
    public final CommentLongPanelControllerImpl LIZJ() {
        return new CommentLongPanelControllerImpl();
    }

    @Override // com.ss.android.ugc.aweme.comment.api.bravo.BravoComment
    public final ICommentController createCommentController() {
        return new CommentControllerImpl();
    }

    @Override // com.ss.android.ugc.aweme.comment.api.bravo.BravoComment
    public final C1058910dYM LIZIZ(BravoConfig context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C1058910dYM();
    }
}
