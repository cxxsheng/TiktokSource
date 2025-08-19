package com.tt.miniapp.secrecy;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.event.EcoCoreEvent;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public abstract class SensitivePermissionHolder {
    public final List<SensitivePermissionState> monitorSensitivePermissionList = getMonitorSensitivePermissionList();

    public abstract List<SensitivePermissionState> getMonitorSensitivePermissionList();

    public static final class SensitivePermissionState {
        public final int permissionId;
        public final String permissionName;
        public boolean using;

        public final int getPermissionId() {
            return this.permissionId;
        }

        public final String getPermissionName() {
            return this.permissionName;
        }

        public final boolean getUsing() {
            return this.using;
        }

        public final void setUseState(boolean z) {
            this.using = z;
        }

        public final void setUsing(boolean z) {
            this.using = z;
        }

        public SensitivePermissionState(int i, String permissionName) {
            Intrinsics.checkNotNullParameter(permissionName, "permissionName");
            this.permissionId = i;
            this.permissionName = permissionName;
        }
    }

    public final void reportMonitorSensitivePermissionInfo(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        for (SensitivePermissionState sensitivePermissionState : this.monitorSensitivePermissionList) {
            if (sensitivePermissionState.getUsing()) {
                EcoCoreEvent.Builder builder = EcoCoreEvent.Companion.builder("mp_sensitive_report", appContext, null, null);
                builder.kv("permission_name", sensitivePermissionState.getPermissionName());
                builder.flush();
            }
        }
    }

    public final void onSecrecyChanged(int i, boolean z) {
        for (SensitivePermissionState sensitivePermissionState : this.monitorSensitivePermissionList) {
            if (i == sensitivePermissionState.getPermissionId()) {
                sensitivePermissionState.setUseState(z);
            }
        }
    }
}
