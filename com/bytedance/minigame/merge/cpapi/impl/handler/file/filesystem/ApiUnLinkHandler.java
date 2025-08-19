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
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.DeleteFileEntity;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.ResultType;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsUnlinkApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.file.FileApiUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class ApiUnLinkHandler extends AbsUnlinkApiHandler {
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
                CatcherTrace.reportThrowable(e, "c.b.mi.me.cp.im.ha.fil.fil20.ApiUnLinkHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.WRITE_PERMISSION_DENIED.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.mi.me.cp.im.ha.fil.fil20.ApiUnLinkHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.NO_SUCH_FILE.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.b.mi.me.cp.im.ha.fil.fil20.ApiUnLinkHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.NOT_FILE.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.b.mi.me.cp.im.ha.fil.fil20.ApiUnLinkHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.FAIL.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
                CatcherTrace.reportThrowable(e5, "c.b.mi.me.cp.im.ha.fil.fil20.ApiUnLinkHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApiUnLinkHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsUnlinkApiHandler
    public ApiCallbackData handleApi(AbsUnlinkApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        ApiCallbackData apiCallbackDataBuildInternalError;
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        String str = paramParser.filePath;
        Intrinsics.checkNotNullExpressionValue(str, "paramParser.filePath");
        BaseResult baseResultDeleteFile = ((FileService) getContext().getService(FileService.class)).deleteFile(new DeleteFileEntity.Request(str));
        int i = WhenMappings.$EnumSwitchMapping$0[baseResultDeleteFile.type.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            ApiCallbackData apiCallbackDataBuildWritePermissionDenied = buildWritePermissionDenied(getApiName(), FileApiUtil.INSTANCE.appendBlankIfStringNotEmpty(str));
                            Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildWritePermissionDenied, "buildWritePermissionDeni…StringNotEmpty(filePath))");
                            return apiCallbackDataBuildWritePermissionDenied;
                        }
                        Throwable throwable = baseResultDeleteFile.getThrowable();
                        if (throwable != null && (apiCallbackDataBuildInternalError = buildInternalError(StackUtil.getStackInfoFromThrowable(throwable, 1, 5))) != null) {
                            return apiCallbackDataBuildInternalError;
                        }
                        return buildInternalError("operation fail");
                    }
                    ApiCallbackData apiCallbackDataBuildNotFile = buildNotFile(getApiName(), FileApiUtil.INSTANCE.appendBlankIfStringNotEmpty(str));
                    Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildNotFile, "buildNotFile(apiName, Fi…StringNotEmpty(filePath))");
                    return apiCallbackDataBuildNotFile;
                }
                ApiCallbackData apiCallbackDataBuildNoSuchFile = buildNoSuchFile(getApiName(), FileApiUtil.INSTANCE.appendBlankIfStringNotEmpty(str));
                Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildNoSuchFile, "buildNoSuchFile(apiName,…StringNotEmpty(filePath))");
                return apiCallbackDataBuildNoSuchFile;
            }
            ApiCallbackData apiCallbackDataBuildWritePermissionDenied2 = buildWritePermissionDenied(getApiName(), FileApiUtil.INSTANCE.appendBlankIfStringNotEmpty(str));
            Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildWritePermissionDenied2, "buildWritePermissionDeni…StringNotEmpty(filePath))");
            return apiCallbackDataBuildWritePermissionDenied2;
        }
        return AbsSyncApiHandler.buildOkResult$default(this, null, 1, null);
    }
}
