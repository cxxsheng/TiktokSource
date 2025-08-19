package com.bytedance.android.shopping.api;

import X.InterfaceC357400Dt1;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.ec.model.GalleryMediaModel;
import com.bytedance.android.ec.model.order.ECOrderTrackerData;
import com.bytedance.android.ec.model.order.ILogClickBuyButtonCallback;
import com.bytedance.android.ec.model.order.ProductDetailPageParams;
import com.bytedance.android.ec.model.order.ProductPurchaseInfo;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.ec.model.sku.SkuProductDetailInfo;
import com.bytedance.android.ec.model.sku.SkuRestoreState;
import com.bytedance.android.ec.model.third.ThirdParam;
import com.bytedance.android.shopping.anchorv3.AnchorV3Param;
import com.bytedance.android.shopping.anchorv3.utils.MallFeedActionParams;
import com.bytedance.android.shopping.api.anchorv3.IECAnchorInnerFlowService;
import com.bytedance.android.shopping.api.anchorv3.IECAnchorV3Service;
import com.bytedance.android.shopping.api.anchorv3.IECAnchorV3StoreService;
import com.bytedance.android.shopping.data.api.AddCartListener;
import com.bytedance.android.shopping.data.api.IECBuyNowService;
import com.bytedance.android.shopping.data.api.IECCartService;
import com.bytedance.android.shopping.data.api.IECClientAIService;
import com.bytedance.android.shopping.data.api.IECOrderListService;
import com.bytedance.android.shopping.data.api.IECSkuYataService;
import com.bytedance.android.shopping.data.api.IECYataService;
import com.bytedance.android.shopping.feed.model.InflowFeedPageParams;
import com.bytedance.android.shopping.model.CouponServiceVO;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public interface IEShoppingService {
    void addBackViewAnimListener(Function1<? super Boolean, Unit> function1);

    void addBannerHideListener(Function1<? super String, Unit> function1);

    void addBannerShowListener(Function3<? super JSONObject, ? super String, ? super Boolean, Unit> function3);

    void agreeXiaoDianLaw();

    void checkLawHint(Context context, long j, Map<String, String> map, Function2<? super Boolean, ? super Boolean, Unit> function2);

    boolean checkNeedPrefetch(String str, boolean z);

    boolean checkQrcodePromotionSource(Context context, String str);

    void clearRoomLifecycleData();

    View createCouponView(Context context, List<CouponServiceVO> list);

    String createDurationMonitor(String str);

    void doOnAddCartClicked(PromotionProductStruct promotionProductStruct, AddCartListener addCartListener, Context context, Fragment fragment, String str, String str2, String str3, String str4, Boolean bool, String str5, BtmModel btmModel);

    List<Object> ecBehaviorAdd(Context context, String str);

    List<Object> ecBehaviorAdd(Context context, String str, boolean z);

    void enterGalleryViewer(int i, View view, List<? extends GalleryMediaModel> list, Function0<Unit> function0);

    IECAnchorInnerFlowService getAnchorInnerService();

    IECAnchorV3Service getAnchorV3Service();

    IAnchorV3ShareBtn getAnchorV3ShareBtn(AnchorV3Param anchorV3Param, PromotionProductStruct promotionProductStruct, View view);

    IECAnchorV3StoreService getAnchorV3StoreService();

    AppLifecycleObserver getAppLifecycleObserver();

    List<?> getBehaviorList();

    Map<String, Object> getBizComponentFetchers();

    IECBuyNowService getBuyNowService();

    IECCartService getCartService();

    InterfaceC357400Dt1 getCollectService();

    IECBoughtService getECBoughtService();

    IECClientAIService getECClientAIService();

    RecyclerView.OnScrollListener getECFpsPerformanceMonitor(String str);

    List<?> getECGyroScopeImageBehavior();

    IECMallService getECMallService();

    IECVisualSearchService getECVisualSearchService();

    IFullScreenMallService getFullScreenMallService();

    List<?> getImageBehaviors(String str, String str2, String str3);

    List<?> getImageBehaviors(String str, String str2, Map<String, ? extends Object> map, String str3, boolean z);

    IECMallService getMallService();

    IMonitorService getMonitorService();

    IECOrderListService getOrderListService();

    String getSearchSimilarBlackInstructionSchema();

    String getSearchSimilarWhiteInstructionSchema();

    IECSkuYataService getSkuYataService();

    View getViewByAsyncInflater(Context context, int i, ViewGroup viewGroup, boolean z);

    IECYataService getYataService();

    boolean hideTaskBanner(String str);

    HookSchemaResult hookLiveSchema(String str);

    void jumpToPlaceOrder(FragmentActivity fragmentActivity, ECOrderTrackerData eCOrderTrackerData, ProductPurchaseInfo productPurchaseInfo, ProductDetailPageParams productDetailPageParams, BtmItemBuilder btmItemBuilder, ILogClickBuyButtonCallback iLogClickBuyButtonCallback, Function1<? super SkuProductDetailInfo, Unit> function1);

    String lynxPrefetch(String str, JSONObject jSONObject);

    IInflowFeedCouponUrgeView newCouponUrgeView(Context context, int i);

    void onClickAddShopCartBtn(Fragment fragment, AnchorV3Param anchorV3Param, ProductDetailPageParams productDetailPageParams, boolean z, boolean z2, PromotionProductStruct promotionProductStruct, String str, BtmModel btmModel, InflowFeedPageParams inflowFeedPageParams, MallFeedActionParams mallFeedActionParams, SkuRestoreState skuRestoreState, Function1<? super SkuRestoreState, Unit> function1, Function1<? super SkuProductDetailInfo, Unit> function12);

    boolean onGetQrScanResult(String str, int i, int i2, String str2);

    void openTaobao(Context context, String str, String str2, String str3, String str4, String str5, String str6, Function2<? super Boolean, ? super Boolean, Unit> function2);

    void openThirdPlatform(Activity activity, ThirdParam thirdParam);

    void preloadLayout(Context context, List<Integer> list, boolean z);

    void removeBackViewAnimListener();

    void reportAndRemoveDurationMonitor(String str);

    void requestShowSimilarProductGuide();

    boolean shouldShowSaasCouponUrge();

    void showAwemeDetailLynxWidget(Context context, String str, Function1<? super JSONObject, Unit> function1, ViewGroup viewGroup);

    void showSearchSimilarAuthorizationDialog(Context context, String str);

    String showTaskBanner(Context context, Map<String, ? extends Object> map, FrameLayout frameLayout);

    void startOrStopMetricDurationMonitor(boolean z, String str, String str2);

    void startShowFloatInNextLifecycle(Activity activity, ECFloatExtra eCFloatExtra);

    void stopShowFloatInNextLifecycle();

    void switchBannerVisible(String str, boolean z);

    String toastIfAutoApplyCoupon(PromotionProductStruct promotionProductStruct, Context context);

    HashMap<String, String> webPrefetch(String str, JSONObject jSONObject);

    public static final class DefaultImpls {
        public static /* synthetic */ String showTaskBanner$default(IEShoppingService iEShoppingService, Context context, Map map, FrameLayout frameLayout, int i, Object obj) {
            if (obj == null) {
                if ((i & 4) != 0) {
                    frameLayout = null;
                }
                return iEShoppingService.showTaskBanner(context, map, frameLayout);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showTaskBanner");
        }

        public static /* synthetic */ void onClickAddShopCartBtn$default(IEShoppingService iEShoppingService, Fragment fragment, AnchorV3Param anchorV3Param, ProductDetailPageParams productDetailPageParams, boolean z, boolean z2, PromotionProductStruct promotionProductStruct, String str, BtmModel btmModel, InflowFeedPageParams inflowFeedPageParams, MallFeedActionParams mallFeedActionParams, SkuRestoreState skuRestoreState, Function1 function1, Function1 function12, int i, Object obj) {
            Function1 function13 = function1;
            SkuRestoreState skuRestoreState2 = skuRestoreState;
            String str2 = str;
            InflowFeedPageParams inflowFeedPageParams2 = inflowFeedPageParams;
            MallFeedActionParams mallFeedActionParams2 = mallFeedActionParams;
            BtmModel btmModel2 = btmModel;
            ProductDetailPageParams productDetailPageParams2 = productDetailPageParams;
            if (obj == null) {
                Function1 function14 = null;
                if ((i & 4) != 0) {
                    productDetailPageParams2 = null;
                }
                if ((i & 64) != 0) {
                    str2 = "";
                }
                if ((i & 128) != 0) {
                    btmModel2 = null;
                }
                if ((i & 256) != 0) {
                    inflowFeedPageParams2 = null;
                }
                if ((i & 512) != 0) {
                    mallFeedActionParams2 = null;
                }
                if ((i & 1024) != 0) {
                    skuRestoreState2 = null;
                }
                if ((i & 2048) != 0) {
                    function13 = null;
                }
                if ((i & 4096) == 0) {
                    function14 = function12;
                }
                iEShoppingService.onClickAddShopCartBtn(fragment, anchorV3Param, productDetailPageParams2, z, z2, promotionProductStruct, str2, btmModel2, inflowFeedPageParams2, mallFeedActionParams2, skuRestoreState2, function13, function14);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onClickAddShopCartBtn");
        }
    }
}
