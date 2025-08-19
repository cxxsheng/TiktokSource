package com.ss.android.ugc.aweme.fastpublish.permission;

import X.C693740R2z;
import com.bytedance.ui_component.UI;
import com.bytedance.ui_component.UiState;
import com.ss.android.ugc.aweme.photo.publish.PermissionWrapper;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class SimpleStepsPermissionState extends UiState {
    public final PermissionWrapper permissionData;
    public final boolean preventSelfSee;
    public final UI ui;

    private Object[] getObjects() {
        return new Object[]{this.ui, this.permissionData, Boolean.valueOf(this.preventSelfSee)};
    }

    public final SimpleStepsPermissionState copy(UI ui, PermissionWrapper permissionData, boolean z) {
        Intrinsics.checkNotNullParameter(ui, "ui");
        Intrinsics.checkNotNullParameter(permissionData, "permissionData");
        return new SimpleStepsPermissionState(ui, permissionData, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SimpleStepsPermissionState) {
            return CheckNpe.checkEqual(((SimpleStepsPermissionState) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SimpleStepsPermissionState:%s,%s,%s", getObjects());
    }

    public final PermissionWrapper getPermissionData() {
        return this.permissionData;
    }

    public final boolean getPreventSelfSee() {
        return this.preventSelfSee;
    }

    @Override // com.bytedance.ui_component.UiState
    public UI getUi() {
        return this.ui;
    }

    public SimpleStepsPermissionState() {
        this(new C693740R2z(), new PermissionWrapper(0, null, 0, null, false, 0, null), false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimpleStepsPermissionState(UI ui, PermissionWrapper permissionData, boolean z) {
        super(ui);
        Intrinsics.checkNotNullParameter(ui, "ui");
        Intrinsics.checkNotNullParameter(permissionData, "permissionData");
        this.ui = ui;
        this.permissionData = permissionData;
        this.preventSelfSee = z;
    }
}
