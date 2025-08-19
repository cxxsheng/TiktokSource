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
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.DeleteDirEntity;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.ResultType;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsRmdirApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.file.FileApiUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class ApiRmDirHandler extends AbsRmdirApiHandler {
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
                CatcherTrace.reportThrowable(e, "c.b.mi.me.cp.im.ha.fil.fil20.ApiRmDirHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.WRITE_PERMISSION_DENIED.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.mi.me.cp.im.ha.fil.fil20.ApiRmDirHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.NO_SUCH_FILE.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.b.mi.me.cp.im.ha.fil.fil20.ApiRmDirHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.DIR_NOT_EMPTY.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.b.mi.me.cp.im.ha.fil.fil20.ApiRmDirHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.NOT_DIRECTORY.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
                CatcherTrace.reportThrowable(e5, "c.b.mi.me.cp.im.ha.fil.fil20.ApiRmDirHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.FAIL.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
                CatcherTrace.reportThrowable(e6, "c.b.mi.me.cp.im.ha.fil.fil20.ApiRmDirHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApiRmDirHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsRmdirApiHandler
    public ApiCallbackData handleApi(AbsRmdirApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        ApiCallbackData apiCallbackDataBuildInternalError;
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        String str = paramParser.dirPath;
        Intrinsics.checkNotNullExpressionValue(str, "paramParser.dirPath");
        FileService fileService = (FileService) getContext().getService(FileService.class);
        Boolean bool = paramParser.recursive;
        if (bool == null) {
            bool = Boolean.FALSE;
        }
        BaseResult baseResultDeleteDir = fileService.deleteDir(new DeleteDirEntity.Request(str, bool.booleanValue()));
        switch (WhenMappings.$EnumSwitchMapping$0[baseResultDeleteDir.type.ordinal()]) {
            case 1:
                return AbsSyncApiHandler.buildOkResult$default(this, null, 1, null);
            case 2:
                ApiCallbackData apiCallbackDataBuildWritePermissionDenied = buildWritePermissionDenied(getApiName(), FileApiUtil.INSTANCE.appendBlankIfStringNotEmpty(str));
                Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildWritePermissionDenied, "buildWritePermissionDeni…fStringNotEmpty(dirPath))");
                return apiCallbackDataBuildWritePermissionDenied;
            case 3:
                ApiCallbackData apiCallbackDataBuildNoSuchFile = buildNoSuchFile(getApiName(), FileApiUtil.INSTANCE.appendBlankIfStringNotEmpty(str));
                Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildNoSuchFile, "buildNoSuchFile(apiName,…fStringNotEmpty(dirPath))");
                return apiCallbackDataBuildNoSuchFile;
            case 4:
                ApiCallbackData apiCallbackDataBuildDirNotEmpty = buildDirNotEmpty();
                Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildDirNotEmpty, "buildDirNotEmpty()");
                return apiCallbackDataBuildDirNotEmpty;
            case 5:
                ApiCallbackData apiCallbackDataBuildInvalidPathType = buildInvalidPathType(getApiName(), FileApiUtil.INSTANCE.appendBlankIfStringNotEmpty(str));
                Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildInvalidPathType, "buildInvalidPathType(api…fStringNotEmpty(dirPath))");
                return apiCallbackDataBuildInvalidPathType;
            case 6:
                Throwable throwable = baseResultDeleteDir.getThrowable();
                if (throwable != null && (apiCallbackDataBuildInternalError = buildInternalError(StackUtil.getStackInfoFromThrowable(throwable, 1, 5))) != null) {
                    return apiCallbackDataBuildInternalError;
                }
                return buildInternalError("operation fail");
            default:
                ApiCallbackData apiCallbackDataBuildWritePermissionDenied2 = buildWritePermissionDenied(getApiName(), FileApiUtil.INSTANCE.appendBlankIfStringNotEmpty(paramParser.dirPath));
                Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildWritePermissionDenied2, "buildWritePermissionDeni…pty(paramParser.dirPath))");
                return apiCallbackDataBuildWritePermissionDenied2;
        }
    }
}
