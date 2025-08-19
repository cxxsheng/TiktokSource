package com.bytedance.minigame.merge.cpapi.impl.handler.file.filesystem;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.appbase.service.protocol.file.FileService;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.ProtocolToAbsPathEntity;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsProtocolPathToAbsPathApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class ApiProtocolPathToAbsPathHandler extends AbsProtocolPathToAbsPathApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApiProtocolPathToAbsPathHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsProtocolPathToAbsPathApiHandler
    public ApiCallbackData handleApi(AbsProtocolPathToAbsPathApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        FileService fileService = (FileService) getContext().getService(FileService.class);
        String str = paramParser.protocolPath;
        if (str == null) {
            str = "";
        }
        ProtocolToAbsPathEntity.Result resultConvertProtocolPathToAbsPath = fileService.convertProtocolPathToAbsPath(new ProtocolToAbsPathEntity.Request(str));
        AbsProtocolPathToAbsPathApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsProtocolPathToAbsPathApiHandler.CallbackParamBuilder.create();
        callbackParamBuilderCreate.absPath(resultConvertProtocolPathToAbsPath.absPath);
        return buildOkResult(callbackParamBuilderCreate.build());
    }
}
