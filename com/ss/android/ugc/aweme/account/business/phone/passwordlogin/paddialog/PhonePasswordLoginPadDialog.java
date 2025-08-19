package com.ss.android.ugc.aweme.account.business.phone.passwordlogin.paddialog;

import X.C0V8G;
import X.C0VB6;
import X.C0VB8;
import X.C0VJ6;
import X.C0XNL;
import X.C793650Uy0;
import X.C793990UyY;
import X.C796060V4n;
import X.C798560VEd;
import X.C817760Vvn;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS43S0100000_6;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.AccountSpannableFactory;
import com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialog;
import com.ss.android.ugc.aweme.account.business.phone.passwordlogin.paddialog.PhonePasswordLoginPadDialog;
import com.ss.android.ugc.aweme.account.business.ui.AccountPhoneNumberInputView;
import com.ss.android.ugc.aweme.account.business.ui.AccountPrivacyView;
import com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton;
import com.ss.android.ugc.aweme.account.log.AccountLoginAlogHelper;
import com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes13.dex */
public final class PhonePasswordLoginPadDialog extends BaseAccountFlowDialog<AndroidViewModel> implements View.OnFocusChangeListener {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public C0VB8 phoneNumber;

    @Override // com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialog
    public AndroidViewModel createViewModel() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d0372;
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
    public void onDestroy() {
        super.onDestroy();
        AccountPhoneNumberInputView accountPhoneNumberInputView = (AccountPhoneNumberInputView) _$_findCachedViewById(R.id.s_p_res_0x7f0a7f12);
        if (accountPhoneNumberInputView != null) {
            accountPhoneNumberInputView.clear();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        AccountPhoneNumberInputView accountPhoneNumberInputView = (AccountPhoneNumberInputView) _$_findCachedViewById(R.id.s_p_res_0x7f0a7f12);
        if (accountPhoneNumberInputView != null) {
            accountPhoneNumberInputView.setPhoneNumberWatcher(null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.s4w);
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.setOnFocusChangeListener(null);
        }
        KeyboardUtils.dismissKeyboard(_$_findCachedViewById(R.id.s_j_res_0x7f0a7f0c));
        KeyboardUtils.dismissKeyboard(_$_findCachedViewById(R.id.s4w));
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        if (C0V8G.LIZ(this)) {
            TimonTransmit.android_view_View_postDelayed(_$_findCachedViewById(R.id.root_view), new Runnable() { // from class: X.04sH
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AppCompatEditText appCompatEditText = (AppCompatEditText) this.a._$_findCachedViewById(R.id.s_j_res_0x7f0a7f0c);
                    if (appCompatEditText != null) {
                        PhonePasswordLoginPadDialog phonePasswordLoginPadDialog = this.a;
                        if (String.valueOf(appCompatEditText.getText()).length() == 0) {
                            appCompatEditText.requestFocus();
                            KeyboardUtils.openKeyboardImplicit(appCompatEditText);
                        } else {
                            phonePasswordLoginPadDialog._$_findCachedViewById(R.id.s4w).requestFocus();
                            KeyboardUtils.openKeyboardImplicit(phonePasswordLoginPadDialog._$_findCachedViewById(R.id.s4w));
                        }
                    }
                }
            }, 500L);
        }
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.s4w);
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.setOnFocusChangeListener(this);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData;
        PhoneNumberUtil.PhoneNumber value;
        super.onStart();
        ((AccountPhoneNumberInputView) _$_findCachedViewById(R.id.s_p_res_0x7f0a7f12)).setPhoneNumberWatcher(new C0VB6() { // from class: X.0V5D
            /* JADX WARN: Removed duplicated region for block: B:29:0x006e  */
            @Override // X.C0VB6
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil.PhoneNumber r9, int r10) {
                /*
                    r8 = this;
                    com.ss.android.ugc.aweme.account.business.phone.passwordlogin.paddialog.PhonePasswordLoginPadDialog r0 = r8.LIZ
                    X.0VB8 r0 = r0.phoneNumber
                    if (r0 == 0) goto Ld
                    androidx.lifecycle.MediatorLiveData<com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil$PhoneNumber> r0 = r0.a
                    if (r0 == 0) goto Ld
                    r0.setValue(r9)
                Ld:
                    long r1 = r9.getNationalNumber()
                    r6 = 0
                    int r0 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
                    r5 = 1
                    r4 = 0
                    if (r0 <= 0) goto L6e
                    com.ss.android.ugc.aweme.account.business.phone.passwordlogin.paddialog.PhonePasswordLoginPadDialog r1 = r8.LIZ
                    r0 = 2131393984(0x7f0a7dc0, float:1.840864E38)
                    android.view.View r0 = r1._$_findCachedViewById(r0)
                    androidx.appcompat.widget.AppCompatEditText r0 = (androidx.appcompat.widget.AppCompatEditText) r0
                    if (r0 == 0) goto L6c
                    android.text.Editable r0 = r0.getText()
                L2a:
                    java.lang.String r0 = java.lang.String.valueOf(r0)
                    int r0 = r0.length()
                    if (r0 <= 0) goto L6e
                    r2 = 1
                L35:
                    com.ss.android.ugc.aweme.account.business.phone.passwordlogin.paddialog.PhonePasswordLoginPadDialog r1 = r8.LIZ
                    r0 = 2131384008(0x7f0a56c8, float:1.8388406E38)
                    android.view.View r0 = r1._$_findCachedViewById(r0)
                    com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton r0 = (com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton) r0
                    if (r0 == 0) goto L45
                    r0.setEnabled(r2)
                L45:
                    com.ss.android.ugc.aweme.account.business.phone.passwordlogin.paddialog.PhonePasswordLoginPadDialog r3 = r8.LIZ
                    long r1 = r9.getNationalNumber()
                    int r0 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
                    if (r0 > 0) goto L50
                    r5 = 0
                L50:
                    r3.updateActionDisableToastText(r5)
                    com.ss.android.ugc.aweme.account.business.phone.passwordlogin.paddialog.PhonePasswordLoginPadDialog r1 = r8.LIZ
                    r0 = 2131396562(0x7f0a87d2, float:1.8413868E38)
                    android.view.View r3 = r1._$_findCachedViewById(r0)
                    if (r3 == 0) goto L6b
                    long r1 = r9.getNationalNumber()
                    int r0 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
                    if (r0 > 0) goto L68
                    r4 = 8
                L68:
                    r3.setVisibility(r4)
                L6b:
                    return
                L6c:
                    r0 = 0
                    goto L2a
                L6e:
                    r2 = 0
                    goto L35
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0V5D.LIZ(com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil$PhoneNumber, int):void");
            }
        });
        C0VB8 c0vb8 = this.phoneNumber;
        if (c0vb8 != null && (mediatorLiveData = c0vb8.a) != null && (value = mediatorLiveData.getValue()) != null) {
            ((AccountPhoneNumberInputView) _$_findCachedViewById(R.id.s_p_res_0x7f0a7f12)).I1(value, false);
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

    public final void updateActionDisableToastText(boolean z) {
        int i;
        DuxAccountActionButton duxAccountActionButton;
        AhaUtil.Companion.getClass();
        if (z) {
            i = R.string.__res_0x7f116829;
        } else {
            i = R.string.__res_0x7f1154a6;
        }
        String strLJFF = C817760Vvn.LJFF(i);
        if (strLJFF != null && (duxAccountActionButton = (DuxAccountActionButton) _$_findCachedViewById(R.id.login)) != null) {
            duxAccountActionButton.setActionDisableToastText(strLJFF);
        }
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z) {
        String string;
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.s4m);
        if (view_$_findCachedViewById != null) {
            Editable text = ((AppCompatEditText) _$_findCachedViewById(R.id.s4w)).getText();
            int i = 0;
            if (text == null || (string = text.toString()) == null || string.length() <= 0 || !z) {
                i = 8;
            }
            view_$_findCachedViewById.setVisibility(i);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialog, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.phoneNumber = (C0VB8) ViewModelProviders.of(activity).get(C0VB8.class);
            AccountPrivacyView accountPrivacyView = (AccountPrivacyView) _$_findCachedViewById(R.id.uom);
            HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("enter_from", getEnterFrom()), TuplesKt.to("enter_method", getEnterMethod()), TuplesKt.to("login_suggest_method", getSuggestMethod()), TuplesKt.to("login_panel_type", getPanelType()));
            Lazy lazy = AccountSpannableFactory.LIZ;
            AccountPrivacyView.LJIIIIZZ(accountPrivacyView, mapHashMapOf, AccountSpannableFactory.LIZIZ(activity), null, 12);
            ((AccountPrivacyView) _$_findCachedViewById(R.id.uom)).setPrivacySpannable(AccountSpannableFactory.LJII(activity, true));
            ((TextView) _$_findCachedViewById(R.id.ip6)).setText(AccountSpannableFactory.LJFF(activity));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.close), new ACListenerS43S0100000_6(this, 391));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.anp), new ACListenerS43S0100000_6(this, 392));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("phone_login_enter_password", new C793650Uy0().LIZ, "com.ss.android.ugc.aweme.account.business.phone.passwordlogin.paddialog.PhonePasswordLoginPadDialog", "com.ss.android.ugc.aweme.account.business.phone.passwordlogin.paddialog.PhonePasswordLoginPadDialog", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "0");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.ip6), new ACListenerS40S0100000_2(this, 1300));
        TextView textView = (TextView) _$_findCachedViewById(R.id.s4w);
        C796060V4n c796060V4n = new C796060V4n();
        c796060V4n.a = new ALambdaS903S0100000_19(this, 238);
        textView.addTextChangedListener(c796060V4n);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.login), new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.account.business.phone.passwordlogin.paddialog.PhonePasswordLoginPadDialog.onViewCreated.6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, AnonymousClass6.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(AnonymousClass6 anonymousClass6, View view2) {
                PhoneNumberUtil.PhoneNumber phoneNumber;
                String simpleName;
                MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData;
                View view_$_findCachedViewById = PhonePasswordLoginPadDialog.this._$_findCachedViewById(R.id.hv7);
                if (view_$_findCachedViewById != null) {
                    view_$_findCachedViewById.setVisibility(8);
                }
                C0VB8 c0vb8 = PhonePasswordLoginPadDialog.this.phoneNumber;
                if (c0vb8 == null || (mediatorLiveData = c0vb8.a) == null || (phoneNumber = mediatorLiveData.getValue()) == null) {
                    phoneNumber = new PhoneNumberUtil.PhoneNumber();
                }
                if (!PhoneNumberUtil.LJ(phoneNumber)) {
                    C793990UyY.LIZ = "PhoneNumberIsWrong";
                    AccountLoginAlogHelper.LIZJ("", "PhoneNumberIsWrong", AccountLoginAlogHelper.ALogLoginPart.PHONE_NUMBER_INVALID, AccountLoginAlogHelper.ALogLoginMethod.PHONE_NUMBER_PASS);
                    PhonePasswordLoginPadDialog phonePasswordLoginPadDialog = PhonePasswordLoginPadDialog.this;
                    String string = phonePasswordLoginPadDialog.getString(R.string.__res_0x7f11b8df);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    phonePasswordLoginPadDialog.showErrorToast(string);
                } else {
                    AccountPrivacyView accountPrivacyView2 = (AccountPrivacyView) PhonePasswordLoginPadDialog.this._$_findCachedViewById(R.id.uom);
                    if (accountPrivacyView2 != null) {
                        PhonePasswordLoginPadDialog phonePasswordLoginPadDialog2 = PhonePasswordLoginPadDialog.this;
                        AccountPrivacyView.LJI(accountPrivacyView2, phonePasswordLoginPadDialog2, new ALambdaS850S0100000_19(phonePasswordLoginPadDialog2, 257), 2);
                    }
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass6.toString());
                        sb.append(',');
                        if (view2 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.pho11.passwordlogin.paddialog.PhonePasswordLoginPadDialog$onViewCreated$6", "com_ss_android_ugc_aweme_account_business_phone_passwordlogin_paddialog_PhonePasswordLoginPadDialog$onViewCreated$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        TextView textView2 = (TextView) _$_findCachedViewById(R.id.title);
        getArguments();
        textView2.setText(C0VJ6.LIZJ(getContext()));
        C798560VEd.LIZ((AppCompatTextView) _$_findCachedViewById(R.id.title));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.root_view), new ACListenerS40S0100000_2(this, 1301));
        ((DuxAccountActionButton) _$_findCachedViewById(R.id.login)).setEnabled(false);
        TextView textView3 = (TextView) _$_findCachedViewById(R.id.s4w);
        C796060V4n c796060V4n2 = new C796060V4n();
        c796060V4n2.a = new ALambdaS903S0100000_19(this, 239);
        textView3.addTextChangedListener(c796060V4n2);
        ((TextView) _$_findCachedViewById(R.id.s_j_res_0x7f0a7f0c)).setImeOptions(5);
        ((TextView) _$_findCachedViewById(R.id.s4w)).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.0V5S
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView4, int i, KeyEvent keyEvent) {
                View view_$_findCachedViewById = this.a._$_findCachedViewById(R.id.login);
                if (view_$_findCachedViewById != null) {
                    return view_$_findCachedViewById.performClick();
                }
                return false;
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.s4m), new ACListenerS40S0100000_2(this, 1299));
        _$_findCachedViewById(R.id.s4w).setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: X.0V5R
            /* JADX WARN: Removed duplicated region for block: B:11:0x0029  */
            @Override // android.view.View.OnFocusChangeListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onFocusChange(android.view.View r4, boolean r5) {
                /*
                    r3 = this;
                    com.ss.android.ugc.aweme.account.business.phone.passwordlogin.paddialog.PhonePasswordLoginPadDialog r1 = r3.a
                    r0 = 2131393974(0x7f0a7db6, float:1.840862E38)
                    android.view.View r2 = r1._$_findCachedViewById(r0)
                    if (r2 == 0) goto L28
                    if (r5 == 0) goto L29
                    com.ss.android.ugc.aweme.account.business.phone.passwordlogin.paddialog.PhonePasswordLoginPadDialog r1 = r3.a
                    r0 = 2131393984(0x7f0a7dc0, float:1.840864E38)
                    android.view.View r0 = r1._$_findCachedViewById(r0)
                    androidx.appcompat.widget.AppCompatEditText r0 = (androidx.appcompat.widget.AppCompatEditText) r0
                    android.text.Editable r0 = r0.getText()
                    r1 = 0
                    if (r0 == 0) goto L29
                    int r0 = r0.length()
                    if (r0 <= 0) goto L29
                L25:
                    r2.setVisibility(r1)
                L28:
                    return
                L29:
                    r1 = 8
                    goto L25
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0V5R.onFocusChange(android.view.View, boolean):void");
            }
        });
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        appendCommonParams(c793650Uy0, MapsKt__MapsKt.hashMapOf(TuplesKt.to("login_suggest_method", "password"), TuplesKt.to("phone_password_show", ProfileManager.VERSION)));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("login_notify", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.phone.passwordlogin.paddialog.PhonePasswordLoginPadDialog", "com.ss.android.ugc.aweme.account.business.phone.passwordlogin.paddialog.PhonePasswordLoginPadDialog", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "0");
        AccountPrivacyView accountPrivacyView2 = (AccountPrivacyView) _$_findCachedViewById(R.id.uom);
        if (accountPrivacyView2 != null) {
            accountPrivacyView2.LIZJ(getParentAccountFlowFragment());
        }
    }
}
