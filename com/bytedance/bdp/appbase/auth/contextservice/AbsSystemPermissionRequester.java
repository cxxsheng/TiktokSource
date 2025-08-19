package com.bytedance.bdp.appbase.auth.contextservice;

import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionResult;
import com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public abstract class AbsSystemPermissionRequester {
    public final BdpAppContext appContext;
    public final List<BdpPermission> needAuthSystemPermissions;
    public final String token;

    public interface SystemAuthCallback {
        void onResult(List<AppPermissionResult.ResultEntity> list);
    }

    public abstract void request(SystemAuthCallback systemAuthCallback);

    /* JADX WARN: Multi-variable type inference failed */
    public AbsSystemPermissionRequester(BdpAppContext appContext, List<? extends BdpPermission> needAuthSystemPermissions, String str) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(needAuthSystemPermissions, "needAuthSystemPermissions");
        this.appContext = appContext;
        this.needAuthSystemPermissions = needAuthSystemPermissions;
        this.token = str;
    }
}
