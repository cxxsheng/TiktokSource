package com.ss.android.vesdk;

import X.C1101260eef;
import X.C1763960vtX;
import X.C1765040vvH;
import X.C1765120vvP;
import X.InterfaceC1765060vvJ;
import Y.ACallableS128S0200000_35;
import android.os.Build;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttve.audio.TEDubWriter;
import com.ss.android.ttve.nativePort.TEVideoUtils;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.vesdk.runtime.VERuntime;
import java.io.File;
import org.json.JSONException;

/* loaded from: classes30.dex */
public class VEAudioRecorder implements ByteXGenericLifecycleObserver {
    public VEAudioEncodeSettings mAudioEncodeSettings;
    public C1765040vvH mAudioRecorder;
    public long mCurrentTime;
    public VERuntime mRuntime;
    public String mWavFilePath;
    public boolean mbRecording;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            destory();
        }
    }

    public long getCurrentTime() {
        return this.mCurrentTime;
    }

    public long stopRecord() {
        return stopRecord(null);
    }

    public VEAudioRecorder() {
        this.mRuntime = VERuntime.getInstance();
        this.mAudioRecorder = new C1765040vvH(new TEDubWriter());
    }

    public String getWavFilePath() {
        if (!this.mbRecording) {
            return this.mWavFilePath;
        }
        throw new VEException(-105, "audio is recording");
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void destory() {
        boolean z;
        if (Build.VERSION.SDK_INT < 31) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEAudioRecorder destory in. mbRecording = ");
        sb.append(this.mbRecording);
        sb.append(", releaseAudioRecoder = ");
        sb.append(z);
        C1765120vvP.LJI("VEAudioRecorder", StringBuilderCache.release(sb));
        C1765040vvH c1765040vvH = this.mAudioRecorder;
        synchronized (c1765040vvH) {
            c1765040vvH.LIZJ(c1765040vvH.f);
        }
    }

    public String toAAC() {
        C1101260eef resManager = this.mRuntime.getResManager();
        resManager.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(resManager.LIZ());
        sb.append(File.separator);
        sb.append(System.currentTimeMillis());
        sb.append("_");
        sb.append("record");
        sb.append(".aac");
        return StringBuilderCache.release(sb);
    }

    public void setRecorderListener(InterfaceC1765060vvJ interfaceC1765060vvJ) {
        this.mAudioRecorder.d = interfaceC1765060vvJ;
    }

    public VEAudioRecorder(LifecycleOwner lifecycleOwner) {
        this();
        lifecycleOwner.getLifecycle().addObserver(this);
    }

    public void destory(Cert cert) {
        boolean z;
        if (Build.VERSION.SDK_INT < 31) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEAudioRecorder destory in. mbRecording = ");
        sb.append(this.mbRecording);
        sb.append(", releaseAudioRecoder = ");
        sb.append(z);
        C1765120vvP.LJI("VEAudioRecorder", StringBuilderCache.release(sb));
        this.mAudioRecorder.LIZJ(cert);
    }

    public long stopRecord(Cert cert) throws JSONException {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEAudioRecorder stopRecord in. mbRecording = ");
        sb.append(this.mbRecording);
        C1765120vvP.LJI("VEAudioRecorder", StringBuilderCache.release(sb));
        if (!this.mbRecording) {
            return -105L;
        }
        C1765040vvH c1765040vvH = this.mAudioRecorder;
        TEDubWriter tEDubWriter = (TEDubWriter) c1765040vvH.a;
        if (tEDubWriter != null) {
            this.mCurrentTime = tEDubWriter.LIZIZ;
        }
        synchronized (c1765040vvH) {
            VEAudioCapture vEAudioCapture = c1765040vvH.b;
            if (vEAudioCapture == null) {
                C1765120vvP.LJI("TEBufferedAudioCaptureRecorder", "call stopRecording()  audioCpature is null");
            } else {
                c1765040vvH.f = cert;
                if (Build.VERSION.SDK_INT >= 31) {
                    vEAudioCapture.stop();
                    c1765040vvH.b.release(c1765040vvH.f);
                    c1765040vvH.b = null;
                } else {
                    if (c1765040vvH.LIZIZ("stopRecording", new ACallableS128S0200000_35(cert, c1765040vvH, 13)) != 0) {
                        z = false;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("call stopRecording() retValue:");
                    sb2.append(z);
                    C1765120vvP.LJI("TEBufferedAudioCaptureRecorder", StringBuilderCache.release(sb2));
                }
                z = true;
                StringBuilder sb22 = StringBuilderCache.get();
                sb22.append("call stopRecording() retValue:");
                sb22.append(z);
                C1765120vvP.LJI("TEBufferedAudioCaptureRecorder", StringBuilderCache.release(sb22));
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("Stop record ,current time is ");
        sb3.append(this.mCurrentTime);
        C1765120vvP.LJI("VEAudioRecorder", StringBuilderCache.release(sb3));
        this.mbRecording = false;
        C1763960vtX.LIZJ("iesve_veaudiorecorder_audio_record", 1, null);
        return this.mCurrentTime;
    }

    public int init(VEAudioEncodeSettings vEAudioEncodeSettings, int i) {
        return init(null, vEAudioEncodeSettings, i);
    }

    public int delete(int i, int i2) throws JSONException {
        if (i >= i2 || i < 0) {
            return -100;
        }
        C1763960vtX.LIZJ("iesve_veaudiorecorder_audio_delete", 1, null);
        return TEVideoUtils.clearWavSeg(this.mWavFilePath, i, i2);
    }

    public int init(String str, VEAudioEncodeSettings vEAudioEncodeSettings) {
        this.mAudioEncodeSettings = vEAudioEncodeSettings;
        this.mbRecording = false;
        this.mWavFilePath = str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEAudioRecorder init in. mWavFilePath = ");
        sb.append(this.mWavFilePath);
        C1765120vvP.LJI("VEAudioRecorder", StringBuilderCache.release(sb));
        this.mAudioRecorder.LIZ();
        return 0;
    }

    public int startRecord(float f, int i, int i2) {
        return startRecord(f, i, i2, null);
    }

    public int init(String str, VEAudioEncodeSettings vEAudioEncodeSettings, int i) {
        this.mAudioEncodeSettings = vEAudioEncodeSettings;
        this.mbRecording = false;
        if (TextUtils.isEmpty(str)) {
            C1765120vvP.LJI("VEAudioRecorder", "Empty directory use default path");
            C1101260eef resManager = this.mRuntime.getResManager();
            resManager.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(resManager.LIZ());
            sb.append(File.separator);
            sb.append(System.currentTimeMillis());
            sb.append("_");
            sb.append("record");
            sb.append(".wav");
            this.mWavFilePath = StringBuilderCache.release(sb);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Use wav save path ");
            sb2.append(str);
            C1765120vvP.LJI("VEAudioRecorder", StringBuilderCache.release(sb2));
            this.mWavFilePath = str;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("VEAudioRecorder init in. mWavFilePath = ");
        sb3.append(this.mWavFilePath);
        C1765120vvP.LJI("VEAudioRecorder", StringBuilderCache.release(sb3));
        this.mAudioRecorder.LIZ();
        if (i > 0) {
            String str2 = this.mWavFilePath;
            C1765040vvH c1765040vvH = this.mAudioRecorder;
            c1765040vvH.getClass();
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("call getSampleRateInHz():");
            sb4.append(c1765040vvH.e);
            C1765120vvP.LJI("TEBufferedAudioCaptureRecorder", StringBuilderCache.release(sb4));
            TEVideoUtils.generateMuteWav(str2, c1765040vvH.e, 2, i);
        }
        return 0;
    }

    public int startRecord(float f, int i, int i2, Cert cert) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEAudioRecorder startRecord in. mbRecording = ");
        sb.append(this.mbRecording);
        C1765120vvP.LJI("VEAudioRecorder", StringBuilderCache.release(sb));
        if (this.mbRecording) {
            return -105;
        }
        C1765040vvH c1765040vvH = this.mAudioRecorder;
        String str = this.mWavFilePath;
        double d = f;
        synchronized (c1765040vvH) {
            if (Build.VERSION.SDK_INT < 31 || c1765040vvH.LIZ() == 0) {
                if (c1765040vvH.b == null) {
                    C1765120vvP.LJI("TEBufferedAudioCaptureRecorder", "call startRecording()  audioCpature is null");
                } else {
                    c1765040vvH.g = str;
                    c1765040vvH.h = d;
                    c1765040vvH.i = i;
                    c1765040vvH.j = i2;
                    c1765040vvH.f = cert;
                    int iLIZIZ = c1765040vvH.LIZIZ("startRecording()", new ACallableS128S0200000_35(cert, c1765040vvH, 12));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("call startRecording  path:");
                    sb2.append(str);
                    sb2.append(" speed:");
                    sb2.append(d);
                    sb2.append(" startMs:");
                    sb2.append(i);
                    sb2.append(" durationMs:");
                    sb2.append(i2);
                    sb2.append(" retValue:");
                    sb2.append(iLIZIZ);
                    C1765120vvP.LJI("TEBufferedAudioCaptureRecorder", StringBuilderCache.release(sb2));
                }
            }
        }
        this.mbRecording = true;
        return 0;
    }
}
