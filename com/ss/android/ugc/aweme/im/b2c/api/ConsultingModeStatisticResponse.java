package com.ss.android.ugc.aweme.im.b2c.api;

import X.C1865670yXa;
import X.C557810LnU;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class ConsultingModeStatisticResponse extends BaseResponse {

    @SerializedName("item_list")
    public final List<C557810LnU> a;

    @SerializedName("jump_schema")
    public final String b;

    @SerializedName("tip_text")
    public final String c;

    @SerializedName("quality_reception_static")
    public final C1865670yXa d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConsultingModeStatisticResponse)) {
            return false;
        }
        ConsultingModeStatisticResponse consultingModeStatisticResponse = (ConsultingModeStatisticResponse) obj;
        return Intrinsics.areEqual(this.a, consultingModeStatisticResponse.a) && Intrinsics.areEqual(this.b, consultingModeStatisticResponse.b) && Intrinsics.areEqual(this.c, consultingModeStatisticResponse.c) && Intrinsics.areEqual(this.d, consultingModeStatisticResponse.d);
    }

    public final int hashCode() {
        List<C557810LnU> list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        C1865670yXa c1865670yXa = this.d;
        return iHashCode3 + (c1865670yXa != null ? c1865670yXa.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ConsultingModeStatisticResponse(items=");
        sb.append(this.a);
        sb.append(", jumpSchema=");
        sb.append(this.b);
        sb.append(", tipsText=");
        sb.append(this.c);
        sb.append(", highMerchantStatistic=");
        sb.append(this.d);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1865670yXa LJJLIIIJLJLI() {
        return this.d;
    }

    public final String LJJLIIIJLLLLLLLZ() {
        return this.b;
    }

    public final String LJJLIIJ() {
        return this.c;
    }

    public final List<C557810LnU> getItems() {
        return this.a;
    }

    public ConsultingModeStatisticResponse() {
        this(null, null, null, null);
    }

    public ConsultingModeStatisticResponse(List<C557810LnU> list, String str, String str2, C1865670yXa c1865670yXa) {
        this.a = list;
        this.b = str;
        this.c = str2;
        this.d = c1865670yXa;
    }
}
