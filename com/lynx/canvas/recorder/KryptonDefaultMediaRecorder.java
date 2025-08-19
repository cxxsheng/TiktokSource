package com.lynx.canvas.recorder;

import X.C1793020weP;
import X.C1793050weS;
import X.InterfaceC1793070weU;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.media.MediaMetadataRetriever;
import android.media.MediaMuxer;
import android.os.Build;
import android.text.TextUtils;
import android.util.Range;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.canvas.KryptonLLog;
import com.lynx.canvas.KryptonMediaRecorder;
import com.lynx.canvas.recorder.KryptonDefaultMediaRecorder;
import com.lynx.canvas.recorder.MediaRecorder;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* loaded from: classes30.dex */
public class KryptonDefaultMediaRecorder implements KryptonMediaRecorder {
    public static final String[] LJJIL = {"c2.android.avc.encoder"};
    public InterfaceC1793070weU LIZ;
    public String LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;
    public int LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public boolean LJIIJ;
    public String LJIIL;
    public String LJIILIIL;
    public Surface LJIILJJIL;
    public MediaCodec.BufferInfo LJIILL;
    public MediaCodec.BufferInfo LJIILLIIL;
    public MediaCodec LJIIZILJ;
    public MediaCodec LJIJ;
    public MediaMuxer LJIJI;
    public boolean LJIJJ;
    public boolean LJIJJLI;
    public boolean LJIL;
    public boolean LJJ;
    public long LJJI;
    public long LJJIFFI;
    public int LJJII;
    public int LJJIII;
    public int LJJIIJ;
    public int LJJIIJZLJL;
    public long LJJIIZ;
    public long LJJIIZI;
    public long LJJIJ;
    public long LJJIJIIJI;
    public long[] LJJIJIIJIL;
    public final Invoker LJJIJL;
    public final Delegate LJJIJLIJ;
    public String LJIIJJI = "";
    public final ArrayList<String> LJJIJIL = new ArrayList<>();

    public interface Delegate {
        String getVideoDirectory(String str, boolean z);

        VideoFileManagementPolicy getVideoFileManagementPolicy();

        VideoPathInfo getVideoPathInfo(String str, boolean z);
    }

    public interface Invoker {
        String LIZ(MediaMetadataRetriever mediaMetadataRetriever);
    }

    public enum VideoFileManagementPolicy {
        USER_DEFINED,
        FORCE_DELETE,
        FORCE_KEEP
    }

    public static class VideoPathInfo {
        public String path;
        public String url;
    }

    @Override // com.lynx.canvas.KryptonMediaRecorder
    public final synchronized long LIZ() {
        return this.LJJIJ;
    }

    @Override // com.lynx.canvas.KryptonMediaRecorder
    public final synchronized void LIZLLL() {
        this.LJJIIZ = LJIIIIZZ();
        this.LJIJJLI = true;
    }

    @Override // com.lynx.canvas.KryptonMediaRecorder
    public final synchronized void stopRecord() {
        this.LJIJJLI = false;
        if (this.LJIL) {
            this.LJIL = false;
        }
    }

    public static long LJIIIIZZ() {
        long jNanoTime = System.nanoTime();
        return (System.currentTimeMillis() * 1000) + ((jNanoTime - ((jNanoTime / 1000000) * 1000000)) / 1000);
    }

    @Override // com.lynx.canvas.KryptonMediaRecorder
    public final synchronized void LJ() {
        this.LJJIIZI += LJIIIIZZ() - this.LJJIIZ;
        this.LJIJJLI = false;
    }

    public final void LJIILJJIL() throws Exception {
        VideoPathInfo videoPathInfoLJIILIIL = LJIILIIL(false);
        this.LJIIL = videoPathInfoLJIILIIL.path;
        this.LJIILIIL = videoPathInfoLJIILIIL.url;
        this.LJIJI = new MediaMuxer(this.LJIIL, 0);
    }

    public final void LJIJI() {
        MediaCodec mediaCodec = this.LJIIZILJ;
        if (mediaCodec != null) {
            mediaCodec.stop();
            this.LJIIZILJ.release();
            this.LJIIZILJ = null;
        }
        MediaCodec mediaCodec2 = this.LJIJ;
        if (mediaCodec2 != null) {
            mediaCodec2.stop();
            this.LJIJ.release();
            this.LJIJ = null;
        }
        this.LJIJI.stop();
        this.LJIJI.release();
        this.LJIJI = null;
    }

    public final void LJIIZILJ() {
        this.LJIILLIIL = new MediaCodec.BufferInfo();
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", "audio/mp4a-latm");
        mediaFormat.setInteger("aac-profile", 2);
        mediaFormat.setInteger("sample-rate", this.LJIIIZ);
        mediaFormat.setInteger("channel-count", this.LJIIIIZZ);
        mediaFormat.setInteger("bitrate", this.LJII);
        mediaFormat.setInteger("max-input-size", 32768);
        MediaCodec mediaCodecLJIIL = LJIIL(mediaFormat);
        this.LJIJ = mediaCodecLJIIL;
        mediaCodecLJIIL.configure(mediaFormat, (Surface) null, (MediaCrypto) null, 1);
        this.LJIJ.start();
    }

