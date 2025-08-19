package com.ss.android.ugc.aweme.dsp.playlist.detail;

import X.AbstractC2194381Anh;
import X.C0IIE;
import X.C1363370lTQ;
import X.C2186041AaF;
import X.C2187981AdN;
import X.C2188301Adt;
import X.C2188451Ae8;
import X.C2188471AeA;
import X.C2188571AeK;
import X.C2189041Af5;
import X.C2189241AfP;
import X.C2189291AfU;
import X.C2189431Afi;
import X.C2189441Afj;
import X.C2189501Afp;
import X.C2190661Ahh;
import X.C2194091AnE;
import X.C2194521Anv;
import X.C2194531Anw;
import X.C2194541Anx;
import X.C2194581Ao1;
import X.InterfaceC2189521Afr;
import X.InterfaceC2190191Agw;
import Y.AConsumerS133S0100000_46;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.apibean.SongListInfo;
import com.ss.android.ugc.aweme.apibean.SongListOwnerInfo;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.dsp.MDPageKey;
import com.ss.android.ugc.aweme.dsp.TabInfo;
import com.ss.android.ugc.aweme.dsp.common.repo.DspRepository;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaCommonParams;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaPlayParams;
import com.ss.android.ugc.aweme.dsp.guider.background.BackgroundPlayableGuideLogicCenter;
import com.ss.android.ugc.aweme.dsp.minibar.MinibarLogicCenter;
import com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource;
import com.ss.android.ugc.aweme.dsp.playlist.action.PlayListMusicActionEnum;
import com.ss.android.ugc.aweme.dsp.playlist.addsong.DspMusicItemStruct;
import com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistDetailViewModel;
import com.ss.android.ugc.aweme.dsp.playlist.dispatch.MusicPlaylistChangeDispatcher;
import com.ss.android.ugc.aweme.dsp.playlist.dispatch.MusicPlaylistSongChangeDispatcher;
import com.ss.android.ugc.aweme.dsp.playlist.dispatch.PlaylistChangeActionEnum;
import com.ss.android.ugc.aweme.external.MobParam;
import com.ss.android.ugc.aweme.miniluna.DspType;
import com.ss.android.ugc.aweme.miniluna.idl.base.LunaBaseResponse;
import com.ss.android.ugc.aweme.miniluna.idl.media.CollectMediaResponse;
import com.ss.android.ugc.aweme.miniluna.idl.media.DeleteCollectedMediaResponse;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaResource;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaType;
import com.ss.android.ugc.aweme.miniluna.idl.playlist.NetPlaylist;
import com.ss.android.ugc.aweme.miniluna.util.state.playable.MediaCollectService;
import com.ss.android.ugc.aweme.musicdsp.MDMediaStruct;
import com.ss.android.ugc.aweme.musicdsp.MDMusic;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS500S0200000_27;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.ALambdaS571S0200000_46;
import kotlin.jvm.internal.ALambdaS911S0100000_27;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;

/* loaded from: classes42.dex */
public final class MusicPlaylistDetailViewModel extends C1363370lTQ {
    public long B;
    public boolean C;
    public SongListOwnerInfo E;
    public SongListInfo F;
    public final TabInfo I;

    /* renamed from: J, reason: collision with root package name */
    public final BackgroundPlayableGuideLogicCenter f9613J;
    public C2189501Afp K;
    public MDPageKey c;
    public AbstractC2194381Anh d;
    public boolean g;
    public String e = "";
    public int f = 2;
    public final MutableLiveData<List<MusicPlaylistWrapper>> h = new MutableLiveData<>();
    public final MutableLiveData<List<MusicPlaylistWrapper>> i = new MutableLiveData<>();
    public final MutableLiveData<List<MusicPlaylistWrapper>> j = new MutableLiveData<>();
    public final MutableLiveData<Integer> k = new MutableLiveData<>();
    public final MutableLiveData<List<MusicPlaylistWrapper>> l = new MutableLiveData<>();

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<Boolean> f9614m = new MutableLiveData<>();
    public final MutableLiveData<Boolean> n = new MutableLiveData<>();
    public final MutableLiveData<String> o = new MutableLiveData<>();
    public final MutableLiveData<Boolean> p = new MutableLiveData<>();
    public final MutableLiveData<Boolean> q = new MutableLiveData<>();
    public final MutableLiveData<String> r = new MutableLiveData<>();
    public final MutableLiveData<Boolean> s = new MutableLiveData<>();

