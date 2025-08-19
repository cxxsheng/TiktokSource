package com.bytedance.android.livesdk.player.extrarender.multirender;

import X.C0UZL;
import X.C0ZP4;
import X.C0ZP7;
import X.C0ZPH;
import X.C0ZPO;
import X.C903140ZOj;
import X.C903210ZOq;
import X.C903440ZPn;
import X.C903450ZPo;
import X.C903550ZPy;
import X.C905480ZXj;
import X.C905720ZYh;
import X.InterfaceC903120ZOh;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.player.LivePlayerAppLogger;
import com.bytedance.android.livesdk.player.LivePlayerClient;
import com.bytedance.android.livesdkapi.model.PlayerMainApplyConfig;
import com.bytedance.android.livesdkapi.roomplayer.IPlayerLogger;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class MultiRenderController implements InterfaceC903120ZOh {
    public final C905480ZXj LIZ;
    public final LivePlayerClient LIZIZ;
    public final Lazy LIZJ;
    public boolean LIZLLL;
    public final C0UZL LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;

    @Override // X.InterfaceC903120ZOh
    public final C0UZL LIZIZ() {
        return this.LJ;
    }

    @Override // X.InterfaceC903120ZOh
    public final boolean isEnable() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC903120ZOh
    public final C903450ZPo LIZLLL() {
        return LJIIIIZZ();
    }

    public final C903450ZPo LJIIIIZZ() {
        return (C903450ZPo) this.LJFF.getValue();
    }

    @Override // X.InterfaceC903120ZOh
    public final Map<String, String> LJ() {
        Integer numValueOf;
        Map<String, String> mapMapOf;
        C903140ZOj c903140ZOj = this.LJ.LIZ;
        if (c903140ZOj == null || (numValueOf = Integer.valueOf(c903140ZOj.LIZ)) == null || (mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("game_display_scene", String.valueOf(numValueOf.intValue())))) == null) {
            return MapsKt__MapsKt.emptyMap();
        }
        return mapMapOf;
    }

    @Override // X.InterfaceC903120ZOh
    public final void LIZ() {
        if (!this.LIZLLL) {
            return;
        }
        LJIIIZ("disable multi render!", true);
        this.LIZLLL = false;
        C0UZL c0uzl = this.LJ;
        c0uzl.LIZ = null;
        c0uzl.LIZIZ = new LinkedHashMap();
        MultiRenderInfoHandler multiRenderInfoHandler = (MultiRenderInfoHandler) this.LJII.getValue();
        multiRenderInfoHandler.LIZJ = null;
        LivePlayerClient livePlayerClient = multiRenderInfoHandler.LIZ.LIZ.g;
        livePlayerClient.getEventHub().getStartPullStream().removeObserver(multiRenderInfoHandler.LIZLLL);
        livePlayerClient.getEventHub().getPlayPrepared().removeObserver(multiRenderInfoHandler.LJ);
        livePlayerClient.getEventHub().getPlaying().removeObserver(multiRenderInfoHandler.LJFF);
        livePlayerClient.getEventHub().getStopped().removeObserver(multiRenderInfoHandler.LJI);
        livePlayerClient.getEventHub().getReleased().removeObserver(multiRenderInfoHandler.LJII);
        multiRenderInfoHandler.LIZIZ(new C0ZPO(0.0f, 0.0f, 1.0f, 1.0f), 0);
        C903550ZPy.LJ(0L, true, true, new ALambdaS853S0100000_22(multiRenderInfoHandler, 427), 1);
        C903440ZPn c903440ZPn = (C903440ZPn) this.LJI.getValue();
        MultiRenderView multiRenderViewLIZIZ = c903440ZPn.LIZIZ();
        if (multiRenderViewLIZIZ != null) {
            LivePlayerView livePlayerViewLIZ = c903440ZPn.LIZ();
            if (livePlayerViewLIZ != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(livePlayerViewLIZ, multiRenderViewLIZIZ);
            }
            LivePlayerView livePlayerViewLIZ2 = c903440ZPn.LIZ();
            if (livePlayerViewLIZ2 != null) {
                livePlayerViewLIZ2.setExtraRenderView(null);
            }
        }
        C903450ZPo c903450ZPoLJIIIIZZ = LJIIIIZZ();
        c903450ZPoLJIIIIZZ.LIZ.setValue(Boolean.FALSE);
        c903450ZPoLJIIIIZZ.LIZIZ.setValue(0);
    }

    public final void LJII(boolean z) {
        ((MultiRenderInfoHandler) this.LJII.getValue()).LIZLLL(this.LJ.LIZ, "directSetCropParams", z);
    }

    @Override // X.InterfaceC903120ZOh
    public final void LIZJ(int i) {
        boolean z;
        C903440ZPn c903440ZPn = (C903440ZPn) this.LJI.getValue();
        Map<Integer, C0ZP7> mapLIZ = c903440ZPn.LIZ.LJ.LIZ();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((LinkedHashMap) mapLIZ).entrySet()) {
            ((Number) entry.getKey()).intValue();
            linkedHashMap.put(entry.getKey(), entry.getValue());
        }
        boolean z2 = false;
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            int iIntValue = ((Number) entry2.getKey()).intValue();
            C0ZP7 c0zp7 = (C0ZP7) entry2.getValue();
            MultiRenderView multiRenderViewLIZIZ = c903440ZPn.LIZIZ();
            if (multiRenderViewLIZIZ != null) {
                IRenderView iRenderView = (IRenderView) ((LinkedHashMap) multiRenderViewLIZIZ.d).get(Integer.valueOf(iIntValue));
                if (iRenderView != null && iRenderView.getVisibility() != i) {
                    iRenderView.setVisibility(i);
                    z2 = true;
                    if (i != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    c0zp7.LJI = z;
                    MultiRenderController multiRenderController = c903440ZPn.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("set render_");
                    sb.append(iIntValue);
                    sb.append('@');
                    sb.append(iRenderView.hashCode());
                    sb.append(" visibility: ");
                    sb.append(i);
                    multiRenderController.LJIIIZ(StringBuilderCache.release(sb), false);
                }
            }
        }
        if (z2) {
            c903440ZPn.LIZJ();
        }
    }

    public MultiRenderController(C905480ZXj playerContext, LivePlayerClient client) {
        Intrinsics.checkNotNullParameter(playerContext, "playerContext");
        Intrinsics.checkNotNullParameter(client, "client");
        this.LIZ = playerContext;
        this.LIZIZ = client;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(537));
        this.LJ = new C0UZL(new LinkedHashMap());
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(536));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 426));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 425));
    }

    public final void LJIIIZ(String msg, boolean z) {
        String strRelease;
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(msg);
        if (z) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" |room@");
            sb2.append(this.LIZIZ.getIdentifier());
            sb2.append(", client@");
            sb2.append(this.LIZIZ.hashCode());
            strRelease = StringBuilderCache.release(sb2);
        } else {
            strRelease = "";
        }
        sb.append(strRelease);
        String strRelease2 = StringBuilderCache.release(sb);
        IPlayerLogger iPlayerLoggerLogger = this.LIZIZ.logger();
        if (iPlayerLoggerLogger != null) {
            iPlayerLoggerLogger.logExtraRender(strRelease2);
        }
    }

    @Override // X.InterfaceC903120ZOh
    public final void LJFF(C903140ZOj display, String from) {
        LivePlayerAppLogger livePlayerAppLogger;
        Intrinsics.checkNotNullParameter(display, "display");
        Intrinsics.checkNotNullParameter(from, "from");
        if (!this.LIZLLL && !this.LIZLLL) {
            LJIIIZ("enable multi render!", true);
            this.LIZLLL = true;
            this.LJ.LIZ = display;
            MultiRenderInfoHandler multiRenderInfoHandler = (MultiRenderInfoHandler) this.LJII.getValue();
            multiRenderInfoHandler.LJIIIZ = true;
            LivePlayerClient livePlayerClient = multiRenderInfoHandler.LIZ.LIZ.g;
            livePlayerClient.getEventHub().getStartPullStream().observeForever(multiRenderInfoHandler.LIZLLL);
            livePlayerClient.getEventHub().getPlayPrepared().observeForever(multiRenderInfoHandler.LJ);
            livePlayerClient.getEventHub().getPlaying().observeForever(multiRenderInfoHandler.LJFF);
            livePlayerClient.getEventHub().getStopped().observeForever(multiRenderInfoHandler.LJI);
            livePlayerClient.getEventHub().getReleased().observeForever(multiRenderInfoHandler.LJII);
            livePlayerClient.getEventHub().getSceneChange().observeForever(multiRenderInfoHandler.LJIIIIZZ);
            C905720ZYh livePlayerLogger$live_player_impl_release = this.LIZIZ.getLivePlayerLogger$live_player_impl_release();
            if (livePlayerLogger$live_player_impl_release != null && (livePlayerAppLogger = livePlayerLogger$live_player_impl_release.LIZ) != null) {
                livePlayerAppLogger.LJIIIZ("extra_render_type", "0");
            }
        }
        ((MultiRenderInfoHandler) this.LJII.getValue()).LIZLLL(display, from, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC903120ZOh
    public final PlayerMainApplyConfig LJI(C0ZP4 useScene, C903210ZOq multiLayoutData, String from) {
        View selfView;
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(useScene, "useScene");
        Intrinsics.checkNotNullParameter(multiLayoutData, "multiLayoutData");
        Intrinsics.checkNotNullParameter(from, "from");
        if (this.LIZLLL) {
            C903440ZPn c903440ZPn = (C903440ZPn) this.LJI.getValue();
            c903440ZPn.getClass();
            int i = 0;
            if (!Intrinsics.areEqual(c903440ZPn.LIZ.LIZIZ.context().LIZJ, useScene)) {
                MultiRenderController multiRenderController = c903440ZPn.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("apply config fail! by scene ");
                sb.append(useScene);
                sb.append(" not match current scene ");
                sb.append(c903440ZPn.LIZ.LIZIZ.context().LIZJ);
                sb.append('!');
                multiRenderController.LJIIIZ(StringBuilderCache.release(sb), false);
            } else {
                MultiRenderView multiRenderViewLIZIZ = c903440ZPn.LIZIZ();
                if (multiRenderViewLIZIZ != null) {
                    C903140ZOj c903140ZOj = multiRenderViewLIZIZ.getController().LJ.LIZ;
                    if (c903140ZOj != null) {
                        boolean z3 = false;
                        PlayerMainApplyConfig playerMainApplyConfig = null;
                        for (Map.Entry<Integer, C0ZPH> entry : c903140ZOj.LJFF.entrySet()) {
                            int iIntValue = entry.getKey().intValue();
                            C0ZPH value = entry.getValue();
                            C0ZP7 c0zp7 = multiRenderViewLIZIZ.getController().LJ.LIZIZ.get(Integer.valueOf(iIntValue));
                            if (c0zp7 != null) {
                                C0ZPO c0zpo = value.LIZJ;
                                c0zp7.LIZIZ = (int) (c0zpo.LIZJ * multiLayoutData.LIZ);
                                c0zp7.LIZJ = (int) (c0zpo.LIZLLL * multiLayoutData.LIZIZ);
                                Pair pair = TuplesKt.to(Integer.valueOf(multiLayoutData.LIZJ), Integer.valueOf(multiLayoutData.LIZLLL));
                                int iIntValue2 = ((Number) pair.getFirst()).intValue();
                                int iIntValue3 = ((Number) pair.getSecond()).intValue();
                                int i2 = ((int) (c0zpo.LIZ * multiLayoutData.LIZ)) + iIntValue2;
                                int i3 = ((int) (c0zpo.LIZIZ * multiLayoutData.LIZIZ)) + iIntValue3;
                                c0zp7.LJFF = new Rect(i2, i3, i, i);
                                if (iIntValue == 0) {
                                    playerMainApplyConfig = new PlayerMainApplyConfig(i2, 51, c0zp7.LIZIZ, c0zp7.LIZJ, i, i, i3, null, 176);
                                } else {
                                    MultiRenderView multiRenderViewLIZIZ2 = c903440ZPn.LIZIZ();
                                    if (multiRenderViewLIZIZ2 != null) {
                                        IRenderView iRenderView = (IRenderView) ((LinkedHashMap) multiRenderViewLIZIZ2.d).get(Integer.valueOf(iIntValue));
                                        if (iRenderView != null && (selfView = iRenderView.getSelfView()) != null) {
                                            ViewGroup.LayoutParams layoutParams = selfView.getLayoutParams();
                                            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                                            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                                            int i4 = c0zp7.LIZIZ;
                                            if (i4 != layoutParams2.width) {
                                                layoutParams2.width = i4;
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            int i5 = c0zp7.LIZJ;
                                            if (i5 != layoutParams2.height) {
                                                layoutParams2.height = i5;
                                                z = true;
                                            }
                                            Rect rect = c0zp7.LJFF;
                                            int i6 = rect.top;
                                            if (i6 != layoutParams2.topMargin) {
                                                layoutParams2.topMargin = i6;
                                                z = true;
                                            }
                                            int i7 = rect.left;
                                            if (i7 != layoutParams2.leftMargin) {
                                                layoutParams2.leftMargin = i7;
                                                z = true;
                                            }
                                            if (selfView.getScaleX() == 1.0f) {
                                                z2 = false;
                                            } else {
                                                selfView.setScaleX(1.0f);
                                                z2 = true;
                                            }
                                            if (selfView.getScaleY() != 1.0f) {
                                                selfView.setScaleY(1.0f);
                                                z2 = true;
                                            }
                                            if (z) {
                                                MultiRenderController multiRenderController2 = c903440ZPn.LIZ;
                                                StringBuilder sb2 = StringBuilderCache.get();
                                                sb2.append("apply config success! render_");
                                                sb2.append(iIntValue);
                                                sb2.append('@');
                                                sb2.append(selfView.hashCode());
                                                sb2.append(", config: ");
                                                sb2.append(c0zp7);
                                                multiRenderController2.LJIIIZ(StringBuilderCache.release(sb2), false);
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(selfView, layoutParams2);
                                                z3 = true;
                                            } else if (z2) {
                                                selfView.invalidate();
                                            }
                                        }
                                    }
                                }
                            }
                            i = 0;
                        }
                        c903440ZPn.LIZJ();
                        if (!z3) {
                            return playerMainApplyConfig;
                        }
                        MultiRenderController controller = multiRenderViewLIZIZ.getController();
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("update multi render from: ");
                        sb3.append(from);
                        sb3.append(", layout: ");
                        sb3.append(multiLayoutData);
                        controller.LJIIIZ(StringBuilderCache.release(sb3), false);
                        return playerMainApplyConfig;
                    }
                } else {
                    c903440ZPn.LIZ.LJIIIZ("render not ready!", false);
                }
            }
        }
        return null;
    }
}
