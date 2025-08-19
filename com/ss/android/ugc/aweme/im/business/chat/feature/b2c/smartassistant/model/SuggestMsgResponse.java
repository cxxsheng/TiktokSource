package com.ss.android.ugc.aweme.im.business.chat.feature.b2c.smartassistant.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.inputtips.idletips.smartassistant.model.ws.SuggestMsg;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class SuggestMsgResponse extends BaseResponse {

    @SerializedName("suggest_message")
    public final List<SuggestMsg> a;

    @SerializedName("recommend_id")
    public final Long b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SuggestMsgResponse)) {
            return false;
        }
        SuggestMsgResponse suggestMsgResponse = (SuggestMsgResponse) obj;
        return Intrinsics.areEqual(this.a, suggestMsgResponse.a) && Intrinsics.areEqual(this.b, suggestMsgResponse.b);
    }

    public final int hashCode() {
        List<SuggestMsg> list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Long l = this.b;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SuggestMsgResponse(suggestMsgList=");
        sb.append(this.a);
        sb.append(", recommendId=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LJJLIIIJLJLI() {
        return this.b;
    }

    public final List<SuggestMsg> LJJLIIIJLLLLLLLZ() {
        return this.a;
    }

    public SuggestMsgResponse() {
        this(null, 0L);
    }

    public SuggestMsgResponse(List<SuggestMsg> list, Long l) {
        this.a = list;
        this.b = l;
    }
}
