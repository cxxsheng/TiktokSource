package com.tt.miniapp.permission.filter;

import com.bytedance.bdp.appbase.auth.constant.PrivacyScopeAuthorizeStatus;
import com.bytedance.bdp.appbase.auth.contextservice.UserPrivacyAgreementService;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionRequest;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AuthorizeError;
import com.bytedance.bdp.appbase.auth.contextservice.entity.PermissionFilterResult;
import com.bytedance.bdp.appbase.auth.filter.PermissionFilterChain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ResultType;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class PrivacyScopeFilter implements PermissionFilterChain.IPermissionFilter {
    public final BdpAppContext appContext;

    public final BdpAppContext getAppContext() {
        return this.appContext;
    }

    public PrivacyScopeFilter(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
    }

    @Override // com.bytedance.bdp.appbase.auth.filter.PermissionFilterChain.IPermissionFilter
    public ExtendDataFetchResult<PermissionFilterResult, AuthorizeError> filter(AppPermissionRequest appPermissionRequest, PermissionFilterResult result, PermissionFilterChain chain) {
        List<Integer> listEmptyList;
        Intrinsics.checkNotNullParameter(appPermissionRequest, "appPermissionRequest");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(chain, "chain");
        UserPrivacyAgreementService userPrivacyAgreementService = (UserPrivacyAgreementService) this.appContext.getService(UserPrivacyAgreementService.class);
        AppPermissionRequest.RequestExtra requestExtra = appPermissionRequest.extra;
        if (requestExtra == null || (listEmptyList = requestExtra.needAuthPrivacyScopes) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        PrivacyScopeAuthorizeStatus privacyScopeAuthorizeStatusCheckPrivacyScopesAuthorizeStatus = userPrivacyAgreementService.checkPrivacyScopesAuthorizeStatus(listEmptyList);
        result.privacyScopeAuthorizeStatus = privacyScopeAuthorizeStatusCheckPrivacyScopesAuthorizeStatus;
        if (privacyScopeAuthorizeStatusCheckPrivacyScopesAuthorizeStatus == PrivacyScopeAuthorizeStatus.SCOPE_NOT_IN_PRIVACY_AGREEMENT) {
            return ExtendDataFetchResult.Companion.createSpecifyCommonError(ResultType.ERROR_PRIVACY_SCOPE_BEYOND, null);
        }
        return chain.doFilter(appPermissionRequest, result);
    }
}
