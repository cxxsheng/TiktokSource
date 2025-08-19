package com.ss.android.ugc.aweme.feed.plato.core.play;

import X.AbstractC19892712le;
import X.AbstractC2156108Qa;
import X.C03I2;
import X.C09DR;
import X.C1232350i46;
import X.C13S7;
import X.C1680020ti9;
import X.C1682210tlg;
import X.C1690360typ;
import X.C1825980xVZ;
import X.C1979107iM;
import X.C20071213Yl;
import X.C20081113aw;
import X.InterfaceC1398350mNq;
import X.InterfaceC1969607gp;
import X.InterfaceC2316108vc;
import Y.AObjectS144S0100000_4;
import android.util.LongSparseArray;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.controller.PlayerControllerV2;
import com.ss.android.ugc.aweme.feed.controller.refactor.exp.FeedPlayListenerAb;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameFromResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameParam;
import com.ss.android.ugc.aweme.feed.model.FeedManualResolutionChangedParams;
import com.ss.android.ugc.aweme.feed.model.FeedPausePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBaseParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBitrateChangedParams;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBufferingParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayCompletedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayFailedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayPrepareParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayReadyParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayingParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekEndParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekStartParam;
import com.ss.android.ugc.aweme.feed.model.FeedSpeedChangedParam;
import com.ss.android.ugc.aweme.feed.model.FeedTryPreRenderParam;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.play.QPlayVM;
import com.ss.android.ugc.aweme.feed.utils.DPlayerFeedUtilsKt;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.player.sdk.api.PlayerCommand;
import com.ss.android.ugc.aweme.player.sdk.api.SubTitle;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FeedPlayerContext {
    public final C1979107iM LIZ;
    public final BaseListFragmentPanel LIZIZ;
    public final ArrayList<FeedPlayListener> LIZJ;
    public final LongSparseArray<ArrayList<FeedPlayListener>> LIZLLL;
    public final TransmitHandler LJ;
    public QPlayVM LJFF;

    public final List<FeedPlayListener> LJJ() {
        return new ArrayList(this.LIZJ);
    }

    public final void LJJIZ() {
        this.LIZIZ.tryResumePlay();
    }

    public final InterfaceC1398350mNq LJ() {
        InterfaceC1398350mNq interfaceC1398350mNqFeedPlayUI = this.LIZIZ.feedPlayUI();
        Intrinsics.checkNotNullExpressionValue(interfaceC1398350mNqFeedPlayUI, "feedPlayUI(...)");
        return interfaceC1398350mNqFeedPlayUI;
    }

    public final long LJFF() {
        return ((PlayerControllerV2) this.LIZIZ.mPlayerController).LJIILIIL();
    }

    @Deprecated(message = "直接使用feedContext.XXX调用播放相关接口")
    public final IPlayerManager LJIIJ() {
        IPlayerManager playerManager = this.LIZIZ.getPlayerManager();
        Intrinsics.checkNotNullExpressionValue(playerManager, "getPlayerManager(...)");
        return playerManager;
    }

    public final ISimPlayer LJIIJJI() {
        ISimPlayer iSimPlayerLJIJJ = ((PlayerControllerV2) this.LIZIZ.mPlayerController).LJIJJ();
        Intrinsics.checkNotNullExpressionValue(iSimPlayerLJIJJ, "getSimPlayer(...)");
        return iSimPlayerLJIJJ;
    }

    public final void LJJIII() {
        ((PlayerControllerV2) this.LIZIZ.mPlayerController).LJJIIZI();
    }

    public final void LIZJ() {
        PlayerControllerV2 playerControllerV2 = (PlayerControllerV2) this.LIZIZ.mPlayerController;
        IFeedViewHolder iFeedViewHolderLJIIL = playerControllerV2.LJIIL();
        if (iFeedViewHolderLJIIL != null) {
            DPlayerFeedUtilsKt.LJIILIIL(iFeedViewHolderLJIIL);
        }
        IPlayerManager iPlayerManager = playerControllerV2.u;
        if (iPlayerManager != null) {
            iPlayerManager.LJLJL(null);
        }
    }

    public final IResolution LJI() {
        IFeedViewHolder iFeedViewHolderLJIIL;
        C09DR c09drLJ;
        InterfaceC1969607gp interfaceC1969607gp = this.LIZIZ.mPlayerController;
        if (interfaceC1969607gp == null || (iFeedViewHolderLJIIL = ((PlayerControllerV2) interfaceC1969607gp).LJIIL()) == null || (c09drLJ = DPlayerFeedUtilsKt.LJ(iFeedViewHolderLJIIL)) == null) {
            return null;
        }
        return c09drLJ.getCurrentResolution();
    }

    public final float LJII() {
        IFeedViewHolder iFeedViewHolderLJIIL;
        C09DR c09drLJ;
        InterfaceC1969607gp interfaceC1969607gp = this.LIZIZ.mPlayerController;
        if (interfaceC1969607gp == null || (iFeedViewHolderLJIIL = ((PlayerControllerV2) interfaceC1969607gp).LJIIL()) == null || (c09drLJ = DPlayerFeedUtilsKt.LJ(iFeedViewHolderLJIIL)) == null) {
            return 1.0f;
        }
        return c09drLJ.getSpeed();
    }

    public final long LJIIIIZZ() {
        C09DR c09drLJ;
        IFeedViewHolder iFeedViewHolderLJIIL = ((PlayerControllerV2) this.LIZIZ.mPlayerController).LJIIL();
        if (iFeedViewHolderLJIIL != null && (c09drLJ = DPlayerFeedUtilsKt.LJ(iFeedViewHolderLJIIL)) != null) {
            return c09drLJ.getDuration();
        }
        return 0L;
    }

    public final String LJIIIZ() {
        return String.valueOf(((PlayerControllerV2) this.LIZIZ.mPlayerController).LJIJJ().hashCode());
    }

    public final C20081113aw LJIIL() {
        InterfaceC2316108vc interfaceC2316108vcLIZ;
        IFeedViewHolder iFeedViewHolderLJIIL = ((PlayerControllerV2) this.LIZIZ.mPlayerController).LJIIL();
        if (iFeedViewHolderLJIIL != null && (interfaceC2316108vcLIZ = DPlayerFeedUtilsKt.LIZLLL(iFeedViewHolderLJIIL).LIZ()) != null) {
            return interfaceC2316108vcLIZ.LJIJ();
        }
        return null;
    }

    public final ISimPlayer.IVideoInfoProvider LJIILIIL() {
        C09DR c09drLJ;
        IFeedViewHolder iFeedViewHolderLJIIL = ((PlayerControllerV2) this.LIZIZ.mPlayerController).LJIIL();
        if (iFeedViewHolderLJIIL != null && (c09drLJ = DPlayerFeedUtilsKt.LJ(iFeedViewHolderLJIIL)) != null) {
            return c09drLJ.getVideoInfoProvider();
        }
        return null;
    }

    public final float LJIILJJIL() {
        C09DR c09drLJ;
        IFeedViewHolder iFeedViewHolderLJIIL = ((PlayerControllerV2) this.LIZIZ.mPlayerController).LJIIL();
        if (iFeedViewHolderLJIIL != null && (c09drLJ = DPlayerFeedUtilsKt.LJ(iFeedViewHolderLJIIL)) != null) {
            return c09drLJ.LJIJI();
        }
        return 0.0f;
    }

    public final boolean LJIJ() {
        InterfaceC1969607gp interfaceC1969607gp = this.LIZIZ.mPlayerController;
        if (interfaceC1969607gp == null || !((PlayerControllerV2) interfaceC1969607gp).LJJI()) {
            return false;
        }
        return true;
    }

    public final boolean LJIJJ() {
        InterfaceC1969607gp interfaceC1969607gp = this.LIZIZ.mPlayerController;
        if (interfaceC1969607gp == null || !((PlayerControllerV2) interfaceC1969607gp).LJJIFFI()) {
            return false;
        }
        return true;
    }

    public final void LJJIJ() {
        C09DR c09drLJ;
        IFeedViewHolder iFeedViewHolderLJIIL = ((PlayerControllerV2) this.LIZIZ.mPlayerController).LJIIL();
        if (iFeedViewHolderLJIIL != null && (c09drLJ = DPlayerFeedUtilsKt.LJ(iFeedViewHolderLJIIL)) != null) {
            c09drLJ.stopSamplePlayProgress();
        }
    }

    public final void LJJIJLIJ() {
        if (!C1232350i46.LIZ.LJIIIIZZ()) {
            C13S7.LIZ(this.LIZIZ.getPlaySceneID(), this.LIZIZ.getEventType(), this.LIZIZ.feedDataContext().v3(), true, true);
        }
    }

    public final void LJIIZILJ() {
        QPlayVM qPlayVM = (QPlayVM) ViewModelProviders.of(this.LIZIZ.getFragment()).get(QPlayVM.class);
        this.LJFF = qPlayVM;
        qPlayVM.b.observeForever(new AObjectS144S0100000_4(this, 63));
        qPlayVM.c.observeForever(new AObjectS144S0100000_4(this, 64));
        qPlayVM.r.observeForever(new AObjectS144S0100000_4(this, 65));
        qPlayVM.e.observeForever(new AObjectS144S0100000_4(this, 66));
        qPlayVM.mPausePlay.observeForever(new AObjectS144S0100000_4(this, 67));
        qPlayVM.f.observeForever(new AObjectS144S0100000_4(this, 68));
        qPlayVM.g.observeForever(new AObjectS144S0100000_4(this, 69));
        qPlayVM.h.observeForever(new AObjectS144S0100000_4(this, 70));
        qPlayVM.i.observeForever(new AObjectS144S0100000_4(this, 71));
        qPlayVM.j.observeForever(new AObjectS144S0100000_4(this, 56));
        qPlayVM.f10002m.observeForever(new AObjectS144S0100000_4(this, 57));
        qPlayVM.l.observeForever(new AObjectS144S0100000_4(this, 58));
        qPlayVM.n.observeForever(new AObjectS144S0100000_4(this, 59));
        qPlayVM.o.observeForever(new AObjectS144S0100000_4(this, 60));
        qPlayVM.p.observeForever(new AObjectS144S0100000_4(this, 61));
        qPlayVM.q.observeForever(new AObjectS144S0100000_4(this, 62));
        qPlayVM.E.observeForever(new C03I2(new ALambdaS913S0100000_29(this, 331)));
        qPlayVM.f10003t.observeForever(new C03I2(new ALambdaS917S0100000_33(this, 288)));
        qPlayVM.s.observeForever(new C03I2(new ALambdaS888S0100000_4(this, 224)));
    }

    public final <T> T LIZLLL(PlayerCommand<T> command) {
        Intrinsics.checkNotNullParameter(command, "command");
        return (T) ((PlayerControllerV2) this.LIZIZ.mPlayerController).LJIIIIZZ(command);
    }

    public final void LJJIIJZLJL(String str) {
        this.LIZIZ.getBaseVariables().LJI = str;
    }

    public final void LJJIIZ(float f) {
        InterfaceC1969607gp interfaceC1969607gp = this.LIZIZ.mPlayerController;
        if (interfaceC1969607gp != null) {
            ((PlayerControllerV2) interfaceC1969607gp).LJJIJIL(f);
        }
    }

    public final void LJJIL(Aweme aweme) {
        if (aweme != null) {
            PlayerControllerV2 playerControllerV2 = (PlayerControllerV2) this.LIZIZ.mPlayerController;
            playerControllerV2.getClass();
            playerControllerV2.LJJIJIIJIL(-1, aweme);
        }
    }

    public final boolean LJIJI(Aweme aweme) {
        InterfaceC1969607gp interfaceC1969607gp;
        if (aweme == null || aweme != this.LIZIZ.getCurrentAweme() || (interfaceC1969607gp = this.LIZIZ.mPlayerController) == null || !((PlayerControllerV2) interfaceC1969607gp).LJJI()) {
            return false;
        }
        return true;
    }

    public final boolean LJIJJLI(Aweme aweme) {
        InterfaceC1969607gp interfaceC1969607gp;
        if (aweme == null || aweme != this.LIZIZ.getCurrentAweme() || (interfaceC1969607gp = this.LIZIZ.mPlayerController) == null || !((PlayerControllerV2) interfaceC1969607gp).LJJIFFI()) {
            return false;
        }
        return true;
    }

    public final List<FeedPlayListener> LJJII(long j) {
        ArrayList<FeedPlayListener> arrayList = this.LIZLLL.get(j);
        if (arrayList != null) {
            return new ArrayList(arrayList);
        }
        return new ArrayList();
    }

    public final void LJJIIJ(FeedPlayListener feedPlayListener) {
        C1825980xVZ c1825980xVZ = new C1825980xVZ(this.LIZLLL);
        while (c1825980xVZ.hasNext()) {
            ArrayList arrayList = (ArrayList) c1825980xVZ.next();
            if (arrayList.contains(feedPlayListener)) {
                arrayList.remove(feedPlayListener);
            }
        }
    }

    public final void LJJIJIIJIL(boolean z) {
        InterfaceC1969607gp interfaceC1969607gp = this.LIZIZ.mPlayerController;
        if (interfaceC1969607gp != null) {
            PlayerControllerV2 playerControllerV2 = (PlayerControllerV2) interfaceC1969607gp;
            if (z) {
                playerControllerV2.LJJIJL();
            } else {
                playerControllerV2.LJIIIIZZ(new C20071213Yl(new C1682210tlg(2, null)));
            }
        }
    }

    public final int currentPosition(Aweme aweme) {
        InterfaceC1969607gp interfaceC1969607gp;
        if (aweme == null || !Intrinsics.areEqual(aweme, this.LIZIZ.getCurrentAweme()) || (interfaceC1969607gp = this.LIZIZ.mPlayerController) == null) {
            return 0;
        }
        return (int) ((PlayerControllerV2) interfaceC1969607gp).LJIILIIL();
    }

    public final void LIZIZ(FeedPlayCompletedParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        Iterator it = ((ArrayList) LJJ()).iterator();
        while (it.hasNext()) {
            ((FeedPlayListener) it.next()).nm(param);
        }
        Iterator<FeedPlayListener> it2 = LJJII(FeedPlayContextObserver.S0).iterator();
        while (it2.hasNext()) {
            it2.next().nm(param);
        }
    }

    public final boolean LJIL(Aweme aweme) {
        InterfaceC1969607gp interfaceC1969607gp;
        IFeedViewHolder iFeedViewHolderLJIIL;
        C09DR c09drLJ;
        if (aweme == null || aweme != this.LIZIZ.getCurrentAweme() || (interfaceC1969607gp = this.LIZIZ.mPlayerController) == null || (iFeedViewHolderLJIIL = ((PlayerControllerV2) interfaceC1969607gp).LJIIL()) == null || (c09drLJ = DPlayerFeedUtilsKt.LJ(iFeedViewHolderLJIIL)) == null || !c09drLJ.LJLJJL()) {
            return false;
        }
        return true;
    }

    public final void LJJI(FeedPausePlayParam param) {
        QArchLiveData<FeedPausePlayParam> qArchLiveData;
        Intrinsics.checkNotNullParameter(param, "param");
        QPlayVM qPlayVM = this.LJFF;
        if (qPlayVM != null && (qArchLiveData = qPlayVM.mPausePlay) != null) {
            qArchLiveData.setValue(param);
        }
        Iterator<FeedPlayListener> it = LJJII(FeedPlayContextObserver.FLAG_PausePlay).iterator();
        while (it.hasNext()) {
            it.next().LI(param);
        }
    }

    public final void LJJIFFI(FeedPlayCompletedParam param) {
        C1680020ti9 c1680020ti9;
        C1680020ti9 c1680020ti92;
        Intrinsics.checkNotNullParameter(param, "param");
        if (Intrinsics.areEqual(param.LJIIJ(), Boolean.TRUE)) {
            QPlayVM qPlayVM = this.LJFF;
            if (qPlayVM != null && (c1680020ti92 = qPlayVM.l) != null) {
                c1680020ti92.setValue(param);
            }
            Iterator<FeedPlayListener> it = LJJII(FeedPlayContextObserver.G0).iterator();
            while (it.hasNext()) {
                it.next().ip(param);
            }
            return;
        }
        QPlayVM qPlayVM2 = this.LJFF;
        if (qPlayVM2 != null && (c1680020ti9 = qPlayVM2.f10002m) != null) {
            c1680020ti9.setValue(param);
        }
        Iterator<FeedPlayListener> it2 = LJJII(FeedPlayContextObserver.F0).iterator();
        while (it2.hasNext()) {
            it2.next().ip(param);
        }
    }

    public final void observerForever(final FeedPlayListener playListener) {
        final long feedPlayerContextFlags;
        Intrinsics.checkNotNullParameter(playListener, "playListener");
        if (((Boolean) FeedPlayListenerAb.LIZ.getValue()).booleanValue()) {
            if (playListener instanceof FeedPlayContextObserver) {
                feedPlayerContextFlags = ((FeedPlayContextObserver) playListener).getFeedPlayerContextFlags();
            } else {
                feedPlayerContextFlags = FeedPlayContextObserver.y0;
            }
            if (Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
                LIZ(feedPlayerContextFlags, playListener);
                return;
            } else {
                this.LJ.post(new Runnable() { // from class: X.0tyn
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LIZ(feedPlayerContextFlags, playListener);
                    }
                });
                return;
            }
        }
        if (Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
            this.LIZJ.add(playListener);
        } else {
            this.LJ.post(new Runnable() { // from class: X.0tyT
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZJ.add(playListener);
                }
            });
        }
    }

    public final void removeObserverForever(final FeedPlayListener playListener) {
        Intrinsics.checkNotNullParameter(playListener, "playListener");
        if (((Boolean) FeedPlayListenerAb.LIZ.getValue()).booleanValue()) {
            if (Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
                LJJIIJ(playListener);
                return;
            } else {
                this.LJ.post(new Runnable() { // from class: X.0tyo
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LJJIIJ(playListener);
                    }
                });
                return;
            }
        }
        if (Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
            this.LIZJ.remove(playListener);
        } else {
            this.LJ.post(new Runnable() { // from class: X.0tyU
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZJ.remove(playListener);
                }
            });
        }
    }

    public final void LJIILL(Aweme aweme, boolean z) {
        this.LIZIZ.handlePlay(aweme, true, z);
    }

    public final void LJJIIZI(AbstractC19892712le type, boolean z) {
        Intrinsics.checkNotNullParameter(type, "type");
        ((PlayerControllerV2) this.LIZIZ.mPlayerController).LJJIJLIJ(type, z);
    }

    public final void seek(Aweme aweme, float f) {
        InterfaceC1969607gp interfaceC1969607gp;
        if (aweme != null && (interfaceC1969607gp = this.LIZIZ.mPlayerController) != null) {
            ((PlayerControllerV2) interfaceC1969607gp).LJJIJIL(f);
        }
    }

    public FeedPlayerContext(C1979107iM playProxy, BaseListFragmentPanel panel) {
        Intrinsics.checkNotNullParameter(playProxy, "playProxy");
        Intrinsics.checkNotNullParameter(panel, "panel");
        this.LIZ = playProxy;
        this.LIZIZ = panel;
        this.LIZJ = new ArrayList<>();
        this.LIZLLL = new LongSparseArray<>();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "FeedPlayerContext_<init>_uiHandler");
        this.LJ = transmitHandler;
    }

    public final void LIZ(long j, FeedPlayListener feedPlayListener) {
        while (j != 0) {
            long j2 = (j - 1) & j;
            long j3 = j - j2;
            ArrayList<FeedPlayListener> arrayList = this.LIZLLL.get(j3);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            ArrayList<FeedPlayListener> arrayList2 = arrayList;
            arrayList2.add(feedPlayListener);
            this.LIZLLL.put(j3, arrayList2);
            j = j2;
        }
    }

    public final void LJJIJIL(Aweme aweme, boolean z) {
        InterfaceC1969607gp interfaceC1969607gp;
        if (z) {
            InterfaceC1969607gp interfaceC1969607gp2 = this.LIZIZ.mPlayerController;
            if (interfaceC1969607gp2 != null) {
                ((PlayerControllerV2) interfaceC1969607gp2).LJJIIZI();
                return;
            }
            return;
        }
        if (aweme != null && aweme == this.LIZIZ.getCurrentAweme() && (interfaceC1969607gp = this.LIZIZ.mPlayerController) != null) {
            ((PlayerControllerV2) interfaceC1969607gp).LJJIIZI();
        }
    }

    public final void LJJIJIIJI(SubTitle.SubTitleInfo subTitleInfo, long j) {
        C20071213Yl c20071213Yl;
        InterfaceC1969607gp interfaceC1969607gp = this.LIZIZ.mPlayerController;
        if (interfaceC1969607gp != null) {
            PlayerControllerV2 playerControllerV2 = (PlayerControllerV2) interfaceC1969607gp;
            if (subTitleInfo != null) {
                c20071213Yl = new C20071213Yl(new C1682210tlg(12, new SubTitle(new SubTitle.C0340SubTitle(CollectionsKt__CollectionsKt.mutableListOf(subTitleInfo)), null, j)));
            } else {
                c20071213Yl = new C20071213Yl(new C1682210tlg(8, new SubTitle(null, null, j)));
            }
            playerControllerV2.LJIIIIZZ(c20071213Yl);
        }
    }

    public final void observer(LifecycleOwner owner, final FeedPlayContextObserver listener) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!this.LIZIZ.getFragment().isDetached() && this.LIZIZ.getFragment().getActivity() != null) {
            QPlayVM qPlayVM = (QPlayVM) ViewModelProviders.of(this.LIZIZ.getFragment()).get(QPlayVM.class);
            long feedPlayerContextFlags = listener.getFeedPlayerContextFlags();
            if (C1690360typ.LIZ(feedPlayerContextFlags, FeedPlayContextObserver.z0)) {
                qPlayVM.b.observe(owner, new AbstractC2156108Qa<FeedPlayReadyParam>() { // from class: X.0tyX
                    {
                        super(this.b);
                    }

                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        FeedPlayReadyParam it = (FeedPlayReadyParam) obj;
                        Intrinsics.checkNotNullParameter(it, "it");
                        this.b.LLLJ(it);
                    }
                });
            }
            if (C1690360typ.LIZ(feedPlayerContextFlags, FeedPlayContextObserver.FLAG_RenderFirstFrame)) {
                qPlayVM.c.observe(owner, new AbstractC2156108Qa<FeedFirstFrameParam>() { // from class: X.08Qb
                    {
                        super(this.b);
                    }

                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        FeedFirstFrameParam it = (FeedFirstFrameParam) obj;
                        Intrinsics.checkNotNullParameter(it, "it");
                        this.b.j9(it);
                    }
                });
            }
            if (C1690360typ.LIZ(feedPlayerContextFlags, FeedPlayContextObserver.A0)) {
                qPlayVM.r.observe(owner, new AbstractC2156108Qa<FeedFirstFrameFromResumeParam>() { // from class: X.0tyY
                    {
                        super(this.b);
                    }

                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        FeedFirstFrameFromResumeParam it = (FeedFirstFrameFromResumeParam) obj;
                        Intrinsics.checkNotNullParameter(it, "it");
                        this.b.Ao(it);
                    }
                });
            }
            if (C1690360typ.LIZ(feedPlayerContextFlags, FeedPlayContextObserver.B0)) {
                qPlayVM.e.observe(owner, new AbstractC2156108Qa<FeedResumePlayParam>() { // from class: X.0tyZ
                    {
                        super(this.b);
                    }

                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        FeedResumePlayParam it = (FeedResumePlayParam) obj;
                        Intrinsics.checkNotNullParameter(it, "it");
                        this.b.Na(it);
                    }
                });
            }
            if (C1690360typ.LIZ(feedPlayerContextFlags, FeedPlayContextObserver.FLAG_PausePlay)) {
                qPlayVM.mPausePlay.observe(owner, new AbstractC2156108Qa<FeedPausePlayParam>() { // from class: X.0tyV
                    {
                        super(this.b);
                    }

                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        FeedPausePlayParam it = (FeedPausePlayParam) obj;
                        Intrinsics.checkNotNullParameter(it, "it");
                        this.b.LI(it);
                    }
                });
            }
            if (C1690360typ.LIZ(feedPlayerContextFlags, FeedPlayContextObserver.FLAG_Playing)) {
                qPlayVM.f.observe(owner, new AbstractC2156108Qa<FeedPlayingParam>() { // from class: X.0tya
                    {
                        super(this.b);
                    }

                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        FeedPlayingParam it = (FeedPlayingParam) obj;
                        Intrinsics.checkNotNullParameter(it, "it");
                        this.b.eN(it);
                    }
                });
            }
            long j = FeedPlayContextObserver.C0;
            if (C1690360typ.LIZ(feedPlayerContextFlags, j) || C1690360typ.LIZ(feedPlayerContextFlags, FeedPlayContextObserver.D0)) {
                qPlayVM.g.observe(owner, new AbstractC2156108Qa<FeedPlayProgressParam>() { // from class: X.08Qe
                    {
                        super(this.b);
                    }

                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        FeedPlayProgressParam it = (FeedPlayProgressParam) obj;
                        Intrinsics.checkNotNullParameter(it, "it");
                        this.b.Pz(it);
                    }
                });
            }
            if (C1690360typ.LIZ(feedPlayerContextFlags, j) || C1690360typ.LIZ(feedPlayerContextFlags, FeedPlayContextObserver.D0)) {
                qPlayVM.h.observe(owner, new AbstractC2156108Qa<FeedPlayProgressParam>() { // from class: X.08Qd
                    {
                        super(this.b);
                    }

                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        FeedPlayProgressParam it = (FeedPlayProgressParam) obj;
                        Intrinsics.checkNotNullParameter(it, "it");
                        this.b.VC(it, it.getId());
                    }
                });
            }
            if (C1690360typ.LIZ(feedPlayerContextFlags, FeedPlayContextObserver.d1)) {
                qPlayVM.i.observe(owner, new AbstractC2156108Qa<FeedPlayProgressParam>() { // from class: X.08Qc
                    {
                        super(this.b);
                    }

                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        FeedPlayProgressParam it = (FeedPlayProgressParam) obj;
                        Intrinsics.checkNotNullParameter(it, "it");
                        this.b.Xu(it, it.getId(), it.LJI());
                    }
                });
            }
            if (C1690360typ.LIZ(feedPlayerContextFlags, FeedPlayContextObserver.E0)) {
                qPlayVM.j.observe(owner, new AbstractC2156108Qa<FeedPlayPrepareParam>() { // from class: X.0tyb
                    {
                        super(this.b);
                    }

                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        FeedPlayPrepareParam it = (FeedPlayPrepareParam) obj;
                        Intrinsics.checkNotNullParameter(it, "it");
                        this.b.qe(it);
                    }
                });
            }
            if (C1690360typ.LIZ(feedPlayerContextFlags, FeedPlayContextObserver.F0)) {
                qPlayVM.f10002m.observe(owner, new AbstractC2156108Qa<FeedPlayCompletedParam>() { // from class: X.0tyW
                    {
                        super(this.b);
                    }

                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        FeedPlayCompletedParam it = (FeedPlayCompletedParam) obj;
                        Intrinsics.checkNotNullParameter(it, "it");
                        this.b.ip(it);
                    }
                });
            }
            if (C1690360typ.LIZ(feedPlayerContextFlags, FeedPlayContextObserver.G0)) {
                qPlayVM.l.observe(owner, new AbstractC2156108Qa<FeedPlayCompletedParam>() { // from class: X.0tyc
                    {
                        super(this.b);
                    }

                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        FeedPlayCompletedParam it = (FeedPlayCompletedParam) obj;
                        Intrinsics.checkNotNullParameter(it, "it");
                        this.b.pz(it);
                    }
                });
            }
            if (C1690360typ.LIZ(feedPlayerContextFlags, FeedPlayContextObserver.I0)) {
                qPlayVM.n.observe(owner, new AbstractC2156108Qa<FeedPlayFailedParam>() { // from class: X.0tyd
                    {
                        super(this.b);
                    }

                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        FeedPlayFailedParam it = (FeedPlayFailedParam) obj;
                        Intrinsics.checkNotNullParameter(it, "it");
                        this.b.cI(it);
                    }
                });
            }
            if (C1690360typ.LIZ(feedPlayerContextFlags, FeedPlayContextObserver.J0)) {
                qPlayVM.o.observe(owner, new AbstractC2156108Qa<FeedPlayBaseParam>() { // from class: X.0tye
                    {
                        super(this.b);
                    }

                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        FeedPlayBaseParam it = (FeedPlayBaseParam) obj;
                        Intrinsics.checkNotNullParameter(it, "it");
                        this.b.k4(it);
                    }
                });
            }
            if (C1690360typ.LIZ(feedPlayerContextFlags, FeedPlayContextObserver.K0)) {
                qPlayVM.p.observe(owner, new AbstractC2156108Qa<FeedResumeParam>() { // from class: X.0tyf
                    {
                        super(this.b);
                    }

                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        FeedResumeParam it = (FeedResumeParam) obj;
                        Intrinsics.checkNotNullParameter(it, "it");
                        this.b.wm(it);
                    }
                });
            }
            if (C1690360typ.LIZ(feedPlayerContextFlags, FeedPlayContextObserver.M0)) {
                qPlayVM.q.observe(owner, new AbstractC2156108Qa<FeedPlayBufferingParam>() { // from class: X.0tyg
                    {
                        super(this.b);
                    }

                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        FeedPlayBufferingParam it = (FeedPlayBufferingParam) obj;
                        Intrinsics.checkNotNullParameter(it, "it");
                        this.b.nj(it);
                    }
                });
            }
            if (C1690360typ.LIZ(feedPlayerContextFlags, FeedPlayContextObserver.N0)) {
                qPlayVM.C.observe(owner, new AbstractC2156108Qa<FeedSpeedChangedParam>() { // from class: X.0tym
                    {
                        super(this.b);
                    }

                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        this.b.onSpeedChanged((FeedSpeedChangedParam) obj);
                    }
                });
            }
            if (C1690360typ.LIZ(feedPlayerContextFlags, FeedPlayContextObserver.W0)) {
                qPlayVM.f10003t.observe(owner, new AbstractC2156108Qa<FeedManualResolutionChangedParams>() { // from class: X.0tyi
                    {
                        super(this.b);
                    }

                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        String id;
                        int iLIZJ;
                        FeedManualResolutionChangedParams feedManualResolutionChangedParams = (FeedManualResolutionChangedParams) obj;
                        FeedPlayContextObserver feedPlayContextObserver = this.b;
                        ManualResolution manualResolutionLIZLLL = null;
                        if (feedManualResolutionChangedParams != null) {
                            id = feedManualResolutionChangedParams.getId();
                            manualResolutionLIZLLL = feedManualResolutionChangedParams.LIZLLL();
                            iLIZJ = feedManualResolutionChangedParams.LIZJ();
                        } else {
                            id = null;
                            iLIZJ = 0;
                        }
                        feedPlayContextObserver.onManualResolutionChanged(id, manualResolutionLIZLLL, iLIZJ);
                    }
                });
            }
            if (C1690360typ.LIZ(feedPlayerContextFlags, FeedPlayContextObserver.a1)) {
                qPlayVM.s.observe(owner, new AbstractC2156108Qa<FeedPlayBitrateChangedParams>() { // from class: X.08QZ
                    {
                        super(this.b);
                    }

                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        String id;
                        int iLIZJ;
                        FeedPlayBitrateChangedParams feedPlayBitrateChangedParams = (FeedPlayBitrateChangedParams) obj;
                        FeedPlayContextObserver feedPlayContextObserver = this.b;
                        IResolution iResolutionLIZLLL = null;
                        if (feedPlayBitrateChangedParams != null) {
                            id = feedPlayBitrateChangedParams.getId();
                            iResolutionLIZLLL = feedPlayBitrateChangedParams.LIZLLL();
                            iLIZJ = feedPlayBitrateChangedParams.LIZJ();
                        } else {
                            id = null;
                            iLIZJ = 0;
                        }
                        feedPlayContextObserver.onVideoBitrateChanged(id, iResolutionLIZLLL, iLIZJ);
                    }
                });
            }
            if (C1690360typ.LIZ(feedPlayerContextFlags, FeedPlayContextObserver.Y0)) {
                qPlayVM.A.observe(owner, new AbstractC2156108Qa<FeedSeekStartParam>() { // from class: X.0tyj
                    {
                        super(this.b);
                    }

                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        FeedSeekStartParam param = (FeedSeekStartParam) obj;
                        Intrinsics.checkNotNullParameter(param, "param");
                        this.b.Ks(param);
                    }
                });
            }
            if (C1690360typ.LIZ(feedPlayerContextFlags, FeedPlayContextObserver.Z0)) {
                qPlayVM.B.observe(owner, new AbstractC2156108Qa<FeedSeekEndParam>() { // from class: X.0tyk
                    {
                        super(this.b);
                    }

                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        FeedSeekEndParam param = (FeedSeekEndParam) obj;
                        Intrinsics.checkNotNullParameter(param, "param");
                        this.b.PJ(param);
                    }
                });
            }
            if (C1690360typ.LIZ(feedPlayerContextFlags, FeedPlayContextObserver.c1)) {
                qPlayVM.D.observe(owner, new AbstractC2156108Qa<FeedTryPreRenderParam>() { // from class: X.0tyl
                    {
                        super(this.b);
                    }

                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        FeedTryPreRenderParam param = (FeedTryPreRenderParam) obj;
                        Intrinsics.checkNotNullParameter(param, "param");
                        this.b.I1(param);
                    }
                });
                return;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("panel.fragment is detached, return. event type = ");
        sb.append(this.LIZIZ.getEventType());
        sb.append(", fragment = ");
        sb.append(this.LIZIZ.getFragment());
        EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb));
    }

    public final void LJIILLIIL(Aweme aweme, boolean z, boolean z2) {
        this.LIZIZ.handlePlay(aweme, z, z2);
    }

    public final String LJJIJL(Aweme aweme, boolean z, IFeedViewHolder iFeedViewHolder) {
        String strTryPlay = this.LIZIZ.tryPlay(aweme, z, iFeedViewHolder);
        Intrinsics.checkNotNullExpressionValue(strTryPlay, "tryPlay(...)");
        return strTryPlay;
    }
}
