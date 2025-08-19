package com.ss.bytertc.base.media.screen;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.graphics.BitmapFactory;
import android.media.projection.MediaProjection;
import android.media.projection.MediaProjectionManager;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.realx.base.ContextUtils;
import com.bytedance.realx.base.RXLogging;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ss.bytertc.base.media.screen.RXScreenCaptureService;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes43.dex */
public class RXScreenCaptureService extends Service {
    public static AtomicBoolean serviceStarted = new AtomicBoolean(false);
    public String mContentText;
    public Handler mHandler;
    public HandlerThread mHandlerThread;
    public String mLaunchActivity;
    public MediaProjection mMediaProjection;
    public MediaProjectionManager mMediaProjectionManager;
    public Intent mPermissionReulstData;
    public boolean mPicoCreateMediaProjection;
    public int mLargeIcon = -1;
    public int mSmallIcon = -1;

    /* renamed from: com_ss_bytertc_base_media_screen_RXScreenCaptureService_-565798152_android_media_projection_MediaProjection_stop, reason: not valid java name */
    public static void m1022x408ffe80(MediaProjection mediaProjection) {
        if (HeliosOptimize.shouldSkip(102102, mediaProjection)) {
            mediaProjection.stop();
            return;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102102, mediaProjection, objArr)) {
            mediaProjection.stop();
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()V");
        extraInfo.setHashTokenValue(-565798152);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(102102, "android/media/projection/MediaProjection", "stop", mediaProjection, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        mediaProjection.stop();
    }

    public static MediaProjection com_ss_bytertc_base_media_screen_RXScreenCaptureService_1752479619_android_media_projection_MediaProjectionManager_getMediaProjection(MediaProjectionManager mediaProjectionManager, int i, Intent intent) {
        if (HeliosOptimize.shouldSkip(102101, mediaProjectionManager)) {
            return mediaProjectionManager.getMediaProjection(i, intent);
        }
        Object[] objArr = {Integer.valueOf(i), intent};
        if (HeliosOptimize.shouldSkip(102101, mediaProjectionManager, objArr)) {
            return mediaProjectionManager.getMediaProjection(i, intent);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(ILandroid/content/Intent;)Landroid/media/projection/MediaProjection;");
        extraInfo.setHashTokenValue(1752479619);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102101, "android/media/projection/MediaProjectionManager", "getMediaProjection", mediaProjectionManager, objArr, "android.media.projection.MediaProjection", extraInfo);
        return resultPreInvoke.isIntercept() ? (MediaProjection) resultPreInvoke.getReturnValue() : mediaProjectionManager.getMediaProjection(i, intent);
    }

    @Override // android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        com_ss_bytertc_base_media_screen_RXScreenCaptureService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(this, context);
    }

    public void com_ss_bytertc_base_media_screen_RXScreenCaptureService__attachBaseContext$___twin___(Context context) {
        super.attachBaseContext(context);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        return com_ss_bytertc_base_media_screen_RXScreenCaptureService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(this, intent, i, i2);
    }

    public static /* synthetic */ void lambda$audioDispose$6() {
        ScreenAudioCaptureAndroidManager.INSTANCE().dispose();
    }

    public static /* synthetic */ void lambda$stopAudioCapture$5() {
        ScreenAudioCaptureAndroidManager.INSTANCE().stopAudioCapture();
    }

    public static /* synthetic */ void lambda$stopCapture$1() {
        ScreenCaptureAndroidManager.INSTANCE().stopCapture();
    }

