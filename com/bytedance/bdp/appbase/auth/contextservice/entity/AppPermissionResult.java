package com.bytedance.bdp.appbase.auth.contextservice.entity;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class AppPermissionResult {
    public final List<ResultEntity> authResult;
    public final SandboxJsonObject extraData;

    /* loaded from: classes4.dex */
    public static final class ResultEntity {
        public final AppAuthResult appAuthResult;
        public Boolean isSystemGranted;
        public final BdpPermission permission;

        public final boolean isGranted() {
            Boolean bool = this.isSystemGranted;
            if (bool == null) {
                return this.appAuthResult.isGranted;
            }
            if (this.appAuthResult.isGranted) {
                Intrinsics.checkNotNull(bool);
                if (bool.booleanValue()) {
                    return true;
                }
                return false;
            }
            return false;
        }

        public ResultEntity(BdpPermission permission, AppAuthResult appAuthResult, Boolean bool) {
            Intrinsics.checkNotNullParameter(permission, "permission");
            Intrinsics.checkNotNullParameter(appAuthResult, "appAuthResult");
            this.permission = permission;
            this.appAuthResult = appAuthResult;
            this.isSystemGranted = bool;
        }
    }

    public static final class AppAuthResult {
        public final boolean isFirstAuth;
        public final boolean isGranted;

        public AppAuthResult(boolean z, boolean z2) {
            this.isGranted = z;
            this.isFirstAuth = z2;
        }
    }

    public AppPermissionResult(List<ResultEntity> authResult, SandboxJsonObject sandboxJsonObject) {
        Intrinsics.checkNotNullParameter(authResult, "authResult");
        this.authResult = authResult;
        this.extraData = sandboxJsonObject;
    }
}
