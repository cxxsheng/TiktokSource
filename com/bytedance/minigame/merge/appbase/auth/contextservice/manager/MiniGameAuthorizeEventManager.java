package com.bytedance.minigame.merge.appbase.auth.contextservice.manager;

import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniGamePermissions;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeEventManager;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.minigame.merge.appbase.auth.contextservice.PermissionFlavorProvider;
import com.bytedance.minigame.merge.appbase.auth.util.BdpAuthEventHelper;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public class MiniGameAuthorizeEventManager extends AuthorizeEventManager {
    public final BdpAppContext appContext;

    @Override // com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeEventManager, com.bytedance.bdp.appbase.auth.contextservice.ILifecycle
    public void onDestroyed() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniGameAuthorizeEventManager(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeEventManager
    public void reportAppPermissionSuccess(int i) {
        BdpAuthEventHelper.INSTANCE.reportAuthSuccessResult(this.appContext.getAppInfo(), getEventAuthTypeByPermissionId(i));
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeEventManager
    public void reportAuthAlertShow(int i) {
        BdpAuthEventHelper.INSTANCE.reportAuthAlertShow(this.appContext.getAppInfo(), getEventAuthTypeByPermissionId(i));
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeEventManager
    public void reportAppPermissionAuthDeny(int i) {
        BdpAuthEventHelper.INSTANCE.reportAuthFailResult(this.appContext.getAppInfo(), getEventAuthTypeByPermissionId(i), "mp_reject");
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeEventManager
    public void reportAppPermissionSystemAuthDeny(int i) {
        BdpAuthEventHelper.INSTANCE.reportAuthFailResult(this.appContext.getAppInfo(), getEventAuthTypeByPermissionId(i), "system_reject");
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeEventManager
    public String getEventAuthTypeByPermissionId(int i) {
        if (i == MiniGamePermissions.USER_INFO.getPermissionId()) {
            return "user_info";
        }
        if (i == MiniGamePermissions.PHONE_NUMBER.getPermissionId()) {
            return "phone_num";
        }
        if (i == MiniGamePermissions.ADDRESS.getPermissionId()) {
            return "address";
        }
        if (i == MiniGamePermissions.ALBUM.getPermissionId()) {
            return UGCMonitor.TYPE_PHOTO;
        }
        if (i == MiniGamePermissions.CAMERA.getPermissionId()) {
            return "camera";
        }
        if (i == MiniGamePermissions.RECORD_AUDIO.getPermissionId()) {
            return "record";
        }
        if (i == MiniGamePermissions.SUBSCRIBE_MESSAGE.getPermissionId()) {
            return "subscribe_assistant";
        }
        if (i == MiniGamePermissions.SCREEN_RECORD.getPermissionId()) {
            return "screen_record";
        }
        if (i == MiniGamePermissions.GENERAL_INFO.getPermissionId()) {
            return "generalInfoPrivacy";
        }
        if (i == MiniGamePermissions.CALENDAR_EVENT.getPermissionId()) {
            return "calendar";
        }
        if (i == -1) {
            return "multiple";
        }
        return PermissionFlavorProvider.INSTANCE.getEventAuthTypeByPermissionId(i);
    }
}
