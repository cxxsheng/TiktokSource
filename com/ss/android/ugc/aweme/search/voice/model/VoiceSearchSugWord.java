package com.ss.android.ugc.aweme.search.voice.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class VoiceSearchSugWord implements Serializable {

    @SerializedName("text")
    public final String text;

    public final VoiceSearchSugWord copy(String str) {
        return new VoiceSearchSugWord(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof VoiceSearchSugWord) && Intrinsics.areEqual(this.text, ((VoiceSearchSugWord) obj).text);
    }

    public int hashCode() {
        String str = this.text;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VoiceSearchSugWord(text=");
        sb.append(this.text);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getText() {
        return this.text;
    }

    public VoiceSearchSugWord() {
        this(null);
    }

    public VoiceSearchSugWord(String str) {
        this.text = str;
    }
}
