package com.ss.bytertc.audio.device.router.device;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.realx.base.RXLogging;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes43.dex */
public class AudioDevicePlayoutLatency {
    public AudioTrack mAudioTrack;
    public int performanceMode = 2;
    public int playoutChannel = 4;

    public AudioDevicePlayoutLatency() {
        RXLogging.e("AudioDevicePlayoutLatency", "AudioDevicePlayoutLatency Created");
    }

    public int getPlayoutLatency(int i, int i2, int i3) throws NoSuchMethodException, SecurityException {
        if (i != 8000 && i != 16000 && i != 32000 && i != 44100 && i != 48000) {
            return 0;
        }
        if (i3 == 1 || i3 != 3) {
            this.performanceMode = 1;
        } else {
            this.performanceMode = 2;
        }
        if (i2 == 1 || i2 != 2) {
            this.playoutChannel = 4;
        } else {
            this.playoutChannel = 12;
        }
        int iCeil = ((int) Math.ceil(i / 200.0d)) * 2 * i2;
        if (iCeil <= 0) {
            return 0;
        }
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                this.mAudioTrack = new AudioTrack.Builder().setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(2).setLegacyStreamType(3).build()).setAudioFormat(new AudioFormat.Builder().setEncoding(2).setSampleRate(i).setChannelMask(this.playoutChannel).build()).setTransferMode(1).setBufferSizeInBytes(iCeil).setPerformanceMode(this.performanceMode).build();
            } else {
                this.mAudioTrack = new AudioTrack(3, i, this.playoutChannel, 2, iCeil, 1);
            }
            AudioTrack audioTrack = this.mAudioTrack;
            if (audioTrack == null) {
                return 0;
            }
            try {
                Method declaredMethod = audioTrack.getClass().getDeclaredMethod("getLatency", new Class[0]);
                declaredMethod.setAccessible(true);
                try {
                    int iMax = Math.max(((Integer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, this.mAudioTrack, new Object[0])).intValue(), 0);
                    this.mAudioTrack.release();
                    return iMax;
                } catch (IllegalAccessException e) {
                    CatcherTrace.reportThrowable(e, "c.s.byt.au.dev.ro.dev.AudioDevicePlayoutLatency", "getPlayoutLatency", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                    this.mAudioTrack.release();
                    return 0;
                } catch (InvocationTargetException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.byt.au.dev.ro.dev.AudioDevicePlayoutLatency", "getPlayoutLatency", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
                    this.mAudioTrack.release();
                    return 0;
                }
            } catch (NoSuchMethodException e3) {
                CatcherTrace.reportThrowable(e3, "c.s.byt.au.dev.ro.dev.AudioDevicePlayoutLatency", "getPlayoutLatency", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
                this.mAudioTrack.release();
                return 0;
            }
        } catch (Exception e4) {
            CatcherTrace.reportThrowable(e4, "c.s.byt.au.dev.ro.dev.AudioDevicePlayoutLatency", "getPlayoutLatency", "java/lang/Exception", ProfileManager.VERSION);
            return 0;
        }
    }
}
