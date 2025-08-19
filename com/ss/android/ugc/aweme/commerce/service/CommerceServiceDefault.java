package com.ss.android.ugc.aweme.commerce.service;

import X.C0W64;
import X.C1025820cgz;
import X.C1026180chZ;
import X.C1026330cho;
import X.C1026340chp;
import X.C1026560ciB;
import X.C1027860ckH;
import X.C1042500d7t;
import X.C21629419e5;
import X.C2209631BTi;
import X.C2254591D6g;
import X.C920760ZxX;
import X.InterfaceC1026350chq;
import X.InterfaceC1026360chr;
import X.InterfaceC1026370chs;
import X.InterfaceC1026390chu;
import X.InterfaceC1026400chv;
import X.InterfaceC1026410chw;
import X.InterfaceC1026540ci9;
import X.InterfaceC1026680ciN;
import X.InterfaceC1026840cid;
import X.InterfaceC1027710ck2;
import X.InterfaceC1028290cky;
import X.InterfaceC1028550clO;
import X.InterfaceC1028590clS;
import X.InterfaceC1028730clg;
import X.InterfaceC1042510d7u;
import X.InterfaceC1042690d8C;
import X.InterfaceC1271570j5M;
import X.InterfaceC1271760j5f;
import X.InterfaceC1277160jEN;
import X.InterfaceC1292220jcf;
import X.InterfaceC1350730l92;
import X.InterfaceC1351100l9d;
import X.InterfaceC1354870lFi;
import X.InterfaceC1668770tQ0;
import X.InterfaceC1846640y2t;
import X.InterfaceC19403410ov;
import X.InterfaceC19407610pb;
import X.InterfaceC20666515nA;
import X.InterfaceC2238708j8;
import X.InterfaceC546080LNb;
import X.InterfaceC594690NEa;
import X.InterfaceC621360OIp;
import X.InterfaceC922690a0e;
import X.InterfaceC927830a8w;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatDialog;
import androidx.core.util.Pair;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.livesdk.end.EcomWindowRankGuideCardData;
import com.bytedance.android.livesdk.end.EndingPageShopCardInfo;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.router.interceptor.IInterceptor;
import com.ss.android.ugc.aweme.backflow.IShareShoppingDialog;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.commerce.mall.homepage.bubble.IMallBubbleService;
import com.ss.android.ugc.aweme.commerce.model.SimplePromotion;
import com.ss.android.ugc.aweme.commerce.sdk.service.CommerceService$gotoGoodDetailPage$startAnchorV3$1;
import com.ss.android.ugc.aweme.commerce.service.models.MallTabIconConfig;
import com.ss.android.ugc.aweme.commerce.service.productcard.StatusResponse;
import com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.profile.cardentry.CardReportEvent;
import com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.publish.IAVPublishExtension;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.share.command.Schema;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent;
import com.ss.android.ugc.aweme.sidebar.component.BaseSideBarEntranceComponent;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public class CommerceServiceDefault implements ICommerceService {
    public static final C1026180chZ Companion = new Object() { // from class: X.0chZ
    };

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void addARAnchorPublishExtension(ArrayList<Pair<Class<?>, IAVPublishExtension<?>>> extensions) {
        Intrinsics.checkNotNullParameter(extensions, "extensions");
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void addBannerHideListener(Function1<? super String, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void addBannerShowListener(Function3<? super JSONObject, ? super String, ? super Boolean, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void addBrandMallFractionListener(Function2<? super String, ? super WindowManager, Unit> function2, Function2<? super String, ? super Integer, Unit> function22, Function1<? super String, Unit> function1) {
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void addFractionListener(Function2<? super String, ? super Float, Unit> listener, Function2<? super String, ? super Integer, Unit> function2, Function1<? super String, Unit> function1, Function1<? super String, Unit> function12, Function1<? super String, Unit> function13, Function1<? super String, Unit> function14, Function2<? super String, ? super String, Unit> function22) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void addGoodsPublishExtension(ArrayList<Pair<Class<?>, IAVPublishExtension<?>>> extensions) {
        Intrinsics.checkNotNullParameter(extensions, "extensions");
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void addMediaWrapperView(List<Object> list) {
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void addOrderShowPostCallback(String publishId) {
        Intrinsics.checkNotNullParameter(publishId, "publishId");
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void anchorPreloadInnerFlow() {
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void bindBarrageTagLayout(Aweme aweme, RemoteImageView tagIcon, DmtTextView tagContent) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(tagIcon, "tagIcon");
        Intrinsics.checkNotNullParameter(tagContent, "tagContent");
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void businessGoodsDraftInfoClearCache() {
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void businessGoodsDraftInfoRemoveUserSetting(String str) {
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public boolean canShowShopFeedAnchor(Aweme aweme) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public boolean cansShowFoodTakeoutCommentHeader() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public Object checkCreateECCommonAnchor(Object obj, ViewGroup parent, Activity activity, String str, int i, OnShowHeightChangeListener onShowHeightChangeListener) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public boolean checkIsMallFragment(Fragment fragment) {
        return false;
    }

    public boolean checkIsMallFullScreen(Fragment fragment) {
        return false;
    }

    public boolean checkJumpMallIsGuideTab(String str) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void checkLawHint(Context context, long j, Function2<? super Boolean, ? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    public void checkMallDowngrade(Bundle bundle) {
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void checkShopDraft(String draftId) {
        Intrinsics.checkNotNullParameter(draftId, "draftId");
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public boolean checkShowGoodsLabelDialog(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public boolean checkTowHopPageIntercept(String str, Uri uri, boolean z) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void clearMallRedPointData() {
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void clickECVideoAnchor(int i, Aweme aweme, String str, Activity activity, View view) {
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void clickFeedMallAnchor(Activity activity, Aweme aweme, String str, View view) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public AmeBaseFragment createCollectGoodsFragment() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public String createDurationMonitor(String monitorSceneName) {
        Intrinsics.checkNotNullParameter(monitorSceneName, "monitorSceneName");
        return "";
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void createECCommonAnchorExtension(ArrayList<Pair<Class<?>, IAVPublishExtension<?>>> extensions) {
        Intrinsics.checkNotNullParameter(extensions, "extensions");
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public Object createECInstantAnchor(ViewGroup parent, Activity activity, String str, FeedParam feedParam, int i, OnShowHeightChangeListener onShowHeightChangeListener, int i2) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public Object createECMarkAnchor(ViewGroup parent, Activity activity, String str, String str2, FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public Object createECTakeoutAnchor(ViewGroup parent, Activity activity, String str, FeedParam feedParam, int i, int i2) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void createOrderShowAnchorExtension(ArrayList<Pair<Class<?>, IAVPublishExtension<?>>> extensions) {
        Intrinsics.checkNotNullParameter(extensions, "extensions");
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public InterfaceC922690a0e createProductCardView(Context context) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public Object createShopFeedsAnchor(ViewGroup parent, Activity activity, String str, FeedParam feedParam, int i, OnShowHeightChangeListener onShowHeightChangeListener, int i2, boolean z) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return null;
    }

    public InterfaceC1026390chu createShopFeedsRichAnchor() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public InterfaceC927830a8w createVideoPlaybackFragment(Bundle bundle) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void directCall(Activity fromAct, String url, boolean z) {
        Intrinsics.checkNotNullParameter(fromAct, "fromAct");
        Intrinsics.checkNotNullParameter(url, "url");
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void ecAnchorPublishExtensionClick(int i, UrlModel urlModel, String str) {
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public boolean enableCollectYataReconsitution() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public boolean enableRouteToMallEvent() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public boolean enableVideoScale() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public Map<String, String> getAnchorEventData(Aweme aweme, String str) {
        return null;
    }

    public int getArAnchorDefaultDrawable() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public Aweme getAwemeById(String str) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public Class<?> getBottomCartFragmentClazz() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public Class<?> getBottomMallFragmentClazz() {
        return null;
    }

    public InterfaceC1026370chs getCartBubbleService() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public int getCommentHeaderAnchorLayoutID() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public boolean getCommerceBulletExperiment() {
        return false;
    }

    public int getCommerceMallProductCardShowTime() {
        return 0;
    }

    public int getCommerceMallProductCardTheme() {
        return 0;
    }

    public String getCurrentGrassEventDebug() {
        return "";
    }

    public String getCurrentMallTabExtra() {
        return "";
    }

    public boolean getECCardShowStoreEntry() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public InterfaceC594690NEa getECClientAIService() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public AnchorInfo getECFoodTakeoutAnchorInfoCache(String str) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public RecyclerView.OnScrollListener getECFpsPerformanceMonitor(String sceneName) {
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public int getECInstantAnchorLayoutId(Integer num) {
        return 0;
    }

    public InterfaceC621360OIp getECLiveSchemaBuilder() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public int getECTakeoutAnchorLayoutId(Integer num) {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public String getEcomImageClickFrame(Aweme aweme) {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public String getEcomTuwenGuideInfo(Aweme aweme) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public String getEcomTuwenPostType(Aweme aweme) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public String getEcomTuwenType(Aweme aweme) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public InterfaceC1028290cky getFoodTakeoutAnchorHelper() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public String getFullScreenMallSceneId() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public String getHomepageTopMallTitle() {
        return "商城";
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public Map<String, Object> getHostBridgeMethods(Context context, Object obj) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public AnchorInfo getInstantAnchorInfoCache(String str) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public InterfaceC1026680ciN getJumpTabInfoService() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public LegoTask getLegouDownloadTask() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public InterfaceC1028730clg<EcomWindowRankGuideCardData> getLiveEndWindowRankCardService(EcomWindowRankGuideCardData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return null;
    }

    /* renamed from: getMPFMallComponent, reason: collision with other method in class */
    public Void m816getMPFMallComponent() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public LegoTask getMallColdStartTask() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public AbsGlobalNitaView getMallEntranceFragmentNitaView() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public LegoTask getMallLynxCardPreloadTask() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public C2254591D6g getMallRedPointData() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public MallTabIconConfig getMallTabIconConfig() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public LegoTask getMixedMallConfigPreloadTask() {
        return null;
    }

    public String getNMinGrassEventDebug() {
        return "";
    }

    public int getNewProductCardXSearchAB() {
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public QUIModule getOrderVideoPurchaseModule(int i) {
        return null;
    }

    public Interceptor getPreConnectMobInterceptor() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public InterfaceC1292220jcf getPreConnectMobNetworkPartner() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public String getPreviousPage() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public AbsFragment getProductCommentFragment(Aweme aweme, VideoCommentPageParam videoCommentPageParam) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public QUIModule getProductImageButtonModule() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public Class<? extends BaseSideBarCellComponent> getProfileSideBarComponent() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public Function1<Object, Unit> getPublishVideoCB() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public LegoTask getPushCouponWhenExistsTask() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public InterfaceC1042510d7u getSP(Context context) {
        return null;
    }

    public String getSearchSimilarBlackInstructionSchema() {
        return "";
    }

    public int getSearchSimilarEntranceAB() {
        return 0;
    }

    public String getSearchSimilarWhiteInstructionSchema() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public int getShopFeedsAnchorLayoutId(Integer num) {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public int getShopFeedsAnchorLayoutIdAdapt() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public InterfaceC1028730clg<EndingPageShopCardInfo> getShopLiveEndCardService(EndingPageShopCardInfo data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return null;
    }

    public InterfaceC1026360chr getShoppingRouteManager() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public Class<? extends BaseSideBarCellComponent> getSideBarCellClazz() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public Class<? extends BaseSideBarEntranceComponent> getSideBarEntranceClazz() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public List<String> getSimpleProductIds(Aweme aweme) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public C920760ZxX getSimplePromotionFromAweme(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return null;
    }

    public String getStorePredictProduct() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public int getTagAnchorDefaultDrawable(int i) {
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public View getViewByAsyncInflater(Context context, int i, ViewGroup viewGroup, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void goBindTaobao(String schema, Context context) {
        Intrinsics.checkNotNullParameter(schema, "schema");
    }

    public boolean gotoGoodDetailPage(Activity activity, String str, String str2, String str3, Map<String, ? extends Object> map, boolean z, Function0<Unit> finishViewCb) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(finishViewCb, "finishViewCb");
        return true;
    }

    public boolean gotoStorePage(Activity activity, String str, String str2, String str3, Map<String, ? extends Object> map, Function0<Unit> finishViewCb) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(finishViewCb, "finishViewCb");
        return true;
    }

    public boolean gotoStoreV3Page(Activity activity, String str, String str2, String str3, Map<String, ? extends Object> map, Function0<Unit> finishViewCb) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(finishViewCb, "finishViewCb");
        return true;
    }

    public boolean handleMainPageStop(Fragment fragment) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public boolean handleMallBootIntent(Intent intent, String str, String str2) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void handleMallDrainagePreload(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public boolean handleScannedSharedShopSchemaUrl(String url, int i, String objectId, Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(objectId, "objectId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public boolean handleScannedSharedVideoSchemaUrl(String url, int i, String objectId, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(objectId, "objectId");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public boolean handleStatusBarOnMainTabChanged(Activity activity, String tabName) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public boolean hasMPFMallComponent() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public int hasSearchSimilarProductPermission() {
        return 0;
    }

    public boolean hideTaskBanner(String str) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void init() {
    }

    public boolean isCommerceAbilityOpened() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public boolean isCommerceVideo(String str) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public boolean isECAnchor(int i) {
        return false;
    }

    public boolean isECAnchorRefactor() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public boolean isECAnchorWithSelectPage(int i) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public boolean isECFoodTakeoutAnchor(Object obj) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public boolean isECInstantAnchor(Object obj) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public boolean isHitNewProductCardExp() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public boolean isHuaweiFoldableDevice() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public boolean isLiveRoomCartShow() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public boolean isMallNeedGetGrassParams(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public boolean isMultiTabMallFragment(Fragment fragment) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public boolean isPDPExpanded() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public boolean isPhotoProductDataErrorEnable() {
        return false;
    }

    public boolean isReachFrequencyLimit(int i) {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public boolean isShopAnchorDialogShow(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public boolean isShopFeedsAnchor(Object obj) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void jumpProductDetailFromProductImage(Context context, View view, View view2, ImageUrlStruct imageUrlStruct, String str, Aweme aweme, C1026560ciB model, String enterMethod, String enterFrom, String clickImageFrame) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(clickImageFrame, "clickImageFrame");
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void jumpToOriginMall(Bundle bundle) {
    }

    public void launchPayTest(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public void loadLiveCommerceAB() {
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void logAndStartAnchorV3(Context context, Aweme aweme, String str, String str2, long j, User author, String enterFrom, String enterMethod, String destination, String carrierType, long j2, String str3, JSONObject jSONObject, Map<String, String> map, boolean z, boolean z2, boolean z3, String str4) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(author, "author");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(carrierType, "carrierType");
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void logClickEnterTagDetail(String str, String str2, String str3) {
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void logCommerceAnchorShowEvent(Aweme aweme) {
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void logCommerceEvents(String event, C1027860ckH c1027860ckH) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void logCommerceTag(Context context, Aweme aweme, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void logEcomProductTuwenFrameShowEvent(Aweme aweme, String enterFrom, String actionType) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
    }

    public void logSchema(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void mallAddSchemaTimeLister(Bundle bundle, String str) {
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void markOrderLogisticsMessagRead(int i) {
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public IInterceptor nativeMallInterceptor() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public boolean nativeMallPopupActive() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public boolean needFixMultiReport(Aweme aweme, Object obj) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public boolean needMainTabShowConfig() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public boolean needPicShowGoodsLabel() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public boolean needProductPhotoFetchColor() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public boolean needShowProductCommentFragment(Aweme aweme) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void notifyMallBlockPopups(boolean z, String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void notifyMallPageVisibilityChange(FragmentActivity activity, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void onClickToMall() {
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void onFeedAnchorClick(Context context, Aweme aweme, SimplePromotion simplePromotion, boolean z, String enterFrom, String enterMethod, String carrierType, long j, String str, String entranceForm, JSONObject jSONObject, String str2, C1025820cgz c1025820cgz, Function0<Unit> function0, OnShowHeightChangeListener onShowHeightChangeListener, int i, String str3, View view, Boolean bool, Fragment fragment, String str4) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(carrierType, "carrierType");
        Intrinsics.checkNotNullParameter(entranceForm, "entranceForm");
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void onFeedMallAnchorClick(Activity activity, String scheme) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(scheme, "scheme");
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void onInnerVideoProductCardClick(Context context, Aweme aweme, String str, String str2, String str3, boolean z, String enterFrom, String enterMethod, String str4, String entranceForm, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(entranceForm, "entranceForm");
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void onMallRouterHandle(Bundle bundle, Map<String, Object> extraParams) {
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public Object onReceiveMessage(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void onTrimMemory(int i) {
    }

    public void onTuwenAnchorClick(C1026330cho params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    public void onTuwenAnchorShow(C1026330cho params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    public void onVideoAnchorClick(C1026340chp param, InterfaceC2238708j8<C21629419e5> interfaceC2238708j8) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    public void onVideoAnchorShow(C1026340chp param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void openCommerceRouterSchema(Activity context, String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
    }

    public void openRN(String str, Map<String, String> options, Context context) {
        Intrinsics.checkNotNullParameter(options, "options");
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void openTaobao(Context fromAct, String str, String str2, String str3, String str4, String str5, String str6, Function2<? super Boolean, ? super Boolean, Unit> function2) {
        Intrinsics.checkNotNullParameter(fromAct, "fromAct");
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void openThirdPlatform(Activity activity, C1042500d7t thirdParam) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(thirdParam, "thirdParam");
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void openThirdPlatformFromLive(Activity activity, String url, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void openWithRifle(Context context, String url, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void parseCommerceSetting(JSONObject jSONObject) {
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void postGrassEvent(String eventKey) {
        Intrinsics.checkNotNullParameter(eventKey, "eventKey");
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void preInitECSdk() {
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void prefetchMallApis(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void preloadLayout(Context context, List<Integer> layoutResId, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(layoutResId, "layoutResId");
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void preloadMultiTabMallLayout(Context context) {
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void preloadPdpBySchema(Context context, String schema) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
    }

    public void preloadPluginClassOnScene() {
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void preloadShopFromAD(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void registerABSDKSettings() {
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void registerECFeedCardEvent() {
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void registerEcomTopTabMallActionRecordTabEvent() {
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void registerLeafCategoriesEvent() {
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void registerLoadMallBottomTabEvent() {
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void registerPitayaGrassEvent() {
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void registerPitayaPredictEnterMall() {
    }

    public void registerPitayaPushHandler() {
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void registerPitayaShopFeedsAnchorPreloadEvent() {
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void releaseMallDataEngine(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void removeFractionListener(Function2<? super String, ? super Float, Unit> listener, Function2<? super String, ? super Integer, Unit> function2, Function1<? super String, Unit> function1, Function1<? super String, Unit> function12, Function1<? super String, Unit> function13, Function1<? super String, Unit> function14, Function2<? super String, ? super String, Unit> function22) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void reportAndRemoveDurationMonitor(String str) {
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void reportPluginInstallTime(String scene, long j, boolean z) {
        Intrinsics.checkNotNullParameter(scene, "scene");
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void requestForShoppingAccess(Context context, String enterFrom) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
    }

    public void resetBubbleInfoGlobalTime() {
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void runMallSubsidyBootPreTask(String str, String str2, boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void runMallSubsidyNaRedirectPreTask(String str) {
    }

    public void saveMallRedPointData(Integer num, String bizId, String componentId, String source, Function1<? super Integer, Unit> function1) {
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(source, "source");
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void saveShopFeedsAnchorReqParam(Context context, Aweme aweme, SimplePromotion simplePromotion, String str, String str2, String sceneId, String str3) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(sceneId, "sceneId");
    }

    public void schemaToStorePage(Activity fromAct, String str, String str2, String str3, String str4, String str5, long j, String str6, String str7, String str8, String str9) {
        Intrinsics.checkNotNullParameter(fromAct, "fromAct");
    }

    public void schemaToStoreV3Page(Activity fromAct, String str, String str2, String str3, String str4, long j, String str5, String str6, String str7, String str8) {
        Intrinsics.checkNotNullParameter(fromAct, "fromAct");
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void setCommerceHybridListModel(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void setECKolVideoListModel(String str) {
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void setECommerceListModel(String str) {
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void setLawHintShowed(long j) {
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void setReplaceToBottomMallTab(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void setReplaceToTopMallTab(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void setSearchSimilarProductSettings(Context context, boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void shopFeedsAnchorSetMOnInternalEventListener(Object obj, InterfaceC2238708j8<C21629419e5> interfaceC2238708j8) {
    }

    public boolean shouldShowShopRichAnchor(Aweme aweme) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void showAnchorBubble(RemoteImageView view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void showAwemeDetailLynxWidget(Context context, String taskRequestParams, Function1<? super JSONObject, Unit> function1, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(taskRequestParams, "taskRequestParams");
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public boolean showECAnchor(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void showGallery(Context context, int i, int i2, List<String> sourceImageList, List<String> thumbnailImageList, List<String> titleList, boolean z, boolean z2, Function1<? super Integer, Unit> pageChangeCB, Function1<? super Integer, Unit> dismissCB) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sourceImageList, "sourceImageList");
        Intrinsics.checkNotNullParameter(thumbnailImageList, "thumbnailImageList");
        Intrinsics.checkNotNullParameter(titleList, "titleList");
        Intrinsics.checkNotNullParameter(pageChangeCB, "pageChangeCB");
        Intrinsics.checkNotNullParameter(dismissCB, "dismissCB");
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public boolean showMallTeachPopupWindow(String scene, String mallSchema) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(mallSchema, "mallSchema");
        return false;
    }

    public void showSearchSimilarAuthorizationDialog(Context context, String str) {
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public String showTaskBanner(Context context, Map<String, ? extends Object> map, FrameLayout frameLayout) {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void startOrStopMetricDurationMonitor(boolean z, String str, String metricName) {
        Intrinsics.checkNotNullParameter(metricName, "metricName");
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void startShopCollectionActivity(Context context, String currentPromotionId, String str, String userId, String secUid, String str2, Long l, JSONObject metaParam) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(currentPromotionId, "currentPromotionId");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        Intrinsics.checkNotNullParameter(metaParam, "metaParam");
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void tryCheckRealName(Context context, String enterFrom, String enterMethod, InterfaceC1042690d8C interfaceC1042690d8C) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void tryCloseInnerPage(String str) {
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public boolean twoHopPageRedirect(Context context, String str, Uri uri, boolean z, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(context, "context");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void unRegisterMallPitaya() {
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public void verifyABtestAnchor() {
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public IMallBubbleService getMallBubbleService() {
        return C2209631BTi.LIZIZ;
    }

    public InterfaceC1026410chw createFollowStoreFragment() {
        return new InterfaceC1026410chw() { // from class: X.0cha
        };
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public Fragment createMallEntranceFragment() {
        return new Fragment();
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public InterfaceC1271760j5f generateRegisterRouter() {
        return new InterfaceC1271760j5f() { // from class: X.0chW
            @Override // X.InterfaceC1271760j5f
            public final boolean LIZ(Activity activity, View view, String str) {
                return false;
            }

            @Override // X.InterfaceC1271760j5f
            public final boolean LIZIZ(Activity activity, String str) {
                return false;
            }

            @Override // X.InterfaceC1271760j5f
            public final boolean open(String str) {
                return false;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public InterfaceC1277160jEN getAppLifecycleObserver() {
        return new InterfaceC1277160jEN() { // from class: X.0chb
            @Override // X.InterfaceC1277160jEN
            public final void onAppEnterBackGround() {
            }

            @Override // X.InterfaceC1277160jEN
            public final void onAppEnterForeground() {
            }

            @Override // X.InterfaceC1277160jEN
            public final void onMainActivityResumed() {
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public InterfaceC1271570j5M getCommerceRoutes() {
        return new InterfaceC1271570j5M() { // from class: X.0chX
            @Override // X.InterfaceC1271570j5M
            public final boolean LIZ(Uri uri) {
                return false;
            }

            @Override // X.InterfaceC1271570j5M
            public final boolean LIZIZ(String str) {
                return false;
            }

            @Override // X.InterfaceC1271570j5M
            public final boolean LIZJ(Uri uri) {
                return false;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public InterfaceC546080LNb getECAwemeListModelListener() {
        return new InterfaceC546080LNb() { // from class: X.0LNe
            @Override // X.InterfaceC546080LNb
            public final void LIZ(List<? extends Aweme> awemes, boolean z, FeedParam feedParam) {
                Intrinsics.checkNotNullParameter(awemes, "awemes");
                Intrinsics.checkNotNullParameter(feedParam, "feedParam");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public InterfaceC1026540ci9 getECPlayerControllerService() {
        return new InterfaceC1026540ci9() { // from class: X.0chS
            @Override // X.InterfaceC1026540ci9
            public final boolean LIZ(InterfaceC1668770tQ0 interfaceC1668770tQ0, Aweme aweme, FragmentManager fragmentManager, String str) {
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return false;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public InterfaceC1351100l9d getECShareMonitorService() {
        return new InterfaceC1351100l9d() { // from class: X.0cjv
            @Override // X.InterfaceC1351100l9d
            public final void LIZ(Map logMap) {
                Intrinsics.checkNotNullParameter(logMap, "logMap");
            }

            @Override // X.InterfaceC1351100l9d
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC1351100l9d
            public final void LIZJ(Map logMap) {
                Intrinsics.checkNotNullParameter(logMap, "logMap");
            }

            @Override // X.InterfaceC1351100l9d
            public final void beginMetric(String monitorName, String name) {
                Intrinsics.checkNotNullParameter(monitorName, "monitorName");
                Intrinsics.checkNotNullParameter(name, "name");
            }

            @Override // X.InterfaceC1351100l9d
            public final void createDurationMonitor(String monitorName, String eventName) {
                Intrinsics.checkNotNullParameter(monitorName, "monitorName");
                Intrinsics.checkNotNullParameter(eventName, "eventName");
            }

            @Override // X.InterfaceC1351100l9d
            public final void endMetric(String monitorName, String name) {
                Intrinsics.checkNotNullParameter(monitorName, "monitorName");
                Intrinsics.checkNotNullParameter(name, "name");
            }

            @Override // X.InterfaceC1351100l9d
            public final void endMetricWhenNetError(String monitorName, String name) {
                Intrinsics.checkNotNullParameter(monitorName, "monitorName");
                Intrinsics.checkNotNullParameter(name, "name");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public Map<String, String> getGrassLogParams() {
        return MapsKt__MapsKt.emptyMap();
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public HashSet<String> getInstantCommonAnchorAIdCache() {
        return new HashSet<>();
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public List<Class<? extends Activity>> getLivePlayActivityClass() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public /* bridge */ /* synthetic */ BaseComponent getMPFMallComponent() {
        return (BaseComponent) m816getMPFMallComponent();
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public InterfaceC19403410ov getProductCardService() {
        return new InterfaceC19403410ov() { // from class: X.0chc
            @Override // X.InterfaceC19403410ov
            public final StatusResponse LIZ() {
                return null;
            }

            @Override // X.InterfaceC19403410ov
            public final boolean LIZIZ() {
                return false;
            }

            @Override // X.InterfaceC19403410ov
            public final StatusResponse LIZJ(String str, boolean z) {
                return null;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public InterfaceC1027710ck2 getProductCommentService() {
        return new InterfaceC1027710ck2() { // from class: X.0chR
            @Override // X.InterfaceC1027710ck2
            public final void LIZ(Context context, Bundle bundle) {
            }

            @Override // X.InterfaceC1027710ck2
            public final InterfaceC1050640dL1 LIZIZ(Fragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return null;
            }

            @Override // X.InterfaceC1027710ck2
            public final InterfaceC1060610db6 LIZJ(ViewGroup parent) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                return null;
            }
        };
    }

    public InterfaceC1026400chv getProfileFoldableMsgService() {
        return new InterfaceC1026400chv() { // from class: X.0chd
        };
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public InterfaceC19407610pb getProfileMallCardEntryService() {
        return new InterfaceC19407610pb() { // from class: X.10Qp
            @Override // X.InterfaceC19407610pb
            public final /* synthetic */ boolean LJIIIIZZ() {
                return false;
            }

            @Override // X.InterfaceC19407610pb
            public final InterfaceC19408910po LIZJ(C19408410pj c19408410pj, IProfileCardEntryView iProfileCardEntryView, FragmentActivity fragmentActivity) {
                return new InterfaceC19408910po() { // from class: X.10Qo
                    @Override // X.InterfaceC19408910po
                    public final /* synthetic */ void LIZ(IProfileCardEntryView iProfileCardEntryView2, boolean z, boolean z2) {
                    }

                    @Override // X.InterfaceC19408910po
                    public final /* synthetic */ Object LIZLLL(C19408410pj c19408410pj2, CardReportEvent cardReportEvent) {
                        return null;
                    }

                    @Override // X.InterfaceC19408910po
                    public final /* synthetic */ void LJ(C19408410pj c19408410pj2, C19411410qD c19411410qD) {
                    }

                    @Override // X.InterfaceC19408910po
                    public final /* synthetic */ boolean LJFF(C19408410pj c19408410pj2, IProfileCardEntryView iProfileCardEntryView2, FragmentActivity fragmentActivity2) {
                        return false;
                    }

                    @Override // X.InterfaceC19408910po
                    public final /* synthetic */ void LJI(C19408410pj c19408410pj2, C19411410qD c19411410qD) {
                    }

                    @Override // X.InterfaceC19408910po
                    public final /* synthetic */ void LJII(C19408410pj c19408410pj2, IProfileCardEntryView iProfileCardEntryView2, boolean z) {
                    }

                    @Override // X.InterfaceC19408910po
                    public final /* synthetic */ void LJIIIZ(C19408410pj c19408410pj2, IProfileCardEntryView iProfileCardEntryView2, boolean z, boolean z2, int i) {
                    }

                    @Override // X.InterfaceC19408910po
                    public final /* synthetic */ void LJIIJ(IProfileCardEntryView iProfileCardEntryView2) {
                    }

                    @Override // X.InterfaceC19408910po
                    public final void LIZIZ(IProfileCardEntryView iProfileCardEntryView2, C19408410pj c19408410pj2) {
                        iProfileCardEntryView2.LIZJ(c19408410pj2);
                    }
                };
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public InterfaceC19407610pb getProfileOrderCardEntryService() {
        return new InterfaceC19407610pb() { // from class: X.10Qr
            @Override // X.InterfaceC19407610pb
            public final /* synthetic */ boolean LJIIIIZZ() {
                return false;
            }

            @Override // X.InterfaceC19407610pb
            public final InterfaceC19408910po LIZJ(C19408410pj c19408410pj, IProfileCardEntryView iProfileCardEntryView, FragmentActivity fragmentActivity) {
                return new InterfaceC19408910po() { // from class: X.10Qq
                    @Override // X.InterfaceC19408910po
                    public final /* synthetic */ void LIZ(IProfileCardEntryView iProfileCardEntryView2, boolean z, boolean z2) {
                    }

                    @Override // X.InterfaceC19408910po
                    public final /* synthetic */ Object LIZLLL(C19408410pj c19408410pj2, CardReportEvent cardReportEvent) {
                        return null;
                    }

                    @Override // X.InterfaceC19408910po
                    public final /* synthetic */ void LJ(C19408410pj c19408410pj2, C19411410qD c19411410qD) {
                    }

                    @Override // X.InterfaceC19408910po
                    public final /* synthetic */ boolean LJFF(C19408410pj c19408410pj2, IProfileCardEntryView iProfileCardEntryView2, FragmentActivity fragmentActivity2) {
                        return false;
                    }

                    @Override // X.InterfaceC19408910po
                    public final /* synthetic */ void LJI(C19408410pj c19408410pj2, C19411410qD c19411410qD) {
                    }

                    @Override // X.InterfaceC19408910po
                    public final /* synthetic */ void LJII(C19408410pj c19408410pj2, IProfileCardEntryView iProfileCardEntryView2, boolean z) {
                    }

                    @Override // X.InterfaceC19408910po
                    public final /* synthetic */ void LJIIIZ(C19408410pj c19408410pj2, IProfileCardEntryView iProfileCardEntryView2, boolean z, boolean z2, int i) {
                    }

                    @Override // X.InterfaceC19408910po
                    public final /* synthetic */ void LJIIJ(IProfileCardEntryView iProfileCardEntryView2) {
                    }

                    @Override // X.InterfaceC19408910po
                    public final void LIZIZ(IProfileCardEntryView iProfileCardEntryView2, C19408410pj c19408410pj2) {
                        iProfileCardEntryView2.LIZJ(c19408410pj2);
                    }
                };
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public InterfaceC1026840cid getSettingPageService() {
        return new InterfaceC1026840cid() { // from class: X.0chU
            @Override // X.InterfaceC1026840cid
            public final void LIZ(Activity context, CommonItemView itemView) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(itemView, "itemView");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public InterfaceC1350730l92 getShareBeforeReturnService() {
        return new InterfaceC1350730l92() { // from class: X.15nB
            @Override // X.InterfaceC1350730l92
            public final void LIZ(Function3 dialogCallBack, Context context, Schema schema, String type, String tag, String command) {
                Intrinsics.checkNotNullParameter(type, "type");
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(command, "command");
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(dialogCallBack, "dialogCallBack");
            }

            @Override // X.InterfaceC1350730l92
            public final void LIZIZ(Schema schema, String type, String tag, String command, Context context, String clipStr, Function5<? super Boolean, ? super Boolean, ? super AppCompatDialog, ? super Boolean, ? super String, Unit> dialogCallBack) {
                Intrinsics.checkNotNullParameter(type, "type");
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(command, "command");
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(clipStr, "clipStr");
                Intrinsics.checkNotNullParameter(dialogCallBack, "dialogCallBack");
            }

            @Override // X.InterfaceC1350730l92
            public final void LIZJ(Context context, CommerceService$gotoGoodDetailPage$startAnchorV3$1 JumpToOriginTragetScene, Function0 function0, Map map, String promotionId, String str, String str2, String str3, JSONObject jSONObject, String originUrl, String newTargetSchema, String productId) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(JumpToOriginTragetScene, "JumpToOriginTragetScene");
                Intrinsics.checkNotNullParameter(promotionId, "promotionId");
                Intrinsics.checkNotNullParameter(originUrl, "originUrl");
                Intrinsics.checkNotNullParameter(newTargetSchema, "newTargetSchema");
                Intrinsics.checkNotNullParameter(productId, "productId");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public InterfaceC1028550clO getShareBeforeShareService() {
        return new InterfaceC1028550clO() { // from class: X.0clK
            @Override // X.InterfaceC1028550clO
            public final void LIZ(String shareContent, Bundle requestBundle, SharePackage sharePackage, Function1<? super SharePackage, Unit> function1) {
                Intrinsics.checkNotNullParameter(shareContent, "shareContent");
                Intrinsics.checkNotNullParameter(requestBundle, "requestBundle");
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            }

            @Override // X.InterfaceC1028550clO
            public final boolean LIZIZ(Object data) {
                Intrinsics.checkNotNullParameter(data, "data");
                return false;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public C0W64 getShareEventDataService() {
        return new C0W64() { // from class: X.0chV
            @Override // X.C0W64
            public final String LIZ(Aweme aweme) {
                return null;
            }

            @Override // X.C0W64
            public final String LJII(Aweme aweme) {
                return null;
            }

            @Override // X.C0W64
            public final String LJIIJJI(Aweme aweme) {
                return "";
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public InterfaceC1846640y2t getShareExperimentService() {
        return new InterfaceC1846640y2t() { // from class: X.0che
            @Override // X.InterfaceC1846640y2t
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC1846640y2t
            public final boolean LIZIZ() {
                return false;
            }

            @Override // X.InterfaceC1846640y2t
            public final boolean LIZJ() {
                return false;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public InterfaceC20666515nA getShareService() {
        return new InterfaceC20666515nA() { // from class: X.0cvW
            @Override // X.InterfaceC20666515nA
            public final Map<String, String> LIZ(String str, String itemType) {
                Intrinsics.checkNotNullParameter(itemType, "itemType");
                return null;
            }

            @Override // X.InterfaceC20666515nA
            public final void LIZIZ(IMContact imList, String str, String shareItemType, String str2) {
                Intrinsics.checkNotNullParameter(shareItemType, "shareItemType");
                Intrinsics.checkNotNullParameter(imList, "imList");
            }

            @Override // X.InterfaceC20666515nA
            public final void LIZJ(String shareContent, String shareObject, boolean z, JSONObject jSONObject) {
                Intrinsics.checkNotNullParameter(shareContent, "shareContent");
                Intrinsics.checkNotNullParameter(shareObject, "shareObject");
            }

            @Override // X.InterfaceC20666515nA
            public final String LIZLLL(Object data, String str, String str2) {
                Intrinsics.checkNotNullParameter(data, "data");
                return null;
            }

            @Override // X.InterfaceC20666515nA
            public final boolean LJ() {
                return false;
            }

            @Override // X.InterfaceC20666515nA
            public final boolean LJFF() {
                return false;
            }

            @Override // X.InterfaceC20666515nA
            public final void LJI(int i, String str, String shareContentType, String str2, String conversationId) {
                Intrinsics.checkNotNullParameter(shareContentType, "shareContentType");
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
            }

            @Override // X.InterfaceC20666515nA
            public final void LJII(Schema schema, String shareObject, String command, Map<String, String> map, String clipStr) {
                Intrinsics.checkNotNullParameter(schema, "schema");
                Intrinsics.checkNotNullParameter(shareObject, "shareObject");
                Intrinsics.checkNotNullParameter(command, "command");
                Intrinsics.checkNotNullParameter(clipStr, "clipStr");
            }

            @Override // X.InterfaceC20666515nA
            public final void LJIIIIZZ(String str, String shareItemType, String shareType, String shareObject, String str2, List<? extends IMContact> list) {
                Intrinsics.checkNotNullParameter(shareItemType, "shareItemType");
                Intrinsics.checkNotNullParameter(shareType, "shareType");
                Intrinsics.checkNotNullParameter(shareObject, "shareObject");
            }

            @Override // X.InterfaceC20666515nA
            public final String LJIIIZ(int i, Long l, String url, String str, String shareContentType) {
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(shareContentType, "shareContentType");
                return url;
            }

            @Override // X.InterfaceC20666515nA
            public final boolean LJIIJ() {
                return false;
            }

            @Override // X.InterfaceC20666515nA
            public final Uri LJIIJJI(Uri uri) {
                return uri;
            }

            @Override // X.InterfaceC20666515nA
            public final String LJIIL(Schema schema, String shareObject, String command) {
                Intrinsics.checkNotNullParameter(schema, "schema");
                Intrinsics.checkNotNullParameter(shareObject, "shareObject");
                Intrinsics.checkNotNullParameter(command, "command");
                return null;
            }

            @Override // X.InterfaceC20666515nA
            public final String LJIILIIL(Schema schema, String url, String shareObject, String command) {
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(schema, "schema");
                Intrinsics.checkNotNullParameter(shareObject, "shareObject");
                Intrinsics.checkNotNullParameter(command, "command");
                return url;
            }

            @Override // X.InterfaceC20666515nA
            public final void LJIILJJIL(Schema schema, String shareObject, String command, Map<String, String> map) {
                Intrinsics.checkNotNullParameter(schema, "schema");
                Intrinsics.checkNotNullParameter(shareObject, "shareObject");
                Intrinsics.checkNotNullParameter(command, "command");
            }

            @Override // X.InterfaceC20666515nA
            public final IShareShoppingDialog LJIILL(Context context, Schema schema, String type, String tag, String command) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(type, "type");
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(command, "command");
                return null;
            }

            @Override // X.InterfaceC20666515nA
            public final void LJIILLIIL(String str) {
            }

            @Override // X.InterfaceC20666515nA
            public final void LJIIZILJ(Schema schema, String shareObject, String command, Map<String, String> map) {
                Intrinsics.checkNotNullParameter(schema, "schema");
                Intrinsics.checkNotNullParameter(shareObject, "shareObject");
                Intrinsics.checkNotNullParameter(command, "command");
            }

            @Override // X.InterfaceC20666515nA
            public final String LJIJ(int i) {
                return "";
            }

            @Override // X.InterfaceC20666515nA
            public final boolean LJIJI() {
                return false;
            }

            @Override // X.InterfaceC20666515nA
            public final void LJIJJ(String eventName, Map<String, String> params) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // X.InterfaceC20666515nA
            public final void LJIJJLI(int i, String str, String shareContentType, String str2, String conversationId) {
                Intrinsics.checkNotNullParameter(shareContentType, "shareContentType");
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
            }

            @Override // X.InterfaceC20666515nA
            public final void LJIL(int i, String str, Map map) {
            }

            @Override // X.InterfaceC20666515nA
            public final String LJJ(int i, String str) {
                return null;
            }

            @Override // X.InterfaceC20666515nA
            public final JSONObject LJJI(Schema schema, String shareObject, String command) {
                Intrinsics.checkNotNullParameter(schema, "schema");
                Intrinsics.checkNotNullParameter(shareObject, "shareObject");
                Intrinsics.checkNotNullParameter(command, "command");
                return null;
            }

            @Override // X.InterfaceC20666515nA
            public final String LJJIFFI(int i, String str, String shareContentType, Long l) {
                Intrinsics.checkNotNullParameter(shareContentType, "shareContentType");
                return null;
            }

            @Override // X.InterfaceC20666515nA
            public final String LJJII(int i, String url) {
                Intrinsics.checkNotNullParameter(url, "url");
                return url;
            }

            @Override // X.InterfaceC20666515nA
            public final void reportAnchorV4ShareClick(Object obj, String str, String str2, Boolean bool) {
            }

            @Override // X.InterfaceC20666515nA
            public final void reportECShareClick(Object obj, String str, String str2) {
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public InterfaceC19407610pb getShopWindowCardEntryService() {
        return new InterfaceC19407610pb() { // from class: X.10Qt
            @Override // X.InterfaceC19407610pb
            public final /* synthetic */ boolean LJIIIIZZ() {
                return false;
            }

            @Override // X.InterfaceC19407610pb
            public final InterfaceC19408910po LIZJ(C19408410pj c19408410pj, IProfileCardEntryView iProfileCardEntryView, FragmentActivity fragmentActivity) {
                return new InterfaceC19408910po() { // from class: X.10Qs
                    @Override // X.InterfaceC19408910po
                    public final /* synthetic */ void LIZ(IProfileCardEntryView iProfileCardEntryView2, boolean z, boolean z2) {
                    }

                    @Override // X.InterfaceC19408910po
                    public final /* synthetic */ Object LIZLLL(C19408410pj c19408410pj2, CardReportEvent cardReportEvent) {
                        return null;
                    }

                    @Override // X.InterfaceC19408910po
                    public final /* synthetic */ void LJ(C19408410pj c19408410pj2, C19411410qD c19411410qD) {
                    }

                    @Override // X.InterfaceC19408910po
                    public final /* synthetic */ boolean LJFF(C19408410pj c19408410pj2, IProfileCardEntryView iProfileCardEntryView2, FragmentActivity fragmentActivity2) {
                        return false;
                    }

                    @Override // X.InterfaceC19408910po
                    public final /* synthetic */ void LJI(C19408410pj c19408410pj2, C19411410qD c19411410qD) {
                    }

                    @Override // X.InterfaceC19408910po
                    public final /* synthetic */ void LJII(C19408410pj c19408410pj2, IProfileCardEntryView iProfileCardEntryView2, boolean z) {
                    }

                    @Override // X.InterfaceC19408910po
                    public final /* synthetic */ void LJIIIZ(C19408410pj c19408410pj2, IProfileCardEntryView iProfileCardEntryView2, boolean z, boolean z2, int i) {
                    }

                    @Override // X.InterfaceC19408910po
                    public final /* synthetic */ void LJIIJ(IProfileCardEntryView iProfileCardEntryView2) {
                    }

                    @Override // X.InterfaceC19408910po
                    public final void LIZIZ(IProfileCardEntryView iProfileCardEntryView2, C19408410pj c19408410pj2) {
                        iProfileCardEntryView2.LIZJ(c19408410pj2);
                    }
                };
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public List<IInterceptor> getShoppingInterceptor() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public boolean getTabMallTheme() {
        return TiktokSkinHelper.isNightMode();
    }

    public Map<String, String> getVideoGuideMallData() {
        return MapsKt__MapsKt.emptyMap();
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public Map<String, String> getVideoGuideMallForInflowFeed() {
        return new LinkedHashMap();
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public boolean isTabMallBottomBarTheme() {
        return TiktokSkinHelper.isNightMode();
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public InterfaceC1028590clS createPicGoodsAnchorView(ViewGroup view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return null;
    }

    public InterfaceC1026350chq createShopRichAnchorView(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public InterfaceC1354870lFi generateProductNavView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public Map<String, String> getCommerceEventParams(Aweme aweme) {
        return new LinkedHashMap();
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public Map<String, String> getMallMarketingRequestQueryWithParams(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        return new LinkedHashMap();
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public Map<String, Object> handleMallSchema(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return new LinkedHashMap();
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public Map<String, String> getGrassParams(String jumpMallMethod, String enterFrom) {
        Intrinsics.checkNotNullParameter(jumpMallMethod, "jumpMallMethod");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        return MapsKt__MapsKt.emptyMap();
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.ICommerceService
    public InterfaceC1668770tQ0 getECVideoViewHolder(Context context, Fragment fragment, View view, final FrameLayout frameLayout, final FrameLayout frameLayout2, int i, FeedParam feedParam, String str, Object obj) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new InterfaceC1668770tQ0() { // from class: X.0Uep
            @Override // X.InterfaceC1668770tQ0
            public final void LIZIZ(float f) {
            }

            @Override // X.InterfaceC1668770tQ0
            public final void LIZJ(int i2, Aweme aweme) {
            }

            @Override // X.InterfaceC1668770tQ0
            public final void LIZLLL(Function1<? super Boolean, Unit> callback) {
                Intrinsics.checkNotNullParameter(callback, "callback");
            }

            @Override // X.InterfaceC1668770tQ0
            public final void LJ(int i2) {
            }

            @Override // X.InterfaceC1668770tQ0
            public final void LJFF() {
            }

            @Override // X.InterfaceC1668770tQ0
            public final void LJI() {
            }

            @Override // X.InterfaceC1668770tQ0
            public final void LJII(Aweme aweme) {
            }

            @Override // X.InterfaceC1668770tQ0
            public final void LJIIIIZZ(View view2, C0UZ6 feedStarAtlasVisible) {
                Intrinsics.checkNotNullParameter(feedStarAtlasVisible, "feedStarAtlasVisible");
            }

            @Override // X.InterfaceC1668770tQ0
            public final void doAdaptation() {
            }

            @Override // X.InterfaceC1668770tQ0
            public final void enterDislikeMode(boolean z) {
            }

            @Override // X.InterfaceC1668770tQ0
            public final void onViewHolderUnSelected() {
            }

            @Override // X.InterfaceC1668770tQ0
            public final void openCleanMode(boolean z) {
            }

            @Override // X.InterfaceC1668770tQ0
            public final boolean isVisible() {
                FrameLayout frameLayout3 = frameLayout;
                if (frameLayout3 == null) {
                    return frameLayout2 == null ? false : false;
                }
                if (frameLayout3.getVisibility() != 0) {
                    return false;
                }
                return true;
            }
        };
    }
}
