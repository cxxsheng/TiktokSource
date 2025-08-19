package com.ss.android.ugc.aweme.account.business.ui;

import X.C0E4J;
import X.C0V5N;
import X.C0VCX;
import X.C0VEN;
import X.C0VK2;
import X.C0XNL;
import X.C1254720ieB;
import X.C1261570ipE;
import X.C673430QMw;
import X.C800090VKa;
import X.InterfaceC799830VJa;
import X.InterfaceC800720VMl;
import X.ViewOnClickListenerC303160Bnj;
import X.ViewOnClickListenerC823720WCx;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieListener;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.douyin.IUITrackerService;
import com.bytedance.timon.douyin.service.UITrackerServiceImpl;
import com.bytedance.timon.douyin.uitracker.model.OnClickListenerDelegate;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton;
import com.ss.android.ugc.aweme.account.experiment.AccountLoginPanelAccessPanelManagerExperiment;
import com.ss.android.ugc.aweme.account.service.flavor.DouyinAccountFlavorService;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.AdViewOnClickDelegate;
import com.ss.android.ugc.aweme.lancet.ViewClickLancet;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.views.RoundedFrameLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import defpackage.v2;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;
import t.TimonTransmit;

/* loaded from: classes13.dex */
public final class DuxAccountActionButton extends RoundedFrameLayout implements InterfaceC799830VJa, View.OnClickListener {
    public boolean c;
    public final int d;
    public AccountActionState e;
    public View.OnClickListener f;
    public String g;
    public String h;
    public String i;
    public String j;
    public final DuxButton k;
    public final LottieAnimationView l;

    /* renamed from: m, reason: collision with root package name */
    public final LottieAnimationView f8452m;
    public final C0VK2 n;
    public boolean o;

    public final void setOnClickWhenDisableListener(InterfaceC800720VMl l) {
        Intrinsics.checkNotNullParameter(l, "l");
    }

    public final boolean getEnableFastClickProtection() {
        return this.o;
    }

    public final CharSequence getText() {
        DuxButton duxButton = this.k;
        if (duxButton != null) {
            return duxButton.getText();
        }
        return null;
    }

    @Override // android.view.View
    public final boolean isEnabled() {
        DuxButton duxButton = this.k;
        if (duxButton != null) {
            return duxButton.isEnabled();
        }
        return super.isEnabled();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        setState(AccountActionState.NORMAL);
        super.onDetachedFromWindow();
    }

    public final Paint getPaint() {
        TextPaint paint;
        DuxButton duxButton = this.k;
        if (duxButton != null && (paint = duxButton.getPaint()) != null) {
            return paint;
        }
        return new Paint();
    }

    public final void setButtonRadius(int i) {
        setRadius(i);
    }

    public final void setEnableFastClickProtection(boolean z) {
        this.o = z;
    }

    public final void LJII(String loadingText) {
        Intrinsics.checkNotNullParameter(loadingText, "loadingText");
        this.j = loadingText;
    }

