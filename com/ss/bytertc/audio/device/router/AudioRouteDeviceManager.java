package com.ss.bytertc.audio.device.router;

import O.O;
import X.RunnableC2215051Bfw;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothClass;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothProfile;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.usb.UsbConfiguration;
import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbInterface;
import android.hardware.usb.UsbManager;
import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.realx.base.RXLogging;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes43.dex */
public class AudioRouteDeviceManager extends BroadcastReceiver {
    public AsyncContext _async_context;
    public BluetoothAdapter mBluetoothAdapter;
    public MyBluetoothDevice mBluetoothDevice;
    public AudioDeviceCallback mBluetoothDeviceCallback;
    public int mBluetoothScoRestartTimes;
    public IAudioRouteCallback mCallback;
    public boolean mEnableUseAudioDeviceCallback;
    public Handler mHandler;
    public HandlerThread mHandlerThread;
    public int mInitDeviceState;
    public IntentFilter mIntentFilter;
    public boolean mScoHasStarted;
    public UsbDevice mUsbHeadsetDevice;
    public boolean mUseAudioDeviceCallback;
    public String mWiredHeadsetDevice;
    public volatile boolean registered;
    public boolean mAudioRouteEnable = true;
    public int mBluetoothScoConnectCheckTimes = -1;
    public String mBluetoothPermissionDesp = "NULL";
    public int currentRouting = -1;
    public final Object bluetoothLock = new Object();

