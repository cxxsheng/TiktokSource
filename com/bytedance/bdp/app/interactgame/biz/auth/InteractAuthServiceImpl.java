package com.bytedance.bdp.app.interactgame.biz.auth;

import X.C1800820wqz;
import X.C1800830wr0;
import android.app.Application;
import com.bytedance.bdp.appbase.auth.constant.PrivacyScopeAuthorizeStatus;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeEventManager;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeUIManager;
import com.bytedance.bdp.appbase.auth.ui.entity.AuthViewProperty;
import com.bytedance.bdp.appbase.auth.ui.entity.PermissionInfoEntity;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.PackageUtil;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.permission.contextservice.manager.BaseAuthUIManager;
import com.tt.miniapp.permission.contextservice.manager.MiniAppAuthEventManager;
import com.tt.miniapp.permission.contextservice.manager.MiniAppAuthManager;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class InteractAuthServiceImpl extends AuthorizationService {
    public static final C1800830wr0 Companion = new Object() { // from class: X.0wr0
    };
    public final MiniAppAuthManager a;
    public final C1800820wqz b;
    public final MiniAppAuthEventManager c;

    @Override // com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService
    public AuthorizeEventManager getAuthorizeEventManager() {
        return this.c;
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService
    public AuthorizeManager getAuthorizeManager() {
        return this.a;
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService
    public AuthorizeUIManager getAuthorizeUIManager() {
        return this.b;
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService, com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        try {
            this.a.onDestroyed();
            onDestroyed();
            this.c.onDestroyed();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.ap.int4.biz.aut.int74", "odes", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e("InteractAuthServiceImpl", "destroy fail:", th);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0wqz] */
    public InteractAuthServiceImpl(final BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new MiniAppAuthManager(context);
        this.b = new BaseAuthUIManager(context) { // from class: X.0wqz
            @Override // com.tt.miniapp.permission.contextservice.manager.BaseAuthUIManager
            public final Map<String, String> getAuthDescReplacement() {
                HashMap map = new HashMap();
                map.put("小程序", "小玩法");
                return map;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context);
                Intrinsics.checkNotNullParameter(context, "appContext");
            }

            @Override // com.tt.miniapp.permission.contextservice.manager.BaseAuthUIManager, com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeUIManager
            public final String getPermissionName(BdpPermission bdpPermission) {
                Intrinsics.checkNotNullParameter(bdpPermission, "bdpPermission");
                Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
                if (!Intrinsics.areEqual(bdpPermission, MiniAppPermissions.USER_INFO) && !Intrinsics.areEqual(bdpPermission, MiniAppPermissions.USER_PROFILE)) {
                    return super.getPermissionName(bdpPermission);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(PackageUtil.getApplicationName(hostApplication));
                sb.append(UIUtils.getString(hostApplication, R.string.__res_0x7f114ed5));
                return StringBuilderCache.release(sb);
            }

            @Override // com.tt.miniapp.permission.contextservice.manager.BaseAuthUIManager, com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeUIManager
            public final AuthViewProperty createAuthViewProperty(int i, List<? extends PermissionInfoEntity> permissionInfoList, Integer num, PrivacyScopeAuthorizeStatus privacyScopeAuthorizeStatus) {
                Intrinsics.checkNotNullParameter(permissionInfoList, "permissionInfoList");
                Intrinsics.checkNotNullParameter(privacyScopeAuthorizeStatus, "privacyScopeAuthorizeStatus");
                AuthViewProperty authViewPropertyCreateAuthViewProperty = super.createAuthViewProperty(i, permissionInfoList, num, privacyScopeAuthorizeStatus);
                if (authViewPropertyCreateAuthViewProperty != null) {
                    authViewPropertyCreateAuthViewProperty.showAgreementCheckbox = false;
                }
                return authViewPropertyCreateAuthViewProperty;
            }
        };
        this.c = new MiniAppAuthEventManager(context);
    }
}
