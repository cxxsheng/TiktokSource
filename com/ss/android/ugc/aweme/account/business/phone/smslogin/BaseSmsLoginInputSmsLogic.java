package com.ss.android.ugc.aweme.account.business.phone.smslogin;

import X.C0V00;
import X.C0V1H;
import X.C0V6E;
import X.C0V6G;
import X.C0V8G;
import X.C0VA9;
import X.C0VB7;
import X.C0VB8;
import X.C0VEN;
import X.C0VGF;
import X.C0X1W;
import X.C563570Lwm;
import X.C564520LyJ;
import X.C676670QZi;
import X.C793650Uy0;
import X.C793730Uy8;
import X.C798140VCn;
import X.C798560VEd;
import X.C799930VJk;
import X.C819340VyL;
import X.HandlerC789710Ure;
import X.InterfaceC798150VCo;
import Y.AActionS583S0100000_19;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS56S0100000_19;
import Y.AConsumerS106S0100000_19;
import Y.AContinuationS668S0100000_19;
import Y.ADListenerS696S0100000_2;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.ViewModelProviders;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.infopanel.DuxInfoPanelView;
import com.bytedance.dux.infopanel.action.DuxInfoPanelDoubleBtnActionView;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.panel.header.BasicPanelDefaultHeader;
import com.bytedance.dux.toast.DuxToastCenterLocation;
import com.bytedance.dux.toast.DuxToastContent;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.AccountSpannableFactory;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.network.NetworkHelper;
import com.ss.android.ugc.aweme.account.business.network.transformer.SendCodeBySecUidOrTokenTransformer;
import com.ss.android.ugc.aweme.account.business.phone.smslogin.BaseSmsLoginInputSmsLogic;
import com.ss.android.ugc.aweme.account.business.ui.AccountCountDownView;
import com.ss.android.ugc.aweme.account.business.ui.AccountHeaderView;
import com.ss.android.ugc.aweme.account.business.ui.AccountPhoneSmsView;
import com.ss.android.ugc.aweme.account.business.ui.AccountPrivacyView;
import com.ss.android.ugc.aweme.account.business.ui.AccountVoiceCodeView;
import com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton;
import com.ss.android.ugc.aweme.account.experiment.AccountLoginLimitLargeFontExp;
import com.ss.android.ugc.aweme.account.experiment.SmsLoginOpt;
import com.ss.android.ugc.aweme.account.network.AccountApiInModule;
import com.ss.android.ugc.aweme.account.ui.dialog.DmtLoadingDialog;
import com.ss.android.ugc.aweme.account.utils.AccountMobHelper;
import com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import io.reactivex.Maybe;
import io.reactivex.functions.Predicate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.ALambdaS492S0200000_19;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes13.dex */
public abstract class BaseSmsLoginInputSmsLogic extends BaseAccountFlowFragment implements InterfaceC798150VCo, C0VB7 {
    public int H0;
    public C0V6E L0;
    public ViewGroup M;
    public AccountPhoneSmsView N;

    /* renamed from: O, reason: collision with root package name */
    public EditText f8429O;
    public int P;
    public C0V6E P0;
    public TextView Q;
    public C0VB8 R;
    public DmtLoadingDialog T;
    public boolean V;
    public final long V0;
    public final HandlerC789710Ure<Object> W;

    /* renamed from: X, reason: collision with root package name */
    public final Lazy f8430X;

    /* renamed from: Y, reason: collision with root package name */
    public String f8431Y;
    public SendCodeBySecUidOrTokenTransformer.Params Z;
    public Map<Integer, View> L = new LinkedHashMap();
    public boolean S = true;
    public final List<Integer> U = new ArrayList();

    public boolean cW() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getSuggestMethod() {
        return "phone_sms";
    }

    @Override // X.InterfaceC798150VCo
    public final boolean lb() {
        return false;
    }

