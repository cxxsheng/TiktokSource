package com.bytedance.ies.security.lancet.lynx;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class MethodDescInfo {
    public List<DescInfo> params;
    public DescInfo returnType;

    private Object[] getObjects() {
        return new Object[]{this.params, this.returnType};
    }

    public final MethodDescInfo copy(List<DescInfo> params, DescInfo returnType) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(returnType, "returnType");
        return new MethodDescInfo(params, returnType);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MethodDescInfo) {
            return CheckNpe.checkEqual(((MethodDescInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("MethodDescInfo:%s,%s", getObjects());
    }

    public final List<DescInfo> getParams() {
        return this.params;
    }

    public final DescInfo getReturnType() {
        return this.returnType;
    }

    public MethodDescInfo() {
        this(new ArrayList(), new DescInfo(DescType.VOID, ""));
    }

    public final void setParams(List<DescInfo> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.params = list;
    }

    public final void setReturnType(DescInfo descInfo) {
        Intrinsics.checkNotNullParameter(descInfo, "<set-?>");
        this.returnType = descInfo;
    }

    public MethodDescInfo(List<DescInfo> params, DescInfo returnType) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(returnType, "returnType");
        this.params = params;
        this.returnType = returnType;
    }
}
