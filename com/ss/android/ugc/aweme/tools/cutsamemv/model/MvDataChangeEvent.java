package com.ss.android.ugc.aweme.tools.cutsamemv.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class MvDataChangeEvent {
    public final List<NewMvItem> data;
    public final ErrorType errorType;
    public final boolean hasMore;
    public final boolean isSuccess;
    public final EventType type;

    private Object[] getObjects() {
        return new Object[]{this.type, this.data, Boolean.valueOf(this.hasMore), Boolean.valueOf(this.isSuccess), this.errorType};
    }

    public final MvDataChangeEvent copy(EventType type, List<NewMvItem> data, boolean z, boolean z2, ErrorType errorType) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        return new MvDataChangeEvent(type, data, z, z2, errorType);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MvDataChangeEvent) {
            return CheckNpe.checkEqual(((MvDataChangeEvent) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("MvDataChangeEvent:%s,%s,%s,%s,%s", getObjects());
    }

    public final List<NewMvItem> getData() {
        return this.data;
    }

    public final ErrorType getErrorType() {
        return this.errorType;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final EventType getType() {
        return this.type;
    }

    public final boolean isSuccess() {
        return this.isSuccess;
    }

    public MvDataChangeEvent(EventType type, List<NewMvItem> data, boolean z, boolean z2, ErrorType errorType) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        this.type = type;
        this.data = data;
        this.hasMore = z;
        this.isSuccess = z2;
        this.errorType = errorType;
    }
}
