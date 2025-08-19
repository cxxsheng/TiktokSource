package com.ss.android.ugc.aweme.shortvideo.aigc.model.ret;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class SplitResponseParams {

    @SerializedName("algo_status_code")
    public final int algoStatusCode;

    @SerializedName("algo_status_message")
    public final String algoStatusMessage;

    @SerializedName("data")
    public final Data data;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final Extra extra;

    @SerializedName("message")
    public final String message;

    @SerializedName("rpc_gateway_status_code")
    public final int rpcGatewayStatusCode;

    @SerializedName("rpc_gateway_status_message")
    public final String rpcGatewayStatusMessage;

    @SerializedName("status_code")
    public final int statusCode;

    @SerializedName("status_msg")
    public final String statusMsg;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.algoStatusCode), this.algoStatusMessage, this.data, this.extra, this.message, Integer.valueOf(this.rpcGatewayStatusCode), this.rpcGatewayStatusMessage, Integer.valueOf(this.statusCode), this.statusMsg};
    }

    public final SplitResponseParams copy(int i, String algoStatusMessage, Data data, Extra extra, String message, int i2, String rpcGatewayStatusMessage, int i3, String statusMsg) {
        Intrinsics.checkNotNullParameter(algoStatusMessage, "algoStatusMessage");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(rpcGatewayStatusMessage, "rpcGatewayStatusMessage");
        Intrinsics.checkNotNullParameter(statusMsg, "statusMsg");
        return new SplitResponseParams(i, algoStatusMessage, data, extra, message, i2, rpcGatewayStatusMessage, i3, statusMsg);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SplitResponseParams) {
            return CheckNpe.checkEqual(((SplitResponseParams) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SplitResponseParams:%s,%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final int getAlgoStatusCode() {
        return this.algoStatusCode;
    }

    public final String getAlgoStatusMessage() {
        return this.algoStatusMessage;
    }

    public final Data getData() {
        return this.data;
    }

    public final Extra getExtra() {
        return this.extra;
    }

    public final String getMessage() {
        return this.message;
    }

    public final int getRpcGatewayStatusCode() {
        return this.rpcGatewayStatusCode;
    }

    public final String getRpcGatewayStatusMessage() {
        return this.rpcGatewayStatusMessage;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    public SplitResponseParams(int i, String algoStatusMessage, Data data, Extra extra, String message, int i2, String rpcGatewayStatusMessage, int i3, String statusMsg) {
        Intrinsics.checkNotNullParameter(algoStatusMessage, "algoStatusMessage");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(rpcGatewayStatusMessage, "rpcGatewayStatusMessage");
        Intrinsics.checkNotNullParameter(statusMsg, "statusMsg");
        this.algoStatusCode = i;
        this.algoStatusMessage = algoStatusMessage;
        this.data = data;
        this.extra = extra;
        this.message = message;
        this.rpcGatewayStatusCode = i2;
        this.rpcGatewayStatusMessage = rpcGatewayStatusMessage;
        this.statusCode = i3;
        this.statusMsg = statusMsg;
    }
}
