package com.bytedance.ott.sourceui.api.service;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.IBinder;
import android.widget.Toast;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ott.cast.entity.play.OnCastPlayResultInfo;
import com.bytedance.ott.cast.entity.play.PlayInfo;
import com.bytedance.ott.cast.entity.play.PlayMediaInfo;
import com.bytedance.ott.cast.entity.play.ResolutionInfo;
import com.bytedance.ott.sourceui.api.CastSourceUIManager;
import com.bytedance.ott.sourceui.api.common.CastSourceUIConfig;
import com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIDevice;
import com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener;
import com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend;
import com.bytedance.ott.sourceui.api.log.CastSourceUIApiAppLogEvent;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import java.util.ArrayList;
import java.util.List;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class CastFrontService extends Service {
    public static boolean isFrontServiceRunning;
    public final List<String> blackListOfLargeIcon;
    public final CastFrontService$castPlayerListener$1 castPlayerListener = new ICastSourceUIPlayerListener() { // from class: com.bytedance.ott.sourceui.api.service.CastFrontService$castPlayerListener$1
        @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
        public void onComplete() {
        }

        @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
        public void onPaused() {
        }

        @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
        public void onPlayCommandSuccess() {
        }

        @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
        public void onPlayError(int i, int i2, String str) {
        }

        @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
        public void onPlayerDeviceChanged(ICastSourceUIDevice iCastSourceUIDevice) {
        }

        @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
        public void onPositionUpdate(long j, long j2) {
        }

        @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
        public void onResolutionChanged(ResolutionInfo resolutionInfo) {
        }

        @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
        public void onStopPlay() {
        }

        @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
        public void onLoading() {
            if (CastServiceHelper.INSTANCE.getHasStartService()) {
                this.this$0.updateNotification(null);
            }
        }

        @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
        public void onPlay() {
            if (CastServiceHelper.INSTANCE.getHasStartService()) {
                this.this$0.updateNotification(null);
            }
        }

        @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
        public void onCastPlayResult(OnCastPlayResultInfo onCastPlayResultInfo) {
            ICastSourceUIPlayerListener.DefaultImpls.onCastPlayResult(this, onCastPlayResultInfo);
        }

        @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
        public void onDeviceParamsUpdate(String str) {
            ICastSourceUIPlayerListener.DefaultImpls.onDeviceParamsUpdate(this, str);
        }

        @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
        public void onReceiveMediaInfoChanged(PlayMediaInfo playMediaInfo) {
            ICastSourceUIPlayerListener.DefaultImpls.onReceiveMediaInfoChanged(this, playMediaInfo);
        }

        @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
        public void onSwitchDecodeTypeResult(int i) {
            ICastSourceUIPlayerListener.DefaultImpls.onSwitchDecodeTypeResult(this, i);
        }

        @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener
        public void onVideoSwitched(String str, String str2, boolean z, int i) {
            ICastSourceUIPlayerListener.DefaultImpls.onVideoSwitched(this, str, str2, z, i);
        }
    };
    public static final Companion Companion = new Companion();
    public static final String CHANNEL_NAME = "抖音视频投屏";
    public static int notificationId = -1;

    public static String com_bytedance_ott_sourceui_api_service_CastFrontService_178510760_android_content_pm_PackageInfo_packageName(PackageInfo packageInfo) {
        if (HeliosOptimize.shouldSkip(101321, packageInfo)) {
            return packageInfo.packageName;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101321, packageInfo, objArr)) {
            return packageInfo.packageName;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(178510760);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String str = packageInfo.packageName;
        heliosApiHook.postInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, str, extraInfo, true);
        return str;
    }

    public static List com_bytedance_ott_sourceui_api_service_CastFrontService_178510760_android_content_pm_PackageManager_queryIntentActivities(PackageManager packageManager, Intent intent, int i) {
        if (HeliosOptimize.shouldSkip(101311, packageManager)) {
            return packageManager.queryIntentActivities(intent, i);
        }
        Object[] objArr = {intent, Integer.valueOf(i)};
        if (HeliosOptimize.shouldSkip(101311, packageManager, objArr)) {
            return packageManager.queryIntentActivities(intent, i);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/content/Intent;I)Ljava/util/List;");
        extraInfo.setHashTokenValue(178510760);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101311, "android/content/pm/PackageManager", "queryIntentActivities", packageManager, objArr, "java.util.List", extraInfo);
        return resultPreInvoke.isIntercept() ? (List) resultPreInvoke.getReturnValue() : packageManager.queryIntentActivities(intent, i);
    }

    @Override // android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        com_bytedance_ott_sourceui_api_service_CastFrontService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(this, context);
    }

    public void com_bytedance_ott_sourceui_api_service_CastFrontService__attachBaseContext$___twin___(Context context) {
        super.attachBaseContext(context);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        return com_bytedance_ott_sourceui_api_service_CastFrontService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(this, intent, i, i2);
    }

    public static final class Companion {
        public final boolean isFrontServiceRunning() {
            return CastFrontService.isFrontServiceRunning;
        }

        public final void setFrontServiceRunning(boolean z) {
            CastFrontService.isFrontServiceRunning = z;
        }
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
    }

    private final int getNotificationLogoId() {
        CastSourceUIConfig config = CastSourceUIApiAppLogEvent.INSTANCE.getConfig();
        if (config != null) {
            return config.getNotificationIconId();
        }
        return -1;
    }

    private final boolean showLargeIcon() {
        List<String> list = this.blackListOfLargeIcon;
        String str = Build.MODEL;
        if (str == null) {
            str = "";
        }
        return !list.contains(str);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.bytedance.ott.sourceui.api.service.CastFrontService$castPlayerListener$1] */
    public CastFrontService() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("PRA-AL00X");
        this.blackListOfLargeIcon = arrayList;
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        stopForeground(true);
        NotificationManagerCompat.from(this).cancel(notificationId);
        isFrontServiceRunning = false;
        notificationId = -1;
        CastSourceUIManager.INSTANCE.removeGlobalPlayListener(this.castPlayerListener);
    }

    private final ComponentName getCompoentName() {
        try {
            Context applicationContext = getApplicationContext();
            Intrinsics.checkExpressionValueIsNotNull(applicationContext, "applicationContext");
            PackageManager packageManager = applicationContext.getPackageManager();
            String packageName = getPackageName();
            if (packageName == null) {
                Intrinsics.throwNpe();
            }
            PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(packageManager, packageName, 0);
            Intent intent = new Intent("android.intent.action.MAIN", (Uri) null);
            intent.addCategory("android.intent.category.LAUNCHER");
            intent.setPackage(com_bytedance_ott_sourceui_api_service_CastFrontService_178510760_android_content_pm_PackageInfo_packageName(packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo));
            Context applicationContext2 = getApplicationContext();
            Intrinsics.checkExpressionValueIsNotNull(applicationContext2, "applicationContext");
            List listCom_bytedance_ott_sourceui_api_service_CastFrontService_178510760_android_content_pm_PackageManager_queryIntentActivities = com_bytedance_ott_sourceui_api_service_CastFrontService_178510760_android_content_pm_PackageManager_queryIntentActivities(applicationContext2.getPackageManager(), intent, 0);
            Intrinsics.checkExpressionValueIsNotNull(listCom_bytedance_ott_sourceui_api_service_CastFrontService_178510760_android_content_pm_PackageManager_queryIntentActivities, "applicationContext.packa…ivities(resolveIntent, 0)");
            ResolveInfo resolveInfo = (ResolveInfo) listCom_bytedance_ott_sourceui_api_service_CastFrontService_178510760_android_content_pm_PackageManager_queryIntentActivities.iterator().next();
            if (resolveInfo != null) {
                ActivityInfo activityInfo = resolveInfo.activityInfo;
                String str = activityInfo.packageName;
                String str2 = activityInfo.name;
                Intent intent2 = new Intent("android.intent.action.MAIN");
                intent2.setFlags(268435456);
                intent2.addCategory("android.intent.category.LAUNCHER");
                return new ComponentName(str, str2);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ott.sou1.api.se.CastFrontService", "getCompoentName", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(getApplicationContext(), "启动失败", 1));
        }
        return null;
    }

    private final Notification getNotification() {
        String title;
        String title2;
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.addCategory("android.intent.category.LAUNCHER");
        ComponentName compoentName = getCompoentName();
        if (compoentName != null) {
            intent.setComponent(compoentName);
        }
        intent.setFlags(268435456);
        intent.addFlags(2097152);
        NotificationCompat.Builder builder = new NotificationCompat.Builder(getApplicationContext(), "com.ss.android.ugc.aweme.projectscreen_impl.service.cast");
        builder.setContentTitle("投屏中");
        CastSourceUIManager castSourceUIManager = CastSourceUIManager.INSTANCE;
        ICastSourceUIDepend castingDepend = castSourceUIManager.getCastingDepend();
        if (castingDepend != null && castingDepend.getSceneId() == 105) {
            title = "悟空浏览器投屏中";
        } else {
            PlayInfo castingPlayInfo = castSourceUIManager.getCastingPlayInfo();
            title = null;
            if (castingPlayInfo != null && (title2 = castingPlayInfo.getTitle()) != null && title2.length() != 0) {
                PlayInfo castingPlayInfo2 = castSourceUIManager.getCastingPlayInfo();
                if (castingPlayInfo2 != null) {
                    title = castingPlayInfo2.getTitle();
                }
            } else {
                title = "";
            }
        }
        builder.setContentText(title);
        builder.setWhen(System.currentTimeMillis());
        builder.setContentIntent(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(getApplicationContext(), 5, intent, 67108864));
        builder.setSmallIcon(getNotificationLogoId());
        Notification notificationBuild = builder.build();
        Intrinsics.checkExpressionValueIsNotNull(notificationBuild, "builder.build()");
        return notificationBuild;
    }

    @Override // android.app.Service
    public void onRebind(Intent intent) {
        super.onRebind(intent);
    }

    private final void initNotificationChannel(Context context) {
        if (Build.VERSION.SDK_INT >= 26) {
            Object systemService = context.getSystemService("notification");
            if (systemService != null) {
                ((NotificationManager) systemService).createNotificationChannel(new NotificationChannel("com.ss.android.ugc.aweme.projectscreen_impl.service.cast", CHANNEL_NAME, 2));
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.app.NotificationManager");
        }
    }

    public final void updateNotification(Intent intent) {
        isFrontServiceRunning = true;
        if (notificationId == -1) {
            int iHashCode = CHANNEL_NAME.hashCode();
            notificationId = iHashCode;
            startForeground(iHashCode, getNotification());
            return;
        }
        NotificationManagerCompat.from(this).notify(notificationId, getNotification());
    }

    @Override // android.app.Service
    public void onStart(Intent intent, int i) {
        super.onStart(intent, i);
    }

    public static void com_bytedance_ott_sourceui_api_service_CastFrontService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(CastFrontService castFrontService, Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        castFrontService.com_bytedance_ott_sourceui_api_service_CastFrontService__attachBaseContext$___twin___(context);
    }

    public int com_bytedance_ott_sourceui_api_service_CastFrontService__onStartCommand$___twin___(Intent intent, int i, int i2) {
        CastSourceUIManager castSourceUIManager = CastSourceUIManager.INSTANCE;
        castSourceUIManager.removeGlobalPlayListener(this.castPlayerListener);
        castSourceUIManager.addGlobalPlayListener(this.castPlayerListener);
        initNotificationChannel(this);
        updateNotification(intent);
        return 2;
    }

    public static int com_bytedance_ott_sourceui_api_service_CastFrontService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(CastFrontService castFrontService, Intent intent, int i, int i2) {
        int iCom_bytedance_ott_sourceui_api_service_CastFrontService__onStartCommand$___twin___ = castFrontService.com_bytedance_ott_sourceui_api_service_CastFrontService__onStartCommand$___twin___(intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(CastFrontService.class.getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(CastFrontService.class.getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(CastFrontService.class.getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return iCom_bytedance_ott_sourceui_api_service_CastFrontService__onStartCommand$___twin___;
    }
}
