package com.bytedance.android.replay.business.viewinfo.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class CustomStateDetailInfo {
    public final String name;
    public final Object value;

    private Object[] getObjects() {
        return new Object[]{this.name, this.value};
    }

    public final CustomStateDetailInfo copy(String name, Object value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        return new CustomStateDetailInfo(name, value);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CustomStateDetailInfo) {
            return CheckNpe.checkEqual(((CustomStateDetailInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CustomStateDetailInfo:%s,%s", getObjects());
    }

    public final String getName() {
        return this.name;
    }

    public final Object getValue() {
        return this.value;
    }

    public CustomStateDetailInfo(String name, Object value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        this.name = name;
        this.value = value;
    }
}
