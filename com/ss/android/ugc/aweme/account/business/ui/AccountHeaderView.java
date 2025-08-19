package com.ss.android.ugc.aweme.account.business.ui;

import X.C0V9P;
import X.C0V9Q;
import X.C0V9Y;
import X.C0XNL;
import X.C793650Uy0;
import X.InterfaceC799830VJa;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS19S0200000_6;
import Y.ACListenerS26S0200000_13;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.NullableExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.popview.forcelogin.ForceLoginStyle;
import com.ss.android.ugc.aweme.account.business.popview.forcelogin.LoginGuidingStrategyData;
import com.ss.android.ugc.aweme.account.experiment.AccountLoginPanelAccessPanelManagerExperiment;
import com.ss.android.ugc.aweme.account.model.LoginPageInteractionAction;
import com.ss.android.ugc.aweme.account.ui.button.BackButton;
import com.ss.android.ugc.aweme.account.ui.button.CloseButton;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import defpackage.v2;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes13.dex */
public final class AccountHeaderView extends LinearLayout implements InterfaceC799830VJa {
    public BaseAccountFlowFragment a;
    public CloseButton b;
    public BackButton c;
    public DuxTextView d;
    public DuxTextView e;
    public CloseButton f;
    public DuxTextView g;
    public View h;
    public View i;
    public LeftAreaType j;
    public RightAreaType k;
    public Function0<Boolean> l;

    /* renamed from: m, reason: collision with root package name */
    public Function0<Boolean> f8449m;

    public final Function0<Boolean> getInterceptLeftClick() {
        return this.l;
    }

    public final Function0<Boolean> getInterceptRightClick() {
        return this.f8449m;
    }

    public final BackButton getBackView() {
        BackButton backButton = this.c;
        if (backButton != null && backButton.getVisibility() == 0) {
            return this.c;
        }
        return null;
    }

    public final DuxTextView getHelpButton() {
        DuxTextView duxTextView = this.e;
        if (duxTextView != null && duxTextView.getVisibility() == 0) {
            return this.e;
        }
        return null;
    }

    public final CloseButton getCloseView() {
        CloseButton closeButton = this.b;
        if (closeButton != null && closeButton.getVisibility() == 0) {
            return this.b;
        }
        CloseButton closeButton2 = this.f;
        if (closeButton2 != null && closeButton2.getVisibility() == 0) {
            return this.f;
        }
        return null;
    }

    public final DuxTextView getSkipView() {
        DuxTextView duxTextView = this.d;
        if (duxTextView != null && duxTextView.getVisibility() == 0) {
            return this.d;
        }
        DuxTextView duxTextView2 = this.g;
        if (duxTextView2 != null && duxTextView2.getVisibility() == 0) {
            return this.g;
        }
        return null;
    }