    /* renamed from: com.ss.android.ugc.aweme.account.business.phone.smslogin.BaseSmsLoginInputSmsLogic$onViewCreated$5, reason: invalid class name */
    /* loaded from: classes23.dex */
    public /* synthetic */ class AnonymousClass5 extends FunctionReferenceImpl implements Function0<Unit> {
        public AnonymousClass5(Object obj) {
            super(0, obj, BaseSmsLoginInputSmsLogic.class, "handleSendVoiceCode", "handleSendVoiceCode()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX WARN: Type inference failed for: r1v8, types: [T, androidx.fragment.app.DialogFragment, com.bytedance.dux.panel.DuxBasicPanel] */
        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            PhoneNumberUtil.PhoneNumber phoneNumber;
            MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData;
            BaseSmsLoginInputSmsLogic baseSmsLoginInputSmsLogic = (BaseSmsLoginInputSmsLogic) this.receiver;
            if (baseSmsLoginInputSmsLogic.cW()) {
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                DuxBasicPanel.Builder builder = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
                Context contextRequireContext = baseSmsLoginInputSmsLogic.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                DuxInfoPanelView duxInfoPanelView = new DuxInfoPanelView(contextRequireContext, 0);
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(duxInfoPanelView, R.id.tv_desc);
                if (textView != null) {
                    textView.setGravity(8388611);
                }
                Context contextRequireContext2 = baseSmsLoginInputSmsLogic.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                DuxInfoPanelDoubleBtnActionView duxInfoPanelDoubleBtnActionView = new DuxInfoPanelDoubleBtnActionView(contextRequireContext2, DuxInfoPanelDoubleBtnActionView.Style.PRIMARY_SECONDARY, true, 4);
                ACListenerS16S0200000_2 aCListenerS16S0200000_2 = new ACListenerS16S0200000_2(baseSmsLoginInputSmsLogic, objectRef, 267);
                ACListenerS16S0200000_2 aCListenerS16S0200000_22 = new ACListenerS16S0200000_2(baseSmsLoginInputSmsLogic, objectRef, 268);
                duxInfoPanelDoubleBtnActionView.configLeftBtn("取消", aCListenerS16S0200000_2);
                duxInfoPanelDoubleBtnActionView.configRightBtn("发送语音验证码", aCListenerS16S0200000_22);
                DuxButton duxButton = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(duxInfoPanelDoubleBtnActionView, R.id.cl__res_0x7f0a157d);
                if (duxButton != null) {
                    C0VEN.LIZIZ.LJFF(duxButton, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(duxInfoPanelDoubleBtnActionView.getContext().getResources(), R.color.TextReverse));
                }
                duxInfoPanelView.setBottomActionView(duxInfoPanelDoubleBtnActionView, true);
                duxInfoPanelView.setTitle("收不到验证码");
                FragmentActivity activity = baseSmsLoginInputSmsLogic.getActivity();
                if (activity != null) {
                    C0VB8 c0vb8 = baseSmsLoginInputSmsLogic.R;
                    if (c0vb8 == null || (mediatorLiveData = c0vb8.a) == null || (phoneNumber = mediatorLiveData.getValue()) == null) {
                        phoneNumber = new PhoneNumberUtil.PhoneNumber();
                    }
                    CharSequence charSequenceAW = baseSmsLoginInputSmsLogic.aW("", activity, phoneNumber, false);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) "1.确认手机号 ");
                    spannableStringBuilder.append(charSequenceAW);
                    spannableStringBuilder.append((CharSequence) " 是否填写正确\n2.检查短信是否被安全软件拦截\n3.使用语音验证码");
                    duxInfoPanelView.setDesc(spannableStringBuilder);
                }
                builder.content(duxInfoPanelView);
                builder.LJIILL = true;
                builder.LJJIIZ = new ACListenerS16S0200000_2(baseSmsLoginInputSmsLogic, objectRef, 269);
                Context contextRequireContext3 = baseSmsLoginInputSmsLogic.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
                builder.header(new BasicPanelDefaultHeader(contextRequireContext3, new ACListenerS16S0200000_2(baseSmsLoginInputSmsLogic, objectRef, 270), null, false, false, 28, null));
                builder.allowHeaderFloating(true);
                ADListenerS696S0100000_2 aDListenerS696S0100000_2 = new ADListenerS696S0100000_2(baseSmsLoginInputSmsLogic, 4);
                builder.getClass();
                builder.LJIIJJI = aDListenerS696S0100000_2;
                ?? Build = builder.build();
                objectRef.element = Build;
                if (Build != 0) {
                    Build.show(baseSmsLoginInputSmsLogic.getChildFragmentManager(), "");
                }
                EditText editText = baseSmsLoginInputSmsLogic.f8429O;
                if (editText != null) {
                    editText.clearFocus();
                }
                AccountMobHelper.LJIILLIIL(baseSmsLoginInputSmsLogic, new C798140VCn("window", "submit", "收不到验证码"), baseSmsLoginInputSmsLogic.dW(), null);
                return;
            }
            baseSmsLoginInputSmsLogic.gW(false);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public void _$_clearFindViewByIdCache() {
        this.L.clear();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final boolean onBackPressed() {
        if (this.V) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String VV() {
        return String.valueOf(Step.PHONE_SMS_INPUT_SMS.getValue());
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        KeyboardUtils.dismissKeyboard(_$_findCachedViewById(R.id.ym9));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        AccountPhoneSmsView accountPhoneSmsView = this.N;
        if (accountPhoneSmsView != null) {
            accountPhoneSmsView.setOnSmsCodeWatcher(new C0VGF() { // from class: X.0V6m
                @Override // X.C0VGF
                public final void LIZ(String str) {
                    boolean z;
                    BaseSmsLoginInputSmsLogic baseSmsLoginInputSmsLogic = this.LIZ;
                    Intrinsics.checkNotNull(str);
                    C796700V6z.LIZIZ(baseSmsLoginInputSmsLogic, str);
                    DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) this.LIZ._$_findCachedViewById(R.id.login);
                    if (str.length() == 4) {
                        z = true;
                    } else {
                        z = false;
                    }
                    duxAccountActionButton.setEnabled(z);
                    TextView textView = this.LIZ.Q;
                    if (textView != null) {
                        textView.setVisibility(8);
                    }
                    if (str.length() == 4) {
                        this.LIZ._$_findCachedViewById(R.id.login).performClick();
                    }
                }
            });
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        AccountPhoneSmsView accountPhoneSmsView = this.N;
        if (accountPhoneSmsView != null) {
            accountPhoneSmsView.setOnSmsCodeWatcher(null);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final Function0<Unit> zV() {
        return AFLambdaS317S0000000_19.get$arr$(235);
    }

    public final boolean dW() {
        if (this.f8431Y != null && this.Z != null && this.k.getValue() == Step.INTEGRATED_LOGIN) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        ViewGroup viewGroup;
        super.onResume();
        if (C0V8G.LIZIZ(this) && (viewGroup = this.M) != null) {
            TimonTransmit.android_view_View_postDelayed(viewGroup, new Runnable() { // from class: X.0V6o
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    View view_$_findCachedViewById;
                    BaseSmsLoginInputSmsLogic baseSmsLoginInputSmsLogic = this.a;
                    if (baseSmsLoginInputSmsLogic.f8385t && baseSmsLoginInputSmsLogic.isResumed() && (view_$_findCachedViewById = this.a._$_findCachedViewById(R.id.ym9)) != null) {
                        view_$_findCachedViewById.requestFocus();
                        KeyboardUtils.openKeyboardImplicit(view_$_findCachedViewById);
                    }
                }
            }, this.V0);
        }
    }

    public final void eW() {
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF("enter_method", getEnterMethod());
        c793650Uy0.LJFF("enter_from", getEnterFrom());
        c793650Uy0.LJFF("platform", "phone");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("login_choose_platform", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.phone.smslogin.BaseSmsLoginInputSmsLogic", "com.ss.android.ugc.aweme.account.business.phone.smslogin.BaseSmsLoginInputSmsLogic", "mobLoginChoosePlatform", "()V", "0");
    }

    public final void lW() {
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.jx__res_0x7f0a439d);
        if (view_$_findCachedViewById != null && view_$_findCachedViewById.getVisibility() == 0) {
            return;
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.jx__res_0x7f0a439d);
        if (view_$_findCachedViewById2 != null) {
            view_$_findCachedViewById2.setVisibility(0);
        }
        View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.jx__res_0x7f0a439d);
        if (view_$_findCachedViewById3 != null) {
            view_$_findCachedViewById3.startAnimation(C819340VyL.LIZ());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        AccountCountDownView countDownView;
        super.onDestroy();
        AccountPhoneSmsView accountPhoneSmsView = this.N;
        if (accountPhoneSmsView != null && (countDownView = accountPhoneSmsView.getCountDownView()) != null) {
            countDownView.setTickCallback(null);
        }
        C0V6E c0v6e = this.L0;
        if (c0v6e != null) {
            getLifecycle().removeObserver(c0v6e);
        }
        C0V6E c0v6e2 = this.P0;
        if (c0v6e2 != null) {
            getLifecycle().removeObserver(c0v6e2);
        }
        AccountPhoneSmsView accountPhoneSmsView2 = this.N;
        if (accountPhoneSmsView2 != null) {
            accountPhoneSmsView2.H1();
        }
        if (SmsLoginOpt.LIZ()) {
            ((ArrayList) C0V1H.LIZ).remove(this);
        }
    }

    public BaseSmsLoginInputSmsLogic() {
        HandlerC789710Ure<Object> handlerC789710Ure = new HandlerC789710Ure<>(this, null, new ALambdaS903S0100000_19(this, 260));
        QmiHandler.setName2(handlerC789710Ure, "BaseSmsLoginInputSmsLogic_<init>_viewHandler");
        this.W = handlerC789710Ure;
        this.f8430X = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(236));
        this.H0 = AccountCountDownView.n;
        this.V0 = 600L;
    }

    public final void checkPhoneNumberState() {
        C0VB8 c0vb8;
        MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData;
        PhoneNumberUtil.PhoneNumber value;
        PhoneNumberUtil.PhoneNumber value2;
        MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData2;
        if (this.L0 != null && this.P0 != null && !SmsLoginOpt.LIZ() && (c0vb8 = this.R) != null && (mediatorLiveData = c0vb8.a) != null && (value = mediatorLiveData.getValue()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Checking phone state (");
            C0VB8 c0vb82 = this.R;
            if (c0vb82 != null && (mediatorLiveData2 = c0vb82.a) != null) {
                value2 = mediatorLiveData2.getValue();
            } else {
                value2 = null;
            }
            sb.append(PhoneNumberUtil.LIZIZ(value2));
            sb.append(')');
            StringBuilderCache.release(sb);
            AccountApiInModule.LIZ(PhoneNumberUtil.LIZIZ(value)).continueWith(new AContinuationS668S0100000_19(this, 10), Task.UI_THREAD_EXECUTOR);
        }
    }

    public final void hW() {
        MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData;
        PhoneNumberUtil.PhoneNumber value;
        boolean zL1;
        if (dW()) {
            C0X1W.LIZJ(this.T);
            refreshClickableViews(2);
            SendCodeBySecUidOrTokenTransformer.Params params = this.Z;
            if (params != null) {
                Maybe maybeDoOnSuccess = NetworkHelper.LJJIIZ(this, params).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(this, 256), 73));
                final ALambdaS903S0100000_19 aLambdaS903S0100000_19 = new ALambdaS903S0100000_19(this, 257);
                maybeDoOnSuccess.LJIIJ(new Predicate(aLambdaS903S0100000_19) { // from class: X.0V6p
                    public final /* synthetic */ Function1 a;

                    {
                        Intrinsics.checkNotNullParameter(aLambdaS903S0100000_19, "function");
                        this.a = aLambdaS903S0100000_19;
                    }

                    @Override // io.reactivex.functions.Predicate
                    public final /* synthetic */ boolean test(Object obj) {
                        return ((Boolean) this.a.invoke(obj)).booleanValue();
                    }
                }).doFinally(new AActionS583S0100000_19(this, 68)).LJIIL();
                return;
            }
            return;
        }
        C0VB8 c0vb8 = this.R;
        if (c0vb8 != null && (mediatorLiveData = c0vb8.a) != null && (value = mediatorLiveData.getValue()) != null) {
            C0X1W.LIZJ(this.T);
            Bundle arguments = getArguments();
            if (arguments != null) {
                arguments.putSerializable("phone_number", value);
            }
            refreshClickableViews(2);
            String strLIZIZ = PhoneNumberUtil.LIZIZ(value);
            Intrinsics.checkNotNullExpressionValue(strLIZIZ, "formatNumber(...)");
            Scene scene = Scene.LOGIN;
            Step step = Step.PHONE_SMS_LOGIN;
            AccountPhoneSmsView accountPhoneSmsView = this.N;
            if (accountPhoneSmsView != null) {
                zL1 = accountPhoneSmsView.L1();
            } else {
                zL1 = false;
            }
            NetworkHelper.LJJIIJZLJL(this, strLIZIZ, scene, step, null, null, 0, zL1, null, null, null, false, null, null, null, null, 65392).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(this, 258), 73)).doFinally(new AActionS583S0100000_19(this, 69)).LJIIL();
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final boolean onInterceptError(JSONObject extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        refreshClickableViews(0);
        return false;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public View _$_findCachedViewById(int i) {
        if (this.L == null) {
            this.L = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.L.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.L.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public void initView(View root) {
        Intrinsics.checkNotNullParameter(root, "root");
        this.M = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.root_view);
        this.N = (AccountPhoneSmsView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.yna);
        this.Q = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.hv7);
        this.f8429O = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.ym9);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void showErrorToast(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        refreshClickableViews(0);
        TextView textView = this.Q;
        if (textView != null) {
            textView.setVisibility(0);
        }
        TextView textView2 = this.Q;
        if (textView2 != null) {
            textView2.setText(message);
        }
        TextView textView3 = this.Q;
        if (textView3 != null) {
            C0VA9.LIZ(textView3, message);
        }
        AccountMobHelper.LJIILLIIL(this, new C798140VCn("red_words", "failure", message), dW(), null);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void uV(C793650Uy0 builder) {
        String string;
        Intrinsics.checkNotNullParameter(builder, "builder");
        if (dW()) {
            builder.LIZLLL("is_auto_send_sms", ProfileManager.VERSION);
            Bundle arguments = getArguments();
            if (arguments != null && (string = arguments.getString("account_source")) != null) {
                builder.LIZLLL("account_source", string);
            }
        }
    }

    public static void fW(BaseSmsLoginInputSmsLogic baseSmsLoginInputSmsLogic) {
        baseSmsLoginInputSmsLogic.getClass();
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        baseSmsLoginInputSmsLogic.appendCommonParams(c793650Uy0, MapsKt__MapsKt.hashMapOf(TuplesKt.to("login_method", "phone_sms"), TuplesKt.to("sms_verify_type", LiveAudienceAvatarConfig.DEFAULT), TuplesKt.to("platform", "sms_verification"), TuplesKt.to("is_intermediate_process", "0")));
        Map<String, String> map = c793650Uy0.LIZ;
        Intrinsics.checkNotNullExpressionValue(map, "builder(...)");
        AccountMobHelper.LJIILIIL(map);
    }

    public final void gW(boolean z) {
        MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData;
        PhoneNumberUtil.PhoneNumber value;
        AccountPhoneSmsView accountPhoneSmsView = this.N;
        if ((accountPhoneSmsView != null && accountPhoneSmsView.E1()) || this.S) {
            if (dW()) {
                refreshClickableViews(2);
                SendCodeBySecUidOrTokenTransformer.Params params = this.Z;
                if (params != null) {
                    jW(null, z, C793730Uy8.LIZ(params));
                    return;
                }
                return;
            }
            AccountMobHelper.LJIJ(this, "24", "user_click", "voice", null);
            this.S = false;
            C0VB8 c0vb8 = this.R;
            if (c0vb8 != null && (mediatorLiveData = c0vb8.a) != null && (value = mediatorLiveData.getValue()) != null) {
                Bundle arguments = getArguments();
                if (arguments != null) {
                    arguments.putSerializable("phone_number", value);
                }
                jW(value, z, null);
                return;
            }
            return;
        }
        String string = getString(R.string.__res_0x7f11b7ee);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        FragmentActivity activity = getActivity();
        if (activity != null) {
            DuxToastV2.INSTANCE.LJFF(activity, new DuxToastContent.DuxToastTextContent(string), null, new DuxToastCenterLocation(0, 0), 3000, false, false, false);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int i;
        super.onCreate(bundle);
        this.L0 = new C0V6E();
        this.P0 = new C0V6E();
        Lifecycle lifecycle = getLifecycle();
        C0V6E c0v6e = this.L0;
        Intrinsics.checkNotNull(c0v6e);
        lifecycle.addObserver(c0v6e);
        Lifecycle lifecycle2 = getLifecycle();
        C0V6E c0v6e2 = this.P0;
        Intrinsics.checkNotNull(c0v6e2);
        lifecycle2.addObserver(c0v6e2);
        Bundle arguments = getArguments();
        if (arguments != null) {
            i = arguments.getInt("countdown_interval", AccountCountDownView.n);
        } else {
            i = AccountCountDownView.n;
        }
        this.H0 = i;
        if (SmsLoginOpt.LIZ()) {
            ((ArrayList) C0V1H.LIZ).add(this);
        }
    }

    public final void refreshClickableViews(int i) {
        DmtLoadingDialog dmtLoadingDialog;
        if (i != 1) {
            if (i != 2) {
                HandlerC789710Ure<Object> handlerC789710Ure = this.W;
                if (!handlerC789710Ure.s) {
                    QmiHandler.removeCallbacksAndMessages2(handlerC789710Ure, null);
                }
                this.V = false;
                DmtLoadingDialog dmtLoadingDialog2 = this.T;
                if (dmtLoadingDialog2 != null && dmtLoadingDialog2.isShowing() && (dmtLoadingDialog = this.T) != null) {
                    dmtLoadingDialog.setCancelable(true);
                }
                C676670QZi.LIZIZ(this.M, this.U, true);
                return;
            }
            this.W.LJII(PageSessionHandleDelay.DEFAULT);
            this.V = false;
            return;
        }
        this.W.LJII(PageSessionHandleDelay.DEFAULT);
        this.V = true;
        C676670QZi.LIZIZ(this.M, this.U, false);
    }

    @Override // X.C0VB7
    public final void onReceiveLongConnectionMessage(String str) {
        Long lValueOf;
        String str2 = str;
        try {
            String str3 = "";
            if (str2 == null) {
                str2 = "";
            }
            JSONObject jSONObject = new JSONObject(str2);
            if (!Intrinsics.areEqual(jSONObject.optString("frontier_scene", ""), "sms_login")) {
                return;
            }
            String strOptString = jSONObject.optString("log_id", "");
            Intrinsics.checkNotNull(strOptString);
            String strLIZ = C0V1H.LIZ(strOptString);
            String strOptString2 = jSONObject.optString("message", "");
            FragmentActivity activity = getActivity();
            String strValueOf = str3;
            if (activity != null) {
                String str4 = this.f8431Y;
                strValueOf = str4;
                if (str4 == null) {
                    PhoneNumberUtil.PhoneNumber value = ((C0VB8) ViewModelProviders.of(activity).get(C0VB8.class)).a.getValue();
                    if (value != null) {
                        lValueOf = Long.valueOf(value.getNationalNumber());
                    } else {
                        lValueOf = null;
                    }
                    strValueOf = String.valueOf(lValueOf);
                }
            }
            if (StringsKt__StringsJVMKt.startsWith$default(strLIZ, "+", false, 2, null)) {
                strLIZ = (String) StringsKt__StringsKt.split$default((CharSequence) strLIZ, new String[]{" "}, false, 0, 6, (Object) null).get(1);
            }
            boolean zStartsWith$default = StringsKt__StringsJVMKt.startsWith$default(strValueOf, "+", false, 2, null);
            Object obj = strValueOf;
            if (zStartsWith$default) {
                obj = StringsKt__StringsKt.split$default((CharSequence) strValueOf, new String[]{" "}, false, 0, 6, (Object) null).get(1);
            }
            if (Intrinsics.areEqual(strLIZ, obj)) {
                Intrinsics.checkNotNull(strOptString2);
                showErrorToast(strOptString2);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ac.bu.pho11.sms.bas195", "orec1loncon12me", "java/lang/Throwable", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(th, "onReceiveLongConnectionMessage, error");
        }
    }

    public final void ZV(String str, String str2) {
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF("enter_from", getEnterFrom());
        c793650Uy0.LJFF("enter_method", getEnterMethod());
        c793650Uy0.LJFF("params_for_special", "uc_login");
        c793650Uy0.LJFF("popup_type", str2);
        c793650Uy0.LJFF("status_code", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("phone_number_status_popup_notify", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.phone.smslogin.BaseSmsLoginInputSmsLogic", "com.ss.android.ugc.aweme.account.business.phone.smslogin.BaseSmsLoginInputSmsLogic", "abnormalPhoneDialogShowMob", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void startCountDown(int i, int i2) {
        PhoneNumberUtil.PhoneNumber value;
        int currentCountdownTimeAfterDestroy;
        AccountPhoneSmsView accountPhoneSmsView;
        AccountCountDownView countDownView;
        AccountCountDownView countDownView2;
        MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData;
        AccountPhoneSmsView accountPhoneSmsView2;
        MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData2;
        if (getActivity() == null) {
            return;
        }
        FragmentActivity activity = getActivity();
        C0VB8 c0vb8 = this.R;
        PhoneNumberUtil.PhoneNumber value2 = null;
        if (c0vb8 != null && (mediatorLiveData2 = c0vb8.a) != null) {
            value = mediatorLiveData2.getValue();
        } else {
            value = null;
        }
        AccountCountDownView accountCountDownViewLIZ = C0V6G.LIZ(activity, value, false);
        if (accountCountDownViewLIZ != null) {
            AccountPhoneSmsView accountPhoneSmsView3 = this.N;
            if (accountPhoneSmsView3 != null) {
                accountPhoneSmsView3.setCountdownView(accountCountDownViewLIZ);
            }
            if (accountCountDownViewLIZ.getCurrentCountdownTimeAfterDestroy() > 0) {
                currentCountdownTimeAfterDestroy = accountCountDownViewLIZ.getCurrentCountdownTimeAfterDestroy();
            } else {
                currentCountdownTimeAfterDestroy = i2;
            }
        } else {
            currentCountdownTimeAfterDestroy = i2;
        }
        if (i2 - currentCountdownTimeAfterDestroy > i) {
            lW();
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 != null && (accountPhoneSmsView2 = this.N) != null) {
            accountPhoneSmsView2.P1(currentCountdownTimeAfterDestroy, i, activity2, this, new ALambdaS850S0100000_19(this, 278));
        }
        AccountPhoneSmsView accountPhoneSmsView4 = this.N;
        if (accountPhoneSmsView4 != null && (countDownView2 = accountPhoneSmsView4.getCountDownView()) != null) {
            FragmentActivity activity3 = getActivity();
            C0VB8 c0vb82 = this.R;
            if (c0vb82 != null && (mediatorLiveData = c0vb82.a) != null) {
                value2 = mediatorLiveData.getValue();
            }
            C0V6G.LIZJ(activity3, value2, countDownView2);
        }
        C0V6E c0v6e = this.L0;
        if (c0v6e != null && (accountPhoneSmsView = this.N) != null && (countDownView = accountPhoneSmsView.getCountDownView()) != null) {
            countDownView.setTickCallback(new ALambdaS492S0200000_19(this, c0v6e, 45));
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String string;
        SendCodeBySecUidOrTokenTransformer.Params params;
        MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData;
        MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData2;
        PhoneNumberUtil.PhoneNumber value;
        C0VB8 c0vb8;
        MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData3;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        PhoneNumberUtil.PhoneNumber value2 = null;
        if (arguments != null) {
            string = arguments.getString("integrated_mobile");
        } else {
            string = null;
        }
        this.f8431Y = string;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            params = (SendCodeBySecUidOrTokenTransformer.Params) arguments2.getParcelable("integrated_params");
        } else {
            params = null;
        }
        this.Z = params;
        if (dW()) {
            C793650Uy0 c793650Uy0 = new C793650Uy0();
            Intrinsics.checkNotNull(c793650Uy0);
            appendCommonParams(c793650Uy0, MapsKt__MapsKt.hashMapOf(TuplesKt.to("login_suggest_method", "phone_sms")));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("login_notify", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.phone.smslogin.BaseSmsLoginInputSmsLogic", "com.ss.android.ugc.aweme.account.business.phone.smslogin.BaseSmsLoginInputSmsLogic", "mobLoginNotify", "()V", "0");
            FragmentActivity activity = getActivity();
            if (activity != null) {
                c0vb8 = (C0VB8) ViewModelProviders.of(activity).get(C0VB8.class);
            } else {
                c0vb8 = null;
            }
            this.R = c0vb8;
            if (c0vb8 != null && (mediatorLiveData3 = c0vb8.a) != null) {
                mediatorLiveData3.setValue(null);
            }
        }
        initView(view);
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            this.R = (C0VB8) ViewModelProviders.of(activity2).get(C0VB8.class);
            if (dW()) {
                kW((DmtTextView) _$_findCachedViewById(R.id.l5z), activity2, new PhoneNumberUtil.PhoneNumber());
            } else {
                C0VB8 c0vb82 = this.R;
                if (c0vb82 != null && (mediatorLiveData2 = c0vb82.a) != null && (value = mediatorLiveData2.getValue()) != null) {
                    kW((DmtTextView) _$_findCachedViewById(R.id.l5z), activity2, value);
                }
            }
            AccountPrivacyView accountPrivacyView = (AccountPrivacyView) _$_findCachedViewById(R.id.uom);
            if (accountPrivacyView != null) {
                Lazy lazy = AccountSpannableFactory.LIZ;
                accountPrivacyView.setPrivacySpannable(AccountSpannableFactory.LJII(activity2, true));
            }
            FragmentActivity activity3 = getActivity();
            Intrinsics.checkNotNull(activity3);
            FragmentActivity activity4 = getActivity();
            Intrinsics.checkNotNull(activity4);
            DmtLoadingDialog dmtLoadingDialog = new DmtLoadingDialog(activity3, activity4.getString(R.string.__res_0x7f111d77));
            dmtLoadingDialog.setCancelable(false);
            this.T = dmtLoadingDialog;
        }
        AppCompatTextView appCompatTextView = (AppCompatTextView) _$_findCachedViewById(R.id.title);
        if (appCompatTextView != null) {
            C798560VEd.LIZ(appCompatTextView);
        }
        ((ArrayList) this.U).add(Integer.valueOf(_$_findCachedViewById(R.id.login).getId()));
        AccountHeaderView accountHeaderView = this.A;
        if (accountHeaderView != null) {
            accountHeaderView.setInterceptLeftClick(new ALambdaS850S0100000_19(this, 276));
        }
        TextView textView = (TextView) _$_findCachedViewById(R.id.u4);
        if (textView != null) {
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55"));
        }
        FragmentActivity activity5 = getActivity();
        C0VB8 c0vb83 = this.R;
        if (c0vb83 != null && (mediatorLiveData = c0vb83.a) != null) {
            value2 = mediatorLiveData.getValue();
        }
        if (Intrinsics.areEqual(C0V6G.LIZIZ(activity5, value2), Boolean.FALSE)) {
            checkPhoneNumberState();
        }
        startCountDown(15, this.H0);
        AccountPhoneSmsView accountPhoneSmsView = this.N;
        if (accountPhoneSmsView != null) {
            accountPhoneSmsView.setActionClickListener(new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.account.business.phone.smslogin.BaseSmsLoginInputSmsLogic$setupSmsCountDownView$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, BaseSmsLoginInputSmsLogic$setupSmsCountDownView$1.class.getName());
                        LIZ(this, view2);
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:40:0x0165  */
                /* JADX WARN: Type inference failed for: r1v8, types: [T, androidx.fragment.app.DialogFragment, com.bytedance.dux.panel.DuxBasicPanel, com.bytedance.dux.panel.DuxBasicPanelFragment] */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public static void LIZ(com.ss.android.ugc.aweme.account.business.phone.smslogin.BaseSmsLoginInputSmsLogic$setupSmsCountDownView$1 r36, android.view.View r37) {
                    /*
                        Method dump skipped, instructions count: 472
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.account.business.phone.smslogin.BaseSmsLoginInputSmsLogic$setupSmsCountDownView$1.LIZ(com.ss.android.ugc.aweme.account.business.phone.smslogin.BaseSmsLoginInputSmsLogic$setupSmsCountDownView$1, android.view.View):void");
                }
            });
        }
        AccountVoiceCodeView accountVoiceCodeView = (AccountVoiceCodeView) _$_findCachedViewById(R.id.jx__res_0x7f0a439d);
        AnonymousClass5 anonymousClass5 = new AnonymousClass5(this);
        new ALambdaS850S0100000_19(this, 277);
        accountVoiceCodeView.b = anonymousClass5;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.login), new ACListenerS56S0100000_19(this, 20));
        int iDip2Px = (int) UIUtils.dip2Px(getContext(), 8.0f);
        float f = iDip2Px;
        C563570Lwm.LIZ(_$_findCachedViewById(R.id.uom), f, f, iDip2Px, iDip2Px);
        ViewGroup viewGroup = this.M;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new ACListenerS40S0100000_2(this, 1307));
        }
        ViewGroup viewGroup2 = this.M;
        if (viewGroup2 != null) {
            viewGroup2.setContentDescription(getString(R.string.__res_0x7f11085c));
        }
        C564520LyJ.LIZ(this.M);
        ((DuxAccountActionButton) _$_findCachedViewById(R.id.login)).setEnabled(false);
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.uom);
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.setVisibility(8);
        }
        C799930VJk.LIZ.getClass();
        C799930VJk.LJI(view);
    }

    public final void YV(String str, String str2, String str3) {
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF("enter_from", getEnterFrom());
        c793650Uy0.LJFF("enter_method", getEnterMethod());
        c793650Uy0.LJFF("params_for_special", "uc_login");
        c793650Uy0.LJFF("popup_type", str2);
        c793650Uy0.LJFF("status_code", str);
        c793650Uy0.LJFF("click_button", str3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("phone_number_status_popup_click", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.phone.smslogin.BaseSmsLoginInputSmsLogic", "com.ss.android.ugc.aweme.account.business.phone.smslogin.BaseSmsLoginInputSmsLogic", "abnormalPhoneDialogClickMob", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public final void jW(PhoneNumberUtil.PhoneNumber phoneNumber, boolean z, Map<String, String> map) {
        String strLIZIZ = PhoneNumberUtil.LIZIZ(phoneNumber);
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "formatNumber(...)");
        NetworkHelper.LJJIJIIJI(this, new C0V00(strLIZIZ, Scene.LOGIN, Step.PHONE_SMS_LOGIN, z, map, 8)).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(this, 259), 73)).LJIIL();
    }

    public void kW(DmtTextView textView, FragmentActivity activity, PhoneNumberUtil.PhoneNumber phone) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(phone, "phone");
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.__res_0x7f06174f);
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.TextReverse);
        String string = getString(R.string.__res_0x7f116701);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String strValueOf = String.valueOf(phone.getNationalNumber());
        if (phone.getCountryCode() == 86 && strValueOf.length() == 11) {
            C0VB8 c0vb8 = this.R;
            if (c0vb8 != null && c0vb8.c) {
                strValueOf = PhoneNumberUtil.LJFF(phone);
            }
            StringBuilder sb = new StringBuilder(strValueOf);
            sb.insert(3, " ");
            sb.insert(8, " ");
            strValueOf = sb.toString();
            Intrinsics.checkNotNullExpressionValue(strValueOf, "toString(...)");
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(" +");
        sb2.append(phone.getCountryCode());
        sb2.append(' ');
        sb2.append(strValueOf);
        String phoneString = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(string);
        sb3.append(phoneString);
        String strRelease = StringBuilderCache.release(sb3);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strRelease);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2), 0, string.length(), 33);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22), string.length(), strRelease.length(), 33);
        spannableStringBuilder.setSpan(new StyleSpan(1), string.length(), strRelease.length(), 33);
        Intrinsics.checkNotNullParameter(phoneString, "phoneString");
        textView.setText(spannableStringBuilder);
    }

    public final CharSequence aW(String desc, Activity activity, PhoneNumberUtil.PhoneNumber phone, boolean z) {
        boolean z2;
        String strRelease;
        String strRelease2;
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(phone, "phone");
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.__res_0x7f06174f);
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.TextReverse);
        String str = this.f8431Y;
        if (str != null && str.length() != 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2 && !dW()) {
            String strValueOf = String.valueOf(phone.getNationalNumber());
            if (phone.getCountryCode() == 86 && strValueOf.length() == 11) {
                C0VB8 c0vb8 = this.R;
                if (c0vb8 != null && c0vb8.c) {
                    strValueOf = PhoneNumberUtil.LJFF(phone);
                }
                StringBuilder sb = new StringBuilder(strValueOf);
                sb.insert(3, " ");
                sb.insert(8, " ");
                strValueOf = sb.toString();
                Intrinsics.checkNotNullExpressionValue(strValueOf, "toString(...)");
            }
            StringBuilder sb2 = StringBuilderCache.get();
            if (!z && phone.getCountryCode() == 86) {
                strRelease2 = "";
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(" +");
                sb3.append(phone.getCountryCode());
                sb3.append(' ');
                strRelease2 = StringBuilderCache.release(sb3);
            }
            sb2.append(strRelease2);
            sb2.append(strValueOf);
            strRelease = StringBuilderCache.release(sb2);
        } else {
            String str2 = this.f8431Y;
            if ((str2 != null && StringsKt__StringsJVMKt.startsWith$default(str2, "+", false, 2, null)) || !z) {
                strRelease = this.f8431Y;
            } else {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(" +86 ");
                sb4.append(this.f8431Y);
                strRelease = StringBuilderCache.release(sb4);
            }
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(desc);
        sb5.append(strRelease);
        String strRelease3 = StringBuilderCache.release(sb5);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strRelease3);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2), 0, desc.length(), 33);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22), desc.length(), strRelease3.length(), 33);
        spannableStringBuilder.setSpan(new StyleSpan(1), desc.length(), strRelease3.length(), 33);
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 17, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        if (AccountLoginLimitLargeFontExp.LIZ()) {
            float f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale;
            float f2 = iRoundToInt;
            if (f > 1.15f) {
                f2 = (f2 / f) * 1.15f;
            }
            iRoundToInt = MathKt__MathJVMKt.roundToInt(f2);
        }
        spannableStringBuilder.setSpan(new AbsoluteSizeSpan(iRoundToInt), desc.length(), strRelease3.length(), 33);
        return spannableStringBuilder;
    }
}
