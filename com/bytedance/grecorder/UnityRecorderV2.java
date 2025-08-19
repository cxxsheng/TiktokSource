package com.bytedance.grecorder;

import X.C1784370wQS;
import X.C1784450wQa;
import X.C1799610wp2;
import X.C1799640wp5;
import X.C1799730wpE;
import X.InterfaceC1784410wQW;
import X.InterfaceC1784420wQX;
import X.InterfaceC1799710wpC;
import X.InterfaceC1799910wpW;
import X.InterfaceC1800160wpv;
import X.RunnableC1784320wQN;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.grecorder.adapter.unity.UnityRecorderAdapter;
import com.bytedance.grecorder.base.GRecorderSDK;
import com.bytedance.grecorder.base.api.IAudioSource;
import com.bytedance.grecorder.base.api.IEncoder;
import com.bytedance.grecorder.base.api.IRecorder;
import com.bytedance.grecorder.base.api.IRecorderListener;
import com.bytedance.grecorder.base.codec.VideoConfig;
import com.bytedance.grecorder.base.log.RecorderLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;

/* loaded from: classes30.dex */
public final class UnityRecorderV2 implements InterfaceC1784410wQW, InterfaceC1784420wQX, IRecorder, InterfaceC1800160wpv {
    public static volatile UnityRecorderV2 LJIIIZ;
    public InterfaceC1799710wpC LIZ;
    public C1784370wQS LIZIZ;
    public RecorderStatus LIZJ;
    public final TransmitHandler LIZLLL;
    public C1799640wp5 LJ;
    public IAudioSource LJFF;
    public String LJI;
    public IRecorderListener LJII;
    public IEncoder LJIIIIZZ;

