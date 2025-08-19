package com.bytedance.android.livesdk.livecommerce.room.coupon;

import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class CouponEventRegisterHelper {
    public static boolean LIZ;

    public static void LIZ() {
        if (LIZ) {
            return;
        }
        LIZ = true;
        final AFLambdaS359S0000000_7 aFLambdaS359S0000000_7 = AFLambdaS359S0000000_7.get$arr$(57);
        ECLiveHybridUtil.registerJsEventSubscriber("ecom.coupon.short_touch_coupon_msg", new IECJsEventSubscriber() { // from class: X.0CbC
            @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
            public void onReceiveJsEvent(JSONObject params) {
                Intrinsics.checkNotNullParameter(params, "params");
                aFLambdaS359S0000000_7.invoke(params);
            }
        });
    }
}
