package com.ss.bytertc.audio.device.hwearback.ovm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.realx.base.RXLogging;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.bytertc.audio.device.base.ManufacturerChecker;
import com.ss.bytertc.audio.device.hwearback.ovm.OVMAuthManager;

/* loaded from: classes41.dex */
public class OVMClient {
    public static volatile OVMClient sClient;
    public BroadcastReceiver headsetPlugReceiver;
    public OVMAuthManager.AuthCallback mAuthCallback;
    public Context mContext;
    public boolean mIsSupport;
    public OVMKaraokeMediaHelper mMediaHelper;
    public boolean mNeedDestroyWhenRelease;
    public Handler postHandler;
    public Runnable restartRunnable;
    public Runnable restoreParamsRunnable;
    public int mAuthResultCode = -2;
    public OperateStorage mStorage = new OperateStorage();
    public OVMAuthManager.AuthCallback mInitCallback = new OVMAuthManager.AuthCallback() { // from class: com.ss.bytertc.audio.device.hwearback.ovm.OVMClient.1
        @Override // com.ss.bytertc.audio.device.hwearback.ovm.OVMAuthManager.AuthCallback
        public void onResult(int i) {
            OVMClient oVMClient = OVMClient.this;
            if (oVMClient.mAuthResultCode == -2) {
                oVMClient.mAuthResultCode = i;
                OVMAuthManager.AuthCallback authCallback = oVMClient.mAuthCallback;
                if (authCallback != null) {
                    authCallback.onResult(i);
                }
            }
        }
    };
    public boolean mIsHeadsetConnected = false;
    public OVMAuthManager.AuthCallback mRestartAuthCallback = new OVMAuthManager.AuthCallback() { // from class: com.ss.bytertc.audio.device.hwearback.ovm.OVMClient.2
        @Override // com.ss.bytertc.audio.device.hwearback.ovm.OVMAuthManager.AuthCallback
        public void onResult(int i) {
            OVMKaraokeMediaHelper oVMKaraokeMediaHelperLockMediaHelper;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onRestartListener result: ");
            sb.append(i);
            RXLogging.i("OVMClient", StringBuilderCache.release(sb));
            OVMAuthManager.getInstance().removeCallback(this);
            OVMClient oVMClient = OVMClient.this;
            QmiHandler.removeCallbacks2(oVMClient.postHandler, oVMClient.restoreParamsRunnable);
            OVMClient oVMClient2 = OVMClient.this;
            if (oVMClient2.mStorage.isKTVDeviceOpen && i == 1001 && (oVMKaraokeMediaHelperLockMediaHelper = oVMClient2.lockMediaHelper()) != null) {
                RXLogging.i("OVMClient", "openKTVDevice duration restart.");
                oVMKaraokeMediaHelperLockMediaHelper.openKTVDevice();
                OVMClient oVMClient3 = OVMClient.this;
                oVMClient3.postHandler.postDelayed(oVMClient3.restoreParamsRunnable, 200L);
            }
        }
    };

    public boolean isSupported() {
        return this.mIsSupport;
    }

    public static class OperateStorage {
        public int equalizerTypeParam;
        public boolean isKTVDeviceOpen;
        public int listenRecordSameParam;
        public int micVolumeParam;
        public int mixSoundTypeParam;
        public int playFeedbackParam;

        public OperateStorage() {
        }

        public void reset() {
            this.listenRecordSameParam = 0;
            this.playFeedbackParam = 0;
            this.micVolumeParam = 6;
            this.mixSoundTypeParam = 0;
            this.equalizerTypeParam = 0;
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isKTVDeviceOpen: ");
            sb.append(this.isKTVDeviceOpen);
            sb.append(", recordSame: ");
            sb.append(this.listenRecordSameParam);
            sb.append(", playFeedback: ");
            sb.append(this.playFeedbackParam);
            sb.append(", micVolume: ");
            sb.append(this.micVolumeParam);
            sb.append(", mix: ");
            sb.append(this.mixSoundTypeParam);
            sb.append(", eq: ");
            sb.append(this.equalizerTypeParam);
            return StringBuilderCache.release(sb);
        }
    }

    private boolean needRegisterHeadsetPlug() {
        ManufacturerChecker.Type manufacturerType = ManufacturerChecker.getManufacturerType();
        if (manufacturerType != ManufacturerChecker.Type.OP && manufacturerType != ManufacturerChecker.Type.VO) {
            return false;
        }
        return true;
    }

