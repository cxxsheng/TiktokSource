package com.bytedance.minigame.merge.appbase.service.protocol.goldcoin;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* loaded from: classes4.dex */
public abstract class GoldCoinService extends ContextService<BdpAppContext> {
    public abstract void requestGoldCoinPayConfirmResult(JSONArray jSONArray, long j, GoldCoinDialogCallback goldCoinDialogCallback);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoldCoinService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
