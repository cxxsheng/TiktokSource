package com.ss.android.ugc.aweme.player.sdk.psmv3;

import X.C1298350jmY;
import X.C20072813Zb;
import X.C20100413e3;
import X.C20101413eD;
import X.C20108013fH;
import X.C20108113fI;
import X.C20110613fh;
import X.InterfaceC20076313aA;
import X.InterfaceC20093513cw;
import X.InterfaceC20099213dr;
import X.InterfaceC20108313fK;
import X.InterfaceC20110013fb;
import X.InterfaceC20110513fg;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.player.sdk.api.IPlayInfoCallback;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.api.PlayerCommand;
import com.ss.android.ugc.aweme.player.sdk.psmv3.arch.DefaultSessionProvider;
import com.ss.android.ugc.aweme.player.sdk.psmv3.control.AccelerateControl;
import com.ss.android.ugc.aweme.player.sdk.psmv3.session.PlaySessionV3;
import com.ss.android.ugc.aweme.player.sdk.v3.PlaySessionConfig;
import com.ss.android.ugc.aweme.player.sdk.windowfocus.IWindowFocusTransmitter;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.model.PlayerConfig;
import com.ss.android.ugc.playerkit.model.PrepareData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS117S0400000_40;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class PlaySessionManagerV3 implements InterfaceC20076313aA {
    public final PlayerConfig.Type LIZ;
    public final PlaySessionConfig LIZIZ;
    public final InterfaceC20093513cw LIZJ;
    public PlaySessionV3 LIZLLL;
    public final Lazy LJ;
    public final Function0<Unit> LJFF;
    public final int LJI;
    public final ArrayList<InterfaceC20108313fK> LJII;
    public final ArrayList<InterfaceC20110013fb> LJIIIIZZ;
    public final ArrayList<InterfaceC20110513fg> LJIIIZ;
    public IPlayInfoCallback LJIIJ;
    public final C20100413e3 LJIIJJI;

    @Override // X.InterfaceC20076313aA
    public final /* bridge */ /* synthetic */ C20072813Zb LJIIIZ() {
        return null;
    }

    @Override // X.InterfaceC20076313aA
    public final C20072813Zb LIZJ() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC20076313aA
    public final void LJFF() {
        LJI().release();
    }

    public final DefaultSessionProvider LJI() {
        return (DefaultSessionProvider) this.LJ.getValue();
    }

    @Override // X.InterfaceC20076313aA
    public final void LJIIJ() {
        C20100413e3 c20100413e3 = this.LJIIJJI;
        if (c20100413e3 != null) {
            c20100413e3.LIZIZ(this);
        }
        C20100413e3 c20100413e32 = this.LJIIJJI;
        if (c20100413e32 != null) {
            c20100413e32.LIZJ();
        }
    }

    @Override // X.InterfaceC20076313aA
    public final void LJIIL() {
        PlaySessionV3 playSessionV3 = this.LIZLLL;
        if (playSessionV3 != null) {
            playSessionV3.LJIILJJIL(true);
        }
        this.LIZLLL = null;
    }

    @Override // X.InterfaceC20076313aA
    public final void release() {
        PlaySessionV3 playSessionV3 = this.LIZLLL;
        if (playSessionV3 != null) {
            playSessionV3.LJIILJJIL(true);
        }
        this.LIZLLL = null;
        Iterator<InterfaceC20108313fK> it = this.LJII.iterator();
        while (it.hasNext()) {
            it.next().release();
        }
        LJI().release();
        C20100413e3 c20100413e3 = this.LJIIJJI;
        if (c20100413e3 != null) {
            c20100413e3.LIZ();
        }
        C20100413e3 c20100413e32 = this.LJIIJJI;
        if (c20100413e32 != null) {
            c20100413e32.LJIILIIL = null;
            IWindowFocusTransmitter iWindowFocusTransmitter = C20101413eD.LIZ;
            if (iWindowFocusTransmitter != null) {
                iWindowFocusTransmitter.removeWindowFocusListener(c20100413e32.LJIIJJI);
            }
        }
    }

    @Override // X.InterfaceC20076313aA
    public final void LJIIJJI() {
        PlayerSettingCenter playerSettingCenter = PlayerSettingCenter.INSTANCE;
        if (!playerSettingCenter.getAcceleratePlaySessionUseNotOnlyOnce() || this.LJIIJ == null) {
            return;
        }
        C20108113fI.LIZIZ("Manager", "resetAccelerateSession");
        AccelerateControl accelerateControl = new AccelerateControl(this.LIZ);
        IPlayInfoCallback iPlayInfoCallback = this.LJIIJ;
        Intrinsics.checkNotNull(iPlayInfoCallback);
        accelerateControl.LIZ(iPlayInfoCallback);
        if (!this.LJIIIZ.isEmpty()) {
            this.LJIIIZ.remove(0);
            this.LJIIIZ.add(0, accelerateControl);
        }
        this.LJIIIIZZ.remove(0);
        this.LJIIIIZZ.add(0, accelerateControl);
        InterfaceC20108313fK interfaceC20108313fKRemove = this.LJII.remove(0);
        Intrinsics.checkNotNullExpressionValue(interfaceC20108313fKRemove, "removeAt(...)");
        InterfaceC20108313fK interfaceC20108313fK = interfaceC20108313fKRemove;
        this.LJII.add(0, accelerateControl);
        if (playerSettingCenter.getPLAYER_SESSION_MANAGER_V3_CONFIG().getResetAccelerateSessionFix()) {
            interfaceC20108313fK.release();
        }
    }

    @Override // X.InterfaceC20076313aA
    public final int LJ(String str) {
        return ((InterfaceC20110013fb) CollectionsKt___CollectionsKt.last((List) this.LJIIIIZZ)).LJ(str);
    }

    @Override // X.InterfaceC20076313aA
    public final void LIZLLL(C20110613fh c20110613fh) {
        if (!this.LJIIIZ.isEmpty()) {
            ((InterfaceC20110513fg) CollectionsKt___CollectionsKt.first((List) this.LJIIIZ)).LIZJ(c20110613fh);
        }
    }

    @Override // X.InterfaceC20076313aA
    public final void LIZ(IPlayInfoCallback playerCreateCallback) {
        Intrinsics.checkNotNullParameter(playerCreateCallback, "playerCreateCallback");
        this.LJIIJ = playerCreateCallback;
        if (!this.LJIIIZ.isEmpty()) {
            Iterator<InterfaceC20110513fg> it = this.LJIIIZ.iterator();
            while (it.hasNext()) {
                it.next().LIZ(playerCreateCallback);
            }
        }
        DefaultSessionProvider defaultSessionProviderLJI = LJI();
        defaultSessionProviderLJI.getClass();
        defaultSessionProviderLJI.LJII = playerCreateCallback;
    }

    @Override // X.InterfaceC20076313aA
    public final void setMute(boolean z) {
        PlaySessionV3 playSessionV3;
        C20100413e3 c20100413e3 = this.LJIIJJI;
        if (c20100413e3 != null) {
            c20100413e3.LIZLLL = z;
        }
        if (!z) {
            PlaySessionV3 playSessionV32 = this.LIZLLL;
            if ((playSessionV32 != null && playSessionV32.LJFF.isPlaying()) || ((playSessionV3 = this.LIZLLL) != null && playSessionV3.LJII())) {
                LJIIJ();
            }
        }
    }

    @Override // X.InterfaceC20076313aA
    public final void LIZIZ(PrepareData prepareData, InterfaceC20099213dr prepareTimeInfoCallback) {
        Intrinsics.checkNotNullParameter(prepareData, "prepareData");
        Intrinsics.checkNotNullParameter(prepareTimeInfoCallback, "prepareTimeInfoCallback");
        LJII(prepareData, prepareTimeInfoCallback);
    }

    @Override // X.InterfaceC20076313aA
    public final void LJII(PrepareData prepareData, InterfaceC20099213dr prepareTimeInfoCallback) {
        Intrinsics.checkNotNullParameter(prepareTimeInfoCallback, "prepareTimeInfoCallback");
        if (PlayerSettingCenter.isSessionStartOrPrepareSynchronized().booleanValue()) {
            synchronized (this) {
                LJIILIIL(prepareData, prepareTimeInfoCallback);
            }
        } else {
            LJIILIIL(prepareData, prepareTimeInfoCallback);
        }
    }

    @Override // X.InterfaceC20076313aA
    public final <T> T execCommand(String str, PlayerCommand<T> command) {
        Intrinsics.checkNotNullParameter(command, "command");
        if (command instanceof C1298350jmY) {
            PlayerSettingCenter playerSettingCenter = PlayerSettingCenter.INSTANCE;
            if (playerSettingCenter.getPLAYER_SESSION_MANAGER_CLEAN_CURRENT_ENABLE()) {
                PlaySessionV3 playSessionV3 = this.LIZLLL;
                if (playSessionV3 != null) {
                    playSessionV3.LJIILLIIL();
                }
                PlaySessionV3 playSessionV32 = this.LIZLLL;
                if (playSessionV32 != null) {
                    playSessionV32.LJIILIIL();
                }
                this.LIZLLL = null;
            }
            if (playerSettingCenter.getPLAYER_SESSION_MANAGER_CLEAN_NEXT_ENABLE()) {
                Iterator<InterfaceC20110013fb> it = this.LJIIIIZZ.iterator();
                while (it.hasNext()) {
                    it.next().clean();
                }
            }
            command.getClass();
            return (T) Boolean.FALSE;
        }
        PlaySessionV3 playSessionV33 = this.LIZLLL;
        if (playSessionV33 != null) {
            return (T) playSessionV33.LIZIZ(str, command);
        }
        return (T) command.LIZ();
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0044, code lost:
    
        if (android.text.TextUtils.equals(r2, r5.LJJ) != false) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILIIL(com.ss.android.ugc.playerkit.model.PrepareData r5, X.InterfaceC20099213dr r6) {
        /*
            r4 = this;
            if (r5 != 0) goto L3
            return
        L3:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "prepareSession | "
            r1.append(r0)
            java.lang.String r0 = X.C20108013fH.LJ(r5)
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r3 = "Manager"
            X.C20108113fI.LIZIZ(r3, r0)
            boolean r0 = r5.LJIJ
            if (r0 != 0) goto L23
            r4.LJIIJ()
        L23:
            com.ss.android.ugc.aweme.player.sdk.psmv3.session.PlaySessionV3 r0 = r4.LIZLLL
            r2 = 0
            if (r0 == 0) goto L74
            java.lang.String r1 = r0.LIZ
        L2a:
            java.lang.String r0 = r5.LJI
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 == 0) goto L76
            com.ss.android.ugc.playerkit.model.SimPlayOption r0 = r5.LJZL
            boolean r0 = r0.LJIIL
            if (r0 == 0) goto L46
            com.ss.android.ugc.aweme.player.sdk.psmv3.session.PlaySessionV3 r0 = r4.LIZLLL
            if (r0 == 0) goto L3e
            java.lang.String r2 = r0.LIZIZ
        L3e:
            java.lang.String r0 = r5.LJJ
            boolean r0 = android.text.TextUtils.equals(r2, r0)
            if (r0 == 0) goto L76
        L46:
            android.util.LruCache<java.lang.String, java.util.concurrent.CopyOnWriteArrayList<X.0INK>> r0 = X.C469520IMp.LIZ
            java.lang.String r2 = r5.LJI
            boolean r1 = r5.LJIJ
            r0 = 11
            X.C469520IMp.LIZJ(r0, r2, r1)
            java.lang.String r2 = "prepareSession | try to prerender current play ; invalid!!!"
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r0 = 91
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = "] "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r0 = 0
            java.lang.Object[] r1 = new java.lang.Object[r0]
            java.lang.String r0 = "PSMV3"
            com.ss.android.ugc.playerkit.radar.SimRadar.warnScan(r0, r2, r1)
            return
        L74:
            r1 = r2
            goto L2a
        L76:
            java.util.ArrayList<X.13fb> r2 = r4.LJIIIIZZ
            kotlin.jvm.internal.ALambdaS513S0200000_40 r1 = new kotlin.jvm.internal.ALambdaS513S0200000_40
            r0 = 43
            r1.<init>(r5, r6, r0)
            X.C20108013fH.LIZ(r2, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.player.sdk.psmv3.PlaySessionManagerV3.LJIILIIL(com.ss.android.ugc.playerkit.model.PrepareData, X.13dr):void");
    }

    @Override // X.InterfaceC20076313aA
    public final void LJIIIIZZ(PrepareData prepareData, OnUIPlayListener onUIPlayListener, InterfaceC20099213dr interfaceC20099213dr) {
        Intrinsics.checkNotNullParameter(prepareData, "prepareData");
        if (PlayerSettingCenter.isSessionStartOrPrepareSynchronized().booleanValue()) {
            synchronized (this) {
                LJIILJJIL(prepareData, onUIPlayListener, interfaceC20099213dr);
            }
        } else {
            LJIILJJIL(prepareData, onUIPlayListener, interfaceC20099213dr);
        }
    }

    public final void LJIILJJIL(PrepareData prepareData, OnUIPlayListener onUIPlayListener, InterfaceC20099213dr interfaceC20099213dr) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startSession | ");
        sb.append(C20108013fH.LJ(prepareData));
        C20108113fI.LIZIZ("Manager", StringBuilderCache.release(sb));
        C20108113fI.LIZ("Manager", new ALambdaS870S0100000_39(this, 519));
        if (!prepareData.LJIJ) {
            LJIIJ();
        }
        C20108013fH.LIZ(this.LJII, new ALambdaS117S0400000_40(this, prepareData, onUIPlayListener, interfaceC20099213dr, 4));
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x013a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public PlaySessionManagerV3(com.ss.android.ugc.playerkit.model.PlayerConfig.Type r9, com.ss.android.ugc.aweme.player.sdk.v3.PlaySessionConfig r10, X.C20102013eJ r11) {
        /*
            Method dump skipped, instructions count: 376
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.player.sdk.psmv3.PlaySessionManagerV3.<init>(com.ss.android.ugc.playerkit.model.PlayerConfig$Type, com.ss.android.ugc.aweme.player.sdk.v3.PlaySessionConfig, X.13eJ):void");
    }
}
