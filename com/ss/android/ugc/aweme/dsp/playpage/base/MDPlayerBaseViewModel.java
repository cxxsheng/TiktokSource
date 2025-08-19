package com.ss.android.ugc.aweme.dsp.playpage.base;

import X.AbstractC2194381Anh;
import X.C1363370lTQ;
import X.C18RH;
import X.C2187991AdO;
import X.C2188001AdP;
import X.C2189241AfP;
import X.C2191621AjF;
import X.C2191961Ajn;
import X.C2192581Akn;
import X.C2192911AlK;
import X.C2194411Ank;
import X.C2194531Anw;
import X.C2194581Ao1;
import X.C2195581Apd;
import X.C3240017j;
import X.InterfaceC2195061Aon;
import X.InterfaceC2199061AvF;
import Y.AConsumerS133S0100000_46;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.dsp.MDPageKey;
import com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.DspScene;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspDataLoader;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist;
import com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource;
import com.ss.android.ugc.aweme.dsp.playpage.singlepage.subpage.MusicDspSubPlayerActivity;
import com.ss.android.ugc.aweme.miniluna.diversion.MiniLunaDiversionPopupCenter;
import com.ss.android.ugc.aweme.miniluna.vip.LunaCommercializationAB;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.player.player.LoadingState;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import com.ss.android.ugc.aweme.player.player.SeekState;
import com.ss.android.ugc.aweme.player.queue.IMusicQueueListener;
import com.ss.android.ugc.aweme.player.queue.PlayMode;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS90S0110000_20;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes42.dex */
public abstract class MDPlayerBaseViewModel extends C1363370lTQ implements InterfaceC2199061AvF, IMusicQueueListener {
    public MDPageKey d;
    public boolean q;
    public boolean r;
    public DspScene c = DspScene.FULL_SONG;
    public final MutableLiveData<String> e = new MutableLiveData<>();
    public final MutableLiveData<Boolean> f = new MutableLiveData<>();
    public final MutableLiveData<Boolean> g = new MutableLiveData<>();
    public final MutableLiveData<C18RH> h = new MutableLiveData<>();
    public final MutableLiveData<Unit> i = new MutableLiveData<>();
    public final MutableLiveData<Unit> j = new MutableLiveData<>();
    public final MutableLiveData<Unit> k = new MutableLiveData<>();
    public final MutableLiveData<String> l = new MutableLiveData<>();

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<Unit> f9630m = new MutableLiveData<>();
    public final MutableLiveData<Music> n = new MutableLiveData<>();
    public boolean o = true;
    public final MutableLiveData<Boolean> p = new MutableLiveData<>(Boolean.TRUE);

    public abstract AbstractC2194381Anh al1();

    public boolean bl1() {
        return false;
    }

    public abstract void el1(boolean z);

    public abstract int gl1();

