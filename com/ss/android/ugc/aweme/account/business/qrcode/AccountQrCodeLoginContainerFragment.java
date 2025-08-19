package com.ss.android.ugc.aweme.account.business.qrcode;

import X.C0V8H;
import X.C0V8T;
import X.C0V95;
import X.C0V96;
import X.C0V97;
import X.C0V98;
import X.C0V99;
import X.C0V9A;
import X.C0V9B;
import X.C0V9C;
import X.C0V9D;
import X.C0V9E;
import X.C0VC4;
import X.C0VD0;
import X.C0VJ6;
import X.C1EHZ;
import X.C796860V7p;
import X.C799900VJh;
import X.C799930VJk;
import X.C803430VWw;
import X.InterfaceC798150VCo;
import android.content.Context;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.Guideline;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.indicator.IndicatorExternalsKt;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.AccountSpannableFactory;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.phone.ui.AccountThirdPartyLoginDialog;
import com.ss.android.ugc.aweme.account.business.qrcode.AccountQrCodeLoginContainerFragment;
import com.ss.android.ugc.aweme.account.business.ui.AccountHeaderView;
import com.ss.android.ugc.aweme.account.business.ui.AccountOtherLoginSectionView;
import com.ss.android.ugc.aweme.account.business.ui.AccountPadThemeComponent;
import com.ss.android.ugc.aweme.account.business.ui.AccountPrivacyView;
import com.ss.android.ugc.aweme.account.business.ui.AccountQrCodeComponent;
import com.ss.android.ugc.aweme.account.business.ui.AccountRootComponent;
import com.ss.android.ugc.aweme.account.business.ui.ThirdPartyClickListener;
import com.ss.android.ugc.aweme.account.experiment.AccountLoginLimitLargeFontExp;
import com.ss.android.ugc.aweme.account.utils.AccountMobHelper;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class AccountQrCodeLoginContainerFragment extends BaseAccountLoginFragment implements InterfaceC798150VCo {
    public static final /* synthetic */ KProperty<Object>[] g1;

    /* renamed from: X, reason: collision with root package name */
    public AccountThirdPartyLoginDialog f8436X;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f8437Y;
    public final Step R = Step.QR_CODE_LOGIN;
    public final boolean S = true;
    public final Lazy T = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 311));
    public final C0V9B U = new C0V9B(this);
    public final C0V9A V = new C0V9A(this);
    public final C0V96 W = new C0V96(this, this);
    public final C0V97 Z = new C0V97(this);
    public final C0V98 H0 = new C0V98(this);
    public final C0V99 L0 = new C0V99(this);
    public final C0V9C P0 = new C0V9C(this);
    public final C0V9D V0 = new C0V9D(this);
    public final C0V9E b1 = new C0V9E(this);

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getFragmentName() {
        return "AccountQrCodeLoginContainerFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/account/business/qrcode/AccountQrCodeLoginContainerFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "AccountQrCodeLoginContainerFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getSuggestMethod() {
        return "qr_code";
    }

    @Override // X.InterfaceC798150VCo
    public final boolean lb() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment
    public final Step aW() {
        return this.R;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment
    public final boolean eW() {
        return this.S;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final Integer HV() {
        return Integer.valueOf(R.string.__res_0x7f1154a1);
    }

    @Override // X.InterfaceC798150VCo
    public final C0VD0 AC() {
        AccountPadThemeComponent accountPadThemeComponentOW = oW();
        if (accountPadThemeComponentOW != null) {
            return accountPadThemeComponentOW.AC();
        }
        return C796860V7p.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final boolean TV() {
        AccountPadThemeComponent accountPadThemeComponentOW = oW();
        if (accountPadThemeComponentOW != null && accountPadThemeComponentOW.LJ()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String VV() {
        return String.valueOf(Step.QR_CODE_LOGIN.getValue());
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final int getLayout() {
        if (fW()) {
            return R.layout.__res_0x7f0d03a4;
        }
        return R.layout.__res_0x7f0d03a5;
    }

    public final AccountPadThemeComponent oW() {
        return (AccountPadThemeComponent) this.W.getValue(this, g1[2]);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        pW().al1();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        QrCodeLoginViewModel qrCodeLoginViewModel = pW().a;
        if (qrCodeLoginViewModel != null) {
            qrCodeLoginViewModel.d = QrCodeStatus.FAILED;
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        pW().al1();
    }

    public final C0V8T pW() {
        return (C0V8T) this.T.getValue();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final Function0<Unit> zV() {
        return AFLambdaS317S0000000_19.get$arr$(247);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        pW().bl1();
        pW().Yk1();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AccountQrCodeLoginContainerFragment.class, "qrCodeComponent", "getQrCodeComponent()Lcom/ss/android/ugc/aweme/account/business/ui/AccountQrCodeComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AccountQrCodeLoginContainerFragment.class, "otherLoginSectionView", "getOtherLoginSectionView()Lcom/ss/android/ugc/aweme/account/business/ui/AccountOtherLoginSectionView;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AccountQrCodeLoginContainerFragment.class, "padThemeComponent", "getPadThemeComponent()Lcom/ss/android/ugc/aweme/account/business/ui/AccountPadThemeComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(AccountQrCodeLoginContainerFragment.class, "scanTips", "getScanTips()Landroid/widget/TextView;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(AccountQrCodeLoginContainerFragment.class, "titleView", "getTitleView()Landroid/widget/TextView;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(AccountQrCodeLoginContainerFragment.class, "titleInBarView", "getTitleInBarView()Landroid/widget/TextView;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(AccountQrCodeLoginContainerFragment.class, "scanIconContainer", "getScanIconContainer()Landroid/view/View;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(AccountQrCodeLoginContainerFragment.class, "scanIcon", "getScanIcon()Landroid/view/View;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(AccountQrCodeLoginContainerFragment.class, "scanIconSmall", "getScanIconSmall()Landroid/view/View;", 0);
        Reflection.property1(propertyReference1Impl9);
        g1 = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9};
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v17, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v41, types: [T, java.lang.Boolean] */
    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment
    public final void YV() {
        CharSequence text;
        AccountRootComponent accountRootComponentDW = dW();
        String string = null;
        if (accountRootComponentDW != null) {
            accountRootComponentDW.LJ(this, new C799900VJh(null, 63), new ALambdaS903S0100000_19(this, 280));
        }
        if (fW()) {
            TextView textView = (TextView) this.H0.getValue(this, g1[4]);
            if (textView != null) {
                textView.setText(C0VJ6.LIZ(getArguments()));
            }
        } else if (!BV().LIZ()) {
            C0V98 c0v98 = this.H0;
            KProperty<Object>[] kPropertyArr = g1;
            NV((TextView) c0v98.getValue(this, kPropertyArr[4]), (TextView) this.L0.getValue(this, kPropertyArr[5]));
        }
        C0V9B c0v9b = this.U;
        KProperty<Object>[] kPropertyArr2 = g1;
        AccountQrCodeComponent accountQrCodeComponent = (AccountQrCodeComponent) c0v9b.getValue(this, kPropertyArr2[0]);
        if (accountQrCodeComponent != null) {
            pW().Zk1(this, accountQrCodeComponent, AFLambdaS317S0000000_19.get$arr$(248));
        }
        AccountQrCodeComponent accountQrCodeComponent2 = (AccountQrCodeComponent) this.U.getValue(this, kPropertyArr2[0]);
        if (accountQrCodeComponent2 != null) {
            accountQrCodeComponent2.D1(this, new C0V95(0), new ALambdaS903S0100000_19(this, 279));
        }
        TextView textView2 = (TextView) this.Z.getValue(this, kPropertyArr2[3]);
        if (textView2 != null && (text = textView2.getText()) != null) {
            SpannableString spannableString = new SpannableString(text);
            int iIndexOf$default = StringsKt__StringsKt.indexOf$default(text, "「抖音APP」", 0, false, 6, (Object) null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireContext(), R.color.__res_0x7f060156)), iIndexOf$default, iIndexOf$default + 7, 33);
            TextView textView3 = (TextView) this.Z.getValue(this, kPropertyArr2[3]);
            if (textView3 != null) {
                textView3.setText(spannableString);
            }
            if (AccountLoginLimitLargeFontExp.LIZ()) {
                View view = (View) this.P0.getValue(this, kPropertyArr2[6]);
                if (view != null) {
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    if (layoutParams != null) {
                        int i = layoutParams.width;
                        float f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale;
                        float f2 = i;
                        if (f > 1.15f) {
                            f2 = (f2 / f) * 1.15f;
                        }
                        layoutParams.width = MathKt__MathJVMKt.roundToInt(f2);
                        int i2 = layoutParams.height;
                        float f3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale;
                        float f4 = i2;
                        if (f3 > 1.15f) {
                            f4 = (f4 / f3) * 1.15f;
                        }
                        layoutParams.height = MathKt__MathJVMKt.roundToInt(f4);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    }
                }
                View view2 = (View) this.V0.getValue(this, kPropertyArr2[7]);
                if (view2 != null) {
                    ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                    if (layoutParams2 != null) {
                        int i3 = layoutParams2.width;
                        float f5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale;
                        float f6 = i3;
                        if (f5 > 1.15f) {
                            f6 = (f6 / f5) * 1.15f;
                        }
                        layoutParams2.width = MathKt__MathJVMKt.roundToInt(f6);
                        int i4 = layoutParams2.height;
                        float f7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale;
                        float f8 = i4;
                        if (f7 > 1.15f) {
                            f8 = (f8 / f7) * 1.15f;
                        }
                        layoutParams2.height = MathKt__MathJVMKt.roundToInt(f8);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams2);
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    }
                }
                View view3 = (View) this.b1.getValue(this, kPropertyArr2[8]);
                if (view3 != null) {
                    ViewGroup.LayoutParams layoutParams3 = view3.getLayoutParams();
                    if (layoutParams3 != null) {
                        int i5 = layoutParams3.width;
                        float f9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale;
                        float f10 = i5;
                        if (f9 > 1.15f) {
                            f10 = (f10 / f9) * 1.15f;
                        }
                        layoutParams3.width = MathKt__MathJVMKt.roundToInt(f10);
                        int i6 = layoutParams3.height;
                        float f11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale;
                        float f12 = i6;
                        if (f11 > 1.15f) {
                            f12 = (f12 / f11) * 1.15f;
                        }
                        layoutParams3.height = MathKt__MathJVMKt.roundToInt(f12);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, layoutParams3);
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    }
                }
            }
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            callScope.getCallResult().value = Boolean.TRUE;
            callScope.setHasMatched(true);
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Boolean.FALSE;
            }
            boolean zBooleanValue = ((Boolean) callScope.getCallResult().value).booleanValue();
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            AccountPrivacyView accountPrivacyView = new AccountPrivacyView(contextRequireContext);
            accountPrivacyView.LIZJ(this);
            HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("enter_from", getEnterFrom()), TuplesKt.to("enter_method", getEnterMethod()), TuplesKt.to("login_suggest_method", "qr_code"), TuplesKt.to("login_panel_type", getPanelType()));
            Lazy lazy = AccountSpannableFactory.LIZ;
            Context contextRequireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            AccountPrivacyView.LJIIIIZZ(accountPrivacyView, mapHashMapOf, AccountSpannableFactory.LIZLLL(contextRequireContext2, true, 2), null, 12);
            accountPrivacyView.setAcceptChecker(new ALambdaS850S0100000_19(this, 310));
            Context context = getContext();
            if (context == null) {
                context = AppContextManager.INSTANCE.getApplicationContext();
            }
            ThirdPartyClickListener thirdPartyClickListener = new ThirdPartyClickListener(context, this, null, new C0VC4() { // from class: X.0V42
                @Override // X.C0VC4
                public final void LIZ(String platform) {
                    Intrinsics.checkNotNullParameter(platform, "platform");
                    AccountQrCodeLoginContainerFragment accountQrCodeLoginContainerFragment = this.LIZ;
                    accountQrCodeLoginContainerFragment.f8437Y = true;
                    Bundle arguments = accountQrCodeLoginContainerFragment.getArguments();
                    if (arguments == null) {
                        arguments = new Bundle();
                    }
                    C793650Uy0 c793650Uy0 = new C793650Uy0();
                    this.LIZ.appendCommonParams(c793650Uy0, MapsKt__MapsKt.hashMapOf(TuplesKt.to("login_method", C0VHK.LIZJ(platform)), TuplesKt.to("platform", C0VHK.LIZJ(platform)), TuplesKt.to("is_intermediate_process", "0")));
                    Map<String, String> map = c793650Uy0.LIZ;
                    Intrinsics.checkNotNullExpressionValue(map, "builder(...)");
                    AccountMobHelper.LJIILIIL(map);
                    AccountQrCodeLoginContainerFragment accountQrCodeLoginContainerFragment2 = this.LIZ;
                    arguments.putString("platform", platform);
                    arguments.putBoolean("open_page_without_animation", false);
                    arguments.putInt("next_page_need_to_jump", Step.THIRD_PARTY_LOGIN.getValue());
                    accountQrCodeLoginContainerFragment2.notifyResult(arguments, 1);
                }
            });
            thirdPartyClickListener.LJFF = new AccountQrCodeLoginContainerFragment$initOtherLogin$1(accountPrivacyView);
            Bundle arguments = getArguments();
            if (arguments != null) {
                string = arguments.getString("need_hide_login_way", "");
            }
            boolean z = false;
            AccountThirdPartyLoginDialog accountThirdPartyLoginDialog = new AccountThirdPartyLoginDialog(activity, this, string, "qr_code", zBooleanValue, KV(), z, z, z, thirdPartyClickListener, 960);
            this.f8436X = accountThirdPartyLoginDialog;
            accountThirdPartyLoginDialog.LIZIZ();
            AccountOtherLoginSectionView accountOtherLoginSectionView = (AccountOtherLoginSectionView) this.V.getValue(this, kPropertyArr2[1]);
            if (accountOtherLoginSectionView != null) {
                accountOtherLoginSectionView.D1(this, new C803430VWw(false, 0, false, false, false, false, false, true, 255), new ALambdaS903S0100000_19(this, 278));
            }
        }
        AccountPadThemeComponent accountPadThemeComponentOW = oW();
        if (accountPadThemeComponentOW != null) {
            accountPadThemeComponentOW.LIZJ(this, new C0V8H(getArguments(), fW(), true), AFLambdaS377S0000000_19.get$arr$(218));
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (z) {
            pW().al1();
        } else {
            pW().bl1();
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void showErrorToast(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        DuxToastV2.makeShowSystemToast$default(duxToastV2, contextRequireContext, message, null, null, 0, false, null, false, 252, null);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment
    public final void lW(int i) {
        View viewLIZ;
        AccountRootComponent accountRootComponentDW;
        Guideline guidelineLIZIZ;
        C1EHZ<C799900VJh> c1ehz;
        C799900VJh c799900VJh;
        AccountRootComponent accountRootComponentDW2;
        View viewLIZ2;
        if (KV()) {
            if (i != 1) {
                if (i == 2 && (accountRootComponentDW2 = dW()) != null && (viewLIZ2 = accountRootComponentDW2.LIZ()) != null) {
                    IndicatorExternalsKt.LIZ(viewLIZ2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, LivePhotoEditExperiments.DEFAULT, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
            } else {
                AccountRootComponent accountRootComponentDW3 = dW();
                if (accountRootComponentDW3 != null && (viewLIZ = accountRootComponentDW3.LIZ()) != null) {
                    IndicatorExternalsKt.LIZ(viewLIZ, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 420, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
            }
            AccountPadThemeComponent accountPadThemeComponentOW = oW();
            if (accountPadThemeComponentOW != null) {
                accountPadThemeComponentOW.LIZLLL(i, BV(), this.G);
            }
            AccountRootComponent accountRootComponentDW4 = dW();
            if ((accountRootComponentDW4 == null || (c1ehz = accountRootComponentDW4.g) == null || (c799900VJh = (C799900VJh) c1ehz.LIZ()) == null || c799900VJh.LIZLLL == null) && (accountRootComponentDW = dW()) != null && (guidelineLIZIZ = accountRootComponentDW.LIZIZ()) != null) {
                C799930VJk c799930VJk = C799930VJk.LIZ;
                AccountHeaderView accountHeaderView = this.A;
                c799930VJk.getClass();
                C799930VJk.LIZ(guidelineLIZIZ, accountHeaderView);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        QrCodeLoginViewModel qrCodeLoginViewModel = pW().a;
        if (qrCodeLoginViewModel != null) {
            qrCodeLoginViewModel.onShow();
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final boolean onInterceptError(int i, String errorMsg, Scene scene, Step step, JSONObject extra) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(extra, "extra");
        if (!isRemoving() && !isDetached()) {
            return pW().cl1(i, errorMsg, scene, step, extra);
        }
        return true;
    }
}
