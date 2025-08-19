package com.bytedance.android.livesdk.player.extrarender.game;

import X.C0ZP7;
import X.C0ZP9;
import X.C0ZQ9;
import X.C0ZQJ;
import X.C0ZQK;
import X.InterfaceC903780ZQv;
import Y.AObjectS160S0100000_22;
import android.content.Context;
import android.graphics.Outline;
import android.graphics.Rect;
import android.view.Surface;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.player.extrarender.ExtraRenderController;
import com.bytedance.android.livesdkapi.model.PlayerExtraRenderInfo;
import com.bytedance.android.livesdkapi.model.PlayerMainApplyConfig;
import com.bytedance.android.livesdkapi.model.PlayerMainRenderLayoutConfig;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes16.dex */
public final class GameExtraRenderViewManager implements C0ZQK, C0ZQJ {
    public final ExtraRenderController LIZ;
    public PlayerMainRenderLayoutConfig LIZIZ;
    public C0ZQ9 LIZJ;
    public final Lazy LIZLLL;

    @Override // X.C0ZQJ
    public final void LJIIIIZZ() {
    }

    @Override // X.C0ZQJ
    public final void LJIIL() {
    }

    @Override // X.C0ZQJ
    public final void LJIILIIL() {
    }

    @Override // X.C0ZQJ
    public final View LIZJ() {
        return LIZLLL();
    }

    public final FrameLayout LIZIZ() {
        GameExtraRenderView gameExtraRenderViewLIZLLL = LIZLLL();
        if (gameExtraRenderViewLIZLLL != null) {
            return gameExtraRenderViewLIZLLL.getBackgroundView();
        }
        return null;
    }

    public final boolean LJFF() {
        if (this.LIZ.LJIIIZ() == 3) {
            return true;
        }
        return false;
    }

    @Override // X.C0ZQJ
    public final boolean LJIILL() {
        this.LIZ.LJJ("cropExtraRender start", false);
        LJIJJ(null);
        return LJIIIZ(this.LIZIZ);
    }

    @Override // X.C0ZQJ
    public final void LIZ() {
        Integer numValueOf;
        ExtraRenderController extraRenderController = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hide extraRenderView@");
        GameExtraRenderView gameExtraRenderViewLIZLLL = LIZLLL();
        if (gameExtraRenderViewLIZLLL != null) {
            numValueOf = Integer.valueOf(gameExtraRenderViewLIZLLL.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        extraRenderController.LJJ(StringBuilderCache.release(sb), false);
        GameExtraRenderView gameExtraRenderViewLIZLLL2 = LIZLLL();
        if (gameExtraRenderViewLIZLLL2 != null) {
            gameExtraRenderViewLIZLLL2.setVisibility(8);
        }
    }

    public final GameExtraRenderView LIZLLL() {
        ViewParent parent;
        InterfaceC903780ZQv extraRenderView;
        LivePlayerView livePlayerView;
        IRenderView renderView = this.LIZ.LIZIZ.getRenderView();
        if (renderView != null) {
            parent = renderView.getParent();
        } else {
            parent = null;
        }
        if ((parent instanceof LivePlayerView) && (livePlayerView = (LivePlayerView) parent) != null) {
            extraRenderView = livePlayerView.getExtraRenderView();
        } else {
            extraRenderView = null;
        }
        if (!(extraRenderView instanceof GameExtraRenderView)) {
            return null;
        }
        return (GameExtraRenderView) extraRenderView;
    }

    @Override // X.C0ZQJ
    public final boolean LJIILJJIL() {
        View selfView;
        ViewParent parent;
        if (LIZLLL() == null) {
            return true;
        }
        GameExtraRenderView gameExtraRenderViewLIZLLL = LIZLLL();
        if (gameExtraRenderViewLIZLLL != null && gameExtraRenderViewLIZLLL.getVisibility() == 8) {
            return true;
        }
        IRenderView renderView = this.LIZ.LIZIZ.getRenderView();
        ViewParent parent2 = null;
        if (renderView == null || (selfView = renderView.getSelfView()) == null || (parent = selfView.getParent()) == null) {
            return false;
        }
        GameExtraRenderView gameExtraRenderViewLIZLLL2 = LIZLLL();
        if (gameExtraRenderViewLIZLLL2 != null) {
            parent2 = gameExtraRenderViewLIZLLL2.getParent();
        }
        return !Intrinsics.areEqual(parent2, parent);
    }

    public GameExtraRenderViewManager(ExtraRenderController controller) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        this.LIZ = controller;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(533));
    }

