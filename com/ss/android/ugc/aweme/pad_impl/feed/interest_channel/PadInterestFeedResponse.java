package com.ss.android.ugc.aweme.pad_impl.feed.interest_channel;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PadInterestFeedResponse extends BaseResponse {

    @SerializedName("aweme_list")
    public final List<Aweme> aweme_list;

    public final PadInterestFeedResponse copy(List<? extends Aweme> list) {
        return new PadInterestFeedResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PadInterestFeedResponse) && Intrinsics.areEqual(this.aweme_list, ((PadInterestFeedResponse) obj).aweme_list);
    }

    public int hashCode() {
        List<Aweme> list = this.aweme_list;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PadInterestFeedResponse(aweme_list=");
        sb.append(this.aweme_list);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Aweme> getAweme_list() {
        return this.aweme_list;
    }

    public PadInterestFeedResponse() {
        this(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PadInterestFeedResponse(List<? extends Aweme> list) {
        this.aweme_list = list;
    }
}
