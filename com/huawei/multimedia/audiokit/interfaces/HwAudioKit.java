package com.huawei.multimedia.audiokit.interfaces;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.RemoteException;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.multimedia.audioengine.IHwAudioEngine;
import com.huawei.multimedia.audiokit.BuildConfig;
import com.huawei.multimedia.audiokit.utils.LogUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes49.dex */
public class HwAudioKit {
    public static final List<Integer> DEFAULT_FEATURE_LIST = new ArrayList(0);
    public Context mContext;
    public FeatureKitManager mFeatureKitManager;
    public IHwAudioEngine mIHwAudioEngine;
    public boolean mIsServiceConnected;
    public IBinder mService;
    public ServiceConnection mConnection = new ServiceConnection() { // from class: com.huawei.multimedia.audiokit.interfaces.HwAudioKit.1
        public AsyncContext _async_context;

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                com_huawei_multimedia_audiokit_interfaces_HwAudioKit$1_fork_by_transmit_onServiceConnected(componentName, iBinder);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            LogUtils.info("HwAudioKit.HwAudioKit", "onServiceDisconnected");
            HwAudioKit hwAudioKit = HwAudioKit.this;
            hwAudioKit.mIHwAudioEngine = null;
            hwAudioKit.mIsServiceConnected = false;
            hwAudioKit.mFeatureKitManager.onCallBack(4);
        }

