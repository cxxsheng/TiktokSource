package com.ss.android.ugc.aweme.comment.bravo.input;

import X.AbstractC1054300dQv;
import X.C0M2K;
import X.C1050110dKA;
import X.C1051520dMR;
import X.C1055260dST;
import X.C1056130dTs;
import X.C1056140dTt;
import X.C1056150dTu;
import X.InterfaceC1051330dM8;
import X.InterfaceC1051350dMA;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoInputConfig;
import com.ss.android.ugc.aweme.comment.commentinputmanager.CommentInputManager;
import com.ss.android.ugc.aweme.comment.input.ICommentInputManager;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentResponse;
import com.ss.android.ugc.aweme.comment.param.CommentPublishParameters;
import com.ss.android.ugc.aweme.comment.param.CommentPublishScene;
import com.ss.android.ugc.aweme.comment.param.PublishMobParam;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.profile.model.User;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class InputControllerImpl implements InterfaceC1051330dM8 {
    public static WeakReference<BravoInputConfig> LJ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 260));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 259));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(69));
    public ICommentInputManager LIZLLL;

    @Override // X.InterfaceC1051330dM8
    public final C1050110dKA LIZIZ() {
        return new C1050110dKA(this.LIZLLL);
    }

    @Override // X.InterfaceC1051330dM8
    public final C1051520dMR LIZ() {
        return (C1051520dMR) this.LIZ.getValue();
    }

    @Override // X.InterfaceC1051330dM8
    public final C1056150dTu LIZLLL() {
        return (C1056150dTu) this.LIZIZ.getValue();
    }

    @Override // X.InterfaceC1051330dM8
    public final void hideKeyboard() {
        LJ = null;
        ICommentInputManager iCommentInputManager = this.LIZLLL;
        if (iCommentInputManager != null) {
            iCommentInputManager.K7(null);
        }
    }

    @Override // X.InterfaceC1051330dM8
    public final InputControllerImpl LIZJ(BravoConfig bravoConfig, BravoInputConfig bravoInputConfig, FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(bravoConfig, "bravoConfig");
        Intrinsics.checkNotNullParameter(bravoInputConfig, "bravoInputConfig");
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(fragmentActivity, "//comment/evaluation/detail");
        Intrinsics.checkNotNullExpressionValue(smartRouteBuildRoute, "buildRoute(...)");
        C0M2K.LIZJ(smartRouteBuildRoute, "bravo_config", bravoConfig);
        C0M2K.LIZJ(smartRouteBuildRoute, "bravo_input_config", bravoInputConfig);
        C0M2K.LIZJ(smartRouteBuildRoute, "keyboard_observer", this.LIZIZ.getValue());
        smartRouteBuildRoute.withParam("content_ability_key", (String) null);
        smartRouteBuildRoute.open();
        return this;
    }

    public final ICommentInputManager LJFF(Fragment fragment, BravoConfig<?> bravoConfig, BravoInputConfig bravoInputConfig, FragmentActivity fragmentActivity) {
        ICommentInputManager iCommentInputManager;
        CommentService.LIZ.getClass();
        CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
        C1056130dTs c1056130dTs = new C1056130dTs(bravoConfig, bravoInputConfig);
        CommentPublishScene publishScene = bravoInputConfig.getCompatConfig().getPublishScene();
        if (publishScene == null) {
            publishScene = CommentPublishScene.UNKNOWN;
        }
        CommentInputManager commentInputManagerLLJLLIL = commentServiceLLLL.LLJLLIL(fragment, c1056130dTs, publishScene, fragmentActivity);
        this.LIZLLL = commentInputManagerLLJLLIL;
        if (commentInputManagerLLJLLIL != null) {
            commentInputManagerLLJLLIL.LJIILL(new C1055260dST(bravoInputConfig));
            commentInputManagerLLJLLIL.LJIILJJIL();
            final C1051520dMR c1051520dMR = (C1051520dMR) this.LIZ.getValue();
            commentInputManagerLLJLLIL.LIZJ(new AbstractC1054300dQv(c1051520dMR) { // from class: X.0dMQ
                public final C1051520dMR LIZ;

                @Override // X.AbstractC1054300dQv
                public final Comment LIZ() {
                    Function1<? super Boolean, ? extends Comment> function1 = this.LIZ.LJIIIIZZ;
                    if (function1 != null) {
                        return function1.invoke(Boolean.FALSE);
                    }
                    return null;
                }

                {
                    Intrinsics.checkNotNullParameter(c1051520dMR, "publishObserver");
                    this.LIZ = c1051520dMR;
                }

                @Override // X.AbstractC1054300dQv
                public final void LIZIZ(PublishMobParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    Function1<? super PublishMobParam, Unit> function1 = this.LIZ.LJI;
                    if (function1 != null) {
                        function1.invoke(param);
                    }
                }

                @Override // X.AbstractC1054300dQv
                public final void LJ(Comment comment) {
                    Function1<? super Comment, Unit> function1 = this.LIZ.LJ;
                    if (function1 != null) {
                        function1.invoke(comment);
                    }
                }

                @Override // X.AbstractC1054300dQv
                public final void LJFF(CommentResponse commentResponse) {
                    Function2<? super CommentResponse, ? super CommentPublishParameters, Unit> function2 = this.LIZ.LIZLLL;
                    if (function2 != null) {
                        function2.invoke(commentResponse, null);
                    }
                }

                @Override // X.AbstractC1054300dQv
                public final void LJIIIIZZ(int i, String str) {
                    Function2<? super String, ? super Integer, Unit> function2 = this.LIZ.LJFF;
                    if (function2 != null) {
                        function2.invoke(str, Integer.valueOf(i));
                    }
                }

                @Override // X.AbstractC1054300dQv
                public final void LJIIIZ(Comment comment, boolean z) {
                    Function2<? super Comment, ? super Boolean, Unit> function2 = this.LIZ.LJII;
                    if (function2 != null) {
                        function2.invoke(comment, Boolean.valueOf(z));
                    }
                }

                @Override // X.AbstractC1054300dQv
                public final void LIZLLL(Exception exc, int i, Comment comment) {
                    Function3<? super Exception, ? super Integer, ? super Comment, Unit> function3 = this.LIZ.LIZJ;
                    if (function3 != null) {
                        function3.invoke(exc, Integer.valueOf(i), comment);
                    }
                }
            });
            commentInputManagerLLJLLIL.LIZJ(new C1056140dTt((C1056150dTu) this.LIZIZ.getValue()));
            commentInputManagerLLJLLIL.build();
            commentInputManagerLLJLLIL.LIZLLL(9);
        }
        String sendBtnText = bravoInputConfig.getSendBtnText();
        if (sendBtnText != null && (iCommentInputManager = this.LIZLLL) != null) {
            iCommentInputManager.LIZIZ(sendBtnText);
        }
        return this.LIZLLL;
    }

    @Override // X.InterfaceC1051330dM8
    public final InputControllerImpl LJ(Fragment fragment, BravoConfig bravoConfig, BravoInputConfig inputConfig, User user, FragmentActivity fragmentActivity, InterfaceC1051350dMA interfaceC1051350dMA, Function1 function1) {
        Intrinsics.checkNotNullParameter(bravoConfig, "bravoConfig");
        Intrinsics.checkNotNullParameter(inputConfig, "inputConfig");
        LJ = new WeakReference<>(inputConfig);
        if (function1 != null) {
            ((C1056150dTu) this.LIZIZ.getValue()).LIZIZ(function1);
        }
        if (user == null) {
            ICommentInputManager iCommentInputManagerLJFF = LJFF(fragment, bravoConfig, inputConfig, fragmentActivity);
            if (iCommentInputManagerLJFF != null) {
                if (interfaceC1051350dMA != null) {
                    iCommentInputManagerLJFF.LIZ(interfaceC1051350dMA);
                }
                iCommentInputManagerLJFF.LJII(null, inputConfig.getCompatConfig().getCommentMobParameters(), null);
            }
        } else {
            ICommentInputManager iCommentInputManagerLJFF2 = LJFF(fragment, bravoConfig, inputConfig, fragmentActivity);
            if (iCommentInputManagerLJFF2 != null) {
                if (interfaceC1051350dMA != null) {
                    iCommentInputManagerLJFF2.LIZ(interfaceC1051350dMA);
                }
                iCommentInputManagerLJFF2.LJIIIZ(user, inputConfig.getCompatConfig().getCommentMobParameters());
                return this;
            }
        }
        return this;
    }
}
