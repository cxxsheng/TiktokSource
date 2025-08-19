package com.bytedance.ies.im.core.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class CheckExtra implements Serializable {

    @SerializedName("status_code")
    public final int checkCode;

    @SerializedName("status_msg")
    public final CheckMessage checkMsg;

    public final CheckExtra copy(int i, CheckMessage checkMessage) {
        return new CheckExtra(i, checkMessage);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CheckExtra)) {
            return false;
        }
        CheckExtra checkExtra = (CheckExtra) obj;
        return this.checkCode == checkExtra.checkCode && Intrinsics.areEqual(this.checkMsg, checkExtra.checkMsg);
    }

    public int hashCode() {
        int i = this.checkCode * 31;
        CheckMessage checkMessage = this.checkMsg;
        return i + (checkMessage == null ? 0 : checkMessage.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CheckExtra(checkCode=");
        sb.append(this.checkCode);
        sb.append(", checkMsg=");
        sb.append(this.checkMsg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getCheckCode() {
        return this.checkCode;
    }

    public final CheckMessage getCheckMsg() {
        return this.checkMsg;
    }

    public CheckExtra(int i, CheckMessage checkMessage) {
        this.checkCode = i;
        this.checkMsg = checkMessage;
    }
}
