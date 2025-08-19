package com.bytedance.android.shopping.store.aggregate.viewmodel;

import X.C0NR5;
import X.C0NS0;
import X.C0NST;
import X.C598390NSg;
import X.C598460NSn;
import X.C602430NdG;
import X.C605700NiX;
import android.view.View;
import com.bytedance.android.ec.core.arch.viewmodel.BaseViewModel;
import com.bytedance.android.ec.core.async.DisposableScope;
import com.bytedance.android.ec.core.data.Action;
import com.bytedance.android.ec.core.event.EventActionImpl;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.store.common.param.StoreV2RequestParam;
import com.bytedance.android.ec.store.product.holder.LayoutTypes;
import com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO;
import com.bytedance.android.ec.store.repository.vo.StoreV2ProductListResponseVO;
import com.bytedance.android.ec.store.shopping.paging.LoadStatus;
import com.bytedance.android.shopping.store.aggregate.ShopAggregateParam;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ShopAggregatePageProductViewModel extends BaseViewModel {
    public C598390NSg a;
    public ShopAggregateParam b;
    public final StoreV2RequestParam c;
    public StoreV2ProductListResponseVO d;
    public final QLiveData<LoadStatus> e;
    public final C602430NdG<List<C598460NSn>> f;
    public final C602430NdG<List<C0NR5>> g;
    public final C602430NdG<String> h;
    public final HashSet<String> i;
    public final HashSet<String> j;
    public Function1<? super Integer, Unit> k;
    public final C602430NdG<C0NS0> l;

    /* renamed from: m, reason: collision with root package name */
    public WeakReference<View> f7218m;
    public boolean n;
    public boolean o;
    public String p;
    public final C605700NiX q;
    public final C602430NdG<LayoutTypes> r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f7219t;
    public final C602430NdG<Integer> u;
    public final Lazy v;
    public final C602430NdG<Action<Unit>> w;

    public final ShopAggregateParam Zk1() {
        ShopAggregateParam shopAggregateParam = this.b;
        if (shopAggregateParam != null) {
            return shopAggregateParam;
        }
        Intrinsics.throwUninitializedPropertyAccessException("storeParam");
        return null;
    }

    public final Map<String, Object> Yk1() {
        Pair[] pairArr = new Pair[4];
        String shopId = Zk1().getShopId();
        if (shopId == null) {
            shopId = "";
        }
        pairArr[0] = TuplesKt.to("shop_id", shopId);
        pairArr[1] = TuplesKt.to("category", "umeng");
        pairArr[2] = TuplesKt.to("room_id", Zk1().getRoomId());
        pairArr[3] = TuplesKt.to("anchor_id", Zk1().getAnchorId());
        return MapsKt__MapsKt.mutableMapOf(pairArr);
    }

    public final void refresh() {
        C598390NSg c598390NSg = null;
        this.w.setValue(new Action<>(null));
        C598390NSg c598390NSg2 = this.a;
        if (c598390NSg2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataSourceFactory");
        } else {
            c598390NSg = c598390NSg2;
        }
        c598390NSg.getClass();
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("StoreAggregatePageProductListDataSource");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("invalidate:");
        sb.append(c598390NSg.hashCode());
        eCLoggerTag.d(StringBuilderCache.release(sb));
        c598390NSg.LJIIIIZZ.clearDisposable();
        C0NST<StoreV2ProductItemVO> value = c598390NSg.LJIIJ.getValue();
        if (value != null) {
            value.LJFF();
        }
        this.i.clear();
        this.c.setHasMore(true);
        this.c.setPageParam(this.p);
        this.c.setCursor(0L);
        this.c.setTabVisitHis("");
    }

    public ShopAggregatePageProductViewModel() {
        super(new DisposableScope(), new EventActionImpl(null, 1, null));
        this.c = new StoreV2RequestParam();
        this.e = new QLiveData<>();
        this.f = new C602430NdG<>(7, false);
        this.g = new C602430NdG<>(7, false);
        this.h = new C602430NdG<>(7, false);
        Intrinsics.checkNotNullExpressionValue(UUID.randomUUID().toString(), "toString(...)");
        this.i = new HashSet<>();
        this.j = new HashSet<>();
        this.l = new C602430NdG<>(7, false);
        this.q = new C605700NiX();
        C602430NdG<LayoutTypes> c602430NdG = new C602430NdG<>(7, false);
        c602430NdG.setValue(LayoutTypes.RECYCLER_VIEW_ITEM_DOUBLE);
        this.r = c602430NdG;
        C602430NdG<Integer> c602430NdG2 = new C602430NdG<>(7, false);
        c602430NdG2.setValue(0);
        this.u = c602430NdG2;
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 356));
        new C602430NdG(7, false);
        this.w = new C602430NdG<>(7, false);
        new LinkedHashMap();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void al1(com.bytedance.android.shopping.store.aggregate.ShopAggregateParam r14, java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 656
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.store.aggregate.viewmodel.ShopAggregatePageProductViewModel.al1(com.bytedance.android.shopping.store.aggregate.ShopAggregateParam, java.lang.String):void");
    }
}