    public void clearRestartRunner() {
        QmiHandler.removeCallbacks2(this.postHandler, this.restartRunnable);
        QmiHandler.removeCallbacks2(this.postHandler, this.restoreParamsRunnable);
    }

    public String getKaraokeSupportParameters() {
        OVMKaraokeMediaHelper oVMKaraokeMediaHelperLockMediaHelper = lockMediaHelper();
        if (oVMKaraokeMediaHelperLockMediaHelper != null) {
            return oVMKaraokeMediaHelperLockMediaHelper.getKaraokeSupportParameters();
        }
        return "";
    }

    public int getListenRecordSame() {
        OVMKaraokeMediaHelper oVMKaraokeMediaHelperLockMediaHelper = lockMediaHelper();
        if (oVMKaraokeMediaHelperLockMediaHelper != null) {
            oVMKaraokeMediaHelperLockMediaHelper.getListenRecordSame();
            return 0;
        }
        return 0;
    }

    public int getMicVolParam() {
        OVMKaraokeMediaHelper oVMKaraokeMediaHelperLockMediaHelper = lockMediaHelper();
        if (oVMKaraokeMediaHelperLockMediaHelper != null) {
            return oVMKaraokeMediaHelperLockMediaHelper.getMicVolParam();
        }
        return 0;
    }

    public int getPlayFeedbackParam() {
        OVMKaraokeMediaHelper oVMKaraokeMediaHelperLockMediaHelper = lockMediaHelper();
        if (oVMKaraokeMediaHelperLockMediaHelper != null) {
            return oVMKaraokeMediaHelperLockMediaHelper.getPlayFeedbackParam();
        }
        return 0;
    }

    public int getVersion() {
        OVMKaraokeMediaHelper oVMKaraokeMediaHelperLockMediaHelper = lockMediaHelper();
        if (oVMKaraokeMediaHelperLockMediaHelper != null) {
            return oVMKaraokeMediaHelperLockMediaHelper.getVersion();
        }
        return -1;
    }

    public boolean isDeviceSupportKaraoke() {
        OVMKaraokeMediaHelper oVMKaraokeMediaHelperLockMediaHelper = lockMediaHelper();
        if (oVMKaraokeMediaHelperLockMediaHelper != null) {
            return oVMKaraokeMediaHelperLockMediaHelper.isDeviceSupportKaraoke();
        }
        return false;
    }

    public boolean isSupportedAndAuth() {
        if (this.mIsSupport && this.mAuthResultCode == 1001) {
            return true;
        }
        return false;
    }

