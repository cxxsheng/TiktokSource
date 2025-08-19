package com.ss.android.ugc.aweme.account.business.phone.passwordlogin;

import X.C0V5I;
import X.C0V8G;
import X.C0VD0;
import X.C0VEN;
import X.C0VGI;
import X.C0VLE;
import X.C797210V8y;
import X.C803430VWw;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.text.Spannable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.AccountSpannableFactory;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.phone.passwordlogin.PhonePasswordLoginFragmentV2;
import com.ss.android.ugc.aweme.account.business.phone.ui.AccountThirdPartyLoginDialog;
import com.ss.android.ugc.aweme.account.business.ui.AccountOtherLoginSectionView;
import com.ss.android.ugc.aweme.account.business.ui.AccountPasswordInputView;
import com.ss.android.ugc.aweme.account.business.ui.AccountPrivacyView;
import com.ss.android.ugc.aweme.account.business.ui.ThirdPartyClickListener;
import com.ss.android.ugc.aweme.account.service.flavor.DouyinAccountFlavorService;
import com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS492S0200000_19;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes13.dex */
public final class PhonePasswordLoginFragmentV2 extends BasePhonePasswordLogic {
    public AccountPasswordInputView H0;
    public AccountThirdPartyLoginDialog Z;

    /* renamed from: Y, reason: collision with root package name */
    public Map<Integer, View> f8421Y = new LinkedHashMap();
    public final Lazy L0 = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 250));

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getFragmentName() {
        return "PhonePasswordLoginFragmentV2";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final int getLayout() {
        return R.layout.__res_0x7f0d03a2;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/account/business/phone/passwordlogin/PhonePasswordLoginFragmentV2";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PhonePasswordLoginFragmentV2";
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.passwordlogin.BasePhonePasswordLogic
    public final String vW() {
        return "忘记密码";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final View AV() {
        return _$_findCachedViewById(R.id.s_p_res_0x7f0a7f12);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final Integer HV() {
        return Integer.valueOf(R.string.__res_0x7f1154a1);
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.passwordlogin.BasePhonePasswordLogic, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void _$_clearFindViewByIdCache() {
        this.f8421Y.clear();
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.passwordlogin.BasePhonePasswordLogic, com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final Function0<Unit> zV() {
        return new ALambdaS850S0100000_19(this, 248);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, X.C0VDD
    public final void HF() {
        super.HF();
        _$_findCachedViewById(R.id.root_view).setImportantForAccessibility(1);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, X.C0VDD
    public final void Rz() {
        super.Rz();
        _$_findCachedViewById(R.id.root_view).setImportantForAccessibility(2);
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.passwordlogin.BasePhonePasswordLogic
    public final EditText rW() {
        AccountPasswordInputView accountPasswordInputView = this.H0;
        if (accountPasswordInputView != null) {
            return accountPasswordInputView.getPasswordEditText();
        }
        return null;
    }

    @Override // X.InterfaceC798150VCo
    public final C0VD0 AC() {
        return new C0VD0(R.id.theme_background_image, R.id._0f5_res_0x7f0aac5a, R.id.login, -1, R.id.e88, 96);
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.passwordlogin.BasePhonePasswordLogic
    public final Spannable sW() {
        Lazy lazy = AccountSpannableFactory.LIZ;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        return AccountSpannableFactory.LJII(contextRequireContext, true);
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.passwordlogin.BasePhonePasswordLogic
    public final boolean tW() {
        if (C0V5I.LJFF(this) && C797210V8y.LIZIZ.isReady()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.passwordlogin.BasePhonePasswordLogic
    public final void uW(View view) {
        long j;
        Intrinsics.checkNotNullParameter(view, "view");
        if (isKeyBoardOpen()) {
            oW();
            j = 100;
        } else {
            j = 0;
        }
        TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: com.ss.android.ugc.aweme.account.business.phone.passwordlogin.PhonePasswordLoginFragmentV2$performLoginClick$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                PhonePasswordLoginFragmentV2 phonePasswordLoginFragmentV2 = this.a;
                AccountPrivacyView accountPrivacyView = phonePasswordLoginFragmentV2.T;
                if (accountPrivacyView != null) {
                    AccountPrivacyView.LJI(accountPrivacyView, phonePasswordLoginFragmentV2, new ALambdaS850S0100000_19(phonePasswordLoginFragmentV2, 249), 2);
                }
            }
        }, j);
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.passwordlogin.BasePhonePasswordLogic, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final View _$_findCachedViewById(int i) {
        if (this.f8421Y == null) {
            this.f8421Y = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.f8421Y.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.f8421Y.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.passwordlogin.BasePhonePasswordLogic, android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        AccountPasswordInputView accountPasswordInputView = this.H0;
        if (accountPasswordInputView != null) {
            accountPasswordInputView.H1(z);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.passwordlogin.BasePhonePasswordLogic
    public final void onPhoneNumberWatcher(PhoneNumberUtil.PhoneNumber phoneNumber, int i) {
        View view;
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        super.onPhoneNumberWatcher(phoneNumber, i);
        if (i == 1 && (view = this.W) != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0V6x
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AccountPasswordInputView accountPasswordInputView;
                    PhonePasswordLoginFragmentV2 phonePasswordLoginFragmentV2 = this.a;
                    View view2 = phonePasswordLoginFragmentV2.W;
                    if (view2 != null && (accountPasswordInputView = phonePasswordLoginFragmentV2.H0) != null) {
                        accountPasswordInputView.I1(view2.getLeft());
                    }
                }
            });
        }
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.account.business.phone.passwordlogin.BasePhonePasswordLogic, com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        boolean z;
        boolean z2;
        boolean zLJIIJ;
        boolean z3;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        ViewGroup.LayoutParams layoutParams3;
        Integer numValueOf;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        ViewGroup.LayoutParams layoutParams4;
        ViewGroup.MarginLayoutParams marginLayoutParams4;
        Intrinsics.checkNotNullParameter(view, "view");
        AccountPasswordInputView accountPasswordInputView = (AccountPasswordInputView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s4z);
        String string = null;
        if (accountPasswordInputView != null) {
            accountPasswordInputView.D1(this, new C0VGI(null, 31), AFLambdaS377S0000000_19.get$arr$(208));
        } else {
            accountPasswordInputView = null;
        }
        this.H0 = accountPasswordInputView;
        super.onViewCreated(view, bundle);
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
                    marginLayoutParams2.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 143, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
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
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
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
            Bundle arguments = getArguments();
            if (arguments != null) {
                string = arguments.getString("need_hide_login_way", "");
            }
            if (zLJIIJ && !C0V5I.LJ(this)) {
                z3 = true;
            } else {
                z3 = false;
            }
            AccountThirdPartyLoginDialog accountThirdPartyLoginDialog = new AccountThirdPartyLoginDialog(activity, (BaseAccountFlowFragment) this, string, "password", z3, false, false, C0V5I.LJFF(this), C0V5I.LJFF(this), C0V5I.LJ(this), (ThirdPartyClickListener) this.L0.getValue());
            this.Z = accountThirdPartyLoginDialog;
            Intrinsics.checkNotNull(accountThirdPartyLoginDialog);
            accountThirdPartyLoginDialog.LIZIZ();
            AccountPrivacyView accountPrivacyView = this.T;
            if (accountPrivacyView != null) {
                ((ThirdPartyClickListener) this.L0.getValue()).LJFF = new PhonePasswordLoginFragmentV2$initThirdPartLogin$2$1(accountPrivacyView);
            }
        }
        AccountOtherLoginSectionView accountOtherLoginSectionView = (AccountOtherLoginSectionView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sry);
        if (accountOtherLoginSectionView != null) {
            boolean zLJFF = C0V5I.LJFF(this);
            if (C0V5I.LJFF(this) && C797210V8y.LIZIZ.isReady()) {
                z = true;
            } else {
                z = false;
            }
            boolean z4 = !C0V5I.LJFF(this);
            AccountThirdPartyLoginDialog accountThirdPartyLoginDialog2 = this.Z;
            if (accountThirdPartyLoginDialog2 != null && accountThirdPartyLoginDialog2.LIZJ()) {
                z2 = true;
            } else {
                z2 = false;
            }
            accountOtherLoginSectionView.D1(this, new C803430VWw(false, zLJFF ? 1 : 0, z, z4, !z2, C0V5I.LJ(this), false, false, 387), new ALambdaS492S0200000_19(this, view, 43));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.p1d);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 1289));
        }
    }
}
