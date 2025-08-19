package com.bytedance.minigame.merge.cpapi.impl.handler.innerability;

import X.C472780IZd;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionRequest;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionResult;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AuthorizeError;
import com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniGamePermissions;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeEventManager;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.service.protocol.inner.InnerService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsGetGeneralInfoApiHandler;
import com.coremedia.iso.boxes.UserBox;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class GetGeneralInfoApiHandler extends AbsGetGeneralInfoApiHandler {
    public static final Companion Companion = new Companion();
    public static final List<String> DEFAULT_PRIVATE_FIELDS = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"iid", "mac_address", "app_name", UserBox.TYPE, "openudid", "aliyun_uuid", "oaid"});

    public static final class Companion {
    }

    private final JSONObject getGeneralInfo() throws JSONException {
        JSONObject netCommonParams = ((InnerService) getContext().getService(InnerService.class)).getNetCommonParams();
        if (netCommonParams == null) {
            return null;
        }
        netCommonParams.put("tma_jssdk_version", ((JsRuntimeService) getContext().getService(JsRuntimeService.class)).getBaseBundleVerString());
        return netCommonParams;
    }

    private final void requestAuthAndCallback(final JSONObject jSONObject) {
        AuthorizeManager authorizeManager = ((AuthorizationService) getContext().getService(AuthorizationService.class)).getAuthorizeManager();
        AppPermissionRequest.RequestExtra.Builder builder = new AppPermissionRequest.RequestExtra.Builder();
        builder.setApiName("getGeneralInfo");
        AppPermissionRequest.RequestExtra requestExtraBuild = builder.build();
        BdpPermission bdpPermission = MiniGamePermissions.GENERAL_INFO;
        AppPermissionRequest appPermissionRequest = new AppPermissionRequest(CollectionsKt__CollectionsJVMKt.listOf(bdpPermission), requestExtraBuild);
        final AuthorizeEventManager authorizeEventManager = ((AuthorizationService) getContext().getService(AuthorizationService.class)).getAuthorizeEventManager();
        final boolean zHasRequestedBefore = authorizeManager.hasRequestedBefore(bdpPermission);
        authorizeManager.requestBdpAppPermission(appPermissionRequest, new AppAuthorizeCallback() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.innerability.GetGeneralInfoApiHandler.requestAuthAndCallback.1
            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public void onDenied(AppPermissionResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                GetGeneralInfoApiHandler.this.callbackExceptPrivateData(jSONObject);
                if (!zHasRequestedBefore) {
                    authorizeEventManager.reportAppPermissionAuthDeny(MiniGamePermissions.GENERAL_INFO.getPermissionId());
                }
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public void onFail(ExtendDataFetchResult<AppPermissionResult, AuthorizeError> result) {
                Intrinsics.checkNotNullParameter(result, "result");
                GetGeneralInfoApiHandler.this.callbackExceptPrivateData(jSONObject);
                if (!zHasRequestedBefore) {
                    authorizeEventManager.reportAppPermissionAuthDeny(MiniGamePermissions.GENERAL_INFO.getPermissionId());
                }
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public void onGranted(AppPermissionResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                GetGeneralInfoApiHandler getGeneralInfoApiHandler = GetGeneralInfoApiHandler.this;
                AbsGetGeneralInfoApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsGetGeneralInfoApiHandler.CallbackParamBuilder.create();
                callbackParamBuilderCreate.info(jSONObject);
                getGeneralInfoApiHandler.callbackOk(callbackParamBuilderCreate.build());
                if (!zHasRequestedBefore) {
                    authorizeEventManager.reportAppPermissionSuccess(MiniGamePermissions.GENERAL_INFO.getPermissionId());
                }
            }
        });
    }

    public final void callbackExceptPrivateData(JSONObject jSONObject) {
        JSONObject jSONObjectLIZLLL = C472780IZd.LIZLLL(GameSettings.MGL_GENERAL_INFO_SETTINGS.toString());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("generalInfoSettings: ");
        sb.append(jSONObjectLIZLLL);
        BdpLogger.i("GetGeneralInfoApiHandler", StringBuilderCache.release(sb));
        if (jSONObjectLIZLLL != null) {
            JSONArray jSONArrayOptJSONArray = jSONObjectLIZLLL.optJSONArray("private_fields");
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    jSONObject.remove(jSONArrayOptJSONArray.optString(i));
                }
            }
        } else {
            Iterator<String> it = DEFAULT_PRIVATE_FIELDS.iterator();
            while (it.hasNext()) {
                jSONObject.remove(it.next());
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("callbackExceptPrivateData: ");
        sb2.append(jSONObject);
        BdpLogger.i("GetGeneralInfoApiHandler", StringBuilderCache.release(sb2));
        AbsGetGeneralInfoApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsGetGeneralInfoApiHandler.CallbackParamBuilder.create();
        callbackParamBuilderCreate.info(jSONObject);
        callbackOk(callbackParamBuilderCreate.build());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetGeneralInfoApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsGetGeneralInfoApiHandler
    public void handleApi(AbsGetGeneralInfoApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) throws JSONException {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        JSONObject generalInfo = getGeneralInfo();
        if (generalInfo == null) {
            callbackFail();
            return;
        }
        if (((AuthorizationService) getContext().getService(AuthorizationService.class)).getAuthorizeManager().isAuthImmunity(MiniGamePermissions.GENERAL_INFO)) {
            AbsGetGeneralInfoApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsGetGeneralInfoApiHandler.CallbackParamBuilder.create();
            callbackParamBuilderCreate.info(generalInfo);
            callbackOk(callbackParamBuilderCreate.build());
        } else if (Intrinsics.areEqual(paramParser.needPrivateData, Boolean.TRUE)) {
            requestAuthAndCallback(generalInfo);
        } else {
            callbackExceptPrivateData(generalInfo);
        }
    }
}
