package com.ss.android.ugc.aweme.comment.api.bravo;

import X.C1058910dYM;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoConfig;
import com.ss.android.ugc.aweme.comment.bravo.BravoCommentImpl;
import com.ss.android.ugc.aweme.comment.bravo.input.InputControllerImpl;
import com.ss.android.ugc.aweme.comment.bravo.longpanel.CommentLongPanelControllerImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public interface BravoComment {
    public static final Companion Companion = Companion.LIZ;

    InputControllerImpl LIZ();

    C1058910dYM LIZIZ(BravoConfig bravoConfig);

    CommentLongPanelControllerImpl LIZJ();

    ICommentController createCommentController();

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();

        public final BravoComment get() {
            BravoComment bravoCommentLIZLLL;
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(BravoComment.class, false);
            if (serviceFromMap != null) {
                bravoCommentLIZLLL = (BravoComment) serviceFromMap;
            } else {
                bravoCommentLIZLLL = BravoCommentImpl.LIZLLL();
            }
            Intrinsics.checkNotNullExpressionValue(bravoCommentLIZLLL, "getService(...)");
            return bravoCommentLIZLLL;
        }
    }
}
