package com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean;

import X.C0F9J;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class PermissionControl {
    public static final Companion Companion = new Companion();
    public boolean LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public int LIZLLL;
    public int LJ;
    public int LJFF;

    public static final class Companion {
        public final KSerializer<PermissionControl> serializer() {
            return C0F9J.LIZ;
        }
    }

    public PermissionControl() {
    }

    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final PermissionControl clone() {
        PermissionControl permissionControl = new PermissionControl();
        permissionControl.LIZ = this.LIZ;
        permissionControl.LIZIZ = this.LIZIZ;
        permissionControl.LIZJ = this.LIZJ;
        permissionControl.LIZLLL = this.LIZLLL;
        permissionControl.LJ = this.LJ;
        permissionControl.LJFF = this.LJFF;
        return permissionControl;
    }

    public PermissionControl(int i, boolean z, boolean z2, boolean z3, int i2, int i3, int i4) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0F9J.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = false;
        } else {
            this.LIZ = z;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = false;
        } else {
            this.LIZIZ = z2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = false;
        } else {
            this.LIZJ = z3;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = 0;
        } else {
            this.LIZLLL = i2;
        }
        if ((i & 16) == 0) {
            this.LJ = 0;
        } else {
            this.LJ = i3;
        }
        if ((i & 32) == 0) {
            this.LJFF = 0;
        } else {
            this.LJFF = i4;
        }
    }
}
