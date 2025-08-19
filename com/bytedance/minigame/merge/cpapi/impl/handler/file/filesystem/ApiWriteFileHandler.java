package com.bytedance.minigame.merge.cpapi.impl.handler.file.filesystem;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.bdpbase.util.StackUtil;
import com.bytedance.bdp.cpapi.impl.helper.ArrayBufferUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.service.protocol.file.FileService;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.BaseResult;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.ResultType;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.WriteFileEntity;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsWriteFileApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.file.FileApiUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* loaded from: classes43.dex */
public final class ApiWriteFileHandler extends AbsWriteFileApiHandler {

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ResultType.values().length];
            try {
                iArr[ResultType.PARAM_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.cp.im.ha.fil.fil20.ApiWriteFileHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.mi.me.cp.im.ha.fil.fil20.ApiWriteFileHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.WRITE_PERMISSION_DENIED.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.b.mi.me.cp.im.ha.fil.fil20.ApiWriteFileHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.NO_SUCH_FILE.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.b.mi.me.cp.im.ha.fil.fil20.ApiWriteFileHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.OVER_SIZE.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
                CatcherTrace.reportThrowable(e5, "c.b.mi.me.cp.im.ha.fil.fil20.ApiWriteFileHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.FAIL.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
                CatcherTrace.reportThrowable(e6, "c.b.mi.me.cp.im.ha.fil.fil20.ApiWriteFileHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final Object parseDataParam(AbsWriteFileApiHandler.ParamParser paramParser) {
        String str = paramParser.data;
        if (str != null) {
            return str;
        }
        JSONArray jSONArray = paramParser.__nativeBuffers__;
        if (jSONArray != null) {
            return ArrayBufferUtil.getDataFromArrayBuffer(jSONArray);
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApiWriteFileHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsWriteFileApiHandler
    public ApiCallbackData handleApi(AbsWriteFileApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        ApiCallbackData apiCallbackDataBuildInternalError;
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        String str = paramParser.filePath;
        Intrinsics.checkNotNullExpressionValue(str, "paramParser.filePath");
        FileService fileService = (FileService) getContext().getService(FileService.class);
        Object dataParam = parseDataParam(paramParser);
        String str2 = paramParser.encoding;
        if (str2 == null) {
            str2 = "utf-8";
        }
        BaseResult baseResultWriteFile = fileService.writeFile(new WriteFileEntity.Request(str, dataParam, str2, false));
        switch (WhenMappings.$EnumSwitchMapping$0[baseResultWriteFile.type.ordinal()]) {
            case 1:
                ApiCallbackData apiCallbackDataBuildParamError = buildParamError("data");
                Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildParamError, "{\n                buildP…ror(\"data\")\n            }");
                return apiCallbackDataBuildParamError;
            case 2:
                return AbsSyncApiHandler.buildOkResult$default(this, null, 1, null);
            case 3:
                ApiCallbackData apiCallbackDataBuildWritePermissionDenied = buildWritePermissionDenied(getApiName(), FileApiUtil.INSTANCE.appendBlankIfStringNotEmpty(str));
                Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildWritePermissionDenied, "{\n                buildW…(filePath))\n            }");
                return apiCallbackDataBuildWritePermissionDenied;
            case 4:
                ApiCallbackData apiCallbackDataBuildNoSuchFile = buildNoSuchFile(getApiName(), FileApiUtil.INSTANCE.appendBlankIfStringNotEmpty(str));
                Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildNoSuchFile, "{\n                buildN…(filePath))\n            }");
                return apiCallbackDataBuildNoSuchFile;
            case 5:
                ApiCallbackData apiCallbackDataBuildOverSize = buildOverSize();
                Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildOverSize, "{\n                buildOverSize()\n            }");
                return apiCallbackDataBuildOverSize;
            case 6:
                Throwable throwable = baseResultWriteFile.getThrowable();
                if (throwable != null && (apiCallbackDataBuildInternalError = buildInternalError(StackUtil.getStackInfoFromThrowable(throwable, 1, 5))) != null) {
                    return apiCallbackDataBuildInternalError;
                }
                return buildInternalError("operation fail");
            default:
                ApiCallbackData apiCallbackDataBuildWritePermissionDenied2 = buildWritePermissionDenied(getApiName(), FileApiUtil.INSTANCE.appendBlankIfStringNotEmpty(str));
                Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildWritePermissionDenied2, "{\n                buildW…(filePath))\n            }");
                return apiCallbackDataBuildWritePermissionDenied2;
        }
    }
}
