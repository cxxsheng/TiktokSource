package com.ss.android.ugc.aweme.account.business.phone.smslogin;

import X.C0V5I;
import X.C0V8G;
import X.C0V8N;
import X.C0VD0;
import X.C0VEN;
import X.C0VLE;
import X.C796880V7r;
import X.C797210V8y;
import X.C803430VWw;
import android.content.Context;
import android.os.Bundle;
import android.text.Spannable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.toast.DuxToastV2;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.experiment.AccountSMSPhoneKeyboardOpt;
import com.ss.android.ugc.aweme.account.business.phone.smslogin.PhoneSmsLoginInputPhoneFragmentV2;
import com.ss.android.ugc.aweme.account.business.phone.ui.AccountThirdPartyLoginDialog;
import com.ss.android.ugc.aweme.account.business.ui.AccountFloatingWithKeyboardView;
import com.ss.android.ugc.aweme.account.business.ui.AccountOtherLoginSectionView;
import com.ss.android.ugc.aweme.account.business.ui.AccountOverseaOtherLoginSectionView;
import com.ss.android.ugc.aweme.account.business.ui.AccountPrivacyView;
import com.ss.android.ugc.aweme.account.experiment.AccountOverseaOtherLoginUIOptExp;
import com.ss.android.ugc.aweme.account.service.flavor.DouyinAccountFlavorService;
import com.ss.android.ugc.aweme.im.service.mayaPreLogin.IIMMayaPreLoginService;
import com.ss.android.ugc.aweme.im.service.mayaPreLogin.IMDefaultPreLoginServiceImpl;
import com.ss.android.ugc.aweme.legou.biz.api.ILegouBizService;
import com.ss.android.ugc.aweme.legou.biz.api.LegouBizServiceDefault;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS123S0101000_19;
import kotlin.jvm.internal.ALambdaS474S0200000_1;
import kotlin.jvm.internal.ALambdaS492S0200000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes13.dex */
public class PhoneSmsLoginInputPhoneFragmentV2 extends BaseSmsLoginInputPhoneLogic {
    public Map<Integer, View> p1 = new LinkedHashMap();

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getFragmentName() {
        return "PhoneSmsLoginInputPhoneFragmentV2";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final int getLayout() {
        return R.layout.__res_0x7f0d03a7;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/account/business/phone/smslogin/PhoneSmsLoginInputPhoneFragmentV2";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PhoneSmsLoginInputPhoneFragmentV2";
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BaseSmsLoginInputPhoneLogic, X.InterfaceC798150VCo
    public final boolean lb() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final View AV() {
        return _$_findCachedViewById(R.id.u4s);
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BaseSmsLoginInputPhoneLogic
    public final boolean BW() {
        return C0V5I.LJFF(this);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final Integer HV() {
        return Integer.valueOf(R.string.__res_0x7f1154a1);
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BaseSmsLoginInputPhoneLogic, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void _$_clearFindViewByIdCache() {
        this.p1.clear();
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BaseSmsLoginInputPhoneLogic, com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BaseSmsLoginInputPhoneLogic
    public final Spannable rW() {
        return sW();
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BaseSmsLoginInputPhoneLogic
    public final boolean tW() {
        return C0V5I.LJ(this);
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BaseSmsLoginInputPhoneLogic
    public final boolean pW() {
        Lazy lazy = AccountSMSPhoneKeyboardOpt.LIZ;
        return ((Boolean) AccountSMSPhoneKeyboardOpt.LIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BaseSmsLoginInputPhoneLogic
    public final boolean wW() {
        if (C0V5I.LJFF(this) && AccountOverseaOtherLoginUIOptExp.LIZ()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC798150VCo
    public final C0VD0 AC() {
        return new C0VD0(R.id.theme_background_image, R.id._0f5_res_0x7f0aac5a, R.id.jx__res_0x7f0a439c, R.id.title, R.id.e88, 96);
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BaseSmsLoginInputPhoneLogic
    public final boolean uW() {
        if (C0V5I.LJFF(this) && C797210V8y.LIZIZ.isReady()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BaseSmsLoginInputPhoneLogic
    public final void vW() {
        Context context = getContext();
        if (context != null) {
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, context, "验证码发送成功", null, null, 0, false, null, false, 252, null);
        }
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BaseSmsLoginInputPhoneLogic
    public final boolean zW() {
        boolean zLJIIJ;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        CallResult callResult = callScope.getCallResult();
        ?? r4 = Unit.INSTANCE;
        callResult.value = r4;
        callScope.setHasMatched(true);
        if (DouyinAccountFlavorService.LJIILLIIL().isCurrentAppCallOnAdapted()) {
            CallResult callResult2 = callScope.getCallResult();
            zLJIIJ = C0VEN.LIZIZ.LJIIJ();
            callResult2.value = r4;
            callScope.setHasMatched(true);
        } else {
            zLJIIJ = true;
        }
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = r4;
            zLJIIJ = false;
        }
        callScope.getCallResult();
        if (zLJIIJ && !C0V5I.LJ(this)) {
            return true;
        }
        return false;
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
    public final void onViewCreated(final View view, Bundle bundle) {
        boolean z;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        ViewGroup.LayoutParams layoutParams3;
        Integer numValueOf;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        ViewGroup.LayoutParams layoutParams4;
        ViewGroup.MarginLayoutParams marginLayoutParams4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        TextView textView;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        final AccountFloatingWithKeyboardView accountFloatingWithKeyboardView = (AccountFloatingWithKeyboardView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nw1);
        if (accountFloatingWithKeyboardView != null) {
            accountFloatingWithKeyboardView.LIZ(this, new C796880V7r(0.0f), AFLambdaS377S0000000_19.get$arr$(213));
            AccountPrivacyView accountPrivacyView = this.H0;
            if (accountPrivacyView != null) {
                accountPrivacyView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.ss.android.ugc.aweme.account.business.phone.smslogin.PhoneSmsLoginInputPhoneFragmentV2$onViewCreated$1$2
                    @Override // android.view.View.OnLayoutChangeListener
                    public final void onLayoutChange(View view2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                        accountFloatingWithKeyboardView.getUiDiffer().LIZLLL(new ALambdaS123S0101000_19(this, i4 - i2, 2));
                    }
                });
            }
        }
        ALambdaS492S0200000_19 aLambdaS492S0200000_19 = new ALambdaS492S0200000_19(this, view, 47);
        boolean z2 = false;
        if (C0V5I.LJFF(this) && AccountOverseaOtherLoginUIOptExp.LIZ()) {
            View view2 = getView();
            if (view2 != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.title)) != null) {
                textView.setGravity(1);
            }
            View view3 = getView();
            if (view3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.l5z)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
            }
            View view4 = getView();
            if (view4 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.jx__res_0x7f0a439c)) != null) {
                ViewGroup.LayoutParams layoutParams5 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                if (layoutParams5 != null) {
                    ViewGroup.MarginLayoutParams marginLayoutParams5 = (ViewGroup.MarginLayoutParams) layoutParams5;
                    marginLayoutParams5.topMargin = (int) UIUtils.dip2Px(getContext(), 16.0f);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, marginLayoutParams5);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                }
            }
            AccountPrivacyView accountPrivacyView2 = this.H0;
            if (accountPrivacyView2 != null) {
                ViewGroup.LayoutParams layoutParams6 = accountPrivacyView2.getLayoutParams();
                if (layoutParams6 != null) {
                    ConstraintLayout.LayoutParams layoutParams7 = (ConstraintLayout.LayoutParams) layoutParams6;
                    layoutParams7.topToBottom = -1;
                    layoutParams7.bottomToBottom = 0;
                    ((ViewGroup.MarginLayoutParams) layoutParams7).bottomMargin = (int) UIUtils.dip2Px(getContext(), 24.0f);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(accountPrivacyView2, layoutParams7);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sry).setVisibility(8);
            AccountOverseaOtherLoginSectionView accountOverseaOtherLoginSectionView = (AccountOverseaOtherLoginSectionView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.stj);
            if (accountOverseaOtherLoginSectionView != null) {
                accountOverseaOtherLoginSectionView.setVisibility(0);
                accountOverseaOtherLoginSectionView.D1(this, new C0V8N((List) AccountOverseaOtherLoginUIOptExp.LIZIZ.getValue()), aLambdaS492S0200000_19);
            }
        } else {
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
                }
                accountOtherLoginSectionView.D1(this, new C803430VWw(false, zLJFF ? 1 : 0, z, z3, !z2, C0V5I.LJ(this), false, false, 387), aLambdaS492S0200000_19);
            }
        }
        if (BV().LIZ()) {
            if (KV()) {
                View view_$_findCachedViewById = _$_findCachedViewById(R.id.title);
                if (view_$_findCachedViewById != null) {
                    layoutParams4 = view_$_findCachedViewById.getLayoutParams();
                } else {
                    layoutParams4 = null;
                }
                if ((layoutParams4 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams4) != null) {
                    marginLayoutParams4.topMargin = BV().LIZLLL(getActivity()) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
            } else if (C0V8G.LIZJ(this)) {
                View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.title);
                if (view_$_findCachedViewById2 != null) {
                    layoutParams2 = view_$_findCachedViewById2.getLayoutParams();
                } else {
                    layoutParams2 = null;
                }
                if ((layoutParams2 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                    marginLayoutParams2.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 104, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
            } else {
                View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.title);
                if (view_$_findCachedViewById3 != null) {
                    layoutParams = view_$_findCachedViewById3.getLayoutParams();
                } else {
                    layoutParams = null;
                }
                if ((layoutParams instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    marginLayoutParams.topMargin = BV().LIZLLL(getActivity()) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
            }
            C0VLE c0vle = this.G;
            if (c0vle != null) {
                View view_$_findCachedViewById4 = _$_findCachedViewById(R.id.title);
                if (view_$_findCachedViewById4 != null) {
                    layoutParams3 = view_$_findCachedViewById4.getLayoutParams();
                } else {
                    layoutParams3 = null;
                }
                if ((layoutParams3 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                    numValueOf = Integer.valueOf(marginLayoutParams3.topMargin);
                } else {
                    numValueOf = null;
                }
                c0vle.LIZJ(numValueOf, null);
            }
        } else {
            C0VEN.LIZIZ.LJIILJJIL(getContext());
            NV((TextView) _$_findCachedViewById(R.id.title), (TextView) _$_findCachedViewById(R.id._0o1_res_0x7f0aadc1));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnDrawListener(view.getViewTreeObserver(), new ViewTreeObserver.OnDrawListener(this) { // from class: X.0VBP
            public final /* synthetic */ PhoneSmsLoginInputPhoneFragmentV2 b;

            @Override // android.view.ViewTreeObserver.OnDrawListener
            public final void onDraw() {
                C798300VDd c798300VDd = C798360VDj.LIZ;
                c798300VDd.LJFF();
                C793650Uy0 c793650Uy0 = new C793650Uy0();
                PhoneSmsLoginInputPhoneFragmentV2 phoneSmsLoginInputPhoneFragmentV2 = this.b;
                Intrinsics.checkNotNull(c793650Uy0);
                phoneSmsLoginInputPhoneFragmentV2.getClass();
                phoneSmsLoginInputPhoneFragmentV2.appendCommonParams(c793650Uy0, MapsKt__MapsKt.hashMapOf(TuplesKt.to("login_suggest_method", "phone_sms"), TuplesKt.to("phone_sms_show", ProfileManager.VERSION)));
                c798300VDd.LJ("phone_sms", c793650Uy0);
                final View view5 = view;
                TimonTransmit.android_view_View_post(view5, new Runnable() { // from class: X.0VBU
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnDrawListener(view5.getViewTreeObserver(), this);
                    }
                });
            }

            {
                this.b = this;
            }
        });
        IIMMayaPreLoginService iIMMayaPreLoginServiceLIZJ = IMDefaultPreLoginServiceImpl.LIZJ();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s_p_res_0x7f0a7f12);
        iIMMayaPreLoginServiceLIZJ.LIZ();
        ILegouBizService iLegouBizServiceLJJIJLIJ = LegouBizServiceDefault.LJJIJLIJ();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(requireView(), R.id._43f_res_0x7f0ac94a);
        iLegouBizServiceLJJIJLIJ.LJIJ(new ALambdaS474S0200000_1(this, view, 17));
    }
}
