package com.ss.android.ugc.aweme.im.business.baninfo;

import X.C970360bFX;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class ImBanInfoResponse extends BaseResponse {

    @SerializedName("message_info")
    public final C970360bFX a;

    @SerializedName("punish_id_list")
    public final List<Long> b;

    @SerializedName("is_punished")
    public final Boolean c;

    @SerializedName("disable_im_action")
    public final Boolean d;

    @SerializedName("disable_im_action_expire_time")
    public final Long e;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImBanInfoResponse)) {
            return false;
        }
        ImBanInfoResponse imBanInfoResponse = (ImBanInfoResponse) obj;
        return Intrinsics.areEqual(this.a, imBanInfoResponse.a) && Intrinsics.areEqual(this.b, imBanInfoResponse.b) && Intrinsics.areEqual(this.c, imBanInfoResponse.c) && Intrinsics.areEqual(this.d, imBanInfoResponse.d) && Intrinsics.areEqual(this.e, imBanInfoResponse.e);
    }

    public final int hashCode() {
        C970360bFX c970360bFX = this.a;
        int iHashCode = (c970360bFX == null ? 0 : c970360bFX.hashCode()) * 31;
        List<Long> list = this.b;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Boolean bool = this.c;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.d;
        int iHashCode4 = (iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Long l = this.e;
        return iHashCode4 + (l != null ? l.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImBanInfoResponse(info=");
        sb.append(this.a);
        sb.append(", punishIdList=");
        sb.append(this.b);
        sb.append(", isPunished=");
        sb.append(this.c);
        sb.append(", disableImAction=");
        sb.append(this.d);
        sb.append(", disableImActionExpireTime=");
        sb.append(this.e);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LJJLIIIJLJLI() {
        return this.d;
    }

    public final Long LJJLIIIJLLLLLLLZ() {
        return this.e;
    }

    public final C970360bFX LJJLIIJ() {
        return this.a;
    }

    public final List<Long> LJJLJ() {
        return this.b;
    }

    public final Boolean LJJLJLI() {
        return this.c;
    }

    public ImBanInfoResponse() {
        this(null, null, Boolean.FALSE, Boolean.FALSE, null);
    }

    public ImBanInfoResponse(C970360bFX c970360bFX, List<Long> list, Boolean bool, Boolean bool2, Long l) {
        this.a = c970360bFX;
        this.b = list;
        this.c = bool;
        this.d = bool2;
        this.e = l;
    }
}
