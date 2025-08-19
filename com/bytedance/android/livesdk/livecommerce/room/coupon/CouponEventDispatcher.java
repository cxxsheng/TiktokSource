package com.bytedance.android.livesdk.livecommerce.room.coupon;

import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.utils.ECLiveEntranceMonitor;
import com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class CouponEventDispatcher {
    public static boolean LIZ;

    public static void LIZJ() {
        if (LIZ) {
            return;
        }
        LIZ = true;
        LIZIZ("ecom.coupon.moveToState", AFLambdaS359S0000000_7.get$arr$(51));
        LIZIZ("ecom.coupon.didApplyCoupon", AFLambdaS359S0000000_7.get$arr$(52));
        LIZIZ("ecom.coupon.registerTempShortTouch", AFLambdaS359S0000000_7.get$arr$(53));
        LIZIZ("ecom.coupon.changeTempWidth", AFLambdaS359S0000000_7.get$arr$(54));
        LIZIZ("ecom.coupon.showNormalState", AFLambdaS359S0000000_7.get$arr$(55));
        LIZIZ("ecom.coupon.short_touch_coupon_msg", AFLambdaS359S0000000_7.get$arr$(56));
    }

    public static void LIZ(String log) {
        Intrinsics.checkNotNullParameter(log, "log");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadCoupon ");
        sb.append(log);
        ECLiveEntranceMonitor.trace(StringBuilderCache.release(sb), "ShortTouchLynxCoupon", false);
    }

    public static void LIZIZ(String str, final Function1 function1) {
        ECLiveHybridUtil.registerJsEventSubscriber(str, new IECJsEventSubscriber() { // from class: X.0CbB
            @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
            public void onReceiveJsEvent(JSONObject params) {
                Intrinsics.checkNotNullParameter(params, "params");
                function1.invoke(params);
            }
        });
    }
}
