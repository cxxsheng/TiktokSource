package com.bytedance.android.shopping.sku.outer.business.cart.core;

import X.AbstractC347910Ddi;
import X.C0D6H;
import X.C347840Ddb;
import X.C349780Dgj;
import X.C349910Dgw;
import X.C349920Dgx;
import X.C351310DjC;
import X.InterfaceC349840Dgp;
import android.view.View;
import com.bytedance.android.ec.core.async.IDisposableScope;
import com.bytedance.android.ec.model.sku.SkuCartResult;
import com.bytedance.android.ec.model.sku.SkuExtraData;
import com.bytedance.android.shopping.sku.common.monitor.error.SkuErrorMonitorType;
import com.bytedance.android.shopping.sku.common.utils.SkuCommonToast;
import com.bytedance.android.shopping.sku.inner.container.SkuYataFragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class SkuOuterAddToCartHelper {
    public final C349920Dgx LIZ;
    public final IDisposableScope LIZIZ;
    public final C349780Dgj LIZJ;
    public final View LIZLLL;
    public final Function1<SkuCartResult, Unit> LJ;
    public final InterfaceC349840Dgp LJFF;
    public final Function0<Unit> LJI;

    public final void LIZLLL() {
        C347840Ddb.LIZIZ(CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC347910Ddi[]{C347840Ddb.LIZ("监控", new ALambdaS891S0100000_7(this, 476)), C347840Ddb.LIZ("【NavBtnClickHelper.onClickAddShopCartImpl】请求加入购物车的网络接口", new ALambdaS891S0100000_7(this, 477)), C347840Ddb.LIZ("【checkSuccess】通知营销层用户下单行为", AFLambdaS359S0000000_7.get$arr$(289)), C347840Ddb.LIZ("【checkSuccess】logAdEvent host service", new ALambdaS891S0100000_7(this, 478))}));
    }

    public final void LIZJ(String str) {
        if (this.LIZJ.LIZ.getEnableAddCartFailToastForSchema() || this.LIZJ.LJFF == 1) {
            if (str == null || str.length() <= 0) {
                str = "添加失败，请稍后重试";
            }
            SkuCommonToast.LIZJ(str);
        }
    }

    public final void LIZ(String str, String str2) {
        C349920Dgx c349920Dgx;
        C349910Dgw c349910Dgw;
        if ((str2 == null || str2.length() == 0) && (c349920Dgx = this.LIZ) != null && (c349910Dgw = c349920Dgx.LIZLLL) != null) {
            SkuErrorMonitorType skuErrorMonitorType = SkuErrorMonitorType.SERIOUS_BUSINESS_ERROR;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append((char) 20026);
            sb.append(str2);
            sb.append(", product_id:");
            sb.append(this.LIZJ.LIZJ());
            c349910Dgw.LIZ(skuErrorMonitorType, StringBuilderCache.release(sb), null);
        }
    }

    public final void LIZIZ(Integer num, String str, String str2, String str3) {
        Map<String, Object> addCartTrackMeta;
        try {
            String strOptString = new JSONObject(str).optString("btm_show_id");
            Intrinsics.checkNotNull(strOptString);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String entranceInfo = this.LIZJ.LIZ.getEntranceInfo();
            if (entranceInfo != null) {
                linkedHashMap.put("entrance_info", entranceInfo);
            }
            SkuExtraData skuExtraData = this.LIZJ.LIZ.getSkuExtraData();
            if (skuExtraData != null && (addCartTrackMeta = skuExtraData.getAddCartTrackMeta()) != null) {
                for (Map.Entry<String, Object> entry : addCartTrackMeta.entrySet()) {
                    if (entry.getValue() != null) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
            }
            C0D6H.LIZJ(num, str2, strOptString, str3, linkedHashMap);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.sk.ou.bu.car2.co.sku6", "senacar1sue", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public SkuOuterAddToCartHelper(C349920Dgx c349920Dgx, SkuYataFragment disposableScope, C349780Dgj cartData, View view, Function1 function1, C351310DjC skuAddCartListener, Function0 function0) {
        Intrinsics.checkNotNullParameter(disposableScope, "disposableScope");
        Intrinsics.checkNotNullParameter(cartData, "cartData");
        Intrinsics.checkNotNullParameter(skuAddCartListener, "skuAddCartListener");
        this.LIZ = c349920Dgx;
        this.LIZIZ = disposableScope;
        this.LIZJ = cartData;
        this.LIZLLL = view;
        this.LJ = function1;
        this.LJFF = skuAddCartListener;
        this.LJI = function0;
    }
}
