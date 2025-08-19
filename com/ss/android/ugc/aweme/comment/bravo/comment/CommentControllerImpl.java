package com.ss.android.ugc.aweme.comment.bravo.comment;

import X.C1048690dHs;
import X.C1056200dTz;
import X.C1058920dYN;
import X.C1058940dYP;
import X.InterfaceC1056080dTn;
import X.InterfaceC1058130dX6;
import X.InterfaceC1058140dX7;
import X.InterfaceC2209508eQ;
import android.app.Activity;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.api.bravo.ICommentController;
import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoCommentConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoConfig;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.ui.CommentListFragment;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS1010S0100000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentControllerImpl implements ICommentController {
    public InterfaceC1056080dTn LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 258));

    @Override // com.ss.android.ugc.aweme.comment.api.bravo.ICommentController
    public final InterfaceC1056080dTn LIZ() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.comment.api.bravo.ICommentController
    public final C1058920dYN LIZIZ() {
        return LJFF();
    }

    public final C1058920dYN LJFF() {
        return (C1058920dYN) this.LIZIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.comment.api.bravo.ICommentController
    public final CommentListFragment LIZJ(BravoConfig bravoConfig, BravoCommentConfig bravoCommentConfig) {
        Intrinsics.checkNotNullParameter(bravoConfig, "bravoConfig");
        Intrinsics.checkNotNullParameter(bravoCommentConfig, "bravoCommentConfig");
        return C1048690dHs.LIZIZ(C1056200dTz.LIZIZ(bravoCommentConfig, bravoConfig, LJFF()), C1056200dTz.LIZ(bravoConfig, bravoCommentConfig.LIZIZ), bravoCommentConfig.LIZLLL.LJJII);
    }

    @Override // com.ss.android.ugc.aweme.comment.api.bravo.ICommentController
    public final CommentControllerImpl LIZLLL(Activity activity, BravoConfig bravoConfig, BravoCommentConfig bravoCommentConfig, Comment comment) {
        Intrinsics.checkNotNullParameter(bravoConfig, "bravoConfig");
        Intrinsics.checkNotNullParameter(bravoCommentConfig, "bravoCommentConfig");
        LJI(activity, bravoConfig, bravoCommentConfig, new C1058940dYP(null, null, null, comment, 7));
        return this;
    }

    public final void LJI(Activity activity, BravoConfig bravoConfig, BravoCommentConfig bravoCommentConfig, C1058940dYP c1058940dYP) {
        InterfaceC1056080dTn interfaceC1056080dTnLLIIIL;
        if (c1058940dYP.LIZ != null) {
            C1058920dYN c1058920dYNLJFF = LJFF();
            ALambdaS1010S0100000_24 aLambdaS1010S0100000_24 = new ALambdaS1010S0100000_24(c1058940dYP, 5);
            c1058920dYNLJFF.getClass();
            c1058920dYNLJFF.LIZLLL = aLambdaS1010S0100000_24;
        }
        if (c1058940dYP.LIZIZ != null) {
            C1058920dYN c1058920dYNLJFF2 = LJFF();
            ALambdaS908S0100000_24 aLambdaS908S0100000_24 = new ALambdaS908S0100000_24(c1058940dYP, 161);
            c1058920dYNLJFF2.getClass();
            c1058920dYNLJFF2.LJFF = aLambdaS908S0100000_24;
        }
        if (c1058940dYP.LIZJ != null) {
            C1058920dYN c1058920dYNLJFF3 = LJFF();
            ALambdaS908S0100000_24 aLambdaS908S0100000_242 = new ALambdaS908S0100000_24(c1058940dYP, 162);
            c1058920dYNLJFF3.getClass();
            c1058920dYNLJFF3.LJ = aLambdaS908S0100000_242;
        }
        if (c1058940dYP.LIZLLL == null) {
            CommentService.LIZ.getClass();
            interfaceC1056080dTnLLIIIL = CommentServiceImpl.LLLL().LJIILJJIL(activity, C1056200dTz.LIZIZ(bravoCommentConfig, bravoConfig, LJFF()), C1056200dTz.LIZ(bravoConfig, bravoCommentConfig.LIZIZ));
        } else {
            CommentService.LIZ.getClass();
            interfaceC1056080dTnLLIIIL = CommentServiceImpl.LLLL().LLIIIL(activity, c1058940dYP.LIZLLL, C1056200dTz.LIZ(bravoConfig, bravoCommentConfig.LIZIZ), C1056200dTz.LIZIZ(bravoCommentConfig, bravoConfig, LJFF()));
        }
        this.LIZ = interfaceC1056080dTnLLIIIL;
    }

    @Override // com.ss.android.ugc.aweme.comment.api.bravo.ICommentController
    public final CommentControllerImpl LJ(Activity activity, BravoConfig bravoConfig, BravoCommentConfig bravoCommentConfig, InterfaceC2209508eQ interfaceC2209508eQ, InterfaceC1058130dX6 interfaceC1058130dX6, InterfaceC1058140dX7 interfaceC1058140dX7) {
        Intrinsics.checkNotNullParameter(bravoConfig, "bravoConfig");
        Intrinsics.checkNotNullParameter(bravoCommentConfig, "bravoCommentConfig");
        LJI(activity, bravoConfig, bravoCommentConfig, new C1058940dYP(interfaceC2209508eQ, interfaceC1058130dX6, interfaceC1058140dX7, null, 8));
        return this;
    }
}