    public final void LJFF() {
        BaseAccountFlowFragment baseAccountFlowFragment = this.a;
        if (baseAccountFlowFragment == null) {
            return;
        }
        Bundle arguments = baseAccountFlowFragment.getArguments();
        if (arguments != null && arguments.getBoolean("is_from_force_login", false)) {
            C793650Uy0 c793650Uy0 = new C793650Uy0();
            c793650Uy0.LJFF("enter_from", baseAccountFlowFragment.getEnterFrom());
            c793650Uy0.LJFF("login_panel_type", baseAccountFlowFragment.getPanelType());
            c793650Uy0.LJFF("force_login_shape", LoginGuidingStrategyData.LIZ());
            c793650Uy0.LJFF("params_for_special", "uc_login");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("login_skip", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.ui.AccountHeaderView", "com.ss.android.ugc.aweme.account.business.ui.AccountHeaderView", "mobSkipClick", "()V", "0");
            return;
        }
        baseAccountFlowFragment.EV();
    }

    public final void setInterceptLeftClick(Function0<Boolean> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.l = function0;
    }

    public final void setInterceptRightClick(Function0<Boolean> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.f8449m = function0;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.ui.AccountHeaderView", "com_ss_android_ugc_aweme_account_business_ui_AccountHeaderView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(BaseAccountFlowFragment baseAccountFlowFragment) {
        BaseAccountFlowActivity baseAccountFlowActivity;
        C0V9Y c0v9y;
        Intent intent;
        FragmentActivity activity;
        Intent intent2;
        FragmentActivity activity2 = baseAccountFlowFragment.getActivity();
        if (activity2 instanceof BaseAccountFlowActivity) {
            baseAccountFlowActivity = (BaseAccountFlowActivity) activity2;
        } else {
            baseAccountFlowActivity = null;
        }
        if (baseAccountFlowActivity != null && baseAccountFlowActivity.X3()) {
            return;
        }
        if (AccountLoginPanelAccessPanelManagerExperiment.LIZ() && (activity = baseAccountFlowFragment.getActivity()) != null && (intent2 = activity.getIntent()) != null) {
            intent2.putExtra("extra_close_type", LoginPageInteractionAction.CLOSE.getValue());
        }
        FragmentActivity activity3 = baseAccountFlowFragment.getActivity();
        if (activity3 != null && (intent = activity3.getIntent()) != null) {
            intent.putExtra("is_closing_by_manual", true);
        }
        FragmentActivity activity4 = baseAccountFlowFragment.getActivity();
        if (activity4 != null) {
            activity4.finish();
        }
        BaseAccountFlowFragment baseAccountFlowFragment2 = this.a;
        if (baseAccountFlowFragment2 != null) {
            Bundle arguments = baseAccountFlowFragment2.getArguments();
            if (arguments != null && arguments.getBoolean("is_from_force_login", false)) {
                C793650Uy0 c793650Uy0 = new C793650Uy0();
                c793650Uy0.LJFF("enter_from", baseAccountFlowFragment2.getEnterFrom());
                c793650Uy0.LJFF("login_panel_type", baseAccountFlowFragment2.getPanelType());
                c793650Uy0.LJFF("force_login_shape", LoginGuidingStrategyData.LIZ());
                c793650Uy0.LJFF("params_for_special", "uc_login");
                Intrinsics.checkNotNull(c793650Uy0);
                baseAccountFlowFragment2.appendCommonParams(c793650Uy0, null);
                baseAccountFlowFragment2.vV(c793650Uy0);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("login_exit", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.ui.AccountHeaderView", "com.ss.android.ugc.aweme.account.business.ui.AccountHeaderView", "mobCloseClick", "()V", "0");
                return;
            }
            if (C0V9P.LIZLLL[baseAccountFlowFragment2.EV().ordinal()] != 1 || !(baseAccountFlowFragment2 instanceof C0V9Y) || (c0v9y = (C0V9Y) baseAccountFlowFragment2) == null) {
                return;
            }
            c0v9y.YV("close");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccountHeaderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.j = LeftAreaType.NONE;
        this.k = RightAreaType.NONE;
        this.l = AFLambdaS317S0000000_19.get$arr$(263);
        this.f8449m = AFLambdaS317S0000000_19.get$arr$(264);
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d03b9, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r7);
        this.b = (CloseButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.onw);
        this.c = (BackButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.onf);
        this.d = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ope);
        this.e = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.v_n);
        this.f = (CloseButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.v_3_res_0x7f0a91a4);
        this.g = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.v_n_res_0x7f0a91e8);
    }

