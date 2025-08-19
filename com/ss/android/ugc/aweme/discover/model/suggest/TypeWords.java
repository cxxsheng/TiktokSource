package com.ss.android.ugc.aweme.discover.model.suggest;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class TypeWords {

    @SerializedName("params")
    public final TypeWordsParams params;

    @SerializedName("source")
    public final String source;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    @SerializedName("type")
    public final String type;

    @SerializedName("words")
    public final List<Word> words;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TypeWords)) {
            return false;
        }
        TypeWords typeWords = (TypeWords) obj;
        return Intrinsics.areEqual(this.source, typeWords.source) && Intrinsics.areEqual(this.type, typeWords.type) && Intrinsics.areEqual(this.words, typeWords.words) && Intrinsics.areEqual(this.title, typeWords.title) && Intrinsics.areEqual(this.params, typeWords.params);
    }

    public final int hashCode() {
        String str = this.source;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.type;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<Word> list = this.words;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str3 = this.title;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        TypeWordsParams typeWordsParams = this.params;
        return iHashCode4 + (typeWordsParams != null ? typeWordsParams.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TypeWords(source=");
        sb.append(this.source);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", words=");
        sb.append(this.words);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", params=");
        sb.append(this.params);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final TypeWordsParams LIZ() {
        return this.params;
    }

    public final String LIZIZ() {
        return this.source;
    }

    public final String LIZJ() {
        return this.title;
    }

    public final List<Word> LIZLLL() {
        return this.words;
    }

    public final String getType() {
        return this.type;
    }

    public TypeWords() {
        this(null, null, null, null, null);
    }

    public TypeWords(String str, String str2, List<Word> list, String str3, TypeWordsParams typeWordsParams) {
        this.source = str;
        this.type = str2;
        this.words = list;
        this.title = str3;
        this.params = typeWordsParams;
    }
}
