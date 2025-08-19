package com.ss.android.ugc.aweme.teen.search.general.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class TeenSugWord {

    @SerializedName("icon")
    public final Integer icon;

    @SerializedName("id")
    public final String id;

    @SerializedName("source")
    public final Integer source;

    @SerializedName("word")
    public final String word;

    public final TeenSugWord copy(String str, String str2, Integer num, Integer num2) {
        return new TeenSugWord(str, str2, num, num2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TeenSugWord)) {
            return false;
        }
        TeenSugWord teenSugWord = (TeenSugWord) obj;
        return Intrinsics.areEqual(this.id, teenSugWord.id) && Intrinsics.areEqual(this.word, teenSugWord.word) && Intrinsics.areEqual(this.icon, teenSugWord.icon) && Intrinsics.areEqual(this.source, teenSugWord.source);
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.word;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.icon;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.source;
        return iHashCode3 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TeenSugWord(id=");
        sb.append(this.id);
        sb.append(", word=");
        sb.append(this.word);
        sb.append(", icon=");
        sb.append(this.icon);
        sb.append(", source=");
        sb.append(this.source);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getIcon() {
        return this.icon;
    }

    public final String getId() {
        return this.id;
    }

    public final Integer getSource() {
        return this.source;
    }

    public final String getWord() {
        return this.word;
    }

    public TeenSugWord() {
        this(null, null, null, null);
    }

    public TeenSugWord(String str, String str2, Integer num, Integer num2) {
        this.id = str;
        this.word = str2;
        this.icon = num;
        this.source = num2;
    }
}
