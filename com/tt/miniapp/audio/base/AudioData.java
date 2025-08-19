package com.tt.miniapp.audio.base;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class AudioData {
    public final byte[] buffer;
    public final boolean isEnd;
    public final int readSize;

    public final AudioData copy(byte[] buffer, int i, boolean z) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        return new AudioData(buffer, i, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AudioData)) {
            return false;
        }
        AudioData audioData = (AudioData) obj;
        return Intrinsics.areEqual(this.buffer, audioData.buffer) && this.readSize == audioData.readSize && this.isEnd == audioData.isEnd;
    }

    public int hashCode() {
        return (((Arrays.hashCode(this.buffer) * 31) + this.readSize) * 31) + (this.isEnd ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioData(buffer=");
        sb.append(Arrays.toString(this.buffer));
        sb.append(", readSize=");
        sb.append(this.readSize);
        sb.append(", isEnd=");
        sb.append(this.isEnd);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final byte[] getBuffer() {
        return this.buffer;
    }

    public final int getReadSize() {
        return this.readSize;
    }

    public final boolean isEnd() {
        return this.isEnd;
    }

    public AudioData(byte[] buffer, int i, boolean z) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        this.buffer = buffer;
        this.readSize = i;
        this.isEnd = z;
    }
}
