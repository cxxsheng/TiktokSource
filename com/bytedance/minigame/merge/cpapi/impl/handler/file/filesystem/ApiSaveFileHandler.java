package com.bytedance.minigame.merge.cpapi.impl.handler.file.filesystem;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.service.protocol.file.FileService;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.ResultType;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.SaveFileEntity;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsSaveFileApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.file.FileApiUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class ApiSaveFileHandler extends AbsSaveFileApiHandler {

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ResultType.values().length];
            try {
                iArr[ResultType.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.cp.im.ha.fil.fil20.ApiSaveFileHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.READ_PERMISSION_DENIED.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.mi.me.cp.im.ha.fil.fil20.ApiSaveFileHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.WRITE_PERMISSION_DENIED.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.b.mi.me.cp.im.ha.fil.fil20.ApiSaveFileHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.NO_SUCH_FILE.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.b.mi.me.cp.im.ha.fil.fil20.ApiSaveFileHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.NOT_FILE.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
                CatcherTrace.reportThrowable(e5, "c.b.mi.me.cp.im.ha.fil.fil20.ApiSaveFileHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.PARENT_FILE_NOT_EXIST.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
                CatcherTrace.reportThrowable(e6, "c.b.mi.me.cp.im.ha.fil.fil20.ApiSaveFileHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.OVER_SIZE.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
                CatcherTrace.reportThrowable(e7, "c.b.mi.me.cp.im.ha.fil.fil20.ApiSaveFileHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.FAIL.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
                CatcherTrace.reportThrowable(e8, "c.b.mi.me.cp.im.ha.fil.fil20.ApiSaveFileHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final SandboxJsonObject buildResponseData(String str) {
        AbsSaveFileApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsSaveFileApiHandler.CallbackParamBuilder.create();
        callbackParamBuilderCreate.savedFilePath(str);
        SandboxJsonObject sandboxJsonObjectBuild = callbackParamBuilderCreate.build();
        Intrinsics.checkNotNullExpressionValue(sandboxJsonObjectBuild, "create().savedFilePath(saveFilePath).build()");
        return sandboxJsonObjectBuild;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApiSaveFileHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsSaveFileApiHandler
    public ApiCallbackData handleApi(AbsSaveFileApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        String str = paramParser.tempFilePath;
        Intrinsics.checkNotNullExpressionValue(str, "paramParser.tempFilePath");
        FileService fileService = (FileService) getContext().getService(FileService.class);
        String str2 = paramParser.filePath;
        if (str2 == null) {
            str2 = "";
        }
        SaveFileEntity.Result resultSaveFile = fileService.saveFile(new SaveFileEntity.Request(str2, str));
        switch (WhenMappings.$EnumSwitchMapping$0[resultSaveFile.type.ordinal()]) {
            case 1:
                return buildOkResult(buildResponseData(resultSaveFile.getSavedFilePath()));
            case 2:
                ApiCallbackData apiCallbackDataBuildPermissionDenied = buildPermissionDenied(getApiName(), FileApiUtil.INSTANCE.appendBlankIfStringNotEmpty(str));
                Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildPermissionDenied, "{\n                buildP…pFilePath))\n            }");
                return apiCallbackDataBuildPermissionDenied;
            case 3:
                ApiCallbackData apiCallbackDataBuildPermissionDenied2 = buildPermissionDenied(getApiName(), FileApiUtil.INSTANCE.appendBlankIfStringNotEmpty(paramParser.filePath));
                Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildPermissionDenied2, "{\n                buildP….filePath))\n            }");
                return apiCallbackDataBuildPermissionDenied2;
            case 4:
                ApiCallbackData apiCallbackDataBuildNoSuchFile = buildNoSuchFile(getApiName(), FileApiUtil.INSTANCE.appendBlankIfStringNotEmpty(str));
                Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildNoSuchFile, "{\n                buildN…pFilePath))\n            }");
                return apiCallbackDataBuildNoSuchFile;
            case 5:
                ApiCallbackData apiCallbackDataBuildInvalidPathType = buildInvalidPathType(getApiName(), FileApiUtil.INSTANCE.appendBlankIfStringNotEmpty(str));
                Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildInvalidPathType, "{\n                buildI…pFilePath))\n            }");
                return apiCallbackDataBuildInvalidPathType;
            case 6:
                String apiName = getApiName();
                FileApiUtil fileApiUtil = FileApiUtil.INSTANCE;
                String errorPath = resultSaveFile.getErrorPath();
                if (errorPath == null) {
                    errorPath = paramParser.filePath;
                }
                ApiCallbackData apiCallbackDataBuildNoSuchFile2 = buildNoSuchFile(apiName, fileApiUtil.appendBlankIfStringNotEmpty(errorPath));
                Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildNoSuchFile2, "{\n                buildN….filePath))\n            }");
                return apiCallbackDataBuildNoSuchFile2;
            case 7:
                ApiCallbackData apiCallbackDataBuildOverSize = buildOverSize();
                Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildOverSize, "{\n                buildOverSize()\n            }");
                return apiCallbackDataBuildOverSize;
            case 8:
                return buildInternalError("operation fail");
            default:
                ApiCallbackData apiCallbackDataBuildPermissionDenied3 = buildPermissionDenied(getApiName(), FileApiUtil.INSTANCE.appendBlankIfStringNotEmpty(str));
                Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildPermissionDenied3, "buildPermissionDenied(ap…ngNotEmpty(tempFilePath))");
                return apiCallbackDataBuildPermissionDenied3;
        }
    }
}
