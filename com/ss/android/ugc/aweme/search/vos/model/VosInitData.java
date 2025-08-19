package com.ss.android.ugc.aweme.search.vos.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class VosInitData implements Serializable {

    @SerializedName("words")
    public final List<VosSugWord> words;

    public final VosInitData copy(List<VosSugWord> list) {
        return new VosInitData(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof VosInitData) && Intrinsics.areEqual(this.words, ((VosInitData) obj).words);
    }

    public int hashCode() {
        List<VosSugWord> list = this.words;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VosInitData(words=");
        sb.append(this.words);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<VosSugWord> getWords() {
        return this.words;
    }

    public VosInitData() {
        this(null);
    }

    public VosInitData(List<VosSugWord> list) {
        this.words = list;
    }
}
