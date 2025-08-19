package com.bytedance.android.livesdk.revenue.service.broadcast;

import X.C07VH;
import X.C1463530o4y;
import X.C1464930o7E;
import X.C1639470sek;
import X.C1951107dq;
import X.C966020b8X;
import X.InterfaceC1408910mes;
import X.InterfaceC1464940o7F;
import X.InterfaceC1464970o7I;
import X.InterfaceC1465670o8Q;
import X.InterfaceC21088717Xu;
import android.content.Context;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService;
import com.bytedance.android.live.broadcastgame.api.model.InteractEntranceCell;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Single;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class RevGameServiceImpl implements C07VH, InterfaceC21088717Xu {
    public final String a = "IRevGameService";
    public final Lazy b = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new ALambdaS861S0100000_30(this, 694));

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public static IInteractGameService LIZ() {
        IService iServiceLJIIJ = ServiceManager.LJIIJ(IInteractGameService.class);
        Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ, "requireService(...)");
        return (IInteractGameService) iServiceLJIIJ;
    }

    @Override // X.InterfaceC21088717Xu
    public final String getCurrentGameName() {
        return LIZ().getCurrentGameName();
    }

    @Override // X.InterfaceC21088717Xu
    public final String getCurrentSonicGameAppId() {
        return LIZ().getCurrentSonicGameAppId();
    }

    @Override // X.InterfaceC21088717Xu
    public final InterfaceC1408910mes getOpenGameClient() {
        return (InterfaceC1408910mes) this.b.getValue();
    }

    @Override // X.InterfaceC21088717Xu
    public final Map<String, String> getOpenPlatformGameCommonLogMap() {
        return LIZ().getOpenPlatformGameCommonLogMap();
    }

    @Override // X.InterfaceC21088717Xu
    public final Boolean isOpenPlatformGameOpeningLynxPanelInGame() {
        return LIZ().isOpenPlatformGameOpeningLynxPanelInGame();
    }

    @Override // X.InterfaceC21088717Xu
    public final void stopGameCastToAudience() {
        LIZ().stopGameCastToAudience();
        InterfaceC1465670o8Q xplayGlobalService = LIZ().getXplayGlobalService();
        if (xplayGlobalService != null) {
            xplayGlobalService.LJ("stop game cast to audience");
        }
    }

    @Override // X.InterfaceC21088717Xu
    public final void showPlugin(boolean z) {
        LIZ().showPlugin(z);
    }

    @Override // X.InterfaceC21088717Xu
    public final void hidePlugin(boolean z) {
        LIZ().hidePlugin(true);
    }

    @Override // X.InterfaceC21088717Xu
    public final C1464930o7E ZV(C966020b8X c966020b8X) {
        ImageModel imageModel;
        Intrinsics.checkNotNullParameter(c966020b8X, "<this>");
        int i = c966020b8X.LIZ;
        String str = c966020b8X.LIZIZ;
        String str2 = c966020b8X.LIZJ;
        IImageModel iImageModel = c966020b8X.LIZLLL;
        if (iImageModel instanceof ImageModel) {
            imageModel = (ImageModel) iImageModel;
        } else {
            imageModel = null;
        }
        return new C1464930o7E(new InteractEntranceCell(i, str, str2, imageModel, 0L, new ArrayList(), c966020b8X.LJ, new ArrayList(), null, "", "", null, new ArrayList(), null, new ArrayList(), new ArrayList()).LJII());
    }

    @Override // X.InterfaceC21088717Xu
    public final C1464930o7E N30(DataCenter dataCenter, String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        C1463530o4y c1463530o4yLIZLLL = C1951107dq.LIZLLL(dataCenter, appId);
        if (c1463530o4yLIZLLL != null) {
            return new C1464930o7E(c1463530o4yLIZLLL);
        }
        return null;
    }

    @Override // X.InterfaceC21088717Xu
    public final void ss(Context context, String miniAppId, final C1639470sek callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(miniAppId, "miniAppId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        LIZ().startOpenPlatformSonicPlugin(context, miniAppId, new InterfaceC1464940o7F() { // from class: X.0o78
            @Override // X.InterfaceC1464940o7F
            public final void onSuccess() {
                callback.onSuccess();
            }

            @Override // X.InterfaceC1464940o7F
            public final void LIZ(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                String str = this.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("loadScoreboardGame fail message: ");
                sb.append(throwable.getMessage());
                ALogger.e(str, StringBuilderCache.release(sb));
                callback.onFailure(throwable);
            }
        });
    }

    @Override // X.InterfaceC21088717Xu
    public final Single<Boolean> v81(Context context, DataCenter dataCenter, InterfaceC1464970o7I gameItem) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(gameItem, "gameItem");
        return LIZ().showOpenGameAuthDialog(context, dataCenter, gameItem.LIZ());
    }
}
