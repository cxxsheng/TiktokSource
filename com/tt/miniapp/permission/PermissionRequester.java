package com.tt.miniapp.permission;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.netapi.apt.miniappBasic.service.AbsPermissionRequest;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class PermissionRequester extends AbsPermissionRequest {
    @Override // com.bytedance.bdp.netapi.apt.miniappBasic.service.AbsPermissionRequest
    public String getSceneParam() {
        return "from_webcast";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PermissionRequester(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
        Intrinsics.checkNotNullParameter(bdpAppContext, "bdpAppContext");
    }
}
