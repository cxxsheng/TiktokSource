package com.ss.android.ugc.aweme.account.business.phone.smslogin;

import X.C0V5I;
import X.C0VD0;
import X.C0VEN;
import X.C0VJ6;
import X.C0XDY;
import X.C19839812d7;
import X.C797080V8l;
import X.C797210V8y;
import X.C803430VWw;
import X.InterpolatorC699100RNp;
import Y.ACListenerS50S0100000_13;
import android.content.Context;
import android.os.Bundle;
import android.text.Spannable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.phone.smslogin.DialogSmsLoginInputPhoneFragmentV2;
import com.ss.android.ugc.aweme.account.business.phone.ui.AccountThirdPartyLoginDialog;
import com.ss.android.ugc.aweme.account.business.ui.AccountHeaderView;
import com.ss.android.ugc.aweme.account.business.ui.AccountOtherLoginSectionView;
import com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton;
import com.ss.android.ugc.aweme.account.service.flavor.DouyinAccountFlavorService;
import com.ss.android.ugc.aweme.account.ui.dialog.LoginGuideThemeUiManager;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.legou.biz.api.ILegouBizService;
import com.ss.android.ugc.aweme.legou.biz.api.LegouBizServiceDefault;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS492S0200000_19;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes13.dex */
public final class DialogSmsLoginInputPhoneFragmentV2 extends BaseSmsLoginInputPhoneLogic {
    public View u1;
    public boolean v1;
    public ViewPropertyAnimator x1;
    public Map<Integer, View> p1 = new LinkedHashMap();
    public final C797080V8l y1 = new C797080V8l(this);

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getFragmentName() {
        return "DialogSmsLoginInputPhoneFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final int getLayout() {
        return R.layout.__res_0x7f0d0396;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getPanelType() {
        return "halfscreen";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/account/business/phone/smslogin/DialogSmsLoginInputPhoneFragmentV2";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "DialogSmsLoginInputPhoneFragmentV2";
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BaseSmsLoginInputPhoneLogic
    public final boolean AW() {
        return C797210V8y.LIZIZ.isReady();
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BaseSmsLoginInputPhoneLogic, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void _$_clearFindViewByIdCache() {
        this.p1.clear();
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BaseSmsLoginInputPhoneLogic
    public final Spannable rW() {
        return sW();
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BaseSmsLoginInputPhoneLogic, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        ViewPropertyAnimator viewPropertyAnimator = this.x1;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    @Override // X.InterfaceC798150VCo
    public final C0VD0 AC() {
        return new C0VD0(R.id.theme_background_image, R.id._0f5_res_0x7f0aac5a, R.id.jx__res_0x7f0a439c, R.id.title, R.id.e88, 96);
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BaseSmsLoginInputPhoneLogic
    public final void vW() {
        DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        DuxToastV2.makeShowSystemToast$default(duxToastV2, contextRequireContext, "验证码发送成功", null, null, 0, false, null, false, 252, null);
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BaseSmsLoginInputPhoneLogic, com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        ViewGroup viewGroup;
        Window window;
        super.onDestroyView();
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
        }
        if ((viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView instanceof ViewGroup) && (viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.u1);
        }
        C19839812d7.LIZLLL(null, this.y1);
        _$_clearFindViewByIdCache();
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BaseSmsLoginInputPhoneLogic
    public final boolean zW() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        CallResult callResult = callScope.getCallResult();
        ?? r3 = Unit.INSTANCE;
        callResult.value = r3;
        boolean z = true;
        callScope.setHasMatched(true);
        if (DouyinAccountFlavorService.LJIILLIIL().isCurrentAppCallOnAdapted()) {
            CallResult callResult2 = callScope.getCallResult();
            boolean zLJIIJ = C0VEN.LIZIZ.LJIIJ();
            callResult2.value = r3;
            callScope.setHasMatched(true);
            z = zLJIIJ;
        }
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = r3;
            z = false;
        }
        callScope.getCallResult();
        return z;
    }

    public final void CW(float f) {
        ViewPropertyAnimator interpolator;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorTranslationY;
        ViewPropertyAnimator duration;
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.root_view);
        if (view_$_findCachedViewById != null && (viewPropertyAnimatorAnimate = view_$_findCachedViewById.animate()) != null && (viewPropertyAnimatorTranslationY = viewPropertyAnimatorAnimate.translationY(f)) != null && (duration = viewPropertyAnimatorTranslationY.setDuration(260L)) != null) {
            interpolator = duration.setInterpolator(new InterpolatorC699100RNp(0.46f, 0.0f, 0.18f, 1.0f));
        } else {
            interpolator = null;
        }
        this.x1 = interpolator;
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BaseSmsLoginInputPhoneLogic, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final View _$_findCachedViewById(int i) {
        if (this.p1 == null) {
            this.p1 = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.p1.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.p1.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BaseSmsLoginInputPhoneLogic, com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        Window window;
        super.onCreate(bundle);
        ALambdaS850S0100000_19 aLambdaS850S0100000_19 = new ALambdaS850S0100000_19(this, 280);
        AccountThirdPartyLoginDialog accountThirdPartyLoginDialog = this.W;
        if (accountThirdPartyLoginDialog != null) {
            accountThirdPartyLoginDialog.v = aLambdaS850S0100000_19;
            accountThirdPartyLoginDialog.w = aLambdaS850S0100000_19;
        }
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            window.setSoftInputMode(18);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BaseSmsLoginInputPhoneLogic
    public final void yW(final View button) {
        long j;
        Intrinsics.checkNotNullParameter(button, "button");
        if (isKeyBoardOpen()) {
            KeyboardUtils.dismissKeyboard(_$_findCachedViewById(R.id.s_j_res_0x7f0a7f0c));
            j = 100;
        } else {
            j = 0;
        }
        TimonTransmit.android_view_View_postDelayed(button, new Runnable() { // from class: X.0V8k
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.isKeyBoardOpen()) {
                    KeyboardUtils.dismissKeyboard(this._$_findCachedViewById(R.id.s_j_res_0x7f0a7f0c));
                    View view = button;
                    final DialogSmsLoginInputPhoneFragmentV2 dialogSmsLoginInputPhoneFragmentV2 = this;
                    TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0V8m
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            AccountThirdPartyLoginDialog accountThirdPartyLoginDialog = dialogSmsLoginInputPhoneFragmentV2.W;
                            if (accountThirdPartyLoginDialog != null) {
                                accountThirdPartyLoginDialog.LJFF();
                            }
                            if (dialogSmsLoginInputPhoneFragmentV2._$_findCachedViewById(R.id.root_view) != null) {
                                dialogSmsLoginInputPhoneFragmentV2.CW(r0.getHeight());
                            }
                        }
                    }, 500L);
                    return;
                }
                AccountThirdPartyLoginDialog accountThirdPartyLoginDialog = this.W;
                if (accountThirdPartyLoginDialog != null) {
                    accountThirdPartyLoginDialog.LJFF();
                }
                if (this._$_findCachedViewById(R.id.root_view) == null) {
                    return;
                }
                this.CW(r0.getHeight());
            }
        }, j);
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BaseSmsLoginInputPhoneLogic, com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(final View view, Bundle bundle) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Window window;
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        TextView textView = (TextView) _$_findCachedViewById(R.id.title);
        if (textView != null) {
            textView.setText(C0VJ6.LIZ(getArguments()));
        }
        AccountOtherLoginSectionView accountOtherLoginSectionView = (AccountOtherLoginSectionView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sry);
        if (accountOtherLoginSectionView != null) {
            boolean zLJFF = C0V5I.LJFF(this);
            if (C0V5I.LJFF(this) && C797210V8y.LIZIZ.isReady()) {
                z = true;
            } else {
                z = false;
            }
            boolean z3 = !C0V5I.LJFF(this);
            AccountThirdPartyLoginDialog accountThirdPartyLoginDialog = this.W;
            if (accountThirdPartyLoginDialog != null && accountThirdPartyLoginDialog.LIZJ()) {
                z2 = true;
            } else {
                z2 = false;
            }
            accountOtherLoginSectionView.D1(this, new C803430VWw(false, zLJFF ? 1 : 0, z, z3, !z2, false, false, false, 451), new ALambdaS492S0200000_19(this, accountOtherLoginSectionView, 46));
        }
        KeyboardUtils.LIZ(this, view, new C0XDY() { // from class: X.0V8n
            @Override // X.C0XDY
            public final void onShow() {
                this.LIZ.v1 = true;
            }

            @Override // X.C0XDY
            public final void onHide() {
                DialogSmsLoginInputPhoneFragmentV2 dialogSmsLoginInputPhoneFragmentV2 = this.LIZ;
                dialogSmsLoginInputPhoneFragmentV2.v1 = false;
                dialogSmsLoginInputPhoneFragmentV2.y1.LIZ(0);
            }
        });
        FragmentActivity activity = getActivity();
        Window window2 = null;
        if (activity != null && (window = activity.getWindow()) != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
        }
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        if (viewGroup != null) {
            View view2 = new View(getContext());
            view2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#56000000"));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS50S0100000_13(this, 13));
            this.u1 = view2;
            viewGroup.addView(view2, 0, new ViewGroup.MarginLayoutParams(-1, -1));
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            window2 = activity2.getWindow();
        }
        C19839812d7.LIZJ(window2, this.y1, view);
        LoginGuideThemeUiManager loginGuideThemeUiManager = LoginGuideThemeUiManager.LIZ;
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.d0e);
        SmartImageView smartImageView = (SmartImageView) _$_findCachedViewById(R.id._0f5_res_0x7f0aac5a);
        SmartImageView smartImageView2 = (SmartImageView) _$_findCachedViewById(R.id.theme_background_image);
        AccountHeaderView accountHeaderView = this.A;
        TextView textView2 = (TextView) _$_findCachedViewById(R.id.title);
        TextView textView3 = (TextView) _$_findCachedViewById(R.id.e88);
        DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) _$_findCachedViewById(R.id.jx__res_0x7f0a439c);
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        loginGuideThemeUiManager.LIZLLL(view_$_findCachedViewById, smartImageView, smartImageView2, accountHeaderView, textView2, textView3, duxAccountActionButton, arguments);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnDrawListener(view.getViewTreeObserver(), new ViewTreeObserver.OnDrawListener() { // from class: X.0VBO
            @Override // android.view.ViewTreeObserver.OnDrawListener
            public final void onDraw() {
                C798300VDd c798300VDd = C798360VDj.LIZ;
                c798300VDd.LJFF();
                C793650Uy0 c793650Uy0 = new C793650Uy0();
                DialogSmsLoginInputPhoneFragmentV2 dialogSmsLoginInputPhoneFragmentV2 = this;
                Intrinsics.checkNotNull(c793650Uy0);
                dialogSmsLoginInputPhoneFragmentV2.getClass();
                dialogSmsLoginInputPhoneFragmentV2.appendCommonParams(c793650Uy0, MapsKt__MapsKt.hashMapOf(TuplesKt.to("login_suggest_method", "phone_sms"), TuplesKt.to("phone_sms_show", ProfileManager.VERSION)));
                c798300VDd.LJ("phone_sms", c793650Uy0);
                final View view3 = view;
                TimonTransmit.android_view_View_post(view3, new Runnable() { // from class: X.0VBT
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnDrawListener(view3.getViewTreeObserver(), this);
                    }
                });
            }
        });
        ILegouBizService iLegouBizServiceLJJIJLIJ = LegouBizServiceDefault.LJJIJLIJ();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._43f_res_0x7f0ac94a);
        iLegouBizServiceLJJIJLIJ.LJIJ(new ALambdaS885S0100000_1(view, 49));
    }
}
