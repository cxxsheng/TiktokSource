package com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules;

import X.C0JTZ;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionRequest;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionResult;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AuthorizeError;
import com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniGamePermissions;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.SimpleDataFetchListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.DataFetchResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.service.protocol.account.AccountService;
import com.bytedance.unbridge.IBridgeModule;
import com.bytedance.unbridge.UNBridgeContext;
import com.bytedance.unbridge.annotation.UNBridgeMethod;
import com.bytedance.unbridge.annotation.UNBridgeParam;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS895S0100000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class SCAuthorizeModule implements IBridgeModule {
    public final String LIZ;
    public final BdpAppContext LIZIZ;

    public SCAuthorizeModule(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.LIZ = "SCAuthorizeModule";
        this.LIZIZ = appContext;
    }

    @UNBridgeMethod
    public final void authorize(@UNBridgeParam UNBridgeContext context, @UNBridgeParam("scope") String scope) {
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scope, "scope");
        BdpLogger.d(this.LIZ, "authorize");
        final C0JTZ c0jtz = new C0JTZ(this.LIZIZ);
        final ALambdaS895S0100000_11 aLambdaS895S0100000_11 = new ALambdaS895S0100000_11(context, 87);
        final ALambdaS948S0100000_11 aLambdaS948S0100000_11 = new ALambdaS948S0100000_11(context, 483);
        BdpLogger.d(c0jtz.LIZ, "authorize");
        if (TextUtils.isEmpty(scope)) {
            aLambdaS948S0100000_11.invoke(21101, "invalid scope");
            return;
        }
        AuthorizeManager authorizeManager = ((AuthorizationService) c0jtz.LJFF.getService(AuthorizationService.class)).getAuthorizeManager();
        boolean z2 = false;
        for (String str : (String[]) new Regex(Constants.ACCEPT_TIME_SEPARATOR_SP).split(scope, 0).toArray(new String[0])) {
            BdpPermission permissionByScope = authorizeManager.getPermissionByScope(str);
            if (permissionByScope == null) {
                z2 = true;
            } else {
                if (permissionByScope == MiniGamePermissions.USER_INFO) {
                    c0jtz.LIZLLL = true;
                }
                ((ArrayList) c0jtz.LIZJ).add(permissionByScope);
            }
        }
        if (((ArrayList) c0jtz.LIZJ).size() > 1) {
            z = true;
        } else {
            z = false;
        }
        c0jtz.LJ = z;
        if (z && !authorizeManager.isMultipleAuthEnable()) {
            aLambdaS948S0100000_11.invoke(21103, "auth permission denied");
            return;
        }
        if (z2) {
            aLambdaS948S0100000_11.invoke(21101, "invalid scope");
            return;
        }
        if (c0jtz.LJ) {
            ArrayList arrayList = new ArrayList(c0jtz.LIZJ);
            arrayList.retainAll(authorizeManager.getIndependentPermissionList());
            if (arrayList.size() > 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(((BdpPermission) arrayList.get(0)).getPermissionScope());
                sb.append(" not support batched auth");
                aLambdaS948S0100000_11.invoke(21104, StringBuilderCache.release(sb));
                return;
            }
        }
        if (c0jtz.LIZLLL) {
            ((AccountService) c0jtz.LJFF.getService(AccountService.class)).getServerUserInfo(false, false, false, new SimpleDataFetchListener<AccountService.ServerUserInfo>() { // from class: X.0J72
                @Override // com.bytedance.bdp.appbase.context.service.operate.SimpleDataFetchListener
                public final void onCommonError(DataFetchResult<AccountService.ServerUserInfo> operateResult) {
                    Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                    if (operateResult.isAuthDenyError()) {
                        aLambdaS948S0100000_11.invoke(21102, "auth deny");
                        return;
                    }
                    Function2<Integer, String, Unit> function2 = aLambdaS948S0100000_11;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("common error ");
                    sb2.append(operateResult.getErrMsg());
                    function2.invoke(-1, StringBuilderCache.release(sb2));
                }

                @Override // com.bytedance.bdp.appbase.context.service.operate.SimpleDataFetchListener
                public final void onSuccess(AccountService.ServerUserInfo data) {
                    Intrinsics.checkNotNullParameter(data, "data");
                    SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
                    String permissionScope = MiniGamePermissions.USER_INFO.getPermissionScope();
                    Intrinsics.checkNotNull(permissionScope);
                    sandboxJsonObject.put(permissionScope, "ok");
                    aLambdaS895S0100000_11.invoke(sandboxJsonObject.toJson());
                }
            });
            return;
        }
        AppPermissionRequest.RequestExtra.Builder builder = new AppPermissionRequest.RequestExtra.Builder();
        builder.setApiName("authorize");
        builder.setAutoSystemAuth(true);
        AppPermissionRequest.RequestExtra requestExtraBuild = builder.build();
        AuthorizationService authorizationService = c0jtz.LIZIZ;
        Intrinsics.checkNotNull(authorizationService);
        authorizationService.getAuthorizeManager().requestBdpAppPermission(new AppPermissionRequest(c0jtz.LIZJ, requestExtraBuild), new AppAuthorizeCallback() { // from class: X.0JTY
            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public final void onFail(ExtendDataFetchResult<AppPermissionResult, AuthorizeError> result) {
                String errMsg;
                Intrinsics.checkNotNullParameter(result, "result");
                Function2<Integer, String, Unit> function2 = aLambdaS948S0100000_11;
                if (!TextUtils.isEmpty(result.getErrMsg())) {
                    errMsg = result.getErrMsg();
                } else {
                    errMsg = "internal auth error";
                }
                function2.invoke(-1, errMsg);
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public final void onDenied(AppPermissionResult result) {
                int permissionId;
                Intrinsics.checkNotNullParameter(result, "result");
                AppPermissionResult.ResultEntity resultEntity = result.authResult.get(0);
                if (c0jtz.LJ) {
                    permissionId = -1;
                } else {
                    permissionId = resultEntity.permission.getPermissionId();
                }
                if (!resultEntity.appAuthResult.isGranted) {
                    AuthorizationService authorizationService2 = c0jtz.LIZIZ;
                    Intrinsics.checkNotNull(authorizationService2);
                    authorizationService2.getAuthorizeEventManager().reportAppPermissionAuthDeny(permissionId);
                    if (c0jtz.LJ) {
                        aLambdaS948S0100000_11.invoke(21105, "fail");
                        return;
                    } else {
                        aLambdaS948S0100000_11.invoke(21102, "auth deny");
                        return;
                    }
                }
                AuthorizationService authorizationService3 = c0jtz.LIZIZ;
                Intrinsics.checkNotNull(authorizationService3);
                authorizationService3.getAuthorizeEventManager().reportAppPermissionSystemAuthDeny(permissionId);
                if (c0jtz.LJ) {
                    aLambdaS948S0100000_11.invoke(21105, "fail");
                } else {
                    aLambdaS948S0100000_11.invoke(21102, "system auth deny");
                }
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public final void onGranted(AppPermissionResult result) throws JSONException {
                int permissionId;
                String str2;
                Intrinsics.checkNotNullParameter(result, "result");
                List<AppPermissionResult.ResultEntity> list = result.authResult;
                JSONObject jSONObject = new JSONObject();
                for (AppPermissionResult.ResultEntity resultEntity : list) {
                    if (resultEntity.isGranted()) {
                        str2 = "ok";
                    } else if (!resultEntity.appAuthResult.isGranted) {
                        str2 = "auth deny";
                    } else {
                        str2 = "system auth deny";
                    }
                    String permissionScope = resultEntity.permission.getPermissionScope();
                    if (permissionScope == null) {
                        permissionScope = "";
                    }
                    jSONObject.put(permissionScope, str2);
                }
                if (c0jtz.LJ) {
                    permissionId = -1;
                } else {
                    permissionId = list.get(0).permission.getPermissionId();
                }
                AuthorizationService authorizationService2 = c0jtz.LIZIZ;
                Intrinsics.checkNotNull(authorizationService2);
                authorizationService2.getAuthorizeEventManager().reportAppPermissionSuccess(permissionId);
                aLambdaS895S0100000_11.invoke(jSONObject);
            }
        });
    }
}
