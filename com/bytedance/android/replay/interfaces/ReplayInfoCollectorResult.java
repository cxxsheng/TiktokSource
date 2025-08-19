package com.bytedance.android.replay.interfaces;

import X.InterfaceC851870XNe;
import com.bytedance.android.replay.business.viewinfo.model.CustomLogDetailInfo;
import com.bytedance.android.replay.business.viewinfo.model.CustomStateDetailInfo;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class ReplayInfoCollectorResult {
    public final long collectTime;
    public final List<CustomLogDetailInfo> logInfo;
    public final List<CustomStateDetailInfo> stateInfo;
    public final InterfaceC851870XNe trigger;

    private Object[] getObjects() {
        return new Object[]{this.stateInfo, this.logInfo, Long.valueOf(this.collectTime), this.trigger};
    }

    public final ReplayInfoCollectorResult copy(List<CustomStateDetailInfo> stateInfo, List<CustomLogDetailInfo> logInfo, long j, InterfaceC851870XNe trigger) {
        Intrinsics.checkNotNullParameter(stateInfo, "stateInfo");
        Intrinsics.checkNotNullParameter(logInfo, "logInfo");
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        return new ReplayInfoCollectorResult(stateInfo, logInfo, j, trigger);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ReplayInfoCollectorResult) {
            return CheckNpe.checkEqual(((ReplayInfoCollectorResult) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ReplayInfoCollectorResult:%s,%s,%s,%s", getObjects());
    }

    public final long getCollectTime() {
        return this.collectTime;
    }

    public final List<CustomLogDetailInfo> getLogInfo() {
        return this.logInfo;
    }

    public final List<CustomStateDetailInfo> getStateInfo() {
        return this.stateInfo;
    }

    public final InterfaceC851870XNe getTrigger() {
        return this.trigger;
    }

    public ReplayInfoCollectorResult(List<CustomStateDetailInfo> stateInfo, List<CustomLogDetailInfo> logInfo, long j, InterfaceC851870XNe trigger) {
        Intrinsics.checkNotNullParameter(stateInfo, "stateInfo");
        Intrinsics.checkNotNullParameter(logInfo, "logInfo");
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        this.stateInfo = stateInfo;
        this.logInfo = logInfo;
        this.collectTime = j;
        this.trigger = trigger;
    }
}
