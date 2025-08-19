package com.huawei.multimedia.audiokit.interfaces;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.multimedia.audiokit.utils.LogUtils;

/* loaded from: classes49.dex */
public class FeatureKitManager {
    public IAudioKitCallback mCallBack;
    public static final Object SET_CALL_BACK_LOCK = new Object();
    public static final Object NEW_FEATUREMANAGER_LOCK = new Object();
    public static final Object BIND_SERVICE_LOCK = new Object();
    public static final Object UNBIND_SERVICE_LOCK = new Object();
    public static FeatureKitManager sInstance = null;

    public IAudioKitCallback getCallBack() {
        return this.mCallBack;
    }

    public static FeatureKitManager getInstance() {
        FeatureKitManager featureKitManager;
        synchronized (NEW_FEATUREMANAGER_LOCK) {
            if (sInstance == null) {
                sInstance = new FeatureKitManager();
            }
            featureKitManager = sInstance;
        }
        return featureKitManager;
    }

    public void setCallBack(IAudioKitCallback iAudioKitCallback) {
        this.mCallBack = iAudioKitCallback;
    }

    public boolean isAudioKitSupport(Context context) {
        if (context == null) {
            return false;
        }
        PackageManager packageManager = context.getPackageManager();
        if (packageManager != null) {
            try {
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(packageManager, "com.huawei.multimedia.audioengine", 0) == null) {
                    LogUtils.info("HwAudioKit.FeatureKitManager", "packageInfo is null");
                    return false;
                }
                return true;
            } catch (PackageManager.NameNotFoundException unused) {
                LogUtils.error("HwAudioKit.FeatureKitManager", "isAudioKitSupport ,NameNotFoundException");
                return false;
            }
        }
        return true;
    }

    public void onCallBack(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCallBack, result =");
        sb.append(i);
        LogUtils.info("HwAudioKit.FeatureKitManager", StringBuilderCache.release(sb));
        synchronized (SET_CALL_BACK_LOCK) {
            if (getCallBack() != null) {
                getCallBack().onResult(i);
            }
        }
    }

    public void unbindService(Context context, ServiceConnection serviceConnection) {
        LogUtils.info("HwAudioKit.FeatureKitManager", "unbindService");
        synchronized (UNBIND_SERVICE_LOCK) {
            if (context != null) {
                context.unbindService(serviceConnection);
            }
        }
    }

    public <T extends AudioFeaturesKit> T createFeatureKit(int i, Context context) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createFeatureKit, type =");
        sb.append(i);
        LogUtils.info("HwAudioKit.FeatureKitManager", StringBuilderCache.release(sb));
        if (context == null) {
            return null;
        }
        if (i != 1) {
            LogUtils.info("HwAudioKit.FeatureKitManager", "createFeatureKit, type error");
            return null;
        }
        HwAudioKaraokeFeatureKit hwAudioKaraokeFeatureKit = new HwAudioKaraokeFeatureKit(context);
        hwAudioKaraokeFeatureKit.initialize(context);
        return hwAudioKaraokeFeatureKit;
    }

    public void bindService(Context context, ServiceConnection serviceConnection, String str) {
        synchronized (BIND_SERVICE_LOCK) {
            if (context == null) {
                return;
            }
            Intent intent = new Intent();
            intent.setClassName("com.huawei.multimedia.audioengine", str);
            try {
                LogUtils.info("HwAudioKit.FeatureKitManager", "bindService");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(context, intent, serviceConnection, 1);
            } catch (SecurityException e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("bindService, SecurityException, ");
                sb.append(e.getMessage());
                LogUtils.error("HwAudioKit.FeatureKitManager", StringBuilderCache.release(sb));
            }
        }
    }
}
