package com.ss.android.ugc.aweme.dsp.anchor;

import X.AbstractC2194381Anh;
import X.C1363370lTQ;
import X.C19883912kE;
import X.C2188081AdX;
import X.C2188401Ae3;
import X.C2188531AeG;
import X.C2189431Afi;
import X.C2189441Afj;
import X.C2189481Afn;
import X.InterfaceC2190111Ago;
import Y.AActionS604S0100000_46;
import Y.AConsumerS133S0100000_46;
import Y.AFunctionS477S0100000_46;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.apibean.SongListInfo;
import com.ss.android.ugc.aweme.apibean.SongListOwnerInfo;
import com.ss.android.ugc.aweme.dsp.common.repo.DspRepository;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicKVUtils;
import com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistHeadBeanWrapper;
import com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistWrapper;
import com.ss.android.ugc.aweme.dsp.playlist.dispatch.PlaylistChangeActionEnum;
import com.ss.android.ugc.aweme.external.FeedAnchorPlaylistVideoCreatePageReportData;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS111S0110000_46;
import kotlin.jvm.internal.ALambdaS36S0310000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes42.dex */
public final class FeedMusicPlaylistDetailFragmentViewModel extends C1363370lTQ implements InterfaceC2190111Ago {
    public AbstractC2194381Anh c;
    public SongListInfo l;
    public String d = "";
    public final MutableLiveData<Long> e = new MutableLiveData<>();
    public final MutableLiveData<ArrayList<MusicPlaylistWrapper>> f = new MutableLiveData<>();
    public final MutableLiveData<Boolean> g = new MutableLiveData<>();
    public final MutableLiveData<Integer> h = new MutableLiveData<>();
    public final MutableLiveData<Boolean> i = new MutableLiveData<>();
    public final MutableLiveData<Boolean> j = new MutableLiveData<>();
    public final MutableLiveData<Boolean> k = new MutableLiveData<>(Boolean.TRUE);

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<Boolean> f9574m = new MutableLiveData<>();
    public final MutableLiveData<Integer> n = new MutableLiveData<>();
    public String o = "";
    public String p = "";
    public String q = "";
    public final MutableLiveData<Long> r = new MutableLiveData<>();
    public final MutableLiveData<Boolean> s = new MutableLiveData<>();

    /* renamed from: t, reason: collision with root package name */
    public final MutableLiveData<MusicPlaylistHeadBeanWrapper> f9575t = new MutableLiveData<>();
    public final MutableLiveData<FeedAnchorPlaylistVideoCreatePageReportData> u = new MutableLiveData<>();
    public final MutableLiveData<Boolean> v = new MutableLiveData<>();
    public final MutableLiveData<Object> w = new MutableLiveData<>();
    public String x = "";
    public String y = "";
    public final MutableLiveData<Boolean> z = new MutableLiveData<>();

    @Override // X.InterfaceC2190111Ago
    public final void C81(String playlistId) {
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
    }

    @Override // X.InterfaceC2190111Ago
    public final void iV0(String playlistId, SongListInfo playlistHeadBean) {
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        Intrinsics.checkNotNullParameter(playlistHeadBean, "playlistHeadBean");
    }

    @Override // X.C1363370lTQ, androidx.lifecycle.ViewModel
    public final void onCleared() {
        C2188081AdX.LIZIZ(this);
        EventBusWrapper.unregister(this);
        super.onCleared();
    }

    public final void Yk1() {
        String secUid;
        SongListOwnerInfo ownerInfo;
        MutableLiveData<Boolean> mutableLiveData = this.f9574m;
        SongListInfo songListInfo = this.l;
        if (songListInfo != null && (ownerInfo = songListInfo.getOwnerInfo()) != null) {
            secUid = ownerInfo.getSecUid();
        } else {
            secUid = null;
        }
        mutableLiveData.postValue(Boolean.valueOf(StringsKt__StringsJVMKt.equals$default(secUid, AccountProxyService.userService().getCurSecUserId(), false, 2, null)));
    }

