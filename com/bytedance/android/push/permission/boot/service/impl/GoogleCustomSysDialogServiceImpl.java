package com.bytedance.android.push.permission.boot.service.impl;

import O.O;
import X.AbstractC452850Hia;
import X.C0HAY;
import X.C0HI4;
import X.C0HTK;
import X.C0HW1;
import X.C0HYE;
import X.C0HZA;
import X.C2397621Imj;
import X.C2397631Imk;
import X.C2397641Iml;
import X.C2397651Imm;
import X.C2397661Imn;
import X.C2397671Imo;
import X.C2397681Imp;
import X.C446330HVk;
import X.C452230Hha;
import X.C452260Hhd;
import X.C837690Wmq;
import X.InterfaceC452280Hhf;
import android.R;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.push.permission.boot.component.GoogleBackHelperActivity;
import com.bytedance.android.push.permission.boot.component.GoogleBottomSysActivity;
import com.bytedance.android.push.permission.boot.component.GoogleNotificationPermissionRequestActivity;
import com.bytedance.android.push.permission.boot.component.GoogleTstSysActivity;
import com.bytedance.android.push.permission.boot.model.GoogleDialogPredictResult;
import com.bytedance.android.push.permission.boot.service.impl.GoogleCustomSysDialogServiceImpl;
import com.bytedance.android.push.permission.boot.service.impl.PermissionBootEventServiceImpl;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.android.service.manager.permission.boot.IOriginSysDialog;
import com.bytedance.android.service.manager.permission.boot.IOriginSysDialogShowResultCallback;
import com.bytedance.android.service.manager.push.PushExternalService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.ActivityLifecycleObserver;
import com.bytedance.common.push.interfaze.RequestResultCallback;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.settings.LocalSettings;
import com.bytedance.push.settings.PushOnlineSettings;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.time.LocalDate;
import java.time.chrono.ChronoLocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes3.dex */
public final class GoogleCustomSysDialogServiceImpl implements InterfaceC452280Hhf {
    public static volatile GoogleCustomSysDialogServiceImpl LJIJJLI;
    public boolean LIZ;
    public View LIZIZ;
    public int LIZJ;
    public Bitmap LIZLLL;
    public IOriginSysDialog LJ;
    public C452230Hha LJFF;
    public AbstractC452850Hia LJI;
    public final Map<String, Class> LJII;
    public boolean LJIIIIZZ;
    public Context LJIIIZ;
    public Activity LJIIJ;
    public String LJIIJJI;
    public Bitmap LJIIL;
    public int LJIILIIL;
    public boolean LJIILJJIL;
    public String LJIILL;
    public GoogleDialogPredictResult LJIILLIIL;
    public final LocalSettings LJIIZILJ;
    public C452260Hhd LJIJ;
    public String LJIJI;
    public final int[] LJIJJ = {1, 2, 4, 8, 16};