    /* renamed from: t, reason: collision with root package name */
    public final MutableLiveData<Boolean> f9615t = new MutableLiveData<>();
    public final MutableLiveData<Boolean> u = new MutableLiveData<>();
    public final MutableLiveData<Long> v = new MutableLiveData<>();
    public final MutableLiveData<SongListInfo> w = new MutableLiveData<>();
    public final MutableLiveData<SongListInfo> x = new MutableLiveData<>();
    public final MutableLiveData<SongListInfo> y = new MutableLiveData<>();
    public final MutableLiveData<SongListInfo> z = new MutableLiveData<>();
    public final List<MusicPlaylistWrapper> A = new ArrayList();
    public String D = "";
    public final MutableLiveData<SongListInfo> G = new MutableLiveData<>();
    public final MinibarLogicCenter H = new MinibarLogicCenter(this, null, new InterfaceC2190191Agw() { // from class: X.1AeX
        @Override // X.InterfaceC2190191Agw
        public final boolean useMiniLuna() {
            return this.LIZ.g;
        }
    });

    public final int bl1() {
        return ((ArrayList) this.A).size() - 1;
    }

    public final boolean Yk1() {
        SongListInfo songListInfo;
        SongListInfo songListInfo2 = this.F;
        if ((songListInfo2 == null || !C2189441Afj.LIZIZ(songListInfo2)) && ((songListInfo = this.F) == null || songListInfo.getCategory() != 4)) {
            return true;
        }
        return false;
    }

    public final boolean cl1() {
        SongListInfo songListInfo;
        if (dl1() && (songListInfo = this.F) != null && songListInfo.getCategory() == 1 && this.g) {
            return true;
        }
        return false;
    }

    public final boolean dl1() {
        String secUid;
        SongListOwnerInfo songListOwnerInfo = this.E;
        if (songListOwnerInfo != null) {
            secUid = songListOwnerInfo.getSecUid();
        } else {
            secUid = null;
        }
        return TextUtils.equals(secUid, AccountProxyService.userService().getCurSecUserId());
    }

    public final boolean hl1() {
        if (((ArrayList) this.A).size() == 1 && Intrinsics.areEqual(this.f9614m.getValue(), Boolean.TRUE)) {
            loadMore();
            return true;
        }
        return false;
    }

    @Override // X.C1363370lTQ, androidx.lifecycle.ViewModel
    public final void onCleared() {
        MediaCollectService mediaCollectServiceLIZ;
        super.onCleared();
        this.H.LIZLLL();
        EventBusWrapper.unregister(this);
        C2189501Afp c2189501Afp = this.K;
        if (c2189501Afp != null && (mediaCollectServiceLIZ = C2194091AnE.LIZ()) != null) {
            mediaCollectServiceLIZ.LJ.remove(c2189501Afp);
        }
    }

