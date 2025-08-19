package com.bytedance.minigame.merge.cpapi.impl.handler.file.filesystem;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.bdpbase.util.StackUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.service.protocol.file.FileService;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.BaseResult;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.CopyFileEntity;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.ResultType;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsCopyFileApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.file.FileApiUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class ApiCopyFileHandler extends AbsCopyFileApiHandler {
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
                CatcherTrace.reportThrowable(e, "c.b.mi.me.cp.im.ha.fil.fil20.ApiCopyFileHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.READ_PERMISSION_DENIED.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.mi.me.cp.im.ha.fil.fil20.ApiCopyFileHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.WRITE_PERMISSION_DENIED.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.b.mi.me.cp.im.ha.fil.fil20.ApiCopyFileHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.NO_SUCH_FILE.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.b.mi.me.cp.im.ha.fil.fil20.ApiCopyFileHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.PARENT_FILE_NOT_EXIST.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
                CatcherTrace.reportThrowable(e5, "c.b.mi.me.cp.im.ha.fil.fil20.ApiCopyFileHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.OVER_SIZE.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
                CatcherTrace.reportThrowable(e6, "c.b.mi.me.cp.im.ha.fil.fil20.ApiCopyFileHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.FAIL.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
                CatcherTrace.reportThrowable(e7, "c.b.mi.me.cp.im.ha.fil.fil20.ApiCopyFileHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.NOT_FILE.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
                CatcherTrace.reportThrowable(e8, "c.b.mi.me.cp.im.ha.fil.fil20.ApiCopyFileHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApiCopyFileHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsCopyFileApiHandler
    public ApiCallbackData handleApi(AbsCopyFileApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        ApiCallbackData apiCallbackDataBuildInternalError;
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        String str = paramParser.srcPath;
        Intrinsics.checkNotNullExpressionValue(str, "paramParser.srcPath");
        String str2 = paramParser.destPath;
        Intrinsics.checkNotNullExpressionValue(str2, "paramParser.destPath");
        BaseResult baseResultCopyFile = ((FileService) getContext().getService(FileService.class)).copyFile(new CopyFileEntity.Request(str, str2));
        switch (WhenMappings.$EnumSwitchMapping$0[baseResultCopyFile.type.ordinal()]) {
            case 1:
                return AbsSyncApiHandler.buildOkResult$default(this, null, 1, null);
            case 2:
                ApiCallbackData apiCallbackDataBuildPermissionDenied = buildPermissionDenied(getApiName(), str, FileApiUtil.INSTANCE.appendBlankIfStringNotEmpty(str2));
                Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildPermissionDenied, "{\n                buildP…(destPath))\n            }");
                return apiCallbackDataBuildPermissionDenied;
            case 3:
                ApiCallbackData apiCallbackDataBuildPermissionDenied2 = buildPermissionDenied(getApiName(), str, FileApiUtil.INSTANCE.appendBlankIfStringNotEmpty(str2));
                Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildPermissionDenied2, "{\n                buildP…         ))\n            }");
                return apiCallbackDataBuildPermissionDenied2;
            case 4:
                ApiCallbackData apiCallbackDataBuildNoSuchFile = buildNoSuchFile(getApiName(), str, FileApiUtil.INSTANCE.appendBlankIfStringNotEmpty(str2));
                Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildNoSuchFile, "{\n                buildN…         ))\n            }");
                return apiCallbackDataBuildNoSuchFile;
            case 5:
                ApiCallbackData apiCallbackDataBuildNoSuchFile2 = buildNoSuchFile(getApiName(), str, FileApiUtil.INSTANCE.appendBlankIfStringNotEmpty(str2));
                Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildNoSuchFile2, "{\n                buildN…         ))\n            }");
                return apiCallbackDataBuildNoSuchFile2;
            case 6:
                ApiCallbackData apiCallbackDataBuildOverSizeLimit = buildOverSizeLimit();
                Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildOverSizeLimit, "{\n                buildO…SizeLimit()\n            }");
                return apiCallbackDataBuildOverSizeLimit;
            case 7:
                Throwable throwable = baseResultCopyFile.getThrowable();
                if (throwable != null && (apiCallbackDataBuildInternalError = buildInternalError(StackUtil.getStackInfoFromThrowable(throwable, 1, 5))) != null) {
                    return apiCallbackDataBuildInternalError;
                }
                return buildInternalError("operation fail");
            case 8:
                ApiCallbackData apiCallbackDataBuildInvalidPathType = buildInvalidPathType(getApiName(), FileApiUtil.INSTANCE.appendBlankIfStringNotEmpty(str));
                Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildInvalidPathType, "{\n                buildI…y(srcPath))\n            }");
                return apiCallbackDataBuildInvalidPathType;
            default:
                ApiCallbackData apiCallbackDataBuildPermissionDenied3 = buildPermissionDenied(getApiName(), str, FileApiUtil.INSTANCE.appendBlankIfStringNotEmpty(str2));
                Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildPermissionDenied3, "buildPermissionDenied(ap…stPath\n                ))");
                return apiCallbackDataBuildPermissionDenied3;
        }
    }
}
