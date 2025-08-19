package com.bytedance.android.livesdk.performance;

import X.C442650HHg;
import android.app.Application;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;

/* loaded from: classes3.dex */
public class LiveSdkInitHelper {
    public static boolean isEnableEnterRoomOpt;
    public static boolean isEnableLauncherOpt;
    public static boolean isEnableServiceOpt;
    public static boolean isEnableSettingOpt;
    public static final Executor liveExecutor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
    public static CountDownLatch liveFeedProtoDecodersLock;

    public static Executor getLiveExecutor() {
        return liveExecutor;
    }

    public static CountDownLatch getLiveFeedProtoDecodersLock() {
        return liveFeedProtoDecodersLock;
    }

    public static boolean isEnableEnterRoomOpt() {
        return isEnableEnterRoomOpt;
    }

    public static boolean isEnableLauncherOpt() {
        return isEnableLauncherOpt;
    }

    public static boolean isEnableServiceOpt() {
        return isEnableServiceOpt;
    }

    public static boolean isEnableSettingOpt() {
        return isEnableSettingOpt;
    }

    public static Context getContext() {
        if (C442650HHg.LIZ() == null) {
            return getApplicationUsingReflection();
        }
        return C442650HHg.LIZ();
    }

    public static Application getApplicationUsingReflection() {
        try {
            return (Application) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]), null, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.pe.LiveSdkInitHelper", "getApplicationUsingReflection", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static void setEnableEnterRoomOpt(boolean z) {
        isEnableEnterRoomOpt = z;
    }

    public static void setEnableLauncherOpt(boolean z) {
        isEnableLauncherOpt = z;
    }

    public static void setEnableServiceOpt(boolean z) {
        isEnableServiceOpt = z;
    }

    public static void setEnableSettingOpt(boolean z) {
        isEnableSettingOpt = z;
    }

    public static void setLiveFeedProtoDecodersLock(CountDownLatch countDownLatch) {
        liveFeedProtoDecodersLock = countDownLatch;
    }
}
