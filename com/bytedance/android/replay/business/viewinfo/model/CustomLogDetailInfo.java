package com.bytedance.android.replay.business.viewinfo.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class CustomLogDetailInfo {
    public final List<String> logs;
    public final String tableName;

    private Object[] getObjects() {
        return new Object[]{this.tableName, this.logs};
    }

    public final CustomLogDetailInfo copy(String tableName, List<String> logs) {
        Intrinsics.checkNotNullParameter(tableName, "tableName");
        Intrinsics.checkNotNullParameter(logs, "logs");
        return new CustomLogDetailInfo(tableName, logs);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CustomLogDetailInfo) {
            return CheckNpe.checkEqual(((CustomLogDetailInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CustomLogDetailInfo:%s,%s", getObjects());
    }

    public final List<String> getLogs() {
        return this.logs;
    }

    public final String getTableName() {
        return this.tableName;
    }

    public CustomLogDetailInfo(String tableName, List<String> logs) {
        Intrinsics.checkNotNullParameter(tableName, "tableName");
        Intrinsics.checkNotNullParameter(logs, "logs");
        this.tableName = tableName;
        this.logs = logs;
    }
}
