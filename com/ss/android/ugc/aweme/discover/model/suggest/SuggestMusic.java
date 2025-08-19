package com.ss.android.ugc.aweme.discover.model.suggest;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.music.model.Music;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class SuggestMusic {

    @SerializedName("music_info")
    public Music music;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SuggestMusic) && Intrinsics.areEqual(this.music, ((SuggestMusic) obj).music);
    }

    public final int hashCode() {
        Music music = this.music;
        if (music == null) {
            return 0;
        }
        return music.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SuggestMusic(music=");
        sb.append(this.music);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Music LIZ() {
        return this.music;
    }

    public SuggestMusic() {
        this(null);
    }

    public SuggestMusic(Music music) {
        this.music = music;
    }
}
