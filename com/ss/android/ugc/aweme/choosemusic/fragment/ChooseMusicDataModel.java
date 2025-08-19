package com.ss.android.ugc.aweme.choosemusic.fragment;

import X.C0MDN;
import X.C1368510lbi;
import X.C1DMZ;
import X.C1DOD;
import X.C1DOE;
import X.C1DOF;
import X.C1DPV;
import X.C2258971DNc;
import X.C2259001DNf;
import X.C2259081DNn;
import X.C2259101DNp;
import X.C2259141DNt;
import X.C2259771DQe;
import X.C2259921DQt;
import X.C376250EiK;
import X.C532600Knv;
import X.C545800LLz;
import X.InterfaceC2258751DMg;
import X.InterfaceC2258911DMw;
import Y.AConsumerS135S0100000_48;
import android.app.Application;
import android.text.TextUtils;
import android.util.LongSparseArray;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.choosemusic.model.data.MusicListRepository;
import com.ss.android.ugc.aweme.music.choosemusic.ChooseMusicRequest;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.network.MusicApiService;
import com.ss.android.ugc.aweme.music.network.ShootModeConverter;
import com.ss.android.ugc.aweme.music.network.bean.MusicCollectionFeedResponse;
import com.ss.android.ugc.aweme.music.new_model.From;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.music.uipack.adapter.bean.TabBean;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.util.LinkedList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.ALambdaS520S0200000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class ChooseMusicDataModel extends AndroidViewModel {
    public static String N;
    public final Lazy A;
    public final Lazy B;
    public final Lazy C;
    public final Lazy D;
    public final Lazy E;
    public final Lazy F;
    public final Lazy G;
    public final Lazy H;
    public final Lazy I;

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f8891J;
    public final Lazy K;
    public String L;
    public String M;
    public final LongSparseArray<MusicBuzModel> a;
    public ChooseMusicRequest b;
    public InterfaceC2258911DMw c;
    public MusicBuzModel d;
    public CurMusicFrom e;
    public MusicBuzModel f;
    public MusicBuzModel g;
    public MusicBuzModel h;
    public final LinkedList<Object> i;
    public final C2259001DNf j;
    public final TabBean k;
    public final C1DOE l;

    /* renamed from: m, reason: collision with root package name */
    public final C1DOF f8892m;
    public final C2258971DNc n;
    public final C2259081DNn o;
    public final C376250EiK p;
    public final C1DOD q;
    public InterfaceC2258751DMg r;
    public Disposable s;

    /* renamed from: t, reason: collision with root package name */
    public Disposable f8893t;
    public Disposable u;
    public Disposable v;
    public Disposable w;
    public final Lazy x;
    public final Lazy y;
    public final Lazy z;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class CurMusicFrom {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ CurMusicFrom[] $VALUES;
        public static final CurMusicFrom Collection;
        public static final CurMusicFrom Local;
        public static final CurMusicFrom Recommend;
        public static final CurMusicFrom Search;
        public static final CurMusicFrom Selected;
        public static final CurMusicFrom Unknown;

        public static EnumEntries<CurMusicFrom> getEntries() {
            return $ENTRIES;
        }

        public static CurMusicFrom[] values() {
            return (CurMusicFrom[]) $VALUES.clone();
        }

        static {
            CurMusicFrom curMusicFrom = new CurMusicFrom("Unknown", 0);
            Unknown = curMusicFrom;
            CurMusicFrom curMusicFrom2 = new CurMusicFrom("Recommend", 1);
            Recommend = curMusicFrom2;
            CurMusicFrom curMusicFrom3 = new CurMusicFrom("Collection", 2);
            Collection = curMusicFrom3;
            CurMusicFrom curMusicFrom4 = new CurMusicFrom("Selected", 3);
            Selected = curMusicFrom4;
            CurMusicFrom curMusicFrom5 = new CurMusicFrom("Search", 4);
            Search = curMusicFrom5;
            CurMusicFrom curMusicFrom6 = new CurMusicFrom("Local", 5);
            Local = curMusicFrom6;
            CurMusicFrom[] curMusicFromArr = {curMusicFrom, curMusicFrom2, curMusicFrom3, curMusicFrom4, curMusicFrom5, curMusicFrom6};
            $VALUES = curMusicFromArr;
            $ENTRIES = EnumEntriesKt.enumEntries(curMusicFromArr);
        }

        public static CurMusicFrom valueOf(String str) {
            return (CurMusicFrom) Enum.valueOf(CurMusicFrom.class, str);
        }

        public CurMusicFrom(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class LoadMoreState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LoadMoreState[] $VALUES;
        public static final LoadMoreState Empty;
        public static final LoadMoreState Loading;
        public static final LoadMoreState None;

        public static EnumEntries<LoadMoreState> getEntries() {
            return $ENTRIES;
        }

        public static LoadMoreState[] values() {
            return (LoadMoreState[]) $VALUES.clone();
        }

        static {
            LoadMoreState loadMoreState = new LoadMoreState("Loading", 0);
            Loading = loadMoreState;
            LoadMoreState loadMoreState2 = new LoadMoreState("None", 1);
            None = loadMoreState2;
            LoadMoreState loadMoreState3 = new LoadMoreState("Empty", 2);
            Empty = loadMoreState3;
            LoadMoreState[] loadMoreStateArr = {loadMoreState, loadMoreState2, loadMoreState3};
            $VALUES = loadMoreStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(loadMoreStateArr);
        }

        public static LoadMoreState valueOf(String str) {
            return (LoadMoreState) Enum.valueOf(LoadMoreState.class, str);
        }

        public LoadMoreState(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class LoadingState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LoadingState[] $VALUES;
        public static final LoadingState Error;
        public static final LoadingState Loading;
        public static final LoadingState None;

        public static EnumEntries<LoadingState> getEntries() {
            return $ENTRIES;
        }

        public static LoadingState[] values() {
            return (LoadingState[]) $VALUES.clone();
        }

        static {
            LoadingState loadingState = new LoadingState("Loading", 0);
            Loading = loadingState;
            LoadingState loadingState2 = new LoadingState("None", 1);
            None = loadingState2;
            LoadingState loadingState3 = new LoadingState("Error", 2);
            Error = loadingState3;
            LoadingState[] loadingStateArr = {loadingState, loadingState2, loadingState3};
            $VALUES = loadingStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(loadingStateArr);
        }

        public static LoadingState valueOf(String str) {
            return (LoadingState) Enum.valueOf(LoadingState.class, str);
        }

        public LoadingState(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class SearchState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ SearchState[] $VALUES;
        public static final SearchState DiscoveryState;
        public static final SearchState SearchIntermediateHistoryState;
        public static final SearchState SearchIntermediateSugState;
        public static final SearchState SearchResultState;

        public static EnumEntries<SearchState> getEntries() {
            return $ENTRIES;
        }

        public static SearchState[] values() {
            return (SearchState[]) $VALUES.clone();
        }

        static {
            SearchState searchState = new SearchState("SearchResultState", 0);
            SearchResultState = searchState;
            SearchState searchState2 = new SearchState("SearchIntermediateHistoryState", 1);
            SearchIntermediateHistoryState = searchState2;
            SearchState searchState3 = new SearchState("SearchIntermediateSugState", 2);
            SearchIntermediateSugState = searchState3;
            SearchState searchState4 = new SearchState("DiscoveryState", 3);
            DiscoveryState = searchState4;
            SearchState[] searchStateArr = {searchState, searchState2, searchState3, searchState4};
            $VALUES = searchStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(searchStateArr);
        }

        public static SearchState valueOf(String str) {
            return (SearchState) Enum.valueOf(SearchState.class, str);
        }

        public SearchState(String str, int i) {
        }
    }

    public final MutableLiveData<LinkedList<Object>> cl1() {
        return (MutableLiveData) this.y.getValue();
    }

    public final MutableLiveData<LoadMoreState> dl1() {
        return (MutableLiveData) this.A.getValue();
    }

    public final MutableLiveData<SearchState> el1() {
        return (MutableLiveData) this.K.getValue();
    }

    public final MutableLiveData<Boolean> fl1() {
        return (MutableLiveData) this.D.getValue();
    }

    public final ChooseMusicRequest hl1() {
        ChooseMusicRequest chooseMusicRequest = this.b;
        if (chooseMusicRequest != null) {
            return chooseMusicRequest;
        }
        Intrinsics.throwUninitializedPropertyAccessException("request");
        return null;
    }

    public final MutableLiveData<C2259141DNt> il1() {
        return (MutableLiveData) this.C.getValue();
    }

    public final MutableLiveData<Boolean> jl1() {
        return (MutableLiveData) this.E.getValue();
    }

    public final void al1() {
        boolean zLIZIZ = C545800LLz.LIZIZ(getApplication());
        C376250EiK c376250EiK = this.p;
        if (!c376250EiK.LIZ && !c376250EiK.LIZIZ && this.k.LIZ == TabBean.TabItem.LOCAL && zLIZIZ) {
            c376250EiK.LIZ = true;
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, C0MDN.LIZ, null, new ChooseMusicDataModel$fetchLocalAudio$1(this, null), 2, null);
        }
    }

    public final void Zk1() {
        String string;
        Observable<MusicCollectionFeedResponse> observableMusicCollectionFeed;
        Disposable disposable = this.s;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.f8893t;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        Disposable disposable3 = this.u;
        if (disposable3 != null) {
            disposable3.dispose();
        }
        this.j.getClass();
        this.n.LIZ = false;
        ((LiveData) this.x.getValue()).setValue(LoadingState.Loading);
        this.j.getClass();
        this.n.LIZ = true;
        MusicListRepository value = MusicListRepository.d.getValue();
        C2259001DNf c2259001DNf = this.j;
        if (c2259001DNf.LJFF == null && c2259001DNf.LJI == null) {
            string = null;
        } else {
            JSONArray jSONArray = new JSONArray();
            String str = c2259001DNf.LJFF;
            if (str != null) {
                jSONArray.put(str);
            }
            String str2 = c2259001DNf.LJI;
            if (str2 != null) {
                jSONArray.put(str2);
            }
            string = jSONArray.toString();
        }
        Observable observableLJJ = value.LJJ(new C1DPV(string, hl1().getVeDuration(), hl1().getPlaylistId(), hl1().getContentType(), 800, hl1().getCreationId()), C1368510lbi.LIZ);
        Lazy lazy = MusicApiService.LIZ;
        if (MusicApiService.LJFF()) {
            observableMusicCollectionFeed = MusicApiService.LIZJ().commerceMusicCollectionFeed(0, 20);
        } else {
            observableMusicCollectionFeed = MusicApiService.LIZJ().musicCollectionFeed(0, 20, 0, Integer.valueOf(ShootModeConverter.LIZ(0)));
        }
        this.s = observableLJJ.subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS520S0200000_48(this, (ChooseMusicDataModel) observableMusicCollectionFeed, (Observable<MusicCollectionFeedResponse>) 8), 12), new AConsumerS135S0100000_48((Function1) new ALambdaS932S0100000_48(this, 51), 12));
    }

    public final void bl1() {
        boolean supportManuallySetMusicLoop;
        ChooseMusicRequest chooseMusicRequestHl1 = hl1();
        String recommendMusicId = chooseMusicRequestHl1.getRecommendMusicId();
        String recommendMusicType = chooseMusicRequestHl1.getRecommendMusicType();
        if (!TextUtils.isEmpty(recommendMusicId) && !Intrinsics.areEqual("NONE", recommendMusicType)) {
            this.j.LJI = recommendMusicId;
        }
        MusicBuzModel selectMusic = chooseMusicRequestHl1.getSelectMusic();
        if (selectMusic != null) {
            this.h = selectMusic;
            if (selectMusic.getUnSafeData()) {
                this.j.LJFF = selectMusic.getMusic().getMid();
                return;
            }
            this.a.put(selectMusic.getMusic().getId(), selectMusic);
            MutableLiveData<C2259141DNt> mutableLiveDataIl1 = il1();
            boolean canCancel = hl1().getCanCancel();
            String cancelToast = hl1().getCancelToast();
            boolean canCut = hl1().getCanCut();
            if (!hl1().getCanCut() || (Intrinsics.areEqual(hl1().getNotCutMusicId(), selectMusic.getMusic().getMid()) && !selectMusic.isLocalMusic())) {
                supportManuallySetMusicLoop = false;
            } else if (selectMusic.getPresenterDuration() < hl1().getCutLimit() && selectMusic.getDuration() < hl1().getCutLimit()) {
                supportManuallySetMusicLoop = chooseMusicRequestHl1.getSupportManuallySetMusicLoop();
            } else {
                supportManuallySetMusicLoop = true;
            }
            mutableLiveDataIl1.postValue(new C2259141DNt(selectMusic, cancelToast, canCancel, canCut, supportManuallySetMusicLoop));
        }
    }

    public static C532600Knv Yk1(File file) {
        C532600Knv c532600Knv = new C532600Knv();
        c532600Knv.LIZ = FilesKt__UtilsKt.getNameWithoutExtension(file);
        c532600Knv.LJII = file.getPath();
        c532600Knv.LJFF = C2259921DQt.LIZIZ(file.getPath());
        From from = From.EXTRACT;
        Intrinsics.checkNotNullParameter(from, "<set-?>");
        c532600Knv.LJIIIIZZ = from;
        return c532600Knv;
    }

    public final MusicBuzModel gl1(Music music) {
        Intrinsics.checkNotNullParameter(music, "music");
        MusicBuzModel musicBuzModelLIZ = this.a.get(music.getId());
        if (musicBuzModelLIZ == null) {
            MusicBuzModel.Companion.getClass();
            musicBuzModelLIZ = C2259771DQe.LIZ(music);
            this.a.put(music.getId(), musicBuzModelLIZ);
        } else {
            MusicBuzModel.Companion.getClass();
            C2259771DQe.LIZJ(musicBuzModelLIZ, music);
        }
        Intrinsics.checkNotNull(musicBuzModelLIZ);
        return musicBuzModelLIZ;
    }

    public final void ml1(SearchState searchState) throws JSONException {
        String str;
        Intrinsics.checkNotNullParameter(searchState, "searchState");
        SearchState value = el1().getValue();
        el1().setValue(searchState);
        if (C2259101DNp.LIZIZ(this.r) && value != null && value != searchState) {
            int i = C1DMZ.LIZ[searchState.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            str = "search_discovery";
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        str = "search_sug";
                    }
                } else {
                    str = "";
                }
            } else {
                str = "search_result";
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("page_name", str);
            InterfaceC2258751DMg interfaceC2258751DMg = this.r;
            if (interfaceC2258751DMg != null) {
                interfaceC2258751DMg.sendEvent("music_search_notify_change", jSONObject);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.1DOD] */
    public ChooseMusicDataModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.a = new LongSparseArray<>();
        this.e = CurMusicFrom.Unknown;
        this.i = new LinkedList<>();
        this.j = new C2259001DNf(this);
        this.k = new TabBean();
        this.l = new C1DOE();
        this.f8892m = new C1DOF();
        this.n = new C2258971DNc(this);
        this.o = new C2259081DNn(this);
        this.p = new C376250EiK();
        this.q = new Object() { // from class: X.1DOD
        };
        this.x = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(287));
        this.y = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(205));
        this.z = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(206));
        this.A = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(58));
        this.B = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(60));
        this.C = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(288));
        this.D = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(207));
        this.E = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(208));
        this.F = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(77));
        this.G = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(79));
        this.H = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(76));
        this.I = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(78));
        this.f8891J = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(75));
        this.K = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(59));
        this.L = "others";
        this.M = "icon";
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x010a, code lost:
    
        r6 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void ll1(boolean r8) {
        /*
            Method dump skipped, instructions count: 293
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicDataModel.ll1(boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0193  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void kl1(com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicDataModel r14, com.ss.android.ugc.aweme.music.new_model.MusicBuzModel r15, int r16, int r17, boolean r18, boolean r19, java.lang.String r20, java.lang.String r21, boolean r22, int r23, int r24) {
        /*
            Method dump skipped, instructions count: 405
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicDataModel.kl1(com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicDataModel, com.ss.android.ugc.aweme.music.new_model.MusicBuzModel, int, int, boolean, boolean, java.lang.String, java.lang.String, boolean, int, int):void");
    }
}
