package com.ss.android.ugc.aweme.commerce.sdk.commentlist.manager.bravo;

import X.C1046450dEG;
import X.C1047160dFP;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.list.ICommentPostingManager;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentResponse;
import com.ss.android.ugc.aweme.comment.param.CommentPublishParameters;
import com.ss.android.ugc.aweme.comment.param.PublishMobParam;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.commerce.sdk.commentlist.manager.PostCommentManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.ALambdaS1010S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.ALambdaS961S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class InputControllerBravo {
    public final PostCommentManager LIZ;
    public final Fragment LIZIZ;
    public final C1046450dEG LIZJ;
    public final ICommentPostingManager LIZLLL;
    public final Lazy LJ;
    public final Function1<Comment, Unit> LJFF;
    public final Function2<CommentResponse, CommentPublishParameters, Unit> LJI;
    public final Function3<Exception, Integer, Comment, Unit> LJII;
    public final Function1<PublishMobParam, Unit> LJIIIIZZ;
    public final Function2<String, Integer, Unit> LJIIIZ;
    public final Function2<Comment, Boolean, Unit> LJIIJ;
    public final Function1<Boolean, Comment> LJIIJJI;
    public final Function1<Boolean, Unit> LJIIL;

    public InputControllerBravo(PostCommentManager postCommentManager, Fragment fragment, C1046450dEG c1046450dEG) {
        Intrinsics.checkNotNullParameter(postCommentManager, "postCommentManager");
        this.LIZ = postCommentManager;
        this.LIZIZ = fragment;
        this.LIZJ = c1046450dEG;
        CommentService.LIZ.getClass();
        CommentServiceImpl.LLLL().LJJLIIIJILLIZJL();
        this.LIZLLL = C1047160dFP.LIZ;
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(239));
        this.LJFF = new ALambdaS908S0100000_24(this, 342);
        this.LJI = new ALambdaS961S0100000_24(this, 39);
        this.LJII = new ALambdaS1010S0100000_24(this, 12);
        this.LJIIIIZZ = new ALambdaS908S0100000_24(this, 340);
        this.LJIIIZ = new ALambdaS961S0100000_24(this, 38);
        this.LJIIJ = new ALambdaS961S0100000_24(this, 40);
        this.LJIIJJI = new ALambdaS908S0100000_24(this, 339);
        this.LJIIL = new ALambdaS908S0100000_24(this, 341);
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0141  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.ss.android.ugc.aweme.comment.model.Comment r26, com.ss.android.ugc.aweme.comment.statistics.CommentMobParameters r27, X.InterfaceC1052840dOZ r28, final java.lang.Boolean r29) {
        /*
            Method dump skipped, instructions count: 325
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.commentlist.manager.bravo.InputControllerBravo.LIZ(com.ss.android.ugc.aweme.comment.model.Comment, com.ss.android.ugc.aweme.comment.statistics.CommentMobParameters, X.0dOZ, java.lang.Boolean):void");
    }
}
