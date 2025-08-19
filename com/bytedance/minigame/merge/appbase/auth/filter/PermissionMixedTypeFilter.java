package com.bytedance.minigame.merge.appbase.auth.filter;

import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionRequest;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AuthorizeError;
import com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission;
import com.bytedance.bdp.appbase.auth.contextservice.entity.PermissionFilterResult;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager;
import com.bytedance.bdp.appbase.auth.filter.PermissionFilterChain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class PermissionMixedTypeFilter implements PermissionFilterChain.IPermissionFilter {
    public final BdpAppContext appContext;

    public final BdpAppContext getAppContext() {
        return this.appContext;
    }

    public PermissionMixedTypeFilter(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
    }

    @Override // com.bytedance.bdp.appbase.auth.filter.PermissionFilterChain.IPermissionFilter
    public ExtendDataFetchResult<PermissionFilterResult, AuthorizeError> filter(AppPermissionRequest appPermissionRequest, PermissionFilterResult result, PermissionFilterChain chain) {
        boolean z;
        Intrinsics.checkNotNullParameter(appPermissionRequest, "appPermissionRequest");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(chain, "chain");
        AuthorizeManager authorizeManager = ((AuthorizationService) this.appContext.getService(AuthorizationService.class)).getAuthorizeManager();
        Iterator<BdpPermission> it = result.needAuthAppPermissions.iterator();
        while (true) {
            if (it.hasNext()) {
                if (authorizeManager.isIndependentPermission(it.next())) {
                    z = true;
                    break;
                }
            } else {
                z = false;
                break;
            }
        }
        if (result.needAuthAppPermissions.size() > 1 && z) {
            return ExtendDataFetchResult.Companion.createCustomizeFail((ExtendDataFetchResult.Companion) AuthorizeError.TYPE_MIXED, (AuthorizeError) null);
        }
        return chain.doFilter(appPermissionRequest, result);
    }
}
