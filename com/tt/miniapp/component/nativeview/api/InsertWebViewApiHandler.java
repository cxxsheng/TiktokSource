package com.tt.miniapp.component.nativeview.api;

import X.C0JRQ;
import X.C0JRR;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.tt.miniapp.report.pagetimeline.PageTimeline;
import kotlin.jvm.internal.ALambdaS131S0400000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class InsertWebViewApiHandler extends C0JRR {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InsertWebViewApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // X.C0JRR
    public void handleApi(C0JRQ paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        JSONObject json = apiInvokeInfo.getJsonParams().toJson();
        BdpLogger.i(getApiName(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(json));
        PageTimeline pageTimeline = (PageTimeline) getContext().getService(PageTimeline.class);
        String str = paramParser.LIZJ;
        Intrinsics.checkNotNullExpressionValue(str, "paramParser.routeId");
        pageTimeline.createWebViewComponent(str);
        BdpPool.runOnMain(new ALambdaS131S0400000_11(this, json, paramParser, apiInvokeInfo, 13));
    }
}
