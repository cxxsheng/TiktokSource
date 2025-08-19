package com.ss.bytertc.audio.device.webrtc;

import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.realx.base.ContextUtils;
import com.bytedance.realx.base.RXLogging;
import com.ss.bytertc.audio.device.base.ManufacturerChecker;
import com.ss.bytertc.audio.device.hwearback.HardwareEarbackPackageChecker;
import com.ss.bytertc.audio.device.hwearback.HnEarback;
import com.ss.bytertc.audio.device.hwearback.HwEarback;
import com.ss.bytertc.audio.device.hwearback.IHardWareEarback;
import com.ss.bytertc.audio.device.hwearback.VivoEarback;
import com.ss.bytertc.audio.device.hwearback.XMEarback;
import com.ss.bytertc.audio.device.hwearback.ovm.OVMEarback;

/* loaded from: classes43.dex */
public class WebRtcAudioEarBack {
    public WebRtcAudioManager audioManager;
    public IHardWareEarback hardWareEarback;
    public int curVolume = -1;
    public int curEffect = -1;
    public int curEq = -1;

    public void ByteAudioEarBackRelease() {
        IHardWareEarback iHardWareEarback = this.hardWareEarback;
        if (iHardWareEarback != null) {
            iHardWareEarback.release();
            onHardwareEarbackReleased(true);
        }
    }

    private IHardWareEarback createHWEarback() {
        if (HardwareEarbackPackageChecker.isHnEarbackPackageSupported()) {
            return new HnEarback(this);
        }
        if (HardwareEarbackPackageChecker.isHwEarbackPackageSupported()) {
            return new HwEarback(this);
        }
        return null;
    }

