package com.ss.android.ugc.aweme.account.business.qrsms.newqrsms;

import X.AnonymousClass0181;
import X.C0V1H;
import X.C0V6G;
import X.C0V6H;
import X.C0V8T;
import X.C0V94;
import X.C0V95;
import X.C0V9F;
import X.C0V9M;
import X.C0VA9;
import X.C0VAJ;
import X.C0VAL;
import X.C0VAM;
import X.C0VAN;
import X.C0VAO;
import X.C0VAP;
import X.C0VAQ;
import X.C0VAR;
import X.C0VAS;
import X.C0VAT;
import X.C0VAU;
import X.C0VAV;
import X.C0VAW;
import X.C0VAX;
import X.C0VAY;
import X.C0VB6;
import X.C0VB7;
import X.C0VB8;
import X.C0VCD;
import X.C0VD0;
import X.C0VGF;
import X.C0VGI;
import X.C0VHK;
import X.C0VJ6;
import X.C0VJS;
import X.C0VJV;
import X.C0VLL;
import X.C0X1W;
import X.C1EHZ;
import X.C793650Uy0;
import X.C793990UyY;
import X.C796730V7c;
import X.C797500VAb;
import X.C797510VAc;
import X.C797520VAd;
import X.C797550VAg;
import X.C797560VAh;
import X.C797610VAm;
import X.C797620VAn;
import X.C797660VAr;
import X.C798140VCn;
import X.C798360VDj;
import X.C799900VJh;
import X.C803430VWw;
import X.C817760Vvn;
import X.C819340VyL;
import X.InterfaceC798150VCo;
import X.InterfaceC799170VGm;
import Y.AActionS583S0100000_19;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS43S0100000_6;
import Y.ACListenerS56S0100000_19;
import Y.AConsumerS106S0100000_19;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.Spannable;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.forms.DuxFormEditText;
import com.bytedance.dux.indicator.IndicatorExternalsKt;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToastCenterLocation;
import com.bytedance.dux.toast.DuxToastContent;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.lighten.loader.SmartImageView;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.AccountSpannableFactory;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.experiment.AccountLoginOtherViewOptExperiment;
import com.ss.android.ugc.aweme.account.business.experiment.AccountPadLoginOtherSectionOptExp;
import com.ss.android.ugc.aweme.account.business.network.NetworkHelper;
import com.ss.android.ugc.aweme.account.business.phone.ui.AccountThirdPartyLoginDialog;
import com.ss.android.ugc.aweme.account.business.qrsms.newqrsms.AccountQrSmsLoginContainerFragment;
import com.ss.android.ugc.aweme.account.business.ui.AccountActionState;
import com.ss.android.ugc.aweme.account.business.ui.AccountCountDownView;
import com.ss.android.ugc.aweme.account.business.ui.AccountFloatingKeyboardComponent;
import com.ss.android.ugc.aweme.account.business.ui.AccountHeaderView;
import com.ss.android.ugc.aweme.account.business.ui.AccountOtherLoginSectionView;
import com.ss.android.ugc.aweme.account.business.ui.AccountPasswordInputView;
import com.ss.android.ugc.aweme.account.business.ui.AccountPhoneNumberInputView;
import com.ss.android.ugc.aweme.account.business.ui.AccountPhoneSmsView;
import com.ss.android.ugc.aweme.account.business.ui.AccountPrivacyProtocolComponent;
import com.ss.android.ugc.aweme.account.business.ui.AccountQrCodeComponent;
import com.ss.android.ugc.aweme.account.business.ui.AccountRootComponent;
import com.ss.android.ugc.aweme.account.business.ui.AccountSmsPasswordTabComponent;
import com.ss.android.ugc.aweme.account.business.ui.AccountVoiceCodeView;
import com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton;
import com.ss.android.ugc.aweme.account.business.ui.ThirdPartyClickListener;
import com.ss.android.ugc.aweme.account.experiment.AccountLoginPanelAccessPanelManagerExperiment;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.log.AccountLoginAlogHelper;
import com.ss.android.ugc.aweme.account.model.LoginPageInteractionAction;
import com.ss.android.ugc.aweme.account.ui.button.BackButton;
import com.ss.android.ugc.aweme.account.ui.button.CloseButton;
import com.ss.android.ugc.aweme.account.ui.dialog.LoginGuideThemeUiManager;
import com.ss.android.ugc.aweme.account.utils.AccountMobHelper;
import com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import io.reactivex.functions.Action;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS492S0200000_19;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes13.dex */
public final class AccountQrSmsLoginContainerFragment extends BaseAccountLoginFragment implements C0VB7, InterfaceC798150VCo, View.OnFocusChangeListener {
    public static final /* synthetic */ KProperty<Object>[] C3;
    public boolean G2;
    public boolean H2;
    public C0VB8 T1;
    public boolean V1;
    public AccountThirdPartyLoginDialog V2;
    public boolean b2;
    public C797560VAh o3;
    public int p2;
    public boolean v2;
    public boolean x2;
    public boolean y2;
    public final Step R = Step.PHONE_SMS_LOGIN;
    public final boolean S = true;
    public final C0V9F T = new C0V9F(this);
    public final C797500VAb U = new C797500VAb(this);
    public final C796730V7c V = new C796730V7c(this);
    public final C0VAN W = new C0VAN(this);

    /* renamed from: X, reason: collision with root package name */
    public final C0VAO f8438X = new C0VAO(this);

