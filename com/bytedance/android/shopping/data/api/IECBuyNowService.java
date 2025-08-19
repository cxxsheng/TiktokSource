package com.bytedance.android.shopping.data.api;

import X.C0D12;
import X.C0OP6;
import X.InterfaceC349760Dgh;
import android.content.Context;
import android.net.Uri;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.ec.model.BuyNowMonitorContext;
import com.bytedance.android.ec.model.entranceinfo.EntranceInfoScene;
import com.bytedance.android.ec.model.order.IOrderSchema;
import com.bytedance.android.ec.model.sku.SkuProductDetailInfo;
import com.bytedance.android.ec.model.sku.SkuShowAndDismissState;
import com.bytedance.android.shopping.api.ultimate.UltimateBuyParams;
import com.bytedance.android.shopping.api.ultimate.UltimateBuyStyleParams;
import com.bytedance.android.shopping.model.PrefetchExtraParams;
import com.bytedance.android.shopping.model.buynow.BuyNowPrefetchType;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public interface IECBuyNowService {
    void appendParams(Map<String, Object> map, String str);

    void clearCurrentChainMonitor();

    IChainMonitor createChainMonitor(BuyNowMonitorContext buyNowMonitorContext);

    String getBuyNowRequest(String str, EntranceInfoScene entranceInfoScene);

    IChainMonitor getCurrentChainMonitor();

    String getRequestForOriginBuyNow(IOrderSchema iOrderSchema);

    String getUltimateBuyRequestForSingle(Uri uri, int i, int i2, String str);

    String getUltimateRequestForDiff(Uri uri, FragmentManager fragmentManager, UltimateBuyParams ultimateBuyParams, UltimateBuyStyleParams ultimateBuyStyleParams, String str);

    boolean isBuyNowApi(Class<Object> cls);

    void openBuyNowPage(Context context, IOrderSchema iOrderSchema);

    void prefetchBuyNowOnLiveRoom(C0OP6 c0op6, PrefetchExtraParams prefetchExtraParams, BuyNowPrefetchType buyNowPrefetchType);

    void prefetchOnProductDetail(IOrderSchema iOrderSchema);

    void prefetchOnVideo(IOrderSchema iOrderSchema);

    String prefetchUltimateBuy(Uri uri, UltimateBuyParams ultimateBuyParams, UltimateBuyStyleParams ultimateBuyStyleParams, String str);

    void reportEnterSubmitOrders(IOrderSchema iOrderSchema, String str);

    void reportEnterSubmitOrders(String str, String str2);

    String showUltimateBuyNowPanel(Uri uri, FragmentManager fragmentManager, UltimateBuyParams ultimateBuyParams, UltimateBuyStyleParams ultimateBuyStyleParams, String str, Object obj, Function1<? super String, Unit> function1, Function1<? super SkuShowAndDismissState, Unit> function12, Function1<? super SkuProductDetailInfo, Unit> function13);

    C0D12<InterfaceC349760Dgh> startupSkuBuyController();

    public static final class DefaultImpls {
        public static String getUltimateRequestForDiff(IECBuyNowService iECBuyNowService, Uri uri, FragmentManager fragmentManager, UltimateBuyParams ultimateBuyParams, UltimateBuyStyleParams styleParams, String str) {
            Intrinsics.checkNotNullParameter(ultimateBuyParams, "ultimateBuyParams");
            Intrinsics.checkNotNullParameter(styleParams, "styleParams");
            return null;
        }

        public static void reportEnterSubmitOrders(IECBuyNowService iECBuyNowService, IOrderSchema schema, String str) {
            Intrinsics.checkNotNullParameter(schema, "schema");
        }

        public static void reportEnterSubmitOrders(IECBuyNowService iECBuyNowService, String schema, String str) {
            Intrinsics.checkNotNullParameter(schema, "schema");
        }

        public static /* synthetic */ String getUltimateRequestForDiff$default(IECBuyNowService iECBuyNowService, Uri uri, FragmentManager fragmentManager, UltimateBuyParams ultimateBuyParams, UltimateBuyStyleParams ultimateBuyStyleParams, String str, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    uri = null;
                }
                return iECBuyNowService.getUltimateRequestForDiff(uri, fragmentManager, ultimateBuyParams, ultimateBuyStyleParams, str);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getUltimateRequestForDiff");
        }

        public static /* synthetic */ String showUltimateBuyNowPanel$default(IECBuyNowService iECBuyNowService, Uri uri, FragmentManager fragmentManager, UltimateBuyParams ultimateBuyParams, UltimateBuyStyleParams ultimateBuyStyleParams, String str, Object obj, Function1 function1, Function1 function12, Function1 function13, int i, Object obj2) {
            if (obj2 == null) {
                if ((i & 1) != 0) {
                    uri = null;
                }
                return iECBuyNowService.showUltimateBuyNowPanel(uri, fragmentManager, ultimateBuyParams, ultimateBuyStyleParams, str, obj, function1, function12, function13);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showUltimateBuyNowPanel");
        }
    }
}
