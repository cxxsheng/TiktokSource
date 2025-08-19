package com.bytedance.minigame.merge.cpapi.impl.handler.file.filesystem;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.bdpbase.util.StackUtil;
import com.bytedance.bdp.cpapi.impl.helper.ArrayBufferUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.service.protocol.file.FileService;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.ReadFileEntity;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.ResultType;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsReadFileApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.file.FileApiUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class ApiReadFileHandler extends AbsReadFileApiHandler {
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
                CatcherTrace.reportThrowable(e, "c.b.mi.me.cp.im.ha.fil.fil20.ApiReadFileHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.READ_PERMISSION_DENIED.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.mi.me.cp.im.ha.fil.fil20.ApiReadFileHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.NO_SUCH_FILE.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.b.mi.me.cp.im.ha.fil.fil20.ApiReadFileHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.NOT_FILE.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.b.mi.me.cp.im.ha.fil.fil20.ApiReadFileHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.FAIL.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
                CatcherTrace.reportThrowable(e5, "c.b.mi.me.cp.im.ha.fil.fil20.ApiReadFileHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApiReadFileHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    private final ApiCallbackData buildResponse(String str, ReadFileEntity.Result result) {
        Object data = result.getData();
        if (data instanceof String) {
            AbsReadFileApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsReadFileApiHandler.CallbackParamBuilder.create();
            callbackParamBuilderCreate.data((String) data);
            return buildOkResult(callbackParamBuilderCreate.build());
        }
        if (data instanceof byte[]) {
            AbsReadFileApiHandler.CallbackParamBuilder callbackParamBuilderCreate2 = AbsReadFileApiHandler.CallbackParamBuilder.create();
            callbackParamBuilderCreate2.__nativeBuffers__(ArrayBufferUtil.fillDataInArrayBuffer((byte[]) data));
            return buildOkResult(callbackParamBuilderCreate2.build());
        }
        throw new RuntimeException("unsupported result data type");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsReadFileApiHandler
    public ApiCallbackData handleApi(AbsReadFileApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        ApiCallbackData apiCallbackDataBuildInternalError;
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        String str = paramParser.filePath;
        Intrinsics.checkNotNullExpressionValue(str, "paramParser.filePath");
        FileService fileService = (FileService) getContext().getService(FileService.class);
        String str2 = paramParser.encoding;
        if (str2 == null) {
            str2 = "";
        }
        ReadFileEntity.Result file = fileService.readFile(new ReadFileEntity.Request(str, str2));
        int i = WhenMappings.$EnumSwitchMapping$0[file.type.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            ApiCallbackData apiCallbackDataBuildReadPermissionDenied = buildReadPermissionDenied(getApiName(), FileApiUtil.INSTANCE.appendBlankIfStringNotEmpty(paramParser.filePath));
                            Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildReadPermissionDenied, "{\n                buildR….filePath))\n            }");
                            return apiCallbackDataBuildReadPermissionDenied;
                        }
                        Throwable throwable = file.getThrowable();
                        if (throwable != null && (apiCallbackDataBuildInternalError = buildInternalError(StackUtil.getStackInfoFromThrowable(throwable, 1, 5))) != null) {
                            return apiCallbackDataBuildInternalError;
                        }
                        return buildInternalError("operation fail");
                    }
                    ApiCallbackData apiCallbackDataBuildInvalidPathType = buildInvalidPathType(getApiName(), FileApiUtil.INSTANCE.appendBlankIfStringNotEmpty(paramParser.filePath));
                    Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildInvalidPathType, "{\n                buildI….filePath))\n            }");
                    return apiCallbackDataBuildInvalidPathType;
                }
                ApiCallbackData apiCallbackDataBuildNoSuchFile = buildNoSuchFile(getApiName(), FileApiUtil.INSTANCE.appendBlankIfStringNotEmpty(paramParser.filePath));
                Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildNoSuchFile, "{\n                buildN….filePath))\n            }");
                return apiCallbackDataBuildNoSuchFile;
            }
            ApiCallbackData apiCallbackDataBuildReadPermissionDenied2 = buildReadPermissionDenied(getApiName(), FileApiUtil.INSTANCE.appendBlankIfStringNotEmpty(paramParser.filePath));
            Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildReadPermissionDenied2, "{\n                buildR….filePath))\n            }");
            return apiCallbackDataBuildReadPermissionDenied2;
        }
        return buildResponse(str, file);
    }
}
