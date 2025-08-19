package com.bytedance.ieslivestreamsdk.audio;

import com.bytedance.ieslivestreamsdk.tools.NativeObject;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.utils.AVLog;
import java.nio.Buffer;

/* loaded from: classes8.dex */
public class AudioKaraokeWrapper extends NativeObject {
    public static native long nativeCreate(int i, int i2, String str, String str2);

    public static native int[] nativeGetMidiDrawingData(String str, int[] iArr);

    private native void nativeGetScoreInfo(double[] dArr, long j);

    private native void nativeProcess(Buffer buffer, int i, int i2, long j);

    public native void nativeSeekLyricPos(double d);

    public native void nativeSetTranspose(int i, boolean z);

    public AudioKaraokeWrapper() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Ctor AudioKaraokeWrapper ");
        sb.append(this);
        AVLog.iod("AudioKaraokeWrapper", StringBuilderCache.release(sb));
    }

    public final void LIZIZ(double[] dArr) {
        nativeGetScoreInfo(dArr, this.mNativeObj);
    }

    public static AudioKaraokeWrapper LIZ(int i, int i2, String str, String str2) {
        AudioKaraokeWrapper audioKaraokeWrapper = new AudioKaraokeWrapper();
        if (str != null && str2 != null) {
            long jNativeCreate = nativeCreate(i, i2, str, str2);
            if (jNativeCreate != 0) {
                audioKaraokeWrapper.setNativeObj(jNativeCreate);
                return audioKaraokeWrapper;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Init failed with sample ");
            sb.append(i);
            sb.append(" channel ");
            sb.append(i2);
            sb.append(" midiFile ");
            sb.append(str);
            sb.append(" lyricFile ");
            sb.append(str2);
            AVLog.ioe("AudioKaraokeWrapper", StringBuilderCache.release(sb));
            return null;
        }
        return null;
    }
}
