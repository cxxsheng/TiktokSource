package com.ss.ugc.aweme;

import X.InterfaceC21579719Qq;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class SuggestOneWordOfSearchCommonBar implements Serializable, InterfaceC21579719Qq {

    @SerializedName("info")
    public String info;

    @SerializedName("schema")
    public String schema;

    @SerializedName("word")
    public String word;

    @SerializedName("word_id")
    public String wordId;

    public final SuggestOneWordOfSearchCommonBar copy(String str, String str2, String str3, String str4) {
        return new SuggestOneWordOfSearchCommonBar(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SuggestOneWordOfSearchCommonBar)) {
            return false;
        }
        SuggestOneWordOfSearchCommonBar suggestOneWordOfSearchCommonBar = (SuggestOneWordOfSearchCommonBar) obj;
        return Intrinsics.areEqual(this.word, suggestOneWordOfSearchCommonBar.word) && Intrinsics.areEqual(this.wordId, suggestOneWordOfSearchCommonBar.wordId) && Intrinsics.areEqual(this.schema, suggestOneWordOfSearchCommonBar.schema) && Intrinsics.areEqual(this.info, suggestOneWordOfSearchCommonBar.info);
    }

    public int hashCode() {
        String str = this.word;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.wordId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.schema;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.info;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SuggestOneWordOfSearchCommonBar(word=");
        sb.append(this.word);
        sb.append(", wordId=");
        sb.append(this.wordId);
        sb.append(", schema=");
        sb.append(this.schema);
        sb.append(", info=");
        sb.append(this.info);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getInfo() {
        return this.info;
    }

    @Override // X.InterfaceC21579719Qq
    public String getInfoOfOneWord() {
        return this.info;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getWord() {
        return this.word;
    }

    public final String getWordId() {
        return this.wordId;
    }

    @Override // X.InterfaceC21579719Qq
    public String getWordIdOfOneWord() {
        return this.wordId;
    }

    @Override // X.InterfaceC21579719Qq
    public String getWordOfOneWord() {
        return this.word;
    }

    public SuggestOneWordOfSearchCommonBar() {
        this(null, null, null, null);
    }

    public final void setInfo(String str) {
        this.info = str;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public final void setWord(String str) {
        this.word = str;
    }

    public final void setWordId(String str) {
        this.wordId = str;
    }

    public SuggestOneWordOfSearchCommonBar(String str, String str2, String str3, String str4) {
        this.word = str;
        this.wordId = str2;
        this.schema = str3;
        this.info = str4;
    }
}
