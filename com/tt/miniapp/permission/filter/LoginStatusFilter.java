package com.tt.miniapp.permission.filter;

import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionRequest;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AuthorizeError;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions;
import com.bytedance.bdp.appbase.auth.contextservice.entity.PermissionFilterResult;
import com.bytedance.bdp.appbase.auth.filter.PermissionFilterChain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.service.protocol.host.HostInfoService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class LoginStatusFilter implements PermissionFilterChain.IPermissionFilter {
    public final BdpAppContext appContext;

    public final BdpAppContext getAppContext() {
        return this.appContext;
    }

    public LoginStatusFilter(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
    }

    @Override // com.bytedance.bdp.appbase.auth.filter.PermissionFilterChain.IPermissionFilter
    public ExtendDataFetchResult<PermissionFilterResult, AuthorizeError> filter(AppPermissionRequest appPermissionRequest, PermissionFilterResult result, PermissionFilterChain chain) {
        Intrinsics.checkNotNullParameter(appPermissionRequest, "appPermissionRequest");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(chain, "chain");
        if ((result.needAuthAppPermissions.contains(MiniAppPermissions.USER_INFO) || result.needAuthAppPermissions.contains(MiniAppPermissions.USER_PROFILE) || result.needAuthAppPermissions.contains(MiniAppPermissions.USER_TOTAL_INFO)) && !((HostInfoService) this.appContext.getService(HostInfoService.class)).getHostAppUserInfo().isLogin()) {
            return ExtendDataFetchResult.Companion.createCustomizeFail((ExtendDataFetchResult.Companion) AuthorizeError.NOT_LOGIN, (AuthorizeError) null);
        }
        return chain.doFilter(appPermissionRequest, result);
    }
}