    public static boolean LIZIZ(Activity activity) {
        if (HeliosOptimize.shouldSkip(102609, activity)) {
            return activity.shouldShowRequestPermissionRationale("android.permission.POST_NOTIFICATIONS");
        }
        Object[] objArr = {"android.permission.POST_NOTIFICATIONS"};
        if (HeliosOptimize.shouldSkip(102609, activity, objArr)) {
            return activity.shouldShowRequestPermissionRationale("android.permission.POST_NOTIFICATIONS");
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)Z");
        extraInfo.proxyCallerToken = "auto_cert_".concat(String.valueOf(-2089420));
        extraInfo.setHashTokenValue(-2089420);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102609, "android/app/Activity", "shouldShowRequestPermissionRationale", activity, objArr, "boolean", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Boolean) resultPreInvoke.getReturnValue()).booleanValue() : activity.shouldShowRequestPermissionRationale("android.permission.POST_NOTIFICATIONS");
    }

    public static int LIZJ(Application application, int i, int i2) {
        if (HeliosOptimize.shouldSkip(102607, application)) {
            return application.checkPermission("android.permission.POST_NOTIFICATIONS", i, i2);
        }
        Object[] objArr = {"android.permission.POST_NOTIFICATIONS", Integer.valueOf(i), Integer.valueOf(i2)};
        if (HeliosOptimize.shouldSkip(102607, application, objArr)) {
            return application.checkPermission("android.permission.POST_NOTIFICATIONS", i, i2);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;II)I");
        extraInfo.proxyCallerToken = "auto_cert_".concat(String.valueOf(-2089420));
        extraInfo.setHashTokenValue(-2089420);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102607, "android/app/Application", "checkPermission", application, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : application.checkPermission("android.permission.POST_NOTIFICATIONS", i, i2);
    }

    public static InterfaceC452280Hhf LJFF() {
        if (LJIJJLI == null) {
            synchronized (GoogleCustomSysDialogServiceImpl.class) {
                if (LJIJJLI == null) {
                    LJIJJLI = new GoogleCustomSysDialogServiceImpl();
                }
            }
        }
        return LJIJJLI;
    }

    public final void LJIIJJI() {
        C0HZA.LJIIIZ("GoogleCustomSysDialogServiceImpl", "[releaseResource]");
        this.LJIILLIIL = null;
        this.LJIIIIZZ = false;
        this.LIZ = false;
        View view = this.LIZIZ;
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0Hhc
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    GoogleCustomSysDialogServiceImpl googleCustomSysDialogServiceImpl = this.a;
                    View view2 = googleCustomSysDialogServiceImpl.LIZIZ;
                    if (view2 != null) {
                        view2.setId(googleCustomSysDialogServiceImpl.LIZJ);
                        SceneContextHookUtil.setViewInvokePoint(view2, "com.bytedance.android.push.permission.boot.service.impl.GoogleCustomSysDialogServiceImpl$2.run()");
                    }
                    this.a.LIZIZ = null;
                }
            });
        }
        this.LIZJ = 0;
        this.LJ = null;
        this.LJIIL = null;
        this.LJIILIIL = 0;
        this.LJIIJ = null;
        this.LJIIJJI = null;
        this.LJIILL = null;
        this.LJIILJJIL = false;
        this.LJIJI = "";
    }

    public GoogleCustomSysDialogServiceImpl() {
        HashMap map = new HashMap();
        this.LJII = map;
        map.put("origin_os", C2397641Iml.class);
        map.put("color_os", C2397621Imj.class);
        map.put("color_os_v2", C2397631Imk.class);
        map.put("magic_os", C2397651Imm.class);
        map.put("magic_os_7", C2397661Imn.class);
        map.put("hyper_os", C2397681Imp.class);
        map.put("miui_os", C2397671Imo.class);
        ActivityLifecycleObserver.getIns().addActivityLifeCycleListener(new Application.ActivityLifecycleCallbacks() { // from class: X.0Hhe
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityCreated(Activity activity, Bundle bundle) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityDestroyed(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityPaused(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityResumed(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStarted(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStopped(Activity activity) {
            }
        });
        Application application = C0HAY.LIZ;
        this.LJIIIZ = application;
        this.LJFF = LJ(application);
        this.LJIIZILJ = (LocalSettings) C0HTK.LIZ(this.LJIIIZ, LocalSettings.class);
    }

    public final AbstractC452850Hia LIZLLL() {
        AbstractC452850Hia abstractC452850Hia = this.LJI;
        if (abstractC452850Hia != null) {
            return abstractC452850Hia;
        }
        if (TextUtils.isEmpty(this.LJFF.LIZLLL)) {
            C0HZA.LJIIIZ("GoogleCustomSysDialogServiceImpl", "[getCurCustomGooglePermissionDialogAbility]return null because dialogAbilityType is null");
            return null;
        }
        Class cls = (Class) ((HashMap) this.LJII).get(this.LJFF.LIZLLL);
        if (cls == null) {
            C0HZA.LJIIIZ("GoogleCustomSysDialogServiceImpl", "[getCurCustomGooglePermissionDialogAbility]return null because targetClass is null");
            return null;
        }
        try {
            AbstractC452850Hia abstractC452850Hia2 = (AbstractC452850Hia) cls.newInstance();
            this.LJI = abstractC452850Hia2;
            return abstractC452850Hia2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.pus.per.boo2.se.im.GoogleCustomSysDialogServiceImpl", "getCurCustomGooglePermissionDialogAbility", "java/lang/Throwable", ProfileManager.VERSION);
            C0HZA.LJ("GoogleCustomSysDialogServiceImpl", O.C("[getCurCustomGooglePermissionDialogAbility]return null because exception:", th.getLocalizedMessage()));
            return null;
        }
    }

    public final C452260Hhd LJI() {
        if (this.LJIJ == null) {
            boolean zIsNewUserLaunch = PushServiceManager.get().getPushExternalService().isNewUserLaunch();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[getRunningDialogAbilityConfig]newUserLaunch:");
            sb.append(zIsNewUserLaunch);
            C0HZA.LJIIIZ("GoogleCustomSysDialogServiceImpl", StringBuilderCache.release(sb));
            if (zIsNewUserLaunch) {
                this.LJIJ = this.LJFF.LJ;
                C0HZA.LJI("GoogleCustomSysDialogServiceImpl", "[getRunningDialogAbilityConfig]use new user DialogAbilityConfig");
            } else {
                C0HZA.LJI("GoogleCustomSysDialogServiceImpl", "[showCustomSysDialog]use old user DialogAbilityConfig");
                this.LJIJ = this.LJFF.LJFF;
            }
        }
        return this.LJIJ;
    }

    public final C452230Hha LJ(Context context) {
        if (this.LJFF == null) {
            synchronized (this) {
                if (this.LJFF == null) {
                    this.LJFF = LJIIJ(context);
                }
            }
        }
        return this.LJFF;
    }

    public static C452230Hha LJIIJ(Context context) {
        C0HZA.LJI("GoogleCustomSysDialogServiceImpl", "[readGoogleCustomSysDialogConfigFromSettings]");
        C452230Hha c452230HhaLJJLL = ((PushOnlineSettings) C0HTK.LIZ(context, PushOnlineSettings.class)).LJJLL();
        if (!TextUtils.isEmpty(c452230HhaLJJLL.LIZLLL)) {
            C0HZA.LJI("GoogleCustomSysDialogServiceImpl", "[readGoogleCustomSysDialogConfigFromSettings]update isValidSettings to true because dialogAbilityType is not empty");
            c452230HhaLJJLL.LIZ = true;
        }
        return c452230HhaLJJLL;
    }

    public final void LJIILJJIL(Activity activity) {
        if (LJI().LIZIZ == C452230Hha.LJJIJLIJ) {
            Intent intent = new Intent(activity, (Class<?>) GoogleTstSysActivity.class);
            intent.putExtra("auto_show_google_dialog", false);
            intent.putExtra("auto_finish_after_show_failed", false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
            return;
        }
        if (LJI().LIZIZ == C452230Hha.LJJIL) {
            C0HZA.LJI("GoogleCustomSysDialogServiceImpl", "[showCustomDialogWithToastMode]start GoogleBackHelperActivity");
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, new Intent(activity, (Class<?>) GoogleBackHelperActivity.class));
        }
    }

    public final void LJIILIIL(Activity activity) {
        this.LJIIL = C837690Wmq.LIZ(activity.findViewById(R.id.content));
        if (LJI().LIZIZ == C452230Hha.LJJIJLIJ) {
            Intent intent = new Intent(activity, (Class<?>) GoogleTstSysActivity.class);
            intent.putExtra("auto_show_google_dialog", false);
            intent.putExtra("auto_finish_after_show_failed", false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
            return;
        }
        if (LJI().LIZIZ == C452230Hha.LJJIL) {
            C0HZA.LJI("GoogleCustomSysDialogServiceImpl", "[showCustomDialogWithActivityToastMode]start GoogleBackHelperActivity");
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, new Intent(activity, (Class<?>) GoogleBackHelperActivity.class));
        }
    }

    public final void LJIIIIZZ(String str) {
        int i;
        String str2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onSysDialogShowFailed]failedReason:");
        sb.append(str);
        sb.append(" mSysDialogShowFailedReason:");
        sb.append(this.LJIILL);
        C0HZA.LJI("GoogleCustomSysDialogServiceImpl", StringBuilderCache.release(sb));
        if (TextUtils.isEmpty(this.LJIILL)) {
            this.LJIILL = str;
            if (TextUtils.isEmpty(this.LJIIZILJ.LJJJJZ())) {
                LocalSettings localSettings = this.LJIIZILJ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("failed_from_history:");
                sb2.append(str);
                localSettings.LLLLIIL(StringBuilderCache.release(sb2));
            }
            PermissionBootEventServiceImpl permissionBootEventServiceImpl = PermissionBootEventServiceImpl.LIZ;
            if (this.LIZIZ == null) {
                i = 0;
            } else {
                i = 1;
            }
            permissionBootEventServiceImpl.getClass();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("sys_alert_style", i);
                jSONObject.put("dialog_type", "google");
                jSONObject.put("failed_reason", str);
                if (C0HI4.LJIIIIZZ()) {
                    str2 = "harmony";
                } else {
                    str2 = "android";
                }
                jSONObject.put("os_detail_type", str2);
                int i2 = Build.VERSION.SDK_INT;
                jSONObject.put("os_api", i2);
                jSONObject.put("rom_version", C0HI4.LIZJ);
                if (i2 >= 24) {
                    jSONObject.put("securityPatch", Build.VERSION.SECURITY_PATCH);
                }
                String strLIZ = C0HI4.LIZ();
                if (!TextUtils.isEmpty(strLIZ)) {
                    jSONObject.put("extra_rom_version", strLIZ);
                }
                String str3 = Build.MANUFACTURER;
                Intrinsics.checkExpressionValueIsNotNull(str3, "Build.MANUFACTURER");
                String lowerCase = str3.toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.String).toLowerCase()");
                jSONObject.put("device_manufacturer", lowerCase);
                PushServiceManager pushServiceManager = PushServiceManager.get();
                Intrinsics.checkExpressionValueIsNotNull(pushServiceManager, "PushServiceManager.get()");
                PushExternalService pushExternalService = pushServiceManager.getPushExternalService();
                Intrinsics.checkExpressionValueIsNotNull(pushExternalService, "PushServiceManager.get().pushExternalService");
                pushExternalService.getMultiProcessEventSenderService().onEventV3("bdpush_sys_dialog_show_failed", jSONObject);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.pus.per.boo2.se.im.PermissionBootEventServiceImpl", "onSysDialogShowFailed", "java/lang/Throwable", ProfileManager.VERSION);
                C0HZA.LJFF("PermissionBootEventServiceImpl", "[onSysDialogShowFailed]error ", th);
            }
        }
    }

    public final String LIZ(Context context) {
        if (this.LIZ) {
            C0HZA.LJI("GoogleCustomSysDialogServiceImpl", "[allowCustomSysAlertDialog]return false because mCustomDialogIsShowing is true");
            return "has custom dialog showing";
        }
        if (Build.VERSION.SDK_INT < 29) {
            C0HZA.LJI("GoogleCustomSysDialogServiceImpl", "[allowCustomSysAlertDialog]device android api too low");
            return "device android api too low";
        }
        if (ToolUtils.LIZLLL(context) == 1) {
            C0HZA.LJI("GoogleCustomSysDialogServiceImpl", "[allowCustomSysAlertDialog]return false because device has notification permission");
            return "device has notification permission";
        }
        this.LJFF = LJ(context);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[allowCustomSysAlertDialog]mGoogleCustomSysDialogConfig:");
        sb.append(this.LJFF);
        C0HZA.LJI("GoogleCustomSysDialogServiceImpl", StringBuilderCache.release(sb));
        if (!this.LJFF.LIZ) {
            C0HZA.LJI("GoogleCustomSysDialogServiceImpl", "[allowCustomSysAlertDialog]requestSettingsSynchronous");
            PushServiceManager.get().getPushExternalService().requestSettingsSynchronous(Collections.singletonList("PushSDK"), true);
            this.LJFF = LJIIJ(context);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[allowCustomSysAlertDialog]mGoogleCustomSysDialogConfig after requestSettingsSynchronous:");
            sb2.append(this.LJFF);
            C0HZA.LJI("GoogleCustomSysDialogServiceImpl", StringBuilderCache.release(sb2));
            if (!this.LJFF.LIZ) {
                C0HZA.LJI("GoogleCustomSysDialogServiceImpl", "[allowCustomSysAlertDialog]mGoogleCustomSysDialogConfig after requestSettingsSynchronous is default");
                return "googleCustomSysDialogConfig after requestSettingsSynchronous is default";
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("[allowCustomSysAlertDialog]customSysDialogConfig:");
        sb3.append(C0HW1.LIZIZ(this.LJFF));
        C0HZA.LJI("GoogleCustomSysDialogServiceImpl", StringBuilderCache.release(sb3));
        String strIsRiskDevice = PushServiceManager.get().getIAllianceService().isRiskDevice(context, this.LJFF.LJIJJLI);
        if (!TextUtils.equals(strIsRiskDevice, "0")) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("[allowCustomSysAlertDialog]return false because rs:");
            sb4.append(strIsRiskDevice);
            C0HZA.LJI("GoogleCustomSysDialogServiceImpl", StringBuilderCache.release(sb4));
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("rs_filter:");
            sb5.append(strIsRiskDevice);
            return StringBuilderCache.release(sb5);
        }
        AbstractC452850Hia abstractC452850HiaLIZLLL = LIZLLL();
        this.LJI = abstractC452850HiaLIZLLL;
        if (abstractC452850HiaLIZLLL == null) {
            C0HZA.LJI("GoogleCustomSysDialogServiceImpl", "[allowCustomSysAlertDialog]return false because dialogAbility is null");
            return "dialogAbility is null";
        }
        String strLJIIJJI = abstractC452850HiaLIZLLL.LJIIJJI(context);
        if (!TextUtils.equals(strLJIIJJI, ProfileManager.VERSION)) {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("[showCustomSysDialog]return false because ");
            sb6.append(strLJIIJJI);
            C0HZA.LJIIIZ("GoogleCustomSysDialogServiceImpl", StringBuilderCache.release(sb6));
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("dialogAbility#avilable is false：");
            sb7.append(strLJIIJJI);
            return StringBuilderCache.release(sb7);
        }
        if (!this.LJFF.LJIL && C446330HVk.LIZLLL()) {
            C0HZA.LJI("GoogleCustomSysDialogServiceImpl", "[allowCustomSysAlertDialog]return false because not support DarkMode");
            return "not support dark mode";
        }
        C452260Hhd c452260HhdLJI = LJI();
        this.LJIJ = c452260HhdLJI;
        if (c452260HhdLJI == null) {
            return "mRunningDialogAbilityConfig is null";
        }
        if ((LJI().LIZ & C452230Hha.LJJIJL) != 0) {
            if (C452230Hha.LJJIJIL.contains(Integer.valueOf(LJI().LIZ)) && !TextUtils.isEmpty(this.LJFF.LJIILJJIL)) {
                String str = Build.VERSION.SECURITY_PATCH;
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append("[allowCustomSysAlertDialog]securityPatch:");
                sb8.append(str);
                C0HZA.LJI("GoogleCustomSysDialogServiceImpl", StringBuilderCache.release(sb8));
                String str2 = this.LJFF.LJIILJJIL;
                DateTimeFormatter dateTimeFormatterOfPattern = DateTimeFormatter.ofPattern("yyyy-MM-dd");
                if (LocalDate.parse(str, dateTimeFormatterOfPattern).compareTo((ChronoLocalDate) LocalDate.parse(str2, dateTimeFormatterOfPattern)) > 0) {
                    StringBuilder sb9 = StringBuilderCache.get();
                    sb9.append("[allowCustomSysAlertDialog]return false because securityPatch is too high:");
                    sb9.append(str);
                    C0HZA.LJI("GoogleCustomSysDialogServiceImpl", StringBuilderCache.release(sb9));
                    StringBuilder sb10 = StringBuilderCache.get();
                    sb10.append("securityPatch is too high:");
                    sb10.append(str);
                    return StringBuilderCache.release(sb10);
                }
            }
            long jLJIILLIIL = ((LocalSettings) C0HTK.LIZ(context, LocalSettings.class)).LJIILLIIL();
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = jCurrentTimeMillis - jLJIILLIIL;
            StringBuilder sb11 = StringBuilderCache.get();
            sb11.append("minToastDialogIntervalInSecond:");
            sb11.append(this.LJFF.LJIIIZ);
            sb11.append(" actualInterval:");
            sb11.append(j);
            sb11.append(" lastToastDialogTime:");
            sb11.append(jLJIILLIIL);
            sb11.append(" currentTimeMillis:");
            sb11.append(jCurrentTimeMillis);
            C0HZA.LJI("GoogleCustomSysDialogServiceImpl", StringBuilderCache.release(sb11));
            if (j < this.LJFF.LJIIIZ) {
                C0HZA.LJIIIZ("GoogleCustomSysDialogServiceImpl", "[allowCustomSysAlertDialog]return false because ts dialog interval");
                return "ts dialog interval";
            }
        }
        C0HZA.LJI("GoogleCustomSysDialogServiceImpl", "[allowCustomSysAlertDialog]return true");
        return ProfileManager.VERSION;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0109  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(java.lang.String r25, boolean r26) {
        /*
            Method dump skipped, instructions count: 281
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.push.permission.boot.service.impl.GoogleCustomSysDialogServiceImpl.LJII(java.lang.String, boolean):void");
    }

    public final GoogleDialogPredictResult LJIIIZ(Activity activity, boolean z, boolean z2) {
        JSONObject jSONObject;
        C0HZA.LJI("GoogleCustomSysDialogServiceImpl", "[predictOriginSysDialogShowResult]permissionName:android.permission.POST_NOTIFICATIONS isFirstInvoke:" + z + " allowDowngrade:" + z2);
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.pus.per.boo2.se.im.GoogleCustomSysDialogServiceImpl", "predictOriginSysDialogShowResult", "java/lang/Throwable", ProfileManager.VERSION);
            C0HZA.LJFF("GoogleCustomSysDialogServiceImpl", "[predictOriginSysDialogShowResult]exception when checkSelfPermission ", th);
            return GoogleDialogPredictResult.CANT_SHOW;
        }
        if (LIZJ(activity.getApplication(), Process.myPid(), Process.myUid()) == 0) {
            C0HZA.LJI("GoogleCustomSysDialogServiceImpl", "[predictOriginSysDialogShowResult]can't show origin dialog because checkSelfPermission failed");
            return GoogleDialogPredictResult.CANT_SHOW;
        }
        String strLJJJJZ = this.LJIIZILJ.LJJJJZ();
        C0HZA.LJI("GoogleCustomSysDialogServiceImpl", "[predictOriginSysDialogShowResult]hasSysDialogShowFailed:" + strLJJJJZ);
        if (!TextUtils.isEmpty(strLJJJJZ)) {
            if (TextUtils.equals(strLJJJJZ, "rationale_detect")) {
                if (this.LJFF.LJJIIZI) {
                    C0HZA.LJI("GoogleCustomSysDialogServiceImpl", "[predictOriginSysDialogShowResult]return CANT_SHOW because user has click sys reject button history");
                    return GoogleDialogPredictResult.CANT_SHOW;
                }
            } else if (strLJJJJZ.startsWith("failed_from_history") && this.LJFF.LJJIJ) {
                C0HZA.LJI("GoogleCustomSysDialogServiceImpl", "[predictOriginSysDialogShowResult]return CANT_SHOW because sys dialog has show failed history");
                return GoogleDialogPredictResult.CANT_SHOW;
            }
        }
        this.LJIILJJIL = LIZIZ(activity);
        C0HZA.LJI("GoogleCustomSysDialogServiceImpl", "[predictOriginSysDialogShowResult]shouldShowRationale:" + this.LJIILJJIL);
        if (this.LJIILJJIL) {
            return GoogleDialogPredictResult.SECOND_SHOW;
        }
        String strLJIJJ = this.LJIIZILJ.LJIJJ();
        if (z) {
            if (TextUtils.isEmpty(strLJIJJ)) {
                jSONObject = new JSONObject();
            } else {
                try {
                    jSONObject = new JSONObject(strLJIJJ);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.pus.per.boo2.se.im.GoogleCustomSysDialogServiceImpl", "predictOriginSysDialogShowResult", "org/json/JSONException", ProfileManager.VERSION);
                    C0HZA.LJ("GoogleCustomSysDialogServiceImpl", "[predictOriginSysDialogShowResult]exception when parse record:" + e.getLocalizedMessage());
                    jSONObject = new JSONObject();
                }
            }
            try {
                jSONObject.put("android.permission.POST_NOTIFICATIONS", true);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.a.pus.per.boo2.se.im.GoogleCustomSysDialogServiceImpl", "predictOriginSysDialogShowResult", "java/lang/Throwable", ProfileManager.VERSION);
                C0HZA.LJ("GoogleCustomSysDialogServiceImpl", "[predictOriginSysDialogShowResult]exception when add record:" + th2.getLocalizedMessage());
            }
            this.LJIIZILJ.LLJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            return GoogleDialogPredictResult.FIRST_SHOW;
        }
        C0HZA.LIZIZ("GoogleCustomSysDialogServiceImpl", "[predictOriginSysDialogShowResult]googlePermissionRequestRecord:" + strLJIJJ);
        if (!TextUtils.isEmpty(strLJIJJ)) {
            try {
                JSONObject jSONObject2 = new JSONObject(strLJIJJ);
                if (jSONObject2.isNull("android.permission.POST_NOTIFICATIONS")) {
                    return GoogleDialogPredictResult.UNKNOWN;
                }
                if (jSONObject2.optBoolean("android.permission.POST_NOTIFICATIONS")) {
                    return GoogleDialogPredictResult.FIRST_SHOW;
                }
                return GoogleDialogPredictResult.UNKNOWN;
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.b.a.pus.per.boo2.se.im.GoogleCustomSysDialogServiceImpl", "predictOriginSysDialogShowResult", "java/lang/Throwable", ProfileManager.VERSION);
                C0HZA.LJ("GoogleCustomSysDialogServiceImpl", "[predictOriginSysDialogShowResult]exception when parse googlePermissionRequestRecord:" + th3.getLocalizedMessage());
            }
        }
        return GoogleDialogPredictResult.UNKNOWN;
        CatcherTrace.reportThrowable(th, "c.b.a.pus.per.boo2.se.im.GoogleCustomSysDialogServiceImpl", "predictOriginSysDialogShowResult", "java/lang/Throwable", ProfileManager.VERSION);
        C0HZA.LJFF("GoogleCustomSysDialogServiceImpl", "[predictOriginSysDialogShowResult]exception when checkSelfPermission ", th);
        return GoogleDialogPredictResult.CANT_SHOW;
    }

    public final synchronized void LJIIL(final String str, final View view, boolean z, boolean z2, boolean z3, final RequestResultCallback requestResultCallback) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[requestNotificationPermissionByGoogleAlert]customDialogView:");
        sb.append(view);
        C0HZA.LJIIIZ("GoogleCustomSysDialogServiceImpl", StringBuilderCache.release(sb));
        if (requestResultCallback == null) {
            C0HZA.LJIIIZ("GoogleCustomSysDialogServiceImpl", "[requestNotificationPermissionByGoogleAlert]do nothing because requestResultCallback is null");
            return;
        }
        final RequestResultCallback requestResultCallback2 = new RequestResultCallback() { // from class: X.0Hfx
            @Override // com.bytedance.common.push.interfaze.RequestResultCallback
            public final void onUserReject() {
                requestResultCallback.onUserReject();
            }

            @Override // com.bytedance.common.push.interfaze.RequestResultCallback
            public final void onUserAgree(boolean z4) {
                requestResultCallback.onUserAgree(z4);
            }

            @Override // com.bytedance.common.push.interfaze.RequestResultCallback
            public final void onRequestResult(boolean z4, String str2) {
                int i;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[requestNotificationPermissionByGoogleAlert->requestResultCallbackProxy->onRequestResult]result:");
                sb2.append(z4);
                sb2.append(" msg:");
                sb2.append(str2);
                C0HZA.LJIIIZ("GoogleCustomSysDialogServiceImpl", StringBuilderCache.release(sb2));
                requestResultCallback.onRequestResult(z4, str2);
                PermissionBootEventServiceImpl permissionBootEventServiceImpl = PermissionBootEventServiceImpl.LIZ;
                String str3 = str;
                if (view == null) {
                    i = 0;
                } else {
                    i = 1;
                }
                permissionBootEventServiceImpl.LJ(i, 0, str3, 61521, "google", str2, z4);
            }
        };
        if (this.LIZ) {
            C0HZA.LJIIIZ("GoogleCustomSysDialogServiceImpl", "[requestNotificationPermissionByGoogleAlert]return false because mDialogIsShowing is true");
            requestResultCallback2.onRequestResult(false, "cur has showing dialog");
            return;
        }
        Activity topActivity = ActivityLifecycleObserver.getIns().getTopActivity();
        if (topActivity == null) {
            C0HZA.LJIIIZ("GoogleCustomSysDialogServiceImpl", "[requestNotificationPermissionByGoogleAlert]return false because topActivity is null");
            requestResultCallback2.onRequestResult(false, "topActivity is null");
            return;
        }
        this.LJIIJ = topActivity;
        Context applicationContext = topActivity.getApplicationContext();
        this.LJIIIZ = applicationContext;
        if (ToolUtils.LIZLLL(applicationContext) == 1) {
            C0HZA.LJIIIZ("GoogleCustomSysDialogServiceImpl", "[requestNotificationPermissionByGoogleAlert]return false because device has notification permission");
            requestResultCallback2.onRequestResult(false, "are notification enabled");
            return;
        }
        IOriginSysDialog iOriginSysDialog = new IOriginSysDialog() { // from class: com.bytedance.android.push.permission.boot.service.impl.GoogleCustomSysDialogServiceImpl.4
            @Override // com.bytedance.common.push.interfaze.RequestResultCallback
            public void onUserReject() {
                C0HZA.LJIIIZ("GoogleCustomSysDialogServiceImpl", "[requestNotificationPermissionByGoogleAlert->onUserReject]");
                requestResultCallback2.onUserReject();
            }

            @Override // com.bytedance.common.push.interfaze.RequestResultCallback
            public void onUserAgree(boolean z4) {
                C0HZA.LJIIIZ("GoogleCustomSysDialogServiceImpl", "[requestNotificationPermissionByGoogleAlert->onUserAgree]");
                requestResultCallback2.onUserAgree(z4);
            }

            @Override // com.bytedance.android.service.manager.permission.boot.IOriginSysDialog
            public void showOriginSysDialog(Activity activity, IOriginSysDialogShowResultCallback iOriginSysDialogShowResultCallback) {
                C0HZA.LJIIIZ("GoogleCustomSysDialogServiceImpl", "[requestNotificationPermissionByGoogleAlert->showOriginSysDialog]");
            }

            @Override // com.bytedance.common.push.interfaze.RequestResultCallback
            public void onRequestResult(boolean z4, String str2) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[requestNotificationPermissionByGoogleAlert->onRequestResult]result:");
                sb2.append(z4);
                sb2.append(" msg:");
                sb2.append(str2);
                C0HZA.LJIIIZ("GoogleCustomSysDialogServiceImpl", StringBuilderCache.release(sb2));
                requestResultCallback2.onRequestResult(z4, str2);
            }
        };
        if (view != null) {
            this.LJIIIZ = topActivity.getApplication();
            GoogleDialogPredictResult googleDialogPredictResultLJIIIZ = LJIIIZ(topActivity, z2, z3);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[requestNotificationPermissionByGoogleAlert]predictOriginSysDialogShowResult:");
            sb2.append(googleDialogPredictResultLJIIIZ);
            C0HZA.LJIIIZ("GoogleCustomSysDialogServiceImpl", StringBuilderCache.release(sb2));
            if (googleDialogPredictResultLJIIIZ == GoogleDialogPredictResult.UNKNOWN) {
                if (z3) {
                    this.LIZ = true;
                    this.LJ = iOriginSysDialog;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(topActivity, new Intent(topActivity, (Class<?>) GoogleNotificationPermissionRequestActivity.class));
                    topActivity.overridePendingTransition(0, 0);
                } else {
                    requestResultCallback2.onRequestResult(false, "predictOriginSysDialogShowResult is UNKNOWN and allowDowngrade is false");
                }
            } else if (googleDialogPredictResultLJIIIZ.canShow()) {
                String strLIZ = LIZ(this.LJIIIZ);
                if (!TextUtils.equals(strLIZ, ProfileManager.VERSION)) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("[requestNotificationPermissionByGoogleAlert]return false because allowCustomSysAlertDialog:");
                    sb3.append(strLIZ);
                    C0HZA.LJIIIZ("GoogleCustomSysDialogServiceImpl", StringBuilderCache.release(sb3));
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("not allow custom google dialog:");
                    sb4.append(strLIZ);
                    requestResultCallback2.onRequestResult(false, StringBuilderCache.release(sb4));
                    return;
                }
                if (!C0HYE.LIZ(Integer.valueOf(((GoogleCustomSysDialogServiceImpl) LJFF()).LJI().LIZ), this.LJIJJ)) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("[requestNotificationPermissionByGoogleAlert]return false because invalid dialogMode:");
                    sb5.append(((GoogleCustomSysDialogServiceImpl) LJFF()).LJI().LIZ);
                    C0HZA.LJIIIZ("GoogleCustomSysDialogServiceImpl", StringBuilderCache.release(sb5));
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("dialogMode is invalid:");
                    sb6.append(((GoogleCustomSysDialogServiceImpl) LJFF()).LJI().LIZ);
                    requestResultCallback2.onRequestResult(false, StringBuilderCache.release(sb6));
                    return;
                }
                this.LJIJI = str;
                this.LJIIJ = topActivity;
                this.LJIIJJI = "android.permission.POST_NOTIFICATIONS";
                this.LIZ = true;
                this.LIZIZ = view;
                this.LIZJ = view.getId();
                View view2 = this.LIZIZ;
                view2.setId(1);
                SceneContextHookUtil.setViewInvokePoint(view2, "com.bytedance.android.push.permission.boot.service.impl.GoogleCustomSysDialogServiceImpl.requestNotificationPermissionByGoogleAlert()");
                this.LJ = iOriginSysDialog;
                this.LJIILLIIL = googleDialogPredictResultLJIIIZ;
                this.LJIILIIL = ((GoogleCustomSysDialogServiceImpl) LJFF()).LJI().LIZ;
                if (((GoogleCustomSysDialogServiceImpl) LJFF()).LJI().LIZ != 16 && ((GoogleCustomSysDialogServiceImpl) LJFF()).LJI().LIZ != 1 && ((GoogleCustomSysDialogServiceImpl) LJFF()).LJI().LIZ != 2) {
                    if (((GoogleCustomSysDialogServiceImpl) LJFF()).LJI().LIZ == 4) {
                        Intent intent = new Intent(topActivity, (Class<?>) GoogleBottomSysActivity.class);
                        intent.putExtra("auto_show_google_dialog", false);
                        intent.putExtra("auto_finish_after_show_failed", false);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(topActivity, intent);
                    } else if (((GoogleCustomSysDialogServiceImpl) LJFF()).LJI().LIZ == 8) {
                        LJIILIIL(topActivity);
                    }
                } else {
                    LJIILJJIL(topActivity);
                }
            } else {
                requestResultCallback2.onRequestResult(false, "predictOriginSysDialogShowResult is false");
            }
        } else {
            this.LIZ = true;
            this.LJ = iOriginSysDialog;
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(topActivity, new Intent(topActivity, (Class<?>) GoogleNotificationPermissionRequestActivity.class));
            topActivity.overridePendingTransition(0, 0);
        }
    }
}
