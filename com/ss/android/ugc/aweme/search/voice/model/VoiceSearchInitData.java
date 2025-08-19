package com.ss.android.ugc.aweme.search.voice.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class VoiceSearchInitData implements Serializable {

    @SerializedName("words")
    public final List<VoiceSearchSugWord> words;

    public final VoiceSearchInitData copy(List<VoiceSearchSugWord> list) {
        return new VoiceSearchInitData(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof VoiceSearchInitData) && Intrinsics.areEqual(this.words, ((VoiceSearchInitData) obj).words);
    }

    public int hashCode() {
        List<VoiceSearchSugWord> list = this.words;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VoiceSearchInitData(words=");
        sb.append(this.words);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<VoiceSearchSugWord> getWords() {
        return this.words;
    }

    public VoiceSearchInitData() {
        this(null);
    }

    public VoiceSearchInitData(List<VoiceSearchSugWord> list) {
        this.words = list;
    }
}
