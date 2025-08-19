package com.tt.miniapp.component.nativeview.livepreview.apihandler;

import X.AbstractC1796700wkL;
import X.C1796690wkK;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.tt.miniapp.WebViewManager;
import com.tt.miniapp.component.Event;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import kotlin.jvm.internal.ALambdaS560S0200000_35;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class DestroyLivePreviewApiHandler extends AbstractC1796700wkL {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DestroyLivePreviewApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // X.AbstractC1796700wkL
    public void handleApi(C1796690wkK paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        BdpPool.runOnMain(new ALambdaS560S0200000_35(paramParser, this, 75));
    }

    public final void publishEventToJscAndWebView(int i, Event event) {
        String name = event.getName();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("webviewId", i);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(event.toJson(jSONObject));
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "event.toJson(json).toString()");
        ((JsRuntimeService) getContext().getService(JsRuntimeService.class)).sendMsgToJsCore(name, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, i);
        ((WebViewManager) getContext().getService(WebViewManager.class)).publish(i, name, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
    }
}
