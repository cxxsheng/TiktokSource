package com.ss.android.ugc.gamora.editor.sticker.read;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class TextAudioData {

    @SerializedName("v_str")
    public final String audio;

    @SerializedName("s_key")
    public final String key;

    public final TextAudioData copy(String str, String str2) {
        return new TextAudioData(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextAudioData)) {
            return false;
        }
        TextAudioData textAudioData = (TextAudioData) obj;
        return Intrinsics.areEqual(this.key, textAudioData.key) && Intrinsics.areEqual(this.audio, textAudioData.audio);
    }

    public int hashCode() {
        String str = this.key;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.audio;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextAudioData(key=");
        sb.append(this.key);
        sb.append(", audio=");
        sb.append(this.audio);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAudio() {
        return this.audio;
    }

    public final String getKey() {
        return this.key;
    }

    public TextAudioData() {
        this(null, null);
    }

    public TextAudioData(String str, String str2) {
        this.key = str;
        this.audio = str2;
    }
}
