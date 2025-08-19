package com.ss.android.ugc.aweme.account.business.phone.passwordlogin.paddialog;

import X.C0V00;
import X.C0V8G;
import X.C0VB8;
import X.C0VGF;
import X.C0XNL;
import X.C796060V4n;
import X.C798560VEd;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS106S0100000_19;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.AndroidViewModel;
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
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialog;
import com.ss.android.ugc.aweme.account.business.network.NetworkHelper;
import com.ss.android.ugc.aweme.account.business.phone.passwordlogin.paddialog.FindPasswordPadDialog;
import com.ss.android.ugc.aweme.account.business.ui.AccountPhoneSmsView;
import com.ss.android.ugc.aweme.account.business.ui.AccountPrivacyView;
import com.ss.android.ugc.aweme.account.business.ui.AccountVoiceCodeView;
import com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton;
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
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes13.dex */
public final class FindPasswordPadDialog extends BaseAccountFlowDialog<AndroidViewModel> {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public boolean isFirstSendVoiceCode = true;
    public boolean isPasswordFilled;
    public boolean isSmsCodeFilled;
    public C0VB8 phoneNumber;

    @Override // com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialog
    public AndroidViewModel createViewModel() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d0370;
    }

    @Override // com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialog
    public boolean onBackPressed() {
        return false;
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialog, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        KeyboardUtils.dismissKeyboard(_$_findCachedViewById(R.id.s4w));
        KeyboardUtils.dismissKeyboard(_$_findCachedViewById(R.id.ym9));
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        if (C0V8G.LIZ(this)) {
            TimonTransmit.android_view_View_postDelayed(_$_findCachedViewById(R.id.root_view), new Runnable() { // from class: X.0V5Q
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    View view_$_findCachedViewById = this.a._$_findCachedViewById(R.id.ym9);
                    if (view_$_findCachedViewById != null) {
                        view_$_findCachedViewById.requestFocus();
                        KeyboardUtils.openKeyboardImplicit(view_$_findCachedViewById);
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
        if (!((AccountPhoneSmsView) _$_findCachedViewById(R.id.yna)).E1() && !this.isFirstSendVoiceCode) {
            String string = getString(R.string.__res_0x7f11b7ee);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            showErrorToast(string);
            return;
        }
        C0VB8 c0vb8 = this.phoneNumber;
        if (c0vb8 == null || (mediatorLiveData2 = c0vb8.a) == null || (phoneNumber = mediatorLiveData2.getValue()) == null) {
            phoneNumber = new PhoneNumberUtil.PhoneNumber();
        }
        if (!PhoneNumberUtil.LJ(phoneNumber)) {
            DmtToast.makeNegativeToast(getContext(), getResources().getString(R.string.__res_0x7f11b8df)).show();
            return;
        }
        this.isFirstSendVoiceCode = false;
        C0VB8 c0vb82 = this.phoneNumber;
        if (c0vb82 != null && (mediatorLiveData = c0vb82.a) != null && (value = mediatorLiveData.getValue()) != null) {
            BaseAccountFlowFragment parentAccountFlowFragment = getParentAccountFlowFragment();
            String strLIZIZ = PhoneNumberUtil.LIZIZ(value);
            Intrinsics.checkNotNullExpressionValue(strLIZIZ, "formatNumber(...)");
            NetworkHelper.LJJIJIIJI(parentAccountFlowFragment, new C0V00(strLIZIZ, Scene.LOGIN, Step.FIND_PASSWORD, false, null, 56)).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(this, 237), 68)).LJIIL();
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialog, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialog, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData;
        PhoneNumberUtil.PhoneNumber value;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.close), new ACListenerS40S0100000_2(this, 1296));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.anp), new ACListenerS40S0100000_2(this, 1297));
        FragmentActivity activity = getActivity();
        if (activity != null) {
            C0VB8 c0vb8 = (C0VB8) ViewModelProviders.of(activity).get(C0VB8.class);
            this.phoneNumber = c0vb8;
            if (c0vb8 != null && (mediatorLiveData = c0vb8.a) != null && (value = mediatorLiveData.getValue()) != null) {
                TextView textView = (TextView) _$_findCachedViewById(R.id.zd9);
                StringBuilder sb = StringBuilderCache.get();
                sb.append('+');
                sb.append(value.getCountryCode());
                sb.append(' ');
                sb.append(value.getNationalNumber());
                textView.setText(getString(R.string.__res_0x7f1130a0, StringBuilderCache.release(sb)));
            }
            AccountPrivacyView accountPrivacyView = (AccountPrivacyView) _$_findCachedViewById(R.id.uom);
            Lazy lazy = AccountSpannableFactory.LIZ;
            accountPrivacyView.setPrivacySpannable(AccountSpannableFactory.LJII(activity, true));
        }
        C798560VEd.LIZ((AppCompatTextView) _$_findCachedViewById(R.id.title));
        ((AccountPhoneSmsView) _$_findCachedViewById(R.id.yna)).setActionClickListener(new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.account.business.phone.passwordlogin.paddialog.FindPasswordPadDialog.onViewCreated.4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, AnonymousClass4.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(AnonymousClass4 anonymousClass4, View view2) {
                PhoneNumberUtil.PhoneNumber phoneNumber;
                String str;
                MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData2;
                PhoneNumberUtil.PhoneNumber value2;
                boolean zL1;
                MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData3;
                String simpleName = null;
                if (!((AccountPhoneSmsView) FindPasswordPadDialog.this._$_findCachedViewById(R.id.yna)).E1()) {
                    FindPasswordPadDialog findPasswordPadDialog = FindPasswordPadDialog.this;
                    String string = findPasswordPadDialog.getString(R.string.__res_0x7f11b7ee);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    findPasswordPadDialog.showErrorToast(string);
                } else {
                    C0VB8 c0vb82 = FindPasswordPadDialog.this.phoneNumber;
                    if (c0vb82 == null || (mediatorLiveData3 = c0vb82.a) == null || (phoneNumber = mediatorLiveData3.getValue()) == null) {
                        phoneNumber = new PhoneNumberUtil.PhoneNumber();
                    }
                    if (!PhoneNumberUtil.LJ(phoneNumber)) {
                        FindPasswordPadDialog findPasswordPadDialog2 = FindPasswordPadDialog.this;
                        String string2 = findPasswordPadDialog2.getString(R.string.__res_0x7f11b8df);
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        findPasswordPadDialog2.showErrorToast(string2);
                    } else {
                        BaseAccountFlowFragment parentAccountFlowFragment = FindPasswordPadDialog.this.getParentAccountFlowFragment();
                        if (TextUtils.equals(FindPasswordPadDialog.this.getString(R.string.__res_0x7f11766a), ((DmtTextView) FindPasswordPadDialog.this._$_findCachedViewById(R.id.u4)).getText())) {
                            str = "resend";
                        } else {
                            str = "user_click";
                        }
                        AccountMobHelper.LJIJ(parentAccountFlowFragment, "24", str, "text", null);
                        C0VB8 c0vb83 = FindPasswordPadDialog.this.phoneNumber;
                        if (c0vb83 != null && (mediatorLiveData2 = c0vb83.a) != null && (value2 = mediatorLiveData2.getValue()) != null) {
                            FindPasswordPadDialog findPasswordPadDialog3 = FindPasswordPadDialog.this;
                            Bundle arguments = findPasswordPadDialog3.getArguments();
                            if (arguments != null) {
                                arguments.putSerializable("phone_number", value2);
                            }
                            BaseAccountFlowFragment parentAccountFlowFragment2 = findPasswordPadDialog3.getParentAccountFlowFragment();
                            String strLIZIZ = PhoneNumberUtil.LIZIZ(value2);
                            Intrinsics.checkNotNullExpressionValue(strLIZIZ, "formatNumber(...)");
                            Scene scene = Scene.LOGIN;
                            Step step = Step.FIND_PASSWORD;
                            AccountPhoneSmsView accountPhoneSmsView = (AccountPhoneSmsView) findPasswordPadDialog3._$_findCachedViewById(R.id.yna);
                            if (accountPhoneSmsView != null) {
                                zL1 = accountPhoneSmsView.L1();
                            } else {
                                zL1 = false;
                            }
                            NetworkHelper.LJJIIJZLJL(parentAccountFlowFragment2, strLIZIZ, scene, step, null, null, 0, zL1, null, null, null, false, null, null, null, null, 65392).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(findPasswordPadDialog3, 235), 68)).LJIIL();
                        }
                    }
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(System.currentTimeMillis());
                        sb2.append(",2,");
                        sb2.append(anonymousClass4.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.pho11.passwordlogin.paddialog.FindPasswordPadDialog$onViewCreated$4", "com_ss_android_ugc_aweme_account_business_phone_passwordlogin_paddialog_FindPasswordPadDialog$onViewCreated$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        AccountVoiceCodeView.LIZIZ((AccountVoiceCodeView) _$_findCachedViewById(R.id.jx__res_0x7f0a439d), new ALambdaS850S0100000_19(this, 255));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.root_view), new ACListenerS40S0100000_2(this, 1298));
        ((DuxAccountActionButton) _$_findCachedViewById(R.id.iqu)).setEnabled(false);
        ((AccountPhoneSmsView) _$_findCachedViewById(R.id.yna)).setOnSmsCodeWatcher(new C0VGF() { // from class: X.0V5K
            @Override // X.C0VGF
            public final void LIZ(String str) {
                boolean z;
                View view_$_findCachedViewById = this.LIZ._$_findCachedViewById(R.id.hv7);
                if (view_$_findCachedViewById != null) {
                    view_$_findCachedViewById.setVisibility(8);
                }
                FindPasswordPadDialog findPasswordPadDialog = this.LIZ;
                boolean z2 = true;
                if (str.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                findPasswordPadDialog.isSmsCodeFilled = z;
                DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) this.LIZ._$_findCachedViewById(R.id.iqu);
                if (duxAccountActionButton != null) {
                    FindPasswordPadDialog findPasswordPadDialog2 = this.LIZ;
                    if (!findPasswordPadDialog2.isPasswordFilled || !findPasswordPadDialog2.isSmsCodeFilled) {
                        z2 = false;
                    }
                    duxAccountActionButton.setEnabled(z2);
                }
            }
        });
        TextView textView2 = (TextView) _$_findCachedViewById(R.id.s4w);
        C796060V4n c796060V4n = new C796060V4n();
        c796060V4n.a = new ALambdaS903S0100000_19(this, 236);
        textView2.addTextChangedListener(c796060V4n);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.iqu), new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.account.business.phone.passwordlogin.paddialog.FindPasswordPadDialog.onViewCreated.9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, AnonymousClass9.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(AnonymousClass9 anonymousClass9, View view2) {
                String simpleName;
                AccountPrivacyView accountPrivacyView2 = (AccountPrivacyView) FindPasswordPadDialog.this._$_findCachedViewById(R.id.uom);
                if (accountPrivacyView2 != null) {
                    FindPasswordPadDialog findPasswordPadDialog = FindPasswordPadDialog.this;
                    AccountPrivacyView.LJI(accountPrivacyView2, findPasswordPadDialog, new ALambdaS850S0100000_19(findPasswordPadDialog, 256), 2);
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(System.currentTimeMillis());
                        sb2.append(",2,");
                        sb2.append(anonymousClass9.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.pho11.passwordlogin.paddialog.FindPasswordPadDialog$onViewCreated$9", "com_ss_android_ugc_aweme_account_business_phone_passwordlogin_paddialog_FindPasswordPadDialog$onViewCreated$9_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        _$_findCachedViewById(R.id.u4).performClick();
        AccountPrivacyView accountPrivacyView2 = (AccountPrivacyView) _$_findCachedViewById(R.id.uom);
        if (accountPrivacyView2 != null) {
            accountPrivacyView2.LIZJ(getParentAccountFlowFragment());
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialog
    public boolean onInterceptError(int i, String errorMsg, Scene scene, Step step, JSONObject extra) {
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
