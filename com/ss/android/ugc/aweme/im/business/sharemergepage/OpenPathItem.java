package com.ss.android.ugc.aweme.im.business.sharemergepage;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class OpenPathItem implements Serializable {

    @SerializedName("conv_short_id")
    public final String convShortId;

    @SerializedName("conv_type")
    public final int convType;

    @SerializedName("msg_id")
    public final String msgId;

    public final Object[] LIZ() {
        return new Object[]{this.msgId, this.convShortId, Integer.valueOf(this.convType)};
    }

    public final OpenPathItem copy(String msgId, String convShortId, int i) {
        Intrinsics.checkNotNullParameter(msgId, "msgId");
        Intrinsics.checkNotNullParameter(convShortId, "convShortId");
        return new OpenPathItem(msgId, convShortId, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OpenPathItem) {
            return CheckNpe.checkEqual(((OpenPathItem) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("OpenPathItem:%s,%s,%s", LIZ());
    }

    public final String getConvShortId() {
        return this.convShortId;
    }

    public final int getConvType() {
        return this.convType;
    }

    public final String getMsgId() {
        return this.msgId;
    }

    public OpenPathItem(String msgId, String convShortId, int i) {
        Intrinsics.checkNotNullParameter(msgId, "msgId");
        Intrinsics.checkNotNullParameter(convShortId, "convShortId");
        this.msgId = msgId;
        this.convShortId = convShortId;
        this.convType = i;
    }
}
