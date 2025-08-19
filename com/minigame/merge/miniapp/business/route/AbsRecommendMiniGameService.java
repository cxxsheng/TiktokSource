package com.minigame.merge.miniapp.business.route;

import X.C1C63;
import X.C1C66;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.minigame.merge.cpapi.impl.handler.entity.GamePanelModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public abstract class AbsRecommendMiniGameService extends ContextService<BdpAppContext> {
    public static final C1C66 Companion = new Object() { // from class: X.1C66
    };
    public boolean a;

    public abstract void destroyRecommendGame(String str);

    public abstract void fetchRecommendGame(String str, C1C63 c1c63);

    public abstract void hideRecommendGame(String str);

    public abstract void showRecommendGame(String str, GamePanelModel gamePanelModel, C1C63 c1c63);

    public final boolean getHasShowed() {
        return this.a;
    }

    public final void setHasShowed(boolean z) {
        this.a = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsRecommendMiniGameService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
