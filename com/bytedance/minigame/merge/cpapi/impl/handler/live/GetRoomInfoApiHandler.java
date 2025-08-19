package com.bytedance.minigame.merge.cpapi.impl.handler.live;

import X.C476440IfX;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.netapi.base.ReqParamError;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsGetRoomInfoApiHandler;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class GetRoomInfoApiHandler extends AbsGetRoomInfoApiHandler {
    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public void handleApi(ApiInvokeInfo apiInvokeInfo) throws ReqParamError {
        String customField;
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        SchemaInfo schemeInfo = getContext().getAppInfo().getSchemeInfo();
        if (schemeInfo != null && (customField = schemeInfo.getCustomField("room_id")) != null) {
            Chain chainFetchRoomInfo = new C476440IfX(getContext()).fetchRoomInfo(customField);
            chainFetchRoomInfo.runOnCPU();
            if (chainFetchRoomInfo.map(new ALambdaS948S0100000_11(this, 290)).start() != null) {
                return;
            }
        }
        callbackFail("invalid room_id", 21101);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetRoomInfoApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }
}
