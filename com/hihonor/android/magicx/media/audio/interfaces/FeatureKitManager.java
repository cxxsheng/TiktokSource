package com.hihonor.android.magicx.media.audio.interfaces;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.hihonor.android.magicx.media.audio.utils.LogUtils;

/* loaded from: classes49.dex */
public class FeatureKitManager {
    public IAudioServiceCallback mCallBack;
    public static final Object SET_CALL_BACK_LOCK = new Object();
    public static final Object NEW_FEATUREMANAGER_LOCK = new Object();
    public static final Object BIND_SERVICE_LOCK = new Object();
    public static final Object UNBIND_SERVICE_LOCK = new Object();
    public static FeatureKitManager sInstance = null;

    public IAudioServiceCallback getCallBack() {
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

    public void setCallBack(IAudioServiceCallback iAudioServiceCallback) {
        this.mCallBack = iAudioServiceCallback;
    }

    public void onCallBack(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCallBack, result =");
        sb.append(i);
        LogUtils.info("HnAudioEngine.FeatureKitManager", StringBuilderCache.release(sb));
        synchronized (SET_CALL_BACK_LOCK) {
            if (getCallBack() != null) {
                getCallBack().onResult(i);
            }
        }
    }

    public static boolean isAudioKitSupport(Context context) {
        if (context == null) {
            return false;
        }
        PackageManager packageManager = context.getPackageManager();
        try {
            if (packageManager != null) {
                int i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(packageManager, "com.hihonor.android.magicx.media.audioengine", 0).versionCode / 1000;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" isDeviceSupport is true, enginVersionCode=");
                sb.append(i);
                sb.append(" audioKitVersionCode=");
                sb.append(1000000L);
                LogUtils.info("HnAudioEngine.FeatureKitManager", StringBuilderCache.release(sb));
                if (i < 1000000) {
                    LogUtils.error("HnAudioEngine.FeatureKitManager", "found package: com.hihonor.android.magicx.media.audioengine");
                    return false;
                }
                return true;
            }
            LogUtils.error("HnAudioEngine.FeatureKitManager", "packageManager is null");
            return false;
        } catch (PackageManager.NameNotFoundException unused) {
            LogUtils.error("HnAudioEngine.FeatureKitManager", "isAudioKitSupport ,NameNotFoundException");
            return false;
        }
    }

    public void unbindService(Context context, ServiceConnection serviceConnection) {
        LogUtils.info("HnAudioEngine.FeatureKitManager", "unbindService");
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
        LogUtils.info("HnAudioEngine.FeatureKitManager", StringBuilderCache.release(sb));
        if (context == null) {
            return null;
        }
        if (i != 1) {
            if (i != 2) {
                LogUtils.info("HnAudioEngine.FeatureKitManager", "createFeatureKit, type error");
                return null;
            }
            HnAdvancedRecordClient hnAdvancedRecordClient = new HnAdvancedRecordClient(context);
            hnAdvancedRecordClient.initialize(context);
            return hnAdvancedRecordClient;
        }
        HnEarReturnClient hnEarReturnClient = new HnEarReturnClient(context);
        hnEarReturnClient.initialize(context);
        return hnEarReturnClient;
    }

    public void bindService(Context context, ServiceConnection serviceConnection, String str) {
        synchronized (BIND_SERVICE_LOCK) {
            if (context == null) {
                return;
            }
            Intent intent = new Intent();
            intent.setClassName("com.hihonor.android.magicx.media.audioengine", str);
            try {
                LogUtils.info("HnAudioEngine.FeatureKitManager", "bindService");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(context, intent, serviceConnection, 1);
            } catch (SecurityException e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("bindService, SecurityException, ");
                sb.append(e.getMessage());
                LogUtils.error("HnAudioEngine.FeatureKitManager", StringBuilderCache.release(sb));
            }
        }
    }
}
