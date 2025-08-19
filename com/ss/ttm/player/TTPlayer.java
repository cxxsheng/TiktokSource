package com.ss.ttm.player;

import X.AbstractC469300ILt;
import X.C0IM5;
import X.C0IQJ;
import X.C1774100w9t;
import X.C1783120wOR;
import X.C469290ILs;
import X.C779030UaQ;
import X.InterfaceC1783170wOW;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.ttm.player.MediaPlayer;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes48.dex */
public class TTPlayer {
    public static int LJFF;
    public static int[] LJI;
    public static String LJII;
    public static final String LJIIIIZZ;
    public long LIZ;
    public InterfaceC1783170wOW LIZIZ = null;
    public FrameMetadataListener LIZJ;
    public MediaPlayer.OnScreenshotListener LIZLLL;
    public StrategyParamsTransport LJ;
    public long mMediaDataSource;

    public static final native void _close(long j);

    private final native long _create(Context context, long j, String str);

    public static final native String _getAppPath();

    public static final native int _getCurrentPosition(long j);

    public static final native long _getDemuxerFactory(int i);

    public static final native double _getDoubleValue(long j, int i, double d);

    public static final native int _getDuration(long j);

    public static final native float _getFloatValue(long j, int i, float f);

    public static final native int _getIntValue(long j, int i, int i2);

    public static final native Object _getJObjectValue(long j, int i);

    public static final native long _getLongValue(long j, int i, long j2);

    public static final native Object[] _getStreamInfo(long j);

    public static final native String _getStringValue(long j, int i);

    public static final native String _getSubtitleContent(long j, int i);

    public static final native int _getVideoHeight(long j);

    public static final native int _getVideoWidth(long j);

    public static final native int _isLooping(long j);

    public static final native int _isPlaying(long j);

    public static final native void _mouseEvent(long j, int i, int i2, int i3);

    public static final native int _pause(long j);

    public static final native int _preDemux(long j);

    public static final native int _prepare(long j);

    public static final native int _registerNativeMdl(long j);

    public static final native void _registerPlayerInfo();

    public static final native void _release(long j);

    public static final native int _reset(long j);

    public static final native void _rotateCamera(long j, float f, float f2);

    public static final native int _seek(long j, int i);

    public static final native int _seek2(long j, int i, int i2);

    public static final native void _setABRStrategy(long j, ABRStrategy aBRStrategy);

    public static final native void _setAIBarrageInfo(long j, MaskInfo maskInfo);

    public static final native void _setAudioProcessor(long j, AudioProcessor audioProcessor);

    public static final native void _setDataSource(long j, IMediaDataSource iMediaDataSource);

    public static final native void _setDataSource(long j, String str);

    public static final native void _setDataSourceFd(long j, int i);

    public static final native int _setDoubleValue(long j, int i, double d);

    public static final native int _setFloatValue(long j, int i, float f);

    public static final native int _setFloatValueArray(long j, int[] iArr, float[] fArr);

    public static final native void _setGlobalIntForKey(int i, int i2);

    public static final native void _setGlobalStringForKey(int i, String str);

    public static final native int _setIntValue(long j, int i, int i2);

    public static final native int _setIntValueArray(long j, int[] iArr, int[] iArr2);

    public static final native void _setLoadControl(long j, LoadControl loadControl);

    public static final native int _setLongValue(long j, int i, long j2);

    public static final native int _setLongValueArray(long j, int[] iArr, long[] jArr);

    public static final native void _setLooping(long j, int i);

    public static final native void _setMaskInfo(long j, MaskInfo maskInfo);

    public static final native void _setMediaTransport(long j, MediaTransport mediaTransport);

    public static final native int _setStringValue(long j, int i, String str);

    public static final native int _setStringValueArray(long j, int[] iArr, String[] strArr);

    public static final native void _setSubInfo(long j, SubInfo subInfo);

    public static final native void _setSupportFormatNB(int i);

    public static final native void _setSupprotSampleRates(int[] iArr, int i);

    public static final native int _setSurfaceValue(long j, long j2);

    public static final native void _setTraitObject(long j, int i, int i2, TraitObject traitObject);

    public static final native int _setVideoSurface(long j, Surface surface);

