package com.ss.android.ugc.aweme.commerce.sdk.assistant.repo.content;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class HistoryWelcomeInfoData {

    @SerializedName("image")
    public final HistoryImageData image;

    @SerializedName("text")
    public final String text;

    public final HistoryWelcomeInfoData copy(String str, HistoryImageData historyImageData) {
        return new HistoryWelcomeInfoData(str, historyImageData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HistoryWelcomeInfoData)) {
            return false;
        }
        HistoryWelcomeInfoData historyWelcomeInfoData = (HistoryWelcomeInfoData) obj;
        return Intrinsics.areEqual(this.text, historyWelcomeInfoData.text) && Intrinsics.areEqual(this.image, historyWelcomeInfoData.image);
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        HistoryImageData historyImageData = this.image;
        return iHashCode + (historyImageData != null ? historyImageData.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HistoryWelcomeInfoData(text=");
        sb.append(this.text);
        sb.append(", image=");
        sb.append(this.image);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final HistoryImageData getImage() {
        return this.image;
    }

    public final String getText() {
        return this.text;
    }

    public HistoryWelcomeInfoData() {
        this(null, null);
    }

    public HistoryWelcomeInfoData(String str, HistoryImageData historyImageData) {
        this.text = str;
        this.image = historyImageData;
    }
}