    public final void LJIIJ() {
        ByteBuffer[] outputBuffers;
        MediaCodec mediaCodec = this.LJIJ;
        if (mediaCodec == null || (outputBuffers = mediaCodec.getOutputBuffers()) == null) {
            return;
        }
        while (true) {
            int iDequeueOutputBuffer = this.LJIJ.dequeueOutputBuffer(this.LJIILLIIL, 0L);
            if (iDequeueOutputBuffer < 0) {
                if (iDequeueOutputBuffer == -1) {
                    return;
                }
                if (iDequeueOutputBuffer == -3) {
                    outputBuffers = this.LJIJ.getOutputBuffers();
                } else if (iDequeueOutputBuffer == -2) {
                    LJIJJ(true);
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("unexpected result from encoder.dequeueOutputBuffer: ");
                    sb.append(iDequeueOutputBuffer);
                    KryptonLLog.i("KryptonMediaRecorder", StringBuilderCache.release(sb));
                }
            } else {
                ByteBuffer byteBuffer = outputBuffers[iDequeueOutputBuffer];
                if (byteBuffer != null) {
                    MediaCodec.BufferInfo bufferInfo = this.LJIILLIIL;
                    if ((bufferInfo.flags & 2) != 0) {
                        bufferInfo.size = 0;
                    }
                    if (this.LJIJJ && bufferInfo.size != 0) {
                        byteBuffer.position(bufferInfo.offset);
                        MediaCodec.BufferInfo bufferInfo2 = this.LJIILLIIL;
                        byteBuffer.limit(bufferInfo2.offset + bufferInfo2.size);
                        this.LJIJI.writeSampleData(this.LJJIIJ, byteBuffer, this.LJIILLIIL);
                    }
                    this.LJIJ.releaseOutputBuffer(iDequeueOutputBuffer, false);
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("encoderOutputBuffer ");
                    sb2.append(iDequeueOutputBuffer);
                    sb2.append(" was null");
                    throw new RuntimeException(StringBuilderCache.release(sb2));
                }
            }
        }
    }

