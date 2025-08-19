package com.bytedance.android.shopping.anchorv4.log;

import com.bytedance.android.ec.host.api.log.IECHostLogService;
import com.bytedance.android.ec.model.ECAdLogParams;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AdLogUtils {
    public static final AdLogUtils LIZ = new AdLogUtils();
    public static final IEShoppingHostService LIZIZ = (IEShoppingHostService) ECSdk.INSTANCE.getService(IEShoppingHostService.class);
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(313));

    public static IECHostLogService LIZ() {
        return (IECHostLogService) LIZJ.getValue();
    }

    public static void LJ(String cid, String str) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        if (cid.length() == 0) {
            return;
        }
        ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
        if (!eCAppInfoService.isSaas() && !eCAppInfoService.isTobSaas()) {
            IEShoppingHostService iEShoppingHostService = LIZIZ;
            if (iEShoppingHostService != null) {
                iEShoppingHostService.postAdEvent("landing_ad", "click_expansion", null, cid, str, null, null, "umeng");
                return;
            }
            return;
        }
        LIZ().logAdTrack("click_expansion", null, Long.valueOf(Long.parseLong(cid)), str);
    }

    public static void LJIIJJI(String cid, String str) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        if (cid.length() == 0) {
            return;
        }
        ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
        if (!eCAppInfoService.isSaas() && !eCAppInfoService.isTobSaas()) {
            IEShoppingHostService iEShoppingHostService = LIZIZ;
            if (iEShoppingHostService != null) {
                iEShoppingHostService.postAdEvent("product_detail_ad", "label_receive", null, cid, str, null, null, "umeng");
                return;
            }
            return;
        }
        LIZ().logAdTrack("label_receive", null, Long.valueOf(Long.parseLong(cid)), str);
    }

    public static void LIZIZ(String cid, String str, Map map) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        if (cid.length() == 0) {
            return;
        }
        ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
        if (!eCAppInfoService.isSaas() && !eCAppInfoService.isTobSaas()) {
            IEShoppingHostService iEShoppingHostService = LIZIZ;
            if (iEShoppingHostService != null) {
                iEShoppingHostService.postAdEvent("product_detail_ad", "add_to_cart", "button", cid, str, map, null, "umeng");
                return;
            }
            return;
        }
        LIZ().logAdTrack("add_to_cart", null, Long.valueOf(Long.parseLong(cid)), str);
    }

    public static void LIZLLL(String cid, String str, Map map) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        if (cid.length() == 0) {
            return;
        }
        ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
        if (!eCAppInfoService.isSaas() && !eCAppInfoService.isTobSaas()) {
            IEShoppingHostService iEShoppingHostService = LIZIZ;
            if (iEShoppingHostService != null) {
                iEShoppingHostService.postAdEvent("product_detail_ad", "click_buy_right_now", "button", cid, str, map, null, "umeng");
                return;
            }
            return;
        }
        LIZ().logAdTrack("click_buy_right_now", null, Long.valueOf(Long.parseLong(cid)), str);
    }

    public static void LJFF(String cid, String str, Map map) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        if (cid.length() == 0) {
            return;
        }
        ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
        if (!eCAppInfoService.isSaas() && !eCAppInfoService.isTobSaas()) {
            IEShoppingHostService iEShoppingHostService = LIZIZ;
            if (iEShoppingHostService != null) {
                iEShoppingHostService.postAdEvent("product_detail_ad", "otherclick", "button", cid, str, map, null, "umeng");
                return;
            }
            return;
        }
        LIZ().logAdTrack("otherclick", null, Long.valueOf(Long.parseLong(cid)), str);
    }

    public static void LJI(String cid, String str, Map map) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        if (cid.length() == 0) {
            return;
        }
        ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
        if (!eCAppInfoService.isSaas() && !eCAppInfoService.isTobSaas()) {
            IEShoppingHostService iEShoppingHostService = LIZIZ;
            if (iEShoppingHostService != null) {
                iEShoppingHostService.postAdEvent("product_detail_ad", "otherclick", "main_image", cid, str, map, null, "umeng");
                return;
            }
            return;
        }
        LIZ().logAdTrack("otherclick", null, Long.valueOf(Long.parseLong(cid)), str);
    }

    public static void LJII(String cid, String str, Map map) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        if (cid.length() == 0) {
            return;
        }
        ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
        if (!eCAppInfoService.isSaas() && !eCAppInfoService.isTobSaas()) {
            IEShoppingHostService iEShoppingHostService = LIZIZ;
            if (iEShoppingHostService != null) {
                iEShoppingHostService.postAdEvent("product_detail_ad", "landing_page_product_click", "product", cid, str, map, null, "umeng");
                return;
            }
            return;
        }
        LIZ().logAdTrack("landing_page_product_click", null, Long.valueOf(Long.parseLong(cid)), str);
    }

    public static void LJIIIIZZ(String cid, String str, Map map) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        if (cid.length() == 0) {
            return;
        }
        ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
        if (!eCAppInfoService.isSaas() && !eCAppInfoService.isTobSaas()) {
            IEShoppingHostService iEShoppingHostService = LIZIZ;
            if (iEShoppingHostService != null) {
                iEShoppingHostService.postAdEvent("product_detail_ad", "otherclick", "general_search", cid, str, map, null, "umeng");
                return;
            }
            return;
        }
        LIZ().logAdTrack("otherclick", null, Long.valueOf(Long.parseLong(cid)), str);
    }

    public static void LJIIIZ(String cid, String str, Map map) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        if (cid.length() == 0) {
            return;
        }
        ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
        if (!eCAppInfoService.isSaas() && !eCAppInfoService.isTobSaas()) {
            IEShoppingHostService iEShoppingHostService = LIZIZ;
            if (iEShoppingHostService != null) {
                iEShoppingHostService.postAdEvent("product_detail_ad", "collect", "product_detail", cid, str, map, null, "umeng");
                return;
            }
            return;
        }
        LIZ().logAdTrack("collect", null, Long.valueOf(Long.parseLong(cid)), str);
    }

    public static void LJIILIIL(String cid, String str, Map map) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        if (cid.length() == 0) {
            return;
        }
        ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
        if (!eCAppInfoService.isSaas() && !eCAppInfoService.isTobSaas()) {
            IEShoppingHostService iEShoppingHostService = LIZIZ;
            if (iEShoppingHostService != null) {
                iEShoppingHostService.postAdEvent("product_detail_ad", "load_fail", "product_detail", cid, str, map, null, "umeng");
                return;
            }
            return;
        }
        LIZ().logAdTrack("load_fail", null, Long.valueOf(Long.parseLong(cid)), str);
    }

    public static void LJIILJJIL(String cid, String str, Map map) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        if (cid.length() == 0) {
            return;
        }
        ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
        if (!eCAppInfoService.isSaas() && !eCAppInfoService.isTobSaas()) {
            IEShoppingHostService iEShoppingHostService = LIZIZ;
            if (iEShoppingHostService != null) {
                iEShoppingHostService.postAdEvent("product_detail_ad", "share", "share_sign", cid, str, map, null, "umeng");
                return;
            }
            return;
        }
        LIZ().logAdTrack("share", null, Long.valueOf(Long.parseLong(cid)), str);
    }

    public static void LIZJ(String cid, String str, Map map, boolean z) {
        String str2;
        Intrinsics.checkNotNullParameter(cid, "cid");
        if (cid.length() == 0) {
            return;
        }
        ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
        if (!eCAppInfoService.isSaas() && !eCAppInfoService.isTobSaas()) {
            IEShoppingHostService iEShoppingHostService = LIZIZ;
            if (iEShoppingHostService != null) {
                if (z) {
                    str2 = "product_detail_ad";
                } else {
                    str2 = "landing_ad";
                }
                iEShoppingHostService.postAdEvent(str2, "click_return", "product_detail", cid, str, map, null, "umeng");
                return;
            }
            return;
        }
        LIZ().logAdTrack("click_return", null, Long.valueOf(Long.parseLong(cid)), str);
    }

    public static void LJIIJ(String cid, String str, ECAdLogParams eCAdLogParams, boolean z) {
        String str2;
        String enableCommonAdTrack;
        Intrinsics.checkNotNullParameter(cid, "cid");
        if ((eCAdLogParams == null || (enableCommonAdTrack = eCAdLogParams.getEnableCommonAdTrack()) == null || enableCommonAdTrack.length() == 0) && cid.length() == 0) {
            return;
        }
        ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
        if (!eCAppInfoService.isSaas() && !eCAppInfoService.isTobSaas()) {
            IEShoppingHostService iEShoppingHostService = LIZIZ;
            if (iEShoppingHostService != null) {
                if (z) {
                    str2 = "product_detail_ad";
                } else {
                    str2 = "landing_ad";
                }
                iEShoppingHostService.postAdEvent(str2, "detail_show", null, cid, str, null, null, "umeng");
                return;
            }
            return;
        }
        LIZ().logAdTrack("detail_show", null, Long.valueOf(Long.parseLong(cid)), str);
    }

    public static void LJIIL(String cid, String str, Map map, boolean z) {
        String str2;
        Intrinsics.checkNotNullParameter(cid, "cid");
        if (cid.length() == 0) {
            return;
        }
        ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
        if (!eCAppInfoService.isSaas() && !eCAppInfoService.isTobSaas()) {
            IEShoppingHostService iEShoppingHostService = LIZIZ;
            if (iEShoppingHostService != null) {
                if (z) {
                    str2 = "product_detail_ad";
                } else {
                    str2 = "landing_ad";
                }
                iEShoppingHostService.postAdEvent(str2, "load_finish", "product_detail", cid, str, map, null, "umeng");
                return;
            }
            return;
        }
        LIZ().logAdTrack("load_finish", null, Long.valueOf(Long.parseLong(cid)), str);
    }

    public static void LJIILL(String cid, String str, String tagName, Map map) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        Intrinsics.checkNotNullParameter(tagName, "tagName");
        if (cid.length() == 0) {
            return;
        }
        ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
        if (!eCAppInfoService.isSaas() && !eCAppInfoService.isTobSaas()) {
            IEShoppingHostService iEShoppingHostService = LIZIZ;
            if (iEShoppingHostService != null) {
                iEShoppingHostService.postAdEvent(tagName, "stay_page", "product_detail", cid, str, map, null, "umeng");
                return;
            }
            return;
        }
        LIZ().logAdTrack("stay_page", null, Long.valueOf(Long.parseLong(cid)), str);
    }
}
