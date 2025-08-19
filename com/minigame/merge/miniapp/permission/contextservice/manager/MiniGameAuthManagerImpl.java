package com.minigame.merge.miniapp.permission.contextservice.manager;

import X.C0J9U;
import X.C0JM9;
import X.C482310Ip0;
import X.C485620IuL;
import X.C487830Ixu;
import X.RunnableC482550IpO;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionRequest;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionResult;
import com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniGamePermissions;
import com.bytedance.bdp.appbase.auth.storage.IAuthStorage;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.ipc.IpcException;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.auth.contextservice.manager.MiniGameAuthorizeManager;
import com.bytedance.minigame.merge.appbase.base.thread.ThreadPools;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.business.permission.MultiplePermissionEntity;
import com.minigame.merge.miniapp.secrecy.MiniAppSecrecyService;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class MiniGameAuthManagerImpl extends MiniGameAuthorizeManager {
    public final Lazy LIZ;

    @Override // com.bytedance.minigame.merge.appbase.auth.contextservice.manager.MiniGameAuthorizeManager, com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager
    public final IAuthStorage getAuthStorage() {
        return (C487830Ixu) this.LIZ.getValue();
    }

    @Override // com.bytedance.minigame.merge.appbase.auth.contextservice.manager.MiniGameAuthorizeManager, com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager
    public final boolean isMultipleAuthEnable() {
        try {
            MultiplePermissionEntity polyPermissionConfig = C485620IuL.LIZLLL().getPolyPermissionConfig();
            if (polyPermissionConfig == null || !polyPermissionConfig.a) {
                return true;
            }
            List<String> list = polyPermissionConfig.b;
            if (list == null || list.isEmpty()) {
                return false;
            }
            String appId = getContext().getAppInfo().getAppId();
            if (appId == null) {
                appId = "";
            }
            return list.contains(appId);
        } catch (IpcException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.min1.pro3.hos6", "gpol2pecon", "com/bytedance/bdp/bdpbase/ipc/IpcException", ProfileManager.VERSION);
            BdpLogger.e("HostProcessBridge", "getPolyPermissionConfig ipc error", e);
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniGameAuthManagerImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(context, 435));
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0089  */
    @Override // com.bytedance.minigame.merge.appbase.auth.contextservice.manager.MiniGameAuthorizeManager, com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean isAuthImmunity(com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission r4) {
        /*
            r3 = this;
            java.lang.String r0 = "bdpPermission"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r3.getContext()
            com.bytedance.bdp.appbase.core.IAppInfo r0 = r0.getAppInfo()
            r2 = 0
            if (r0 != 0) goto L11
            return r2
        L11:
            int r1 = r0.getAuthPass()
            com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission r0 = com.bytedance.bdp.appbase.auth.contextservice.entity.MiniGamePermissions.USER_INFO
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 == 0) goto L23
            r0 = 4
        L1e:
            r0 = r0 & r1
            if (r0 <= 0) goto L22
            r2 = 1
        L22:
            return r2
        L23:
            com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission r0 = com.bytedance.bdp.appbase.auth.contextservice.entity.MiniGamePermissions.LOCATION
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 == 0) goto L2e
            r0 = 32
            goto L1e
        L2e:
            com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission r0 = com.bytedance.bdp.appbase.auth.contextservice.entity.MiniGamePermissions.RECORD_AUDIO
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 == 0) goto L39
            r0 = 8
            goto L1e
        L39:
            com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission r0 = com.bytedance.bdp.appbase.auth.contextservice.entity.MiniGamePermissions.CAMERA
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 == 0) goto L43
            r0 = 1
            goto L1e
        L43:
            com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission r0 = com.bytedance.bdp.appbase.auth.contextservice.entity.MiniGamePermissions.ALBUM
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 == 0) goto L4d
            r0 = 2
            goto L1e
        L4d:
            com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission r0 = com.bytedance.bdp.appbase.auth.contextservice.entity.MiniGamePermissions.ADDRESS
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 == 0) goto L58
            r0 = 16
            goto L1e
        L58:
            com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission r0 = com.bytedance.bdp.appbase.auth.contextservice.entity.MiniGamePermissions.SCREEN_RECORD
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 == 0) goto L63
            r0 = 64
            goto L1e
        L63:
            com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission r0 = com.bytedance.bdp.appbase.auth.contextservice.entity.MiniGamePermissions.FACIAL_VERIFY
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 != 0) goto L89
            com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission r0 = com.bytedance.bdp.appbase.auth.contextservice.entity.MiniGamePermissions.SUBSCRIBE_MESSAGE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 != 0) goto L89
            com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission r0 = com.bytedance.bdp.appbase.auth.contextservice.entity.MiniGamePermissions.GENERAL_INFO
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 == 0) goto L7e
            r0 = 512(0x200, float:7.175E-43)
            goto L1e
        L7e:
            com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission r0 = com.bytedance.bdp.appbase.auth.contextservice.entity.MiniGamePermissions.CALENDAR_EVENT
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 == 0) goto L89
            r0 = 1024(0x400, float:1.435E-42)
            goto L1e
        L89:
            r0 = 0
            goto L1e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.minigame.merge.miniapp.permission.contextservice.manager.MiniGameAuthManagerImpl.isAuthImmunity(com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission):boolean");
    }

    @Override // com.bytedance.minigame.merge.appbase.auth.contextservice.manager.MiniGameAuthorizeManager, com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager
    public final void setGranted(BdpPermission bdpPermission, boolean z) {
        Intrinsics.checkNotNullParameter(bdpPermission, "bdpPermission");
        super.setGranted(bdpPermission, z);
        ((MiniAppSecrecyService) getContext().getService(MiniAppSecrecyService.class)).secrecyPermissionChanged(getContext(), bdpPermission.getPermissionId(), z);
    }

    @Override // com.bytedance.minigame.merge.appbase.auth.contextservice.manager.MiniGameAuthorizeManager, com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager
    public final void onAuthResult(AppPermissionRequest request, AppPermissionResult result) {
        AppPermissionRequest.RequestExtra requestExtra;
        SandboxJsonObject sandboxJsonObject;
        Object obj;
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(result, "result");
        if (request.needAuthPermissions.contains(MiniGamePermissions.SUBSCRIBE_MESSAGE) && (requestExtra = request.extra) != null && (sandboxJsonObject = requestExtra.extraData) != null && (obj = sandboxJsonObject.get("subscribe_entity")) != null && (obj instanceof C0JM9)) {
            BdpAppContext context = getContext();
            int i = C482310Ip0.LIZIZ;
            C0J9U.LJFF(new RunnableC482550IpO(context, null), ThreadPools.backGround(), true);
        }
    }
}