    @Override // com.lynx.canvas.KryptonMediaRecorder
    public final synchronized Surface startRecord() {
        if (this.LIZJ > 0 && this.LIZLLL > 0) {
            this.LJJIIZI = 0L;
            this.LJJIIZ = 0L;
            this.LJIJJ = false;
            this.LJJIJ = 0L;
            this.LJJIIJ = -1;
            this.LJJIIJZLJL = -1;
            this.LJJIII = 0;
            this.LJIJJLI = false;
            this.LJJI = 0L;
            this.LJJIFFI = 0L;
            try {
                LJIJ();
                if (this.LJJ) {
                    try {
                        LJIIZILJ();
                        this.LJJII = 2;
                    } catch (Exception e) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("prepareAudioEncoder ");
                        sb.append(e.toString());
                        String strRelease = StringBuilderCache.release(sb);
                        KryptonLLog.e("KryptonMediaRecorder", strRelease);
                        InterfaceC1793070weU interfaceC1793070weU = this.LIZ;
                        if (interfaceC1793070weU != null) {
                            ((MediaRecorder) interfaceC1793070weU).LIZLLL(strRelease);
                        }
                        return null;
                    }
                } else {
                    this.LJJII = 1;
                }
                try {
                    LJIILJJIL();
                    this.LJIL = true;
                    ThreadMethodProxy.start(new TransmitThread() { // from class: X.0weL
                        public CallbackRunnable _d_p;

                        @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
                        public final void run() {
                            try {
                                StackCarrier.replay((IContextGetter) this);
                                LIZLLL();
                            } finally {
                                StackCarrier.restore((IContextGetter) this);
                            }
                        }

                        public final void LIZLLL() throws NumberFormatException {
                            boolean z;
                            String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata;
                            float f;
                            KryptonDefaultMediaRecorder kryptonDefaultMediaRecorder = this.u;
                            kryptonDefaultMediaRecorder.getClass();
                            try {
                                kryptonDefaultMediaRecorder.LJJIJIIJI = KryptonDefaultMediaRecorder.LJIIIIZZ();
                                while (true) {
                                    synchronized (kryptonDefaultMediaRecorder) {
                                        z = kryptonDefaultMediaRecorder.LJIL;
                                    }
                                    if (!z) {
                                        break;
                                    }
                                    InterfaceC1793070weU interfaceC1793070weU2 = kryptonDefaultMediaRecorder.LIZ;
                                    if (interfaceC1793070weU2 != null) {
                                        ((MediaRecorder) interfaceC1793070weU2).LIZJ();
                                    }
                                    kryptonDefaultMediaRecorder.LJIIJJI(false);
                                    kryptonDefaultMediaRecorder.LJIIJ();
                                    int i = kryptonDefaultMediaRecorder.LJI;
                                    if (i > 0 && kryptonDefaultMediaRecorder.LJJIJ >= i * 1000000.0d) {
                                        kryptonDefaultMediaRecorder.LJIL = false;
                                        kryptonDefaultMediaRecorder.LJIJJLI = false;
                                    }
                                }
                                kryptonDefaultMediaRecorder.LJIIZILJ.signalEndOfInputStream();
                                kryptonDefaultMediaRecorder.LJIIJJI(true);
                                kryptonDefaultMediaRecorder.LJIIJ();
                                try {
                                    kryptonDefaultMediaRecorder.LJIJI();
                                    File file = new File(kryptonDefaultMediaRecorder.LJIIL);
                                    if (file.exists() && file.isFile()) {
                                        long length = file.length();
                                        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                                        try {
                                            mediaMetadataRetriever.setDataSource(kryptonDefaultMediaRecorder.LJIIL);
                                            KryptonDefaultMediaRecorder.Invoker invoker = kryptonDefaultMediaRecorder.LJJIJL;
                                            if (invoker != null) {
                                                strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata = invoker.LIZ(mediaMetadataRetriever);
                                            } else {
                                                strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 9);
                                            }
                                            if (strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata != null) {
                                                f = Float.parseFloat(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata);
                                            } else {
                                                f = 0.0f;
                                            }
                                            kryptonDefaultMediaRecorder.LJJIJIL.add(kryptonDefaultMediaRecorder.LJIIL);
                                            float f2 = f / 1000.0f;
                                            InterfaceC1793070weU interfaceC1793070weU3 = kryptonDefaultMediaRecorder.LIZ;
                                            if (interfaceC1793070weU3 != null) {
                                                ((MediaRecorder) interfaceC1793070weU3).LJ(kryptonDefaultMediaRecorder.LJIIL, kryptonDefaultMediaRecorder.LJIILIIL, f2, length);
                                                return;
                                            }
                                            return;
                                        } catch (Throwable unused) {
                                            kryptonDefaultMediaRecorder.LJIILLIIL("result video file is empty");
                                            return;
                                        }
                                    }
                                    kryptonDefaultMediaRecorder.LJIILLIIL("create video file failed.");
                                } catch (Exception e2) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("release Encoder error.");
                                    sb2.append(e2.toString());
                                    kryptonDefaultMediaRecorder.LJIILLIIL(StringBuilderCache.release(sb2));
                                }
                            } catch (Exception e3) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("encode error ");
                                sb3.append(e3.toString());
                                kryptonDefaultMediaRecorder.LJIILLIIL(StringBuilderCache.release(sb3));
                            }
                        }

                        {
                            super("MediaRecorder");
                        }
                    });
                    return this.LJIILJJIL;
                } catch (Exception e2) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("initMediaMuxer ");
                    sb2.append(e2.toString());
                    String strRelease2 = StringBuilderCache.release(sb2);
                    KryptonLLog.e("KryptonMediaRecorder", strRelease2);
                    InterfaceC1793070weU interfaceC1793070weU2 = this.LIZ;
                    if (interfaceC1793070weU2 != null) {
                        ((MediaRecorder) interfaceC1793070weU2).LIZLLL(strRelease2);
                    }
                    return null;
                }
            } catch (Exception e3) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("prepareVideoEncoder ");
                sb3.append(e3.toString());
                sb3.append("model:");
                sb3.append(Build.MODEL);
                sb3.append(" width:");
                sb3.append(this.LIZJ);
                sb3.append(" height:");
                sb3.append(this.LIZLLL);
                sb3.append(" bps:");
                sb3.append(this.LJ);
                sb3.append("ranges: ");
                sb3.append(this.LJIIJJI);
                String strRelease3 = StringBuilderCache.release(sb3);
                KryptonLLog.e("KryptonMediaRecorder", strRelease3);
                InterfaceC1793070weU interfaceC1793070weU3 = this.LIZ;
                if (interfaceC1793070weU3 != null) {
                    ((MediaRecorder) interfaceC1793070weU3).LIZLLL(strRelease3);
                }
                return null;
            }
        }
        InterfaceC1793070weU interfaceC1793070weU4 = this.LIZ;
        if (interfaceC1793070weU4 != null) {
            ((MediaRecorder) interfaceC1793070weU4).LIZLLL("init param error");
        }
        return null;
    }

    public final void LJIJ() throws IOException {
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        int iIntValue4;
        int i;
        Range<Integer> supportedFrameRates;
        Range<Integer> bitrateRange;
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        int widthAlignment;
        this.LJIILL = new MediaCodec.BufferInfo();
        MediaCodec mediaCodecCreateEncoderByType = MediaCodec.createEncoderByType("video/avc");
        this.LJIIZILJ = mediaCodecCreateEncoderByType;
        if (this.LJIIJ) {
            MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecCreateEncoderByType.getCodecInfo().getCapabilitiesForType(this.LIZIZ);
            int heightAlignment = 4;
            if (capabilitiesForType != null && (videoCapabilities = capabilitiesForType.getVideoCapabilities()) != null) {
                if (videoCapabilities.getWidthAlignment() > 4) {
                    widthAlignment = videoCapabilities.getWidthAlignment();
                } else {
                    widthAlignment = 4;
                }
                if (videoCapabilities.getHeightAlignment() > 4) {
                    heightAlignment = videoCapabilities.getHeightAlignment();
                }
                supportedFrameRates = videoCapabilities.getSupportedFrameRates();
                bitrateRange = videoCapabilities.getBitrateRange();
                Range<Integer> supportedWidths = videoCapabilities.getSupportedWidths();
                Range<Integer> supportedHeights = videoCapabilities.getSupportedHeights();
                iIntValue = ((Integer) supportedWidths.getLower()).intValue();
                iIntValue2 = ((Integer) supportedWidths.getUpper()).intValue();
                iIntValue3 = ((Integer) supportedHeights.getLower()).intValue();
                iIntValue4 = ((Integer) supportedHeights.getUpper()).intValue();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("widthRange(");
                sb.append(iIntValue);
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb.append(iIntValue2);
                i = heightAlignment;
                sb.append("),heightRange(");
                sb.append(iIntValue3);
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb.append(iIntValue4);
                sb.append("),frameRateRange(");
                sb.append(supportedFrameRates.getLower());
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb.append(supportedFrameRates.getUpper());
                sb.append("),bitRateRange(");
                sb.append(bitrateRange.getLower());
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb.append(bitrateRange.getUpper());
                sb.append(")");
                this.LJIIJJI = StringBuilderCache.release(sb);
                heightAlignment = widthAlignment;
            } else {
                iIntValue = 176;
                iIntValue2 = 1920;
                iIntValue3 = 144;
                iIntValue4 = 1080;
                i = 4;
                supportedFrameRates = null;
                bitrateRange = null;
            }
            int i2 = this.LIZJ;
            int i3 = this.LIZLLL;
            if (i2 < i3) {
                int i4 = iIntValue3;
                iIntValue3 = iIntValue;
                iIntValue = i4;
            } else {
                int i5 = iIntValue2;
                iIntValue2 = iIntValue4;
                iIntValue4 = i5;
            }
            if (i2 > iIntValue4 || i3 > iIntValue2) {
                int i6 = i2 * iIntValue2;
                int i7 = i3 * iIntValue4;
                if (i6 > i7) {
                    if (i2 <= 0) {
                        i2 = 1;
                    }
                    i3 = i7 / i2;
                    i2 = iIntValue4;
                } else {
                    if (i3 <= 0) {
                        i3 = 1;
                    }
                    i2 = i6 / i3;
                    i3 = iIntValue2;
                }
            }
            if (i2 % heightAlignment != 0) {
                i2 = (i2 / heightAlignment) * heightAlignment;
            }
            if (i3 % i != 0) {
                i3 = (i3 / i) * i;
            }
            int iLJIJJLI = LJIJJLI(i2, null, iIntValue, iIntValue4);
            int iLJIJJLI2 = LJIJJLI(i3, null, iIntValue3, iIntValue2);
            int iLJIJJLI3 = LJIJJLI(this.LJFF, supportedFrameRates, 0, 960);
            int iLJIJJLI4 = LJIJJLI(this.LJ, bitrateRange, 280000, 30000000);
            if (this.LIZJ != iLJIJJLI || this.LIZLLL != iLJIJJLI2 || this.LJFF != iLJIJJLI3 || this.LJ != iLJIJJLI4) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("adjust video config to width: ");
                sb2.append(iLJIJJLI);
                sb2.append(", height: ");
                sb2.append(iLJIJJLI2);
                sb2.append(", bps: ");
                sb2.append(iLJIJJLI4);
                sb2.append(", fps: ");
                sb2.append(iLJIJJLI3);
                sb2.append(" from original width: ");
                sb2.append(this.LIZJ);
                sb2.append(", height: ");
                sb2.append(this.LIZLLL);
                sb2.append(", bps: ");
                sb2.append(this.LJ);
                sb2.append(", fps: ");
                sb2.append(this.LJFF);
                sb2.append(", range:");
                sb2.append(this.LJIIJJI);
                KryptonLLog.i("KryptonMediaRecorder", StringBuilderCache.release(sb2));
                this.LIZJ = iLJIJJLI;
                this.LIZLLL = iLJIJJLI2;
                this.LJFF = iLJIJJLI3;
                this.LJ = iLJIJJLI4;
            }
            this.LJIIJ = true;
        }
        MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat("video/avc", this.LIZJ, this.LIZLLL);
        mediaFormatCreateVideoFormat.setInteger("color-format", 2130708361);
        mediaFormatCreateVideoFormat.setInteger("bitrate", this.LJ);
        mediaFormatCreateVideoFormat.setInteger("frame-rate", this.LJFF);
        mediaFormatCreateVideoFormat.setInteger("i-frame-interval", 1);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("create format width: ");
        sb3.append(this.LIZJ);
        sb3.append(", height: ");
        sb3.append(this.LIZLLL);
        sb3.append(", bps: ");
        sb3.append(this.LJ);
        sb3.append(", fps: ");
        sb3.append(this.LJFF);
        KryptonLLog.i("KryptonMediaRecorder", StringBuilderCache.release(sb3));
        MediaCodec mediaCodecLJIIL = LJIIL(mediaFormatCreateVideoFormat);
        this.LJIIZILJ = mediaCodecLJIIL;
        mediaCodecLJIIL.configure(mediaFormatCreateVideoFormat, (Surface) null, (MediaCrypto) null, 1);
        this.LJIILJJIL = this.LJIIZILJ.createInputSurface();
        this.LJIIZILJ.start();
    }

    @Override // com.lynx.canvas.KryptonMediaRecorder
    public final synchronized void LJI(InterfaceC1793070weU interfaceC1793070weU) {
        this.LIZ = interfaceC1793070weU;
    }

    @Override // com.lynx.canvas.KryptonMediaRecorder
    public final void LIZJ(long[] jArr) {
        this.LJJIJIIJIL = jArr;
        ThreadMethodProxy.start(new TransmitThread() { // from class: X.0weK
            public CallbackRunnable _d_p;

            @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
            public final void run() {
                try {
                    StackCarrier.replay((IContextGetter) this);
                    LIZLLL();
                } finally {
                    StackCarrier.restore((IContextGetter) this);
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:40:0x00b1  */
            /* JADX WARN: Removed duplicated region for block: B:81:0x00b7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZLLL() throws java.lang.Exception {
                /*
                    Method dump skipped, instructions count: 400
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1792970weK.LIZLLL():void");
            }

            {
                super("MediaRecorderClop");
            }
        });
    }

    public final void LJIILLIIL(String str) {
        String str2 = this.LJIIL;
        synchronized (this) {
            if (str2 != null) {
                LJIIIZ(str2);
            }
        }
        InterfaceC1793070weU interfaceC1793070weU = this.LIZ;
        if (interfaceC1793070weU != null) {
            ((MediaRecorder) interfaceC1793070weU).LJFF(str);
        }
    }

    public final void LJIJJ(boolean z) {
        if (!this.LJIJJ) {
            if (z) {
                this.LJJIIJ = this.LJIJI.addTrack(this.LJIJ.getOutputFormat());
            } else {
                this.LJJIIJZLJL = this.LJIJI.addTrack(this.LJIIZILJ.getOutputFormat());
            }
            int i = this.LJJIII + 1;
            this.LJJIII = i;
            if (i == this.LJJII) {
                this.LJIJI.start();
                this.LJIJJ = true;
                return;
            }
            return;
        }
        throw new IllegalStateException("output format already changed!");
    }

    public static void LJIIIZ(String str) {
        try {
            File file = new File(str);
            if (file.exists() && file.isFile()) {
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file)) {
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("delete file error for ");
                sb.append(str);
                KryptonLLog.e("KryptonMediaRecorder", StringBuilderCache.release(sb));
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("delete file error for ");
            sb2.append(str);
            sb2.append(", file not exists");
            KryptonLLog.e("KryptonMediaRecorder", StringBuilderCache.release(sb2));
        } catch (Throwable th) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("delete file error for ");
            sb3.append(str);
            sb3.append(" exception ");
            sb3.append(th.toString());
            KryptonLLog.e("KryptonMediaRecorder", StringBuilderCache.release(sb3));
        }
    }

    public static MediaCodec LJIIL(MediaFormat mediaFormat) {
        boolean z = false;
        String strFindEncoderForFormat = new MediaCodecList(0).findEncoderForFormat(mediaFormat);
        if (!TextUtils.isEmpty(strFindEncoderForFormat)) {
            String[] strArr = LJJIL;
            int length = strArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (TextUtils.equals(strArr[i], strFindEncoderForFormat)) {
                    z = true;
                    break;
                }
                i++;
            }
            if (!z) {
                try {
                    return MediaCodec.createByCodecName(strFindEncoderForFormat);
                } catch (IOException e) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("createByCodecName ");
                    sb.append(strFindEncoderForFormat);
                    sb.append(" exception ");
                    sb.append(e.getMessage());
                    KryptonLLog.w("KryptonMediaRecorder", StringBuilderCache.release(sb));
                }
            }
        }
        return MediaCodec.createEncoderByType(mediaFormat.getString("mime"));
    }

    public final VideoPathInfo LJIILIIL(boolean z) throws Exception {
        String str;
        File fileCreateTempFile;
        VideoPathInfo videoPathInfo = this.LJJIJLIJ.getVideoPathInfo(this.LIZIZ, z);
        if (videoPathInfo == null) {
            videoPathInfo = new VideoPathInfo();
        }
        try {
            if (videoPathInfo.path != null) {
                fileCreateTempFile = new File(videoPathInfo.path);
            } else {
                String videoDirectory = this.LJJIJLIJ.getVideoDirectory(this.LIZIZ, z);
                if (videoDirectory != null) {
                    fileCreateTempFile = File.createTempFile("krypton", ".mp4", new File(videoDirectory));
                } else {
                    throw new Exception("Should specify a video directory with getVideoDirectory method.");
                }
            }
            if (fileCreateTempFile.exists()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileCreateTempFile);
            }
            videoPathInfo.path = fileCreateTempFile.getPath();
        } catch (Exception e) {
            KryptonLLog.w("KryptonMediaRecorder", e.getLocalizedMessage());
            videoPathInfo.path = null;
        }
        if (videoPathInfo.url == null && (str = videoPathInfo.path) != null) {
            videoPathInfo.url = "file://".concat(str);
        }
        return videoPathInfo;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0035 A[Catch: all -> 0x0048, LOOP:0: B:11:0x002f->B:13:0x0035, LOOP_END, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x000c, B:14:0x003f, B:10:0x0022, B:11:0x002f, B:13:0x0035), top: B:20:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    @Override // com.lynx.canvas.KryptonMediaRecorder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void destroy(boolean r3) {
        /*
            r2 = this;
            monitor-enter(r2)
            r2.stopRecord()     // Catch: java.lang.Throwable -> L48
            com.lynx.canvas.recorder.KryptonDefaultMediaRecorder$Delegate r0 = r2.LJJIJLIJ     // Catch: java.lang.Throwable -> L48
            com.lynx.canvas.recorder.KryptonDefaultMediaRecorder$VideoFileManagementPolicy r0 = r0.getVideoFileManagementPolicy()     // Catch: java.lang.Throwable -> L48
            if (r0 == 0) goto L20
            int[] r1 = X.C1793040weR.LIZ     // Catch: java.lang.Throwable -> L48
            com.lynx.canvas.recorder.KryptonDefaultMediaRecorder$Delegate r0 = r2.LJJIJLIJ     // Catch: java.lang.Throwable -> L48
            com.lynx.canvas.recorder.KryptonDefaultMediaRecorder$VideoFileManagementPolicy r0 = r0.getVideoFileManagementPolicy()     // Catch: java.lang.Throwable -> L48
            int r0 = r0.ordinal()     // Catch: java.lang.Throwable -> L48
            r1 = r1[r0]     // Catch: java.lang.Throwable -> L48
            r0 = 1
            if (r1 == r0) goto L22
            r0 = 2
            if (r1 == r0) goto L3f
        L20:
            if (r3 == 0) goto L3f
        L22:
            java.lang.String r1 = "KryptonMediaRecorder"
            java.lang.String r0 = "Media recorder destroy with video files deleted"
            com.lynx.canvas.KryptonLLog.i(r1, r0)     // Catch: java.lang.Throwable -> L48
            java.util.ArrayList<java.lang.String> r0 = r2.LJJIJIL     // Catch: java.lang.Throwable -> L48
            java.util.Iterator r1 = r0.iterator()     // Catch: java.lang.Throwable -> L48
        L2f:
            boolean r0 = r1.hasNext()     // Catch: java.lang.Throwable -> L48
            if (r0 == 0) goto L46
            java.lang.Object r0 = r1.next()     // Catch: java.lang.Throwable -> L48
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L48
            LJIIIZ(r0)     // Catch: java.lang.Throwable -> L48
            goto L2f
        L3f:
            java.lang.String r1 = "KryptonMediaRecorder"
            java.lang.String r0 = "Media recorder destroy with 1 video files not deleted"
            com.lynx.canvas.KryptonLLog.i(r1, r0)     // Catch: java.lang.Throwable -> L48
        L46:
            monitor-exit(r2)
            return
        L48:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.canvas.recorder.KryptonDefaultMediaRecorder.destroy(boolean):void");
    }

    public final void LJIIJJI(boolean z) {
        ByteBuffer[] outputBuffers;
        long jLJIIIIZZ;
        MediaCodec mediaCodec = this.LJIIZILJ;
        if (mediaCodec == null || (outputBuffers = mediaCodec.getOutputBuffers()) == null) {
            return;
        }
        while (true) {
            int iDequeueOutputBuffer = this.LJIIZILJ.dequeueOutputBuffer(this.LJIILL, 0L);
            if (iDequeueOutputBuffer < 0) {
                if (iDequeueOutputBuffer != -3) {
                    if (iDequeueOutputBuffer != -2) {
                        if (iDequeueOutputBuffer != -1) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("unexpected result from encoder.dequeueOutputBuffer: ");
                            sb.append(iDequeueOutputBuffer);
                            KryptonLLog.w("KryptonMediaRecorder", StringBuilderCache.release(sb));
                        } else if (!z) {
                            return;
                        }
                    } else {
                        LJIJJ(false);
                    }
                } else {
                    outputBuffers = this.LJIIZILJ.getOutputBuffers();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("encoder output buffer length:");
                    sb2.append(outputBuffers.length);
                    KryptonLLog.i("KryptonMediaRecorder", StringBuilderCache.release(sb2));
                }
            } else {
                ByteBuffer byteBuffer = outputBuffers[iDequeueOutputBuffer];
                if (byteBuffer != null) {
                    MediaCodec.BufferInfo bufferInfo = this.LJIILL;
                    if ((bufferInfo.flags & 2) != 0) {
                        bufferInfo.size = 0;
                    }
                    if (this.LJIJJ && bufferInfo.size > 0) {
                        byteBuffer.position(bufferInfo.offset);
                        MediaCodec.BufferInfo bufferInfo2 = this.LJIILL;
                        byteBuffer.limit(bufferInfo2.offset + bufferInfo2.size);
                        MediaCodec.BufferInfo bufferInfo3 = this.LJIILL;
                        synchronized (this) {
                            if (this.LJJ && this.LJJIFFI != 0) {
                                jLJIIIIZZ = this.LJJI;
                            } else {
                                jLJIIIIZZ = (LJIIIIZZ() - this.LJJIJIIJI) - this.LJJIIZI;
                            }
                        }
                        bufferInfo3.presentationTimeUs = jLJIIIIZZ;
                        if (!this.LJIJJLI) {
                            MediaCodec.BufferInfo bufferInfo4 = this.LJIILL;
                            long j = bufferInfo4.presentationTimeUs;
                            long j2 = this.LJJIJ;
                            if (j <= j2) {
                                bufferInfo4.presentationTimeUs = j2 + 8000;
                            }
                            this.LJJIJ = bufferInfo4.presentationTimeUs;
                            this.LJIJI.writeSampleData(this.LJJIIJZLJL, byteBuffer, bufferInfo4);
                        }
                    }
                    this.LJIIZILJ.releaseOutputBuffer(iDequeueOutputBuffer, false);
                    if ((this.LJIILL.flags & 4) != 0) {
                        if (!z) {
                            KryptonLLog.w("KryptonMediaRecorder", "reached end of stream unexpectedly");
                            return;
                        }
                        return;
                    }
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("encoderOutputBuffer ");
                    sb3.append(iDequeueOutputBuffer);
                    sb3.append(" was null");
                    throw new RuntimeException(StringBuilderCache.release(sb3));
                }
            }
        }
    }

    public KryptonDefaultMediaRecorder(Delegate delegate, Invoker invoker) {
        if (delegate != null) {
            this.LJJIJLIJ = delegate;
            this.LJJIJL = invoker;
            return;
        }
        throw new IllegalArgumentException("KryptonDefaultMediaRecorder delegate must be set.");
    }

    public final void LJIILL(String str, String str2) {
        synchronized (this) {
            if (str != null) {
                LJIIIZ(str);
            }
        }
        InterfaceC1793070weU interfaceC1793070weU = this.LIZ;
        if (interfaceC1793070weU != null) {
            ((MediaRecorder) interfaceC1793070weU).LIZIZ(str2);
        }
    }

    @Override // com.lynx.canvas.KryptonMediaRecorder
    public final void onAudioSample(ByteBuffer byteBuffer, int i) throws MediaCodec.CryptoException {
        MediaCodec mediaCodec = this.LJIJ;
        if (mediaCodec == null) {
            return;
        }
        try {
            int iDequeueInputBuffer = mediaCodec.dequeueInputBuffer(0L);
            if (iDequeueInputBuffer < 0) {
                KryptonLLog.w("KryptonMediaRecorder", "no input buffer, audio data dropped");
                return;
            }
            ByteBuffer byteBuffer2 = this.LJIJ.getInputBuffers()[iDequeueInputBuffer];
            byteBuffer2.clear();
            byteBuffer.position(0).limit(i);
            byteBuffer2.put(byteBuffer);
            long j = this.LJJIFFI;
            long j2 = (1000000 * j) / this.LJIIIZ;
            this.LJJI = j2;
            this.LJJIFFI = j + (i >> 2);
            this.LJIJ.queueInputBuffer(iDequeueInputBuffer, 0, i, j2, 0);
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onAudioSample exception ");
            sb.append(e.toString());
            KryptonLLog.w("KryptonMediaRecorder", StringBuilderCache.release(sb));
        }
    }

    @Override // com.lynx.canvas.KryptonMediaRecorder
    public final synchronized void LIZIZ(int i, int i2, int i3) {
        if (i < 0) {
            this.LJJ = false;
            return;
        }
        this.LJIIIIZZ = i;
        this.LJII = i2;
        this.LJIIIZ = i3;
        this.LJJ = true;
    }

    public static int LJIJJLI(int i, Range range, int i2, int i3) {
        if (range != null) {
            if (i > ((Integer) range.getUpper()).intValue()) {
                return ((Integer) range.getUpper()).intValue();
            }
            if (i < ((Integer) range.getLower()).intValue()) {
                return ((Integer) range.getLower()).intValue();
            }
        } else {
            if (i > i3) {
                return i3;
            }
            if (i < i2) {
                return i2;
            }
        }
        return i;
    }

    @Override // com.lynx.canvas.KryptonMediaRecorder
    public final synchronized void LJFF(String str, int i, int i2, int i3, int i4, int i5) {
        this.LIZIZ = str;
        this.LJI = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = i4;
        this.LJFF = i5;
        this.LJIIJ = true;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("configVideo for ");
        sb.append(Build.MODEL);
        sb.append(", width: ");
        sb.append(this.LIZJ);
        sb.append(", height: ");
        sb.append(this.LIZLLL);
        sb.append(", bps: ");
        sb.append(this.LJ);
        sb.append(", fps: ");
        sb.append(this.LJFF);
        KryptonLLog.i("KryptonMediaRecorder", StringBuilderCache.release(sb));
    }

    public static boolean LJII(MediaExtractor mediaExtractor, MediaMuxer mediaMuxer, C1793020weP c1793020weP, ByteBuffer byteBuffer, int i, int i2) {
        mediaExtractor.selectTrack(i);
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        int i3 = 0;
        long j = 0;
        int i4 = 0;
        boolean z = false;
        long j2 = 0;
        while (true) {
            C1793050weS[] c1793050weSArr = c1793020weP.LIZ;
            if (i4 < c1793050weSArr.length) {
                C1793050weS c1793050weS = c1793050weSArr[i4];
                StringBuilder sb = StringBuilderCache.get();
                sb.append("start time ");
                sb.append(c1793050weS.LIZ);
                sb.append(", end time");
                sb.append(c1793050weS.LIZIZ);
                KryptonLLog.i("KryptonMediaRecorder", StringBuilderCache.release(sb));
                mediaExtractor.seekTo(c1793050weS.LIZ, i3);
                long j3 = -1;
                while (true) {
                    int sampleData = mediaExtractor.readSampleData(byteBuffer, i3);
                    if (sampleData < 0) {
                        mediaExtractor.unselectTrack(i);
                        break;
                    }
                    long sampleTime = mediaExtractor.getSampleTime();
                    int sampleFlags = mediaExtractor.getSampleFlags();
                    if (sampleTime > c1793050weS.LIZIZ) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("presentationTimeUs > endTime ");
                        sb2.append(sampleTime);
                        sb2.append(" > ");
                        sb2.append(c1793050weS.LIZIZ);
                        KryptonLLog.i("KryptonMediaRecorder", StringBuilderCache.release(sb2));
                        break;
                    }
                    if (c1793050weS.LIZJ == -1) {
                        c1793050weS.LIZ = sampleTime;
                        c1793050weS.LIZJ = j2;
                    }
                    long j4 = c1793050weS.LIZ;
                    if (sampleTime < j4) {
                        mediaExtractor.advance();
                    } else {
                        long j5 = (sampleTime - j4) + c1793050weS.LIZJ;
                        if (j5 < j) {
                            mediaExtractor.advance();
                        } else {
                            i3 = 0;
                            bufferInfo.offset = 0;
                            bufferInfo.size = sampleData;
                            bufferInfo.flags = sampleFlags;
                            bufferInfo.presentationTimeUs = j5;
                            mediaMuxer.writeSampleData(i2, byteBuffer, bufferInfo);
                            mediaExtractor.advance();
                            j = j5;
                            z = true;
                            j3 = sampleTime;
                        }
                    }
                    i3 = 0;
                }
                if (j3 != -1) {
                    j2 += j3 - c1793050weS.LIZ;
                } else {
                    c1793050weS.LIZ = c1793050weS.LIZIZ;
                }
                i4++;
                i3 = 0;
            } else {
                return z;
            }
        }
    }
}
