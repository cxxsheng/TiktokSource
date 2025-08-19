package com.tt.miniapp.lineup;

import X.C1C0N;
import X.C1C0O;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class LineUpEndApiHandler extends C1C0O {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LineUpEndApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // X.C1C0O
    public ApiCallbackData handleApi(C1C0N paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        BdpLogger.i("LineUpEndApiHandler", "LineUp - endOfLine api received");
        LineUpService lineUpService = (LineUpService) getContext().getService(LineUpService.class);
        String str = paramParser.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(str, "paramParser.pageUrl");
        lineUpService.notifyEndOfLine(str);
        return AbsSyncApiHandler.buildOkResult$default(this, null, 1, null);
    }
}
