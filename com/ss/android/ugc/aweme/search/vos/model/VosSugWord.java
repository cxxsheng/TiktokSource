package com.ss.android.ugc.aweme.search.vos.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class VosSugWord implements Serializable {

    @SerializedName("text")
    public final String text;

    public final VosSugWord copy(String str) {
        return new VosSugWord(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof VosSugWord) && Intrinsics.areEqual(this.text, ((VosSugWord) obj).text);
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
        sb.append("VosSugWord(text=");
        sb.append(this.text);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getText() {
        return this.text;
    }

    public VosSugWord() {
        this(null);
    }

    public VosSugWord(String str) {
        this.text = str;
    }
}
