package com.lynx.canvas.recorder;

import X.InterfaceC1793070weU;
import android.view.Surface;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.canvas.KryptonApp;
import com.lynx.canvas.KryptonLLog;
import com.lynx.canvas.KryptonMediaRecorder;
import com.lynx.canvas.KryptonMediaRecorderService;
import java.nio.ByteBuffer;

/* loaded from: classes30.dex */
public class MediaRecorder implements InterfaceC1793070weU {
    public volatile long LIZ;
    public final KryptonMediaRecorder LIZIZ;
    public final KryptonApp LIZJ;

    private native void nativeNotifyClipEndWithError(long j, String str);

    private native void nativeNotifyClipEndWithResult(long j, String str, String str2, float f, long j2);

    private native void nativeNotifyFlushRecord(long j);

    private native void nativeNotifyStartError(long j, String str);

    private native void nativeNotifyStopWithError(long j, String str);

    private native void nativeNotifyStopWithResult(long j, String str, String str2, float f, long j2);

    public long lastPresentationTime() {
        return this.LIZIZ.LIZ();
    }

    public void pauseRecord() {
        KryptonLLog.i("KryptonMediaRecorder", "pause record");
        this.LIZIZ.LIZLLL();
    }

    public void resumeRecord() {
        KryptonLLog.i("KryptonMediaRecorder", "resume record");
        this.LIZIZ.LJ();
    }

    public Surface startRecord() {
        KryptonLLog.i("KryptonMediaRecorder", "start record");
        return this.LIZIZ.startRecord();
    }

    public void stopRecord() {
        KryptonLLog.i("KryptonMediaRecorder", "stop record");
        this.LIZIZ.stopRecord();
    }

    public final synchronized void LIZJ() {
        if (this.LIZ != 0) {
            nativeNotifyFlushRecord(this.LIZ);
        }
    }

    public boolean clipVideo(long[] jArr) {
        KryptonLLog.i("KryptonMediaRecorder", "clip video");
        this.LIZIZ.LIZJ(jArr);
        return true;
    }

    public synchronized void destroy(boolean z) {
        KryptonLLog.i("KryptonMediaRecorder", "destroy");
        this.LIZ = 0L;
        this.LIZIZ.destroy(z);
    }

    public final synchronized void LIZIZ(String str) {
        if (this.LIZ != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("on recorder clip end with error ");
            sb.append(str);
            KryptonLLog.w("KryptonMediaRecorder", StringBuilderCache.release(sb));
            nativeNotifyClipEndWithError(this.LIZ, str);
        }
    }

    public final synchronized void LIZLLL(String str) {
        if (this.LIZ != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("on recorder start error ");
            sb.append(str);
            KryptonLLog.w("KryptonMediaRecorder", StringBuilderCache.release(sb));
            nativeNotifyStartError(this.LIZ, str);
        }
    }

    public final synchronized void LJFF(String str) {
        if (this.LIZ != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("on recorder stop with error ");
            sb.append(str);
            KryptonLLog.w("KryptonMediaRecorder", StringBuilderCache.release(sb));
            nativeNotifyStopWithError(this.LIZ, str);
        }
    }

    public static MediaRecorder create(long j, KryptonApp kryptonApp) {
        return new MediaRecorder(j, kryptonApp);
    }

    public void onAudioSample(ByteBuffer byteBuffer, int i) {
        this.LIZIZ.onAudioSample(byteBuffer, i);
    }

    public MediaRecorder(long j, KryptonApp kryptonApp) {
        this.LIZ = j;
        this.LIZJ = kryptonApp;
        KryptonMediaRecorderService kryptonMediaRecorderService = (KryptonMediaRecorderService) kryptonApp.LIZIZ(KryptonMediaRecorderService.class);
        KryptonMediaRecorder kryptonMediaRecorder = null;
        if (kryptonMediaRecorderService == null) {
            KryptonLLog.e("KryptonMediaRecorder", "media recorder service not found");
        } else {
            KryptonMediaRecorder kryptonMediaRecorderCreateMediaRecorder = kryptonMediaRecorderService.createMediaRecorder();
            if (kryptonMediaRecorderCreateMediaRecorder == null) {
                KryptonLLog.e("KryptonMediaRecorder", "service create media recorder return null");
            } else {
                kryptonMediaRecorder = kryptonMediaRecorderCreateMediaRecorder;
            }
        }
        this.LIZIZ = kryptonMediaRecorder;
        kryptonMediaRecorder.LJI(this);
    }

    public void configAudio(int i, int i2, int i3) {
        KryptonLLog.i("KryptonMediaRecorder", "use audio");
        this.LIZIZ.LIZIZ(i, i2, i3);
    }

    public final synchronized void LIZ(String str, String str2, float f, long j) {
        if (this.LIZ != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("on recorder clip end with result. duration:");
            sb.append(f);
            sb.append(", size:");
            sb.append(j);
            KryptonLLog.i("KryptonMediaRecorder", StringBuilderCache.release(sb));
            nativeNotifyClipEndWithResult(this.LIZ, str, str2, f, j);
        }
    }

    public final synchronized void LJ(String str, String str2, float f, long j) {
        if (this.LIZ != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("on recorder stop with result. duration:");
            sb.append(f);
            sb.append(", size:");
            sb.append(j);
            KryptonLLog.i("KryptonMediaRecorder", StringBuilderCache.release(sb));
            nativeNotifyStopWithResult(this.LIZ, str, str2, f, j);
        }
    }

    public void configVideo(String str, int i, int i2, int i3, int i4, int i5) {
        this.LIZIZ.LJFF(str, i, i2, i3, i4, i5);
    }
}
