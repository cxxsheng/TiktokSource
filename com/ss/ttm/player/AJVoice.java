package com.ss.ttm.player;

import X.C0IQJ;
import X.C1784820wRB;
import X.C1A16;
import X.C2215071Bfy;
import X.C2215081Bfz;
import X.C2215091Bg0;
import X.C2215121Bg3;
import X.C2215151Bg6;
import X.C437620Gz7;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.os.Build;
import android.os.ConditionVariable;
import android.os.SystemClock;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.ttm.player.AJVoice;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Locale;
import java.util.concurrent.LinkedBlockingQueue;

/* loaded from: classes43.dex */
public class AJVoice implements AudioTrack.OnPlaybackPositionUpdateListener {
    public static final int LJJJZ = Build.VERSION.SDK_INT;
    public static boolean LJJL;
    public static String LJJLI;
    public AudioTrack LIZ;
    public Context LIZIZ;
    public int LJI;
    public AudioManager LJII;
    public int LJIIIIZZ;
    public int LJIIJJI;
    public byte[] LJIILIIL;
    public float[] LJIILJJIL;
    public Method LJIILLIIL;
    public int LJIIZILJ;
    public int LJIJ;
    public int LJIJI;
    public long LJIJJ;
    public long LJIJJLI;
    public long LJIL;
    public long LJJI;
    public C2215081Bfz LJJII;
    public ConditionVariable LJJIII;
    public int LJJIIJ;
    public ByteBuffer LJJIIZI;
    public boolean LJJIJ;
    public long LJJIJIIJI;
    public int LJJIJIIJIL;
    public int LJJIJIL;
    public C2215071Bfy LJJIJL;
    public boolean LJJIJLIJ;
    public boolean LJJIL;
    public int LJJIZ;
    public int LJJJ;
    public int LJJJI;
    public int LJJJIL;
    public C437620Gz7 LJJJJ;
    public boolean LJJJJI;
    public int LJJJJIZL;
    public boolean LJJJJJL;
    public boolean LJJJJL;
    public C2215091Bg0 LJJJJLI;
    public boolean LJJJJZ;
    public boolean LJJJJZI;
    public boolean LJJJLIIL;
    public C2215151Bg6 LJJJLL;
    public boolean LJJJLZIJ;
    public long mNativeObject;
    public int LIZJ = 2048;
    public int LIZLLL = 44100;
    public int LJ = 2;
    public int LJFF = 2;
    public int LJIIIZ = 2;
    public float LJIIJ = -1.0f;
    public volatile boolean LJIIL = true;
    public int LJIILL = -1;
    public long LJJ = -9223372036854775807L;
    public int LJJIFFI = 3;
    public int LJJIIJZLJL = -1;
    public int LJJIIZ = -1;
    public float LJJJJJ = 1.0f;
    public int LJJJJLL = -1;

    public static native void _onSysVolumeChange(long j, int i);

    @Override // android.media.AudioTrack.OnPlaybackPositionUpdateListener
    public final void onMarkerReached(AudioTrack audioTrack) {
    }

    @Override // android.media.AudioTrack.OnPlaybackPositionUpdateListener
    public final void onPeriodicNotification(AudioTrack audioTrack) {
    }

    public int getErrorOccurred() {
        return this.LJJJ;
    }

    public ByteBuffer getPCMFrameBuffer() {
        return this.LJJIIZI;
    }

    public int getTrackBufferSize() {
        return this.LJIIZILJ;
    }

    public int getSessionId() {
        AudioTrack audioTrack;
        int i = this.LJJIIJZLJL;
        if (i == -1 && (audioTrack = this.LIZ) != null) {
            return audioTrack.getAudioSessionId();
        }
        return i;
    }

    public final long LJFF() {
        return ((this.LJIJJLI / LIZLLL(this.LJIIIZ, this.LJ)) * 1000) / this.LIZLLL;
    }

    public int getBufferCacheMS() {
        if (this.LIZ == null) {
            return -1;
        }
        return (int) (LJFF() - ((LJ() * 1000) / this.LIZLLL));
    }

    public String getCurrentAudioOutputDeviceName() {
        AudioDeviceInfo routedDevice;
        AudioTrack audioTrack = this.LIZ;
        if (audioTrack == null || (routedDevice = audioTrack.getRoutedDevice()) == null) {
            return "";
        }
        return routedDevice.getProductName().toString();
    }

    public int getCurrentAudioOutputDeviceType() {
        AudioDeviceInfo routedDevice;
        AudioTrack audioTrack = this.LIZ;
        if (audioTrack == null || (routedDevice = audioTrack.getRoutedDevice()) == null) {
            return 0;
        }
        return routedDevice.getType();
    }

