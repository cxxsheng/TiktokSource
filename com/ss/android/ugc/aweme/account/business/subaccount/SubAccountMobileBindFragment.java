package com.ss.android.ugc.aweme.account.business.subaccount;

import X.C0VB6;
import X.C0VB8;
import X.C0VGF;
import X.C0XNL;
import Y.AActionS583S0100000_19;
import Y.AConsumerS106S0100000_19;
import android.os.Bundle;
import android.text.Editable;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.MediatorLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.network.NetworkHelper;
import com.ss.android.ugc.aweme.account.business.phone.smslogin.BasePhoneSmsBindFragment;
import com.ss.android.ugc.aweme.account.business.popview.SubAccountBackupDialogSettings;
import com.ss.android.ugc.aweme.account.business.popview.SubAccountConfigData;
import com.ss.android.ugc.aweme.account.business.ui.AccountActionState;
import com.ss.android.ugc.aweme.account.business.ui.AccountPhoneNumberInputView;
import com.ss.android.ugc.aweme.account.business.ui.AccountPhoneSmsView;
import com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton;
import com.ss.android.ugc.aweme.account.business.ui.LeftAreaType;
import com.ss.android.ugc.aweme.account.business.ui.RightAreaType;
import com.ss.android.ugc.aweme.account.utils.AccountMobHelper;
import com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class SubAccountMobileBindFragment extends BasePhoneSmsBindFragment {
    public Map<Integer, View> R = new LinkedHashMap();

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getFragmentName() {
        return "SubAccountMobileBindFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BasePhoneSmsBindFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/account/business/subaccount/SubAccountMobileBindFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BasePhoneSmsBindFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "SubAccountMobileBindFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BasePhoneSmsBindFragment
    public final Scene YV() {
        return Scene.BIND_PHONE;
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BasePhoneSmsBindFragment
    public final Step ZV() {
        return Step.SUB_ACCOUNT_BIND_PHONE_UNBIND_SAFE;
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BasePhoneSmsBindFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void _$_clearFindViewByIdCache() {
        this.R.clear();
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BasePhoneSmsBindFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final Pair<LeftAreaType, RightAreaType> SV() {
        return new Pair<>(LeftAreaType.NONE, RightAreaType.SKIP);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String VV() {
        return String.valueOf(Step.SUB_ACCOUNT_BIND_PHONE_UNBIND_SAFE.getValue());
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BasePhoneSmsBindFragment
    public final void eW() {
        AccountMobHelper.LJ(getEnterFrom(), AccountMobHelper.LIZLLL(), "sms_bind", LiveAudienceAvatarConfig.DEFAULT, "change_new_bind", null);
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BasePhoneSmsBindFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData;
        PhoneNumberUtil.PhoneNumber value;
        Editable text;
        DmtEditText editText;
        super.onStart();
        C0VB8 c0vb8 = this.M;
        if (c0vb8 != null && (mediatorLiveData = c0vb8.a) != null && (value = mediatorLiveData.getValue()) != null) {
            boolean z = false;
            ((AccountPhoneNumberInputView) _$_findCachedViewById(R.id.s___res_0x7f0a7eff)).I1(value, false);
            DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) _$_findCachedViewById(R.id.s_8_res_0x7f0a7efd);
            if (PhoneNumberUtil.LJ(value)) {
                AccountPhoneSmsView accountPhoneSmsView = (AccountPhoneSmsView) _$_findCachedViewById(R.id.s___res_0x7f0a7f00);
                if (accountPhoneSmsView != null && (editText = accountPhoneSmsView.getEditText()) != null) {
                    text = editText.getText();
                } else {
                    text = null;
                }
                if (String.valueOf(text).length() == 4) {
                    z = true;
                }
            }
            duxAccountActionButton.setEnabled(z);
        }
        ((AccountPhoneNumberInputView) _$_findCachedViewById(R.id.s___res_0x7f0a7eff)).setPhoneNumberWatcher(new C0VB6() { // from class: X.0V4M
            /* JADX WARN: Removed duplicated region for block: B:22:0x0058  */
            @Override // X.C0VB6
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil.PhoneNumber r5, int r6) {
                /*
                    r4 = this;
                    com.ss.android.ugc.aweme.account.business.subaccount.SubAccountMobileBindFragment r0 = r4.LIZ
                    X.0VB8 r0 = r0.M
                    if (r0 == 0) goto Ld
                    androidx.lifecycle.MediatorLiveData<com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil$PhoneNumber> r0 = r0.a
                    if (r0 == 0) goto Ld
                    r0.setValue(r5)
                Ld:
                    com.ss.android.ugc.aweme.account.business.subaccount.SubAccountMobileBindFragment r1 = r4.LIZ
                    r0 = 2131394301(0x7f0a7efd, float:1.8409282E38)
                    android.view.View r3 = r1._$_findCachedViewById(r0)
                    com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton r3 = (com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton) r3
                    boolean r0 = com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil.LJ(r5)
                    r2 = 2131394304(0x7f0a7f00, float:1.8409289E38)
                    if (r0 == 0) goto L58
                    com.ss.android.ugc.aweme.account.business.subaccount.SubAccountMobileBindFragment r0 = r4.LIZ
                    android.view.View r0 = r0._$_findCachedViewById(r2)
                    com.ss.android.ugc.aweme.account.business.ui.AccountPhoneSmsView r0 = (com.ss.android.ugc.aweme.account.business.ui.AccountPhoneSmsView) r0
                    if (r0 == 0) goto L56
                    com.bytedance.ies.dmt.ui.widget.DmtEditText r0 = r0.getEditText()
                    if (r0 == 0) goto L56
                    android.text.Editable r0 = r0.getText()
                L35:
                    java.lang.String r0 = java.lang.String.valueOf(r0)
                    int r1 = r0.length()
                    r0 = 4
                    if (r1 != r0) goto L58
                    r0 = 1
                L41:
                    r3.setEnabled(r0)
                    com.ss.android.ugc.aweme.account.business.subaccount.SubAccountMobileBindFragment r0 = r4.LIZ
                    android.view.View r1 = r0._$_findCachedViewById(r2)
                    com.ss.android.ugc.aweme.account.business.ui.AccountPhoneSmsView r1 = (com.ss.android.ugc.aweme.account.business.ui.AccountPhoneSmsView) r1
                    if (r1 == 0) goto L55
                    boolean r0 = com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil.LJ(r5)
                    r1.setPhoneNumberIsAvailable(r0)
                L55:
                    return
                L56:
                    r0 = 0
                    goto L35
                L58:
                    r0 = 0
                    goto L41
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0V4M.LIZ(com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil$PhoneNumber, int):void");
            }
        });
        AccountPhoneSmsView accountPhoneSmsView2 = (AccountPhoneSmsView) _$_findCachedViewById(R.id.s___res_0x7f0a7f00);
        if (accountPhoneSmsView2 != null) {
            accountPhoneSmsView2.setOnSmsCodeWatcher(new C0VGF() { // from class: X.0V4N
                @Override // X.C0VGF
                public final void LIZ(String str) {
                    boolean z2;
                    C0VB8 c0vb82;
                    MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData2;
                    PhoneNumberUtil.PhoneNumber value2;
                    DuxAccountActionButton duxAccountActionButton2 = (DuxAccountActionButton) this.LIZ._$_findCachedViewById(R.id.s_8_res_0x7f0a7efd);
                    if (str.length() == 4 && (c0vb82 = this.LIZ.M) != null && (mediatorLiveData2 = c0vb82.a) != null && (value2 = mediatorLiveData2.getValue()) != null && value2.getNationalNumber() > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    duxAccountActionButton2.setEnabled(z2);
                    this.LIZ._$_findCachedViewById(R.id.s_9_res_0x7f0a7efe).setVisibility(8);
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BasePhoneSmsBindFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final View _$_findCachedViewById(int i) {
        if (this.R == null) {
            this.R = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.R.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.R.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BasePhoneSmsBindFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        String bindPageTitle;
        String bindPageSubTitle;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        String str = "";
        ((DuxAccountActionButton) _$_findCachedViewById(R.id.s_8_res_0x7f0a7efd)).LJ(getString(R.string.__res_0x7f1130a6), "", null);
        TextView textView = (TextView) _$_findCachedViewById(R.id.s___res_0x7f0a7f02);
        SubAccountConfigData subAccountConfigDataLIZ = SubAccountBackupDialogSettings.LIZ();
        if (subAccountConfigDataLIZ == null || (bindPageTitle = subAccountConfigDataLIZ.getBindPageTitle()) == null) {
            bindPageTitle = "";
        }
        textView.setText(bindPageTitle);
        TextView textView2 = (TextView) _$_findCachedViewById(R.id.s___res_0x7f0a7f01);
        SubAccountConfigData subAccountConfigDataLIZ2 = SubAccountBackupDialogSettings.LIZ();
        if (subAccountConfigDataLIZ2 != null && (bindPageSubTitle = subAccountConfigDataLIZ2.getBindPageSubTitle()) != null) {
            str = bindPageSubTitle;
        }
        textView2.setText(str);
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.s___res_0x7f0a7f00);
        if (view_$_findCachedViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.account.business.subaccount.SubAccountMobileBindFragment.onViewCreated.1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, AnonymousClass1.class.getName());
                        LIZ(this, view2);
                    }
                }

                public static void LIZ(AnonymousClass1 anonymousClass1, View view2) {
                    MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData;
                    PhoneNumberUtil.PhoneNumber value;
                    String simpleName;
                    if (!((AccountPhoneSmsView) SubAccountMobileBindFragment.this._$_findCachedViewById(R.id.s___res_0x7f0a7f00)).E1()) {
                        SubAccountMobileBindFragment subAccountMobileBindFragment = SubAccountMobileBindFragment.this;
                        String string = subAccountMobileBindFragment.getString(R.string.__res_0x7f11b7ee);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        subAccountMobileBindFragment.showErrorToast(string);
                    } else {
                        SubAccountMobileBindFragment.this._$_findCachedViewById(R.id.s_9_res_0x7f0a7efe).setVisibility(8);
                        if (!NetworkUtils.isNetworkAvailable(SubAccountMobileBindFragment.this.getContext())) {
                            SubAccountMobileBindFragment subAccountMobileBindFragment2 = SubAccountMobileBindFragment.this;
                            String string2 = subAccountMobileBindFragment2.getString(R.string.network_unavailable);
                            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                            subAccountMobileBindFragment2.showErrorToast(string2);
                        } else {
                            C0VB8 c0vb8 = SubAccountMobileBindFragment.this.M;
                            if (c0vb8 != null && (mediatorLiveData = c0vb8.a) != null && (value = mediatorLiveData.getValue()) != null) {
                                SubAccountMobileBindFragment subAccountMobileBindFragment3 = SubAccountMobileBindFragment.this;
                                String strLIZIZ = PhoneNumberUtil.LIZIZ(value);
                                Intrinsics.checkNotNullExpressionValue(strLIZIZ, "formatNumber(...)");
                                subAccountMobileBindFragment3.getClass();
                                NetworkHelper.LJJIIJZLJL(subAccountMobileBindFragment3, strLIZIZ, Scene.BIND_PHONE, Step.SUB_ACCOUNT_BIND_PHONE_UNBIND_SAFE, null, null, 0, false, null, null, null, false, null, null, null, null, 65520).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(subAccountMobileBindFragment3, 310), 92)).LJIIL();
                            }
                        }
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(anonymousClass1.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.sub5.SubAccountMobileBindFragment$onViewCreated$1", "com_ss_android_ugc_aweme_account_business_subaccount_SubAccountMobileBindFragment$onViewCreated$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        ((DuxAccountActionButton) _$_findCachedViewById(R.id.s_8_res_0x7f0a7efd)).setEnabled(false);
        AccountPhoneSmsView accountPhoneSmsView = (AccountPhoneSmsView) _$_findCachedViewById(R.id.s___res_0x7f0a7f00);
        if (accountPhoneSmsView != null) {
            accountPhoneSmsView.setPhoneNumberIsAvailable(false);
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.s_8_res_0x7f0a7efd);
        if (view_$_findCachedViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById2, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.account.business.subaccount.SubAccountMobileBindFragment.onViewCreated.2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, AnonymousClass2.class.getName());
                        LIZ(this, view2);
                    }
                }

                public static void LIZ(AnonymousClass2 anonymousClass2, View view2) {
                    MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData;
                    PhoneNumberUtil.PhoneNumber value;
                    SubAccountMobileBindFragment.this._$_findCachedViewById(R.id.s_9_res_0x7f0a7efe).setVisibility(8);
                    String simpleName = null;
                    if (!NetworkUtils.isNetworkAvailable(SubAccountMobileBindFragment.this.getContext())) {
                        SubAccountMobileBindFragment subAccountMobileBindFragment = SubAccountMobileBindFragment.this;
                        String string = subAccountMobileBindFragment.getString(R.string.network_unavailable);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        subAccountMobileBindFragment.showErrorToast(string);
                    } else {
                        ((DuxAccountActionButton) SubAccountMobileBindFragment.this._$_findCachedViewById(R.id.s_8_res_0x7f0a7efd)).setState(AccountActionState.LOADING);
                        C0VB8 c0vb8 = SubAccountMobileBindFragment.this.M;
                        if (c0vb8 != null && (mediatorLiveData = c0vb8.a) != null && (value = mediatorLiveData.getValue()) != null) {
                            SubAccountMobileBindFragment subAccountMobileBindFragment2 = SubAccountMobileBindFragment.this;
                            AccountMobHelper.LJII(subAccountMobileBindFragment2.getEnterFrom(), AccountMobHelper.LIZLLL(), "sms_bind", LiveAudienceAvatarConfig.DEFAULT, "change_new_bind", null);
                            String strLIZIZ = PhoneNumberUtil.LIZIZ(value);
                            Intrinsics.checkNotNullExpressionValue(strLIZIZ, "formatNumber(...)");
                            NetworkHelper.LJIJJLI(subAccountMobileBindFragment2, strLIZIZ, ((AccountPhoneSmsView) subAccountMobileBindFragment2._$_findCachedViewById(R.id.s___res_0x7f0a7f00)).getSmsCode(), null).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(subAccountMobileBindFragment2, 311), 92)).doOnComplete(new AActionS583S0100000_19(subAccountMobileBindFragment2, 89)).LJIIL();
                        }
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(anonymousClass2.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.sub5.SubAccountMobileBindFragment$onViewCreated$2", "com_ss_android_ugc_aweme_account_business_subaccount_SubAccountMobileBindFragment$onViewCreated$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }
}