    @Override // X.C0ZQK
    public final void LJIIJ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        FrameLayout frameLayoutLIZIZ = LIZIZ();
        if (frameLayoutLIZIZ != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayoutLIZIZ);
            frameLayoutLIZIZ.addView(view, -1, -1);
        }
    }

    @Override // X.C0ZQJ
    public final void LJIJJ(Context context) {
        ViewParent parent;
        LivePlayerView livePlayerView;
        boolean z;
        Context context2;
        View selfView;
        IRenderView renderView = this.LIZ.LIZIZ.getRenderView();
        if (renderView != null && (selfView = renderView.getSelfView()) != null) {
            parent = selfView.getParent();
        } else {
            parent = null;
        }
        if (parent instanceof LivePlayerView) {
            livePlayerView = (LivePlayerView) parent;
        } else {
            livePlayerView = null;
        }
        IRenderView renderView2 = this.LIZ.LIZIZ.getRenderView();
        if (renderView2 != null && (context2 = renderView2.getContext()) != null) {
            context = context2;
        }
        GameExtraRenderView gameExtraRenderViewLIZLLL = LIZLLL();
        if (gameExtraRenderViewLIZLLL != null) {
            ExtraRenderController extraRenderController = this.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("reset extraRenderView@");
            sb.append(gameExtraRenderViewLIZLLL.hashCode());
            extraRenderController.LJJ(StringBuilderCache.release(sb), true);
            this.LIZJ = null;
            if (gameExtraRenderViewLIZLLL.getParent() == null) {
                ExtraRenderController extraRenderController2 = this.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("add extraRenderView@");
                sb2.append(gameExtraRenderViewLIZLLL.hashCode());
                extraRenderController2.LJJ(StringBuilderCache.release(sb2), true);
                if (livePlayerView != null) {
                    livePlayerView.addView(gameExtraRenderViewLIZLLL);
                }
            }
            gameExtraRenderViewLIZLLL.setRenderController(this.LIZ);
            Surface surface = gameExtraRenderViewLIZLLL.d;
            if (surface != null) {
                gameExtraRenderViewLIZLLL.a.LIZ.g.setExtraSurface(surface, 1);
                return;
            }
            return;
        }
        if (context != null && livePlayerView != null) {
            GameExtraRenderView gameExtraRenderView = new GameExtraRenderView(context, this.LIZ);
            livePlayerView.setExtraRenderView(gameExtraRenderView);
            livePlayerView.addView(gameExtraRenderView);
            return;
        }
        ExtraRenderController extraRenderController3 = this.LIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("create failed! context: ");
        boolean z2 = false;
        if (context == null) {
            z = true;
        } else {
            z = false;
        }
        sb3.append(z);
        sb3.append(" livePlayerView: ");
        if (livePlayerView == null) {
            z2 = true;
        }
        sb3.append(z2);
        extraRenderController3.LJJ(StringBuilderCache.release(sb3), true);
        this.LIZ.LIZIZ.getEventHub().getBindRenderView().observeForever(new AObjectS160S0100000_22(this, 126));
    }

    public final void LJI(C0ZQ9 c0zq9) {
        boolean z;
        int i;
        GameExtraRenderView gameExtraRenderViewLIZLLL;
        if (c0zq9 != null) {
            int i2 = 0;
            if (LIZLLL() == null) {
                this.LIZ.LJJ("apply config fail!", false);
                return;
            }
            if (Intrinsics.areEqual(this.LIZJ, c0zq9) && ((gameExtraRenderViewLIZLLL = LIZLLL()) == null || gameExtraRenderViewLIZLLL.getVisibility() != 8)) {
                return;
            }
            ExtraRenderController extraRenderController = this.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("apply config success!\nmain: ");
            sb.append(this.LIZIZ);
            sb.append("\nextra: ");
            sb.append(c0zq9);
            extraRenderController.LJJ(StringBuilderCache.release(sb), false);
            this.LIZJ = c0zq9;
            PlayerMainRenderLayoutConfig playerMainRenderLayoutConfig = this.LIZIZ;
            if (playerMainRenderLayoutConfig != null) {
                z = playerMainRenderLayoutConfig.LJIIIIZZ;
            } else {
                z = false;
            }
            this.LIZ.LJFF.LJIIIZ = z;
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(c0zq9.LIZ, c0zq9.LIZIZ);
            layoutParams.gravity = c0zq9.LIZJ;
            layoutParams.leftMargin = c0zq9.LIZLLL;
            layoutParams.topMargin = c0zq9.LJ;
            FrameLayout frameLayoutLIZIZ = LIZIZ();
            if (frameLayoutLIZIZ != null) {
                if (c0zq9.LJIIIZ) {
                    if (frameLayoutLIZIZ.getVisibility() == 8) {
                        frameLayoutLIZIZ.setVisibility(0);
                    }
                } else {
                    frameLayoutLIZIZ.setVisibility(8);
                }
            }
            final GameExtraRenderView gameExtraRenderViewLIZLLL2 = LIZLLL();
            if (gameExtraRenderViewLIZLLL2 != null) {
                gameExtraRenderViewLIZLLL2.LIZLLL(z, c0zq9.LJIIJJI, new Rect(0, 0, c0zq9.LJFF, c0zq9.LJI));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(gameExtraRenderViewLIZLLL2, layoutParams);
                gameExtraRenderViewLIZLLL2.setScaleType(c0zq9.LJIIJ);
                FrameLayout renderViewWrapper = gameExtraRenderViewLIZLLL2.getRenderViewWrapper();
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(c0zq9.LJFF, c0zq9.LJI);
                layoutParams2.gravity = c0zq9.LJII;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(renderViewWrapper, layoutParams2);
                if (c0zq9.LJIIIIZZ) {
                    FrameLayout renderViewWrapper2 = gameExtraRenderViewLIZLLL2.getRenderViewWrapper();
                    renderViewWrapper2.setOutlineProvider(new ViewOutlineProvider() { // from class: X.0ZQA
                        @Override // android.view.ViewOutlineProvider
                        public final void getOutline(View view, Outline outline) {
                            Rect rect = new Rect(0, 0, gameExtraRenderViewLIZLLL2.getRenderViewWrapper().getWidth(), gameExtraRenderViewLIZLLL2.getRenderViewWrapper().getHeight());
                            if (outline != null) {
                                outline.setRoundRect(rect, 12.0f);
                            }
                        }
                    });
                    renderViewWrapper2.setClipToOutline(true);
                } else {
                    gameExtraRenderViewLIZLLL2.getRenderViewWrapper().setClipToOutline(false);
                }
                if (gameExtraRenderViewLIZLLL2.getVisibility() != 0) {
                    gameExtraRenderViewLIZLLL2.setVisibility(0);
                }
            }
            PlayerMainRenderLayoutConfig playerMainRenderLayoutConfig2 = this.LIZIZ;
            if (playerMainRenderLayoutConfig2 != null && (i = playerMainRenderLayoutConfig2.LIZJ) > 0) {
                int i3 = i + playerMainRenderLayoutConfig2.LJII;
                if (!z) {
                    i2 = c0zq9.LJI;
                }
                this.LIZ.LJJIII().LJFF.setValue(Integer.valueOf(i3 + i2));
            }
            this.LIZ.LJJIII().LIZ.setValue(Integer.valueOf(c0zq9.LIZ));
        }
    }

    @Override // X.C0ZQK
    public final PlayerMainApplyConfig LJII(PlayerMainRenderLayoutConfig mainConfig) {
        boolean z;
        float fFloatValue;
        int iRoundToInt;
        FrameLayout frameLayoutLIZIZ;
        PlayerMainRenderLayoutConfig playerMainRenderLayoutConfig;
        boolean z2;
        float fLIZIZ;
        boolean z3;
        PlayerMainRenderLayoutConfig playerMainRenderLayoutConfig2;
        Intrinsics.checkNotNullParameter(mainConfig, "mainConfig");
        Float fValueOf = Float.valueOf(mainConfig.LJFF);
        float fFloatValue2 = fValueOf.floatValue();
        boolean z4 = false;
        if (!Float.isNaN(fFloatValue2) && fFloatValue2 > 0.0f) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            fValueOf = null;
        }
        float fFloatValue3 = 1.0f;
        if (fValueOf != null) {
            fFloatValue = fValueOf.floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        PlayerExtraRenderInfo playerExtraRenderInfo = this.LIZ.LJFF;
        if (mainConfig.LJ) {
            int i = mainConfig.LIZIZ - mainConfig.LIZJ;
            if (playerExtraRenderInfo.LIZIZ()) {
                fLIZIZ = mainConfig.LIZ / 3.0f;
            } else {
                fLIZIZ = (mainConfig.LIZ / 4.0f) + C0ZP9.LIZIZ(48);
            }
            float f = i - fLIZIZ;
            int iRoundToInt2 = mainConfig.LIZ;
            if (iRoundToInt2 * fFloatValue > f) {
                FrameLayout frameLayoutLIZIZ2 = LIZIZ();
                if ((frameLayoutLIZIZ2 != null && frameLayoutLIZIZ2.getChildCount() == 0) || ((playerMainRenderLayoutConfig2 = this.LIZIZ) != null && !playerMainRenderLayoutConfig2.LJ)) {
                    z4 = true;
                }
                iRoundToInt2 = MathKt__MathJVMKt.roundToInt((mainConfig.LIZ * 3) / 4.0f);
                z3 = true;
            } else {
                z3 = false;
            }
            return new PlayerMainApplyConfig(0, 3, iRoundToInt2, MathKt__MathJVMKt.roundToInt(iRoundToInt2 * fFloatValue), z4, z3, 0, null, 192);
        }
        C0ZP7 c0zp7 = playerExtraRenderInfo.LIZJ;
        Float fValueOf2 = Float.valueOf(c0zp7.LJ / c0zp7.LIZLLL);
        if (!Float.isNaN(fValueOf2.floatValue())) {
            fFloatValue3 = fValueOf2.floatValue();
        }
        float f2 = mainConfig.LIZ;
        float f3 = f2 / 4.0f;
        float f4 = f2 - f3;
        float f5 = mainConfig.LIZIZ;
        float f6 = f5 / f4;
        int iRoundToInt3 = MathKt__MathJVMKt.roundToInt(f5 / fFloatValue);
        int i2 = mainConfig.LIZ - iRoundToInt3;
        if (fFloatValue > f6 && i2 > f3) {
            if (playerExtraRenderInfo.LIZIZ()) {
                f3 = mainConfig.LIZIZ / fFloatValue3;
            }
            if (iRoundToInt3 + f3 < mainConfig.LIZ) {
                iRoundToInt = ((mainConfig.LIZ - iRoundToInt3) - MathKt__MathJVMKt.roundToInt(f3)) / 2;
            }
            int iRoundToInt4 = MathKt__MathJVMKt.roundToInt(iRoundToInt3 * fFloatValue);
            frameLayoutLIZIZ = LIZIZ();
            if ((frameLayoutLIZIZ == null && frameLayoutLIZIZ.getChildCount() == 0) || ((playerMainRenderLayoutConfig = this.LIZIZ) != null && playerMainRenderLayoutConfig.LJ)) {
                z2 = true;
            }
            return new PlayerMainApplyConfig(iRoundToInt, 19, iRoundToInt3, iRoundToInt4, z2, true, 0, null, 192);
        }
        iRoundToInt3 = MathKt__MathJVMKt.roundToInt(f4);
        iRoundToInt = 0;
        int iRoundToInt42 = MathKt__MathJVMKt.roundToInt(iRoundToInt3 * fFloatValue);
        frameLayoutLIZIZ = LIZIZ();
        z2 = frameLayoutLIZIZ == null ? false : false;
        return new PlayerMainApplyConfig(iRoundToInt, 19, iRoundToInt3, iRoundToInt42, z2, true, 0, null, 192);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a3, code lost:
    
        if (r9 != false) goto L34;
     */
    @Override // X.C0ZQK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.android.livesdkapi.model.PlayerMainApplyConfig LJIIJJI(com.bytedance.android.livesdkapi.model.PlayerMainRenderLayoutConfig r20) {
        /*
            Method dump skipped, instructions count: 375
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.player.extrarender.game.GameExtraRenderViewManager.LJIIJJI(com.bytedance.android.livesdkapi.model.PlayerMainRenderLayoutConfig):com.bytedance.android.livesdkapi.model.PlayerMainApplyConfig");
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0228 A[PHI: r5 r6 r8 r9 r13 r18
      0x0228: PHI (r5v23 int) = (r5v25 int), (r5v25 int), (r5v30 int) binds: [B:48:0x0120, B:50:0x0126, B:82:0x0221] A[DONT_GENERATE, DONT_INLINE]
      0x0228: PHI (r6v20 int) = (r6v22 int), (r6v22 int), (r6v24 int) binds: [B:48:0x0120, B:50:0x0126, B:82:0x0221] A[DONT_GENERATE, DONT_INLINE]
      0x0228: PHI (r8v19 int) = (r8v25 int), (r8v25 int), (r8v31 int) binds: [B:48:0x0120, B:50:0x0126, B:82:0x0221] A[DONT_GENERATE, DONT_INLINE]
      0x0228: PHI (r9v10 int) = (r9v12 int), (r9v12 int), (r9v20 int) binds: [B:48:0x0120, B:50:0x0126, B:82:0x0221] A[DONT_GENERATE, DONT_INLINE]
      0x0228: PHI (r13v4 int) = (r13v6 int), (r13v6 int), (r13v8 int) binds: [B:48:0x0120, B:50:0x0126, B:82:0x0221] A[DONT_GENERATE, DONT_INLINE]
      0x0228: PHI (r18v1 int) = (r18v3 int), (r18v3 int), (r18v4 int) binds: [B:48:0x0120, B:50:0x0126, B:82:0x0221] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIIZ(com.bytedance.android.livesdkapi.model.PlayerMainRenderLayoutConfig r25) {
        /*
            Method dump skipped, instructions count: 1154
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.player.extrarender.game.GameExtraRenderViewManager.LJIIIZ(com.bytedance.android.livesdkapi.model.PlayerMainRenderLayoutConfig):boolean");
    }

    @Override // X.C0ZQK
    public final void LJ(PlayerMainRenderLayoutConfig mainConfig, C0ZQ9 c0zq9) {
        Intrinsics.checkNotNullParameter(mainConfig, "mainConfig");
        if (c0zq9 == null) {
            this.LIZIZ = mainConfig;
            LJIIIZ(mainConfig);
        } else {
            LJI(c0zq9);
        }
    }

    @Override // X.C0ZQJ
    public final void LJIJI(boolean z, boolean z2) {
        Integer numValueOf;
        boolean z3;
        GameExtraRenderView gameExtraRenderViewLIZLLL;
        if (!z2) {
            return;
        }
        ExtraRenderController extraRenderController = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("invisible extraRenderView@");
        GameExtraRenderView gameExtraRenderViewLIZLLL2 = LIZLLL();
        if (gameExtraRenderViewLIZLLL2 != null) {
            numValueOf = Integer.valueOf(gameExtraRenderViewLIZLLL2.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        extraRenderController.LJJ(StringBuilderCache.release(sb), false);
        GameExtraRenderView gameExtraRenderViewLIZLLL3 = LIZLLL();
        if (gameExtraRenderViewLIZLLL3 != null && gameExtraRenderViewLIZLLL3.getVisibility() == 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3 && !z) {
            GameExtraRenderView gameExtraRenderViewLIZLLL4 = LIZLLL();
            if (gameExtraRenderViewLIZLLL4 != null) {
                gameExtraRenderViewLIZLLL4.setVisibility(4);
                return;
            }
            return;
        }
        GameExtraRenderView gameExtraRenderViewLIZLLL5 = LIZLLL();
        if (gameExtraRenderViewLIZLLL5 == null || gameExtraRenderViewLIZLLL5.getVisibility() != 4 || !z || (gameExtraRenderViewLIZLLL = LIZLLL()) == null) {
            return;
        }
        gameExtraRenderViewLIZLLL.setVisibility(0);
    }
}
