package com.hihonor.android.magicx.media.audio.interfaces;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import com.bytedance.memoryx.StringBuilderCache;
import com.hihonor.android.magicx.media.audio.interfaces.HnAudioClient;
import com.hihonor.android.magicx.media.audio.utils.LogUtils;
import com.hihonor.android.magicx.media.audioengine.IHnEarReturnService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* loaded from: classes49.dex */
public class HnEarReturnClient extends AudioFeaturesKit {
    public Context mContext;
    public IHnEarReturnService mHnEarReturnService;
    public boolean mIsServiceConnected;
    public IBinder mService;
    public ServiceConnection mConnection = new ServiceConnection() { // from class: com.hihonor.android.magicx.media.audio.interfaces.HnEarReturnClient.1
        public AsyncContext _async_context;

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                com_hihonor_android_magicx_media_audio_interfaces_HnEarReturnClient$1_fork_by_transmit_onServiceConnected(componentName, iBinder);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            LogUtils.info("HnAudioEngine.HnEarReturnClient", "onServiceDisconnected");
            HnEarReturnClient hnEarReturnClient = HnEarReturnClient.this;
            hnEarReturnClient.mIsServiceConnected = false;
            FeatureKitManager featureKitManager = hnEarReturnClient.mFeatureKitManager;
            if (featureKitManager != null) {
                featureKitManager.onCallBack(1001);
            }
        }

