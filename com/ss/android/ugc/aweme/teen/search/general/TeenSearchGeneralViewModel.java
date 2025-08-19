package com.ss.android.ugc.aweme.teen.search.general;

import X.C03B7;
import X.C1305070jxO;
import X.C1305130jxU;
import X.C1307310k10;
import X.C1308770k3M;
import X.C1309370k4K;
import X.C1310040k5P;
import X.C1310340k5t;
import X.C1310350k5u;
import X.C1310510k6A;
import X.C1972707hK;
import X.C2282708qE;
import X.C821360W3v;
import X.InterfaceC1067450dm8;
import X.InterfaceC1310030k5O;
import X.InterfaceC1310460k65;
import Y.AConsumerS115S0100000_28;
import android.os.SystemClock;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.ies.ugc.aweme.track.chain.ITrackContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.compliance_protection_business.teen_mode.service.TeenModeBusinessServiceImpl;
import com.ss.android.ugc.aweme.compliance_protection_business_api.teen_mode.service.ITeenModeBusinessService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.teen.base.model.GeneralCard;
import com.ss.android.ugc.aweme.teen.base.model.TeenAlbumCard;
import com.ss.android.ugc.aweme.teen.base.model.TeenUserLargeCard;
import com.ss.android.ugc.aweme.teen.base.model.TeenVideoCard;
import com.ss.android.ugc.aweme.teen.base.utils.ModelExtKt;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.base.utils.request.TeenRequestHandlerKt;
import com.ss.android.ugc.aweme.teen.base.utils.track.TeenTrackMobHelper;
import com.ss.android.ugc.aweme.teen.commonfeed.api.events.DiggChangeEvent;
import com.ss.android.ugc.aweme.teen.search.api.TeenSearchApi;
import com.ss.android.ugc.aweme.teen.search.api.model.TeenSearchRequestParam;
import com.ss.android.ugc.aweme.teen.search.api.model.TeenSearchRequestParamKt;
import com.ss.android.ugc.aweme.teen.search.general.TeenSearchGeneralViewModel;
import com.ss.android.ugc.aweme.teen.search.general.model.TeenSearchGeneralResponse;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.ALambdaS227S0300000_4;
import kotlin.jvm.internal.ALambdaS251S0300000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;

/* loaded from: classes22.dex */
public final class TeenSearchGeneralViewModel extends ViewModel implements InterfaceC1067450dm8 {
    public final MutableLiveData<HashMap<String, String>> a = new MutableLiveData<>();
    public Disposable b;
    public final MutableLiveData<TeenSearchRequestParam> c;
    public final MutableLiveData<Boolean> d;
    public boolean e;
    public int f;
    public final MutableLiveData<String> g;
    public final MediatorLiveData h;
    public String i;
    public final Lazy j;
    public long k;
    public final MutableLiveData<Integer> l;

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<Integer> f13009m;
    public final MutableLiveData n;
    public final MutableLiveData<String> o;
    public final MutableLiveData p;
    public InterfaceC1310460k65<TeenSearchGeneralResponse> q;
    public final MutableLiveData<C1305130jxU<InterfaceC1310030k5O>> r;
    public final ITeenModeBusinessService s;

    /* renamed from: t, reason: collision with root package name */
    public final C1310340k5t f13010t;
    public final C1310350k5u u;
    public boolean v;

    @Override // X.InterfaceC1067450dm8
    public final ITrackContext mh() {
        return null;
    }

    @Override // X.InterfaceC1067450dm8
    public final InterfaceC1067450dm8 parentTrackNode() {
        return null;
    }

    @Override // X.InterfaceC1067450dm8
    public final InterfaceC1067450dm8 referrerTrackNode() {
        return null;
    }

    public final List<InterfaceC1310030k5O> Zk1() {
        List<InterfaceC1310030k5O> list;
        C1305130jxU<InterfaceC1310030k5O> value = this.r.getValue();
        if (value == null || (list = value.LIZIZ) == null) {
            return new ArrayList();
        }
        return list;
    }

