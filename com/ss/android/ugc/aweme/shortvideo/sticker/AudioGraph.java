package com.ss.android.ugc.aweme.shortvideo.sticker;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Arrays;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class AudioGraph implements Serializable {

    @SerializedName("sources")
    public final String[] sources;

    @SerializedName("use_output")
    public final Boolean useOutput;

    public final AudioGraph copy(String[] strArr, Boolean bool) {
        return new AudioGraph(strArr, bool);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioGraph(sources=");
        sb.append(Arrays.toString(this.sources));
        sb.append(", useOutput=");
        sb.append(this.useOutput);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String[] getSources() {
        return this.sources;
    }

    public final Boolean getUseOutput() {
        return this.useOutput;
    }

    public AudioGraph() {
        this(null, null);
    }

    public final boolean enableMic() {
        String[] strArr = this.sources;
        if (strArr == null || !ArraysKt___ArraysKt.contains(strArr, "mic")) {
            return false;
        }
        return true;
    }

    public final boolean enableMusic() {
        String[] strArr = this.sources;
        if (strArr == null || !ArraysKt___ArraysKt.contains(strArr, "music")) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iHashCode;
        String[] strArr = this.sources;
        int iHashCode2 = 0;
        if (strArr != null) {
            iHashCode = Arrays.hashCode(strArr);
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        Boolean bool = this.useOutput;
        if (bool != null) {
            iHashCode2 = bool.hashCode();
        }
        return i + iHashCode2;
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(AudioGraph.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.sticker.AudioGraph");
        AudioGraph audioGraph = (AudioGraph) obj;
        String[] strArr = this.sources;
        if (strArr != null) {
            String[] strArr2 = audioGraph.sources;
            if (strArr2 == null || !Arrays.equals(strArr, strArr2)) {
                return false;
            }
        } else if (audioGraph.sources != null) {
            return false;
        }
        if (Intrinsics.areEqual(this.useOutput, audioGraph.useOutput)) {
            return true;
        }
        return false;
    }

    public AudioGraph(String[] strArr, Boolean bool) {
        this.sources = strArr;
        this.useOutput = bool;
    }
}
