package com.tt.miniapp.permission.filter;

import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionRequest;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AuthorizeError;
import com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission;
import com.bytedance.bdp.appbase.auth.contextservice.entity.PermissionFilterResult;
import com.bytedance.bdp.appbase.auth.filter.PermissionFilterChain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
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
        Intrinsics.checkNotNullParameter(appPermissionRequest, "appPermissionRequest");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(chain, "chain");
        List<BdpPermission> list = result.needAuthAppPermissions;
        boolean z = false;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (((BdpPermission) it.next()).isIndependentPermission()) {
                    z = true;
                    break;
                }
            }
        }
        if (result.needAuthAppPermissions.size() > 1 && z) {
            return ExtendDataFetchResult.Companion.createCustomizeFail((ExtendDataFetchResult.Companion) AuthorizeError.TYPE_MIXED, (AuthorizeError) null);
        }
        return chain.doFilter(appPermissionRequest, result);
    }
}
