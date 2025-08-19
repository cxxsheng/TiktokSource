package com.bytedance.minigame.merge.cpapi.impl.handler.permission;

import X.C0IZ9;
import X.C473260IaP;
import X.C491450J8y;
import Y.ARunnableS41S1200000_35;
import android.app.Activity;
import android.text.TextUtils;
import com.byted.mgl.merge.service.api.aweme.BdpAwemeService;
import com.byted.mgl.merge.service.api.permission.OnMiniGameAuthorizeEventListener;
import com.byted.mgl.merge.service.util.privacy.PrivacyTokenUtil;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionRequest;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionResult;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AuthorizeError;
import com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniGamePermissions;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.service.operate.SimpleDataFetchListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.DataFetchResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.service.protocol.account.AccountService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsAuthorizeApiHandler;
import com.bytedance.scene.Scene;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class AuthorizeApiHandler extends AbsAuthorizeApiHandler {
    public boolean mIsMultiAuth;
    public boolean mIsUserInfoPermission;
    public List<BdpPermission> mPendingAuthPermissions;
    public final AuthorizationService mPermissionService;

    private void requestUserInfoPermission() {
        ((AccountService) getContext().getService(AccountService.class)).getServerUserInfo(false, false, false, new SimpleDataFetchListener<AccountService.ServerUserInfo>() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.permission.AuthorizeApiHandler.2
            @Override // com.bytedance.bdp.appbase.context.service.operate.SimpleDataFetchListener
            public void onCommonError(DataFetchResult<AccountService.ServerUserInfo> dataFetchResult) {
                if (dataFetchResult.isAuthDenyError()) {
                    AuthorizeApiHandler.this.callbackSingleAuthDenied("auth deny");
                } else {
                    AuthorizeApiHandler authorizeApiHandler = AuthorizeApiHandler.this;
                    authorizeApiHandler.callbackData(authorizeApiHandler.buildCommonError(dataFetchResult));
                }
            }

            @Override // com.bytedance.bdp.appbase.context.service.operate.SimpleDataFetchListener
            public void onSuccess(AccountService.ServerUserInfo serverUserInfo) {
                SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
                sandboxJsonObject.put(MiniGamePermissions.USER_INFO.getPermissionScope(), "ok");
                AbsAuthorizeApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsAuthorizeApiHandler.CallbackParamBuilder.create();
                callbackParamBuilderCreate.data(sandboxJsonObject.toJson());
                AuthorizeApiHandler.this.callbackOk(callbackParamBuilderCreate.build());
            }
        });
    }

    /* renamed from: com.bytedance.minigame.merge.cpapi.impl.handler.permission.AuthorizeApiHandler$3, reason: invalid class name */
    public class AnonymousClass3 implements OnMiniGameAuthorizeEventListener {
        @Override // com.byted.mgl.merge.service.api.permission.OnMiniGameAuthorizeEventListener
        public void onAuthorizeRejectResult(int i, String str) {
        }

        @Override // com.byted.mgl.merge.service.api.permission.OnMiniGameAuthorizeEventListener
        public void onDialogClick(int i) {
        }

        @Override // com.byted.mgl.merge.service.api.permission.OnMiniGameAuthorizeEventListener
        public void onDialogShow() {
        }

        public AnonymousClass3() {
        }

        @Override // com.byted.mgl.merge.service.api.permission.OnMiniGameAuthorizeEventListener
        public void onDialogProtocolClick(String str) {
            Activity currentActivity = AuthorizeApiHandler.this.getContext().getCurrentActivity();
            if (currentActivity != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(HostAppInfoUtil.getInstance().getHostString(1008, "sslocal"));
                sb.append("://webview?url=");
                sb.append(str);
                C491450J8y.LJIIIZ(AuthorizeApiHandler.this.getContext(), currentActivity, StringBuilderCache.release(sb), null);
                return;
            }
            BdpLogger.w("AuthorizeApiHandler", "open protocol schema, activity is null");
        }

        @Override // com.byted.mgl.merge.service.api.permission.OnMiniGameAuthorizeEventListener
        public void onDialogMobEvent(String str, JSONObject jSONObject) {
            BdpPool.runOnAsyncIfMain(new ARunnableS41S1200000_35(this, str, jSONObject, 2));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void lambda$onDialogMobEvent$0(String str, JSONObject jSONObject) {
            C473260IaP c473260IaPLIZ = C0IZ9.LIZ(str, AuthorizeApiHandler.this.getContext(), null, null);
            c473260IaPLIZ.LIZ.addKVJsonObject(jSONObject);
            c473260IaPLIZ.LIZ();
        }

        @Override // com.byted.mgl.merge.service.api.permission.OnMiniGameAuthorizeEventListener
        public void onAuthorizeFail(int i, String str) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3 && i != 4) {
                        if (i == 5) {
                            AuthorizeApiHandler.this.callbackSingleAuthDenied("auth deny");
                            return;
                        }
                        return;
                    }
                    AuthorizeApiHandler.this.callbackInternalError("");
                    return;
                }
                AuthorizeApiHandler.this.callbackInternalError("invalid activity");
                return;
            }
            AuthorizeApiHandler.this.callbackInvalidScope();
        }

        @Override // com.byted.mgl.merge.service.api.permission.OnMiniGameAuthorizeEventListener
        public void onAuthorizeSuccess(boolean z, Map<String, Boolean> map) {
            SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
            Iterator<Map.Entry<String, Boolean>> it = map.entrySet().iterator();
            boolean z2 = false;
            while (true) {
                String str = "auth deny";
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry<String, Boolean> next = it.next();
                if (next.getValue().booleanValue()) {
                    str = "ok";
                    z2 = true;
                }
                sandboxJsonObject.put(next.getKey(), str);
            }
            if (z2) {
                AuthorizeApiHandler authorizeApiHandler = AuthorizeApiHandler.this;
                AbsAuthorizeApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsAuthorizeApiHandler.CallbackParamBuilder.create();
                callbackParamBuilderCreate.data(sandboxJsonObject.toJson());
                authorizeApiHandler.callbackOk(callbackParamBuilderCreate.build());
                return;
            }
            AuthorizeApiHandler.this.callbackSingleAuthDenied("auth deny");
        }
    }

    private void requestUserServerPermission(Set<String> set) {
        HashMap map = new HashMap();
        IAppInfo appInfo = getContext().getAppInfo();
        map.put("mp_name", appInfo.getAppName());
        map.put("launch_from", appInfo.getLaunchFrom());
        map.put("location", appInfo.getLocation());
        map.put(Scene.SCENE_SERVICE, appInfo.getScene());
        ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).showAuthDialog(getContext().getCurrentActivity(), set, appInfo.getAppId(), "api", map, new AnonymousClass3());
    }

    private boolean init(AbsAuthorizeApiHandler.ParamParser paramParser) {
        boolean z;
        if (TextUtils.isEmpty(paramParser.scope)) {
            callbackInvalidScope();
            return false;
        }
        AuthorizeManager authorizeManager = ((AuthorizationService) getContext().getService(AuthorizationService.class)).getAuthorizeManager();
        HashSet hashSet = new HashSet();
        for (String str : paramParser.scope.split(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
            BdpPermission permissionByScope = authorizeManager.getPermissionByScope(str);
            if (permissionByScope == null) {
                hashSet.add(str);
            } else {
                if (permissionByScope == MiniGamePermissions.USER_INFO) {
                    this.mIsUserInfoPermission = true;
                }
                this.mPendingAuthPermissions.add(permissionByScope);
            }
        }
        if (this.mPendingAuthPermissions.size() > 1) {
            z = true;
        } else {
            z = false;
        }
        this.mIsMultiAuth = z;
        if (z && !authorizeManager.isMultipleAuthEnable()) {
            callbackBatchedAuthPermissionDenied();
            return false;
        }
        if (!this.mPendingAuthPermissions.isEmpty() && !hashSet.isEmpty()) {
            callbackBatchedAuthFail();
            return false;
        }
        if (hashSet.isEmpty()) {
            if (this.mIsMultiAuth) {
                ArrayList arrayList = new ArrayList(this.mPendingAuthPermissions);
                arrayList.retainAll(authorizeManager.getIndependentPermissionList());
                if (!arrayList.isEmpty()) {
                    callbackContainIndependentPermission(((BdpPermission) arrayList.get(0)).getPermissionScope());
                    return false;
                }
            }
            return true;
        }
        requestUserServerPermission(hashSet);
        return false;
    }

    public AuthorizeApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.mPendingAuthPermissions = new ArrayList();
        this.mPermissionService = (AuthorizationService) getContext().getService(AuthorizationService.class);
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsAuthorizeApiHandler
    public void handleApi(AbsAuthorizeApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        if (!init(paramParser)) {
            return;
        }
        if (this.mIsUserInfoPermission) {
            requestUserInfoPermission();
            return;
        }
        AppPermissionRequest.RequestExtra.Builder builder = new AppPermissionRequest.RequestExtra.Builder();
        builder.setApiName(getApiName());
        builder.setAutoSystemAuth(true);
        this.mPermissionService.getAuthorizeManager().requestBdpAppPermission(new AppPermissionRequest(this.mPendingAuthPermissions, builder.build()), new AppAuthorizeCallback() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.permission.AuthorizeApiHandler.1
            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public void onFail(ExtendDataFetchResult<AppPermissionResult, AuthorizeError> extendDataFetchResult) {
                String errMsg;
                AuthorizeApiHandler authorizeApiHandler = AuthorizeApiHandler.this;
                if (!TextUtils.isEmpty(extendDataFetchResult.getErrMsg())) {
                    errMsg = extendDataFetchResult.getErrMsg();
                } else {
                    errMsg = "internal auth error";
                }
                authorizeApiHandler.callbackInternalError(errMsg);
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public void onDenied(AppPermissionResult appPermissionResult) {
                int permissionId;
                AppPermissionResult.ResultEntity resultEntity = appPermissionResult.authResult.get(0);
                if (AuthorizeApiHandler.this.mIsMultiAuth) {
                    permissionId = -1;
                } else {
                    permissionId = resultEntity.permission.getPermissionId();
                }
                if (!resultEntity.appAuthResult.isGranted) {
                    AuthorizeApiHandler.this.mPermissionService.getAuthorizeEventManager().reportAppPermissionAuthDeny(permissionId);
                    AuthorizeApiHandler authorizeApiHandler = AuthorizeApiHandler.this;
                    if (authorizeApiHandler.mIsMultiAuth) {
                        authorizeApiHandler.callbackBatchedAuthFail();
                        return;
                    } else {
                        authorizeApiHandler.callbackSingleAuthDenied("auth deny");
                        return;
                    }
                }
                AuthorizeApiHandler.this.mPermissionService.getAuthorizeEventManager().reportAppPermissionSystemAuthDeny(permissionId);
                AuthorizeApiHandler authorizeApiHandler2 = AuthorizeApiHandler.this;
                if (authorizeApiHandler2.mIsMultiAuth) {
                    authorizeApiHandler2.callbackBatchedAuthFail();
                } else {
                    authorizeApiHandler2.callbackSingleAuthDenied("system auth deny");
                }
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public void onGranted(AppPermissionResult appPermissionResult) {
                int permissionId;
                String str;
                List<AppPermissionResult.ResultEntity> list = appPermissionResult.authResult;
                SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
                for (AppPermissionResult.ResultEntity resultEntity : list) {
                    if (resultEntity.isGranted()) {
                        str = "ok";
                    } else if (!resultEntity.appAuthResult.isGranted) {
                        str = "auth deny";
                    } else {
                        str = "system auth deny";
                    }
                    String permissionScope = resultEntity.permission.getPermissionScope();
                    if (permissionScope == null) {
                        permissionScope = "";
                    }
                    sandboxJsonObject.put(permissionScope, str);
                }
                if (AuthorizeApiHandler.this.mIsMultiAuth) {
                    permissionId = -1;
                } else {
                    permissionId = list.get(0).permission.getPermissionId();
                }
                AuthorizeApiHandler.this.mPermissionService.getAuthorizeEventManager().reportAppPermissionSuccess(permissionId);
                AuthorizeApiHandler authorizeApiHandler = AuthorizeApiHandler.this;
                AbsAuthorizeApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsAuthorizeApiHandler.CallbackParamBuilder.create();
                callbackParamBuilderCreate.data(sandboxJsonObject.toJson());
                authorizeApiHandler.callbackOk(callbackParamBuilderCreate.build());
            }
        }, PrivacyTokenUtil.INSTANCE.getPermitToken("pe.a_c.engine"));
    }
}
