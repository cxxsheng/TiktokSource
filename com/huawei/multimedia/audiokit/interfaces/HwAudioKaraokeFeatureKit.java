package com.huawei.multimedia.audiokit.interfaces;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.multimedia.audioengine.IHwAudioKaraokeFeature;
import com.huawei.multimedia.audiokit.utils.LogUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* loaded from: classes49.dex */
public class HwAudioKaraokeFeatureKit extends AudioFeaturesKit {
    public Context mContext;
    public IHwAudioKaraokeFeature mIHwAudioKaraokeFeatureAidl;
    public boolean mIsServiceConnected;
    public IBinder mService;
    public ServiceConnection mConnection = new ServiceConnection() { // from class: com.huawei.multimedia.audiokit.interfaces.HwAudioKaraokeFeatureKit.1
        public AsyncContext _async_context;

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                com_huawei_multimedia_audiokit_interfaces_HwAudioKaraokeFeatureKit$1_fork_by_transmit_onServiceConnected(componentName, iBinder);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            LogUtils.info("HwAudioKit.HwAudioKaraokeFeatureKit", "onServiceDisconnected");
            HwAudioKaraokeFeatureKit hwAudioKaraokeFeatureKit = HwAudioKaraokeFeatureKit.this;
            hwAudioKaraokeFeatureKit.mIsServiceConnected = false;
            FeatureKitManager featureKitManager = hwAudioKaraokeFeatureKit.mFeatureKitManager;
            if (featureKitManager != null) {
                featureKitManager.onCallBack(1001);
            }
        }

