package com.bytedance.android.livesdkapi.minigame;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class LiveRoomData implements Serializable {

    @SerializedName("comment_count")
    public long commentCount;

    @SerializedName("gift_count")
    public long giftCount;

    @SerializedName("live_tips")
    public String liveTips;

    @SerializedName("new_fans_count")
    public long newFansCount;

    @SerializedName("should_show")
    public boolean shouldShow;

    @SerializedName("watch_count")
    public long watchCount;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.shouldShow), this.liveTips, Long.valueOf(this.watchCount), Long.valueOf(this.newFansCount), Long.valueOf(this.commentCount), Long.valueOf(this.giftCount)};
    }

    public final LiveRoomData copy(boolean z, String liveTips, long j, long j2, long j3, long j4) {
        Intrinsics.checkNotNullParameter(liveTips, "liveTips");
        return new LiveRoomData(z, liveTips, j, j2, j3, j4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LiveRoomData) {
            return CheckNpe.checkEqual(((LiveRoomData) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("LiveRoomData:%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final long getCommentCount() {
        return this.commentCount;
    }

    public final long getGiftCount() {
        return this.giftCount;
    }

    public final String getLiveTips() {
        return this.liveTips;
    }

    public final long getNewFansCount() {
        return this.newFansCount;
    }

    public final boolean getShouldShow() {
        return this.shouldShow;
    }

    public final long getWatchCount() {
        return this.watchCount;
    }

    public LiveRoomData() {
        this(false, "", 0L, 0L, 0L, 0L);
    }

    public final void setCommentCount(long j) {
        this.commentCount = j;
    }

    public final void setGiftCount(long j) {
        this.giftCount = j;
    }

    public final void setNewFansCount(long j) {
        this.newFansCount = j;
    }

    public final void setShouldShow(boolean z) {
        this.shouldShow = z;
    }

    public final void setWatchCount(long j) {
        this.watchCount = j;
    }

    public final void setLiveTips(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.liveTips = str;
    }

    public LiveRoomData(boolean z, String liveTips, long j, long j2, long j3, long j4) {
        Intrinsics.checkNotNullParameter(liveTips, "liveTips");
        this.shouldShow = z;
        this.liveTips = liveTips;
        this.watchCount = j;
        this.newFansCount = j2;
        this.commentCount = j3;
        this.giftCount = j4;
    }
}
