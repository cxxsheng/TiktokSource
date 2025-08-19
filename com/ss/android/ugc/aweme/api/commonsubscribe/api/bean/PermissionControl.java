package com.ss.android.ugc.aweme.api.commonsubscribe.api.bean;

import X.InterfaceC390210FBo;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes54.dex */
public final class PermissionControl implements Serializable, InterfaceC390210FBo<PermissionControl> {

    @SerializedName("default_status")
    public int defaultStatus;

    @SerializedName("disturb_status")
    public int disturbStatus;

    @SerializedName("show_disturb_button")
    public boolean showDisturbButton;

    @SerializedName("show_unsub_button")
    public boolean showUnSubBotton;

    @SerializedName("sub_status")
    public int subStatus;

    @SerializedName("unsub_can_set")
    public boolean unSubCanSet;

    public final int getDefaultStatus() {
        return this.defaultStatus;
    }

    public final int getDisturbStatus() {
        return this.disturbStatus;
    }

    public final boolean getShowDisturbButton() {
        return this.showDisturbButton;
    }

    public final boolean getShowUnSubBotton() {
        return this.showUnSubBotton;
    }

    public final int getSubStatus() {
        return this.subStatus;
    }

    public final boolean getUnSubCanSet() {
        return this.unSubCanSet;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // X.InterfaceC390210FBo
    public PermissionControl clone() {
        PermissionControl permissionControl = new PermissionControl();
        permissionControl.unSubCanSet = this.unSubCanSet;
        permissionControl.showDisturbButton = this.showDisturbButton;
        permissionControl.showUnSubBotton = this.showUnSubBotton;
        permissionControl.defaultStatus = this.defaultStatus;
        permissionControl.subStatus = this.subStatus;
        permissionControl.disturbStatus = this.disturbStatus;
        return permissionControl;
    }

    public final void setDefaultStatus(int i) {
        this.defaultStatus = i;
    }

    public final void setDisturbStatus(int i) {
        this.disturbStatus = i;
    }

    public final void setShowDisturbButton(boolean z) {
        this.showDisturbButton = z;
    }

    public final void setShowUnSubBotton(boolean z) {
        this.showUnSubBotton = z;
    }

    public final void setSubStatus(int i) {
        this.subStatus = i;
    }

    public final void setUnSubCanSet(boolean z) {
        this.unSubCanSet = z;
    }

    public final void update(PermissionControl permissionControl) {
        if (permissionControl == null) {
            return;
        }
        this.unSubCanSet = permissionControl.unSubCanSet;
        this.showDisturbButton = permissionControl.showDisturbButton;
        this.showUnSubBotton = permissionControl.showUnSubBotton;
        this.defaultStatus = permissionControl.defaultStatus;
        this.subStatus = permissionControl.subStatus;
        this.disturbStatus = permissionControl.disturbStatus;
    }
}
