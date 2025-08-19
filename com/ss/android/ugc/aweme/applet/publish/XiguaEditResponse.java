package com.ss.android.ugc.aweme.applet.publish;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class XiguaEditResponse implements Serializable {

    @SerializedName("is_success")
    public final boolean isSuccess;

    @SerializedName("item_id")
    public final String item_id;

    @SerializedName("msg")
    public final String msg;

    @SerializedName("status_code")
    public final int statusCode;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.statusCode), this.msg, Boolean.valueOf(this.isSuccess), this.item_id};
    }

    public final XiguaEditResponse copy(int i, String msg, boolean z, String item_id) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(item_id, "item_id");
        return new XiguaEditResponse(i, msg, z, item_id);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof XiguaEditResponse) {
            return CheckNpe.checkEqual(((XiguaEditResponse) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("XiguaEditResponse:%s,%s,%s,%s", LIZ());
    }

    public final String getItem_id() {
        return this.item_id;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final boolean isSuccess() {
        return this.isSuccess;
    }

    public XiguaEditResponse() {
        this(0, "", false, "");
    }

    public XiguaEditResponse(int i, String msg, boolean z, String item_id) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(item_id, "item_id");
        this.statusCode = i;
        this.msg = msg;
        this.isSuccess = z;
        this.item_id = item_id;
    }
}
