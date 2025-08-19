package com.ss.android.ugc.aweme.live.goodsshelves.viewmodel;

import X.C1293920jfP;
import X.C1511290pK0;
import X.C1528680pm3;
import X.C1AJ2;
import X.C1GS9;
import X.C2238841CdD;
import X.C2244891Cmy;
import X.C2321491FnE;
import X.C2340041Gc3;
import X.C2341741Gen;
import X.C2341811Geu;
import X.C2341891Gf2;
import X.C2342241Gfb;
import X.C2342251Gfc;
import X.C2342271Gfe;
import X.C2342311Gfi;
import X.C2342481Gfz;
import X.C3289019g;
import X.C513001sT;
import Y.AConsumerS135S0100000_48;
import Y.AFunctionS482S0100000_51;
import android.net.Uri;
import android.view.View;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.paging.PagedList;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.live.dsl.shelf.LiveLocalLifeShelfDSLEngine;
import com.ss.android.ugc.aweme.live.experiment.LiveLocalLifePreloadOrderPageExperiment;
import com.ss.android.ugc.aweme.live.goodsshelves.api.LiveGoodsShelvesApi;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesCard;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesResponse;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.ServerTimeExtra;
import com.ss.android.ugc.aweme.live.goodsshelves.manager.ShelfDefaultTabManager;
import com.ss.android.ugc.aweme.live.goodsshelves.repository.GoodsShelvesRepository;
import com.ss.android.ugc.aweme.live.message.LiveLocalLifeMessage;
import com.ss.android.ugc.aweme.live.model.CollectCouponResponse;
import io.reactivex.Maybe;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.AFLambdaS411S0000000_51;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes48.dex */
public final class LiveGoodsShelvesViewModel extends ViewModel {
    public boolean A;
    public C2342251Gfc B;
    public boolean C;
    public final Lazy D;
    public String E;
    public final LiveLocalLifeShelfDSLEngine F;
    public final GoodsShelvesRepository G;
    public LiveData<PagedList<C2342481Gfz>> H;
    public final MutableLiveData<C2341741Gen> I;

    /* renamed from: J, reason: collision with root package name */
    public C2341811Geu f11049J;
    public C1511290pK0 K;
    public C2341891Gf2 L;
    public C2341891Gf2 M;
    public MutableLiveData<Boolean> N;

    /* renamed from: O, reason: collision with root package name */
    public final MutableLiveData<Integer> f11050O;
    public MutableLiveData<Boolean> P;
    public boolean Q;
    public boolean R;
    public int S;
    public boolean T;
    public boolean U;
    public final MutableLiveData<Boolean> V;
    public final String a;
    public MutableLiveData<LiveGoodsShelvesResponse> b;
    public MutableLiveData<C2342241Gfb> c;
    public MutableLiveData<Boolean> d;
    public MutableLiveData<Boolean> e;
    public MutableLiveData<Boolean> f;
    public MutableLiveData<C1511290pK0> g;
    public MutableLiveData<LiveLocalLifeMessage> h;
    public MutableLiveData<Boolean> i;
    public MutableLiveData<Boolean> j;
    public MutableLiveData<HashMap<String, Object>> k;
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public MutableLiveData<Map<String, Integer>> f11051m;
    public MutableLiveData<Map<String, String>> n;
    public MutableLiveData<WeakReference<RecyclerView>> o;
    public MutableLiveData<WeakReference<View>> p;
    public MutableLiveData<Set<String>> q;
    public long r;
    public long s;

    /* renamed from: t, reason: collision with root package name */
    public long f11052t;
    public final LiveGoodsShelvesApi u;
    public final List<Disposable> v;
    public final Lazy w;
    public Map<String, String> x;
    public boolean y;
    public String z;

    public final Set<C2321491FnE> bl1() {
        return (Set) this.D.getValue();
    }

    public final List<String> fl1() {
        return (List) this.w.getValue();
    }

