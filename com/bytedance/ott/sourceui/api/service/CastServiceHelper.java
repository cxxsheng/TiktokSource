package com.bytedance.ott.sourceui.api.service;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ott.cast.entity.serivce.ICastNotificationService;
import com.bytedance.ott.cast.entity.utils.context.SDKContext;
import com.bytedance.ott.sourceui.api.CastSourceUIManager;
import com.bytedance.ott.sourceui.api.common.CastSourceUIConfig;
import com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend;
import com.bytedance.ott.sourceui.api.log.CastSourceUIApiAppLogEvent;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes44.dex */
public final class CastServiceHelper {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    public static final CastServiceHelper INSTANCE;
    public static final Runnable delayStopFrontServiceRunnable;
    public static final Lazy delayTaskTime$delegate;
    public static long frontServiceInBackgroundTime;
    public static boolean hasStartService;
    public static long lastConnectTime;
    public static final Lazy mainHandler$delegate;
    public static final Lazy notificationService$delegate;
    public static long onceMaxBgDuration;
    public static long startBackgroundServiceTime;
    public static long startFrontServiceTime;

    public final long getDelayTaskTime() {
        Lazy lazy = delayTaskTime$delegate;
        KProperty[] kPropertyArr = $$delegatedProperties;
        return ((Number) lazy.getValue()).longValue();
    }

    public final Handler getMainHandler() {
        Lazy lazy = mainHandler$delegate;
        KProperty[] kPropertyArr = $$delegatedProperties;
        return (Handler) lazy.getValue();
    }

    public final ICastNotificationService getNotificationService() {
        Lazy lazy = notificationService$delegate;
        KProperty[] kPropertyArr = $$delegatedProperties;
        return (ICastNotificationService) lazy.getValue();
    }

    public final Runnable getDelayStopFrontServiceRunnable() {
        return delayStopFrontServiceRunnable;
    }

    public final long getFrontServiceInBackgroundTime() {
        return frontServiceInBackgroundTime;
    }

    public final boolean getHasStartService() {
        return hasStartService;
    }

    public final long getLastConnectTime() {
        return lastConnectTime;
    }

    public final long getOnceMaxBgDuration() {
        return onceMaxBgDuration;
    }

    public final long getStartBackgroundServiceTime() {
        return startBackgroundServiceTime;
    }

    public final long getStartFrontServiceTime() {
        return startFrontServiceTime;
    }

    public final void startDelayStopServiceRunnable() {
        lastConnectTime = System.currentTimeMillis();
    }

    public final void postDelayRunnable() {
        getMainHandler().postDelayed(delayStopFrontServiceRunnable, getDelayTaskTime() - (System.currentTimeMillis() - lastConnectTime));
    }

    public final void tryStopFrontService() {
        if (hasStartService) {
            hasStartService = false;
            ICastNotificationService notificationService = getNotificationService();
            if (notificationService != null) {
                notificationService.sendNotificationServiceStop();
            }
            QmiHandler.removeCallbacks2(getMainHandler(), delayStopFrontServiceRunnable);
            Context context = SDKContext.INSTANCE.getContext();
            Intent intent = new Intent(context, (Class<?>) CastFrontService.class);
            if (context != null) {
                context.stopService(intent);
            }
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(CastServiceHelper.class), "delayTaskTime", "getDelayTaskTime()J");
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(CastServiceHelper.class), "notificationService", "getNotificationService()Lcom/bytedance/ott/cast/entity/serivce/ICastNotificationService;");
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(CastServiceHelper.class), "mainHandler", "getMainHandler()Landroid/os/Handler;");
        Reflection.property1(propertyReference1Impl3);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
        INSTANCE = new CastServiceHelper();
        delayTaskTime$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(31));
        delayStopFrontServiceRunnable = new Runnable() { // from class: com.bytedance.ott.sourceui.api.service.CastServiceHelper$delayStopFrontServiceRunnable$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                CastServiceHelper castServiceHelper = CastServiceHelper.INSTANCE;
                if (castServiceHelper.getHasStartService()) {
                    if (System.currentTimeMillis() - castServiceHelper.getLastConnectTime() >= castServiceHelper.getDelayTaskTime()) {
                        castServiceHelper.tryStopFrontService();
                    } else {
                        castServiceHelper.postDelayRunnable();
                    }
                }
            }
        };
        notificationService$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(32));
        mainHandler$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(133));
    }

    public final void tryStartFrontService() {
        ICastNotificationService notificationService;
        int sceneId;
        ICastNotificationService notificationService2 = getNotificationService();
        if (notificationService2 != null && notificationService2.castEnableShowNotification() && (notificationService = getNotificationService()) != null) {
            ICastSourceUIDepend castingDepend = CastSourceUIManager.INSTANCE.getCastingDepend();
            if (castingDepend != null) {
                sceneId = castingDepend.getSceneId();
            } else {
                sceneId = 0;
            }
            if (notificationService.enableShowNotificationScene(sceneId)) {
                CastSourceUIConfig config = CastSourceUIApiAppLogEvent.INSTANCE.getConfig();
                if ((config == null || config.getNotificationIconId() != -1) && !hasStartService) {
                    hasStartService = true;
                    ICastNotificationService notificationService3 = getNotificationService();
                    if (notificationService3 != null) {
                        notificationService3.sendNotificationServiceStart();
                    }
                    startFrontServiceTime = System.currentTimeMillis();
                    frontServiceInBackgroundTime = 0L;
                    onceMaxBgDuration = 0L;
                    startBackgroundServiceTime = 0L;
                    Handler mainHandler = getMainHandler();
                    Runnable runnable = delayStopFrontServiceRunnable;
                    QmiHandler.removeCallbacks2(mainHandler, runnable);
                    lastConnectTime = System.currentTimeMillis();
                    getMainHandler().postDelayed(runnable, getDelayTaskTime());
                    Context context = SDKContext.INSTANCE.getContext();
                    Intent intent = new Intent(context, (Class<?>) CastFrontService.class);
                    try {
                        if (Build.VERSION.SDK_INT >= 26) {
                            if (context != null) {
                                context.startForegroundService(intent);
                            }
                        } else if (context != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_startService(context, intent);
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ott.sou1.api.se.CastServiceHelper", "tryStartFrontService", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            }
        }
    }

    public final void setFrontServiceInBackgroundTime(long j) {
        frontServiceInBackgroundTime = j;
    }

    public final void setHasStartService(boolean z) {
        hasStartService = z;
    }

    public final void setLastConnectTime(long j) {
        lastConnectTime = j;
    }

    public final void setOnceMaxBgDuration(long j) {
        onceMaxBgDuration = j;
    }

    public final void setStartBackgroundServiceTime(long j) {
        startBackgroundServiceTime = j;
    }

    public final void setStartFrontServiceTime(long j) {
        startFrontServiceTime = j;
    }
}
