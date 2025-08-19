package com.ss.android.ugc.aweme.account.business.phone.maillogin;

import X.C0V5I;
import X.C0V5M;
import X.C0V8G;
import X.C0VD0;
import X.C0VGI;
import X.C0VLE;
import X.C0X1W;
import X.C0XNL;
import X.C794180Uyr;
import X.C797210V8y;
import X.C803430VWw;
import X.InterfaceC798150VCo;
import Y.AActionS583S0100000_19;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS106S0100000_19;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.Spannable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MediatorLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.AccountSpannableFactory;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.network.NetworkHelper;
import com.ss.android.ugc.aweme.account.business.phone.ui.AccountThirdPartyLoginDialog;
import com.ss.android.ugc.aweme.account.business.ui.AccountOtherLoginSectionView;
import com.ss.android.ugc.aweme.account.business.ui.AccountPasswordInputView;
import com.ss.android.ugc.aweme.account.business.ui.AccountPrivacyView;
import com.ss.android.ugc.aweme.account.business.ui.ThirdPartyClickListener;
import com.ss.android.ugc.aweme.account.ui.dialog.DmtLoadingDialog;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.functions.Predicate;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS144S1100000_19;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes13.dex */
public final class EmailPasswordLoginFragmentV2 extends BaseEmailPasswordLogic implements InterfaceC798150VCo {
    public DuxTextView H0;
    public DuxTextView L0;
    public DmtLoadingDialog P0;

    /* renamed from: Y, reason: collision with root package name */
    public AccountPasswordInputView f8415Y;
    public AccountThirdPartyLoginDialog Z;

