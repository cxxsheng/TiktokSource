package com.tt.miniapp.stoploss.view;

import android.webkit.JavascriptInterface;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapp.stoploss.StopLossService;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class StopLossWebViewJsBridge {
    public static final Companion Companion = new Companion();
    public static final String TYPE = "type";
    public final BdpAppContext context;
    public final StopLossViewPage page;
    public final String tag;

    public static final class Companion {
    }

    public final BdpAppContext getContext() {
        return this.context;
    }

    public final StopLossViewPage getPage() {
        return this.page;
    }

    private final String closeLineup() {
        BdpLogger.d(this.tag, "closeLineup");
        ((StopLossService) this.context.getService(StopLossService.class)).notifyEndOfLineUp(this.page.getPageConfig().getPage());
        BdpPool.runOnMain(new ALambdaS842S0100000_11(this, 664));
        return "closeLineup:ok";
    }

    private final String getStrategy() throws JSONException {
        BdpLogger.d(this.tag, "getStrategy");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", this.page.getPageConfig().getStopLossType().getValue());
        jSONObject.put(MiPushMessage.KEY_TITLE, this.page.getPageConfig().getTitle());
        if (this.page.getPageConfig().getStopLossType() == StopLossService.StopLossType.BLOCK) {
            jSONObject.put(MiPushMessage.KEY_CONTENT, this.page.getPageConfig().getContent());
        }
        if (this.page.getPageConfig().getStopLossType() == StopLossService.StopLossType.LINEUP) {
            jSONObject.put("duration", this.page.getPageConfig().getDuration());
        }
        jSONObject.put("icon", this.page.getPageConfig().getIcon());
        jSONObject.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, "getStrategy:ok");
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "paramsObj.toString()");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public StopLossWebViewJsBridge(BdpAppContext context, StopLossViewPage page) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(page, "page");
        this.context = context;
        this.page = page;
        this.tag = "StopLossService";
    }

    @JavascriptInterface
    public final String invoke(String method, String params, String callbackId) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callbackId, "callbackId");
        if (Intrinsics.areEqual(method, "getStrategy")) {
            BdpLogger.d(this.tag, "invoke:getStrategy");
            return getStrategy();
        }
        if (Intrinsics.areEqual(method, "closeLineup")) {
            BdpLogger.d(this.tag, "invoke:closeLineup");
            return closeLineup();
        }
        String str = this.tag;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("invoke:unknown method:");
        sb.append(method);
        BdpLogger.d(str, StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("invoke failed: invalid method=");
        sb2.append(method);
        return StringBuilderCache.release(sb2);
    }
}
