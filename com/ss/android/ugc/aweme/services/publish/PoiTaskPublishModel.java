package com.ss.android.ugc.aweme.services.publish;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class PoiTaskPublishModel {
    public final String taskId;

    private Object[] getObjects() {
        return new Object[]{this.taskId};
    }

    public final PoiTaskPublishModel copy(String taskId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        return new PoiTaskPublishModel(taskId);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PoiTaskPublishModel) {
            return CheckNpe.checkEqual(((PoiTaskPublishModel) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PoiTaskPublishModel:%s", getObjects());
    }

    public final String getTaskId() {
        return this.taskId;
    }

    public PoiTaskPublishModel(String taskId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        this.taskId = taskId;
    }
}