    public final void al1() {
        this.L = null;
        C2341891Gf2 c2341891Gf2 = this.M;
        if (c2341891Gf2 != null) {
            int i = c2341891Gf2.LIZ;
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            this.G.LJI(c2341891Gf2.LIZIZ, c2341891Gf2.LJI, c2341891Gf2.LJII);
                        }
                    } else {
                        this.G.LJFF(c2341891Gf2.LJ, c2341891Gf2.LJFF);
                    }
                } else {
                    this.G.LJIIIIZZ(c2341891Gf2.LIZIZ, c2341891Gf2.LIZLLL, c2341891Gf2.LIZJ, true);
                }
            } else {
                this.G.LJII(true);
                this.G.LJII(false);
            }
        }
        this.M = null;
    }

    public final C2342481Gfz dl1() {
        RecyclerView.LayoutManager layoutManager;
        LinearLayoutManager linearLayoutManager;
        int iFindFirstVisibleItemPosition;
        RecyclerView.Adapter adapter;
        C1AJ2 c1aj2;
        PagedList pagedListLLLLIL;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        WeakReference<RecyclerView> value = this.o.getValue();
        if (value != null && (recyclerView2 = value.get()) != null) {
            layoutManager = recyclerView2.getLayoutManager();
        } else {
            layoutManager = null;
        }
        if (layoutManager instanceof LinearLayoutManager) {
            linearLayoutManager = (LinearLayoutManager) layoutManager;
        } else {
            linearLayoutManager = null;
        }
        if (linearLayoutManager != null) {
            iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        } else {
            iFindFirstVisibleItemPosition = 0;
        }
        WeakReference<RecyclerView> value2 = this.o.getValue();
        if (value2 != null && (recyclerView = value2.get()) != null) {
            adapter = recyclerView.getAdapter();
        } else {
            adapter = null;
        }
        if (!(adapter instanceof C1AJ2) || (c1aj2 = (C1AJ2) adapter) == null || (pagedListLLLLIL = c1aj2.LLLLIL()) == null || iFindFirstVisibleItemPosition < 0 || iFindFirstVisibleItemPosition >= pagedListLLLLIL.size()) {
            return null;
        }
        return (C2342481Gfz) pagedListLLLLIL.get(iFindFirstVisibleItemPosition);
    }

    public final void kl1() {
        List<LiveGoodsShelvesCard> card_list;
        List<LiveGoodsShelvesCard> card_list2;
        LiveGoodsShelvesResponse value = this.b.getValue();
        if (value != null && (card_list = value.getCard_list()) != null && !card_list.isEmpty()) {
            LiveGoodsShelvesResponse value2 = this.b.getValue();
            if (value2 != null) {
                card_list2 = value2.getCard_list();
            } else {
                card_list2 = null;
            }
            Disposable disposableSubscribe = Observable.just(card_list2).subscribeOn(Schedulers.io()).flatMap(new AFunctionS482S0100000_51((Function1) AFLambdaS365S0000000_12.get$arr$(475), 17)).filter(new C2244891Cmy(AFLambdaS411S0000000_51.get$arr$(92))).map(new AFunctionS482S0100000_51((Function1) new ALambdaS935S0100000_51(this, 225), 17)).toList().filter(new C2244891Cmy((LiveGoodsShelvesViewModel$preloadMiniApp$4) new Function1<List<String>, Boolean>() { // from class: com.ss.android.ugc.aweme.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel$preloadMiniApp$4
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(List<String> list) {
                    List<String> it = list;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.valueOf(!it.isEmpty());
                }
            })).subscribe(new AConsumerS135S0100000_48(this, 47));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            ((ArrayList) this.v).add(disposableSubscribe);
        }
    }

    public final void ll1() {
        List<LiveGoodsShelvesCard> card_list;
        Lazy lazy = LiveLocalLifePreloadOrderPageExperiment.LIZ;
        if (((Number) lazy.getValue()).intValue() > 0) {
            LiveGoodsShelvesResponse value = this.b.getValue();
            List<LiveGoodsShelvesCard> card_list2 = null;
            if (value != null && (card_list = value.getCard_list()) != null && !card_list.isEmpty()) {
                LiveGoodsShelvesResponse value2 = this.b.getValue();
                if (value2 != null) {
                    card_list2 = value2.getCard_list();
                }
                Maybe maybeFilter = Observable.just(card_list2).subscribeOn(Schedulers.io()).flatMap(new AFunctionS482S0100000_51((Function1) AFLambdaS365S0000000_12.get$arr$(476), 17)).filter(new C2244891Cmy(AFLambdaS411S0000000_51.get$arr$(93))).map(new AFunctionS482S0100000_51((Function1) AFLambdaS411S0000000_51.get$arr$(94), 17)).toList().filter(new C2244891Cmy((LiveGoodsShelvesViewModel$preloadOrderPage$4) new Function1<List<String>, Boolean>() { // from class: com.ss.android.ugc.aweme.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel$preloadOrderPage$4
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Boolean invoke(List<String> list) {
                        List<String> it = list;
                        Intrinsics.checkNotNullParameter(it, "it");
                        return Boolean.valueOf(!it.isEmpty());
                    }
                }));
                if (((Number) lazy.getValue()).intValue() == 2) {
                    maybeFilter.LJII(TimeUnit.SECONDS);
                }
                Disposable disposableSubscribe = maybeFilter.subscribe(new AConsumerS135S0100000_48(new Function1<List<String>, Unit>() { // from class: com.ss.android.ugc.aweme.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel$preloadOrderPage$6
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(List<String> list) {
                        List<String> list2 = list;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        Intrinsics.checkNotNull(list2);
                        for (String str : list2) {
                            Uri uri = Uri.parse(str);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(uri.getQueryParameter("channel"));
                            sb.append('-');
                            sb.append(uri.getQueryParameter("bundle"));
                            String strRelease = StringBuilderCache.release(sb);
                            if (!linkedHashMap.containsKey(strRelease)) {
                                linkedHashMap.put(strRelease, str);
                                Intrinsics.checkNotNull(str);
                                C1528680pm3.LIZLLL(str);
                            }
                        }
                        return Unit.INSTANCE;
                    }
                }, 48));
                Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                ((ArrayList) this.v).add(disposableSubscribe);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x028c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void cl1() {
        /*
            Method dump skipped, instructions count: 659
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel.cl1():void");
    }

    public final boolean gl1(int i) {
        if (this.K.LIZ == i) {
            return true;
        }
        return false;
    }

    public final void ml1(long j) {
        if (this.s <= 0 || j == 0) {
            this.s = j;
        }
    }

    public final boolean nl1(C1GS9 c1gs9) {
        LiveGoodsShelvesResponse value;
        if (!c1gs9.LIZIZ()) {
            return false;
        }
        if (this.b.getValue() != null && ((value = this.b.getValue()) == null || value.hasCardData())) {
            return false;
        }
        return true;
    }

    public final void rl1(C2341891Gf2 c2341891Gf2) {
        C2341891Gf2 c2341891Gf22 = this.M;
        if (c2341891Gf22 == null) {
            this.M = c2341891Gf2;
            return;
        }
        int i = c2341891Gf22.LIZ;
        if (i != 2) {
            if (i != 3 && i != 4) {
                if (i != 5 || c2341891Gf2.LIZ == 2) {
                    return;
                }
                this.M = c2341891Gf2;
                return;
            }
            if (c2341891Gf2.LIZ != 3) {
                return;
            }
            this.M = c2341891Gf2;
            return;
        }
        this.M = c2341891Gf2;
    }

    public final boolean Yk1(C2341891Gf2 newAction) {
        Intrinsics.checkNotNullParameter(newAction, "newAction");
        C2341891Gf2 c2341891Gf2 = this.L;
        if (c2341891Gf2 != null) {
            int i = c2341891Gf2.LIZ;
            if (i == 2) {
                int i2 = newAction.LIZ;
                if (i2 != 2 && i2 != 3 && i2 != 4 && i2 != 5) {
                    return true;
                }
                rl1(newAction);
                return false;
            }
            if (i == 3) {
                int i3 = newAction.LIZ;
                if (i3 != 2) {
                    if (i3 != 3 && i3 != 4 && i3 != 5) {
                        return true;
                    }
                    rl1(newAction);
                    return false;
                }
                return false;
            }
            if (i == 4) {
                int i4 = newAction.LIZ;
                if (i4 != 2) {
                    if (i4 != 3 && i4 != 4 && i4 != 5) {
                        return true;
                    }
                    rl1(newAction);
                    return false;
                }
                return false;
            }
            if (i == 5) {
                int i5 = newAction.LIZ;
                if (i5 != 2) {
                    if (i5 != 3 && i5 != 4 && i5 != 5) {
                        return true;
                    }
                    rl1(newAction);
                    return false;
                }
                return false;
            }
        }
        return true;
    }

    public final void jl1(List<Integer> changedListPositionList) {
        WeakReference<RecyclerView> value;
        RecyclerView recyclerView;
        RecyclerView.Adapter adapter;
        WeakReference<RecyclerView> value2;
        RecyclerView recyclerView2;
        RecyclerView.Adapter adapter2;
        Intrinsics.checkNotNullParameter(changedListPositionList, "changedListPositionList");
        Iterator<Integer> it = changedListPositionList.iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            if (iIntValue >= 0 && (value = this.o.getValue()) != null && (recyclerView = value.get()) != null && (adapter = recyclerView.getAdapter()) != null && iIntValue < adapter.getItemCount() && (value2 = this.o.getValue()) != null && (recyclerView2 = value2.get()) != null && (adapter2 = recyclerView2.getAdapter()) != null) {
                adapter2.notifyItemChanged(iIntValue);
            }
        }
    }

    public LiveGoodsShelvesViewModel(String uniqueKey) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        this.a = uniqueKey;
        this.b = new MutableLiveData<>();
        this.c = new MutableLiveData<>();
        Boolean bool = Boolean.FALSE;
        this.d = new MutableLiveData<>(bool);
        this.e = new MutableLiveData<>(bool);
        this.f = new MutableLiveData<>(bool);
        this.g = new MutableLiveData<>();
        this.h = new MutableLiveData<>();
        this.i = new MutableLiveData<>(bool);
        this.j = new MutableLiveData<>(bool);
        this.k = new MutableLiveData<>();
        this.l = 3002;
        this.f11051m = new MutableLiveData<>();
        this.n = new MutableLiveData<>();
        this.o = new MutableLiveData<>();
        this.p = new MutableLiveData<>();
        this.q = new MutableLiveData<>(new LinkedHashSet());
        LiveGoodsShelvesApi.LIZ.getClass();
        this.u = C1293920jfP.LIZ();
        this.v = new ArrayList();
        this.w = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(653));
        this.A = true;
        this.D = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(374));
        this.E = "2";
        this.F = new LiveLocalLifeShelfDSLEngine(this);
        this.G = new GoodsShelvesRepository(uniqueKey, this);
        this.I = new MutableLiveData<>();
        this.K = new C1511290pK0(ShelfDefaultTabManager.LIZIZ(), false);
        this.N = new MutableLiveData<>(bool);
        this.f11050O = new MutableLiveData<>(1);
        this.P = new MutableLiveData<>(bool);
        this.V = new MutableLiveData<>(bool);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0196 A[EDGE_INSN: B:132:0x0196->B:92:0x0196 BREAK  A[LOOP:0: B:28:0x0063->B:134:?], PHI: r13
      0x0196: PHI (r13v1 java.lang.Object) = (r13v0 java.lang.Object), (r13v9 java.lang.Object), (r13v9 java.lang.Object), (r13v9 java.lang.Object) binds: [B:90:0x0192, B:26:0x005d, B:132:0x0196, B:32:0x0078] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Zk1(X.C1GS9 r25) {
        /*
            Method dump skipped, instructions count: 629
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel.Zk1(X.1GS9):void");
    }

    public final void il1(Map<String, Object> map, Map<String, Object> map2) {
        Integer numValueOf;
        Integer numValueOf2;
        Object obj = map.get("status_code");
        Map<String, Object> mapLIZLLL = null;
        if (obj != null) {
            numValueOf = Integer.valueOf(C2238841CdD.LIZIZ(obj));
        } else {
            numValueOf = null;
        }
        Object obj2 = map.get("result_code");
        if (obj2 != null) {
            numValueOf2 = Integer.valueOf(C2238841CdD.LIZIZ(obj2));
        } else {
            numValueOf2 = null;
        }
        if (numValueOf != null && numValueOf.intValue() == 0 && numValueOf2 != null && numValueOf2.intValue() == 1) {
            HashMap map3 = new HashMap();
            HashMap map4 = new HashMap();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("collect_coupon_response", map);
            linkedHashMap.put("common_track_params", C2340041Gc3.LIZ(this.a));
            linkedHashMap.put("business_scene", "local_life_live_toolbar");
            Map<String, Object> mapLIZLLL2 = C513001sT.LIZLLL(map, "collect_pop_window");
            if (mapLIZLLL2 != null) {
                mapLIZLLL = C513001sT.LIZLLL(mapLIZLLL2, "window_control");
            }
            String strLJFF = C513001sT.LJFF(mapLIZLLL, "schema");
            try {
                strLJFF = Uri.parse(strLJFF).buildUpon().appendQueryParameter("pad_use_phone_size", ProfileManager.VERSION).appendQueryParameter("height_percent", "100").appendQueryParameter("width_percent", "100").toString();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.goo1.vie1.liv242", "gcol1cou1scv2", "java/lang/Exception", ProfileManager.VERSION);
            }
            String strLJFF2 = C2342311Gfi.LJFF();
            if (strLJFF != null && strLJFF.length() != 0) {
                strLJFF2 = strLJFF;
            }
            if (strLJFF2 != null && strLJFF2.length() != 0) {
                try {
                    String queryParameter = Uri.parse(strLJFF2).getQueryParameter("live_life_strict_mode");
                    if (queryParameter != null) {
                        if (Integer.parseInt(queryParameter) == 1) {
                            strLJFF2 = StringsKt__StringsJVMKt.replace$default(strLJFF2, "collect_coupon_toast", "collect_coupon_toast_air", false, 4, (Object) null);
                        }
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.l.goo1.vie1.liv242", "getLynxStrictModeEnable", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            map4.put("url", strLJFF2);
            map4.put("payload", linkedHashMap);
            map3.put("data", map4);
            map2.put("lynxData", map3);
        }
    }

    public final void hl1(String str, CollectCouponResponse collectCouponResponse, Gson gson) {
        Integer statusCode = collectCouponResponse.getStatusCode();
        if (statusCode != null && statusCode.intValue() == 0) {
            Integer resultCode = collectCouponResponse.getResultCode();
            if (resultCode != null && resultCode.intValue() == 1) {
                try {
                    Object objFromJson = GsonProtectorUtils.fromJson(gson, str, new TypeToken<HashMap<String, Object>>() { // from class: X.01o3
                    }.getType());
                    if (objFromJson != null) {
                        HashMap<String, Object> map = new HashMap<>();
                        HashMap map2 = new HashMap();
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put("collect_coupon_response", objFromJson);
                        linkedHashMap.put("common_track_params", C2340041Gc3.LIZ(this.a));
                        linkedHashMap.put("business_scene", "local_life_live_toolbar");
                        map2.put("url", C2342311Gfi.LJFF());
                        map2.put("payload", linkedHashMap);
                        map.put("data", map2);
                        collectCouponResponse.setLynxData(map);
                        return;
                    }
                    return;
                } catch (JsonSyntaxException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.goo1.vie1.liv242", "macol1resv1", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                    return;
                }
            }
            Integer resultCode2 = collectCouponResponse.getResultCode();
            if (resultCode2 != null && resultCode2.intValue() == 6) {
                collectCouponResponse.setNoMoreRequest(Boolean.TRUE);
            }
        }
    }

    public final void sl1(String responseString, LiveGoodsShelvesResponse liveGoodsShelvesResponse, C1GS9 couponMigrationInfo, int i, int i2) {
        List<LiveGoodsShelvesCard> card_list;
        Intrinsics.checkNotNullParameter(responseString, "responseString");
        Intrinsics.checkNotNullParameter(couponMigrationInfo, "couponMigrationInfo");
        if (C3289019g.LIZ() == 1 && liveGoodsShelvesResponse != null && (card_list = liveGoodsShelvesResponse.getCard_list()) != null && !card_list.isEmpty() && liveGoodsShelvesResponse != null) {
            C2342241Gfb c2342241Gfb = new C2342241Gfb(responseString, couponMigrationInfo, i, i2, this.F, liveGoodsShelvesResponse, this.a, this.K.LIZ);
            C2342251Gfc c2342251Gfc = this.B;
            if (c2342251Gfc != null) {
                String str = this.z;
                String str2 = this.E;
                String str3 = couponMigrationInfo.LIZ;
                if (str3 == null) {
                    str3 = "icon";
                }
                String str4 = couponMigrationInfo.LIZLLL;
                if (str4 == null) {
                    str4 = "life_icon_click";
                }
                c2342251Gfc.LIZLLL(c2342241Gfb, true, str, str2, str3, str4);
            }
            this.c.postValue(c2342241Gfb);
        }
    }

    public static void ol1(int i, String errorMessage, long j, boolean z, C1GS9 couponMigrationInfo, String time, String str, String str2) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        Intrinsics.checkNotNullParameter(couponMigrationInfo, "couponMigrationInfo");
        Intrinsics.checkNotNullParameter(time, "time");
        C2342271Gfe.LIZLLL(j, "fail", i, errorMessage, z, couponMigrationInfo.LIZ, "live_shelf", time, null, str, str2, null, 2304);
    }

    public static void ql1(int i, long j, boolean z, C1GS9 couponMigrationInfo, String time, ServerTimeExtra serverTimeExtra, String str, String str2, Map map) {
        Intrinsics.checkNotNullParameter(couponMigrationInfo, "couponMigrationInfo");
        Intrinsics.checkNotNullParameter(time, "time");
        C2342271Gfe.LIZLLL(j, "success", i, null, z, couponMigrationInfo.LIZ, "live_shelf", time, serverTimeExtra, str, str2, map, 8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0190  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void el1(java.lang.String r25, java.lang.String r26, java.lang.String r27, java.lang.String r28, final boolean r29, int r30, final X.C1GS9 r31, final int r32, java.util.Map<java.lang.String, java.lang.String> r33, boolean r34) {
        /*
            Method dump skipped, instructions count: 615
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel.el1(java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, int, X.1GS9, int, java.util.Map, boolean):void");
    }
}
