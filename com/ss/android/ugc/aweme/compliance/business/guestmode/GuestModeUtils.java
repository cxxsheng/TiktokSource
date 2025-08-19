package com.ss.android.ugc.aweme.compliance.business.guestmode;

import X.C0FPH;
import X.C1105290elA;
import Y.AConsumerS131S0100000_44;
import android.content.Context;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.applog.AppLog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.event.GuestModeChangeEvent;
import com.ss.android.ugc.aweme.compliance.business.guestmode.GuestModeUtils;
import com.ss.android.ugc.aweme.compliance.business.guestmode.api.GuestModeApi;
import com.ss.android.ugc.aweme.compliance.business.guestmode.service.DefaultGuestModeUIService;
import com.ss.android.ugc.aweme.compliance.business.guestmode.service.IGuestModeUIService;
import com.ss.android.ugc.aweme.compliance.business.guestmode.ui.ExitGuestModeDialog;
import com.ss.android.ugc.aweme.compliance.business.guestmode.ui.PrivacyDialogRefuseExitGuestModeDialog;
import com.ss.android.ugc.aweme.compliance.business.guestmode.ui.PrivacyDialogRefuseExitGuestModeDialogPreinstall;
import com.ss.android.ugc.aweme.compliance.business.recommend.model.IPrivacySettingApi;
import com.ss.android.ugc.aweme.compliance.common.ComplianceManager;
import com.ss.android.ugc.aweme.sec.SecApiImpl;
import com.ss.android.ugc.aweme.serviceimpl.CommonFeedServiceImpl;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.IBDNetworkTagContextProvider;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS48S0010000_44;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class GuestModeUtils {
    public static boolean LIZ;

    public static void LIZ() {
        LIZIZ(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.compliance.business.guestmode.GuestModeUtils$exitGuestMode$1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 1;
            }
        }, false);
        ComplianceManager complianceManager = ComplianceManager.LIZ;
        ComplianceManager.LJIILL(false);
        ComplianceManager.LJIILLIIL(null);
        AppLog.setTouristMode(false);
        SecApiImpl.LIZ().setCollectMode(false, ComplianceServiceProvider.teenModeService().isTeenModeON(), true);
        CommonFeedServiceImpl.LJJJ().exitGuestMode();
        MainServiceImpl.createIMainServicebyMonsterPlugin(false).closeGuestMode();
        if (!SettingsManager.getInstance().getBooleanValue("enable_change_request_permission_time", true)) {
            MainServiceImpl.createIMainServicebyMonsterPlugin(false).requestPermission();
        } else {
            MainServiceImpl.createIMainServicebyMonsterPlugin(false).needHandleAfterPrivacy(true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("exit_guest_mode_flag_repo", 0).storeBoolean("just_exit_guest_mode", true);
        }
        EventBusWrapper.postSticky(new GuestModeChangeEvent(false));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("status", 0);
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("basic_mode_status", jSONObject, "com.ss.android.ugc.aweme.compliance.business.guestmode.GuestModeUtils", "com.ss.android.ugc.aweme.compliance.business.guestmode.GuestModeUtils", "report", "(Z)V", "0");
        ComplianceServiceProvider.teenModeService().restartApp();
    }

    public static void LIZJ(final Context context) {
        IGuestModeUIService iGuestModeUIServiceLIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        if (LIZ) {
            return;
        }
        LIZ = true;
        try {
            C1105290elA c1105290elA = GuestModeApi.LIZ;
            BDNetworkTagContextProviderAdapter bDNetworkTagContextProviderAdapter = new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.compliance.business.guestmode.GuestModeUtils$showGuestModeExitDialog$1
                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                public final int triggerType() {
                    return 1;
                }
            };
            c1105290elA.getClass();
            C1105290elA.LIZ(bDNetworkTagContextProviderAdapter, 8);
            if (context instanceof FragmentActivity) {
                ((FragmentActivity) context).getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.05M8
                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                        if (event == Lifecycle.Event.ON_DESTROY) {
                            onDestroy();
                        }
                    }

                    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                    public final void onDestroy() {
                        GuestModeUtils.LIZ = false;
                        ((ComponentActivity) context).getLifecycle().removeObserver(this);
                    }
                });
            }
            if (!AppContextManager.INSTANCE.isPreinstall()) {
                Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IGuestModeUIService.class, false);
                if (serviceFromMap != null) {
                    iGuestModeUIServiceLIZ = (IGuestModeUIService) serviceFromMap;
                } else {
                    iGuestModeUIServiceLIZ = DefaultGuestModeUIService.LIZ();
                }
                if (iGuestModeUIServiceLIZ.isDouyinos()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new PrivacyDialogRefuseExitGuestModeDialog(context));
                    return;
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new ExitGuestModeDialog(context));
                    return;
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new PrivacyDialogRefuseExitGuestModeDialogPreinstall(context));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.bu.gue1.gue26", "sguemod1exidi", "java/lang/Exception", ProfileManager.VERSION);
            LIZ = false;
        }
    }

    public static void LIZIZ(IBDNetworkTagContextProvider provider, boolean z) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        IPrivacySettingApi.LIZ.getClass();
        C0FPH.LIZ(provider, z, 40).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS131S0100000_44((Function1) new ALambdaS48S0010000_44(z, 0), 27), new AConsumerS131S0100000_44((Function1) AFLambdaS356S0000000_4.get$arr$(218), 27));
    }
}
