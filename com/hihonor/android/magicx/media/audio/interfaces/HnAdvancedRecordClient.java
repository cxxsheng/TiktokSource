package com.hihonor.android.magicx.media.audio.interfaces;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import com.bytedance.memoryx.StringBuilderCache;
import com.hihonor.android.magicx.media.audio.interfaces.HnAudioClient;
import com.hihonor.android.magicx.media.audio.utils.LogUtils;
import com.hihonor.android.magicx.media.audioengine.IHnAdvancedRecordService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes49.dex */
public class HnAdvancedRecordClient extends AudioFeaturesKit {
    public Context mContext;
    public IHnAdvancedRecordService mHnAdvancedRecordService;
    public boolean mIsServiceConnected;
    public IBinder mService;
    public ServiceConnection mConnection = new ServiceConnection() { // from class: com.hihonor.android.magicx.media.audio.interfaces.HnAdvancedRecordClient.1
        public AsyncContext _async_context;

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                com_hihonor_android_magicx_media_audio_interfaces_HnAdvancedRecordClient$1_fork_by_transmit_onServiceConnected(componentName, iBinder);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            LogUtils.info("HnAudioService.HnAdvancedRecordClient", "HnAdvancedRecordClient onServiceDisconnected");
            HnAdvancedRecordClient hnAdvancedRecordClient = HnAdvancedRecordClient.this;
            hnAdvancedRecordClient.mHnAdvancedRecordService = null;
            hnAdvancedRecordClient.mIsServiceConnected = false;
            hnAdvancedRecordClient.mFeatureKitManager.onCallBack(2001);
        }

