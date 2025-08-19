package com.bytedance.locallife.live.goodsshelves.viewmodel;

import X.C02MG;
import X.C08HV;
import X.C1511280pJz;
import X.C1AJ2;
import X.C1GSS;
import X.C2321541FnJ;
import X.C2340031Gc2;
import X.C2340211GcK;
import X.C2341671Geg;
import X.C2341761Gep;
import X.C2341801Get;
import X.C2342221GfZ;
import X.C2342231Gfa;
import X.C2342261Gfd;
import X.C2342301Gfh;
import X.C2342471Gfy;
import X.C5829028y;
import android.net.Uri;
import android.view.View;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.paging.PagedList;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.live.dsl.shelf.LiveLocalLifeShelfDSLEngine;
import com.bytedance.locallife.live.goodsshelves.api.LiveGoodsShelvesApi;
import com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesCard;
import com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesResponse;
import com.bytedance.locallife.live.goodsshelves.bean.ServerTimeExtra;
import com.bytedance.locallife.live.goodsshelves.manager.ShelfDefaultTabManager;
import com.bytedance.locallife.live.goodsshelves.repository.GoodsShelvesRepository;
import com.bytedance.locallife.live.message.LiveLocalLifeMessage;
import com.bytedance.locallife.live.model.CollectCouponResponse;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS349S0000000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes48.dex */
public final class LiveGoodsShelvesViewModel extends ViewModel {
    public boolean A;
    public C2342221GfZ B;
    public boolean C;
    public final Lazy D;
    public String E;
    public final LiveLocalLifeShelfDSLEngine F;
    public final GoodsShelvesRepository G;
    public LiveData<PagedList<C2342471Gfy>> H;
    public final MutableLiveData<C2341761Gep> I;

    /* renamed from: J, reason: collision with root package name */
    public C2341801Get f8010J;
    public C1511280pJz K;
    public C2341671Geg L;
    public C2341671Geg M;
    public MutableLiveData<Boolean> N;

    /* renamed from: O, reason: collision with root package name */
    public final MutableLiveData<Integer> f8011O;
    public MutableLiveData<Boolean> P;
    public boolean Q;
    public boolean R;
    public int S;
    public boolean T;
    public boolean U;
    public final MutableLiveData<Boolean> V;
    public final String a;
    public MutableLiveData<LiveGoodsShelvesResponse> b;
    public MutableLiveData<C2342231Gfa> c;
    public MutableLiveData<Boolean> d;
    public MutableLiveData<Boolean> e;
    public MutableLiveData<Boolean> f;
    public MutableLiveData<C1511280pJz> g;
    public MutableLiveData<LiveLocalLifeMessage> h;
    public MutableLiveData<Boolean> i;
    public MutableLiveData<Boolean> j;
    public MutableLiveData<HashMap<String, Object>> k;
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public MutableLiveData<Map<String, Integer>> f8012m;
    public MutableLiveData<Map<String, String>> n;
    public MutableLiveData<WeakReference<RecyclerView>> o;
    public MutableLiveData<WeakReference<View>> p;
    public MutableLiveData<Set<String>> q;
    public long r;
    public long s;

    /* renamed from: t, reason: collision with root package name */
    public long f8013t;
    public final LiveGoodsShelvesApi u;
    public final List<Disposable> v;
    public final Lazy w;
    public Map<String, String> x;
    public boolean y;
    public String z;

    public final Set<C2321541FnJ> bl1() {
        return (Set) this.D.getValue();
    }

    public final List<String> dl1() {
        return (List) this.w.getValue();
    }