    public final void setActionDisableToastText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.g = text;
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        DuxButton duxButton = this.k;
        if (duxButton != null) {
            duxButton.setBackgroundTintList(colorStateList);
        }
    }

    public final void setText(CharSequence charSequence) {
        DuxButton duxButton = this.k;
        if (duxButton != null) {
            duxButton.setText(charSequence);
        }
    }

    public final void setButtonTextSizeDip(float f) {
        DuxButton duxButton = this.k;
        if (duxButton != null) {
            duxButton.setTextSize(1, f);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZIZ(this, view);
        } else {
            OperateMonitor.onClick(view, DuxAccountActionButton.class.getName());
            LIZIZ(this, view);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent != null && motionEvent.getAction() == 1 && !isEnabled() && !StringUtils.isEmpty(this.g)) {
            DmtToast.makeNeutralToast(getContext(), this.g).show();
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.ss.android.ugc.aweme.views.RoundedFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.ui.DuxAccountActionButton", "com_ss_android_ugc_aweme_account_business_ui_DuxAccountActionButton_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setButtonIconResource(int i) {
        DuxButton duxButton = this.k;
        if (duxButton != null) {
            duxButton.setIconPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        DuxButton duxButton2 = this.k;
        if (duxButton2 != null) {
            duxButton2.setIconResource(i);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        BaseAccountFlowFragment baseAccountFlowFragmentD4;
        super.setEnabled(z);
        DuxButton duxButton = this.k;
        if (duxButton != null) {
            duxButton.setEnabled(z);
        }
        AccountActionState accountActionState = this.e;
        if (accountActionState != AccountActionState.NORMAL) {
            return;
        }
        if (z) {
            setState(accountActionState);
            if (!this.c) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                FragmentActivity fragmentActivityAsFragmentActivity = IMExtensionsKt.asFragmentActivity(context);
                if (fragmentActivityAsFragmentActivity != null) {
                    Context context2 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    BaseAccountFlowActivity baseAccountFlowActivityLIZ = C800090VKa.LIZ(context2);
                    String suggestMethod = null;
                    if (baseAccountFlowActivityLIZ != null) {
                        baseAccountFlowFragmentD4 = baseAccountFlowActivityLIZ.d4();
                    } else {
                        baseAccountFlowFragmentD4 = null;
                    }
                    Set<String> set = ((C0V5N) ViewModelProviders.of(fragmentActivityAsFragmentActivity).get(C0V5N.class)).c;
                    if (baseAccountFlowFragmentD4 != null) {
                        suggestMethod = baseAccountFlowFragmentD4.getSuggestMethod();
                    }
                    if (CollectionsKt___CollectionsKt.contains(set, suggestMethod)) {
                        return;
                    }
                }
                TimonTransmit.android_view_View_postDelayed(this, this.n, PageSessionHandleDelay.DEFAULT);
                return;
            }
            return;
        }
        setText(this.i);
        TimonTransmit.android_view_View_removeCallbacks(this, this.n);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        View.OnClickListener onClickListenerDelegate;
        this.f = onClickListener;
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && C1261570ipE.LIZIZ()) {
            onClickListenerDelegate = new C0E4J(this, this);
        } else {
            onClickListenerDelegate = this;
        }
        IUITrackerService iUITrackerServiceLIZ = UITrackerServiceImpl.LIZ();
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && (iUITrackerServiceLIZ.enableClickHook() || ViewClickLancet.isUserMonkeyFunc(iUITrackerServiceLIZ))) {
            onClickListenerDelegate = new OnClickListenerDelegate(this, onClickListenerDelegate);
        }
        View.OnClickListener viewOnClickListenerC823720WCx = new ViewOnClickListenerC823720WCx(onClickListenerDelegate);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && LocalTest.get().isAdSnapShotInited()) {
            viewOnClickListenerC823720WCx = new AdViewOnClickDelegate(viewOnClickListenerC823720WCx);
        }
        if (C1254720ieB.LIZIZ) {
            viewOnClickListenerC823720WCx = new ViewOnClickListenerC303160Bnj(viewOnClickListenerC823720WCx);
        }
        super.setOnClickListener(viewOnClickListenerC823720WCx);
    }

    public final void setState(AccountActionState state) {
        BaseAccountFlowFragment baseAccountFlowFragmentD4;
        Intrinsics.checkNotNullParameter(state, "state");
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        BaseAccountFlowActivity baseAccountFlowActivityLIZ = C800090VKa.LIZ(context);
        if (baseAccountFlowActivityLIZ != null && (baseAccountFlowFragmentD4 = baseAccountFlowActivityLIZ.d4()) != null) {
            ((C0VCX) baseAccountFlowFragmentD4.I.getValue()).a.setValue(state);
        }
        AccountActionState accountActionState = this.e;
        if (accountActionState == AccountActionState.LOADING && accountActionState == state) {
            return;
        }
        this.e = state;
        int i = C673430QMw.LIZ[state.ordinal()];
        if (i != 1) {
            if (i != 2) {
                DuxButton duxButton = this.k;
                if (duxButton != null) {
                    duxButton.endLoading();
                }
                LottieAnimationView lottieAnimationView = this.f8452m;
                if (lottieAnimationView != null) {
                    lottieAnimationView.cancelAnimation();
                }
                LottieAnimationView lottieAnimationView2 = this.f8452m;
                if (lottieAnimationView2 != null) {
                    ViewExtensionsKt.makeGone(lottieAnimationView2);
                }
                setText(this.h);
                return;
            }
            TimonTransmit.android_view_View_removeCallbacks(this, this.n);
            int i2 = this.d;
            if (i2 != 0) {
                if (i2 != 1) {
                    return;
                }
                LottieAnimationView lottieAnimationView3 = this.f8452m;
                if (lottieAnimationView3 != null) {
                    ViewExtensionsKt.LJIIIIZZ(lottieAnimationView3);
                    lottieAnimationView3.setRepeatCount(-1);
                    lottieAnimationView3.setRepeatMode(1);
                    lottieAnimationView3.playAnimation();
                }
                DuxButton duxButton2 = this.k;
                if (duxButton2 != null) {
                    duxButton2.setIcon(null);
                }
                setText(null);
                return;
            }
            DuxButton duxButton3 = this.k;
            if (duxButton3 != null) {
                duxButton3.startLoading();
            }
            String str = this.j;
            if (str == null) {
                return;
            }
            setText(str);
            return;
        }
        DuxButton duxButton4 = this.k;
        if (duxButton4 != null) {
            duxButton4.endLoading();
        }
        LottieAnimationView lottieAnimationView4 = this.f8452m;
        if (lottieAnimationView4 != null) {
            lottieAnimationView4.cancelAnimation();
        }
        LottieAnimationView lottieAnimationView5 = this.f8452m;
        if (lottieAnimationView5 != null) {
            ViewExtensionsKt.makeGone(lottieAnimationView5);
        }
        setText(this.h);
    }

    public final void LIZLLL(String oldString, String newString) {
        String strReplace$default;
        Intrinsics.checkNotNullParameter(oldString, "oldString");
        Intrinsics.checkNotNullParameter(newString, "newString");
        String str = this.h;
        if (str != null) {
            strReplace$default = StringsKt__StringsJVMKt.replace$default(str, oldString, newString, false, 4, (Object) null);
        } else {
            strReplace$default = null;
        }
        this.h = strReplace$default;
        setText(strReplace$default);
    }

    public final void LIZJ(String oldString, String newString) {
        String strReplace$default;
        Intrinsics.checkNotNullParameter(oldString, "oldString");
        Intrinsics.checkNotNullParameter(newString, "newString");
        String str = this.i;
        if (str != null) {
            strReplace$default = StringsKt__StringsJVMKt.replace$default(str, oldString, newString, false, 4, (Object) null);
        } else {
            strReplace$default = null;
        }
        this.i = strReplace$default;
        if (!isEnabled()) {
            setText(this.i);
        }
    }

    public static void LIZIZ(DuxAccountActionButton duxAccountActionButton, View view) {
        String simpleName;
        BaseAccountFlowFragment baseAccountFlowFragmentD4;
        if (duxAccountActionButton.e == AccountActionState.NORMAL && duxAccountActionButton.isEnabled()) {
            if (!duxAccountActionButton.o) {
                View.OnClickListener onClickListener = duxAccountActionButton.f;
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                }
            } else if (!NoDoubleClickUtils.isDoubleClick(view)) {
                if (AccountLoginPanelAccessPanelManagerExperiment.LIZ()) {
                    Context context = duxAccountActionButton.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    if (IMExtensionsKt.asFragmentActivity(context) != null) {
                        Context context2 = duxAccountActionButton.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        BaseAccountFlowActivity baseAccountFlowActivityLIZ = C800090VKa.LIZ(context2);
                        if (baseAccountFlowActivityLIZ != null && (baseAccountFlowFragmentD4 = baseAccountFlowActivityLIZ.d4()) != null) {
                            ((C0VCX) ViewModelProviders.of(baseAccountFlowFragmentD4).get(C0VCX.class)).c.setValue(Boolean.TRUE);
                        }
                    }
                }
                duxAccountActionButton.c = true;
                TimonTransmit.android_view_View_removeCallbacks(duxAccountActionButton, duxAccountActionButton.n);
                View.OnClickListener onClickListener2 = duxAccountActionButton.f;
                if (onClickListener2 != null) {
                    onClickListener2.onClick(view);
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(duxAccountActionButton.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.ui.DuxAccountActionButton", "com_ss_android_ugc_aweme_account_business_ui_DuxAccountActionButton_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0VK2] */
    /* JADX WARN: Type inference failed for: r0v31, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r0v37, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r0v54, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v2, types: [T, com.airbnb.lottie.LottieTask] */
    public DuxAccountActionButton(final Context context, AttributeSet attributeSet) {
        int iIntValue;
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = AccountActionState.NORMAL;
        this.g = "";
        this.n = new Runnable() { // from class: X.0VK2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                BaseAccountFlowActivity baseAccountFlowActivityLIZ;
                BaseAccountFlowFragment baseAccountFlowFragmentD4;
                DuxAccountActionButton duxAccountActionButton = this.a;
                if (duxAccountActionButton.c) {
                    return;
                }
                LottieAnimationView lottieAnimationView = duxAccountActionButton.l;
                if (lottieAnimationView != null) {
                    ViewExtensionsKt.LJIIIIZZ(lottieAnimationView);
                }
                LottieAnimationView lottieAnimationView2 = this.a.l;
                if (lottieAnimationView2 != null) {
                    lottieAnimationView2.playAnimation();
                }
                FragmentActivity fragmentActivityAsFragmentActivity = IMExtensionsKt.asFragmentActivity(context);
                if (fragmentActivityAsFragmentActivity != null && (baseAccountFlowActivityLIZ = C800090VKa.LIZ(context)) != null && (baseAccountFlowFragmentD4 = baseAccountFlowActivityLIZ.d4()) != null) {
                    ((C0V5N) ViewModelProviders.of(fragmentActivityAsFragmentActivity).get(C0V5N.class)).c.add(baseAccountFlowFragmentD4.getSuggestMethod());
                }
            }
        };
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d0356, this);
        LottieAnimationView lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.bk__res_0x7f0a0ea7);
        this.l = lottieAnimationView;
        DuxButton duxButton = new DuxButton(context, attributeSet, 0);
        this.k = duxButton;
        addView(duxButton, new FrameLayout.LayoutParams(-1, -1, 17));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040104, R.attr.__res_0x7f0401f7, R.attr.__res_0x7f0404f1, R.attr.__res_0x7f04088a, R.attr.__res_0x7f04088b, R.attr.__res_0x7f04095d});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        String string = typedArrayObtainStyledAttributes.getString(5);
        string = string == null ? "" : string;
        String string2 = typedArrayObtainStyledAttributes.getString(4);
        LJ(string, string2 == null ? "" : string2, typedArrayObtainStyledAttributes.getString(2));
        String string3 = typedArrayObtainStyledAttributes.getString(0);
        this.g = string3 != null ? string3 : "";
        int i = typedArrayObtainStyledAttributes.getInt(3, 0);
        if (i == 1) {
            this.d = i;
            LottieAnimationView lottieAnimationView2 = new LottieAnimationView(context);
            LottieAnimationView lottieAnimationView3 = this.f8452m;
            if (lottieAnimationView3 != null) {
                lottieAnimationView3.setRepeatCount(-1);
            }
            LottieAnimationView lottieAnimationView4 = this.f8452m;
            if (lottieAnimationView4 != null) {
                lottieAnimationView4.setRepeatMode(1);
            }
            lottieAnimationView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
            lottieAnimationView2.setVisibility(8);
            this.f8452m = lottieAnimationView2;
            addView(lottieAnimationView2, new FrameLayout.LayoutParams(-1, -1, 17));
            CallScope callScope = new CallScope();
            if (DouyinAccountFlavorService.LJIILLIIL().isCurrentAppCallOnAdapted()) {
                callScope.getCallResult().value = C0VEN.LIZIZ.LJIIIZ(context).LIZ;
                callScope.setHasMatched(true);
            }
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = "account_login_loading_lottie.json";
            }
            LottieCompositionFactory.fromAsset(context, (String) callScope.getCallResult().value).addListener(new LottieListener() { // from class: X.0VMi
                @Override // com.airbnb.lottie.LottieListener
                public final void onResult(Object obj) {
                    LottieComposition lottieComposition = (LottieComposition) obj;
                    LottieAnimationView lottieAnimationView5 = this.LIZ.f8452m;
                    if (lottieAnimationView5 != null) {
                        lottieAnimationView5.setComposition(lottieComposition);
                    }
                }
            });
        }
        CallScope callScope2 = new CallScope();
        if (DouyinAccountFlavorService.LJIILLIIL().isCurrentAppCallOnAdapted()) {
            CallResult callResult = callScope2.getCallResult();
            Integer num = C0VEN.LIZIZ.LJIIIZ(context).LIZIZ;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = typedArrayObtainStyledAttributes.getInt(1, 0);
            }
            callResult.value = Integer.valueOf(iIntValue);
            callScope2.setHasMatched(true);
        }
        if (!callScope2.getHasMatched()) {
            callScope2.getCallResult().value = Integer.valueOf(typedArrayObtainStyledAttributes.getInt(1, 0));
        }
        if (((Number) callScope2.getCallResult().value).intValue() == 1) {
            setBackground(duxButton.getBackground());
            setRadius(duxButton.getCornerRadius());
            duxButton.setBackground(null);
            duxButton.setBackgroundTintList(null);
            if (lottieAnimationView != null) {
                lottieAnimationView.setRepeatCount(0);
            }
            CallScope callScope3 = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope3.getHasMatched()) {
                CallResult callResult2 = callScope3.getCallResult();
                ?? FromUrl = LottieCompositionFactory.fromUrl(context, "https://lf-dy-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/1325/gecko/resource/follow_feed_lottie_res/account_login_sweep_lottie.json");
                FromUrl.addListener(new LottieListener() { // from class: X.0VMj
                    @Override // com.airbnb.lottie.LottieListener
                    public final void onResult(Object obj) {
                        LottieComposition lottieComposition = (LottieComposition) obj;
                        LottieAnimationView lottieAnimationView5 = this.LIZ.l;
                        if (lottieAnimationView5 != null) {
                            lottieAnimationView5.setComposition(lottieComposition);
                        }
                    }
                });
                callResult2.value = FromUrl;
            }
            callScope3.getCallResult();
        }
        typedArrayObtainStyledAttributes.recycle();
        setPadding(0, 0, 0, 0);
        C0VEN.LIZIZ.LJIILJJIL(context);
        this.o = true;
    }

    public final void LJ(String str, String str2, String str3) {
        this.h = str;
        this.j = str2;
        if (TextUtils.isEmpty(str3)) {
            str3 = this.h;
        }
        this.i = str3;
        if (isEnabled()) {
            setState(this.e);
        } else {
            setEnabled(false);
        }
    }

    public static void LJFF(DuxAccountActionButton duxAccountActionButton, Integer num, Integer num2, Integer num3, int i) {
        String string;
        String string2;
        String string3 = null;
        if ((i & 1) != 0) {
            num = null;
        }
        if ((i & 2) != 0) {
            num2 = null;
        }
        if ((i & 4) != 0) {
            num3 = null;
        }
        duxAccountActionButton.getClass();
        if (num != null) {
            string = duxAccountActionButton.getContext().getString(num.intValue());
        } else {
            string = null;
        }
        if (num2 != null) {
            string2 = duxAccountActionButton.getContext().getString(num2.intValue());
        } else {
            string2 = null;
        }
        if (num3 != null) {
            string3 = duxAccountActionButton.getContext().getString(num3.intValue());
        }
        duxAccountActionButton.LJ(string, string2, string3);
    }
}
