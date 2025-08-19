package com.bytedance.android.shopping.anchorv3.detail.utils;

import X.C337620D5h;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.utils.ThreadUtilKt;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECBaseHostService;
import com.bytedance.android.ec.sdk.helper.ECEventService;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class Device {
    public static final Device LIZ = new Device();
    public static final float LIZIZ;

    static {
        float pdp_small_device_ratio_ab = ECSettingKeys.getPDP_SMALL_DEVICE_RATIO_AB();
        LIZIZ = pdp_small_device_ratio_ab;
        if (pdp_small_device_ratio_ab < 2.0f) {
            final float f = 1.0f;
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics() != null) {
                f = (r3.heightPixels * 1.0f) / r3.widthPixels;
            }
            ThreadUtilKt.LIZIZ(new Function0<Unit>() { // from class: com.bytedance.android.shopping.anchorv3.detail.utils.Device.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                    ECEventService eCEventService = ECEventService.INSTANCE;
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("ratio", Float.valueOf(f));
                    eCEventService.logV3("ec_pdp_small_device_monitor", jSONObject);
                    return Unit.INSTANCE;
                }
            });
        }
    }

    public static boolean LIZ() {
        Boolean boolValueOf;
        ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
        if (eCAppInfoService.isDebug() || eCAppInfoService.isLocalTest()) {
            String string = ECBaseHostService.INSTANCE.getIECSPService().getString("ec_pdp_large_screen_switch", "");
            if (C337620D5h.LIZJ(string) && (boolValueOf = Boolean.valueOf(Intrinsics.areEqual(string, "0"))) != null) {
                return boolValueOf.booleanValue();
            }
        }
        float f = 1.0f;
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics() != null) {
            f = (r3.heightPixels * 1.0f) / r3.widthPixels;
        }
        if (f < LIZIZ) {
            return true;
        }
        return false;
    }
}
