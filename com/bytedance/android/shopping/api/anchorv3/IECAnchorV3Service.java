package com.bytedance.android.shopping.api.anchorv3;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.ec.base.pdp.PDPPreloadStrategy;
import com.bytedance.android.ec.model.ECAdLogExtra;
import com.bytedance.android.ec.model.ECBoltParam;
import com.bytedance.android.ec.model.GalleryMediaModel;
import com.bytedance.android.ec.model.order.ECOrderTrackerData;
import com.bytedance.android.ec.model.order.ILogClickBuyButtonCallback;
import com.bytedance.android.ec.model.order.ProductDetailPageParams;
import com.bytedance.android.ec.model.order.ProductPurchaseInfo;
import com.bytedance.android.ec.model.sku.SkuProductDetailInfo;
import com.bytedance.android.shopping.api.IVideoPlayController;
import com.bytedance.android.shopping.api.IVideoZoomController;
import com.bytedance.android.shopping.api.common.IBuyButtonProxy;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public interface IECAnchorV3Service {
    void addFractionListener(Function2<? super String, ? super Float, Unit> function2, Function2<? super String, ? super Integer, Unit> function22, Function1<? super String, Unit> function1, Function1<? super String, Unit> function12, Function1<? super String, Unit> function13, Function1<? super String, Unit> function14, Function1<? super String, Unit> function15, Function2<? super String, ? super String, Unit> function23);

    void addVideoZoomControllerImplWeak(IVideoZoomController iVideoZoomController);

    boolean checkQrcodePromotionSource(Context context, String str);

    void clearRoomLifecycleData();

    IBuyButtonProxy createBuyButtonProxy(Context context);

    void doFeedCartEntryIconMotion();

    void enterGalleryViewer(int i, View view, List<? extends GalleryMediaModel> list, Function0<Unit> function0);

    String getNativeCheckScriptPath(String str);

    String getPDPSchema(Context context, String str, PdpCustomizableParams pdpCustomizableParams);

    View getProductFeedCartView();

    Function1<Object, Unit> getPublishVideoCB();

    String getSearchSimilarBlackInstructionSchema();

    String getSearchSimilarWhiteInstructionSchema();

    boolean isShopAnchorDialogShow(Context context);

    void jumpToPlaceOrder(FragmentActivity fragmentActivity, ECOrderTrackerData eCOrderTrackerData, ProductPurchaseInfo productPurchaseInfo, ProductDetailPageParams productDetailPageParams, BtmItemBuilder btmItemBuilder, BtmModel btmModel, ILogClickBuyButtonCallback iLogClickBuyButtonCallback, Function1<? super SkuProductDetailInfo, Unit> function1);

    void monitor(Context context, String str, String str2, String str3, String str4);

    void preloadPDP(Context context, String str, PdpCustomizableParams pdpCustomizableParams);

    void preloadPDP(Context context, String str, PdpCustomizableParams pdpCustomizableParams, PDPPreloadStrategy pDPPreloadStrategy);

    void removeFractionListener(Function2<? super String, ? super Float, Unit> function2, Function2<? super String, ? super Integer, Unit> function22, Function1<? super String, Unit> function1, Function1<? super String, Unit> function12, Function1<? super String, Unit> function13, Function1<? super String, Unit> function14, Function1<? super String, Unit> function15, Function2<? super String, ? super String, Unit> function23);

    void requestShowSimilarProductGuide();

    void showAwemeDetailLynxWidget(Context context, String str, Function1<? super JSONObject, Unit> function1, ViewGroup viewGroup);

    void showSearchSimilarAuthorizationDialog(Context context, String str);

    void startAnchorMall(Activity activity, String str);

    @Deprecated(message = "请接入新版schema")
    void startAnchorV3(Context context, ECProductInfo eCProductInfo, ECAwemeItemInfo eCAwemeItemInfo, JSONObject jSONObject, ECAdLogExtra eCAdLogExtra, ECBoltParam eCBoltParam, String str, String str2, String str3, ECProductDetailPageShowStyle eCProductDetailPageShowStyle, ECLubanData eCLubanData, ECLogExtraData eCLogExtraData, JSONObject jSONObject2, ECUIParam eCUIParam, boolean z, Boolean bool, IVideoZoomController iVideoZoomController, IVideoPlayController iVideoPlayController, String str4, Boolean bool2);

    void startPDP(Context context, String str, PdpCustomizableParams pdpCustomizableParams);

    void startPdpWithSnapShot(Context context, String str, int i);

    void startPdpWithTraxex(Context context, String str, List<String> list, String str2, boolean z);

    void unRegisterAllCallbacks();

    public static final class DefaultImpls {
        public static /* synthetic */ void jumpToPlaceOrder$default(IECAnchorV3Service iECAnchorV3Service, FragmentActivity fragmentActivity, ECOrderTrackerData eCOrderTrackerData, ProductPurchaseInfo productPurchaseInfo, ProductDetailPageParams productDetailPageParams, BtmItemBuilder btmItemBuilder, BtmModel btmModel, ILogClickBuyButtonCallback iLogClickBuyButtonCallback, Function1 function1, int i, Object obj) {
            ILogClickBuyButtonCallback iLogClickBuyButtonCallback2 = iLogClickBuyButtonCallback;
            BtmModel btmModel2 = btmModel;
            BtmItemBuilder btmItemBuilder2 = btmItemBuilder;
            ProductDetailPageParams productDetailPageParams2 = productDetailPageParams;
            if (obj == null) {
                Function1 function12 = null;
                if ((i & 8) != 0) {
                    productDetailPageParams2 = null;
                }
                if ((i & 16) != 0) {
                    btmItemBuilder2 = null;
                }
                if ((i & 32) != 0) {
                    btmModel2 = null;
                }
                if ((i & 64) != 0) {
                    iLogClickBuyButtonCallback2 = null;
                }
                if ((i & 128) == 0) {
                    function12 = function1;
                }
                iECAnchorV3Service.jumpToPlaceOrder(fragmentActivity, eCOrderTrackerData, productPurchaseInfo, productDetailPageParams2, btmItemBuilder2, btmModel2, iLogClickBuyButtonCallback2, function12);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: jumpToPlaceOrder");
        }
    }
}
