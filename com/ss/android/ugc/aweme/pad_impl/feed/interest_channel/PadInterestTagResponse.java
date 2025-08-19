package com.ss.android.ugc.aweme.pad_impl.feed.interest_channel;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PadInterestTagResponse extends BaseResponse {

    @SerializedName("tags")
    public final List<PadInterestTag> tags;

    public final PadInterestTagResponse copy(List<PadInterestTag> list) {
        return new PadInterestTagResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PadInterestTagResponse) && Intrinsics.areEqual(this.tags, ((PadInterestTagResponse) obj).tags);
    }

    public int hashCode() {
        List<PadInterestTag> list = this.tags;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PadInterestTagResponse(tags=");
        sb.append(this.tags);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<PadInterestTag> getTags() {
        return this.tags;
    }

    public PadInterestTagResponse() {
        this(null);
    }

    public PadInterestTagResponse(List<PadInterestTag> list) {
        this.tags = list;
    }
}