    public static final native int _setVideoSurfaceTimeout(long j, Surface surface, int i);

    public static final native void _setVolume(long j, float f, float f2);

    public static final native int _setupMediaCodec(long j);

    public static final native int _start(long j);

    public static final native void _stop(long j);

    public static final native void _switchStream(long j, int i, int i2);

    public static final native void _takeScreenshot(long j);

    public static final String getCrashPath() {
        return null;
    }

    public static int getVC2DecPoolSize() {
        return TTPlayerConfiger.getValue(42, 0);
    }

    public static int getVC2StackSizeValue() {
        return TTPlayerConfiger.getValue(40, 0);
    }

    public static int getVC2ThreadPriorityValue() {
        return TTPlayerConfiger.getValue(35, 0);
    }

    public static int isEnableVC2DecPool() {
        return TTPlayerConfiger.getValue(41, false) ? 1 : 0;
    }

    public static int isEnableVC2ThreadPriority() {
        return TTPlayerConfiger.getValue(34, false) ? 1 : 0;
    }

    public static int isEnableVC2ThreadPriorityLite() {
        return TTPlayerConfiger.getValue(36, false) ? 1 : 0;
    }

    public static int isUseThreadV2() {
        return TTPlayerConfiger.getValue(38, 0);
    }

    public static int isUsedThreadPool() {
        return TTPlayerConfiger.getValue(24, false) ? 1 : 0;
    }

    public static int isVC2StackSizeOpt() {
        return TTPlayerConfiger.getValue(39, 0);
    }

    public final void LJJJJIZL() {
        _setupMediaCodec(this.LIZ);
    }

    public final void LJJJJLI() {
        _takeScreenshot(this.LIZ);
    }

    public static int getThreadPoolStackSize() {
        return TTPlayerConfiger.getValue(25, 32);
    }

    public final void LIZ() {
        long j = this.LIZ;
        if (j == 0) {
            return;
        }
        _close(j);
    }

    public final void LJIIJJI() {
        long j = this.LIZ;
        if (j == 0) {
            return;
        }
        _pause(j);
    }

    public final int LJIIL() {
        long j = this.LIZ;
        if (j == 0) {
            return -1;
        }
        return _preDemux(j);
    }

    public final void LJIILIIL() {
        long j = this.LIZ;
        if (j == 0) {
            return;
        }
        _prepare(j);
    }

    public final void LJIILJJIL() {
        long j = this.LIZ;
        if (j == 0) {
            return;
        }
        _setVideoSurface(j, null);
    }

    public final void LJIILLIIL() {
        long j = this.LIZ;
        if (j == 0) {
            return;
        }
        _reset(j);
    }

    public final void LJJJJJ() {
        long j = this.LIZ;
        if (j == 0) {
            return;
        }
        _start(j);
    }

    public final void LJJJJJL() {
        long j = this.LIZ;
        if (j != 0) {
            _stop(j);
        }
    }

    public static void LIZIZ() {
        if (LJFF == 0) {
            int[] iArr = new int[20];
            LJI = iArr;
            int i = 0;
            do {
                iArr[i] = AudioFormats.LIZ[i];
                i++;
            } while (i < 17);
            LJFF = 17;
            _setSupprotSampleRates(LJI, 17);
        }
    }

