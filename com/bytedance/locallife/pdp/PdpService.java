package com.bytedance.locallife.pdp;

import X.C16GP;
import X.C16IV;
import X.C16MN;
import X.C16MP;
import X.C1903330zWK;
import X.C1908320zeN;
import X.C1915710zqI;
import X.C1915720zqJ;
import X.C20810216Or;
import X.InterfaceC1488670ojW;
import X.InterfaceC1914010znY;
import Y.AConsumerS124S0100000_37;
import android.app.Activity;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Log;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.pdp.biz.common.cache.DefaultCacheManager;
import com.bytedance.locallife.pdp.container.GoodsDetailFragmentInstanceUtil;
import com.bytedance.locallife.pdp.img.GDImagePreloadOptions;
import com.bytedance.locallife.pdp.net.GoodsDetailRequestApi;
import com.bytedance.locallife.pdp.net.dynamic.DynamicRequest;
import com.bytedance.locallife.pdp.settings.GoodsDetailImagePreloadToMemAB;
import com.bytedance.locallife.pdp.view.GoodsDetailDialogFragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.poi.bean.DetailEnterPage;
import com.ss.android.ugc.aweme.poi.bean.PoiBizCode;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS24S2300000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes38.dex */
public class PdpService implements InterfaceC1488670ojW {
    @Override // X.InterfaceC1488670ojW
    public final void initialize() {
    }

    public final boolean LIZIZ(PoiBizCode bizCode, DetailEnterPage detailEnterPage) {
        Intrinsics.checkNotNullParameter(bizCode, "bizCode");
        Intrinsics.checkNotNullParameter(detailEnterPage, "detailEnterPage");
        return DefaultCacheManager.LIZ(bizCode, detailEnterPage);
    }

    public final void LJII(Activity activity, String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C20810216Or.LIZ.LIZ(str).E3().LJ(activity);
        C16MN.LIZIZ.clear();
        C16MN.LIZ.clear();
    }

