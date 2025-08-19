package com.bytedance.android.push.permission.boot;

import X.AbstractC452850Hia;
import X.C0HAY;
import X.C0HTK;
import X.C0HW1;
import X.C0HZA;
import X.C440770HAa;
import X.C446330HVk;
import X.C450680Hf5;
import X.C452220HhZ;
import X.C452300Hhh;
import X.C452310Hhi;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.push.permission.boot.component.HwBSysActivity;
import com.bytedance.android.push.permission.boot.component.HwTSysActivity;
import com.bytedance.android.push.permission.boot.service.impl.GoogleCustomSysDialogServiceImpl;
import com.bytedance.android.push.permission.boot.service.impl.PermissionBootEventServiceImpl;
import com.bytedance.android.push.permission.boot.service.impl.PermissionBootServiceImpl;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.android.service.manager.permission.boot.GoogleCustomSysAlertDialogStatus;
import com.bytedance.android.service.manager.permission.boot.IOriginSysDialog;
import com.bytedance.android.service.manager.permission.boot.IOriginSysDialogShowResultCallback;
import com.bytedance.android.service.manager.permission.boot.IPermissionBootExternalService;
import com.bytedance.android.service.manager.permission.boot.ISysPermissionPageCallback;
import com.bytedance.android.service.manager.permission.boot.LottieAnimatorModel;
import com.bytedance.android.service.manager.permission.boot.PermissionBootRequestParam;
import com.bytedance.android.service.manager.permission.boot.PushPermissionBootShowResult;
import com.bytedance.android.service.manager.push.PushExternalService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.ActivityLifecycleObserver;
import com.bytedance.common.push.interfaze.RequestResultCallback;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.proxy.ActivityTaskManagerHooker;
import com.bytedance.push.settings.LocalSettings;
import com.bytedance.push.settings.PushOnlineSettings;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.Observable;
import java.util.Observer;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class PermissionBootServiceProvider implements IPermissionBootExternalService {
    public final String TAG = "PermissionBootServiceProvider";

    @Override // com.bytedance.android.service.manager.permission.boot.IPermissionBootExternalService
    public void onHwCustomSysDialogAbilityEvent(String str) {
    }

    @Override // com.bytedance.android.service.manager.permission.boot.IPermissionBootExternalService
    public boolean sdkNeedRequestSettings() {
        return PermissionBootServiceImpl.INSTANCE.sdkNeedRequestSettings();
    }

    @Override // com.bytedance.android.service.manager.permission.boot.IPermissionBootExternalService
    public void reportDefaultNotificationStatus() {
        C440770HAa.LIZJ().LIZLLL(new Runnable() { // from class: X.0Hdr
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String str;
                PermissionBootEventServiceImpl.LIZ.getClass();
                JSONObject jSONObject = new JSONObject();
                try {
                    LocalSettings localSettings = (LocalSettings) C0HTK.LIZ(C0HAY.LIZ, LocalSettings.class);
                    int iLJLIIIL = localSettings.LJLIIIL();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[reportDefaultNotificationStatus]defaultNotificationStatus from localSettings:");
                    sb.append(iLJLIIIL);
                    C0HZA.LIZIZ("PermissionBootEventServiceImpl", StringBuilderCache.release(sb));
                    if (iLJLIIIL != -1) {
                        if (iLJLIIIL == -2) {
                            C0HZA.LIZIZ("PermissionBootEventServiceImpl", "[reportDefaultNotificationStatus]do nothing because has reported defaultNotificationStatus");
                            return;
                        }
                    } else {
                        iLJLIIIL = ToolUtils.LIZLLL(C0HAY.LIZ);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("[reportDefaultNotificationStatus]defaultNotificationStatus from sys service:");
                        sb2.append(iLJLIIIL);
                        C0HZA.LIZIZ("PermissionBootEventServiceImpl", StringBuilderCache.release(sb2));
                    }
                    jSONObject.put("are_notification_enabled", iLJLIIIL);
                    if (C0HI4.LJIIIIZZ()) {
                        str = "harmony";
                    } else {
                        str = "android";
                    }
                    jSONObject.put("os_detail_type", str);
                    jSONObject.put("os_api", Build.VERSION.SDK_INT);
                    jSONObject.put("rom_version", C0HI4.LIZJ);
                    String strLIZ = C0HI4.LIZ();
                    if (!TextUtils.isEmpty(strLIZ)) {
                        jSONObject.put("extra_rom_version", strLIZ);
                    }
                    String str2 = Build.MANUFACTURER;
                    Intrinsics.checkExpressionValueIsNotNull(str2, "Build.MANUFACTURER");
                    String lowerCase = str2.toLowerCase();
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.String).toLowerCase()");
                    jSONObject.put("device_manufacturer", lowerCase);
                    String strLJJLIIIJILLIZJL = localSettings.LJJLIIIJILLIZJL();
                    if (TextUtils.isEmpty(strLJJLIIIJILLIZJL)) {
                        ActivityLifecycleObserver ins = ActivityLifecycleObserver.getIns();
                        Intrinsics.checkExpressionValueIsNotNull(ins, "ActivityLifecycleObserver.getIns()");
                        boolean zLIZ = PermissionBootEventServiceImpl.LIZ(ins.getTopActivity());
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("[reportDefaultNotificationStatus]curRationale:");
                        sb3.append(zLIZ);
                        C0HZA.LIZIZ("PermissionBootEventServiceImpl", StringBuilderCache.release(sb3));
                        strLJJLIIIJILLIZJL = String.valueOf(zLIZ);
                    }
                    int i = 1;
                    if (iLJLIIIL != 1) {
                        if (!TextUtils.equals(strLJJLIIIJILLIZJL, "true")) {
                            i = 0;
                        }
                        jSONObject.put("are_notification_default_enabled", i);
                    } else {
                        jSONObject.put("are_notification_default_enabled", 1);
                    }
                    localSettings.LLJLIL(-1);
                    PushServiceManager pushServiceManager = PushServiceManager.get();
                    Intrinsics.checkExpressionValueIsNotNull(pushServiceManager, "PushServiceManager.get()");
                    PushExternalService pushExternalService = pushServiceManager.getPushExternalService();
                    Intrinsics.checkExpressionValueIsNotNull(pushExternalService, "PushServiceManager.get().pushExternalService");
                    pushExternalService.getMultiProcessEventSenderService().onEventV3("bdpush_notification_permission_status", jSONObject);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.pus.per.boo2.se.im.PermissionBootEventServiceImpl", "reportDefaultNotificationStatus", "java/lang/Throwable", ProfileManager.VERSION);
                    C0HZA.LJFF("PermissionBootEventServiceImpl", "error ", th);
                }
            }
        });
    }

    @Override // com.bytedance.android.service.manager.permission.boot.IPermissionBootExternalService
    public void dismissCustomDialog() {
        HwTSysActivity hwTSysActivity;
        C452310Hhi.LIZIZ().getClass();
        WeakReference<HwTSysActivity> weakReference = HwTSysActivity.f6998t;
        if (weakReference != null && (hwTSysActivity = weakReference.get()) != null) {
            hwTSysActivity.LJ();
        }
    }

    @Override // com.bytedance.android.service.manager.permission.boot.IPermissionBootExternalService
    public void initOnApplication() {
        PermissionBootServiceImpl.INSTANCE.initOnApplication();
        C450680Hf5.e.getClass();
        C0HZA.LIZIZ(C450680Hf5.a, "[init]");
        if (ToolUtils.LJJIFFI(C0HAY.LIZ)) {
            C440770HAa.LIZJ().LIZLLL(new Runnable() { // from class: X.0Hf6
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ActivityTaskManagerHooker.getInstance().addMethodInvokeProxy(C450680Hf5.e);
                    C450670Hf4 c450670Hf4LLIIIZ = ((PushOnlineSettings) C0HTK.LIZ(C450680Hf5.b, PushOnlineSettings.class)).LLIIIZ();
                    C450680Hf5.c = c450670Hf4LLIIIZ;
                    if (Build.VERSION.SDK_INT < 26 || !c450670Hf4LLIIIZ.LIZ) {
                        return;
                    }
                    C450720Hf9.LIZLLL.getClass();
                    C440770HAa.LIZJ().LIZLLL(RunnableC450700Hf7.a);
                    ActivityLifecycleObserver.getIns().addObserver(new Observer() { // from class: X.0HfB
                        @Override // java.util.Observer
                        public final void update(Observable observable, Object obj) {
                            if (!(obj instanceof Boolean)) {
                                obj = null;
                            }
                            Boolean bool = (Boolean) obj;
                            if (bool != null) {
                                boolean zBooleanValue = bool.booleanValue();
                                String str = C450680Hf5.a;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("isInBackground: ");
                                sb.append(zBooleanValue);
                                C0HZA.LIZIZ(str, StringBuilderCache.release(sb));
                                if (!zBooleanValue && Build.VERSION.SDK_INT >= 26 && C450680Hf5.d) {
                                    C450680Hf5.d = false;
                                    C450720Hf9.LIZLLL.getClass();
                                    C440770HAa.LIZJ().LIZLLL(RunnableC450700Hf7.a);
                                }
                            }
                        }
                    });
                }
            });
        }
    }

    @Override // com.bytedance.android.service.manager.permission.boot.IPermissionBootExternalService
    public boolean shouldOpenSysPushSettingsByPushSdk(Context context) {
        return PermissionBootServiceImpl.INSTANCE.shouldOpenSysPushSettingsByPushSdk(context);
    }

    @Override // com.bytedance.android.service.manager.permission.boot.IPermissionBootExternalService
    public C452220HhZ getCustomSysDialogConfig(Context context) {
        return C452310Hhi.LIZIZ().LIZ(context);
    }

    @Override // com.bytedance.android.service.manager.permission.boot.IPermissionBootExternalService
    public PushPermissionBootShowResult tryShowPushPermissionBoot(PermissionBootRequestParam permissionBootRequestParam) {
        C0HZA.LIZIZ("PermissionBootServiceProvider", "[tryShowPushPermissionBoot]");
        return PermissionBootServiceImpl.INSTANCE.tryShowPushPermissionBoot(permissionBootRequestParam);
    }

    @Override // com.bytedance.android.service.manager.permission.boot.IPermissionBootExternalService
    public GoogleCustomSysAlertDialogStatus allowGoogleCustomSysAlertDialog(Context context) {
        String str;
        String strLIZ = ((GoogleCustomSysDialogServiceImpl) C452310Hhi.LIZ()).LIZ(context);
        GoogleCustomSysAlertDialogStatus googleCustomSysAlertDialogStatus = new GoogleCustomSysAlertDialogStatus();
        if (TextUtils.equals(strLIZ, ProfileManager.VERSION)) {
            str = "success";
        } else {
            str = strLIZ;
        }
        googleCustomSysAlertDialogStatus.supportReason = str;
        boolean zEquals = TextUtils.equals(strLIZ, ProfileManager.VERSION);
        googleCustomSysAlertDialogStatus.isSupportGoogleCustomAlertDialog = zEquals;
        if (zEquals) {
            googleCustomSysAlertDialogStatus.sysDialogRadius = ((GoogleCustomSysDialogServiceImpl) C452310Hhi.LIZ()).LIZLLL().LJIIIIZZ().LJI;
            googleCustomSysAlertDialogStatus.supportClickListener = AbstractC452850Hia.LJIILL();
        }
        return googleCustomSysAlertDialogStatus;
    }

    @Override // com.bytedance.android.service.manager.permission.boot.IPermissionBootExternalService
    public String allowHwCustomSysAlertDialog(Context context) {
        C452300Hhh c452300HhhLIZIZ = C452310Hhi.LIZIZ();
        c452300HhhLIZIZ.getClass();
        LocalSettings localSettings = (LocalSettings) C0HTK.LIZ(context, LocalSettings.class);
        c452300HhhLIZIZ.LIZLLL = c452300HhhLIZIZ.LIZ(context);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[allowCustomSysAlertDialog]customSysDialogConfig:");
        sb.append(C0HW1.LIZIZ(c452300HhhLIZIZ.LIZLLL));
        C0HZA.LJI("CustomSysDialogServiceImpl", StringBuilderCache.release(sb));
        C452220HhZ c452220HhZ = c452300HhhLIZIZ.LIZLLL;
        if (!c452220HhZ.LIZLLL) {
            C0HZA.LJI("CustomSysDialogServiceImpl", "[allowCustomSysAlertDialog]return false because allowCustomSysDialog is false");
            return "mCustomSysDialogConfig.allowCustomSysDialog is false";
        }
        if (Build.VERSION.SDK_INT < 29) {
            C0HZA.LJI("CustomSysDialogServiceImpl", "[allowCustomSysAlertDialog]device android api too low");
            return "device android api too low";
        }
        if (!c452220HhZ.LJIJ && C446330HVk.LIZLLL()) {
            C0HZA.LJI("CustomSysDialogServiceImpl", "[allowCustomSysAlertDialog]return false because not support DarkMode");
            return "not support dark mode";
        }
        String strIsRiskDevice = PushServiceManager.get().getIAllianceService().isRiskDevice(context, c452300HhhLIZIZ.LIZLLL.LJIILLIIL);
        if (!TextUtils.equals(strIsRiskDevice, "0")) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[allowCustomSysAlertDialog]return false because rs:");
            sb2.append(strIsRiskDevice);
            C0HZA.LJI("CustomSysDialogServiceImpl", StringBuilderCache.release(sb2));
            return strIsRiskDevice;
        }
        String strLIZIZ = c452300HhhLIZIZ.LIZIZ(context);
        if (!TextUtils.equals(strLIZIZ, ProfileManager.VERSION)) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[allowCustomSysAlertDialog]return false because curDeviceSupportCustomSysDialog is false:");
            sb3.append(strLIZIZ);
            C0HZA.LJI("CustomSysDialogServiceImpl", StringBuilderCache.release(sb3));
            return strLIZIZ;
        }
        if (c452300HhhLIZIZ.LIZLLL.LJI > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - localSettings.LJJJJLL();
            if (jCurrentTimeMillis < c452300HhhLIZIZ.LIZLLL.LJI * 1000) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("[allowCustomSysAlertDialog]return false because frequency,actualInterval:");
                sb4.append(jCurrentTimeMillis);
                C0HZA.LJI("CustomSysDialogServiceImpl", StringBuilderCache.release(sb4));
                return "customDialog frequency control";
            }
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Rect rectLIZ = C446330HVk.LIZ(context);
        ActivityLifecycleObserver.getIns().getTopActivity().getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        int i = displayMetrics.widthPixels;
        int i2 = displayMetrics.heightPixels;
        if (i2 < i) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("[allowCustomSysAlertDialog]landscape mode,screenWidth:");
            sb5.append(i);
            sb5.append(" screenHeight:");
            sb5.append(i2);
            C0HZA.LJI("CustomSysDialogServiceImpl", StringBuilderCache.release(sb5));
            return "not support landscape mode";
        }
        if (rectLIZ != null) {
            int i3 = rectLIZ.right - rectLIZ.left;
            int i4 = rectLIZ.bottom - rectLIZ.top;
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("[allowCustomSysAlertDialog]screenWidth:");
            sb6.append(i);
            sb6.append(" realScreenWidth:");
            sb6.append(i3);
            sb6.append(" screenHeight:");
            sb6.append(i2);
            sb6.append(" realScreenHeight:");
            sb6.append(i4);
            C0HZA.LJI("CustomSysDialogServiceImpl", StringBuilderCache.release(sb6));
            if (i3 != i) {
                return "device width not match app width";
            }
        }
        if (!c452300HhhLIZIZ.LIZIZ) {
            return ProfileManager.VERSION;
        }
        C0HZA.LJI("CustomSysDialogServiceImpl", "[allowCustomSysAlertDialog]return false because mCustomDialogIsShowing is true");
        return "has custom dialog showing";
    }

    @Override // com.bytedance.android.service.manager.permission.boot.IPermissionBootExternalService
    public boolean openSysPushSettingsPage(String str, Activity activity, ISysPermissionPageCallback iSysPermissionPageCallback) {
        return PermissionBootServiceImpl.INSTANCE.openSysPushSettingsPageWithGif(str, activity, iSysPermissionPageCallback);
    }

    @Override // com.bytedance.android.service.manager.permission.boot.IPermissionBootExternalService
    public boolean openSysPushSettingsPage(String str, Activity activity, LottieAnimatorModel lottieAnimatorModel, ISysPermissionPageCallback iSysPermissionPageCallback) {
        return PermissionBootServiceImpl.INSTANCE.openSysPushSettingsPageWithGif(str, activity, lottieAnimatorModel, iSysPermissionPageCallback);
    }

    @Override // com.bytedance.android.service.manager.permission.boot.IPermissionBootExternalService
    public boolean showCustomSysDialog(Activity activity, View view, boolean z, final IOriginSysDialog iOriginSysDialog) {
        final C452300Hhh c452300HhhLIZIZ = C452310Hhi.LIZIZ();
        synchronized (c452300HhhLIZIZ) {
            C0HZA.LJI("CustomSysDialogServiceImpl", "[showCustomSysDialog]");
            if (activity == null) {
                C0HZA.LJI("CustomSysDialogServiceImpl", "[showCustomSysDialog]return false because topActivity is null");
                return false;
            }
            if (iOriginSysDialog == null) {
                C0HZA.LJI("CustomSysDialogServiceImpl", "[showCustomSysDialog]return false because originSysDialogTrigger is null");
                return false;
            }
            c452300HhhLIZIZ.LIZIZ = true;
            c452300HhhLIZIZ.LIZJ = view;
            c452300HhhLIZIZ.LJ = iOriginSysDialog;
            c452300HhhLIZIZ.LJI = z;
            final LocalSettings localSettings = (LocalSettings) C0HTK.LIZ(activity.getApplication(), LocalSettings.class);
            ActivityLifecycleObserver.getIns().addActivityLifeCycleListener(new Application.ActivityLifecycleCallbacks() { // from class: com.bytedance.android.push.permission.boot.service.impl.HwHwCustomSysDialogServiceImpl$1
                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityCreated(Activity activity2, Bundle bundle) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityDestroyed(Activity activity2) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivitySaveInstanceState(Activity activity2, Bundle bundle) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityStarted(Activity activity2) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityStopped(Activity activity2) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityPaused(Activity activity2) {
                    HwTSysActivity hwTSysActivity;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[onActivityPaused]activity:");
                    sb.append(activity2);
                    sb.append(" mHashShowingDialog:");
                    sb.append(c452300HhhLIZIZ.LIZ);
                    C0HZA.LJI("CustomSysDialogServiceImpl", StringBuilderCache.release(sb));
                    C452300Hhh c452300Hhh = c452300HhhLIZIZ;
                    if (!c452300Hhh.LIZIZ || !(activity2 instanceof HwTSysActivity) || c452300Hhh.LIZ) {
                        return;
                    }
                    c452300Hhh.LIZ = true;
                    Intent intent = new Intent(activity2, (Class<?>) HwTSysActivity.class);
                    WeakReference<HwTSysActivity> weakReference = HwTSysActivity.f6998t;
                    if (weakReference != null) {
                        hwTSysActivity = weakReference.get();
                    } else {
                        hwTSysActivity = null;
                    }
                    hwTSysActivity.c = true;
                    intent.setFlags(131072);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(ActivityLifecycleObserver.getIns().getTopActivity(), intent);
                    ActivityLifecycleObserver.getIns().removeActivityLifeCycleListener(this);
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityResumed(final Activity activity2) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[onActivityResumed]activity:");
                    sb.append(activity2);
                    sb.append(" mHashShowingDialog:");
                    sb.append(c452300HhhLIZIZ.LIZ);
                    C0HZA.LJI("CustomSysDialogServiceImpl", StringBuilderCache.release(sb));
                    if (activity2 instanceof HwBSysActivity) {
                        if (c452300HhhLIZIZ.LIZ) {
                            return;
                        }
                        C0HZA.LJI("CustomSysDialogServiceImpl", "[onActivityResumed]start TSysActivity");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity2, new Intent(activity2, (Class<?>) HwTSysActivity.class));
                        activity2.overridePendingTransition(0, 0);
                        return;
                    }
                    if (activity2 instanceof HwTSysActivity) {
                        C0HZA.LJI("CustomSysDialogServiceImpl", "[onActivityResumed]invoke originSysDialogTrigger#showOriginSysDialog");
                        iOriginSysDialog.showOriginSysDialog(activity2, new IOriginSysDialogShowResultCallback() { // from class: com.bytedance.android.push.permission.boot.service.impl.HwHwCustomSysDialogServiceImpl$1.1
                            @Override // com.bytedance.android.service.manager.permission.boot.IOriginSysDialogShowResultCallback
                            public void onResult(boolean z2, String str) {
                                HwTSysActivity hwTSysActivity;
                                HwBSysActivity hwBSysActivityLIZ;
                                if (!z2) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("[onActivityResumed]finish TSysActivity and  BSysActivity because origin sys dialog show failed:");
                                    sb2.append(str);
                                    C0HZA.LJI("CustomSysDialogServiceImpl", StringBuilderCache.release(sb2));
                                    c452300HhhLIZIZ.LIZJ(str, false);
                                    ActivityLifecycleObserver.getIns().removeActivityLifeCycleListener(this);
                                    activity2.finish();
                                    return;
                                }
                                localSettings.LJJJJJL(System.currentTimeMillis());
                                WeakReference<HwTSysActivity> weakReference = HwTSysActivity.f6998t;
                                if (weakReference == null || (hwTSysActivity = weakReference.get()) == null || !hwTSysActivity.g.LJIIL) {
                                    return;
                                }
                                if (C452310Hhi.LIZIZ().LJI && (hwBSysActivityLIZ = HwBSysActivity.LIZ()) != null) {
                                    hwBSysActivityLIZ.LIZIZ();
                                }
                                hwTSysActivity.o.LIZ.setVisibility(0);
                                hwTSysActivity.j = System.currentTimeMillis();
                                View view2 = hwTSysActivity.o.LJ;
                                if (view2 == null) {
                                    return;
                                }
                                view2.setVisibility(0);
                            }
                        });
                    }
                }
            });
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, new Intent(activity, (Class<?>) HwBSysActivity.class));
            return true;
        }
    }

    @Override // com.bytedance.android.service.manager.permission.boot.IPermissionBootExternalService
    public void onNotificationPermissionDialogRequestResultEvent(String str, String str2, int i, int i2, boolean z, String str3) {
        PermissionBootEventServiceImpl.LIZ.LJ(i, i2, str, 0, str2, str3, z);
    }

    @Override // com.bytedance.android.service.manager.permission.boot.IPermissionBootExternalService
    public void requestNotificationPermissionByGoogleAlert(String str, View view, boolean z, boolean z2, boolean z3, RequestResultCallback requestResultCallback) {
        ((GoogleCustomSysDialogServiceImpl) C452310Hhi.LIZ()).LJIIL(str, view, z, z2, z3, requestResultCallback);
    }

    @Override // com.bytedance.android.service.manager.permission.boot.IPermissionBootExternalService
    public void onNotificationPermissionDialogClickResult(String str, String str2, int i, int i2, boolean z, String str3, int i3, JSONObject jSONObject) {
        PermissionBootEventServiceImpl.LIZ.getClass();
        PermissionBootEventServiceImpl.LIZLLL(str, str2, i, i2, z, str3, i3, jSONObject);
    }
}
