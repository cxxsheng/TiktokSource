package com.bytedance.grecorder.muxer;

import X.AbstractC1799620wp3;
import X.C1784390wQU;
import X.C1784450wQa;
import X.C1799610wp2;
import X.C1799640wp5;
import X.C1799900wpV;
import X.InterfaceC1784400wQV;
import X.InterfaceC1800120wpr;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.grecorder.RecorderStatus;
import com.bytedance.grecorder.UnityRecorderV2;
import com.bytedance.grecorder.base.log.RecorderLog;
import com.bytedance.grecorder.base.storage.StorageManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.nio.ByteBuffer;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class AndroidMP4Muxer extends AbstractC1799620wp3 {
    public MediaMuxer LIZJ;
    public int LIZLLL = -1;
    public int LJ = -1;
    public volatile boolean LJFF;
    public long LJI;
    public File LJII;
    public long LJIIIIZZ;
    public long LJIIIZ;
    public long LJIIJ;
    public long LJIIJJI;
    public long LJIIL;
    public long LJIILIIL;
    public InterfaceC1800120wpr LJIILJJIL;

    public long getAudioPresentationTimeMs() {
        return this.LJIIL;
    }

    public long getVideoPresentationTimeMs() {
        return this.LJIILIIL;
    }

    @Override // com.bytedance.grecorder.base.api.IConsumer
    public final boolean isEnd() {
        return !this.LJFF;
    }

    @Override // com.bytedance.grecorder.base.api.IConsumer
    public final void reset() {
        this.LIZJ = null;
        this.LJI = 0L;
        this.LJII = null;
        this.LJIIIIZZ = 0L;
        this.LJIIIZ = 0L;
        this.LJIIJ = 0L;
        this.LJIIJJI = 0L;
        this.LJIIL = 0L;
        this.LJFF = false;
    }

    public final void LJIIIZ() {
        try {
            this.LIZJ = new MediaMuxer(this.LJII.toString(), 0);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.gre3.muxer.AndroidMP4Muxer", "prepareMuxer", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("new MediaMuxer err : ");
            sb.append(e.getMessage());
            RecorderLog.LIZIZ("AndroidMP4Muxer", StringBuilderCache.release(sb));
        }
    }

    @Override // com.bytedance.grecorder.base.api.IConsumer
    public final void end() throws JSONException {
        boolean z;
        boolean z2;
        String str;
        boolean z3;
        try {
            if (RecorderLog.LIZJ()) {
                RecorderLog.LIZ("AndroidMP4Muxer", "end() called");
            }
            MediaMuxer mediaMuxer = this.LIZJ;
            int i = 5;
            if (mediaMuxer != null) {
                try {
                    try {
                        mediaMuxer.stop();
                        this.LIZJ.release();
                        this.LIZJ = null;
                        this.LJFF = false;
                        z3 = true;
                    } catch (IllegalStateException e) {
                        CatcherTrace.reportThrowable(e, "c.b.gre3.muxer.AndroidMP4Muxer", "end", "java/lang/IllegalStateException", ProfileManager.VERSION);
                        if (this.LIZLLL == -1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (this.LJ == -1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (!z) {
                            if (z2) {
                                str = "stop err: no audio data write. maybe too early to stop, vtIndex:" + this.LIZLLL + ", atIndex:" + this.LJ;
                                i = 7;
                            } else {
                                str = "stop err: other reason, vtIndex:" + this.LIZLLL + ", atIndex:" + this.LJ;
                            }
                        } else {
                            str = "stop err: no video data write. maybe too early to stop, vtIndex:" + this.LIZLLL + ", atIndex:" + this.LJ;
                            i = 6;
                        }
                        LJIIIIZZ(i, "custom msg:" + str + " exception msg:" + e.getMessage());
                        LJFF(i, str);
                        this.LIZJ = null;
                        this.LJFF = false;
                        z3 = false;
                    }
                    File file = this.LJII;
                    if (file != null && file.exists() && z3) {
                        LJI();
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    this.LIZJ = null;
                    this.LJFF = false;
                    throw th;
                }
            }
            LJIIIIZZ(5, "null muxer.");
            LJFF(5, "null muxer.");
            RecorderLog.LIZIZ("AndroidMP4Muxer", "null muxer.");
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.gre3.muxer.AndroidMP4Muxer", "end", "java/lang/Exception", ProfileManager.VERSION);
            LJIIIIZZ(1, e2.getMessage());
            LJFF(4, e2.getMessage());
            RecorderLog.LJFF("AndroidMP4Muxer", e2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0116 A[Catch: JSONException -> 0x0149, TryCatch #3 {JSONException -> 0x0149, blocks: (B:41:0x00de, B:43:0x0116, B:44:0x012e, B:46:0x0134), top: B:94:0x00de }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0134 A[Catch: JSONException -> 0x0149, TRY_LEAVE, TryCatch #3 {JSONException -> 0x0149, blocks: (B:41:0x00de, B:43:0x0116, B:44:0x012e, B:46:0x0134), top: B:94:0x00de }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 522
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.grecorder.muxer.AndroidMP4Muxer.LJI():void");
    }

    @Override // com.bytedance.grecorder.base.api.IConsumer
    public final void LIZLLL(C1799900wpV c1799900wpV) {
        this.LJIILJJIL = c1799900wpV;
    }

    public void setSaveDir(String str) {
        StorageManager.getInstance().setSaveDir(StorageManager.FileType.SCREEN_RECORD, new File(str));
    }

    public final void LJFF(int i, String str) {
        boolean z;
        if (this.LJIILJJIL != null) {
            if (RecorderLog.LIZJ()) {
                RecorderLog.LIZ("AndroidMP4Muxer", "mStopConsumerListener.onError");
            }
            C1799900wpV c1799900wpV = (C1799900wpV) this.LJIILJJIL;
            if (i == 5) {
                boolean z2 = true;
                if (c1799900wpV.LIZ.LIZJ == null) {
                    z = true;
                } else {
                    z = false;
                }
                if (c1799900wpV.LIZ.LIZLLL != null) {
                    z2 = false;
                }
                if (z) {
                    i = 6;
                    str = "stop err: no video data write. maybe too early to stop";
                } else if (z2) {
                    i = 7;
                    str = "stop err: no audio data write. maybe too early to stop";
                } else {
                    str = "stop err: other reason";
                }
            }
            InterfaceC1784400wQV interfaceC1784400wQV = c1799900wpV.LIZ.LJIILIIL;
            if (interfaceC1784400wQV != null) {
                UnityRecorderV2 unityRecorderV2 = ((C1784390wQU) interfaceC1784400wQV).LIZ;
                unityRecorderV2.LIZJ = RecorderStatus.STOPPED;
                C1799640wp5 c1799640wp5 = unityRecorderV2.LJ;
                if (c1799640wp5 != null) {
                    c1799640wp5.onError(i, str);
                }
            }
        }
    }

    public final void LJII(int i, String str) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("track_id", this.LIZ);
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put("message", str);
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("type", this.LIZIZ);
            jSONObject2.put("status", i);
            C1799610wp2.LIZ("grecorder_consume_start", jSONObject2, null, jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.gre3.muxer.AndroidMP4Muxer", "onStartEvent", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final void LJIIIIZZ(int i, String str) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("track_id", this.LIZ);
            if (!TextUtils.isEmpty(str)) {
                jSONObject2.put("message", str);
            }
            File file = this.LJII;
            if (file != null) {
                jSONObject.put("file_size", file.length());
                jSONObject.put("free_size", this.LJII.getFreeSpace());
                jSONObject.put("record_duration", System.currentTimeMillis() - this.LJI);
            }
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("type", this.LIZIZ);
            jSONObject3.put("status", i);
            C1799610wp2.LIZ("grecorder_consume_stop", jSONObject3, jSONObject, jSONObject2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.gre3.muxer.AndroidMP4Muxer", "onStopEvent", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // com.bytedance.grecorder.base.api.IConsumer
    public final void LIZIZ(MediaFormat mediaFormat, MediaFormat mediaFormat2) throws JSONException {
        try {
            if (RecorderLog.LIZJ()) {
                RecorderLog.LIZ("AndroidMP4Muxer", "start() called with: video = [" + mediaFormat + "], audio = [" + mediaFormat2 + "]");
            }
            if (this.LJFF) {
                RecorderLog.LJFF("AndroidMP4Muxer", new IllegalStateException("Muxer has been started."));
            }
            if (mediaFormat == null) {
                RecorderLog.LJFF("AndroidMP4Muxer", new IllegalArgumentException("Video MediaFormat must not be null."));
            }
            this.LJIIIIZZ = 0L;
            this.LJIIIZ = 0L;
            this.LJIIJ = 0L;
            this.LJIIJJI = 0L;
            this.LJFF = true;
            this.LJI = System.currentTimeMillis();
            if (!TextUtils.isEmpty(null)) {
                this.LJII = StorageManager.getInstance().newVideoFile(null);
            } else {
                this.LJII = StorageManager.getInstance().newVideoFile();
            }
            LJIIIZ();
            this.LIZLLL = this.LIZJ.addTrack(mediaFormat);
            if (mediaFormat2 != null) {
                this.LJ = this.LIZJ.addTrack(mediaFormat2);
            }
            this.LIZJ.start();
            LJII(0, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.gre3.muxer.AndroidMP4Muxer", "st", "java/lang/Exception", ProfileManager.VERSION);
            RecorderLog.LJFF("AndroidMP4Muxer", e);
            LJII(1, e.getMessage());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // com.bytedance.grecorder.base.api.IConsumer
    public final void LIZJ(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) throws JSONException {
        if (RecorderLog.LIZJ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onAudioFrame() called with: mStarted = [");
            sb.append(this.LJFF);
            sb.append("], frame = [");
            sb.append(byteBuffer);
            sb.append("], bufferInfo = [");
            sb.append(bufferInfo);
            sb.append("] pts=");
            sb.append(bufferInfo.presentationTimeUs);
            RecorderLog.LIZ("AndroidMP4Muxer", StringBuilderCache.release(sb));
        }
        if (!this.LJFF) {
            C1784450wQa.LIZ().LIZLLL(1, 23200, bufferInfo.presentationTimeUs);
            return;
        }
        try {
            long jNanoTime = System.nanoTime();
            this.LIZJ.writeSampleData(this.LJ, byteBuffer, bufferInfo);
            this.LJIIJ += (System.nanoTime() - jNanoTime) / 1000;
            if (RecorderLog.LIZJ()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onAudioFrame() called cost: ");
                sb2.append((System.nanoTime() - jNanoTime) / 1000);
                sb2.append(" us");
                RecorderLog.LIZ("AndroidMP4Muxer", StringBuilderCache.release(sb2));
            }
            this.LJIIJJI++;
            this.LJIIL = bufferInfo.presentationTimeUs / 1000;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.gre3.muxer.AndroidMP4Muxer", "onAudioFrame", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            String message = e.getMessage();
            RecorderLog.ILogger iLogger = RecorderLog.LIZ;
            if (iLogger != null) {
                iLogger.w("ByteREC[Java]", message, null);
            }
            C1784450wQa.LIZ().LIZJ(0, 23300, bufferInfo.presentationTimeUs, e.getMessage());
        }
    }

    @Override // com.bytedance.grecorder.base.api.IConsumer
    public final void LJ(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        if (RecorderLog.LIZJ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onVideoFrame() called with:  mStarted = [");
            sb.append(this.LJFF);
            sb.append("], frame = [");
            sb.append(byteBuffer);
            sb.append("], bufferInfo = [");
            sb.append(bufferInfo);
            sb.append("]");
            RecorderLog.LIZ("AndroidMP4Muxer", StringBuilderCache.release(sb));
        }
        if (!this.LJFF) {
            C1784450wQa.LIZ().LIZJ(0, 13200, bufferInfo.presentationTimeUs, null);
            return;
        }
        try {
            long jNanoTime = System.nanoTime();
            this.LIZJ.writeSampleData(this.LIZLLL, byteBuffer, bufferInfo);
            this.LJIIIIZZ += (System.nanoTime() - jNanoTime) / 1000;
            if (RecorderLog.LIZJ()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onVideoFrame() called cost: ");
                sb2.append((System.nanoTime() - jNanoTime) / 1000);
                sb2.append(" us");
                RecorderLog.LIZ("AndroidMP4Muxer", StringBuilderCache.release(sb2));
            }
            this.LJIIIZ++;
            this.LJIILIIL = bufferInfo.presentationTimeUs / 1000;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.gre3.muxer.AndroidMP4Muxer", "onVideoFrame", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            String message = e.getMessage();
            RecorderLog.ILogger iLogger = RecorderLog.LIZ;
            if (iLogger != null) {
                iLogger.w("ByteREC[Java]", message, null);
            }
            C1784450wQa.LIZ().LIZJ(0, 13300, bufferInfo.presentationTimeUs, e.getMessage());
        }
    }
}