    public final void al1() {
        this.L = null;
        C2341671Geg c2341671Geg = this.M;
        if (c2341671Geg != null) {
            int i = c2341671Geg.LIZ;
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            this.G.LJFF(c2341671Geg.LIZIZ, c2341671Geg.LJI, c2341671Geg.LJII);
                        }
                    } else {
                        this.G.LJ(c2341671Geg.LJ, c2341671Geg.LJFF);
                    }
                } else {
                    this.G.LJII(c2341671Geg.LIZIZ, c2341671Geg.LIZLLL, c2341671Geg.LIZJ, true);
                }
            } else {
                this.G.LJI(true);
                this.G.LJI(false);
            }
        }
        this.M = null;
    }

    public final C2342471Gfy cl1() {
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
        return (C2342471Gfy) pagedListLLLLIL.get(iFindFirstVisibleItemPosition);
    }

    public final boolean el1(int i) {
        if (this.K.LIZ == i) {
            return true;
        }
        return false;
    }

    public final void il1(long j) {
        if (this.s <= 0 || j == 0) {
            this.s = j;
        }
    }

    public final boolean jl1(C1GSS c1gss) {
        LiveGoodsShelvesResponse value;
        if (!c1gss.LIZIZ()) {
            return false;
        }
        if (this.b.getValue() != null && ((value = this.b.getValue()) == null || value.hasCardData())) {
            return false;
        }
        return true;
    }

    public final void nl1(C2341671Geg c2341671Geg) {
        C2341671Geg c2341671Geg2 = this.M;
        if (c2341671Geg2 == null) {
            this.M = c2341671Geg;
            return;
        }
        int i = c2341671Geg2.LIZ;
        if (i != 2) {
            if (i != 3 && i != 4) {
                if (i != 5 || c2341671Geg.LIZ == 2) {
                    return;
                }
                this.M = c2341671Geg;
                return;
            }
            if (c2341671Geg.LIZ != 3) {
                return;
            }
            this.M = c2341671Geg;
            return;
        }
        this.M = c2341671Geg;
    }

    public final boolean Yk1(C2341671Geg newAction) {
        Intrinsics.checkNotNullParameter(newAction, "newAction");
        C2341671Geg c2341671Geg = this.L;
        if (c2341671Geg != null) {
            int i = c2341671Geg.LIZ;
            if (i == 2) {
                int i2 = newAction.LIZ;
                if (i2 != 2 && i2 != 3 && i2 != 4 && i2 != 5) {
                    return true;
                }
                nl1(newAction);
                return false;
            }
            if (i == 3) {
                int i3 = newAction.LIZ;
                if (i3 != 2) {
                    if (i3 != 3 && i3 != 4 && i3 != 5) {
                        return true;
                    }
                    nl1(newAction);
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
                    nl1(newAction);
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
                    nl1(newAction);
                    return false;
                }
                return false;
            }
        }
        return true;
    }

    public final void hl1(List<Integer> changedListPositionList) {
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
        this.f8012m = new MutableLiveData<>();
        this.n = new MutableLiveData<>();
        this.o = new MutableLiveData<>();
        this.p = new MutableLiveData<>();
        this.q = new MutableLiveData<>(new LinkedHashSet());
        LiveGoodsShelvesApi.LIZ.getClass();
        this.u = C2340211GcK.LIZ();
        this.v = new ArrayList();
        this.w = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(128));
        this.A = true;
        this.D = LazyKt__LazyJVMKt.lazy(AFLambdaS349S0000000_51.get$arr$(143));
        this.E = "2";
        this.F = new LiveLocalLifeShelfDSLEngine(this);
        this.G = new GoodsShelvesRepository(uniqueKey, this);
        this.I = new MutableLiveData<>();
        this.K = new C1511280pJz(ShelfDefaultTabManager.LIZIZ(), false);
        this.N = new MutableLiveData<>(bool);
        this.f8011O = new MutableLiveData<>(1);
        this.P = new MutableLiveData<>(bool);
        this.V = new MutableLiveData<>(bool);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0198 A[EDGE_INSN: B:135:0x0198->B:94:0x0198 BREAK  A[LOOP:0: B:30:0x0065->B:136:?], PHI: r13
      0x0198: PHI (r13v1 java.lang.Object) = (r13v0 java.lang.Object), (r13v9 java.lang.Object), (r13v9 java.lang.Object), (r13v9 java.lang.Object) binds: [B:92:0x0194, B:28:0x005f, B:135:0x0198, B:34:0x007a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Zk1(X.C1GSS r25) {
        /*
            Method dump skipped, instructions count: 634
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel.Zk1(X.1GSS):void");
    }

    public final void gl1(Map<String, Object> map, Map<String, Object> map2) {
        Integer numValueOf;
        Integer numValueOf2;
        Object obj = map.get("status_code");
        Map<String, Object> mapLIZLLL = null;
        if (obj != null) {
            numValueOf = Integer.valueOf(C08HV.LIZ(obj));
        } else {
            numValueOf = null;
        }
        Object obj2 = map.get("result_code");
        if (obj2 != null) {
            numValueOf2 = Integer.valueOf(C08HV.LIZ(obj2));
        } else {
            numValueOf2 = null;
        }
        if (numValueOf != null && numValueOf.intValue() == 0 && numValueOf2 != null && numValueOf2.intValue() == 1) {
            HashMap map3 = new HashMap();
            HashMap map4 = new HashMap();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("collect_coupon_response", map);
            linkedHashMap.put("common_track_params", C2340031Gc2.LIZ(this.a));
            linkedHashMap.put("business_scene", "local_life_live_toolbar");
            Map<String, Object> mapLIZLLL2 = C02MG.LIZLLL(map, "collect_pop_window");
            if (mapLIZLLL2 != null) {
                mapLIZLLL = C02MG.LIZLLL(mapLIZLLL2, "window_control");
            }
            String strLJFF = C02MG.LJFF(mapLIZLLL, "schema");
            try {
                strLJFF = Uri.parse(strLJFF).buildUpon().appendQueryParameter("pad_use_phone_size", ProfileManager.VERSION).appendQueryParameter("height_percent", "100").appendQueryParameter("width_percent", "100").toString();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.l.goo1.vie1.liv242", "gcol1cou1scv2", "java/lang/Exception", ProfileManager.VERSION);
            }
            String strLIZLLL = C2342301Gfh.LIZLLL();
            if (strLJFF != null && strLJFF.length() != 0) {
                strLIZLLL = strLJFF;
            }
            if (strLIZLLL != null && strLIZLLL.length() != 0) {
                try {
                    String queryParameter = Uri.parse(strLIZLLL).getQueryParameter("live_life_strict_mode");
                    if (queryParameter != null) {
                        if (Integer.parseInt(queryParameter) == 1) {
                            strLIZLLL = StringsKt__StringsJVMKt.replace$default(strLIZLLL, "collect_coupon_toast", "collect_coupon_toast_air", false, 4, (Object) null);
                        }
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.lo.l.goo1.vie1.liv242", "getLynxStrictModeEnable", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            map4.put("url", strLIZLLL);
            map4.put("payload", linkedHashMap);
            map3.put("data", map4);
            map2.put("lynxData", map3);
        }
    }

    public final void fl1(String str, CollectCouponResponse collectCouponResponse, Gson gson) {
        Integer statusCode = collectCouponResponse.getStatusCode();
        if (statusCode != null && statusCode.intValue() == 0) {
            Integer resultCode = collectCouponResponse.getResultCode();
            if (resultCode != null && resultCode.intValue() == 1) {
                try {
                    Object objFromJson = GsonProtectorUtils.fromJson(gson, str, new TypeToken<HashMap<String, Object>>() { // from class: X.01ly
                    }.getType());
                    if (objFromJson != null) {
                        HashMap<String, Object> map = new HashMap<>();
                        HashMap map2 = new HashMap();
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put("collect_coupon_response", objFromJson);
                        linkedHashMap.put("common_track_params", C2340031Gc2.LIZ(this.a));
                        linkedHashMap.put("business_scene", "local_life_live_toolbar");
                        map2.put("url", C2342301Gfh.LIZLLL());
                        map2.put("payload", linkedHashMap);
                        map.put("data", map2);
                        collectCouponResponse.setLynxData(map);
                        return;
                    }
                    return;
                } catch (JsonSyntaxException e) {
                    CatcherTrace.reportThrowable(e, "c.b.lo.l.goo1.vie1.liv242", "macol1resv1", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                    return;
                }
            }
            Integer resultCode2 = collectCouponResponse.getResultCode();
            if (resultCode2 != null && resultCode2.intValue() == 6) {
                collectCouponResponse.setNoMoreRequest(Boolean.TRUE);
            }
        }
    }

    public final void ol1(String responseString, LiveGoodsShelvesResponse liveGoodsShelvesResponse, C1GSS couponMigrationInfo, int i, int i2) {
        List<LiveGoodsShelvesCard> card_list;
        Intrinsics.checkNotNullParameter(responseString, "responseString");
        Intrinsics.checkNotNullParameter(couponMigrationInfo, "couponMigrationInfo");
        if (C5829028y.LIZ() == 1 && liveGoodsShelvesResponse != null && (card_list = liveGoodsShelvesResponse.getCard_list()) != null && !card_list.isEmpty() && liveGoodsShelvesResponse != null) {
            C2342231Gfa c2342231Gfa = new C2342231Gfa(responseString, couponMigrationInfo, i, i2, this.F, liveGoodsShelvesResponse, this.a, this.K.LIZ);
            C2342221GfZ c2342221GfZ = this.B;
            if (c2342221GfZ != null) {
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
                c2342221GfZ.LIZLLL(c2342231Gfa, true, str, str2, str3, str4);
            }
            this.c.postValue(c2342231Gfa);
        }
    }

    public static void kl1(int i, String errorMessage, long j, boolean z, C1GSS couponMigrationInfo, String time, String str, String str2) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        Intrinsics.checkNotNullParameter(couponMigrationInfo, "couponMigrationInfo");
        Intrinsics.checkNotNullParameter(time, "time");
        C2342261Gfd.LIZLLL(j, "fail", i, errorMessage, z, couponMigrationInfo.LIZ, "live_shelf", time, null, str, str2, null, 2304);
    }

    public static void ml1(int i, long j, boolean z, C1GSS couponMigrationInfo, String time, ServerTimeExtra serverTimeExtra, String str, String str2, Map map) {
        Intrinsics.checkNotNullParameter(couponMigrationInfo, "couponMigrationInfo");
        Intrinsics.checkNotNullParameter(time, "time");
        C2342261Gfd.LIZLLL(j, "success", i, null, z, couponMigrationInfo.LIZ, "live_shelf", time, serverTimeExtra, str, str2, map, 8);
    }
}
