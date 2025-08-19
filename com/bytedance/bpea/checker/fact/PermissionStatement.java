package com.bytedance.bpea.checker.fact;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class PermissionStatement {
    public final String[] permissions;

    public final PermissionStatement copy(String[] strArr) {
        return new PermissionStatement(strArr);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof PermissionStatement) && Intrinsics.areEqual(this.permissions, ((PermissionStatement) obj).permissions);
        }
        return true;
    }

    public int hashCode() {
        String[] strArr = this.permissions;
        if (strArr != null) {
            return Arrays.hashCode(strArr);
        }
        return 0;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PermissionStatement(permissions=");
        sb.append(Arrays.toString(this.permissions));
        sb.append(")");
        return StringBuilderCache.release(sb);
    }

    public final String[] getPermissions() {
        return this.permissions;
    }

    public PermissionStatement(String[] strArr) {
        this.permissions = strArr;
    }
}
