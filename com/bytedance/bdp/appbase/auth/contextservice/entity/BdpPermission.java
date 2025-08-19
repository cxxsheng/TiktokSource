package com.bytedance.bdp.appbase.auth.contextservice.entity;

import android.content.Context;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.permission.BdpPermissionService;
import java.util.Iterator;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public class BdpPermission {
    public final int authViewType;
    public final String nameId;
    public final int permissionId;
    public final String permissionScope;

    public int getAuthPass() {
        return 0;
    }

    public String[] getSystemPermission() {
        return null;
    }

    public boolean isIndependentPermission() {
        return false;
    }

    public boolean isStrictPermission() {
        return false;
    }

    public final int getAuthViewType() {
        return this.authViewType;
    }

    public String getEventAuthType() {
        return this.nameId;
    }

    public final String getNameId() {
        return this.nameId;
    }

    public final int getPermissionId() {
        return this.permissionId;
    }

    public final String getPermissionScope() {
        return this.permissionScope;
    }

    public boolean isUserDefinablePermission() {
        return !isStrictPermission();
    }

    public String getPermissionName(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!isUserDefinablePermission()) {
            return "";
        }
        throw new RuntimeException("user definable permission must override getPermissionName()");
    }

    public boolean hasAllPermissions(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String[] systemPermission = getSystemPermission();
        boolean zHasPermission = true;
        if (systemPermission == null || systemPermission.length == 0) {
            return true;
        }
        Iterator it = ArrayIteratorKt.iterator(systemPermission);
        while (it.hasNext()) {
            zHasPermission &= ((BdpPermissionService) BdpManager.getInst().getService(BdpPermissionService.class)).hasPermission(context, (String) it.next());
        }
        return zHasPermission;
    }

    public BdpPermission(int i, String nameId, int i2, String str) {
        Intrinsics.checkNotNullParameter(nameId, "nameId");
        this.permissionId = i;
        this.nameId = nameId;
        this.authViewType = i2;
        this.permissionScope = str;
    }
}
