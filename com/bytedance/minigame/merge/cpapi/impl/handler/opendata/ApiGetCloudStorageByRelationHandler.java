package com.bytedance.minigame.merge.cpapi.impl.handler.opendata;

import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.appbase.service.protocol.opendatacn.OpenDataService;
import com.bytedance.minigame.merge.appbase.service.protocol.opendatacn.entity.UserRelation;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsGetCloudStorageByRelationApiHandler;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* loaded from: classes4.dex */
public final class ApiGetCloudStorageByRelationHandler extends AbsGetCloudStorageByRelationApiHandler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApiGetCloudStorageByRelationHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsGetCloudStorageByRelationApiHandler
    public void handleApi(AbsGetCloudStorageByRelationApiHandler.ParamParser paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        OpenDataService openDataService = (OpenDataService) getContext().getService(OpenDataService.class);
        JSONArray jSONArray = paramParser.keyList;
        Intrinsics.checkNotNullExpressionValue(jSONArray, "paramParser.keyList");
        String str = paramParser.type;
        Intrinsics.checkNotNullExpressionValue(str, "paramParser.type");
        Chain<N> map = openDataService.getUserCloudStorageByRelation(jSONArray, new UserRelation(str, String.valueOf(paramParser.extra))).map(new ALambdaS948S0100000_11(this, 291));
        map.onLifecycleOnlyDestroy(getContext());
        map.start(null);
    }
}
