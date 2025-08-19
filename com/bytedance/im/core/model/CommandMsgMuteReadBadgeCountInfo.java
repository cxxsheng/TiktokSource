package com.bytedance.im.core.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes17.dex */
public final class CommandMsgMuteReadBadgeCountInfo {

    @SerializedName("type")
    public final int LIZ;

    @SerializedName("read_badge_count")
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CommandMsgMuteReadBadgeCountInfo) {
            return CheckNpe.checkEqual(((CommandMsgMuteReadBadgeCountInfo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CommandMsgMuteReadBadgeCountInfo:%s,%s", LIZ());
    }

    public CommandMsgMuteReadBadgeCountInfo() {
        this(0, 0);
    }

    public CommandMsgMuteReadBadgeCountInfo(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
