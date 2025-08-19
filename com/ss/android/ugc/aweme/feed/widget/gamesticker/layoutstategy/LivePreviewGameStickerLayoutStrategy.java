package com.ss.android.ugc.aweme.feed.widget.gamesticker.layoutstategy;

import X.C0ZVG;
import X.C183O;
import X.C1EWD;
import X.C1HOS;
import X.C1HOT;
import X.C2361201HOh;
import X.C2361211HOi;
import X.C2361221HOj;
import X.C903450ZPo;
import X.InterfaceC903120ZOh;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.livesdkapi.depend.model.live.gamesticker.GameStickerScene;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class LivePreviewGameStickerLayoutStrategy {
    public final LifecycleOwner LIZ;
    public final C0ZVG LIZIZ;
    public final String LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public C1HOS LJI;

    public final void LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZJ);
        sb.append(" preview ");
        sb.append(str);
        C1EWD.LIZJ(3, "LayoutStrategyPreview", StringBuilderCache.release(sb));
    }

    public final void LIZIZ(boolean z) {
        InterfaceC903120ZOh interfaceC903120ZOhMultiRenderController;
        C903450ZPo c903450ZPoLIZLLL;
        MutableLiveData<Integer> mutableLiveData;
        InterfaceC903120ZOh interfaceC903120ZOhMultiRenderController2;
        C903450ZPo c903450ZPoLIZLLL2;
        MutableLiveData<Integer> mutableLiveData2;
        C183O c183oLJFF;
        C183O c183oLJFF2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onConfigurationChanged isPortrait:");
        sb.append(z);
        LIZ(StringBuilderCache.release(sb));
        IRenderView renderView = null;
        if (FoldScreenUtils.LJFF()) {
            ((C2361211HOi) this.LJFF.getValue()).LIZIZ();
            C1HOS c1hos = this.LJI;
            if (c1hos != null) {
                C2361211HOi c2361211HOi = (C2361211HOi) this.LJFF.getValue();
                c2361211HOi.getClass();
                c2361211HOi.LIZJ("attach");
                c2361211HOi.LIZLLL = c1hos;
                c1hos.LJ(c2361211HOi);
                LivePlayerView livePlayerView = c2361211HOi.LIZIZ.b;
                if (livePlayerView != null) {
                    renderView = livePlayerView.getRenderView();
                }
                c2361211HOi.LJFF = renderView;
                if (renderView != null) {
                    renderView.LIZLLL(c2361211HOi.LJII);
                }
                C1HOT c1hotLJ = c2361211HOi.LJ();
                if (c1hotLJ != null && (c183oLJFF2 = c1hotLJ.LJFF(GameStickerScene.PREVIEW)) != null) {
                    c183oLJFF2.g = new ALambdaS882S0100000_51(c2361211HOi, 235);
                }
                C1HOT c1hotLJ2 = c2361211HOi.LJ();
                if (c1hotLJ2 != null && (c183oLJFF = c1hotLJ2.LJFF(GameStickerScene.PREVIEW)) != null) {
                    c183oLJFF.cl1(c2361211HOi.LIZ);
                }
                ILivePlayerClient iLivePlayerClient = c2361211HOi.LIZIZ.c;
                if (iLivePlayerClient != null && (interfaceC903120ZOhMultiRenderController2 = iLivePlayerClient.multiRenderController()) != null && (c903450ZPoLIZLLL2 = interfaceC903120ZOhMultiRenderController2.LIZLLL()) != null && (mutableLiveData2 = c903450ZPoLIZLLL2.LIZIZ) != null) {
                    mutableLiveData2.observe(c2361211HOi.LIZ, c2361211HOi.LJI);
                    return;
                }
                return;
            }
            return;
        }
        ((C2361201HOh) this.LIZLLL.getValue()).LIZIZ();
        ((C2361221HOj) this.LJ.getValue()).LIZIZ();
        C1HOS c1hos2 = this.LJI;
        if (c1hos2 == null) {
            return;
        }
        if (z) {
            C2361201HOh c2361201HOh = (C2361201HOh) this.LIZLLL.getValue();
            c2361201HOh.getClass();
            c2361201HOh.LIZJ("attach");
            c2361201HOh.LIZLLL = c1hos2;
            c1hos2.LJ(c2361201HOh);
            c2361201HOh.LIZIZ.f2669t.observe(c2361201HOh.LIZ, c2361201HOh.LJFF);
            ILivePlayerClient iLivePlayerClient2 = c2361201HOh.LIZIZ.c;
            if (iLivePlayerClient2 == null || (interfaceC903120ZOhMultiRenderController = iLivePlayerClient2.multiRenderController()) == null || (c903450ZPoLIZLLL = interfaceC903120ZOhMultiRenderController.LIZLLL()) == null || (mutableLiveData = c903450ZPoLIZLLL.LIZIZ) == null) {
                return;
            }
            mutableLiveData.observe(c2361201HOh.LIZ, c2361201HOh.LJI);
            return;
        }
        C2361221HOj c2361221HOj = (C2361221HOj) this.LJ.getValue();
        c2361221HOj.getClass();
        c2361221HOj.LIZLLL = c1hos2;
        LivePlayerView livePlayerView2 = c2361221HOj.LIZIZ.b;
        if (livePlayerView2 != null) {
            renderView = livePlayerView2.getRenderView();
        }
        c2361221HOj.LJ = renderView;
        if (renderView != null) {
            renderView.LIZLLL(c2361221HOj.LJFF);
        }
        C1HOS c1hos3 = c2361221HOj.LIZLLL;
        if (c1hos3 == null) {
            return;
        }
        c1hos3.LJ(c2361221HOj);
    }

    public LivePreviewGameStickerLayoutStrategy(LifecycleOwner owner, C0ZVG previewPlayerContext, String roomId) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(previewPlayerContext, "previewPlayerContext");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        this.LIZ = owner;
        this.LIZIZ = previewPlayerContext;
        this.LIZJ = roomId;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 238));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 237));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 236));
    }
}
