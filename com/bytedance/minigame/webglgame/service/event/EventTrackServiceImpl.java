package com.bytedance.minigame.webglgame.service.event;

import X.C472290IXg;
import X.C473750IbC;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.event.EventTrackService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class EventTrackServiceImpl extends EventTrackService {
    public final String TAG;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EventTrackServiceImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.TAG = "EventTrackService";
    }

    @Override // com.bytedance.minigame.merge.appbase.event.EventTrackService
    public void reportEvent(String event, JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reportEvent: ");
        sb.append(event);
        sb.append(", attributes: ");
        sb.append(jSONObject);
        BdpLogger.i(str, StringBuilderCache.release(sb));
        C473750IbC.LIZ(getAppContext(), event, C472290IXg.LIZIZ.LIZJ.getEngineCode(), jSONObject);
    }
}
