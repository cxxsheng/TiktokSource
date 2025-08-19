package com.bytedance.bdp.cpapi.impl.handler.media.video;

import X.AbstractC2228301C3d;
import X.C2228291C3c;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import kotlin.jvm.internal.ALambdaS572S0200000_47;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class OperatePreloadVideoTaskApiHandler extends AbstractC2228301C3d {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OperatePreloadVideoTaskApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // X.AbstractC2228301C3d
    public final void LIZ(C2228291C3c paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        String str = paramParser.LIZJ;
        if (str.hashCode() == 92611376 && str.equals("abort")) {
            BdpPool.runOnMain(new ALambdaS572S0200000_47(this, paramParser, 17));
        } else {
            callbackData(AbsApiHandler.Companion.buildParamInvalid(getApiName(), "operation"));
        }
    }
}
