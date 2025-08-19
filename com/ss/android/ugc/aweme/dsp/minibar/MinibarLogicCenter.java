package com.ss.android.ugc.aweme.dsp.minibar;

import X.AbstractC2194381Anh;
import X.C1362890lSe;
import X.C1363370lTQ;
import X.C18RH;
import X.C2187991AdO;
import X.C2188001AdP;
import X.C2189081Af9;
import X.C2191121AiR;
import X.C2191161AiV;
import X.C2191171AiW;
import X.C2191181AiX;
import X.C2191221Aib;
import X.C2191251Aie;
import X.C2191511Aj4;
import X.C2191621AjF;
import X.C2192731Al2;
import X.C2192911AlK;
import X.C2194001An5;
import X.C2194521Anv;
import X.C2194581Ao1;
import X.C2195581Apd;
import X.InterfaceC2190191Agw;
import X.InterfaceC2191151AiU;
import X.InterfaceC2195061Aon;
import X.InterfaceC2197911AtO;
import X.InterfaceC2199061AvF;
import X.InterfaceC2199991Awk;
import Y.AConsumerS133S0100000_46;
import android.content.Context;
import android.os.Handler;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.dsp.MDPageKey;
import com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.DspScene;
import com.ss.android.ugc.aweme.dsp.minibar.MinibarLogicCenter;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspDataLoader;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist;
import com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource;
import com.ss.android.ugc.aweme.dsp.playpage.queuedialog.MDPlayQueueDialog;
import com.ss.android.ugc.aweme.player.player.LoadingState;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import com.ss.android.ugc.aweme.player.player.SeekState;
import com.ss.android.ugc.aweme.player.queue.IMusicQueueListener;
import com.ss.android.ugc.aweme.player.queue.PlayMode;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.Observable;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes42.dex */
public final class MinibarLogicCenter extends C2191121AiR implements IMusicQueueListener, InterfaceC2199061AvF {
    public final InterfaceC2191151AiU c;
    public final InterfaceC2190191Agw d;
    public final MutableLiveData<C2194521Anv> e;
    public final MutableLiveData<Pair<Long, Long>> f;
    public final MutableLiveData<Boolean> g;
    public final MutableLiveData<Boolean> h;
    public boolean i;
    public C2191221Aib j;
    public AbstractC2194381Anh k;
    public C2189081Af9 l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f9598m;
    public final Lazy n;
    public final C2191161AiV o;
    public final C2191171AiW p;