    public int ByteAudioEarBackGetLatency() {
        int latency = -1;
        try {
            IHardWareEarback iHardWareEarback = this.hardWareEarback;
            if (iHardWareEarback != null) {
                latency = iHardWareEarback.getLatency();
                return latency;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.byt.au.dev.web23.WebRtcAudioEarBack", "ByteAudioEarBackGetLatency", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            RXLogging.e("WebRtcAudioEarBack", "HW hardware earmonitor get latency is not support", th);
        }
        return latency;
    }

    public boolean ByteAudioEarBackSupport() {
        boolean zIsSupport = false;
        try {
            IHardWareEarback iHardWareEarback = this.hardWareEarback;
            if (iHardWareEarback != null) {
                zIsSupport = iHardWareEarback.isSupport();
                return zIsSupport;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.byt.au.dev.web23.WebRtcAudioEarBack", "ByteAudioEarBackSupport", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            RXLogging.e("WebRtcAudioEarBack", "HW hardware earmonitor get earback is not support", th);
        }
        return zIsSupport;
    }

    public void ByteAudioEarBackInit() {
        if (this.hardWareEarback == null) {
            ManufacturerChecker.Type manufacturerType = ManufacturerChecker.getManufacturerType(Build.BRAND);
            if (manufacturerType == ManufacturerChecker.Type.HW || manufacturerType == ManufacturerChecker.Type.HR) {
                this.hardWareEarback = createHWEarback();
            }
            if (Build.VERSION.SDK_INT >= 33 && (manufacturerType == ManufacturerChecker.Type.OP || manufacturerType == ManufacturerChecker.Type.XM || manufacturerType == ManufacturerChecker.Type.RM)) {
                this.hardWareEarback = new OVMEarback(ContextUtils.getApplicationContext(), this);
            } else if (manufacturerType == ManufacturerChecker.Type.VO) {
                this.hardWareEarback = new VivoEarback(this);
            } else if (manufacturerType == ManufacturerChecker.Type.XM) {
                this.hardWareEarback = new XMEarback(this);
            }
        }
        IHardWareEarback iHardWareEarback = this.hardWareEarback;
        if (iHardWareEarback != null) {
            iHardWareEarback.init();
        } else {
            onHardwareEarbackSupported(false);
        }
    }

    public void notifyEarbackRecordStateChanged(boolean z) {
        IHardWareEarback iHardWareEarback = this.hardWareEarback;
        if (iHardWareEarback != null) {
            iHardWareEarback.notifyEarbackRecordStateChanged(z);
        }
    }

    public void onHardwareEarbackReleased(boolean z) {
        WebRtcAudioManager webRtcAudioManager = this.audioManager;
        if (webRtcAudioManager != null) {
            webRtcAudioManager.onHardwareEarbackReleased(z);
        }
    }

    public void onHardwareEarbackSupported(boolean z) {
        WebRtcAudioManager webRtcAudioManager = this.audioManager;
        if (webRtcAudioManager != null) {
            webRtcAudioManager.onHardwareEarbackSupported(z);
        }
    }

    public WebRtcAudioEarBack(WebRtcAudioManager webRtcAudioManager) {
        this.audioManager = webRtcAudioManager;
    }

    public void onHardwareEarbackSupportParamsGet(String str) {
        WebRtcAudioManager webRtcAudioManager = this.audioManager;
        if (webRtcAudioManager != null) {
            if (str == null) {
                str = "";
            }
            webRtcAudioManager.onHardwareEarbackSupportParamsGet(str);
        }
    }

    public void ByteAudioEarBackEffect(int i) {
        try {
            this.curEffect = i;
            IHardWareEarback iHardWareEarback = this.hardWareEarback;
            if (iHardWareEarback != null) {
                iHardWareEarback.setEffect(i);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.byt.au.dev.web23.WebRtcAudioEarBack", "ByteAudioEarBackEffect", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            RXLogging.e("WebRtcAudioEarBack", "HW hardware earmonitor set effect is not support", th);
        }
    }

    public void ByteAudioEarBackEqualizer(int i) {
        try {
            this.curEq = i;
            IHardWareEarback iHardWareEarback = this.hardWareEarback;
            if (iHardWareEarback != null) {
                iHardWareEarback.setEqualizer(i);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.byt.au.dev.web23.WebRtcAudioEarBack", "ByteAudioEarBackEqualizer", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            RXLogging.e("WebRtcAudioEarBack", "HW hardware earmonitor set eq is not support", th);
        }
    }

    public int ByteAudioEarBackSetVolume(int i) {
        int volume = -1;
        try {
            this.curVolume = i;
            IHardWareEarback iHardWareEarback = this.hardWareEarback;
            if (iHardWareEarback != null) {
                volume = iHardWareEarback.setVolume(i);
                return volume;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.byt.au.dev.web23.WebRtcAudioEarBack", "ByteAudioEarBackSetVolume", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            RXLogging.e("WebRtcAudioEarBack", "HW hardware earmonitor set volume is not support", th);
        }
        return volume;
    }

    public int ByteAudioEarBackEnable(boolean z) {
        int iOpen;
        IHardWareEarback iHardWareEarback;
        try {
            iHardWareEarback = this.hardWareEarback;
        } catch (Throwable th) {
            th = th;
            iOpen = -1;
        }
        if (iHardWareEarback == null) {
            return -1;
        }
        if (z) {
            iOpen = iHardWareEarback.open();
            try {
                int i = this.curVolume;
                if (i != -1) {
                    ByteAudioEarBackSetVolume(i);
                }
                int i2 = this.curEq;
                if (i2 != -1) {
                    ByteAudioEarBackEqualizer(i2);
                }
                int i3 = this.curEffect;
                if (i3 != -1) {
                    ByteAudioEarBackEffect(i3);
                    return iOpen;
                }
            } catch (Throwable th2) {
                th = th2;
                CatcherTrace.reportThrowable(th, "c.s.byt.au.dev.web23.WebRtcAudioEarBack", "ByteAudioEarBackEnable", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                RXLogging.e("WebRtcAudioEarBack", "HW hardware earmonitor enable earback is not support", th);
                return iOpen;
            }
            return iOpen;
        }
        return iHardWareEarback.close();
    }
}
