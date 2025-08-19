package com.ss.android.ugc.aweme.account.business.bindmobile;

import X.C0VB8;
import X.C0VHG;
import X.C0VHP;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C793650Uy0;
import X.C795670V3a;
import X.C796440V5z;
import X.C798280VDb;
import X.C800130VKe;
import X.C800460VLl;
import Y.ACListenerS56S0100000_19;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.onekey.OneKeyBindAfterThirdPartyLoginFragment;
import com.ss.android.ugc.aweme.account.business.onekey.OneKeyBindFragment;
import com.ss.android.ugc.aweme.account.business.onekey.OneKeyBindHalfScreenFragment;
import com.ss.android.ugc.aweme.account.business.phone.maillogin.SafeMobileBindFragment;
import com.ss.android.ugc.aweme.account.business.phone.smslogin.BasePhoneSmsBindFragment;
import com.ss.android.ugc.aweme.account.business.phone.smslogin.PhoneSmsBindAfterThirdPartyLoginFragment;
import com.ss.android.ugc.aweme.account.business.phone.smslogin.PhoneSmsBindInputPhoneFragment;
import com.ss.android.ugc.aweme.account.business.phone.smslogin.PhoneSmsBindInputSmsFragment;
import com.ss.android.ugc.aweme.account.business.subaccount.SubAccountMobileBindFragment;
import com.ss.android.ugc.aweme.account.business.ui.LeftAreaType;
import com.ss.android.ugc.aweme.account.business.ui.RightAreaType;
import com.ss.android.ugc.aweme.account.service.IBindService;
import com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes13.dex */
public final class DYBindMobileActivity extends BaseAccountFlowActivity {
    public Bundle g;
    public final boolean h = true;

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity
    public final boolean h4() {
        return this.h;
    }

