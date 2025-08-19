package com.tt.miniapp.component.nativeview.livepreview.apihandler;

import X.AbstractC496830JTq;
import X.C496820JTp;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.tt.miniapp.WebViewManager;
import com.tt.miniapp.component.Event;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS285S0300000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class ShowLivePreviewApiHandler extends AbstractC496830JTq {
    public static final Companion Companion = new Companion();
    public static final Map<Integer, Integer> livePreviewIdMap = new LinkedHashMap();
    public static final Map<Integer, String> livePreviewIdMapV1 = new LinkedHashMap();

    public static final class Companion {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShowLivePreviewApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // X.AbstractC496830JTq
    public void handleApi(C496820JTp paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        BdpPool.runOnMain(new ALambdaS285S0300000_11(paramParser, this, apiInvokeInfo, 48));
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
