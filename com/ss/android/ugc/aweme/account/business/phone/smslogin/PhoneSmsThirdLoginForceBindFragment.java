package com.ss.android.ugc.aweme.account.business.phone.smslogin;

import X.C0V30;
import X.C0VB8;
import X.C0XNL;
import X.C794850Uzw;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MediatorLiveData;
import com.GlobalProxyLancet;
import com.aweme.account.thirdauthapi.bean.ThirdPartyAuthInfo;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.network.NetworkHelper;
import com.ss.android.ugc.aweme.account.business.ui.AccountActionState;
import com.ss.android.ugc.aweme.account.business.ui.AccountHeaderView;
import com.ss.android.ugc.aweme.account.business.ui.AccountPhoneSmsView;
import com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton;
import com.ss.android.ugc.aweme.account.business.ui.LeftAreaType;
import com.ss.android.ugc.aweme.account.business.ui.RightAreaType;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class PhoneSmsThirdLoginForceBindFragment extends BasePhoneSmsBindFragment {
    public Map<Integer, View> R = new LinkedHashMap();

    @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BasePhoneSmsBindFragment
    public final String aW() {
        return "together";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getFragmentName() {
        return "PhoneSmsThirdLoginForceBindFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BasePhoneSmsBindFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/account/business/phone/smslogin/PhoneSmsThirdLoginForceBindFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BasePhoneSmsBindFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PhoneSmsThirdLoginForceBindFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BasePhoneSmsBindFragment
    public final Scene YV() {
        return Scene.LOGIN;
    }

    @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BasePhoneSmsBindFragment
    public final Step ZV() {
        return Step.PHONE_SMS_THIRD_LOGIN_FORCE_BIND;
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
        return new Pair<>(LeftAreaType.BACK, RightAreaType.NONE);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String VV() {
        return String.valueOf(Step.PHONE_SMS_THIRD_LOGIN_FORCE_BIND.getValue());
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
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        AccountHeaderView accountHeaderView = this.A;
        if (accountHeaderView != null) {
            accountHeaderView.setInterceptLeftClick(new ALambdaS850S0100000_19(this, 284));
        }
        Bundle arguments = getArguments();
        if (arguments != null && arguments.getBoolean("is_in_hotsoon_qq_bind")) {
            ((TextView) _$_findCachedViewById(R.id.s___res_0x7f0a7f01)).setText(R.string.__res_0x7f110886);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.s_8_res_0x7f0a7efd), new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.account.business.phone.smslogin.PhoneSmsThirdLoginForceBindFragment.onViewCreated.2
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

            /* JADX WARN: Multi-variable type inference failed */
            public static void LIZ(AnonymousClass2 anonymousClass2, View view2) {
                PhoneNumberUtil.PhoneNumber phoneNumber;
                MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData;
                PhoneNumberUtil.PhoneNumber value;
                Bundle bundle2;
                String simpleName;
                MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData2;
                PhoneSmsThirdLoginForceBindFragment.this._$_findCachedViewById(R.id.s_9_res_0x7f0a7efe).setVisibility(8);
                C0VB8 c0vb8 = PhoneSmsThirdLoginForceBindFragment.this.M;
                if (c0vb8 == null || (mediatorLiveData2 = c0vb8.a) == null || (phoneNumber = mediatorLiveData2.getValue()) == null) {
                    phoneNumber = new PhoneNumberUtil.PhoneNumber();
                }
                if (!PhoneNumberUtil.LJ(phoneNumber)) {
                    PhoneSmsThirdLoginForceBindFragment phoneSmsThirdLoginForceBindFragment = PhoneSmsThirdLoginForceBindFragment.this;
                    String string = phoneSmsThirdLoginForceBindFragment.getString(R.string.__res_0x7f11b8df);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    phoneSmsThirdLoginForceBindFragment.showErrorToast(string);
                } else if (!NetworkUtils.isNetworkAvailable(PhoneSmsThirdLoginForceBindFragment.this.getContext())) {
                    PhoneSmsThirdLoginForceBindFragment phoneSmsThirdLoginForceBindFragment2 = PhoneSmsThirdLoginForceBindFragment.this;
                    String string2 = phoneSmsThirdLoginForceBindFragment2.getString(R.string.network_unavailable);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    phoneSmsThirdLoginForceBindFragment2.showErrorToast(string2);
                } else {
                    C0VB8 c0vb82 = PhoneSmsThirdLoginForceBindFragment.this.M;
                    if (c0vb82 != null && (mediatorLiveData = c0vb82.a) != null && (value = mediatorLiveData.getValue()) != null) {
                        PhoneSmsThirdLoginForceBindFragment phoneSmsThirdLoginForceBindFragment3 = PhoneSmsThirdLoginForceBindFragment.this;
                        Bundle arguments2 = phoneSmsThirdLoginForceBindFragment3.getArguments();
                        if (arguments2 != null) {
                            arguments2.putSerializable("phone_number", value);
                        }
                        phoneSmsThirdLoginForceBindFragment3.fW("next");
                        DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) phoneSmsThirdLoginForceBindFragment3._$_findCachedViewById(R.id.s_8_res_0x7f0a7efd);
                        if (duxAccountActionButton != null) {
                            duxAccountActionButton.setState(AccountActionState.LOADING);
                        }
                        FragmentActivity activity = phoneSmsThirdLoginForceBindFragment3.getActivity();
                        if (activity != null && (bundle2 = (Bundle) C0V30.LIZ(activity).getValue()) != null) {
                            ThirdPartyAuthInfo thirdPartyAuthInfo = (ThirdPartyAuthInfo) bundle2.getParcelable("third_auth_info");
                            if (thirdPartyAuthInfo == null) {
                                DuxAccountActionButton duxAccountActionButton2 = (DuxAccountActionButton) phoneSmsThirdLoginForceBindFragment3._$_findCachedViewById(R.id.s_8_res_0x7f0a7efd);
                                if (duxAccountActionButton2 != null) {
                                    duxAccountActionButton2.setState(AccountActionState.NORMAL);
                                }
                                Context context = phoneSmsThirdLoginForceBindFragment3.getContext();
                                if (context != null) {
                                    DmtToast.makeNegativeToast(context, context.getString(R.string.__res_0x7f11089c)).show();
                                }
                                AccountLog.LIZJ("PhoneSmsThirdLoginForceBindFragment", "bind phone miss THIRD_AUTH_INFO");
                            } else {
                                String string3 = bundle2.getString("not_login_ticket");
                                String str = "";
                                if (string3 == null) {
                                    string3 = "";
                                }
                                String string4 = bundle2.getString("verify_ticket");
                                if (string4 == null) {
                                    string4 = "";
                                }
                                String string5 = bundle2.getString("platform");
                                if (string5 == null) {
                                    string5 = "";
                                }
                                String string6 = bundle2.getString("profile_key");
                                if (string6 != null) {
                                    str = string6;
                                }
                                String strLIZIZ = PhoneNumberUtil.LIZIZ(value);
                                Intrinsics.checkNotNullExpressionValue(strLIZIZ, "formatNumber(...)");
                                C794850Uzw c794850Uzw = new C794850Uzw(strLIZIZ, ((AccountPhoneSmsView) phoneSmsThirdLoginForceBindFragment3._$_findCachedViewById(R.id.s___res_0x7f0a7f00)).getSmsCode(), string3, string4, string5, str, thirdPartyAuthInfo, new ALambdaS903S0100000_19(phoneSmsThirdLoginForceBindFragment3, 264), new ALambdaS903S0100000_19(phoneSmsThirdLoginForceBindFragment3, 265), new ALambdaS903S0100000_19(phoneSmsThirdLoginForceBindFragment3, 266), new ALambdaS850S0100000_19(phoneSmsThirdLoginForceBindFragment3, 285));
                                HashMap<String, String> mobParams = phoneSmsThirdLoginForceBindFragment3.getMobParams();
                                mobParams.put("button", "next");
                                mobParams.put("send_method", phoneSmsThirdLoginForceBindFragment3.f8426O);
                                NetworkHelper.LJJIL(phoneSmsThirdLoginForceBindFragment3, c794850Uzw, mobParams).LJIIL();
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
                        sb.append(anonymousClass2.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.pho11.sms.PhoneSmsThirdLoginForceBindFragment$onViewCreated$2", "com_ss_android_ugc_aweme_account_business_phone_smslogin_PhoneSmsThirdLoginForceBindFragment$onViewCreated$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }
}