    /* renamed from: com_ss_bytertc_audio_device_router_AudioRouteDeviceManager_-1299305039_android_bluetooth_BluetoothDevice_getName, reason: not valid java name */
    public static String m1017xe5e0f61a(BluetoothDevice bluetoothDevice) {
        if (HeliosOptimize.shouldSkip(104140, bluetoothDevice)) {
            return bluetoothDevice.getName();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(104140, bluetoothDevice, objArr)) {
            return bluetoothDevice.getName();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(-1299305039);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(104140, "android/bluetooth/BluetoothDevice", "getName", bluetoothDevice, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104140, "android/bluetooth/BluetoothDevice", "getName", bluetoothDevice, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String name = bluetoothDevice.getName();
        heliosApiHook.postInvoke(104140, "android/bluetooth/BluetoothDevice", "getName", bluetoothDevice, objArr, name, extraInfo, true);
        return name;
    }

    private String routingDeviceType2Text(int i) {
        return i != -1 ? i != 4 ? i != 8 ? i != 16 ? i != 32 ? i != 64 ? i != 1 ? i != 2 ? "device-NA" : "device-speaker" : "device-earpiece" : "device-bt-sco" : "device-usb-headset" : "device-bt-a2dp" : "device-bt-headset" : "device-wired-headset" : "device-unknown";
    }

    public void com_ss_bytertc_audio_device_router_AudioRouteDeviceManager_fork_by_transmit_onReceive(Context context, Intent intent) {
        com_ss_bytertc_audio_device_router_AudioRouteDeviceManager_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(this, context, intent);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            com_ss_bytertc_audio_device_router_AudioRouteDeviceManager_fork_by_transmit_onReceive(context, intent);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    public int getDeviceState() {
        return this.mInitDeviceState;
    }

    public class MyBluetoothDevice {
        public boolean a2dpConnected;
        public BluetoothDevice bluetoothDevice;
        public String extraInfo = "";
        public boolean headsetConnected;
        public String name;

        public String toString() {
            return getName();
        }

        public String getName() {
            if (this.bluetoothDevice == null) {
                return this.name;
            }
            return "bluetooth-headset";
        }

        public String getAttrsString() {
            String str;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("name:");
            sb.append(getName());
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append(", headset:");
            String str2 = "true";
            if (this.headsetConnected) {
                str = "true";
            } else {
                str = "false";
            }
            sb2.append(str);
            String strRelease2 = StringBuilderCache.release(sb2);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strRelease2);
            sb3.append(", a2dp:");
            if (!this.a2dpConnected) {
                str2 = "false";
            }
            sb3.append(str2);
            String strRelease3 = StringBuilderCache.release(sb3);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(strRelease3);
            sb4.append(this.extraInfo);
            return StringBuilderCache.release(sb4);
        }

        public boolean getBluetoothConnected(int i) {
            if (i == 1) {
                return this.headsetConnected;
            }
            if (i == 2) {
                return this.a2dpConnected;
            }
            return false;
        }

        public MyBluetoothDevice(String str) {
            this.name = str;
        }

        public void setBluetoothConnected(int i, boolean z) {
            if (i == 1) {
                this.headsetConnected = z;
            } else {
                if (i != 2) {
                    return;
                }
                this.a2dpConnected = z;
            }
        }

        public MyBluetoothDevice(BluetoothDevice bluetoothDevice) {
            this.bluetoothDevice = bluetoothDevice;
        }

        public void appendDeviceInfo(String str, String str2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" ,from:");
            sb.append(str);
            sb.append(" ");
            sb.append(str2);
            String strRelease = StringBuilderCache.release(sb);
            if (!this.extraInfo.contains(strRelease)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(this.extraInfo);
                sb2.append(strRelease);
                this.extraInfo = StringBuilderCache.release(sb2);
            }
        }
    }

    public String getCaptureDeviceName() {
        return getRenderDeviceName();
    }

    private boolean bluetoothScoIsStarting() {
        if (this.mHandler == null || this.mBluetoothScoConnectCheckTimes < 0) {
            return false;
        }
        return true;
    }

    private boolean initHeadset() {
        Intent intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver;
        Context context = AudioRouteUtil.getContext();
        if (context == null || (intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, this, new IntentFilter("android.intent.action.HEADSET_PLUG"))) == null || headsetPlugActionIsFromUsbHeadset(intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver) || 1 != intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver.getIntExtra("state", -99)) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bluetoothScoDisconnectionForNormalMode() {
        Context context = AudioRouteUtil.getContext();
        if (context == null) {
            RXLogging.e("AudioRouteDeviceManager", "AudioRouteDeviceManager: bluetoothScoDisconnectionForNormalMode failed. Context is null.");
            return;
        }
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        if (audioManager == null) {
            RXLogging.e("AudioRouteDeviceManager", "AudioRouteDeviceManager: bluetoothScoDisconnectionForNormalMode failed. AudioManager is null.");
            return;
        }
        try {
            int mode = audioManager.getMode();
            boolean zIsBluetoothScoOn = audioManager.isBluetoothScoOn();
            RXLogging.e("AudioRouteDeviceManager", "AudioRouteDeviceManager: bluetoothScoDisconnectionForNormalMode mode(" + mode + "), bluetoothScoOn(" + zIsBluetoothScoOn + ")");
            if (mode == 0) {
                if (zIsBluetoothScoOn || this.mScoHasStarted) {
                    stopSystemBluetoothSco(audioManager);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.au.dev.ro.aud2", "bluetoothScoDisconnectionForNormalMode", "java/lang/Exception", ProfileManager.VERSION);
            RXLogging.e("AudioRouteDeviceManager", "getAudioMode failed, exception: " + e.toString());
        }
    }

    private void initHandler() {
        Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper;
        try {
            HandlerThread handlerThread = this.mHandlerThread;
            if (handlerThread != null) {
                handlerThread.quit();
            }
            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("AudioRouteDeviceManagerThread");
            this.mHandlerThread = pthreadHandlerThreadV2;
            ThreadMethodProxy.start(pthreadHandlerThreadV2);
            looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = this.mHandlerThread.getLooper();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.au.dev.ro.aud2", "initHandler", "java/lang/Exception", ProfileManager.VERSION);
            RXLogging.e("AudioRouteDeviceManager", "AudioRouteDeviceManager: AudioRouteDeviceManagerThread init failed, ", e);
            HandlerThread handlerThread2 = this.mHandlerThread;
            if (handlerThread2 != null) {
                handlerThread2.quit();
                this.mHandlerThread = null;
            }
        }
        if (looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper == null) {
            looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
            if (looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper == null) {
                RXLogging.e("AudioRouteDeviceManager", "AudioRouteDeviceManager: initHandler failed");
                return;
            }
        }
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper);
        QmiHandler.setName2(transmitHandler, "AudioRouteDeviceManager_initHandler_mHandler");
        this.mHandler = transmitHandler;
        QmiHandler.removeCallbacks2(transmitHandler, new RunnableC2215051Bfw(this));
        RXLogging.e("AudioRouteDeviceManager", "AudioRouteDeviceManager: initHandler success");
    }

    private boolean initUsbHeadset() {
        Context context;
        UsbManager usbManager;
        try {
            context = AudioRouteUtil.getContext();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.byt.au.dev.ro.aud2", "inusbhea3", "java/lang/Throwable", ProfileManager.VERSION);
            RXLogging.e("AudioRouteDeviceManager", "AudioRouteDeviceManager: initUsbHeadset failed.", th);
        }
        if (context == null || (usbManager = (UsbManager) context.getSystemService("usb")) == null) {
            return false;
        }
        HashMap<String, UsbDevice> deviceList = usbManager.getDeviceList();
        Iterator<String> it = deviceList.keySet().iterator();
        while (it.hasNext()) {
            UsbDevice usbDevice = deviceList.get(it.next());
            if (hasAudioForUsbDevice(usbDevice)) {
                this.mUsbHeadsetDevice = usbDevice;
                RXLogging.e("AudioRouteDeviceManager", "AudioRouteDeviceManager: initUsbHeadset finished.");
                return true;
            }
        }
        return false;
    }

    private int registerReceiver() {
        Context context = AudioRouteUtil.getContext();
        if (context == null) {
            return -1;
        }
        if (this.registered) {
            RXLogging.i("AudioRouteDeviceManager", "registerReceiver registered");
            return 0;
        }
        this.registered = true;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, this, this.mIntentFilter);
        if (this.mUseAudioDeviceCallback) {
            AudioManager audioManager = (AudioManager) context.getSystemService("audio");
            if (audioManager == null) {
                return -2;
            }
            BluetoothConnectCallback bluetoothConnectCallback = new BluetoothConnectCallback();
            this.mBluetoothDeviceCallback = bluetoothConnectCallback;
            audioManager.registerAudioDeviceCallback(bluetoothConnectCallback, null);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioRouteDeviceManager: registerReceiver SkipBluetooth:");
        sb.append(this.mUseAudioDeviceCallback);
        RXLogging.w("AudioRouteDeviceManager", StringBuilderCache.release(sb));
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void restartBluetoothScoAsynTask() {
        RXLogging.w("AudioRouteDeviceManager", "restartBluetoothScoAsynTask enter.");
        if (this.mBluetoothDevice != null) {
            if (bluetoothScoIsStarting()) {
                RXLogging.w("AudioRouteDeviceManager", "AudioRouteDeviceManager: restartBluetoothScoAsynTask skip. sco is starting.");
                return;
            }
            Context context = AudioRouteUtil.getContext();
            if (context == null) {
                RXLogging.e("AudioRouteDeviceManager", "AudioRouteDeviceManager: restartBluetoothScoAsynTask failed. Context is null.");
                return;
            }
            AudioManager audioManager = (AudioManager) context.getSystemService("audio");
            if (audioManager == null) {
                RXLogging.e("AudioRouteDeviceManager", "AudioRouteDeviceManager: restartBluetoothScoAsynTask failed. AudioManager is null.");
                return;
            } else {
                startSystemBluetoothSco(audioManager);
                RXLogging.w("AudioRouteDeviceManager", "AudioRouteDeviceManager: restartBluetoothScoAsynTask has start bluetooth.");
                return;
            }
        }
        RXLogging.w("AudioRouteDeviceManager", "AudioRouteDeviceManager: restartBluetoothScoAsynTask skip, no bluetooth device now.");
    }

    private int unregisterReceiver() {
        Context context = AudioRouteUtil.getContext();
        if (context == null) {
            return -1;
        }
        if (!this.registered) {
            return 0;
        }
        this.registered = false;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(context, this);
        clearAbortBroadcast();
        if (this.mUseAudioDeviceCallback) {
            AudioManager audioManager = (AudioManager) context.getSystemService("audio");
            if (audioManager == null) {
                return -2;
            }
            audioManager.unregisterAudioDeviceCallback(this.mBluetoothDeviceCallback);
            this.mBluetoothDeviceCallback = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioRouteDeviceManager: unregisterReceiver SkipBluetooth:");
        sb.append(this.mUseAudioDeviceCallback);
        RXLogging.w("AudioRouteDeviceManager", StringBuilderCache.release(sb));
        return 0;
    }

    public String getRenderDeviceName() {
        int i = this.currentRouting;
        if (i != 1) {
            if (i != 2) {
                if (i != 4) {
                    if (i != 8) {
                        if (i != 16) {
                            if (i != 32) {
                                return "failed_device_name";
                            }
                            UsbDevice usbDevice = this.mUsbHeadsetDevice;
                            if (usbDevice != null) {
                                return usbDevice.getDeviceName();
                            }
                            return "failed_usb-headset";
                        }
                        MyBluetoothDevice myBluetoothDevice = this.mBluetoothDevice;
                        if (myBluetoothDevice != null) {
                            return myBluetoothDevice.getName();
                        }
                        return "failed_bluetooth-a2dp";
                    }
                    MyBluetoothDevice myBluetoothDevice2 = this.mBluetoothDevice;
                    if (myBluetoothDevice2 != null) {
                        return myBluetoothDevice2.getName();
                    }
                    return "failed_bluetooth-headset";
                }
                String str = this.mWiredHeadsetDevice;
                if (str != null) {
                    return str;
                }
                return "failed_wired-headset";
            }
            return "built-in speaker";
        }
        return "earpiece";
    }

    public int init() {
        IntentFilter intentFilter = new IntentFilter();
        this.mIntentFilter = intentFilter;
        intentFilter.addAction("android.bluetooth.adapter.action.STATE_CHANGED");
        this.mIntentFilter.addAction("android.hardware.usb.action.USB_DEVICE_ATTACHED");
        this.mIntentFilter.addAction("android.hardware.usb.action.USB_DEVICE_DETACHED");
        initHandler();
        if (initHeadset()) {
            this.mInitDeviceState += 4;
        }
        if (initUsbHeadset()) {
            this.mInitDeviceState += 32;
        }
        initBluetooth();
        MyBluetoothDevice myBluetoothDevice = this.mBluetoothDevice;
        if (myBluetoothDevice != null) {
            if (myBluetoothDevice.getBluetoothConnected(1)) {
                this.mInitDeviceState += 8;
            }
            if (this.mBluetoothDevice.getBluetoothConnected(2)) {
                this.mInitDeviceState += 16;
            }
        }
        if (registerReceiver() != 0) {
            release();
            return -2;
        }
        return 0;
    }

    public int release() {
        int i;
        AudioManager audioManager;
        this.mCallback = null;
        Context context = AudioRouteUtil.getContext();
        if (context != null && (audioManager = (AudioManager) context.getSystemService("audio")) != null && this.mAudioRouteEnable && (audioManager.isBluetoothScoOn() || this.mScoHasStarted)) {
            stopSystemBluetoothSco(audioManager);
        }
        if (unregisterReceiver() != 0) {
            RXLogging.e("AudioRouteDeviceManager", "AudioRouteDeviceManager: unregisterReceiver failed.");
            i = -1;
        } else {
            i = 0;
        }
        if (this.mHandler != null) {
            this.mHandler = null;
        }
        HandlerThread handlerThread = this.mHandlerThread;
        if (handlerThread != null) {
            handlerThread.quit();
            this.mHandlerThread = null;
        }
        this.mBluetoothAdapter = null;
        this.mIntentFilter = null;
        this.mInitDeviceState = 0;
        synchronized (this.bluetoothLock) {
            this.mBluetoothDevice = null;
        }
        this.mUsbHeadsetDevice = null;
        this.mWiredHeadsetDevice = null;
        this.currentRouting = -1;
        this.mEnableUseAudioDeviceCallback = false;
        this.mUseAudioDeviceCallback = false;
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bluetoothScoConnectionCheck() {
        if (this.mCallback == null) {
            return;
        }
        Context context = AudioRouteUtil.getContext();
        if (context == null) {
            RXLogging.e("AudioRouteDeviceManager", "AudioRouteDeviceManager: bluetoothScoConnectionCheck failed. Context is null.");
            return;
        }
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        if (audioManager == null) {
            RXLogging.e("AudioRouteDeviceManager", "AudioRouteDeviceManager: bluetoothScoConnectionCheck failed. AudioManager is null.");
            return;
        }
        if (this.mBluetoothScoConnectCheckTimes >= 3) {
            if (this.mScoHasStarted) {
                stopSystemBluetoothSco(audioManager);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AudioRouteDeviceManager: bluetoothScoConnectionCheck timeout, time: ");
            sb.append(this.mBluetoothScoConnectCheckTimes);
            RXLogging.e("AudioRouteDeviceManager", StringBuilderCache.release(sb));
            this.mBluetoothScoConnectCheckTimes = -1;
            QmiHandler.removeCallbacks2(this.mHandler, new RunnableC2215051Bfw(this));
            this.mCallback.onError(AudioRouteController.EVENT_SCO_FAILED_FORCE_TO_MEDIA_MODE, "change to normal mode due to sco started timeout");
            return;
        }
        if (audioManager.isBluetoothScoOn()) {
            RXLogging.e("AudioRouteDeviceManager", "AudioRouteDeviceManager: bluetoothScoConnectionCheck success.");
            this.mBluetoothScoConnectCheckTimes = -1;
            QmiHandler.removeCallbacks2(this.mHandler, new RunnableC2215051Bfw(this));
            return;
        }
        this.mBluetoothScoConnectCheckTimes++;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("AudioRouteDeviceManager: bluetoothScoConnectionCheck failed. retry again, time: ");
        sb2.append(this.mBluetoothScoConnectCheckTimes);
        RXLogging.e("AudioRouteDeviceManager", StringBuilderCache.release(sb2));
        startSystemBluetoothSco(audioManager);
        Handler handler = this.mHandler;
        if (handler == null) {
            return;
        }
        handler.postDelayed(new RunnableC2215051Bfw(this), PageSessionHandleDelay.DEFAULT);
    }

    private boolean checkPermission() {
        Context context = AudioRouteUtil.getContext();
        if (context == null) {
            return false;
        }
        int i = Build.VERSION.SDK_INT;
        int i2 = context.getApplicationInfo().targetSdkVersion;
        if (i2 >= 23) {
            this.mUseAudioDeviceCallback = this.mEnableUseAudioDeviceCallback;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AudioRouteDeviceManager: mUseAudioDeviceCallback: ");
            sb.append(this.mUseAudioDeviceCallback);
            RXLogging.w("AudioRouteDeviceManager", StringBuilderCache.release(sb));
        }
        if (i >= 31 && i2 >= 31) {
            if (context.checkCallingOrSelfPermission("android.permission.BLUETOOTH_CONNECT") != 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[permission android.permission.BLUETOOTH_CONNECT not be granted. osVersion:");
                sb2.append(i);
                sb2.append(", targetVersion:");
                sb2.append(i2);
                sb2.append(" ]");
                this.mBluetoothPermissionDesp = StringBuilderCache.release(sb2);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("AudioRouteDeviceManager: ");
                sb3.append(this.mBluetoothPermissionDesp);
                RXLogging.e("AudioRouteDeviceManager", StringBuilderCache.release(sb3));
                return false;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("[permission android.permission.BLUETOOTH_CONNECT granted. osVersion:");
            sb4.append(i);
            sb4.append(", targetVersion:");
            sb4.append(i2);
            sb4.append(" ]");
            this.mBluetoothPermissionDesp = StringBuilderCache.release(sb4);
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("AudioRouteDeviceManager: ");
            sb5.append(this.mBluetoothPermissionDesp);
            RXLogging.w("AudioRouteDeviceManager", StringBuilderCache.release(sb5));
            return true;
        }
        if (context.checkCallingOrSelfPermission("android.permission.BLUETOOTH") != 0) {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("[permission android.permission.BLUETOOTH not be granted. osVersion:");
            sb6.append(i);
            sb6.append(", targetVersion:");
            sb6.append(i2);
            sb6.append(" ]");
            String strRelease = StringBuilderCache.release(sb6);
            this.mBluetoothPermissionDesp = strRelease;
            RXLogging.e("AudioRouteDeviceManager", strRelease);
            return false;
        }
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("[permission android.permission.BLUETOOTH granted. osVersion:");
        sb7.append(i);
        sb7.append(", targetVersion:");
        sb7.append(i2);
        sb7.append(" ]");
        this.mBluetoothPermissionDesp = StringBuilderCache.release(sb7);
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append("AudioRouteDeviceManager: ");
        sb8.append(this.mBluetoothPermissionDesp);
        RXLogging.w("AudioRouteDeviceManager", StringBuilderCache.release(sb8));
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00af A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void initBluetooth() {
        /*
            Method dump skipped, instructions count: 210
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.bytertc.audio.device.router.AudioRouteDeviceManager.initBluetooth():void");
    }

    public void restartBluetoothSco() {
        Handler handler;
        RXLogging.w("AudioRouteDeviceManager", "restartBluetoothSco enter.");
        if (this.mBluetoothDevice != null) {
            Context context = AudioRouteUtil.getContext();
            if (context == null) {
                RXLogging.e("AudioRouteDeviceManager", "restartBluetoothSco failed. Context is null.");
                return;
            }
            AudioManager audioManager = (AudioManager) context.getSystemService("audio");
            if (audioManager == null) {
                RXLogging.e("AudioRouteDeviceManager", "restartBluetoothSco failed. AudioManager is null.");
                return;
            }
            try {
                if (3 != audioManager.getMode()) {
                    RXLogging.e("AudioRouteDeviceManager", "restartBluetoothSco failed. Not in communication mode.");
                    return;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.byt.au.dev.ro.aud2", "restartBluetoothSco", "java/lang/Exception", ProfileManager.VERSION);
                RXLogging.e("AudioRouteDeviceManager", "getAudioMode failed, exception: " + e.toString());
            }
            if (bluetoothScoIsStarting()) {
                RXLogging.w("AudioRouteDeviceManager", "restartBluetoothSco skip. sco is starting.");
                return;
            }
            int i = this.mBluetoothScoRestartTimes + 1;
            this.mBluetoothScoRestartTimes = i;
            if (i <= 3) {
                RXLogging.w("AudioRouteDeviceManager", "restartBluetoothScoAsynTask, restart time: " + this.mBluetoothScoRestartTimes);
                if (!audioManager.isBluetoothScoOn() && (handler = this.mHandler) != null) {
                    handler.postDelayed(new Runnable() { // from class: X.1Bfx
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.restartBluetoothScoAsynTask();
                        }
                    }, PageSessionHandleDelay.DEFAULT);
                }
            } else {
                if (this.mScoHasStarted) {
                    stopSystemBluetoothSco(audioManager);
                }
                IAudioRouteCallback iAudioRouteCallback = this.mCallback;
                if (iAudioRouteCallback != null) {
                    iAudioRouteCallback.onError(AudioRouteController.EVENT_SCO_FAILED_FORCE_TO_MEDIA_MODE, "change to normal mode due to sco restart timeout");
                }
            }
            RXLogging.w("AudioRouteDeviceManager", "restartBluetoothSco leave.");
            return;
        }
        RXLogging.w("AudioRouteDeviceManager", "restartBluetoothSco skip, no bluetooth device now.");
        QmiHandler.removeCallbacks2(this.mHandler, new Runnable() { // from class: X.1Bfx
            @Override // java.lang.Runnable
            public final void run() {
                this.a.restartBluetoothScoAsynTask();
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String getSessionInfo() {
        /*
            Method dump skipped, instructions count: 281
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.bytertc.audio.device.router.AudioRouteDeviceManager.getSessionInfo():java.lang.String");
    }

    public class BluetoothConnectCallback extends AudioDeviceCallback {
        public BluetoothConnectCallback() {
        }

        @Override // android.media.AudioDeviceCallback
        public void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
            AudioRouteDeviceManager audioRouteDeviceManager;
            for (AudioDeviceInfo audioDeviceInfo : audioDeviceInfoArr) {
                if (!audioDeviceInfo.isSource()) {
                    int type = audioDeviceInfo.getType();
                    if (type == 7) {
                        if (AudioRouteDeviceManager.this.mCallback != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("AudioRouteDeviceManager: removedDevices: ");
                            sb.append(type);
                            sb.append(", name: ");
                            sb.append((Object) audioDeviceInfo.getProductName());
                            RXLogging.w("AudioRouteDeviceManager", StringBuilderCache.release(sb));
                            String attrsString = "";
                            synchronized (AudioRouteDeviceManager.this.bluetoothLock) {
                                MyBluetoothDevice myBluetoothDevice = AudioRouteDeviceManager.this.mBluetoothDevice;
                                if (myBluetoothDevice != null) {
                                    myBluetoothDevice.setBluetoothConnected(1, false);
                                    attrsString = AudioRouteDeviceManager.this.mBluetoothDevice.getAttrsString();
                                    if (!AudioRouteDeviceManager.this.mBluetoothDevice.getBluetoothConnected(1) && !AudioRouteDeviceManager.this.mBluetoothDevice.getBluetoothConnected(2)) {
                                        RXLogging.w("AudioRouteDeviceManager", "AudioRouteDeviceManager: destroy mBluetoothDevice due to headset & a2dp disconncected");
                                        AudioRouteDeviceManager.this.mBluetoothDevice = null;
                                    }
                                }
                                audioRouteDeviceManager = AudioRouteDeviceManager.this;
                                audioRouteDeviceManager.mBluetoothDevice = null;
                            }
                            audioRouteDeviceManager.mCallback.onDeviceEvent(8, false, attrsString);
                            return;
                        }
                    } else if (type == 8 && AudioRouteDeviceManager.this.mCallback != null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("AudioRouteDeviceManager: removedDevices: ");
                        sb2.append(type);
                        sb2.append(", name: ");
                        sb2.append((Object) audioDeviceInfo.getProductName());
                        RXLogging.w("AudioRouteDeviceManager", StringBuilderCache.release(sb2));
                        String attrsString2 = "";
                        synchronized (AudioRouteDeviceManager.this.bluetoothLock) {
                            MyBluetoothDevice myBluetoothDevice2 = AudioRouteDeviceManager.this.mBluetoothDevice;
                            if (myBluetoothDevice2 != null) {
                                myBluetoothDevice2.setBluetoothConnected(2, false);
                                attrsString2 = AudioRouteDeviceManager.this.mBluetoothDevice.getAttrsString();
                                if (!AudioRouteDeviceManager.this.mBluetoothDevice.getBluetoothConnected(1) && !AudioRouteDeviceManager.this.mBluetoothDevice.getBluetoothConnected(2)) {
                                    RXLogging.w("AudioRouteDeviceManager", "AudioRouteDeviceManager: destroy mBluetoothDevice due to headset & a2dp disconncected");
                                    AudioRouteDeviceManager.this.mBluetoothDevice = null;
                                }
                            }
                        }
                        AudioRouteDeviceManager.this.mCallback.onDeviceEvent(16, false, attrsString2);
                        return;
                    }
                }
            }
        }

        @Override // android.media.AudioDeviceCallback
        public void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
            String attrsString;
            String attrsString2;
            for (AudioDeviceInfo audioDeviceInfo : audioDeviceInfoArr) {
                if (!audioDeviceInfo.isSource()) {
                    int type = audioDeviceInfo.getType();
                    if (type == 7) {
                        if (AudioRouteDeviceManager.this.mCallback != null) {
                            String string = audioDeviceInfo.getProductName().toString();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("AudioRouteDeviceManager: addedDevices: ");
                            sb.append(type);
                            sb.append(", name: ");
                            sb.append(string);
                            RXLogging.w("AudioRouteDeviceManager", StringBuilderCache.release(sb));
                            synchronized (AudioRouteDeviceManager.this.bluetoothLock) {
                                AudioRouteDeviceManager audioRouteDeviceManager = AudioRouteDeviceManager.this;
                                if (audioRouteDeviceManager.mBluetoothDevice == null) {
                                    audioRouteDeviceManager.mBluetoothDevice = audioRouteDeviceManager.new MyBluetoothDevice("bluetooth-headset");
                                }
                                MyBluetoothDevice myBluetoothDevice = AudioRouteDeviceManager.this.mBluetoothDevice;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("[device:");
                                sb2.append(string);
                                sb2.append("] ");
                                myBluetoothDevice.appendDeviceInfo("callback", StringBuilderCache.release(sb2));
                                AudioRouteDeviceManager.this.mBluetoothDevice.setBluetoothConnected(1, true);
                                attrsString2 = AudioRouteDeviceManager.this.mBluetoothDevice.getAttrsString();
                            }
                            AudioRouteDeviceManager audioRouteDeviceManager2 = AudioRouteDeviceManager.this;
                            audioRouteDeviceManager2.mBluetoothScoRestartTimes = 0;
                            audioRouteDeviceManager2.mCallback.onDeviceEvent(8, true, attrsString2);
                        } else {
                            continue;
                        }
                    } else if (type == 8 && AudioRouteDeviceManager.this.mCallback != null) {
                        String string2 = audioDeviceInfo.getProductName().toString();
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("AudioRouteDeviceManager: addedDevices: ");
                        sb3.append(type);
                        sb3.append(", name: ");
                        sb3.append(string2);
                        RXLogging.w("AudioRouteDeviceManager", StringBuilderCache.release(sb3));
                        synchronized (AudioRouteDeviceManager.this.bluetoothLock) {
                            AudioRouteDeviceManager audioRouteDeviceManager3 = AudioRouteDeviceManager.this;
                            if (audioRouteDeviceManager3.mBluetoothDevice == null) {
                                audioRouteDeviceManager3.mBluetoothDevice = audioRouteDeviceManager3.new MyBluetoothDevice("bluetooth-headset");
                            }
                            MyBluetoothDevice myBluetoothDevice2 = AudioRouteDeviceManager.this.mBluetoothDevice;
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("[device:");
                            sb4.append(string2);
                            sb4.append("] ");
                            myBluetoothDevice2.appendDeviceInfo("callback", StringBuilderCache.release(sb4));
                            AudioRouteDeviceManager.this.mBluetoothDevice.setBluetoothConnected(2, true);
                            attrsString = AudioRouteDeviceManager.this.mBluetoothDevice.getAttrsString();
                        }
                        AudioRouteDeviceManager.this.mCallback.onDeviceEvent(16, true, attrsString);
                    }
                }
            }
        }
    }

    public AudioRouteDeviceManager(IAudioRouteCallback iAudioRouteCallback) {
        this.mCallback = iAudioRouteCallback;
    }

    public void setAudioRouteEnable(boolean z) {
        this.mAudioRouteEnable = z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioRouteDeviceManager: setAudioRouteEnable:");
        sb.append(z);
        RXLogging.w("AudioRouteDeviceManager", StringBuilderCache.release(sb));
    }

    private boolean hasAudioForUsbDevice(UsbDevice usbDevice) {
        if (usbDevice == null) {
            return false;
        }
        for (int i = 0; i < usbDevice.getConfigurationCount(); i++) {
            UsbConfiguration configuration = usbDevice.getConfiguration(i);
            if (configuration != null) {
                for (int i2 = 0; i2 < configuration.getInterfaceCount(); i2++) {
                    UsbInterface usbInterface = configuration.getInterface(i2);
                    if (usbInterface != null && usbInterface.getInterfaceClass() == 1) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private void startSystemBluetoothSco(AudioManager audioManager) {
        if (audioManager != null) {
            try {
                audioManager.startBluetoothSco();
                this.mScoHasStarted = true;
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.byt.au.dev.ro.aud2", "stsysblu1sco2", "java/lang/Exception", ProfileManager.VERSION);
                RXLogging.e("AudioRouteDeviceManager", O.C("AudioRouteDeviceManager: startSystemBluetoothSco failed, Exception: ", e.toString()));
                return;
            }
        }
        RXLogging.e("AudioRouteDeviceManager", "AudioRouteDeviceManager: startSystemBluetoothSco skipped, audioManager is null");
    }

    private void stopSystemBluetoothSco(AudioManager audioManager) {
        if (audioManager != null) {
            try {
                audioManager.stopBluetoothSco();
                audioManager.setBluetoothScoOn(false);
                this.mScoHasStarted = false;
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.byt.au.dev.ro.aud2", "stosysblu1sco2", "java/lang/Exception", ProfileManager.VERSION);
                RXLogging.e("AudioRouteDeviceManager", O.C("AudioRouteDeviceManager: stopSystemBluetoothSco failed, Exception: ", e.toString()));
                return;
            }
        }
        RXLogging.e("AudioRouteDeviceManager", "AudioRouteDeviceManager: stopSystemBluetoothSco skipped, audioManager is null");
    }

    private boolean headsetPlugActionIsFromUsbHeadset(Intent intent) {
        String stringExtra = intent.getStringExtra("address");
        String stringExtra2 = intent.getStringExtra("portName");
        int intExtra = intent.getIntExtra("state", -99);
        int intExtra2 = intent.getIntExtra("microphone", -99);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ACTION_HEADSET_PLUG info, address: ");
        sb.append(stringExtra);
        sb.append(", portName: ");
        sb.append(stringExtra2);
        sb.append(", connected: ");
        sb.append(intExtra);
        sb.append(", hasMic: ");
        sb.append(intExtra2);
        RXLogging.w("AudioRouteDeviceManager", StringBuilderCache.release(sb));
        if (!"".equals(stringExtra) && !"".equals(stringExtra2) && stringExtra2 != null) {
            if (stringExtra2.startsWith("USB") || stringExtra2.startsWith("usb")) {
                RXLogging.e("AudioRouteDeviceManager", "AudioRouteDeviceManager: received ACTION_HEADSET_PLUG, may be is a usb device");
                return true;
            }
            return false;
        }
        return false;
    }

    public void setUseAudioDeviceCallback(boolean z, IAudioRouteCallback iAudioRouteCallback) {
        this.mEnableUseAudioDeviceCallback = z;
        this.mCallback = iAudioRouteCallback;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioRouteDeviceManager: setUseAudioDeviceCallback:");
        sb.append(z);
        RXLogging.w("AudioRouteDeviceManager", StringBuilderCache.release(sb));
    }

    private boolean hasValidBtDeviceMajor(int i, final String[] strArr) {
        final Context context;
        if (this.mBluetoothAdapter == null || (context = AudioRouteUtil.getContext()) == null) {
            return false;
        }
        final Object obj = new Object();
        final boolean[] zArr = {true};
        if (i == 1) {
            try {
                this.mBluetoothAdapter.getProfileProxy(context, new BluetoothProfile.ServiceListener() { // from class: com.ss.bytertc.audio.device.router.AudioRouteDeviceManager.1
                    @Override // android.bluetooth.BluetoothProfile.ServiceListener
                    public void onServiceDisconnected(int i2) {
                    }

                    /* JADX WARN: Removed duplicated region for block: B:13:0x002e A[Catch: all -> 0x0033, TRY_LEAVE, TryCatch #1 {all -> 0x0033, blocks: (B:2:0x0000, B:4:0x0007, B:6:0x000d, B:7:0x0012, B:9:0x0018, B:13:0x002e), top: B:26:0x0000 }] */
                    @Override // android.bluetooth.BluetoothProfile.ServiceListener
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public void onServiceConnected(int r8, android.bluetooth.BluetoothProfile r9) {
                        /*
                            r7 = this;
                            java.util.List r1 = r9.getConnectedDevices()     // Catch: java.lang.Throwable -> L33
                            r6 = 0
                            if (r1 == 0) goto L2e
                            boolean r0 = r1.isEmpty()     // Catch: java.lang.Throwable -> L33
                            if (r0 != 0) goto L2e
                            java.util.Iterator r5 = r1.iterator()     // Catch: java.lang.Throwable -> L33
                            r4 = 0
                        L12:
                            boolean r0 = r5.hasNext()     // Catch: java.lang.Throwable -> L33
                            if (r0 == 0) goto L2c
                            java.lang.Object r3 = r5.next()     // Catch: java.lang.Throwable -> L33
                            android.bluetooth.BluetoothDevice r3 = (android.bluetooth.BluetoothDevice) r3     // Catch: java.lang.Throwable -> L33
                            com.ss.bytertc.audio.device.router.AudioRouteDeviceManager r2 = com.ss.bytertc.audio.device.router.AudioRouteDeviceManager.this     // Catch: java.lang.Throwable -> L33
                            android.content.Context r1 = r2     // Catch: java.lang.Throwable -> L33
                            java.lang.String[] r0 = r3     // Catch: java.lang.Throwable -> L33
                            boolean r0 = r2.isBtDeviceMajorValid(r1, r8, r3, r0)     // Catch: java.lang.Throwable -> L33
                            if (r0 == 0) goto L12
                            r4 = 1
                            goto L12
                        L2c:
                            if (r4 != 0) goto L46
                        L2e:
                            boolean[] r0 = r4     // Catch: java.lang.Throwable -> L33
                            r0[r6] = r6     // Catch: java.lang.Throwable -> L33
                            goto L46
                        L33:
                            r4 = move-exception
                            java.lang.String r3 = "c.s.byt.au.dev.ro.AudioRouteDeviceManager$1"
                            java.lang.String r2 = "onServiceConnected"
                            java.lang.String r1 = "java/lang/Throwable"
                            java.lang.String r0 = "1"
                            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                            java.lang.String r1 = "AudioRouteDeviceManager"
                            java.lang.String r0 = "AudioRouteDeviceManager: BluetoothProfile getConnectedDevices failed."
                            com.bytedance.realx.base.RXLogging.e(r1, r0, r4)
                        L46:
                            java.lang.Object r1 = r5
                            monitor-enter(r1)
                            java.lang.Object r0 = r5     // Catch: java.lang.Throwable -> L50
                            r0.notify()     // Catch: java.lang.Throwable -> L50
                            monitor-exit(r1)     // Catch: java.lang.Throwable -> L50
                            return
                        L50:
                            r0 = move-exception
                            monitor-exit(r1)     // Catch: java.lang.Throwable -> L50
                            throw r0
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.ss.bytertc.audio.device.router.AudioRouteDeviceManager.AnonymousClass1.onServiceConnected(int, android.bluetooth.BluetoothProfile):void");
                    }
                }, i);
                synchronized (obj) {
                    obj.wait(300);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.byt.au.dev.ro.aud2", "hasValidBtDeviceMajor", "java/lang/Throwable", ProfileManager.VERSION);
                RXLogging.e("AudioRouteDeviceManager", "AudioRouteDeviceManager: hasValidBtDeviceMajor failed.", th);
            }
        }
        return zArr[0];
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0164  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int setAudioRoute(int r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 446
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.bytertc.audio.device.router.AudioRouteDeviceManager.setAudioRoute(int, boolean):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void com_ss_bytertc_audio_device_router_AudioRouteDeviceManager__onReceive$___twin___(android.content.Context r13, android.content.Intent r14) {
        /*
            Method dump skipped, instructions count: 920
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.bytertc.audio.device.router.AudioRouteDeviceManager.com_ss_bytertc_audio_device_router_AudioRouteDeviceManager__onReceive$___twin___(android.content.Context, android.content.Intent):void");
    }

    public static void com_ss_bytertc_audio_device_router_AudioRouteDeviceManager_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(AudioRouteDeviceManager audioRouteDeviceManager, Context context, Intent intent) {
        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
        LocationManagerLancet.dealWithLocationEnableChanged(intent);
        com_ss_bytertc_audio_device_router_AudioRouteDeviceManager_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(audioRouteDeviceManager, context, intent);
    }

    public static void com_ss_bytertc_audio_device_router_AudioRouteDeviceManager_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(AudioRouteDeviceManager audioRouteDeviceManager, Context context, Intent intent) {
        if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
            PlayerJatoHelper.onReceiverReceive();
        }
        audioRouteDeviceManager.com_ss_bytertc_audio_device_router_AudioRouteDeviceManager__onReceive$___twin___(context, intent);
    }

    public boolean isBtDeviceMajorValid(Context context, int i, BluetoothDevice bluetoothDevice, String[] strArr) {
        if (context == null || bluetoothDevice == null) {
            return false;
        }
        int i2 = Build.VERSION.SDK_INT;
        int i3 = context.getApplicationInfo().targetSdkVersion;
        if (i2 < 31 || i3 < 31 ? context.checkCallingOrSelfPermission("android.permission.BLUETOOTH") == 0 : context.checkCallingOrSelfPermission("android.permission.BLUETOOTH_CONNECT") == 0) {
            try {
                String strM1017xe5e0f61a = m1017xe5e0f61a(bluetoothDevice);
                BluetoothClass bluetoothClass = bluetoothDevice.getBluetoothClass();
                if (bluetoothClass == null) {
                    return false;
                }
                int majorDeviceClass = bluetoothClass.getMajorDeviceClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strArr[0]);
                sb.append("[device:");
                sb.append(strM1017xe5e0f61a);
                sb.append(", majorClass:");
                sb.append(majorDeviceClass);
                sb.append("] ");
                strArr[0] = StringBuilderCache.release(sb);
                if (i == 1) {
                    if (majorDeviceClass == 1792 || majorDeviceClass == 7936) {
                        return false;
                    }
                    return true;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.byt.au.dev.ro.aud2", "isBtDeviceMajorValid", "java/lang/Throwable", ProfileManager.VERSION);
                RXLogging.e("AudioRouteDeviceManager", "AudioRouteDeviceManager: isBtDeviceMajorValid failed.", th);
            }
        }
        return true;
    }
}
