package com.bytedance.minigame.merge.cpapi.impl.handler.info;

import android.text.TextUtils;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.service.protocol.app.SandboxAppService;
import com.bytedance.bdp.bdpbase.ipc.IpcException;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.ipc.HostProcessHelper;
import com.bytedance.minigame.merge.appbase.service.protocol.permission.PermissionService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsGetAppInfoSyncApiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.business.aweme.AwemeMainIpcProvider;
import com.minigame.merge.miniapp.pkg.PkgSources;
import java.util.Collection;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* loaded from: classes4.dex */
public final class GetAppInfoSyncApiHandler extends AbsGetAppInfoSyncApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetAppInfoSyncApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsGetAppInfoSyncApiHandler
    public ApiCallbackData handleApi(AbsGetAppInfoSyncApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        String platformSession;
        JSONArray jSONArray;
        JSONArray jSONArray2;
        JSONArray jSONArray3;
        boolean z;
        boolean z2;
        String strTrailBlock;
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        SandboxAppService sandboxAppService = (SandboxAppService) getContext().getService(SandboxAppService.class);
        String appId = sandboxAppService.getAppId();
        if (appId == null) {
            ApiCallbackData apiCallbackDataBuildNoValidAppInfo = buildNoValidAppInfo();
            Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildNoValidAppInfo, "buildNoValidAppInfo()");
            return apiCallbackDataBuildNoValidAppInfo;
        }
        Boolean bool = paramParser.needSession;
        Intrinsics.checkNotNullExpressionValue(bool, "paramParser.needSession");
        boolean zBooleanValue = bool.booleanValue();
        String entryPath = null;
        if (zBooleanValue) {
            platformSession = sandboxAppService.getPlatformSession();
        } else {
            platformSession = null;
        }
        MetaInfo metaInfo = getContext().getAppInfo().getMetaInfo();
        AbsGetAppInfoSyncApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsGetAppInfoSyncApiHandler.CallbackParamBuilder.create();
        callbackParamBuilderCreate.schema(sandboxAppService.getSchema());
        callbackParamBuilderCreate.appId(appId);
        callbackParamBuilderCreate.icon(sandboxAppService.getIcon());
        callbackParamBuilderCreate.mpName(sandboxAppService.getAppName());
        callbackParamBuilderCreate.session(platformSession);
        Set<String> apiWhiteList = sandboxAppService.getApiWhiteList();
        if (apiWhiteList != null) {
            jSONArray = new JSONArray((Collection) apiWhiteList);
        } else {
            jSONArray = null;
        }
        callbackParamBuilderCreate.whiteList(jSONArray);
        Set<String> apiBlockList = sandboxAppService.getApiBlockList();
        if (apiBlockList != null) {
            jSONArray2 = new JSONArray((Collection) apiBlockList);
        } else {
            jSONArray2 = null;
        }
        callbackParamBuilderCreate.blackList(jSONArray2);
        if (metaInfo != null && (strTrailBlock = metaInfo.trailBlock()) != null) {
            if (TextUtils.isEmpty(strTrailBlock)) {
                jSONArray3 = new JSONArray();
            } else {
                jSONArray3 = new JSONArray(strTrailBlock);
            }
        } else {
            jSONArray3 = null;
        }
        callbackParamBuilderCreate.trialBlockList(jSONArray3);
        boolean teenModeSync = false;
        if (metaInfo != null && metaInfo.isTrial) {
            z = true;
        } else {
            z = false;
        }
        callbackParamBuilderCreate.isTrial(Boolean.valueOf(z));
        if (metaInfo != null && metaInfo.isTrialAvailable) {
            z2 = true;
        } else {
            z2 = false;
        }
        callbackParamBuilderCreate.isTrialAvailable(Boolean.valueOf(z2));
        callbackParamBuilderCreate.pkgType(Integer.valueOf(sandboxAppService.getPkgType()));
        callbackParamBuilderCreate.mpVersion(sandboxAppService.getAppVersion());
        callbackParamBuilderCreate.techType(Integer.valueOf(sandboxAppService.getAppTechType()));
        AppConfig appConfigCache = ((PkgSources) getContext().getService(PkgSources.class)).getAppConfigCache();
        if (appConfigCache != null) {
            entryPath = appConfigCache.getEntryPath();
        }
        callbackParamBuilderCreate.defaultStartPage(entryPath);
        callbackParamBuilderCreate.isInner(Boolean.valueOf(getContext().getAppInfo().isInnerApp()));
        if (((PermissionService) getContext().getService(PermissionService.class)).enableTeenMode()) {
            try {
                teenModeSync = ((AwemeMainIpcProvider) HostProcessHelper.getProvider(AwemeMainIpcProvider.class)).getTeenModeSync();
            } catch (IpcException e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.cp.im.ha.inf7.get87", "hapi", "com/bytedance/bdp/bdpbase/ipc/IpcException", ProfileManager.VERSION);
                Object[] objArr = new Object[2];
                objArr[teenModeSync ? 1 : 0] = "getTeenModeInfo ipc fail";
                objArr[1] = e;
                BdpLogger.e("GetAppInfoSyncApiHandler", objArr);
            }
            callbackParamBuilderCreate.isTeenMode(Boolean.valueOf(teenModeSync));
            return buildOkResult(callbackParamBuilderCreate.build());
        }
        return buildOkResult(callbackParamBuilderCreate.build());
    }
}
