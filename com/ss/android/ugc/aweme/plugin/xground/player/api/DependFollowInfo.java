package com.ss.android.ugc.aweme.plugin.xground.player.api;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes17.dex */
public final class DependFollowInfo {
    public final int channelId;
    public final long followUserId;
    public int from;
    public final int fromPre;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.from), Integer.valueOf(this.fromPre), Integer.valueOf(this.channelId), Long.valueOf(this.followUserId)};
    }

    public final DependFollowInfo copy(int i, int i2, int i3, long j) {
        return new DependFollowInfo(i, i2, i3, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DependFollowInfo) {
            return CheckNpe.checkEqual(((DependFollowInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("DependFollowInfo:%s,%s,%s,%s", getObjects());
    }

    public final int getChannelId() {
        return this.channelId;
    }

    public final long getFollowUserId() {
        return this.followUserId;
    }

    public final int getFrom() {
        return this.from;
    }

    public final int getFromPre() {
        return this.fromPre;
    }

    public final void setFrom(int i) {
        this.from = i;
    }

    public DependFollowInfo(int i, int i2, int i3, long j) {
        this.from = i;
        this.fromPre = i2;
        this.channelId = i3;
        this.followUserId = j;
    }
}
