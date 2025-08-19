package com.ss.android.ugc.aweme.dsp.playlist.addsong;

import X.C1363370lTQ;
import X.C1AIZ;
import X.C2186041AaF;
import X.C2187821Ad7;
import X.C2187861AdB;
import X.C2187991AdO;
import X.C2188001AdP;
import X.C2188011AdQ;
import X.C2188301Adt;
import X.C2188381Ae1;
import X.C2188401Ae3;
import X.C2189241AfP;
import X.C2189431Afi;
import X.C2191071AiM;
import X.C2194521Anv;
import X.C2194531Anw;
import X.C2194541Anx;
import X.C2194581Ao1;
import X.C2194861AoT;
import Y.AActionS603S0100000_44;
import Y.AActionS604S0100000_46;
import Y.AConsumerS133S0100000_46;
import Y.AFunctionS476S0100000_44;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.dsp.common.api.bean.DspSearchMusicResponse;
import com.ss.android.ugc.aweme.dsp.common.api.bean.SearchResultStruct;
import com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.DspScene;
import com.ss.android.ugc.aweme.dsp.common.repo.DspRepository;
import com.ss.android.ugc.aweme.dsp.common.utils.AddToPlaylistFromList;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil;
import com.ss.android.ugc.aweme.dsp.common.utils.RxJavaExtensionKt;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspDataLoader;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist;
import com.ss.android.ugc.aweme.miniluna.idl.base.StatusInfo;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetTrack;
import com.ss.android.ugc.aweme.miniluna.repo.LunaRepository;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiFunction;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.AFLambdaS441S0000000_28;
import kotlin.jvm.internal.ALambdaS170S1100000_46;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;

/* loaded from: classes42.dex */
public final class MusicPlaylistAddSongViewModel extends C1363370lTQ {
    public static final DspScene Q = DspScene.MUSIC_DETAIL_FULL_SONG;
    public final Lazy A;
    public CopyOnWriteArrayList<String> B;
    public Disposable C;
    public Disposable D;
    public String E;
    public String F;
    public long G;
    public String H;
    public String I;

    /* renamed from: J, reason: collision with root package name */
    public int f9601J;
    public final MutableLiveData<Boolean> K;
    public final MutableLiveData<Boolean> L;
    public final MutableLiveData<Pair<ArrayList<C2187821Ad7>, Boolean>> M;
    public final MutableLiveData<Companion.AddPageStates> N;

    /* renamed from: O, reason: collision with root package name */
    public final MutableLiveData<Boolean> f9602O;
    public final MutableLiveData<Integer> P;
    public String c;
    public Integer d;
    public boolean e;
    public boolean r;

    /* renamed from: t, reason: collision with root package name */
    public final MutableLiveData<Integer> f9604t;
    public final MutableLiveData u;
    public boolean v;
    public int w;
    public int x;
    public final DspPlaylist y;
    public int z;
    public final List<C2187861AdB> f = new ArrayList();
    public final List<C2187821Ad7> g = new ArrayList();
    public final MutableLiveData<List<C2187821Ad7>> h = new MutableLiveData<>();
    public final MutableLiveData<List<C2187821Ad7>> i = new MutableLiveData<>();
    public final MutableLiveData<Boolean> j = new MutableLiveData<>();
    public final MutableLiveData<Boolean> k = new MutableLiveData<>();
    public boolean l = true;

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<Boolean> f9603m = new MutableLiveData<>();
    public final MutableLiveData<Boolean> n = new MutableLiveData<>();
    public final MutableLiveData<Boolean> o = new MutableLiveData<>();
    public final MutableLiveData<String> p = new MutableLiveData<>();
    public final MutableLiveData<C2187861AdB> q = new MutableLiveData<>();
    public String s = "";

    @Override // X.C1363370lTQ, androidx.lifecycle.ViewModel
    public final void onCleared() {
        EventBusWrapper.unregister(this);
        super.onCleared();
    }

