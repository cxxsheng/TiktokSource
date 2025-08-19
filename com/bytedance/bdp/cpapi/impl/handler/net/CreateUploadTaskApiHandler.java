package com.bytedance.bdp.cpapi.impl.handler.net;

import X.C1C5R;
import X.C1C5S;
import X.C1C5T;
import X.C1C7J;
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
import com.bytedance.bdp.appbase.request.contextservice.CpUploadService;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.bdp.appbase.service.protocol.permission.PermissionService;
import com.bytedance.bdp.appbase.service.protocol.permission.entity.UrlPermissionError;
import java.io.File;
import kotlin.jvm.internal.ALambdaS519S0200000_47;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class CreateUploadTaskApiHandler extends C1C5S {
    public final String LIZIZ;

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
        this.LIZIZ = "CreateUploadTaskApiHandler";
    }

    @Override // X.C1C5S
    public final ApiCallbackData LIZ(C1C5R paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        boolean zEquals = TextUtils.equals(getApiName(), "createInnerUploadTask");
        String str = paramParser.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(str, "paramParser.url");
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d(this.LIZIZ, "isInner:", Boolean.valueOf(zEquals), "url:", paramParser.LIZIZ, "header:", paramParser.LJFF);
        }
        PermissionService permissionService = (PermissionService) this.LIZ.getService(PermissionService.class);
        BdpAppContext context = this.LIZ;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        String str2 = paramParser.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(str2, "paramParser.url");
        permissionService.checkUnsafeParams(context, str2, paramParser.LJI, paramParser.LJFF);
        if (!zEquals) {
            PermissionService permissionService2 = (PermissionService) this.LIZ.getService(PermissionService.class);
            String str3 = paramParser.LIZIZ;
            Intrinsics.checkNotNullExpressionValue(str3, "paramParser.url");
            ExtendOperateResult<UrlPermissionError> extendOperateResultCheckUrlPermission = permissionService2.checkUrlPermission("upload", str3, paramParser.LJIIJ);
            if (!extendOperateResultCheckUrlPermission.isSuccess()) {
                UrlPermissionError urlPermissionError = (UrlPermissionError) extendOperateResultCheckUrlPermission.getFailType();
                if (urlPermissionError != null) {
                    int i = C1C7J.LIZ[urlPermissionError.ordinal()];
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
        String str4 = paramParser.LIZLLL;
        Intrinsics.checkNotNullExpressionValue(str4, "paramParser.filePath");
        PathService pathService = (PathService) this.LIZ.getService(PathService.class);
        if (!pathService.isReadable(str4)) {
            ApiCallbackData apiCallbackDataBuild4 = ApiCallbackData.Builder.createFail(getApiName(), String.format("file path permission denied, open \"%s\"", str4), 21105, 6, "D").build();
            Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild4, "buildPermissionDenied(filePath)");
            return apiCallbackDataBuild4;
        }
        if (pathService.isDirCodeRootPath(str4)) {
            pathService.syncExtractFile(str4);
        }
        if (!new File(pathService.toRealPath(str4)).exists()) {
            ApiCallbackData apiCallbackDataBuild5 = ApiCallbackData.Builder.createFail(getApiName(), String.format("no file exist, filePath == \"%s\"", str4), 21101, 2, "D").build();
            Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuild5, "buildNoFileExist(filePath)");
            return apiCallbackDataBuild5;
        }
        CpUploadService cpUploadService = (CpUploadService) this.LIZ.getService(CpUploadService.class);
        String str5 = paramParser.LIZJ;
        JSONObject jSONObject = paramParser.LJFF;
        JSONObject jSONObject2 = paramParser.LJI;
        String str6 = paramParser.LJ;
        Intrinsics.checkNotNullExpressionValue(str6, "paramParser.name");
        String str7 = paramParser.LIZLLL;
        Intrinsics.checkNotNullExpressionValue(str7, "paramParser.filePath");
        String str8 = paramParser.LJIIJ;
        Boolean bool = paramParser.LJII;
        Intrinsics.checkNotNullExpressionValue(bool, "paramParser.useCloud");
        boolean zBooleanValue = bool.booleanValue();
        Boolean bool2 = paramParser.LJIIIIZZ;
        Intrinsics.checkNotNullExpressionValue(bool2, "paramParser.appendHostCookie");
        Long l = paramParser.LJIIIZ;
        Intrinsics.checkNotNullExpressionValue(l, "paramParser.timeout");
        int iUploadFile = cpUploadService.uploadFile(new CpUploadService.UploadTask(str, str5, null, null, jSONObject, jSONObject2, str6, str7, str8, new CpUploadService.UploadTask.ExtraParams(zBooleanValue, bool2.booleanValue(), !zEquals, l.longValue()), new ALambdaS519S0200000_47(this, apiInvokeInfo, 9), new ALambdaS519S0200000_47(apiInvokeInfo, this, 10)));
        BdpLogger.i(this.LIZIZ, "startUpload", Integer.valueOf(iUploadFile));
        C1C5T c1c5t = new C1C5T();
        c1c5t.LIZ.put("uploadTaskId", Integer.valueOf(iUploadFile));
        return buildOkResult(c1c5t.LIZ);
    }
}
