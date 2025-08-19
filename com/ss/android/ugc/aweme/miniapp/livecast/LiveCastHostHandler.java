package com.ss.android.ugc.aweme.miniapp.livecast;

import android.os.Bundle;
import com.bytedance.bdp.app.miniapp.core.event.MiniAppEventBridge;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.livecast.core.LiveBizActionHandler;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class LiveCastHostHandler extends LiveBizActionHandler {
    @Override // com.tt.miniapp.livecast.core.LiveBizActionHandler
    public final boolean isLiveCasting() {
        Bundle bundleDispatchEvent = MiniAppEventBridge.INSTANCE.dispatchEvent(this.appId, "is_live_casting", null);
        if (bundleDispatchEvent != null) {
            return bundleDispatchEvent.getBoolean("is_live_casting");
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveCastHostHandler(String appId) {
        super(appId);
        Intrinsics.checkNotNullParameter(appId, "appId");
    }

    @Override // com.tt.miniapp.livecast.core.LiveBizActionHandler
    public final void notifyErrorToLiveBiz(String errMsg) {
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DouyinHostIpcProviderImpl notifyLiveBizError appId ");
        sb.append(this.appId);
        sb.append(" errMsg:");
        sb.append(errMsg);
        BdpLogger.i("miniapp_live_cast", StringBuilderCache.release(sb));
        MiniAppEventBridge.INSTANCE.dispatchEventAsync(this.appId, "on_live_biz_error", null);
    }

    @Override // com.tt.miniapp.livecast.core.LiveBizActionHandler
    public final void notifyLiveBizStopCast(String appId, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DouyinHostIpcProviderImpl notifyLiveBizStopCast appId ");
        sb.append(appId);
        BdpLogger.i("miniapp_live_cast", StringBuilderCache.release(sb));
        MiniAppEventBridge.INSTANCE.dispatchEventAsync(appId, "on_live_biz_stop_cast", null);
    }

    @Override // com.tt.miniapp.livecast.core.LiveBizActionHandler
    public final void notifyLiveBizStartCast(String appId, int i, int i2, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DouyinHostIpcProviderImpl notifyLiveBizStartCast appId ");
        sb.append(appId);
        sb.append(" castWidth:");
        sb.append(i);
        sb.append(" caseHeight:");
        sb.append(i2);
        sb.append(" extraParam:");
        sb.append(jSONObject);
        BdpLogger.i("miniapp_live_cast", StringBuilderCache.release(sb));
        MiniAppEventBridge miniAppEventBridge = MiniAppEventBridge.INSTANCE;
        Bundle bundle = new Bundle();
        bundle.putInt("cast_width", i);
        bundle.putInt("cast_height", i2);
        miniAppEventBridge.dispatchEventAsync(appId, "on_live_biz_start_cast", bundle);
    }
}
