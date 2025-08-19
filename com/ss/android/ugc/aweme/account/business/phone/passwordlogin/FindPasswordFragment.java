package com.ss.android.ugc.aweme.account.business.phone.passwordlogin;

import X.C0V00;
import X.C0V8G;
import X.C0VB8;
import X.C0VGF;
import X.C0XNL;
import X.C795610V2u;
import X.C795620V2v;
import X.C798560VEd;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS106S0100000_19;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.AccountSpannableFactory;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.network.NetworkHelper;
import com.ss.android.ugc.aweme.account.business.phone.passwordlogin.FindPasswordFragment;
import com.ss.android.ugc.aweme.account.business.ui.AccountHeaderView;
import com.ss.android.ugc.aweme.account.business.ui.AccountPhoneSmsView;
import com.ss.android.ugc.aweme.account.business.ui.AccountPrivacyView;
import com.ss.android.ugc.aweme.account.business.ui.AccountVoiceCodeView;
import com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton;
import com.ss.android.ugc.aweme.account.business.verify.BaseSmsVerifyFragment;
import com.ss.android.ugc.aweme.account.utils.AccountMobHelper;
import com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes13.dex */
public class FindPasswordFragment extends BaseSmsVerifyFragment {

    /* renamed from: O, reason: collision with root package name */
    public boolean f8420O;
    public C0VB8 P;
    public AccountPrivacyView R;
    public Map<Integer, View> N = new LinkedHashMap();
    public boolean Q = true;

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getFragmentName() {
        return "FindPasswordFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.verify.BaseSmsVerifyFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/account/business/phone/passwordlogin/FindPasswordFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.verify.BaseSmsVerifyFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "FindPasswordFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.verify.BaseSmsVerifyFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void _$_clearFindViewByIdCache() {
        this.N.clear();
    }

    @Override // com.ss.android.ugc.aweme.account.business.verify.BaseSmsVerifyFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String VV() {
        return String.valueOf(Step.FIND_PASSWORD.getValue());
    }

