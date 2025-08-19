package com.bytedance.android.livesdk.player.layout;

import X.C0ZOY;
import com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager;
import com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition;
import com.bytedance.android.live.platformplayer.layout.LivePlayerLayoutContext;
import com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.IStreamUrlExtra;
import com.bytedance.android.livesdkapi.model.com.bytedance.android.livesdk.config.GameLivePlayerDisplayRatioConfig;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import java.nio.ByteBuffer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class GameExtraLivePlayerLayoutManager implements ILivePlayerLayoutManager {
    public ILivePlayerPosition a;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(91));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(541));

    @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
    public final void LIZ() {
    }

    @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
    public final String getLayoutName() {
        return "game_extra_v2";
    }

    @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
    public final void reset() {
        this.a = null;
    }

    public final GameLivePlayerDisplayRatioConfig LIZJ() {
        return (GameLivePlayerDisplayRatioConfig) this.b.getValue();
    }

    @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
    public final void init(ILivePlayerPosition playPosition) {
        Intrinsics.checkNotNullParameter(playPosition, "playPosition");
        this.a = playPosition;
    }

    public final int LIZLLL(LivePlayerLayoutContext livePlayerLayoutContext) {
        IStreamUrlExtra extra;
        Integer numValueOf;
        Integer numValueOf2 = Integer.valueOf(livePlayerLayoutContext.getVideoHeight());
        if (numValueOf2.intValue() <= 0 && ((Boolean) this.c.getValue()).booleanValue() && 0 == 0) {
            IBaseStreamUrl iBaseStreamUrl = livePlayerLayoutContext.LJIILJJIL;
            if (iBaseStreamUrl != null && (extra = iBaseStreamUrl.getExtra()) != null && (numValueOf = Integer.valueOf(extra.getHeight())) != null) {
                return numValueOf.intValue();
            }
            return livePlayerLayoutContext.getVideoHeight();
        }
        return numValueOf2.intValue();
    }

    public final int LJ(LivePlayerLayoutContext livePlayerLayoutContext) {
        IStreamUrlExtra extra;
        Integer numValueOf;
        Integer numValueOf2 = Integer.valueOf(livePlayerLayoutContext.getVideoWidth());
        if (numValueOf2.intValue() <= 0 && ((Boolean) this.c.getValue()).booleanValue() && 0 == 0) {
            IBaseStreamUrl iBaseStreamUrl = livePlayerLayoutContext.LJIILJJIL;
            if (iBaseStreamUrl != null && (extra = iBaseStreamUrl.getExtra()) != null && (numValueOf = Integer.valueOf(extra.getWidth())) != null) {
                return numValueOf.intValue();
            }
            return livePlayerLayoutContext.getVideoWidth();
        }
        return numValueOf2.intValue();
    }

    @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
    public final boolean shouldDeal(ByteBuffer byteBuffer, LivePlayerLayoutContext layoutContext) {
        C0ZOY c0zoyGameExtraRenderController;
        Intrinsics.checkNotNullParameter(layoutContext, "layoutContext");
        ILivePlayerClient playerClient = layoutContext.getPlayerClient();
        if (playerClient != null && (c0zoyGameExtraRenderController = playerClient.gameExtraRenderController()) != null) {
            return c0zoyGameExtraRenderController.isEnable();
        }
        return false;
    }

    @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
    public final boolean shouldDeal(String str, LivePlayerLayoutContext layoutContext) {
        C0ZOY c0zoyGameExtraRenderController;
        Intrinsics.checkNotNullParameter(layoutContext, "layoutContext");
        ILivePlayerClient playerClient = layoutContext.getPlayerClient();
        if (playerClient != null && (c0zoyGameExtraRenderController = playerClient.gameExtraRenderController()) != null) {
            return c0zoyGameExtraRenderController.isEnable();
        }
        return false;
    }

    @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
    public final void onLayout(ByteBuffer byteBuffer, LivePlayerLayoutContext layoutContext, String from) {
        Intrinsics.checkNotNullParameter(layoutContext, "layoutContext");
        Intrinsics.checkNotNullParameter(from, "from");
        LIZIZ(null, layoutContext, from);
    }

    @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager
    public final void onLayout(String str, LivePlayerLayoutContext layoutContext, String from) {
        Intrinsics.checkNotNullParameter(layoutContext, "layoutContext");
        Intrinsics.checkNotNullParameter(from, "from");
        LIZIZ(str, layoutContext, from);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x026d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(java.lang.String r24, com.bytedance.android.live.platformplayer.layout.LivePlayerLayoutContext r25, java.lang.String r26) {
        /*
            Method dump skipped, instructions count: 817
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.player.layout.GameExtraLivePlayerLayoutManager.LIZIZ(java.lang.String, com.bytedance.android.live.platformplayer.layout.LivePlayerLayoutContext, java.lang.String):void");
    }
}