    public static final class Companion {

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class AddPageStates {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ AddPageStates[] $VALUES;
            public static final AddPageStates Init;
            public static final AddPageStates SearchResult;

            public static EnumEntries<AddPageStates> getEntries() {
                return $ENTRIES;
            }

            public static AddPageStates[] values() {
                return (AddPageStates[]) $VALUES.clone();
            }

            static {
                AddPageStates addPageStates = new AddPageStates("Init", 0);
                Init = addPageStates;
                AddPageStates addPageStates2 = new AddPageStates("SearchResult", 1);
                SearchResult = addPageStates2;
                AddPageStates[] addPageStatesArr = {addPageStates, addPageStates2};
                $VALUES = addPageStatesArr;
                $ENTRIES = EnumEntriesKt.enumEntries(addPageStatesArr);
            }

            public static AddPageStates valueOf(String str) {
                return (AddPageStates) Enum.valueOf(AddPageStates.class, str);
            }

            public AddPageStates(String str, int i) {
            }
        }
    }

    public final void bl1() {
        this.f9602O.postValue(Boolean.TRUE);
        this.N.postValue(Companion.AddPageStates.SearchResult);
        MusicLoggerUtil.LJJJJL(this.F, this.I, "fail");
    }

    public MusicPlaylistAddSongViewModel() {
        MutableLiveData<Integer> mutableLiveData = new MutableLiveData<>(0);
        this.f9604t = mutableLiveData;
        this.u = mutableLiveData;
        this.y = C2188381Ae1.LIZ(C2189241AfP.LIZJ.LIZ, false);
        this.A = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(233));
        EventBusWrapper.register(this);
        this.E = "";
        this.F = "";
        this.H = "";
        this.I = "";
        this.K = new MutableLiveData<>();
        this.L = new MutableLiveData<>();
        this.M = new MutableLiveData<>();
        this.N = new MutableLiveData<>();
        this.f9602O = new MutableLiveData<>();
        this.P = new MutableLiveData<>();
    }

    public final void el1() {
        DspDataLoader dspDataLoaderLJI;
        DspDataLoader dspDataLoaderLJI2;
        this.r = true;
        this.o.postValue(Boolean.TRUE);
        String str = null;
        if (this.v) {
            DspPlaylist dspPlaylist = this.y;
            if (dspPlaylist != null && (dspDataLoaderLJI2 = dspPlaylist.LJI()) != null) {
                C2187991AdO c2187991AdO = new C2187991AdO();
                c2187991AdO.LIZ = 20;
                c2187991AdO.LIZIZ = Q;
                if (!Intrinsics.areEqual(this.c, "kTempMusicPlaylistID")) {
                    str = this.c;
                }
                c2187991AdO.LJ = str;
                c2187991AdO.LJFF = this.d;
                c2187991AdO.LJI = this.e;
                dspDataLoaderLJI2.LIZJ(new C2188001AdP(c2187991AdO)).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, 258), 50), new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, 259), 50));
                return;
            }
            return;
        }
        DspPlaylist dspPlaylist2 = this.y;
        if (dspPlaylist2 != null && (dspDataLoaderLJI = dspPlaylist2.LJI()) != null) {
            C2187991AdO c2187991AdO2 = new C2187991AdO();
            c2187991AdO2.LIZ = 20;
            if (!Intrinsics.areEqual(this.c, "kTempMusicPlaylistID")) {
                str = this.c;
            }
            c2187991AdO2.LJ = str;
            c2187991AdO2.LJFF = this.d;
            c2187991AdO2.LIZIZ = Q;
            c2187991AdO2.LJI = this.e;
            Observable<List<C2194581Ao1>> observableLIZIZ = dspDataLoaderLJI.LIZIZ(new C2188001AdP(c2187991AdO2));
            if (observableLIZIZ != null) {
                observableLIZIZ.subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, 260), 50), new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, 261), 50));
            }
        }
    }

    public final Boolean cl1(C2194521Anv c2194521Anv) {
        CopyOnWriteArrayList<String> copyOnWriteArrayList = this.B;
        if (copyOnWriteArrayList != null) {
            return Boolean.valueOf(copyOnWriteArrayList.contains(c2194521Anv.getId()));
        }
        return null;
    }

    public final void fl1(int i) {
        DspPlaylist dspPlaylist = this.y;
        Intrinsics.checkNotNull(dspPlaylist, "null cannot be cast to non-null type com.ss.android.ugc.aweme.dsp.playerservice.playlist.RecommendPlaylist");
        MusicLoggerUtil.LJJJJI(dspPlaylist.LJ, i, 20, "add_song");
    }

    public final void Yk1(boolean z) {
        if (z) {
            int i = this.z + 1;
            this.z = i;
            if (i == 3) {
                this.z = 0;
                this.p.postValue(AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f11573d));
                return;
            }
            return;
        }
        this.z = 0;
    }

    public final void al1(Throwable th) throws JSONException {
        boolean zBooleanValue;
        this.n.postValue(Boolean.FALSE);
        this.j.postValue(Boolean.TRUE);
        C2188301Adt c2188301Adt = C2188301Adt.LIZIZ;
        int size = ((ArrayList) this.f).size();
        Boolean value = this.k.getValue();
        if (value != null) {
            zBooleanValue = value.booleanValue();
        } else {
            zBooleanValue = false;
        }
        c2188301Adt.getClass();
        c2188301Adt.LJIIIZ(zBooleanValue, C2188301Adt.LJ(th), false, true, size, -1);
    }

    public static void dl1(MusicPlaylistAddSongViewModel musicPlaylistAddSongViewModel) {
        String str;
        musicPlaylistAddSongViewModel.n.postValue(Boolean.TRUE);
        String curSecUserId = AccountProxyService.userService().getCurSecUserId();
        if (!Intrinsics.areEqual(musicPlaylistAddSongViewModel.c, "kTempMusicPlaylistID")) {
            str = musicPlaylistAddSongViewModel.c;
        } else {
            str = null;
        }
        if (musicPlaylistAddSongViewModel.e) {
            C2194861AoT c2194861AoT = LunaRepository.LIZ;
            String str2 = musicPlaylistAddSongViewModel.c;
            if (str2 == null) {
                str2 = "";
            }
            Observable observableLJII = LunaRepository.LJII(str2);
            Observable observableLJI = DspRepository.LJI(C2188401Ae3.LIZ(), 0L, musicPlaylistAddSongViewModel.e, Q.getServerValue(), curSecUserId, str);
            final AFLambdaS441S0000000_28 aFLambdaS441S0000000_28 = AFLambdaS441S0000000_28.get$arr$(3);
            Disposable disposableSubscribe = Observable.zip(observableLJII, observableLJI, new BiFunction(aFLambdaS441S0000000_28) { // from class: X.1AU6
                public final /* synthetic */ Function2 LIZ;

                {
                    Intrinsics.checkNotNullParameter(aFLambdaS441S0000000_28, "function");
                    this.LIZ = aFLambdaS441S0000000_28;
                }

                @Override // io.reactivex.functions.BiFunction
                public final /* synthetic */ Object apply(Object obj, Object obj2) {
                    return this.LIZ.invoke(obj, obj2);
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(musicPlaylistAddSongViewModel, 256), 50), new AConsumerS133S0100000_46((Function1) new ALambdaS928S0100000_44(musicPlaylistAddSongViewModel, 90), 50));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            C2189431Afi.LIZ(disposableSubscribe, musicPlaylistAddSongViewModel);
            return;
        }
        Disposable disposableSubscribe2 = DspRepository.LJI(C2188401Ae3.LIZ(), 0L, musicPlaylistAddSongViewModel.e, Q.getServerValue(), curSecUserId, str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(musicPlaylistAddSongViewModel, 257), 50), new AConsumerS133S0100000_46((Function1) new ALambdaS928S0100000_44(musicPlaylistAddSongViewModel, 91), 50));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
        C2189431Afi.LIZ(disposableSubscribe2, musicPlaylistAddSongViewModel);
    }

    public final void jl1(int i, boolean z) {
        int iIntValue;
        int i2;
        Integer value = this.f9604t.getValue();
        if (value != null) {
            iIntValue = value.intValue();
        } else {
            iIntValue = 0;
        }
        if (z) {
            i2 = 1;
        } else {
            i2 = -1;
        }
        this.f9604t.postValue(Integer.valueOf(RangesKt___RangesKt.coerceAtLeast(iIntValue + (i * i2), 0)));
    }

    public final List<C2194521Anv> Zk1(DspSearchMusicResponse dspSearchMusicResponse, Integer num) {
        C2194521Anv c2194521AnvLIZ;
        NetTrack track;
        String logId;
        List<SearchResultStruct> searchResultStruct = dspSearchMusicResponse.getSearchResultStruct();
        if (searchResultStruct == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (SearchResultStruct searchResultStruct2 : searchResultStruct) {
            if (searchResultStruct2.getMedia() != null) {
                c2194521AnvLIZ = C2194541Anx.LIZ(searchResultStruct2.getMedia(), C2189241AfP.LJIIIIZZ);
                if (c2194521AnvLIZ != null) {
                    arrayList.add(c2194521AnvLIZ);
                }
            } else if (searchResultStruct2.getTrack() != null && (track = searchResultStruct2.getTrack()) != null) {
                StatusInfo statusInfo = dspSearchMusicResponse.getStatusInfo();
                if (statusInfo != null) {
                    logId = statusInfo.getLogId();
                } else {
                    logId = null;
                }
                c2194521AnvLIZ = C2194531Anw.LIZIZ(C2191071AiM.LIZIZ(track, logId, null, 62), C2189241AfP.LJIIIIZZ, num);
                if (c2194521AnvLIZ != null) {
                    Boolean boolCl1 = cl1(c2194521AnvLIZ);
                    if (boolCl1 != null) {
                        c2194521AnvLIZ.setInPlaylist(boolCl1.booleanValue());
                    }
                    arrayList.add(c2194521AnvLIZ);
                }
            }
        }
        return arrayList;
    }

    public final void il1(long j, String keyWord) {
        Intrinsics.checkNotNullParameter(keyWord, "keyWord");
        if (keyWord.length() == 0) {
            return;
        }
        ((C1AIZ) this.A.getValue()).LIZ();
        Disposable disposable = this.C;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.D;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        this.K.postValue(Boolean.TRUE);
        Ref.IntRef intRef = new Ref.IntRef();
        Observable observableJust = Observable.just(keyWord);
        Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
        Observable observableFlatMap = RxJavaExtensionKt.LJ(observableJust).delay(j, TimeUnit.MILLISECONDS).flatMap(new AFunctionS476S0100000_44(new ALambdaS170S1100000_46(this, keyWord, 4), 2));
        Intrinsics.checkNotNullExpressionValue(observableFlatMap, "flatMap(...)");
        Disposable disposableSubscribe = RxJavaExtensionKt.LIZJ(observableFlatMap).doAfterTerminate(new AActionS603S0100000_44(this, 1)).doFinally(new AActionS604S0100000_46(this, 6)).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS518S0200000_46(this, intRef, 65), 50), new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, 266), 50));
        this.C = disposableSubscribe;
        if (disposableSubscribe != null) {
            C2189431Afi.LIZ(disposableSubscribe, this);
        }
    }

    public final void hl1(List<? extends C2194581Ao1> list, boolean z) throws JSONException {
        String string;
        String id;
        boolean zIsInPlaylist;
        HashMap<String, String> map;
        HashMap<String, String> map2;
        HashMap<String, String> map3;
        String id2;
        boolean hasMore = false;
        if (list.isEmpty()) {
            if (!z) {
                this.p.setValue(AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f11573c));
            }
            fl1(0);
            return;
        }
        List<C2187861AdB> list2 = this.f;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        Iterator it = ((ArrayList) list2).iterator();
        while (true) {
            String str = "";
            if (!it.hasNext()) {
                break;
            }
            C2194521Anv c2194521Anv = ((C2187861AdB) it.next()).LIZIZ;
            if (c2194521Anv != null && (id2 = c2194521Anv.getId()) != null) {
                str = id2;
            }
            arrayList.add(str);
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (C2194581Ao1 c2194581Ao1 : list) {
            C2187861AdB c2187861AdB = new C2187861AdB();
            Intrinsics.checkNotNull(c2194581Ao1, "null cannot be cast to non-null type com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDDataSource");
            C2194521Anv c2194521Anv2 = (C2194521Anv) c2194581Ao1;
            Boolean boolCl1 = cl1(c2194521Anv2);
            if (boolCl1 != null) {
                c2194521Anv2.setInPlaylist(boolCl1.booleanValue());
            }
            c2187861AdB.LIZIZ = c2194521Anv2;
            c2187861AdB.LIZLLL = "dsp_recommend";
            if (c2194521Anv2 != null) {
                c2194521Anv2.setSourceQueue("add_song_recommend");
            }
            C2194521Anv c2194521Anv3 = c2187861AdB.LIZIZ;
            if (c2194521Anv3 != null) {
                zIsInPlaylist = c2194521Anv3.isInPlaylist();
            } else {
                zIsInPlaylist = false;
            }
            c2187861AdB.LIZ = zIsInPlaylist;
            C2194521Anv c2194521Anv4 = c2187861AdB.LIZIZ;
            if (c2194521Anv4 != null && (map3 = c2194521Anv4.LJIJJLI) != null) {
                map3.put("search_id", "");
            }
            C2194521Anv c2194521Anv5 = c2187861AdB.LIZIZ;
            if (c2194521Anv5 != null && (map2 = c2194521Anv5.LJIJJLI) != null) {
                map2.put("query", "");
            }
            C2194521Anv c2194521Anv6 = c2187861AdB.LIZIZ;
            if (c2194521Anv6 != null && (map = c2194521Anv6.LJIJJLI) != null) {
                map.put("request_id", "");
            }
            c2187861AdB.LJIIIZ = AddToPlaylistFromList.DSP_RECOMMEND;
            arrayList3.add(c2187861AdB);
        }
        if (Intrinsics.areEqual(this.c, "kTempMusicPlaylistID")) {
            C2188011AdQ.LJ(arrayList3);
        }
        arrayList2.addAll(arrayList3);
        CollectionsKt__MutableCollectionsKt.removeAll((List) arrayList2, (Function1) new ALambdaS930S0100000_46(arrayList, (List<C2186041AaF>) 265));
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            C2194521Anv c2194521Anv7 = ((C2187861AdB) next).LIZIZ;
            if (c2194521Anv7 != null) {
                id = c2194521Anv7.getId();
            } else {
                id = null;
            }
            if (!arrayList5.contains(id)) {
                arrayList4.add(next);
                arrayList5.add(id);
            }
        }
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            C2187861AdB c2187861AdB2 = (C2187861AdB) it3.next();
            int i = this.x + 1;
            this.x = i;
            c2187861AdB2.LJ = Integer.valueOf(i);
        }
        Yk1(arrayList2.isEmpty());
        ((ArrayList) this.f).addAll(arrayList2);
        if (z) {
            List<C2187821Ad7> list3 = this.g;
            ArrayList arrayList6 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it4 = arrayList2.iterator();
            while (it4.hasNext()) {
                arrayList6.add(new C2187821Ad7(1, it4.next()));
            }
            ((ArrayList) list3).addAll(arrayList6);
        } else {
            if (ComplianceServiceProvider.businessService().isPersonalRecommendOn()) {
                string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f115707);
            } else {
                string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f11570f);
            }
            Intrinsics.checkNotNull(string);
            ((ArrayList) this.g).add(new C2187821Ad7(2, string));
            List<C2187821Ad7> list4 = this.g;
            ArrayList arrayList7 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it5 = arrayList2.iterator();
            while (it5.hasNext()) {
                arrayList7.add(new C2187821Ad7(1, it5.next()));
            }
            ((ArrayList) list4).addAll(arrayList7);
            this.v = true;
        }
        DspPlaylist dspPlaylist = this.y;
        if (dspPlaylist != null) {
            hasMore = dspPlaylist.getHasMore();
        }
        this.l = hasMore;
        this.i.postValue(this.g);
        fl1(arrayList2.size());
        C2188301Adt.LIZIZ.LJIIIZ(this.l, null, true, false, ((ArrayList) this.f).size(), arrayList2.size());
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x021f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void gl1(com.ss.android.ugc.aweme.dsp.common.api.bean.MusicCollectListResponse r20, boolean r21) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 756
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dsp.playlist.addsong.MusicPlaylistAddSongViewModel.gl1(com.ss.android.ugc.aweme.dsp.common.api.bean.MusicCollectListResponse, boolean):void");
    }
}
