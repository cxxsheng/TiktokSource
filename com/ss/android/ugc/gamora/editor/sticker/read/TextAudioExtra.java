package com.ss.android.ugc.gamora.editor.sticker.read;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class TextAudioExtra {

    @SerializedName("log_id")
    public final String logId;

    public final TextAudioExtra copy(String str) {
        return new TextAudioExtra(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TextAudioExtra) && Intrinsics.areEqual(this.logId, ((TextAudioExtra) obj).logId);
    }

    public int hashCode() {
        String str = this.logId;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextAudioExtra(logId=");
        sb.append(this.logId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getLogId() {
        return this.logId;
    }

    public TextAudioExtra() {
        this(null);
    }

    public TextAudioExtra(String str) {
        this.logId = str;
    }
}
