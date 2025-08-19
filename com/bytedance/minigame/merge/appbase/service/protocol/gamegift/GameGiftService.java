package com.bytedance.minigame.merge.appbase.service.protocol.gamegift;

import X.C0J5K;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class GameGiftService extends ContextService<BdpAppContext> {
    public abstract void closeGiftPanel(boolean z);

    public abstract void initFloatBall(C0J5K c0j5k);

    public abstract void initRoot(C0J5K c0j5k);

    public abstract void noticeToOpenGiftPanel();

    public abstract void updateGameGiftEntryStatus(boolean z);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GameGiftService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
