package com.ss.android.ugc.aweme.shortvideo.subtitle;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class HighlightResponse implements Serializable {

    @SerializedName("origin_str")
    public final String originStr;

    @SerializedName("utterances")
    public final ArrayList<UtteranceWithWords> utterances;

    public final HighlightResponse copy(ArrayList<UtteranceWithWords> utterances, String str) {
        Intrinsics.checkNotNullParameter(utterances, "utterances");
        return new HighlightResponse(utterances, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HighlightResponse)) {
            return false;
        }
        HighlightResponse highlightResponse = (HighlightResponse) obj;
        return Intrinsics.areEqual(this.utterances, highlightResponse.utterances) && Intrinsics.areEqual(this.originStr, highlightResponse.originStr);
    }

    public int hashCode() {
        int iHashCode = this.utterances.hashCode() * 31;
        String str = this.originStr;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HighlightResponse(utterances=");
        sb.append(this.utterances);
        sb.append(", originStr=");
        sb.append(this.originStr);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getOriginStr() {
        return this.originStr;
    }

    public final ArrayList<UtteranceWithWords> getUtterances() {
        return this.utterances;
    }

    public HighlightResponse(ArrayList<UtteranceWithWords> utterances, String str) {
        Intrinsics.checkNotNullParameter(utterances, "utterances");
        this.utterances = utterances;
        this.originStr = str;
    }
}
