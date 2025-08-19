package com.bytedance.bdp.cpapi.impl.handler.net;

import X.C1C52;
import X.C1C53;
import X.C1C54;
import X.C1C7H;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.request.contextservice.CpDownloadService;
import com.bytedance.bdp.appbase.request.contextservice.entity.RequestHeaders;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.bdp.appbase.service.protocol.permission.PermissionService;
import com.bytedance.bdp.appbase.service.protocol.permission.entity.UrlPermissionError;
import kotlin.jvm.internal.ALambdaS484S0200000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class CreateDownloadTaskApiHandler extends C1C53 {
    public final String LIZIZ;

    public final String getApiOnDownloadTaskStateChange() {
        if (TextUtils.equals(getApiName(), "createInnerDownloadTask")) {
            return "onInnerDownloadTaskStateChange";
        }
        return "onDownloadTaskStateChange";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreateDownloadTaskApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.LIZIZ = "CreateDownloadTaskApiHandler";
    }

    @Override // X.C1C53
    public final ApiCallbackData LIZ(C1C52 paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        String str = paramParser.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(str, "paramParser.url");
        boolean zEquals = TextUtils.equals(getApiName(), "createInnerDownloadTask");
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d(this.LIZIZ, "isInner:", Boolean.valueOf(zEquals), "url:", str, "header:", paramParser.LIZJ);
        }
        PermissionService permissionService = (PermissionService) this.LIZ.getService(PermissionService.class);
        BdpAppContext context = this.LIZ;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        String str2 = paramParser.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(str2, "paramParser.url");
        permissionService.checkUnsafeParams(context, str2, null, paramParser.LIZJ);
        if (!zEquals) {
            ExtendOperateResult<UrlPermissionError> extendOperateResultCheckUrlPermission = ((PermissionService) this.LIZ.getService(PermissionService.class)).checkUrlPermission("download", str, null);
            if (!extendOperateResultCheckUrlPermission.isSuccess()) {
                UrlPermissionError urlPermissionError = (UrlPermissionError) extendOperateResultCheckUrlPermission.getFailType();
                if (urlPermissionError != null) {
                    int i = C1C7H.LIZ[urlPermissionError.ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3) {
                                ApiCallbackData apiCallbackDataBuild = ApiCallbackData.Builder.createFail(getApiName(), String.format("url use invalid protocol, url == %s, url support protocol is %s", paramParser.LIZIZ, extendOperateResultCheckUrlPermission.getErrMsg()), 21100, 99, "D").build();
                                Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild, "buildInvalidProtocol(par…issionCheckResult.errMsg)");
                                return apiCallbackDataBuild;
                            }
                        } else {
                            ApiCallbackData apiCallbackDataBuild2 = ApiCallbackData.Builder.createFail(getApiName(), String.format("url is invalid, url == %s", paramParser.LIZIZ), 21100, 99, "D").build();
                            Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild2, "buildInvalidUrl(paramParser.url)");
                            return apiCallbackDataBuild2;
                        }
                    } else {
                        ApiCallbackData apiCallbackDataBuild3 = ApiCallbackData.Builder.createFail(getApiName(), String.format("url not in domain list, url == %s", paramParser.LIZIZ), 21100, 1, "D").build();
                        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild3, "buildInvalidDomain(paramParser.url)");
                        return apiCallbackDataBuild3;
                    }
                }
                return AbsApiHandler.buildUnknownError$default(this, getApiName(), null, 2, null);
            }
        }
        String str3 = paramParser.LIZLLL;
        if (str3 != null && !TextUtils.isEmpty(str3) && !TextUtils.equals(str3, "null") && !TextUtils.equals(str3, "undefined")) {
            PathService pathService = (PathService) this.LIZ.getService(PathService.class);
            if (!pathService.isWritable(str3)) {
                ApiCallbackData apiCallbackDataBuild4 = ApiCallbackData.Builder.createFail(getApiName(), String.format("file path permission denied, open \"%s\"", str3), 21104, 3, "D").build();
                Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild4, "buildPermissionDenied(filePath)");
                return apiCallbackDataBuild4;
            }
            if (!pathService.isParentDirExists(str3)) {
                ApiCallbackData apiCallbackDataBuild5 = ApiCallbackData.Builder.createFail(getApiName(), String.format("no such file or directory, \"%s\"", str3), 21101, 2, "D").build();
                Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild5, "buildNoDirectory(filePath)");
                return apiCallbackDataBuild5;
            }
        }
        CpDownloadService cpDownloadService = (CpDownloadService) this.LIZ.getService(CpDownloadService.class);
        Boolean bool = paramParser.LJ;
        Intrinsics.checkNotNullExpressionValue(bool, "paramParser.useCloud");
        boolean zBooleanValue = bool.booleanValue();
        Boolean bool2 = paramParser.LJFF;
        Intrinsics.checkNotNullExpressionValue(bool2, "paramParser.appendHostCookie");
        boolean zBooleanValue2 = bool2.booleanValue();
        String str4 = paramParser.LJII;
        Long l = paramParser.LJI;
        Intrinsics.checkNotNullExpressionValue(l, "paramParser.timeout");
        int iAsyncDownload = cpDownloadService.asyncDownload(new CpDownloadService.DownloadTask(str, new RequestHeaders(paramParser.LIZJ), !zEquals, zBooleanValue, zBooleanValue2, str3, str4, l.longValue(), Boolean.FALSE, new ALambdaS484S0200000_11(apiInvokeInfo, this, 5), new ALambdaS484S0200000_11(apiInvokeInfo, this, 6), null, false));
        C1C54 c1c54 = new C1C54();
        c1c54.LIZ.put("downloadTaskId", Integer.valueOf(iAsyncDownload));
        return buildOkResult(c1c54.LIZ);
    }
}
