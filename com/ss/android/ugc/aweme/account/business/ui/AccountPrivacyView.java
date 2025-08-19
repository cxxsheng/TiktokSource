package com.ss.android.ugc.aweme.account.business.ui;

import X.C0A26;
import X.C0VCX;
import X.C0VEN;
import X.C0XNL;
import X.C800090VKa;
import X.C817760Vvn;
import X.InterfaceC675100QTh;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS157S0100000_19;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.text.Spannable;
import android.text.method.LinkMovementMethod;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Animation;
import android.widget.Checkable;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.dux.widget.DuxCheckBox;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.dux.window.interfaces.OnBreakPointChangeListener;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.login.DYLoginActivity;
import com.ss.android.ugc.aweme.account.business.ui.AccountPrivacyView;
import com.ss.android.ugc.aweme.account.experiment.AccountLoginLimitLargeFontExp;
import com.ss.android.ugc.aweme.account.ui.dialog.AccountPrivacyDialog;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes13.dex */
public final class AccountPrivacyView extends LinearLayout implements Animation.AnimationListener {
    public Map<Integer, View> a;
    public final Lazy b;
    public BaseAccountFlowFragment c;
    public boolean d;
    public boolean e;
    public HashMap<String, String> f;
    public String g;
    public String h;
    public Observer<BreakPointUpdate> i;
    public final Lazy j;
    public final Lazy k;
    public AccountPrivacyDialog l;

