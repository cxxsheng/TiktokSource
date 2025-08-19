package com.bytedance.android.shopping.store.mall.follows.basic;

import X.C0NJ8;
import X.C0NL9;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.arch.viewmodel.BaseViewModel;
import com.bytedance.android.ec.core.async.DisposableScope;
import com.bytedance.android.ec.core.event.EventActionImpl;
import com.bytedance.android.ec.hybrid.list.util.ECHybridListSession;
import com.bytedance.android.ec.store.shopping.paging.LoadStatus;
import com.bytedance.android.shopping.store.mall.follows.FollowStoreResponse;
import com.bytedance.android.shopping.store.mall.follows.ThemeStatus;
import com.bytedance.android.shopping.store.mall.follows.apidata.FollowStoreApiDataCacheKey;
import com.bytedance.android.shopping.store.mall.follows.apidata.FollowStoreApiDataManager;
import com.bytedance.android.shopping.store.moments.dto.ItemDTO;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import io.reactivex.Observable;
import io.reactivex.internal.observers.FutureObserver;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class BaseFollowStoreViewModel extends BaseViewModel {
    public static final /* synthetic */ int q = 0;
    public Map<String, String> a;
    public final ECHybridListSession b;
    public final QLiveData<FollowStoreResponse> c;
    public long d;
    public boolean e;
    public final QLiveData<LoadStatus> f;
    public final QLiveData<ThemeStatus> g;
    public final QLiveData<Boolean> h;
    public boolean i;
    public final String j;
    public final Map<String, Object> k;
    public final Map<String, Object> l;

    /* renamed from: m, reason: collision with root package name */
    public FollowStoreApiDataManager f7268m;
    public C0NL9 n;
    public final Lazy o;
    public final Lazy p;

    public final C0NJ8 bl1() {
        return (C0NJ8) this.o.getValue();
    }

    public BaseFollowStoreViewModel() {
        super(new DisposableScope(), new EventActionImpl(null, 1, null));
        this.b = new ECHybridListSession();
        this.c = new QLiveData<>();
        this.e = true;
        this.f = new QLiveData<>();
        this.g = new QLiveData<>();
        this.h = new QLiveData<>();
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.j = string;
        this.k = new LinkedHashMap();
        this.l = new LinkedHashMap();
        this.o = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(419));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 482));
    }

    public final Map<String, Object> Zk1() {
        Object objCreateFailure;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("btm_ab", ((LinkedHashMap) this.k).get("btm_key"));
        linkedHashMap.put("skin", ((LinkedHashMap) this.k).get("skin_info"));
        linkedHashMap.put("theme", ((LinkedHashMap) this.k).get("app_theme"));
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("previous_page", ((LinkedHashMap) this.k).get("previous_page"));
            objCreateFailure = jSONObject.put("ecom_scene_id", ((LinkedHashMap) this.k).get("ecom_scene_id"));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.ma.fol2.bas1.bas23", "buini1d", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        JSONObject jSONObject2 = new JSONObject();
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = jSONObject2;
        }
        linkedHashMap.put("log_extra", objCreateFailure);
        return linkedHashMap;
    }

    public final boolean dl1() {
        Object obj;
        Map<String, Object> bizConfig;
        long jLongValue;
        if (this.c.getValue() == null) {
            C0NJ8 c0nj8Bl1 = bl1();
            if (c0nj8Bl1 != null && c0nj8Bl1.LJIIIZ() != null && c0nj8Bl1.LIZJ() != null) {
                Long l = (Long) this.p.getValue();
                if (l != null) {
                    jLongValue = l.longValue();
                } else {
                    jLongValue = Long.MAX_VALUE;
                }
                if (jLongValue < c0nj8Bl1.LIZJ().longValue()) {
                    return false;
                }
                return true;
            }
            return true;
        }
        FollowStoreResponse value = this.c.getValue();
        Double d = null;
        if (value != null && (bizConfig = value.getBizConfig()) != null) {
            obj = bizConfig.get("card_column_style");
        } else {
            obj = null;
        }
        if (obj instanceof Double) {
            d = (Double) obj;
        }
        return Intrinsics.areEqual(d, 1.0d);
    }

    public void cl1(Map<String, ? extends Object> pageParams, Map<String, ? extends Object> reqParams, JSONObject jSONObject, FollowStoreApiDataCacheKey cacheKey) {
        FollowStoreApiDataManager followStoreApiDataManager;
        Observable<FollowStoreResponse> observableSubscribeOn;
        Intrinsics.checkNotNullParameter(pageParams, "pageParams");
        Intrinsics.checkNotNullParameter(reqParams, "reqParams");
        Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
        ((LinkedHashMap) this.k).clear();
        ((LinkedHashMap) this.l).clear();
        this.k.putAll(pageParams);
        this.l.putAll(reqParams);
        this.f.setValue(LoadStatus.Initialize);
        C0NL9 c0nl9 = new C0NL9(jSONObject);
        this.n = c0nl9;
        this.f7268m = new FollowStoreApiDataManager(c0nl9, cacheKey);
        if (ECSettingKeys.getENABLE_XTAB_FOLLOW_PAGE_OPT() == 1 && (followStoreApiDataManager = this.f7268m) != null) {
            FutureObserver<FollowStoreResponse> futureObserver = new FutureObserver<>();
            HashMap<String, Object> map = new HashMap<>();
            map.put("source", "mall_follow_tab_feed_follow");
            map.put("gecko_version", followStoreApiDataManager.LJ.getValue());
            map.putAll(reqParams);
            Observable<FollowStoreResponse> observableLIZIZ = followStoreApiDataManager.LIZIZ(0L, map);
            if (observableLIZIZ != null && (observableSubscribeOn = observableLIZIZ.subscribeOn(Schedulers.io())) != null) {
                observableSubscribeOn.subscribe(futureObserver);
            }
            followStoreApiDataManager.LIZJ = futureObserver;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:119:0x0242, code lost:
    
        if (r1 != null) goto L75;
     */
    /* JADX WARN: Removed duplicated region for block: B:137:0x017e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:145:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0127  */
    /* JADX WARN: Type inference failed for: r0v70, types: [X.0N4N] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void al1(final android.content.Context r23, final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r24, boolean r25, final boolean r26) {
        /*
            Method dump skipped, instructions count: 610
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.store.mall.follows.basic.BaseFollowStoreViewModel.al1(android.content.Context, kotlin.jvm.functions.Function1, boolean, boolean):void");
    }

    public final void Yk1(Map<String, ? extends Object> map, ItemDTO itemDTO, int i, int i2, boolean z) {
        boolean z2;
        Object obj;
        Object objCreateFailure;
        try {
            JSONObject jSONObject = new JSONObject(itemDTO.getItemData());
            jSONObject.put("card_display_type", i);
            jSONObject.put("index", i2);
            jSONObject.put("item_id", itemDTO.getItemId());
            if (i2 == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            jSONObject.put("is_first_card", z2);
            String str = "0";
            if (!z) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            jSONObject.put("is_cache_data", obj);
            if (map != null) {
                for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
            }
            try {
                objCreateFailure = JSONObjectProtectorUtils.getJSONObject(jSONObject, "log_extra");
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.ma.fol2.bas1.bas23", "apdis1ty", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            JSONObject jSONObject2 = new JSONObject();
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = jSONObject2;
            }
            JSONObject jSONObject3 = (JSONObject) objCreateFailure;
            if (z) {
                str = ProfileManager.VERSION;
            }
            jSONObject3.put("is_cache_data", str);
            jSONObject.put("log_extra", jSONObject3);
            try {
                Map<String, String> mapEmptyMap = this.a;
                if (mapEmptyMap == null) {
                    mapEmptyMap = MapsKt__MapsKt.emptyMap();
                }
                Result.m1866constructorimpl(jSONObject.put("pass_through_params", new JSONObject(mapEmptyMap)));
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.a.sh.sto.ma.fol2.bas1.bas23", "apdis1ty", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th2));
            }
            itemDTO.setItemData(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.b.a.sh.sto.ma.fol2.bas1.bas23", "apdis1ty", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th3));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void el1(BaseFollowStoreViewModel baseFollowStoreViewModel, LoadStatus status, Context context, boolean z, Function1 function1, int i) {
        if ((i & 2) != 0) {
            context = null;
        }
        if ((i & 4) != 0) {
            z = false;
        }
        if ((i & 8) != 0) {
            function1 = null;
        }
        baseFollowStoreViewModel.getClass();
        Intrinsics.checkNotNullParameter(status, "status");
        if (baseFollowStoreViewModel.i) {
            if (function1 != null) {
                function1.invoke(Boolean.FALSE);
            }
        } else {
            baseFollowStoreViewModel.i = true;
            baseFollowStoreViewModel.f.setValue(status);
            baseFollowStoreViewModel.b.setHybridListNetStart(Long.valueOf(System.currentTimeMillis()));
            baseFollowStoreViewModel.al1(context, function1, z, false);
        }
    }
}
