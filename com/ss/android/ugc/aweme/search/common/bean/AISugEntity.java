package com.ss.android.ugc.aweme.search.common.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AISugEntity implements Serializable {

    @SerializedName("word")
    public String word;

    public final AISugEntity copy(String str) {
        return new AISugEntity(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AISugEntity) && Intrinsics.areEqual(this.word, ((AISugEntity) obj).word);
    }

    public int hashCode() {
        String str = this.word;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AISugEntity(word=");
        sb.append(this.word);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getWord() {
        return this.word;
    }

    public AISugEntity() {
        this(null);
    }

    public final void setWord(String str) {
        this.word = str;
    }

    public AISugEntity(String str) {
        this.word = str;
    }
}