    public static boolean isIPPlayer() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mIsIPCPlayer:");
        sb.append(false);
        StringBuilderCache.release(sb);
        return false;
    }

    static {
        LJIIIIZZ = "";
        synchronized (TTPlayer.class) {
            C1774100w9t.LIZ();
            LJIIIIZZ = C1774100w9t.LJ;
            try {
                LIZIZ();
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.ttp", "<clinit>", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                String str = C1774100w9t.LIZJ;
                if (str != null) {
                    throw new UnsatisfiedLinkError(str);
                }
                throw e;
            }
        }
    }

    public final void LJIILL() {
        C0IQJ.LIZJ(this, "TTPlayerJava", String.format(Locale.US, "release TTPlayer:%x", Long.valueOf(this.LIZ)));
        long j = this.LIZ;
        if (j != 0) {
            _release(j);
            this.LIZ = 0L;
        }
        this.LIZIZ = null;
        this.LIZLLL = null;
    }

    public final MediaPlayer.TrackInfo[] LJIIIZ() {
        StreamInfo[] streamInfoArr = (StreamInfo[]) _getStreamInfo(this.LIZ);
        if (streamInfoArr != null && streamInfoArr.length != 0) {
            int length = streamInfoArr.length;
            MediaPlayer.TrackInfo[] trackInfoArr = new MediaPlayer.TrackInfo[length];
            for (int i = 0; i < length; i++) {
                StreamInfo streamInfo = streamInfoArr[i];
                streamInfo.getClass();
                C779030UaQ c779030UaQ = new C779030UaQ();
                c779030UaQ.LIZ(streamInfo.LIZIZ, "track-id");
                c779030UaQ.LIZ(streamInfo.LIZLLL, "frame-rate");
                c779030UaQ.LIZ(streamInfo.LJ, "bitrate");
                c779030UaQ.LIZ(streamInfo.LJFF, "width");
                c779030UaQ.LIZ(streamInfo.LJI, "height");
                c779030UaQ.LIZ(streamInfo.LJII, "sample-rate");
                c779030UaQ.LIZ(streamInfo.LJIIIIZZ, "channel-count");
                ((HashMap) c779030UaQ.LIZ).put("duration", Long.valueOf(streamInfo.LJIIIZ));
                ((HashMap) c779030UaQ.LIZ).put("rotation", Long.valueOf(streamInfo.LJIIJ));
                ((HashMap) c779030UaQ.LIZ).put("codec-name", streamInfo.LIZJ);
                trackInfoArr[i] = new MediaPlayer.TrackInfo(streamInfo.LIZ, c779030UaQ);
            }
            return trackInfoArr;
        }
        return null;
    }

    public static long LIZJ(int i) {
        return _getDemuxerFactory(i);
    }

    public static int registerNativeMdl(long j) {
        return _registerNativeMdl(j);
    }

    public final Object LJI(int i) {
        return _getJObjectValue(this.LIZ, i);
    }

    public final String LJIIIIZZ(int i) {
        return _getSubtitleContent(this.LIZ, i);
    }

    public final void LJIJ(int i) {
        _seek(this.LIZ, i);
    }

    public final void LJJIJIL(int i) {
        _setLooping(this.LIZ, i);
    }

    public final void takeScreenshotComplete(Bitmap bitmap) {
        MediaPlayer.OnScreenshotListener onScreenshotListener = this.LIZLLL;
        if (onScreenshotListener != null) {
            onScreenshotListener.onTakeScreenShotCompletion(bitmap);
        }
    }

    public final String LJII(int i) {
        if (i == 1095) {
            return LJIIIIZZ;
        }
        return _getStringValue(this.LIZ, i);
    }

    public final void LJIJJ(ABRStrategy aBRStrategy) {
        long j = this.LIZ;
        if (j != 0) {
            _setABRStrategy(j, aBRStrategy);
        }
    }

    public final void LJIJJLI(MaskInfo maskInfo) {
        long j = this.LIZ;
        if (j != 0) {
            _setAIBarrageInfo(j, maskInfo);
        }
    }

    public final void LJIL(AudioProcessor audioProcessor) {
        long j = this.LIZ;
        if (j != 0) {
            _setAudioProcessor(j, audioProcessor);
        }
    }

    public final void LJJ(IMediaDataSource iMediaDataSource) {
        long j = this.LIZ;
        if (j != 0) {
            _setDataSource(j, iMediaDataSource);
        }
    }

    public final void LJJI(String str) {
        long j = this.LIZ;
        if (j != 0) {
            _setDataSource(j, str);
        }
    }

    public final void LJJIFFI(int i) {
        long j = this.LIZ;
        if (j != 0) {
            _setDataSourceFd(j, i);
        }
    }

    public final void LJJIJ(LoadControl loadControl) {
        long j = this.LIZ;
        if (j != 0) {
            _setLoadControl(j, loadControl);
        }
    }

    public final void LJJIJL(MaskInfo maskInfo) {
        long j = this.LIZ;
        if (j != 0) {
            _setMaskInfo(j, maskInfo);
        }
    }

    public final void LJJIJLIJ(MediaTransport mediaTransport) {
        long j = this.LIZ;
        if (j != 0) {
            _setMediaTransport(j, mediaTransport);
        }
    }

    public final void LJJIL(long j) {
        _setIntValue(this.LIZ, 16, (int) j);
    }

    public final void LJJJI(SubInfo subInfo) {
        long j = this.LIZ;
        if (j != 0) {
            _setSubInfo(j, subInfo);
        }
    }

    public String getStrategyParams(String str) {
        String strategyParams = "none";
        try {
            StrategyParamsTransport strategyParamsTransport = this.LJ;
            if (strategyParamsTransport != null) {
                strategyParams = strategyParamsTransport.getStrategyParams(str);
                return strategyParams;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.ttm2.pl.ttp", "getStrategyParams", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return strategyParams;
    }

    public void receiveBinarySei(ByteBuffer byteBuffer) {
        try {
            FrameMetadataListener frameMetadataListener = this.LIZJ;
            if (frameMetadataListener != null) {
                frameMetadataListener.receiveBinarySei(byteBuffer);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.ttm2.pl.ttp", "receiveBinarySei", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public static final void LJJIIJ(int i, int i2) {
        _setGlobalIntForKey(i, i2);
    }

    public static final void LJJIIJZLJL(int i, String str) {
        _setGlobalStringForKey(i, str);
    }

    public final float LIZLLL(int i, float f) {
        return _getFloatValue(this.LIZ, i, f);
    }

    public final void LJIIZILJ(float f, float f2) {
        _rotateCamera(this.LIZ, f, f2);
    }

    public final void LJIJI(int i, int i2) {
        _seek2(this.LIZ, i, i2);
    }

    public final int LJJII(int i, float f) {
        return _setFloatValue(this.LIZ, i, f);
    }

    public final int LJJIII(int[] iArr, float[] fArr) {
        return _setFloatValueArray(this.LIZ, iArr, fArr);
    }

    public final int LJJIIZI(int[] iArr, int[] iArr2) {
        return _setIntValueArray(this.LIZ, iArr, iArr2);
    }

    public final int LJJIJIIJI(int i, long j) {
        return _setLongValue(this.LIZ, i, j);
    }

    public final int LJJIJIIJIL(int[] iArr, long[] jArr) {
        return _setLongValueArray(this.LIZ, iArr, jArr);
    }

    public final int LJJIZ(int i, String str) {
        return _setStringValue(this.LIZ, i, str);
    }

    public final int LJJJ(int[] iArr, String[] strArr) {
        return _setStringValueArray(this.LIZ, iArr, strArr);
    }

    public final void LJJJJI(float f, float f2) {
        _setVolume(this.LIZ, f, f2);
    }

    public final void LJJJJL(int i, int i2) {
        _switchStream(this.LIZ, i, i2);
    }

    public final long LJFF(int i, long j) {
        if (i == 50) {
            return this.LIZ;
        }
        return _getLongValue(this.LIZ, i, j);
    }

    public final void LJJJJ(int i, Surface surface) {
        long j = this.LIZ;
        if (j != 0) {
            _setVideoSurfaceTimeout(j, surface, i);
        }
    }

    public final void LJJJIL(int i, TraitObject traitObject) {
        int iVersion;
        if (this.LIZ != 0) {
            if (traitObject != null) {
                iVersion = traitObject.version();
            } else {
                iVersion = -1;
            }
            _setTraitObject(this.LIZ, i, iVersion, traitObject);
        }
    }

    public void onAbrDecisionInfo(long j, String str) {
        try {
            FrameMetadataListener frameMetadataListener = this.LIZJ;
            if (frameMetadataListener != null) {
                frameMetadataListener.onAbrDecisionInfo(j, str);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.ttm2.pl.ttp", "onAbrDecisionInfo", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public final int LJJIIZ(int i, int i2) {
        if (i == 111) {
            int[] iArr = new int[19];
            int i3 = 0;
            int i4 = 0;
            do {
                if (((1 << i3) & i2) == 0) {
                    iArr[i4] = C0IM5.LIZ[i3];
                    i4++;
                }
                i3++;
            } while (i3 < 19);
            _setSupprotSampleRates(iArr, i4);
            return 0;
        }
        return _setIntValue(this.LIZ, i, i2);
    }

    public final int LJ(int i, int i2) {
        if (i != 11) {
            if (i != 51) {
                switch (i) {
                    case 1:
                        return _getDuration(this.LIZ);
                    case 2:
                        return _getCurrentPosition(this.LIZ);
                    case 3:
                        return _getVideoWidth(this.LIZ);
                    case 4:
                        return _getVideoHeight(this.LIZ);
                    case 5:
                        return _isLooping(this.LIZ);
                    case 6:
                        return _isPlaying(this.LIZ);
                    default:
                        return _getIntValue(this.LIZ, i, i2);
                }
            }
            return 0;
        }
        return _getIntValue(this.LIZ, i, i2);
    }

    public final void LJIIJ(int i, int i2, int i3) {
        _mouseEvent(this.LIZ, i, i2, i3);
    }

    public void frameDTSNotify(int i, long j, long j2) {
        try {
            FrameMetadataListener frameMetadataListener = this.LIZJ;
            if (frameMetadataListener != null) {
                frameMetadataListener.frameDTSNotify(i, j2, j);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.ttm2.pl.ttp", "frameDTSNotify", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public void updateFrameTerminatedDTS(int i, long j, long j2) {
        try {
            FrameMetadataListener frameMetadataListener = this.LIZJ;
            if (frameMetadataListener != null) {
                frameMetadataListener.updateFrameTerminatedDTS(i, j, j2);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.ttm2.pl.ttp", "updateFrameTerminatedDTS", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public final void onLogInfo(int i, int i2, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("type:");
        sb.append(i);
        sb.append(" code:");
        sb.append(i2);
        sb.append(str);
        StringBuilderCache.release(sb);
        InterfaceC1783170wOW interfaceC1783170wOW = this.LIZIZ;
        if (interfaceC1783170wOW != null) {
            try {
                ((C1783120wOR) interfaceC1783170wOW).LIZJ.onPlayLogInfo(i, i2, str);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.ttm2.pl.ttp", "oli", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public TTPlayer(Context context, long j, C469290ILs c469290ILs) throws Exception {
        long jLIZIZ;
        AbstractC469300ILt abstractC469300ILt = c469290ILs.LIZ;
        if (abstractC469300ILt == null) {
            jLIZIZ = 0;
        } else {
            jLIZIZ = abstractC469300ILt.LIZIZ();
        }
        long j_create = _create(context, jLIZIZ, LJII);
        this.LIZ = j_create;
        C0IQJ.LIZJ(this, "TTPlayerJava", String.format(Locale.US, "create TTPlayer:%x", Long.valueOf(j_create)));
        if (this.LIZ != 0) {
        } else {
            throw new Exception("create native player is fail.");
        }
    }

    public void didReceivePacket(int i, long j, long j2, Map<Integer, String> map) {
        try {
            FrameMetadataListener frameMetadataListener = this.LIZJ;
            if (frameMetadataListener != null) {
                frameMetadataListener.didReceivePacket(i, j, j2, map);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.ttm2.pl.ttp", "didReceivePacket", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public void onFrameAboutToBeRendered(int i, long j, long j2, Map<Integer, String> map) {
        try {
            FrameMetadataListener frameMetadataListener = this.LIZJ;
            if (frameMetadataListener != null) {
                frameMetadataListener.onFrameAboutToBeRendered(i, j, j2, map);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.ttm2.pl.ttp", "onFrameAboutToBeRendered", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public void willRenderFrame(int i, long j, long j2, String str) {
        try {
            FrameMetadataListener frameMetadataListener = this.LIZJ;
            if (frameMetadataListener != null) {
                frameMetadataListener.willRenderFrame(i, j, j2, str);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.ttm2.pl.ttp", "willRenderFrame", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public void onNotify(int i, int i2, int i3, String str) {
        try {
            InterfaceC1783170wOW interfaceC1783170wOW = this.LIZIZ;
            if (interfaceC1783170wOW != null) {
                C1783120wOR c1783120wOR = (C1783120wOR) interfaceC1783170wOW;
                boolean zReplay = CallbackContextCarrier.replay(c1783120wOR._async_context);
                try {
                    c1783120wOR.LIZJ.onPlayerNotify(i, i2, i3, str);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.ttm2.pl.ttp", "ono", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }
}
