package com.bytedance.minigame.merge.cpapi.impl.handler.file.filesystem;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.service.protocol.file.FileService;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.RenameFileEntity;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.ResultType;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsRenameApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.file.FileApiUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class ApiRenameHandler extends AbsRenameApiHandler {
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
                CatcherTrace.reportThrowable(e, "c.b.mi.me.cp.im.ha.fil.fil20.ApiRenameHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.OVER_SIZE.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.mi.me.cp.im.ha.fil.fil20.ApiRenameHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.READ_PERMISSION_DENIED.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.b.mi.me.cp.im.ha.fil.fil20.ApiRenameHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.WRITE_PERMISSION_DENIED.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.b.mi.me.cp.im.ha.fil.fil20.ApiRenameHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.NO_SUCH_FILE.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
                CatcherTrace.reportThrowable(e5, "c.b.mi.me.cp.im.ha.fil.fil20.ApiRenameHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.NOT_FILE.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
                CatcherTrace.reportThrowable(e6, "c.b.mi.me.cp.im.ha.fil.fil20.ApiRenameHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.NOT_DIRECTORY.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
                CatcherTrace.reportThrowable(e7, "c.b.mi.me.cp.im.ha.fil.fil20.ApiRenameHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.FAIL.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
                CatcherTrace.reportThrowable(e8, "c.b.mi.me.cp.im.ha.fil.fil20.ApiRenameHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApiRenameHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsRenameApiHandler
    public ApiCallbackData handleApi(AbsRenameApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        String str = paramParser.oldPath;
        Intrinsics.checkNotNullExpressionValue(str, "paramParser.oldPath");
        String str2 = paramParser.newPath;
        Intrinsics.checkNotNullExpressionValue(str2, "paramParser.newPath");
        switch (WhenMappings.$EnumSwitchMapping$0[((FileService) getContext().getService(FileService.class)).renameFile(new RenameFileEntity.Request(str, str2)).type.ordinal()]) {
            case 1:
                return AbsSyncApiHandler.buildOkResult$default(this, null, 1, null);
            case 2:
                ApiCallbackData apiCallbackDataBuildOversize = buildOversize();
                Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildOversize, "buildOversize()");
                return apiCallbackDataBuildOversize;
            case 3:
                ApiCallbackData apiCallbackDataBuildPermissionDenied = buildPermissionDenied(getApiName(), str, FileApiUtil.INSTANCE.appendBlankIfStringNotEmpty(str2));
                Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildPermissionDenied, "buildPermissionDenied(ap…fStringNotEmpty(newPath))");
                return apiCallbackDataBuildPermissionDenied;
            case 4:
                ApiCallbackData apiCallbackDataBuildPermissionDenied2 = buildPermissionDenied(getApiName(), str, FileApiUtil.INSTANCE.appendBlankIfStringNotEmpty(str2));
                Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildPermissionDenied2, "buildPermissionDenied(ap…fStringNotEmpty(newPath))");
                return apiCallbackDataBuildPermissionDenied2;
            case 5:
                ApiCallbackData apiCallbackDataBuildNoSuchFile = buildNoSuchFile(getApiName(), str, FileApiUtil.INSTANCE.appendBlankIfStringNotEmpty(str2));
                Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildNoSuchFile, "buildNoSuchFile(apiName,…fStringNotEmpty(newPath))");
                return apiCallbackDataBuildNoSuchFile;
            case 6:
                ApiCallbackData apiCallbackDataBuildInvalidPathType = buildInvalidPathType(getApiName(), FileApiUtil.INSTANCE.appendBlankIfStringNotEmpty(str2));
                Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildInvalidPathType, "buildInvalidPathType(api…fStringNotEmpty(newPath))");
                return apiCallbackDataBuildInvalidPathType;
            case 7:
                ApiCallbackData apiCallbackDataBuildInvalidPathType2 = buildInvalidPathType(getApiName(), FileApiUtil.INSTANCE.appendBlankIfStringNotEmpty(str2));
                Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildInvalidPathType2, "buildInvalidPathType(api…fStringNotEmpty(newPath))");
                return apiCallbackDataBuildInvalidPathType2;
            case 8:
                return buildInternalError("operation fail");
            default:
                ApiCallbackData apiCallbackDataBuildPermissionDenied3 = buildPermissionDenied(getApiName(), str, FileApiUtil.INSTANCE.appendBlankIfStringNotEmpty(str2));
                Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildPermissionDenied3, "buildPermissionDenied(ap…fStringNotEmpty(newPath))");
                return apiCallbackDataBuildPermissionDenied3;
        }
    }
}
