package com.ss.android.ugc.aweme.feed.widget.pageguide;

import X.C920870Zxi;
import X.C920880Zxj;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewExitGuideData;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;

/* loaded from: classes16.dex */
public final class PreviewBroadcastKevaUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(887));
    public static final C920880Zxj LIZIZ = C920870Zxi.LIZ;

    public static Keva LIZ() {
        return (Keva) LIZ.getValue();
    }

    public static void LIZIZ(Long l, PreviewExitGuideData previewExitGuideData, String str, long j, long j2) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("room_id", l);
        eventMapBuilderNewBuilder.appendParam("anchor_title", previewExitGuideData.getMainText());
        eventMapBuilderNewBuilder.appendParam("anchor_content", previewExitGuideData.getSubText());
        eventMapBuilderNewBuilder.appendParam("exit_reason", str);
        eventMapBuilderNewBuilder.appendParam("next_frequency_day", j);
        eventMapBuilderNewBuilder.appendParam("on_frequency_day", j2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_take_anchor_user_exit", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.widget.pageguide.PreviewBroadcastKevaUtils", "com.ss.android.ugc.aweme.feed.widget.pageguide.PreviewBroadcastKevaUtils", "mobExit", "(Ljava/lang/Long;Lcom/bytedance/android/livesdkapi/depend/model/live/PreviewExitGuideData;Ljava/lang/String;JJ)V", "0");
    }
}