    public final void Zk1() {
        SongListInfo songListInfo;
        MutableLiveData<Boolean> mutableLiveData = this.z;
        SongListInfo songListInfo2 = this.l;
        boolean z = true;
        if ((songListInfo2 != null && C2189441Afj.LIZIZ(songListInfo2)) || ((songListInfo = this.l) != null && songListInfo.getCategory() == 4)) {
            z = false;
        }
        mutableLiveData.postValue(Boolean.valueOf(z));
    }

    public FeedMusicPlaylistDetailFragmentViewModel() {
        EventBusWrapper.register(this);
        C2188081AdX.LIZ(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onSongListLoadMore(C2189481Afn event) {
        Intrinsics.checkNotNullParameter(event, "event");
        throw null;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onFirstCreatePlaylistBackPressed(FeedAnchorPlaylistVideoCreatePageReportData feedAnchorPlaylistVideoCreatePageReportData) {
        Lazy lazy = MusicKVUtils.LIZ;
        if (!((Boolean) MusicKVUtils.LIZLLL("FirstCreatePlaylistRetainDialogHasShow", Boolean.FALSE)).booleanValue()) {
            this.u.postValue(feedAnchorPlaylistVideoCreatePageReportData);
        }
    }

    @Override // X.InterfaceC2190111Ago
    public final void Hv0(SongListInfo songListInfo, PlaylistChangeActionEnum playlistChangeActionEnum) {
        C2188531AeG.LIZ(songListInfo, playlistChangeActionEnum);
    }

    public final void al1(boolean z, boolean z2) {
        int iLIZ;
        long jLongValue;
        if (!Intrinsics.areEqual(this.k.getValue(), Boolean.FALSE)) {
            Integer value = this.h.getValue();
            if ((value == null || value.intValue() != 1) && !Intrinsics.areEqual(this.g.getValue(), Boolean.TRUE)) {
                ArrayList<MusicPlaylistWrapper> value2 = this.f.getValue();
                if (!z) {
                    iLIZ = 30;
                } else {
                    iLIZ = C2188401Ae3.LIZ();
                }
                Ref.IntRef intRef = new Ref.IntRef();
                ArrayList arrayList = new ArrayList();
                String str = this.d;
                Long value3 = this.e.getValue();
                if (value3 != null) {
                    jLongValue = value3.longValue();
                } else {
                    jLongValue = 0;
                }
                arrayList.add(DspRepository.LJIIIZ(true, jLongValue, str, false, iLIZ, 201));
                if (z2) {
                    arrayList.add(C19883912kE.LIZ.getBannerList(null, null, null));
                }
                Disposable disposableSubscribe = Observable.zip(arrayList, new AFunctionS477S0100000_46(AFLambdaS375S0000000_18.get$arr$(16), 4)).subscribeOn(Schedulers.io()).doOnSubscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS111S0110000_46(z, this, 5), 36)).doFinally(new AActionS604S0100000_46(this, 1)).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS36S0310000_46(this, (FeedMusicPlaylistDetailFragmentViewModel) z, (boolean) value2, (ArrayList<MusicPlaylistWrapper>) intRef, (Ref.IntRef) 0), 36), new AConsumerS133S0100000_46((Function1) new ALambdaS111S0110000_46(z, this, 6), 36));
                Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                C2189431Afi.LIZ(disposableSubscribe, this);
            }
        }
    }

    @Override // X.InterfaceC2190111Ago
    public final void ka0(String playlistId, SongListInfo songListInfo, PlaylistChangeActionEnum changeActionEnum) {
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        Intrinsics.checkNotNullParameter(songListInfo, "songListInfo");
        Intrinsics.checkNotNullParameter(changeActionEnum, "changeActionEnum");
        if (Intrinsics.areEqual(this.d, playlistId)) {
            SongListInfo songListInfo2 = this.l;
            if (songListInfo2 != null) {
                songListInfo2.setCollected(songListInfo.isCollected());
            }
            SongListInfo songListInfo3 = this.l;
            if (songListInfo3 != null) {
                songListInfo3.setCollectedCount(songListInfo.getCollectedCount());
            }
            this.j.postValue(Boolean.valueOf(songListInfo.isCollected()));
            this.r.postValue(Long.valueOf(songListInfo.getCollectedCount()));
        }
    }
}
