package com.bytedance.android.shopping.orderlist.list.cache;

import X.C0E0O;
import X.C362870E4k;
import X.HandlerC361130Dz2;
import android.content.Context;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.opt.ab.BusinessSample;
import com.bytedance.android.ec.core.order.OrderCacheConfig;
import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.ec.sdk.helper.ECUserService;
import com.bytedance.android.shopping.orderlist.common.utils.OrderCommonThreadUtils;
import com.bytedance.android.shopping.orderlist.list.starter.OrderListParams;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS532S0200000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes53.dex */
public final class OrderCacheManager {
    public final Context LIZ;
    public final OrderListParams LIZIZ;
    public final OrderCacheConfig LIZJ = ECSettingKeys.getEC_ORDER_LIST_CACHE_CONFIG();
    public String LIZLLL = "";
    public List<SingleOrderListCache> LJ = new ArrayList();
    public Map<OrderListCacheKey, SingleOrderListCache> LJFF = MapsKt__MapsKt.emptyMap();
    public final Type LJI = new TypeToken<List<? extends SingleOrderListCache>>() { // from class: X.0E1b
    }.getType();
    public final AtomicBoolean LJII = new AtomicBoolean(false);
    public final String LJIIIIZZ = ECUserService.INSTANCE.getCurrentUserId();

    public final void LIZJ() {
        List<SingleOrderListCache> list = this.LJ;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10)), 16));
        for (Object obj : list) {
            linkedHashMap.put(((SingleOrderListCache) obj).getCacheKey(), obj);
        }
        this.LJFF = linkedHashMap;
        Context context = this.LIZ;
        if (context != null) {
            String json = GsonProtectorUtils.toJson(GsonUtil.LIZ(), this.LJ, this.LJI);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            C362870E4k.LIZIZ(context, "IESECOrderListCacheKey", json);
        }
    }

    public final void LIZIZ(C0E0O c0e0o) {
        if (!BusinessSample.LJIILL()) {
            return;
        }
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.LIZLLL = string;
        HandlerC361130Dz2 handlerC361130Dz2 = OrderCommonThreadUtils.LIZ;
        OrderCommonThreadUtils.LIZIZ(new ALambdaS532S0200000_7(this, c0e0o, 159));
    }

    public final SingleOrderListCache LIZ(OrderListCacheKey cacheKey) {
        Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
        if (!BusinessSample.LJIILL()) {
            return null;
        }
        SingleOrderListCache singleOrderListCache = this.LJFF.get(cacheKey);
        if (singleOrderListCache != null && singleOrderListCache.isValid() && !singleOrderListCache.isExpired()) {
            return this.LJFF.get(cacheKey);
        }
        List<SingleOrderListCache> list = this.LJ;
        TypeIntrinsics.asMutableCollection(list).remove(this.LJFF.get(cacheKey));
        HandlerC361130Dz2 handlerC361130Dz2 = OrderCommonThreadUtils.LIZ;
        OrderCommonThreadUtils.LIZIZ(new ALambdaS838S0100000_7(this, 817));
        return null;
    }

    public OrderCacheManager(Context context, OrderListParams orderListParams) {
        this.LIZ = context;
        this.LIZIZ = orderListParams;
    }
}