        public void com_hihonor_android_magicx_media_audio_interfaces_HnEarReturnClient$1_fork_by_transmit_onServiceConnected(ComponentName componentName, IBinder iBinder) throws RemoteException {
            LogUtils.info("HnAudioEngine.HnEarReturnClient", "onServiceConnected");
            HnEarReturnClient.this.mHnEarReturnService = IHnEarReturnService.Stub.asInterface(iBinder);
            HnEarReturnClient hnEarReturnClient = HnEarReturnClient.this;
            if (hnEarReturnClient.mHnEarReturnService != null) {
                hnEarReturnClient.mIsServiceConnected = true;
                hnEarReturnClient.serviceInit(hnEarReturnClient.mContext.getPackageName());
                HnEarReturnClient.this.serviceLinkToDeath(iBinder);
                HnEarReturnClient.this.mFeatureKitManager.onCallBack(1000);
            }
        }
    };
    public IBinder.DeathRecipient mDeathRecipient = new IBinder.DeathRecipient() { // from class: com.hihonor.android.magicx.media.audio.interfaces.HnEarReturnClient.2
        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            LogUtils.error("HnAudioEngine.HnEarReturnClient", "binderDied");
            HnEarReturnClient hnEarReturnClient = HnEarReturnClient.this;
            hnEarReturnClient.mService.unlinkToDeath(hnEarReturnClient.mDeathRecipient, 0);
            HnEarReturnClient.this.mFeatureKitManager.onCallBack(1003);
            HnEarReturnClient.this.mService = null;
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

    private int getEarReturnLatency() {
        LogUtils.info("HnAudioEngine.HnEarReturnClient", "getEarReturnLatency");
        try {
            IHnEarReturnService iHnEarReturnService = this.mHnEarReturnService;
            if (iHnEarReturnService != null && this.mIsServiceConnected) {
                return iHnEarReturnService.getEarReturnLatency();
            }
            return -1;
        } catch (RemoteException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getEarReturnLatency,RemoteException ex : ");
            sb.append(e.getMessage());
            LogUtils.error("HnAudioEngine.HnEarReturnClient", StringBuilderCache.release(sb));
            return -1;
        }
    }

    @Override // com.hihonor.android.magicx.media.audio.interfaces.AudioFeaturesKit
    public void destroy() {
        super.destroy();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("destroy, mIsServiceConnected = ");
        sb.append(this.mIsServiceConnected);
        LogUtils.info("HnAudioEngine.HnEarReturnClient", StringBuilderCache.release(sb));
        if (this.mIsServiceConnected) {
            this.mIsServiceConnected = false;
            this.mFeatureKitManager.unbindService(this.mContext, this.mConnection);
        }
    }

    @Override // com.hihonor.android.magicx.media.audio.interfaces.AudioFeaturesKit
    public boolean isServiceSupported() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isSupported, type = ");
        HnAudioClient.ServiceType serviceType = HnAudioClient.ServiceType.HNAUDIO_SERVICE_EARRETURN;
        sb.append(serviceType.getServiceType());
        LogUtils.info("HnAudioEngine.HnEarReturnClient", StringBuilderCache.release(sb));
        try {
            IHnEarReturnService iHnEarReturnService = this.mHnEarReturnService;
            if (iHnEarReturnService != null && this.mIsServiceConnected) {
                return iHnEarReturnService.isSupported(serviceType.getServiceType());
            }
        } catch (RemoteException e) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("isSupported,RemoteException ex : ");
            sb2.append(e.getMessage());
            LogUtils.error("HnAudioEngine.HnEarReturnClient", StringBuilderCache.release(sb2));
        }
        return super.isServiceSupported();
    }

    public HnEarReturnClient(Context context) {
        this.mContext = context;
    }

    private void bindService(Context context) {
        LogUtils.info("HnAudioEngine.HnEarReturnClient", "bindService");
        FeatureKitManager featureKitManager = this.mFeatureKitManager;
        if (featureKitManager != null && !this.mIsServiceConnected) {
            featureKitManager.bindService(context, this.mConnection, "com.hihonor.android.magicx.media.audioengine.HnEarReturnServiceImpl");
        }
    }

    public void serviceLinkToDeath(IBinder iBinder) throws RemoteException {
        this.mService = iBinder;
        if (iBinder != null) {
            try {
                iBinder.linkToDeath(this.mDeathRecipient, 0);
            } catch (RemoteException unused) {
                this.mFeatureKitManager.onCallBack(1002);
                LogUtils.error("HnAudioEngine.HnEarReturnClient", "serviceLinkToDeath, RemoteException");
            }
        }
    }

    public int enableEarReturn(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enableEarReturn, enable = ");
        sb.append(z);
        LogUtils.info("HnAudioEngine.HnEarReturnClient", StringBuilderCache.release(sb));
        try {
            IHnEarReturnService iHnEarReturnService = this.mHnEarReturnService;
            if (iHnEarReturnService != null && this.mIsServiceConnected) {
                return iHnEarReturnService.enableEarReturn(z);
            }
            return -2;
        } catch (RemoteException e) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("enableEarReturn,RemoteException ex : ");
            sb2.append(e.getMessage());
            LogUtils.error("HnAudioEngine.HnEarReturnClient", StringBuilderCache.release(sb2));
            return -2;
        }
    }

    public void initialize(Context context) {
        LogUtils.info("HnAudioEngine.HnEarReturnClient", "initialize");
        if (context == null) {
            LogUtils.info("HnAudioEngine.HnEarReturnClient", "initialize, context is null");
        } else if (!FeatureKitManager.isAudioKitSupport(context)) {
            this.mFeatureKitManager.onCallBack(2);
            LogUtils.info("HnAudioEngine.HnEarReturnClient", "initialize, not install AudioEngine");
        } else {
            bindService(context);
        }
    }

    public void serviceInit(String str) {
        try {
            IHnEarReturnService iHnEarReturnService = this.mHnEarReturnService;
            if (iHnEarReturnService != null && this.mIsServiceConnected) {
                iHnEarReturnService.init(str);
            }
        } catch (RemoteException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isSupported,RemoteException ex :");
            sb.append(e.getMessage());
            LogUtils.error("HnAudioEngine.HnEarReturnClient", StringBuilderCache.release(sb));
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
            LogUtils.info("HnAudioEngine.HnEarReturnClient", StringBuilderCache.release(sb));
            IHnEarReturnService iHnEarReturnService = this.mHnEarReturnService;
            if (iHnEarReturnService != null && this.mIsServiceConnected) {
                return iHnEarReturnService.setParameter(parameName.getParameName(), i);
            }
            return -2;
        } catch (RemoteException e) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("setParameter,RemoteException ex : ");
            sb2.append(e.getMessage());
            LogUtils.error("HnAudioEngine.HnEarReturnClient", StringBuilderCache.release(sb2));
            return -2;
        }
    }
}
