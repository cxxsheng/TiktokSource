package com.bytedance.minigame.merge.appbase.auth.filter;

import com.bytedance.bdp.appbase.auth.filter.PermissionFilterChain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class PermissionRequestedFilter implements PermissionFilterChain.IPermissionFilter {
    public final BdpAppContext appContext;

    public PermissionRequestedFilter(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00ac  */
    @Override // com.bytedance.bdp.appbase.auth.filter.PermissionFilterChain.IPermissionFilter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult<com.bytedance.bdp.appbase.auth.contextservice.entity.PermissionFilterResult, com.bytedance.bdp.appbase.auth.contextservice.entity.AuthorizeError> filter(com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionRequest r18, com.bytedance.bdp.appbase.auth.contextservice.entity.PermissionFilterResult r19, com.bytedance.bdp.appbase.auth.filter.PermissionFilterChain r20) {
        /*
            Method dump skipped, instructions count: 271
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.minigame.merge.appbase.auth.filter.PermissionRequestedFilter.filter(com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionRequest, com.bytedance.bdp.appbase.auth.contextservice.entity.PermissionFilterResult, com.bytedance.bdp.appbase.auth.filter.PermissionFilterChain):com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult");
    }
}
