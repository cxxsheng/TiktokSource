package com.minigame.merge.miniapphost.ubasicbase.ucbase.service;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* loaded from: classes4.dex */
public abstract class ScGameEventService extends ContextService<BdpAppContext> {
    public abstract void navigateToGame(String str, JSONArray jSONArray, String str2);

    public abstract void showExitGameDialog(boolean z);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScGameEventService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
