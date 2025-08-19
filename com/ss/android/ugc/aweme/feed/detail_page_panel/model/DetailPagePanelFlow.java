package com.ss.android.ugc.aweme.feed.detail_page_panel.model;

import X.C0LPR;
import X.C0ME5;
import X.C1229290hzA;
import X.C1229970i0G;
import X.C1B4T;
import X.C1B9D;
import X.C552230LeU;
import X.C554320Lhr;
import X.C555760LkB;
import X.CallableC2206371BGu;
import X.InterfaceC551120Lch;
import Y.AActionS577S0100000_13;
import Y.AConsumerS100S0100000_13;
import bolts.Task;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow;
import com.ss.android.ugc.aweme.feed.detail_page_panel.DetailPagePanelProxy;
import com.ss.android.ugc.aweme.feed.detail_page_panel.preload.DetailPagePanelDataPreloader;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.exp.DPPC2FeedFlowCancelExp;
import com.ss.android.ugc.aweme.feed.detail_page_panel.reporter.DetailPagePanelReporter;
import com.ss.android.ugc.aweme.feed.detail_page_panel.utils.DetailPagePanelTracker;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.viewmodel.FlowAwemeSet;
import com.ss.android.ugc.aweme.feed.viewmodel.InitFetchAction;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public abstract class DetailPagePanelFlow extends C2FeedAbsFlow<C0ME5, FeedItemList, FlowAwemeSet> implements C1B4T {
    public static final /* synthetic */ int H0 = 0;
    public final Aweme K;
    public final boolean L;
    public final String M;
    public long N;

    /* renamed from: O, reason: collision with root package name */
    public int f9842O;
    public final QArchLiveData<List<Aweme>> P;
    public final QArchLiveData<List<Aweme>> Q;
    public final QArchLiveData<Boolean> R;
    public int S;
    public final HashMap<String, Integer> T;
    public Disposable U;
    public long V;
    public int W;

    /* renamed from: X, reason: collision with root package name */
    public int f9843X;

    /* renamed from: Y, reason: collision with root package name */
    public JsonObject f9844Y;
    public boolean Z;

    static {
        new C1229970i0G();
    }

    @Override // X.C1B4T
    public final void Gd0() {
    }

    public abstract Observable<FeedItemList> Zl1();

    public abstract Observable<FeedItemList> am1();

    @Override // com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow
    public final String getEventType() {
        return "recommend_page";
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow, com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void ll1(HashMap<String, Object> map) {
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    /* renamed from: Yl1, reason: merged with bridge method [inline-methods] */
    public FlowAwemeSet ql1() {
        return new FlowAwemeSet(0);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class RequestType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ RequestType[] $VALUES;
        public static final RequestType LoadMore;
        public static final RequestType Refresh;

        public static EnumEntries<RequestType> getEntries() {
            return $ENTRIES;
        }

        public static RequestType[] values() {
            return (RequestType[]) $VALUES.clone();
        }

        static {
            RequestType requestType = new RequestType("Refresh", 0);
            Refresh = requestType;
            RequestType requestType2 = new RequestType("LoadMore", 1);
            LoadMore = requestType2;
            RequestType[] requestTypeArr = {requestType, requestType2};
            $VALUES = requestTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(requestTypeArr);
        }

        public static RequestType valueOf(String str) {
            return (RequestType) Enum.valueOf(RequestType.class, str);
        }

        public RequestType(String str, int i) {
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void xl1() {
        super.xl1();
        bm1(RequestType.LoadMore, null);
        DetailPagePanelTracker.LIZ(this.K, 0, this.W, System.currentTimeMillis() - this.N, 0, 0, this.f9843X);
        Lazy lazy = DetailPagePanelReporter.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel, X.C1B4T
    public final void bC0() {
        C1229290hzA.LIZ.LIZLLL(false);
        super.bC0();
        bm1(RequestType.Refresh, null);
        DetailPagePanelTracker.LIZ(this.K, 0, this.W, System.currentTimeMillis() - this.N, 0, 0, this.f9843X);
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow, com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void jl1() {
        Disposable disposable;
        super.jl1();
        this.Z = true;
        if (((Boolean) DPPC2FeedFlowCancelExp.LIZIZ.getValue()).booleanValue()) {
            Disposable disposable2 = this.U;
            if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.U) != null) {
                disposable.dispose();
            }
            DetailPagePanelTracker.LIZ(this.K, 0, this.W, System.currentTimeMillis() - this.N, 0, -1, this.f9843X);
        }
    }

    @Override // X.C1B4T
    public final void Hm0(HashMap<String, Object> map) {
        rl1(map);
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow
    public final InterfaceC551120Lch Nl1(HashMap map) {
        return new C0ME5();
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow
    public final InterfaceC551120Lch Ol1(HashMap map) {
        return new C0ME5();
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow
    public final FeedItemList Pl1(InterfaceC551120Lch requestParams) {
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        return null;
    }

    public final QArchLiveData<List<Aweme>> Xl1(RequestType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        int i = C0LPR.LIZ[type.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return this.Q;
            }
            throw new NoWhenBranchMatchedException();
        }
        return this.P;
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow, com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void kl1(HashMap<String, Object> map) {
        if (!DetailPagePanelProxy.LJIIJJI(this.K)) {
            return;
        }
        this.U = Zl1().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doOnTerminate(new AActionS577S0100000_13(this, 2)).doOnError(new AConsumerS100S0100000_13((Function1) new ALambdaS897S0100000_13(this, 156), 27)).subscribe(new AConsumerS100S0100000_13((Function1) new ALambdaS897S0100000_13(this, 157), 27), new AConsumerS100S0100000_13((Function1) AFLambdaS356S0000000_4.get$arr$(290), 27));
        this.N = System.currentTimeMillis();
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow, com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void ml1(HashMap<String, Object> map) {
        Object obj;
        Integer num;
        int iIntValue;
        Object obj2;
        JsonObject jsonObject;
        int iIntValue2;
        Integer num2;
        if (!DetailPagePanelProxy.LJIIJJI(this.K)) {
            return;
        }
        Object obj3 = null;
        if (map != null) {
            obj = map.get("is_from_preload");
        } else {
            obj = null;
        }
        if (obj instanceof Integer) {
            num = (Integer) obj;
        } else {
            num = null;
        }
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        this.f9843X = iIntValue;
        if (map != null) {
            obj2 = map.get("query_chunk_full_data_body");
        } else {
            obj2 = null;
        }
        if (obj2 instanceof JsonObject) {
            jsonObject = (JsonObject) obj2;
        } else {
            jsonObject = null;
        }
        this.f9844Y = jsonObject;
        this.W = 0;
        this.Z = false;
        this.U = am1().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doOnTerminate(new AActionS577S0100000_13(this, 3)).doOnError(new AConsumerS100S0100000_13((Function1) new ALambdaS897S0100000_13(this, 158), 27)).subscribe(new AConsumerS100S0100000_13((Function1) new ALambdaS897S0100000_13(this, 159), 27), new AConsumerS100S0100000_13((Function1) AFLambdaS356S0000000_4.get$arr$(291), 27));
        this.N = System.currentTimeMillis();
        if (map != null) {
            obj3 = map.get("panel_refresh");
        }
        if ((obj3 instanceof Integer) && (num2 = (Integer) obj3) != null) {
            iIntValue2 = num2.intValue();
        } else {
            iIntValue2 = -1;
        }
        this.f9842O = iIntValue2;
    }

    public final void bm1(RequestType requestType, List<? extends Aweme> list) {
        int i = C0LPR.LIZ[requestType.ordinal()];
        if (i != 1) {
            if (i == 2) {
                this.Q.postValue(list);
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        this.P.postValue(list);
    }

    public DetailPagePanelFlow(Aweme aweme, boolean z) {
        C1B9D c1b9d;
        C554320Lhr c554320Lhr = new C554320Lhr(true, true, false, false, 24);
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (z) {
            c1b9d = new C1B9D();
            c1b9d.b = aweme;
        } else {
            c1b9d = null;
        }
        super(c1b9d, c554320Lhr, new C555760LkB(new C552230LeU(5, true, 12), null, null, false, false, 30));
        this.K = aweme;
        this.L = z;
        Hl1(InitFetchAction.None);
        String aid = aweme.getAid();
        this.M = aid == null ? "" : aid;
        this.f9842O = -1;
        this.P = new QArchLiveData<>();
        this.Q = new QArchLiveData<>();
        this.R = new QArchLiveData<>();
        this.T = new HashMap<>();
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow, com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void yl1(List<Aweme> list, boolean z) {
        int size;
        int size2;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.N;
        Aweme aweme = this.K;
        if (list != null) {
            size = ((ArrayList) list).size();
        } else {
            size = 0;
        }
        boolean z2 = true;
        DetailPagePanelTracker.LIZ(aweme, size, this.W, jCurrentTimeMillis, z ? 1 : 0, 1, this.f9843X);
        Aweme aweme2 = this.K;
        if (list != null) {
            size2 = ((ArrayList) list).size();
        } else {
            size2 = 0;
        }
        if (this.f9843X == DetailPagePanelDataPreloader.PreloadSource.ON_LAUNCH.getType()) {
            z2 = false;
        }
        boolean z3 = this.L;
        if (aweme2 != null) {
            Task.callInBackground(new CallableC2206371BGu(size2, jCurrentTimeMillis, z3, false, z2));
        }
        if (list != null) {
            int size3 = list.size();
            for (int i = 0; i < size3; i++) {
                HashMap<String, Integer> map = this.T;
                String aid = ((Aweme) ((ArrayList) list).get(i)).getAid();
                if (aid == null) {
                    aid = "";
                }
                map.put(aid, Integer.valueOf(this.S + i + 1));
            }
            this.S += ((ArrayList) list).size();
        }
        super.yl1(list, z);
        bm1(RequestType.LoadMore, list);
        Lazy lazy = DetailPagePanelReporter.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow, X.AbstractC552260LeX, com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void Dl1(List<Aweme> list, boolean z, boolean z2) {
        int size;
        int size2;
        C1229290hzA.LIZ.LIZLLL(true);
        if (!this.L && (!((Boolean) DPPC2FeedFlowCancelExp.LIZJ.getValue()).booleanValue() || !this.Z)) {
            DetailPagePanelDataPreloader.LIZIZ(list);
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.N;
        Aweme aweme = this.K;
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        boolean z3 = true;
        DetailPagePanelTracker.LIZ(aweme, size, this.W, jCurrentTimeMillis, z ? 1 : 0, 1, this.f9843X);
        Aweme aweme2 = this.K;
        if (list != null) {
            size2 = list.size();
        } else {
            size2 = 0;
        }
        if (this.f9843X == DetailPagePanelDataPreloader.PreloadSource.ON_LAUNCH.getType()) {
            z3 = false;
        }
        boolean z4 = this.L;
        if (aweme2 != null) {
            Task.callInBackground(new CallableC2206371BGu(size2, jCurrentTimeMillis, z4, true, z3));
        }
        if (list != null) {
            this.S = list.size();
            int size3 = list.size();
            int i = 0;
            while (i < size3) {
                HashMap<String, Integer> map = this.T;
                String aid = list.get(i).getAid();
                if (aid == null) {
                    aid = "";
                }
                i++;
                map.put(aid, Integer.valueOf(i));
            }
        }
        super.Dl1(list, z, false);
        bm1(RequestType.Refresh, list);
    }
}
