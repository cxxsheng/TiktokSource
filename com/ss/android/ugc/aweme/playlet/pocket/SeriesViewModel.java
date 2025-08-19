package com.ss.android.ugc.aweme.playlet.pocket;

import X.AbstractC1696680u91;
import X.C1298800jnH;
import X.C1693090u3E;
import X.C1694080u4p;
import X.C1694940u6D;
import X.C1695430u70;
import X.C1695620u7J;
import X.C1696030u7y;
import X.C1696040u7z;
import X.C1696230u8I;
import X.C1696280u8N;
import X.C1696320u8R;
import X.C1696420u8b;
import X.C1696470u8g;
import X.C1697810uAq;
import X.C412240FzH;
import X.C554320Lhr;
import X.C554370Lhw;
import X.C554880Lil;
import X.C649202Yl;
import X.C784830Ujm;
import X.C8238033p;
import X.InterfaceC1696640u8x;
import X.InterfaceC408410Ft6;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.exp.PlayletSchemaKeyConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.model.PlayletCardStruct;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.util.NumberOperationKt;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import com.ss.android.ugc.aweme.playlet.api.CampaignAdExtra;
import com.ss.android.ugc.aweme.playlet.api.PlayletFeedInspireRecommendResponse;
import com.ss.android.ugc.aweme.playlet.api.PlayletFeedRecommendApi;
import com.ss.android.ugc.aweme.playlet.api.SeriesRequestRetryInterceptor;
import com.ss.android.ugc.aweme.playlet.mob.SeriesListException;
import com.ss.android.ugc.aweme.playlet.model.InValidList;
import com.ss.android.ugc.aweme.playlet.model.PlayletInfo;
import com.ss.android.ugc.aweme.playlet.model.PlayletList;
import com.ss.android.ugc.aweme.playlet.model.PlayletVideoParam;
import com.ss.android.ugc.aweme.playlet.model.RelatedItemTagInfo;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesFlowDataSet;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesViewModel;
import com.ss.android.ugc.aweme.playlet.related.RelatedSeriesFlow;
import com.ss.android.ugc.aweme.playlet.related.SeriesLiveDataDelegate;
import com.ss.android.ugc.aweme.playlet.setting.PlayletChooseEpisodePreloadExp;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.SeriesStructV2;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class SeriesViewModel extends AbstractC1696680u91<SeriesFlowDataSet> {
    public int A;
    public String B;
    public final HashMap<String, HashMap<Integer, RelatedSeriesFlow>> C;
    public final MutableLiveData<HashMap<String, Set<Integer>>> C1;
    public String C2;
    public final C1696470u8g D;
    public Aweme E;
    public final C1696320u8R F;
    public final NextLiveData<Integer> G;
    public final ConcurrentHashMap<String, SeriesStructV2> G2;
    public final HashMap<String, List<RelatedItemTagInfo>> H;
    public final MutableLiveData<SeriesStructV2> H0;
    public final MutableLiveData<Boolean> H1;
    public final NextLiveData<Boolean> H2;
    public final MutableLiveData<List<RelatedItemTagInfo>> I;

    /* renamed from: J, reason: collision with root package name */
    public long f11642J;
    public int K;
    public int L;
    public PlayletVideoParam L0;
    public final MutableLiveData<C1696420u8b> L1;
    public String M;
    public String N;

    /* renamed from: O, reason: collision with root package name */
    public String f11643O;
    public List<PlayletSchemaKeyConfig> P;
    public final Lazy P0;
    public int P1;
    public boolean P2;
    public final Map<String, Long> Q;
    public final Map<String, Long> R;
    public long S;
    public final Map<String, Boolean> T;
    public CampaignAdExtra T1;
    public final C1696040u7z T2;
    public final Map<String, Boolean> U;
    public final MutableLiveData<String> V;
    public final Lazy V0;
    public final MutableLiveData<Integer> V1;
    public final MutableLiveData<SeriesStructV2> W;

    /* renamed from: X, reason: collision with root package name */
    public final MutableLiveData<Throwable> f11644X;

    /* renamed from: Y, reason: collision with root package name */
    public final MutableLiveData<SeriesListException> f11645Y;
    public PlayletInfo Z;
    public boolean b1;
    public final MutableLiveData<String> b2;
    public boolean g1;
    public final MutableLiveData<Integer> g2;
    public long p1;
    public final NextLiveData<PlayletStatus> p2;
    public long u1;
    public final NextLiveData<Integer> u2;
    public final MutableLiveData<Boolean> v;
    public ArrayList<PlayletCardStruct> v1;
    public final MutableLiveData<String> v2;
    public String w;
    public FeedParam x;
    public ArrayList<String> x1;
    public final MutableLiveData<Pair<Boolean, String>> x2;
    public int y;
    public final MutableLiveData<HashMap<String, String>> y1;
    public final MutableLiveData<Object> y2;
    public long z;

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final C554370Lhw ql1() {
        return new SeriesFlowDataSet(0);
    }

    public final C1696280u8N Ql1() {
        return (C1696280u8N) this.P0.getValue();
    }

    public final boolean Ml1() {
        String str;
        Map<String, Boolean> map = this.T;
        SeriesStructV2 value = this.H0.getValue();
        if (value == null || (str = value.seriesId) == null) {
            str = "";
        }
        return Intrinsics.areEqual(((LinkedHashMap) map).get(str), Boolean.TRUE);
    }

    public final List<Aweme> Ol1() {
        List list;
        C554880Lil value = getValue();
        if (value == null || (list = value.LIZ.LIZIZ) == null) {
            return nl1();
        }
        return list;
    }

    public final String Pl1() {
        String str;
        SeriesStructV2 value = this.H0.getValue();
        if (value == null || (str = value.seriesId) == null) {
            String str2 = this.B;
            if (str2 == null) {
                return "";
            }
            return str2;
        }
        return str;
    }

    public final boolean Vl1() {
        Integer value = this.G.getValue();
        if (value != null && value.intValue() == 1008611) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final boolean Zk1() {
        if (super.Zk1() && Intrinsics.areEqual(BaseDataFlowViewModel.this.c.getValue(), Boolean.FALSE)) {
            return true;
        }
        return false;
    }

    public final String Ul1() {
        String previousPage;
        String previousPage2;
        FeedParam feedParam = this.x;
        if (feedParam != null && (previousPage = feedParam.getPreviousPage()) != null && previousPage.length() > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.w);
            sb.append('_');
            FeedParam feedParam2 = this.x;
            if (feedParam2 != null) {
                previousPage2 = feedParam2.getPreviousPage();
            } else {
                previousPage2 = null;
            }
            sb.append(previousPage2);
            return StringBuilderCache.release(sb);
        }
        return this.w;
    }

    public final void bm1() {
        SeriesStructV2 seriesStructV2;
        String str;
        PlayletInfo playletInfo = this.Z;
        if (playletInfo != null && (seriesStructV2 = playletInfo.seriesInfo) != null && (str = seriesStructV2.seriesId) != null) {
            Ql1().LIZIZ(str, Ul1(), 0, this.T1, Ll1(str)).subscribe(new Observer<PlayletInfo>() { // from class: X.0u8P
                @Override // io.reactivex.Observer
                public final void onComplete() {
                }

                @Override // io.reactivex.Observer
                public final void onSubscribe(Disposable p0) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                }

                @Override // io.reactivex.Observer
                public final void onError(Throwable p0) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("refreshSeriesInfo error: + ");
                    sb.append(p0);
                    ALog.d("SeriesViewModel", StringBuilderCache.release(sb));
                }

                @Override // io.reactivex.Observer
                public final void onNext(PlayletInfo playletInfo2) {
                    PlayletInfo info = playletInfo2;
                    Intrinsics.checkNotNullParameter(info, "info");
                    SeriesViewModel seriesViewModel = this.a;
                    seriesViewModel.Z = info;
                    seriesViewModel.W.setValue(info.seriesInfo);
                    SeriesViewModel seriesViewModel2 = this.a;
                    seriesViewModel2.Kl1(info);
                    seriesViewModel2.Jl1(info);
                }
            });
        }
    }

    public final void dm1() {
        Integer value = this.G.getValue();
        if (value == null || value.intValue() != 1008611) {
            this.G.setValue(1008611);
            this.F.LIZ(this.f10126t);
            LIZ(ol1());
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final boolean Yk1() {
        String str;
        if (this.a.LIZIZ) {
            Boolean value = BaseDataFlowViewModel.this.e.getValue();
            Boolean bool = Boolean.FALSE;
            if (Intrinsics.areEqual(value, bool) && Intrinsics.areEqual(BaseDataFlowViewModel.this.c.getValue(), bool)) {
                Map<String, Boolean> map = this.T;
                SeriesStructV2 value2 = this.H0.getValue();
                if (value2 != null) {
                    str = value2.seriesId;
                } else {
                    str = null;
                }
                if (Intrinsics.areEqual(((LinkedHashMap) map).get(str), Boolean.TRUE) || this.b1 || this.g1) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [X.0u8g, com.ss.android.ugc.aweme.playlet.related.SeriesLiveDataDelegate] */
    public SeriesViewModel() {
        super(new C554320Lhr(false, false, false, false, 31));
        new MutableLiveData(null);
        this.v = new MutableLiveData<>(null);
        this.w = "";
        this.z = -1L;
        this.A = -1;
        this.C = new HashMap<>();
        ?? r3 = new SeriesLiveDataDelegate<C554880Lil, SeriesFlowDataSet>() { // from class: X.0u8g
            @Override // com.ss.android.ugc.aweme.playlet.related.SeriesLiveDataDelegate
            public final C554880Lil LIZIZ(SeriesFlowDataSet seriesFlowDataSet) {
                SeriesFlowDataSet sourceData = seriesFlowDataSet;
                Intrinsics.checkNotNullParameter(sourceData, "sourceData");
                return new C554880Lil(sourceData);
            }
        };
        this.D = r3;
        C1696320u8R c1696320u8R = new C1696320u8R();
        this.F = c1696320u8R;
        NextLiveData<Integer> nextLiveData = new NextLiveData<>();
        nextLiveData.setValue(1008611);
        r3.LIZ(ol1());
        c1696320u8R.LIZ(this.f10126t);
        this.G = nextLiveData;
        this.H = new HashMap<>();
        this.I = new MutableLiveData<>(InValidList.INSTANCE);
        this.P = CollectionsKt__CollectionsKt.emptyList();
        this.Q = new LinkedHashMap();
        this.R = new LinkedHashMap();
        this.T = new LinkedHashMap();
        this.U = new LinkedHashMap();
        this.V = new MutableLiveData<>();
        this.W = new MutableLiveData<>();
        this.f11644X = new MutableLiveData<>();
        this.f11645Y = new MutableLiveData<>();
        this.H0 = new MutableLiveData<>();
        this.P0 = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS331S0000000_33.get$arr$(745));
        this.V0 = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(350));
        this.p1 = 1L;
        this.u1 = 1L;
        this.v1 = new ArrayList<>();
        this.x1 = new ArrayList<>();
        new HashSet();
        new HashMap();
        Keva.getRepo("playlet_repo").getBoolean("episode_tip_has_shown", false);
        Keva.getRepo("playlet_repo").getBoolean("hasShownSeriesVideoSwipeUpGuide", false);
        Boolean bool = Boolean.FALSE;
        new MutableLiveData(bool);
        new MutableLiveData(Boolean.TRUE);
        this.y1 = new MutableLiveData<>(new HashMap());
        this.C1 = new MutableLiveData<>();
        this.H1 = new MutableLiveData<>(bool);
        this.L1 = new MutableLiveData<>();
        this.P1 = 1;
        this.V1 = new MutableLiveData<>(-1);
        this.b2 = new MutableLiveData<>("");
        this.g2 = new MutableLiveData<>(0);
        this.p2 = new NextLiveData<>();
        this.u2 = new NextLiveData<>();
        this.v2 = new MutableLiveData<>();
        this.x2 = new MutableLiveData<>();
        this.y2 = new MutableLiveData<>();
        new NextLiveData();
        this.G2 = new ConcurrentHashMap<>();
        this.H2 = new NextLiveData<>();
        this.P2 = true;
        this.T2 = new C1696040u7z();
    }

    public final String Ll1(String str) {
        if (Intrinsics.areEqual(str, this.B)) {
            return this.f11643O;
        }
        return null;
    }

    public static final boolean Hl1(Aweme aweme) {
        String seriesId = aweme.getSeriesId();
        long seriesCurrentEpisode = aweme.getSeriesCurrentEpisode();
        C1694080u4p c1694080u4p = C1694080u4p.LIZIZ;
        if (!c1694080u4p.LJIIIIZZ(seriesId, seriesCurrentEpisode) && !c1694080u4p.LIZJ(seriesId)) {
            return false;
        }
        return true;
    }

    public static boolean Wl1(HashMap map) {
        if (map != null) {
            return Intrinsics.areEqual(map.get("is_from_payment_success"), Boolean.TRUE);
        }
        return false;
    }

    public static boolean Xl1(HashMap map) {
        Object obj;
        if (map != null) {
            obj = map.get("load_more_type");
        } else {
            obj = null;
        }
        return Intrinsics.areEqual(obj, "next");
    }

    public static void fm1(List list) {
        if (list != null && !list.isEmpty() && ((Boolean) PlayletChooseEpisodePreloadExp.LIZIZ.getValue()).booleanValue()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C1697810uAq.LIZIZ((Aweme) it.next(), 819200L, Boolean.FALSE);
            }
        }
    }

    public final boolean Fl1(Aweme aweme) {
        return C1695620u7J.LIZIZ.LJIIL(aweme, this.x, MapsKt__MapsKt.mutableMapOf(TuplesKt.to(Scene.SCENE_SERVICE, "load_new_data"), TuplesKt.to("error_name", "request_aweme_ak_error"), TuplesKt.to("error_code", "303")));
    }

    public final void Kl1(PlayletInfo playletInfo) {
        SeriesStructV2 seriesStructV2;
        String str;
        String imprId;
        if (playletInfo.statusCode != 0 && (seriesStructV2 = playletInfo.seriesInfo) != null && (str = seriesStructV2.seriesId) != null) {
            C649202Yl.LIZ();
            if (C649202Yl.LIZIZ.containsKey(str) || C649202Yl.LIZJ.contains(str)) {
                String str2 = this.w;
                ApiServerException apiServerException = new ApiServerException(playletInfo.statusCode);
                apiServerException.setErrorMsg(playletInfo.statusMsg);
                LogPbBean logPbBean = playletInfo.logPb;
                if (logPbBean != null) {
                    imprId = logPbBean.getImprId();
                } else {
                    imprId = null;
                }
                C1696030u7y.LIZ(str2, null, null, apiServerException, imprId);
            }
        }
    }

    public final Aweme Nl1(String str) {
        Aweme next;
        if (str == null) {
            return null;
        }
        Iterator<Aweme> it = nl1().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.getAid(), str)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        Aweme aweme = next;
        if (aweme == null) {
            return null;
        }
        return aweme;
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void ll1(HashMap<String, Object> map) {
        if (!NetworkStateManager.getInstance().LIZ()) {
            Al1();
        } else {
            Il1(1).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<PlayletList>() { // from class: X.0u8U
                @Override // io.reactivex.Observer
                public final void onComplete() {
                }

                @Override // io.reactivex.Observer
                public final void onSubscribe(Disposable p0) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                }

                @Override // io.reactivex.Observer
                public final void onError(Throwable p0) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    this.a.Al1();
                }

                @Override // io.reactivex.Observer
                public final void onNext(PlayletList playletList) {
                    PlayletList p0 = playletList;
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    this.a.getClass();
                    SeriesViewModel.Gl1(p0);
                    SeriesViewModel seriesViewModel = this.a;
                    List<Aweme> list = p0.awemeList;
                    boolean z = true;
                    if (p0.hasMore != 1) {
                        z = false;
                    }
                    seriesViewModel.Bl1(list, z);
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Jl1(com.ss.android.ugc.aweme.playlet.model.PlayletInfo r7) {
        /*
            r6 = this;
            com.ss.ugc.aweme.SeriesStructV2 r0 = r7.seriesInfo
            r5 = 0
            if (r0 == 0) goto L46
            java.lang.String r1 = r0.seriesId
            if (r1 == 0) goto L46
            X.C649202Yl.LIZ()
            java.util.HashSet<java.lang.String> r0 = X.C649202Yl.LIZJ
            boolean r0 = r0.contains(r1)
            if (r0 == 0) goto L46
            com.ss.ugc.aweme.SeriesStructV2 r4 = r7.seriesInfo
            java.lang.String r3 = r6.w
            com.ss.android.ugc.aweme.feed.model.LogPbBean r0 = r7.logPb
            if (r0 == 0) goto L47
            java.lang.String r2 = r0.getImprId()
        L20:
            if (r4 == 0) goto L49
            boolean r0 = X.C1694880u67.LIZIZ(r4)
            r1 = 1
            if (r0 != 0) goto L3b
            java.util.Set<java.lang.String> r0 = X.C1695870u7i.LIZ
            java.lang.String r0 = r4.seriesId
            if (r0 == 0) goto L49
            int r0 = r0.length()
            if (r0 <= 0) goto L49
            boolean r0 = X.C1694940u6D.LJIIIIZZ(r4)
            if (r0 != r1) goto L49
        L3b:
            boolean r0 = X.C1694940u6D.LJ(r4)
            if (r0 != 0) goto L49
            com.ss.android.ugc.aweme.playlet.lynx_payment.CustomCode r0 = com.ss.android.ugc.aweme.playlet.lynx_payment.CustomCode.ERROR_101
            X.C1696030u7y.LIZ(r3, r0, r5, r5, r2)
        L46:
            return
        L47:
            r2 = r5
            goto L20
        L49:
            com.ss.android.ugc.aweme.playlet.lynx_payment.CustomCode r0 = com.ss.android.ugc.aweme.playlet.lynx_payment.CustomCode.SUCCESS
            X.C1696030u7y.LIZ(r3, r0, r5, r5, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playlet.pocket.SeriesViewModel.Jl1(com.ss.android.ugc.aweme.playlet.model.PlayletInfo):void");
    }

    public final void Rl1(final HashMap<String, Object> map) {
        int i;
        if (!NetworkStateManager.getInstance().LIZ()) {
            return;
        }
        ALog.d("SeriesViewModel", "loadMoreRecommendPlaylet start");
        if (this.P2 && C8238033p.LIZ != 2) {
            i = 5;
        } else {
            i = 3;
        }
        this.P2 = false;
        C1696280u8N c1696280u8NQl1 = Ql1();
        String json = GsonUtil.toJson(this.x1);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        c1696280u8NQl1.getClass();
        C1696280u8N.LIZ(6, i, json).subscribe(new Observer<InterfaceC408410Ft6>() { // from class: X.0u8L
            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.Observer
            public final void onComplete() {
                this.a.getClass();
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                this.a.getClass();
                SeriesViewModel seriesViewModel = this.a;
                HashMap<String, Object> map2 = map;
                seriesViewModel.getClass();
                if (SeriesViewModel.Xl1(map2)) {
                    MutableLiveData<C1696420u8b> mutableLiveData = this.a.L1;
                    C1696420u8b c1696420u8b = new C1696420u8b();
                    HashMap<String, Object> map3 = map;
                    c1696420u8b.LIZ = 1;
                    e.getMessage();
                    c1696420u8b.LIZIZ = map3;
                    C094Z.LJFF(mutableLiveData, c1696420u8b);
                }
            }

            @Override // io.reactivex.Observer
            public final void onNext(InterfaceC408410Ft6 interfaceC408410Ft6) {
                Aweme aweme;
                InterfaceC408410Ft6 response = interfaceC408410Ft6;
                Intrinsics.checkNotNullParameter(response, "response");
                ArrayList<PlayletCardStruct> playletCardList = response.getPlayletCardList();
                if (playletCardList != null) {
                    SeriesViewModel seriesViewModel = this.a;
                    seriesViewModel.getClass();
                    seriesViewModel.v1 = playletCardList;
                    ArrayList arrayList = new ArrayList();
                    Iterator<PlayletCardStruct> it = playletCardList.iterator();
                    while (it.hasNext()) {
                        PlayletCardStruct next = it.next();
                        List<Aweme> awemeList = next.getAwemeList();
                        if (awemeList != null && (aweme = awemeList.get(0)) != null) {
                            if (!aweme.isAd()) {
                                aweme.playletCardType = next.getCardType();
                            }
                            if (TextUtils.isEmpty(aweme.getAid())) {
                                aweme.setAid("0");
                            }
                            arrayList.add(aweme);
                        }
                    }
                    seriesViewModel.yl1(arrayList, false);
                }
            }
        });
    }

    public final void cm1(HashMap<String, Object> map) {
        String str;
        if (!this.b1) {
            if (this.v1.size() > 0 && this.P2) {
                SeriesStructV2 info = this.v1.get(0).getInfo();
                if (info != null) {
                    str = info.seriesId;
                } else {
                    str = null;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("requestRecommendSeries ");
                sb.append(this.v1.size());
                ALog.d("SeriesViewModel", StringBuilderCache.release(sb));
                this.b1 = true;
                rl1(map);
                if (TextUtils.equals(str, this.V.getValue())) {
                    ALog.d("SeriesViewModel", "requestRecommendSeries same commendSeriesId, start getNext");
                    Sl1(map);
                    return;
                }
                return;
            }
            Sl1(map);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void kl1(final HashMap<String, Object> map) {
        if (!NetworkStateManager.getInstance().LIZ()) {
            xl1();
        } else if (Xl1(map)) {
            ALog.d("SeriesViewModel", "doLoadMoreNextInsert start");
            Il1(2).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<PlayletList>() { // from class: X.0u8K
                @Override // io.reactivex.Observer
                public final void onComplete() {
                }

                @Override // io.reactivex.Observer
                public final void onSubscribe(Disposable p0) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                }

                @Override // io.reactivex.Observer
                public final void onError(Throwable p0) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    this.a.xl1();
                    MutableLiveData<C1696420u8b> mutableLiveData = this.a.L1;
                    C1696420u8b c1696420u8b = new C1696420u8b();
                    HashMap<String, Object> map2 = map;
                    c1696420u8b.LIZ = 1;
                    p0.getMessage();
                    c1696420u8b.LIZIZ = map2;
                    C094Z.LJFF(mutableLiveData, c1696420u8b);
                }

                @Override // io.reactivex.Observer
                public final void onNext(PlayletList playletList) {
                    Integer numValueOf;
                    int iIntValue;
                    Aweme aweme;
                    String seriesId;
                    SeriesFlowDataSet seriesFlowDataSet;
                    String str;
                    Object obj;
                    Object obj2;
                    Integer num;
                    PlayletList p0 = playletList;
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    StringBuilder sb = new StringBuilder("doLoadMoreNextInsert onNext, listSize = ");
                    List<Aweme> list = p0.awemeList;
                    if (list != null) {
                        numValueOf = Integer.valueOf(list.size());
                    } else {
                        numValueOf = null;
                    }
                    sb.append(numValueOf);
                    ALog.d("SeriesViewModel", sb.toString());
                    this.a.getClass();
                    SeriesViewModel.Gl1(p0);
                    HashMap<String, Object> map2 = map;
                    if (map2 != null && (obj2 = map2.get("current_index")) != null && (num = NumberOperationKt.toInt(obj2)) != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    HashMap<String, Object> map3 = map;
                    if (map3 != null && (obj = map3.get("current_series_id")) != null) {
                        obj.toString();
                    }
                    List<Aweme> list2 = p0.awemeList;
                    boolean z = true;
                    if (list2 != null) {
                        SeriesViewModel seriesViewModel = this.a;
                        if (!list2.isEmpty()) {
                            try {
                                List listSubList = ((ArrayList) seriesViewModel.nl1()).subList(iIntValue + 1, ((ArrayList) seriesViewModel.nl1()).size());
                                ArrayList arrayList = new ArrayList();
                                for (Object obj3 : listSubList) {
                                    String seriesId2 = ((Aweme) obj3).getSeriesId();
                                    SeriesStructV2 info = seriesViewModel.v1.get(0).getInfo();
                                    if (info != null) {
                                        str = info.seriesId;
                                    } else {
                                        str = null;
                                    }
                                    if (!Intrinsics.areEqual(seriesId2, str)) {
                                        arrayList.add(obj3);
                                    }
                                }
                                if ((!arrayList.isEmpty()) && (seriesFlowDataSet = (SeriesFlowDataSet) seriesViewModel.ol1().getValue()) != null) {
                                    seriesFlowDataSet.LIZIZ(new C554330Lhs(arrayList), "flow_load_more_downwards");
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.poc.SeriesViewModel$doLoadMoreNextInsert$1", "onex", "java/lang/Exception", ProfileManager.VERSION);
                                ALog.e("SeriesViewModel", "doLoadMoreNextInsert onNext, removeList error = " + e);
                            }
                        }
                    }
                    SeriesViewModel seriesViewModel2 = this.a;
                    List<Aweme> list3 = p0.awemeList;
                    if (p0.hasMore != 1) {
                        z = false;
                    }
                    seriesViewModel2.yl1(list3, z);
                    MutableLiveData<C1696420u8b> mutableLiveData = this.a.L1;
                    C1696420u8b c1696420u8b = new C1696420u8b();
                    HashMap<String, Object> map4 = map;
                    c1696420u8b.LIZ = 0;
                    String str2 = p0.status_msg;
                    String str3 = "";
                    c1696420u8b.LIZIZ = map4;
                    List<Aweme> list4 = p0.awemeList;
                    if (list4 != null && (aweme = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) list4)) != null && (seriesId = aweme.getSeriesId()) != null) {
                        str3 = seriesId;
                    }
                    c1696420u8b.LIZJ = str3;
                    C094Z.LJFF(mutableLiveData, c1696420u8b);
                }
            });
        } else {
            Il1(2).subscribe(new Observer<PlayletList>() { // from class: X.0u80
                @Override // io.reactivex.Observer
                public final void onComplete() {
                }

                @Override // io.reactivex.Observer
                public final void onSubscribe(Disposable p0) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                }

                @Override // io.reactivex.Observer
                public final void onError(Throwable p0) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    this.a.xl1();
                }

                @Override // io.reactivex.Observer
                public final void onNext(PlayletList playletList) {
                    Integer numValueOf;
                    boolean z;
                    PlayletList list = playletList;
                    Intrinsics.checkNotNullParameter(list, "list");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("doLoadMoreDownwards onNext, listSize = ");
                    List<Aweme> list2 = list.awemeList;
                    if (list2 != null) {
                        numValueOf = Integer.valueOf(list2.size());
                    } else {
                        numValueOf = null;
                    }
                    sb.append(numValueOf);
                    ALog.d("SeriesViewModel", StringBuilderCache.release(sb));
                    this.a.getClass();
                    SeriesViewModel.Gl1(list);
                    SeriesViewModel seriesViewModel = this.a;
                    C1696040u7z c1696040u7z = seriesViewModel.T2;
                    String value = seriesViewModel.V.getValue();
                    c1696040u7z.getClass();
                    if (!TextUtils.isEmpty(value) && !TextUtils.equals(c1696040u7z.LIZ, value)) {
                        TextUtils.isEmpty(c1696040u7z.LIZ);
                    }
                    SeriesViewModel seriesViewModel2 = this.a;
                    List<Aweme> list3 = list.awemeList;
                    if (list.hasMore == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    seriesViewModel2.yl1(list3, z);
                    List<Aweme> list4 = list.awemeList;
                    if (list4 == null || list4.isEmpty()) {
                        this.a.v.setValue(Boolean.TRUE);
                    }
                }
            });
        }
    }

    public static void Gl1(PlayletList playletList) {
        int size;
        String imprId;
        Integer numValueOf;
        long j = playletList.cursor - playletList.minCursor;
        List<Aweme> list = playletList.awemeList;
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        if (j > size) {
            Pair[] pairArr = new Pair[6];
            LogPbBean logPbBean = playletList.logPb;
            if (logPbBean != null) {
                imprId = logPbBean.getImprId();
            } else {
                imprId = null;
            }
            pairArr[0] = TuplesKt.to("log_id", String.valueOf(imprId));
            pairArr[1] = TuplesKt.to("status_code", String.valueOf(playletList.status_code));
            pairArr[2] = TuplesKt.to("status_msg", String.valueOf(playletList.status_msg));
            pairArr[3] = TuplesKt.to("max_cursor", String.valueOf(playletList.cursor));
            pairArr[4] = TuplesKt.to("min_cursor", String.valueOf(playletList.minCursor));
            List<Aweme> list2 = playletList.awemeList;
            if (list2 != null) {
                numValueOf = Integer.valueOf(list2.size());
            } else {
                numValueOf = null;
            }
            pairArr[5] = TuplesKt.to("aweme_list_count", String.valueOf(numValueOf));
            C1695430u70.LJI(null, "aweme_series_data_exception_trace", "monitorSeriesDataException", null, MapsKt__MapsKt.mutableMapOf(pairArr));
        }
    }

    public final void Sl1(final HashMap<String, Object> map) {
        boolean zAreEqual;
        Observable<PlayletFeedInspireRecommendResponse> observableLIZ;
        if (C8238033p.LIZ != 0) {
            Rl1(map);
            return;
        }
        if (!NetworkStateManager.getInstance().LIZ()) {
            return;
        }
        ALog.d("SeriesViewModel", "loadRecommendPlaylet start");
        if (map != null) {
            zAreEqual = Intrinsics.areEqual(map.get("is_load_inspire"), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (zAreEqual) {
            C1696280u8N c1696280u8NQl1 = Ql1();
            int i = this.P1;
            long j = this.S;
            c1696280u8NQl1.getClass();
            ALog.i("SeriesDetailRepository", "start require '/aweme/v1/series/inspire/suggest/' ");
            PlayletFeedRecommendApi.LIZ.getClass();
            observableLIZ = C412240FzH.LIZ().getInspireRecommendPlaylet(i, 1, j).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
            Intrinsics.checkNotNullExpressionValue(observableLIZ, "observeOn(...)");
        } else {
            C1696280u8N c1696280u8NQl12 = Ql1();
            String json = GsonUtil.toJson(this.x1);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            c1696280u8NQl12.getClass();
            observableLIZ = C1696280u8N.LIZ(1, 0, json);
        }
        observableLIZ.subscribe(new Observer<InterfaceC408410Ft6>() { // from class: X.0u8J
            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.Observer
            public final void onComplete() {
                this.a.getClass();
                if (C8238033p.LIZ == 0) {
                    SeriesViewModel seriesViewModel = this.a;
                    HashMap<String, Object> map2 = map;
                    seriesViewModel.getClass();
                    if (SeriesViewModel.Xl1(map2)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("getRecommendSeries onComplete2, hasMore:");
                        sb.append(BaseDataFlowViewModel.this.q);
                        sb.append(", isLoadTypeNext:");
                        SeriesViewModel seriesViewModel2 = this.a;
                        HashMap<String, Object> map3 = map;
                        seriesViewModel2.getClass();
                        sb.append(SeriesViewModel.Xl1(map3));
                        ALog.d("SeriesViewModel", StringBuilderCache.release(sb));
                        SeriesViewModel seriesViewModel3 = this.a;
                        seriesViewModel3.b1 = true;
                        seriesViewModel3.rl1(map);
                        return;
                    }
                    if (!BaseDataFlowViewModel.this.q) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("getRecommendSeries onComplete1, hasMore:");
                        sb2.append(BaseDataFlowViewModel.this.q);
                        sb2.append(", isLoadTypeNext:");
                        SeriesViewModel seriesViewModel4 = this.a;
                        HashMap<String, Object> map4 = map;
                        seriesViewModel4.getClass();
                        sb2.append(SeriesViewModel.Xl1(map4));
                        ALog.d("SeriesViewModel", StringBuilderCache.release(sb2));
                        SeriesViewModel seriesViewModel5 = this.a;
                        seriesViewModel5.b1 = true;
                        seriesViewModel5.rl1(null);
                    }
                }
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                this.a.getClass();
                SeriesViewModel seriesViewModel = this.a;
                HashMap<String, Object> map2 = map;
                seriesViewModel.getClass();
                if (SeriesViewModel.Xl1(map2)) {
                    MutableLiveData<C1696420u8b> mutableLiveData = this.a.L1;
                    C1696420u8b c1696420u8b = new C1696420u8b();
                    HashMap<String, Object> map3 = map;
                    c1696420u8b.LIZ = 1;
                    e.getMessage();
                    c1696420u8b.LIZIZ = map3;
                    C094Z.LJFF(mutableLiveData, c1696420u8b);
                }
            }

            @Override // io.reactivex.Observer
            public final void onNext(InterfaceC408410Ft6 interfaceC408410Ft6) {
                String str;
                String str2;
                SeriesStructV2 info;
                SeriesStructV2 info2;
                InterfaceC408410Ft6 response = interfaceC408410Ft6;
                Intrinsics.checkNotNullParameter(response, "response");
                ArrayList<PlayletCardStruct> playletCardList = response.getPlayletCardList();
                if (playletCardList != null) {
                    SeriesViewModel seriesViewModel = this.a;
                    seriesViewModel.getClass();
                    seriesViewModel.v1 = playletCardList;
                    if (playletCardList.size() > 0) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("loadRecommendPlaylet loadMore ");
                        PlayletCardStruct playletCardStruct = playletCardList.get(0);
                        if (playletCardStruct != null && (info2 = playletCardStruct.getInfo()) != null) {
                            str2 = info2.seriesName;
                        } else {
                            str2 = null;
                        }
                        sb.append(str2);
                        ALog.d("SeriesViewModel", StringBuilderCache.release(sb));
                        PlayletCardStruct playletCardStruct2 = playletCardList.get(0);
                        if (playletCardStruct2 != null && (info = playletCardStruct2.getInfo()) != null) {
                            String str3 = info.seriesId;
                            if (str3 == null) {
                                str3 = "";
                            }
                            seriesViewModel.G2.put(str3, info);
                        }
                    }
                    Iterator<PlayletCardStruct> it = playletCardList.iterator();
                    while (it.hasNext()) {
                        PlayletCardStruct next = it.next();
                        HashMap<String, List<RelatedItemTagInfo>> map2 = seriesViewModel.H;
                        SeriesStructV2 info3 = next.getInfo();
                        if (info3 == null || (str = info3.seriesId) == null) {
                            str = "";
                        }
                        map2.put(str, next.getRelatedItemTagInfos());
                    }
                }
                SeriesViewModel seriesViewModel2 = this.a;
                HashMap<String, Object> map3 = map;
                seriesViewModel2.getClass();
                if (map3 != null && Intrinsics.areEqual(map3.get("is_load_inspire"), Boolean.TRUE)) {
                    this.a.S = response.getCursor();
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /* JADX WARN: Type inference failed for: r0v2, types: [T] */
    /* JADX WARN: Type inference failed for: r0v42 */
    /* JADX WARN: Type inference failed for: r0v46 */
    /* JADX WARN: Type inference failed for: r0v47 */
    /* JADX WARN: Type inference failed for: r0v48 */
    /* JADX WARN: Type inference failed for: r0v49 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8, types: [T] */
    /* JADX WARN: Type inference failed for: r1v10, types: [T, java.lang.Object, java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.reactivex.Observable<com.ss.android.ugc.aweme.playlet.model.PlayletList> Il1(int r15) {
        /*
            Method dump skipped, instructions count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playlet.pocket.SeriesViewModel.Il1(int):io.reactivex.Observable");
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x011a  */
    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void ml1(final java.util.HashMap<java.lang.String, java.lang.Object> r26) {
        /*
            Method dump skipped, instructions count: 529
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playlet.pocket.SeriesViewModel.ml1(java.util.HashMap):void");
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0u8j] */
    public final RelatedSeriesFlow Tl1(int i, String seriesId) {
        Intrinsics.checkNotNullParameter(seriesId, "seriesId");
        HashMap<String, HashMap<Integer, RelatedSeriesFlow>> map = this.C;
        HashMap<Integer, RelatedSeriesFlow> map2 = map.get(seriesId);
        if (map2 == null) {
            map2 = new HashMap<>();
            map.put(seriesId, map2);
        }
        HashMap<Integer, RelatedSeriesFlow> map3 = map2;
        Integer numValueOf = Integer.valueOf(i);
        RelatedSeriesFlow relatedSeriesFlow = map3.get(numValueOf);
        if (relatedSeriesFlow == null) {
            relatedSeriesFlow = new RelatedSeriesFlow(new InterfaceC1696640u8x() { // from class: X.0u8j
                @Override // X.InterfaceC1696640u8x
                public final Observable LIZ(int i2, long j, Integer num, String str) {
                    return this.LIZ.am1(i2, 8, 0, j, num, str);
                }
            }, i, seriesId);
            map3.put(numValueOf, relatedSeriesFlow);
        }
        return relatedSeriesFlow;
    }

    public final void em1(int i, String seriesId) {
        Intrinsics.checkNotNullParameter(seriesId, "seriesId");
        Integer value = this.G.getValue();
        if (value == null || value.intValue() != i || !Intrinsics.areEqual(Pl1(), seriesId)) {
            this.G.setValue(Integer.valueOf(i));
            RelatedSeriesFlow relatedSeriesFlowTl1 = Tl1(i, seriesId);
            LIZ(relatedSeriesFlowTl1.ol1());
            this.F.LIZ(relatedSeriesFlowTl1.f10126t);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void Bl1(List<Aweme> list, boolean z) {
        boolean z2;
        Aweme aweme;
        String seriesId;
        if (list != null && (aweme = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null && (seriesId = aweme.getSeriesId()) != null) {
            this.U.put(seriesId, Boolean.valueOf(z));
        }
        super.Bl1(list, z);
        SeriesStructV2 value = this.W.getValue();
        if (value != null && C1694940u6D.LJIIIZ(value) && z) {
            kl1(null);
        }
        if (list != null) {
            for (Aweme aweme2 : list) {
                C1695620u7J c1695620u7J = C1695620u7J.LIZIZ;
                if (C1693090u3E.LJIIJ(aweme2)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                c1695620u7J.LJIJ(aweme2, z2, false);
            }
        }
        fm1(list);
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void yl1(List<Aweme> list, boolean z) {
        boolean z2;
        Aweme aweme;
        String seriesId;
        if (list != null && (aweme = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null && (seriesId = aweme.getSeriesId()) != null) {
            this.T.put(seriesId, Boolean.valueOf(z));
        }
        super.yl1(list, z);
        SeriesStructV2 value = this.W.getValue();
        if (value != null && C1694940u6D.LJIIIZ(value) && z) {
            kl1(null);
        }
        if (list != null) {
            for (Aweme aweme2 : list) {
                C1695620u7J c1695620u7J = C1695620u7J.LIZIZ;
                if (C1693090u3E.LJIIJ(aweme2)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                c1695620u7J.LJIJ(aweme2, z2, false);
            }
        }
        fm1(list);
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void Dl1(List<Aweme> list, boolean z, boolean z2) {
        boolean z3;
        String seriesId;
        String seriesId2;
        if (list != null) {
            Aweme aweme = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) list);
            if (aweme != null && (seriesId2 = aweme.getSeriesId()) != null) {
                this.U.put(seriesId2, Boolean.valueOf(z2));
            }
            Aweme aweme2 = (Aweme) CollectionsKt___CollectionsKt.lastOrNull((List) list);
            if (aweme2 != null && (seriesId = aweme2.getSeriesId()) != null) {
                this.T.put(seriesId, Boolean.valueOf(z));
            }
        }
        if (Intrinsics.areEqual(this.w, "playlet_detail")) {
            C1696230u8I c1696230u8ILIZIZ = C1298800jnH.LIZIZ(this.V.getValue(), "series_detail_page");
            c1696230u8ILIZIZ.LJIIL();
            c1696230u8ILIZIZ.LIZ();
            super.Dl1(list, z, z2);
        } else if (Intrinsics.areEqual(this.w, "playlet") && list != null && list.size() > 0) {
            C1696230u8I c1696230u8ILIZIZ2 = C1298800jnH.LIZIZ(this.V.getValue(), "series_play_page");
            if (c1696230u8ILIZIZ2 != null) {
                c1696230u8ILIZIZ2.LJIIL();
                if (c1696230u8ILIZIZ2.LJJIJL > 0) {
                    c1696230u8ILIZIZ2.LIZ();
                }
            }
            super.Dl1(list, z, z2);
        }
        SeriesStructV2 value = this.W.getValue();
        if (value != null && C1694940u6D.LJIIIZ(value)) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3 && z) {
            kl1(null);
        }
        SeriesStructV2 value2 = this.W.getValue();
        if (value2 != null && C1694940u6D.LJIIIZ(value2) && z2) {
            ll1(null);
        }
        fm1(list);
    }

    public final void Yl1(Integer num, String str, String str2, String str3, String str4, HashMap map) {
        String str5;
        String string;
        String string2;
        String previousPage;
        String str6 = str3;
        String str7 = "";
        if (str6 == null) {
            str5 = "";
        } else {
            str5 = str6;
        }
        Zl1(str, false, num, str2, str5, str4, map);
        C1695620u7J c1695620u7J = C1695620u7J.LIZIZ;
        if (map != null) {
            string = FormatExtensionKtKt.getString(map, "charge_aid");
        } else {
            string = null;
        }
        Pair[] pairArr = new Pair[5];
        pairArr[0] = TuplesKt.to("error_msg", str2);
        if (num == null || (string2 = num.toString()) == null) {
            string2 = "";
        }
        pairArr[1] = TuplesKt.to("error_code", string2);
        if (str6 == null) {
            str6 = "";
        }
        pairArr[2] = TuplesKt.to("request_id", str6);
        pairArr[3] = TuplesKt.to("enter_from", this.w);
        FeedParam feedParam = this.x;
        if (feedParam != null && (previousPage = feedParam.getPreviousPage()) != null) {
            str7 = previousPage;
        }
        pairArr[4] = TuplesKt.to("previous_page", str7);
        c1695620u7J.LJIILLIIL(string, str, MapsKt__MapsKt.mutableMapOf(pairArr));
    }

    public final Observable am1(int i, int i2, int i3, long j, Integer num, String str) {
        long j2;
        String str2;
        long j3;
        int i4;
        String aid;
        String str3;
        String strLIZ;
        long j4;
        int i5;
        C1696280u8N c1696280u8NQl1 = Ql1();
        String strUl1 = Ul1();
        if (Intrinsics.areEqual(str, this.B)) {
            j2 = this.f11642J;
        } else {
            j2 = 0;
        }
        int i6 = this.K;
        if (Intrinsics.areEqual(str, this.B)) {
            str2 = this.M;
        } else {
            str2 = null;
        }
        CampaignAdExtra campaignAdExtra = this.T1;
        if (Intrinsics.areEqual(str, this.B)) {
            j3 = this.p1;
        } else {
            j3 = 0;
        }
        if (Intrinsics.areEqual(str, this.B)) {
            i4 = this.L;
        } else {
            i4 = 0;
        }
        FeedParam feedParam = this.x;
        if (feedParam != null) {
            aid = feedParam.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(str, this.B)) {
            str3 = this.N;
        } else {
            str3 = null;
        }
        String strLl1 = Ll1(str);
        List<PlayletSchemaKeyConfig> list = this.P;
        if (list != null) {
            strLIZ = C784830Ujm.LIZ(list, !Intrinsics.areEqual(str, this.B));
        } else {
            strLIZ = null;
        }
        if (Intrinsics.areEqual(str, this.B)) {
            j4 = this.z;
        } else {
            j4 = -1;
        }
        Long lValueOf = Long.valueOf(j4);
        if (lValueOf.longValue() <= 0) {
            lValueOf = null;
        }
        if (Intrinsics.areEqual(str, this.B)) {
            i5 = this.A;
        } else {
            i5 = -1;
        }
        Integer numValueOf = Integer.valueOf(i5);
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        return C1696280u8N.LIZJ(c1696280u8NQl1, str, j, i, i2, null, strUl1, 0, j2, i6, str2, i3, campaignAdExtra, j3, i4, 0, aid, num, str3, strLl1, strLIZ, lValueOf, numValueOf, Integer.valueOf(this.y), 16464);
    }

    public final void Zl1(String str, boolean z, Integer num, String str2, String str3, String str4, HashMap<String, Object> map) {
        String previousPage;
        Object obj;
        Object obj2;
        String str5;
        String string;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("enter_from", this.w);
        FeedParam feedParam = this.x;
        String str6 = "";
        if (feedParam == null || (previousPage = feedParam.getPreviousPage()) == null) {
            previousPage = "";
        }
        linkedHashMap.put("previous_page", previousPage);
        boolean zWl1 = Wl1(map);
        String str7 = ProfileManager.VERSION;
        if (!zWl1) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_from_pay_success_refresh", obj);
        if (map == null || !Intrinsics.areEqual(map.get("inner_first_refresh"), Boolean.TRUE)) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_first_refresh", obj2);
        if (z) {
            str5 = "success";
        } else {
            str5 = "fail";
        }
        linkedHashMap.put("status", str5);
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("series_id", str);
        linkedHashMap.put("log_id", str3);
        linkedHashMap.put("error_msg", str2);
        linkedHashMap.put("is_from_net_cache", str4);
        SeriesRequestRetryInterceptor.a.getClass();
        if (!SeriesRequestRetryInterceptor.b) {
            str7 = "0";
        }
        linkedHashMap.put("is_retry", str7);
        if (num != null && (string = num.toString()) != null) {
            str6 = string;
        }
        linkedHashMap.put("error_code", str6);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("series_view_model_refresh_request_status", linkedHashMap, "com.ss.android.ugc.aweme.playlet.pocket.SeriesViewModel", "com.ss.android.ugc.aweme.playlet.pocket.SeriesViewModel", "monitorRefreshRequestStatus", "(Ljava/lang/String;ZLjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;)V", "0");
    }
}