    public final void LIZLLL(LeftAreaType leftAreaType, BaseAccountFlowFragment baseAccountFlowFragment) {
        View view;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        BackButton backButton = this.c;
        if (backButton != null) {
            ViewExtensionsKt.makeGone(backButton);
        }
        CloseButton closeButton = this.b;
        if (closeButton != null) {
            ViewExtensionsKt.makeGone(closeButton);
        }
        DuxTextView duxTextView = this.d;
        if (duxTextView != null) {
            ViewExtensionsKt.makeGone(duxTextView);
        }
        int i = C0V9P.LIZIZ[leftAreaType.ordinal()];
        ViewGroup.MarginLayoutParams marginLayoutParams3 = null;
        if (i != 1 && i != 2) {
            if (i != 3) {
                if (i != 4) {
                    if (i == 5) {
                        DuxTextView duxTextView2 = this.d;
                        if (duxTextView2 != null) {
                            ViewExtensionsKt.LJIIIIZZ(duxTextView2);
                        }
                        DuxTextView duxTextView3 = this.d;
                        if (duxTextView3 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView3, new ACListenerS26S0200000_13(this, baseAccountFlowFragment, 6));
                        }
                        view = this.d;
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    BackButton backButton2 = this.c;
                    if (backButton2 != null) {
                        ViewExtensionsKt.LJIIIIZZ(backButton2);
                    }
                    BackButton backButton3 = this.c;
                    if (backButton3 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(backButton3, new ACListenerS16S0200000_2(this, baseAccountFlowFragment, 278));
                    }
                    view = this.c;
                }
            } else {
                CloseButton closeButton2 = this.b;
                if (closeButton2 != null) {
                    ViewExtensionsKt.LJIIIIZZ(closeButton2);
                }
                CloseButton closeButton3 = this.b;
                if (closeButton3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(closeButton3, new ACListenerS16S0200000_2(this, baseAccountFlowFragment, 277));
                }
                view = this.b;
            }
        } else {
            view = null;
        }
        this.h = view;
        if (view != null) {
            String panelType = baseAccountFlowFragment.getPanelType();
            int iHashCode = panelType.hashCode();
            if (iHashCode != -787751952) {
                if (iHashCode != 110066619) {
                    if (iHashCode == 476335711 && panelType.equals("halfscreen")) {
                        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                            float f = 24;
                            marginLayoutParams2.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            marginLayoutParams2.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            float f2 = 16;
                            marginLayoutParams2.setMargins(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, 0);
                            marginLayoutParams3 = marginLayoutParams2;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams3);
                        view.setPadding(0, 0, 0, 0);
                        return;
                    }
                    return;
                }
                if (!panelType.equals("fullscreen") || !PadCommonServiceImpl.LIZJ().isPad()) {
                    return;
                }
                ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                    marginLayoutParams.setMargins(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, 0, 0);
                    marginLayoutParams3 = marginLayoutParams;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams3);
                float f3 = 10;
                view.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                return;
            }
            panelType.equals("window");
        }
    }

    public final void LJ(RightAreaType rightAreaType, BaseAccountFlowFragment baseAccountFlowFragment) throws Resources.NotFoundException {
        View view;
        boolean z;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        BaseAccountLoginFragment baseAccountLoginFragment;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        ViewGroup.MarginLayoutParams marginLayoutParams4;
        DuxTextView duxTextView = this.e;
        if (duxTextView != null) {
            ViewExtensionsKt.makeGone(duxTextView);
        }
        CloseButton closeButton = this.f;
        if (closeButton != null) {
            ViewExtensionsKt.makeGone(closeButton);
        }
        DuxTextView duxTextView2 = this.g;
        if (duxTextView2 != null) {
            ViewExtensionsKt.makeGone(duxTextView2);
        }
        int i = C0V9P.LIZJ[rightAreaType.ordinal()];
        ViewGroup.MarginLayoutParams marginLayoutParams5 = null;
        if (i != 1 && i != 2) {
            if (i != 3) {
                if (i != 4) {
                    if (i == 5) {
                        DuxTextView duxTextView3 = this.g;
                        if (duxTextView3 != null) {
                            ViewExtensionsKt.LJIIIIZZ(duxTextView3);
                        }
                        DuxTextView duxTextView4 = this.g;
                        if (duxTextView4 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView4, new ACListenerS26S0200000_13(this, baseAccountFlowFragment, 7));
                        }
                        view = this.g;
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    DuxTextView duxTextView5 = this.e;
                    if (duxTextView5 != null) {
                        ViewExtensionsKt.LJIIIIZZ(duxTextView5);
                    }
                    baseAccountFlowFragment.RV(this.e);
                    DuxTextView duxTextView6 = this.e;
                    if (duxTextView6 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView6, new ACListenerS19S0200000_6(this, baseAccountFlowFragment, 74));
                    }
                    view = this.e;
                }
            } else {
                CloseButton closeButton2 = this.f;
                if (closeButton2 != null) {
                    ViewExtensionsKt.LJIIIIZZ(closeButton2);
                }
                CloseButton closeButton3 = this.f;
                if (closeButton3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(closeButton3, new ACListenerS16S0200000_2(this, baseAccountFlowFragment, 279));
                }
                view = this.f;
            }
        } else {
            view = null;
        }
        this.i = view;
        if (view != null) {
            String panelType = baseAccountFlowFragment.getPanelType();
            int iHashCode = panelType.hashCode();
            if (iHashCode != -787751952) {
                if (iHashCode != 110066619) {
                    if (iHashCode == 476335711 && panelType.equals("halfscreen")) {
                        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                            float f = 24;
                            marginLayoutParams4.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            marginLayoutParams4.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            float f2 = 16;
                            marginLayoutParams4.setMargins(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
                            marginLayoutParams5 = marginLayoutParams4;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams5);
                        view.setPadding(0, 0, 0, 0);
                        return;
                    }
                    return;
                }
                if (!panelType.equals("fullscreen") || !PadCommonServiceImpl.LIZJ().isPad()) {
                    return;
                }
                ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                    marginLayoutParams3.setMargins(0, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
                    marginLayoutParams5 = marginLayoutParams3;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams5);
                float f3 = 10;
                view.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                return;
            }
            if (!panelType.equals("window")) {
                return;
            }
            if ((baseAccountFlowFragment instanceof BaseAccountLoginFragment) && (baseAccountLoginFragment = (BaseAccountLoginFragment) baseAccountFlowFragment) != null && baseAccountLoginFragment.eW()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
                if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                    float f4 = 6;
                    marginLayoutParams2.setMargins(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
                    marginLayoutParams5 = marginLayoutParams2;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams5);
                float f5 = 10;
                view.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                return;
            }
            ViewGroup.LayoutParams layoutParams4 = view.getLayoutParams();
            if ((layoutParams4 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams4) != null) {
                int dimensionPixelOffset = getResources().getDimensionPixelOffset(R.dimen.__res_0x7f0701d1);
                marginLayoutParams.width = dimensionPixelOffset;
                marginLayoutParams.height = dimensionPixelOffset;
                float f6 = 6;
                marginLayoutParams.setMargins(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
                marginLayoutParams5 = marginLayoutParams;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams5);
            float f7 = 13;
            view.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f7, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f7, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f7, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f7, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            if (!(view instanceof CloseButton)) {
                return;
            }
            ((CloseButton) view).setCrossLineSize(1.5f);
        }
    }

    public final void LIZIZ(BaseAccountFlowFragment fragment, LeftAreaType forceLeftType, RightAreaType forceRightType) {
        LeftAreaType leftAreaType;
        FragmentManager supportFragmentManager;
        Bundle arguments;
        FragmentManager supportFragmentManager2;
        FragmentActivity activity;
        FragmentManager supportFragmentManager3;
        BaseAccountLoginFragment baseAccountLoginFragment;
        LeftAreaType leftAreaType2;
        FragmentManager supportFragmentManager4;
        LeftAreaType leftAreaType3;
        FragmentManager supportFragmentManager5;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(forceLeftType, "forceLeftType");
        Intrinsics.checkNotNullParameter(forceRightType, "forceRightType");
        this.a = fragment;
        if (forceLeftType == LeftAreaType.UNKNOWN && forceRightType == RightAreaType.UNKNOWN) {
            LeftAreaType leftAreaType4 = LeftAreaType.NONE;
            this.j = leftAreaType4;
            RightAreaType rightAreaType = RightAreaType.NONE;
            this.k = rightAreaType;
            String panelType = fragment.getPanelType();
            int iHashCode = panelType.hashCode();
            boolean z = false;
            if (iHashCode != -787751952) {
                if (iHashCode != 110066619) {
                    if (iHashCode == 476335711 && panelType.equals("halfscreen")) {
                        FragmentActivity activity2 = fragment.getActivity();
                        if (activity2 != null && (supportFragmentManager5 = activity2.getSupportFragmentManager()) != null && supportFragmentManager5.getBackStackEntryCount() > 1) {
                            leftAreaType3 = LeftAreaType.BACK;
                        } else {
                            leftAreaType3 = leftAreaType4;
                        }
                        this.j = leftAreaType3;
                        if (leftAreaType3 == leftAreaType4) {
                            rightAreaType = RightAreaType.CLOSE;
                        }
                        this.k = rightAreaType;
                    }
                } else if (panelType.equals("fullscreen")) {
                    FragmentActivity activity3 = fragment.getActivity();
                    if (activity3 != null && (supportFragmentManager4 = activity3.getSupportFragmentManager()) != null && supportFragmentManager4.getBackStackEntryCount() > 1) {
                        leftAreaType2 = LeftAreaType.BACK;
                    } else {
                        leftAreaType2 = LeftAreaType.CLOSE;
                    }
                    this.j = leftAreaType2;
                    if (fragment.EV() == Step.PHONE_PASSWORD_LOGIN) {
                        this.j = LeftAreaType.BACK;
                    }
                    this.k = RightAreaType.HELP;
                }
            } else if (panelType.equals("window")) {
                if ((fragment instanceof BaseAccountLoginFragment) && ((BaseAccountLoginFragment) fragment).eW()) {
                    FragmentActivity activity4 = fragment.getActivity();
                    if (activity4 != null && (supportFragmentManager = activity4.getSupportFragmentManager()) != null && supportFragmentManager.getBackStackEntryCount() > 1) {
                        leftAreaType = LeftAreaType.BACK;
                    } else {
                        leftAreaType = leftAreaType4;
                    }
                    this.j = leftAreaType;
                    if (leftAreaType == leftAreaType4) {
                        rightAreaType = RightAreaType.CLOSE;
                    }
                    this.k = rightAreaType;
                } else {
                    this.j = leftAreaType4;
                    this.k = RightAreaType.CLOSE;
                }
            }
            Integer numValueOf = null;
            if ((!Intrinsics.areEqual(fragment.getPanelType(), "window") || !fragment.KV() || !(fragment instanceof BaseAccountLoginFragment) || (baseAccountLoginFragment = (BaseAccountLoginFragment) fragment) == null || !baseAccountLoginFragment.eW()) && (arguments = fragment.getArguments()) != null && arguments.getBoolean("is_from_force_login", false)) {
                Bundle arguments2 = fragment.getArguments();
                if (arguments2 != null) {
                    numValueOf = Integer.valueOf(arguments2.getInt("not_allow_to_close", 0));
                }
                if (NullableExtensionsKt.atLeastZeroInt(numValueOf) == 1 && ((activity = fragment.getActivity()) == null || (supportFragmentManager3 = activity.getSupportFragmentManager()) == null || supportFragmentManager3.getBackStackEntryCount() <= 1)) {
                    this.j = leftAreaType4;
                    this.k = RightAreaType.HELP;
                } else {
                    FragmentActivity activity5 = fragment.getActivity();
                    if (activity5 == null || (supportFragmentManager2 = activity5.getSupportFragmentManager()) == null || supportFragmentManager2.getBackStackEntryCount() <= 1) {
                        if (fragment.EV() == Step.PHONE_PASSWORD_LOGIN) {
                            z = true;
                        }
                        C0V9Q c0v9q = ForceLoginStyle.Companion;
                        String strLIZ = LoginGuidingStrategyData.LIZ();
                        c0v9q.getClass();
                        int i = C0V9P.LIZ[C0V9Q.LIZ(strLIZ).ordinal()];
                        if (i != 1) {
                            if (i == 2) {
                                this.k = RightAreaType.SKIP;
                                if (!z) {
                                    this.j = leftAreaType4;
                                }
                            }
                        } else if (!z) {
                            this.j = LeftAreaType.SKIP;
                        }
                    }
                }
            }
            LIZLLL(this.j, fragment);
            LJ(this.k, fragment);
            return;
        }
        LIZLLL(forceLeftType, fragment);
        LJ(forceRightType, fragment);
    }
}
