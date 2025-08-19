package com.bytedance.android.xr.business.helper.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class LarkSendRequest {
    public final String email;
    public final String msg;
    public final String msgType;

    private Object[] getObjects() {
        return new Object[]{this.msg, this.email, this.msgType};
    }

    public final LarkSendRequest copy(String msg, String email, String msgType) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(msgType, "msgType");
        return new LarkSendRequest(msg, email, msgType);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LarkSendRequest) {
            return CheckNpe.checkEqual(((LarkSendRequest) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("LarkSendRequest:%s,%s,%s", getObjects());
    }

    public final String getEmail() {
        return this.email;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final String getMsgType() {
        return this.msgType;
    }

    public LarkSendRequest(String msg, String email, String msgType) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(msgType, "msgType");
        this.msg = msg;
        this.email = email;
        this.msgType = msgType;
    }
}
