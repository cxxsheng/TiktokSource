package com.ss.android.ugc.aweme.dsp.collect;

import X.AbstractC2194381Anh;
import X.C1216620hej;
import X.C1363370lTQ;
import X.C18RH;
import X.C19883912kE;
import X.C2187991AdO;
import X.C2188001AdP;
import X.C2188411Ae4;
import X.C2189431Afi;
import X.C2189441Afj;
import X.C2189601Afz;
import X.C2189641Ag3;
import X.C2191221Aib;
import X.C2191621AjF;
import X.C2192291AkK;
import X.C2192381AkT;
import X.C2194521Anv;
import X.C2194581Ao1;
import X.C2195581Apd;
import X.C2195781Apx;
import X.InterfaceC2189141AfF;
import X.InterfaceC2195061Aon;
import X.InterfaceC2199061AvF;
import Y.AConsumerS133S0100000_46;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.apibean.SongListInfo;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.dsp.MDPageKey;
import com.ss.android.ugc.aweme.dsp.TabInfo;
import com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.CollectScene;
import com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.CollectStatus;
import com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.DspScene;
import com.ss.android.ugc.aweme.dsp.common.repo.DspRepository;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil;
import com.ss.android.ugc.aweme.dsp.luna.MiniLunaPage;
import com.ss.android.ugc.aweme.dsp.luna.MiniLunaSceneName;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspDataLoader;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist;
import com.ss.android.ugc.aweme.external.DiversionEntranceParam;
import com.ss.android.ugc.aweme.musicdsp.MDMediaStruct;
import com.ss.android.ugc.aweme.musicdsp.MDMusic;
import com.ss.android.ugc.aweme.player.player.LoadingState;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import com.ss.android.ugc.aweme.player.player.SeekState;
import com.ss.android.ugc.aweme.player.queue.IMusicQueueListener;
import com.ss.android.ugc.aweme.player.queue.PlayMode;
import com.ss.android.ugc.aweme.sec.SecApiImpl;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS170S1100000_46;
import kotlin.jvm.internal.ALambdaS268S0300000_46;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class CollectViewModel extends C1363370lTQ implements InterfaceC2189141AfF, InterfaceC2199061AvF, IMusicQueueListener {
    public static final /* synthetic */ int A = 0;
    public TabInfo c;
    public boolean d;
    public DspPlaylist e;
    public MDPageKey f;
    public C2194581Ao1 h;
    public ArrayList<SongListInfo> i;
    public long k;
    public boolean l;
    public DspScene g = DspScene.FULL_SONG;
    public ArrayList<C2194521Anv> j = new ArrayList<>();

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<C2189641Ag3> f9585m = new MutableLiveData<>();
    public final MutableLiveData<Integer> n = new MutableLiveData<>();
    public final MutableLiveData<Boolean> o = new MutableLiveData<>();
    public final MutableLiveData<Boolean> p = new MutableLiveData<>();
    public final MutableLiveData<List<Object>> q = new MutableLiveData<>();
    public final MutableLiveData<Boolean> r = new MutableLiveData<>();
    public final MutableLiveData<C2189601Afz> s = new MutableLiveData<>();

    /* renamed from: t, reason: collision with root package name */
    public final MutableLiveData<PlayMode> f9586t = new MutableLiveData<>();
    public final MutableLiveData<C2189641Ag3> u = new MutableLiveData<>();
    public final MutableLiveData<C2189641Ag3> v = new MutableLiveData<>();
    public final MutableLiveData<Pair<C2194521Anv, Throwable>> w = new MutableLiveData<>();
    public final MutableLiveData<SongListInfo> x = new MutableLiveData<>();
    public final MutableLiveData<Boolean> y = new MutableLiveData<>();
    public final MutableLiveData<ArrayList<Object>> z = new MutableLiveData<>();

    @Override // X.InterfaceC2199061AvF
    public final void onBufferingUpdate(float f) {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onCompletion() {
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

    public final String Zk1() {
        MDPageKey mDPageKey = this.f;
        if (mDPageKey != null) {
            return C2191621AjF.LIZJ(mDPageKey).LJ;
        }
        return null;
    }

    public final AbstractC2194381Anh al1() {
        C2191221Aib c2191221AibLIZLLL;
        MDPageKey mDPageKey = this.f;
        if (mDPageKey != null && (c2191221AibLIZLLL = C2191621AjF.LIZLLL(mDPageKey)) != null) {
            return c2191221AibLIZLLL.LIZIZ;
        }
        return null;
    }

    @Override // X.C1363370lTQ, androidx.lifecycle.ViewModel
    public final void onCleared() {
        AbstractC2194381Anh abstractC2194381AnhAl1 = al1();
        if (abstractC2194381AnhAl1 != null) {
            abstractC2194381AnhAl1.LJII(this);
        }
        AbstractC2194381Anh abstractC2194381AnhAl12 = al1();
        if (abstractC2194381AnhAl12 != null) {
            abstractC2194381AnhAl12.removeMusicQueueListener(this);
        }
        EventBusWrapper.unregister(this);
        this.h = null;
        super.onCleared();
    }

    public final ArrayList<SongListInfo> bl1() {
        List<SongListInfo> listSubList;
        ArrayList<SongListInfo> arrayList = this.i;
        if (arrayList != null && arrayList.size() > 6) {
            ArrayList<SongListInfo> arrayList2 = this.i;
            if (arrayList2 != null && (listSubList = arrayList2.subList(0, 6)) != null) {
                return new ArrayList<>(listSubList);
            }
            return null;
        }
        return this.i;
    }

    public final void dl1() {
        TabInfo tabInfo;
        DiversionEntranceParam diversionEntranceParam;
        MiniLunaPage miniLunaPageLIZ;
        if (this.d && (tabInfo = this.c) != null) {
            PageContext pageContext = this.b;
            MiniLunaSceneName miniLunaSceneNameLIZIZ = null;
            if (pageContext != null) {
                diversionEntranceParam = pageContext.e;
                MiniLunaPage.Companion.getClass();
                miniLunaPageLIZ = C2192291AkK.LIZ(pageContext);
            } else {
                diversionEntranceParam = null;
                miniLunaPageLIZ = null;
            }
            PageContext pageContext2 = this.b;
            if (pageContext2 != null) {
                MiniLunaSceneName.Companion.getClass();
                miniLunaSceneNameLIZIZ = C2192381AkT.LIZIZ(pageContext2);
            }
            MusicLoggerUtil.LJJIFFI(tabInfo, diversionEntranceParam, "", null, null, null, null, miniLunaPageLIZ, miniLunaSceneNameLIZIZ, null);
        }
    }

    public final void cl1() {
        String str;
        MDPageKey mDPageKey = this.f;
        if (mDPageKey == null || (str = C2191621AjF.LIZJ(mDPageKey).LJ) == null) {
            str = "";
        }
        Disposable disposableSubscribe = DspRepository.LJFF(str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS170S1100000_46(this, str, 2), 38), new AConsumerS133S0100000_46((Function1) AFLambdaS383S0000000_25.get$arr$(304), 38));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        C2189431Afi.LIZ(disposableSubscribe, this);
    }

    public final void loadMore() {
        DspDataLoader dspDataLoaderLJI;
        Disposable disposableSubscribe;
        DspPlaylist dspPlaylist = this.e;
        if (dspPlaylist != null && (dspDataLoaderLJI = dspPlaylist.LJI()) != null) {
            C2187991AdO c2187991AdO = new C2187991AdO();
            c2187991AdO.LIZ = 50;
            c2187991AdO.LIZIZ = this.g;
            c2187991AdO.LIZLLL = Zk1();
            Observable<List<C2194581Ao1>> observableLIZJ = dspDataLoaderLJI.LIZJ(new C2188001AdP(c2187991AdO));
            if (observableLIZJ != null && (disposableSubscribe = observableLIZJ.subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, 231), 38), new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, 232), 38))) != null) {
                C2189431Afi.LIZ(disposableSubscribe, this);
            }
        }
    }

    @Override // X.InterfaceC2199061AvF
    public final void onError(C2195581Apd errorCode) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onLoadStateChanged(LoadingState loadingState) {
        Intrinsics.checkNotNullParameter(loadingState, "loadingState");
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

    @Override // X.InterfaceC2189141AfF
    public final void qE0(DspPlaylist playlist) {
        Intrinsics.checkNotNullParameter(playlist, "playlist");
        this.e = playlist;
    }

    @Override // com.ss.android.ugc.aweme.player.queue.IMusicQueueListener
    public final void onPlayModeChanged(PlayMode playMode) {
        Intrinsics.checkNotNullParameter(playMode, "playMode");
        this.f9586t.postValue(playMode);
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlaybackStateChanged(PlaybackState currentState) {
        Intrinsics.checkNotNullParameter(currentState, "currentState");
        int i = C1216620hej.LIZ[currentState.ordinal()];
        if (i != 1 && i != 2 && i != 3) {
            return;
        }
        this.s.setValue(new C2189601Afz(this.h, currentState));
    }

    public final void el1(SongListInfo data) {
        int iNextIndex;
        Intrinsics.checkNotNullParameter(data, "data");
        ArrayList<SongListInfo> arrayList = this.i;
        if (arrayList != null && !arrayList.isEmpty()) {
            ArrayList<SongListInfo> arrayList2 = this.i;
            if (arrayList2 != null) {
                ListIterator<SongListInfo> listIterator = arrayList2.listIterator(arrayList2.size());
                while (listIterator.hasPrevious()) {
                    SongListInfo songListInfoPrevious = listIterator.previous();
                    if (C2189441Afj.LIZIZ(songListInfoPrevious) && (songListInfoPrevious.getCategory() == 1 || songListInfoPrevious.getCategory() == 4)) {
                        iNextIndex = listIterator.nextIndex();
                        break;
                    }
                }
                iNextIndex = -1;
                int i = iNextIndex + 1;
                if (i >= arrayList2.size() && arrayList2.size() > 6) {
                    SongListInfo songListInfo = arrayList2.get(arrayList2.size() - 1);
                    Intrinsics.checkNotNullExpressionValue(songListInfo, "get(...)");
                    if (C2189441Afj.LIZIZ(songListInfo)) {
                        return;
                    }
                }
                arrayList2.add(i, data);
            }
        } else {
            ArrayList<SongListInfo> arrayList3 = new ArrayList<>();
            this.i = arrayList3;
            arrayList3.add(data);
        }
        this.k++;
        this.v.setValue(new C2189641Ag3(bl1(), this.k));
    }

    @Override // com.ss.android.ugc.aweme.player.queue.IMusicQueueListener
    public final void onCurrentDataSourceChanged(C2194581Ao1 c2194581Ao1, C18RH c18rh) {
        C2194581Ao1 c2194581Ao12 = this.h;
        if (c2194581Ao12 != null) {
            this.s.setValue(new C2189601Afz(c2194581Ao12, PlaybackState.PLAYBACK_STATE_STOPPED));
        }
        this.h = c2194581Ao1;
    }

    public final void fl1(String str, boolean z) {
        try {
            ArrayList<SongListInfo> arrayList = this.i;
            if (arrayList != null) {
                Iterator<SongListInfo> it = arrayList.iterator();
                int i = 0;
                while (it.hasNext()) {
                    if (!Intrinsics.areEqual(it.next().getId(), str)) {
                        i++;
                    } else {
                        if (i != -1) {
                            arrayList.remove(i);
                            this.k--;
                            this.v.setValue(new C2189641Ag3(bl1(), this.k));
                            if (z && arrayList.size() <= 8) {
                                cl1();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ds.col.CollectViewModel", "nodelsonli", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void Yk1(C2194521Anv data, PageContext pageContext) {
        CollectStatus collectStatus;
        String mid;
        MDMusic music;
        Intrinsics.checkNotNullParameter(data, "data");
        DspPlaylist dspPlaylist = this.e;
        if (dspPlaylist != null && dspPlaylist.LJIIJJI() != null) {
            C2188411Ae4 c2188411Ae4 = DspScene.Companion;
            CollectScene collectScene = CollectScene.MULTIPLE;
            if (collectScene != null) {
                SecApiImpl.LIZ().reportData("douyin_collect_playlist");
                C2195781Apx c2195781Apx = CollectStatus.Companion;
                CollectStatus status = data.LJIILJJIL;
                if (status == null) {
                    status = CollectStatus.UNCOLLECTED;
                }
                c2195781Apx.getClass();
                Intrinsics.checkNotNullParameter(status, "status");
                CollectStatus targetStatus = CollectStatus.UNCOLLECTED;
                if (status == targetStatus) {
                    collectStatus = CollectStatus.COLLECTED;
                } else {
                    collectStatus = targetStatus;
                }
                data.LJIILJJIL = collectStatus;
                MDMediaStruct mDMediaStruct = data.LIZ;
                if (mDMediaStruct != null && (music = mDMediaStruct.getMusic()) != null) {
                    mid = music.getMid();
                } else {
                    mid = null;
                }
                String str = data.LJI;
                CollectStatus collectStatus2 = data.LJIILJJIL;
                if (collectStatus2 != null) {
                    targetStatus = collectStatus2;
                }
                Intrinsics.checkNotNullParameter(targetStatus, "targetStatus");
                Disposable disposableSubscribe = C19883912kE.LIZ.musicCollect(mid, str, targetStatus.getStatusValue(), collectScene.getValue()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS268S0300000_46(data, pageContext, this, 5), 38), new AConsumerS133S0100000_46((Function1) new ALambdaS518S0200000_46(data, this, 40), 38));
                Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                C2189431Afi.LIZ(disposableSubscribe, this);
            }
        }
    }
}
