package com.hihonor.android.magicx.media.audio.interfaces;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.RemoteException;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.hihonor.android.magicx.media.audio.utils.LogUtils;
import com.hihonor.android.magicx.media.audioengine.IHnAudioService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes49.dex */
public class HnAudioClient {
    public static final List<Integer> DEFAULT_FEATURE_LIST = new ArrayList(0);
    public Context mContext;
    public FeatureKitManager mFeatureKitManager;
    public IHnAudioService mIHnAudioService;
    public boolean mIsServiceConnected;
    public IBinder mService;
    public ServiceConnection mConnection = new ServiceConnection() { // from class: com.hihonor.android.magicx.media.audio.interfaces.HnAudioClient.1
        public AsyncContext _async_context;

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                com_hihonor_android_magicx_media_audio_interfaces_HnAudioClient$1_fork_by_transmit_onServiceConnected(componentName, iBinder);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            LogUtils.info("HnAudioEngine.HnAudioClient", "onServiceDisconnected");
            HnAudioClient hnAudioClient = HnAudioClient.this;
            hnAudioClient.mIHnAudioService = null;
            hnAudioClient.mIsServiceConnected = false;
            hnAudioClient.mFeatureKitManager.onCallBack(4);
        }

        public void com_hihonor_android_magicx_media_audio_interfaces_HnAudioClient$1_fork_by_transmit_onServiceConnected(ComponentName componentName, IBinder iBinder) throws RemoteException {
            HnAudioClient.this.mIHnAudioService = IHnAudioService.Stub.asInterface(iBinder);
            LogUtils.info("HnAudioEngine.HnAudioClient", "onServiceConnected");
            HnAudioClient hnAudioClient = HnAudioClient.this;
            if (hnAudioClient.mIHnAudioService != null) {
                hnAudioClient.mIsServiceConnected = true;
                LogUtils.info("HnAudioEngine.HnAudioClient", "onServiceConnected, mIHnAudioService is not null");
                HnAudioClient.this.mFeatureKitManager.onCallBack(0);
                HnAudioClient hnAudioClient2 = HnAudioClient.this;
                hnAudioClient2.serviceInit(hnAudioClient2.mContext.getPackageName(), "1.0.0.302");
                HnAudioClient.this.serviceLinkToDeath(iBinder);
            }
        }
    };
    public IBinder.DeathRecipient mDeathRecipient = new IBinder.DeathRecipient() { // from class: com.hihonor.android.magicx.media.audio.interfaces.HnAudioClient.2
        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            HnAudioClient hnAudioClient = HnAudioClient.this;
            hnAudioClient.mService.unlinkToDeath(hnAudioClient.mDeathRecipient, 0);
            HnAudioClient.this.mFeatureKitManager.onCallBack(6);
            LogUtils.error("HnAudioEngine.HnAudioClient", "service binder died");
            HnAudioClient.this.mService = null;
        }
    };

    /* loaded from: classes8.dex */
    public enum ServiceType {
        HNAUDIO_SERVICE_EARRETURN(1),
        HNAUDIO_SERVICE_ADVANCEDRECORD(2);

        public int mServiceType;

        public int getServiceType() {
            return this.mServiceType;
        }

        ServiceType(int i) {
            this.mServiceType = i;
        }
    }

    public boolean isSdkVersionMoreEngineVersion() {
        if (1000000302 > getAudioVersion(this.mContext, "com.hihonor.android.magicx.media.audioengine")) {
            return true;
        }
        return false;
    }

    public void destroy() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("destroy, mIsServiceConnected = ");
        sb.append(this.mIsServiceConnected);
        LogUtils.info("HnAudioEngine.HnAudioClient", StringBuilderCache.release(sb));
        if (this.mIsServiceConnected) {
            this.mIsServiceConnected = false;
            this.mFeatureKitManager.unbindService(this.mContext, this.mConnection);
        }
    }

    public List<Integer> getSupportedServices() {
        LogUtils.info("HnAudioEngine.HnAudioClient", "getSupportedServices");
        try {
            IHnAudioService iHnAudioService = this.mIHnAudioService;
            if (iHnAudioService != null && this.mIsServiceConnected) {
                return iHnAudioService.getSupportedServices();
            }
        } catch (RemoteException unused) {
            LogUtils.error("HnAudioEngine.HnAudioClient", "getSupportedServices, createFeature,wait bind service fail");
        }
        LogUtils.info("HnAudioEngine.HnAudioClient", "getSupportedServices, service not bind");
        return DEFAULT_FEATURE_LIST;
    }

    public void initialize() {
        LogUtils.info("HnAudioEngine.HnAudioClient", "initialize");
        Context context = this.mContext;
        if (context == null) {
            LogUtils.info("HnAudioEngine.HnAudioClient", "mContext is null");
            this.mFeatureKitManager.onCallBack(7);
        } else if (!FeatureKitManager.isAudioKitSupport(context)) {
            LogUtils.info("HnAudioEngine.HnAudioClient", "not install AudioKitEngine");
            this.mFeatureKitManager.onCallBack(2);
        } else {
            bindService(this.mContext);
        }
    }

    public static boolean isDeviceSupported(Context context) {
        return FeatureKitManager.isAudioKitSupport(context);
    }

    public <T extends AudioFeaturesKit> T createService(ServiceType serviceType) {
        FeatureKitManager featureKitManager = this.mFeatureKitManager;
        if (featureKitManager != null && serviceType != null) {
            return (T) featureKitManager.createFeatureKit(serviceType.getServiceType(), this.mContext);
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
                LogUtils.error("HnAudioEngine.HnAudioClient", "serviceLinkToDeath, RemoteException");
            }
        }
    }

    private void bindService(Context context) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bindService, mIsServiceConnected = ");
        sb.append(this.mIsServiceConnected);
        LogUtils.info("HnAudioEngine.HnAudioClient", StringBuilderCache.release(sb));
        FeatureKitManager featureKitManager = this.mFeatureKitManager;
        if (featureKitManager != null && !this.mIsServiceConnected) {
            featureKitManager.bindService(context, this.mConnection, "com.hihonor.android.magicx.media.audioengine.HnAudioServiceImpl");
        }
    }

    public EnhancedDeviceInfo getEnhancedDeviceInfo(int i) throws UnsupportedVersionException {
        if (this.mContext == null) {
            LogUtils.error("HnAudioEngine.HnAudioClient", " getEnhancedDeviceInfo mContext is null");
            return null;
        }
        if (i != 4 && i != 3 && i != 11 && i != 22 && i != 8) {
            LogUtils.error("HnAudioEngine.HnAudioClient", " getEnhancedDeviceInfo device type is not supported");
            return null;
        }
        if (!isSdkVersionMoreEngineVersion()) {
            return new EnhancedDeviceInfo(this.mContext, i);
        }
        throw new UnsupportedVersionException();
    }

    public boolean isServiceSupported(ServiceType serviceType) {
        if (serviceType == null) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isServiceSupported, type = ");
        sb.append(serviceType.getServiceType());
        LogUtils.info("HnAudioEngine.HnAudioClient", StringBuilderCache.release(sb));
        try {
            IHnAudioService iHnAudioService = this.mIHnAudioService;
            if (iHnAudioService != null && this.mIsServiceConnected) {
                return iHnAudioService.isServiceSupported(serviceType.getServiceType());
            }
        } catch (RemoteException e) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("isServiceSupported,RemoteException ex : ");
            sb2.append(e.getMessage());
            LogUtils.error("HnAudioEngine.HnAudioClient", StringBuilderCache.release(sb2));
        }
        return false;
    }

    public HnAudioClient(Context context, IAudioServiceCallback iAudioServiceCallback) {
        FeatureKitManager featureKitManager = FeatureKitManager.getInstance();
        this.mFeatureKitManager = featureKitManager;
        featureKitManager.setCallBack(iAudioServiceCallback);
        this.mContext = context;
    }

    public long getAudioVersion(Context context, String str) {
        PackageManager packageManager;
        if (context != null && (packageManager = context.getPackageManager()) != null) {
            try {
                PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(packageManager, str, 0);
                if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo == null) {
                    LogUtils.info("HnAudioEngine.HnAudioClient", "packageInfo is null");
                    return 0L;
                }
                return packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.getLongVersionCode();
            } catch (PackageManager.NameNotFoundException e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getAudioVersion Exception e = ");
                sb.append(e.getMessage());
                LogUtils.error("HnAudioEngine.HnAudioClient", StringBuilderCache.release(sb));
            }
        }
        return 0L;
    }

    public void serviceInit(String str, String str2) {
        LogUtils.info("HnAudioEngine.HnAudioClient", "serviceInit");
        try {
            IHnAudioService iHnAudioService = this.mIHnAudioService;
            if (iHnAudioService != null && this.mIsServiceConnected) {
                iHnAudioService.init(str, str2);
            }
        } catch (RemoteException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isFeatureSupported,RemoteException ex :");
            sb.append(e.getMessage());
            LogUtils.error("HnAudioEngine.HnAudioClient", StringBuilderCache.release(sb));
        }
    }
}
