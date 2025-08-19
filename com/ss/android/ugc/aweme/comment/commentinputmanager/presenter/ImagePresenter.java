package com.ss.android.ugc.aweme.comment.commentinputmanager.presenter;

import X.AbstractC1047660dGD;
import X.AbstractC1053660dPt;
import X.AbstractC1055280dSV;
import X.C0O3W;
import X.C1041280d5v;
import X.C1041840d6p;
import X.C1041850d6q;
import X.C1052020dNF;
import X.C1053310dPK;
import X.C1053960dQN;
import X.C1054440dR9;
import X.C1054510dRG;
import X.C1055130dSG;
import X.C1055220dSP;
import X.C1055430dSk;
import X.C1055440dSl;
import X.C1055500dSr;
import X.C1056400dUJ;
import X.C842030Wtq;
import X.InterfaceC1047440dFr;
import X.InterfaceC1055120dSF;
import X.InterfaceC1055400dSh;
import X.InterfaceC1055630dT4;
import X.InterfaceC1055710dTC;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS158S0100000_20;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.statistics.CommentMobParameters;
import com.ss.android.ugc.aweme.comment.ui.CommentListFragment;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentColorViewModel;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class ImagePresenter extends AbstractC1055280dSV<Object> implements InterfaceC1055710dTC {
    public View f;
    public Drawable g;
    public final Lazy h;

    /* renamed from: com.ss.android.ugc.aweme.comment.commentinputmanager.presenter.ImagePresenter$onDestroy$1, reason: invalid class name */
    /* loaded from: classes14.dex */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Unit> {
        public AnonymousClass1(Object obj) {
            super(0, obj, ImagePresenter.class, "resetImageViewToIcon", "resetImageViewToIcon()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((ImagePresenter) this.receiver).LJIIL();
        }
    }

    @Override // X.InterfaceC1055710dTC
    public final void XD() {
        LJIIJ(this.f);
    }

    @Override // X.InterfaceC1055710dTC
    public final boolean ad1() {
        if (this.g != null) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1055520dSt
    public final void LIZIZ() {
        if (LJIILIIL()) {
            QmiHandler.removeMessages2(LJIIIZ(), 100);
        }
    }

    public final Handler LJIIIZ() {
        return (Handler) this.h.getValue();
    }

    @Override // X.AbstractC1055520dSt
    public final void onDestroy() {
        C842030Wtq c842030Wtq = C842030Wtq.LIZ;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this);
        c842030Wtq.getClass();
        C842030Wtq.LIZLLL.remove(anonymousClass1);
    }

    public final void LJIIL() {
        ImageView imageView;
        Drawable drawable = this.g;
        if (drawable != null) {
            View view = this.f;
            if ((view instanceof ImageView) && (imageView = (ImageView) view) != null) {
                imageView.setImageDrawable(drawable);
            }
            this.g = null;
        }
    }

    @Override // X.AbstractC1055520dSt
    public final void onResume() {
        if (LJIILIIL() && !QmiHandler.hasMessages2(LJIIIZ(), 100)) {
            LJIIIZ().sendMessageDelayed(LJIIIZ().obtainMessage(100), PageSessionHandleDelay.DEFAULT);
        }
    }

    public final boolean LJIILIIL() {
        String strLJIIJ;
        if ((this.c.e instanceof CommentListFragment) && !ad1()) {
            CommentRoot<?> commentRootLJIIJJI = this.c.LJIIJJI();
            if (commentRootLJIIJJI != null) {
                strLJIIJ = C1052020dNF.LJIIJ(commentRootLJIIJJI);
            } else {
                strLJIIJ = null;
            }
            if (StringUtilsKt.isNonNullOrEmpty(strLJIIJ) && C1055430dSk.LIZ(this.c)) {
                C842030Wtq c842030Wtq = C842030Wtq.LIZ;
                CommentRoot<?> commentRootLJIIJJI2 = this.c.LJIIJJI();
                if (commentRootLJIIJJI2 != null) {
                    C1052020dNF.LIZIZ(commentRootLJIIJJI2);
                }
                c842030Wtq.getClass();
                if (C842030Wtq.LIZLLL()) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC1055710dTC
    public final void nt0() {
        String str;
        if (this.f != null) {
            if (!this.c.LJIIIIZZ().isImageDisabled()) {
                View view = this.f;
                if (view != null) {
                    view.setVisibility(0);
                }
                CommentRoot<?> commentRootLJIIJJI = this.c.LJIIJJI();
                if (commentRootLJIIJJI == null || !commentRootLJIIJJI.LJ()) {
                    CommentRoot<?> commentRootLJIIJJI2 = this.c.LJIIJJI();
                    C1054510dRG c1054510dRGLJIIIZ = this.c.LJIIIZ();
                    if (c1054510dRGLJIIIZ != null) {
                        str = c1054510dRGLJIIIZ.LIZ;
                    } else {
                        str = null;
                    }
                    C1054440dR9.LIZLLL(commentRootLJIIJJI2, str);
                }
                if (LJIILIIL() && !QmiHandler.hasMessages2(LJIIIZ(), 100)) {
                    LJIIIZ().sendMessageDelayed(LJIIIZ().obtainMessage(100), PageSessionHandleDelay.DEFAULT);
                    return;
                }
                return;
            }
            View view2 = this.f;
            if (view2 == null) {
                return;
            }
            view2.setVisibility(8);
        }
    }

    @Override // X.AbstractC1055280dSV
    public final /* bridge */ /* synthetic */ void LIZLLL(C1055440dSl c1055440dSl) {
        LIZLLL(c1055440dSl);
    }

    @Override // X.AbstractC1055280dSV
    /* renamed from: LJ */
    public final void LIZLLL(C1055440dSl viewProvider) {
        Intrinsics.checkNotNullParameter(viewProvider, "viewProvider");
        View viewLIZ = viewProvider.LIZ(this.b);
        this.f = viewLIZ;
        if (!this.c.f && viewLIZ != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLIZ, new ACListenerS40S0100000_2(this, 1615));
        }
    }

    public final void LJIIJ(View view) {
        CharSequence charSequenceCS;
        CommentColorMode commentColorModeYk1;
        if (ad1() || LJIILIIL()) {
            C842030Wtq.LIZ.getClass();
            C842030Wtq.LIZJ();
        }
        InterfaceC1055120dSF interfaceC1055120dSF = this.c.B;
        int iIntValue = 0;
        if (interfaceC1055120dSF != null && interfaceC1055120dSF.YJ(view)) {
            if (LJIILIIL()) {
                QmiHandler.removeMessages2(LJIIIZ(), 100);
            }
            C1055130dSG c1055130dSG = this.c;
            if (c1055130dSG.b == null) {
                return;
            }
            c1055130dSG.f2862m = true;
            CommentMobParameters commentMobParameters = new CommentMobParameters(new C1053310dPK());
            commentMobParameters.setCommentTrackNode(this.c);
            C1055220dSP c1055220dSP = new C1055220dSP();
            C1055130dSG c1055130dSG2 = this.c;
            c1055220dSP.LIZ = c1055130dSG2.f;
            InterfaceC1055630dT4 interfaceC1055630dT4 = c1055130dSG2.A;
            String str = null;
            if (interfaceC1055630dT4 != null) {
                charSequenceCS = interfaceC1055630dT4.CS();
            } else {
                charSequenceCS = null;
            }
            c1055220dSP.LIZJ = charSequenceCS;
            Integer numLJFF = this.c.LJFF();
            if (numLJFF != null) {
                iIntValue = numLJFF.intValue();
            }
            c1055220dSP.LIZIZ = iIntValue;
            c1055220dSP.LJIIJ = true;
            c1055220dSP.LJIIIIZZ = commentMobParameters;
            c1055220dSP.LJIIIZ = this.c.LJIIIIZZ();
            C1055130dSG c1055130dSG3 = this.c;
            if (!c1055130dSG3.f) {
                if (Intrinsics.areEqual(c1055130dSG3.getEventType(), "comment_board")) {
                    commentColorModeYk1 = C1055500dSr.LIZ();
                } else {
                    CommentColorViewModel commentColorViewModelLIZIZ = C1041280d5v.LIZIZ(this.c.b);
                    if (commentColorViewModelLIZIZ == null || (commentColorModeYk1 = commentColorViewModelLIZIZ.Yk1()) == null) {
                        commentColorModeYk1 = CommentColorMode.MODE_LIGHT;
                    }
                }
                c1055220dSP.LIZIZ(commentColorModeYk1);
            }
            InterfaceC1055400dSh interfaceC1055400dSh = this.c.C;
            if (interfaceC1055400dSh != null) {
                interfaceC1055400dSh.bI(c1055220dSP.LIZ());
            }
            C1054510dRG c1054510dRGLJIIIZ = this.c.LJIIIZ();
            if (c1054510dRGLJIIIZ != null) {
                if (C1055430dSk.LIZ(this.c)) {
                    str = "text";
                }
                c1054510dRGLJIIIZ.LIZLLL = str;
            }
            C1041840d6p.LIZ(new C1041850d6q("input_image_tap", C0O3W.LIZIZ(this.c.e), this.c.LJIIJJI(), null, false, 120), this.c);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImagePresenter(C1055130dSG managerContext, String tag) {
        Fragment fragment;
        super(managerContext, tag);
        Intrinsics.checkNotNullParameter(managerContext, "managerContext");
        Intrinsics.checkNotNullParameter(tag, "tag");
        LJIIIIZZ(InterfaceC1055710dTC.class, this);
        managerContext.z = this;
        if (LJIILIIL() && (fragment = ((AbstractC1053660dPt) this.a).e) != null) {
            InterfaceC1047440dFr interfaceC1047440dFr = (InterfaceC1047440dFr) C1056400dUJ.LIZ(InterfaceC1047440dFr.class, fragment);
            if (interfaceC1047440dFr != null) {
                interfaceC1047440dFr.pg0(new AbstractC1047660dGD() { // from class: X.0dSj
                    @Override // X.AbstractC1047660dGD
                    public final void LIZ() {
                        QmiHandler.removeMessages2(this.LIZ.LJIIIZ(), 100);
                    }

                    @Override // X.AbstractC1047660dGD
                    public final void LIZIZ() {
                        QmiHandler.removeMessages2(this.LIZ.LJIIIZ(), 100);
                    }

                    @Override // X.AbstractC1047660dGD
                    public final void LIZJ() {
                        if (this.LIZ.LJIILIIL() && !QmiHandler.hasMessages2(this.LIZ.LJIIIZ(), 100)) {
                            this.LIZ.LJIIIZ().sendMessageDelayed(this.LIZ.LJIIIZ().obtainMessage(100), PageSessionHandleDelay.DEFAULT);
                        }
                    }
                });
            }
            C1056400dUJ.LIZJ(C1053960dQN.class, fragment, new AObjectS158S0100000_20(this, 15));
        }
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 284));
    }
}
