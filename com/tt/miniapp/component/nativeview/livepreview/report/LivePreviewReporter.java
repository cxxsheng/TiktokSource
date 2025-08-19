package com.tt.miniapp.component.nativeview.livepreview.report;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.event.Event;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class LivePreviewReporter {
    public static final Companion Companion = new Companion();
    public final BdpAppContext bdpAppContext;

    public static final class Companion {
    }

    public final void reportError(int i, String errorMsg) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
    }

    public final BdpAppContext getBdpAppContext() {
        return this.bdpAppContext;
    }

    public final void reportLivePreviewFollowCardShow() {
        reportLivePreview("mp_live_aweme_follow_card_show", null);
    }

    public final void reportLivePreviewShow() {
        reportLivePreview("mp_live_cell_card_show", null);
    }

    public LivePreviewReporter(BdpAppContext bdpAppContext) {
        Intrinsics.checkNotNullParameter(bdpAppContext, "bdpAppContext");
        this.bdpAppContext = bdpAppContext;
    }

    public final void reportLivePreviewClick(String clickType) {
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        reportLivePreview("mp_live_cell_card_click", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("click_type", clickType)));
    }

    public final void reportLivePreviewFollowCardClick(String clickType) {
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        reportLivePreview("mp_live_aweme_follow_card_click", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("click_type", clickType)));
    }

    private final void reportLivePreview(String str, Map<String, String> map) {
        Event.Builder builder = Event.builder(str, this.bdpAppContext, null, null);
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                builder.kv(entry.getKey(), entry.getValue());
            }
        }
        builder.flush();
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("reportLivePreview: ");
            sb.append(str);
            sb.append(", ");
            sb.append(map);
            BdpLogger.d("api_LivePreviewReporter", StringBuilderCache.release(sb));
        }
    }
}
