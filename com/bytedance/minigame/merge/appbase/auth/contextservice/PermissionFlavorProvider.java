package com.bytedance.minigame.merge.appbase.auth.contextservice;

import android.app.Activity;
import android.graphics.Rect;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniGamePermissions;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeUIManager;
import com.bytedance.bdp.appbase.auth.ui.entity.AuthViewProperty;
import com.bytedance.bdp.appbase.auth.ui.entity.AuthViewStyle;
import com.bytedance.bdp.appbase.auth.ui.entity.PermissionInfoEntity;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.auth.ui.BasePermissionView;
import com.bytedance.minigame.merge.appbase.auth.ui.FacialVerifyAuthView;
import com.bytedance.minigame.merge.appbase.auth.ui.PayFacialVerifyAuthView;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class PermissionFlavorProvider {
    public static final PermissionFlavorProvider INSTANCE = new PermissionFlavorProvider();

    public final void initAllPermissionList(List<BdpPermission> allPermissionList) {
        Intrinsics.checkNotNullParameter(allPermissionList, "allPermissionList");
        allPermissionList.add(MiniGamePermissions.LOCATION);
        allPermissionList.add(MiniGamePermissions.FACIAL_VERIFY);
    }

    public final void initIndependentPermissionList(List<BdpPermission> independentPermissionList) {
        Intrinsics.checkNotNullParameter(independentPermissionList, "independentPermissionList");
        independentPermissionList.add(MiniGamePermissions.FACIAL_VERIFY);
    }

    public final void initStrictPermissionList(List<BdpPermission> strictPermissionList) {
        Intrinsics.checkNotNullParameter(strictPermissionList, "strictPermissionList");
        strictPermissionList.add(MiniGamePermissions.FACIAL_VERIFY);
    }

    public final void initUserDefinablePermissionList(List<BdpPermission> userDefinablePermissionList) {
        Intrinsics.checkNotNullParameter(userDefinablePermissionList, "userDefinablePermissionList");
        userDefinablePermissionList.add(MiniGamePermissions.LOCATION);
    }

    public final String getEventAuthTypeByPermissionId(int i) {
        if (i == MiniGamePermissions.LOCATION.getPermissionId()) {
            return "location";
        }
        if (i == MiniGamePermissions.FACIAL_VERIFY.getPermissionId()) {
            return "facial_verify";
        }
        return "";
    }

    public final BasePermissionView createAuthView(Activity activity, AuthViewProperty property) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(property, "property");
        String string = null;
        if (property.authViewType != 6) {
            return null;
        }
        SandboxJsonObject sandboxJsonObject = property.permissionInfo.get(0).extraData;
        if (sandboxJsonObject != null) {
            string = sandboxJsonObject.getString("verify_type");
        }
        if (Intrinsics.areEqual(string, "facialVerify")) {
            return new FacialVerifyAuthView(activity, property);
        }
        return new PayFacialVerifyAuthView(activity, property);
    }

    public final String getPermissionDesc(BdpAppContext bdpAppContext, BdpPermission bdpPermission) {
        Intrinsics.checkNotNullParameter(bdpAppContext, "bdpAppContext");
        Intrinsics.checkNotNullParameter(bdpPermission, "bdpPermission");
        if (Intrinsics.areEqual(bdpPermission, MiniGamePermissions.LOCATION)) {
            return UIUtils.getString(bdpAppContext.getApplicationContext(), R.string.__res_0x7f115c42);
        }
        if (Intrinsics.areEqual(bdpPermission, MiniGamePermissions.FACIAL_VERIFY)) {
            return UIUtils.getString(bdpAppContext.getApplicationContext(), R.string.__res_0x7f115c39);
        }
        return null;
    }

    public final String getPermissionName(BdpAppContext bdpAppContext, BdpPermission bdpPermission) {
        Intrinsics.checkNotNullParameter(bdpAppContext, "bdpAppContext");
        Intrinsics.checkNotNullParameter(bdpPermission, "bdpPermission");
        if (Intrinsics.areEqual(bdpPermission, MiniGamePermissions.LOCATION)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("- ");
            sb.append(UIUtils.getString(bdpAppContext.getApplicationContext(), R.string.__res_0x7f115c27));
            return StringBuilderCache.release(sb);
        }
        if (Intrinsics.areEqual(bdpPermission, MiniGamePermissions.FACIAL_VERIFY)) {
            return UIUtils.getString(bdpAppContext.getApplicationContext(), R.string.__res_0x7f115c48);
        }
        return null;
    }

    public final AuthViewProperty createAuthViewProperty(BdpAppContext appContext, BdpPermission bdpPermission, List<? extends PermissionInfoEntity> entityList) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(bdpPermission, "bdpPermission");
        Intrinsics.checkNotNullParameter(entityList, "entityList");
        AuthorizeUIManager authorizeUIManager = ((AuthorizationService) appContext.getService(AuthorizationService.class)).getAuthorizeUIManager();
        if (Intrinsics.areEqual(bdpPermission, MiniGamePermissions.FACIAL_VERIFY)) {
            return AuthorizeUIManager.createAuthViewProperty$default(authorizeUIManager, 6, entityList, Integer.valueOf(bdpPermission.getPermissionId()), null, 8, null);
        }
        return null;
    }

    public final AuthViewProperty createAuthViewProperty(BdpAppContext appContext, int i, AuthViewStyle.Layout.Builder layoutBuilder, AuthViewProperty.Builder propertyBuilder, Integer num) {
        String string;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(layoutBuilder, "layoutBuilder");
        Intrinsics.checkNotNullParameter(propertyBuilder, "propertyBuilder");
        AuthorizeUIManager authorizeUIManager = ((AuthorizationService) appContext.getService(AuthorizationService.class)).getAuthorizeUIManager();
        if (i != 6) {
            return null;
        }
        SandboxJsonObject sandboxJsonObject = propertyBuilder.build(appContext, i, num).permissionInfo.get(0).extraData;
        if (sandboxJsonObject != null) {
            string = sandboxJsonObject.getString("verify_type");
        } else {
            string = null;
        }
        if (Intrinsics.areEqual(string, "facialVerify")) {
            layoutBuilder.setContentPadding(new Rect(0, 32, 0, 22));
            AuthViewStyle.Layout layoutBuild = layoutBuilder.build(appContext);
            Intrinsics.checkNotNullExpressionValue(layoutBuild, "layoutBuilder.setContent…0, 22)).build(appContext)");
            propertyBuilder.setStyle(authorizeUIManager.createAuthViewStyle(layoutBuild));
            return propertyBuilder.build(appContext, i, num);
        }
        layoutBuilder.setContentPadding(new Rect(0, 0, 0, 0));
        layoutBuilder.setThirdPartAuthorityVisibility(4);
        AuthViewStyle.Layout layoutBuild2 = layoutBuilder.build(appContext);
        Intrinsics.checkNotNullExpressionValue(layoutBuild2, "layoutBuilder.setContent…ISIBLE).build(appContext)");
        propertyBuilder.setStyle(authorizeUIManager.createAuthViewStyle(layoutBuild2));
        AuthViewProperty authViewPropertyBuild = propertyBuilder.build(appContext, i, num);
        if (authViewPropertyBuild != null) {
            authViewPropertyBuild.allowText = UIUtils.getString(appContext.getApplicationContext(), R.string.__res_0x7f115c2f);
            authViewPropertyBuild.cancelText = UIUtils.getString(appContext.getApplicationContext(), R.string.__res_0x7f115c37);
            authViewPropertyBuild.authTitleText = UIUtils.getString(appContext.getApplicationContext(), R.string.__res_0x7f115c54);
            authViewPropertyBuild.authSubTitleText = UIUtils.getString(appContext.getApplicationContext(), R.string.__res_0x7f115c59);
            authViewPropertyBuild.appIconURL = null;
        }
        return authViewPropertyBuild;
    }
}
