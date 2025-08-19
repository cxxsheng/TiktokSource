package com.bytedance.libcore.dataappend;

import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class UploadData {
    public List<Integer> canDataSalvageTypes = CollectionsKt__CollectionsKt.emptyList();
    public long coldLaunchNum;
    public int feedbackID;
    public long feedbackTime;
    public long startingTime;

    public final List<Integer> getCanDataSalvageTypes() {
        return this.canDataSalvageTypes;
    }

    public final long getColdLaunchNum() {
        return this.coldLaunchNum;
    }

    public final int getFeedbackID() {
        return this.feedbackID;
    }

    public final long getFeedbackTime() {
        return this.feedbackTime;
    }

    public final long getStartingTime() {
        return this.startingTime;
    }

    public final void setColdLaunchNum(long j) {
        this.coldLaunchNum = j;
    }

    public final void setFeedbackID(int i) {
        this.feedbackID = i;
    }

    public final void setFeedbackTime(long j) {
        this.feedbackTime = j;
    }

    public final void setStartingTime(long j) {
        this.startingTime = j;
    }

    public final void setCanDataSalvageTypes(List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.canDataSalvageTypes = list;
    }
}