    /* renamed from: Y, reason: collision with root package name */
    public final C0V9M f8439Y = new C0V9M(this);
    public final C797550VAg Z = new C797550VAg(this);
    public final C0VAS H0 = new C0VAS(this);
    public final C0VAT L0 = new C0VAT(this);
    public final C0VAU P0 = new C0VAU(this);
    public final C0VAV V0 = new C0VAV(this);
    public final C0VAW b1 = new C0VAW(this);
    public final C0VAX g1 = new C0VAX(this);
    public final C0VAY p1 = new C0VAY(this);
    public final C0VAJ u1 = new C0VAJ(this);
    public final C0VAM v1 = new C0VAM(this);
    public final C0VAP x1 = new C0VAP(this);
    public final C797520VAd y1 = new C797520VAd(this);
    public final C0VAQ C1 = new C0VAQ(this);
    public final C797510VAc H1 = new C797510VAc(this);
    public final C0VAR L1 = new C0VAR(this);
    public final Lazy P1 = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 322));
    public int g2 = AccountCountDownView.n;
    public boolean u2 = true;
    public String C2 = "";
    public final Lazy P2 = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 324));
    public final Lazy T2 = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 328));

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getFragmentName() {
        return "AccountQrSmsLoginContainerFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/account/business/qrsms/newqrsms/AccountQrSmsLoginContainerFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "AccountQrSmsLoginContainerFragment";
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

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment
    public final DuxAccountActionButton gW() {
        return yW();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final boolean onBackPressed() {
        if (this.v2) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final Function0<Unit> zV() {
        return new ALambdaS850S0100000_19(this, 318);
    }

    public final DmtTextView AW() {
        return (DmtTextView) this.L1.getValue(this, C3[20]);
    }

    public final AccountOtherLoginSectionView BW() {
        return (AccountOtherLoginSectionView) this.f8439Y.getValue(this, C3[5]);
    }

    public final AccountPasswordInputView CW() {
        return (AccountPasswordInputView) this.V.getValue(this, C3[2]);
    }

    public final DuxFormEditText EW() {
        AccountPasswordInputView accountPasswordInputViewCW = CW();
        if (accountPasswordInputViewCW != null) {
            return accountPasswordInputViewCW.getPasswordEditText();
        }
        return null;
    }

    public final DmtEditText FW() {
        return (DmtEditText) this.L0.getValue(this, C3[8]);
    }

    public final AccountPhoneNumberInputView GW() {
        return (AccountPhoneNumberInputView) this.H0.getValue(this, C3[7]);
    }

    public final View HW() {
        return (View) this.H1.getValue(this, C3[19]);
    }

    public final AccountPrivacyProtocolComponent IW() {
        return (AccountPrivacyProtocolComponent) this.f8438X.getValue(this, C3[4]);
    }

    public final AccountPrivacyProtocolComponent JW() {
        return (AccountPrivacyProtocolComponent) this.W.getValue(this, C3[3]);
    }

    public final C0V8T KW() {
        return (C0V8T) this.P1.getValue();
    }

    public final DmtTextView LW() {
        return (DmtTextView) this.u1.getValue(this, C3[14]);
    }

    public final AccountPhoneSmsView MW() {
        return (AccountPhoneSmsView) this.P0.getValue(this, C3[9]);
    }

    public final DmtEditText NW() {
        return (DmtEditText) this.V0.getValue(this, C3[10]);
    }

    public final AccountSmsPasswordTabComponent OW() {
        return (AccountSmsPasswordTabComponent) this.U.getValue(this, C3[1]);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String VV() {
        return String.valueOf(Step.PHONE_SMS_LOGIN.getValue());
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final int getLayout() {
        if (fW()) {
            return R.layout.__res_0x7f0d03bf;
        }
        return R.layout.__res_0x7f0d03be;
    }

    public final AccountFloatingKeyboardComponent sW() {
        return (AccountFloatingKeyboardComponent) this.Z.getValue(this, C3[6]);
    }

    public final DuxTextView uW() {
        return (DuxTextView) this.p1.getValue(this, C3[13]);
    }

    public final DuxTextView vW() {
        return (DuxTextView) this.x1.getValue(this, C3[16]);
    }

    public final AccountVoiceCodeView wW() {
        return (AccountVoiceCodeView) this.v1.getValue(this, C3[15]);
    }

    public final DuxAccountActionButton yW() {
        return (DuxAccountActionButton) this.b1.getValue(this, C3[11]);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getSuggestMethod() {
        Integer numTW = tW();
        if (numTW == null || numTW.intValue() == 0 || numTW.intValue() != 1) {
            return "qrcode_sms";
        }
        return "qrcode_password";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        DuxFormEditText duxFormEditTextEW = EW();
        if (duxFormEditTextEW != null) {
            duxFormEditTextEW.setOnFocusChangeListener(null);
        }
        KW().al1();
        rW();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        AccountPhoneNumberInputView accountPhoneNumberInputViewGW = GW();
        if (accountPhoneNumberInputViewGW != null) {
            accountPhoneNumberInputViewGW.setPhoneNumberWatcher(null);
        }
        AccountPhoneNumberInputView accountPhoneNumberInputViewGW2 = GW();
        if (accountPhoneNumberInputViewGW2 != null) {
            accountPhoneNumberInputViewGW2.setOnPhoneNumberChangedListener(null);
        }
        AccountPhoneSmsView accountPhoneSmsViewMW = MW();
        if (accountPhoneSmsViewMW != null) {
            accountPhoneSmsViewMW.setOnSmsCodeWatcher(null);
        }
    }

    public final Integer tW() {
        C1EHZ<C797660VAr> uiStateDiffer;
        C797660VAr c797660VAr;
        AccountSmsPasswordTabComponent accountSmsPasswordTabComponentOW = OW();
        if (accountSmsPasswordTabComponentOW != null && (uiStateDiffer = accountSmsPasswordTabComponentOW.getUiStateDiffer()) != null && (c797660VAr = (C797660VAr) uiStateDiffer.LIZ()) != null) {
            return Integer.valueOf(c797660VAr.LIZ);
        }
        return null;
    }

    @Override // X.InterfaceC798150VCo
    public final C0VD0 AC() {
        if (fW()) {
            return new C0VD0(-1, -1, -1, -1, -1, 96);
        }
        return new C0VD0(R.id.u_w_res_0x7f0a8b9f, R.id.u_x_res_0x7f0a8ba0, R.id.ynf, R.id.u_y_res_0x7f0a8ba1, R.id.e88, 96);
    }

    public final Spannable PW() {
        if (fW()) {
            Lazy lazy = AccountSpannableFactory.LIZ;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            return AccountSpannableFactory.LJIIIIZZ(contextRequireContext, true);
        }
        Lazy lazy2 = AccountSpannableFactory.LIZ;
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        return AccountSpannableFactory.LJIIIZ(contextRequireContext2, fW(), true, 12);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final boolean TV() {
        if ((this.u != 2 || !RW()) && KV() && UIUtils.getScreenHeight(getContext()) >= MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, AnonymousClass0181.LIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
            return true;
        }
        return false;
    }

    public final void UW() {
        FragmentActivity activity;
        Intent intent;
        if (!fW()) {
            rW();
            return;
        }
        if (RW()) {
            rW();
            return;
        }
        if (AccountLoginPanelAccessPanelManagerExperiment.LIZ() && (activity = getActivity()) != null && (intent = activity.getIntent()) != null) {
            intent.putExtra("extra_close_type", LoginPageInteractionAction.CLICK_OUTSIDE.getValue());
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 == null) {
            return;
        }
        activity2.finish();
    }

    public final void eX() {
        Integer numTW;
        this.y2 = true;
        AccountVoiceCodeView accountVoiceCodeViewWW = wW();
        if ((accountVoiceCodeViewWW != null && accountVoiceCodeViewWW.getVisibility() == 0) || (numTW = tW()) == null || numTW.intValue() != 0) {
            return;
        }
        aX(0, wW());
        AccountVoiceCodeView accountVoiceCodeViewWW2 = wW();
        if (accountVoiceCodeViewWW2 == null) {
            return;
        }
        accountVoiceCodeViewWW2.startAnimation(C819340VyL.LIZ());
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        ConstraintLayout constraintLayoutLIZLLL;
        super.onResume();
        KW().bl1();
        KW().Yk1();
        AccountRootComponent accountRootComponentDW = dW();
        if (accountRootComponentDW != null && (constraintLayoutLIZLLL = accountRootComponentDW.LIZLLL()) != null) {
            TimonTransmit.android_view_View_postDelayed(constraintLayoutLIZLLL, new Runnable() { // from class: com.ss.android.ugc.aweme.account.business.qrsms.newqrsms.AccountQrSmsLoginContainerFragment$tryAutoShowKeyboard$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    DmtEditText dmtEditTextFW;
                    MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData;
                    PhoneNumberUtil.PhoneNumber value;
                    MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData2;
                    C0VB8 c0vb8 = this.a.T1;
                    if ((c0vb8 == null || (mediatorLiveData2 = c0vb8.a) == null || mediatorLiveData2.getValue() == null) && (dmtEditTextFW = this.a.FW()) != null) {
                        dmtEditTextFW.requestFocus();
                        KeyboardUtils.openKeyboardImplicit(dmtEditTextFW);
                    }
                    C0VB8 c0vb82 = this.a.T1;
                    if (c0vb82 != null && (mediatorLiveData = c0vb82.a) != null && (value = mediatorLiveData.getValue()) != null) {
                        AccountQrSmsLoginContainerFragment accountQrSmsLoginContainerFragment = this.a;
                        AccountPhoneNumberInputView accountPhoneNumberInputViewGW = accountQrSmsLoginContainerFragment.GW();
                        if (accountPhoneNumberInputViewGW != null) {
                            accountPhoneNumberInputViewGW.I1(value, false);
                        }
                        if (PhoneNumberUtil.LJ(value)) {
                            C0VLL c0vll = C0VLL.LIZ;
                            Integer numTW = accountQrSmsLoginContainerFragment.tW();
                            ALambdaS850S0100000_19 aLambdaS850S0100000_19 = new ALambdaS850S0100000_19(accountQrSmsLoginContainerFragment, 329);
                            ALambdaS850S0100000_19 aLambdaS850S0100000_192 = new ALambdaS850S0100000_19(accountQrSmsLoginContainerFragment, 330);
                            c0vll.getClass();
                            C0VLL.LIZIZ(numTW, aLambdaS850S0100000_19, aLambdaS850S0100000_192);
                            return;
                        }
                        DmtEditText dmtEditTextFW2 = accountQrSmsLoginContainerFragment.FW();
                        if (dmtEditTextFW2 == null) {
                            return;
                        }
                        dmtEditTextFW2.requestFocus();
                        KeyboardUtils.openKeyboardImplicit(dmtEditTextFW2);
                    }
                }
            }, 600L);
        }
        DuxFormEditText duxFormEditTextEW = EW();
        if (duxFormEditTextEW != null) {
            duxFormEditTextEW.setOnFocusChangeListener(this);
        }
    }

    public final void rW() {
        KeyboardUtils.dismissKeyboard(FW());
        KeyboardUtils.dismissKeyboard(NW());
        KeyboardUtils.dismissKeyboard(EW());
        DmtEditText dmtEditTextFW = FW();
        if (dmtEditTextFW != null) {
            dmtEditTextFW.clearFocus();
        }
        DmtEditText dmtEditTextNW = NW();
        if (dmtEditTextNW != null) {
            dmtEditTextNW.clearFocus();
        }
        DuxFormEditText duxFormEditTextEW = EW();
        if (duxFormEditTextEW != null) {
            duxFormEditTextEW.clearFocus();
        }
    }

    public final boolean RW() {
        DuxFormEditText duxFormEditTextEW;
        DmtEditText dmtEditTextNW;
        DmtEditText dmtEditTextFW;
        DmtEditText dmtEditTextFW2 = FW();
        if (dmtEditTextFW2 != null && C0VJS.LIZLLL(dmtEditTextFW2) && (dmtEditTextFW = FW()) != null && dmtEditTextFW.hasFocus()) {
            return true;
        }
        DmtEditText dmtEditTextNW2 = NW();
        if (dmtEditTextNW2 != null && C0VJS.LIZLLL(dmtEditTextNW2) && (dmtEditTextNW = NW()) != null && dmtEditTextNW.hasFocus()) {
            return true;
        }
        DuxFormEditText duxFormEditTextEW2 = EW();
        if (duxFormEditTextEW2 != null && C0VJS.LIZLLL(duxFormEditTextEW2) && (duxFormEditTextEW = EW()) != null && duxFormEditTextEW.hasFocus()) {
            return true;
        }
        return false;
    }

    public final boolean TW() {
        AccountPasswordInputView accountPasswordInputViewCW;
        C1EHZ<C0VGI> uiStateDiffer;
        C0VGI c0vgi;
        String str;
        Integer numTW = tW();
        if (numTW == null) {
            return false;
        }
        if (numTW.intValue() == 0) {
            if (!this.V1 || !this.b2) {
                return false;
            }
        } else if (numTW.intValue() != 1 || !this.V1 || (accountPasswordInputViewCW = CW()) == null || (uiStateDiffer = accountPasswordInputViewCW.getUiStateDiffer()) == null || (c0vgi = (C0VGI) uiStateDiffer.LIZ()) == null || (str = c0vgi.LIZIZ) == null || str.length() <= 0) {
            return false;
        }
        return true;
    }

    public final void WW() {
        MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData;
        PhoneNumberUtil.PhoneNumber value;
        boolean zL1;
        C0VB8 c0vb8 = this.T1;
        if (c0vb8 != null && (mediatorLiveData = c0vb8.a) != null && (value = mediatorLiveData.getValue()) != null) {
            C0X1W.LIZJ((Dialog) this.P2.getValue());
            Bundle arguments = getArguments();
            if (arguments != null) {
                arguments.putSerializable("phone_number", value);
            }
            String strLIZIZ = PhoneNumberUtil.LIZIZ(value);
            Intrinsics.checkNotNullExpressionValue(strLIZIZ, "formatNumber(...)");
            Scene scene = Scene.LOGIN;
            Step step = Step.PHONE_SMS_LOGIN;
            AccountPhoneSmsView accountPhoneSmsViewMW = MW();
            if (accountPhoneSmsViewMW != null) {
                zL1 = accountPhoneSmsViewMW.L1();
            } else {
                zL1 = false;
            }
            NetworkHelper.LJJIIJZLJL(this, strLIZIZ, scene, step, null, null, 0, zL1, null, null, null, false, null, null, null, null, 65392).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(this, 294), 89)).doFinally(new Action() { // from class: com.ss.android.ugc.aweme.account.business.qrsms.newqrsms.AccountQrSmsLoginContainerFragment$realSendCode$1$2
                @Override // io.reactivex.functions.Action
                public final void run() {
                    C0X1W.LIZ((Dialog) this.a.P2.getValue());
                    AccountRootComponent accountRootComponentDW = this.a.dW();
                    if (accountRootComponentDW != null) {
                        accountRootComponentDW.LJFF(100L, new ALambdaS850S0100000_19(this.a, 323));
                    }
                }
            }).LJIIL();
        }
    }

    public final void XW() {
        C1EHZ<C797660VAr> uiStateDiffer;
        C1EHZ<C803430VWw> uiDiffer;
        ConstraintLayout constraintLayoutLIZLLL;
        this.v2 = false;
        AccountHeaderView accountHeaderView = this.A;
        if (accountHeaderView != null) {
            accountHeaderView.setInterceptRightClick(AFLambdaS317S0000000_19.get$arr$(251));
        }
        AccountRootComponent accountRootComponentDW = dW();
        if (accountRootComponentDW != null && (constraintLayoutLIZLLL = accountRootComponentDW.LIZLLL()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(constraintLayoutLIZLLL, new ACListenerS40S0100000_2(this, 1317));
        }
        AccountOtherLoginSectionView accountOtherLoginSectionViewBW = BW();
        if (accountOtherLoginSectionViewBW != null && (uiDiffer = accountOtherLoginSectionViewBW.getUiDiffer()) != null) {
            uiDiffer.LIZLLL(AFLambdaS377S0000000_19.get$arr$(224));
        }
        AccountSmsPasswordTabComponent accountSmsPasswordTabComponentOW = OW();
        if (accountSmsPasswordTabComponentOW != null && (uiStateDiffer = accountSmsPasswordTabComponentOW.getUiStateDiffer()) != null) {
            uiStateDiffer.LIZLLL(AFLambdaS377S0000000_19.get$arr$(225));
        }
    }

    public final void ZW() {
        String str;
        LambdaSubscriber lambdaSubscriber;
        AccountPhoneSmsView accountPhoneSmsViewMW = MW();
        if (accountPhoneSmsViewMW != null && (lambdaSubscriber = accountPhoneSmsViewMW.getCountDownView().d) != null) {
            lambdaSubscriber.dispose();
        }
        AccountPhoneSmsView accountPhoneSmsViewMW2 = MW();
        if (accountPhoneSmsViewMW2 != null) {
            String string = getString(R.string.__res_0x7f113606);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            AccountCountDownView countDownView = accountPhoneSmsViewMW2.getCountDownView();
            countDownView.getClass();
            ((TextView) countDownView.LIZ(R.id.u4)).setText(string);
            C0VA9.LIZIZ((TextView) countDownView.LIZ(R.id.u4));
            countDownView.LIZ(R.id.u4).setVisibility(0);
            countDownView.LIZ(R.id.e9m).setVisibility(8);
            TextView textView = countDownView.f8448m;
            if (textView != null) {
                ViewExtensionsKt.makeGone(textView);
            }
        }
        DmtTextView dmtTextViewLW = LW();
        if (dmtTextViewLW != null) {
            if (this.V1) {
                str = "#FF04498D";
            } else {
                str = "#57161823";
            }
            dmtTextViewLW.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
        }
        aX(8, wW());
        this.p2 = 0;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData;
        AccountCountDownView countDownView;
        super.onDestroy();
        KW().al1();
        AccountPhoneNumberInputView accountPhoneNumberInputViewGW = GW();
        if (accountPhoneNumberInputViewGW != null) {
            accountPhoneNumberInputViewGW.clear();
        }
        AccountPhoneSmsView accountPhoneSmsViewMW = MW();
        PhoneNumberUtil.PhoneNumber value = null;
        if (accountPhoneSmsViewMW != null && (countDownView = accountPhoneSmsViewMW.getCountDownView()) != null) {
            countDownView.setTickCallback(null);
        }
        AccountPhoneSmsView accountPhoneSmsViewMW2 = MW();
        if (accountPhoneSmsViewMW2 != null) {
            accountPhoneSmsViewMW2.H1();
        }
        ((ArrayList) C0V1H.LIZ).remove(this);
        AccountThirdPartyLoginDialog accountThirdPartyLoginDialog = this.V2;
        if (accountThirdPartyLoginDialog != null) {
            C0X1W.LIZ(accountThirdPartyLoginDialog.f8432m);
        }
        this.o3 = null;
        FragmentActivity activity = getActivity();
        C0VB8 c0vb8 = this.T1;
        if (c0vb8 != null && (mediatorLiveData = c0vb8.a) != null) {
            value = mediatorLiveData.getValue();
        }
        if (activity != null) {
            Map<String, AccountCountDownView> value2 = ((C0V6H) ViewModelProviders.of(activity).get(C0V6H.class)).a.getValue();
            String strLIZIZ = PhoneNumberUtil.LIZIZ(value);
            Intrinsics.checkNotNullExpressionValue(strLIZIZ, "formatNumber(...)");
            if (value2 != null) {
                value2.remove(strLIZIZ);
            }
        }
    }

    public final void pW() {
        C1EHZ<C797660VAr> uiStateDiffer;
        C1EHZ<C803430VWw> uiDiffer;
        ConstraintLayout constraintLayoutLIZLLL;
        this.v2 = true;
        AccountHeaderView accountHeaderView = this.A;
        if (accountHeaderView != null) {
            accountHeaderView.setInterceptRightClick(AFLambdaS317S0000000_19.get$arr$(249));
        }
        AccountRootComponent accountRootComponentDW = dW();
        if (accountRootComponentDW != null && (constraintLayoutLIZLLL = accountRootComponentDW.LIZLLL()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(constraintLayoutLIZLLL, new ACListenerS40S0100000_2(this, 1316));
        }
        AccountOtherLoginSectionView accountOtherLoginSectionViewBW = BW();
        if (accountOtherLoginSectionViewBW != null) {
            accountOtherLoginSectionViewBW.setClickable(false);
        }
        AccountOtherLoginSectionView accountOtherLoginSectionViewBW2 = BW();
        if (accountOtherLoginSectionViewBW2 != null && (uiDiffer = accountOtherLoginSectionViewBW2.getUiDiffer()) != null) {
            uiDiffer.LIZLLL(AFLambdaS377S0000000_19.get$arr$(219));
        }
        AccountSmsPasswordTabComponent accountSmsPasswordTabComponentOW = OW();
        if (accountSmsPasswordTabComponentOW != null && (uiStateDiffer = accountSmsPasswordTabComponentOW.getUiStateDiffer()) != null) {
            uiStateDiffer.LIZLLL(AFLambdaS377S0000000_19.get$arr$(220));
        }
    }

    public final void oW() {
        boolean z;
        DuxTextView duxTextViewVW;
        char c;
        int iDp2px;
        AccountVoiceCodeView accountVoiceCodeViewWW;
        DuxTextView duxTextViewVW2;
        DuxTextView duxTextViewUW = uW();
        if (duxTextViewUW != null && duxTextViewUW.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z && (((accountVoiceCodeViewWW = wW()) != null && accountVoiceCodeViewWW.getVisibility() == 0) || ((duxTextViewVW2 = vW()) != null && duxTextViewVW2.getVisibility() == 0))) {
            iDp2px = UnitUtils.dp2px(16.0d);
        } else {
            AccountVoiceCodeView accountVoiceCodeViewWW2 = wW();
            if ((accountVoiceCodeViewWW2 != null && accountVoiceCodeViewWW2.getVisibility() == 0) || ((duxTextViewVW = vW()) != null && duxTextViewVW.getVisibility() == 0)) {
                c = 1;
            } else {
                DuxTextView duxTextViewUW2 = uW();
                if (duxTextViewUW2 == null || duxTextViewUW2.getVisibility() != 0) {
                    c = 0;
                }
                iDp2px = UnitUtils.dp2px(16.0d);
            }
            if (c != 0) {
                if (c != 1) {
                    if (c != 2) {
                    }
                    iDp2px = UnitUtils.dp2px(16.0d);
                } else {
                    iDp2px = UnitUtils.dp2px(24.0d);
                }
            } else {
                Integer numTW = tW();
                if (numTW != null && numTW.intValue() == 1) {
                    iDp2px = UnitUtils.dp2px(24.0d);
                } else {
                    iDp2px = UnitUtils.dp2px(30.0d);
                }
            }
        }
        DuxAccountActionButton duxAccountActionButtonYW = yW();
        if (duxAccountActionButtonYW != null) {
            ViewExtensionFunctionsKt.setMargin(duxAccountActionButtonYW, UnitUtils.dp2px(20.0d), iDp2px, UnitUtils.dp2px(20.0d), 0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0094  */
    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDestroyView() {
        /*
            r10 = this;
            super.onDestroyView()
            r10.rW()
            r8 = 0
            r10.o3 = r8
            X.0VAh r2 = new X.0VAh
            java.lang.Integer r3 = r10.tW()
            com.ss.android.ugc.aweme.account.business.ui.AccountPrivacyProtocolComponent r0 = r10.JW()
            r1 = 1
            if (r0 == 0) goto L98
            com.ss.android.ugc.aweme.account.business.ui.AccountPrivacyView r0 = r0.b
            android.widget.Checkable r0 = r0.getCheckable()
            boolean r0 = r0.isChecked()
            if (r0 != r1) goto L98
            r4 = 1
        L23:
            com.ss.android.ugc.aweme.account.business.ui.AccountPrivacyProtocolComponent r0 = r10.IW()
            if (r0 == 0) goto L96
            com.ss.android.ugc.aweme.account.business.ui.AccountPrivacyView r0 = r0.b
            android.widget.Checkable r0 = r0.getCheckable()
            boolean r0 = r0.isChecked()
            if (r0 != r1) goto L96
            r5 = 1
        L36:
            com.bytedance.ies.dmt.ui.widget.DmtTextView r0 = r10.LW()
            if (r0 == 0) goto L94
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L94
            com.bytedance.ies.dmt.ui.widget.DmtTextView r0 = r10.LW()
            if (r0 == 0) goto L92
            java.lang.CharSequence r1 = r0.getText()
        L4c:
            java.lang.String r0 = "重新发送"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L94
            r6 = 1
        L55:
            int r7 = r10.p2
            com.bytedance.dux.text.DuxTextView r0 = r10.uW()
            if (r0 == 0) goto L71
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L71
            com.bytedance.dux.text.DuxTextView r0 = r10.uW()
            if (r0 == 0) goto L6d
            java.lang.CharSequence r8 = r0.getText()
        L6d:
            java.lang.String r8 = java.lang.String.valueOf(r8)
        L71:
            com.ss.android.ugc.aweme.account.business.ui.AccountVoiceCodeView r0 = r10.wW()
            if (r0 == 0) goto L90
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L90
            r9 = 1
        L7e:
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            r10.o3 = r2
            X.0V8T r0 = r10.KW()
            com.ss.android.ugc.aweme.account.business.qrcode.QrCodeLoginViewModel r1 = r0.a
            if (r1 == 0) goto L8f
            com.ss.android.ugc.aweme.account.business.qrcode.QrCodeStatus r0 = com.ss.android.ugc.aweme.account.business.qrcode.QrCodeStatus.FAILED
            r1.d = r0
        L8f:
            return
        L90:
            r9 = 0
            goto L7e
        L92:
            r1 = r8
            goto L4c
        L94:
            r6 = 0
            goto L55
        L96:
            r5 = 0
            goto L36
        L98:
            r4 = 0
            goto L23
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.account.business.qrsms.newqrsms.AccountQrSmsLoginContainerFragment.onDestroyView():void");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        boolean z;
        boolean z2;
        C0VB8 c0vb8;
        MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData;
        super.onStart();
        C0VAL.LIZ(this);
        AccountPhoneSmsView accountPhoneSmsViewMW = MW();
        boolean z3 = false;
        if (accountPhoneSmsViewMW != null) {
            accountPhoneSmsViewMW.setEnabled(false);
        }
        if (C0VCD.LIZIZ(getArguments(), this.T1) && (c0vb8 = this.T1) != null && (mediatorLiveData = c0vb8.a) != null) {
            mediatorLiveData.setValue(C0VCD.LIZ(c0vb8, getActivity()));
        }
        DmtTextView dmtTextViewLW = LW();
        String str = "#57161823";
        if (dmtTextViewLW != null) {
            dmtTextViewLW.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57161823"));
        }
        C0VB8 c0vb82 = this.T1;
        if (c0vb82 != null) {
            if (c0vb82.c && !c0vb82.e) {
                z = true;
            } else {
                z = false;
            }
            c0vb82.b = z;
            c0vb82.Zk1();
            PhoneNumberUtil.PhoneNumber value = c0vb82.a.getValue();
            if (value != null) {
                AccountPhoneNumberInputView accountPhoneNumberInputViewGW = GW();
                if (accountPhoneNumberInputViewGW != null) {
                    C0VB8 c0vb83 = this.T1;
                    if (c0vb83 != null) {
                        z2 = c0vb83.c;
                    } else {
                        z2 = false;
                    }
                    accountPhoneNumberInputViewGW.I1(value, z2);
                }
                this.V1 = PhoneNumberUtil.LJ(value);
                DuxAccountActionButton duxAccountActionButtonYW = yW();
                if (duxAccountActionButtonYW != null) {
                    duxAccountActionButtonYW.setEnabled(TW());
                }
                this.V1 = PhoneNumberUtil.LJ(value);
                DmtTextView dmtTextViewLW2 = LW();
                if (dmtTextViewLW2 != null) {
                    if (this.V1) {
                        str = "#FF04498D";
                    }
                    dmtTextViewLW2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
                }
                AccountPhoneSmsView accountPhoneSmsViewMW2 = MW();
                if (accountPhoneSmsViewMW2 != null) {
                    accountPhoneSmsViewMW2.setEnabled(this.V1);
                }
                DuxAccountActionButton duxAccountActionButtonYW2 = yW();
                if (duxAccountActionButtonYW2 != null) {
                    duxAccountActionButtonYW2.setEnabled(TW());
                }
                if (!c0vb82.e && PhoneNumberUtil.LJ(value)) {
                    z3 = true;
                }
                c0vb82.d = z3;
                updateActionDisableToastText(PhoneNumberUtil.LJ(value));
            }
        }
        AccountPhoneNumberInputView accountPhoneNumberInputViewGW2 = GW();
        if (accountPhoneNumberInputViewGW2 != null) {
            accountPhoneNumberInputViewGW2.setPhoneNumberWatcher(new C0VB6() { // from class: X.0VAK
                @Override // X.C0VB6
                public final void LIZ(PhoneNumberUtil.PhoneNumber phoneNumber, int i) {
                    MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData2;
                    AccountPhoneNumberInputView accountPhoneNumberInputViewGW3;
                    final AccountQrSmsLoginContainerFragment accountQrSmsLoginContainerFragment = this.LIZ;
                    Intrinsics.checkNotNull(phoneNumber);
                    if (i != 0) {
                        if (i == 1) {
                            C0VB8 c0vb84 = accountQrSmsLoginContainerFragment.T1;
                            if (c0vb84 != null && c0vb84.c && (accountPhoneNumberInputViewGW3 = accountQrSmsLoginContainerFragment.GW()) != null) {
                                accountPhoneNumberInputViewGW3.E1();
                            }
                            View viewHW = accountQrSmsLoginContainerFragment.HW();
                            if (viewHW != null) {
                                TimonTransmit.android_view_View_post(viewHW, new Runnable() { // from class: X.0VAl
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        AccountPasswordInputView accountPasswordInputViewCW;
                                        View viewHW2 = accountQrSmsLoginContainerFragment.HW();
                                        if (viewHW2 != null && (accountPasswordInputViewCW = accountQrSmsLoginContainerFragment.CW()) != null) {
                                            accountPasswordInputViewCW.I1(viewHW2.getLeft());
                                        }
                                    }
                                });
                            }
                        }
                    } else {
                        C0VB8 c0vb85 = accountQrSmsLoginContainerFragment.T1;
                        if (c0vb85 != null) {
                            c0vb85.Yk1();
                        }
                    }
                    C0VB8 c0vb86 = accountQrSmsLoginContainerFragment.T1;
                    if (c0vb86 != null && (mediatorLiveData2 = c0vb86.a) != null) {
                        mediatorLiveData2.setValue(phoneNumber);
                    }
                    accountQrSmsLoginContainerFragment.aX(8, accountQrSmsLoginContainerFragment.uW());
                    accountQrSmsLoginContainerFragment.V1 = PhoneNumberUtil.LJ(phoneNumber);
                    accountQrSmsLoginContainerFragment.ZW();
                    AccountPhoneSmsView accountPhoneSmsViewMW3 = accountQrSmsLoginContainerFragment.MW();
                    if (accountPhoneSmsViewMW3 != null) {
                        accountPhoneSmsViewMW3.setEnabled(accountQrSmsLoginContainerFragment.V1);
                    }
                    DuxAccountActionButton duxAccountActionButtonYW3 = accountQrSmsLoginContainerFragment.yW();
                    if (duxAccountActionButtonYW3 != null) {
                        duxAccountActionButtonYW3.setEnabled(accountQrSmsLoginContainerFragment.TW());
                    }
                    accountQrSmsLoginContainerFragment.updateActionDisableToastText(PhoneNumberUtil.LJ(phoneNumber));
                    String rawInput = phoneNumber.getRawInput();
                    Intrinsics.checkNotNullExpressionValue(rawInput, "getRawInput(...)");
                    C796700V6z.LIZ(accountQrSmsLoginContainerFragment, rawInput, "login_phone_sms");
                }
            });
        }
        AccountPhoneSmsView accountPhoneSmsViewMW3 = MW();
        if (accountPhoneSmsViewMW3 != null) {
            accountPhoneSmsViewMW3.setOnSmsCodeWatcher(new C0VGF() { // from class: X.0VAi
                @Override // X.C0VGF
                public final void LIZ(String str2) {
                    boolean z4;
                    DuxAccountActionButton duxAccountActionButtonYW3;
                    AccountQrSmsLoginContainerFragment accountQrSmsLoginContainerFragment = this.LIZ;
                    Intrinsics.checkNotNull(str2);
                    C796700V6z.LIZIZ(accountQrSmsLoginContainerFragment, str2);
                    AccountQrSmsLoginContainerFragment accountQrSmsLoginContainerFragment2 = this.LIZ;
                    if (str2.length() == 4) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    accountQrSmsLoginContainerFragment2.b2 = z4;
                    DuxAccountActionButton duxAccountActionButtonYW4 = this.LIZ.yW();
                    if (duxAccountActionButtonYW4 != null) {
                        duxAccountActionButtonYW4.setEnabled(this.LIZ.TW());
                    }
                    AccountQrSmsLoginContainerFragment accountQrSmsLoginContainerFragment3 = this.LIZ;
                    accountQrSmsLoginContainerFragment3.aX(8, accountQrSmsLoginContainerFragment3.uW());
                    AccountQrSmsLoginContainerFragment accountQrSmsLoginContainerFragment4 = this.LIZ;
                    if (accountQrSmsLoginContainerFragment4.b2 && accountQrSmsLoginContainerFragment4.V1 && (duxAccountActionButtonYW3 = accountQrSmsLoginContainerFragment4.yW()) != null) {
                        duxAccountActionButtonYW3.performClick();
                    }
                }
            });
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AccountQrSmsLoginContainerFragment.class, "qrCodeComponent", "getQrCodeComponent()Lcom/ss/android/ugc/aweme/account/business/ui/AccountQrCodeComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AccountQrSmsLoginContainerFragment.class, "smsPasswordTabComponent", "getSmsPasswordTabComponent()Lcom/ss/android/ugc/aweme/account/business/ui/AccountSmsPasswordTabComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AccountQrSmsLoginContainerFragment.class, "passwordInputComponent", "getPasswordInputComponent()Lcom/ss/android/ugc/aweme/account/business/ui/AccountPasswordInputView;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(AccountQrSmsLoginContainerFragment.class, "protocolHintSmsComponent", "getProtocolHintSmsComponent()Lcom/ss/android/ugc/aweme/account/business/ui/AccountPrivacyProtocolComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(AccountQrSmsLoginContainerFragment.class, "protocolHintPasswordComponent", "getProtocolHintPasswordComponent()Lcom/ss/android/ugc/aweme/account/business/ui/AccountPrivacyProtocolComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(AccountQrSmsLoginContainerFragment.class, "otherLoginSectionComponent", "getOtherLoginSectionComponent()Lcom/ss/android/ugc/aweme/account/business/ui/AccountOtherLoginSectionView;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(AccountQrSmsLoginContainerFragment.class, "accountFloatingKeyboardComponent", "getAccountFloatingKeyboardComponent()Lcom/ss/android/ugc/aweme/account/business/ui/AccountFloatingKeyboardComponent;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(AccountQrSmsLoginContainerFragment.class, "phoneNumberInputView", "getPhoneNumberInputView()Lcom/ss/android/ugc/aweme/account/business/ui/AccountPhoneNumberInputView;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(AccountQrSmsLoginContainerFragment.class, "phoneInputEditText", "getPhoneInputEditText()Lcom/bytedance/ies/dmt/ui/widget/DmtEditText;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(AccountQrSmsLoginContainerFragment.class, "smsCodeView", "getSmsCodeView()Lcom/ss/android/ugc/aweme/account/business/ui/AccountPhoneSmsView;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(AccountQrSmsLoginContainerFragment.class, "smsEditText", "getSmsEditText()Lcom/bytedance/ies/dmt/ui/widget/DmtEditText;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(AccountQrSmsLoginContainerFragment.class, "loginButton", "getLoginButton()Lcom/ss/android/ugc/aweme/account/business/ui/DuxAccountActionButton;", 0);
        Reflection.property1(propertyReference1Impl12);
        PropertyReference1Impl propertyReference1Impl13 = new PropertyReference1Impl(AccountQrSmsLoginContainerFragment.class, "contentView", "getContentView()Landroidx/constraintlayout/widget/ConstraintLayout;", 0);
        Reflection.property1(propertyReference1Impl13);
        PropertyReference1Impl propertyReference1Impl14 = new PropertyReference1Impl(AccountQrSmsLoginContainerFragment.class, "errorToastView", "getErrorToastView()Lcom/bytedance/dux/text/DuxTextView;", 0);
        Reflection.property1(propertyReference1Impl14);
        PropertyReference1Impl propertyReference1Impl15 = new PropertyReference1Impl(AccountQrSmsLoginContainerFragment.class, "smsActionView", "getSmsActionView()Lcom/bytedance/ies/dmt/ui/widget/DmtTextView;", 0);
        Reflection.property1(propertyReference1Impl15);
        PropertyReference1Impl propertyReference1Impl16 = new PropertyReference1Impl(AccountQrSmsLoginContainerFragment.class, "getVoiceCodeView", "getGetVoiceCodeView()Lcom/ss/android/ugc/aweme/account/business/ui/AccountVoiceCodeView;", 0);
        Reflection.property1(propertyReference1Impl16);
        PropertyReference1Impl propertyReference1Impl17 = new PropertyReference1Impl(AccountQrSmsLoginContainerFragment.class, "findPasswordView", "getFindPasswordView()Lcom/bytedance/dux/text/DuxTextView;", 0);
        Reflection.property1(propertyReference1Impl17);
        PropertyReference1Impl propertyReference1Impl18 = new PropertyReference1Impl(AccountQrSmsLoginContainerFragment.class, "keyboardTopGuideBarrier", "getKeyboardTopGuideBarrier()Landroid/view/View;", 0);
        Reflection.property1(propertyReference1Impl18);
        PropertyReference1Impl propertyReference1Impl19 = new PropertyReference1Impl(AccountQrSmsLoginContainerFragment.class, "otherLoginSectionGuideLine", "getOtherLoginSectionGuideLine()Landroidx/constraintlayout/widget/Guideline;", 0);
        Reflection.property1(propertyReference1Impl19);
        PropertyReference1Impl propertyReference1Impl20 = new PropertyReference1Impl(AccountQrSmsLoginContainerFragment.class, "phoneNumberViewLineSplit", "getPhoneNumberViewLineSplit()Landroid/view/View;", 0);
        Reflection.property1(propertyReference1Impl20);
        PropertyReference1Impl propertyReference1Impl21 = new PropertyReference1Impl(AccountQrSmsLoginContainerFragment.class, "loginTitle", "getLoginTitle()Lcom/bytedance/ies/dmt/ui/widget/DmtTextView;", 0);
        Reflection.property1(propertyReference1Impl21);
        C3 = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12, propertyReference1Impl13, propertyReference1Impl14, propertyReference1Impl15, propertyReference1Impl16, propertyReference1Impl17, propertyReference1Impl18, propertyReference1Impl19, propertyReference1Impl20, propertyReference1Impl21};
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment
    public final void YV() {
        boolean z;
        boolean z2;
        AccountRootComponent accountRootComponentDW = dW();
        if (accountRootComponentDW != null) {
            String string = getString(R.string.__res_0x7f11085c);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            accountRootComponentDW.LJ(this, new C799900VJh(string, 62), new ALambdaS903S0100000_19(this, 286));
        }
        AccountQrCodeComponent accountQrCodeComponent = (AccountQrCodeComponent) this.T.getValue(this, C3[0]);
        if (accountQrCodeComponent != null) {
            accountQrCodeComponent.D1(this, new C0V95(0), new ALambdaS903S0100000_19(this, 287));
        }
        AccountSmsPasswordTabComponent accountSmsPasswordTabComponentOW = OW();
        if (accountSmsPasswordTabComponentOW != null) {
            accountSmsPasswordTabComponentOW.E1(this, new C797660VAr(0), new ALambdaS903S0100000_19(this, 288));
        }
        AccountPasswordInputView accountPasswordInputViewCW = CW();
        if (accountPasswordInputViewCW != null) {
            accountPasswordInputViewCW.D1(this, new C0VGI(null, 31), new ALambdaS903S0100000_19(this, 289));
        }
        Spannable spannablePW = PW();
        AccountPrivacyProtocolComponent accountPrivacyProtocolComponentJW = JW();
        if (accountPrivacyProtocolComponentJW != null) {
            C797560VAh c797560VAh = this.o3;
            if (c797560VAh != null && c797560VAh.LIZIZ) {
                z2 = true;
            } else {
                z2 = false;
            }
            accountPrivacyProtocolComponentJW.D1(this, new C797620VAn(z2, spannablePW, null, null, 60), new ALambdaS903S0100000_19(this, 290));
        }
        AccountPrivacyProtocolComponent accountPrivacyProtocolComponentIW = IW();
        if (accountPrivacyProtocolComponentIW != null) {
            Lazy lazy = AccountSpannableFactory.LIZ;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            Spannable spannableLJII = AccountSpannableFactory.LJII(contextRequireContext, true);
            C797560VAh c797560VAh2 = this.o3;
            if (c797560VAh2 != null && c797560VAh2.LIZJ) {
                z = true;
            } else {
                z = false;
            }
            accountPrivacyProtocolComponentIW.D1(this, new C797620VAn(z, spannableLJII, null, null, 60), new ALambdaS903S0100000_19(this, 291));
        }
        AccountOtherLoginSectionView accountOtherLoginSectionViewBW = BW();
        if (accountOtherLoginSectionViewBW != null) {
            accountOtherLoginSectionViewBW.D1(this, new C803430VWw(fW(), 0, false, false, false, false, false, false, 509), new ALambdaS903S0100000_19(this, 292));
        }
        AccountFloatingKeyboardComponent accountFloatingKeyboardComponentSW = sW();
        if (accountFloatingKeyboardComponentSW != null) {
            accountFloatingKeyboardComponentSW.LIZ(this, new C0VJV(0), new ALambdaS903S0100000_19(this, 293));
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (!z) {
            rW();
        }
    }

    public final void updateActionDisableToastText(boolean z) {
        DuxAccountActionButton duxAccountActionButtonYW;
        String strZW = zW(z);
        if (strZW != null && (duxAccountActionButtonYW = yW()) != null) {
            duxAccountActionButtonYW.setActionDisableToastText(strZW);
        }
    }

    public final void bX(String str) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            DuxToastV2.INSTANCE.LJFF(activity, new DuxToastContent.DuxToastTextContent(str), null, new DuxToastCenterLocation(0, 0), 3000, false, false, false);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (z) {
            KW().al1();
            rW();
        } else {
            KW().bl1();
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment
    public final void mW(int i) {
        ConstraintLayout constraintLayoutLIZLLL;
        C1EHZ<C0VJV> c1ehz;
        super.mW(i);
        AccountFloatingKeyboardComponent accountFloatingKeyboardComponentSW = sW();
        if (accountFloatingKeyboardComponentSW != null && (c1ehz = accountFloatingKeyboardComponentSW.b) != null) {
            c1ehz.LIZLLL(new ALambdaS903S0100000_19(this, 297));
        }
        AccountRootComponent accountRootComponentDW = dW();
        if (accountRootComponentDW != null && (constraintLayoutLIZLLL = accountRootComponentDW.LIZLLL()) != null && constraintLayoutLIZLLL.getVisibility() == 8) {
            this.H2 = true;
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void showErrorToast(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.x2 = false;
        DuxTextView duxTextViewUW = uW();
        if (duxTextViewUW != null) {
            aX(0, duxTextViewUW);
            duxTextViewUW.setText(message);
            if (Build.VERSION.SDK_INT >= 28) {
                duxTextViewUW.setAccessibilityPaneTitle(message);
            } else {
                duxTextViewUW.announceForAccessibility(message);
            }
        }
        AccountMobHelper.LJIILLIIL(this, new C798140VCn("red_words", "failure", message), false, null);
    }

    public final String zW(boolean z) {
        int i;
        AhaUtil.Companion.getClass();
        if (z) {
            Integer numTW = tW();
            if (numTW != null && numTW.intValue() == 1) {
                i = R.string.__res_0x7f116829;
            } else {
                i = R.string.__res_0x7f1154a7;
            }
        } else {
            i = R.string.__res_0x7f1154a6;
        }
        return C817760Vvn.LJFF(i);
    }

    public final void VW(View view) {
        long j;
        C1EHZ<C797620VAn> uiStateDiffer;
        aX(8, uW());
        Integer numTW = tW();
        if (numTW != null) {
            if (numTW.intValue() == 0) {
                AccountPrivacyProtocolComponent accountPrivacyProtocolComponentJW = JW();
                if (accountPrivacyProtocolComponentJW != null && (uiStateDiffer = accountPrivacyProtocolComponentJW.getUiStateDiffer()) != null) {
                    uiStateDiffer.LIZLLL(AFLambdaS377S0000000_19.get$arr$(222));
                    return;
                }
                return;
            }
            if (numTW.intValue() != 1) {
                return;
            }
            if (RW()) {
                rW();
                j = 100;
            } else {
                j = 0;
            }
            if (view == null) {
                return;
            }
            TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: com.ss.android.ugc.aweme.account.business.qrsms.newqrsms.AccountQrSmsLoginContainerFragment$performLoginButtonClick$2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1EHZ<C797620VAn> uiStateDiffer2;
                    AccountPrivacyProtocolComponent accountPrivacyProtocolComponentIW = this.a.IW();
                    if (accountPrivacyProtocolComponentIW != null && (uiStateDiffer2 = accountPrivacyProtocolComponentIW.getUiStateDiffer()) != null) {
                        uiStateDiffer2.LIZLLL(AFLambdaS377S0000000_19.get$arr$(223));
                    }
                }
            }, j);
        }
    }

    public final void cX(final boolean z) {
        Animation animationLoadAnimation;
        AccountRootComponent accountRootComponentDW;
        ConstraintLayout constraintLayoutLIZLLL;
        ConstraintLayout constraintLayoutLIZLLL2;
        Context context = getContext();
        if (context == null || !fW()) {
            return;
        }
        if (this.G2) {
            this.G2 = false;
            return;
        }
        if (this.H2) {
            if (z) {
                AccountRootComponent accountRootComponentDW2 = dW();
                if (accountRootComponentDW2 != null && (constraintLayoutLIZLLL2 = accountRootComponentDW2.LIZLLL()) != null) {
                    constraintLayoutLIZLLL2.setVisibility(0);
                }
                this.H2 = false;
                return;
            }
        } else {
            if (z) {
                animationLoadAnimation = AnimationUtils.loadAnimation(context, R.anim.__res_0x7f010451);
            }
            animationLoadAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: X.0VAj
                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationStart(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationEnd(Animation animation) {
                    ConstraintLayout constraintLayoutLIZLLL3;
                    int i;
                    AccountRootComponent accountRootComponentDW3 = this.a.dW();
                    if (accountRootComponentDW3 != null && (constraintLayoutLIZLLL3 = accountRootComponentDW3.LIZLLL()) != null) {
                        if (z) {
                            i = 0;
                        } else {
                            i = 8;
                        }
                        constraintLayoutLIZLLL3.setVisibility(i);
                    }
                }
            });
            accountRootComponentDW = dW();
            if (accountRootComponentDW == null && (constraintLayoutLIZLLL = accountRootComponentDW.LIZLLL()) != null) {
                constraintLayoutLIZLLL.startAnimation(animationLoadAnimation);
                return;
            }
        }
        animationLoadAnimation = AnimationUtils.loadAnimation(context, R.anim.__res_0x7f010452);
        animationLoadAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: X.0VAj
            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
                ConstraintLayout constraintLayoutLIZLLL3;
                int i;
                AccountRootComponent accountRootComponentDW3 = this.a.dW();
                if (accountRootComponentDW3 != null && (constraintLayoutLIZLLL3 = accountRootComponentDW3.LIZLLL()) != null) {
                    if (z) {
                        i = 0;
                    } else {
                        i = 8;
                    }
                    constraintLayoutLIZLLL3.setVisibility(i);
                }
            }
        });
        accountRootComponentDW = dW();
        if (accountRootComponentDW == null) {
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment
    public final void nW(int i) {
        final boolean z;
        final boolean z2;
        AccountRootComponent accountRootComponentDW;
        boolean zRW = RW();
        DmtEditText dmtEditTextFW = FW();
        final boolean z3 = true;
        if (dmtEditTextFW != null && C0VJS.LIZLLL(dmtEditTextFW)) {
            z = true;
        } else {
            z = false;
        }
        DmtEditText dmtEditTextNW = NW();
        if (dmtEditTextNW != null && C0VJS.LIZLLL(dmtEditTextNW)) {
            z2 = true;
        } else {
            z2 = false;
        }
        DuxFormEditText duxFormEditTextEW = EW();
        if (duxFormEditTextEW == null || !C0VJS.LIZLLL(duxFormEditTextEW)) {
            z3 = false;
        }
        if (zRW && MV()) {
            rW();
        }
        super.nW(i);
        if (zRW && (accountRootComponentDW = dW()) != null) {
            accountRootComponentDW.LJFF(500L, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.account.business.qrsms.newqrsms.AccountQrSmsLoginContainerFragment$reinitializeView$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    if (this.this$0.MV()) {
                        if (z) {
                            DmtEditText dmtEditTextFW2 = this.this$0.FW();
                            if (dmtEditTextFW2 != null) {
                                dmtEditTextFW2.requestFocus();
                            }
                            KeyboardUtils.openKeyboardImplicit(this.this$0.FW());
                        } else if (z2) {
                            DmtEditText dmtEditTextNW2 = this.this$0.NW();
                            if (dmtEditTextNW2 != null) {
                                dmtEditTextNW2.requestFocus();
                            }
                            KeyboardUtils.openKeyboardImplicit(this.this$0.NW());
                        } else if (z3) {
                            DuxFormEditText duxFormEditTextEW2 = this.this$0.EW();
                            if (duxFormEditTextEW2 != null) {
                                duxFormEditTextEW2.requestFocus();
                            }
                            KeyboardUtils.openKeyboardImplicit(this.this$0.EW());
                        }
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment
    public final void lW(int i) {
        C1EHZ<C0VJV> c1ehz;
        AccountRootComponent accountRootComponentDW;
        ConstraintLayout constraintLayoutLIZLLL;
        C1EHZ<C0VJV> c1ehz2;
        AccountRootComponent accountRootComponentDW2;
        ConstraintLayout constraintLayoutLIZLLL2;
        super.lW(i);
        if (i != 1) {
            if (i == 2) {
                if (AccountPadLoginOtherSectionOptExp.LIZIZ && (accountRootComponentDW2 = dW()) != null && (constraintLayoutLIZLLL2 = accountRootComponentDW2.LIZLLL()) != null) {
                    View view = (View) this.C1.getValue(this, C3[18]);
                    if (view != null) {
                        ViewExtensionsKt.LJIIIZ(view);
                    }
                    ConstraintSet constraintSet = new ConstraintSet();
                    constraintSet.clone(constraintLayoutLIZLLL2);
                    constraintSet.connect(R.id.u_1, 3, R.id.d0e, 4, UnitUtils.dp2px(40.0d));
                    constraintSet.applyTo(constraintLayoutLIZLLL2);
                }
                AccountFloatingKeyboardComponent accountFloatingKeyboardComponentSW = sW();
                if (accountFloatingKeyboardComponentSW != null && (c1ehz2 = accountFloatingKeyboardComponentSW.b) != null) {
                    c1ehz2.LIZLLL(new ALambdaS903S0100000_19(this, 295));
                    return;
                }
                return;
            }
            return;
        }
        if (AccountPadLoginOtherSectionOptExp.LIZIZ && (accountRootComponentDW = dW()) != null && (constraintLayoutLIZLLL = accountRootComponentDW.LIZLLL()) != null) {
            View view2 = (View) this.C1.getValue(this, C3[18]);
            if (view2 != null) {
                ViewExtensionsKt.LJIIIZ(view2);
            }
            ConstraintSet constraintSet2 = new ConstraintSet();
            constraintSet2.clone(constraintLayoutLIZLLL);
            constraintSet2.connect(R.id.u_1, 3, R.id.d0e, 4, UnitUtils.dp2px(64.0d));
            constraintSet2.applyTo(constraintLayoutLIZLLL);
        }
        AccountFloatingKeyboardComponent accountFloatingKeyboardComponentSW2 = sW();
        if (accountFloatingKeyboardComponentSW2 == null || (c1ehz = accountFloatingKeyboardComponentSW2.b) == null) {
            return;
        }
        c1ehz.LIZLLL(new ALambdaS903S0100000_19(this, 296));
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        String string;
        super.onCreate(bundle);
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        this.T1 = (C0VB8) ViewModelProviders.of(activity).get(C0VB8.class);
        ((ArrayList) C0V1H.LIZ).add(this);
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        CallResult callResult = callScope.getCallResult();
        ?? r1 = Unit.INSTANCE;
        callResult.value = r1;
        boolean z = true;
        callScope.setHasMatched(true);
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = r1;
            z = false;
        }
        callScope.getCallResult();
        Bundle arguments = getArguments();
        if (arguments != null) {
            string = arguments.getString("need_hide_login_way", "");
        } else {
            string = null;
        }
        boolean z2 = false;
        AccountThirdPartyLoginDialog accountThirdPartyLoginDialog = new AccountThirdPartyLoginDialog(activity, (BaseAccountFlowFragment) this, string, getSuggestMethod(), z, true, z2, z2, z2, (ThirdPartyClickListener) this.T2.getValue(), 960);
        this.V2 = accountThirdPartyLoginDialog;
        Intrinsics.checkNotNull(accountThirdPartyLoginDialog);
        accountThirdPartyLoginDialog.LIZIZ();
        AccountThirdPartyLoginDialog accountThirdPartyLoginDialog2 = this.V2;
        if (accountThirdPartyLoginDialog2 != null) {
            accountThirdPartyLoginDialog2.v = new ALambdaS850S0100000_19(this, 320);
        }
        AccountThirdPartyLoginDialog accountThirdPartyLoginDialog3 = this.V2;
        if (accountThirdPartyLoginDialog3 != null) {
            accountThirdPartyLoginDialog3.w = new ALambdaS850S0100000_19(this, 321);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0057 A[Catch: all -> 0x00bd, TryCatch #0 {all -> 0x00bd, blocks: (B:3:0x0004, B:7:0x000b, B:10:0x001d, B:12:0x0039, B:14:0x003d, B:16:0x0041, B:18:0x0049, B:20:0x0057, B:22:0x006d, B:23:0x0075, B:24:0x0079, B:28:0x0087, B:29:0x0097, B:31:0x009d, B:32:0x00b0, B:34:0x00b6), top: B:39:0x0004 }] */
    @Override // X.C0VB7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onReceiveLongConnectionMessage(java.lang.String r20) {
        /*
            r19 = this;
            r0 = r20
            java.lang.String r6 = "+"
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Throwable -> Lbd
            java.lang.String r13 = ""
            if (r0 != 0) goto Lb
            r0 = r13
        Lb:
            r2.<init>(r0)     // Catch: java.lang.Throwable -> Lbd
            java.lang.String r0 = "frontier_scene"
            java.lang.String r1 = r2.optString(r0, r13)     // Catch: java.lang.Throwable -> Lbd
            java.lang.String r0 = "sms_login"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)     // Catch: java.lang.Throwable -> Lbd
            if (r0 != 0) goto L1d
            return
        L1d:
            java.lang.String r0 = "log_id"
            java.lang.String r0 = r2.optString(r0, r13)     // Catch: java.lang.Throwable -> Lbd
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)     // Catch: java.lang.Throwable -> Lbd
            java.lang.String r7 = X.C0V1H.LIZ(r0)     // Catch: java.lang.Throwable -> Lbd
            java.lang.String r0 = "message"
            java.lang.String r2 = r2.optString(r0, r13)     // Catch: java.lang.Throwable -> Lbd
            r3 = r19
            androidx.fragment.app.FragmentActivity r4 = r3.getActivity()     // Catch: java.lang.Throwable -> Lbd
            r12 = 0
            if (r4 == 0) goto L79
            X.0VB8 r0 = r3.T1     // Catch: java.lang.Throwable -> Lbd
            if (r0 == 0) goto L57
            androidx.lifecycle.MediatorLiveData<com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil$PhoneNumber> r0 = r0.a     // Catch: java.lang.Throwable -> Lbd
            if (r0 == 0) goto L57
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> Lbd
            com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil$PhoneNumber r0 = (com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil.PhoneNumber) r0     // Catch: java.lang.Throwable -> Lbd
            if (r0 == 0) goto L57
            long r0 = r0.getNationalNumber()     // Catch: java.lang.Throwable -> Lbd
            java.lang.Long r0 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Throwable -> Lbd
            java.lang.String r13 = r0.toString()     // Catch: java.lang.Throwable -> Lbd
            if (r13 != 0) goto L79
        L57:
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r4)     // Catch: java.lang.Throwable -> Lbd
            java.lang.Class<X.0VB8> r0 = X.C0VB8.class
            androidx.lifecycle.ViewModel r0 = r1.get(r0)     // Catch: java.lang.Throwable -> Lbd
            X.0VB8 r0 = (X.C0VB8) r0     // Catch: java.lang.Throwable -> Lbd
            androidx.lifecycle.MediatorLiveData<com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil$PhoneNumber> r0 = r0.a     // Catch: java.lang.Throwable -> Lbd
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> Lbd
            com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil$PhoneNumber r0 = (com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil.PhoneNumber) r0     // Catch: java.lang.Throwable -> Lbd
            if (r0 == 0) goto L80
            long r0 = r0.getNationalNumber()     // Catch: java.lang.Throwable -> Lbd
            java.lang.Long r0 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Throwable -> Lbd
        L75:
            java.lang.String r13 = java.lang.String.valueOf(r0)     // Catch: java.lang.Throwable -> Lbd
        L79:
            r5 = 2
            r9 = 0
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r7, r6, r9, r5, r12)     // Catch: java.lang.Throwable -> Lbd
            goto L82
        L80:
            r0 = r12
            goto L75
        L82:
            r4 = 1
            java.lang.String r1 = " "
            if (r0 == 0) goto L97
            java.lang.String[] r8 = new java.lang.String[]{r1}     // Catch: java.lang.Throwable -> Lbd
            r11 = 6
            r10 = r9
            java.util.List r0 = kotlin.text.StringsKt.split$default(r7, r8, r9, r10, r11, r12)     // Catch: java.lang.Throwable -> Lbd
            java.lang.Object r7 = r0.get(r4)     // Catch: java.lang.Throwable -> Lbd
            java.lang.String r7 = (java.lang.String) r7     // Catch: java.lang.Throwable -> Lbd
        L97:
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r13, r6, r9, r5, r12)     // Catch: java.lang.Throwable -> Lbd
            if (r0 == 0) goto Lb0
            java.lang.String[] r14 = new java.lang.String[]{r1}     // Catch: java.lang.Throwable -> Lbd
            r18 = 0
            r17 = 6
            r15 = r9
            r16 = r9
            java.util.List r0 = kotlin.text.StringsKt.split$default(r13, r14, r15, r16, r17, r18)     // Catch: java.lang.Throwable -> Lbd
            java.lang.Object r13 = r0.get(r4)     // Catch: java.lang.Throwable -> Lbd
        Lb0:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r13)     // Catch: java.lang.Throwable -> Lbd
            if (r0 == 0) goto Lce
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)     // Catch: java.lang.Throwable -> Lbd
            r3.showErrorToast(r2)     // Catch: java.lang.Throwable -> Lbd
            return
        Lbd:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.ac.bu.qrs1.new62.acc18"
            java.lang.String r2 = "orec1loncon12me"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.String r0 = "onReceiveLongConnectionMessage, error"
            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r4, r0)
        Lce:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.account.business.qrsms.newqrsms.AccountQrSmsLoginContainerFragment.onReceiveLongConnectionMessage(java.lang.String):void");
    }

    public final void QW(C797610VAm c797610VAm) {
        PhoneNumberUtil.PhoneNumber phoneNumber;
        MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData;
        PhoneNumberUtil.PhoneNumber value;
        String smsCode;
        boolean z;
        C1EHZ<C797620VAn> uiStateDiffer;
        C797620VAn c797620VAn;
        MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData2;
        MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData3;
        PhoneNumberUtil.PhoneNumber value2;
        C1EHZ<C0VGI> uiStateDiffer2;
        C0VGI c0vgi;
        String str;
        CharSequence text;
        String str2;
        PhoneNumberUtil.PhoneNumber phoneNumber2;
        MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData4;
        int i = C0V94.LIZ[c797610VAm.LIZ.ordinal()];
        boolean z2 = false;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    String string = getString(R.string.__res_0x7f11766a);
                    DmtTextView dmtTextViewLW = LW();
                    CharSequence text2 = null;
                    if (dmtTextViewLW != null) {
                        text = dmtTextViewLW.getText();
                    } else {
                        text = null;
                    }
                    if (TextUtils.equals(string, text)) {
                        str2 = "resend";
                    } else {
                        str2 = "user_click";
                    }
                    AccountMobHelper.LJIJ(this, "24", str2, "text", null);
                    DmtTextView dmtTextViewLW2 = LW();
                    if (dmtTextViewLW2 != null) {
                        text2 = dmtTextViewLW2.getText();
                    }
                    if (Intrinsics.areEqual(text2, getString(R.string.__res_0x7f11766a))) {
                        this.p2++;
                    }
                    if (this.p2 == 2) {
                        Context context = getContext();
                        if (context != null) {
                            C0VLL c0vll = C0VLL.LIZ;
                            C0VB8 c0vb8 = this.T1;
                            if (c0vb8 == null || (mediatorLiveData4 = c0vb8.a) == null || (phoneNumber2 = mediatorLiveData4.getValue()) == null) {
                                phoneNumber2 = new PhoneNumberUtil.PhoneNumber();
                            }
                            C0VB8 c0vb82 = this.T1;
                            if (c0vb82 != null && c0vb82.c) {
                                z2 = true;
                            }
                            ALambdaS850S0100000_19 aLambdaS850S0100000_19 = new ALambdaS850S0100000_19(this, 325);
                            c0vll.getClass();
                            C0VLL.LIZJ(context, this, phoneNumber2, z2, aLambdaS850S0100000_19);
                            return;
                        }
                        return;
                    }
                    WW();
                    return;
                }
                return;
            }
            String str3 = c797610VAm.LIZIZ;
            Bundle arguments = getArguments();
            if (arguments == null) {
                arguments = new Bundle();
            }
            if (str3 == null) {
                return;
            }
            C793650Uy0 c793650Uy0 = new C793650Uy0();
            appendCommonParams(c793650Uy0, MapsKt__MapsKt.hashMapOf(TuplesKt.to("login_method", C0VHK.LIZJ(str3)), TuplesKt.to("platform", C0VHK.LIZJ(str3)), TuplesKt.to("is_intermediate_process", "0")));
            Map<String, String> map = c793650Uy0.LIZ;
            Intrinsics.checkNotNullExpressionValue(map, "builder(...)");
            AccountMobHelper.LJIILIIL(map);
            arguments.putString("platform", str3);
            arguments.putBoolean("open_page_without_animation", false);
            arguments.putInt("next_page_need_to_jump", Step.THIRD_PARTY_LOGIN.getValue());
            notifyResult(arguments, 1);
            return;
        }
        Integer numTW = tW();
        if (numTW != null && numTW.intValue() == 1) {
            if (!this.f8385t) {
                AccountLog.LIZJ("AccountQrSmsLoginContainerFragment", "login button, view not valid");
                return;
            }
            if (!NetworkUtils.isNetworkAvailable(getContext())) {
                C793990UyY.LIZ = "NetworkUnavailable";
                AccountLoginAlogHelper.ALogLoginPart aLogLoginPart = AccountLoginAlogHelper.ALogLoginPart.PHONE_NUMBER_INVALID;
                AccountLoginAlogHelper.ALogLoginMethod aLogLoginMethod = AccountLoginAlogHelper.ALogLoginMethod.DEFAULT;
                AccountLoginAlogHelper.LIZLLL("NetworkUnavailable", aLogLoginPart);
                bX("请检查网络连接后重试");
                return;
            }
            C0VB8 c0vb83 = this.T1;
            if (c0vb83 == null || (mediatorLiveData3 = c0vb83.a) == null || (value2 = mediatorLiveData3.getValue()) == null) {
                return;
            }
            Bundle arguments2 = getArguments();
            if (arguments2 != null) {
                arguments2.putSerializable("phone_number", value2);
            }
            String phoneCountry = String.valueOf(value2.getCountryCode());
            Intrinsics.checkNotNullParameter(phoneCountry, "phoneCountry");
            C793650Uy0 c793650Uy02 = new C793650Uy0();
            appendCommonParams(c793650Uy02, MapsKt__MapsKt.hashMapOf(TuplesKt.to("login_method", "password"), TuplesKt.to("platform", "phone"), TuplesKt.to("phone_country", phoneCountry), TuplesKt.to("is_intermediate_process", "0")));
            Map<String, String> map2 = c793650Uy02.LIZ;
            Intrinsics.checkNotNullExpressionValue(map2, "builder(...)");
            AccountMobHelper.LJIILIIL(map2);
            DuxAccountActionButton duxAccountActionButtonYW = yW();
            if (duxAccountActionButtonYW != null) {
                duxAccountActionButtonYW.setState(AccountActionState.LOADING);
            }
            pW();
            rW();
            AccountPasswordInputView accountPasswordInputViewCW = CW();
            if (accountPasswordInputViewCW == null || (uiStateDiffer2 = accountPasswordInputViewCW.getUiStateDiffer()) == null || (c0vgi = (C0VGI) uiStateDiffer2.LIZ()) == null || (str = c0vgi.LIZIZ) == null) {
                return;
            }
            String strLIZIZ = PhoneNumberUtil.LIZIZ(value2);
            Intrinsics.checkNotNullExpressionValue(strLIZIZ, "formatNumber(...)");
            NetworkHelper.LJIL(this, strLIZIZ, str).doOnComplete(new AActionS583S0100000_19(this, 86)).LJIIL();
            return;
        }
        if (!NetworkUtils.isNetworkAvailable(getContext())) {
            C793990UyY.LIZ = "NetworkUnavailable";
            AccountLoginAlogHelper.ALogLoginPart aLogLoginPart2 = AccountLoginAlogHelper.ALogLoginPart.PHONE_NUMBER_INVALID;
            AccountLoginAlogHelper.ALogLoginMethod aLogLoginMethod2 = AccountLoginAlogHelper.ALogLoginMethod.DEFAULT;
            AccountLoginAlogHelper.LIZLLL("NetworkUnavailable", aLogLoginPart2);
            bX("请检查网络连接后重试");
            return;
        }
        C798360VDj.LIZIZ.LIZIZ();
        C0VB8 c0vb84 = this.T1;
        if (c0vb84 == null || (mediatorLiveData2 = c0vb84.a) == null || (phoneNumber = mediatorLiveData2.getValue()) == null) {
            phoneNumber = new PhoneNumberUtil.PhoneNumber();
        }
        if (!PhoneNumberUtil.LJ(phoneNumber)) {
            C793990UyY.LIZ = "PhoneNumberIsWrong";
            AccountLoginAlogHelper.ALogLoginPart aLogLoginPart3 = AccountLoginAlogHelper.ALogLoginPart.PHONE_NUMBER_INVALID;
            AccountLoginAlogHelper.ALogLoginMethod aLogLoginMethod3 = AccountLoginAlogHelper.ALogLoginMethod.DEFAULT;
            AccountLoginAlogHelper.LIZLLL("phone number invalid", aLogLoginPart3);
            return;
        }
        String enterMethod = getEnterMethod();
        String enterFrom = getEnterFrom();
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        C793650Uy0 c793650Uy03 = new C793650Uy0();
        c793650Uy03.LJFF("enter_method", enterMethod);
        c793650Uy03.LJFF("enter_from", enterFrom);
        c793650Uy03.LJFF("platform", "phone");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("login_choose_platform", c793650Uy03.LIZ, "com.ss.android.ugc.aweme.account.business.qrsms.newqrsms.QrSmsLoginMobHelper", "com.ss.android.ugc.aweme.account.business.qrsms.newqrsms.QrSmsLoginMobHelper", "mobLoginChoosePlatform", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
        DuxAccountActionButton duxAccountActionButtonYW2 = yW();
        if (duxAccountActionButtonYW2 != null) {
            duxAccountActionButtonYW2.setState(AccountActionState.LOADING);
        }
        pW();
        rW();
        C0VB8 c0vb85 = this.T1;
        if (c0vb85 == null || (mediatorLiveData = c0vb85.a) == null || (value = mediatorLiveData.getValue()) == null) {
            return;
        }
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            arguments3.putSerializable("phone_number", value);
        }
        C793650Uy0 c793650Uy04 = new C793650Uy0();
        appendCommonParams(c793650Uy04, MapsKt__MapsKt.hashMapOf(TuplesKt.to("login_method", "phone_sms"), TuplesKt.to("sms_verify_type", LiveAudienceAvatarConfig.DEFAULT), TuplesKt.to("platform", "sms_verification"), TuplesKt.to("is_intermediate_process", "0")));
        Map<String, String> map3 = c793650Uy04.LIZ;
        Intrinsics.checkNotNullExpressionValue(map3, "builder(...)");
        AccountMobHelper.LJIILIIL(map3);
        String strLIZIZ2 = PhoneNumberUtil.LIZIZ(value);
        Intrinsics.checkNotNullExpressionValue(strLIZIZ2, "formatNumber(...)");
        AccountPhoneSmsView accountPhoneSmsViewMW = MW();
        if (accountPhoneSmsViewMW == null || (smsCode = accountPhoneSmsViewMW.getSmsCode()) == null) {
            smsCode = "";
        }
        AccountPrivacyProtocolComponent accountPrivacyProtocolComponentJW = JW();
        if (accountPrivacyProtocolComponentJW != null && (uiStateDiffer = accountPrivacyProtocolComponentJW.getUiStateDiffer()) != null && (c797620VAn = (C797620VAn) uiStateDiffer.LIZ()) != null) {
            z = c797620VAn.LIZ;
        } else {
            z = true;
        }
        NetworkHelper.LJJI(this, strLIZIZ2, smsCode, z, null, null).doOnComplete(new AActionS583S0100000_19(this, 88)).LJIIL();
    }

    public final void aX(int i, View view) {
        if (view != null) {
            view.setVisibility(i);
        }
        oW();
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        AccountPasswordInputView accountPasswordInputViewCW = CW();
        if (accountPasswordInputViewCW != null) {
            accountPasswordInputViewCW.H1(z);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void UV(int i, String message) {
        boolean z;
        Intrinsics.checkNotNullParameter(message, "message");
        if (i == 1467) {
            z = true;
        } else {
            z = false;
        }
        this.x2 = z;
        DuxTextView duxTextViewUW = uW();
        if (duxTextViewUW != null) {
            aX(0, duxTextViewUW);
            duxTextViewUW.setText(message);
            if (Build.VERSION.SDK_INT >= 28) {
                duxTextViewUW.setAccessibilityPaneTitle(message);
            } else {
                duxTextViewUW.announceForAccessibility(message);
            }
        }
        AccountMobHelper.LJIILLIIL(this, new C798140VCn("red_words", "failure", message), false, null);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void startCountDown(int i, int i2) {
        PhoneNumberUtil.PhoneNumber value;
        int currentCountdownTimeAfterDestroy;
        AccountCountDownView countDownView;
        AccountCountDownView countDownView2;
        MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData;
        MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData2;
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        AccountPhoneSmsView accountPhoneSmsViewMW = MW();
        if (accountPhoneSmsViewMW != null) {
            accountPhoneSmsViewMW.setCountdownViewHint(" 秒后重新发送");
        }
        C0VB8 c0vb8 = this.T1;
        PhoneNumberUtil.PhoneNumber value2 = null;
        if (c0vb8 != null && (mediatorLiveData2 = c0vb8.a) != null) {
            value = mediatorLiveData2.getValue();
        } else {
            value = null;
        }
        AccountCountDownView accountCountDownViewLIZ = C0V6G.LIZ(activity, value, true);
        if (accountCountDownViewLIZ != null) {
            AccountPhoneSmsView accountPhoneSmsViewMW2 = MW();
            if (accountPhoneSmsViewMW2 != null) {
                accountPhoneSmsViewMW2.setCountdownView(accountCountDownViewLIZ);
            }
            if (accountCountDownViewLIZ.getCurrentCountdownTimeAfterDestroy() > 0) {
                currentCountdownTimeAfterDestroy = accountCountDownViewLIZ.getCurrentCountdownTimeAfterDestroy();
            } else {
                currentCountdownTimeAfterDestroy = i2;
            }
        } else {
            currentCountdownTimeAfterDestroy = i2;
        }
        if (i2 - currentCountdownTimeAfterDestroy >= i) {
            eX();
        }
        AccountPhoneSmsView accountPhoneSmsViewMW3 = MW();
        if (accountPhoneSmsViewMW3 != null) {
            AccountPhoneSmsView.Q1(accountPhoneSmsViewMW3, activity, this, currentCountdownTimeAfterDestroy, i, null, 16);
        }
        AccountPhoneSmsView accountPhoneSmsViewMW4 = MW();
        if (accountPhoneSmsViewMW4 != null && (countDownView2 = accountPhoneSmsViewMW4.getCountDownView()) != null) {
            C0VB8 c0vb82 = this.T1;
            if (c0vb82 != null && (mediatorLiveData = c0vb82.a) != null) {
                value2 = mediatorLiveData.getValue();
            }
            C0V6G.LIZJ(activity, value2, countDownView2);
        }
        AccountPhoneSmsView accountPhoneSmsViewMW5 = MW();
        if (accountPhoneSmsViewMW5 != null && (countDownView = accountPhoneSmsViewMW5.getCountDownView()) != null) {
            countDownView.setTickCallback(new ALambdaS492S0200000_19(activity, this, 52));
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(final View view, Bundle bundle) {
        String str;
        int i;
        AccountPrivacyProtocolComponent accountPrivacyProtocolComponentIW;
        C1EHZ<C797620VAn> uiStateDiffer;
        AccountPrivacyProtocolComponent accountPrivacyProtocolComponentJW;
        C1EHZ<C797620VAn> uiStateDiffer2;
        Integer num;
        AccountSmsPasswordTabComponent accountSmsPasswordTabComponentOW;
        DuxTextView duxTextView;
        CloseButton closeView;
        ConstraintLayout.LayoutParams layoutParams;
        PhoneNumberUtil.PhoneNumber value;
        int i2;
        MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData;
        AccountCountDownView countDownView;
        AppCompatTextView appCompatTextView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        AppCompatImageView appCompatImageView;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        BackButton backView;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        CloseButton closeView2;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        AccountQrCodeComponent accountQrCodeComponent = (AccountQrCodeComponent) this.T.getValue(this, C3[0]);
        if (accountQrCodeComponent != null) {
            KW().Zk1(this, accountQrCodeComponent, AFLambdaS317S0000000_19.get$arr$(250));
        }
        AccountHeaderView accountHeaderView = this.A;
        if (accountHeaderView != null) {
            accountHeaderView.setInterceptLeftClick(new ALambdaS850S0100000_19(this, 319));
        }
        AccountHeaderView accountHeaderView2 = this.A;
        String str2 = null;
        if (accountHeaderView2 != null && (closeView2 = accountHeaderView2.getCloseView()) != null) {
            closeView2.setPadding(0, 0, 0, 0);
            ViewGroup.LayoutParams layoutParams3 = closeView2.getLayoutParams();
            if (layoutParams3 instanceof ConstraintLayout.LayoutParams) {
                marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3;
                if (marginLayoutParams3 != null) {
                    marginLayoutParams3.setMargins(UnitUtils.dp2px(16.0d), UnitUtils.dp2px(16.0d), UnitUtils.dp2px(16.0d), UnitUtils.dp2px(16.0d));
                    marginLayoutParams3.width = UnitUtils.dp2px(24.0d);
                    marginLayoutParams3.height = UnitUtils.dp2px(24.0d);
                }
            } else {
                marginLayoutParams3 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(closeView2, marginLayoutParams3);
        }
        AccountHeaderView accountHeaderView3 = this.A;
        if (accountHeaderView3 != null && (backView = accountHeaderView3.getBackView()) != null) {
            backView.setPadding(0, 0, 0, 0);
            ViewGroup.LayoutParams layoutParams4 = backView.getLayoutParams();
            if (layoutParams4 instanceof ConstraintLayout.LayoutParams) {
                marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams4;
                if (marginLayoutParams2 != null) {
                    marginLayoutParams2.setMargins(UnitUtils.dp2px(16.0d), UnitUtils.dp2px(16.0d), 0, 0);
                    marginLayoutParams2.width = UnitUtils.dp2px(24.0d);
                    marginLayoutParams2.height = UnitUtils.dp2px(24.0d);
                }
            } else {
                marginLayoutParams2 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(backView, marginLayoutParams2);
        }
        if (StringUtilsKt.isNonNullOrEmpty(FV()) && !StringsKt__StringsJVMKt.equals("default", FV(), true) && fW()) {
            DmtTextView dmtTextViewAW = AW();
            if (dmtTextViewAW != null) {
                layoutParams2 = dmtTextViewAW.getLayoutParams();
            } else {
                layoutParams2 = null;
            }
            if (layoutParams2 instanceof ConstraintLayout.LayoutParams) {
                marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
                if (marginLayoutParams != null) {
                    marginLayoutParams.topMargin = UnitUtils.dp2px(50.0d);
                }
            } else {
                marginLayoutParams = null;
            }
            DmtTextView dmtTextViewAW2 = AW();
            if (dmtTextViewAW2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextViewAW2, marginLayoutParams);
            }
        }
        if (fW()) {
            DmtTextView dmtTextViewAW3 = AW();
            if (dmtTextViewAW3 != null) {
                dmtTextViewAW3.setText(C0VJ6.LIZ(getArguments()));
            }
        } else if (!BV().LIZ()) {
            NV(AW(), null);
        }
        AccountPhoneNumberInputView accountPhoneNumberInputViewGW = GW();
        if (accountPhoneNumberInputViewGW != null) {
            accountPhoneNumberInputViewGW.setClearClickListener(new ACListenerS40S0100000_2(this, 1319));
            accountPhoneNumberInputViewGW.setOnPhoneNumberChangedListener(new InterfaceC799170VGm() { // from class: X.0V9O
                @Override // X.InterfaceC799170VGm
                public final void onDelete() {
                    AccountMobHelper.LJIIIIZZ(this.LIZ, "keyboard");
                }
            });
        }
        C0VB8 c0vb8 = this.T1;
        if (c0vb8 != null) {
            c0vb8.Zk1();
        }
        AccountPhoneNumberInputView accountPhoneNumberInputViewGW2 = GW();
        if (accountPhoneNumberInputViewGW2 != null && (appCompatImageView = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(accountPhoneNumberInputViewGW2, R.id.s_k_res_0x7f0a7f0d)) != null) {
            appCompatImageView.setImageResource(R.drawable.__res_0x7f08078a);
            IMExtKt.setHeight(appCompatImageView, UnitUtils.dp2px(5.5d));
        }
        AccountPhoneNumberInputView accountPhoneNumberInputViewGW3 = GW();
        if (accountPhoneNumberInputViewGW3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(accountPhoneNumberInputViewGW3, R.id.s_d_res_0x7f0a7f06)) != null) {
            IndicatorExternalsKt.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, UnitUtils.dp2px(44.0d));
            IMExtKt.setHeight(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, UnitUtils.dp2px(44.0d));
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding(UnitUtils.dp2px(14.0d), UnitUtils.dp2px(14.0d), UnitUtils.dp2px(14.0d), UnitUtils.dp2px(14.0d));
        }
        DmtEditText dmtEditTextFW = FW();
        if (dmtEditTextFW != null) {
            dmtEditTextFW.setTextSize(1, 15.0f);
        }
        AccountPhoneNumberInputView accountPhoneNumberInputViewGW4 = GW();
        if (accountPhoneNumberInputViewGW4 != null && (appCompatTextView = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(accountPhoneNumberInputViewGW4, R.id.e_m_res_0x7f0a262b)) != null) {
            appCompatTextView.setTextSize(1, 15.0f);
        }
        DuxTextView duxTextViewVW = vW();
        if (duxTextViewVW != null) {
            C0VA9.LIZIZ(duxTextViewVW);
        }
        View viewHW = HW();
        if (viewHW != null) {
            TimonTransmit.android_view_View_post(viewHW, new Runnable() { // from class: X.0VAk
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AccountPasswordInputView accountPasswordInputViewCW;
                    View viewHW2 = this.a.HW();
                    if (viewHW2 != null && (accountPasswordInputViewCW = this.a.CW()) != null) {
                        accountPasswordInputViewCW.I1(viewHW2.getLeft());
                    }
                }
            });
        }
        DuxFormEditText duxFormEditTextEW = EW();
        if (duxFormEditTextEW != null) {
            duxFormEditTextEW.setTextSize(1, 15.0f);
        }
        AccountPrivacyProtocolComponent accountPrivacyProtocolComponentJW2 = JW();
        if (accountPrivacyProtocolComponentJW2 != null) {
            accountPrivacyProtocolComponentJW2.b.setPadding(UnitUtils.dp2px(20.0d), UnitUtils.dp2px(8.5d), UnitUtils.dp2px(20.0d), UnitUtils.dp2px(8.5d));
        }
        AccountPrivacyProtocolComponent accountPrivacyProtocolComponentIW2 = IW();
        if (accountPrivacyProtocolComponentIW2 != null) {
            accountPrivacyProtocolComponentIW2.b.setPadding(UnitUtils.dp2px(20.0d), UnitUtils.dp2px(8.5d), UnitUtils.dp2px(20.0d), UnitUtils.dp2px(8.5d));
        }
        AccountPrivacyProtocolComponent accountPrivacyProtocolComponentJW3 = JW();
        if (accountPrivacyProtocolComponentJW3 != null) {
            accountPrivacyProtocolComponentJW3.E1();
        }
        AccountPrivacyProtocolComponent accountPrivacyProtocolComponentIW3 = IW();
        if (accountPrivacyProtocolComponentIW3 != null) {
            accountPrivacyProtocolComponentIW3.E1();
        }
        AccountPhoneSmsView accountPhoneSmsViewMW = MW();
        if (accountPhoneSmsViewMW != null && (countDownView = accountPhoneSmsViewMW.getCountDownView()) != null) {
            countDownView.setCountDownTextDipSize(13.0f);
        }
        this.p2 = 0;
        if (this.o3 != null) {
            FragmentActivity activity = getActivity();
            C0VB8 c0vb82 = this.T1;
            if (c0vb82 != null && (mediatorLiveData = c0vb82.a) != null) {
                value = mediatorLiveData.getValue();
            } else {
                value = null;
            }
            if (C0V6G.LIZ(activity, value, true) != null) {
                C797560VAh c797560VAh = this.o3;
                if (c797560VAh != null && c797560VAh.LIZLLL) {
                    i2 = 0;
                } else {
                    i2 = this.g2;
                }
                startCountDown(60, i2);
            }
        }
        AccountOtherLoginSectionView accountOtherLoginSectionViewBW = BW();
        if (accountOtherLoginSectionViewBW != null) {
            int iDp2px = UnitUtils.dp2px(31.0d);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(accountOtherLoginSectionViewBW, R.id.ssa);
            if (!AccountLoginOtherViewOptExperiment.LIZ()) {
                ViewGroup.LayoutParams layoutParams5 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
                if ((layoutParams5 instanceof ConstraintLayout.LayoutParams) && (layoutParams = (ConstraintLayout.LayoutParams) layoutParams5) != null) {
                    layoutParams.setMarginStart(iDp2px);
                    layoutParams.goneStartMargin = iDp2px;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, layoutParams);
                }
            }
        }
        oW();
        DuxAccountActionButton duxAccountActionButtonYW = yW();
        if (duxAccountActionButtonYW != null) {
            DuxAccountActionButton.LJFF(duxAccountActionButtonYW, Integer.valueOf(R.string.__res_0x7f110894), null, Integer.valueOf(R.string.__res_0x7f110894), 2);
        }
        DuxAccountActionButton duxAccountActionButtonYW2 = yW();
        if (duxAccountActionButtonYW2 != null) {
            duxAccountActionButtonYW2.setButtonRadius(UnitUtils.dp2px(12.0d));
        }
        DmtEditText dmtEditTextNW = NW();
        if (dmtEditTextNW != null) {
            dmtEditTextNW.setTextSize(1, 15.0f);
        }
        AccountPhoneSmsView accountPhoneSmsViewMW2 = MW();
        if (accountPhoneSmsViewMW2 != null) {
            accountPhoneSmsViewMW2.setActionClickListener(new ACListenerS56S0100000_19(this, 27));
        }
        DuxAccountActionButton duxAccountActionButtonYW3 = yW();
        if (duxAccountActionButtonYW3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxAccountActionButtonYW3, new ACListenerS40S0100000_2(this, 1318));
        }
        AccountVoiceCodeView accountVoiceCodeViewWW = wW();
        if (accountVoiceCodeViewWW != null) {
            accountVoiceCodeViewWW.b = new AccountQrSmsLoginContainerFragment$initListeners$3(this);
            accountVoiceCodeViewWW.c = null;
        }
        DuxTextView duxTextViewVW2 = vW();
        if (duxTextViewVW2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextViewVW2, new ACListenerS43S0100000_6(this, 402));
        }
        if (fW() && IPadCommonServiceDelegate.INSTANCE.isPad()) {
            LoginGuideThemeUiManager loginGuideThemeUiManager = LoginGuideThemeUiManager.LIZ;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d0e);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u_x_res_0x7f0a8ba0);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
            SmartImageView smartImageView = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u_w_res_0x7f0a8b9f);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
            SmartImageView smartImageView2 = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
            AccountHeaderView accountHeaderView4 = this.A;
            if (accountHeaderView4 != null) {
                closeView = accountHeaderView4.getCloseView();
            } else {
                closeView = null;
            }
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u_y_res_0x7f0a8ba1);
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e88);
            DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ynf);
            Bundle arguments = getArguments();
            if (arguments == null) {
                arguments = new Bundle();
            }
            loginGuideThemeUiManager.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, smartImageView, smartImageView2, closeView, textView, textView2, duxAccountActionButton, arguments, false, this.A);
        }
        C797560VAh c797560VAh2 = this.o3;
        if (c797560VAh2 != null && (num = c797560VAh2.LIZ) != null && num.intValue() == 1 && (accountSmsPasswordTabComponentOW = OW()) != null && (duxTextView = accountSmsPasswordTabComponentOW.a) != null) {
            duxTextView.performClick();
        }
        C797560VAh c797560VAh3 = this.o3;
        if (c797560VAh3 != null && c797560VAh3.LIZIZ && (accountPrivacyProtocolComponentJW = JW()) != null && (uiStateDiffer2 = accountPrivacyProtocolComponentJW.getUiStateDiffer()) != null) {
            uiStateDiffer2.LIZLLL(AFLambdaS377S0000000_19.get$arr$(226));
        }
        C797560VAh c797560VAh4 = this.o3;
        if (c797560VAh4 != null && c797560VAh4.LIZJ && (accountPrivacyProtocolComponentIW = IW()) != null && (uiStateDiffer = accountPrivacyProtocolComponentIW.getUiStateDiffer()) != null) {
            uiStateDiffer.LIZLLL(AFLambdaS377S0000000_19.get$arr$(227));
        }
        C797560VAh c797560VAh5 = this.o3;
        if (c797560VAh5 != null) {
            if (c797560VAh5.LJ > 0) {
                if (c797560VAh5 != null) {
                    i = c797560VAh5.LJ;
                } else {
                    i = 0;
                }
                this.p2 = i;
            }
            if (c797560VAh5 != null && (str = c797560VAh5.LJFF) != null && str.length() > 0) {
                C797560VAh c797560VAh6 = this.o3;
                if (c797560VAh6 != null) {
                    str2 = c797560VAh6.LJFF;
                }
                DuxTextView duxTextViewUW = uW();
                if (duxTextViewUW != null) {
                    aX(0, duxTextViewUW);
                    duxTextViewUW.setText(str2);
                    if (Build.VERSION.SDK_INT >= 28) {
                        duxTextViewUW.setAccessibilityPaneTitle(str2);
                    } else {
                        duxTextViewUW.announceForAccessibility(str2);
                    }
                }
            }
        }
        C797560VAh c797560VAh7 = this.o3;
        if (c797560VAh7 != null && c797560VAh7.LJI) {
            eX();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnDrawListener(view.getViewTreeObserver(), new ViewTreeObserver.OnDrawListener() { // from class: X.0VBN
            @Override // android.view.ViewTreeObserver.OnDrawListener
            public final void onDraw() {
                AccountQrSmsLoginContainerFragment fragment = this.a;
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                C798300VDd c798300VDd = C798360VDj.LIZ;
                c798300VDd.LJFF();
                C793650Uy0 c793650Uy0 = new C793650Uy0();
                Intrinsics.checkNotNull(c793650Uy0);
                fragment.appendCommonParams(c793650Uy0, MapsKt__MapsKt.hashMapOf(TuplesKt.to("login_suggest_method", fragment.getSuggestMethod()), TuplesKt.to("phone_sms_show", ProfileManager.VERSION)));
                c798300VDd.LJ("phone_sms", c793650Uy0);
                final View view2 = view;
                TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: X.0VBV
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnDrawListener(view2.getViewTreeObserver(), this);
                    }
                });
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final boolean onInterceptError(int i, String errorMsg, Scene scene, Step step, JSONObject extra) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(extra, "extra");
        if (!isRemoving() && !isDetached()) {
            return KW().cl1(i, errorMsg, scene, step, extra);
        }
        return true;
    }
}
