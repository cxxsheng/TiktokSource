package com.ss.bytertc.base.media.camera;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.camera2.CameraManager;
import android.hardware.usb.UsbDevice;
import android.os.Handler;
import android.os.HandlerThread;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.realx.base.ContextUtils;
import com.bytedance.realx.base.RXLogging;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;

/* loaded from: classes3.dex */
public class VideoDeviceMonitorAndroid {
    public Handler mCameraAvailabilityHandler;
    public HandlerThread mCameraAvailabilityThread;
    public long mNativeHandle;
    public final BroadcastReceiver mUsbReceiver = new BroadcastReceiver() { // from class: com.ss.bytertc.base.media.camera.VideoDeviceMonitorAndroid.1
        public AsyncContext _async_context;

        public void com_ss_bytertc_base_media_camera_VideoDeviceMonitorAndroid$1_fork_by_transmit_onReceive(Context context, Intent intent) {
            com_ss_bytertc_base_media_camera_VideoDeviceMonitorAndroid$1_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(this, context, intent);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                com_ss_bytertc_base_media_camera_VideoDeviceMonitorAndroid$1_fork_by_transmit_onReceive(context, intent);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        public void com_ss_bytertc_base_media_camera_VideoDeviceMonitorAndroid$1__onReceive$___twin___(Context context, Intent intent) {
            String action = intent.getAction();
            UsbDevice usbDevice = (UsbDevice) intent.getParcelableExtra("device");
            if ("android.hardware.usb.action.USB_DEVICE_ATTACHED".equals(action)) {
                VideoDeviceMonitorAndroid.this.processorAttached(usbDevice);
            } else {
                if (!"android.hardware.usb.action.USB_DEVICE_DETACHED".equals(action)) {
                    return;
                }
                VideoDeviceMonitorAndroid.this.processorDetached(usbDevice);
            }
        }

        public static void com_ss_bytertc_base_media_camera_VideoDeviceMonitorAndroid$1_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(AnonymousClass1 anonymousClass1, Context context, Intent intent) {
            AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
            LocationManagerLancet.dealWithLocationEnableChanged(intent);
            com_ss_bytertc_base_media_camera_VideoDeviceMonitorAndroid$1_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(anonymousClass1, context, intent);
        }

        public static void com_ss_bytertc_base_media_camera_VideoDeviceMonitorAndroid$1_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(AnonymousClass1 anonymousClass1, Context context, Intent intent) {
            if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                PlayerJatoHelper.onReceiverReceive();
            }
            anonymousClass1.com_ss_bytertc_base_media_camera_VideoDeviceMonitorAndroid$1__onReceive$___twin___(context, intent);
        }
    };
    public final Context mContext = ContextUtils.getApplicationContext();
    public CameraManager.AvailabilityCallback mAvailabilityCallback = new CameraManager.AvailabilityCallback() { // from class: com.ss.bytertc.base.media.camera.VideoDeviceMonitorAndroid.2
        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public void onCameraAccessPrioritiesChanged() {
            super.onCameraAccessPrioritiesChanged();
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public void onCameraAvailable(String str) {
            super.onCameraAvailable(str);
            VideoDeviceMonitorAndroid.this.safeNativeOnCameraAvailabilityChanged(str, true);
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public void onCameraUnavailable(String str) {
            super.onCameraUnavailable(str);
            VideoDeviceMonitorAndroid.this.safeNativeOnCameraAvailabilityChanged(str, false);
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public void onPhysicalCameraAvailable(String str, String str2) {
            super.onPhysicalCameraAvailable(str, str2);
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public void onPhysicalCameraUnavailable(String str, String str2) {
            super.onPhysicalCameraUnavailable(str, str2);
        }
    };

    public static native void nativeOnCameraAvailabilityChanged(long j, String str, boolean z);

    public static native void nativeOnUsbCameraChanged(long j, boolean z);

    public void uninit() {
        synchronized (this) {
            this.mNativeHandle = 0L;
        }
    }

    public void start() {
        RXLogging.w("VideoDeviceMonitorAndroid", "registerUsbAction");
        if (this.mUsbReceiver != null && this.mContext != null) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.hardware.usb.action.USB_DEVICE_ATTACHED");
            intentFilter.addAction("android.hardware.usb.action.USB_DEVICE_DETACHED");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(this.mContext, this.mUsbReceiver, intentFilter);
            CameraManager cameraManager = (CameraManager) this.mContext.getSystemService("camera");
            try {
                if (this.mAvailabilityCallback != null) {
                    RXLogging.w("VideoDeviceMonitorAndroid", "registerAvailabilityCallback");
                    PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("CameraAvailabilityThread");
                    this.mCameraAvailabilityThread = pthreadHandlerThreadV2;
                    ThreadMethodProxy.start(pthreadHandlerThreadV2);
                    TransmitHandler transmitHandler = new TransmitHandler(this.mCameraAvailabilityThread.getLooper());
                    QmiHandler.setName2(transmitHandler, "VideoDeviceMonitorAndroid_start_mCameraAvailabilityHandler");
                    TransmitHandler transmitHandler2 = transmitHandler;
                    this.mCameraAvailabilityHandler = transmitHandler2;
                    cameraManager.registerAvailabilityCallback(this.mAvailabilityCallback, transmitHandler2);
                    return;
                }
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.byt.ba.med.cam1.VideoDeviceMonitorAndroid", "st", "java/lang/Exception", ProfileManager.VERSION);
                RXLogging.w("VideoDeviceMonitorAndroid", "registerAvailabilityCallback fail");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return;
            }
        }
        RXLogging.w("VideoDeviceMonitorAndroid", "registerUsbAction fail");
    }

    public void stop() {
        Context context;
        RXLogging.w("VideoDeviceMonitorAndroid", "unregisterUsbAction");
        BroadcastReceiver broadcastReceiver = this.mUsbReceiver;
        if (broadcastReceiver != null && (context = this.mContext) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(context, broadcastReceiver);
            CameraManager cameraManager = (CameraManager) this.mContext.getSystemService("camera");
            try {
                if (this.mAvailabilityCallback != null) {
                    RXLogging.w("VideoDeviceMonitorAndroid", "unregisterAvailabilityCallback");
                    cameraManager.unregisterAvailabilityCallback(this.mAvailabilityCallback);
                }
                HandlerThread handlerThread = this.mCameraAvailabilityThread;
                if (handlerThread != null) {
                    handlerThread.quit();
                    this.mCameraAvailabilityThread = null;
                }
                if (this.mCameraAvailabilityHandler != null) {
                    this.mCameraAvailabilityHandler = null;
                    return;
                }
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.byt.ba.med.cam1.VideoDeviceMonitorAndroid", "sto", "java/lang/Exception", ProfileManager.VERSION);
                RXLogging.w("VideoDeviceMonitorAndroid", "unregisterAvailabilityCallback fail");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return;
            }
        }
        RXLogging.w("VideoDeviceMonitorAndroid", "unregisterUsbAction fail");
    }

    public VideoDeviceMonitorAndroid(long j) {
        this.mNativeHandle = j;
    }

    private void safeNativeOnUsbCameraChanged(boolean z) {
        synchronized (this) {
            long j = this.mNativeHandle;
            if (j != 0) {
                nativeOnUsbCameraChanged(j, z);
            }
        }
    }

    public void processorAttached(UsbDevice usbDevice) {
        if (!isUsbCamera(usbDevice).booleanValue()) {
            RXLogging.w("VideoDeviceMonitorAndroid", "processorAttached, is not Usb camera");
        } else {
            safeNativeOnUsbCameraChanged(true);
        }
    }

    public void processorDetached(UsbDevice usbDevice) {
        if (!isUsbCamera(usbDevice).booleanValue()) {
            RXLogging.w("VideoDeviceMonitorAndroid", "processorDetached, is not Usb camera");
        } else {
            safeNativeOnUsbCameraChanged(false);
        }
    }

    private Boolean isUsbCamera(UsbDevice usbDevice) {
        RXLogging.w("VideoDeviceMonitorAndroid", "isUsbCamera");
        Boolean bool = Boolean.FALSE;
        if (usbDevice.getDeviceClass() == 14) {
            bool = Boolean.TRUE;
        } else if (usbDevice.getDeviceClass() == 239) {
            int i = 0;
            while (true) {
                if (i >= usbDevice.getInterfaceCount()) {
                    break;
                }
                if (usbDevice.getInterface(i).getInterfaceClass() == 14) {
                    bool = Boolean.TRUE;
                    break;
                }
                i++;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DeviceClass: ");
        sb.append(usbDevice.getDeviceClass());
        sb.append(" result: ");
        sb.append(bool);
        RXLogging.w("VideoDeviceMonitorAndroid", StringBuilderCache.release(sb));
        return bool;
    }

    public void safeNativeOnCameraAvailabilityChanged(String str, boolean z) {
        synchronized (this) {
            long j = this.mNativeHandle;
            if (j != 0) {
                nativeOnCameraAvailabilityChanged(j, str, z);
            }
        }
    }
}
