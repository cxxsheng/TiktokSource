package com.tt.miniapp.permission.contextservice.manager;

import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeEventManager;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.tt.miniapp.permission.PermissionHelper;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class MiniAppAuthEventManager extends AuthorizeEventManager {
    public final BdpAppContext appContext;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniAppAuthEventManager(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeEventManager
    public void reportAppPermissionAuthDeny(int i) {
        PermissionHelper.reportAuthFailResult(this.appContext, getEventAuthTypeByPermissionId(i), "mp_reject");
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeEventManager
    public void reportAppPermissionSuccess(int i) {
        PermissionHelper.reportAuthSuccessResult(this.appContext, getEventAuthTypeByPermissionId(i));
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeEventManager
    public void reportAppPermissionSystemAuthDeny(int i) {
        PermissionHelper.reportAuthFailResult(this.appContext, getEventAuthTypeByPermissionId(i), "system_reject");
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeEventManager
    public void reportAuthAlertShow(int i) {
        PermissionHelper.reportAuthAlertShow(this.appContext, getEventAuthTypeByPermissionId(i));
    }
}
