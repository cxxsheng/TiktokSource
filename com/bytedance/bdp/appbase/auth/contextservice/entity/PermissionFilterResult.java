package com.bytedance.bdp.appbase.auth.contextservice.entity;

import com.bytedance.bdp.appbase.auth.constant.PrivacyScopeAuthorizeStatus;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionResult;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class PermissionFilterResult {
    public final List<AppPermissionResult.ResultEntity> authedResult;
    public final List<BdpPermission> needAuthAppPermissions;
    public final List<BdpPermission> needAuthSystemPermissions;
    public PrivacyScopeAuthorizeStatus privacyScopeAuthorizeStatus;

    public PermissionFilterResult() {
        this(new ArrayList(), new ArrayList(), new ArrayList(), PrivacyScopeAuthorizeStatus.DO_NOT_NEED_AUTHORIZE);
    }

    public PermissionFilterResult(List<BdpPermission> needAuthAppPermissions, List<BdpPermission> needAuthSystemPermissions, List<AppPermissionResult.ResultEntity> authedResult, PrivacyScopeAuthorizeStatus privacyScopeAuthorizeStatus) {
        Intrinsics.checkNotNullParameter(needAuthAppPermissions, "needAuthAppPermissions");
        Intrinsics.checkNotNullParameter(needAuthSystemPermissions, "needAuthSystemPermissions");
        Intrinsics.checkNotNullParameter(authedResult, "authedResult");
        Intrinsics.checkNotNullParameter(privacyScopeAuthorizeStatus, "privacyScopeAuthorizeStatus");
        this.needAuthAppPermissions = needAuthAppPermissions;
        this.needAuthSystemPermissions = needAuthSystemPermissions;
        this.authedResult = authedResult;
        this.privacyScopeAuthorizeStatus = privacyScopeAuthorizeStatus;
    }
}