    public final String al1() {
        TeenSearchRequestParam value = this.c.getValue();
        if (value != null) {
            return TeenSearchRequestParamKt.getLegalKeyword(value);
        }
        return null;
    }

    public final String bl1() {
        TeenSearchRequestParam value = this.c.getValue();
        if (value != null) {
            return value.getSearchMethod();
        }
        return null;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        Disposable disposable = this.b;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
        EventBusWrapper.unregister(this);
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [X.0k5t] */
    /* JADX WARN: Type inference failed for: r0v16, types: [X.0k5u] */
    public TeenSearchGeneralViewModel() {
        MutableLiveData<TeenSearchRequestParam> mutableLiveData = new MutableLiveData<>();
        this.c = mutableLiveData;
        this.d = new MutableLiveData<>();
        MutableLiveData<String> mutableLiveData2 = new MutableLiveData<>();
        this.g = mutableLiveData2;
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = "";
        mediatorLiveData.addSource(mutableLiveData2, new C2282708qE(new ALambdaS227S0300000_4(objectRef, (Ref.ObjectRef<String>) mediatorLiveData, (MediatorLiveData<Pair<String, String>>) objectRef2, (Ref.ObjectRef<String>) 36)));
        mediatorLiveData.addSource(mutableLiveData, new C2282708qE(new ALambdaS251S0300000_28(objectRef2, (Ref.ObjectRef<String>) mediatorLiveData, (MediatorLiveData<Pair<String, String>>) objectRef, (Ref.ObjectRef<String>) 24)));
        this.h = mediatorLiveData;
        this.i = "";
        this.j = UiExtKt.LJJI(AFLambdaS326S0000000_28.get$arr$(637));
        this.l = new MutableLiveData<>();
        MutableLiveData<Integer> mutableLiveData3 = new MutableLiveData<>();
        this.f13009m = mutableLiveData3;
        Intrinsics.checkNotNull(mutableLiveData3, "null cannot be cast to non-null type androidx.lifecycle.LiveData<kotlin.Int>");
        this.n = mutableLiveData3;
        MutableLiveData<String> mutableLiveData4 = new MutableLiveData<>();
        this.o = mutableLiveData4;
        this.p = mutableLiveData4;
        this.r = new MutableLiveData<>();
        this.s = TeenModeBusinessServiceImpl.LIZLLL();
        this.f13010t = new InterfaceC1310460k65<TeenSearchGeneralResponse>() { // from class: X.0k5t
            @Override // X.InterfaceC1310460k65
            public final void LIZLLL() {
                C1298460jmj c1298460jmj = C1298460jmj.LIZ;
                TeenTrackMobHelper teenTrackMobHelper = TeenTrackMobHelper.LIZ;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) this.LIZ.a.getValue());
                teenTrackMobHelper.appendParam(eventMapBuilderNewBuilder, this.LIZ, null);
                Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                c1298460jmj.onEvent("search", mapBuilder);
            }

            @Override // X.InterfaceC1310460k65
            public final boolean LJ() {
                Integer value = this.LIZ.l.getValue();
                if (value != null && value.intValue() == 1) {
                    return false;
                }
                this.LIZ.dl1(null);
                Disposable disposable = this.LIZ.b;
                if (disposable != null && !disposable.isDisposed()) {
                    disposable.dispose();
                }
                this.LIZ.k = SystemClock.elapsedRealtime();
                this.LIZ.l.setValue(1);
                return true;
            }

            @Override // X.InterfaceC1310460k65
            public final void LIZJ(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                this.LIZ.l.setValue(-2);
            }

            @Override // X.InterfaceC1310460k65
            public final void LIZ(TeenSearchGeneralResponse teenSearchGeneralResponse) {
                boolean z;
                int i;
                TeenSearchGeneralResponse resp = teenSearchGeneralResponse;
                Intrinsics.checkNotNullParameter(resp, "resp");
                MutableLiveData<Integer> mutableLiveData5 = this.LIZ.l;
                List<GeneralCard> cardList = resp.getCardList();
                if (cardList != null && !cardList.isEmpty()) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z) {
                    i = 0;
                } else {
                    i = -1;
                }
                mutableLiveData5.setValue(i);
                TeenSearchGeneralViewModel teenSearchGeneralViewModel = this.LIZ;
                if (!teenSearchGeneralViewModel.e) {
                    teenSearchGeneralViewModel.f13009m.setValue(-1);
                }
            }

