package com.ss.android.ugc.aweme.dsp.playlist.daily;

import X.AbstractC2194381Anh;
import X.C1216640hel;
import X.C1363370lTQ;
import X.C18RH;
import X.C2186041AaF;
import X.C2187981AdN;
import X.C2188401Ae3;
import X.C2188571AeK;
import X.C2189241AfP;
import X.C2189431Afi;
import X.C2190661Ahh;
import X.C2191661AjJ;
import X.C2193501AmH;
import X.C2194301AnZ;
import X.C2194311Ana;
import X.C2194351Ane;
import X.C2194361Anf;
import X.C2194521Anv;
import X.C2194581Ao1;
import X.C2194731AoG;
import X.C2194861AoT;
import X.C2195261Ap7;
import X.C2195581Apd;
import X.InterfaceC2195061Aon;
import X.InterfaceC2199061AvF;
import Y.AActionS603S0100000_44;
import Y.AConsumerS133S0100000_46;
import android.graphics.drawable.Drawable;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.apibean.SongListInfo;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource;
import com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistDetailResponse;
import com.ss.android.ugc.aweme.external.MobParam;
import com.ss.android.ugc.aweme.miniluna.idl.base.LunaBaseResponse;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaResource;
import com.ss.android.ugc.aweme.miniluna.playlist.PlayListDetailScene;
import com.ss.android.ugc.aweme.miniluna.repo.LunaRepository;
import com.ss.android.ugc.aweme.miniluna.util.VipRefresher;
import com.ss.android.ugc.aweme.musiccard.basedialog.data.MusicCardExtensionDialogItemType;
import com.ss.android.ugc.aweme.musiccard.dailyplaylist.MusicCardDailyPlaylistInfo;
import com.ss.android.ugc.aweme.player.player.LoadingState;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import com.ss.android.ugc.aweme.player.player.SeekState;
import com.ss.android.ugc.aweme.player.queue.IMusicQueueListener;
import com.ss.android.ugc.aweme.player.queue.PlayMode;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS110S0110000_44;
import kotlin.jvm.internal.ALambdaS68S0210000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes42.dex */
public final class DailyPlaylistViewModel extends C1363370lTQ implements InterfaceC2199061AvF, IMusicQueueListener {
    public PlaybackState A;
    public int B;
    public Function0<Unit> C;
    public final MutableLiveData<Boolean> c;
    public final MutableLiveData d;
    public final MutableLiveData<Integer> e;
    public final MutableLiveData f;
    public final MutableLiveData<Boolean> g;
    public final MutableLiveData<C2194311Ana> h;
    public final MutableLiveData i;
    public final MutableLiveData j;
    public Boolean k;
    public final MutableLiveData<Boolean> l;

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData f9609m;
    public final MutableLiveData<Drawable> n;
    public final MutableLiveData o;
    public final int p;
    public MusicCardDailyPlaylistInfo q;
    public C2194351Ane r;
    public C2194581Ao1 s;

    /* renamed from: t, reason: collision with root package name */
    public SongListInfo f9610t;
    public final MutableLiveData<C2194301AnZ> u;
    public final MutableLiveData v;
    public long w;
    public AbstractC2194381Anh x;
    public C2194581Ao1 y;
    public C2194581Ao1 z;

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

    public final C2194351Ane Yk1() {
        C2194351Ane c2194351Ane = new C2194351Ane();
        MusicCardDailyPlaylistInfo musicCardDailyPlaylistInfo = this.q;
        if (musicCardDailyPlaylistInfo == null) {
            String str = null;
            musicCardDailyPlaylistInfo = new MusicCardDailyPlaylistInfo(str, str, str, str, str, NitaOptAB.OPEN_ALL);
        }
        c2194351Ane.LIZIZ = musicCardDailyPlaylistInfo;
        this.r = c2194351Ane;
        return c2194351Ane;
    }