    /* renamed from: m, reason: collision with root package name */
    public Spannable f8451m;
    public final Lazy n;
    public Function1<? super Boolean, Unit> o;
    public Function1<? super Boolean, Unit> p;
    public Function0<Boolean> q;

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
    }

    public final Function0<Boolean> getAcceptChecker() {
        return this.q;
    }

    public final Function1<Boolean, Unit> getOnCheckChangeListener() {
        return this.o;
    }

    public final Function1<Boolean, Unit> getOnDialogDismissListener() {
        return this.p;
    }

    private final View getView() {
        return LIZ(R.id.uno);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        LIZIZ();
    }

    private final boolean getHidePrivacyCheckBox() {
        return ((Boolean) this.b.getValue()).booleanValue();
    }

    private final LifecycleObserver getRemindPopLifecycleObserver() {
        return (LifecycleObserver) this.n.getValue();
    }

    private final DmtToast getToast() {
        return (DmtToast) this.k.getValue();
    }

    public final Checkable getCheckable() {
        return (Checkable) LIZ(R.id.uno);
    }

    public final Animation getRemindAnimation() {
        return (Animation) this.j.getValue();
    }

    public final boolean LJFF() {
        AccountPrivacyDialog accountPrivacyDialog;
        if (!this.e || (accountPrivacyDialog = this.l) == null || !accountPrivacyDialog.isShowing()) {
            return false;
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        Observer<BreakPointUpdate> observer = this.i;
        duxWindowAdaptManager.getClass();
        DuxWindowAdaptManager.LJIJ(observer);
        this.i = null;
    }

    public final void LIZIZ() {
        if (this.c != null && this.i == null && IPadCommonServiceDelegate.INSTANCE.isPad()) {
            DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
            BaseAccountFlowFragment baseAccountFlowFragment = this.c;
            if (!(baseAccountFlowFragment instanceof LifecycleOwner)) {
                baseAccountFlowFragment = null;
            }
            BreakPointConfig breakPointConfig = new BreakPointConfig((LifecycleOwner) baseAccountFlowFragment);
            OnBreakPointChangeListener onBreakPointChangeListener = new OnBreakPointChangeListener() { // from class: X.0VDW
                @Override // com.bytedance.dux.window.interfaces.OnBreakPointChangeListener
                public final void onChange(BreakPointUpdate windowSizeWithPageSize) {
                    Intrinsics.checkNotNullParameter(windowSizeWithPageSize, "windowSizeWithPageSize");
                    if (windowSizeWithPageSize.getPageSize().getWidth() < 390.0f) {
                        DuxWindowAdaptManager.INSTANCE.getClass();
                        if (DuxWindowAdaptManager.LJIILL()) {
                            AccountPrivacyDialog accountPrivacyDialog = this.a.l;
                            if (accountPrivacyDialog != null && accountPrivacyDialog.isShowing()) {
                                C0X1W.LIZ(this.a.l);
                            }
                            this.a.getRemindAnimation().cancel();
                        }
                    }
                }
            };
            duxWindowAdaptManager.getClass();
            this.i = DuxWindowAdaptManager.LIZ(breakPointConfig, onBreakPointChangeListener);
        }
    }

    public final boolean LJ() {
        Function0<Boolean> function0 = this.q;
        if (function0 != null) {
            if (function0.invoke().booleanValue()) {
                return true;
            }
            return false;
        }
        if (getView().getVisibility() == 0 && getCheckable().isChecked()) {
            return true;
        }
        return false;
    }

    public final void LJIIJ() {
        int i;
        TextView textView = (TextView) LIZ(R.id.tti);
        if (getView().getVisibility() == 0 && ((TextView) LIZ(R.id.tti)).getLineCount() > 1) {
            i = 8388611;
        } else {
            i = 49;
        }
        textView.setGravity(i);
    }

    public final void LJIIIZ() {
        CharSequence text;
        int i;
        String str;
        DmtTextView dmtTextView = (DmtTextView) LIZ(R.id.tti);
        if (dmtTextView != null && (text = dmtTextView.getText()) != null) {
            AhaUtil.Companion.getClass();
            if (getCheckable().isChecked()) {
                i = R.string.__res_0x7f111341;
            } else {
                i = R.string.__res_0x7f11b4d2;
            }
            String strLJFF = C817760Vvn.LJFF(i);
            View viewLIZ = LIZ(R.id.tti);
            if (viewLIZ != null) {
                if (strLJFF != null) {
                    str = String.format(strLJFF, Arrays.copyOf(new Object[]{text}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                } else {
                    str = null;
                }
                viewLIZ.setContentDescription(str);
            }
        }
    }

    public final void setAcceptChecker(Function0<Boolean> function0) {
        this.q = function0;
    }

    public final void setDialogTitle(String str) {
        this.h = str;
    }

    public final void setOnCheckChangeListener(Function1<? super Boolean, Unit> function1) {
        this.o = function1;
    }

    public final void setOnDialogDismissListener(Function1<? super Boolean, Unit> function1) {
        this.p = function1;
    }

    public final void setChecked(boolean z) {
        getCheckable().setChecked(z);
    }

    public final void LIZJ(BaseAccountFlowFragment baseAccountFlowFragment) {
        this.c = baseAccountFlowFragment;
        if (isAttachedToWindow()) {
            LIZIZ();
        }
    }

    public final void setAcceptPrivacyAndTerm(boolean z) {
        int i;
        View view = getView();
        if (z) {
            i = 8;
        } else {
            i = 0;
        }
        view.setVisibility(i);
    }

    public final void LJII(Function0<Unit> afterAccept) {
        Intrinsics.checkNotNullParameter(afterAccept, "afterAccept");
        LJI(this, this.c, new ALambdaS850S0100000_19(afterAccept, (Function0<? extends ArrayList<C0A26>>) 367), 2);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        Activity activity = ViewUtils.getActivity(this);
        if (activity != null && !activity.isFinishing() && this.d) {
            getToast().show();
        }
    }

    public final void setButtonDrawable(int i) {
        View view = getView();
        if (view != null) {
            view.setBackground(ContextCompat.getDrawable(getContext(), i));
        }
    }

    public final void setClickStatus(boolean z) {
        LIZ(R.id.uno).setClickable(z);
        ((TextView) LIZ(R.id.tti)).setEnabled(z);
        setEnabled(z);
    }

    public final void setNonLinkTextColor(int i) {
        ((TextView) LIZ(R.id.tti)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), i));
    }

    public final void setPrivacyText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        ((TextView) LIZ(R.id.tti)).setText(text);
    }

    public final View LIZ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.ui.AccountPrivacyView", "com_ss_android_ugc_aweme_account_business_ui_AccountPrivacyView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccountPrivacyView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(266));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 368));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 370));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 369));
        LIZLLL(context, null);
    }

    public final void setPrivacySpannable(Spannable spannable) {
        Intrinsics.checkNotNullParameter(spannable, "spannable");
        if (this.f8451m == null) {
            this.f8451m = spannable;
        }
        ((TextView) LIZ(R.id.tti)).setText(spannable);
        ((TextView) LIZ(R.id.tti)).setMovementMethod(LinkMovementMethod.getInstance());
        ((TextView) LIZ(R.id.tti)).setHighlightColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), android.R.color.transparent));
        LJIIIZ();
        TimonTransmit.android_view_View_post(LIZ(R.id.tti), new Runnable() { // from class: X.0VDZ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJIIJ();
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccountPrivacyView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attributeSet");
        this.a = new LinkedHashMap();
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(266));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 368));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 370));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 369));
        LIZLLL(context, attributeSet);
    }

    public final void LIZLLL(final Context context, AttributeSet attributeSet) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        BaseAccountFlowFragment baseAccountFlowFragmentD4;
        int iDp2px;
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d03c8, this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040111, R.attr.__res_0x7f040a22, R.attr.__res_0x7f040a23, R.attr.__res_0x7f040a24, R.attr.__res_0x7f040a25});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        Integer num = C0VEN.LIZIZ.LJIIIIZZ(context).LJ;
        if (num != null) {
            int iIntValue = num.intValue();
            DuxCheckBox duxCheckBox = (DuxCheckBox) LIZ(R.id.uno);
            duxCheckBox.setButtonDrawable(ContextCompat.getDrawable(context, iIntValue));
            DuxCheckBox.LJIIIIZZ(duxCheckBox);
        }
        ((ImageView) LIZ(R.id.uno)).setVisibility(0);
        ViewGroup.LayoutParams layoutParams = LIZ(R.id.uno).getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        } else {
            marginLayoutParams = null;
        }
        if (marginLayoutParams != null) {
            if (PadCommonServiceImpl.LIZJ().isPad()) {
                iDp2px = (int) DuxUnitExtensionKt.dp2px(0.35f);
            } else {
                iDp2px = DuxUnitExtensionKt.dp2px(1);
            }
            marginLayoutParams.topMargin = iDp2px;
        }
        boolean z = typedArrayObtainStyledAttributes.getBoolean(0, false);
        if (!z && !AccountLoginLimitLargeFontExp.LIZ()) {
            ViewGroup.LayoutParams layoutParams2 = getView().getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) layoutParams2;
            AhaUtil.Companion.getClass();
            if (C817760Vvn.LIZJ(R.dimen.__res_0x7f0701c9) > C817760Vvn.LIZJ(R.dimen.__res_0x7f0701c7)) {
                layoutParams3.topMargin = (int) (((r2 - r1) * 0.5d) + C817760Vvn.LIZJ(R.dimen.__res_0x7f0701c8));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getView(), layoutParams3);
            }
        }
        getView().setVisibility(0);
        getCheckable().setChecked(false);
        setClickStatus(true);
        BaseAccountFlowActivity baseAccountFlowActivityLIZ = C800090VKa.LIZ(context);
        if (baseAccountFlowActivityLIZ != null && (baseAccountFlowFragmentD4 = baseAccountFlowActivityLIZ.d4()) != null) {
            ((C0VCX) baseAccountFlowFragmentD4.I.getValue()).a.observe(baseAccountFlowFragmentD4, new AObjectS157S0100000_19(this, 17));
        }
        ((DuxCheckBox) LIZ(R.id.uno)).setOnCheckedChangeListener(new InterfaceC675100QTh() { // from class: X.0VDa
            @Override // X.InterfaceC675100QTh
            public final void LIZ(DuxCheckBox buttonView, boolean z2) {
                String suggestMethod;
                String enterFrom;
                String enterMethod;
                Intrinsics.checkNotNullParameter(buttonView, "buttonView");
                if (z2) {
                    C793650Uy0 c793650Uy0 = new C793650Uy0();
                    BaseAccountFlowFragment baseAccountFlowFragment = this.LIZ.c;
                    String panelType = null;
                    if (baseAccountFlowFragment != null) {
                        suggestMethod = baseAccountFlowFragment.getSuggestMethod();
                    } else {
                        suggestMethod = null;
                    }
                    c793650Uy0.LJFF("login_suggest_method", suggestMethod);
                    BaseAccountFlowFragment baseAccountFlowFragment2 = this.LIZ.c;
                    if (baseAccountFlowFragment2 != null) {
                        enterFrom = baseAccountFlowFragment2.getEnterFrom();
                    } else {
                        enterFrom = null;
                    }
                    c793650Uy0.LJFF("enter_from", enterFrom);
                    BaseAccountFlowFragment baseAccountFlowFragment3 = this.LIZ.c;
                    if (baseAccountFlowFragment3 != null) {
                        enterMethod = baseAccountFlowFragment3.getEnterMethod();
                    } else {
                        enterMethod = null;
                    }
                    c793650Uy0.LJFF("enter_method", enterMethod);
                    BaseAccountFlowFragment baseAccountFlowFragment4 = this.LIZ.c;
                    if (baseAccountFlowFragment4 != null) {
                        panelType = baseAccountFlowFragment4.getPanelType();
                    }
                    c793650Uy0.LJFF("login_panel_type", panelType);
                    c793650Uy0.LJFF("params_for_special", "uc_login");
                    c793650Uy0.LJFF("sub_channel", AppContextManager.INSTANCE.getSubChannel());
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("login_terms_agree_click", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.ui.AccountPrivacyView", "com.ss.android.ugc.aweme.account.business.ui.AccountPrivacyView$initView$3", "onCheckedChanged", "(Lcom/bytedance/dux/widget/DuxCheckBox;Z)V", "0");
                }
                AccountPrivacyView accountPrivacyView = this.LIZ;
                Context context2 = context;
                accountPrivacyView.getClass();
                if (context2 instanceof DYLoginActivity) {
                    ((C798280VDb) ViewModelProviders.of((FragmentActivity) context2).get(C798280VDb.class)).a.setValue(Boolean.valueOf(z2));
                }
                Function1<? super Boolean, Unit> function1 = accountPrivacyView.o;
                if (function1 != null) {
                    function1.invoke(Boolean.valueOf(z2));
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.tti), new ACListenerS40S0100000_2(this, 1334));
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, -1);
        if (dimensionPixelSize > 0) {
            ((AppCompatTextView) LIZ(R.id.tti)).setTextSize(0, dimensionPixelSize);
            ViewGroup.LayoutParams layoutParams4 = getView().getLayoutParams();
            int i = dimensionPixelSize + 1;
            layoutParams4.width = i;
            layoutParams4.height = i;
            getView().setPadding(2, 2, 2, 2);
        }
        if (z && dimensionPixelSize > 0) {
            ViewGroup.LayoutParams layoutParams5 = getView().getLayoutParams();
            Intrinsics.checkNotNull(layoutParams5, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            LinearLayout.LayoutParams layoutParams6 = (LinearLayout.LayoutParams) layoutParams5;
            AhaUtil.Companion.getClass();
            int iLIZJ = (int) (((dimensionPixelSize - C817760Vvn.LIZJ(R.dimen.__res_0x7f0701c7)) * 0.5d) + C817760Vvn.LIZJ(R.dimen.__res_0x7f0701c8));
            if (iLIZJ > 0) {
                layoutParams6.topMargin = iLIZJ;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getView(), layoutParams6);
            }
        }
        ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(1);
        if (colorStateList != null) {
            ((TextView) LIZ(R.id.tti)).setTextColor(colorStateList);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS40S0100000_2(this, 1335));
        ViewCompat.setAccessibilityDelegate(this, new AccessibilityDelegateCompat() { // from class: X.0VDY
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public void onPopulateAccessibilityEvent(View host, AccessibilityEvent event) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(event, "event");
                super.onPopulateAccessibilityEvent(host, event);
                this.a.LJIIIZ();
            }
        });
        float f = 5;
        final int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        final int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        if (getVisibility() == 0) {
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0WlJ
                public CallbackRunnable _d_p;
                public final /* synthetic */ int d = 0;
                public final /* synthetic */ int e = 0;

                @Override // java.lang.Runnable
                public final void run() {
                    View view;
                    Object parent = this.getParent();
                    if ((parent instanceof View) && (view = (View) parent) != null) {
                        View view2 = this;
                        int i2 = iRoundToInt;
                        int i3 = iRoundToInt2;
                        int i4 = this.d;
                        int i5 = this.e;
                        Rect rect = new Rect();
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(view2, rect);
                        Rect rect2 = new Rect();
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(view2, rect2);
                        view2.setEnabled(true);
                        rect.top -= i2;
                        rect.bottom += i3;
                        rect.left -= i4;
                        rect.right += i5;
                        view.setTouchDelegate(new TouchDelegate(rect2, rect, view2) { // from class: X.0WlI
                            public final Rect LIZ;
                            public final Rect LIZIZ;
                            public final View LIZJ;
                            public final Rect LIZLLL;

                            @Override // android.view.TouchDelegate
                            public final boolean onTouchEvent(MotionEvent event) {
                                float left;
                                Intrinsics.checkNotNullParameter(event, "event");
                                if (this.LIZIZ.contains((int) event.getX(), (int) event.getY())) {
                                    Rect rect3 = this.LIZ;
                                    float top = 0.0f;
                                    if (0.0f < rect3.left) {
                                        left = this.LIZLLL.left + 0.0f;
                                    } else {
                                        left = 0.0f;
                                    }
                                    if (left > rect3.right) {
                                        left -= this.LIZLLL.right;
                                    }
                                    if (0.0f < rect3.top) {
                                        top = 0.0f + this.LIZLLL.top;
                                    }
                                    if (top > rect3.bottom) {
                                        top -= this.LIZLLL.bottom;
                                    }
                                    View view3 = this.LIZJ;
                                    while (view3 != null && view3.getTouchDelegate() != this) {
                                        left -= view3.getLeft();
                                        top -= view3.getTop();
                                        Object parent2 = view3.getParent();
                                        if (!(parent2 instanceof View)) {
                                            break;
                                        }
                                        view3 = (View) parent2;
                                    }
                                    event.offsetLocation(left, top);
                                    return this.LIZJ.dispatchTouchEvent(event);
                                }
                                return super.onTouchEvent(event);
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(rect, view2);
                                Intrinsics.checkNotNullParameter(rect2, "originBounds");
                                Intrinsics.checkNotNullParameter(rect, "bounds");
                                Intrinsics.checkNotNullParameter(view2, "delegateView");
                                this.LIZ = rect2;
                                this.LIZIZ = rect;
                                this.LIZJ = view2;
                                Rect rect3 = new Rect();
                                rect3.left = rect2.left - rect.left;
                                rect3.right = rect.right - rect2.right;
                                rect3.top = rect2.top - rect.top;
                                rect3.bottom = rect.bottom - rect2.bottom;
                                this.LIZLLL = rect3;
                            }
                        });
                    }
                }
            });
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJI(com.ss.android.ugc.aweme.account.business.ui.AccountPrivacyView r5, androidx.fragment.app.Fragment r6, kotlin.jvm.functions.Function0 r7, int r8) {
        /*
            Method dump skipped, instructions count: 242
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.account.business.ui.AccountPrivacyView.LJI(com.ss.android.ugc.aweme.account.business.ui.AccountPrivacyView, androidx.fragment.app.Fragment, kotlin.jvm.functions.Function0, int):void");
    }

    public static void LJIIIIZZ(AccountPrivacyView accountPrivacyView, HashMap map, Spannable spannable, String str, int i) {
        boolean z;
        if ((i & 1) != 0) {
            map = null;
        }
        if ((i & 2) != 0) {
            spannable = null;
        }
        if ((i & 4) != 0) {
            str = null;
        }
        if ((i & 8) != 0) {
            z = true;
        } else {
            z = false;
        }
        accountPrivacyView.e = z;
        accountPrivacyView.f = map;
        accountPrivacyView.g = str;
        if (spannable != null) {
            accountPrivacyView.f8451m = spannable;
        }
    }
}
