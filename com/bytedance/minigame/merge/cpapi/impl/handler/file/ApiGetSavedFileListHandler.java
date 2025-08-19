package com.bytedance.minigame.merge.cpapi.impl.handler.file;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.service.protocol.file.FileService;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.GetFileInfoEntity;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.ResultType;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsGetSavedFileListApiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class ApiGetSavedFileListHandler extends AbsGetSavedFileListApiHandler {

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ResultType.values().length];
            try {
                iArr[ResultType.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.cp.im.ha.fil.ApiGetSavedFileListHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.PARAM_ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.mi.me.cp.im.ha.fil.ApiGetSavedFileListHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.READ_PERMISSION_DENIED.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.b.mi.me.cp.im.ha.fil.ApiGetSavedFileListHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.NO_SUCH_FILE.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.b.mi.me.cp.im.ha.fil.ApiGetSavedFileListHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.NOT_FILE.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
                CatcherTrace.reportThrowable(e5, "c.b.mi.me.cp.im.ha.fil.ApiGetSavedFileListHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.NOT_DIRECTORY.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
                CatcherTrace.reportThrowable(e6, "c.b.mi.me.cp.im.ha.fil.ApiGetSavedFileListHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final SandboxJsonObject makeResponse(GetFileInfoEntity.Result result) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        List<GetFileInfoEntity.FileInfo> fileInfoList = result.getFileInfoList();
        if (fileInfoList != null) {
            for (GetFileInfoEntity.FileInfo fileInfo : fileInfoList) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("filePath", fileInfo.path);
                jSONObject.put("createTime", fileInfo.createTime);
                jSONObject.put("size", fileInfo.size);
                jSONArray.put(jSONObject);
            }
        }
        AbsGetSavedFileListApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsGetSavedFileListApiHandler.CallbackParamBuilder.create();
        callbackParamBuilderCreate.fileList(jSONArray);
        SandboxJsonObject sandboxJsonObjectBuild = callbackParamBuilderCreate.build();
        Intrinsics.checkNotNullExpressionValue(sandboxJsonObjectBuild, "create().fileList(res).build()");
        return sandboxJsonObjectBuild;
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public void handleApi(ApiInvokeInfo apiInvokeInfo) {
        String str;
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        if (getContext().getAppInfo().isSCGame()) {
            str = "scfile://user";
        } else {
            str = "ttfile://user";
        }
        GetFileInfoEntity.Result fileInfo = ((FileService) getContext().getService(FileService.class)).getFileInfo(new GetFileInfoEntity.Request(str, GetFileInfoEntity.FileType.DIR, null));
        switch (WhenMappings.$EnumSwitchMapping$0[fileInfo.type.ordinal()]) {
            case 1:
                callbackOk(makeResponse(fileInfo));
                break;
            case 2:
                callbackParamError();
                break;
            case 3:
                callbackPermissionDenied();
                break;
            case 4:
                callbackNoSuchFile();
                break;
            case 5:
            case 6:
                callbackFileTypeError();
                break;
            default:
                callbackGetFileListFail();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApiGetSavedFileListHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }
}
