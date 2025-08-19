package com.bytedance.bdp.appbase.auth.filter;

import com.bytedance.bdp.appbase.auth.constant.PrivacyScopeAuthorizeStatus;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionRequest;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AuthorizeError;
import com.bytedance.bdp.appbase.auth.contextservice.entity.PermissionFilterResult;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import java.util.ArrayList;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class PermissionFilterChain {
    public final AppPermissionRequest LIZ;
    public final LinkedList<IPermissionFilter> LIZIZ;

    public interface IPermissionFilter {
        ExtendDataFetchResult<PermissionFilterResult, AuthorizeError> filter(AppPermissionRequest appPermissionRequest, PermissionFilterResult permissionFilterResult, PermissionFilterChain permissionFilterChain);
    }

    public final ExtendDataFetchResult<PermissionFilterResult, AuthorizeError> startFilter() {
        return doFilter(this.LIZ, new PermissionFilterResult(new ArrayList(), new ArrayList(), new ArrayList(), PrivacyScopeAuthorizeStatus.DO_NOT_NEED_AUTHORIZE));
    }

    public final ExtendDataFetchResult<PermissionFilterResult, AuthorizeError> doFilter(AppPermissionRequest appPermissionRequest, PermissionFilterResult result) {
        ExtendDataFetchResult<PermissionFilterResult, AuthorizeError> extendDataFetchResultFilter;
        Intrinsics.checkNotNullParameter(appPermissionRequest, "appPermissionRequest");
        Intrinsics.checkNotNullParameter(result, "result");
        IPermissionFilter iPermissionFilterPollFirst = this.LIZIZ.pollFirst();
        if (iPermissionFilterPollFirst == null || (extendDataFetchResultFilter = iPermissionFilterPollFirst.filter(appPermissionRequest, result, this)) == null) {
            return ExtendDataFetchResult.Companion.createOK(result);
        }
        return extendDataFetchResultFilter;
    }

    public PermissionFilterChain(BdpAppContext appContext, AppPermissionRequest appPermissionRequest, LinkedList<IPermissionFilter> filterList) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(appPermissionRequest, "appPermissionRequest");
        Intrinsics.checkNotNullParameter(filterList, "filterList");
        this.LIZ = appPermissionRequest;
        this.LIZIZ = filterList;
    }
}