        public void com_huawei_multimedia_audiokit_interfaces_HwAudioKaraokeFeatureKit$1_fork_by_transmit_onServiceConnected(ComponentName componentName, IBinder iBinder) throws RemoteException {
            LogUtils.info("HwAudioKit.HwAudioKaraokeFeatureKit", "onServiceConnected");
            HwAudioKaraokeFeatureKit.this.mIHwAudioKaraokeFeatureAidl = IHwAudioKaraokeFeature.Stub.asInterface(iBinder);
            HwAudioKaraokeFeatureKit hwAudioKaraokeFeatureKit = HwAudioKaraokeFeatureKit.this;
            if (hwAudioKaraokeFeatureKit.mIHwAudioKaraokeFeatureAidl != null) {
                hwAudioKaraokeFeatureKit.mIsServiceConnected = true;
                hwAudioKaraokeFeatureKit.mFeatureKitManager.onCallBack(1000);
                HwAudioKaraokeFeatureKit hwAudioKaraokeFeatureKit2 = HwAudioKaraokeFeatureKit.this;
                hwAudioKaraokeFeatureKit2.serviceInit(hwAudioKaraokeFeatureKit2.mContext.getPackageName());
                HwAudioKaraokeFeatureKit.this.serviceLinkToDeath(iBinder);
            }
        }
    };
    public IBinder.DeathRecipient mDeathRecipient = new IBinder.DeathRecipient() { // from class: com.huawei.multimedia.audiokit.interfaces.HwAudioKaraokeFeatureKit.2
        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            LogUtils.error("HwAudioKit.HwAudioKaraokeFeatureKit", "binderDied");
            HwAudioKaraokeFeatureKit hwAudioKaraokeFeatureKit = HwAudioKaraokeFeatureKit.this;
            hwAudioKaraokeFeatureKit.mService.unlinkToDeath(hwAudioKaraokeFeatureKit.mDeathRecipient, 0);
            HwAudioKaraokeFeatureKit.this.mFeatureKitManager.onCallBack(1003);
            HwAudioKaraokeFeatureKit.this.mService = null;
        }
    };
    public FeatureKitManager mFeatureKitManager = FeatureKitManager.getInstance();

    public enum ParameName {
        CMD_SET_AUDIO_EFFECT_MODE_BASE("Karaoke_reverb_mode="),
        CMD_SET_VOCAL_VOLUME_BASE("Karaoke_volume="),
        CMD_SET_VOCAL_EQUALIZER_MODE("Karaoke_eq_mode=");

        public String mParameName;

        public String getParameName() {
            return this.mParameName;
        }

        ParameName(String str) {
            this.mParameName = str;
        }
    }

    public void destroy() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("destroy, mIsServiceConnected = ");
        sb.append(this.mIsServiceConnected);
        LogUtils.info("HwAudioKit.HwAudioKaraokeFeatureKit", StringBuilderCache.release(sb));
        if (this.mIsServiceConnected) {
            this.mIsServiceConnected = false;
            this.mFeatureKitManager.unbindService(this.mContext, this.mConnection);
        }
    }

    public int getKaraokeLatency() {
        LogUtils.info("HwAudioKit.HwAudioKaraokeFeatureKit", "getKaraokeLatency");
        try {
            IHwAudioKaraokeFeature iHwAudioKaraokeFeature = this.mIHwAudioKaraokeFeatureAidl;
            if (iHwAudioKaraokeFeature != null && this.mIsServiceConnected) {
                return iHwAudioKaraokeFeature.getKaraokeLatency();
            }
            return -1;
        } catch (RemoteException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getKaraokeLatency,RemoteException ex : ");
            sb.append(e.getMessage());
            LogUtils.error("HwAudioKit.HwAudioKaraokeFeatureKit", StringBuilderCache.release(sb));
            return -1;
        }
    }

    public boolean isKaraokeFeatureSupport() {
        LogUtils.info("HwAudioKit.HwAudioKaraokeFeatureKit", "isKaraokeFeatureSupport");
        try {
            IHwAudioKaraokeFeature iHwAudioKaraokeFeature = this.mIHwAudioKaraokeFeatureAidl;
            if (iHwAudioKaraokeFeature != null && this.mIsServiceConnected) {
                return iHwAudioKaraokeFeature.isKaraokeFeatureSupport();
            }
            return false;
        } catch (RemoteException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isFeatureSupported,RemoteException ex :");
            sb.append(e.getMessage());
            LogUtils.error("HwAudioKit.HwAudioKaraokeFeatureKit", StringBuilderCache.release(sb));
            return false;
        }
    }

    public HwAudioKaraokeFeatureKit(Context context) {
        this.mContext = context;
    }

    private void bindService(Context context) {
        LogUtils.info("HwAudioKit.HwAudioKaraokeFeatureKit", "bindService");
        FeatureKitManager featureKitManager = this.mFeatureKitManager;
        if (featureKitManager != null && !this.mIsServiceConnected) {
            featureKitManager.bindService(context, this.mConnection, "com.huawei.multimedia.audioengine.HwAudioKaraokeFeatureService");
        }
    }

    public void serviceLinkToDeath(IBinder iBinder) throws RemoteException {
        this.mService = iBinder;
        if (iBinder != null) {
            try {
                iBinder.linkToDeath(this.mDeathRecipient, 0);
            } catch (RemoteException unused) {
                this.mFeatureKitManager.onCallBack(1002);
                LogUtils.error("HwAudioKit.HwAudioKaraokeFeatureKit", "serviceLinkToDeath, RemoteException");
            }
        }
    }

    public int enableKaraokeFeature(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enableKaraokeFeature, enable = ");
        sb.append(z);
        LogUtils.info("HwAudioKit.HwAudioKaraokeFeatureKit", StringBuilderCache.release(sb));
        try {
            IHwAudioKaraokeFeature iHwAudioKaraokeFeature = this.mIHwAudioKaraokeFeatureAidl;
            if (iHwAudioKaraokeFeature != null && this.mIsServiceConnected) {
                return iHwAudioKaraokeFeature.enableKaraokeFeature(z);
            }
            return -2;
        } catch (RemoteException e) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("enableKaraokeFeature,RemoteException ex : ");
            sb2.append(e.getMessage());
            LogUtils.error("HwAudioKit.HwAudioKaraokeFeatureKit", StringBuilderCache.release(sb2));
            return -2;
        }
    }

    public void initialize(Context context) {
        LogUtils.info("HwAudioKit.HwAudioKaraokeFeatureKit", "initialize");
        if (context == null) {
            LogUtils.info("HwAudioKit.HwAudioKaraokeFeatureKit", "initialize, context is null");
        } else if (!this.mFeatureKitManager.isAudioKitSupport(context)) {
            this.mFeatureKitManager.onCallBack(2);
            LogUtils.info("HwAudioKit.HwAudioKaraokeFeatureKit", "initialize, not install AudioEngine");
        } else {
            bindService(context);
        }
    }

    public void serviceInit(String str) {
        try {
            IHwAudioKaraokeFeature iHwAudioKaraokeFeature = this.mIHwAudioKaraokeFeatureAidl;
            if (iHwAudioKaraokeFeature != null && this.mIsServiceConnected) {
                iHwAudioKaraokeFeature.init(str);
            }
        } catch (RemoteException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isFeatureSupported,RemoteException ex :");
            sb.append(e.getMessage());
            LogUtils.error("HwAudioKit.HwAudioKaraokeFeatureKit", StringBuilderCache.release(sb));
        }
    }

    public int setParameter(ParameName parameName, int i) {
        if (parameName == null) {
            return 1807;
        }
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("parameValue =");
            sb.append(i);
            sb.append(", parame.getParameName() =");
            sb.append(parameName.getParameName());
            LogUtils.info("HwAudioKit.HwAudioKaraokeFeatureKit", StringBuilderCache.release(sb));
            IHwAudioKaraokeFeature iHwAudioKaraokeFeature = this.mIHwAudioKaraokeFeatureAidl;
            if (iHwAudioKaraokeFeature != null && this.mIsServiceConnected) {
                return iHwAudioKaraokeFeature.setParameter(parameName.getParameName(), i);
            }
            return -2;
        } catch (RemoteException e) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("setParameter,RemoteException ex : ");
            sb2.append(e.getMessage());
            LogUtils.error("HwAudioKit.HwAudioKaraokeFeatureKit", StringBuilderCache.release(sb2));
            return -2;
        }
    }
}
