package com.ss.android.ugc.aweme.dsp.playlist.userplaylist;

import X.C1363370lTQ;
import X.C2189081Af9;
import X.C2189431Afi;
import X.C2189441Afj;
import X.C2191251Aie;
import X.InterfaceC2190191Agw;
import Y.AConsumerS133S0100000_46;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.apibean.SongListInfo;
import com.ss.android.ugc.aweme.dsp.MDPageKey;
import com.ss.android.ugc.aweme.dsp.TabInfo;
import com.ss.android.ugc.aweme.dsp.common.api.bean.MusicMixedCollectionsResponse;
import com.ss.android.ugc.aweme.dsp.common.api.bean.MusicMixedCursor;
import com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.CollectStatus;
import com.ss.android.ugc.aweme.dsp.common.repo.DspRepository;
import com.ss.android.ugc.aweme.dsp.minibar.MinibarLogicCenter;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public class BaseUserPlaylistViewModel extends C1363370lTQ {
    public final MutableLiveData<MusicMixedCollectionsResponse> c = new MutableLiveData<>();
    public final MutableLiveData<Boolean> d = new MutableLiveData<>();
    public final MutableLiveData<String> e = new MutableLiveData<>();
    public final MinibarLogicCenter f = new MinibarLogicCenter(this, null, new InterfaceC2190191Agw() { // from class: X.1Afa
        @Override // X.InterfaceC2190191Agw
        public final boolean useMiniLuna() {
            return this.LIZ.Zk1();
        }
    });
    public final TabInfo g = TabInfo.DSP_SONG_LIST;
    public String h;
    public String i;

    public boolean Zk1() {
        return false;
    }

    public void bl1(SongListInfo songListInfo, int i) {
        Intrinsics.checkNotNullParameter(songListInfo, "songListInfo");
    }

    public void cl1(String str, int i, MusicMixedCursor mixedCursor) {
        Intrinsics.checkNotNullParameter(mixedCursor, "mixedCursor");
    }

    @Override // X.C1363370lTQ, androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        this.f.LIZLLL();
    }

    public void al1(MDPageKey mDPageKey) {
        C2189081Af9 c2189081Af9 = new C2189081Af9();
        c2189081Af9.LIZ = true;
        MinibarLogicCenter minibarLogicCenter = this.f;
        minibarLogicCenter.getClass();
        minibarLogicCenter.l = c2189081Af9;
        boolean z = false;
        this.f.LIZIZ(new C2191251Aie(mDPageKey, this.g, AccountProxyService.userService().isLogin(), z, z));
    }

    public final void Yk1(SongListInfo songListInfo) {
        Observable observableLIZLLL;
        if (songListInfo == null) {
            return;
        }
        this.d.postValue(Boolean.TRUE);
        String str = "";
        if (C2189441Afj.LIZIZ(songListInfo)) {
            String id = songListInfo.getId();
            if (id != null) {
                str = id;
            }
            observableLIZLLL = DspRepository.LJ(str, Zk1());
        } else {
            String id2 = songListInfo.getId();
            if (id2 != null) {
                str = id2;
            }
            observableLIZLLL = DspRepository.LIZLLL(CollectStatus.UNCOLLECTED.getStatusValue(), str, Zk1());
        }
        Disposable disposableSubscribe = observableLIZLLL.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS518S0200000_46(this, songListInfo, 85), 57), new AConsumerS133S0100000_46((Function1) new ALambdaS518S0200000_46(this, songListInfo, 86), 57));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        C2189431Afi.LIZ(disposableSubscribe, this);
    }
}