    public final void LJI(String url, Map<String, String> params) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(params, "params");
        new DynamicRequest(true).LIZ(url, params).subscribeOn(Schedulers.io()).subscribe(new Consumer() { // from class: X.04Yp
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
            }
        }, new Consumer() { // from class: X.04Yq
            @Override // io.reactivex.functions.Consumer
            public final /* bridge */ /* synthetic */ void accept(Object obj) {
            }
        });
    }

    public final void LJ(Activity activity, String str, DetailEnterPage detailEnterPage) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C20810216Or.LIZ.LIZ(str).E3().LIZLLL(activity, str, detailEnterPage);
    }

    public final void LJFF(Uri uri, String str, Function1<? super String, Unit> saveKey) {
        int iHashCode;
        Intrinsics.checkNotNullParameter(saveKey, "saveKey");
        if (uri == null || str == null) {
            return;
        }
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
        C1903330zWK.LIZIZ.set(string);
        String queryParameter = uri.getQueryParameter("activity_id");
        if (queryParameter == null) {
            return;
        }
        Pair pairLJI = C16GP.LJI(uri.getQueryParameter("enterprise_tab_extra"));
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Map<String, String> queryMap = (Map) ((Function0) HostServiceUtilsKt.LJJIJLIJ().LJIIJ(new ALambdaS24S2300000_31(queryParameter, str, (String) pairLJI, (Pair<String, Integer>) uri, (Uri) objectRef, (Ref.ObjectRef<Map<String, String>>) 2), null)).invoke();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(System.currentTimeMillis());
        if (queryMap != null) {
            iHashCode = queryMap.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        saveKey.invoke(StringBuilderCache.release(sb));
        C1908320zeN c1908320zeN = GoodsDetailRequestApi.LIZ;
        Map map = (Map) objectRef.element;
        c1908320zeN.getClass();
        C1908320zeN.LIZIZ(string, map, true).getGoodsDetailInfo(queryMap).subscribeOn(Schedulers.io()).subscribe(new Consumer() { // from class: X.04Yn
            @Override // io.reactivex.functions.Consumer
            public final /* bridge */ /* synthetic */ void accept(Object obj) {
            }
        }, new Consumer() { // from class: X.04Yo
            @Override // io.reactivex.functions.Consumer
            public final /* bridge */ /* synthetic */ void accept(Object obj) {
            }
        });
        Map map2 = (Map) objectRef.element;
        Intrinsics.checkNotNullParameter(queryMap, "queryMap");
        Lazy lazy = GoodsDetailImagePreloadToMemAB.LIZIZ;
        if (!Intrinsics.areEqual(((GDImagePreloadOptions) lazy.getValue()).getEnable(), Boolean.TRUE)) {
            C1915720zqJ.LIZIZ("ab disable", false);
            return;
        }
        List<String> imageConfigList = ((GDImagePreloadOptions) lazy.getValue()).getImageConfigList();
        if (imageConfigList != null && !imageConfigList.isEmpty()) {
            if (imageConfigList == null) {
                return;
            }
            C1915710zqI.LIZ = str;
            C1915710zqI.LIZIZ = 0;
            Map<String, String> mutableMap = MapsKt__MapsKt.toMutableMap(queryMap);
            mutableMap.put("module_list", "[1]");
            C1908320zeN.LIZJ(map2).getGoodsDetailModuleInfo(mutableMap).subscribeOn(Schedulers.io()).subscribe(new AConsumerS124S0100000_37(imageConfigList, 0), new Consumer() { // from class: X.0zqO
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("getGoodsDetailModuleInfo api failed,throwable:");
                    sb2.append(Log.getStackTraceString((Throwable) obj));
                    C1915720zqJ.LIZIZ(StringBuilderCache.release(sb2), true);
                }
            });
            return;
        }
        C1915720zqJ.LIZIZ("ab enable but no config", false);
    }

    public final boolean LIZJ(PoiBizCode bizCode, String activityId, DetailEnterPage detailEnterPage, Map<String, String> params) {
        Intrinsics.checkNotNullParameter(bizCode, "bizCode");
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        Intrinsics.checkNotNullParameter(detailEnterPage, "detailEnterPage");
        Intrinsics.checkNotNullParameter(params, "params");
        C16MP c16mpLLLLLLJ = C20810216Or.LIZ.LIZ(bizCode.bizCode).LLLLLLJ();
        if (DefaultCacheManager.LIZ(bizCode, detailEnterPage) && c16mpLLLLLLJ.LIZ(activityId, detailEnterPage, params) != null) {
            return true;
        }
        return false;
    }

    public final void LIZLLL(PoiBizCode bizCode, String activityId, DetailEnterPage detailEnterPage, Map<String, String> params, boolean z, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(bizCode, "bizCode");
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        Intrinsics.checkNotNullParameter(detailEnterPage, "detailEnterPage");
        Intrinsics.checkNotNullParameter(params, "params");
        DefaultCacheManager.LIZIZ(bizCode, activityId, detailEnterPage, params, z, map);
    }

    @Override // X.InterfaceC1488670ojW
    public final GoodsDetailDialogFragment LIZ(Uri uri, Long l, Object obj, String str, Object obj2, String str2) {
        InterfaceC1914010znY interfaceC1914010znY;
        long jElapsedRealtime;
        C16IV<GoodsDetailDialogFragment> c16iv = GoodsDetailFragmentInstanceUtil.LIZ;
        String string = null;
        if (obj2 instanceof InterfaceC1914010znY) {
            interfaceC1914010znY = (InterfaceC1914010znY) obj2;
        } else {
            interfaceC1914010znY = null;
        }
        Object objInvoke = GoodsDetailFragmentInstanceUtil.LIZ.LIZIZ.invoke();
        GoodsDetailDialogFragment goodsDetailDialogFragment = (GoodsDetailDialogFragment) objInvoke;
        Bundle bundle = new Bundle();
        if (uri != null) {
            string = uri.toString();
        }
        bundle.putString("router_uri", string);
        if (l != null) {
            jElapsedRealtime = l.longValue();
        } else {
            jElapsedRealtime = SystemClock.elapsedRealtime();
        }
        bundle.putLong("launch_timestamps", jElapsedRealtime);
        bundle.putString("dito_trace_session_id", str);
        bundle.putString("extra_json_str", str2);
        goodsDetailDialogFragment.setArguments(bundle);
        goodsDetailDialogFragment.e = true;
        goodsDetailDialogFragment.f = obj;
        goodsDetailDialogFragment.y = interfaceC1914010znY;
        Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type T of com.bytedance.locallife.pdp.container.GoodsDetailFragmentInstanceUtil.newInstance");
        return goodsDetailDialogFragment;
    }
}
