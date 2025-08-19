package com.ss.android.ugc.aweme.miniluna.idl.share;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class ReportActionsResponse extends BaseResponse {

    @SerializedName("actions")
    public final List<ShareItem> a;

    @SerializedName("result")
    public final String b;

    @SerializedName("msg")
    public final String c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ReportActionsResponse) {
            return CheckNpe.checkEqual(((ReportActionsResponse) obj).getObjects(), getObjects());
        }
        return false;
    }

    public final Object[] getObjects() {
        return new Object[]{this.a, this.b, this.c};
    }

    public final int hashCode() {
        return Objects.hash(getObjects());
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        return CheckNpe.toStringFormat("ReportActionsResponse:%s,%s,%s", getObjects());
    }

    public final List<ShareItem> LJJLIIIJLJLI() {
        return this.a;
    }

    public ReportActionsResponse(List<ShareItem> shareItems, String result, String msg) {
        Intrinsics.checkNotNullParameter(shareItems, "shareItems");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.a = shareItems;
        this.b = result;
        this.c = msg;
    }
}
