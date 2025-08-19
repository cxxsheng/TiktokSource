package com.ss.android.ugc.aweme.discover.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class Segment implements Serializable {

    @SerializedName("argb")
    public final String argb;

    @SerializedName("words")
    public final String words;

    public final Segment copy(String str, String str2) {
        return new Segment(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Segment)) {
            return false;
        }
        Segment segment = (Segment) obj;
        return Intrinsics.areEqual(this.words, segment.words) && Intrinsics.areEqual(this.argb, segment.argb);
    }

    public int hashCode() {
        String str = this.words;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.argb;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Segment(words=");
        sb.append(this.words);
        sb.append(", argb=");
        sb.append(this.argb);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getArgb() {
        return this.argb;
    }

    public final String getWords() {
        return this.words;
    }

    public Segment() {
        this(null, null);
    }

    public Segment(String str, String str2) {
        this.words = str;
        this.argb = str2;
    }
}