    @Override // X.C1363370lTQ, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        EventBusWrapper.unregister(this);
        AbstractC2194381Anh abstractC2194381Anh = this.x;
        if (abstractC2194381Anh != null) {
            abstractC2194381Anh.LJII(this);
        }
        AbstractC2194381Anh abstractC2194381Anh2 = this.x;
        if (abstractC2194381Anh2 != null) {
            abstractC2194381Anh2.removeMusicQueueListener(this);
        }
        this.C = null;
    }

    @Override // X.InterfaceC2199061AvF
    public final void onCompletion() {
        MDLunaDataSource mDLunaDataSource;
        IPlayable lunaOriginData;
        Function0<Unit> function0;
        C2194581Ao1 c2194581Ao1 = this.z;
        if ((c2194581Ao1 instanceof MDLunaDataSource) && (mDLunaDataSource = (MDLunaDataSource) c2194581Ao1) != null && (lunaOriginData = mDLunaDataSource.getLunaOriginData()) != null && C2193501AmH.LIZJ(lunaOriginData)) {
            Lazy<VipRefresher> lazy = VipRefresher.f;
            if (!C2191661AjJ.LIZ().LJIIIIZZ() && (function0 = this.C) != null) {
                function0.invoke();
            }
        }
    }

    public final void refresh() {
        ArrayList arrayList = new ArrayList();
        C2194351Ane c2194351AneYk1 = this.r;
        if (c2194351AneYk1 == null) {
            c2194351AneYk1 = Yk1();
        }
        arrayList.add(c2194351AneYk1);
        int i = 1;
        do {
            C2194361Anf c2194361Anf = new C2194361Anf();
            c2194361Anf.LIZIZ = Integer.valueOf(i);
            arrayList.add(c2194361Anf);
            i++;
        } while (i < 11);
        this.u.postValue(new C2194301AnZ(arrayList, true, true));
        cl1(false, false);
    }

    public DailyPlaylistViewModel() {
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
        this.c = mutableLiveData;
        this.d = mutableLiveData;
        MutableLiveData<Integer> mutableLiveData2 = new MutableLiveData<>();
        this.e = mutableLiveData2;
        this.f = mutableLiveData2;
        MutableLiveData<Boolean> mutableLiveData3 = new MutableLiveData<>();
        this.g = mutableLiveData3;
        MutableLiveData<C2194311Ana> mutableLiveData4 = new MutableLiveData<>();
        this.h = mutableLiveData4;
        this.i = mutableLiveData4;
        this.j = mutableLiveData3;
        MutableLiveData<Boolean> mutableLiveData5 = new MutableLiveData<>();
        this.l = mutableLiveData5;
        this.f9609m = mutableLiveData5;
        MutableLiveData<Drawable> mutableLiveData6 = new MutableLiveData<>();
        this.n = mutableLiveData6;
        this.o = mutableLiveData6;
        this.p = 6;
        MutableLiveData<C2194301AnZ> mutableLiveData7 = new MutableLiveData<>();
        this.u = mutableLiveData7;
        this.v = mutableLiveData7;
        this.A = PlaybackState.PLAYBACK_STATE_STOPPED;
        this.B = UserPublishActiveness.INVALID_VALUE;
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

    public final int al1(ArrayList<C2195261Ap7> arrayList) {
        Object objLIZ;
        C2195261Ap7 c2195261Ap7Previous;
        C2194731AoG c2194731AoG;
        ListIterator<C2195261Ap7> listIterator = arrayList.listIterator(arrayList.size());
        while (true) {
            objLIZ = null;
            if (listIterator.hasPrevious()) {
                c2195261Ap7Previous = listIterator.previous();
                if (c2195261Ap7Previous.LIZ == MusicCardExtensionDialogItemType.ITEM_DAILY_PLAYLIST_MUSIC_IN_MINI) {
                    break;
                }
            } else {
                c2195261Ap7Previous = null;
                break;
            }
        }
        C2195261Ap7 c2195261Ap7 = c2195261Ap7Previous;
        if (c2195261Ap7 != null) {
            objLIZ = c2195261Ap7.LIZ();
        }
        if (!(objLIZ instanceof C2194731AoG) || (c2194731AoG = (C2194731AoG) objLIZ) == null) {
            return 0;
        }
        return c2194731AoG.LIZIZ;
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlaybackStateChanged(PlaybackState currentState) {
        Intrinsics.checkNotNullParameter(currentState, "currentState");
        this.A = currentState;
        int i = C1216640hel.LIZ[currentState.ordinal()];
        if (i != 1 && i != 2 && i != 3) {
            return;
        }
        this.h.setValue(new C2194311Ana(this.z, this.y, currentState));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [X.0lTQ, com.ss.android.ugc.aweme.dsp.playlist.daily.DailyPlaylistViewModel] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.util.ArrayList] */
    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onSongListLoadMore(C2188571AeK event) {
        String str;
        List<C2195261Ap7> list;
        ?? EmptyList;
        String queueName;
        MobParam mobParam;
        Intrinsics.checkNotNullParameter(event, "event");
        MusicCardDailyPlaylistInfo musicCardDailyPlaylistInfo = this.q;
        if (musicCardDailyPlaylistInfo != null) {
            str = musicCardDailyPlaylistInfo.a;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, event.LIZ)) {
            C2194301AnZ value = this.u.getValue();
            if (value != null) {
                list = value.LIZ;
            } else {
                list = null;
            }
            if (list != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (((C2195261Ap7) obj).LIZ() instanceof C2194731AoG) {
                        arrayList.add(obj);
                    }
                }
                EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Object objLIZ = ((C2195261Ap7) it.next()).LIZ();
                    Intrinsics.checkNotNull(objLIZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.musiccard.basedialog.LunaDataSourceWrapper");
                    EmptyList.add(((C2194731AoG) objLIZ).LIZ.getId());
                }
            } else {
                EmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            ArrayList arrayList2 = new ArrayList();
            if (list != null) {
                arrayList2.addAll(list);
            }
            int iAl1 = al1(arrayList2);
            List<? extends C2194581Ao1> list2 = event.LIZIZ;
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            for (Object obj2 : list2) {
                String id = ((C2194581Ao1) obj2).getId();
                if (!arrayList4.contains(id)) {
                    arrayList3.add(obj2);
                    arrayList4.add(id);
                }
            }
            ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                C2194581Ao1 c2194581Ao1 = (C2194581Ao1) it2.next();
                Intrinsics.checkNotNull(c2194581Ao1, "null cannot be cast to non-null type com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDDataSource");
                C2194521Anv c2194521Anv = (C2194521Anv) c2194581Ao1;
                c2194521Anv.LJIJJLI.put("playlist_id", event.LIZ);
                PageContext pageContext = this.b;
                if (pageContext != null && (mobParam = pageContext.c) != null) {
                    queueName = mobParam.getQueueName();
                } else {
                    queueName = null;
                }
                c2194521Anv.setSourceQueue(queueName);
                arrayList5.add(c2194521Anv);
            }
            ArrayList arrayList6 = new ArrayList();
            Iterator it3 = arrayList5.iterator();
            int i = 0;
            while (it3.hasNext()) {
                Object next = it3.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C2195261Ap7 c2195261Ap7Zk1 = Zk1((C2194521Anv) next, i + iAl1 + 1);
                if (c2195261Ap7Zk1 != null) {
                    arrayList6.add(c2195261Ap7Zk1);
                }
                i = i2;
            }
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList6);
            CollectionsKt__MutableCollectionsKt.removeAll(mutableList, (Function1) new ALambdaS930S0100000_46((List) EmptyList, (List<C2186041AaF>) 297));
            arrayList2.addAll(mutableList);
            this.k = Boolean.valueOf(event.LIZJ);
            this.u.postValue(new C2194301AnZ(arrayList2, event.LIZJ, false));
            this.w = event.LIZLLL;
            this.l.postValue(this.k);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.queue.IMusicQueueListener
    public final void onCurrentDataSourceChanged(C2194581Ao1 c2194581Ao1, C18RH c18rh) {
        this.z = this.y;
        this.y = c2194581Ao1;
    }

    public final C2195261Ap7 Zk1(C2194521Anv c2194521Anv, int i) {
        MDLunaDataSource mDLunaDataSource;
        String id;
        AbstractC2194381Anh abstractC2194381Anh;
        PlaybackState playbackStateLIZ = null;
        if (!(c2194521Anv instanceof MDLunaDataSource) || (mDLunaDataSource = (MDLunaDataSource) c2194521Anv) == null) {
            return null;
        }
        C2195261Ap7 c2195261Ap7 = new C2195261Ap7() { // from class: X.1And
            {
                MusicCardExtensionDialogItemType musicCardExtensionDialogItemType = MusicCardExtensionDialogItemType.ITEM_DAILY_PLAYLIST_MUSIC_IN_MINI;
            }
        };
        C2194581Ao1 c2194581Ao1 = this.y;
        if (c2194581Ao1 != null) {
            id = c2194581Ao1.getId();
        } else {
            id = null;
        }
        if (Intrinsics.areEqual(id, mDLunaDataSource.getId()) && (abstractC2194381Anh = this.x) != null) {
            playbackStateLIZ = abstractC2194381Anh.LIZ();
        }
        c2195261Ap7.LIZIZ = new C2194731AoG(mDLunaDataSource, i, playbackStateLIZ);
        return c2195261Ap7;
    }

    public final void cl1(final boolean z, final boolean z2) {
        List<C2195261Ap7> list;
        int iLIZ;
        Boolean bool = this.k;
        Boolean bool2 = Boolean.FALSE;
        if (!Intrinsics.areEqual(bool, bool2) && !Intrinsics.areEqual(this.l.getValue(), bool2)) {
            Integer value = this.e.getValue();
            if ((value == null || value.intValue() != 1) && !Intrinsics.areEqual(this.c.getValue(), Boolean.TRUE)) {
                C2194301AnZ value2 = this.u.getValue();
                String str = null;
                if (value2 != null) {
                    list = value2.LIZ;
                } else {
                    list = null;
                }
                if (!z) {
                    iLIZ = 30;
                } else {
                    iLIZ = C2188401Ae3.LIZ();
                }
                C2194861AoT c2194861AoT = LunaRepository.LIZ;
                MusicCardDailyPlaylistInfo musicCardDailyPlaylistInfo = this.q;
                if (musicCardDailyPlaylistInfo != null) {
                    str = musicCardDailyPlaylistInfo.a;
                }
                int i = this.p;
                long j = this.w;
                String curSecUserId = AccountProxyService.userService().getCurSecUserId();
                Intrinsics.checkNotNullExpressionValue(curSecUserId, "getCurSecUserId(...)");
                Disposable disposableSubscribe = LunaRepository.LJFF(str, i, z, j, iLIZ, curSecUserId, null, PlayListDetailScene.MINI_DAILY_PLAYLIST, null).subscribeOn(Schedulers.io()).doOnSubscribe(new AConsumerS133S0100000_46((Function1) new Function1<Disposable, Unit>() { // from class: com.ss.android.ugc.aweme.dsp.playlist.daily.DailyPlaylistViewModel$requestPlayListData$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Disposable disposable) {
                        if (z) {
                            this.e.postValue(1);
                        } else if (z2) {
                            this.c.postValue(Boolean.TRUE);
                        }
                        this.g.postValue(Boolean.FALSE);
                        return Unit.INSTANCE;
                    }
                }, 53)).doFinally(new AActionS603S0100000_44(this, 2)).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS68S0210000_46(this, (DailyPlaylistViewModel) list, (List<? extends C2195261Ap7>) z, true), 53), new AConsumerS133S0100000_46((Function1) new ALambdaS110S0110000_44(z, this, 8), 53));
                Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                C2189431Afi.LIZ(disposableSubscribe, this);
            }
        }
    }

    public final List<C2195261Ap7> bl1(MusicPlaylistDetailResponse musicPlaylistDetailResponse, List<String> list, int i) {
        String id;
        String queueName;
        MobParam mobParam;
        List<NetMediaResource> mediaResources = musicPlaylistDetailResponse.getMediaResources();
        if (mediaResources == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : mediaResources) {
            String id2 = ((NetMediaResource) obj).getId();
            if (!arrayList2.contains(id2)) {
                arrayList.add(obj);
                arrayList2.add(id2);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            NetMediaResource netMediaResource = (NetMediaResource) it.next();
            C2189241AfP c2189241AfP = C2189241AfP.LJI;
            Integer numValueOf = Integer.valueOf(this.p);
            LunaBaseResponse.Companion.getClass();
            MDLunaDataSource mDLunaDataSourceLIZJ = C2190661Ahh.LIZJ(netMediaResource, c2189241AfP, numValueOf, C2187981AdN.LIZ(musicPlaylistDetailResponse));
            if (mDLunaDataSourceLIZJ != null) {
                HashMap<String, String> map = mDLunaDataSourceLIZJ.LJIJJLI;
                SongListInfo playlistInfo = musicPlaylistDetailResponse.getPlaylistInfo();
                if (playlistInfo == null || (id = playlistInfo.getId()) == null) {
                    id = "";
                }
                map.put("playlist_id", id);
                PageContext pageContext = this.b;
                if (pageContext != null && (mobParam = pageContext.c) != null) {
                    queueName = mobParam.getQueueName();
                } else {
                    queueName = null;
                }
                mDLunaDataSourceLIZJ.setSourceQueue(queueName);
                arrayList3.add(mDLunaDataSourceLIZJ);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it2 = arrayList3.iterator();
        int i2 = 0;
        while (it2.hasNext()) {
            Object next = it2.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C2195261Ap7 c2195261Ap7Zk1 = Zk1((C2194521Anv) next, i2 + i + 1);
            if (c2195261Ap7Zk1 != null) {
                arrayList4.add(c2195261Ap7Zk1);
            }
            i2 = i3;
        }
        List<C2195261Ap7> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList4);
        CollectionsKt__MutableCollectionsKt.removeAll((List) mutableList, (Function1) new ALambdaS930S0100000_46(list, (List<C2186041AaF>) 296));
        return mutableList;
    }
}
