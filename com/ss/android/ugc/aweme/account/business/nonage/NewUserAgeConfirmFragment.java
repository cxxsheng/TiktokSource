package com.ss.android.ugc.aweme.account.business.nonage;

import X.C1306404x9;
import X.C858660XfZ;
import X.InterfaceC1315890kEq;
import Y.ACListenerS40S0100000_2;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.gyf.barlibrary.ImmersionBar;
import com.gyf.barlibrary.SimpleImmersionFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.nonage.NewUserAgeConfirmFragment;
import com.ss.android.ugc.aweme.account.business.nonage.config.NewUserAgeConfirmSetting;
import com.ss.android.ugc.aweme.account.business.nonage.config.NewUserAgeConfirmSkipState;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.ui.dialog.AccountStatusViewDialog;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.config.TokenEnum;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class NewUserAgeConfirmFragment extends SimpleImmersionFragment implements SceneInterface {
    public final MutableLiveData<Boolean> c = new MutableLiveData<>();
    public final MutableLiveData<Boolean> d = new MutableLiveData<>();
    public AccountStatusViewDialog e;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/account/business/nonage/NewUserAgeConfirmFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "NewUserAgeConfirmFragment";
    }

    @Override // com.gyf.barlibrary.SimpleImmersionFragment, com.gyf.barlibrary.SimpleImmersionOwner
    public final boolean immersionBarEnabled() {
        return true;
    }

    @Override // com.gyf.barlibrary.SimpleImmersionOwner
    public final void initImmersionBar() {
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarDarkFont(!TiktokSkinHelper.isNightMode());
        immersionBarWith.init();
    }

    public final void uV() {
        ComplianceServiceProvider.settingsService().LIZJ("NewUserAgeConfirmFragment checkResult.");
        this.d.postValue(Boolean.TRUE);
        ComplianceServiceProvider.settingsService().LIZJ("NewUserAgeConfirmFragment checkTeenModeState.");
        ComplianceServiceProvider.settingsService().LIZIZ(new C858660XfZ(TokenEnum.PAGE_NEW_USER_AGE_CONFIRM_CHECK_RESULT).LIZJ(), new Manual(), new InterfaceC1315890kEq() { // from class: X.0VMg
            @Override // X.InterfaceC1315890kEq
            public final void onFinished() {
                if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
                    return;
                }
                final NewUserAgeConfirmFragment newUserAgeConfirmFragment = this.LIZ;
                newUserAgeConfirmFragment.getClass();
                C796530V6i.LIZIZ(new InterfaceC796550V6k() { // from class: X.0VMh
                    @Override // X.InterfaceC796550V6k
                    public final void LLJ(int i, String str) {
                        FragmentActivity activity;
                        if (i != 0) {
                            if ((i == 1 || i == 2) && (activity = newUserAgeConfirmFragment.getActivity()) != null) {
                                activity.finish();
                            }
                        } else {
                            FragmentActivity activity2 = newUserAgeConfirmFragment.getActivity();
                            if (activity2 == null) {
                                return;
                            }
                            C2376581Htt c2376581Htt = NewUserAgeConfirmSetting.LIZ;
                            DuxToast.showText(activity2, (String) NewUserAgeConfirmSetting.LJI.getValue());
                        }
                        newUserAgeConfirmFragment.d.postValue(Boolean.FALSE);
                    }
                });
            }
        });
    }

    public final void zV() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("age_window_click", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from", vV(getActivity())), TuplesKt.to("enter_method", wV(getActivity())), TuplesKt.to("click_type", "close")), "com.ss.android.ugc.aweme.account.business.nonage.NewUserAgeConfirmFragment", "com.ss.android.ugc.aweme.account.business.nonage.NewUserAgeConfirmFragment", "mobClickSkip", "()V", "0");
        xV("click_close", true);
    }

    public static String vV(FragmentActivity fragmentActivity) {
        Intent intent;
        String stringExtra;
        if (fragmentActivity == null || (intent = fragmentActivity.getIntent()) == null || (stringExtra = intent.getStringExtra("KEY_LOGIN_ENTER_FROM")) == null) {
            return "";
        }
        return stringExtra;
    }

    public static String wV(FragmentActivity fragmentActivity) {
        Intent intent;
        String stringExtra;
        if (fragmentActivity == null || (intent = fragmentActivity.getIntent()) == null || (stringExtra = intent.getStringExtra("KEY_LOGIN_ENTER_METHOD")) == null) {
            return "";
        }
        return stringExtra;
    }

    public final void xV(String str, boolean z) {
        int i = !z ? 1 : 0;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("login_click", str);
        jSONObject.put("enter_from", vV(getActivity()));
        jSONObject.put("enter_method", wV(getActivity()));
        TerminalMonitor.monitorStatusRate("monitor_login_age_window_click", i, jSONObject);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("monitorClick monitor_login_age_window_click, enterFrom=");
        sb.append(vV(getActivity()));
        sb.append(", enterMethod=");
        sb.append(wV(getActivity()));
        AccountLog.LIZJ("NewUserAgeConfirmFragment", StringBuilderCache.release(sb));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title)).setText((String) NewUserAgeConfirmSetting.LIZJ.getValue());
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.content)).setText((String) NewUserAgeConfirmSetting.LIZLLL.getValue());
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b1w)).setText((String) NewUserAgeConfirmSetting.LJ.getValue());
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bph)).setText((String) NewUserAgeConfirmSetting.LJFF.getValue());
        this.c.setValue(Boolean.valueOf(((Boolean) NewUserAgeConfirmSkipState.LIZ.getValue()).booleanValue()));
        this.c.observe(this, new C1306404x9(new ALambdaS885S0100000_1(view, 45)));
        this.d.observe(this, new C1306404x9(new ALambdaS903S0100000_19(this, 167)));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b1w), new ACListenerS40S0100000_2(this, 1265));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bph), new ACListenerS40S0100000_2(this, 1266));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yhg), new ACListenerS40S0100000_2(this, 1267));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("age_window_popup", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from", vV(getActivity())), TuplesKt.to("enter_method", wV(getActivity()))), "com.ss.android.ugc.aweme.account.business.nonage.NewUserAgeConfirmFragment", "com.ss.android.ugc.aweme.account.business.nonage.NewUserAgeConfirmFragment", "mobShowConfirm", "()V", "0");
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        int i;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (PadCommonServiceImpl.LIZJ().isPad()) {
            i = R.layout.__res_0x7f0d03e7;
        } else {
            i = R.layout.__res_0x7f0d03fa;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, i, viewGroup, false);
    }
}
