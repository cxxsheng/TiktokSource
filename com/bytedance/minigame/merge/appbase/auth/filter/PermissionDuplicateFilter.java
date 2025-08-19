package com.bytedance.minigame.merge.appbase.auth.filter;

import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionRequest;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AuthorizeError;
import com.bytedance.bdp.appbase.auth.contextservice.entity.PermissionFilterResult;
import com.bytedance.bdp.appbase.auth.filter.PermissionFilterChain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class PermissionDuplicateFilter implements PermissionFilterChain.IPermissionFilter {
    public PermissionDuplicateFilter(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }

    @Override // com.bytedance.bdp.appbase.auth.filter.PermissionFilterChain.IPermissionFilter
    public ExtendDataFetchResult<PermissionFilterResult, AuthorizeError> filter(AppPermissionRequest appPermissionRequest, PermissionFilterResult result, PermissionFilterChain chain) {
        Intrinsics.checkNotNullParameter(appPermissionRequest, "appPermissionRequest");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(chain, "chain");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.addAll(appPermissionRequest.needAuthPermissions);
        result.needAuthAppPermissions.addAll(linkedHashSet);
        return chain.doFilter(appPermissionRequest, result);
    }
}
