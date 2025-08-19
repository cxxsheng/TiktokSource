package com.bytedance.minigame.merge.cpapi.impl.handler.file.filesystem;

import X.AbstractC2225051Bw4;
import X.C2225041Bw3;
import X.C2225101Bw9;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.bdpbase.util.StackUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.service.protocol.file.FileService;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.OpenEntity;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.ResultType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class ApiOpenHandler extends AbstractC2225051Bw4 {

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ResultType.values().length];
            try {
                iArr[ResultType.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.cp.im.ha.fil.fil20.ApiOpenHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.ILLEGAL_OPERATE_ON_DIR.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.mi.me.cp.im.ha.fil.fil20.ApiOpenHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.ALREADY_EXIST.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.b.mi.me.cp.im.ha.fil.fil20.ApiOpenHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.OPEN_FLAG_IS_NOT_PERMITTED.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.b.mi.me.cp.im.ha.fil.fil20.ApiOpenHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.READ_PERMISSION_DENIED.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
                CatcherTrace.reportThrowable(e5, "c.b.mi.me.cp.im.ha.fil.fil20.ApiOpenHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.WRITE_PERMISSION_DENIED.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
                CatcherTrace.reportThrowable(e6, "c.b.mi.me.cp.im.ha.fil.fil20.ApiOpenHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.OPEN_FILE_FAIL_WITH_FLAG.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
                CatcherTrace.reportThrowable(e7, "c.b.mi.me.cp.im.ha.fil.fil20.ApiOpenHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.CANNOT_OPERATE_PKG_FILE.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
                CatcherTrace.reportThrowable(e8, "c.b.mi.me.cp.im.ha.fil.fil20.ApiOpenHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.NO_SUCH_FILE.ordinal()] = 9;
            } catch (NoSuchFieldError e9) {
                CatcherTrace.reportThrowable(e9, "c.b.mi.me.cp.im.ha.fil.fil20.ApiOpenHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.FAIL.ordinal()] = 10;
            } catch (NoSuchFieldError e10) {
                CatcherTrace.reportThrowable(e10, "c.b.mi.me.cp.im.ha.fil.fil20.ApiOpenHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApiOpenHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // X.AbstractC2225051Bw4
    public ApiCallbackData handleApi(C2225041Bw3 paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        FileService fileService = (FileService) getContext().getService(FileService.class);
        String str = paramParser.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(str, "paramParser.filePath");
        String str2 = paramParser.LIZJ;
        Intrinsics.checkNotNullExpressionValue(str2, "paramParser.flag");
        OpenEntity.Result resultOpen = fileService.open(new OpenEntity.Request(str, str2));
        switch (WhenMappings.$EnumSwitchMapping$0[resultOpen.type.ordinal()]) {
            case 1:
                C2225101Bw9 c2225101Bw9 = new C2225101Bw9();
                c2225101Bw9.LIZ.put("fd", resultOpen.getFd());
                break;
            case 2:
                ApiCallbackData apiCallbackDataBuildIllegalOperationOnDir = buildIllegalOperationOnDir();
                Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildIllegalOperationOnDir, "{\n                    bu…OnDir()\n                }");
                break;
            case 3:
                ApiCallbackData apiCallbackDataBuildFileAlreadyExist = buildFileAlreadyExist(paramParser.LIZIZ);
                Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildFileAlreadyExist, "{\n                    bu…lePath)\n                }");
                break;
            case 4:
                ApiCallbackData apiCallbackDataBuildInvalidFlag = buildInvalidFlag();
                Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildInvalidFlag, "{\n                    bu…dFlag()\n                }");
                break;
            case 5:
            case 6:
                ApiCallbackData apiCallbackDataBuildPathPermissionDenied = buildPathPermissionDenied();
                Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildPathPermissionDenied, "{\n                    bu…enied()\n                }");
                break;
            case 7:
                ApiCallbackData apiCallbackDataBuildUseFlagOpenFailed = buildUseFlagOpenFailed();
                Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildUseFlagOpenFailed, "{\n                    bu…ailed()\n                }");
                break;
            case 8:
                ApiCallbackData apiCallbackDataBuildIllegalOperationOnPkg = buildIllegalOperationOnPkg();
                Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildIllegalOperationOnPkg, "{\n                    bu…OnPkg()\n                }");
                break;
            case 9:
                ApiCallbackData apiCallbackDataBuildNoSuchFileOrDirectory = buildNoSuchFileOrDirectory(paramParser.LIZIZ);
                Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildNoSuchFileOrDirectory, "{\n                    bu…lePath)\n                }");
                break;
            case 10:
                Throwable throwable = resultOpen.getThrowable();
                if (throwable == null || (r1 = buildInternalError(StackUtil.getStackInfoFromThrowable(throwable, 1, 5))) == null) {
                    break;
                }
                break;
        }
        return buildInternalError("operation fail");
    }
}
