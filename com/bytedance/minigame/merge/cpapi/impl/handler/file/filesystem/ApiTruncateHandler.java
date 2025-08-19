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
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.ResultType;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.TruncateEntity;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsTruncateApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.file.FileApiUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class ApiTruncateHandler extends AbsTruncateApiHandler {

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ResultType.values().length];
            try {
                iArr[ResultType.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.cp.im.ha.fil.fil20.ApiTruncateHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.WRITE_PERMISSION_DENIED.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.mi.me.cp.im.ha.fil.fil20.ApiTruncateHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.NO_SUCH_FILE.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.b.mi.me.cp.im.ha.fil.fil20.ApiTruncateHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.OVER_SIZE.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.b.mi.me.cp.im.ha.fil.fil20.ApiTruncateHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.NOT_FILE.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
                CatcherTrace.reportThrowable(e5, "c.b.mi.me.cp.im.ha.fil.fil20.ApiTruncateHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApiTruncateHandler(IApiRuntime sandboxApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxApiRuntime, "sandboxApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsTruncateApiHandler
    public ApiCallbackData handleApi(AbsTruncateApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        ApiCallbackData apiCallbackDataBuildInternalError;
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        String str = paramParser.filePath;
        Intrinsics.checkNotNullExpressionValue(str, "paramParser.filePath");
        FileService fileService = (FileService) getContext().getService(FileService.class);
        Long l = paramParser.length;
        Intrinsics.checkNotNullExpressionValue(l, "paramParser.length");
        BaseResult baseResultTruncate = fileService.truncate(new TruncateEntity.Request(str, l.longValue()));
        int i = WhenMappings.$EnumSwitchMapping$0[baseResultTruncate.type.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            Throwable throwable = baseResultTruncate.getThrowable();
                            if (throwable == null || (apiCallbackDataBuildInternalError = buildInternalError(StackUtil.getStackInfoFromThrowable(throwable, 1, 5))) == null) {
                                return buildInternalError("operation fail");
                            }
                            return apiCallbackDataBuildInternalError;
                        }
                        ApiCallbackData apiCallbackDataBuildInvalidPathType = buildInvalidPathType(getApiName(), FileApiUtil.INSTANCE.appendBlankIfStringNotEmpty(paramParser.filePath));
                        Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildInvalidPathType, "{\n                buildI….filePath))\n            }");
                        return apiCallbackDataBuildInvalidPathType;
                    }
                    ApiCallbackData apiCallbackDataBuildOverSize = buildOverSize();
                    Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildOverSize, "{\n                buildOverSize()\n            }");
                    return apiCallbackDataBuildOverSize;
                }
                ApiCallbackData apiCallbackDataBuildNoSuchFile = buildNoSuchFile(getApiName(), FileApiUtil.INSTANCE.appendBlankIfStringNotEmpty(str));
                Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildNoSuchFile, "{\n                buildN…(filePath))\n            }");
                return apiCallbackDataBuildNoSuchFile;
            }
            ApiCallbackData apiCallbackDataBuildWritePermissionDenied = buildWritePermissionDenied(getApiName(), FileApiUtil.INSTANCE.appendBlankIfStringNotEmpty(str));
            Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildWritePermissionDenied, "{\n                buildW…(filePath))\n            }");
            return apiCallbackDataBuildWritePermissionDenied;
        }
        return AbsSyncApiHandler.buildOkResult$default(this, null, 1, null);
    }
}
