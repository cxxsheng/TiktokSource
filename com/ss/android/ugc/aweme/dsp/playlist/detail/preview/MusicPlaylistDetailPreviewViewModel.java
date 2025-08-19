package com.ss.android.ugc.aweme.dsp.playlist.detail.preview;

import X.C1363370lTQ;
import X.C2186041AaF;
import X.C2187981AdN;
import X.C2188301Adt;
import X.C2188471AeA;
import X.C2188571AeK;
import X.C2189041Af5;
import X.C2189241AfP;
import X.C2189431Afi;
import X.C2189441Afj;
import X.C2190661Ahh;
import X.C2194521Anv;
import X.C2194541Anx;
import X.C2194581Ao1;
import Y.AConsumerS133S0100000_46;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.apibean.SongListInfo;
import com.ss.android.ugc.aweme.apibean.SongListOwnerInfo;
import com.ss.android.ugc.aweme.dsp.MDPageKey;
import com.ss.android.ugc.aweme.dsp.TabInfo;
import com.ss.android.ugc.aweme.dsp.common.repo.DspRepository;
import com.ss.android.ugc.aweme.dsp.guider.background.BackgroundPlayableGuideLogicCenter;
import com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource;
import com.ss.android.ugc.aweme.dsp.playlist.action.PlayListMusicActionEnum;
import com.ss.android.ugc.aweme.dsp.playlist.addsong.DspMusicItemStruct;
import com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistDetailDataSource;
import com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistDetailResponse;
import com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistHeadBeanWrapper;
import com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistWrapper;
import com.ss.android.ugc.aweme.external.MobParam;
import com.ss.android.ugc.aweme.miniluna.idl.base.LunaBaseResponse;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaResource;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaType;
import com.ss.android.ugc.aweme.musicdsp.MDMediaStruct;
import com.ss.android.ugc.aweme.musicdsp.MDMusic;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.ALambdaS911S0100000_27;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;

/* loaded from: classes42.dex */
public final class MusicPlaylistDetailPreviewViewModel extends C1363370lTQ {
    public SongListOwnerInfo B;
    public SongListInfo C;
    public MDPageKey c;
    public boolean f;
    public long y;
    public boolean z;
    public String d = "";
    public int e = 2;
    public final MutableLiveData<List<MusicPlaylistWrapper>> g = new MutableLiveData<>();
    public final MutableLiveData<List<MusicPlaylistWrapper>> h = new MutableLiveData<>();
    public final MutableLiveData<List<MusicPlaylistWrapper>> i = new MutableLiveData<>();
    public final MutableLiveData<Integer> j = new MutableLiveData<>();
    public final MutableLiveData<List<MusicPlaylistWrapper>> k = new MutableLiveData<>();
    public final MutableLiveData<Boolean> l = new MutableLiveData<>();

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<Boolean> f9619m = new MutableLiveData<>();
    public final MutableLiveData<String> n = new MutableLiveData<>();
    public final MutableLiveData<Boolean> o = new MutableLiveData<>();
    public final MutableLiveData<Boolean> p = new MutableLiveData<>();
    public final MutableLiveData<String> q = new MutableLiveData<>();
    public final MutableLiveData<Boolean> r = new MutableLiveData<>();
    public final MutableLiveData<Boolean> s = new MutableLiveData<>();

    /* renamed from: t, reason: collision with root package name */
    public final MutableLiveData<Boolean> f9620t = new MutableLiveData<>();
    public final MutableLiveData<Long> u = new MutableLiveData<>();
    public final MutableLiveData<SongListInfo> v = new MutableLiveData<>();
    public final MutableLiveData<SongListInfo> w = new MutableLiveData<>();
    public final List<MusicPlaylistWrapper> x = new ArrayList();
    public String A = "";
    public final BackgroundPlayableGuideLogicCenter D = new BackgroundPlayableGuideLogicCenter(this, TabInfo.DSP_SONG_LIST);

