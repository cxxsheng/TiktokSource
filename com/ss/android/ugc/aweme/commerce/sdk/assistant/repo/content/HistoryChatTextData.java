package com.ss.android.ugc.aweme.commerce.sdk.assistant.repo.content;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class HistoryChatTextData {

    @SerializedName("text")
    public final String text;

    @SerializedName("text_pos")
    public final Integer textPos;

    public final HistoryChatTextData copy(String str, Integer num) {
        return new HistoryChatTextData(str, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HistoryChatTextData)) {
            return false;
        }
        HistoryChatTextData historyChatTextData = (HistoryChatTextData) obj;
        return Intrinsics.areEqual(this.text, historyChatTextData.text) && Intrinsics.areEqual(this.textPos, historyChatTextData.textPos);
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.textPos;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HistoryChatTextData(text=");
        sb.append(this.text);
        sb.append(", textPos=");
        sb.append(this.textPos);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getText() {
        return this.text;
    }

    public final Integer getTextPos() {
        return this.textPos;
    }

    public HistoryChatTextData() {
        this(null, null);
    }

    public HistoryChatTextData(String str, Integer num) {
        this.text = str;
        this.textPos = num;
    }
}