    public int getMaxVolume() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getMaxVolume:");
        sb.append(this.LJIIJJI);
        StringBuilderCache.release(sb);
        return this.LJIIJJI;
    }

    public int getUnderRunCount() {
        AudioTrack audioTrack;
        if (Build.VERSION.SDK_INT >= 24 && (audioTrack = this.LIZ) != null) {
            return audioTrack.getUnderrunCount();
        }
        return -1;
    }

    public final long LJ() {
        int playState = this.LIZ.getPlayState();
        if (playState == 1) {
            return 0L;
        }
        long playbackHeadPosition = this.LIZ.getPlaybackHeadPosition() & 4294967295L;
        if (playbackHeadPosition == 0 && this.LJIL > 0 && playState == 3) {
            if (this.LJJ == -9223372036854775807L) {
                this.LJJ = SystemClock.elapsedRealtime();
            }
            return this.LJIL;
        }
        this.LJJ = -9223372036854775807L;
        this.LJIL = playbackHeadPosition;
        return playbackHeadPosition;
    }

    public final boolean LJI() {
        if (this.LJJ != -9223372036854775807L && this.LJIJJLI > 0 && SystemClock.elapsedRealtime() - this.LJJ >= 200) {
            return true;
        }
        return false;
    }

    public int getEOSDelayMs() {
        long j;
        long jLJFF = LJFF();
        long jLJ = (LJ() * 1000) / this.LIZLLL;
        if (getLatency() > 0) {
            j = this.LJIJ - this.LJIJI;
        } else {
            j = 0;
        }
        return (int) ((jLJFF - jLJ) + j);
    }

    public float getVolume() {
        AudioManager audioManager;
        int iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume;
        int iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume = 0;
        if (this.LJIIJ == -1.0f && (audioManager = this.LJII) != null) {
            try {
                iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume = GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume(audioManager, this.LJJIFFI);
            } catch (Exception e) {
                e = e;
            }
            try {
                iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume = GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume(this.LJII, this.LJJIFFI);
                if (iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume < 0) {
                    if (iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume > 0) {
                        return iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume / 4;
                    }
                    return 10.0f;
                }
            } catch (Exception e2) {
                e = e2;
                CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.AJVoice", "gvo", "java/lang/Exception", ProfileManager.VERSION);
                return iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume;
            }
        }
        return iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume;
    }

    public int reconfigPCMFrameBuffer() {
        int i;
        if (this.LJJIJ && (i = this.LJJJJIZL) > 0) {
            if (this.LJJJLIIL) {
                this.LJJIIZI = this.LJJJLL.LIZJ(i);
            }
            if (this.LJJIIZI == null) {
                try {
                    this.LJJIIZI = ByteBuffer.allocateDirect(this.LJJJJIZL);
                    return 0;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.AJVoice", "reconfigPCMFrameBuffer", "java/lang/Exception", ProfileManager.VERSION);
                    C0IQJ.LIZ(this, "JAJVoice", "out of memory error when new audio buffer for audiotrack");
                    return -10;
                }
            }
            return 0;
        }
        return 0;
    }

    public AJVoice() {
        C0IQJ.LIZJ(this, "JAJVoice", "JAJVoice#^");
        this.LJJIIJ = -1;
        if (LJJLI == null) {
            String str = Build.DEVICE;
            LJJLI = str;
            if (str.equals("OnePlus6T")) {
                LJJL = true;
            }
        }
    }

    public final void LIZJ() {
        boolean z;
        try {
            this.LJJIIJ = -1;
            this.LJIL = 0L;
            this.LJJIJIIJI = 0L;
            if (this.LIZ.getPlayState() == 3) {
                this.LIZ.pause();
                z = true;
            } else {
                z = false;
            }
            this.LIZ.flush();
            if (z && this.LIZ.getPlayState() != 3) {
                this.LIZ.play();
            }
            if (this.LJIJJLI > 0) {
                this.LJIJJLI = 0L;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.ttm2.pl.AJVoice", "flushV2", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            this.LJJIL = true;
        }
    }

    public final int LJIIIZ() {
        this.LJIJJLI = 0L;
        this.LJIJ = 0;
        this.LJJ = -9223372036854775807L;
        this.LJIJJ = 0L;
        this.LJIL = 0L;
        this.LJIIJ = -1.0f;
        this.LJJJJLL = -1;
        if (this.LJJIJLIJ && !this.LJJIL) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AudioTrackPool log: reset try pushback AudioTrack: ");
            sb.append(this.LIZ);
            StringBuilderCache.release(sb);
            if (this.LJJIJL.LIZIZ(new C2215121Bg3(this.LIZ, this.LJJIFFI, this.LIZLLL, this.LJIIIIZZ, this.LJIIIZ, this.LJI, this.LJJIZ), this.LJJJJJ) == 0) {
                this.LIZ = null;
            }
        }
        AudioTrack audioTrack = this.LIZ;
        if (audioTrack != null) {
            this.LIZ = null;
            C2215091Bg0 c2215091Bg0 = this.LJJJJLI;
            if (c2215091Bg0 != null) {
                c2215091Bg0.LIZ();
            }
            try {
                audioTrack.flush();
                audioTrack.release();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.AJVoice", "res6", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return LJII();
    }

    public void flush() {
        AudioTrack audioTrack = this.LIZ;
        if (audioTrack == null) {
            return;
        }
        try {
            C2215081Bfz c2215081Bfz = this.LJJII;
            if (c2215081Bfz != null) {
                c2215081Bfz.LJI = 0L;
                c2215081Bfz.LJIILLIIL = 0;
                c2215081Bfz.LJIILL = 0;
                c2215081Bfz.LJII = 0L;
                c2215081Bfz.LIZIZ = null;
                c2215081Bfz.LIZJ = null;
            }
            this.LJJIIJ = -1;
            if (this.LJJIJIL >= 1) {
                this.LJIL = 0L;
                this.LJJIJIIJI = 0L;
            }
            audioTrack.flush();
            this.LJJJJLL = -1;
            if (this.LJIJJLI > 0) {
                this.LJIJJLI = 0L;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.ttm2.pl.AJVoice", "flu", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            this.LJJIL = true;
        }
    }

    public void flushAndStop() throws IllegalStateException {
        this.LJIIL = true;
        this.LJIJJLI = 0L;
        this.LJJ = -9223372036854775807L;
        this.LJIJ = 0;
        this.LJIJJ = 0L;
        this.LJIL = 0L;
        this.LJJIJIIJI = 0L;
        this.LJJIIJ = -1;
        this.LJIIJ = -1.0f;
        this.mNativeObject = 0L;
        this.LIZIZ = null;
        try {
            AudioTrack audioTrack = this.LIZ;
            if (audioTrack != null) {
                audioTrack.stop();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.AJVoice", "flushAndStop", "java/lang/Exception", ProfileManager.VERSION);
            C0IQJ.LIZLLL(this, "JAJVoice", "flushAndStop failed: " + e);
            this.LJJJ = 1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int getAvailableBufferSize() {
        /*
            r12 = this;
            int r0 = r12.LJJJJLL
            if (r0 >= 0) goto L4f
            long r5 = r12.LJIJJLI
            android.media.AudioTrack r0 = r12.LIZ
            int r11 = r0.getPlayState()
            r0 = 1
            r9 = 0
            if (r11 == r0) goto L44
            android.media.AudioTrack r0 = r12.LIZ
            int r0 = r0.getPlaybackHeadPosition()
            long r3 = (long) r0
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r0
            int r1 = X.C1784820wRB.LIZ
            r0 = 29
            if (r1 > r0) goto L54
            int r0 = (r3 > r9 ? 1 : (r3 == r9 ? 0 : -1))
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r0 != 0) goto L52
            long r0 = r12.LJIL
            int r2 = (r0 > r9 ? 1 : (r0 == r9 ? 0 : -1))
            if (r2 <= 0) goto L52
            r0 = 3
            if (r11 != r0) goto L52
            long r1 = r12.LJJ
            int r0 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r0 != 0) goto L42
            long r0 = android.os.SystemClock.elapsedRealtime()
            r12.LJJ = r0
        L42:
            long r9 = r12.LJIL
        L44:
            int r0 = r12.LJJIJIIJIL
            long r0 = (long) r0
            long r9 = r9 * r0
            long r5 = r5 - r9
            int r1 = (int) r5
            int r0 = r12.LJIIZILJ
            int r0 = r0 - r1
            r12.LJJJJLL = r0
        L4f:
            int r0 = r12.LJJJJLL
            return r0
        L52:
            r12.LJJ = r7
        L54:
            long r1 = r12.LJIL
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 <= 0) goto L61
            long r7 = r12.LJJIJIIJI
            r0 = 1
            long r7 = r7 + r0
            r12.LJJIJIIJI = r7
        L61:
            r12.LJIL = r3
            long r1 = r12.LJJIJIIJI
            r0 = 32
            long r1 = r1 << r0
            long r9 = r3 + r1
            goto L44
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttm.player.AJVoice.getAvailableBufferSize():int");
    }

    public int getLatency() {
        if (this.LJJIJIL == 0) {
            LJ();
        }
        if (this.LJIILLIIL != null) {
            long jNanoTime = System.nanoTime() / 1000000;
            if (jNanoTime - this.LJIJJ > 500) {
                try {
                    int iIntValue = ((Integer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.LJIILLIIL, this.LIZ, null)).intValue();
                    this.LJIJ = iIntValue;
                    int iMax = Math.max(iIntValue, 0);
                    this.LJIJ = iMax;
                    if (iMax > 5000) {
                        C0IQJ.LIZLLL(this, "JAJVoice", "Ignoring impossibly large audio latency: " + this.LJIJ);
                        this.LJIJ = 0;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.AJVoice", "getLatency", "java/lang/Exception", ProfileManager.VERSION);
                    this.LJIILLIIL = null;
                }
                this.LJIJJ = jNanoTime;
            }
        }
        return this.LJIJ;
    }

    public void pause() {
        try {
            C2215081Bfz c2215081Bfz = this.LJJII;
            if (c2215081Bfz != null) {
                c2215081Bfz.LJI = 0L;
                c2215081Bfz.LJIILLIIL = 0;
                c2215081Bfz.LJIILL = 0;
                c2215081Bfz.LJII = 0L;
                if (c2215081Bfz.LJIIZILJ == -9223372036854775807L) {
                    c2215081Bfz.LIZJ.LIZ();
                }
            }
            this.LIZ.pause();
            if (this.LJJIJLIJ && this.LJJJJZI) {
                if (this.LJJIJL.LIZIZ(new C2215121Bg3(this.LIZ, this.LJJIFFI, this.LIZLLL, this.LJIIIIZZ, this.LJIIIZ, this.LJI, this.LJJIZ), this.LJJJJJ) == 0) {
                    this.LIZ = null;
                }
            }
            if (this.LJJJLIIL && this.LJJIJ && this.LJJJLZIJ) {
                this.LJJJLL.LIZLLL(this.LJJIIZI);
                this.LJJIIZI = null;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.ttm2.pl.AJVoice", "pau", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            this.LJJIL = true;
            this.LJJJ = 1;
        }
    }

    public void resetQueue() {
        C2215071Bfy c2215071Bfy;
        if (this.LJJIJLIJ && (c2215071Bfy = this.LJJIJL) != null) {
            c2215071Bfy.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AudioTrackPool log: reset queue, size:");
            sb.append(((LinkedBlockingQueue) c2215071Bfy.LIZJ).size());
            C0IQJ.LIZJ(c2215071Bfy, "AudioTrackPool", StringBuilderCache.release(sb));
            if (!c2215071Bfy.LIZJ.isEmpty()) {
                synchronized (c2215071Bfy) {
                    ((LinkedBlockingQueue) c2215071Bfy.LIZJ).size();
                    while (!c2215071Bfy.LIZJ.isEmpty()) {
                        AudioTrack audioTrack = ((C2215121Bg3) ((LinkedBlockingQueue) c2215071Bfy.LIZJ).poll()).LIZ;
                        if (audioTrack != null) {
                            c2215071Bfy.LIZJ(audioTrack);
                        }
                    }
                }
            }
        }
    }

    public int start() {
        if (this.LIZ == null) {
            C0IQJ.LIZ(this, "JAJVoice", "audiotrack start before created");
            return -2;
        }
        this.LJIIL = false;
        try {
            C2215081Bfz c2215081Bfz = this.LJJII;
            if (c2215081Bfz != null) {
                AudioTrack audioTrack = this.LIZ;
                int i = this.LJIIIZ;
                c2215081Bfz.LIZIZ(audioTrack, i, LIZLLL(i, this.LJ), this.LJIIZILJ);
            }
            this.LIZ.play();
            this.LJIILL = -1;
            if (LJJL) {
                this.LJJI = SystemClock.elapsedRealtime();
            }
            return 0;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.ttm2.pl.AJVoice", "st", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("audioTrack start failed = ");
            sb.append(th);
            C0IQJ.LIZ(this, "JAJVoice", StringBuilderCache.release(sb));
            this.LJJIL = true;
            this.LJJJ = 1;
            return -3;
        }
    }

    public void stop() {
        if (this.LJIIL) {
            return;
        }
        this.LJIIL = true;
        try {
            C2215081Bfz c2215081Bfz = this.LJJII;
            if (c2215081Bfz != null) {
                c2215081Bfz.LJI = 0L;
                c2215081Bfz.LJIILLIIL = 0;
                c2215081Bfz.LJIILL = 0;
                c2215081Bfz.LJII = 0L;
                if (c2215081Bfz.LJIIZILJ == -9223372036854775807L) {
                    c2215081Bfz.LIZJ.LIZ();
                }
            }
            this.LIZ.pause();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.ttm2.pl.AJVoice", "sto", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            this.LJJIL = true;
            this.LJJJ = 1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LIZ() {
        /*
            r10 = this;
            boolean r0 = r10.LJJJJZ
            if (r0 == 0) goto L22
            int r1 = r10.LJIIZILJ
            int r0 = r10.LIZJ
            int r0 = java.lang.Math.min(r1, r0)
            r10.LJJJJIZL = r0
        Le:
            int r0 = r10.LJIIIZ
            java.lang.String r8 = "java/lang/OutOfMemoryError"
            r1 = 4
            r9 = -10
            java.lang.String r6 = "out of memory error when new audio buffer for audiotrack"
            java.lang.String r5 = "JAJVoice"
            java.lang.String r4 = "1"
            java.lang.String r3 = "configureDirectBuffer"
            java.lang.String r2 = "c.s.ttm2.pl.AJVoice"
            if (r0 != r1) goto L37
            goto L27
        L22:
            int r0 = r10.LJIIZILJ
            r10.LJJJJIZL = r0
            goto Le
        L27:
            int r0 = r10.LJJJJIZL     // Catch: java.lang.OutOfMemoryError -> L2f
            int r0 = r0 / r1
            float[] r0 = new float[r0]     // Catch: java.lang.OutOfMemoryError -> L2f
            r10.LJIILJJIL = r0     // Catch: java.lang.OutOfMemoryError -> L2f
            goto L37
        L2f:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r8, r4)
            X.C0IQJ.LIZ(r10, r5, r6)
            return r9
        L37:
            boolean r7 = r10.LJJIJ
            if (r7 == 0) goto L41
            int r1 = X.C1784820wRB.LIZ
            r0 = 21
            if (r1 >= r0) goto L49
        L41:
            int r0 = r10.LJJJJIZL     // Catch: java.lang.OutOfMemoryError -> L7c
            byte[] r0 = new byte[r0]     // Catch: java.lang.OutOfMemoryError -> L7c
            r10.LJIILIIL = r0     // Catch: java.lang.OutOfMemoryError -> L7c
            if (r7 == 0) goto L6e
        L49:
            boolean r0 = r10.LJJJLIIL
            if (r0 == 0) goto L57
            X.1Bg6 r1 = r10.LJJJLL
            int r0 = r10.LJJJJIZL
            java.nio.ByteBuffer r0 = r1.LIZJ(r0)
            r10.LJJIIZI = r0
        L57:
            java.nio.ByteBuffer r0 = r10.LJJIIZI
            if (r0 != 0) goto L6e
            int r0 = r10.LJJJJIZL     // Catch: java.lang.Exception -> L64
            java.nio.ByteBuffer r0 = java.nio.ByteBuffer.allocateDirect(r0)     // Catch: java.lang.Exception -> L64
            r10.LJJIIZI = r0     // Catch: java.lang.Exception -> L64
            goto L6e
        L64:
            r1 = move-exception
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r3, r0, r4)
            X.C0IQJ.LIZ(r10, r5, r6)
            return r9
        L6e:
            int r1 = r10.LJIIZILJ
            int r0 = r10.LJJIJIIJIL
            int r1 = r1 / r0
            int r1 = r1 * 1000
            int r0 = r10.LIZLLL
            int r1 = r1 / r0
            r10.LJIJI = r1
            r0 = 0
            return r0
        L7c:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r8, r4)
            X.C0IQJ.LIZ(r10, r5, r6)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttm.player.AJVoice.LIZ():int");
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00d6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.media.AudioTrack LIZIZ() throws java.lang.IllegalArgumentException {
        /*
            r9 = this;
            int r1 = X.C1784820wRB.LIZ
            r0 = 26
            r3 = 0
            r6 = 1
            r2 = -1
            if (r1 < r0) goto L6f
            int r0 = r9.LJJJI
            if (r0 != 0) goto L11
            boolean r0 = r9.LJJJJL
            if (r0 == 0) goto L73
        L11:
            android.media.AudioTrack$Builder r4 = new android.media.AudioTrack$Builder
            r4.<init>()
            android.media.AudioAttributes$Builder r0 = new android.media.AudioAttributes$Builder
            r0.<init>()
            android.media.AudioAttributes$Builder r1 = r0.setUsage(r6)
            int r0 = r9.LJJIIZ
            if (r0 != r2) goto L24
            r0 = 3
        L24:
            android.media.AudioAttributes$Builder r1 = r1.setContentType(r0)
            int r0 = r9.LJJIFFI
            android.media.AudioAttributes$Builder r0 = r1.setLegacyStreamType(r0)
            android.media.AudioAttributes r0 = r0.build()
            android.media.AudioTrack$Builder r4 = r4.setAudioAttributes(r0)
            android.media.AudioFormat$Builder r1 = new android.media.AudioFormat$Builder
            r1.<init>()
            int r0 = r9.LJIIIZ
            android.media.AudioFormat$Builder r1 = r1.setEncoding(r0)
            int r0 = r9.LIZLLL
            android.media.AudioFormat$Builder r1 = r1.setSampleRate(r0)
            int r0 = r9.LJIIIIZZ
            android.media.AudioFormat$Builder r0 = r1.setChannelMask(r0)
            android.media.AudioFormat r0 = r0.build()
            android.media.AudioTrack$Builder r1 = r4.setAudioFormat(r0)
            int r0 = r9.LJIIZILJ
            android.media.AudioTrack$Builder r1 = r1.setBufferSizeInBytes(r0)
            int r0 = r9.LJJIIJZLJL
            if (r0 == r2) goto L60
            r3 = r0
        L60:
            android.media.AudioTrack$Builder r1 = r1.setSessionId(r3)
            int r0 = r9.LJJJI
            android.media.AudioTrack$Builder r0 = r1.setPerformanceMode(r0)
            android.media.AudioTrack r0 = r0.build()
            return r0
        L6f:
            r0 = 21
            if (r1 < r0) goto Lc2
        L73:
            int r0 = r9.LJJJI
            if (r0 != 0) goto L7b
            boolean r0 = r9.LJJJJL
            if (r0 == 0) goto Lc2
        L7b:
            android.media.AudioAttributes$Builder r1 = new android.media.AudioAttributes$Builder
            r1.<init>()
            int r0 = r9.LJJIFFI
            r1.setLegacyStreamType(r0)
            int r0 = r9.LJJIIZ
            if (r0 == r2) goto L8c
            r1.setContentType(r0)
        L8c:
            int r0 = r9.LJJJI
            if (r0 != r6) goto L95
            r0 = 256(0x100, float:3.59E-43)
            r1.setFlags(r0)
        L95:
            android.media.AudioTrack r3 = new android.media.AudioTrack
            android.media.AudioAttributes r4 = r1.build()
            android.media.AudioFormat$Builder r1 = new android.media.AudioFormat$Builder
            r1.<init>()
            int r0 = r9.LJIIIIZZ
            android.media.AudioFormat$Builder r1 = r1.setChannelMask(r0)
            int r0 = r9.LJIIIZ
            android.media.AudioFormat$Builder r1 = r1.setEncoding(r0)
            int r0 = r9.LIZLLL
            android.media.AudioFormat$Builder r0 = r1.setSampleRate(r0)
            android.media.AudioFormat r5 = r0.build()
            int r6 = r9.LJIIZILJ
            r7 = 1
            int r8 = r9.LJJIIJZLJL
            if (r8 != r2) goto Lbe
            r8 = 0
        Lbe:
            r3.<init>(r4, r5, r6, r7, r8)
            return r3
        Lc2:
            int r0 = r9.LJJIIJZLJL
            if (r0 != r2) goto Ld6
            android.media.AudioTrack r0 = new android.media.AudioTrack
            int r1 = r9.LJJIFFI
            int r2 = r9.LIZLLL
            int r3 = r9.LJIIIIZZ
            int r4 = r9.LJIIIZ
            int r5 = r9.LJIIZILJ
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
        Ld6:
            android.media.AudioTrack r0 = new android.media.AudioTrack
            int r1 = r9.LJJIFFI
            int r2 = r9.LIZLLL
            int r3 = r9.LJIIIIZZ
            int r4 = r9.LJIIIZ
            int r5 = r9.LJIIZILJ
            r6 = 1
            int r7 = r9.LJJIIJZLJL
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttm.player.AJVoice.LIZIZ():android.media.AudioTrack");
    }

    public void close() throws InterruptedException {
        C437620Gz7 c437620Gz7;
        Context context;
        if (this.LJJIJLIJ && !this.LJJIL) {
            if (this.LJJIJL.LIZIZ(new C2215121Bg3(this.LIZ, this.LJJIFFI, this.LIZLLL, this.LJIIIIZZ, this.LJIIIZ, this.LJI, this.LJJIZ), this.LJJJJJ) == 0) {
                this.LIZ = null;
            }
        }
        if (this.LIZ != null) {
            C2215091Bg0 c2215091Bg0 = this.LJJJJLI;
            if (c2215091Bg0 != null) {
                c2215091Bg0.LIZ();
            }
            final AudioTrack audioTrack = this.LIZ;
            this.LIZ = null;
            try {
                C1A16.LIZ(new Runnable() { // from class: X.1Bg5
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws InterruptedException {
                        this.b.LJIIIIZZ(audioTrack);
                    }
                });
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.ttm2.pl.AJVoice", "clo", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("create close thread fail = ");
                sb.append(th);
                C0IQJ.LIZLLL(this, "JAJVoice", StringBuilderCache.release(sb));
                LJIIIIZZ(audioTrack);
            }
        }
        if (this.LJJJIL == 2 && (c437620Gz7 = this.LJJJJ) != null && (context = this.LIZIZ) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(context, c437620Gz7);
        }
        if (this.LJJJLIIL && this.LJJIJ) {
            this.LJJJLL.LIZLLL(this.LJJIIZI);
        }
        C0IQJ.LIZJ(this, "JAJVoice", "JAJVoice#$");
    }

    public void resume() {
        try {
            C2215081Bfz c2215081Bfz = this.LJJII;
            if (c2215081Bfz != null) {
                AudioTrack audioTrack = this.LIZ;
                int i = this.LJIIIZ;
                c2215081Bfz.LIZIZ(audioTrack, i, LIZLLL(i, this.LJ), this.LJIIZILJ);
                this.LJJII.LIZJ.LIZ();
            }
            if (this.LJJIJLIJ && this.LJJJJZI) {
                C2215121Bg3 c2215121Bg3LIZ = this.LJJIJL.LIZ(this.LJJIFFI, this.LIZLLL, this.LJIIIIZZ, this.LJIIIZ, this.LJI);
                if (c2215121Bg3LIZ != null) {
                    this.LIZ = c2215121Bg3LIZ.LIZ;
                    this.LJJIZ = c2215121Bg3LIZ.LJI;
                } else {
                    this.LIZ = LIZIZ();
                    this.LJJIZ = 0;
                }
                float f = this.LJJJJJ;
                if (f != 1.0f) {
                    setTrackVolume(f, f);
                }
                if (this.LJJIJIL >= 1) {
                    this.LJIL = 0L;
                    this.LJJIJIIJI = 0L;
                    this.LJIJJLI = 0L;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("AudioTrackPool log: try get resume AudioTrack: ");
                sb.append(this.LIZ);
                StringBuilderCache.release(sb);
            }
            if (this.LJJJLIIL && this.LJJIJ && this.LJJJLZIJ) {
                ByteBuffer byteBufferLIZJ = this.LJJJLL.LIZJ(this.LJJJJIZL);
                this.LJJIIZI = byteBufferLIZJ;
                if (byteBufferLIZJ == null) {
                    try {
                        this.LJJIIZI = ByteBuffer.allocateDirect(this.LJJJJIZL);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.AJVoice", "res3", "java/lang/Exception", ProfileManager.VERSION);
                        C0IQJ.LIZ(this, "JAJVoice", "out of memory error when new audio buffer for audiotrack");
                    }
                }
            }
            this.LIZ.play();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.ttm2.pl.AJVoice", "res3", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            this.LJJIL = true;
            this.LJJJ = 1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x010e A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0135  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int getCurrentPositionMs() {
        /*
            Method dump skipped, instructions count: 471
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttm.player.AJVoice.getCurrentPositionMs():int");
    }

    /* JADX WARN: Type inference failed for: r0v101, types: [X.0Gz7] */
    public final int LJII() {
        int i;
        C2215091Bg0 c2215091Bg0;
        int iLIZ;
        boolean z;
        Context context = this.LIZIZ;
        if (context != null) {
            this.LJII = (AudioManager) context.getSystemService("audio");
        }
        AudioManager audioManager = this.LJII;
        int iLIZ2 = 0;
        if (audioManager != null) {
            this.LJIIJJI = GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume(audioManager, this.LJJIFFI);
            if (this.LJJJIL == 2) {
                if (getVolume() == 0.0f) {
                    z = true;
                } else {
                    z = false;
                }
                this.LJJJJI = z;
                if (z) {
                    _onSysVolumeChange(this.mNativeObject, 1);
                }
                this.LJJJJ = new BroadcastReceiver() { // from class: X.0Gz7
                    public AsyncContext _async_context;

                    @Override // android.content.BroadcastReceiver
                    public final void onReceive(Context context2, Intent intent) {
                        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                        try {
                            LIZ(intent);
                        } finally {
                            CallbackContextCarrier.restore(zReplay);
                        }
                    }

                    public final void LIZ(Intent intent) {
                        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                        LocationManagerLancet.dealWithLocationEnableChanged(intent);
                        if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                            PlayerJatoHelper.onReceiverReceive();
                        }
                        int intExtra = intent.getIntExtra("android.media.EXTRA_VOLUME_STREAM_VALUE", 0);
                        AJVoice aJVoice = this.LIZ;
                        if (aJVoice.LJJJJI) {
                            if (intExtra > 0) {
                                aJVoice.LJJJJI = false;
                                AJVoice._onSysVolumeChange(aJVoice.mNativeObject, 0);
                                return;
                            }
                            return;
                        }
                        if (intExtra != 0) {
                            return;
                        }
                        aJVoice.LJJJJI = true;
                        AJVoice._onSysVolumeChange(aJVoice.mNativeObject, 1);
                    }
                };
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.media.VOLUME_CHANGED_ACTION");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(this.LIZIZ, this.LJJJJ, intentFilter);
            }
        }
        int i2 = this.LJ;
        switch (i2) {
            case 1:
                i = 4;
                break;
            case 2:
                i = 12;
                break;
            case 3:
                i = 28;
                break;
            case 4:
                i = 204;
                break;
            case 5:
                i = 220;
                break;
            case 6:
                i = 252;
                break;
            case 7:
                i = 1276;
                break;
            case 8:
                i = 6396;
                break;
            default:
                i = 0;
                break;
        }
        this.LJIIIIZZ = i;
        int i3 = -1;
        if (i == 0) {
            String.format(Locale.US, "not supoort channel:%d", Integer.valueOf(i2));
            return -1;
        }
        int i4 = this.LJFF;
        if (i4 == 1) {
            this.LJIIIZ = 3;
        } else if (i4 == 2) {
            this.LJIIIZ = 2;
        } else if (i4 == 4) {
            this.LJIIIZ = 4;
        } else {
            String.format(Locale.US, "not supoort format:%d", Integer.valueOf(i4));
            return -12;
        }
        C2215091Bg0 c2215091Bg02 = this.LJJJJLI;
        if (c2215091Bg02 != null) {
            int i5 = this.LIZLLL;
            int i6 = this.LJIIIZ;
            int i7 = this.LIZJ;
            c2215091Bg02.getClass();
            int minBufferSize = AudioTrack.getMinBufferSize(i5, i, i6);
            c2215091Bg02.LJIJ = minBufferSize;
            int i8 = (int) (minBufferSize * c2215091Bg02.LIZ);
            c2215091Bg02.LJ = i8;
            if (c2215091Bg02.LIZIZ) {
                c2215091Bg02.LJ = ((i8 / i7) + 1) * i7;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AudioLatencyTuner log: return initialSize:");
            sb.append(c2215091Bg02.LJ);
            sb.append(", mMinTrackSize:");
            sb.append(c2215091Bg02.LJIJ);
            StringBuilderCache.release(sb);
            this.LJIIZILJ = c2215091Bg02.LJ;
        } else {
            this.LJIIZILJ = AudioTrack.getMinBufferSize(this.LIZLLL, i, this.LJIIIZ);
        }
        if (this.LJIIZILJ <= 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getMinBufferSize failed, trace: sampleRate = ");
            sb2.append(this.LIZLLL);
            sb2.append(", mChannelsLayout = ");
            sb2.append(this.LJIIIIZZ);
            sb2.append(", mAudioFormat = ");
            sb2.append(this.LJIIIZ);
            C0IQJ.LIZ(this, "JAJVoice", StringBuilderCache.release(sb2));
            return this.LJIIZILJ;
        }
        this.LJJIJIIJIL = LIZLLL(this.LJIIIZ, this.LJ);
        if (!this.LJJJJZ && (iLIZ = LIZ()) != 0) {
            return iLIZ;
        }
        String.format(Locale.US, "mNativeObject:%d,mBlockSize:%d,mSampleRate:%d,mChannels:%d,mSampBit:%d,minBufSize:%d,mFrameSamples:%d,format:%d", Long.valueOf(this.mNativeObject), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJIIIIZZ), Integer.valueOf(this.LJFF), Integer.valueOf(this.LJIIZILJ), Integer.valueOf(this.LJI), Integer.valueOf(this.LJIIIZ));
        this.LJJIJIIJI = 0L;
        if (this.LJJIJLIJ) {
            C2215121Bg3 c2215121Bg3LIZ = this.LJJIJL.LIZ(this.LJJIFFI, this.LIZLLL, this.LJIIIIZZ, this.LJIIIZ, this.LJI);
            if (c2215121Bg3LIZ != null) {
                this.LIZ = c2215121Bg3LIZ.LIZ;
                this.LJJIZ = c2215121Bg3LIZ.LJI;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("AudioTrackPool log: initAudioTrack, try get reuse AudioTrack: ");
            sb3.append(this.LIZ);
            StringBuilderCache.release(sb3);
        }
        if (this.LIZ == null) {
            try {
                this.LIZ = LIZIZ();
                if (this.LJJIJLIJ) {
                    this.LJJIZ = 0;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("AudioTrackPool log: create new AudioTrack:");
                    sb4.append(this.LIZ);
                    StringBuilderCache.release(sb4);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.ttm2.pl.AJVoice", "initAudioTrack", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("create audio track failed ,detail = ");
                sb5.append(th);
                C0IQJ.LIZ(this, "JAJVoice", StringBuilderCache.release(sb5));
                return -1;
            }
        }
        C2215091Bg0 c2215091Bg03 = this.LJJJJLI;
        if (c2215091Bg03 != null && Build.VERSION.SDK_INT >= 24) {
            AudioTrack audioTrack = this.LIZ;
            int i9 = this.LJJIJIIJIL;
            if (audioTrack != null) {
                c2215091Bg03.LIZJ = audioTrack;
                c2215091Bg03.LIZLLL = i9;
                int value = TTPlayerConfiger.getValue(74, 0);
                if (c2215091Bg03.LJIILL > 0 && value > 0) {
                    c2215091Bg03.LJFF = c2215091Bg03.LIZJ.setBufferSizeInFrames(value / c2215091Bg03.LIZLLL) * c2215091Bg03.LIZLLL;
                    if (c2215091Bg03.LJIILL == 2) {
                        c2215091Bg03.LJIIJJI = 3;
                    }
                } else {
                    c2215091Bg03.LJFF = c2215091Bg03.LIZJ.setBufferSizeInFrames((int) ((c2215091Bg03.LJ * c2215091Bg03.LJI) / c2215091Bg03.LIZLLL)) * c2215091Bg03.LIZLLL;
                }
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("AudioLatencyTuner log: update audioTrack:");
                sb6.append(c2215091Bg03.LIZJ);
                sb6.append(", actualSize:");
                sb6.append(c2215091Bg03.LJFF);
                StringBuilderCache.release(sb6);
                i3 = c2215091Bg03.LJFF;
            }
            this.LJIIZILJ = i3;
        } else if (this.LJJIJIL > 0) {
            this.LJIIZILJ = this.LIZ.getBufferSizeInFrames() * this.LJJIJIIJIL;
        }
        if (this.LJJJJZ) {
            iLIZ2 = LIZ();
        }
        if (this.LIZ.getState() != 1) {
            try {
                try {
                    this.LIZ.release();
                    this.LIZ = null;
                    c2215091Bg0 = this.LJJJJLI;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.AJVoice", "initAudioTrack", "java/lang/Exception", ProfileManager.VERSION);
                    this.LIZ = null;
                    c2215091Bg0 = this.LJJJJLI;
                    if (c2215091Bg0 != null) {
                    }
                }
            } catch (Throwable unused) {
                this.LIZ = null;
                c2215091Bg0 = this.LJJJJLI;
                if (c2215091Bg0 != null) {
                }
            }
            if (c2215091Bg0 != null) {
                c2215091Bg0.LIZ();
            }
            C0IQJ.LIZ(this, "JAJVoice", "create audiotrack but failed to initialize");
            return -3;
        }
        return iLIZ2;
    }

    public void setContentType(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setContentType contentType=");
        sb.append(i);
        StringBuilderCache.release(sb);
        this.LJJIIZ = i;
        if (LJIIIZ() == 0) {
            start();
        }
    }

    public void setSessionId(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setSessionId : ");
        sb.append(i);
        StringBuilderCache.release(sb);
        this.LJJIIJZLJL = i;
        if (LJIIIZ() == 0) {
            start();
        }
    }

    public void setStreamType(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set Stream type : ");
        sb.append(i);
        StringBuilderCache.release(sb);
        this.LJJIFFI = i;
        if (LJIIIZ() == 0) {
            start();
        }
    }

    public void setUseDirectBuffer(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("useDirectBuffer: ");
        sb.append(z);
        StringBuilderCache.release(sb);
        this.LJJIJ = z;
    }

    public final void LJIIIIZZ(AudioTrack audioTrack) throws InterruptedException {
        if (audioTrack == null) {
            return;
        }
        try {
            if (LJJL) {
                long jElapsedRealtime = SystemClock.elapsedRealtime() - this.LJJI;
                if (jElapsedRealtime <= 80) {
                    Thread.sleep(80 - jElapsedRealtime);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.AJVoice", "releaseTrack", "java/lang/Exception", ProfileManager.VERSION);
        }
        try {
            audioTrack.release();
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.ttm2.pl.AJVoice", "releaseTrack", "java/lang/Exception", ProfileManager.VERSION);
            C0IQJ.LIZLLL(this, "JAJVoice", "release in invalid state = " + e2);
        }
    }

    public void setPlayerHandler(long j, Context context) {
        this.mNativeObject = j;
        this.LIZIZ = context;
        if (this.LJJJJJ != 1.0f) {
            setTrackVolume(1.0f, 1.0f);
        }
    }

    public static int LIZLLL(int i, int i2) {
        if (i != 2) {
            if (i != 3) {
                if (i == 4) {
                    return i2 * 4;
                }
                throw new IllegalArgumentException();
            }
            return i2;
        }
        return i2 * 2;
    }

    public void setTrackVolume(float f, float f2) {
        this.LJJJJJ = f;
        AudioTrack audioTrack = this.LIZ;
        if (audioTrack != null) {
            if (LJJJZ < 21) {
                audioTrack.setStereoVolume(f, f2);
            } else {
                audioTrack.setVolume(f);
            }
        }
    }

    public void setFloatOption(int i, float f) {
        C2215091Bg0 c2215091Bg0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setAjvoiceOption, key:");
        sb.append(i);
        sb.append(", value:");
        sb.append(f);
        StringBuilderCache.release(sb);
        if (i != 11) {
            if (i == 12 && (c2215091Bg0 = this.LJJJJLI) != null) {
                c2215091Bg0.LJI = f;
                return;
            }
            return;
        }
        C2215091Bg0 c2215091Bg02 = this.LJJJJLI;
        if (c2215091Bg02 == null) {
            return;
        }
        c2215091Bg02.LIZ = f;
    }

    public void setVolume(float f, float f2) {
        AudioTrack audioTrack;
        try {
            int i = this.LJIIJJI;
            if (i < f) {
                f = i;
            }
            if (f2 != -1048575.0f || (audioTrack = this.LIZ) == null) {
                AudioManager audioManager = this.LJII;
                if (audioManager != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_setStreamVolume(audioManager, this.LJJIFFI, (int) f, 0);
                }
            } else {
                audioTrack.setStereoVolume(f, f2);
            }
            this.LJIIJ = f;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.AJVoice", "sevo", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public int open(long j, Context context) {
        if (this.LJJIJLIJ) {
            if (C2215071Bfy.LJ == null) {
                synchronized (C2215071Bfy.class) {
                    if (C2215071Bfy.LJ == null) {
                        C2215071Bfy.LJ = new C2215071Bfy();
                    }
                }
            }
            this.LJJIJL = C2215071Bfy.LJ;
        }
        if (this.LJJJLIIL && this.LJJIJ) {
            this.LJJJLL = C2215151Bg6.LIZIZ();
        }
        this.mNativeObject = j;
        String.format(Locale.US, "native object:%d", Long.valueOf(j));
        this.LIZIZ = context;
        int iLJII = LJII();
        if (iLJII == 0) {
            float f = this.LJIIJ;
            if (f != -1.0f) {
                setVolume(f, f);
            }
            try {
                this.LJIILLIIL = AudioTrack.class.getMethod("getLatency", null);
                return iLJII;
            } catch (NoSuchMethodException e) {
                CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.AJVoice", "op", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            }
        }
        return iLJII;
    }

    public void setIntOption(int i, int i2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setAjvoiceOption, key:");
        sb.append(i);
        sb.append(", value:");
        sb.append(i2);
        StringBuilderCache.release(sb);
        boolean z = false;
        switch (i) {
            case 1:
                if (C1784820wRB.LIZ >= 21 && i2 > 0) {
                    this.LJJII = new C2215081Bfz();
                    this.LJJIII = new ConditionVariable(true);
                    break;
                }
                break;
            case 2:
                this.LJJIJIL = i2;
                break;
            case 3:
                if (i2 > 0) {
                    z = true;
                }
                this.LJJJJL = z;
                break;
            case 5:
                if (i2 > 0) {
                    z = true;
                }
                this.LJJIJLIJ = z;
                break;
            case 6:
                if (i2 > 0) {
                    z = true;
                }
                this.LJJJJJL = z;
                break;
            case 7:
                this.LJJJIL = i2;
                break;
            case 8:
                if (i2 >= 0 && i2 <= 2) {
                    this.LJJJI = i2;
                    break;
                }
                break;
            case 9:
                this.LJJJJLI = new C2215091Bg0();
                break;
            case 10:
            case 13:
            case 14:
            case 15:
            case 16:
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
            case 18:
                C2215091Bg0 c2215091Bg0 = this.LJJJJLI;
                if (c2215091Bg0 != null) {
                    if (i != 10) {
                        switch (i) {
                            case 13:
                                if (i2 > 0) {
                                    z = true;
                                }
                                c2215091Bg0.LJII = z;
                                break;
                            case 14:
                                c2215091Bg0.LJIIIIZZ = i2;
                                break;
                            case 15:
                                if (i2 > 0) {
                                    z = true;
                                }
                                c2215091Bg0.LJIIIZ = z;
                                break;
                            case 16:
                                c2215091Bg0.LJIIJ = i2;
                                break;
                            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                                c2215091Bg0.LJIILIIL = i2;
                                break;
                            case 18:
                                c2215091Bg0.LJIILL = i2;
                                break;
                        }
                    } else {
                        if (i2 > 0) {
                            z = true;
                        }
                        c2215091Bg0.LIZIZ = z;
                        break;
                    }
                }
                break;
            case 19:
                if (i2 > 0) {
                    z = true;
                }
                this.LJJJJZ = z;
                break;
            case 20:
                if (i2 > 0) {
                    z = true;
                }
                this.LJJJJZI = z;
                break;
            case 21:
                if (i2 > 0) {
                    z = true;
                }
                this.LJJJLIIL = z;
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                if (i2 > 0) {
                    z = true;
                }
                this.LJJJLZIJ = z;
                break;
        }
    }

    public int write(int i, int i2, int i3) {
        int iWrite;
        int iStart = 0;
        if (this.LJIIL) {
            return 0;
        }
        long jCurrentTimeMillis = 0;
        if (this.LJIILL != i3) {
            this.LJIILL = i3;
            if (this.LJIJJLI > 0) {
                if (this.LJJJJJL) {
                    LIZJ();
                } else {
                    this.LIZ.flush();
                }
            }
        }
        if (this.LJJJJLI != null && Build.VERSION.SDK_INT >= 24) {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        try {
            if (C1784820wRB.LIZ >= 21) {
                if (this.LJIIIZ == 4) {
                    this.LJJIIZI.order(ByteOrder.LITTLE_ENDIAN).asFloatBuffer().get(this.LJIILJJIL);
                    iWrite = this.LIZ.write(this.LJIILJJIL, i, i2 / 4, 0);
                    if (iWrite >= 0) {
                        iWrite *= 4;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("write failed : ret: ");
                    sb.append(iWrite);
                    sb.append(", size = ");
                    sb.append(i2);
                    C0IQJ.LIZ(this, "JAJVoice", StringBuilderCache.release(sb));
                    this.LJJIL = true;
                    this.LJJJ = 1;
                    return iWrite;
                }
                iWrite = this.LIZ.write(this.LJJIIZI, i2, 0);
            } else {
                this.LJJIIZI.get(this.LJIILIIL, i, i2);
                iWrite = this.LIZ.write(this.LJIILIIL, 0, i2);
            }
            if (iWrite >= 0) {
                this.LJIJJLI += iWrite;
                this.LJJJJLL = -1;
                C2215091Bg0 c2215091Bg0 = this.LJJJJLI;
                if (c2215091Bg0 != null && Build.VERSION.SDK_INT >= 24) {
                    this.LJIIZILJ = c2215091Bg0.LIZJ(getAvailableBufferSize(), System.currentTimeMillis() - jCurrentTimeMillis);
                }
                if (LJI() && LJIIIZ() == 0) {
                    iStart = start();
                }
                this.LJJIIZI.clear();
                if (iStart != 0) {
                    return iStart;
                }
                return iWrite;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("write failed : ret: ");
            sb2.append(iWrite);
            sb2.append(", size = ");
            sb2.append(i2);
            C0IQJ.LIZ(this, "JAJVoice", StringBuilderCache.release(sb2));
            this.LJJIL = true;
            this.LJJJ = 1;
            return iWrite;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.AJVoice", "wr", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("write fail = ");
            sb3.append(e);
            StringBuilderCache.release(sb3);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            this.LJJIL = true;
            this.LJJJ = 1;
            return -1;
        }
    }

    public int write(byte[] bArr, int i, int i2, int i3) {
        int iWrite;
        int iStart;
        if (bArr != null && bArr.length != 0) {
            if (this.LJIIL) {
                return 0;
            }
            long jCurrentTimeMillis = 0;
            if (this.LJIILL != i3) {
                this.LJIILL = i3;
                if (this.LJIJJLI > 0) {
                    if (this.LJJJJJL) {
                        LIZJ();
                    } else {
                        this.LIZ.flush();
                    }
                }
            }
            if (this.LJJJJLI != null && Build.VERSION.SDK_INT >= 24) {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            try {
                if (this.LJIIIZ == 4) {
                    ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN).asFloatBuffer().get(this.LJIILJJIL);
                    iWrite = this.LIZ.write(this.LJIILJJIL, i, i2 / 4, 0);
                    if (iWrite >= 0) {
                        iWrite *= 4;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("write failed : ret: ");
                    sb.append(iWrite);
                    sb.append(", size = ");
                    sb.append(i2);
                    C0IQJ.LIZ(this, "JAJVoice", StringBuilderCache.release(sb));
                    this.LJJIL = true;
                    this.LJJJ = 1;
                    return iWrite;
                }
                iWrite = this.LIZ.write(bArr, i, i2);
                if (iWrite >= 0) {
                    this.LJIJJLI += iWrite;
                    this.LJJJJLL = -1;
                    C2215091Bg0 c2215091Bg0 = this.LJJJJLI;
                    if (c2215091Bg0 != null && Build.VERSION.SDK_INT >= 24) {
                        this.LJIIZILJ = c2215091Bg0.LIZJ(getAvailableBufferSize(), System.currentTimeMillis() - jCurrentTimeMillis);
                    }
                    if (LJI() && LJIIIZ() == 0 && (iStart = start()) != 0) {
                        return iStart;
                    }
                    return iWrite;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("write failed : ret: ");
                sb2.append(iWrite);
                sb2.append(", size = ");
                sb2.append(i2);
                C0IQJ.LIZ(this, "JAJVoice", StringBuilderCache.release(sb2));
                this.LJJIL = true;
                this.LJJJ = 1;
                return iWrite;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.AJVoice", "wr", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("write fail = ");
                sb3.append(e);
                StringBuilderCache.release(sb3);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                this.LJJIL = true;
                this.LJJJ = 1;
                return -1;
            }
        }
        C0IQJ.LIZ(this, "JAJVoice", "buffer is nullpoint");
        return -10;
    }

    public int write(byte[] bArr, int i, int i2, int i3, long j) throws IllegalStateException {
        if (bArr != null && bArr.length != 0) {
            if (this.LJIIL) {
                return 0;
            }
            if (this.LJIILL != i3) {
                this.LJIILL = i3;
                C2215081Bfz c2215081Bfz = this.LJJII;
                if (c2215081Bfz != null && this.LJJIII != null) {
                    if (this.LJIJJLI > 0) {
                        if (c2215081Bfz.LIZIZ.getPlayState() == 3) {
                            this.LIZ.pause();
                        }
                        C2215081Bfz c2215081Bfz2 = this.LJJII;
                        c2215081Bfz2.LJI = 0L;
                        c2215081Bfz2.LJIILLIIL = 0;
                        c2215081Bfz2.LJIILL = 0;
                        c2215081Bfz2.LJII = 0L;
                        c2215081Bfz2.LIZIZ = null;
                        c2215081Bfz2.LIZJ = null;
                        this.LJJIIJ = -1;
                        this.LJJIII.close();
                        this.LJIJJLI = 0L;
                        final AudioTrack audioTrack = this.LIZ;
                        this.LIZ = null;
                        C1A16.LIZ(new Runnable() { // from class: X.1Bg4
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                try {
                                    audioTrack.flush();
                                    audioTrack.release();
                                } finally {
                                    ConditionVariable conditionVariable = this.b.LJJIII;
                                    if (conditionVariable != null) {
                                        conditionVariable.open();
                                    }
                                }
                            }
                        });
                        this.LJJIII.block();
                        LJII();
                        start();
                        this.LJIILL = i3;
                    }
                } else if (this.LJIJJLI > 0) {
                    if (this.LJJJJJL) {
                        LIZJ();
                    } else {
                        this.LIZ.flush();
                    }
                }
            }
            int i4 = this.LJJIIJ;
            if (i4 == -1) {
                this.LJJIIJ = (int) Math.max(0L, j);
            } else {
                long jLJFF = i4 + LJFF();
                if (Math.abs(jLJFF - j) > 200) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Discontinuity detected [expected ");
                    sb.append(jLJFF);
                    sb.append(", got ");
                    sb.append(j);
                    sb.append("]");
                    C0IQJ.LIZ(this, "JAJVoice", StringBuilderCache.release(sb));
                    this.LJJIIJ = (int) (this.LJJIIJ + (j - jLJFF));
                }
            }
            try {
                int iWrite = this.LIZ.write(bArr, i, i2);
                if (iWrite < 0) {
                    C0IQJ.LIZ(this, "JAJVoice", "write failed : ret: " + iWrite + ", size = " + i2);
                    this.LJJJ = 1;
                    return iWrite;
                }
                this.LJIJJLI += iWrite;
                if (LJI() && LJIIIZ() == 0) {
                    int iStart = start();
                    this.LJIILL = i3;
                    if (iStart != 0) {
                        return iStart;
                    }
                }
                return iWrite;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.AJVoice", "wr", "java/lang/Exception", ProfileManager.VERSION);
                e.toString();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                this.LJJJ = 1;
                return -1;
            }
        }
        C0IQJ.LIZ(this, "JAJVoice", "buffer is nullpoint");
        return -10;
    }

    public void setSampleInfo(int i, int i2, int i3, int i4, int i5, int i6) {
        this.LIZLLL = i2;
        this.LJ = i3;
        this.LIZJ = i4;
        this.LJFF = i6;
        this.LJI = i5;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mBlockSize:");
        sb.append(this.LIZJ);
        StringBuilderCache.release(sb);
    }
}
