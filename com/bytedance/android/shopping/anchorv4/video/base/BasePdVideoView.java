package com.bytedance.android.shopping.anchorv4.video.base;

import X.AbstractC329930Cpo;
import X.C0XNL;
import X.C14BO;
import X.C14BP;
import X.C329630CpK;
import X.C329960Cpr;
import X.C329990Cpu;
import X.C330000Cpv;
import X.InterfaceC330010Cpw;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.bytedance.android.ec.host.api.player.IPlayAbility;
import com.bytedance.android.ec.host.api.player.PlayInfo;
import com.bytedance.android.ec.host.api.player.PlayListener;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.detail.widget.playerblock.PlayAbilityUtil;
import com.bytedance.android.shopping.anchorv3.detail.widget.playerblock.PlayerViewScene;
import com.bytedance.android.shopping.api.video.AVScene;
import com.bytedance.android.shopping.api.video.ECPlayerOptions;
import com.bytedance.android.shopping.api.video.IECVideoPlayer;
import com.bytedance.android.shopping.api.video.ScaleType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public class BasePdVideoView extends FrameLayout implements PlayListener, C14BP {
    public AVScene a;
    public boolean b;
    public final C329990Cpu c;
    public final Set<PlayListener> d;
    public final C329960Cpr e;
    public long f;
    public Float g;
    public C329630CpK h;

    @Override // com.bytedance.android.ec.host.api.player.PlayListener
    public final void onCallCompleted() {
        PlayListener.DefaultImpls.onCallCompleted(this);
    }

    private final IPlayAbility getPlayAbility() {
        return this.c.LIZ;
    }

    public final AbstractC329930Cpo getActiveShareHandle() {
        return this.c.LIZIZ;
    }

    public final AbstractC329930Cpo getSharePlayer() {
        return getActiveShareHandle();
    }

    public final long LJ() {
        long j = this.f;
        this.f = 0L;
        if (j <= 0) {
            return 0L;
        }
        return System.currentTimeMillis() - j;
    }

    public final boolean LJFF() {
        IPlayAbility playAbility = getPlayAbility();
        if (playAbility != null) {
            return playAbility.isMute();
        }
        return true;
    }

    public final boolean LJI() {
        IPlayAbility playAbility = getPlayAbility();
        if (playAbility == null || !playAbility.isPlaying()) {
            return false;
        }
        return true;
    }

    public final void LJII() {
        IPlayAbility playAbility = getPlayAbility();
        if (playAbility != null) {
            playAbility.pause();
        }
    }

    public final int getCurrentPosition() {
        IPlayAbility playAbility = getPlayAbility();
        if (playAbility != null) {
            return playAbility.getCurrentPosition();
        }
        return 0;
    }

    public final Object getPlayer() {
        IPlayAbility playAbility = getPlayAbility();
        if (playAbility != null) {
            return playAbility.getPlayer();
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.b) {
            LJIIIZ(null);
        }
    }

    public final void LJIIJJI() {
        ViewParent parent;
        IPlayAbility playAbility;
        View view;
        IPlayAbility playAbility2 = getPlayAbility();
        if (playAbility2 != null && (view = playAbility2.view()) != null) {
            parent = view.getParent();
        } else {
            parent = null;
        }
        if (Intrinsics.areEqual(parent, this) && (playAbility = getPlayAbility()) != null) {
            playAbility.detachParent();
        }
    }

    public final void LJIILIIL() {
        ViewParent parent;
        View view;
        if (!LJI()) {
            IPlayAbility playAbility = getPlayAbility();
            if (playAbility != null && (view = playAbility.view()) != null) {
                parent = view.getParent();
            } else {
                parent = null;
            }
            if (Intrinsics.areEqual(parent, this)) {
                IPlayAbility playAbility2 = getPlayAbility();
                if (playAbility2 != null) {
                    playAbility2.play();
                    return;
                }
                return;
            }
            IPlayAbility playAbility3 = getPlayAbility();
            if (playAbility3 == null) {
                return;
            }
            playAbility3.attachParentAndPlay();
        }
    }

    @Override // com.bytedance.android.ec.host.api.player.PlayListener
    public final void onBuffering(boolean z) {
        PlayListener.DefaultImpls.onBuffering(this, z);
    }

    @Override // com.bytedance.android.ec.host.api.player.PlayListener
    public final void onPlayCompleted(String str) {
        PlayListener.DefaultImpls.onPlayCompleted(this, str);
    }

    @Override // com.bytedance.android.ec.host.api.player.PlayListener
    public final void onPlayCompletedFirstTime(String str) {
        PlayListener.DefaultImpls.onPlayCompletedFirstTime(this, str);
    }

    @Override // com.bytedance.android.ec.host.api.player.PlayListener
    public final void onPlayPrepare(String str) {
        PlayListener.DefaultImpls.onPlayPrepare(this, str);
    }

    @Override // com.bytedance.android.ec.host.api.player.PlayListener
    public final void onPlayProgressChange(float f) {
        PlayListener.DefaultImpls.onPlayProgressChange(this, f);
    }

    public final void setMuteState(boolean z) {
        IPlayAbility playAbility = getPlayAbility();
        if (playAbility != null) {
            playAbility.toggleAudio(z);
        }
    }

    @Override // X.C14BP
    public final void LIZ(IPlayAbility ability) {
        Intrinsics.checkNotNullParameter(ability, "ability");
        Iterator<PlayListener> it = this.d.iterator();
        while (it.hasNext()) {
            ability.addListener(it.next());
        }
    }

    @Override // X.C14BP
    public final void LIZIZ(IPlayAbility ability) {
        Intrinsics.checkNotNullParameter(ability, "ability");
        Iterator<PlayListener> it = this.d.iterator();
        while (it.hasNext()) {
            ability.removeListener(it.next());
        }
    }

    public final void LIZJ(PlayListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.d.add(listener);
        IPlayAbility playAbility = getPlayAbility();
        if (playAbility != null) {
            playAbility.addListener(listener);
        }
    }

    public final void LJIIJ(PlayListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.d.remove(listener);
        IPlayAbility playAbility = getPlayAbility();
        if (playAbility != null) {
            playAbility.removeListener(listener);
        }
    }

    @Override // com.bytedance.android.ec.host.api.player.PlayListener
    public final void onRenderFirstFrame(String str) {
        PlayListener.DefaultImpls.onRenderFirstFrame(this, str);
        this.f = System.currentTimeMillis();
        Float f = this.g;
        if (f != null) {
            LJIIL(f.floatValue());
            this.g = null;
        }
    }

    @Override // com.bytedance.android.ec.host.api.player.PlayListener
    public final void onResumePlay(String str) {
        PlayListener.DefaultImpls.onResumePlay(this, str);
        this.f = System.currentTimeMillis();
        Float f = this.g;
        if (f != null) {
            LJIIL(f.floatValue());
            this.g = null;
        }
    }

    public final void LJIIIZ(Boolean bool) {
        if (getActiveShareHandle() != null) {
            LJIIIIZZ(bool);
            return;
        }
        if (getPlayAbility() == null) {
            return;
        }
        LJIIJJI();
        IPlayAbility playAbility = getPlayAbility();
        if (playAbility != null) {
            playAbility.release();
        }
        this.c.LIZ = null;
    }

    public final void LJIIL(float f) {
        IPlayAbility playAbility;
        if (LJI() || ((playAbility = getPlayAbility()) != null && playAbility.getCurrentPosition() > 0)) {
            IPlayAbility playAbility2 = getPlayAbility();
            if (playAbility2 != null) {
                playAbility2.seek(f);
                return;
            }
            return;
        }
        this.g = Float.valueOf(f);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vi.ba.BasePdVideoView", "com_bytedance_android_shopping_anchorv4_video_base_BasePdVideoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJIIIIZZ(Boolean bool) {
        boolean zLJI;
        InterfaceC330010Cpw interfaceC330010Cpw;
        boolean zLJI2;
        if (getActiveShareHandle() != null) {
            AbstractC329930Cpo activeShareHandle = getActiveShareHandle();
            if (activeShareHandle != null && activeShareHandle.LIZIZ != null) {
                AbstractC329930Cpo activeShareHandle2 = getActiveShareHandle();
                if (activeShareHandle2 != null) {
                    C329960Cpr record = this.e;
                    if (bool != null) {
                        zLJI2 = bool.booleanValue();
                    } else {
                        zLJI2 = LJI();
                    }
                    Boolean boolValueOf = Boolean.valueOf(zLJI2);
                    Intrinsics.checkNotNullParameter(record, "record");
                    if (Intrinsics.areEqual(record, activeShareHandle2.LIZLLL) && activeShareHandle2.LIZ(activeShareHandle2.LIZIZ)) {
                        activeShareHandle2.LIZLLL = null;
                        activeShareHandle2.LIZJ = null;
                        activeShareHandle2.LIZJ(activeShareHandle2.LIZIZ, Intrinsics.areEqual(boolValueOf, Boolean.TRUE));
                    }
                }
                this.c.LIZIZ = null;
                LJIIJJI();
                this.c.LIZ = null;
                return;
            }
            IPlayAbility playAbility = getPlayAbility();
            if ((playAbility instanceof InterfaceC330010Cpw) && (interfaceC330010Cpw = (InterfaceC330010Cpw) playAbility) != null) {
                interfaceC330010Cpw.LIZJ();
            }
            AbstractC329930Cpo activeShareHandle3 = getActiveShareHandle();
            if (activeShareHandle3 != null) {
                C329960Cpr c329960Cpr = this.e;
                if (bool != null) {
                    zLJI = bool.booleanValue();
                } else {
                    zLJI = LJI();
                }
                activeShareHandle3.LJFF(c329960Cpr, Boolean.valueOf(zLJI));
            }
            this.c.LIZIZ = null;
        }
    }

    public final void setScaleType(ScaleType scaleType) {
        Integer numLJIIIZ;
        double d;
        double d2;
        C14BO c14bo;
        C14BO c14bo2;
        Intrinsics.checkNotNullParameter(scaleType, "scaleType");
        ScaleType scaleType2 = ScaleType.FIT_CENTER;
        Integer numLIZJ = null;
        double d3 = 1.0d;
        Double dValueOf = Double.valueOf(1.0d);
        double d4 = 0.0d;
        Double dValueOf2 = Double.valueOf(0.0d);
        if (scaleType == scaleType2) {
            if (getPlayAbility() instanceof C14BO) {
                IPlayAbility playAbility = getPlayAbility();
                if ((playAbility instanceof C14BO) && (c14bo2 = (C14BO) playAbility) != null) {
                    c14bo2.LJI(scaleType2);
                    return;
                }
                return;
            }
            IPlayAbility playAbility2 = getPlayAbility();
            if (playAbility2 == null) {
                return;
            }
            playAbility2.setTextureCropStrategy(0, dValueOf2, dValueOf, dValueOf2, dValueOf);
            return;
        }
        ScaleType scaleType3 = ScaleType.CENTER_CROP;
        if (scaleType != scaleType3) {
            return;
        }
        if (getPlayAbility() instanceof C14BO) {
            IPlayAbility playAbility3 = getPlayAbility();
            if (!(playAbility3 instanceof C14BO) || (c14bo = (C14BO) playAbility3) == null) {
                return;
            }
            c14bo.LJI(scaleType3);
            return;
        }
        C329630CpK c329630CpK = this.h;
        if (c329630CpK != null) {
            numLJIIIZ = c329630CpK.LJIIIZ();
        } else {
            numLJIIIZ = null;
        }
        C329630CpK c329630CpK2 = this.h;
        if (c329630CpK2 != null) {
            numLIZJ = c329630CpK2.LIZJ();
        }
        if (numLJIIIZ == null || numLIZJ == null || numLJIIIZ.intValue() <= 0 || numLIZJ.intValue() <= 0) {
            return;
        }
        if (numLJIIIZ.intValue() > numLIZJ.intValue()) {
            double dIntValue = (numLIZJ.intValue() / numLJIIIZ.intValue()) / 2;
            d4 = 0.5d - dIntValue;
            d3 = dIntValue + 0.5d;
            d = 0.0d;
            d2 = 1.0d;
        } else {
            double dIntValue2 = (numLJIIIZ.intValue() / numLIZJ.intValue()) / 2;
            d = 0.5d - dIntValue2;
            d2 = dIntValue2 + 0.5d;
        }
        IPlayAbility playAbility4 = getPlayAbility();
        if (playAbility4 == null) {
            return;
        }
        playAbility4.setTextureCropStrategy(2, Double.valueOf(d4), Double.valueOf(d3), Double.valueOf(d), Double.valueOf(d2));
    }

    @Override // com.bytedance.android.ec.host.api.player.PlayListener
    public final void onPausePlay(String str, boolean z) {
        PlayListener.DefaultImpls.onPausePlay(this, str, z);
    }

    @Override // com.bytedance.android.ec.host.api.player.PlayListener
    public final void onPlayFailed(String str, String str2) {
        PlayListener.DefaultImpls.onPlayFailed(this, str, str2);
    }

    @Override // com.bytedance.android.ec.host.api.player.PlayListener
    public final void onRetryOnError(String str, String str2) {
        PlayListener.DefaultImpls.onRetryOnError(this, str, str2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0Cpr] */
    public BasePdVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = new C329990Cpu();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(this);
        this.d = linkedHashSet;
        this.e = new C330000Cpv() { // from class: X.0Cpr
            @Override // X.C330000Cpv
            public final void LIZ(AbstractC329930Cpo handle) {
                Intrinsics.checkNotNullParameter(handle, "handle");
                if (Intrinsics.areEqual(handle, this.LIZ.getActiveShareHandle())) {
                    this.LIZ.LJIIIIZZ(null);
                }
            }
        };
    }

    public final void LIZLLL(C329630CpK model, ECPlayerOptions playerOptions, AbstractC329930Cpo abstractC329930Cpo) {
        IECVideoPlayer iECVideoPlayerLJI;
        InterfaceC330010Cpw interfaceC330010Cpw;
        InterfaceC330010Cpw interfaceC330010Cpw2;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(playerOptions, "playerOptions");
        AVScene aVScene = this.a;
        if (aVScene != null) {
            this.h = model;
            PlayInfo playInfo = model.LIZ;
            if (playInfo != null) {
                playInfo.setRepeat(playerOptions.getLoop());
            }
            Set<PlayListener> listeners = null;
            if (abstractC329930Cpo != null) {
                if (Intrinsics.areEqual(getActiveShareHandle(), abstractC329930Cpo)) {
                    return;
                }
                if (abstractC329930Cpo.LIZIZ != null) {
                    C329960Cpr record = this.e;
                    Intrinsics.checkNotNullParameter(record, "record");
                    C330000Cpv c330000Cpv = abstractC329930Cpo.LIZLLL;
                    if (c330000Cpv != null) {
                        c330000Cpv.LIZ(abstractC329930Cpo);
                    }
                    if (abstractC329930Cpo.LIZIZ()) {
                        IPlayAbility iPlayAbility = abstractC329930Cpo.LIZIZ;
                        abstractC329930Cpo.LIZJ = iPlayAbility;
                        abstractC329930Cpo.LIZLLL = record;
                        if (iPlayAbility != null) {
                            listeners = iPlayAbility.getListeners();
                        }
                        abstractC329930Cpo.LJ = listeners;
                        if (listeners != null) {
                            for (PlayListener playListener : listeners) {
                                if (iPlayAbility != null) {
                                    iPlayAbility.removeListener(playListener);
                                }
                            }
                        }
                        IPlayAbility iPlayAbility2 = abstractC329930Cpo.LIZIZ;
                        if (iPlayAbility2 != null) {
                            LJIIIZ(Boolean.FALSE);
                            iPlayAbility2.swapParent(this, false);
                            C329990Cpu c329990Cpu = this.c;
                            c329990Cpu.LIZ = iPlayAbility2;
                            c329990Cpu.LIZIZ = abstractC329930Cpo;
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (abstractC329930Cpo.LIZ != null && (getPlayAbility() instanceof C14BO)) {
                    IECVideoPlayer iECVideoPlayerLJI2 = abstractC329930Cpo.LJI(this.e);
                    if (iECVideoPlayerLJI2 != null) {
                        LJIIIIZZ(null);
                        IPlayAbility playAbility = getPlayAbility();
                        if ((playAbility instanceof InterfaceC330010Cpw) && (interfaceC330010Cpw2 = (InterfaceC330010Cpw) playAbility) != null) {
                            interfaceC330010Cpw2.LIZIZ(iECVideoPlayerLJI2);
                        }
                        this.c.LIZIZ = abstractC329930Cpo;
                        return;
                    }
                    return;
                }
                if (abstractC329930Cpo.LIZ != null) {
                    playerOptions.setSharePlayer(true);
                }
            } else if (getActiveShareHandle() != null) {
                LJIIIIZZ(null);
            } else if (getPlayAbility() != null) {
                LJIIIZ(null);
            }
            PlayAbilityUtil playAbilityUtil = PlayAbilityUtil.LIZ;
            PlayerViewScene playerViewScene = model.LIZJ;
            playAbilityUtil.getClass();
            IPlayAbility iPlayAbilityLIZIZ = PlayAbilityUtil.LIZIZ(model, this, playerViewScene, aVScene, playerOptions);
            if (iPlayAbilityLIZIZ != null) {
                iPlayAbilityLIZIZ.addListener(this);
                this.c.LIZ = iPlayAbilityLIZIZ;
            }
            if (abstractC329930Cpo != null && abstractC329930Cpo.LIZ != null && (getPlayAbility() instanceof C14BO) && (iECVideoPlayerLJI = abstractC329930Cpo.LJI(this.e)) != null) {
                LJIIIIZZ(null);
                IPlayAbility playAbility2 = getPlayAbility();
                if ((playAbility2 instanceof InterfaceC330010Cpw) && (interfaceC330010Cpw = (InterfaceC330010Cpw) playAbility2) != null) {
                    interfaceC330010Cpw.LIZIZ(iECVideoPlayerLJI);
                }
                this.c.LIZIZ = abstractC329930Cpo;
                return;
            }
            return;
        }
        throw new IllegalStateException("call configVideo first");
    }
}
