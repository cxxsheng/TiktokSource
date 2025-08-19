package com.bytedance.minigame.merge.cpapi.impl.handler.path;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.game.AbsGameSyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.tt.miniapphost.AppbrandHostConstants;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class GetPkgDirRealPathApiHandler extends AbsGameSyncApiHandler {
    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
    public ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo) throws JSONException {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        PathService pathService = (PathService) getContext().getService(PathService.class);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, pathService.getCurrentContextInstallDir().getAbsolutePath());
        return buildOkResult(new SandboxJsonObject(jSONObject));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetPkgDirRealPathApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }
}
