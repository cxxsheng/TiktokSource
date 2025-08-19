package com.bytedance.bdp.appbase.auth.contextservice.manager;

import android.app.Activity;
import com.bytedance.bdp.appbase.auth.constant.AuthEvent;
import com.bytedance.bdp.appbase.auth.constant.PrivacyScopeAuthorizeStatus;
import com.bytedance.bdp.appbase.auth.contextservice.ILifecycle;
import com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission;
import com.bytedance.bdp.appbase.auth.ui.dialog.IAuthDialog;
import com.bytedance.bdp.appbase.auth.ui.entity.AppAuthResultListener;
import com.bytedance.bdp.appbase.auth.ui.entity.AuthViewProperty;
import com.bytedance.bdp.appbase.auth.ui.entity.AuthViewStyle;
import com.bytedance.bdp.appbase.auth.ui.entity.DefaultValueConfig;
import com.bytedance.bdp.appbase.auth.ui.entity.PermissionInfoEntity;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public abstract class AuthorizeUIManager implements ILifecycle {
    public static final Companion Companion = new Companion();
    public final BdpAppContext appContext;

    public static final class Companion {
    }

    public boolean clickAuthViewAllowButton() {
        return false;
    }

    public boolean clickAuthViewCancelButton() {
        return false;
    }

    public abstract AuthViewProperty createAuthViewProperty(int i, List<? extends PermissionInfoEntity> list, Integer num, PrivacyScopeAuthorizeStatus privacyScopeAuthorizeStatus);

    public abstract AuthViewProperty createAuthViewProperty(List<? extends BdpPermission> list, PrivacyScopeAuthorizeStatus privacyScopeAuthorizeStatus, List<String> list2, SandboxJsonObject sandboxJsonObject);

    public abstract AuthViewStyle createAuthViewStyle(AuthViewStyle.Layout layout);

    public abstract Activity getCurrentActivity();

    public abstract DefaultValueConfig getDefaultValueConfig();

    public abstract String getPermissionDesc(BdpPermission bdpPermission);

    public void handleSystemNeverShowPermissionDialog(Activity activity, String[] neverAskPermissions) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(neverAskPermissions, "neverAskPermissions");
    }

    public abstract void showAuthDialog(Activity activity, AuthViewProperty authViewProperty, AppAuthResultListener appAuthResultListener);

    public final BdpAppContext getAppContext() {
        return this.appContext;
    }

    public AuthorizeUIManager(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
    }

    public String getPermissionName(BdpPermission bdpPermission) {
        Intrinsics.checkNotNullParameter(bdpPermission, "bdpPermission");
        return bdpPermission.getPermissionName(this.appContext.getApplicationContext());
    }

    public void onAuthViewEvent(IAuthDialog authDialog, AuthEvent eventType, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(authDialog, "authDialog");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        BdpLogger.i("AuthorizeUIManager", "auth view event not handled");
    }

    public static /* synthetic */ AuthViewProperty createAuthViewProperty$default(AuthorizeUIManager authorizeUIManager, int i, List list, Integer num, PrivacyScopeAuthorizeStatus privacyScopeAuthorizeStatus, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 4) != 0) {
                num = null;
            }
            if ((i2 & 8) != 0) {
                privacyScopeAuthorizeStatus = PrivacyScopeAuthorizeStatus.DO_NOT_NEED_AUTHORIZE;
            }
            return authorizeUIManager.createAuthViewProperty(i, (List<? extends PermissionInfoEntity>) list, num, privacyScopeAuthorizeStatus);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createAuthViewProperty");
    }
}
