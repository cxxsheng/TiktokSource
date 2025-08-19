package com.ss.android.ugc.aweme.minigame_impl.merge.bdp.view.lynx;

import X.InterfaceC2350261GsX;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS162S1200000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class LynxMiniGameViewNGStatusListener implements InterfaceC2350261GsX {
    public final LynxBaseUI LIZ;
    public boolean LIZIZ;
    public int LIZJ;

    @Override // X.InterfaceC2350261GsX
    public final void LIZ() {
        LJFF("gamePause", null);
    }

    @Override // X.InterfaceC2350261GsX
    public final void LJ() {
        LJFF("gameResume", null);
    }

    @Override // X.InterfaceC2350261GsX
    public final void onLoadStart() {
        this.LIZJ = 1;
        LJFF("loadStart", null);
    }

    public LynxMiniGameViewNGStatusListener(LynxBaseUI lynxUI) {
        Intrinsics.checkNotNullParameter(lynxUI, "lynxUI");
        this.LIZ = lynxUI;
        this.LIZIZ = true;
    }

    @Override // X.InterfaceC2350261GsX
    public final void LIZLLL(String imgStr) {
        Intrinsics.checkNotNullParameter(imgStr, "imgStr");
        LJFF("gameCompleted", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("image", imgStr)));
    }

    @Override // X.InterfaceC2350261GsX
    public final void LIZIZ(int i) {
        if (this.LIZJ >= i) {
            return;
        }
        this.LIZJ = i;
        LJFF("loadProgress", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("progress", Integer.valueOf(i))));
    }

    @Override // X.InterfaceC2350261GsX
    public final void LIZJ(int i, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (i == 0) {
            LJFF("loadSuccess", null);
        } else {
            LJFF("loadFailed", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("error_code", Integer.valueOf(i)), TuplesKt.to("error_msg", msg)));
        }
    }

    public final void LJFF(String str, Map<String, Object> map) {
        if (this.LIZIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("send minigame view event: ");
            sb.append(str);
            sb.append(", ");
            sb.append(map);
            BdpLogger.i("LynxMiniGameViewNGStatusListener", StringBuilderCache.release(sb));
            BdpPool.runOnMain(new ALambdaS162S1200000_35(this, (LynxMiniGameViewNGStatusListener) str, (String) map, (Map<String, Object>) 3));
        }
    }
}