        public void com_huawei_multimedia_audiokit_interfaces_HwAudioKit$1_fork_by_transmit_onServiceConnected(ComponentName componentName, IBinder iBinder) throws RemoteException {
            HwAudioKit.this.mIHwAudioEngine = IHwAudioEngine.Stub.asInterface(iBinder);
            LogUtils.info("HwAudioKit.HwAudioKit", "onServiceConnected");
            HwAudioKit hwAudioKit = HwAudioKit.this;
            if (hwAudioKit.mIHwAudioEngine != null) {
                hwAudioKit.mIsServiceConnected = true;
                LogUtils.info("HwAudioKit.HwAudioKit", "onServiceConnected, mIHwAudioEngine is not null");
                HwAudioKit.this.mFeatureKitManager.onCallBack(0);
                HwAudioKit hwAudioKit2 = HwAudioKit.this;
                hwAudioKit2.serviceInit(hwAudioKit2.mContext.getPackageName(), BuildConfig.VERSION_NAME);
                HwAudioKit.this.serviceLinkToDeath(iBinder);
            }
        }
    };
    public IBinder.DeathRecipient mDeathRecipient = new IBinder.DeathRecipient() { // from class: com.huawei.multimedia.audiokit.interfaces.HwAudioKit.2
        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            HwAudioKit hwAudioKit = HwAudioKit.this;
            hwAudioKit.mService.unlinkToDeath(hwAudioKit.mDeathRecipient, 0);
            HwAudioKit.this.mFeatureKitManager.onCallBack(6);
            LogUtils.error("HwAudioKit.HwAudioKit", "service binder died");
            HwAudioKit.this.mService = null;
        }
    };

    public enum FeatureType {
        HWAUDIO_FEATURE_KARAOKE(1);

        public int mFeatureType;

        public int getFeatureType() {
            return this.mFeatureType;
        }

        FeatureType(int i) {
            this.mFeatureType = i;
        }
    }

    public boolean isSdkVersionMoreEngineVersion() {
        if (10003000 > getAudioVersion(this.mContext, "com.huawei.multimedia.audioengine")) {
            return true;
        }
        return false;
    }

    public void destroy() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("destroy, mIsServiceConnected = ");
        sb.append(this.mIsServiceConnected);
        LogUtils.info("HwAudioKit.HwAudioKit", StringBuilderCache.release(sb));
        if (this.mIsServiceConnected) {
            this.mIsServiceConnected = false;
            this.mFeatureKitManager.unbindService(this.mContext, this.mConnection);
        }
    }

    public List<Integer> getSupportedFeatures() {
        LogUtils.info("HwAudioKit.HwAudioKit", "getSupportedFeatures");
        try {
            IHwAudioEngine iHwAudioEngine = this.mIHwAudioEngine;
            if (iHwAudioEngine != null && this.mIsServiceConnected) {
                return iHwAudioEngine.getSupportedFeatures();
            }
        } catch (RemoteException unused) {
            LogUtils.error("HwAudioKit.HwAudioKit", "getSupportedFeatures, createFeature,wait bind service fail");
        }
        LogUtils.info("HwAudioKit.HwAudioKit", "getSupportedFeatures, service not bind");
        return DEFAULT_FEATURE_LIST;
    }

    public void initialize() {
        LogUtils.info("HwAudioKit.HwAudioKit", "initialize");
        Context context = this.mContext;
        if (context == null) {
            LogUtils.info("HwAudioKit.HwAudioKit", "mContext is null");
            this.mFeatureKitManager.onCallBack(7);
        } else if (!this.mFeatureKitManager.isAudioKitSupport(context)) {
            LogUtils.info("HwAudioKit.HwAudioKit", "not install AudioKitEngine");
            this.mFeatureKitManager.onCallBack(2);
        } else {
            bindService(this.mContext);
        }
    }

    public <T extends AudioFeaturesKit> T createFeature(FeatureType featureType) {
        FeatureKitManager featureKitManager = this.mFeatureKitManager;
        if (featureKitManager != null && featureType != null) {
            return (T) featureKitManager.createFeatureKit(featureType.getFeatureType(), this.mContext);
        }
        return null;
    }

    public void serviceLinkToDeath(IBinder iBinder) throws RemoteException {
        this.mService = iBinder;
        if (iBinder != null) {
            try {
                iBinder.linkToDeath(this.mDeathRecipient, 0);
            } catch (RemoteException unused) {
                this.mFeatureKitManager.onCallBack(5);
                LogUtils.error("HwAudioKit.HwAudioKit", "serviceLinkToDeath, RemoteException");
            }
        }
    }

    private void bindService(Context context) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bindService, mIsServiceConnected = ");
        sb.append(this.mIsServiceConnected);
        LogUtils.info("HwAudioKit.HwAudioKit", StringBuilderCache.release(sb));
        FeatureKitManager featureKitManager = this.mFeatureKitManager;
        if (featureKitManager != null && !this.mIsServiceConnected) {
            featureKitManager.bindService(context, this.mConnection, "com.huawei.multimedia.audioengine.HwAudioEngineService");
        }
    }

    public EnhancedDeviceInfo getEnhancedDeviceInfo(int i) throws UnsupportedVersionException {
        if (this.mContext == null) {
            LogUtils.error("HwAudioKit.HwAudioKit", " getEnhancedDeviceInfo mContext is null");
            return null;
        }
        if (i != 4 && i != 3 && i != 11 && i != 22 && i != 8) {
            LogUtils.error("HwAudioKit.HwAudioKit", " getEnhancedDeviceInfo device type is not supported");
            return null;
        }
        if (!isSdkVersionMoreEngineVersion()) {
            return new EnhancedDeviceInfo(this.mContext, i);
        }
        throw new UnsupportedVersionException();
    }

    public boolean isFeatureSupported(FeatureType featureType) {
        if (featureType == null) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isFeatureSupported, type = ");
        sb.append(featureType.getFeatureType());
        LogUtils.info("HwAudioKit.HwAudioKit", StringBuilderCache.release(sb));
        try {
            IHwAudioEngine iHwAudioEngine = this.mIHwAudioEngine;
            if (iHwAudioEngine != null && this.mIsServiceConnected) {
                return iHwAudioEngine.isFeatureSupported(featureType.getFeatureType());
            }
        } catch (RemoteException e) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("isFeatureSupported,RemoteException ex : ");
            sb2.append(e.getMessage());
            LogUtils.error("HwAudioKit.HwAudioKit", StringBuilderCache.release(sb2));
        }
        return false;
    }

    public HwAudioKit(Context context, IAudioKitCallback iAudioKitCallback) {
        FeatureKitManager featureKitManager = FeatureKitManager.getInstance();
        this.mFeatureKitManager = featureKitManager;
        featureKitManager.setCallBack(iAudioKitCallback);
        this.mContext = context;
    }

    public long getAudioVersion(Context context, String str) {
        PackageManager packageManager;
        if (context != null && (packageManager = context.getPackageManager()) != null) {
            try {
                PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(packageManager, str, 0);
                if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo == null) {
                    LogUtils.info("HwAudioKit.HwAudioKit", "packageInfo is null");
                    return 0L;
                }
                return packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.getLongVersionCode();
            } catch (PackageManager.NameNotFoundException e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getAudioVersion Exception e = ");
                sb.append(e.getMessage());
                LogUtils.error("HwAudioKit.HwAudioKit", StringBuilderCache.release(sb));
            }
        }
        return 0L;
    }

    public void serviceInit(String str, String str2) {
        LogUtils.info("HwAudioKit.HwAudioKit", "serviceInit");
        try {
            IHwAudioEngine iHwAudioEngine = this.mIHwAudioEngine;
            if (iHwAudioEngine != null && this.mIsServiceConnected) {
                iHwAudioEngine.init(str, str2);
            }
        } catch (RemoteException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isFeatureSupported,RemoteException ex :");
            sb.append(e.getMessage());
            LogUtils.error("HwAudioKit.HwAudioKit", StringBuilderCache.release(sb));
        }
    }
}
