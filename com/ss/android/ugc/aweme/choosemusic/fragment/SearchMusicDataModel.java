package com.ss.android.ugc.aweme.choosemusic.fragment;

import X.AbstractC1344790kzS;
import X.C02GH;
import X.C1DME;
import X.C1DMF;
import X.C1DMG;
import X.C1DMI;
import X.C1DMK;
import X.C1DML;
import X.C1DMM;
import X.C1DMN;
import X.C1DMO;
import X.C2239821Cen;
import X.C2244411CmC;
import X.C2259101DNp;
import X.C958900ax3;
import X.C962360b2d;
import X.InterfaceC2258751DMg;
import X.InterfaceC2258911DMw;
import Y.AConsumerS135S0100000_48;
import Y.AFunctionS479S0100000_48;
import android.text.TextUtils;
import android.util.Pair;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.choosemusic.model.SearchSugEntity;
import com.ss.android.ugc.aweme.music.choosemusic.history.MusicSearchHistory;
import com.ss.android.ugc.aweme.music.network.SearchMusicApiRx;
import com.ss.android.ugc.aweme.music.network.bean.AwemeSearchMusicList;
import com.ss.android.ugc.aweme.music.uipack.panel.settings.MusicPickerDiscoveryRefactor;
import com.ss.android.ugc.aweme.shortvideo.model.SearchMusicMiddlePageLynxBean;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS407S0000000_48;
import kotlin.jvm.internal.ALambdaS13S0120000_48;
import kotlin.jvm.internal.ALambdaS172S1100000_48;
import kotlin.jvm.internal.ALambdaS57S2100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class SearchMusicDataModel extends ViewModel {
    public final C1DME A;
    public final C1DML B;
    public final Lazy C;
    public final Lazy D;
    public final Lazy E;
    public final Lazy F;
    public final Lazy G;
    public final Lazy H;
    public final Lazy I;

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f8899J;
    public ListDataType a = ListDataType.Empty;
    public InterfaceC2258911DMw b;
    public AbstractC1344790kzS c;
    public boolean d;
    public boolean e;
    public boolean f;
    public String g;
    public int h;
    public int i;
    public String j;
    public int k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f8900m;
    public boolean n;
    public final C1DMF o;
    public final C1DMN p;
    public final C1DMI q;
    public InterfaceC2258751DMg r;
    public C1DMG s;

    /* renamed from: t, reason: collision with root package name */
    public Disposable f8901t;
    public Disposable u;
    public Disposable v;
    public String w;
    public String x;
    public final String y;
    public String z;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ListDataType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ListDataType[] $VALUES;
        public static final ListDataType Empty;
        public static final ListDataType History;
        public static final ListDataType Result;
        public static final ListDataType Sug;

        public static EnumEntries<ListDataType> getEntries() {
            return $ENTRIES;
        }

        public static ListDataType[] values() {
            return (ListDataType[]) $VALUES.clone();
        }

        static {
            ListDataType listDataType = new ListDataType("Empty", 0);
            Empty = listDataType;
            ListDataType listDataType2 = new ListDataType("History", 1);
            History = listDataType2;
            ListDataType listDataType3 = new ListDataType("Sug", 2);
            Sug = listDataType3;
            ListDataType listDataType4 = new ListDataType("Result", 3);
            Result = listDataType4;
            ListDataType[] listDataTypeArr = {listDataType, listDataType2, listDataType3, listDataType4};
            $VALUES = listDataTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(listDataTypeArr);
        }

        public static ListDataType valueOf(String str) {
            return (ListDataType) Enum.valueOf(ListDataType.class, str);
        }

        public ListDataType(String str, int i) {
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
        public static final LoadingState Empty;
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
            LoadingState loadingState4 = new LoadingState("Empty", 3);
            Empty = loadingState4;
            LoadingState[] loadingStateArr = {loadingState, loadingState2, loadingState3, loadingState4};
            $VALUES = loadingStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(loadingStateArr);
        }

        public static LoadingState valueOf(String str) {
            return (LoadingState) Enum.valueOf(LoadingState.class, str);
        }

        public LoadingState(String str, int i) {
        }
    }

    public final MutableLiveData<LinkedList<Object>> cl1() {
        return (MutableLiveData) this.D.getValue();
    }

    public final MutableLiveData<LoadMoreState> dl1() {
        return (MutableLiveData) this.H.getValue();
    }

    public final MutableLiveData<LoadingState> el1() {
        return (MutableLiveData) this.C.getValue();
    }

    public final void al1() {
        Disposable disposable = this.f8901t;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.u;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        Disposable disposable3 = this.v;
        if (disposable3 != null) {
            disposable3.dispose();
        }
        el1().setValue(LoadingState.None);
        this.o.LJ = false;
    }

    public final void bl1() {
        Disposable disposable;
        C1DML c1dml = this.B;
        while (!c1dml.LIZIZ.isEmpty()) {
            C1DMM c1dmm = (C1DMM) ((LinkedList) c1dml.LIZIZ).poll();
            if (c1dmm != null && (disposable = c1dmm.LIZIZ) != null && !disposable.isDisposed()) {
                disposable.dispose();
            }
        }
    }

    public final void il1() {
        this.a = ListDataType.History;
        ((LiveData) this.E.getValue()).setValue(Zk1());
        ((LiveData) this.G.getValue()).setValue(this.a);
        AbstractC1344790kzS abstractC1344790kzS = this.c;
        if (abstractC1344790kzS != null) {
            abstractC1344790kzS.LJJIIZI(false);
        }
    }

    public SearchMusicDataModel() {
        new LinkedList();
        QmiHandler.setName2(new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), "SearchMusicDataModel_<init>_mHandler");
        this.f = true;
        this.g = "";
        this.j = "";
        this.f8900m = true;
        this.o = new C1DMF();
        this.p = new C1DMN();
        this.q = new C1DMI();
        this.y = "music_create";
        this.A = new C1DME(this);
        this.B = new C1DML();
        this.C = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(68));
        this.D = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(212));
        this.E = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(213));
        this.F = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(215));
        this.G = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(290));
        this.H = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(67));
        this.I = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(214));
        this.f8899J = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(401));
    }

    public final LinkedList<Object> Zk1() throws JSONException {
        List<C1DMK> list;
        LinkedList<Object> linkedList = new LinkedList<>();
        int i = C2244411CmC.LIZ[this.a.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        C1DMO c1dmo = this.o.LJIIIIZZ;
                        if (c1dmo != null) {
                            linkedList.add(c1dmo);
                        }
                        ArrayList<Object> arrayList = this.o.LJII;
                        if (arrayList != null) {
                            linkedList.addAll(arrayList);
                        }
                        this.o.getClass();
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    int i2 = 0;
                    if (C2259101DNp.LIZIZ(this.r)) {
                        String strLIZJ = ((C958900ax3) MusicPickerDiscoveryRefactor.LIZIZ.getValue()).LIZJ();
                        C1DMG c1dmg = this.s;
                        JSONObject jSONObject = new JSONObject();
                        JSONArray jSONArray = new JSONArray();
                        List<MusicSearchHistory> listLIZLLL = C2239821Cen.LJII().LIZLLL();
                        Intrinsics.checkNotNullExpressionValue(listLIZLLL, "getSearchHistory(...)");
                        Iterator it = ((ArrayList) listLIZLLL).iterator();
                        while (it.hasNext()) {
                            MusicSearchHistory musicSearchHistory = (MusicSearchHistory) it.next();
                            String keyword = musicSearchHistory.getKeyword();
                            if (keyword != null && !StringsKt__StringsKt.isBlank(keyword)) {
                                String keyword2 = musicSearchHistory.getKeyword();
                                Intrinsics.checkNotNull(keyword2);
                                jSONArray.put(keyword2);
                            }
                        }
                        jSONObject.put("historyList", jSONArray);
                        if (c1dmg != null) {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("enter_from", c1dmg.LIZ);
                            jSONObject2.put("creation_id", c1dmg.LIZIZ);
                            String str = c1dmg.LIZJ;
                            if (str != null) {
                                jSONObject2.put("previous_page", str);
                            }
                            String str2 = c1dmg.LIZLLL;
                            if (str2 != null) {
                                jSONObject2.put("content_source", str2);
                            }
                            String str3 = c1dmg.LJ;
                            if (str3 != null) {
                                jSONObject2.put("content_type", str3);
                            }
                            String str4 = c1dmg.LJFF;
                            if (str4 != null) {
                                jSONObject2.put("shoot_way", str4);
                            }
                            jSONObject.put("logParams", jSONObject2);
                        }
                        JSONObject jSONObject3 = new JSONObject();
                        JSONObject jSONObject4 = new JSONObject();
                        jSONObject4.put("musicSearchData", jSONObject);
                        jSONObject3.put("__clientData", jSONObject4);
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3);
                        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                        linkedList.add(new SearchMusicMiddlePageLynxBean(strLIZJ, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString));
                        return linkedList;
                    }
                    List<? extends MusicSearchHistory> list2 = this.q.LIZ;
                    if (list2 != null) {
                        if (!this.n) {
                            linkedList.add(new Object() { // from class: X.1DMT
                            });
                        }
                        if (this.l && this.f8900m) {
                            if (list2.size() > 2) {
                                linkedList.addAll(list2.subList(0, 2));
                                linkedList.add(new Object() { // from class: X.1DMS
                                });
                            } else {
                                linkedList.addAll(list2);
                            }
                        } else if (list2.size() >= 3) {
                            linkedList.addAll(list2);
                            linkedList.add(new Object() { // from class: X.1DMQ
                            });
                        } else {
                            linkedList.addAll(list2);
                        }
                        if (this.l && !this.n && (list = this.q.LIZIZ) != null && !list.isEmpty()) {
                            linkedList.add(new Object() { // from class: X.1DMR
                            });
                        }
                    }
                    List<C1DMK> list3 = this.q.LIZIZ;
                    if (list3 != null && (!list3.isEmpty())) {
                        for (Object obj : list3) {
                            int i3 = i2 + 1;
                            if (i2 < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            C1DMK c1dmk = (C1DMK) obj;
                            c1dmk.LIZJ = Integer.valueOf(i2);
                            if (this.q.LIZJ) {
                                c1dmk.LIZLLL = true;
                            }
                            i2 = i3;
                        }
                        this.q.LIZJ = true;
                        linkedList.add(new C962360b2d(list3));
                        return linkedList;
                    }
                }
            } else {
                List<SearchSugEntity> list4 = this.p.LIZ;
                if (list4 != null) {
                    linkedList.addAll(list4);
                    return linkedList;
                }
            }
        }
        return linkedList;
    }

    public final Observable<AwemeSearchMusicList> hl1(String enterMethod) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Observable<AwemeSearchMusicList> observableObserveOn = ((SearchMusicApiRx.API) SearchMusicApiRx.LIZ.getValue()).search(Yk1(enterMethod, this.d, false)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }

    public final void jl1(ListDataType type) {
        boolean z;
        Intrinsics.checkNotNullParameter(type, "type");
        this.a = type;
        cl1().setValue(Zk1());
        ((LiveData) this.G.getValue()).setValue(this.a);
        AbstractC1344790kzS abstractC1344790kzS = this.c;
        if (abstractC1344790kzS != null) {
            if (type == ListDataType.Result) {
                z = true;
            } else {
                z = false;
            }
            abstractC1344790kzS.LJJIIZI(z);
        }
    }

    public final void fl1(boolean z, boolean z2) {
        C1DMI c1dmi = this.q;
        c1dmi.LIZIZ = null;
        c1dmi.LIZJ = false;
        new C1DMM();
        ((SearchMusicApiRx.API) SearchMusicApiRx.LIZ.getValue()).getSearchSugWords(1).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS13S0120000_48(z, this, z2, 0), 14), new AConsumerS135S0100000_48((Function1) AFLambdaS383S0000000_25.get$arr$(268), 14));
    }

    public final void gl1(String keyword, String enterMethod) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        al1();
        C1DMF c1dmf = this.o;
        c1dmf.LJ = true;
        c1dmf.LIZLLL = null;
        el1().setValue(LoadingState.Loading);
        dl1().setValue(LoadMoreState.None);
        this.o.LJFF = true;
        AbstractC1344790kzS abstractC1344790kzS = this.c;
        if (abstractC1344790kzS != null) {
            abstractC1344790kzS.LJJIJ(keyword);
        }
        this.x = enterMethod;
        jl1(ListDataType.Empty);
        if (this.f) {
            this.v = hl1(enterMethod).onErrorReturn(new AFunctionS479S0100000_48((Function1) AFLambdaS407S0000000_48.get$arr$(5), 4)).subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS57S2100000_48(this, keyword, enterMethod, 0), 14), new AConsumerS135S0100000_48((Function1) new ALambdaS172S1100000_48(this, enterMethod, 0), 14));
        } else {
            this.f8901t = hl1(enterMethod).subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS57S2100000_48(this, keyword, enterMethod, 1), 14), new AConsumerS135S0100000_48((Function1) new ALambdaS172S1100000_48(this, enterMethod, 1), 14));
        }
    }

    public final String Yk1(String str, boolean z, boolean z2) {
        int i;
        int i2;
        long j = 0;
        if (z) {
            Lazy lazy = SearchMusicApiRx.LIZ;
            C1DMF c1dmf = this.o;
            String keyword = c1dmf.LIZ;
            if (z2) {
                j = c1dmf.LIZIZ;
            }
            String str2 = c1dmf.LIZLLL;
            if (str2 == null) {
                str2 = "";
            }
            if (this.e && c1dmf.LJI) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            String shootType = this.g;
            int i3 = this.h;
            Intrinsics.checkNotNullParameter(keyword, "keyword");
            Intrinsics.checkNotNullParameter(shootType, "shootType");
            C02GH c02gh = new C02GH();
            ((ArrayList) c02gh.LIZ).add(new Pair("cursor", String.valueOf(j)));
            c02gh.LIZ("count", 20);
            c02gh.LIZIZ("search_id", str2);
            c02gh.LIZIZ("keyword", keyword);
            c02gh.LIZIZ("search_source", str);
            c02gh.LIZIZ("search_source", "aweme_lyric_sticker");
            c02gh.LIZIZ("search_channel", "aweme_lyric");
            c02gh.LIZIZ("enter_from", "video_music");
            c02gh.LIZ("query_correct_type", i2);
            c02gh.LIZIZ("shoot_type", shootType);
            c02gh.LIZ("shoot_duration", i3);
            if (!TextUtils.isEmpty("")) {
                c02gh.LIZIZ("search_scene", "");
            }
            String string = c02gh.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        Lazy lazy2 = SearchMusicApiRx.LIZ;
        C1DMF c1dmf2 = this.o;
        String keyword2 = c1dmf2.LIZ;
        if (z2) {
            j = c1dmf2.LIZIZ;
        }
        String str3 = c1dmf2.LIZLLL;
        if (str3 == null) {
            str3 = "";
        }
        if (this.e && c1dmf2.LJI) {
            i = 1;
        } else {
            i = 0;
        }
        String shootType2 = this.g;
        int i4 = this.h;
        Intrinsics.checkNotNullParameter(keyword2, "keyword");
        Intrinsics.checkNotNullParameter(shootType2, "shootType");
        C02GH c02gh2 = new C02GH();
        ((ArrayList) c02gh2.LIZ).add(new Pair("cursor", String.valueOf(j)));
        c02gh2.LIZ("count", 20);
        c02gh2.LIZIZ("search_id", str3);
        c02gh2.LIZIZ("keyword", keyword2);
        c02gh2.LIZIZ("search_source", str);
        c02gh2.LIZIZ("search_channel", "aweme_music_create");
        c02gh2.LIZIZ("enter_from", "video_music");
        c02gh2.LIZ("query_correct_type", i);
        c02gh2.LIZIZ("shoot_type", shootType2);
        c02gh2.LIZ("shoot_duration", i4);
        String string2 = c02gh2.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return string2;
    }
}
