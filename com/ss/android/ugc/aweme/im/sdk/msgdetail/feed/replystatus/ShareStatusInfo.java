package com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.replystatus;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class ShareStatusInfo extends BaseResponse {

    @SerializedName("from_uid")
    public final Long a;

    @SerializedName("sec_from_uid")
    public String b;

    @SerializedName("aweme_id")
    public Long c;

    @SerializedName("has_read")
    public boolean d;

    @SerializedName("chat_replied")
    public boolean e;

    @SerializedName("biz_code")
    public final int f;

    public final int hashCode() {
        int iHashCode;
        Long l = this.c;
        int iHashCode2 = 0;
        if (l != null) {
            iHashCode = l.hashCode();
        } else {
            iHashCode = 0;
        }
        String str = this.b;
        if (str != null) {
            iHashCode2 = str.hashCode();
        }
        return iHashCode + iHashCode2;
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareStatusInfo(fromUid=");
        sb.append(this.a);
        sb.append(", secFromUid=");
        sb.append(this.b);
        sb.append(", awemeId=");
        sb.append(this.c);
        sb.append(", hasRead=");
        sb.append(this.d);
        sb.append(", chatReplied=");
        sb.append(this.e);
        sb.append(", bizCode=");
        sb.append(this.f);
        sb.append(", fetchRequestTime=");
        sb.append(0L);
        sb.append(", postReadRequestTime=");
        sb.append(0L);
        sb.append(", cacheTime=");
        sb.append(0L);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        Long l;
        if (!(obj instanceof ShareStatusInfo) || (l = this.c) == null) {
            return false;
        }
        ShareStatusInfo shareStatusInfo = (ShareStatusInfo) obj;
        if (!Intrinsics.areEqual(l, shareStatusInfo.c) || !Intrinsics.areEqual(this.b, shareStatusInfo.b)) {
            return false;
        }
        return true;
    }
}
