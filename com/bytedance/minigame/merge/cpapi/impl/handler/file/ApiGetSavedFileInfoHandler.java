package com.bytedance.minigame.merge.cpapi.impl.handler.file;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.service.protocol.file.FileService;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.GetFileInfoEntity;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.ResultType;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsGetSavedFileInfoApiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class ApiGetSavedFileInfoHandler extends AbsGetSavedFileInfoApiHandler {

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ResultType.values().length];
            try {
                iArr[ResultType.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.cp.im.ha.fil.ApiGetSavedFileInfoHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.PARAM_ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.mi.me.cp.im.ha.fil.ApiGetSavedFileInfoHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.READ_PERMISSION_DENIED.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.b.mi.me.cp.im.ha.fil.ApiGetSavedFileInfoHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.NO_SUCH_FILE.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.b.mi.me.cp.im.ha.fil.ApiGetSavedFileInfoHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.NOT_FILE.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
                CatcherTrace.reportThrowable(e5, "c.b.mi.me.cp.im.ha.fil.ApiGetSavedFileInfoHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final SandboxJsonObject makeResponse(GetFileInfoEntity.Result result) {
        long j;
        long j2;
        GetFileInfoEntity.FileInfo fileInfo;
        List<GetFileInfoEntity.FileInfo> fileInfoList = result.getFileInfoList();
        if (fileInfoList != null && (fileInfo = fileInfoList.get(0)) != null) {
            j = fileInfo.size;
            j2 = fileInfo.createTime;
        } else {
            j = 0;
            j2 = 0;
        }
        AbsGetSavedFileInfoApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsGetSavedFileInfoApiHandler.CallbackParamBuilder.create();
        callbackParamBuilderCreate.size(Long.valueOf(j));
        callbackParamBuilderCreate.createTime(Long.valueOf(j2));
        SandboxJsonObject sandboxJsonObjectBuild = callbackParamBuilderCreate.build();
        Intrinsics.checkNotNullExpressionValue(sandboxJsonObjectBuild, "create().size(size).createTime(createTime).build()");
        return sandboxJsonObjectBuild;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApiGetSavedFileInfoHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsGetSavedFileInfoApiHandler
    public void handleApi(AbsGetSavedFileInfoApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        FileService fileService = (FileService) getContext().getService(FileService.class);
        String str = paramParser.filePath;
        if (str == null) {
            str = "";
        }
        GetFileInfoEntity.Result fileInfo = fileService.getFileInfo(new GetFileInfoEntity.Request(str, GetFileInfoEntity.FileType.FILE, null));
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