    public UnityRecorderV2() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "UnityRecorderV2_<init>_mHandler");
        this.LIZLLL = transmitHandler;
        this.LIZJ = RecorderStatus.STOPPED;
    }

    public final void LIZLLL() {
        try {
            RecorderLog.LIZ("UnityRecorderV2", "stop() called, mRecorderStatus = " + this.LIZJ);
            if (this.LIZJ.isStarted()) {
                this.LIZJ = RecorderStatus.STOPPING;
                try {
                    IAudioSource iAudioSource = this.LJFF;
                    if (iAudioSource != null) {
                        iAudioSource.stop();
                    }
                    if (this.LIZIZ != null) {
                        if (RecorderLog.LIZJ()) {
                            RecorderLog.LIZ("UnityRecorderV2", "#stop");
                        }
                        this.LIZIZ.LIZJ();
                    }
                    C1799610wp2.onStopEvent(0, null, this.LJI, "unity");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.gre3.UnityRecorderV2", "sto", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    C1799610wp2.onStopEvent(1, e.getMessage(), this.LJI, "unity");
                    RecorderLog.LJFF("UnityRecorderV2", e);
                }
                InterfaceC1799710wpC interfaceC1799710wpC = this.LIZ;
                if (interfaceC1799710wpC != null) {
                    interfaceC1799710wpC.stop();
                }
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.gre3.UnityRecorderV2", "sto", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            C1799610wp2.onStopEvent(1, e2.getMessage(), this.LJI, "unity");
            RecorderLog.LJFF("UnityRecorderV2", e2);
            this.LIZJ = RecorderStatus.STOPPED;
            C1799640wp5 c1799640wp5 = this.LJ;
            if (c1799640wp5 != null) {
                c1799640wp5.onError(999, e2.getMessage());
            }
        }
    }

    public final void LIZJ() {
        int i;
        if (!GRecorderSDK.isSupportRecord()) {
            LIZIZ(100, "startRecord: not support record!");
            C1799610wp2.onUnityStartEvent(1, "less_6.0", null, this.LJI);
            return;
        }
        boolean zIsSupportAudio = UnityRecorderAdapter.isSupportAudio();
        ArrayList arrayList = new ArrayList();
        IEncoder iEncoder = this.LJIIIIZZ;
        if (iEncoder != null) {
            arrayList.add(iEncoder);
        }
        if (arrayList.size() > 0) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((IEncoder) it.next()).LIZJ(zIsSupportAudio);
            }
        }
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start() called, mRecorderStatus = ");
            sb.append(this.LIZJ);
            RecorderLog.LIZ("UnityRecorderV2", StringBuilderCache.release(sb));
            if (this.LIZIZ == null) {
                LIZIZ(2500, "start mGlRecorderCore is null.");
                return;
            }
            if (this.LIZJ.isStopped()) {
                IEncoder iEncoder2 = this.LJIIIIZZ;
                if (iEncoder2 == null) {
                    RecorderLog.LJFF("UnityRecorderV2", new IllegalStateException("Encoder must not be null!"));
                    LIZIZ(2600, "Call Recorder#setEncoder first, Encoder must not be null!");
                    return;
                }
                this.LIZJ = RecorderStatus.STARTED;
                InterfaceC1799710wpC interfaceC1799710wpC = this.LIZ;
                if (interfaceC1799710wpC != null) {
                    interfaceC1799710wpC.start();
                }
                VideoConfig videoConfig = iEncoder2.getVideoConfig();
                if (videoConfig == null) {
                    videoConfig = VideoConfig.createVideoConfig(GRecorderSDK.LIZ, 2);
                }
                IAudioSource iAudioSource = this.LJFF;
                if (iAudioSource != null) {
                    iAudioSource.LIZ(this.LJI);
                    this.LJFF.start();
                }
                C1784370wQS c1784370wQS = this.LIZIZ;
                long jNanoTime = System.nanoTime();
                c1784370wQS.LIZIZ.getClass();
                RunnableC1784320wQN.A = jNanoTime;
                RunnableC1784320wQN.C = 0L;
                RunnableC1784320wQN.B = 0L;
                this.LIZIZ.LIZ(videoConfig.LIZ, videoConfig.LIZIZ, videoConfig.LIZLLL, videoConfig.LJI);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("UnityRecorderV2.start = width:");
                sb2.append(videoConfig.LIZ);
                sb2.append(", height:");
                sb2.append(videoConfig.LIZIZ);
                RecorderLog.LJI("UnityRecorderV2", StringBuilderCache.release(sb2));
                if (iEncoder2 instanceof InterfaceC1799910wpW) {
                    ((InterfaceC1799910wpW) iEncoder2).LJIIIIZZ(this);
                } else {
                    this.LIZIZ.LIZIZ(null);
                }
                this.LJI = UUID.randomUUID().toString();
                C1784450wQa c1784450wQaLIZ = C1784450wQa.LIZ();
                String str = this.LJI;
                ((ConcurrentHashMap) c1784450wQaLIZ.LIZ).clear();
                ((ConcurrentHashMap) c1784450wQaLIZ.LIZIZ).clear();
                ((ConcurrentHashMap) c1784450wQaLIZ.LIZJ).clear();
                c1784450wQaLIZ.LIZLLL = str;
                if (RecorderLog.LIZJ()) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("Recorder create TrackId:");
                    sb3.append(this.LJI);
                    RecorderLog.LIZ("UnityRecorderV2", StringBuilderCache.release(sb3));
                }
                iEncoder2.LIZ(this.LJI);
                iEncoder2.start();
                C1799610wp2.onStartEvent(0, null, this.LJI, "unity");
                C1799610wp2.onUnityStartEvent(0, "ok", null, this.LJI);
                return;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("Start with error status:");
            sb4.append(this.LIZJ);
            String strRelease = StringBuilderCache.release(sb4);
            if (this.LIZJ.isStarted()) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(strRelease);
                sb5.append(", Already has start");
                strRelease = StringBuilderCache.release(sb5);
                i = 3;
            } else if (this.LIZJ.isStopping()) {
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append(strRelease);
                sb6.append(", stopping, please wait for it !");
                strRelease = StringBuilderCache.release(sb6);
                i = 8;
            } else {
                i = 999;
            }
            C1799610wp2.onUnityStartEvent(i, "other", strRelease, this.LJI);
            LIZIZ(i, strRelease);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.gre3.UnityRecorderV2", "st", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            RecorderLog.LJFF("UnityRecorderV2", e);
            this.LIZJ = RecorderStatus.STOPPED;
            C1799610wp2.onStartEvent(1, e.getMessage(), this.LJI, "unity");
            C1799610wp2.onUnityStartEvent(1, BgAudioManagerClient.API_CALLBACK_EXCEPTION, e.getMessage(), this.LJI);
            InterfaceC1799710wpC interfaceC1799710wpC2 = this.LIZ;
            if (interfaceC1799710wpC2 != null) {
                interfaceC1799710wpC2.stop();
            }
            IAudioSource iAudioSource2 = this.LJFF;
            if (iAudioSource2 != null) {
                iAudioSource2.stop();
            }
            LIZIZ(999, e.getMessage());
        }
    }

    public IRecorder removeEncoder(IEncoder iEncoder) {
        if (iEncoder == this.LJIIIIZZ) {
            this.LJIIIIZZ = null;
        }
        return this;
    }

    public IRecorder setEncoder(IEncoder iEncoder) {
        RecorderLog.LJ("UnityRecorderV2", "#addEncoder");
        this.LJIIIIZZ = iEncoder;
        return this;
    }

    public IRecorder withAudio(IAudioSource iAudioSource) {
        RecorderLog.LJ("UnityRecorderV2", "#withAudio");
        this.LJFF = iAudioSource;
        return this;
    }

    public void setRecorderListener(IRecorderListener iRecorderListener) {
        RecorderLog.LJ("UnityRecorderV2", "#setRecorderListener");
        this.LJII = iRecorderListener;
        this.LIZIZ.LJ = new C1799730wpE(this, iRecorderListener);
    }

    public final void LIZIZ(int i, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onError with code: ");
        sb.append(i);
        sb.append(", msg:");
        sb.append(str);
        RecorderLog.LIZIZ("UnityRecorderV2", StringBuilderCache.release(sb));
        IRecorderListener iRecorderListener = this.LJII;
        if (iRecorderListener != null) {
            iRecorderListener.onError(i, str);
        }
    }

    public final void LIZ(int i, long j, byte[] bArr, int i2) throws JSONException {
        IEncoder iEncoder = this.LJIIIIZZ;
        if (iEncoder == null) {
            RecorderLog.LIZIZ("UnityRecorderV2", "encode list empty.");
            C1784450wQa.LIZ().LIZLLL(0, 12100, j / 1000);
        } else {
            iEncoder.LIZIZ(j);
        }
    }
}