    @Override // X.InterfaceC2199061AvF
    public final void onBufferingUpdate(float f) {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlaybackTimeChanged(long j) {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlaybackTimeChangedFast(long j) {
    }

    @Override // com.ss.android.ugc.aweme.player.queue.IMusicQueueListener
    public final void onPlaylistChanged(InterfaceC2195061Aon interfaceC2195061Aon) {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPrepare() {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPrepared() {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onRenderStart() {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onVideoSizeChanged(int i, int i2) {
    }

    public final String Yk1() {
        MDPageKey mDPageKey = this.d;
        if (mDPageKey != null) {
            return C2191621AjF.LIZJ(mDPageKey).LJ;
        }
        return null;
    }

    public C2189241AfP Zk1() {
        DspPlaylist dspPlaylistLJIILIIL;
        AbstractC2194381Anh abstractC2194381AnhAl1 = al1();
        if (abstractC2194381AnhAl1 != null && (dspPlaylistLJIILIIL = abstractC2194381AnhAl1.LJIILIIL()) != null) {
            return dspPlaylistLJIILIIL.LJIIJJI();
        }
        return null;
    }

    @Override // X.C1363370lTQ, androidx.lifecycle.ViewModel
    public void onCleared() {
        AbstractC2194381Anh abstractC2194381AnhAl1 = al1();
        if (abstractC2194381AnhAl1 != null) {
            abstractC2194381AnhAl1.LJII(this);
        }
        AbstractC2194381Anh abstractC2194381AnhAl12 = al1();
        if (abstractC2194381AnhAl12 != null) {
            abstractC2194381AnhAl12.removeMusicQueueListener(this);
        }
        EventBusWrapper.unregister(this);
        super.onCleared();
    }

    public final boolean dl1() {
        DspPlaylist dspPlaylistLJIILIIL;
        String str;
        AbstractC2194381Anh abstractC2194381AnhAl1 = al1();
        if (abstractC2194381AnhAl1 != null && (dspPlaylistLJIILIIL = abstractC2194381AnhAl1.LJIILIIL()) != null) {
            C2189241AfP c2189241AfPZk1 = Zk1();
            if (c2189241AfPZk1 != null) {
                str = c2189241AfPZk1.LIZ;
            } else {
                str = null;
            }
            return TextUtils.equals(str, dspPlaylistLJIILIIL.LJIIJJI().LIZ);
        }
        return false;
    }

    @Override // X.InterfaceC2199061AvF
    public final void onCompletion() {
        C2194581Ao1 current;
        IPlayable lunaOriginData;
        PlayMode playMode;
        AbstractC2194381Anh abstractC2194381AnhAl1;
        Boolean boolValueOf;
        AbstractC2194381Anh abstractC2194381AnhAl12;
        Boolean value;
        MDLunaDataSource mDLunaDataSource;
        if (dl1() && !this.q) {
            List<String> list = C3240017j.LIZ;
            String name = ActivityStack.getTopActivity().getClass().getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            if (C3240017j.LIZ(name)) {
                return;
            }
            AbstractC2194381Anh abstractC2194381AnhAl13 = al1();
            C2194581Ao1 current2 = null;
            if (abstractC2194381AnhAl13 != null) {
                current = abstractC2194381AnhAl13.getCurrent();
            } else {
                current = null;
            }
            if ((current instanceof MDLunaDataSource) && (mDLunaDataSource = (MDLunaDataSource) current) != null) {
                lunaOriginData = mDLunaDataSource.getLunaOriginData();
            } else {
                lunaOriginData = null;
            }
            AbstractC2194381Anh abstractC2194381AnhAl14 = al1();
            if (abstractC2194381AnhAl14 != null) {
                playMode = abstractC2194381AnhAl14.getPlayMode();
            } else {
                playMode = null;
            }
            boolean z = false;
            if (playMode == PlayMode.SINGLE_LOOP || (this.r && !ActivityStack.isAppBackGround())) {
                if (lunaOriginData != null && C2194531Anw.LJIJJ(lunaOriginData)) {
                    z = true;
                }
                if (z && !LunaCommercializationAB.LIZ()) {
                    MiniLunaDiversionPopupCenter miniLunaDiversionPopupCenter = MiniLunaDiversionPopupCenter.LIZ;
                    PageContext pageContext = this.b;
                    ALambdaS877S0100000_46 aLambdaS877S0100000_46 = new ALambdaS877S0100000_46(this, 387);
                    miniLunaDiversionPopupCenter.getClass();
                    if (MiniLunaDiversionPopupCenter.LIZIZ(lunaOriginData, pageContext, aLambdaS877S0100000_46) != MiniLunaDiversionPopupCenter.DiversionPopupShowResult.SUCCESS && (abstractC2194381AnhAl1 = al1()) != null) {
                        AbstractC2194381Anh abstractC2194381AnhAl15 = al1();
                        if (abstractC2194381AnhAl15 != null) {
                            current2 = abstractC2194381AnhAl15.getCurrent();
                        }
                        abstractC2194381AnhAl1.LJIIIZ(current2, new C18RH("FROM_AUTO_SINGLE_LOOP"));
                        return;
                    }
                    return;
                }
                AbstractC2194381Anh abstractC2194381AnhAl16 = al1();
                if (abstractC2194381AnhAl16 != null) {
                    AbstractC2194381Anh abstractC2194381AnhAl17 = al1();
                    if (abstractC2194381AnhAl17 != null) {
                        current2 = abstractC2194381AnhAl17.getCurrent();
                    }
                    abstractC2194381AnhAl16.LJIIIZ(current2, new C18RH("FROM_AUTO_SINGLE_LOOP"));
                    return;
                }
                return;
            }
            AbstractC2194381Anh abstractC2194381AnhAl18 = al1();
            if (abstractC2194381AnhAl18 != null && (boolValueOf = Boolean.valueOf(abstractC2194381AnhAl18.LJI(-1))) != null) {
                boolValueOf.booleanValue();
                if (boolValueOf.booleanValue()) {
                    if (this.o || ((value = this.p.getValue()) != null && (!value.booleanValue()))) {
                        if (((!(al1() instanceof C2192911AlK) && !(al1() instanceof C2194411Ank)) || !MusicDspSubPlayerActivity.f9637m) && (abstractC2194381AnhAl12 = al1()) != null) {
                            abstractC2194381AnhAl12.LJJII(new C18RH("FROM_FINISH_TO_NEXT"));
                        }
                        this.h.setValue(null);
                        return;
                    }
                    if (lunaOriginData != null && C2194531Anw.LJIJJ(lunaOriginData) && !LunaCommercializationAB.LIZ()) {
                        MiniLunaDiversionPopupCenter miniLunaDiversionPopupCenter2 = MiniLunaDiversionPopupCenter.LIZ;
                        PageContext pageContext2 = this.b;
                        ALambdaS877S0100000_46 aLambdaS877S0100000_462 = new ALambdaS877S0100000_46(this, 386);
                        miniLunaDiversionPopupCenter2.getClass();
                        if (MiniLunaDiversionPopupCenter.LIZIZ(lunaOriginData, pageContext2, aLambdaS877S0100000_462) != MiniLunaDiversionPopupCenter.DiversionPopupShowResult.SUCCESS) {
                            this.k.setValue(null);
                            return;
                        }
                        return;
                    }
                    this.k.setValue(null);
                }
            }
        }
    }

    public void onError(C2195581Apd errorCode) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onLoadStateChanged(LoadingState loadingState) {
        Intrinsics.checkNotNullParameter(loadingState, "loadingState");
    }

    @Override // com.ss.android.ugc.aweme.player.queue.IMusicQueueListener
    public void onPlayModeChanged(PlayMode playMode) {
        Intrinsics.checkNotNullParameter(playMode, "playMode");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlayableChanged(C2194581Ao1 playable) {
        Intrinsics.checkNotNullParameter(playable, "playable");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlayerInfoSet(IPlayable playable) {
        Intrinsics.checkNotNullParameter(playable, "playable");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onSeekStateChanged(SeekState seekState) {
        Intrinsics.checkNotNullParameter(seekState, "seekState");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onLoadMore(C2192581Akn c2192581Akn) {
        if (c2192581Akn != null) {
            this.i.setValue(null);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onMusicDelete(C2191961Ajn c2191961Ajn) {
        C2189241AfP c2189241AfPZk1;
        if (c2191961Ajn != null && (c2189241AfPZk1 = Zk1()) != null && c2189241AfPZk1.LIZJ(c2191961Ajn.LIZLLL)) {
            this.l.setValue(c2191961Ajn.LIZJ);
        }
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlaybackStateChanged(PlaybackState currentState) {
        Intrinsics.checkNotNullParameter(currentState, "currentState");
        List<String> list = C3240017j.LIZ;
        String name = ActivityStack.getTopActivity().getClass().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        if (C3240017j.LIZ(name) && currentState == PlaybackState.PLAYBACK_STATE_PLAYING) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "MDPlayerBaseViewModel_onPlaybackStateChanged");
            transmitHandler.post(new Runnable() { // from class: X.1Akl
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC2194381Anh abstractC2194381AnhAl1 = this.a.al1();
                    if (abstractC2194381AnhAl1 != null) {
                        abstractC2194381AnhAl1.pause(null);
                    }
                }
            });
        }
    }

    public void fl1(boolean z) {
        DspPlaylist dspPlaylistLJIILIIL;
        DspDataLoader dspDataLoaderLJI;
        AbstractC2194381Anh abstractC2194381AnhAl1 = al1();
        if (abstractC2194381AnhAl1 != null && (dspPlaylistLJIILIIL = abstractC2194381AnhAl1.LJIILIIL()) != null && (dspDataLoaderLJI = dspPlaylistLJIILIIL.LJI()) != null) {
            C2187991AdO c2187991AdO = new C2187991AdO();
            c2187991AdO.LIZ = gl1();
            c2187991AdO.LIZIZ = this.c;
            MDPageKey mDPageKey = this.d;
            if (mDPageKey != null) {
                C2191621AjF.LIZJ(mDPageKey);
            }
            c2187991AdO.LIZLLL = Yk1();
            c2187991AdO.LJI = bl1();
            dspDataLoaderLJI.LIZJ(new C2188001AdP(c2187991AdO)).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, 360), 59), new AConsumerS133S0100000_46((Function1) new ALambdaS90S0110000_20(false, this, 3), 59));
        }
    }

    public void cl1(DspScene scene, MDPageKey mDPageKey) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.c = scene;
        this.d = mDPageKey;
        AbstractC2194381Anh abstractC2194381AnhAl1 = al1();
        if (abstractC2194381AnhAl1 != null) {
            abstractC2194381AnhAl1.LJIJ(this);
        }
        AbstractC2194381Anh abstractC2194381AnhAl12 = al1();
        if (abstractC2194381AnhAl12 != null) {
            abstractC2194381AnhAl12.addMusicQueueListener(this);
        }
        EventBusWrapper.register(this);
    }

    public void onCurrentDataSourceChanged(C2194581Ao1 c2194581Ao1, C18RH c18rh) {
        String str;
        if (!dl1()) {
            if (c18rh != null) {
                str = c18rh.LIZ;
            } else {
                str = null;
            }
            if (!Intrinsics.areEqual(str, "vip status change")) {
                return;
            }
        }
        this.h.setValue(c18rh);
    }
}