        public void com_hihonor_android_magicx_media_audio_interfaces_HnAdvancedRecordClient$1_fork_by_transmit_onServiceConnected(ComponentName componentName, IBinder iBinder) throws RemoteException {
            HnAdvancedRecordClient.this.mHnAdvancedRecordService = IHnAdvancedRecordService.Stub.asInterface(iBinder);
            LogUtils.info("HnAudioService.HnAdvancedRecordClient", "HnAdvancedRecordClient onServiceConnected");
            HnAdvancedRecordClient hnAdvancedRecordClient = HnAdvancedRecordClient.this;
            if (hnAdvancedRecordClient.mHnAdvancedRecordService != null) {
                hnAdvancedRecordClient.mIsServiceConnected = true;
                LogUtils.info("HnAudioService.HnAdvancedRecordClient", "HnAdvancedRecordClient onServiceConnected, mIHnAdvancedRecordService is not null");
                HnAdvancedRecordClient.this.mFeatureKitManager.onCallBack(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
                HnAdvancedRecordClient hnAdvancedRecordClient2 = HnAdvancedRecordClient.this;
                hnAdvancedRecordClient2.serviceInit(hnAdvancedRecordClient2.mContext.getPackageName());
                HnAdvancedRecordClient.this.serviceLinkToDeath(iBinder);
            }
        }
    };
    public IBinder.DeathRecipient mDeathRecipient = new IBinder.DeathRecipient() { // from class: com.hihonor.android.magicx.media.audio.interfaces.HnAdvancedRecordClient.2
        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            HnAdvancedRecordClient hnAdvancedRecordClient = HnAdvancedRecordClient.this;
            hnAdvancedRecordClient.mService.unlinkToDeath(hnAdvancedRecordClient.mDeathRecipient, 0);
            HnAdvancedRecordClient.this.mFeatureKitManager.onCallBack(6);
            LogUtils.error("HnAudioService.HnAdvancedRecordClient", "service binder died");
            HnAdvancedRecordClient.this.mService = null;
        }
    };
    public FeatureKitManager mFeatureKitManager = FeatureKitManager.getInstance();

    @Override // com.hihonor.android.magicx.media.audio.interfaces.AudioFeaturesKit
    public void destroy() {
        super.destroy();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("destroy, HnAdvancedRecordClient mIsServiceConnected = ");
        sb.append(this.mIsServiceConnected);
        LogUtils.info("HnAudioService.HnAdvancedRecordClient", StringBuilderCache.release(sb));
        if (this.mIsServiceConnected) {
            this.mIsServiceConnected = false;
            this.mFeatureKitManager.unbindService(this.mContext, this.mConnection);
        }
    }

    @Override // com.hihonor.android.magicx.media.audio.interfaces.AudioFeaturesKit
    public boolean isServiceSupported() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HnAdvancedRecordClient isSupported, type = ");
        HnAudioClient.ServiceType serviceType = HnAudioClient.ServiceType.HNAUDIO_SERVICE_ADVANCEDRECORD;
        sb.append(serviceType.getServiceType());
        sb.append(",mIsServiceConnected=");
        sb.append(this.mIsServiceConnected);
        LogUtils.info("HnAudioService.HnAdvancedRecordClient", StringBuilderCache.release(sb));
        try {
            IHnAdvancedRecordService iHnAdvancedRecordService = this.mHnAdvancedRecordService;
            if (iHnAdvancedRecordService != null && this.mIsServiceConnected) {
                return iHnAdvancedRecordService.isSupported(serviceType.getServiceType());
            }
        } catch (RemoteException e) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("isSupported,RemoteException ex : ");
            sb2.append(e.getMessage());
            LogUtils.error("HnAudioService.HnAdvancedRecordClient", StringBuilderCache.release(sb2));
        }
        return super.isServiceSupported();
    }

    public HnAdvancedRecordClient(Context context) {
        this.mContext = context;
    }

    private void bindService(Context context) {
        LogUtils.info("HnAudioService.HnAdvancedRecordClient", "HnAdvancedRecordClient bindService");
        FeatureKitManager featureKitManager = this.mFeatureKitManager;
        if (featureKitManager != null && !this.mIsServiceConnected) {
            featureKitManager.bindService(context, this.mConnection, "com.hihonor.android.magicx.media.audioengine.HnAdvancedRecordServiceImpl");
        }
    }

    public void serviceLinkToDeath(IBinder iBinder) throws RemoteException {
        this.mService = iBinder;
        if (iBinder != null) {
            try {
                iBinder.linkToDeath(this.mDeathRecipient, 0);
            } catch (RemoteException unused) {
                this.mFeatureKitManager.onCallBack(2002);
                LogUtils.error("HnAudioService.HnAdvancedRecordClient", "serviceLinkToDeath, RemoteException");
            }
        }
    }

    public boolean disableAdvancedRecord(Context context) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HnAdvancedRecordClient disableAdvancedRecord mIsServiceConnected=");
        sb.append(this.mIsServiceConnected);
        LogUtils.info("HnAudioService.HnAdvancedRecordClient", StringBuilderCache.release(sb));
        try {
            IHnAdvancedRecordService iHnAdvancedRecordService = this.mHnAdvancedRecordService;
            if (iHnAdvancedRecordService != null && this.mIsServiceConnected) {
                return iHnAdvancedRecordService.disableAdvancedRecord();
            }
            return false;
        } catch (RemoteException e) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("disableAdvancedRecord failed, RemoteException ex : ");
            sb2.append(e.getMessage());
            LogUtils.error("HnAudioService.HnAdvancedRecordClient", StringBuilderCache.release(sb2));
            return false;
        }
    }

    public boolean enableAdvancedRecord(Context context) {
        LogUtils.info("HnAudioService.HnAdvancedRecordClient", "HnAdvancedRecordClient enableAdvancedRecord");
        try {
            IHnAdvancedRecordService iHnAdvancedRecordService = this.mHnAdvancedRecordService;
            if (iHnAdvancedRecordService != null && this.mIsServiceConnected) {
                return iHnAdvancedRecordService.enableAdvancedRecord();
            }
            return false;
        } catch (RemoteException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enableAdvancedRecord failed, RemoteException ex : ");
            sb.append(e.getMessage());
            LogUtils.error("HnAudioService.HnAdvancedRecordClient", StringBuilderCache.release(sb));
            return false;
        }
    }

    public void initialize(Context context) {
        LogUtils.info("HnAudioService.HnAdvancedRecordClient", "HnAdvancedRecordClient initialize");
        if (context == null) {
            LogUtils.info("HnAudioService.HnAdvancedRecordClient", "initialize, context is null");
        } else if (!FeatureKitManager.isAudioKitSupport(context)) {
            this.mFeatureKitManager.onCallBack(2);
            LogUtils.info("HnAudioService.HnAdvancedRecordClient", "initialize, not install AudioEngine");
        } else {
            bindService(context);
        }
    }

    public void serviceInit(String str) {
        LogUtils.info("HnAudioService.HnAdvancedRecordClient", "HnAdvancedRecordClient serviceInit");
        try {
            IHnAdvancedRecordService iHnAdvancedRecordService = this.mHnAdvancedRecordService;
            if (iHnAdvancedRecordService != null && this.mIsServiceConnected) {
                iHnAdvancedRecordService.init(str);
            }
        } catch (RemoteException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("HnAdvancedRecordClient isSupported,RemoteException ex :");
            sb.append(e.getMessage());
            LogUtils.error("HnAudioService.HnAdvancedRecordClient", StringBuilderCache.release(sb));
        }
    }
}
