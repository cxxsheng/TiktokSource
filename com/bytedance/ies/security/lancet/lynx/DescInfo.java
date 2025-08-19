package com.bytedance.ies.security.lancet.lynx;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class DescInfo {
    public final String metaInfo;
    public final DescType type;

    private Object[] getObjects() {
        return new Object[]{this.type, this.metaInfo};
    }

    public final DescInfo copy(DescType type, String metaInfo) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
        return new DescInfo(type, metaInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DescInfo) {
            return CheckNpe.checkEqual(((DescInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("DescInfo:%s,%s", getObjects());
    }

    public final String getMetaInfo() {
        return this.metaInfo;
    }

    public final DescType getType() {
        return this.type;
    }

    public DescInfo() {
        this(DescType.VOID, "");
    }

    public DescInfo(DescType type, String metaInfo) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
        this.type = type;
        this.metaInfo = metaInfo;
    }
}
