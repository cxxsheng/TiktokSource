package com.ss.android.ugc.aweme.comment.ui.page;

import X.C1032050cr2;
import X.C1038650d1g;
import X.C1041280d5v;
import X.C1053000dOp;
import X.C1053070dOw;
import X.C1053800dQ7;
import X.C1053820dQ9;
import X.C1055500dSr;
import X.C1057070dVO;
import X.C1057270dVi;
import X.C1057300dVl;
import X.C1057490dW4;
import X.C1058840dYF;
import X.C1068910doU;
import X.C2304211F1c;
import X.C846410X2e;
import X.C853480XTj;
import X.C961850b1o;
import X.InterfaceC1056560dUZ;
import X.InterfaceC1057080dVP;
import X.InterfaceC1057350dVq;
import X.InterfaceC1057480dW3;
import X.InterfaceC1058130dX6;
import X.InterfaceC1058140dX7;
import X.InterfaceC1324000kRv;
import X.InterfaceC2209508eQ;
import Y.ACListenerS43S0100000_6;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.event.CommentPageStateEvent;
import com.ss.android.ugc.aweme.comment.logger.CommentLoggerBuilder;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.ui.immersive.ImmerseFullWrapper;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import com.ss.android.ugc.aweme.comment.util.CommentHelper;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentColorViewModel;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentOrientationViewModel;
import com.ss.android.ugc.aweme.comment.widget.CommentNestedLayout;
import com.ss.android.ugc.aweme.experiment.CommentNavigationPreloadFixSettings;
import com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener;
import com.ss.android.ugc.aweme.feed.api.GlobalApiKt;
import com.ss.android.ugc.aweme.feed.settings.GeneralVideoScalingSettings;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.NavigationBarColorCaller;
import kotlin.jvm.internal.ALambdaS1010S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.ALambdaS961S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentPageModule extends C1038650d1g<C961850b1o, CommentPageViewModel> {
    public static final /* synthetic */ int n = 0;
    public final C1057070dVO e;
    public View f;
    public CommentNestedLayout g;
    public ViewPager h;
    public ViewGroup i;
    public CommentOrientationViewModel j;
    public CommentColorViewModel k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public Integer f9019m;

    public final InterfaceC1057080dVP LJJIIJZLJL() {
        C1057270dVi c1057270dVi = InterfaceC1057080dVP.LIZ;
        C1058840dYF c1058840dYF = this.e.LIZLLL;
        c1057270dVi.getClass();
        return C1057270dVi.LIZ(c1058840dYF);
    }

    public final void LJJIJ() {
        int iHashCode;
        FragmentActivity fragmentActivity = this.e.LIZJ;
        if (fragmentActivity != null) {
            iHashCode = fragmentActivity.hashCode();
        } else {
            iHashCode = 0;
        }
        EventBusWrapper.post(new CommentPageStateEvent(12, iHashCode));
    }

    @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
    public final void LJIL() {
        CommentColorMode commentColorModeYk1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PageFragment#onViewCreated: isFromPreload=");
        sb.append(this.e.LIZIZ.isFromPreload());
        C1053000dOp.LJI(StringBuilderCache.release(sb));
        if (this.e.LIZIZ.isFromPreload()) {
            View view = this.f;
            if (view != null) {
                view.setClickable(false);
                view.setFocusable(false);
            }
            CommentNestedLayout commentNestedLayout = this.g;
            if (commentNestedLayout != null) {
                commentNestedLayout.LJIIIIZZ(false, true);
            }
        } else {
            show();
        }
        CommentColorViewModel commentColorViewModel = this.k;
        if (commentColorViewModel == null || (commentColorModeYk1 = commentColorViewModel.Yk1()) == null) {
            commentColorModeYk1 = CommentColorMode.MODE_LIGHT;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("colorMode: ");
        sb2.append(commentColorModeYk1);
        CommentLoggerBuilder commentLoggerBuilderLIZIZ = C1053070dOw.LIZIZ(StringBuilderCache.release(sb2));
        commentLoggerBuilderLIZIZ.LJ("CommentPageModule", "initViewColor");
        commentLoggerBuilderLIZIZ.LIZLLL();
        if (C846410X2e.LIZIZ(commentColorModeYk1)) {
            ViewGroup viewGroup = this.i;
            if (viewGroup != null) {
                viewGroup.setBackground(ContextCompat.getDrawable(LJJ(), R.drawable.__res_0x7f0807e4));
                return;
            }
            return;
        }
        ViewGroup viewGroup2 = this.i;
        if (viewGroup2 == null) {
            return;
        }
        viewGroup2.setBackground(ContextCompat.getDrawable(LJJ(), R.drawable.__res_0x7f0807e5));
    }

    public final void LJJIIZI() {
        CommentColorMode commentColorModeYk1;
        if (!this.e.LIZ()) {
            if (((Number) CommentNavigationPreloadFixSettings.LIZ.getValue()).intValue() != 1 || !this.e.LIZIZ.isFromPreload()) {
                Integer num = this.f9019m;
                if (num != null) {
                    C853480XTj.LIZ(this.e.LIZJ, num.intValue(), NavigationBarColorCaller.COMMENT_PANEL_CLOSE, false, null);
                } else {
                    C853480XTj.LIZ(this.e.LIZJ, ViewCompat.MEASURED_STATE_MASK, NavigationBarColorCaller.COMMENT_PANEL_CLOSE, true, null);
                }
                CommentLoggerBuilder commentLoggerBuilderLIZIZ = C1053070dOw.LIZIZ("set navigation bar color on hide panel");
                commentLoggerBuilderLIZIZ.LJ("CommentPageModule", "handleHideAnimEnd");
                commentLoggerBuilderLIZIZ.LIZ("activity", String.valueOf(this.e.LIZLLL.getActivity()));
                commentLoggerBuilderLIZIZ.LIZ("color", String.valueOf(num));
                commentLoggerBuilderLIZIZ.LIZ("isNight", String.valueOf(TiktokSkinHelper.isNightMode()));
                CommentColorViewModel commentColorViewModel = this.k;
                if (commentColorViewModel != null) {
                    commentColorModeYk1 = commentColorViewModel.Yk1();
                } else {
                    commentColorModeYk1 = null;
                }
                commentLoggerBuilderLIZIZ.LIZ("commentColorMode", String.valueOf(commentColorModeYk1));
                commentLoggerBuilderLIZIZ.LIZLLL();
            }
        }
    }

    public final void show() {
        OnShowHeightChangeListener onShowHeightChangeListener;
        InterfaceC2209508eQ onCommentTransYStartListener;
        InterfaceC1058130dX6 onPanelHeightChangeListener;
        InterfaceC1058140dX7 onPanelTransYStartListener;
        CommentColorMode commentColorModeYk1;
        Window window;
        int iKu;
        String strTl0;
        String str;
        FragmentActivity fragmentActivity = this.e.LIZJ;
        Integer numValueOf = null;
        String str2 = null;
        numValueOf = null;
        if (fragmentActivity != null) {
            InterfaceC1057080dVP interfaceC1057080dVPLJJIIJZLJL = LJJIIJZLJL();
            if (interfaceC1057080dVPLJJIIJZLJL != null) {
                strTl0 = interfaceC1057080dVPLJJIIJZLJL.tl0();
            } else {
                strTl0 = null;
            }
            if (!CommentHelper.LJ(fragmentActivity, strTl0)) {
                CommentRoot<?> commentRoot = this.e.LIZ;
                if (commentRoot != null) {
                    str = commentRoot.LIZ;
                } else {
                    str = null;
                }
                C2304211F1c.LIZJ("SHOW_COMMENT_LIST", str);
                CommentRoot<?> commentRoot2 = this.e.LIZ;
                if (commentRoot2 != null) {
                    str2 = commentRoot2.LIZ;
                }
                C2304211F1c.LIZJ("MOB_COMMENT_LIST", str2);
                return;
            }
            C1053820dQ9 c1053820dQ9LIZ = C1053800dQ7.LIZ(fragmentActivity);
            if (c1053820dQ9LIZ.e) {
                c1053820dQ9LIZ.b = System.currentTimeMillis();
            }
            c1053820dQ9LIZ.e = false;
        }
        View view = this.f;
        if (view != null) {
            view.setClickable(true);
            view.setFocusable(true);
        }
        View view2 = this.f;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS43S0100000_6(this, 421));
        }
        if (!C1057490dW4.LIZ(LJJ(), this.e.LIZIZ)) {
            onShowHeightChangeListener = this.e.LIZIZ.getOnShowHeightChangeListener();
            onCommentTransYStartListener = this.e.LIZIZ.getOnCommentTransYStartListener();
        } else {
            onShowHeightChangeListener = null;
            onCommentTransYStartListener = null;
        }
        CommentNestedLayout commentNestedLayout = this.g;
        if (commentNestedLayout != null) {
            commentNestedLayout.setOnShowHeightChangeListener(onShowHeightChangeListener);
        }
        CommentNestedLayout commentNestedLayout2 = this.g;
        if (commentNestedLayout2 != null) {
            commentNestedLayout2.setOnCommentTransYStartListener(onCommentTransYStartListener);
        }
        if (!C1057490dW4.LIZ(LJJ(), this.e.LIZIZ)) {
            onPanelHeightChangeListener = this.e.LIZIZ.getOnPanelHeightChangeListener();
            onPanelTransYStartListener = this.e.LIZIZ.getOnPanelTransYStartListener();
        } else {
            onPanelHeightChangeListener = null;
            onPanelTransYStartListener = null;
        }
        CommentNestedLayout commentNestedLayout3 = this.g;
        if (commentNestedLayout3 != null) {
            commentNestedLayout3.setOnPanelHeightChangeListener(onPanelHeightChangeListener);
        }
        CommentNestedLayout commentNestedLayout4 = this.g;
        if (commentNestedLayout4 != null) {
            commentNestedLayout4.setOnPanelTransYStartListener(onPanelTransYStartListener);
        }
        CommentNestedLayout commentNestedLayout5 = this.g;
        if (commentNestedLayout5 != null) {
            C1057300dVl c1057300dVl = InterfaceC1057350dVq.X1;
            C1058840dYF c1058840dYF = this.e.LIZLLL;
            c1057300dVl.getClass();
            InterfaceC1057350dVq interfaceC1057350dVqLIZ = C1057300dVl.LIZ(c1058840dYF);
            if (interfaceC1057350dVqLIZ != null) {
                C1057070dVO c1057070dVO = this.e;
                iKu = interfaceC1057350dVqLIZ.ku(new C1032050cr2(c1057070dVO.LIZIZ, c1057070dVO.LIZ));
            } else {
                iKu = 0;
            }
            commentNestedLayout5.setHeaderHeight(iKu);
        }
        CommentNestedLayout commentNestedLayout6 = this.g;
        if (commentNestedLayout6 != null) {
            if (GeneralVideoScalingSettings.LIZ()) {
                ImmerseFullWrapper immerseFullWrapper = commentNestedLayout6.K;
                if (immerseFullWrapper != null) {
                    immerseFullWrapper.LJIILIIL = commentNestedLayout6.H;
                    immerseFullWrapper.LJIIL = commentNestedLayout6.G;
                }
            } else {
                ImmerseFullWrapper immerseFullWrapper2 = commentNestedLayout6.K;
                if (immerseFullWrapper2 != null) {
                    immerseFullWrapper2.LJIIJ = commentNestedLayout6.E;
                    immerseFullWrapper2.LJIIJJI = commentNestedLayout6.F;
                }
            }
            commentNestedLayout6.LIZLLL("other_type", true, true);
        }
        if (!this.e.LIZ()) {
            FragmentActivity fragmentActivity2 = this.e.LIZJ;
            if (fragmentActivity2 != null && (window = fragmentActivity2.getWindow()) != null) {
                numValueOf = Integer.valueOf(window.getNavigationBarColor());
            }
            this.f9019m = numValueOf;
            Context contextLJJ = LJJ();
            CommentColorViewModel commentColorViewModel = this.k;
            if (commentColorViewModel == null || (commentColorModeYk1 = commentColorViewModel.Yk1()) == null) {
                commentColorModeYk1 = CommentColorMode.MODE_LIGHT;
            }
            C853480XTj.LIZ(this.e.LIZJ, CommentColorUtil.LIZ(contextLJJ, R.color.__res_0x7f060004, commentColorModeYk1), NavigationBarColorCaller.COMMENT_PANEL_SHOW, false, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
    public final void LJJII(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        super.LJJII(rootView);
        this.h = (ViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.wee);
        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.mask_view);
        this.i = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.ixe);
        CommentNestedLayout commentNestedLayout = (CommentNestedLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.root_layout);
        this.g = commentNestedLayout;
        if (commentNestedLayout != null) {
            commentNestedLayout.setCommentContainer(this.h);
        }
        CommentNestedLayout commentNestedLayout2 = this.g;
        if (commentNestedLayout2 != null) {
            commentNestedLayout2.setOnHideListener(new CommentPageModule$setNestedLayoutListeners$1(this));
        }
        CommentNestedLayout commentNestedLayout3 = this.g;
        if (commentNestedLayout3 != null) {
            commentNestedLayout3.setOnMeasureListener(new InterfaceC1057480dW3() { // from class: X.0dVI
                @Override // X.InterfaceC1057480dW3
                public final void LIZ(float f) {
                    C1045850dDI c1045850dDILIZIZ = C1042830d8Q.LIZIZ(this.LIZ.e.LIZJ);
                    if (c1045850dDILIZIZ != null) {
                        c1045850dDILIZIZ.f2847m = f;
                    }
                }
            });
        }
        CommentNestedLayout commentNestedLayout4 = this.g;
        if (commentNestedLayout4 != null) {
            commentNestedLayout4.setScrollableContainer(new InterfaceC1324000kRv() { // from class: X.0dVH
                @Override // X.InterfaceC1324000kRv
                public final View LJJI() {
                    C1048390dHO c1048390dHO = InterfaceC1048380dHN.j2;
                    C1058840dYF c1058840dYF = this.a.e.LIZLLL;
                    c1048390dHO.getClass();
                    InterfaceC1048380dHN interfaceC1048380dHNLIZ = C1048390dHO.LIZ(c1058840dYF);
                    if (interfaceC1048380dHNLIZ != null) {
                        return interfaceC1048380dHNLIZ.LJJI();
                    }
                    return null;
                }
            });
        }
        CommentNestedLayout commentNestedLayout5 = this.g;
        if (commentNestedLayout5 != null) {
            commentNestedLayout5.setVisibleChangedListener(new ALambdaS961S0100000_24(this, 30));
        }
        CommentNestedLayout commentNestedLayout6 = this.g;
        if (commentNestedLayout6 != null) {
            commentNestedLayout6.setShowAnimateStateChange(new ALambdaS908S0100000_24(this, 275));
        }
        CommentNestedLayout commentNestedLayout7 = this.g;
        if (commentNestedLayout7 != null) {
            commentNestedLayout7.setDismissAnimateStateChange(new ALambdaS961S0100000_24(this, 29));
        }
        CommentNestedLayout commentNestedLayout8 = this.g;
        if (commentNestedLayout8 != null) {
            commentNestedLayout8.setOnDispatchTouchCallback(null);
        }
        CommentNestedLayout commentNestedLayout9 = this.g;
        if (commentNestedLayout9 != null) {
            String groupId = this.e.LIZIZ.getGroupId();
            if (groupId == null) {
                groupId = "";
            }
            commentNestedLayout9.setAid(groupId);
        }
        CommentNestedLayout commentNestedLayout10 = this.g;
        if (commentNestedLayout10 != null) {
            commentNestedLayout10.setMImmerseFullWrapper(this.e.LJFF);
        }
        CommentNestedLayout commentNestedLayout11 = this.g;
        if (commentNestedLayout11 != null) {
            commentNestedLayout11.setInPadSplitContainer(this.e.LJ);
        }
        VM vm = this.a;
        InterfaceC1056560dUZ interfaceC1056560dUZ = new InterfaceC1056560dUZ() { // from class: com.ss.android.ugc.aweme.comment.ui.page.CommentPageModule$initView$1
            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
            java.lang.NullPointerException
             */
            /* JADX WARN: Removed duplicated region for block: B:29:0x006e  */
            @Override // X.InterfaceC1056560dUZ
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void onEventReceive(X.C08TW r11) {
                /*
                    Method dump skipped, instructions count: 330
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.ui.page.CommentPageModule$initView$1.onEventReceive(X.08TW):void");
            }
        };
        vm.getClass();
        vm.e = interfaceC1056560dUZ;
        GlobalApiKt.LIZ(this.g, this.i, this.h, new ALambdaS1010S0100000_24(this, 10));
        FragmentActivity fragmentActivity = this.e.LIZJ;
        if (fragmentActivity != null) {
            this.k = C1041280d5v.LIZIZ(fragmentActivity);
            CommentColorMode commentColorModeLJJIIJ = LJJIIJ(fragmentActivity, this.e.LIZIZ.getCustomColorMode());
            CommentColorViewModel commentColorViewModel = this.k;
            if (commentColorViewModel != null) {
                commentColorViewModel.cl1(commentColorModeLJJIIJ);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CommentPageModule, initColorMode: colorMode = ");
            sb.append(commentColorModeLJJIIJ);
            C1053000dOp.LJI(StringBuilderCache.release(sb));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentPageModule(C1057070dVO cmtContext, CommentPageViewModel viewModel) {
        super(viewModel);
        Intrinsics.checkNotNullParameter(cmtContext, "cmtContext");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.e = cmtContext;
        this.l = true;
    }

    public final CommentColorMode LJJIIJ(FragmentActivity fragmentActivity, CommentColorMode commentColorMode) {
        if (commentColorMode == null) {
            if (this.e.LIZ() && !C1068910doU.LIZIZ.LIZIZ(fragmentActivity)) {
                return CommentColorMode.MODE_DARK;
            }
            if (C1055500dSr.LIZIZ()) {
                return C1041280d5v.LIZJ();
            }
            return CommentColorMode.MODE_LIGHT;
        }
        return commentColorMode;
    }
}
