package com.minigame.merge.miniapp.permission.contextservice;

import X.C0JMA;
import X.C1800840wr1;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniGamePermissions;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeEventManager;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeUIManager;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.minigame.merge.appbase.auth.contextservice.manager.MiniGameAuthorizeEventManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.minigame.merge.miniapp.permission.contextservice.manager.MiniGameAuthManagerImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class MiniGameAuthServiceImpl extends AuthorizationService {
    public final BdpAppContext a;
    public final MiniGameAuthManagerImpl b;
    public final C1800840wr1 c;
    public final C0JMA d;

    @Override // com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService
    public AuthorizeEventManager getAuthorizeEventManager() {
        return this.d;
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService
    public AuthorizeManager getAuthorizeManager() {
        return this.b;
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService
    public AuthorizeUIManager getAuthorizeUIManager() {
        return this.c;
    }

    public final BdpAppContext getContext() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0JMA] */
    public MiniGameAuthServiceImpl(final BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.b = new MiniGameAuthManagerImpl(context);
        this.c = new C1800840wr1(context);
        this.d = new MiniGameAuthorizeEventManager(context) { // from class: X.0JMA
            public final BdpAppContext LIZ;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context);
                Intrinsics.checkNotNullParameter(context, "appContext");
                this.LIZ = context;
            }

            @Override // com.bytedance.minigame.merge.appbase.auth.contextservice.manager.MiniGameAuthorizeEventManager, com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeEventManager
            public final void reportAppPermissionAuthDeny(int i) {
                C482560IpP.LIZ(this.LIZ, getEventAuthTypeByPermissionId(i), "mp_reject");
            }

            @Override // com.bytedance.minigame.merge.appbase.auth.contextservice.manager.MiniGameAuthorizeEventManager, com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeEventManager
            public final void reportAppPermissionSystemAuthDeny(int i) {
                C482560IpP.LIZ(this.LIZ, getEventAuthTypeByPermissionId(i), "system_reject");
            }

            @Override // com.bytedance.minigame.merge.appbase.auth.contextservice.manager.MiniGameAuthorizeEventManager, com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeEventManager
            public final void reportAuthAlertShow(int i) {
                BdpAppContext bdpAppContext = this.LIZ;
                String eventAuthTypeByPermissionId = getEventAuthTypeByPermissionId(i);
                C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_auth_alert_show", bdpAppContext, null, null);
                c473260IaPLIZ.LIZ.kv("auth_type", eventAuthTypeByPermissionId);
                c473260IaPLIZ.LIZ();
            }

            @Override // com.bytedance.minigame.merge.appbase.auth.contextservice.manager.MiniGameAuthorizeEventManager, com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeEventManager
            public final void reportAppPermissionSuccess(int i) {
                BdpAppContext bdpAppContext = this.LIZ;
                String eventAuthTypeByPermissionId = getEventAuthTypeByPermissionId(i);
                C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_auth_alert_result", bdpAppContext, null, null);
                c473260IaPLIZ.LIZ.kv("auth_type", eventAuthTypeByPermissionId);
                c473260IaPLIZ.LIZ.kv("result", "success");
                c473260IaPLIZ.LIZ();
            }

            @Override // com.bytedance.minigame.merge.appbase.auth.contextservice.manager.MiniGameAuthorizeEventManager, com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeEventManager
            public final String getEventAuthTypeByPermissionId(int i) {
                if (i == MiniGamePermissions.ALBUM.getPermissionId()) {
                    return UGCMonitor.TYPE_PHOTO;
                }
                if (i == MiniGamePermissions.CAMERA.getPermissionId()) {
                    return "camera";
                }
                if (i == MiniGamePermissions.ADDRESS.getPermissionId()) {
                    return "address";
                }
                if (i == MiniGamePermissions.LOCATION.getPermissionId()) {
                    return "location";
                }
                if (i == MiniGamePermissions.USER_INFO.getPermissionId()) {
                    return "user_info";
                }
                if (i == MiniGamePermissions.RECORD_AUDIO.getPermissionId()) {
                    return "record";
                }
                if (i == MiniGamePermissions.PHONE_NUMBER.getPermissionId()) {
                    return "phone_num";
                }
                if (i == MiniGamePermissions.SUBSCRIBE_MESSAGE.getPermissionId()) {
                    return "subscribe_assistant";
                }
                if (i == MiniGamePermissions.CALENDAR_EVENT.getPermissionId()) {
                    return "calendar";
                }
                return super.getEventAuthTypeByPermissionId(i);
            }
        };
    }
}
