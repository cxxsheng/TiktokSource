package com.bytedance.minigame.merge.appbase.service.protocol.ui;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* loaded from: classes30.dex */
public abstract class CanvasService extends ContextService<BdpAppContext> {
    public abstract String measureText(int i, JSONArray jSONArray, String str);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CanvasService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
