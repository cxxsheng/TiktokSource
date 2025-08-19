package com.bytedance.minigame.merge.cpapi.impl.handler.file;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.service.protocol.file.FileService;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.GetFileInfoEntity;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.ResultType;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsGetFileInfoApiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class ApiGetFileInfoHandler extends AbsGetFileInfoApiHandler {

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ResultType.values().length];
            try {
                iArr[ResultType.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.cp.im.ha.fil.ApiGetFileInfoHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.PARAM_ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.mi.me.cp.im.ha.fil.ApiGetFileInfoHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.READ_PERMISSION_DENIED.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.b.mi.me.cp.im.ha.fil.ApiGetFileInfoHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.NO_SUCH_FILE.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.b.mi.me.cp.im.ha.fil.ApiGetFileInfoHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.NOT_FILE.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
                CatcherTrace.reportThrowable(e5, "c.b.mi.me.cp.im.ha.fil.ApiGetFileInfoHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final SandboxJsonObject makeResponse(GetFileInfoEntity.Result result) {
        long j;
        String str;
        GetFileInfoEntity.FileInfo fileInfo;
        GetFileInfoEntity.FileInfo fileInfo2;
        AbsGetFileInfoApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsGetFileInfoApiHandler.CallbackParamBuilder.create();
        List<GetFileInfoEntity.FileInfo> fileInfoList = result.getFileInfoList();
        if (fileInfoList != null && (fileInfo2 = fileInfoList.get(0)) != null) {
            j = fileInfo2.size;
        } else {
            j = 0;
        }
        callbackParamBuilderCreate.size(Long.valueOf(j));
        List<GetFileInfoEntity.FileInfo> fileInfoList2 = result.getFileInfoList();
        if (fileInfoList2 == null || (fileInfo = fileInfoList2.get(0)) == null || (str = fileInfo.digest) == null) {
            str = "";
        }
        callbackParamBuilderCreate.digest(str);
        SandboxJsonObject sandboxJsonObjectBuild = callbackParamBuilderCreate.build();
        Intrinsics.checkNotNullExpressionValue(sandboxJsonObjectBuild, "create().let {\n         … ?: \"\")\n        }.build()");
        return sandboxJsonObjectBuild;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApiGetFileInfoHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsGetFileInfoApiHandler
    public void handleApi(AbsGetFileInfoApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        FileService fileService = (FileService) getContext().getService(FileService.class);
        String str = paramParser.filePath;
        if (str == null) {
            str = "";
        }
        GetFileInfoEntity.FileType fileType = GetFileInfoEntity.FileType.FILE;
        String str2 = paramParser.digestAlgorithm;
        if (str2 == null) {
            str2 = "md5";
        }
        GetFileInfoEntity.Result fileInfo = fileService.getFileInfo(new GetFileInfoEntity.Request(str, fileType, str2));
        int i = WhenMappings.$EnumSwitchMapping$0[fileInfo.type.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            callbackPermissionDenied(getApiName(), FileApiUtil.INSTANCE.appendBlankIfStringNotEmpty(paramParser.filePath));
                            return;
                        } else {
                            callbackNotFile(getApiName(), FileApiUtil.INSTANCE.appendBlankIfStringNotEmpty(paramParser.filePath));
                            return;
                        }
                    }
                    callbackNoSuchFile(getApiName(), FileApiUtil.INSTANCE.appendBlankIfStringNotEmpty(paramParser.filePath));
                    return;
                }
                callbackPermissionDenied(getApiName(), FileApiUtil.INSTANCE.appendBlankIfStringNotEmpty(paramParser.filePath));
                return;
            }
            callbackPermissionDenied(getApiName(), FileApiUtil.INSTANCE.appendBlankIfStringNotEmpty(paramParser.filePath));
            return;
        }
        callbackOk(makeResponse(fileInfo));
    }
}