    public final Bundle t4() {
        Bundle bundle = this.g;
        if (bundle != null) {
            return bundle;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bundleExtras");
        return null;
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // android.app.Activity
    public final void finish() {
        int i;
        super.finish();
        boolean zIsPhoneBinded = C800460VLl.LIZJ().isPhoneBinded();
        if (zIsPhoneBinded) {
            i = 1;
        } else {
            i = 2;
        }
        C800460VLl.LJIIL(7, i, getIntent().getExtras());
        C800130VKe.LIZ(new IBindService.BindEvent(zIsPhoneBinded));
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ac.bu.bin2.DYBindMobileActivity", "com_ss_android_ugc_aweme_account_business_bindmobile_DYBindMobileActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ac.bu.bin2.DYBindMobileActivity", "com_ss_android_ugc_aweme_account_business_bindmobile_DYBindMobileActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Subscribe
    public final void onCloseBindPageEvent(C0VHG event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Activity[] activityArrLIZ = AhaUtil.Companion.activity().LIZ();
        if (activityArrLIZ != null && ArraysKt___ArraysKt.contains((DYBindMobileActivity[]) activityArrLIZ, this)) {
            List listReversed = ArraysKt___ArraysKt.reversed(activityArrLIZ);
            int size = listReversed.size();
            for (int i = 0; i < size; i++) {
                Activity activity = (Activity) listReversed.get(i);
                if (activity instanceof DYBindMobileActivity) {
                    break;
                }
                if (activity != null) {
                    activity.finish();
                }
            }
        }
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity
    public final void k4(Bundle bundle) {
        boolean z;
        boolean z2;
        boolean zBooleanValue = 0;
        if (bundle != null) {
            z = bundle.getBoolean("is_safe_mobile_modify", false);
            z2 = bundle.getBoolean("is_business_account");
        } else {
            z = false;
            z2 = false;
        }
        if (z2) {
            DuxToast.showText(this, R.string.__res_0x7f1166e8);
        } else if (z) {
            DuxToast.showText(this, R.string.__res_0x7f11770f);
        } else if (AccountProxyService.userService().isAccountHasSafeMobile()) {
            DuxToast.showText(this, R.string.__res_0x7f113891);
        } else {
            DuxToast.showText(this, R.string.__res_0x7f1166e8);
        }
        Boolean value = ((C798280VDb) ViewModelProviders.of(this).get(C798280VDb.class)).a.getValue();
        if (value != null) {
            zBooleanValue = value.booleanValue();
        }
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        int i = !zBooleanValue;
        c793650Uy0.LIZ(i, "status");
        c793650Uy0.LJFF("enter_from", "bind_quick");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("has_manually_agreed_login_policy", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.bindmobile.DYBindMobileActivity", "com.ss.android.ugc.aweme.account.business.bindmobile.DYBindMobileActivity", "mobIsManuallyAgreedLoginPolicy", "()V", "0");
        C0VHP.LJIILIIL(i, "bind_quick");
        IGoldBoosterService iGoldBoosterServiceLIZ = GoldBoosterDowngradeImpl.LIZ();
        if (iGoldBoosterServiceLIZ != null) {
            iGoldBoosterServiceLIZ.onBindMobileSuccess();
        }
        finish();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String string;
        Bundle extras;
        Bundle extras2;
        String name = DYBindMobileActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        Bundle extras3 = getIntent().getExtras();
        if (extras3 == null || (string = extras3.getString("enter_from")) == null) {
            string = "";
        }
        if (string.length() == 0 && (extras2 = getIntent().getExtras()) != null) {
            extras2.putString("enter_from", "router");
        }
        Bundle extras4 = getIntent().getExtras();
        if (extras4 == null) {
            extras4 = new Bundle();
        }
        j4(extras4);
        Bundle extras5 = getIntent().getExtras();
        if (extras5 == null) {
            extras5 = new Bundle();
        }
        this.g = extras5;
        Intent intent = getIntent();
        if (intent != null && !intent.hasExtra("current_scene") && (extras = getIntent().getExtras()) != null) {
            extras.putInt("current_scene", Scene.BIND_PHONE.getValue());
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity
    public final void j4(Bundle bundle) {
        boolean z;
        int value;
        BaseAccountFlowFragment subAccountMobileBindFragment;
        if (bundle != null && bundle.containsKey("restart_bind_phone")) {
            z = true;
        } else {
            z = false;
        }
        int i = -1;
        if (z) {
            PhoneSmsBindInputPhoneFragment phoneSmsBindInputPhoneFragment = new PhoneSmsBindInputPhoneFragment();
            bundle.remove("restart_bind_phone");
            bundle.putInt("last_page_jump_here", bundle.getInt("current_show_page", -1));
            bundle.putInt("current_show_page", phoneSmsBindInputPhoneFragment.EV().getValue());
            bundle.remove("next_page_need_to_jump");
            if (getIntent().hasExtra("the_flow_can_be_jumped_over")) {
                getIntent().removeExtra("the_flow_can_be_jumped_over");
            }
            MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData = ((C0VB8) ViewModelProviders.of(this).get(C0VB8.class)).a;
            C796440V5z.LJIILJJIL = mediatorLiveData.getValue();
            mediatorLiveData.setValue(null);
            q4(phoneSmsBindInputPhoneFragment, bundle);
            return;
        }
        C795670V3a c795670V3a = Step.Companion;
        if (bundle != null) {
            value = bundle.getInt("next_page_need_to_jump", Step.ONE_KEY_BIND.getValue());
        } else {
            value = Step.ONE_KEY_BIND.getValue();
        }
        c795670V3a.getClass();
        Step stepLIZ = C795670V3a.LIZ(value);
        if (bundle != null) {
            i = bundle.getInt("current_show_page", -1);
        } else {
            bundle = new Bundle();
        }
        Step step = Step.SAFE_MOBILE_BIND;
        if (stepLIZ == step) {
            bundle.putInt("current_scene", Scene.BIND_SAFE_PHONE.getValue());
        }
        bundle.putInt("last_page_jump_here", i);
        bundle.putInt("current_show_page", stepLIZ.getValue());
        bundle.remove("next_page_need_to_jump");
        Bundle extras = getIntent().getExtras();
        Step step2 = Step.ONE_KEY_BIND;
        if (stepLIZ == step2 && extras != null && extras.getBoolean("one_key_bind_half_screen_force")) {
            subAccountMobileBindFragment = new OneKeyBindHalfScreenFragment();
        } else if (stepLIZ == step2 && extras != null && extras.getBoolean("the_flow_can_be_jumped_over")) {
            subAccountMobileBindFragment = new OneKeyBindAfterThirdPartyLoginFragment();
        } else if (stepLIZ == step2) {
            subAccountMobileBindFragment = new OneKeyBindFragment();
        } else if (extras != null && extras.getBoolean("the_flow_can_be_jumped_over")) {
            subAccountMobileBindFragment = new PhoneSmsBindAfterThirdPartyLoginFragment();
        } else if (stepLIZ == Step.PHONE_SMS_BIND_PHONE) {
            subAccountMobileBindFragment = new PhoneSmsBindInputPhoneFragment();
        } else if (stepLIZ == Step.PHONE_SMS_BIND_SMS) {
            subAccountMobileBindFragment = new PhoneSmsBindInputSmsFragment();
        } else if (stepLIZ == step) {
            subAccountMobileBindFragment = new SafeMobileBindFragment();
        } else if (stepLIZ == Step.SUB_ACCOUNT_BIND_PHONE_UNBIND_SAFE) {
            subAccountMobileBindFragment = new SubAccountMobileBindFragment();
        } else {
            subAccountMobileBindFragment = new BasePhoneSmsBindFragment() { // from class: X.0V4G
                public Map<Integer, View> R = new LinkedHashMap();

                @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BasePhoneSmsBindFragment
                public final String aW() {
                    return "together";
                }

                @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
                public final String getFragmentName() {
                    return "PhoneSmsBindFragment";
                }

                @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BasePhoneSmsBindFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                public final String getSceneFullName() {
                    return "com/ss/android/ugc/aweme/account/business/phone/smslogin/PhoneSmsBindFragment";
                }

                @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BasePhoneSmsBindFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                public final String getSceneSimpleName() {
                    return "PhoneSmsBindFragment";
                }

                @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BasePhoneSmsBindFragment
                public final Scene YV() {
                    return Scene.BIND_PHONE;
                }

                @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BasePhoneSmsBindFragment
                public final Step ZV() {
                    return Step.PHONE_BIND;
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
                    return String.valueOf(Step.PHONE_SMS_BIND.getValue());
                }

                @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BasePhoneSmsBindFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
                public final View _$_findCachedViewById(int i2) {
                    if (this.R == null) {
                        this.R = new LinkedHashMap();
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.R.get(Integer.valueOf(i2));
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
                        View view = getView();
                        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i2)) != null) {
                            this.R.put(Integer.valueOf(i2), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                        } else {
                            return null;
                        }
                    }
                    return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                }

                @Override // com.ss.android.ugc.aweme.account.business.phone.smslogin.BasePhoneSmsBindFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
                public final void onViewCreated(View view, Bundle bundle2) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    super.onViewCreated(view, bundle2);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.s_8_res_0x7f0a7efd), new ACListenerS56S0100000_19(this, 24));
                }
            };
        }
        q4(subAccountMobileBindFragment, bundle);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), DYBindMobileActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
