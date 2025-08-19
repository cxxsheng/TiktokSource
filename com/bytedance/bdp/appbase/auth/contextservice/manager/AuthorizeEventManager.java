package com.bytedance.bdp.appbase.auth.contextservice.manager;

import X.C482590IpS;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.ILifecycle;
import com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission;
import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public class AuthorizeEventManager implements ILifecycle {
    public final BdpAppContext appContext;

    @Override // com.bytedance.bdp.appbase.auth.contextservice.ILifecycle
    public void onDestroyed() {
    }

    public AuthorizeEventManager(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
    }

    public void reportAppPermissionAuthDeny(int i) {
        C482590IpS.LIZ(this.appContext.getAppInfo(), getEventAuthTypeByPermissionId(i), "mp_reject");
    }

    public void reportAppPermissionSystemAuthDeny(int i) {
        C482590IpS.LIZ(this.appContext.getAppInfo(), getEventAuthTypeByPermissionId(i), "system_reject");
    }

    public String getEventAuthTypeByPermissionId(int i) {
        String eventAuthType;
        BdpPermission permissionById = ((AuthorizationService) this.appContext.getService(AuthorizationService.class)).getAuthorizeManager().getPermissionById(i);
        if (permissionById == null || (eventAuthType = permissionById.getEventAuthType()) == null) {
            return "";
        }
        return eventAuthType;
    }

    public void reportAppPermissionSuccess(int i) {
        IAppInfo appInfo = this.appContext.getAppInfo();
        String eventAuthTypeByPermissionId = getEventAuthTypeByPermissionId(i);
        BdpAppEvent.Builder builder = new BdpAppEvent.Builder("mp_auth_alert_result", appInfo);
        builder.kv("auth_type", eventAuthTypeByPermissionId);
        builder.kv("result", "success");
        builder.build().flush();
    }

    public void reportAuthAlertShow(int i) {
        IAppInfo appInfo = this.appContext.getAppInfo();
        String authType = getEventAuthTypeByPermissionId(i);
        Intrinsics.checkNotNullParameter(authType, "authType");
        BdpAppEvent.Builder builder = new BdpAppEvent.Builder("mp_auth_alert_show", appInfo);
        builder.kv("auth_type", authType);
        builder.build().flush();
    }

    public final void reportInteractGameAuthResult(String result) {
        Intrinsics.checkNotNullParameter(result, "result");
        BdpAppEvent.Builder builder = new BdpAppEvent.Builder("mp_little_game_authorize_result", this.appContext.getAppInfo());
        builder.kv("certification_mode", "user_info");
        builder.kv("request_result", result);
        builder.build().flush();
    }
}
