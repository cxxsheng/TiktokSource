package com.bytedance.caijing.sdk.infra.base.impl.permissions;

import com.bytedance.caijing.sdk.infra.base.api.permissions.PermissionsCallBack;
import com.bytedance.caijing.sdk.infra.base.api.permissions.PermissionsService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class PermissionsServiceImpl implements PermissionsService {
    @Override // com.bytedance.caijing.sdk.infra.base.api.permissions.PermissionsService
    public final void permissionsRequest(String str, PermissionsCallBack permissionsCallBack) {
        if (Intrinsics.areEqual(str, "upload_id_card")) {
            if (permissionsCallBack != null) {
                permissionsCallBack.execute();
            }
        } else {
            if (!Intrinsics.areEqual(str, "cj_jsb_pick_file") || permissionsCallBack == null) {
                return;
            }
            permissionsCallBack.execute();
        }
    }
}
