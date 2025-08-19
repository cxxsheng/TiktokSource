package com.bytedance.minigame.merge.cpapi.impl.handler.file.filesystem;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.bdpbase.util.StackUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.service.protocol.file.FileService;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.ReadZipEntryEntity;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.ResultType;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsReadZipEntryApiHandler;
import com.bytedance.minigame.merge.cpapi.impl.handler.file.FileApiUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: classes43.dex */
public final class ApiReadZipEntryHandler extends AbsReadZipEntryApiHandler {

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ResultType.values().length];
            try {
                iArr[ResultType.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.cp.im.ha.fil.fil20.ApiReadZipEntryHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.READ_PERMISSION_DENIED.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.mi.me.cp.im.ha.fil.fil20.ApiReadZipEntryHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.NO_SUCH_FILE.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.b.mi.me.cp.im.ha.fil.fil20.ApiReadZipEntryHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.NOT_FILE.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.b.mi.me.cp.im.ha.fil.fil20.ApiReadZipEntryHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.UNZIP_OPEN_FILE_FAIL.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
                CatcherTrace.reportThrowable(e5, "c.b.mi.me.cp.im.ha.fil.fil20.ApiReadZipEntryHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.FAIL.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
                CatcherTrace.reportThrowable(e6, "c.b.mi.me.cp.im.ha.fil.fil20.ApiReadZipEntryHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApiReadZipEntryHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsReadZipEntryApiHandler
    public ApiCallbackData handleApi(AbsReadZipEntryApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) throws JSONException {
        ApiCallbackData apiCallbackDataBuildInternalError;
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        FileService fileService = (FileService) getContext().getService(FileService.class);
        String str = paramParser.filePath;
        Intrinsics.checkNotNullExpressionValue(str, "paramParser.filePath");
        String str2 = paramParser.encoding;
        JSONArray jSONArray = paramParser.entries;
        Boolean bool = paramParser.readAllEntries;
        Intrinsics.checkNotNullExpressionValue(bool, "paramParser.readAllEntries");
        ReadZipEntryEntity.Result zipEntry = fileService.readZipEntry(new ReadZipEntryEntity.Request(str, str2, jSONArray, bool.booleanValue()));
        switch (WhenMappings.$EnumSwitchMapping$0[zipEntry.type.ordinal()]) {
            case 1:
                AbsReadZipEntryApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsReadZipEntryApiHandler.CallbackParamBuilder.create();
                callbackParamBuilderCreate.parse(zipEntry.getData());
                SandboxJsonObject sandboxJsonObjectBuild = callbackParamBuilderCreate.build();
                Intrinsics.checkNotNullExpressionValue(sandboxJsonObjectBuild, "create().parse(result.data).build()");
                return buildOkResult(sandboxJsonObjectBuild);
            case 2:
                ApiCallbackData apiCallbackDataBuildReadPermissionDenied = buildReadPermissionDenied(FileApiUtil.INSTANCE.appendBlankIfStringNotEmpty(paramParser.filePath));
                Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildReadPermissionDenied, "{\n                buildR….filePath))\n            }");
                return apiCallbackDataBuildReadPermissionDenied;
            case 3:
                ApiCallbackData apiCallbackDataBuildNoSuchFile = buildNoSuchFile(FileApiUtil.INSTANCE.appendBlankIfStringNotEmpty(paramParser.filePath));
                Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildNoSuchFile, "{\n                buildN….filePath))\n            }");
                return apiCallbackDataBuildNoSuchFile;
            case 4:
                ApiCallbackData apiCallbackDataBuildInvalidPathType = buildInvalidPathType(FileApiUtil.INSTANCE.appendBlankIfStringNotEmpty(paramParser.filePath));
                Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildInvalidPathType, "{\n                buildI….filePath))\n            }");
                return apiCallbackDataBuildInvalidPathType;
            case 5:
                ApiCallbackData apiCallbackDataBuildUnzipOpenFileFail = buildUnzipOpenFileFail();
                Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildUnzipOpenFileFail, "{\n                buildU…nFileFail()\n            }");
                return apiCallbackDataBuildUnzipOpenFileFail;
            case 6:
                Throwable throwable = zipEntry.getThrowable();
                if (throwable != null && (apiCallbackDataBuildInternalError = buildInternalError(StackUtil.getStackInfoFromThrowable(throwable, 1, 5))) != null) {
                    return apiCallbackDataBuildInternalError;
                }
                return buildInternalError("operation fail");
            default:
                ApiCallbackData apiCallbackDataBuildUnzipOpenFileFail2 = buildUnzipOpenFileFail();
                Intrinsics.checkNotNullExpressionValue(apiCallbackDataBuildUnzipOpenFileFail2, "{\n                buildU…nFileFail()\n            }");
                return apiCallbackDataBuildUnzipOpenFileFail2;
        }
    }
}
