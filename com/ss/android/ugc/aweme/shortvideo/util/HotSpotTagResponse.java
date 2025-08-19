package com.ss.android.ugc.aweme.shortvideo.util;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.discover.model.HotSearchItem;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class HotSpotTagResponse extends BaseResponse implements Serializable {

    @SerializedName("all_sentences")
    public final List<HotSearchItem> allSentences;

    @SerializedName("log_pb")
    public final Object logPb;

    @SerializedName("rec_sentences")
    public final List<HotSearchItem> recSentences;

    public final HotSpotTagResponse copy(List<? extends HotSearchItem> list, List<? extends HotSearchItem> list2, Object obj) {
        return new HotSpotTagResponse(list, list2, obj);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HotSpotTagResponse)) {
            return false;
        }
        HotSpotTagResponse hotSpotTagResponse = (HotSpotTagResponse) obj;
        return Intrinsics.areEqual(this.recSentences, hotSpotTagResponse.recSentences) && Intrinsics.areEqual(this.allSentences, hotSpotTagResponse.allSentences) && Intrinsics.areEqual(this.logPb, hotSpotTagResponse.logPb);
    }

    public int hashCode() {
        List<HotSearchItem> list = this.recSentences;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<HotSearchItem> list2 = this.allSentences;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        Object obj = this.logPb;
        return iHashCode2 + (obj != null ? obj.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HotSpotTagResponse(recSentences=");
        sb.append(this.recSentences);
        sb.append(", allSentences=");
        sb.append(this.allSentences);
        sb.append(", logPb=");
        sb.append(this.logPb);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<HotSearchItem> getAllSentences() {
        return this.allSentences;
    }

    public final Object getLogPb() {
        return this.logPb;
    }

    public final List<HotSearchItem> getRecSentences() {
        return this.recSentences;
    }

    public HotSpotTagResponse() {
        this(null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public HotSpotTagResponse(List<? extends HotSearchItem> list, List<? extends HotSearchItem> list2, Object obj) {
        this.recSentences = list;
        this.allSentences = list2;
        this.logPb = obj;
    }
}