            @Override // X.InterfaceC1310460k65
            public final void LIZIZ(TeenSearchGeneralResponse teenSearchGeneralResponse) {
                String imprId;
                TeenSearchGeneralResponse resp = teenSearchGeneralResponse;
                Intrinsics.checkNotNullParameter(resp, "resp");
                this.LIZ.dl1(resp);
                List<GeneralCard> cardList = resp.getCardList();
                if (cardList == null) {
                    cardList = CollectionsKt__CollectionsKt.emptyList();
                }
                StringBuilder sb = new StringBuilder("refresh ");
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(cardList, 10));
                Iterator<T> it = cardList.iterator();
                while (it.hasNext()) {
                    arrayList.add(Integer.valueOf(((GeneralCard) it.next()).getCardType()));
                }
                sb.append(arrayList);
                sb.append(" requestId: ");
                sb.append(resp.getSearchId());
                sb.append(" log_pb: ");
                LogPbBean logPb = resp.getLogPb();
                if (logPb != null) {
                    imprId = logPb.getImprId();
                } else {
                    imprId = null;
                }
                sb.append(imprId);
                C1310040k5P.LIZ("TeenSearchGeneralViewModel", sb.toString());
                this.LIZ.r.setValue(new C1305130jxU<>(0, this.LIZ.el1(resp), (Integer) null, 12));
            }
        };
        this.u = new InterfaceC1310460k65<TeenSearchGeneralResponse>() { // from class: X.0k5u
            @Override // X.InterfaceC1310460k65
            public final void LIZLLL() {
            }

            @Override // X.InterfaceC1310460k65
            public final boolean LJ() {
                Integer value = this.LIZ.f13009m.getValue();
                if (value != null && value.intValue() == 1) {
                    return false;
                }
                Disposable disposable = this.LIZ.b;
                if (disposable != null && !disposable.isDisposed()) {
                    disposable.dispose();
                }
                Boolean boolLJIJ = UiExtKt.LJIJ();
                if (boolLJIJ != null) {
                    boolLJIJ.booleanValue();
                    TeenSearchGeneralViewModel teenSearchGeneralViewModel = this.LIZ;
                    if (teenSearchGeneralViewModel.e) {
                        teenSearchGeneralViewModel.f13009m.setValue(1);
                    }
                    return this.LIZ.e;
                }
                LIZJ(new Throwable());
                return false;
            }

            @Override // X.InterfaceC1310460k65
            public final void LIZ(TeenSearchGeneralResponse teenSearchGeneralResponse) {
                int i;
                TeenSearchGeneralResponse resp = teenSearchGeneralResponse;
                Intrinsics.checkNotNullParameter(resp, "resp");
                MutableLiveData<Integer> mutableLiveData5 = this.LIZ.f13009m;
                List<GeneralCard> cardList = resp.getCardList();
                if (cardList != null && !cardList.isEmpty() && this.LIZ.e) {
                    i = 0;
                } else {
                    TeenSearchGeneralViewModel teenSearchGeneralViewModel = this.LIZ;
                    teenSearchGeneralViewModel.e = false;
                    teenSearchGeneralViewModel.d.setValue(Boolean.FALSE);
                    i = -1;
                }
                mutableLiveData5.setValue(i);
            }

            @Override // X.InterfaceC1310460k65
            public final void LIZJ(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                this.LIZ.f13009m.setValue(-2);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("loadMore ");
                sb.append(throwable.getMessage());
                C1310040k5P.LIZIZ("TeenSearchGeneralViewModel", StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC1310460k65
            public final void LIZIZ(TeenSearchGeneralResponse teenSearchGeneralResponse) {
                String imprId;
                TeenSearchGeneralResponse resp = teenSearchGeneralResponse;
                Intrinsics.checkNotNullParameter(resp, "resp");
                this.LIZ.dl1(resp);
                List<GeneralCard> cardList = resp.getCardList();
                if (cardList == null) {
                    cardList = CollectionsKt__CollectionsKt.emptyList();
                }
                StringBuilder sb = new StringBuilder("loadMore ");
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(cardList, 10));
                Iterator<T> it = cardList.iterator();
                while (it.hasNext()) {
                    arrayList.add(Integer.valueOf(((GeneralCard) it.next()).getCardType()));
                }
                sb.append(arrayList);
                sb.append(" requestId: ");
                sb.append(resp.getSearchId());
                sb.append(" log_pb: ");
                LogPbBean logPb = resp.getLogPb();
                if (logPb != null) {
                    imprId = logPb.getImprId();
                } else {
                    imprId = null;
                }
                sb.append(imprId);
                C1310040k5P.LIZ("TeenSearchGeneralViewModel", sb.toString());
                int size = this.LIZ.Zk1().size();
                int size2 = cardList.size();
                List<InterfaceC1310030k5O> listZk1 = this.LIZ.Zk1();
                listZk1.addAll(this.LIZ.el1(resp));
                this.LIZ.r.setValue(new C1305130jxU<>(5, Integer.valueOf(size), Integer.valueOf(size2), listZk1));
            }
        };
        EventBusWrapper.register(this);
    }

    public final void cl1() {
        int i;
        String specialFrom;
        String strAl1 = al1();
        if (strAl1 == null) {
            return;
        }
        InterfaceC1310460k65<TeenSearchGeneralResponse> interfaceC1310460k65 = this.q;
        if (interfaceC1310460k65 != null && !interfaceC1310460k65.LJ()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestSearchGeneralCardList keyword: ");
        sb.append(strAl1);
        sb.append(", cursor: ");
        sb.append(this.f);
        sb.append(", request_count: 10, searchId: ");
        sb.append(this.i);
        C1310040k5P.LIZ("TeenSearchGeneralViewModel", StringBuilderCache.release(sb));
        int i2 = 2;
        if (this.v) {
            i = 2;
        } else {
            i = 1;
        }
        Object value = TeenSearchApi.LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        TeenSearchApi.ITeenSearchApi iTeenSearchApi = (TeenSearchApi.ITeenSearchApi) value;
        int i3 = this.f;
        String str = this.i;
        TeenSearchRequestParam value2 = this.c.getValue();
        if (value2 != null) {
            specialFrom = value2.getSpecialFrom();
        } else {
            specialFrom = null;
        }
        if (!Intrinsics.areEqual(specialFrom, "search_result_video_feed_top_bar")) {
            i2 = 1;
        }
        Integer numValueOf = Integer.valueOf(i2);
        Lazy lazy = SearchGeneralUtils.LIZ;
        Observable<TeenSearchGeneralResponse> observableDoAfterNext = iTeenSearchApi.requestSearchGeneralList(strAl1, i3, 10, str, numValueOf, Integer.valueOf(SearchGeneralUtils.LIZJ(bl1())), SearchGeneralUtils.LIZIZ(false), i).doAfterNext(new AConsumerS115S0100000_28((Function1) AFLambdaS386S0000000_28.get$arr$(196), 124));
        Intrinsics.checkNotNullExpressionValue(observableDoAfterNext, "doAfterNext(...)");
        this.b = TeenRequestHandlerKt.LIZ(observableDoAfterNext, this.q);
        this.v = true;
    }

    public final void dl1(TeenSearchGeneralResponse teenSearchGeneralResponse) {
        int cursor;
        String searchId;
        boolean hasMore = false;
        if (teenSearchGeneralResponse != null) {
            cursor = teenSearchGeneralResponse.getCursor();
        } else {
            cursor = 0;
        }
        this.f = cursor;
        if (teenSearchGeneralResponse != null) {
            hasMore = teenSearchGeneralResponse.getHasMore();
        }
        this.e = hasMore;
        this.d.setValue(Boolean.valueOf(hasMore));
        if (teenSearchGeneralResponse == null || (searchId = teenSearchGeneralResponse.getSearchId()) == null) {
            searchId = "";
        }
        this.i = searchId;
        this.g.setValue(searchId);
    }

    public static List Yk1(GeneralCard generalCard) {
        Aweme awemeInfo;
        Aweme awemeInfo2;
        TeenUserLargeCard userLargeCard;
        Intrinsics.checkNotNullParameter(generalCard, "<this>");
        int cardType = generalCard.getCardType();
        if (cardType != 1) {
            if (cardType != 2) {
                if (cardType == 4 && (userLargeCard = generalCard.getUserLargeCard()) != null) {
                    return userLargeCard.getAwemeList();
                }
                return null;
            }
            TeenAlbumCard albumCard = generalCard.getAlbumCard();
            if (albumCard != null && (awemeInfo2 = albumCard.getAwemeInfo()) != null) {
                return CollectionsKt__CollectionsJVMKt.listOf(awemeInfo2);
            }
            return null;
        }
        TeenVideoCard videoCard = generalCard.getVideoCard();
        if (videoCard != null && (awemeInfo = videoCard.getAwemeInfo()) != null) {
            return CollectionsKt__CollectionsJVMKt.listOf(awemeInfo);
        }
        return null;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onChangeDiggEvent(DiggChangeEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Aweme aweme = event.getAweme();
        Iterator<T> it = Zk1().iterator();
        while (it.hasNext()) {
            List<Aweme> listLIZ = C1307310k10.LIZ((InterfaceC1310030k5O) it.next());
            if (listLIZ != null) {
                for (Aweme aweme2 : listLIZ) {
                    if (aweme != aweme2 && Intrinsics.areEqual(aweme.getAid(), aweme2.getAid())) {
                        ModelExtKt.LJIILIIL(aweme2, event.getType());
                    }
                }
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onShareEvent(C1308770k3M event) {
        AwemeStatistics statistics;
        long shareCount;
        Intrinsics.checkNotNullParameter(event, "event");
        Aweme aweme = event.LIZ;
        if (aweme == null) {
            return;
        }
        Iterator<T> it = Zk1().iterator();
        while (it.hasNext()) {
            List<Aweme> listLIZ = C1307310k10.LIZ((InterfaceC1310030k5O) it.next());
            if (listLIZ != null) {
                for (Aweme aweme2 : listLIZ) {
                    if (aweme != aweme2 && Intrinsics.areEqual(aweme.getAid(), aweme2.getAid()) && (statistics = aweme2.getStatistics()) != null) {
                        AwemeStatistics statistics2 = aweme.getStatistics();
                        if (statistics2 != null) {
                            shareCount = statistics2.getShareCount();
                        } else {
                            shareCount = 1;
                        }
                        statistics.setShareCount(shareCount);
                    }
                }
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onVideoCollectEvent(C1305070jxO event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Aweme aweme = event.LIZ;
        if (aweme == null) {
            return;
        }
        Iterator<T> it = Zk1().iterator();
        while (it.hasNext()) {
            List<Aweme> listLIZ = C1307310k10.LIZ((InterfaceC1310030k5O) it.next());
            if (listLIZ != null) {
                for (Aweme aweme2 : listLIZ) {
                    if (aweme != aweme2 && Intrinsics.areEqual(aweme.getAid(), aweme2.getAid())) {
                        ModelExtKt.LJIIL(aweme2, event.LIZIZ);
                    }
                }
            }
        }
    }

    public final List<InterfaceC1310030k5O> el1(TeenSearchGeneralResponse teenSearchGeneralResponse) throws JSONException {
        ArrayList arrayList = new ArrayList();
        List<GeneralCard> cardList = teenSearchGeneralResponse.getCardList();
        if (cardList == null) {
            cardList = CollectionsKt__CollectionsKt.emptyList();
        }
        LogPbBean logPb = teenSearchGeneralResponse.getLogPb();
        if (logPb != null) {
            logPb.setImprId(teenSearchGeneralResponse.getSearchId());
        }
        for (GeneralCard generalCard : cardList) {
            generalCard.setLogPb(teenSearchGeneralResponse.getLogPb());
            generalCard.configRequestIdInner();
            generalCard.configSearchAttachedInfoInner();
            List<Aweme> listYk1 = Yk1(generalCard);
            if (listYk1 != null) {
                for (Aweme aweme : listYk1) {
                    C1309370k4K.LJFF(aweme, "search_keyword", al1());
                    C1309370k4K.LJFF(aweme, "search_method", bl1());
                    C1309370k4K.LJFF(aweme, "search_attach_info", generalCard.getSearchAttachedInfo());
                }
            }
            C821360W3v.LIZ("search_general_tab", Yk1(generalCard));
            C1310510k6A c1310510k6A = (C1310510k6A) this.j.getValue();
            c1310510k6A.getClass();
            arrayList.add(c1310510k6A.LIZ.LIZ(generalCard));
        }
        return arrayList;
    }

    @Override // X.InterfaceC1067450dm8, X.InterfaceC2205808dp
    public final void w9(C03B7 params) {
        String enterMethod;
        int i;
        int iIntValue;
        Intrinsics.checkNotNullParameter(params, "params");
        params.LIZJ(C1972707hK.LIZ.LJFF(this.i), "log_pb", false, "default");
        params.LIZJ(this.i, "impr_id", false, "default");
        params.LIZJ("general", "search_type", false, "default");
        TeenSearchRequestParam value = this.c.getValue();
        if (value != null) {
            enterMethod = value.getEnterMethod();
        } else {
            enterMethod = null;
        }
        params.LIZJ(enterMethod, "enter_method", false, "default");
        params.LIZJ(al1(), "search_keyword", false, "default");
        Integer value2 = this.l.getValue();
        int i2 = 1;
        int i3 = 0;
        if (value2 != null && ((iIntValue = value2.intValue()) == 0 || iIntValue == -1)) {
            i = 1;
        } else {
            i = 0;
        }
        params.LIZJ(Integer.valueOf(i), "is_success", false, "default");
        Integer value3 = this.l.getValue();
        if (value3 != null) {
            if (value3.intValue() != 0) {
                i2 = 0;
            }
            i3 = i2;
        }
        params.LIZJ(Integer.valueOf(i3), "if_any_search_result", false, "default");
        if (this.k != 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() - this.k;
            this.k = 0L;
            params.LIZJ(Long.valueOf(jElapsedRealtime), "duration", false, "default");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x012d  */
    @org.greenrobot.eventbus.Subscribe(threadMode = org.greenrobot.eventbus.ThreadMode.MAIN)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onSubscribeAndBlockEvent(com.ss.android.ugc.aweme.teen.commonfeed.api.events.SubscribeAndBlockEvent r12) {
        /*
            Method dump skipped, instructions count: 354
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.teen.search.general.TeenSearchGeneralViewModel.onSubscribeAndBlockEvent(com.ss.android.ugc.aweme.teen.commonfeed.api.events.SubscribeAndBlockEvent):void");
    }
}
