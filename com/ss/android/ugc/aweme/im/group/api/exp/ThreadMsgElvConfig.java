package com.ss.android.ugc.aweme.im.group.api.exp;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ThreadMsgElvConfig implements Serializable {

    @SerializedName("support_auto_show")
    public final Boolean autoShow;

    @SerializedName("jump_order")
    public final Integer jumpOrder;

    public final ThreadMsgElvConfig copy(Boolean bool, Integer num) {
        return new ThreadMsgElvConfig(bool, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ThreadMsgElvConfig)) {
            return false;
        }
        ThreadMsgElvConfig threadMsgElvConfig = (ThreadMsgElvConfig) obj;
        return Intrinsics.areEqual(this.autoShow, threadMsgElvConfig.autoShow) && Intrinsics.areEqual(this.jumpOrder, threadMsgElvConfig.jumpOrder);
    }

    public int hashCode() {
        Boolean bool = this.autoShow;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Integer num = this.jumpOrder;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ThreadMsgElvConfig(autoShow=");
        sb.append(this.autoShow);
        sb.append(", jumpOrder=");
        sb.append(this.jumpOrder);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean getAutoShow() {
        return this.autoShow;
    }

    public final Integer getJumpOrder() {
        return this.jumpOrder;
    }

    public ThreadMsgElvConfig() {
        this(null, null);
    }

    public ThreadMsgElvConfig(Boolean bool, Integer num) {
        this.autoShow = bool;
        this.jumpOrder = num;
    }
}