    private void audioDispose() {
        this.mHandler.post(new Runnable() { // from class: X.1BpF
            @Override // java.lang.Runnable
            public final void run() {
                RXScreenCaptureService.lambda$audioDispose$6();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startAudioCapture$4() {
        ScreenAudioCaptureAndroidManager.INSTANCE().startAudioCapture(this.mMediaProjection);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$stop$7() {
        stopMediaProjection();
        stopForeground(true);
        stopSelf();
    }

    private void startAudioCapture() {
        createOrGetMediaProjection();
        this.mHandler.post(new Runnable() { // from class: X.1BpD
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$startAudioCapture$4();
            }
        });
    }

    private void stopAudioCapture() {
        this.mHandler.post(new Runnable() { // from class: X.1BpG
            @Override // java.lang.Runnable
            public final void run() {
                RXScreenCaptureService.lambda$stopAudioCapture$5();
            }
        });
    }

    private void stopMediaProjection() {
        MediaProjection mediaProjection = this.mMediaProjection;
        if (mediaProjection != null) {
            m1022x408ffe80(mediaProjection);
            this.mMediaProjection = null;
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        serviceStarted.compareAndSet(true, false);
        HandlerThread handlerThread = this.mHandlerThread;
        if (handlerThread != null) {
            handlerThread.quitSafely();
        }
    }

    private void stop() {
        serviceStarted.compareAndSet(true, false);
        this.mHandler.post(new Runnable() { // from class: X.1BpI
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$stop$7();
            }
        });
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        serviceStarted.compareAndSet(false, true);
        RXLogging.w("RXScreenCaptureService", String.format("[ScreenCapture] RXScreenCaptureService::onCreate success!", new Object[0]));
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("RXScreenCaptureService");
        this.mHandlerThread = pthreadHandlerThreadV2;
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(this.mHandlerThread.getLooper());
        QmiHandler.setName2(transmitHandler, "RXScreenCaptureService_onCreate_mHandler");
        this.mHandler = transmitHandler;
    }

    private void createOrGetMediaProjection() {
        Context applicationContext = ContextUtils.getApplicationContext();
        if (this.mMediaProjection == null) {
            if (this.mMediaProjectionManager == null && applicationContext != null) {
                this.mMediaProjectionManager = (MediaProjectionManager) applicationContext.getSystemService("media_projection");
            }
            MediaProjectionManager mediaProjectionManager = this.mMediaProjectionManager;
            if (mediaProjectionManager != null) {
                this.mMediaProjection = com_ss_bytertc_base_media_screen_RXScreenCaptureService_1752479619_android_media_projection_MediaProjectionManager_getMediaProjection(mediaProjectionManager, -1, this.mPermissionReulstData);
            }
            if (this.mMediaProjection == null && this.mPicoCreateMediaProjection) {
                try {
                    this.mMediaProjection = (MediaProjection) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(MediaProjectionManager.class.getMethod("createMediaProjection", new Class[0]), this.mMediaProjectionManager, new Object[0]);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.byt.ba.med.scr1.RXScreenCaptureService", "createOrGetMediaProjection", "java/lang/Exception", ProfileManager.VERSION);
                    this.mMediaProjection = null;
                }
            }
        }
    }

    private void createNotificationChannel() {
        int i;
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(this.mLaunchActivity);
            if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName != null) {
                Notification.Builder builder = new Notification.Builder(getApplicationContext());
                Intent intent = new Intent(this, (Class<?>) clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName);
                int i2 = Build.VERSION.SDK_INT;
                if (i2 > 30) {
                    i = 201326592;
                } else {
                    i = 134217728;
                }
                builder.setContentIntent(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(this, 0, intent, i)).setLargeIcon(BitmapFactory.decodeResource(getResources(), this.mLargeIcon)).setSmallIcon(this.mSmallIcon).setContentText(this.mContentText).setWhen(System.currentTimeMillis());
                if (i2 >= 26) {
                    builder.setChannelId("notification_id");
                    ((NotificationManager) getSystemService("notification")).createNotificationChannel(new NotificationChannel("notification_id", "notification_name", 2));
                }
                Notification notificationBuild = builder.build();
                notificationBuild.defaults = 1;
                if (i2 >= 33) {
                    startForeground(110, notificationBuild, 32);
                } else {
                    startForeground(110, notificationBuild);
                }
            }
        } catch (ClassNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.ba.med.scr1.RXScreenCaptureService", "createNotificationChannel", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static /* synthetic */ void lambda$dispose$3(int i) {
        ScreenCaptureAndroidManager.INSTANCE().dispose(i);
    }

    public static int getCommand(Intent intent) {
        if (intent == null) {
            return -1;
        }
        return intent.getIntExtra("ACTION", -1);
    }

    public static Intent getData(Intent intent) {
        if (intent == null) {
            return null;
        }
        return (Intent) intent.getParcelableExtra("DATA");
    }

    private void stopCapture(Intent intent) {
        this.mHandler.post(new Runnable() { // from class: X.1BpB
            @Override // java.lang.Runnable
            public final void run() {
                RXScreenCaptureService.lambda$stopCapture$1();
            }
        });
    }

    private void dispose(Intent intent) {
        Intent data = getData(intent);
        if (data == null) {
            return;
        }
        final int intExtra = data.getIntExtra("hc", 0);
        this.mHandler.post(new Runnable() { // from class: X.1BpC
            @Override // java.lang.Runnable
            public final void run() {
                RXScreenCaptureService.lambda$dispose$3(intExtra);
            }
        });
    }

    private void changeCaptureFormat(Intent intent) {
        Intent data = getData(intent);
        if (data == null) {
            return;
        }
        final int intExtra = data.getIntExtra("w", 0);
        final int intExtra2 = data.getIntExtra("h", 0);
        final int intExtra3 = data.getIntExtra("if", 0);
        this.mHandler.post(new Runnable() { // from class: X.1BpE
            @Override // java.lang.Runnable
            public final void run() {
                RXScreenCaptureService.lambda$changeCaptureFormat$2(intExtra, intExtra2, intExtra3);
            }
        });
    }

    private void startCapture(Intent intent) {
        Intent data = getData(intent);
        if (data == null) {
            return;
        }
        createOrGetMediaProjection();
        final int intExtra = data.getIntExtra("w", 0);
        final int intExtra2 = data.getIntExtra("h", 0);
        final int intExtra3 = data.getIntExtra("if", 0);
        final int intExtra4 = data.getIntExtra("minfr", 0);
        this.mHandler.post(new Runnable() { // from class: X.1BpH
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$startCapture$0(intExtra, intExtra2, intExtra3, intExtra4);
            }
        });
    }

    private void startLaunch(Intent intent) {
        Intent data = getData(intent);
        if (data == null) {
            return;
        }
        this.mLargeIcon = data.getIntExtra("largei", -1);
        this.mSmallIcon = data.getIntExtra("largei", -1);
        this.mLaunchActivity = data.getStringExtra("activity");
        this.mContentText = data.getStringExtra("contentText");
        this.mPicoCreateMediaProjection = data.getBooleanExtra("pico_create_media_projection", false);
        if (!TextUtils.isEmpty(this.mLaunchActivity)) {
            int i = this.mLargeIcon;
            if (i == -1 && this.mSmallIcon == -1) {
                return;
            }
            if (this.mSmallIcon == -1) {
                this.mSmallIcon = i;
            }
            if (i == -1) {
                this.mLargeIcon = this.mSmallIcon;
            }
            this.mPermissionReulstData = (Intent) data.getParcelableExtra("PermissionResult");
            createNotificationChannel();
        }
    }

    public static void com_ss_bytertc_base_media_screen_RXScreenCaptureService_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_serviceAttachBaseContext(RXScreenCaptureService rXScreenCaptureService, Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        rXScreenCaptureService.com_ss_bytertc_base_media_screen_RXScreenCaptureService__attachBaseContext$___twin___(context);
    }

    public static /* synthetic */ void lambda$changeCaptureFormat$2(int i, int i2, int i3) {
        ScreenCaptureAndroidManager.INSTANCE().changeCaptureFormat(i, i2, i3);
    }

    public static Intent getServiceIntent(Context context, int i, Intent intent) {
        Intent intent2 = new Intent(context, (Class<?>) RXScreenCaptureService.class);
        intent2.putExtra("ACTION", i);
        if (intent != null) {
            intent2.putExtra("DATA", intent);
        }
        return intent2;
    }

    public int com_ss_bytertc_base_media_screen_RXScreenCaptureService__onStartCommand$___twin___(Intent intent, int i, int i2) {
        switch (getCommand(intent)) {
            case 0:
                startLaunch(intent);
                break;
            case 1:
                startCapture(intent);
                break;
            case 2:
                stopCapture(intent);
                break;
            case 3:
                changeCaptureFormat(intent);
                break;
            case 5:
                dispose(intent);
                break;
            case 6:
                startAudioCapture();
                break;
            case 7:
                stopAudioCapture();
                break;
            case 8:
                audioDispose();
                break;
            case 9:
                stop();
                break;
        }
        return 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startCapture$0(int i, int i2, int i3, int i4) {
        ScreenCaptureAndroidManager.INSTANCE().startCapture(i, i2, i3, i4, this.mMediaProjection);
    }

    public static int com_ss_bytertc_base_media_screen_RXScreenCaptureService_com_ss_android_ugc_aweme_lancet_KeepAliveLancet_onStartCommand(RXScreenCaptureService rXScreenCaptureService, Intent intent, int i, int i2) {
        int iCom_ss_bytertc_base_media_screen_RXScreenCaptureService__onStartCommand$___twin___ = rXScreenCaptureService.com_ss_bytertc_base_media_screen_RXScreenCaptureService__onStartCommand$___twin___(intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(rXScreenCaptureService.getClass().getName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(rXScreenCaptureService.getClass().getName());
            sb.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb));
            return 2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(rXScreenCaptureService.getClass().getName());
        sb2.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
        return iCom_ss_bytertc_base_media_screen_RXScreenCaptureService__onStartCommand$___twin___;
    }
}
