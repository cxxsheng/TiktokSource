package com.bytedance.bdp.app.miniapp.se.cpapi.handler.cloud;

import X.C1C5E;
import X.C1C5F;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.ALambdaS572S0200000_47;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class CreateInnerGatewayRequestApiHandler extends C1C5F {
    public final String LIZIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreateInnerGatewayRequestApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.LIZIZ = "CreateInnerGatewayRequestApiHandler";
    }

    @Override // X.C1C5F
    public final void LIZ(C1C5E paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        String str = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("path: ");
        sb.append(paramParser.LIZIZ);
        sb.append(", evnId: ");
        sb.append(paramParser.LIZJ);
        sb.append(", method: ");
        sb.append(paramParser.LJ);
        sb.append(", header: ");
        sb.append(paramParser.LIZLLL);
        sb.append(", body: ");
        sb.append(paramParser.LJFF);
        sb.append(", __nativeBuffers__: ");
        sb.append(paramParser.LJII);
        sb.append(", timeout: ");
        sb.append(paramParser.LJI.longValue());
        BdpLogger.i(str, StringBuilderCache.release(sb));
        BdpPool.execute(BdpTask.TaskType.IO, new ALambdaS572S0200000_47(this, paramParser, 12));
    }
}
