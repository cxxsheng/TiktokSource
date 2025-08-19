package com.ss.android.ugc.aweme.cjpay.hostimpl;

import X.AnonymousClass0414;
import X.AnonymousClass0415;
import X.C033X;
import X.C033Y;
import X.C0I8S;
import X.C1258760ikh;
import X.C12DU;
import X.C12F0;
import X.C1523100pd3;
import X.C2249061Cth;
import X.C802850VUq;
import X.C835880Wjv;
import X.C997103oM;
import X.InterfaceC19525711Kq;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.SpecialEffectsController;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.base.adapter.TTCJPayLoadingAdapter;
import com.android.ttcjpaysdk.base.adapter.TTCJPayToastAdapter;
import com.bytedance.caijing.sdk.infra.base.api.env.CJHostService;
import com.bytedance.caijing.sdk.infra.base.api.env.IDidCheckControl;
import com.bytedance.caijing.sdk.infra.base.api.env.IHostEnvController;
import com.bytedance.caijing.sdk.infra.base.api.env.IHostUpdateDialogCallback;
import com.bytedance.caijing.sdk.infra.base.api.env.ILarkSSOAuthCallback;
import com.bytedance.caijing.sdk.infra.base.api.env.INetEnv;
import com.bytedance.caijing.sdk.infra.base.api.env.OnAppBackGroundListener;
import com.bytedance.caijing.sdk.infra.base.api.env.plugin.PluginState;
import com.bytedance.caijing.sdk.infra.base.core.support.CJCallback;
import com.bytedance.caijing.sdk.infra.base.core.support.CJResult;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.network.NetworkCommonParams;
import com.ss.android.common.applog.AppLog;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.api.ICJApiService;
import com.ss.android.ugc.aweme.cjpay.CJApiServiceImpl;
import com.ss.android.ugc.aweme.cjpay.DidCheckControl;
import com.ss.android.ugc.aweme.cjpay.LarkSSOAuthActivity;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.impl.AppUpdateService;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.lego.utils.ProcessUtils;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.service.IPerfService;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes35.dex */
public final class CJHostServiceImpl implements CJHostService {
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(187));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(402));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(383));

    @Override // com.bytedance.caijing.sdk.infra.base.api.env.CJHostService
    public final String getPackageName() {
        return "com.ss.android.ugc.aweme.cjpay";
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.env.CJHostService
    public final boolean hostIsDebug() {
        return false;
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.env.CJHostService
    public final boolean isFollowSystemTheme() {
        return true;
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.env.CJHostService
    public final IDidCheckControl getDidCheckControl() {
        return DidCheckControl.LIZ;
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.env.CJHostService
    public final IHostEnvController getEnvController() {
        return CJHostEnvController.LIZ;
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.env.CJHostService
    public final INetEnv getNetEnvHelper() {
        return C12DU.a;
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.env.CJHostService
    public final Activity[] getActivityStack() {
        return ActivityStack.getActivityStack();
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.env.CJHostService
    public final long getColdBootBeginMs() {
        return C997103oM.LIZ.LJIIIIZZ;
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.env.CJHostService
    public final long getColdBootBeginUptimeMS() {
        return C997103oM.LIZ.LJJIFFI;
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.env.CJHostService
    public final String getHostAppName() {
        return AppContextManager.INSTANCE.getAppName();
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.env.CJHostService
    public final String getHostChannel() {
        return AppContextManager.INSTANCE.getChannel();
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.env.CJHostService
    public final int getHostUpdateVersionCode() {
        return (int) AppContextManager.INSTANCE.getUpdateVersionCode();
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.env.CJHostService
    public final int getHostVersionCode() {
        return (int) AppContextManager.INSTANCE.getVersionCode();
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.env.CJHostService
    public final String getHostVersionName() {
        return AppContextManager.INSTANCE.getVersionName();
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.env.CJHostService
    public final boolean isDarkMode() {
        return TiktokSkinHelper.isNightMode();
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.env.CJHostService
    public final boolean isLocalTestChannel() {
        return CJHostService.DefaultImpls.isLocalTestChannel(this);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.env.CJHostService
    public final float getFontScale() {
        ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
        if (iLargeFontModeServiceLIZ != null) {
            return iLargeFontModeServiceLIZ.getCurrentFontScale();
        }
        return 1.0f;
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.env.CJHostService
    public final String getHostAid() {
        return String.valueOf(AppContextManager.INSTANCE.getAppId());
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.env.CJHostService
    public final Application getHostApplication() {
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
        return (Application) applicationContext;
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.env.CJHostService
    public final String getHostSettingsConfig() {
        return C1523100pd3.LIZ().LJ();
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.env.CJHostService
    public final String getHostUserId() {
        String userId = AppLog.getUserId();
        Intrinsics.checkNotNullExpressionValue(userId, "getUserId(...)");
        return userId;
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.env.CJHostService
    public final String getIID() {
        String installId = DeviceRegisterManager.getInstallId();
        if (installId == null) {
            return "";
        }
        return installId;
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.env.CJHostService
    public final int getPluginVersion() {
        return ((Number) this.e.getValue()).intValue();
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.env.CJHostService
    public final ArrayList<? extends Object> getTTNetInterceptors() {
        return (ArrayList) this.d.getValue();
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.env.CJHostService
    public final TTCJPayLoadingAdapter<AnonymousClass0414> hostLoadingAdapter() {
        return (AnonymousClass0415) this.c.getValue();
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.env.CJHostService
    public final TTCJPayToastAdapter hostToastAdapter() {
        return (C835880Wjv) this.b.getValue();
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.env.CJHostService
    public final boolean isBasicMode() {
        return ComplianceServiceProvider.businessService().isGuestMode();
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.env.CJHostService
    public final boolean isColdBoot() {
        return !AppMonitor.INSTANCE.isAppHot();
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.env.CJHostService
    public final boolean isGreyChannel() {
        return StringsKt__StringsKt.contains$default((CharSequence) AppContextManager.INSTANCE.getChannel(), (CharSequence) "grey_", false, 2, (Object) null);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.env.CJHostService
    public final boolean isLivePluginAvailable() {
        return LiveOuterService.LLLLLLIL().isLiveAvailable();
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.env.CJHostService
    public final boolean isStdUIDebugMode() {
        return CJApiServiceImpl.LJIIJ().isStdUIDebugMode();
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.env.CJHostService
    public final boolean isVerifyDebuggable() {
        return CJApiServiceImpl.LJIIJ().isVerifyDebuggable();
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.env.CJHostService
    public final boolean isVerifyDefaultMode() {
        return CJApiServiceImpl.LJIIJ().isVerifyDefaultMode();
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.env.CJHostService
    public final void onSDKInvoke() {
        CJHostEnvController.LIZ.ensureCJPluginEnvReady("sdk_invoke", new CJCallback<PluginState>() { // from class: X.11JQ
            @Override // com.bytedance.caijing.sdk.infra.base.core.support.CJCallback
            public final void onResult(CJResult<PluginState> result) {
                ICJApiService iCJApiServiceLJIIJ;
                Intrinsics.checkNotNullParameter(result, "result");
                if (result.isSuccess() && (iCJApiServiceLJIIJ = CJApiServiceImpl.LJIIJ()) != null) {
                    iCJApiServiceLJIIJ.initCJSDK("sdk_invoke");
                }
            }
        });
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.env.CJHostService
    public final int getBootType() {
        IPerfService.Companion.getClass();
        return IPerfService.Companion.LIZ().getBootInfo().getBootType();
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.env.CJHostService
    public final boolean isSupportSettingsUpdateOpt() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C033X c033x = C033Y.LIZ;
        C033X c033x2 = (C033X) settingsManager.getValueSafely("cj_sdk_settings_config", C033X.class, c033x);
        if (c033x2 != null) {
            c033x = c033x2;
        }
        return c033x.LIZIZ();
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.env.CJHostService
    public final void stopApmStartUpMonitor() {
        if (!this.a.getAndSet(true)) {
            C1258760ikh c1258760ikh = C1258760ikh.k;
            c1258760ikh.g = "first_feed_show_cj_pay";
            c1258760ikh.LJIILLIIL();
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.env.CJHostService
    public final String getDeviceId() {
        boolean z;
        Application application;
        String deviceId = DeviceRegisterManager.getDeviceId();
        if (deviceId != null && deviceId.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z && (application = ApplicationHolder.getApplication()) != null) {
            deviceId = KevaSpAopHook.getSharedPreferences(application, C0I8S.LIZ, 0).getString("device_id", "");
        }
        if (deviceId == null) {
            return "";
        }
        return deviceId;
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.env.CJHostService
    public final void setWXIndependentSign(boolean z) {
        C802850VUq.LIZIZ = z;
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.env.CJHostService
    public final boolean isMainProcess(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return ProcessUtils.isMainProcess(context);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.env.CJHostService
    public final void addAppBackGroundListener(final OnAppBackGroundListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ActivityStack.OnAppBackGroundListener onAppBackGroundListener = new ActivityStack.OnAppBackGroundListener() { // from class: X.11Kp
            @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
            public final void onAppBackground() {
                listener.onAppBackground();
            }

            @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
            public final void onAppForeground() {
                listener.onAppForeground();
            }
        };
        listener.setHostOnAppBackGroundListener(onAppBackGroundListener);
        ActivityStack.addAppBackGroundListener(onAppBackGroundListener);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.env.CJHostService
    public final void removeAppBackGroundListener(OnAppBackGroundListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Object hostOnAppBackGroundListener = listener.getHostOnAppBackGroundListener();
        if (hostOnAppBackGroundListener != null && (hostOnAppBackGroundListener instanceof ActivityStack.OnAppBackGroundListener)) {
            ActivityStack.removeAppBackGroundListener((ActivityStack.OnAppBackGroundListener) hostOnAppBackGroundListener);
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.env.CJHostService
    public final void setAttachWindowSpecialEffectController(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        activity.getSupportFragmentManager().setSpecialEffectsControllerFactory(new InterfaceC19525711Kq() { // from class: X.11Ko
            @Override // X.InterfaceC19525711Kq
            public final SpecialEffectsController LIZ(final ViewGroup viewGroup) {
                return new C1E9Q(viewGroup) { // from class: X.1E95
                    @Override // androidx.fragment.app.SpecialEffectsController
                    public final void LIZJ() {
                        if (this.LJ) {
                            return;
                        }
                        synchronized (this.LIZIZ) {
                            if (!this.LIZIZ.isEmpty()) {
                                ArrayList arrayList = new ArrayList(this.LIZJ);
                                this.LIZJ.clear();
                                Iterator it = arrayList.iterator();
                                while (it.hasNext()) {
                                    SpecialEffectsController.Operation operation = (SpecialEffectsController.Operation) it.next();
                                    FragmentManager.isLoggingEnabled(2);
                                    operation.LIZ();
                                    if (!operation.LJI) {
                                        this.LIZJ.add(operation);
                                    }
                                }
                                Iterator<SpecialEffectsController.Operation> it2 = this.LIZIZ.iterator();
                                while (it2.hasNext()) {
                                    SpecialEffectsController.Operation next = it2.next();
                                    if (next.LIZIZ == SpecialEffectsController.Operation.LifecycleImpact.ADDING) {
                                        next.LIZJ(SpecialEffectsController.Operation.State.from(next.LIZJ.requireView().getVisibility()), SpecialEffectsController.Operation.LifecycleImpact.NONE);
                                    }
                                }
                                ArrayList arrayList2 = new ArrayList(this.LIZIZ);
                                this.LIZIZ.clear();
                                this.LIZJ.addAll(arrayList2);
                                Iterator it3 = arrayList2.iterator();
                                while (it3.hasNext()) {
                                    ((SpecialEffectsController.Operation) it3.next()).LIZLLL();
                                }
                                LIZIZ(arrayList2, this.LIZLLL);
                                this.LIZLLL = false;
                            }
                        }
                    }
                };
            }
        });
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.env.CJHostService
    public final void tryShowUpdateDialog(final IHostUpdateDialogCallback iHostUpdateDialogCallback) {
        AppUpdateService.LIZ().checkUpdateForPay(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.cjpay.hostimpl.CJHostServiceImpl$tryShowUpdateDialog$provider$1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 0;
            }
        }, new C12F0() { // from class: X.11Kn
            @Override // X.C12F0
            public final void onDialogDismiss() {
                IHostUpdateDialogCallback iHostUpdateDialogCallback2 = iHostUpdateDialogCallback;
                if (iHostUpdateDialogCallback2 != null) {
                    iHostUpdateDialogCallback2.onDialogDismiss();
                }
            }

            @Override // X.C12F0
            public final void canOpenDialog(boolean z, String errMsg) {
                Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                IHostUpdateDialogCallback iHostUpdateDialogCallback2 = iHostUpdateDialogCallback;
                if (iHostUpdateDialogCallback2 != null) {
                    iHostUpdateDialogCallback2.canOpenDialog(z, errMsg);
                }
            }
        });
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.env.CJHostService
    public final String networkParamsLoadToUrl(String url, boolean z) {
        Intrinsics.checkNotNullParameter(url, "url");
        return NetworkCommonParams.LIZIZ(url, z, 12);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.env.CJHostService
    public final String getStringFromHostRepo(String key, String defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        String string = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("cjpay_keva_repo", 0).getString(key, defaultValue);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.env.CJHostService
    public final void goLarkSSOAuth(Context context, ILarkSSOAuthCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        LarkSSOAuthActivity.a = callback;
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, new Intent(context, (Class<?>) LarkSSOAuthActivity.class));
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.env.CJHostService
    public final boolean openSchemaRouter(String schema, Activity activity) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        if (activity != null) {
            C2249061Cth.LIZLLL();
            return C2249061Cth.LJFF.LJI(activity, schema);
        }
        C2249061Cth.LIZLLL();
        return C2249061Cth.LJFF.LJIIJJI(null, schema);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.env.CJHostService
    public final void storeStringInHostRepo(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("cjpay_keva_repo", 0).storeString(key, value);
    }
}