    @Override // com.ss.android.ugc.aweme.account.business.verify.BaseSmsVerifyFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        KeyboardUtils.dismissKeyboard(_$_findCachedViewById(R.id.ym9));
    }

    @Override // com.ss.android.ugc.aweme.account.business.verify.BaseSmsVerifyFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        View view_$_findCachedViewById;
        super.onResume();
        if (C0V8G.LIZ(this) && (view_$_findCachedViewById = _$_findCachedViewById(R.id.root_view)) != null) {
            TimonTransmit.android_view_View_postDelayed(view_$_findCachedViewById, new Runnable() { // from class: X.0V4v
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    View view_$_findCachedViewById2;
                    if (this.a.MV() && (view_$_findCachedViewById2 = this.a._$_findCachedViewById(R.id.ym9)) != null) {
                        view_$_findCachedViewById2.requestFocus();
                        KeyboardUtils.openKeyboardImplicit(view_$_findCachedViewById2);
                    }
                }
            }, 500L);
        }
    }

    public final void sendVoiceCode() {
        PhoneNumberUtil.PhoneNumber phoneNumber;
        MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData;
        PhoneNumberUtil.PhoneNumber value;
        MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData2;
        if (!((AccountPhoneSmsView) _$_findCachedViewById(R.id.yna)).E1() && !this.Q) {
            String string = getString(R.string.__res_0x7f11b7ee);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            showErrorToast(string);
            return;
        }
        C0VB8 c0vb8 = this.P;
        if (c0vb8 == null || (mediatorLiveData2 = c0vb8.a) == null || (phoneNumber = mediatorLiveData2.getValue()) == null) {
            phoneNumber = new PhoneNumberUtil.PhoneNumber();
        }
        if (!PhoneNumberUtil.LJ(phoneNumber)) {
            DmtToast.makeNegativeToast(getContext(), getResources().getString(R.string.__res_0x7f11b8df)).show();
            return;
        }
        this.Q = false;
        C0VB8 c0vb82 = this.P;
        if (c0vb82 != null && (mediatorLiveData = c0vb82.a) != null && (value = mediatorLiveData.getValue()) != null) {
            String strLIZIZ = PhoneNumberUtil.LIZIZ(value);
            Intrinsics.checkNotNullExpressionValue(strLIZIZ, "formatNumber(...)");
            NetworkHelper.LJJIJIIJI(this, new C0V00(strLIZIZ, Scene.LOGIN, Step.FIND_PASSWORD, false, null, 56)).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(this, 230), 65)).LJIIL();
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.verify.BaseSmsVerifyFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void showErrorToast(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.hv7);
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.setVisibility(0);
        }
        TextView textView = (TextView) _$_findCachedViewById(R.id.hv7);
        if (textView != null) {
            textView.setText(message);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.verify.BaseSmsVerifyFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final View _$_findCachedViewById(int i) {
        if (this.N == null) {
            this.N = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.N.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.N.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.ss.android.ugc.aweme.account.business.verify.BaseSmsVerifyFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData;
        PhoneNumberUtil.PhoneNumber value;
        String strValueOf;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        AccountPrivacyView accountPrivacyView = (AccountPrivacyView) _$_findCachedViewById(R.id.uom);
        if (accountPrivacyView != null) {
            accountPrivacyView.LIZJ(this);
        }
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.uom);
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.setVisibility(0);
        }
        this.R = (AccountPrivacyView) _$_findCachedViewById(R.id.uom);
        AccountHeaderView accountHeaderView = this.A;
        if (accountHeaderView != null) {
            accountHeaderView.setInterceptLeftClick(AFLambdaS317S0000000_19.get$arr$(230));
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            C0VB8 c0vb8 = (C0VB8) ViewModelProviders.of(activity).get(C0VB8.class);
            this.P = c0vb8;
            if (c0vb8 != null && (mediatorLiveData = c0vb8.a) != null && (value = mediatorLiveData.getValue()) != null) {
                C0VB8 c0vb82 = this.P;
                if (c0vb82 != null && c0vb82.c) {
                    strValueOf = PhoneNumberUtil.LJFF(value);
                } else {
                    strValueOf = String.valueOf(value.getNationalNumber());
                }
                TextView textView = (TextView) _$_findCachedViewById(R.id.l5z);
                if (textView != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append('+');
                    sb.append(value.getCountryCode());
                    sb.append(' ');
                    sb.append(strValueOf);
                    textView.setText(getString(R.string.__res_0x7f116700, StringBuilderCache.release(sb)));
                }
            }
            AccountPrivacyView accountPrivacyView2 = this.R;
            if (accountPrivacyView2 != null) {
                Lazy lazy = AccountSpannableFactory.LIZ;
                accountPrivacyView2.setPrivacySpannable(AccountSpannableFactory.LJII(activity, true));
            }
        }
        C798560VEd.LIZ((AppCompatTextView) _$_findCachedViewById(R.id.title));
        DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) _$_findCachedViewById(R.id.login);
        if (duxAccountActionButton != null) {
            duxAccountActionButton.LJ(getString(R.string.__res_0x7f1130a6), getString(R.string.__res_0x7f11854f), null);
        }
        TextView textView2 = (TextView) _$_findCachedViewById(R.id.title);
        if (textView2 != null) {
            textView2.setText(getString(R.string.__res_0x7f117672));
        }
        TextView textView3 = (TextView) _$_findCachedViewById(R.id.u4);
        if (textView3 != null) {
            textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55"));
        }
        AccountPhoneSmsView accountPhoneSmsView = (AccountPhoneSmsView) _$_findCachedViewById(R.id.yna);
        if (accountPhoneSmsView != null) {
            accountPhoneSmsView.setActionClickListener(new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.account.business.phone.passwordlogin.FindPasswordFragment.onViewCreated.3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, AnonymousClass3.class.getName());
                        LIZ(this, view2);
                    }
                }

                public static void LIZ(AnonymousClass3 anonymousClass3, View view2) {
                    PhoneNumberUtil.PhoneNumber phoneNumber;
                    String str;
                    MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData2;
                    PhoneNumberUtil.PhoneNumber value2;
                    boolean zL1;
                    MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData3;
                    String simpleName = null;
                    if (!((AccountPhoneSmsView) FindPasswordFragment.this._$_findCachedViewById(R.id.yna)).E1()) {
                        FindPasswordFragment findPasswordFragment = FindPasswordFragment.this;
                        String string = findPasswordFragment.getString(R.string.__res_0x7f11b7ee);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        findPasswordFragment.showErrorToast(string);
                    } else {
                        C0VB8 c0vb83 = FindPasswordFragment.this.P;
                        if (c0vb83 == null || (mediatorLiveData3 = c0vb83.a) == null || (phoneNumber = mediatorLiveData3.getValue()) == null) {
                            phoneNumber = new PhoneNumberUtil.PhoneNumber();
                        }
                        if (!PhoneNumberUtil.LJ(phoneNumber)) {
                            FindPasswordFragment findPasswordFragment2 = FindPasswordFragment.this;
                            String string2 = findPasswordFragment2.getString(R.string.__res_0x7f11b8df);
                            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                            findPasswordFragment2.showErrorToast(string2);
                        } else {
                            FindPasswordFragment findPasswordFragment3 = FindPasswordFragment.this;
                            if (TextUtils.equals(findPasswordFragment3.getString(R.string.__res_0x7f11766a), ((DmtTextView) FindPasswordFragment.this._$_findCachedViewById(R.id.u4)).getText())) {
                                str = "resend";
                            } else {
                                str = "user_click";
                            }
                            AccountMobHelper.LJIJ(findPasswordFragment3, "24", str, "text", null);
                            C0VB8 c0vb84 = FindPasswordFragment.this.P;
                            if (c0vb84 != null && (mediatorLiveData2 = c0vb84.a) != null && (value2 = mediatorLiveData2.getValue()) != null) {
                                FindPasswordFragment findPasswordFragment4 = FindPasswordFragment.this;
                                Bundle arguments = findPasswordFragment4.getArguments();
                                if (arguments != null) {
                                    arguments.putSerializable("phone_number", value2);
                                }
                                String strLIZIZ = PhoneNumberUtil.LIZIZ(value2);
                                Intrinsics.checkNotNullExpressionValue(strLIZIZ, "formatNumber(...)");
                                Scene scene = Scene.LOGIN;
                                Step step = Step.FIND_PASSWORD;
                                AccountPhoneSmsView accountPhoneSmsView2 = (AccountPhoneSmsView) findPasswordFragment4._$_findCachedViewById(R.id.yna);
                                if (accountPhoneSmsView2 != null) {
                                    zL1 = accountPhoneSmsView2.L1();
                                } else {
                                    zL1 = false;
                                }
                                NetworkHelper.LJJIIJZLJL(findPasswordFragment4, strLIZIZ, scene, step, null, null, 0, zL1, null, null, null, false, null, null, null, null, 65392).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(findPasswordFragment4, 228), 65)).LJIIL();
                            }
                        }
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(System.currentTimeMillis());
                            sb2.append(",2,");
                            sb2.append(anonymousClass3.toString());
                            sb2.append(',');
                            if (view2 != null) {
                                simpleName = view2.getClass().getSimpleName();
                            }
                            sb2.append(simpleName);
                            sb2.append(',');
                            sb2.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb2.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.pho11.passwordlogin.FindPasswordFragment$onViewCreated$3", "com_ss_android_ugc_aweme_account_business_phone_passwordlogin_FindPasswordFragment$onViewCreated$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        AccountVoiceCodeView accountVoiceCodeView = (AccountVoiceCodeView) _$_findCachedViewById(R.id.jx__res_0x7f0a439d);
        if (accountVoiceCodeView != null) {
            accountVoiceCodeView.b = new ALambdaS850S0100000_19(this, 246);
            accountVoiceCodeView.c = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.root_view), new ACListenerS40S0100000_2(this, 1288));
        DuxAccountActionButton duxAccountActionButton2 = (DuxAccountActionButton) _$_findCachedViewById(R.id.login);
        if (duxAccountActionButton2 != null) {
            duxAccountActionButton2.setEnabled(false);
        }
        AccountPhoneSmsView accountPhoneSmsView2 = (AccountPhoneSmsView) _$_findCachedViewById(R.id.yna);
        if (accountPhoneSmsView2 != null) {
            accountPhoneSmsView2.setOnSmsCodeWatcher(new C0VGF() { // from class: X.0V4y
                @Override // X.C0VGF
                public final void LIZ(String str) {
                    boolean z;
                    View view_$_findCachedViewById2 = this.LIZ._$_findCachedViewById(R.id.hv7);
                    if (view_$_findCachedViewById2 != null) {
                        view_$_findCachedViewById2.setVisibility(8);
                    }
                    FindPasswordFragment findPasswordFragment = this.LIZ;
                    if (str.length() > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    findPasswordFragment.f8420O = z;
                    DuxAccountActionButton duxAccountActionButton3 = (DuxAccountActionButton) this.LIZ._$_findCachedViewById(R.id.login);
                    if (duxAccountActionButton3 != null) {
                        duxAccountActionButton3.setEnabled(this.LIZ.f8420O);
                    }
                }
            });
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.login);
        if (view_$_findCachedViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById2, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.account.business.phone.passwordlogin.FindPasswordFragment.onViewCreated.7
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, AnonymousClass7.class.getName());
                        LIZ(this, view2);
                    }
                }

                public static void LIZ(AnonymousClass7 anonymousClass7, View view2) {
                    String simpleName;
                    FindPasswordFragment findPasswordFragment = FindPasswordFragment.this;
                    AccountPrivacyView accountPrivacyView3 = findPasswordFragment.R;
                    if (accountPrivacyView3 != null) {
                        AccountPrivacyView.LJI(accountPrivacyView3, findPasswordFragment, new ALambdaS850S0100000_19(findPasswordFragment, 247), 2);
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(System.currentTimeMillis());
                            sb2.append(",2,");
                            sb2.append(anonymousClass7.toString());
                            sb2.append(',');
                            if (view2 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view2.getClass().getSimpleName();
                            }
                            sb2.append(simpleName);
                            sb2.append(',');
                            sb2.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb2.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.pho11.passwordlogin.FindPasswordFragment$onViewCreated$7", "com_ss_android_ugc_aweme_account_business_phone_passwordlogin_FindPasswordFragment$onViewCreated$7_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.u4);
        if (view_$_findCachedViewById3 != null) {
            view_$_findCachedViewById3.performClick();
        }
        C795610V2u.LIZ("uc_forget_password_notify", new C795620V2v(getEnterFrom(), getEnterMethod(), "mobile_sms"));
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final boolean onInterceptError(int i, String errorMsg, Scene scene, Step step, JSONObject extra) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(extra, "extra");
        if (i == 2015) {
            sendVoiceCode();
            return true;
        }
        return false;
    }
}