    public OVMKaraokeMediaHelper lockMediaHelper() {
        if (this.mIsSupport) {
            return this.mMediaHelper;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$1() {
        OVMKaraokeMediaHelper oVMKaraokeMediaHelperLockMediaHelper = lockMediaHelper();
        if (oVMKaraokeMediaHelperLockMediaHelper != null && this.mStorage.isKTVDeviceOpen) {
            RXLogging.i("OVMClient", "openKTVDevice duration restore params.");
            restoreParams(oVMKaraokeMediaHelperLockMediaHelper);
        }
    }

    public synchronized void closeKTVDevice() {
        RXLogging.i("OVMClient", "closeKTVDevice");
        this.mStorage.isKTVDeviceOpen = true;
        clearRestartRunner();
        OVMKaraokeMediaHelper oVMKaraokeMediaHelperLockMediaHelper = lockMediaHelper();
        if (oVMKaraokeMediaHelperLockMediaHelper != null) {
            oVMKaraokeMediaHelperLockMediaHelper.closeKTVDevice();
        }
    }

    public synchronized void openKTVDevice() {
        RXLogging.i("OVMClient", "openKTVDevice");
        this.mStorage.isKTVDeviceOpen = true;
        OVMKaraokeMediaHelper oVMKaraokeMediaHelperLockMediaHelper = lockMediaHelper();
        if (oVMKaraokeMediaHelperLockMediaHelper != null) {
            oVMKaraokeMediaHelperLockMediaHelper.openKTVDevice();
        }
    }

    public synchronized void resetKTVParamsAndUpdate() {
        RXLogging.i("OVMClient", "resetKTVParamsAndUpdate");
        this.mStorage.reset();
        this.postHandler.postDelayed(this.restoreParamsRunnable, 200L);
    }

    /* renamed from: com.ss.bytertc.audio.device.hwearback.ovm.OVMClient$4, reason: invalid class name */
    /* loaded from: classes8.dex */
    public static /* synthetic */ class AnonymousClass4 {
        public static final /* synthetic */ int[] $SwitchMap$com$ss$bytertc$audio$device$base$ManufacturerChecker$Type;

        static {
            int[] iArr = new int[ManufacturerChecker.Type.values().length];
            $SwitchMap$com$ss$bytertc$audio$device$base$ManufacturerChecker$Type = iArr;
            try {
                iArr[ManufacturerChecker.Type.OP.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.byt.au.dev.hwe.ovm.OVMClient$4", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$ss$bytertc$audio$device$base$ManufacturerChecker$Type[ManufacturerChecker.Type.VO.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.byt.au.dev.hwe.ovm.OVMClient$4", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
        }
    }

    private void unRegisterHeadsetPlugEvent() {
        if (this.mContext != null && needRegisterHeadsetPlug()) {
            RXLogging.i("OVMClient", "unregisterHeadsetPlug");
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(this.mContext, this.headsetPlugReceiver);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.byt.au.dev.hwe.ovm.ovm1", "unreghea3plu4e", "java/lang/Throwable", ProfileManager.VERSION);
                RXLogging.e("OVMClient", "unregisterReceiver error", th);
            }
        }
    }

    public void release() {
        RXLogging.i("OVMClient", "release()");
        OVMAuthManager.getInstance().removeCallback(this.mInitCallback);
        OVMAuthManager.getInstance().removeCallback(this.mRestartAuthCallback);
        unRegisterHeadsetPlugEvent();
        clearRestartRunner();
        if (this.mNeedDestroyWhenRelease) {
            synchronized (OVMClient.class) {
                RXLogging.i("OVMClient", "clear sClient");
                if (sClient == this) {
                    sClient = null;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0() {
        RXLogging.i("OVMClient", "restart media helper");
        if (isSupported() && this.mStorage.isKTVDeviceOpen) {
            int i = AnonymousClass4.$SwitchMap$com$ss$bytertc$audio$device$base$ManufacturerChecker$Type[ManufacturerChecker.getManufacturerType().ordinal()];
            if (i != 1) {
                if (i == 2) {
                    OVMKaraokeMediaHelper oVMKaraokeMediaHelperLockMediaHelper = lockMediaHelper();
                    if (this.mStorage.isKTVDeviceOpen && oVMKaraokeMediaHelperLockMediaHelper != null) {
                        RXLogging.i("OVMClient", "closeKTVDevice duration restart.");
                        oVMKaraokeMediaHelperLockMediaHelper.openKTVDevice();
                        restoreParams(oVMKaraokeMediaHelperLockMediaHelper);
                        return;
                    }
                    return;
                }
                return;
            }
            initMediaHelper(this.mRestartAuthCallback);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("restart with error, return: ");
        sb.append(isSupported());
        sb.append(", ");
        sb.append(this.mStorage.isKTVDeviceOpen);
        RXLogging.e("OVMClient", StringBuilderCache.release(sb));
    }

    private void registerHeadsetPlugEvent() {
        if (this.mIsSupport && this.mContext != null && needRegisterHeadsetPlug()) {
            RXLogging.i("OVMClient", "registerHeadsetPlug");
            try {
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.intent.action.HEADSET_PLUG");
                boolean z = true;
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(this.mContext, this.headsetPlugReceiver, intentFilter).getIntExtra("state", -99) != 1) {
                    z = false;
                }
                this.mIsHeadsetConnected = z;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.byt.au.dev.hwe.ovm.ovm1", "reghea3plu4e", "java/lang/Throwable", ProfileManager.VERSION);
                RXLogging.e("OVMClient", "registerReceiver error", th);
            }
        }
    }

    public boolean isAppSupportKaraoke(String str) {
        OVMKaraokeMediaHelper oVMKaraokeMediaHelperLockMediaHelper = lockMediaHelper();
        if (oVMKaraokeMediaHelperLockMediaHelper != null) {
            return oVMKaraokeMediaHelperLockMediaHelper.isAppSupportKaraoke(str);
        }
        return false;
    }

    public void restartKTVDevice(int i) {
        clearRestartRunner();
        this.postHandler.postDelayed(this.restartRunnable, i);
    }

    public static OVMClient initialize(Context context) {
        if (sClient == null) {
            synchronized (OVMClient.class) {
                Context applicationContext = context.getApplicationContext();
                if (sClient == null) {
                    sClient = new OVMClient(applicationContext);
                }
            }
        }
        return sClient;
    }

    public synchronized void setAuthCallback(OVMAuthManager.AuthCallback authCallback) {
        this.mAuthCallback = authCallback;
        int i = this.mAuthResultCode;
        if (i != -2 && authCallback != null) {
            authCallback.onResult(i);
        }
    }

    private void initMediaHelper(OVMAuthManager.AuthCallback authCallback) {
        try {
            OVMKaraokeMediaHelper oVMKaraokeMediaHelperCreate = OVMKaraokeMediaHelper.create(this.mContext);
            this.mMediaHelper = oVMKaraokeMediaHelperCreate;
            if (oVMKaraokeMediaHelperCreate != null) {
                OVMAuthManager.getInstance().addCallback(authCallback);
                OVMAuthManager.getInstance().startAuth(this.mContext, "MEDIA_CLIENT");
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.byt.au.dev.hwe.ovm.ovm1", "inmedhel", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            RXLogging.e("OVMClient", "init media helper error", th);
        }
    }

    private void restoreParams(OVMKaraokeMediaHelper oVMKaraokeMediaHelper) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("restore params: ");
        sb.append(this.mStorage.toString());
        RXLogging.i("OVMClient", StringBuilderCache.release(sb));
        oVMKaraokeMediaHelper.setPlayFeedbackParam(this.mStorage.playFeedbackParam);
        oVMKaraokeMediaHelper.setListenRecordSame(this.mStorage.listenRecordSameParam);
        oVMKaraokeMediaHelper.setMicVolParam(this.mStorage.micVolumeParam);
        oVMKaraokeMediaHelper.setEqualizerType(this.mStorage.equalizerTypeParam);
        oVMKaraokeMediaHelper.setMixerSoundType(this.mStorage.mixSoundTypeParam);
    }

    public void setEqualizerType(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setEqualizerType: ");
        sb.append(i);
        RXLogging.i("OVMClient", StringBuilderCache.release(sb));
        this.mStorage.equalizerTypeParam = i;
        OVMKaraokeMediaHelper oVMKaraokeMediaHelperLockMediaHelper = lockMediaHelper();
        if (oVMKaraokeMediaHelperLockMediaHelper != null) {
            oVMKaraokeMediaHelperLockMediaHelper.setEqualizerType(i);
        }
    }

    public void setListenRecordSame(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setListenRecordSame: ");
        sb.append(i);
        RXLogging.i("OVMClient", StringBuilderCache.release(sb));
        this.mStorage.listenRecordSameParam = i;
        OVMKaraokeMediaHelper oVMKaraokeMediaHelperLockMediaHelper = lockMediaHelper();
        if (oVMKaraokeMediaHelperLockMediaHelper != null) {
            oVMKaraokeMediaHelperLockMediaHelper.setListenRecordSame(i);
        }
    }

    public void setMicVolParam(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setMicVolParam: ");
        sb.append(i);
        RXLogging.i("OVMClient", StringBuilderCache.release(sb));
        this.mStorage.micVolumeParam = i;
        OVMKaraokeMediaHelper oVMKaraokeMediaHelperLockMediaHelper = lockMediaHelper();
        if (oVMKaraokeMediaHelperLockMediaHelper != null) {
            oVMKaraokeMediaHelperLockMediaHelper.setMicVolParam(i);
        }
    }

    public void setMixerSoundType(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setMixerSoundType: ");
        sb.append(i);
        RXLogging.i("OVMClient", StringBuilderCache.release(sb));
        this.mStorage.mixSoundTypeParam = i;
        OVMKaraokeMediaHelper oVMKaraokeMediaHelperLockMediaHelper = lockMediaHelper();
        if (oVMKaraokeMediaHelperLockMediaHelper != null) {
            oVMKaraokeMediaHelperLockMediaHelper.setMixerSoundType(i);
        }
    }

    public void setPlayFeedbackParam(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setPlayFeedbackParam: ");
        sb.append(i);
        RXLogging.i("OVMClient", StringBuilderCache.release(sb));
        this.mStorage.playFeedbackParam = i;
        OVMKaraokeMediaHelper oVMKaraokeMediaHelperLockMediaHelper = lockMediaHelper();
        if (oVMKaraokeMediaHelperLockMediaHelper != null) {
            oVMKaraokeMediaHelperLockMediaHelper.setPlayFeedbackParam(i);
        }
    }

    public OVMClient(Context context) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "OVMClient_<init>_postHandler");
        this.postHandler = transmitHandler;
        this.restartRunnable = new Runnable() { // from class: X.1A3k
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$new$0();
            }
        };
        this.restoreParamsRunnable = new Runnable() { // from class: X.1A3l
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$new$1();
            }
        };
        this.headsetPlugReceiver = new BroadcastReceiver() { // from class: com.ss.bytertc.audio.device.hwearback.ovm.OVMClient.3
            public AsyncContext _async_context;

            public void com_ss_bytertc_audio_device_hwearback_ovm_OVMClient$3_fork_by_transmit_onReceive(Context context2, Intent intent) {
                com_ss_bytertc_audio_device_hwearback_ovm_OVMClient$3_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(this, context2, intent);
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    com_ss_bytertc_audio_device_hwearback_ovm_OVMClient$3_fork_by_transmit_onReceive(context2, intent);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public void com_ss_bytertc_audio_device_hwearback_ovm_OVMClient$3__onReceive$___twin___(Context context2, Intent intent) {
                boolean z;
                int i;
                if (intent == null) {
                    return;
                }
                String action = intent.getAction();
                if (action == null) {
                    RXLogging.e("OVMClient", "action is null");
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onReceive: ");
                sb.append(intent);
                RXLogging.i("OVMClient", StringBuilderCache.release(sb));
                Bundle extras = intent.getExtras();
                if (extras != null) {
                    for (String str : extras.keySet()) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(str);
                        sb2.append(": ");
                        sb2.append(extras.get(str));
                        RXLogging.i("OVMClient", StringBuilderCache.release(sb2));
                    }
                }
                if (action.equals("android.intent.action.HEADSET_PLUG")) {
                    boolean z2 = true;
                    if (intent.getIntExtra("state", -99) == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    OVMClient oVMClient = OVMClient.this;
                    if (oVMClient.mIsHeadsetConnected == z) {
                        z2 = false;
                    }
                    oVMClient.mIsHeadsetConnected = z;
                    if (!z2) {
                        RXLogging.i("OVMClient", "headset plug not changed, ignore");
                        return;
                    }
                    if (z) {
                        RXLogging.i("OVMClient", "need restart media helper");
                        if (ManufacturerChecker.getManufacturerType() == ManufacturerChecker.Type.OP) {
                            i = 2500;
                        } else {
                            i = CameraPositionSearchWaitTime.DEFAULT;
                        }
                        OVMClient.this.restartKTVDevice(i);
                        return;
                    }
                    oVMClient.clearRestartRunner();
                    OVMKaraokeMediaHelper oVMKaraokeMediaHelperLockMediaHelper = OVMClient.this.lockMediaHelper();
                    if (oVMKaraokeMediaHelperLockMediaHelper == null || !OVMClient.this.mStorage.isKTVDeviceOpen) {
                        return;
                    }
                    RXLogging.i("OVMClient", "closeKTVDevice and feedback with unplug headset");
                    oVMKaraokeMediaHelperLockMediaHelper.setPlayFeedbackParam(0);
                    oVMKaraokeMediaHelperLockMediaHelper.closeKTVDevice();
                }
            }

            public static void com_ss_bytertc_audio_device_hwearback_ovm_OVMClient$3_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(AnonymousClass3 anonymousClass3, Context context2, Intent intent) {
                AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                LocationManagerLancet.dealWithLocationEnableChanged(intent);
                com_ss_bytertc_audio_device_hwearback_ovm_OVMClient$3_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(anonymousClass3, context2, intent);
            }

            public static void com_ss_bytertc_audio_device_hwearback_ovm_OVMClient$3_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(AnonymousClass3 anonymousClass3, Context context2, Intent intent) {
                if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                    PlayerJatoHelper.onReceiverReceive();
                }
                anonymousClass3.com_ss_bytertc_audio_device_hwearback_ovm_OVMClient$3__onReceive$___twin___(context2, intent);
            }
        };
        this.mNeedDestroyWhenRelease = ManufacturerChecker.getManufacturerType() == ManufacturerChecker.Type.OP;
        this.mContext = context.getApplicationContext();
        initClient(context);
    }

    private void initClient(Context context) {
        boolean z;
        RXLogging.i("OVMClient", "initClient");
        boolean z2 = false;
        this.mIsSupport = false;
        OperateStorage operateStorage = this.mStorage;
        operateStorage.isKTVDeviceOpen = false;
        operateStorage.reset();
        if (Build.VERSION.SDK_INT < 31) {
            return;
        }
        initMediaHelper(this.mInitCallback);
        if (this.mMediaHelper != null) {
            z = true;
        } else {
            z = false;
        }
        this.mIsSupport = z;
        if (z) {
            if (isDeviceSupportKaraoke() && isAppSupportKaraoke(context.getPackageName()) && getVersion() >= 10000) {
                z2 = true;
            }
            this.mIsSupport = z2;
        }
        registerHeadsetPlugEvent();
    }
}
