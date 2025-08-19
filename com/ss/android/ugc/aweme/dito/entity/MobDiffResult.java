package com.ss.android.ugc.aweme.dito.entity;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class MobDiffResult implements Serializable {

    @SerializedName("changeList")
    public final List<MobDiffItem> changeList;

    @SerializedName("changeNodeList")
    public final List<String> changeNodeList;

    @SerializedName("screenHeight")
    public final int screenHeight;

    @SerializedName("screenWidth")
    public final int screenWidth;

    @SerializedName("timeGap")
    public final long timeGap;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.screenWidth), Integer.valueOf(this.screenHeight), this.changeList, Long.valueOf(this.timeGap), this.changeNodeList};
    }

    public final MobDiffResult copy(int i, int i2, List<MobDiffItem> changeList, long j, List<String> changeNodeList) {
        Intrinsics.checkNotNullParameter(changeList, "changeList");
        Intrinsics.checkNotNullParameter(changeNodeList, "changeNodeList");
        return new MobDiffResult(i, i2, changeList, j, changeNodeList);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MobDiffResult) {
            return CheckNpe.checkEqual(((MobDiffResult) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("MobDiffResult:%s,%s,%s,%s,%s", LIZ());
    }

    public final List<MobDiffItem> getChangeList() {
        return this.changeList;
    }

    public final List<String> getChangeNodeList() {
        return this.changeNodeList;
    }

    public final int getScreenHeight() {
        return this.screenHeight;
    }

    public final int getScreenWidth() {
        return this.screenWidth;
    }

    public final long getTimeGap() {
        return this.timeGap;
    }

    public MobDiffResult(int i, int i2, List<MobDiffItem> changeList, long j, List<String> changeNodeList) {
        Intrinsics.checkNotNullParameter(changeList, "changeList");
        Intrinsics.checkNotNullParameter(changeNodeList, "changeNodeList");
        this.screenWidth = i;
        this.screenHeight = i2;
        this.changeList = changeList;
        this.timeGap = j;
        this.changeNodeList = changeNodeList;
    }
}
