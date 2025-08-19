package com.bytedance.bdp.appbase.auth.ui.entity;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public interface AppAuthResultListener {

    public static final class DefaultImpls {
        public static void onError(AppAuthResultListener appAuthResultListener, String str) {
        }
    }

    void onDenied(List<PermissionEntity> list, SandboxJsonObject sandboxJsonObject);

    void onError(String str);

    void onGranted(List<PermissionEntity> list, SandboxJsonObject sandboxJsonObject);

    public static final class PermissionEntity {
        public final boolean isGranted;
        public final String permissionKey;

        public PermissionEntity(String permissionKey, boolean z) {
            Intrinsics.checkNotNullParameter(permissionKey, "permissionKey");
            this.permissionKey = permissionKey;
            this.isGranted = z;
        }
    }
}