    @Override // X.C1363370lTQ, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        EventBusWrapper.unregister(this);
    }

    public final int bl1() {
        return ((ArrayList) this.x).size() - 1;
    }

    public final boolean Yk1() {
        SongListInfo songListInfo;
        SongListInfo songListInfo2 = this.C;
        if ((songListInfo2 == null || !C2189441Afj.LIZIZ(songListInfo2)) && ((songListInfo = this.C) == null || songListInfo.getCategory() != 4)) {
            return true;
        }
        return false;
    }

    public final boolean dl1() {
        if (((ArrayList) this.x).size() == 1 && Intrinsics.areEqual(this.l.getValue(), Boolean.TRUE)) {
            loadMore();
            return true;
        }
        return false;
    }

    public final void loadMore() {
        Integer numValueOf;
        String queueName;
        MobParam mobParam;
        this.z = true;
        this.f9620t.postValue(Boolean.TRUE);
        List<MusicPlaylistWrapper> list = MusicPlaylistDetailDataSource.LIZ;
        String str = this.d;
        SongListInfo songListInfo = this.C;
        if (songListInfo != null) {
            numValueOf = Integer.valueOf(songListInfo.getCategory());
        } else {
            numValueOf = null;
        }
        PageContext pageContext = this.b;
        if (pageContext == null || (mobParam = pageContext.c) == null || (queueName = mobParam.getQueueName()) == null) {
            queueName = "";
        }
        Disposable disposableSubscribe = MusicPlaylistDetailDataSource.LIZLLL(202, this.y, str, numValueOf, queueName, this.f).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, 347), 55), new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, 348), 55));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        C2189431Afi.LIZ(disposableSubscribe, this);
    }

    public MusicPlaylistDetailPreviewViewModel() {
        EventBusWrapper.register(this);
    }

    public final void initData() {
        List<MusicPlaylistWrapper> list;
        MobParam mobParam;
        String queueName;
        String title;
        SongListOwnerInfo ownerInfo;
        String secUid;
        String queueName2;
        MobParam mobParam2;
        String id;
        Ref.IntRef intRef = new Ref.IntRef();
        this.s.postValue(Boolean.TRUE);
        List<MusicPlaylistWrapper> list2 = MusicPlaylistDetailDataSource.LIZ;
        String playlistId = this.d;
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
            if ((!list.isEmpty()) && (list.get(0) instanceof MusicPlaylistHeadBeanWrapper)) {
                MusicPlaylistWrapper musicPlaylistWrapper = list.get(0);
                Intrinsics.checkNotNull(musicPlaylistWrapper, "null cannot be cast to non-null type com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistHeadBeanWrapper");
                Object data = musicPlaylistWrapper.getData();
                Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.ss.android.ugc.aweme.apibean.SongListInfo");
                SongListInfo songListInfo = (SongListInfo) data;
                this.C = songListInfo;
                if (songListInfo == null || (title = songListInfo.getTitle()) == null) {
                    title = "";
                }
                this.A = title;
                SongListInfo songListInfo2 = this.C;
                if (songListInfo2 != null) {
                    ownerInfo = songListInfo2.getOwnerInfo();
                } else {
                    ownerInfo = null;
                }
                this.B = ownerInfo;
                boolean z2 = MusicPlaylistDetailDataSource.LIZLLL;
                List<MusicPlaylistWrapper> list3 = this.x;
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
                Iterator it = ((ArrayList) this.x).iterator();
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
                        c2194521Anv.LJIJJLI.put("playlist_id", this.d);
                    }
                }
                MutableLiveData<Boolean> mutableLiveData = this.s;
                Boolean bool = Boolean.FALSE;
                mutableLiveData.postValue(bool);
                String curSecUserId = AccountProxyService.userService().getCurSecUserId();
                SongListOwnerInfo songListOwnerInfo = this.B;
                if (songListOwnerInfo != null) {
                    secUid = songListOwnerInfo.getSecUid();
                } else {
                    secUid = null;
                }
                if (!Intrinsics.areEqual(curSecUserId, secUid) && this.C == null) {
                    this.p.postValue(Boolean.TRUE);
                    this.l.postValue(bool);
                    return;
                }
                this.l.postValue(Boolean.valueOf(z2));
                this.g.postValue(this.x);
                MutableLiveData<Boolean> mutableLiveData2 = this.r;
                String curSecUserId2 = AccountProxyService.userService().getCurSecUserId();
                SongListOwnerInfo songListOwnerInfo2 = this.B;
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
        String str2 = this.d;
        Integer numValueOf = Integer.valueOf(this.e);
        PageContext pageContext2 = this.b;
        if (pageContext2 != null && (mobParam = pageContext2.c) != null && (queueName = mobParam.getQueueName()) != null) {
            str = queueName;
        }
        Disposable disposableSubscribe = MusicPlaylistDetailDataSource.LIZJ(str2, numValueOf, str, this.f).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS518S0200000_46(this, intRef, 83), 55), new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, 346), 55));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        C2189431Afi.LIZ(disposableSubscribe, this);
    }

    public final void Zk1(C2194581Ao1 dataSource) {
        String songId;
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
        if (mDMediaStruct != null && (music = mDMediaStruct.getMusic()) != null) {
            songId = music.getSongId();
        } else {
            songId = null;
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
        Disposable disposableSubscribe = DspRepository.LIZIZ(this.d, PlayListMusicActionEnum.Del, CollectionsKt__CollectionsJVMKt.listOf(dspMusicItemStruct), 0, this.f).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS518S0200000_46(this, dataSource, 82), 55), new AConsumerS133S0100000_46((Function1) new ALambdaS911S0100000_27(this, 37), 55));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        C2189431Afi.LIZ(disposableSubscribe, this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onSongListLoadMore(C2188571AeK event) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(this.d, event.LIZ)) {
            List<MusicPlaylistWrapper> list = this.x;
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
            List<MusicPlaylistWrapper> list2 = this.x;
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
            this.y = event.LIZLLL;
            this.h.postValue(this.x);
            this.l.postValue(Boolean.valueOf(event.LIZJ));
            C2188301Adt.LIZIZ.LJII(bl1(), bl1() - arrayList2.size(), "MusicPlaylistDetailVM", this.d, event.LIZJ, true, null);
        }
    }

    public final void cl1(String playlistId, SongListInfo songListInfo) {
        SongListInfo songListInfo2;
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        Intrinsics.checkNotNullParameter(songListInfo, "songListInfo");
        if (Intrinsics.areEqual(playlistId, this.d) && (songListInfo2 = this.C) != null) {
            songListInfo2.setPicUrl(songListInfo.getPicUrl());
            songListInfo2.setPicUrlSource(songListInfo.getPicUrlSource());
            songListInfo2.setTitle(songListInfo.getTitle());
            songListInfo2.setDesc(songListInfo.getDesc());
            songListInfo2.setPrivacyStatus(songListInfo.getPrivacyStatus());
            songListInfo2.setStatusInfo(songListInfo.getStatusInfo());
            songListInfo2.setTitleModified(songListInfo.getTitleModified());
            this.w.postValue(songListInfo2);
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
                    c2194521AnvLIZ.LJIJJLI.put("playlist_id", this.d);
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
            CollectionsKt__MutableCollectionsKt.removeAll((List) mutableList, (Function1) new ALambdaS930S0100000_46(list, (List<C2186041AaF>) 344));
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
            SongListInfo songListInfo = this.C;
            if (songListInfo != null) {
                numValueOf = Integer.valueOf(songListInfo.getCategory());
            } else {
                numValueOf = null;
            }
            LunaBaseResponse.Companion.getClass();
            MDLunaDataSource mDLunaDataSourceLIZJ = C2190661Ahh.LIZJ(netMediaResource, c2189241AfP, numValueOf, C2187981AdN.LIZ(musicPlaylistDetailResponse));
            if (mDLunaDataSourceLIZJ != null) {
                mDLunaDataSourceLIZJ.LJIJJLI.put("playlist_id", this.d);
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
        CollectionsKt__MutableCollectionsKt.removeAll((List) mutableList2, (Function1) new ALambdaS930S0100000_46(list, (List<C2186041AaF>) 345));
        return mutableList2;
    }
}
