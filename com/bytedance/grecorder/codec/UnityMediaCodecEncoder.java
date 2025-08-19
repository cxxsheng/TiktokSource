package com.bytedance.grecorder.codec;

import X.C1784390wQU;
import X.C1784450wQa;
import X.C1799610wp2;
import X.C1799900wpV;
import X.C1799960wpb;
import X.C1799990wpe;
import X.C1800020wph;
import X.C1800030wpi;
import X.C1800050wpk;
import X.C1800060wpl;
import X.C1800080wpn;
import X.C1800090wpo;
import X.HandlerC1800010wpg;
import X.InterfaceC1784400wQV;
import X.InterfaceC1799910wpW;
import X.InterfaceC1800160wpv;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Message;
import android.text.TextUtils;
import android.util.Pair;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.grecorder.UnityRecorderV2;
import com.bytedance.grecorder.base.api.IConsumer;
import com.bytedance.grecorder.base.api.IEncoder;
import com.bytedance.grecorder.base.codec.AudioConfig;
import com.bytedance.grecorder.base.codec.VideoConfig;
import com.bytedance.grecorder.base.log.RecorderLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class UnityMediaCodecEncoder implements IEncoder, InterfaceC1799910wpW {
    public volatile C1800030wpi LIZ;
    public volatile C1800020wph LIZIZ;
    public volatile MediaFormat LIZJ;
    public volatile MediaFormat LIZLLL;
    public volatile boolean LJ;
    public volatile boolean LJFF;
    public volatile boolean LJI;
    public InterfaceC1800160wpv LJIIIZ;
    public String LJIIJJI;
    public InterfaceC1784400wQV LJIILIIL;
    public volatile Queue<Pair<ByteBuffer, MediaCodec.BufferInfo>> LJII = new ConcurrentLinkedQueue();
    public boolean LJIIIIZZ = true;
    public final List<IConsumer> LJIIJ = new CopyOnWriteArrayList();
    public final String LJIIL = "android_media";

    @Override // com.bytedance.grecorder.base.api.IEncoder
    public final VideoConfig getVideoConfig() {
        return this.LIZ.LJIIIIZZ;
    }

    @Override // com.bytedance.grecorder.base.api.IEncoder
    public final boolean isEnd() {
        return !this.LJI;
    }

    @Override // com.bytedance.grecorder.base.api.IEncoder
    public final Surface createInputSurface() {
        return this.LIZ.LIZJ.createInputSurface();
    }

    public final C1800020wph LJIIJ() {
        if (C1799960wpb.LIZ().LJ.LIZLLL && this.LJIIIIZZ) {
            return this.LIZIZ;
        }
        return null;
    }

    public final void LJIIIZ() {
        synchronized (this) {
            if (!this.LJFF && this.LIZ.LIZJ == null && (LJIIJ() == null || LJIIJ().LIZ == 0)) {
                this.LJI = false;
                this.LJFF = true;
                Iterator it = ((CopyOnWriteArrayList) this.LJIIJ).iterator();
                while (it.hasNext()) {
                    ((IConsumer) it.next()).end();
                }
                ((ConcurrentLinkedQueue) this.LJII).clear();
            }
        }
    }

    @Override // com.bytedance.grecorder.base.api.IEncoder
    public final void start() throws JSONException {
        Iterator it = ((CopyOnWriteArrayList) this.LJIIJ).iterator();
        while (it.hasNext()) {
            ((IConsumer) it.next()).reset();
        }
        try {
            RecorderLog.LIZ("UnityMediaCodecEncoder", "start()");
            this.LJ = false;
            this.LJFF = false;
            this.LIZJ = null;
            this.LIZLLL = null;
            this.LJI = false;
            if (this.LJII != null) {
                ((ConcurrentLinkedQueue) this.LJII).clear();
            }
            this.LJI = true;
            this.LIZ.LIZIZ();
            C1800020wph c1800020wphLJIIJ = LJIIJ();
            if (c1800020wphLJIIJ != null) {
                c1800020wphLJIIJ.LJ();
            }
            LJIIJJI(0, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.gre3.cod1.UnityMediaCodecEncoder", "st", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            RecorderLog.LJFF("UnityMediaCodecEncoder", e);
            LJIIJJI(1, e.getMessage());
        }
    }

    public final void LJIILIIL() {
        if (this.LJ || this.LIZJ == null || (LJIIJ() != null && this.LIZLLL == null)) {
            if (this.LIZJ == null) {
                RecorderLog.LJI("UnityMediaCodecEncoder", "#startConsumerIfReady mVideoFormat is null.");
                return;
            } else {
                if (LJIIJ() == null || this.LIZLLL != null) {
                    return;
                }
                RecorderLog.LJI("UnityMediaCodecEncoder", "#startConsumerIfReady record audio,but mAudioFormat is null.");
                return;
            }
        }
        RecorderLog.LJ("UnityMediaCodecEncoder", "#startConsumerIfReady OK!");
        MediaFormat mediaFormat = this.LIZJ;
        MediaFormat mediaFormat2 = this.LIZLLL;
        Iterator it = ((CopyOnWriteArrayList) this.LJIIJ).iterator();
        while (it.hasNext()) {
            IConsumer iConsumer = (IConsumer) it.next();
            iConsumer.LIZ(this.LJIIJJI);
            iConsumer.LIZIZ(mediaFormat, mediaFormat2);
        }
        if (((ConcurrentLinkedQueue) this.LJII).size() > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Apply encoded ");
            sb.append("audio");
            sb.append(" data, size is ");
            sb.append(((ConcurrentLinkedQueue) this.LJII).size());
            RecorderLog.LJ("UnityMediaCodecEncoder", StringBuilderCache.release(sb));
            Object objPoll = ((ConcurrentLinkedQueue) this.LJII).poll();
            while (objPoll != null) {
                objPoll = ((ConcurrentLinkedQueue) this.LJII).poll();
            }
        }
        this.LJ = true;
    }

    @Override // com.bytedance.grecorder.base.api.IEncoder
    public final void LIZ(String str) {
        this.LJIIJJI = str;
    }

    @Override // com.bytedance.grecorder.base.api.IEncoder
    public final void LIZJ(boolean z) {
        this.LJIIIIZZ = z;
    }

    @Override // X.InterfaceC1799910wpW
    public final void LJIIIIZZ(UnityRecorderV2 unityRecorderV2) {
        this.LJIIIZ = unityRecorderV2;
    }

    @Override // com.bytedance.grecorder.base.api.IEncoder
    public final void LJFF(VideoConfig videoConfig) {
        this.LIZ.LJIIIIZZ = videoConfig;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setVideoConfig:");
        sb.append(videoConfig);
        RecorderLog.LJ("HWVideoEncoder", StringBuilderCache.release(sb));
    }

    public IEncoder addConsumer(IConsumer iConsumer) {
        RecorderLog.LJ("UnityMediaCodecEncoder", "addConsumer");
        if (iConsumer != null) {
            iConsumer.LIZLLL(new C1799900wpV(this));
            ((CopyOnWriteArrayList) this.LJIIJ).add(iConsumer);
        }
        return this;
    }

    @Override // com.bytedance.grecorder.base.api.IEncoder
    public final void LJI(AudioConfig audioConfig) {
        if (this.LIZIZ != null) {
            C1800020wph c1800020wph = this.LIZIZ;
            c1800020wph.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setAudioConfig:");
            sb.append(audioConfig);
            RecorderLog.LIZ("AudioEncoder", StringBuilderCache.release(sb));
            c1800020wph.LJIIJJI = audioConfig;
        }
    }

    @Override // com.bytedance.grecorder.base.api.IEncoder
    public final void LIZIZ(long j) {
        if (RecorderLog.LIZJ()) {
            RecorderLog.LIZ("UnityMediaCodecEncoder", "pushFrameData()");
        }
        if (!this.LJI) {
            C1784450wQa.LIZ().LIZJ(0, 12200, j / 1000, null);
            return;
        }
        C1800030wpi c1800030wpi = this.LIZ;
        HandlerC1800010wpg handlerC1800010wpg = c1800030wpi.LIZIZ;
        if (c1800030wpi.LIZ != null && handlerC1800010wpg != null) {
            Message.obtain(handlerC1800010wpg, 2).sendToTarget();
            c1800030wpi.LJIIIZ.incrementAndGet();
            if (RecorderLog.LIZJ()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onFrame, uhcount = ");
                sb.append(c1800030wpi.LJIIIZ);
                sb.append(" send pts(ns): ");
                sb.append(j);
                sb.append(", count:");
                sb.append(c1800030wpi.LJFF);
                RecorderLog.LIZ("HWVideoEncoder", StringBuilderCache.release(sb));
                return;
            }
            return;
        }
        RecorderLog.LJI("HWVideoEncoder", "Encoder is not start");
        C1784450wQa.LIZ().LIZJ(0, 2400, j / 1000, null);
    }

    @Override // com.bytedance.grecorder.base.api.IEncoder
    public final void LJ(C1784390wQU c1784390wQU) throws JSONException {
        int iLIZJ;
        this.LJIILIIL = c1784390wQU;
        try {
            if (RecorderLog.LIZJ()) {
                RecorderLog.LIZ("UnityMediaCodecEncoder", "end()");
            }
            if (!this.LJI) {
                return;
            }
            this.LJI = false;
            iLIZJ = this.LIZ.LIZJ();
            try {
                if (LJIIJ() != null) {
                    LJIIJ().LJFF();
                }
                LJIIL(0, iLIZJ);
            } catch (Exception e) {
                e = e;
                CatcherTrace.reportThrowable(e, "c.b.gre3.cod1.UnityMediaCodecEncoder", "end", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                LJIIL(1, iLIZJ);
                RecorderLog.LJFF("UnityMediaCodecEncoder", e);
            }
        } catch (Exception e2) {
            e = e2;
            iLIZJ = 0;
        }
    }

    public UnityMediaCodecEncoder(VideoConfig videoConfig, AudioConfig audioConfig) {
        this.LIZ = new C1800030wpi(videoConfig, new C1800080wpn(this));
        if (audioConfig != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("audioConfig: ");
            sb.append(audioConfig.toString());
            RecorderLog.LJ("UnityMediaCodecEncoder", StringBuilderCache.release(sb));
            this.LIZIZ = new C1800020wph(audioConfig, new C1800090wpo(this));
            return;
        }
        RecorderLog.LJ("UnityMediaCodecEncoder", "audioConfig is null");
    }

    public final void LJIIJJI(int i, String str) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("track_id", this.LJIIJJI);
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put("message", str);
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("type", this.LJIIL);
            jSONObject2.put("status", i);
            C1799610wp2.LIZ("grecorder_encode_start", jSONObject2, null, jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.gre3.cod1.UnityMediaCodecEncoder", "onStartEvent", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final void LJIIL(int i, int i2) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("track_id", this.LJIIJJI);
            if (!TextUtils.isEmpty(null)) {
                jSONObject2.put("message", (Object) null);
            }
            jSONObject.put("fps", i2);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("type", this.LJIIL);
            jSONObject3.put("status", i);
            C1799610wp2.LIZ("grecorder_encode_stop", jSONObject3, jSONObject, jSONObject2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.gre3.cod1.UnityMediaCodecEncoder", "onStopEvent", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // com.bytedance.grecorder.base.api.IEncoder
    public final void LJII(byte[] bArr, int i, long j) {
        if (RecorderLog.LIZJ()) {
            RecorderLog.LIZ("UnityMediaCodecEncoder", "pushAudioData()");
        }
        if (LJIIJ() == null) {
            RecorderLog.LIZIZ("UnityMediaCodecEncoder", "pushAudioData: Audio encoder is null!");
            return;
        }
        if (!this.LJI) {
            C1784450wQa.LIZ().LIZJ(1, 22200, j / 1000, null);
            return;
        }
        if (C1799960wpb.LIZ().LJ.LJ && !C1799990wpe.LIZ()) {
            int i2 = RecorderLog.LIZIZ + 1;
            RecorderLog.LIZIZ = i2;
            if (i2 == 100) {
                RecorderLog.LIZIZ = 0;
                RecorderLog.LIZJ = true;
            } else {
                RecorderLog.LIZJ = false;
            }
        }
        C1800020wph c1800020wphLJIIJ = LJIIJ();
        if (c1800020wphLJIIJ.LJIIL == null) {
            c1800020wphLJIIJ.LJIIL = new ConcurrentLinkedQueue();
        }
        if (c1800020wphLJIIJ.LJIILIIL.get() >= 50) {
            RecorderLog.LIZIZ("AudioEncoder", "Pool reach limit,ignore this audio frame.");
            C1784450wQa.LIZ().LIZJ(1, 22300, j / 1000, null);
            return;
        }
        c1800020wphLJIIJ.LJIILIIL.incrementAndGet();
        C1800060wpl c1800060wpl = (C1800060wpl) ((ConcurrentLinkedQueue) c1800020wphLJIIJ.LJIIL).poll();
        if (c1800060wpl == null) {
            c1800060wpl = new C1800060wpl(i);
        }
        if (bArr.length > c1800060wpl.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Length not match, object from pool = ");
            sb.append(c1800060wpl.LIZ);
            sb.append(", data length = ");
            sb.append(bArr.length);
            RecorderLog.LJI("AudioEncoder", StringBuilderCache.release(sb));
            c1800060wpl = new C1800060wpl(bArr.length);
        }
        System.arraycopy(bArr, 0, c1800060wpl.LIZIZ, 0, i);
        c1800060wpl.LIZJ = i;
        c1800060wpl.LIZLLL = j;
        synchronized (c1800020wphLJIIJ) {
            if (c1800020wphLJIIJ.LIZIZ != null && c1800020wphLJIIJ.LIZJ != null && c1800020wphLJIIJ.LIZ != 0) {
                if (c1800020wphLJIIJ.LIZ == 4) {
                    RecorderLog.LJI("AudioEncoder", "Encoder is stopping");
                    C1784450wQa.LIZ().LIZJ(1, 2650, j / 1000, null);
                    return;
                }
                Message.obtain(c1800020wphLJIIJ.LIZJ, 2, c1800060wpl).sendToTarget();
                c1800020wphLJIIJ.LJIIIIZZ.incrementAndGet();
                if (RecorderLog.LIZJ()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onFrame send message, unhandlecount = ");
                    sb2.append(c1800020wphLJIIJ.LJIIIIZZ);
                    sb2.append(" send pts(ns): ");
                    sb2.append(j);
                    RecorderLog.LIZ("AudioEncoder", StringBuilderCache.release(sb2));
                }
                return;
            }
            RecorderLog.LJI("AudioEncoder", "Encoder is not start");
            C1784450wQa.LIZ().LIZJ(1, 2400, j / 1000, null);
        }
    }

    @Override // com.bytedance.grecorder.base.api.IEncoder
    public final void LIZLLL(long j, float[] fArr, int i, int i2) {
        if (fArr != null) {
            C1800050wpk c1800050wpk = C1800050wpk.LIZLLL;
            if (RecorderLog.LIZJ()) {
                c1800050wpk.getClass();
                RecorderLog.LIZ("UnitySoundRecorder", "getBytePCM16");
            }
            short[] sArr = c1800050wpk.LIZ;
            if (sArr == null || sArr.length < fArr.length) {
                sArr = new short[fArr.length];
                c1800050wpk.LIZ = sArr;
            }
            for (int i3 = 0; i3 < i2; i3++) {
                sArr[i3] = (short) Math.max(Math.min(fArr[i3] * 32768.0f, 32767.0f), -32768.0f);
            }
            byte[] bArr = c1800050wpk.LIZIZ;
            ShortBuffer shortBufferAsShortBuffer = c1800050wpk.LIZJ;
            if (bArr != null && bArr.length >= i2 * 2) {
                if (shortBufferAsShortBuffer == null) {
                }
                shortBufferAsShortBuffer.clear();
                shortBufferAsShortBuffer.position(0);
                shortBufferAsShortBuffer.put(sArr, 0, i2);
                LJII(bArr, i2 * 2, j);
            }
            bArr = new byte[i2 * 2];
            c1800050wpk.LIZIZ = bArr;
            shortBufferAsShortBuffer = ByteBuffer.wrap(bArr).order(ByteOrder.nativeOrder()).asShortBuffer();
            c1800050wpk.LIZJ = shortBufferAsShortBuffer;
            shortBufferAsShortBuffer.clear();
            shortBufferAsShortBuffer.position(0);
            shortBufferAsShortBuffer.put(sArr, 0, i2);
            LJII(bArr, i2 * 2, j);
        }
    }
}
