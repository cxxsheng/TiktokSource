package com.bytedance.minigame.merge.appbase.event;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract class EventTrackService extends ContextService<BdpAppContext> {
    public abstract void reportEvent(String str, JSONObject jSONObject);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EventTrackService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
