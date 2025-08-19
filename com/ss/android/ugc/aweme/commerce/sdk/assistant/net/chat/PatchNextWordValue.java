package com.ss.android.ugc.aweme.commerce.sdk.assistant.net.chat;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PatchNextWordValue {

    @SerializedName("next_word")
    public final String nextWord;

    public final PatchNextWordValue copy(String str) {
        return new PatchNextWordValue(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PatchNextWordValue) && Intrinsics.areEqual(this.nextWord, ((PatchNextWordValue) obj).nextWord);
    }

    public int hashCode() {
        String str = this.nextWord;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PatchNextWordValue(nextWord=");
        sb.append(this.nextWord);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getNextWord() {
        return this.nextWord;
    }

    public PatchNextWordValue() {
        this(null);
    }

    public PatchNextWordValue(String str) {
        this.nextWord = str;
    }
}