    /* renamed from: X, reason: collision with root package name */
    public Map<Integer, View> f8414X = new LinkedHashMap();
    public final Lazy V0 = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 233));

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getFragmentName() {
        return "EmailPasswordLoginFragmentV2";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final int getLayout() {
        return R.layout.__res_0x7f0d0397;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/account/business/phone/maillogin/EmailPasswordLoginFragmentV2";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "EmailPasswordLoginFragmentV2";
    }

    @Override // X.InterfaceC798150VCo
    public final boolean lb() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final Integer HV() {
        return Integer.valueOf(R.string.__res_0x7f1154a1);
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.maillogin.BaseEmailPasswordLogic, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void _$_clearFindViewByIdCache() {
        this.f8414X.clear();
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.maillogin.BaseEmailPasswordLogic, com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.maillogin.BaseEmailPasswordLogic
    public final EditText pW() {
        AccountPasswordInputView accountPasswordInputView = this.f8415Y;
        if (accountPasswordInputView != null) {
            return accountPasswordInputView.getPasswordEditText();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.maillogin.BaseEmailPasswordLogic
    public final Spannable rW() {
        Lazy lazy = AccountSpannableFactory.LIZ;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        return AccountSpannableFactory.LJ(contextRequireContext);
    }

    @Override // X.InterfaceC798150VCo
    public final C0VD0 AC() {
        return new C0VD0(R.id.theme_background_image, R.id._0f5_res_0x7f0aac5a, R.id.login, -1, R.id.e88, 96);
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.maillogin.BaseEmailPasswordLogic
    public final boolean sW() {
        if (C0V5I.LJFF(this) && C797210V8y.LIZIZ.isReady()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.maillogin.BaseEmailPasswordLogic
    public final void tW(boolean z) {
        AccountPasswordInputView accountPasswordInputView = this.f8415Y;
        if (accountPasswordInputView != null) {
            accountPasswordInputView.H1(z);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.maillogin.BaseEmailPasswordLogic, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final View _$_findCachedViewById(int i) {
        if (this.f8414X == null) {
            this.f8414X = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.f8414X.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.f8414X.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        String string;
        super.onCreate(bundle);
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        Bundle arguments = getArguments();
        if (arguments != null) {
            string = arguments.getString("need_hide_login_way", "");
        } else {
            string = null;
        }
        boolean z = false;
        AccountThirdPartyLoginDialog accountThirdPartyLoginDialog = new AccountThirdPartyLoginDialog(activity, this, string, "email_password", z, z, C0V5I.LJFF(this), C0V5I.LJFF(this), z, (ThirdPartyClickListener) this.V0.getValue(), 512);
        this.Z = accountThirdPartyLoginDialog;
        Intrinsics.checkNotNull(accountThirdPartyLoginDialog);
        accountThirdPartyLoginDialog.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.maillogin.BaseEmailPasswordLogic, com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        MediatorLiveData<String> mediatorLiveData;
        String value;
        AppCompatEditText appCompatEditText;
        String string;
        boolean z;
        boolean z2;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams2;
        Integer numValueOf;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        ViewGroup.LayoutParams layoutParams3;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        Intrinsics.checkNotNullParameter(view, "view");
        AccountPasswordInputView accountPasswordInputView = (AccountPasswordInputView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s4z);
        if (accountPasswordInputView != null) {
            accountPasswordInputView.D1(this, new C0VGI(null, 31), AFLambdaS377S0000000_19.get$arr$(204));
        } else {
            accountPasswordInputView = null;
        }
        this.f8415Y = accountPasswordInputView;
        super.onViewCreated(view, bundle);
        if (BV().LIZ()) {
            if (C0V8G.LIZJ(this)) {
                View view_$_findCachedViewById = _$_findCachedViewById(R.id.title);
                if (view_$_findCachedViewById != null) {
                    layoutParams3 = view_$_findCachedViewById.getLayoutParams();
                } else {
                    layoutParams3 = null;
                }
                if ((layoutParams3 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                    marginLayoutParams3.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 143, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
            } else {
                View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.title);
                if (view_$_findCachedViewById2 != null) {
                    layoutParams = view_$_findCachedViewById2.getLayoutParams();
                } else {
                    layoutParams = null;
                }
                if ((layoutParams instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    marginLayoutParams.topMargin = BV().LIZLLL(getActivity()) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
            }
            C0VLE c0vle = this.G;
            if (c0vle != null) {
                View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.title);
                if (view_$_findCachedViewById3 != null) {
                    layoutParams2 = view_$_findCachedViewById3.getLayoutParams();
                } else {
                    layoutParams2 = null;
                }
                if ((layoutParams2 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                    numValueOf = Integer.valueOf(marginLayoutParams2.topMargin);
                } else {
                    numValueOf = null;
                }
                c0vle.LIZJ(numValueOf, null);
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
            boolean z3 = !C0V5I.LJFF(this);
            AccountThirdPartyLoginDialog accountThirdPartyLoginDialog = this.Z;
            if (accountThirdPartyLoginDialog != null && accountThirdPartyLoginDialog.LIZJ()) {
                z2 = true;
            } else {
                z2 = false;
            }
            accountOtherLoginSectionView.D1(this, new C803430VWw(false, zLJFF ? 1 : 0, z, z3, !z2, false, false, false, 387), new ALambdaS903S0100000_19(this, 215));
        }
        AccountPrivacyView accountPrivacyView = this.V;
        if (accountPrivacyView != null) {
            ((ThirdPartyClickListener) this.V0.getValue()).LJFF = new EmailPasswordLoginFragmentV2$onViewCreated$3$1(accountPrivacyView);
        }
        if (C0V5I.LJ(this)) {
            DmtLoadingDialog dmtLoadingDialog = new DmtLoadingDialog(requireActivity(), requireActivity().getString(R.string.__res_0x7f111d77));
            dmtLoadingDialog.setCancelable(false);
            this.P0 = dmtLoadingDialog;
            C0V5M c0v5m = this.T;
            if (c0v5m != null && (mediatorLiveData = c0v5m.e) != null && (value = mediatorLiveData.getValue()) != null && (appCompatEditText = (AppCompatEditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hlc)) != null) {
                appCompatEditText.setText(value);
                Editable text = appCompatEditText.getText();
                if (text == null || (string = text.toString()) == null) {
                    string = "";
                }
                appCompatEditText.setSelection(string.length());
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uvg);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            }
            DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.p1a);
            this.H0 = duxTextView;
            if (duxTextView != null) {
                duxTextView.setVisibility(0);
            }
            DuxTextView duxTextView2 = this.H0;
            if (duxTextView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView2, new ACListenerS40S0100000_2(this, 1282));
            }
            DuxTextView duxTextView3 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ip6);
            this.L0 = duxTextView3;
            if (duxTextView3 != null) {
                duxTextView3.setVisibility(0);
            }
            DuxTextView duxTextView4 = this.L0;
            if (duxTextView4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView4, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.account.business.phone.maillogin.EmailPasswordLoginFragmentV2$initFindPasswordView$1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        ViewEventTracker.onViewClick(view2);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view2);
                        } else {
                            OperateMonitor.onClick(view2, EmailPasswordLoginFragmentV2$initFindPasswordView$1.class.getName());
                            LIZ(this, view2);
                        }
                    }

                    public static void LIZ(EmailPasswordLoginFragmentV2$initFindPasswordView$1 emailPasswordLoginFragmentV2$initFindPasswordView$1, View view2) {
                        String value2;
                        long jLongValue;
                        HashMap<String, Long> map;
                        Long l;
                        MediatorLiveData<String> mediatorLiveData2;
                        emailPasswordLoginFragmentV2$initFindPasswordView$1.getClass();
                        String simpleName = null;
                        if (!NoDoubleClickUtils.isDoubleClick(view2)) {
                            if (!NetworkUtils.isNetworkAvailable(emailPasswordLoginFragmentV2$initFindPasswordView$1.a.getContext())) {
                                EmailPasswordLoginFragmentV2 emailPasswordLoginFragmentV2 = emailPasswordLoginFragmentV2$initFindPasswordView$1.a;
                                String string2 = emailPasswordLoginFragmentV2.getString(R.string.network_unavailable);
                                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                                emailPasswordLoginFragmentV2.showErrorToast(string2);
                            } else {
                                C0V5M c0v5m2 = emailPasswordLoginFragmentV2$initFindPasswordView$1.a.T;
                                if (c0v5m2 == null || (mediatorLiveData2 = c0v5m2.e) == null || (value2 = mediatorLiveData2.getValue()) == null) {
                                    value2 = "";
                                }
                                if (value2.length() == 0) {
                                    Context context = emailPasswordLoginFragmentV2$initFindPasswordView$1.a.getContext();
                                    if (context != null) {
                                        DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, context, emailPasswordLoginFragmentV2$initFindPasswordView$1.a.getString(R.string.__res_0x7f110876), null, null, 0, false, null, false, 252, null);
                                    }
                                } else {
                                    C0V5M c0v5m3 = emailPasswordLoginFragmentV2$initFindPasswordView$1.a.T;
                                    if (c0v5m3 != null && (map = c0v5m3.g) != null && (l = map.get(value2)) != null) {
                                        jLongValue = l.longValue();
                                    } else {
                                        jLongValue = -1;
                                    }
                                    long seconds = TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis() - jLongValue);
                                    if (jLongValue > 0 && seconds < 60) {
                                        EmailPasswordLoginFragmentV2 emailPasswordLoginFragmentV22 = emailPasswordLoginFragmentV2$initFindPasswordView$1.a;
                                        emailPasswordLoginFragmentV22.getClass();
                                        Step step = Step.EMAIL_FIND_PASSWORD;
                                        Boolean bool = Boolean.FALSE;
                                        Bundle arguments = emailPasswordLoginFragmentV22.getArguments();
                                        if (arguments == null) {
                                            arguments = new Bundle();
                                        }
                                        C0V5I.LJII(emailPasswordLoginFragmentV22, step, bool, null, arguments);
                                    } else {
                                        C0X1W.LIZJ(emailPasswordLoginFragmentV2$initFindPasswordView$1.a.P0);
                                        EmailPasswordLoginFragmentV2 emailPasswordLoginFragmentV23 = emailPasswordLoginFragmentV2$initFindPasswordView$1.a;
                                        NetworkHelper.LJJIJ(emailPasswordLoginFragmentV23, new C794180Uyr(value2, 4, Scene.SET_PASSWORD, emailPasswordLoginFragmentV23.S)).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS144S1100000_19(emailPasswordLoginFragmentV2$initFindPasswordView$1.a, value2, 17), 63)).doOnError(new AConsumerS106S0100000_19((Function1) new ALambdaS144S1100000_19(emailPasswordLoginFragmentV2$initFindPasswordView$1.a, value2, 18), 63)).doFinally(new AActionS583S0100000_19(emailPasswordLoginFragmentV2$initFindPasswordView$1.a, 52)).LJIIJ(new Predicate(AFLambdaS356S0000000_4.get$arr$(BalanceExecutionNormalLow.ID)) { // from class: X.0V43
                                            public final /* synthetic */ Function1 a;

                                            {
                                                Intrinsics.checkNotNullParameter(function, "function");
                                                this.a = function;
                                            }

                                            @Override // io.reactivex.functions.Predicate
                                            public final /* synthetic */ boolean test(Object obj) {
                                                return ((Boolean) this.a.invoke(obj)).booleanValue();
                                            }
                                        }).LJIIL();
                                    }
                                }
                            }
                        }
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(emailPasswordLoginFragmentV2$initFindPasswordView$1.toString());
                                sb.append(',');
                                if (view2 != null) {
                                    simpleName = view2.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.pho11.mai28.EmailPasswordLoginFragmentV2$initFindPasswordView$1", "com_ss_android_ugc_aweme_account_business_phone_maillogin_EmailPasswordLoginFragmentV2$initFindPasswordView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
        }
    }
}
