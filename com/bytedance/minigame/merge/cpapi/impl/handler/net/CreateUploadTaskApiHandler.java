package com.bytedance.minigame.merge.cpapi.impl.handler.net;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.request.contextservice.CpUploadService;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.bdp.appbase.service.protocol.permission.entity.UrlPermissionError;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.service.protocol.permission.PermissionService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsCreateUploadTaskApiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.base.path.MglPathUtil;
import com.minigame.merge.miniapp.pkg.PkgSources;
import java.io.File;
import kotlin.jvm.internal.ALambdaS519S0200000_47;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class CreateUploadTaskApiHandler extends AbsCreateUploadTaskApiHandler {
    public final String TAG;

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[UrlPermissionError.values().length];
            try {
                iArr[UrlPermissionError.INVALID_DOMAIN.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.cp.im.ha.ne.CreateUploadTaskApiHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[UrlPermissionError.INVALID_URL.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.mi.me.cp.im.ha.ne.CreateUploadTaskApiHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[UrlPermissionError.PROTOCOL_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.b.mi.me.cp.im.ha.ne.CreateUploadTaskApiHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final String getApiOnUploadTaskStateChange() {
        if (TextUtils.equals(getApiName(), "createInnerUploadTask")) {
            return "onInnerUploadTaskStateChange";
        }
        return "onUploadTaskStateChange";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreateUploadTaskApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.TAG = "CreateUploadTaskApiHandler";
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsCreateUploadTaskApiHandler
    public ApiCallbackData handleApi(AbsCreateUploadTaskApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        boolean zEquals = TextUtils.equals(getApiName(), "createInnerUploadTask");
        String str = paramParser.url;
        Intrinsics.checkNotNullExpressionValue(str, "paramParser.url");
        String str2 = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isSC: ");
        sb.append(getContext().getAppInfo().isSCGame());
        BdpLogger.d(str2, "isInner:", Boolean.valueOf(zEquals), "url:", paramParser.url, "header:", paramParser.header, StringBuilderCache.release(sb));
        PermissionService permissionService = (PermissionService) getContext().getService(PermissionService.class);
        BdpAppContext context = getContext();
        String str3 = paramParser.url;
        Intrinsics.checkNotNullExpressionValue(str3, "paramParser.url");
        permissionService.checkUnsafeParams(context, str3, paramParser.formData, paramParser.header);
        byte[] bArrSyncLoadPkgFileDao = null;
        if (!zEquals && !getContext().getAppInfo().isSCGame()) {
            PermissionService permissionService2 = (PermissionService) getContext().getService(PermissionService.class);
            String str4 = paramParser.url;
            Intrinsics.checkNotNullExpressionValue(str4, "paramParser.url");
            ExtendOperateResult<UrlPermissionError> extendOperateResultCheckUrlPermission = permissionService2.checkUrlPermission("upload", str4);
            if (!extendOperateResultCheckUrlPermission.isSuccess()) {
                UrlPermissionError urlPermissionError = (UrlPermissionError) extendOperateResultCheckUrlPermission.getFailType();
                if (urlPermissionError != null) {
                    int i = WhenMappings.$EnumSwitchMapping$0[urlPermissionError.ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3) {
                                ApiCallbackData apiCallbackDataBuildInvalidProtocol = buildInvalidProtocol(paramParser.url, extendOperateResultCheckUrlPermission.getErrMsg());
                                Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildInvalidProtocol, "buildInvalidProtocol(par…issionCheckResult.errMsg)");
                                return apiCallbackDataBuildInvalidProtocol;
                            }
                        } else {
                            ApiCallbackData apiCallbackDataBuildInvalidUrl = buildInvalidUrl(paramParser.url);
                            Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildInvalidUrl, "buildInvalidUrl(paramParser.url)");
                            return apiCallbackDataBuildInvalidUrl;
                        }
                    } else {
                        ApiCallbackData apiCallbackDataBuildInvalidDomain = buildInvalidDomain(paramParser.url);
                        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildInvalidDomain, "buildInvalidDomain(paramParser.url)");
                        return apiCallbackDataBuildInvalidDomain;
                    }
                }
                return AbsApiHandler.buildUnknownError$default(this, getApiName(), null, 2, null);
            }
        }
        String str5 = paramParser.filePath;
        Intrinsics.checkNotNullExpressionValue(str5, "paramParser.filePath");
        if (!MglPathUtil.LIZIZ(str5)) {
            buildPermissionDenied(str5);
        }
        PathService pathService = (PathService) getContext().getService(PathService.class);
        if (!pathService.isReadable(str5)) {
            ApiCallbackData apiCallbackDataBuildPermissionDenied = buildPermissionDenied(str5);
            Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildPermissionDenied, "buildPermissionDenied(filePath)");
            return apiCallbackDataBuildPermissionDenied;
        }
        if (pathService.isDirCodeRootPath(str5)) {
            pathService.syncExtractFile(str5);
        }
        if (!new File(pathService.toRealPath(str5)).exists()) {
            Boolean bool = paramParser.useDouyinCloud;
            Intrinsics.checkNotNullExpressionValue(bool, "paramParser.useDouyinCloud");
            if (bool.booleanValue()) {
                PkgSources pkgSources = (PkgSources) getContext().getService(PkgSources.class);
                ((PkgSources) getContext().getService(PkgSources.class)).syncLoadPkgFileDao(str5);
                if (pkgSources.syncFindFile(str5) == null) {
                    ApiCallbackData apiCallbackDataBuildNoFileExist = buildNoFileExist(str5);
                    Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildNoFileExist, "buildNoFileExist(filePath)");
                    return apiCallbackDataBuildNoFileExist;
                }
                bArrSyncLoadPkgFileDao = pkgSources.syncLoadPkgFileDao(str5);
                if (bArrSyncLoadPkgFileDao == null) {
                    ApiCallbackData apiCallbackDataBuildNoFileExist2 = buildNoFileExist(str5);
                    Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildNoFileExist2, "buildNoFileExist(filePath)");
                    return apiCallbackDataBuildNoFileExist2;
                }
            } else {
                ApiCallbackData apiCallbackDataBuildNoFileExist3 = buildNoFileExist(str5);
                Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildNoFileExist3, "buildNoFileExist(filePath)");
                return apiCallbackDataBuildNoFileExist3;
            }
        }
        CpUploadService cpUploadService = (CpUploadService) getContext().getService(CpUploadService.class);
        String str6 = paramParser.method;
        Boolean bool2 = paramParser.useDouyinCloud;
        JSONObject jSONObject = paramParser.header;
        JSONObject jSONObject2 = paramParser.formData;
        String str7 = paramParser.name;
        Intrinsics.checkNotNullExpressionValue(str7, "paramParser.name");
        String str8 = paramParser.filePath;
        Intrinsics.checkNotNullExpressionValue(str8, "paramParser.filePath");
        Boolean bool3 = paramParser.useCloud;
        Intrinsics.checkNotNullExpressionValue(bool3, "paramParser.useCloud");
        boolean zBooleanValue = bool3.booleanValue();
        Boolean bool4 = paramParser.appendHostCookie;
        Intrinsics.checkNotNullExpressionValue(bool4, "paramParser.appendHostCookie");
        Long l = paramParser.timeout;
        Intrinsics.checkNotNullExpressionValue(l, "paramParser.timeout");
        int iUploadFile = cpUploadService.uploadFile(new CpUploadService.UploadTask(str, str6, bool2, bArrSyncLoadPkgFileDao, jSONObject, jSONObject2, str7, str8, null, new CpUploadService.UploadTask.ExtraParams(zBooleanValue, bool4.booleanValue(), !zEquals, l.longValue(), paramParser.uploadVideoTimeout), new ALambdaS519S0200000_47(this, apiInvokeInfo, 19), new ALambdaS519S0200000_47(apiInvokeInfo, this, 20)));
        BdpLogger.i(this.TAG, "startUpload", Integer.valueOf(iUploadFile));
        AbsCreateUploadTaskApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsCreateUploadTaskApiHandler.CallbackParamBuilder.create();
        callbackParamBuilderCreate.uploadTaskId(Integer.valueOf(iUploadFile));
        return buildOkResult(callbackParamBuilderCreate.build());
    }
}
