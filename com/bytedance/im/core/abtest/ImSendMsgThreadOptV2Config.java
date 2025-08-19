package com.bytedance.im.core.abtest;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes.dex */
public final class ImSendMsgThreadOptV2Config {

    @SerializedName("enable_async")
    public boolean enableAsync;

    @SerializedName("enable_opt_send_msg")
    public boolean enableOptSendMsg;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.enableOptSendMsg), Boolean.valueOf(this.enableAsync)};
    }

    public final ImSendMsgThreadOptV2Config copy(boolean z, boolean z2) {
        return new ImSendMsgThreadOptV2Config(z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ImSendMsgThreadOptV2Config) {
            return CheckNpe.checkEqual(((ImSendMsgThreadOptV2Config) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ImSendMsgThreadOptV2Config:%s,%s", getObjects());
    }

    public final boolean getEnableAsync() {
        return this.enableAsync;
    }

    public final boolean getEnableOptSendMsg() {
        return this.enableOptSendMsg;
    }

    public ImSendMsgThreadOptV2Config() {
        this(false, false);
    }

    public final void setEnableAsync(boolean z) {
        this.enableAsync = z;
    }

    public final void setEnableOptSendMsg(boolean z) {
        this.enableOptSendMsg = z;
    }

    public ImSendMsgThreadOptV2Config(boolean z, boolean z2) {
        this.enableOptSendMsg = z;
        this.enableAsync = z2;
    }
}
