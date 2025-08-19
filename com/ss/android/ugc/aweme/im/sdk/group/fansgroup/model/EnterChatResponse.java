package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model;

import X.C0MOR;
import X.C0UUX;
import X.C1718600uiN;
import X.C1723010upU;
import X.C1750220vXN;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class EnterChatResponse extends BaseResponse {

    @SerializedName("expression_info")
    public final C0MOR a;

    @SerializedName("total_message_info")
    public final C0UUX b;

    @SerializedName("service_msg_container_item_info")
    public final C1718600uiN c;

    @SerializedName("enterprise_consult_info")
    public final C1723010upU d;

    @SerializedName("general_floating_bar_list")
    public final List<C1750220vXN> e;
    public transient Integer f;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EnterChatResponse)) {
            return false;
        }
        EnterChatResponse enterChatResponse = (EnterChatResponse) obj;
        return Intrinsics.areEqual(this.a, enterChatResponse.a) && Intrinsics.areEqual(this.b, enterChatResponse.b) && Intrinsics.areEqual(this.c, enterChatResponse.c) && Intrinsics.areEqual(this.d, enterChatResponse.d) && Intrinsics.areEqual(this.e, enterChatResponse.e);
    }

    public final int hashCode() {
        C0MOR c0mor = this.a;
        int iHashCode = (c0mor == null ? 0 : c0mor.hashCode()) * 31;
        C0UUX c0uux = this.b;
        int iHashCode2 = (iHashCode + (c0uux == null ? 0 : c0uux.hashCode())) * 31;
        C1718600uiN c1718600uiN = this.c;
        int iHashCode3 = (iHashCode2 + (c1718600uiN == null ? 0 : c1718600uiN.hashCode())) * 31;
        C1723010upU c1723010upU = this.d;
        int iHashCode4 = (iHashCode3 + (c1723010upU == null ? 0 : c1723010upU.hashCode())) * 31;
        List<C1750220vXN> list = this.e;
        return iHashCode4 + (list != null ? list.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EnterChatResponse(expressionInfo=");
        sb.append(this.a);
        sb.append(", totalMessageInfo=");
        sb.append(this.b);
        sb.append(", serviceMsgContainerItemInfo=");
        sb.append(this.c);
        sb.append(", enterpriseConsultInfo=");
        sb.append(this.d);
        sb.append(", generalFloatingBarList=");
        sb.append(this.e);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1723010upU LJJLIIIJLJLI() {
        return this.d;
    }

    public final C0MOR LJJLIIIJLLLLLLLZ() {
        return this.a;
    }

    public final List<C1750220vXN> LJJLIIJ() {
        return this.e;
    }

    public final C1718600uiN LJJLJ() {
        return this.c;
    }

    public final C0UUX LJJLJLI() {
        return this.b;
    }

    public EnterChatResponse() {
        this(null, null, null, null, null);
    }

    public EnterChatResponse(C0MOR c0mor, C0UUX c0uux, C1718600uiN c1718600uiN, C1723010upU c1723010upU, List<C1750220vXN> list) {
        this.a = c0mor;
        this.b = c0uux;
        this.c = c1718600uiN;
        this.d = c1723010upU;
        this.e = list;
        this.f = 0;
    }
}
