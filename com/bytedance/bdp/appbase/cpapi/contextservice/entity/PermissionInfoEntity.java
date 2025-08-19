package com.bytedance.bdp.appbase.cpapi.contextservice.entity;

/* loaded from: classes4.dex */
public final class PermissionInfoEntity {
    public static final Companion Companion = new Companion();
    public static final PermissionInfoEntity DEFAULT = new PermissionInfoEntity(null, null, null);
    public final int[] LIZ;
    public final String[] LIZIZ;
    public final int[] LIZJ;

    public static final class Companion {
    }

    public final int[] getDependAppPermissions() {
        return this.LIZ;
    }

    public final int[] getDependPrivacyScopes() {
        return this.LIZJ;
    }

    public final String[] getDependSystemPermissions() {
        return this.LIZIZ;
    }

    public final boolean isDependPermissions() {
        if (this.LIZ == null && this.LIZIZ == null && this.LIZJ == null) {
            return false;
        }
        return true;
    }

    public PermissionInfoEntity(int[] iArr, String[] strArr) {
        this(iArr, strArr, null);
    }

    public PermissionInfoEntity(int[] iArr, String[] strArr, int[] iArr2) {
        this.LIZ = iArr;
        this.LIZIZ = strArr;
        this.LIZJ = iArr2;
    }
}
