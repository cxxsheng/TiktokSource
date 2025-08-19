package com.tt.miniapp.permission.filter;

import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionRequest;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionResult;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AuthorizeError;
import com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions;
import com.bytedance.bdp.appbase.auth.contextservice.entity.PermissionFilterResult;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager;
import com.bytedance.bdp.appbase.auth.filter.PermissionFilterChain;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ResultType;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.permission.BdpPermissionService;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class PermissionRequestedFilter implements PermissionFilterChain.IPermissionFilter {
    public final BdpAppContext appContext;

    public PermissionRequestedFilter(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
    }

    @Override // com.bytedance.bdp.appbase.auth.filter.PermissionFilterChain.IPermissionFilter
    public ExtendDataFetchResult<PermissionFilterResult, AuthorizeError> filter(AppPermissionRequest appPermissionRequest, PermissionFilterResult result, PermissionFilterChain chain) {
        boolean zOptBoolean;
        SandboxJsonObject sandboxJsonObject;
        Object obj;
        JSONObject jSONObject;
        SandboxJsonObject sandboxJsonObject2;
        Intrinsics.checkNotNullParameter(appPermissionRequest, "appPermissionRequest");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(chain, "chain");
        AuthorizeManager authorizeManager = ((AuthorizationService) this.appContext.getService(AuthorizationService.class)).getAuthorizeManager();
        BdpManager.getInst().getService(BdpPermissionService.class);
        Iterator<BdpPermission> it = result.needAuthAppPermissions.iterator();
        boolean z = false;
        boolean z2 = false;
        while (it.hasNext()) {
            BdpPermission next = it.next();
            Object obj2 = null;
            if (Intrinsics.areEqual(next, MiniAppPermissions.USER_INFO)) {
                AppPermissionRequest.RequestExtra requestExtra = appPermissionRequest.extra;
                if (requestExtra != null && (sandboxJsonObject2 = requestExtra.extraData) != null) {
                    obj2 = sandboxJsonObject2.get("infoType");
                }
                if (Intrinsics.areEqual(obj2, "anonymous")) {
                    result.authedResult.add(new AppPermissionResult.ResultEntity(next, new AppPermissionResult.AppAuthResult(true, true), null));
                    it.remove();
                    z2 = true;
                }
            }
            boolean zHasRequestedBefore = authorizeManager.hasRequestedBefore(next);
            AppPermissionRequest.RequestExtra requestExtra2 = appPermissionRequest.extra;
            if (requestExtra2 != null && (sandboxJsonObject = requestExtra2.extraData) != null && (obj = sandboxJsonObject.get("strictPermission")) != null && (obj instanceof JSONObject) && (jSONObject = (JSONObject) obj) != null) {
                zOptBoolean = jSONObject.optBoolean(next.getPermissionScope(), z);
            } else {
                zOptBoolean = false;
            }
            boolean zIsAuthImmunity = authorizeManager.isAuthImmunity(next);
            if (!zHasRequestedBefore && zIsAuthImmunity) {
                authorizeManager.setGranted(next, true);
            }
            if (!zOptBoolean && !next.isStrictPermission() && (zHasRequestedBefore || zIsAuthImmunity)) {
                if (authorizeManager.isGranted(next)) {
                    next.getSystemPermission();
                    if (next.hasAllPermissions(this.appContext.getApplicationContext())) {
                        result.authedResult.add(new AppPermissionResult.ResultEntity(next, new AppPermissionResult.AppAuthResult(true, !zHasRequestedBefore), null));
                    } else {
                        result.needAuthSystemPermissions.add(next);
                    }
                    z2 = true;
                } else {
                    result.authedResult.add(new AppPermissionResult.ResultEntity(next, new AppPermissionResult.AppAuthResult(z, !zHasRequestedBefore), null));
                }
                it.remove();
                z = false;
            }
        }
        if (result.needAuthAppPermissions.isEmpty() && result.needAuthSystemPermissions.isEmpty()) {
            if (!z2) {
                return ExtendDataFetchResult.Companion.createSpecifyCommonError(ResultType.ERROR_USER_AUTH_DENY, result, null);
            }
            return ExtendDataFetchResult.Companion.createOK(result);
        }
        return chain.doFilter(appPermissionRequest, result);
    }
}