    public final void loadMore() {
        Integer numValueOf;
        String queueName;
        MobParam mobParam;
        this.C = true;
        this.u.postValue(Boolean.TRUE);
        List<MusicPlaylistWrapper> list = MusicPlaylistDetailDataSource.LIZ;
        String str = this.e;
        SongListInfo songListInfo = this.F;
        if (songListInfo != null) {
            numValueOf = Integer.valueOf(songListInfo.getCategory());
        } else {
            numValueOf = null;
        }
        PageContext pageContext = this.b;
        if (pageContext == null || (mobParam = pageContext.c) == null || (queueName = mobParam.getQueueName()) == null) {
            queueName = "";
        }
        Disposable disposableSubscribe = MusicPlaylistDetailDataSource.LIZLLL(202, this.B, str, numValueOf, queueName, this.g).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, 325), 54), new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, 326), 54));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        C2189431Afi.LIZ(disposableSubscribe, this);
    }

    public MusicPlaylistDetailViewModel() {
        TabInfo tabInfo = TabInfo.DSP_SONG_LIST;
        this.I = tabInfo;
        this.f9613J = new BackgroundPlayableGuideLogicCenter(this, tabInfo);
        EventBusWrapper.register(this);
    }

    public final void initData() {
        List<MusicPlaylistWrapper> list;
        MobParam mobParam;
        String queueName;
        String secUid;
        String queueName2;
        MobParam mobParam2;
        String id;
        Ref.IntRef intRef = new Ref.IntRef();
        this.f9615t.postValue(Boolean.TRUE);
        List<MusicPlaylistWrapper> list2 = MusicPlaylistDetailDataSource.LIZ;
        String playlistId = this.e;
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        String secUid2 = null;
        if (Intrinsics.areEqual(MusicPlaylistDetailDataSource.LIZIZ, playlistId)) {
            list = MusicPlaylistDetailDataSource.LIZ;
        } else {
            list = null;
        }
        String str = "";
        if (list != null) {
            boolean z = true;
            if ((!list.isEmpty()) && (list.get(0) instanceof MusicPlaylistHeadBeanWrapper) && !this.g) {
                MusicPlaylistWrapper musicPlaylistWrapper = list.get(0);
                Intrinsics.checkNotNull(musicPlaylistWrapper, "null cannot be cast to non-null type com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistHeadBeanWrapper");
                Object data = musicPlaylistWrapper.getData();
                Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.ss.android.ugc.aweme.apibean.SongListInfo");
                gl1((SongListInfo) data);
                boolean z2 = MusicPlaylistDetailDataSource.LIZLLL;
                List<MusicPlaylistWrapper> list3 = this.A;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                for (MusicPlaylistWrapper musicPlaylistWrapper2 : list) {
                    MusicPlaylistWrapper musicPlaylistWrapper3 = musicPlaylistWrapper2;
                    if (!(musicPlaylistWrapper3.getData() instanceof C2194581Ao1)) {
                        id = "";
                    } else {
                        Object data2 = musicPlaylistWrapper3.getData();
                        Intrinsics.checkNotNull(data2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.player.queue.IDataSource");
                        id = ((C2194581Ao1) data2).getId();
                    }
                    if (!arrayList2.contains(id)) {
                        arrayList.add(musicPlaylistWrapper2);
                        arrayList2.add(id);
                    }
                }
                ((ArrayList) list3).addAll(arrayList);
                Iterator it = ((ArrayList) this.A).iterator();
                while (it.hasNext()) {
                    Object data3 = ((MusicPlaylistWrapper) it.next()).getData();
                    if (data3 instanceof C2194521Anv) {
                        C2194521Anv c2194521Anv = (C2194521Anv) data3;
                        PageContext pageContext = this.b;
                        if (pageContext != null && (mobParam2 = pageContext.c) != null) {
                            queueName2 = mobParam2.getQueueName();
                        } else {
                            queueName2 = null;
                        }
                        c2194521Anv.setSourceQueue(queueName2);
                        c2194521Anv.LJIJJLI.put("playlist_id", this.e);
                    }
                }
                MutableLiveData<Boolean> mutableLiveData = this.f9615t;
                Boolean bool = Boolean.FALSE;
                mutableLiveData.postValue(bool);
                String curSecUserId = AccountProxyService.userService().getCurSecUserId();
                SongListOwnerInfo songListOwnerInfo = this.E;
                if (songListOwnerInfo != null) {
                    secUid = songListOwnerInfo.getSecUid();
                } else {
                    secUid = null;
                }
                if (!Intrinsics.areEqual(curSecUserId, secUid) && this.F == null) {
                    this.q.postValue(Boolean.TRUE);
                    this.f9614m.postValue(bool);
                    return;
                }
                this.f9614m.postValue(Boolean.valueOf(z2));
                this.h.postValue(this.A);
                MutableLiveData<Boolean> mutableLiveData2 = this.s;
                String curSecUserId2 = AccountProxyService.userService().getCurSecUserId();
                SongListOwnerInfo songListOwnerInfo2 = this.E;
                if (songListOwnerInfo2 != null) {
                    secUid2 = songListOwnerInfo2.getSecUid();
                }
                if (!Intrinsics.areEqual(curSecUserId2, secUid2) && !Yk1()) {
                    z = false;
                }
                mutableLiveData2.postValue(Boolean.valueOf(z));
                return;
            }
        }
        String str2 = this.e;
        Integer numValueOf = Integer.valueOf(this.f);
        PageContext pageContext2 = this.b;
        if (pageContext2 != null && (mobParam = pageContext2.c) != null && (queueName = mobParam.getQueueName()) != null) {
            str = queueName;
        }
        Disposable disposableSubscribe = MusicPlaylistDetailDataSource.LIZJ(str2, numValueOf, str, this.g).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS518S0200000_46(this, intRef, 79), 54), new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, 324), 54));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        C2189431Afi.LIZ(disposableSubscribe, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.1Afp, java.lang.Object] */
    public final void gl1(SongListInfo songListInfo) {
        this.F = songListInfo;
        if (songListInfo != null) {
            String title = songListInfo.getTitle();
            if (title == null) {
                title = "";
            }
            this.D = title;
            this.E = songListInfo.getOwnerInfo();
        }
        this.G.postValue(songListInfo);
        if (cl1() && this.K == null) {
            ?? r1 = new InterfaceC2189521Afr() { // from class: X.1Afp
                @Override // X.InterfaceC2189521Afr
                public final void LIZ(DeleteCollectedMediaResponse collectMediaResponse, List<? extends IPlayable> itemList) {
                    Integer numValueOf;
                    Intrinsics.checkNotNullParameter(collectMediaResponse, "collectMediaResponse");
                    Intrinsics.checkNotNullParameter(itemList, "itemList");
                    MusicPlaylistDetailViewModel musicPlaylistDetailViewModel = this.LIZ;
                    musicPlaylistDetailViewModel.getClass();
                    NetPlaylist netPlaylistLJJLIIIJLLLLLLLZ = collectMediaResponse.LJJLIIIJLLLLLLLZ();
                    if (netPlaylistLJJLIIIJLLLLLLLZ != null) {
                        SongListInfo songListInfoLJII = C2190661Ahh.LJII(netPlaylistLJJLIIIJLLLLLLLZ);
                        Lazy lazy = MusicPlaylistChangeDispatcher.LIZ;
                        MusicPlaylistChangeDispatcher.LIZ(musicPlaylistDetailViewModel.e, songListInfoLJII, PlaylistChangeActionEnum.BASE_INFO);
                    }
                    List<? extends C2194581Ao1> list = MusicPlaylistSongChangeDispatcher.LIZ;
                    String str = musicPlaylistDetailViewModel.e;
                    ArrayList arrayList = new ArrayList();
                    for (IPlayable iPlayable : itemList) {
                        C2189241AfP c2189241AfP = C2189241AfP.LJI;
                        SongListInfo songListInfo2 = musicPlaylistDetailViewModel.F;
                        if (songListInfo2 != null) {
                            numValueOf = Integer.valueOf(songListInfo2.getCategory());
                        } else {
                            numValueOf = null;
                        }
                        MDLunaDataSource mDLunaDataSourceLIZIZ = C2194531Anw.LIZIZ(iPlayable, c2189241AfP, numValueOf);
                        if (mDLunaDataSourceLIZIZ != null) {
                            arrayList.add(mDLunaDataSourceLIZIZ);
                        }
                    }
                    MusicPlaylistSongChangeDispatcher.LJ(str, arrayList);
                }

                @Override // X.InterfaceC2189521Afr
                public final void LIZIZ(CollectMediaResponse collectMediaResponse, List<? extends IPlayable> itemList) {
                    Integer numValueOf;
                    Intrinsics.checkNotNullParameter(collectMediaResponse, "collectMediaResponse");
                    Intrinsics.checkNotNullParameter(itemList, "itemList");
                    MusicPlaylistDetailViewModel musicPlaylistDetailViewModel = this.LIZ;
                    musicPlaylistDetailViewModel.getClass();
                    NetPlaylist netPlaylistLJJLIIIJLLLLLLLZ = collectMediaResponse.LJJLIIIJLLLLLLLZ();
                    if (netPlaylistLJJLIIIJLLLLLLLZ != null) {
                        SongListInfo songListInfoLJII = C2190661Ahh.LJII(netPlaylistLJJLIIIJLLLLLLLZ);
                        Lazy lazy = MusicPlaylistChangeDispatcher.LIZ;
                        MusicPlaylistChangeDispatcher.LIZ(musicPlaylistDetailViewModel.e, songListInfoLJII, PlaylistChangeActionEnum.BASE_INFO);
                    }
                    List<? extends C2194581Ao1> list = MusicPlaylistSongChangeDispatcher.LIZ;
                    String str = musicPlaylistDetailViewModel.e;
                    ArrayList arrayList = new ArrayList();
                    for (IPlayable iPlayable : itemList) {
                        C2189241AfP c2189241AfP = C2189241AfP.LJI;
                        SongListInfo songListInfo2 = musicPlaylistDetailViewModel.F;
                        if (songListInfo2 != null) {
                            numValueOf = Integer.valueOf(songListInfo2.getCategory());
                        } else {
                            numValueOf = null;
                        }
                        MDLunaDataSource mDLunaDataSourceLIZIZ = C2194531Anw.LIZIZ(iPlayable, c2189241AfP, numValueOf);
                        if (mDLunaDataSourceLIZIZ != null) {
                            arrayList.add(mDLunaDataSourceLIZIZ);
                        }
                    }
                    MusicPlaylistSongChangeDispatcher.LIZLLL(str, arrayList);
                }
            };
            this.K = r1;
            MediaCollectService mediaCollectServiceLIZ = C2194091AnE.LIZ();
            if (mediaCollectServiceLIZ != null) {
                mediaCollectServiceLIZ.LJ.add(r1);
            }
        }
    }

    public final void Zk1(C2194581Ao1 dataSource) {
        MDLunaDataSource mDLunaDataSource;
        IPlayable lunaOriginData;
        MDMusic music;
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        if (!(dataSource instanceof C2194521Anv)) {
            return;
        }
        DspMusicItemStruct dspMusicItemStruct = new DspMusicItemStruct();
        C2194521Anv c2194521Anv = (C2194521Anv) dataSource;
        dspMusicItemStruct.setMusicId(c2194521Anv.getOriginMusicId());
        dspMusicItemStruct.setVideoId(c2194521Anv.LJI);
        MDMediaStruct mDMediaStruct = c2194521Anv.LIZ;
        String songId = null;
        if (mDMediaStruct != null && (music = mDMediaStruct.getMusic()) != null) {
            songId = music.getSongId();
        }
        dspMusicItemStruct.setSongId(songId);
        C2188471AeA c2188471AeA = NetMediaType.Companion;
        String str = c2194521Anv.LIZLLL;
        c2188471AeA.getClass();
        NetMediaType netMediaTypeLIZ = C2188471AeA.LIZ(str);
        if (netMediaTypeLIZ == null) {
            netMediaTypeLIZ = NetMediaType.UGC_CLIP;
        }
        dspMusicItemStruct.setMediaType(netMediaTypeLIZ);
        if (cl1()) {
            if ((dataSource instanceof MDLunaDataSource) && (mDLunaDataSource = (MDLunaDataSource) dataSource) != null && (lunaOriginData = mDLunaDataSource.getLunaOriginData()) != null) {
                C2194531Anw.LJIL(lunaOriginData, new ALambdaS571S0200000_46(dataSource, this, 42), new ALambdaS500S0200000_27(this, dataSource, 17), 3);
                return;
            }
            return;
        }
        Disposable disposableSubscribe = DspRepository.LIZIZ(this.e, PlayListMusicActionEnum.Del, CollectionsKt__CollectionsJVMKt.listOf(dspMusicItemStruct), 0, this.g).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS518S0200000_46(this, dataSource, 78), 54), new AConsumerS133S0100000_46((Function1) new ALambdaS911S0100000_27(this, 35), 54));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        C2189431Afi.LIZ(disposableSubscribe, this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onSongListLoadMore(C2188571AeK event) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(this.e, event.LIZ)) {
            List<MusicPlaylistWrapper> list = this.A;
            ArrayList arrayList = new ArrayList();
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (((MusicPlaylistWrapper) next).getData() instanceof C2194581Ao1) {
                    arrayList.add(next);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Object data = ((MusicPlaylistWrapper) it2.next()).getData();
                Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.ss.android.ugc.aweme.player.queue.IDataSource");
                arrayList2.add(((C2194581Ao1) data).getId());
            }
            List<MusicPlaylistWrapper> list2 = this.A;
            List<? extends C2194581Ao1> list3 = event.LIZIZ;
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            for (Object obj : list3) {
                String id = ((C2194581Ao1) obj).getId();
                if (!arrayList4.contains(id)) {
                    arrayList3.add(obj);
                    arrayList4.add(id);
                }
            }
            ArrayList arrayList5 = new ArrayList();
            Iterator it3 = arrayList3.iterator();
            while (it3.hasNext()) {
                Object next2 = it3.next();
                if (!arrayList2.contains(((C2194581Ao1) next2).getId())) {
                    arrayList5.add(next2);
                }
            }
            ArrayList arrayList6 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList5, 10));
            Iterator it4 = arrayList5.iterator();
            while (it4.hasNext()) {
                Object next3 = it4.next();
                C2189041Af5 c2189041Af5 = new C2189041Af5();
                c2189041Af5.setData(next3);
                arrayList6.add(c2189041Af5);
            }
            ((ArrayList) list2).addAll(arrayList6);
            this.B = event.LIZLLL;
            this.i.postValue(this.A);
            this.f9614m.postValue(Boolean.valueOf(event.LIZJ));
            C2188301Adt.LIZIZ.LJII(bl1(), bl1() - arrayList2.size(), "MusicPlaylistDetailVM", this.e, event.LIZJ, true, null);
        }
    }

    public final void fl1(String playlistId, SongListInfo songListInfo) {
        SongListInfo songListInfo2;
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        Intrinsics.checkNotNullParameter(songListInfo, "songListInfo");
        if (Intrinsics.areEqual(playlistId, this.e) && (songListInfo2 = this.F) != null) {
            songListInfo2.setPicUrl(songListInfo.getPicUrl());
            songListInfo2.setPicUrlSource(songListInfo.getPicUrlSource());
            songListInfo2.setTitle(songListInfo.getTitle());
            songListInfo2.setDesc(songListInfo.getDesc());
            songListInfo2.setPrivacyStatus(songListInfo.getPrivacyStatus());
            songListInfo2.setStatusInfo(songListInfo.getStatusInfo());
            songListInfo2.setTitleModified(songListInfo.getTitleModified());
            this.x.postValue(songListInfo2);
        }
    }

    public final List<C2189041Af5> al1(MusicPlaylistDetailResponse musicPlaylistDetailResponse, List<String> list) {
        Integer numValueOf;
        List<MDMediaStruct> mediaList = musicPlaylistDetailResponse.getMediaList();
        if (mediaList != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : mediaList) {
                String id = ((MDMediaStruct) obj).getId();
                if (!arrayList2.contains(id)) {
                    arrayList.add(obj);
                    arrayList2.add(id);
                }
            }
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C2194521Anv c2194521AnvLIZ = C2194541Anx.LIZ((MDMediaStruct) it.next(), C2189241AfP.LJI);
                if (c2194521AnvLIZ != null) {
                    c2194521AnvLIZ.LJIJJLI.put("playlist_id", this.e);
                } else {
                    c2194521AnvLIZ = null;
                }
                arrayList3.add(c2194521AnvLIZ);
            }
            ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                C2189041Af5 c2189041Af5 = new C2189041Af5();
                c2189041Af5.setData(next);
                arrayList4.add(c2189041Af5);
            }
            List<C2189041Af5> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList4);
            CollectionsKt__MutableCollectionsKt.removeAll((List) mutableList, (Function1) new ALambdaS930S0100000_46(list, (List<C2186041AaF>) 322));
            return mutableList;
        }
        List<NetMediaResource> mediaResources = musicPlaylistDetailResponse.getMediaResources();
        if (mediaResources == null) {
            return null;
        }
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        for (Object obj2 : mediaResources) {
            String id2 = ((NetMediaResource) obj2).getId();
            if (!arrayList6.contains(id2)) {
                arrayList5.add(obj2);
                arrayList6.add(id2);
            }
        }
        ArrayList arrayList7 = new ArrayList();
        Iterator it3 = arrayList5.iterator();
        while (it3.hasNext()) {
            NetMediaResource netMediaResource = (NetMediaResource) it3.next();
            C2189241AfP c2189241AfP = C2189241AfP.LJI;
            SongListInfo songListInfo = this.F;
            if (songListInfo != null) {
                numValueOf = Integer.valueOf(songListInfo.getCategory());
            } else {
                numValueOf = null;
            }
            LunaBaseResponse.Companion.getClass();
            MDLunaDataSource mDLunaDataSourceLIZJ = C2190661Ahh.LIZJ(netMediaResource, c2189241AfP, numValueOf, C2187981AdN.LIZ(musicPlaylistDetailResponse));
            if (mDLunaDataSourceLIZJ != null) {
                mDLunaDataSourceLIZJ.LJIJJLI.put("playlist_id", this.e);
                arrayList7.add(mDLunaDataSourceLIZJ);
            }
        }
        ArrayList arrayList8 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList7, 10));
        Iterator it4 = arrayList7.iterator();
        while (it4.hasNext()) {
            Object next2 = it4.next();
            C2189041Af5 c2189041Af52 = new C2189041Af5();
            c2189041Af52.setData(next2);
            arrayList8.add(c2189041Af52);
        }
        List<C2189041Af5> mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList8);
        CollectionsKt__MutableCollectionsKt.removeAll((List) mutableList2, (Function1) new ALambdaS930S0100000_46(list, (List<C2186041AaF>) 323));
        return mutableList2;
    }

    public final void el1(C2194581Ao1 c2194581Ao1, boolean z, int i) {
        MDLunaDataSource mDLunaDataSource;
        IPlayable lunaOriginData;
        MiniLunaPlayParams miniLunaPlayParams;
        if (this.g && (c2194581Ao1 instanceof MDLunaDataSource) && (mDLunaDataSource = (MDLunaDataSource) c2194581Ao1) != null && (lunaOriginData = mDLunaDataSource.getLunaOriginData()) != null) {
            NetMediaType netMediaTypeLJII = C2194531Anw.LJII(lunaOriginData);
            MiniLunaCommonParams miniLunaCommonParamsLIZ = C2189291AfU.LIZ(this.b, DspType.MINI);
            AbstractC2194381Anh abstractC2194381Anh = this.d;
            if (abstractC2194381Anh == null || (miniLunaPlayParams = abstractC2194381Anh.LJIIJJI()) == null) {
                miniLunaPlayParams = new MiniLunaPlayParams(null, "", "", "", "", "", "", false, null, null, null, null, null, null, null);
            }
            HashMap map = new HashMap();
            map.put("group_type", C2188451Ae8.LIZ(netMediaTypeLJII));
            map.put("group_id", lunaOriginData.getPlayableId());
            map.put("song_id", lunaOriginData.getOriginalID());
            map.put("from_group_type", "playlist");
            String str = this.e;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            map.put("from_group_id", str);
            map.put("media_type", netMediaTypeLJII.getServerValue());
            map.put("status", C0IIE.LIZIZ(z));
            String requestId = lunaOriginData.getRequestId();
            if (requestId != null) {
                str2 = requestId;
            }
            map.put("request_id", str2);
            MiniLunaLoggerUtil.LJIIJ(miniLunaCommonParamsLIZ, miniLunaPlayParams, i, map);
            MiniLunaLoggerUtil.LJI(miniLunaCommonParamsLIZ, miniLunaPlayParams, map);
        }
    }
}
