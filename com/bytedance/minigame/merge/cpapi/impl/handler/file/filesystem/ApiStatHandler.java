package com.bytedance.minigame.merge.cpapi.impl.handler.file.filesystem;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.bdpbase.util.StackUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.service.protocol.file.FileService;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.ResultType;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.StatFileEntity;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsStatApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.file.FileApiUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class ApiStatHandler extends AbsStatApiHandler {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ResultType.values().length];
            try {
                iArr[ResultType.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.cp.im.ha.fil.fil20.ApiStatHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.READ_PERMISSION_DENIED.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.mi.me.cp.im.ha.fil.fil20.ApiStatHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.NO_SUCH_FILE.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.b.mi.me.cp.im.ha.fil.fil20.ApiStatHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.FAIL.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.b.mi.me.cp.im.ha.fil.fil20.ApiStatHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final SandboxJsonObject buildResponseData(StatFileEntity.Result result) {
        if (result.isSingleStat()) {
            AbsStatApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsStatApiHandler.CallbackParamBuilder.create();
            callbackParamBuilderCreate.stat(result.getStat());
            SandboxJsonObject sandboxJsonObjectBuild = callbackParamBuilderCreate.build();
            Intrinsics.checkNotNullExpressionValue(sandboxJsonObjectBuild, "{\n            CallbackPa…t.stat).build()\n        }");
            return sandboxJsonObjectBuild;
        }
        AbsStatApiHandler.CallbackParamBuilder callbackParamBuilderCreate2 = AbsStatApiHandler.CallbackParamBuilder.create();
        callbackParamBuilderCreate2.stats(result.getStats());
        SandboxJsonObject sandboxJsonObjectBuild2 = callbackParamBuilderCreate2.build();
        Intrinsics.checkNotNullExpressionValue(sandboxJsonObjectBuild2, "{\n            CallbackPa…stats).build()\n\n        }");
        return sandboxJsonObjectBuild2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApiStatHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsStatApiHandler
    public ApiCallbackData handleApi(AbsStatApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        ApiCallbackData apiCallbackDataBuildInternalError;
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        String str = paramParser.path;
        Intrinsics.checkNotNullExpressionValue(str, "paramParser.path");
        FileService fileService = (FileService) getContext().getService(FileService.class);
        Boolean bool = paramParser.recursive;
        Intrinsics.checkNotNullExpressionValue(bool, "paramParser.recursive");
        StatFileEntity.Result resultStatFile = fileService.statFile(new StatFileEntity.Request(str, bool.booleanValue()));
        int i = WhenMappings.$EnumSwitchMapping$0[resultStatFile.type.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        ApiCallbackData apiCallbackDataBuildReadPermissionDenied = buildReadPermissionDenied(getApiName(), FileApiUtil.INSTANCE.appendBlankIfStringNotEmpty(str));
                        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildReadPermissionDenied, "buildReadPermissionDenie…nkIfStringNotEmpty(path))");
                        return apiCallbackDataBuildReadPermissionDenied;
                    }
                    Throwable throwable = resultStatFile.getThrowable();
                    if (throwable != null && (apiCallbackDataBuildInternalError = buildInternalError(StackUtil.getStackInfoFromThrowable(throwable, 1, 5))) != null) {
                        return apiCallbackDataBuildInternalError;
                    }
                    return buildInternalError("operation fail");
                }
                ApiCallbackData apiCallbackDataBuildNoSuchFile = buildNoSuchFile(getApiName(), FileApiUtil.INSTANCE.appendBlankIfStringNotEmpty(str));
                Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildNoSuchFile, "buildNoSuchFile(apiName,…nkIfStringNotEmpty(path))");
                return apiCallbackDataBuildNoSuchFile;
            }
            ApiCallbackData apiCallbackDataBuildReadPermissionDenied2 = buildReadPermissionDenied(getApiName(), FileApiUtil.INSTANCE.appendBlankIfStringNotEmpty(str));
            Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildReadPermissionDenied2, "buildReadPermissionDenie…nkIfStringNotEmpty(path))");
            return apiCallbackDataBuildReadPermissionDenied2;
        }
        return buildOkResult(buildResponseData(resultStatFile));
    }
}