    @Override // X.InterfaceC2199061AvF
    public final void onBufferingUpdate(float f) {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onCompletion() {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlaybackTimeChangedFast(long j) {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPrepare() {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPrepared() {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onVideoSizeChanged(int i, int i2) {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onRenderStart() {
        LJIIJJI(true);
    }

    @Override // X.C2191121AiR
    public final void LIZLLL() {
        C2192731Al2 c2192731Al2;
        C2192911AlK c2192911AlK;
        MDPageKey mDPageKey;
        EventBusWrapper.unregister(this);
        C2191251Aie c2191251Aie = this.b;
        if (c2191251Aie != null && (mDPageKey = c2191251Aie.LIZ) != null) {
            MiniBarVisibleUtil.LIZ.getClass();
            HashMap<MDPageKey, Boolean> map = MiniBarVisibleUtil.LIZIZ;
            map.remove(mDPageKey);
            if (map.isEmpty()) {
                MiniBarVisibleUtil.LIZJ = false;
            }
        }
        C2191221Aib c2191221Aib = this.j;
        if (c2191221Aib != null && (c2192911AlK = c2191221Aib.LIZ) != null) {
            c2192911AlK.LJJIII(this.o);
        }
        C2191221Aib c2191221Aib2 = this.j;
        if (c2191221Aib2 != null && (c2192731Al2 = c2191221Aib2.LIZIZ) != null) {
            c2192731Al2.LJJIII(this.p);
        }
        AbstractC2194381Anh abstractC2194381Anh = this.k;
        if (abstractC2194381Anh != null) {
            abstractC2194381Anh.LJII(this);
            abstractC2194381Anh.removeMusicQueueListener(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI() {
        /*
            r3 = this;
            X.1Anh r0 = r3.k
            if (r0 == 0) goto L41
            com.ss.android.ugc.aweme.player.player.PlaybackState r0 = r0.LIZ()
            if (r0 == 0) goto L41
            boolean r1 = r0.isPlayingState()
            r0 = 1
            if (r1 != r0) goto L41
        L11:
            r2 = 0
            if (r0 == 0) goto L1c
            X.1Anh r0 = r3.k
            if (r0 == 0) goto L1b
            r0.pause(r2)
        L1b:
            return
        L1c:
            X.1Anh r0 = r3.k
            if (r0 == 0) goto L30
            com.ss.android.ugc.aweme.player.player.PlaybackState r1 = r0.LIZ()
        L24:
            com.ss.android.ugc.aweme.player.player.PlaybackState r0 = com.ss.android.ugc.aweme.player.player.PlaybackState.PLAYBACK_STATE_PAUSED
            if (r1 != r0) goto L32
            X.1Anh r0 = r3.k
            if (r0 == 0) goto L1b
            r0.LJJIIJZLJL(r2)
            return
        L30:
            r1 = r2
            goto L24
        L32:
            X.1Anh r2 = r3.k
            if (r2 == 0) goto L1b
            X.18RH r1 = new X.18RH
            java.lang.String r0 = "other_click_minibar"
            r1.<init>(r0)
            r2.play(r1)
            return
        L41:
            r0 = 0
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dsp.minibar.MinibarLogicCenter.LJI():void");
    }

    public final void LJIIIZ() {
        boolean z;
        AbstractC2194381Anh abstractC2194381Anh = this.k;
        if (abstractC2194381Anh != null) {
            abstractC2194381Anh.LJIJ(this);
            abstractC2194381Anh.addMusicQueueListener(this);
            PlaybackState playbackStateLIZ = abstractC2194381Anh.LIZ();
            boolean z2 = true;
            if (playbackStateLIZ != null) {
                C2189081Af9 c2189081Af9 = this.l;
                if (playbackStateLIZ != PlaybackState.PLAYBACK_STATE_STOPPED) {
                    z = true;
                } else {
                    z = false;
                }
                c2189081Af9.LIZJ = z;
                this.g.postValue(Boolean.valueOf(playbackStateLIZ.isPlayingState()));
            }
            C2189081Af9 c2189081Af92 = this.l;
            if (abstractC2194381Anh.LJIILIIL() == null) {
                z2 = false;
            }
            c2189081Af92.LIZIZ = z2;
            LJ(abstractC2194381Anh.getCurrent());
            Long lLJIIIIZZ = abstractC2194381Anh.LJIIIIZZ();
            if (lLJIIIIZZ != null) {
                LJIIIIZZ(lLJIIIIZZ.longValue());
            }
        }
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlaybackTimeChanged(long j) {
        LJIIIIZZ(j);
    }

    @Override // X.InterfaceC2199061AvF
    public final void onError(C2195581Apd errorCode) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onLoadStateChanged(LoadingState loadingState) {
        Intrinsics.checkNotNullParameter(loadingState, "loadingState");
    }

    @Override // com.ss.android.ugc.aweme.player.queue.IMusicQueueListener
    public final void onPlayModeChanged(PlayMode playMode) {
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

    public final void LJFF(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LJIIJ(false);
    }

    @Override // com.ss.android.ugc.aweme.player.queue.IMusicQueueListener
    public final void onPlaylistChanged(InterfaceC2195061Aon interfaceC2195061Aon) {
        boolean z;
        C2189081Af9 c2189081Af9 = this.l;
        if (interfaceC2195061Aon != null) {
            z = true;
        } else {
            z = false;
        }
        c2189081Af9.LIZIZ = z;
    }

    @Override // X.C2191121AiR
    public final void LIZJ(int i) {
        boolean z;
        InterfaceC2191151AiU interfaceC2191151AiU = this.c;
        if (interfaceC2191151AiU == null) {
            return;
        }
        if (i != interfaceC2191151AiU.LIZ()) {
            z = true;
        } else {
            z = false;
        }
        this.l.LIZ = z;
        if (z) {
            LJIIJJI(false);
        } else {
            LJIIJ(false);
        }
    }

    public final void LJIIIIZZ(long j) {
        Long lLJIIJ;
        AbstractC2194381Anh abstractC2194381Anh = this.k;
        if (abstractC2194381Anh != null && (lLJIIJ = abstractC2194381Anh.LJIIJ()) != null) {
            this.f.postValue(TuplesKt.to(Long.valueOf(j), Long.valueOf(lLJIIJ.longValue())));
        }
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlaybackStateChanged(PlaybackState currentState) {
        boolean z;
        Intrinsics.checkNotNullParameter(currentState, "currentState");
        C2189081Af9 c2189081Af9 = this.l;
        if (currentState != PlaybackState.PLAYBACK_STATE_STOPPED) {
            z = true;
        } else {
            z = false;
        }
        c2189081Af9.LIZJ = z;
        this.g.postValue(Boolean.valueOf(currentState.isPlayingState()));
    }

    @Subscribe
    public final void subscribeSubPageClosed(C2191181AiX eventSubPlayerClose) {
        Intrinsics.checkNotNullParameter(eventSubPlayerClose, "eventSubPlayerClose");
        ((Handler) this.n.getValue()).sendEmptyMessageDelayed(((Number) this.f9598m.getValue()).intValue(), 450L);
    }

    @Override // X.C2191121AiR
    public final void LIZIZ(C2191251Aie params) {
        C2192731Al2 c2192731Al2;
        C2192911AlK c2192911AlK;
        C2192911AlK c2192911AlK2;
        C2192731Al2 c2192731Al22;
        C2192911AlK c2192911AlK3;
        Intrinsics.checkNotNullParameter(params, "params");
        this.b = params;
        EventBusWrapper.register(this);
        MDPageKey mDPageKey = params.LIZ;
        if (mDPageKey != null) {
            MiniBarVisibleUtil.LIZ.getClass();
            HashMap<MDPageKey, Boolean> map = MiniBarVisibleUtil.LIZIZ;
            if (!map.containsKey(mDPageKey)) {
                map.put(mDPageKey, Boolean.FALSE);
            }
            C2191221Aib c2191221AibLIZLLL = C2191621AjF.LIZLLL(mDPageKey);
            this.j = c2191221AibLIZLLL;
            C2192731Al2 c2192731Al23 = null;
            if (c2191221AibLIZLLL != null) {
                c2192911AlK2 = c2191221AibLIZLLL.LIZ;
                c2192731Al22 = c2191221AibLIZLLL.LIZIZ;
            } else {
                c2192911AlK2 = null;
                c2192731Al22 = null;
            }
            this.k = C1362890lSe.LIZIZ(c2192911AlK2, c2192731Al22);
            LJIIIZ();
            C2191221Aib c2191221Aib = this.j;
            if (c2191221Aib != null) {
                c2192911AlK3 = c2191221Aib.LIZ;
                c2192731Al23 = c2191221Aib.LIZIZ;
            } else {
                c2192911AlK3 = null;
            }
            AbstractC2194381Anh abstractC2194381AnhLIZIZ = C1362890lSe.LIZIZ(c2192911AlK3, c2192731Al23);
            if (abstractC2194381AnhLIZIZ != null && ((abstractC2194381AnhLIZIZ instanceof C2192731Al2) || (abstractC2194381AnhLIZIZ instanceof C2192911AlK))) {
                this.k = abstractC2194381AnhLIZIZ;
                LJIIIZ();
            }
        }
        C2191221Aib c2191221Aib2 = this.j;
        if (c2191221Aib2 != null && (c2192911AlK = c2191221Aib2.LIZ) != null) {
            c2192911AlK.LIZIZ(this.o);
        }
        C2191221Aib c2191221Aib3 = this.j;
        if (c2191221Aib3 != null && (c2192731Al2 = c2191221Aib3.LIZIZ) != null) {
            c2192731Al2.LIZIZ(this.p);
        }
        LJIIJJI(false);
    }

    public final void LJIIJ(boolean z) {
        MDPageKey mDPageKey;
        PageContext pageContext;
        C2194581Ao1 current;
        MDLunaDataSource mDLunaDataSource;
        PageContext pageContext2;
        QmiHandler.removeMessages2((Handler) this.n.getValue(), ((Number) this.f9598m.getValue()).intValue());
        this.h.postValue(Boolean.FALSE);
        AbstractC2194381Anh abstractC2194381Anh = this.k;
        IPlayable lunaOriginData = null;
        if (abstractC2194381Anh != null && (pageContext2 = abstractC2194381Anh.b) != null) {
            mDPageKey = pageContext2.b;
        } else {
            mDPageKey = null;
            if (abstractC2194381Anh == null) {
                pageContext = null;
                current = null;
            }
            if ((current instanceof MDLunaDataSource) && (mDLunaDataSource = (MDLunaDataSource) current) != null) {
                lunaOriginData = mDLunaDataSource.getLunaOriginData();
            }
            EventBusWrapper.post(new C2191511Aj4(false, z, mDPageKey, pageContext, lunaOriginData));
            this.i = false;
        }
        pageContext = abstractC2194381Anh.b;
        current = abstractC2194381Anh.getCurrent();
        if (current instanceof MDLunaDataSource) {
            lunaOriginData = mDLunaDataSource.getLunaOriginData();
        }
        EventBusWrapper.post(new C2191511Aj4(false, z, mDPageKey, pageContext, lunaOriginData));
        this.i = false;
    }

    public final void LJIIJJI(boolean z) {
        C2194581Ao1 current;
        MDPageKey mDPageKey;
        PageContext pageContext;
        C2194581Ao1 current2;
        MDLunaDataSource mDLunaDataSource;
        PageContext pageContext2;
        Long lLJIIIIZZ;
        C2189081Af9 c2189081Af9 = this.l;
        if (c2189081Af9.LIZ && c2189081Af9.LIZIZ && c2189081Af9.LIZJ) {
            AbstractC2194381Anh abstractC2194381Anh = this.k;
            IPlayable lunaOriginData = null;
            if (abstractC2194381Anh != null) {
                current = abstractC2194381Anh.getCurrent();
            } else {
                current = null;
            }
            if (!(current instanceof C2194001An5)) {
                this.h.postValue(Boolean.TRUE);
                AbstractC2194381Anh abstractC2194381Anh2 = this.k;
                if (abstractC2194381Anh2 != null && (lLJIIIIZZ = abstractC2194381Anh2.LJIIIIZZ()) != null) {
                    LJIIIIZZ(lLJIIIIZZ.longValue());
                }
                AbstractC2194381Anh abstractC2194381Anh3 = this.k;
                if (abstractC2194381Anh3 != null && (pageContext2 = abstractC2194381Anh3.b) != null) {
                    mDPageKey = pageContext2.b;
                } else {
                    mDPageKey = null;
                    if (abstractC2194381Anh3 == null) {
                        pageContext = null;
                        current2 = null;
                    }
                    if ((current2 instanceof MDLunaDataSource) && (mDLunaDataSource = (MDLunaDataSource) current2) != null) {
                        lunaOriginData = mDLunaDataSource.getLunaOriginData();
                    }
                    EventBusWrapper.post(new C2191511Aj4(true, z, mDPageKey, pageContext, lunaOriginData));
                    this.i = true;
                    return;
                }
                pageContext = abstractC2194381Anh3.b;
                current2 = abstractC2194381Anh3.getCurrent();
                if (current2 instanceof MDLunaDataSource) {
                    lunaOriginData = mDLunaDataSource.getLunaOriginData();
                }
                EventBusWrapper.post(new C2191511Aj4(true, z, mDPageKey, pageContext, lunaOriginData));
                this.i = true;
                return;
            }
        }
        LJIIJ(z);
    }

    public final void LJ(C2194581Ao1 c2194581Ao1) {
        AbstractC2194381Anh abstractC2194381Anh;
        DspDataLoader dspDataLoaderLJI;
        MDPageKey mDPageKey;
        MDPageKey mDPageKey2;
        String str = null;
        if ((c2194581Ao1 instanceof C2194521Anv) && c2194581Ao1 != null) {
            this.e.postValue(c2194581Ao1);
            if (this.i && (abstractC2194381Anh = this.k) != null) {
                DspPlaylist dspPlaylistLJIILIIL = abstractC2194381Anh.LJIILIIL();
                boolean z = true;
                if (dspPlaylistLJIILIIL != null && dspPlaylistLJIILIIL.LJIILJJIL(c2194581Ao1) && dspPlaylistLJIILIIL != null) {
                    DspDataLoader dspDataLoaderLJI2 = dspPlaylistLJIILIIL.LJI();
                    if ((dspDataLoaderLJI2 != null && dspDataLoaderLJI2.LIZJ) || (dspDataLoaderLJI = dspPlaylistLJIILIIL.LJI()) == null) {
                        return;
                    }
                    C2187991AdO c2187991AdO = new C2187991AdO();
                    c2187991AdO.LIZ = 6;
                    c2187991AdO.LIZIZ = DspScene.FULL_SONG;
                    C2191251Aie c2191251Aie = this.b;
                    if (c2191251Aie != null && (mDPageKey2 = c2191251Aie.LIZ) != null) {
                        C2191621AjF.LIZJ(mDPageKey2);
                    }
                    C2191251Aie c2191251Aie2 = this.b;
                    if (c2191251Aie2 != null && (mDPageKey = c2191251Aie2.LIZ) != null) {
                        str = C2191621AjF.LIZJ(mDPageKey).LJ;
                    }
                    c2187991AdO.LIZLLL = str;
                    InterfaceC2190191Agw interfaceC2190191Agw = this.d;
                    if (interfaceC2190191Agw == null || !interfaceC2190191Agw.useMiniLuna()) {
                        z = false;
                    }
                    c2187991AdO.LJI = z;
                    Observable<List<C2194581Ao1>> observableLIZJ = dspDataLoaderLJI.LIZJ(new C2188001AdP(c2187991AdO));
                    if (observableLIZJ == null) {
                        return;
                    }
                    observableLIZJ.subscribe(new AConsumerS133S0100000_46((Function1) AFLambdaS405S0000000_46.get$arr$(BuildConfig.VERSION_CODE), 43), new AConsumerS133S0100000_46((Function1) AFLambdaS383S0000000_25.get$arr$(308), 43));
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.player.queue.IMusicQueueListener
    public final void onCurrentDataSourceChanged(C2194581Ao1 c2194581Ao1, C18RH c18rh) {
        LJ(c2194581Ao1);
    }

    public final void LJII(FragmentActivity host, InterfaceC2197911AtO cleanListener) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(cleanListener, "cleanListener");
        MDPlayQueueDialog mDPlayQueueDialog = new MDPlayQueueDialog(host, this.k, DspScene.FULL_SONG);
        mDPlayQueueDialog.setOnCleanListener(cleanListener);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(mDPlayQueueDialog);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.1AiV] */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.1AiW] */
    public MinibarLogicCenter(C1363370lTQ viewModel, InterfaceC2191151AiU interfaceC2191151AiU, InterfaceC2190191Agw interfaceC2190191Agw) {
        super(viewModel);
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.c = interfaceC2191151AiU;
        this.d = interfaceC2190191Agw;
        this.e = new MutableLiveData<>();
        this.f = new MutableLiveData<>();
        this.g = new MutableLiveData<>();
        this.h = new MutableLiveData<>();
        this.l = new C2189081Af9();
        this.f9598m = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 166));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 165));
        this.o = new InterfaceC2199991Awk() { // from class: X.1AiV
            @Override // X.InterfaceC2199991Awk
            public final boolean pause(C18RH c18rh) {
                return false;
            }

            @Override // X.InterfaceC2199991Awk
            public final boolean resume(C18RH c18rh) {
                return false;
            }

            @Override // X.InterfaceC2199991Awk
            public final boolean seek() {
                return false;
            }

            @Override // X.InterfaceC2199991Awk
            public final boolean stop(C18RH c18rh) {
                return false;
            }

            @Override // X.InterfaceC2199991Awk
            public final C2194581Ao1 processPlayable(C2194581Ao1 playable) {
                Intrinsics.checkNotNullParameter(playable, "playable");
                return playable;
            }

            @Override // X.InterfaceC2199991Awk
            public final boolean play(C18RH c18rh) {
                C2192911AlK c2192911AlK;
                MinibarLogicCenter minibarLogicCenter = this.a;
                AbstractC2194381Anh abstractC2194381Anh = minibarLogicCenter.k;
                if (!(abstractC2194381Anh instanceof C2192911AlK)) {
                    if (abstractC2194381Anh != null) {
                        abstractC2194381Anh.LJII(minibarLogicCenter);
                        abstractC2194381Anh.removeMusicQueueListener(minibarLogicCenter);
                    }
                    MinibarLogicCenter minibarLogicCenter2 = this.a;
                    C2191221Aib c2191221Aib = minibarLogicCenter2.j;
                    if (c2191221Aib != null) {
                        c2192911AlK = c2191221Aib.LIZ;
                    } else {
                        c2192911AlK = null;
                    }
                    minibarLogicCenter2.k = c2192911AlK;
                    minibarLogicCenter2.LJIIIZ();
                    return false;
                }
                return false;
            }
        };
        this.p = new InterfaceC2199991Awk() { // from class: X.1AiW
            @Override // X.InterfaceC2199991Awk
            public final boolean pause(C18RH c18rh) {
                return false;
            }

            @Override // X.InterfaceC2199991Awk
            public final boolean resume(C18RH c18rh) {
                return false;
            }

            @Override // X.InterfaceC2199991Awk
            public final boolean seek() {
                return false;
            }

            @Override // X.InterfaceC2199991Awk
            public final boolean stop(C18RH c18rh) {
                return false;
            }

            @Override // X.InterfaceC2199991Awk
            public final C2194581Ao1 processPlayable(C2194581Ao1 playable) {
                Intrinsics.checkNotNullParameter(playable, "playable");
                return playable;
            }

            @Override // X.InterfaceC2199991Awk
            public final boolean play(C18RH c18rh) {
                C2192731Al2 c2192731Al2;
                MinibarLogicCenter minibarLogicCenter = this.a;
                AbstractC2194381Anh abstractC2194381Anh = minibarLogicCenter.k;
                if (!(abstractC2194381Anh instanceof C2192731Al2)) {
                    if (abstractC2194381Anh != null) {
                        abstractC2194381Anh.LJII(minibarLogicCenter);
                        abstractC2194381Anh.removeMusicQueueListener(minibarLogicCenter);
                    }
                    MinibarLogicCenter minibarLogicCenter2 = this.a;
                    C2191221Aib c2191221Aib = minibarLogicCenter2.j;
                    if (c2191221Aib != null) {
                        c2192731Al2 = c2191221Aib.LIZIZ;
                    } else {
                        c2192731Al2 = null;
                    }
                    minibarLogicCenter2.k = c2192731Al2;
                    minibarLogicCenter2.LJIIIZ();
                    return false;
                }
                return false;
            }
        };
    }
}
