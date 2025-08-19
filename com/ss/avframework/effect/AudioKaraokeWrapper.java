package com.ss.avframework.effect;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.velivepusher.engine.NativeObject;
import com.ss.avframework.utils.AVLog;
import java.nio.Buffer;

/* loaded from: classes8.dex */
public class AudioKaraokeWrapper extends NativeObject {
    public int mChannels;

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

    public void getScoreInfo(double[] dArr) {
        nativeGetScoreInfo(dArr, this.mNativeObj);
    }

    public void process(Buffer buffer, int i) {
        nativeProcess(buffer, this.mChannels, i, this.mNativeObj);
    }

    public static AudioKaraokeWrapper create(int i, int i2, String str, String str2) {
        AudioKaraokeWrapper audioKaraokeWrapper = new AudioKaraokeWrapper();
        if (str != null && str2 != null && audioKaraokeWrapper.init(i, i2, str, str2)) {
            return audioKaraokeWrapper;
        }
        return null;
    }

    private boolean init(int i, int i2, String str, String str2) {
        long jNativeCreate = nativeCreate(i, i2, str, str2);
        if (jNativeCreate != 0) {
            setNativeObj(jNativeCreate);
            this.mChannels = i2;
            return true;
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
        return false;
    }
}
