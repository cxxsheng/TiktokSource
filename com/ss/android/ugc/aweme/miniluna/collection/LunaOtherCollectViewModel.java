package com.ss.android.ugc.aweme.miniluna.collection;

import X.AbstractC2194381Anh;
import X.C1216650hem;
import X.C1363370lTQ;
import X.C18RH;
import X.C2187991AdO;
import X.C2188001AdP;
import X.C2189431Afi;
import X.C2189591Afy;
import X.C2189651Ag4;
import X.C2191221Aib;
import X.C2191621AjF;
import X.C2194521Anv;
import X.C2194581Ao1;
import X.C2194861AoT;
import X.C2195581Apd;
import X.InterfaceC2189141AfF;
import X.InterfaceC2195061Aon;
import X.InterfaceC2199061AvF;
import Y.AConsumerS133S0100000_46;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.apibean.SongListInfo;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.dsp.MDPageKey;
import com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.DspScene;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspDataLoader;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist;
import com.ss.android.ugc.aweme.miniluna.repo.LunaRepository;
import com.ss.android.ugc.aweme.player.player.LoadingState;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import com.ss.android.ugc.aweme.player.player.SeekState;
import com.ss.android.ugc.aweme.player.queue.IMusicQueueListener;
import com.ss.android.ugc.aweme.player.queue.PlayMode;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS911S0100000_27;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class LunaOtherCollectViewModel extends C1363370lTQ implements InterfaceC2189141AfF, InterfaceC2199061AvF, IMusicQueueListener {
    public DspPlaylist c;
    public MDPageKey d;
    public C2194581Ao1 f;
    public ArrayList<SongListInfo> g;
    public long h;
    public String i;
    public String j;
    public DspScene e = DspScene.FULL_SONG;
    public final MutableLiveData<C2189651Ag4> k = new MutableLiveData<>();
    public final MutableLiveData<Integer> l = new MutableLiveData<>();

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<Boolean> f11266m = new MutableLiveData<>();
    public final MutableLiveData<Boolean> n = new MutableLiveData<>();
    public final MutableLiveData<List<Object>> o = new MutableLiveData<>();
    public final MutableLiveData<Boolean> p = new MutableLiveData<>();
    public final MutableLiveData<C2189591Afy> q = new MutableLiveData<>();
    public final MutableLiveData<PlayMode> r = new MutableLiveData<>();
    public final MutableLiveData<C2189651Ag4> s = new MutableLiveData<>();

    /* renamed from: t, reason: collision with root package name */
    public final MutableLiveData<C2189651Ag4> f11267t = new MutableLiveData<>();
    public final MutableLiveData<Pair<C2194521Anv, Throwable>> u = new MutableLiveData<>();
    public final MutableLiveData<SongListInfo> v = new MutableLiveData<>();
    public final MutableLiveData<String> w = new MutableLiveData<>();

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

    public final AbstractC2194381Anh Yk1() {
        C2191221Aib c2191221AibLIZLLL;
        MDPageKey mDPageKey = this.d;
        if (mDPageKey != null && (c2191221AibLIZLLL = C2191621AjF.LIZLLL(mDPageKey)) != null) {
            return c2191221AibLIZLLL.LIZIZ;
        }
        return null;
    }

    @Override // X.C1363370lTQ, androidx.lifecycle.ViewModel
    public final void onCleared() {
        AbstractC2194381Anh abstractC2194381AnhYk1 = Yk1();
        if (abstractC2194381AnhYk1 != null) {
            abstractC2194381AnhYk1.LJII(this);
        }
        AbstractC2194381Anh abstractC2194381AnhYk12 = Yk1();
        if (abstractC2194381AnhYk12 != null) {
            abstractC2194381AnhYk12.removeMusicQueueListener(this);
        }
        EventBusWrapper.unregister(this);
        this.f = null;
        super.onCleared();
    }

    public final ArrayList<SongListInfo> Zk1() {
        List<SongListInfo> listSubList;
        ArrayList<SongListInfo> arrayList = this.g;
        if (arrayList != null && arrayList.size() > 6) {
            ArrayList<SongListInfo> arrayList2 = this.g;
            if (arrayList2 != null && (listSubList = arrayList2.subList(0, 6)) != null) {
                return new ArrayList<>(listSubList);
            }
            return null;
        }
        return this.g;
    }

    public final void al1() {
        C2194861AoT c2194861AoT = LunaRepository.LIZ;
        String str = this.j;
        if (str == null) {
            str = "";
        }
        Disposable disposableSubscribe = LunaRepository.LIZ(str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, 525), 80), new AConsumerS133S0100000_46((Function1) AFLambdaS383S0000000_25.get$arr$(440), 80));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        C2189431Afi.LIZ(disposableSubscribe, this);
    }

    public final void loadMore() {
        DspDataLoader dspDataLoaderLJI;
        Disposable disposableSubscribe;
        DspPlaylist dspPlaylist = this.c;
        if (dspPlaylist != null && (dspDataLoaderLJI = dspPlaylist.LJI()) != null) {
            C2187991AdO c2187991AdO = new C2187991AdO();
            c2187991AdO.LIZ = 50;
            c2187991AdO.LIZIZ = this.e;
            c2187991AdO.LIZLLL = this.j;
            c2187991AdO.LJFF = 4;
            c2187991AdO.LJI = true;
            Observable<List<C2194581Ao1>> observableLIZJ = dspDataLoaderLJI.LIZJ(new C2188001AdP(c2187991AdO));
            if (observableLIZJ != null && (disposableSubscribe = observableLIZJ.subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, 524), 80), new AConsumerS133S0100000_46((Function1) new ALambdaS911S0100000_27(this, 65), 80))) != null) {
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
        this.c = playlist;
    }

    @Override // com.ss.android.ugc.aweme.player.queue.IMusicQueueListener
    public final void onPlayModeChanged(PlayMode playMode) {
        Intrinsics.checkNotNullParameter(playMode, "playMode");
        this.r.postValue(playMode);
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlaybackStateChanged(PlaybackState currentState) {
        Intrinsics.checkNotNullParameter(currentState, "currentState");
        int i = C1216650hem.LIZ[currentState.ordinal()];
        if (i != 1 && i != 2 && i != 3) {
            return;
        }
        this.q.setValue(new C2189591Afy(this.f, currentState));
    }

    @Override // com.ss.android.ugc.aweme.player.queue.IMusicQueueListener
    public final void onCurrentDataSourceChanged(C2194581Ao1 c2194581Ao1, C18RH c18rh) {
        C2194581Ao1 c2194581Ao12 = this.f;
        if (c2194581Ao12 != null) {
            this.q.setValue(new C2189591Afy(c2194581Ao12, PlaybackState.PLAYBACK_STATE_STOPPED));
        }
        this.f = c2194581Ao1;
    }
}
