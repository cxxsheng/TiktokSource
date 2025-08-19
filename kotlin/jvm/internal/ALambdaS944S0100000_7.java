package kotlin.jvm.internal;

import X.AbstractC333320CvH;
import X.AbstractC335230CyM;
import X.AbstractC339060DAv;
import X.C0CWZ;
import X.C0CYK;
import X.C0CZO;
import X.C0D0J;
import X.C0D0T;
import X.C0D3Q;
import X.C0DE8;
import X.C0DF7;
import X.C0DHV;
import X.C0DKI;
import X.C0DKJ;
import X.C0DN1;
import X.C0DNR;
import X.C0DO2;
import X.C0DO3;
import X.C0DO9;
import X.C0DOI;
import X.C0DYC;
import X.C0E05;
import X.C0E07;
import X.C0E09;
import X.C0E2U;
import X.C0E66;
import X.C0E67;
import X.C0E6D;
import X.C319600CXz;
import X.C322050Cd6;
import X.C324620ChF;
import X.C325750Cj4;
import X.C325760Cj5;
import X.C325770Cj6;
import X.C325920CjL;
import X.C326790Ckk;
import X.C326980Cl3;
import X.C327200ClP;
import X.C327490Cls;
import X.C327960Cmd;
import X.C328290CnA;
import X.C328700Cnp;
import X.C329170Coa;
import X.C330100Cq5;
import X.C331310Cs2;
import X.C331420CsD;
import X.C331740Csj;
import X.C332280Ctb;
import X.C332620Cu9;
import X.C333310CvG;
import X.C334620CxN;
import X.C334960Cxv;
import X.C334970Cxw;
import X.C335990Cza;
import X.C336210Czw;
import X.C337140D3l;
import X.C337150D3m;
import X.C337620D5h;
import X.C343730DSu;
import X.C344680DWl;
import X.C349580DgP;
import X.C349920Dgx;
import X.C351390DjK;
import X.C351400DjL;
import X.C351450DjQ;
import X.C351520DjX;
import X.C351820Dk1;
import X.C351870Dk6;
import X.C357010DsO;
import X.C357020DsP;
import X.C357030DsQ;
import X.C357050DsS;
import X.C357200Dsh;
import X.C357320Dst;
import X.C358600Dux;
import X.C360400Dxr;
import X.C361970E0y;
import X.InterfaceC321780Ccf;
import X.InterfaceC325790Cj8;
import X.InterfaceC325800Cj9;
import X.InterfaceC327380Clh;
import X.InterfaceC327630Cm6;
import X.InterfaceC329780CpZ;
import X.InterfaceC330420Cqb;
import X.InterfaceC333330CvI;
import X.InterfaceC362180E1t;
import X.InterfaceC363090E5g;
import Y.ACListenerS44S0100000_7;
import Y.ACallableS17S1200000_7;
import Y.AConsumerS95S0100000_7;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.RectF;
import android.net.Uri;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.Scroller;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.anchorv3.PdpTaskManager;
import com.bytedance.android.ec.core.buynow.BuyNowPerformanceOpt;
import com.bytedance.android.ec.core.data.Action;
import com.bytedance.android.ec.core.event.eventdumper.model.DumpedEventKey;
import com.bytedance.android.ec.core.event.eventdumper.model.DumpedEventParam;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.monitor.ECProcessMonitor;
import com.bytedance.android.ec.core.opt.asynctask.AsyncTaskKt;
import com.bytedance.android.ec.core.widget.DoubleColorBallStatusView;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import com.bytedance.android.ec.model.ECAdLogExtra;
import com.bytedance.android.ec.model.ECAdLogParams;
import com.bytedance.android.ec.model.inflowfeed.Promotion;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.ec.model.sku.SkuParams;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECEventService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ec.yata.common.perf.YataRefreshPerfMonitor;
import com.bytedance.android.ec.yata.common.protocol.data.DownLinkData;
import com.bytedance.android.ec.yata.common.protocol.data.DownLinkDataResponse;
import com.bytedance.android.ec.yata.event.ability.uplink.UplinkEventSubscribe;
import com.bytedance.android.ec.yata.store.core.YataReducersKt;
import com.bytedance.android.ecom.arch.slice.ISlice;
import com.bytedance.android.ecom.arch.slice.adapter.ISlcAdapterItem;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.bytedance.android.shopping.anchorv3.AnchorV3Param;
import com.bytedance.android.shopping.anchorv3.AnchorV3Starter;
import com.bytedance.android.shopping.anchorv3.dualstream.AnchorV3DualStreamActivity;
import com.bytedance.android.shopping.anchorv3.dualstream.AnchorV3DualStreamFragment;
import com.bytedance.android.shopping.anchorv3.dualstream.model.LoadState;
import com.bytedance.android.shopping.anchorv3.repository.api.AnchorV3PromotionRequestParam;
import com.bytedance.android.shopping.anchorv3.repository.api.PdpPackRequestParam;
import com.bytedance.android.shopping.anchorv3.repository.dto.PromotionRecommendResponse;
import com.bytedance.android.shopping.anchorv3.sku.SkuPanelHelperForSchema;
import com.bytedance.android.shopping.anchorv3.sku.SkuParam;
import com.bytedance.android.shopping.anchorv3.widget.AnchorV3SwipeRefreshLayout;
import com.bytedance.android.shopping.anchorv3.widget.FixedRecyclerView;
import com.bytedance.android.shopping.anchorv4.bottom.AddCartComponentAbility;
import com.bytedance.android.shopping.anchorv4.bottom.BottomButtonComponent;
import com.bytedance.android.shopping.anchorv4.bottom.BottomButtonMeta;
import com.bytedance.android.shopping.anchorv4.bottom.BottomButtonVO;
import com.bytedance.android.shopping.anchorv4.bottom.BuyComponent;
import com.bytedance.android.shopping.anchorv4.bottom.CollectComponent;
import com.bytedance.android.shopping.anchorv4.bottom.EnterCartComponent;
import com.bytedance.android.shopping.anchorv4.bottom.EnterCartComponentAbility;
import com.bytedance.android.shopping.anchorv4.bottom.IMComponent;
import com.bytedance.android.shopping.anchorv4.bottom.IMComponentAbility;
import com.bytedance.android.shopping.anchorv4.bottomnav.BottomNavVO;
import com.bytedance.android.shopping.anchorv4.components.PdpPendantHandler;
import com.bytedance.android.shopping.anchorv4.components.PendantsComponentVO;
import com.bytedance.android.shopping.anchorv4.components.ShopFloatEntryVO;
import com.bytedance.android.shopping.anchorv4.components.SmallVideoWindowVO;
import com.bytedance.android.shopping.anchorv4.components.TabBindAndScrollReactComponent;
import com.bytedance.android.shopping.anchorv4.components.TopGuideGaussComponent;
import com.bytedance.android.shopping.anchorv4.components.topbanner.HalfStrandVO;
import com.bytedance.android.shopping.anchorv4.containers.AnchorV4Activity;
import com.bytedance.android.shopping.anchorv4.containers.AnchorV4Fragment;
import com.bytedance.android.shopping.anchorv4.containers.page.BaseProductDetailPage;
import com.bytedance.android.shopping.anchorv4.containers.page.FullScreenProductDetailPage;
import com.bytedance.android.shopping.anchorv4.containers.page.HalfScreenProductDetailPage;
import com.bytedance.android.shopping.anchorv4.data.AnchorV4Repository;
import com.bytedance.android.shopping.anchorv4.data.FindSameSource;
import com.bytedance.android.shopping.anchorv4.dto.PackResponseDTO;
import com.bytedance.android.shopping.anchorv4.dto.ScrollNode;
import com.bytedance.android.shopping.anchorv4.dto.business.GalleryConfig;
import com.bytedance.android.shopping.anchorv4.dto.business.GalleryPendants;
import com.bytedance.android.shopping.anchorv4.dto.business.GallerySliceVisibilityConfig;
import com.bytedance.android.shopping.anchorv4.dto.business.GalleryVO;
import com.bytedance.android.shopping.anchorv4.dto.business.HeadMoreVideo;
import com.bytedance.android.shopping.anchorv4.floatwidget.pendantContainer.PendantContainerVO;
import com.bytedance.android.shopping.anchorv4.floatwidget.replay.PlayBackEntryVO;
import com.bytedance.android.shopping.anchorv4.helper.GlobalActionHandler;
import com.bytedance.android.shopping.anchorv4.params.AnchorV4Param;
import com.bytedance.android.shopping.anchorv4.params.V4NativeParams;
import com.bytedance.android.shopping.anchorv4.schemav2.PdpStarter;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4State;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.anchorv4.voavhs.AnchorV4Adapter;
import com.bytedance.android.shopping.anchorv4.voavhs.head.gallery.AnchorV4PhotoWithTitleVH;
import com.bytedance.android.shopping.anchorv4.voavhs.head.smallmode.TransSmallComponent;
import com.bytedance.android.shopping.anchorv4.voavhs.headgausee.HeadGaussRecyclerView;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.AnchorV4HeadV2VO;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.HeaderContentModel;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.HeaderMediaModel;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery.GalleryCompatAdapter;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery.GalleryLayerItemStateManager;
import com.bytedance.android.shopping.api.anchorv3.ECLogExtraData;
import com.bytedance.android.shopping.api.anchorv3.PdpCustomizableParams;
import com.bytedance.android.shopping.api.sku.ISkuStandardCallBack;
import com.bytedance.android.shopping.buynow.controller.CheckPayStatusController;
import com.bytedance.android.shopping.collect.container.CollectYataFragment;
import com.bytedance.android.shopping.collect.container.CollectYataQueryFrom;
import com.bytedance.android.shopping.collect.controller.CollectYataStatusController;
import com.bytedance.android.shopping.collect.monitor.duration.CollectYataFirstScreenDurationMonitor;
import com.bytedance.android.shopping.collect.monitor.duration.CollectYataFirstScreenPoint;
import com.bytedance.android.shopping.collect.repo.CollectYataQueryFetcher;
import com.bytedance.android.shopping.collect.util.CollectCommonLog;
import com.bytedance.android.shopping.feed.enumeration.GoodPriceCardOrStripType;
import com.bytedance.android.shopping.feed.event.FeedProductEventTracker;
import com.bytedance.android.shopping.feed.fragment.ProductFeedContentFragment;
import com.bytedance.android.shopping.feed.view.InnerFeedPageRightWidget;
import com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel;
import com.bytedance.android.shopping.inflow.product.ProductFeedFragment;
import com.bytedance.android.shopping.inflow.theme.ThemeFeedFragment;
import com.bytedance.android.shopping.inflow.theme.ui.ThemeFeedCardAdapter;
import com.bytedance.android.shopping.new_cart.components.CartEventCenterComponent;
import com.bytedance.android.shopping.new_cart.container.CartDialogFragment;
import com.bytedance.android.shopping.new_cart.container.CartFragment;
import com.bytedance.android.shopping.new_cart.container.NewCartActivity;
import com.bytedance.android.shopping.new_cart.viewmodel.CartViewModel;
import com.bytedance.android.shopping.new_cart.widgets.nest.CartLinkedScrollViewV2;
import com.bytedance.android.shopping.order.PreviewPanelFragment;
import com.bytedance.android.shopping.order.PublishUtil;
import com.bytedance.android.shopping.orderlist.common.monitor.error.OrderCommonErrorMonitorKt;
import com.bytedance.android.shopping.orderlist.common.monitor.firstscreen.FirstScreenPoint;
import com.bytedance.android.shopping.orderlist.common.monitor.firstscreen.OrderCommonFirstScreenMonitor;
import com.bytedance.android.shopping.orderlist.common.utils.OrderCommonLog;
import com.bytedance.android.shopping.orderlist.list.container.OrderListFragment;
import com.bytedance.android.shopping.orderlist.list.container.OrderListRefreshHelper;
import com.bytedance.android.shopping.orderlist.list.container.OrderListRequestType;
import com.bytedance.android.shopping.orderlist.list.container.OrderListStickyController;
import com.bytedance.android.shopping.orderlist.list.network.OrderListRequestViewModel;
import com.bytedance.android.shopping.orderlist.list.widget.headrefresh.OrderListHeadRefreshHelper;
import com.bytedance.android.shopping.orderlist.list.widget.headrefresh.OrderListHeadRefreshLayout;
import com.bytedance.android.shopping.orderlist.list.widget.linkedlist.OrderListLinkedScrollView;
import com.bytedance.android.shopping.sameproduct.SameProductListFragment;
import com.bytedance.android.shopping.searchsimilar.SimilarProductFragment;
import com.bytedance.android.shopping.searchsimilar.model.SortRuleInfo;
import com.bytedance.android.shopping.searchsimilar.viewmodel.SimilarProductVM;
import com.bytedance.android.shopping.sku.common.monitor.duration.SkuYataFirstScreenDurationMonitor;
import com.bytedance.android.shopping.sku.common.monitor.duration.SkuYataFirstScreenPoint;
import com.bytedance.android.shopping.sku.common.utils.SkuCommonLog;
import com.bytedance.android.shopping.sku.inner.container.SkuYataFragment;
import com.bytedance.android.shopping.sku.inner.container.SkuYataSkeletonLoadingStatus;
import com.bytedance.android.shopping.sku.inner.controller.SkuYataStatusController;
import com.bytedance.android.shopping.sku.params.schema.SkuSchemaRouterHandler;
import com.bytedance.android.ui.ec.widget.loading.ECSloganLoadingAnimationView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.jedi.arch.IReceiver;
import com.bytedance.jedi.arch.IdentitySubscriber;
import com.bytedance.jedi.arch.ext.list.DiffableAdapter;
import com.bytedance.jedi.arch.ext.list.DistinctBoolean;
import com.bytedance.jedi.arch.ext.list.ListListener;
import com.bytedance.jedi.arch.ext.list.Payload;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.tabs.TabLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.Single;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public class ALambdaS944S0100000_7 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS944S0100000_7(C329170Coa c329170Coa, int i) {
        super(2);
        this.$t = i;
        this.l0 = c329170Coa;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS944S0100000_7(C332280Ctb c332280Ctb, int i) {
        super(2);
        this.$t = i;
        this.l0 = c332280Ctb;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS944S0100000_7(C334960Cxv c334960Cxv, int i) {
        super(2);
        this.$t = i;
        this.l0 = c334960Cxv;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS944S0100000_7(AbstractC335230CyM abstractC335230CyM, int i) {
        super(2);
        this.$t = i;
        this.l0 = abstractC335230CyM;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS944S0100000_7(AbstractC339060DAv abstractC339060DAv, AbstractC339060DAv<Object> abstractC339060DAv2) {
        super(2);
        this.$t = abstractC339060DAv2;
        this.l0 = abstractC339060DAv;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS944S0100000_7(C0DYC c0dyc, int i) {
        super(2);
        this.$t = i;
        this.l0 = c0dyc;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS944S0100000_7(ECBaseBridgeMethod.IReturn iReturn, int i) {
        super(2);
        this.$t = i;
        this.l0 = iReturn;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS944S0100000_7(AnchorV3Starter anchorV3Starter, int i) {
        super(2);
        this.$t = i;
        this.l0 = anchorV3Starter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS944S0100000_7(AnchorV3DualStreamActivity anchorV3DualStreamActivity, int i) {
        super(2);
        this.$t = i;
        this.l0 = anchorV3DualStreamActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS944S0100000_7(AnchorV3DualStreamFragment anchorV3DualStreamFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = anchorV3DualStreamFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS944S0100000_7(SkuParam skuParam, int i) {
        super(2);
        this.$t = i;
        this.l0 = skuParam;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS944S0100000_7(BuyComponent buyComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = buyComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS944S0100000_7(CollectComponent collectComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = collectComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS944S0100000_7(EnterCartComponentAbility enterCartComponentAbility, int i) {
        super(2);
        this.$t = i;
        this.l0 = enterCartComponentAbility;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS944S0100000_7(IMComponent iMComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = iMComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS944S0100000_7(IMComponentAbility iMComponentAbility, int i) {
        super(2);
        this.$t = i;
        this.l0 = iMComponentAbility;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS944S0100000_7(PdpPendantHandler pdpPendantHandler, int i) {
        super(2);
        this.$t = i;
        this.l0 = pdpPendantHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS944S0100000_7(TabBindAndScrollReactComponent tabBindAndScrollReactComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = tabBindAndScrollReactComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS944S0100000_7(AnchorV4Activity anchorV4Activity, int i) {
        super(2);
        this.$t = i;
        this.l0 = anchorV4Activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS944S0100000_7(AnchorV4Fragment anchorV4Fragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = anchorV4Fragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS944S0100000_7(BaseProductDetailPage baseProductDetailPage, int i) {
        super(2);
        this.$t = i;
        this.l0 = baseProductDetailPage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS944S0100000_7(FullScreenProductDetailPage fullScreenProductDetailPage, int i) {
        super(2);
        this.$t = i;
        this.l0 = fullScreenProductDetailPage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS944S0100000_7(AnchorV4Repository anchorV4Repository, int i) {
        super(2);
        this.$t = i;
        this.l0 = anchorV4Repository;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS944S0100000_7(AnchorV4VM anchorV4VM, int i) {
        super(2);
        this.$t = i;
        this.l0 = anchorV4VM;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS944S0100000_7(AnchorV4PhotoWithTitleVH anchorV4PhotoWithTitleVH, int i) {
        super(2);
        this.$t = i;
        this.l0 = anchorV4PhotoWithTitleVH;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS944S0100000_7(TransSmallComponent transSmallComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = transSmallComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS944S0100000_7(GalleryCompatAdapter galleryCompatAdapter, int i) {
        super(2);
        this.$t = i;
        this.l0 = galleryCompatAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS944S0100000_7(CheckPayStatusController checkPayStatusController, int i) {
        super(2);
        this.$t = i;
        this.l0 = checkPayStatusController;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS944S0100000_7(CollectYataFragment collectYataFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = collectYataFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS944S0100000_7(ProductFeedContentFragment productFeedContentFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = productFeedContentFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS944S0100000_7(ProductFeedFragment productFeedFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = productFeedFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS944S0100000_7(ThemeFeedFragment themeFeedFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = themeFeedFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS944S0100000_7(CartEventCenterComponent cartEventCenterComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = cartEventCenterComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS944S0100000_7(CartDialogFragment cartDialogFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = cartDialogFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS944S0100000_7(CartFragment cartFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = cartFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS944S0100000_7(NewCartActivity newCartActivity, int i) {
        super(2);
        this.$t = i;
        this.l0 = newCartActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS944S0100000_7(PreviewPanelFragment previewPanelFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = previewPanelFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS944S0100000_7(OrderListFragment orderListFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = orderListFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS944S0100000_7(OrderListRequestViewModel orderListRequestViewModel, int i) {
        super(2);
        this.$t = i;
        this.l0 = orderListRequestViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS944S0100000_7(OrderListHeadRefreshHelper orderListHeadRefreshHelper, int i) {
        super(2);
        this.$t = i;
        this.l0 = orderListHeadRefreshHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS944S0100000_7(SameProductListFragment sameProductListFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = sameProductListFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS944S0100000_7(SkuYataFragment skuYataFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = skuYataFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS944S0100000_7(SkuSchemaRouterHandler skuSchemaRouterHandler, int i) {
        super(2);
        this.$t = i;
        this.l0 = skuSchemaRouterHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS944S0100000_7(ListListener listListener, ListListener<Object, Object> listListener2) {
        super(2);
        this.$t = listListener2;
        this.l0 = listListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS944S0100000_7(HashMap map, HashMap<DumpedEventKey, DumpedEventParam> map2) {
        super(2);
        this.$t = map2;
        this.l0 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS944S0100000_7(Function2 function2, Function2<? super RECEIVER, ? super P, Unit> function22) {
        super(2);
        this.$t = function22;
        this.l0 = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS944S0100000_7(ALambdaS281S0300000_7 aLambdaS281S0300000_7, int i) {
        super(2);
        this.$t = i;
        this.l0 = aLambdaS281S0300000_7;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS944S0100000_7(ALambdaS47S0500000_7 aLambdaS47S0500000_7, int i) {
        super(2);
        this.$t = i;
        this.l0 = aLambdaS47S0500000_7;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            case 11:
                return invoke$11(this, obj, obj2);
            case 12:
                return invoke$12(this, obj, obj2);
            case 13:
                return invoke$13(this, obj, obj2);
            case 14:
                return invoke$14(this, obj, obj2);
            case 15:
                return invoke$15(this, obj, obj2);
            case 16:
                return invoke$16(this, obj, obj2);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj, obj2);
            case 18:
                return invoke$18(this, obj, obj2);
            case 19:
                return invoke$19(this, obj, obj2);
            case 20:
                return invoke$20(this, obj, obj2);
            case 21:
                return invoke$21(this, obj, obj2);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj, obj2);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj, obj2);
            case 24:
                return invoke$24(this, obj, obj2);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj, obj2);
            case 26:
                return invoke$26(this, obj, obj2);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj, obj2);
            case 28:
                return invoke$28(this, obj, obj2);
            case 29:
                return invoke$29(this, obj, obj2);
            case 30:
                return invoke$30(this, obj, obj2);
            case 31:
                return invoke$31(this, obj, obj2);
            case 32:
                return invoke$32(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this, obj, obj2);
            case 40:
                return invoke$40(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this, obj, obj2);
            case 48:
                return invoke$48(this, obj, obj2);
            case 49:
                return invoke$49(this, obj, obj2);
            case 50:
                return invoke$50(this, obj, obj2);
            case 51:
                return invoke$51(this, obj, obj2);
            case 52:
                return invoke$52(this, obj, obj2);
            case 53:
                return invoke$53(this, obj, obj2);
            case 54:
                return invoke$54(this, obj, obj2);
            case 55:
                return invoke$55(this, obj, obj2);
            case 56:
                return invoke$56(this, obj, obj2);
            case 57:
                return invoke$57(this, obj, obj2);
            case 58:
                return invoke$58(this, obj, obj2);
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return invoke$59(this, obj, obj2);
            case 60:
                return invoke$60(this, obj, obj2);
            case 61:
                return invoke$61(this, obj, obj2);
            case BaseNotice.CREATOR /* 62 */:
                return invoke$62(this, obj, obj2);
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                return invoke$63(this, obj, obj2);
            case 64:
                return invoke$64(this, obj, obj2);
            case 65:
                return invoke$65(this, obj, obj2);
            case 66:
                return invoke$66(this, obj, obj2);
            case 67:
                return invoke$67(this, obj, obj2);
            case 68:
                return invoke$68(this, obj, obj2);
            case 69:
                return invoke$69(this, obj, obj2);
            case 70:
                return invoke$70(this, obj, obj2);
            case 71:
                return invoke$71(this, obj, obj2);
            case 72:
                return invoke$72(this, obj, obj2);
            case 73:
                return invoke$73(this, obj, obj2);
            case 74:
                return invoke$74(this, obj, obj2);
            case 75:
                return invoke$75(this, obj, obj2);
            case 76:
                return invoke$76(this, obj, obj2);
            case 77:
                return invoke$77(this, obj, obj2);
            case 78:
                return invoke$78(this, obj, obj2);
            case 79:
                return invoke$79(this, obj, obj2);
            case 80:
                return invoke$80(this, obj, obj2);
            case 81:
                return invoke$81(this, obj, obj2);
            case 82:
                return invoke$82(this, obj, obj2);
            case 83:
                return invoke$83(this, obj, obj2);
            case 84:
                return invoke$84(this, obj, obj2);
            case 85:
                return invoke$85(this, obj, obj2);
            case 86:
                return invoke$86(this, obj, obj2);
            case 87:
                return invoke$87(this, obj, obj2);
            case 88:
                return invoke$88(this, obj, obj2);
            case 89:
                return invoke$89(this, obj, obj2);
            case 90:
                return invoke$90(this, obj, obj2);
            case 91:
                return invoke$91(this, obj, obj2);
            case 92:
                return invoke$92(this, obj, obj2);
            case 93:
                return invoke$93(this, obj, obj2);
            case 94:
                return invoke$94(this, obj, obj2);
            case 95:
                return invoke$95(this, obj, obj2);
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                return invoke$96(this, obj, obj2);
            case 97:
                return invoke$97(this, obj, obj2);
            case 98:
                return invoke$98(this, obj, obj2);
            case 99:
                return invoke$99(this, obj, obj2);
            case 100:
                return invoke$100(this, obj, obj2);
            case 101:
                return invoke$101(this, obj, obj2);
            case 102:
                return invoke$102(this, obj, obj2);
            case 103:
                return invoke$103(this, obj, obj2);
            case 104:
                return invoke$104(this, obj, obj2);
            case 105:
                return invoke$105(this, obj, obj2);
            case 106:
                return invoke$106(this, obj, obj2);
            case 107:
                return invoke$107(this, obj, obj2);
            case 108:
                return invoke$108(this, obj, obj2);
            case 109:
                return invoke$109(this, obj, obj2);
            case 110:
                return invoke$110(this, obj, obj2);
            case 111:
                return invoke$111(this, obj, obj2);
            case 112:
                return invoke$112(this, obj, obj2);
            case 113:
                return invoke$113(this, obj, obj2);
            case 114:
                return invoke$114(this, obj, obj2);
            case 115:
                return invoke$115(this, obj, obj2);
            case 116:
                return invoke$116(this, obj, obj2);
            case 117:
                return invoke$117(this, obj, obj2);
            case 118:
                return invoke$118(this, obj, obj2);
            case 119:
                return invoke$119(this, obj, obj2);
            case 120:
                return invoke$120(this, obj, obj2);
            case BuildConfig.VERSION_CODE /* 121 */:
                return invoke$121(this, obj, obj2);
            case 122:
                return invoke$122(this, obj, obj2);
            case 123:
                return invoke$123(this, obj, obj2);
            case 124:
                return invoke$124(this, obj, obj2);
            case 125:
                return invoke$125(this, obj, obj2);
            case 126:
                return invoke$126(this, obj, obj2);
            case NitaOptAB.OPEN_ALL /* 127 */:
                return invoke$127(this, obj, obj2);
            case 128:
                return invoke$128(this, obj, obj2);
            case 129:
                return invoke$129(this, obj, obj2);
            case 130:
                return invoke$130(this, obj, obj2);
            case 131:
                return invoke$131(this, obj, obj2);
            case 132:
                return invoke$132(this, obj, obj2);
            case 133:
                return invoke$133(this, obj, obj2);
            case 134:
                return invoke$134(this, obj, obj2);
            case 135:
                return invoke$135(this, obj, obj2);
            case 136:
                return invoke$136(this, obj, obj2);
            case 137:
                return invoke$137(this, obj, obj2);
            case 138:
                return invoke$138(this, obj, obj2);
            case 139:
                return invoke$139(this, obj, obj2);
            case 140:
                return invoke$140(this, obj, obj2);
            case 141:
                return invoke$141(this, obj, obj2);
            case 142:
                return invoke$142(this, obj, obj2);
            case 143:
                return invoke$143(this, obj, obj2);
            case 144:
                return invoke$144(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS944S0100000_7(EnterCartComponent enterCartComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = enterCartComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS944S0100000_7(AddCartComponentAbility addCartComponentAbility, int i) {
        super(2);
        this.$t = i;
        this.l0 = addCartComponentAbility;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS944S0100000_7(WeakReference weakReference, WeakReference<CartViewModel> weakReference2) {
        super(2);
        this.$t = weakReference2;
        this.l0 = weakReference;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS944S0100000_7(HalfScreenProductDetailPage halfScreenProductDetailPage, int i) {
        super(2);
        this.$t = i;
        this.l0 = halfScreenProductDetailPage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS944S0100000_7(Function1 function1, int i) {
        super(2);
        this.$t = i;
        this.l0 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS944S0100000_7(InterfaceC363090E5g interfaceC363090E5g, int i) {
        super(2);
        this.$t = i;
        this.l0 = interfaceC363090E5g;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS944S0100000_7(SimilarProductFragment similarProductFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = similarProductFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS944S0100000_7(CartLinkedScrollViewV2 cartLinkedScrollViewV2, int i) {
        super(2);
        this.$t = i;
        this.l0 = cartLinkedScrollViewV2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        return YataReducersKt.LIZLLL((String) obj, (InterfaceC363090E5g) aLambdaS944S0100000_7.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        JSONObject jSONObject = (JSONObject) obj2;
        if (iIntValue == 1) {
            ((ECBaseBridgeMethod.IReturn) aLambdaS944S0100000_7.l0).onSuccess(jSONObject);
        } else {
            ((ECBaseBridgeMethod.IReturn) aLambdaS944S0100000_7.l0).onFailed(iIntValue, "");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        C0DHV c0dhv = (C0DHV) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        InnerFeedPageRightWidget innerFeedPageRightWidget = ((ProductFeedContentFragment) aLambdaS944S0100000_7.l0).f;
        if (innerFeedPageRightWidget != null) {
            innerFeedPageRightWidget.setMallResourceCard(c0dhv);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        String key = (String) obj;
        String value = (String) obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        ((CartEventCenterComponent) aLambdaS944S0100000_7.l0).LIZLLL.put(key, value);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        C0E09 event = (C0E09) obj;
        C0E07 requestConfig = (C0E07) obj2;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(requestConfig, "requestConfig");
        ((OrderListRequestViewModel) aLambdaS944S0100000_7.l0).LIZLLL(event, requestConfig);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        ((OrderListFragment) aLambdaS944S0100000_7.l0).lo(((Boolean) obj).booleanValue(), (C358600Dux) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        List it = (List) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        ((SameProductListFragment) aLambdaS944S0100000_7.l0).notifyListChanged();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        ((Number) obj).intValue();
        View view = (View) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        ((AbstractC339060DAv) aLambdaS944S0100000_7.l0).h2(view);
        ((AbstractC339060DAv) aLambdaS944S0100000_7.l0).k2(view);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        SimilarProductFragment similarProductFragment = (SimilarProductFragment) aLambdaS944S0100000_7.l0;
        similarProductFragment.isInitializeLoadingComplete = zBooleanValue;
        if (zBooleanValue) {
            similarProductFragment.hideInitializeLoadingView();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        SkuParams skuParams = (SkuParams) obj;
        long jLongValue = ((Number) obj2).longValue();
        Intrinsics.checkNotNullParameter(skuParams, "skuParams");
        ISkuStandardCallBack iSkuStandardCallBack = ((SkuSchemaRouterHandler) aLambdaS944S0100000_7.l0).LIZIZ;
        if (iSkuStandardCallBack != null) {
            iSkuStandardCallBack.adLogCallBack(skuParams, jLongValue);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        IReceiver selectSubscribe = (IReceiver) obj;
        Payload it = (Payload) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        ((Function2) aLambdaS944S0100000_7.l0).invoke(selectSubscribe, it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        IReceiver selectSubscribe = (IReceiver) obj;
        DistinctBoolean it = (DistinctBoolean) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        ((Function2) aLambdaS944S0100000_7.l0).invoke(selectSubscribe, Boolean.valueOf(it.getValue()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        IReceiver selectSubscribe = (IReceiver) obj;
        Payload it = (Payload) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        ((Function2) aLambdaS944S0100000_7.l0).invoke(selectSubscribe, it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        IReceiver selectSubscribe = (IReceiver) obj;
        DistinctBoolean it = (DistinctBoolean) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        ((Function2) aLambdaS944S0100000_7.l0).invoke(selectSubscribe, Boolean.valueOf(it.getValue()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        IReceiver selectSubscribe = (IReceiver) obj;
        DistinctBoolean it = (DistinctBoolean) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        ((Function2) aLambdaS944S0100000_7.l0).invoke(selectSubscribe, Boolean.valueOf(it.getValue()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        IReceiver asyncSubscribe = (IReceiver) obj;
        Throwable it = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(asyncSubscribe, "$this$asyncSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        ((ListListener) aLambdaS944S0100000_7.l0).getOnError().invoke(asyncSubscribe, it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        IReceiver asyncSubscribe = (IReceiver) obj;
        List it = (List) obj2;
        Intrinsics.checkNotNullParameter(asyncSubscribe, "$this$asyncSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        ((ListListener) aLambdaS944S0100000_7.l0).getOnSuccess().invoke(asyncSubscribe, it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        IReceiver asyncSubscribe = (IReceiver) obj;
        Throwable it = (Throwable) obj2;
        Intrinsics.checkNotNullParameter(asyncSubscribe, "$this$asyncSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        ((ListListener) aLambdaS944S0100000_7.l0).getOnError().invoke(asyncSubscribe, it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        IReceiver asyncSubscribe = (IReceiver) obj;
        List it = (List) obj2;
        Intrinsics.checkNotNullParameter(asyncSubscribe, "$this$asyncSubscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        ((ListListener) aLambdaS944S0100000_7.l0).getOnSuccess().invoke(asyncSubscribe, it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        ((Function1) aLambdaS944S0100000_7.l0).invoke(C0E67.LIZIZ(false, false, (String) obj2, null, 59));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        String id = (String) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(id, "id");
        ((TabBindAndScrollReactComponent) aLambdaS944S0100000_7.l0).LJJLIIIJLJLI(iIntValue, id);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        ((Function1) ((ALambdaS281S0300000_7) aLambdaS944S0100000_7.l0).l0).invoke(C0E67.LIZIZ(false, false, (String) obj2, null, 59));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        ((AnchorV4Activity) aLambdaS944S0100000_7.l0).c4().LJJJJI((C327960Cmd) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        C336210Czw c336210Czw = (C336210Czw) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        BottomButtonComponent bottomButtonComponent = ((AnchorV4Activity) aLambdaS944S0100000_7.l0).i;
        if (bottomButtonComponent != null) {
            bottomButtonComponent.LJIIIZ(c336210Czw);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        ((AnchorV4Activity) aLambdaS944S0100000_7.l0).d4().LJII((SmallVideoWindowVO) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        ((AnchorV4Activity) aLambdaS944S0100000_7.l0).c4().LJJJIL((ShopFloatEntryVO) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        PlayBackEntryVO playBackEntryVO = (PlayBackEntryVO) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        TabBindAndScrollReactComponent tabBindAndScrollReactComponentC4 = ((AnchorV4Activity) aLambdaS944S0100000_7.l0).c4();
        InterfaceC327380Clh interfaceC327380Clh = tabBindAndScrollReactComponentC4.s;
        if (interfaceC327380Clh != null) {
            interfaceC327380Clh.LJIIIZ(playBackEntryVO, tabBindAndScrollReactComponentC4.c);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        ((AnchorV4Activity) aLambdaS944S0100000_7.l0).c4().LJJJLL((Map) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        InterfaceC330420Cqb interfaceC330420CqbMl1;
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        GalleryVO galleryVO = (GalleryVO) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (galleryVO != null && (interfaceC330420CqbMl1 = ((AnchorV4Activity) aLambdaS944S0100000_7.l0).h4().ml1()) != null) {
            interfaceC330420CqbMl1.refreshGallery(galleryVO);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        ALambdaS47S0500000_7 aLambdaS47S0500000_7 = (ALambdaS47S0500000_7) aLambdaS944S0100000_7.l0;
        UplinkEventSubscribe uplinkEventSubscribe = (UplinkEventSubscribe) aLambdaS47S0500000_7.l4;
        Function1<? super C0E66, Unit> function1 = (Function1) aLambdaS47S0500000_7.l0;
        String strValueOf = String.valueOf((String) obj2);
        if (!(obj instanceof Throwable)) {
            obj = null;
        }
        uplinkEventSubscribe.LJ(function1, strValueOf, (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        ((C330100Cq5) ((AnchorV4Activity) aLambdaS944S0100000_7.l0).u.getValue()).LJJI((HeadMoreVideo) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        ((AnchorV4Fragment) aLambdaS944S0100000_7.l0).getStrandRelatedComponent().LJJIL((HalfStrandVO) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        C324620ChF.LIZ(((AnchorV4Fragment) aLambdaS944S0100000_7.l0).getConfigPageAdapterComponent().LJIIL(), (C319600CXz) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        ((AnchorV4Fragment) aLambdaS944S0100000_7.l0).getVideoAndLiveWindowComponent().LJII((SmallVideoWindowVO) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        ((AnchorV4Fragment) aLambdaS944S0100000_7.l0).getTabBindAndScrollReactComponent().LJJJIL((ShopFloatEntryVO) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        return Boolean.valueOf(Intrinsics.areEqual(((AnchorV3Starter) aLambdaS944S0100000_7.l0).LJIIZILJ, Boolean.TRUE));
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        C336210Czw c336210Czw = (C336210Czw) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        BottomButtonComponent bottomButtonComponent = ((AnchorV4Fragment) aLambdaS944S0100000_7.l0).bottomButtonComponent;
        if (bottomButtonComponent != null) {
            bottomButtonComponent.LJIIIZ(c336210Czw);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        PlayBackEntryVO playBackEntryVO = (PlayBackEntryVO) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        TabBindAndScrollReactComponent tabBindAndScrollReactComponent = ((AnchorV4Fragment) aLambdaS944S0100000_7.l0).getTabBindAndScrollReactComponent();
        InterfaceC327380Clh interfaceC327380Clh = tabBindAndScrollReactComponent.s;
        if (interfaceC327380Clh != null) {
            interfaceC327380Clh.LJIIIZ(playBackEntryVO, tabBindAndScrollReactComponent.c);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        ((AnchorV4Fragment) aLambdaS944S0100000_7.l0).getTabBindAndScrollReactComponent().LJJJLL((Map) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        InterfaceC330420Cqb interfaceC330420CqbMl1;
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        GalleryVO galleryVO = (GalleryVO) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (galleryVO != null && (interfaceC330420CqbMl1 = ((AnchorV4Fragment) aLambdaS944S0100000_7.l0).getViewModel().ml1()) != null) {
            interfaceC330420CqbMl1.refreshGallery(galleryVO);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        ((AnchorV4Fragment) aLambdaS944S0100000_7.l0).getMoreVideoComponent().LJJI((HeadMoreVideo) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        C336210Czw c336210Czw = (C336210Czw) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        BottomButtonComponent bottomButtonComponent = ((BaseProductDetailPage) aLambdaS944S0100000_7.l0).f7044m;
        if (bottomButtonComponent != null) {
            bottomButtonComponent.LJIIIZ(c336210Czw);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        InterfaceC330420Cqb interfaceC330420CqbMl1;
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        GalleryVO galleryVO = (GalleryVO) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (galleryVO != null && (interfaceC330420CqbMl1 = ((BaseProductDetailPage) aLambdaS944S0100000_7.l0).LJIIIIZZ().ml1()) != null) {
            interfaceC330420CqbMl1.refreshGallery(galleryVO);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        Map<String, PendantsComponentVO> map = (Map) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        InterfaceC327630Cm6 interfaceC327630Cm6LJFF = ((BaseProductDetailPage) aLambdaS944S0100000_7.l0).r.LJFF();
        if (interfaceC327630Cm6LJFF != null) {
            interfaceC327630Cm6LJFF.LJJJLL(map);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        ShopFloatEntryVO shopFloatEntryVO = (ShopFloatEntryVO) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        InterfaceC327630Cm6 interfaceC327630Cm6LJFF = ((BaseProductDetailPage) aLambdaS944S0100000_7.l0).r.LJFF();
        if (interfaceC327630Cm6LJFF != null) {
            interfaceC327630Cm6LJFF.LJJJIL(shopFloatEntryVO);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        C327960Cmd c327960Cmd = (C327960Cmd) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        InterfaceC327630Cm6 interfaceC327630Cm6LJFF = ((FullScreenProductDetailPage) aLambdaS944S0100000_7.l0).r.LJFF();
        if (interfaceC327630Cm6LJFF != null) {
            interfaceC327630Cm6LJFF.LJJJJI(c327960Cmd);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        float fFloatValue = ((Number) obj2).floatValue();
        C322050Cd6 c322050Cd6 = ((TransSmallComponent) aLambdaS944S0100000_7.l0).LJIIIZ;
        if (c322050Cd6 != null) {
            c322050Cd6.LIZ(fFloatValue, iIntValue);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        float fFloatValue = ((Number) obj2).floatValue();
        C322050Cd6 c322050Cd6 = ((TransSmallComponent) aLambdaS944S0100000_7.l0).LJIIIZ;
        if (c322050Cd6 != null) {
            c322050Cd6.LIZ(fFloatValue, iIntValue);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        ((Number) obj).intValue();
        ((CheckPayStatusController) aLambdaS944S0100000_7.l0).LIZJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        String key = (String) obj;
        String value = (String) obj2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        ((HashMap) aLambdaS944S0100000_7.l0).put(new DumpedEventKey(key, false), new DumpedEventParam(value, false, null));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        SkuParams skuParams = (SkuParams) obj;
        long jLongValue = ((Number) obj2).longValue();
        Intrinsics.checkNotNullParameter(skuParams, "skuParams");
        C334620CxN c334620CxN = C334620CxN.LIZ;
        ECAdLogExtra adLogExtra = skuParams.getAdLogExtra();
        String promotionId = skuParams.getPromotionId();
        Integer promotionSource = ((SkuParam) aLambdaS944S0100000_7.l0).getPromotionSource();
        Long lValueOf = Long.valueOf(jLongValue);
        long jUptimeMillis = SystemClock.uptimeMillis() - skuParams.getResumeTime();
        String pageSource = ((SkuParam) aLambdaS944S0100000_7.l0).getPageSource();
        c334620CxN.getClass();
        C334620CxN.LIZIZ(adLogExtra, promotionId, promotionSource, lValueOf, jUptimeMillis, pageSource);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        List listEmptyList;
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        List inflowList = (List) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        Intrinsics.checkNotNullParameter(inflowList, "inflowList");
        if (!inflowList.isEmpty()) {
            C0DN1 c0dn1 = ((ProductFeedFragment) aLambdaS944S0100000_7.l0).f;
            if (c0dn1 == null || (listEmptyList = DiffableAdapter.DefaultImpls.getCurrentList(c0dn1)) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            C0DNR.LIZ(listEmptyList, inflowList);
            C0DN1 c0dn12 = ((ProductFeedFragment) aLambdaS944S0100000_7.l0).f;
            if (c0dn12 != null) {
                DiffableAdapter.DefaultImpls.submitList(c0dn12, inflowList);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        List listEmptyList;
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        List feed = (List) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        Intrinsics.checkNotNullParameter(feed, "feed");
        if (!feed.isEmpty()) {
            ThemeFeedCardAdapter themeFeedCardAdapter = ((ThemeFeedFragment) aLambdaS944S0100000_7.l0).n;
            if (themeFeedCardAdapter == null || (listEmptyList = DiffableAdapter.DefaultImpls.getCurrentList(themeFeedCardAdapter)) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            C0DNR.LIZ(listEmptyList, feed);
            ThemeFeedCardAdapter themeFeedCardAdapter2 = ((ThemeFeedFragment) aLambdaS944S0100000_7.l0).n;
            if (themeFeedCardAdapter2 != null) {
                DiffableAdapter.DefaultImpls.submitList(themeFeedCardAdapter2, feed);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        SkuParams skuParams = (SkuParams) obj;
        long jLongValue = ((Number) obj2).longValue();
        Intrinsics.checkNotNullParameter(skuParams, "skuParams");
        C334620CxN c334620CxN = C334620CxN.LIZ;
        ECAdLogExtra adLogExtra = skuParams.getAdLogExtra();
        String promotionId = skuParams.getPromotionId();
        Integer promotionSource = ((SkuParam) aLambdaS944S0100000_7.l0).getPromotionSource();
        Long lValueOf = Long.valueOf(jLongValue);
        long jUptimeMillis = SystemClock.uptimeMillis() - skuParams.getResumeTime();
        String pageSource = ((SkuParam) aLambdaS944S0100000_7.l0).getPageSource();
        c334620CxN.getClass();
        C334620CxN.LIZIZ(adLogExtra, promotionId, promotionSource, lValueOf, jUptimeMillis, pageSource);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        selectSubscribe.withState(((CartDialogFragment) aLambdaS944S0100000_7.l0).getCartVM(), new ALambdaS78S0110000_7((CartDialogFragment) aLambdaS944S0100000_7.l0, zBooleanValue, 4));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        selectSubscribe.withState(((CartFragment) aLambdaS944S0100000_7.l0).getCartVM(), new ALambdaS78S0110000_7((CartFragment) aLambdaS944S0100000_7.l0, zBooleanValue, 5));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        selectSubscribe.withState(((NewCartActivity) aLambdaS944S0100000_7.l0).Z3(), new ALambdaS112S0101000_7(iIntValue, (NewCartActivity) aLambdaS944S0100000_7.l0, 9));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        selectSubscribe.withState(((NewCartActivity) aLambdaS944S0100000_7.l0).Z3(), new ALambdaS78S0110000_7((NewCartActivity) aLambdaS944S0100000_7.l0, zBooleanValue, 6));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        final String type = (String) obj;
        final double dDoubleValue = ((Number) obj2).doubleValue();
        Intrinsics.checkNotNullParameter(type, "type");
        C360400Dxr c360400Dxr = C360400Dxr.LIZ;
        CartViewModel cartVM = ((CartLinkedScrollViewV2) aLambdaS944S0100000_7.l0).getCartVM();
        final CartLinkedScrollViewV2 cartLinkedScrollViewV2 = (CartLinkedScrollViewV2) aLambdaS944S0100000_7.l0;
        C360400Dxr.LIZJ(cartVM, "fps_call_back", new Runnable() { // from class: X.0Dxy
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                CartViewModel cartVM2 = cartLinkedScrollViewV2.getCartVM();
                if (cartVM2 != null) {
                    cartVM2.Yk1((int) dDoubleValue);
                }
                final double d = dDoubleValue;
                final String str = type;
                AsyncTaskKt.LIZ(new Runnable() { // from class: X.0Dxz
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        ECEventService eCEventService = ECEventService.INSTANCE;
                        JSONObject jSONObject = new JSONObject();
                        double d2 = d;
                        String str2 = str;
                        try {
                            jSONObject.put("fps", d2);
                            jSONObject.put("fps_type", str2);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.sh.new7.wid.nes3.CartLinkedScrollViewV2$fpsCallback$1$1$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                            ECExceptionMonitor.ensureNotReachHere(e);
                        }
                        eCEventService.logV3("fps_scene_yata_cart", jSONObject);
                    }
                }, "fps_scene_yata_cart");
                CartViewModel cartVM3 = cartLinkedScrollViewV2.getCartVM();
                if (cartVM3 != null) {
                    cartVM3.Zk1("fps_scene_yata_cart", null, MapsKt__MapsKt.mapOf(TuplesKt.to("fps", Double.valueOf(dDoubleValue)), TuplesKt.to("fps_type", type)));
                }
            }
        }, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        String eventName = (String) obj;
        Map realParams = (Map) obj2;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(realParams, "realParams");
        CartViewModel cartViewModel = (CartViewModel) ((WeakReference) aLambdaS944S0100000_7.l0).get();
        if (cartViewModel != null) {
            cartViewModel.Zk1(eventName, null, realParams);
        } else {
            C360400Dxr.LJIIIIZZ("TrackerWithoutViewModel", "cartVM.get() is null", null, MapsKt__MapsKt.emptyMap());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        String str = (String) obj;
        String str2 = (String) obj2;
        if (C337620D5h.LIZJ(str)) {
            ((PreviewPanelFragment) aLambdaS944S0100000_7.l0).onVideoSynthesized();
            PreviewPanelFragment previewPanelFragment = (PreviewPanelFragment) aLambdaS944S0100000_7.l0;
            previewPanelFragment.synthesizedVideoPath = str;
            previewPanelFragment.musicId = str2;
            previewPanelFragment.addVideoVideoView(previewPanelFragment.getContext());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        int i;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        PublishUtil.LIZ((String) obj2, "", "");
        MutableLiveData<Integer> mutableLiveData = ((C0DYC) aLambdaS944S0100000_7.l0).b;
        if (zBooleanValue) {
            i = 1;
        } else {
            i = 2;
        }
        mutableLiveData.setValue(Integer.valueOf(i));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        SkuParams skuParams = (SkuParams) obj;
        long jLongValue = ((Number) obj2).longValue();
        Intrinsics.checkNotNullParameter(skuParams, "skuParams");
        C334620CxN c334620CxN = C334620CxN.LIZ;
        ECAdLogExtra adLogExtra = skuParams.getAdLogExtra();
        String promotionId = skuParams.getPromotionId();
        Integer promotionSource = ((SkuParam) aLambdaS944S0100000_7.l0).getPromotionSource();
        Long lValueOf = Long.valueOf(jLongValue);
        long jUptimeMillis = SystemClock.uptimeMillis() - skuParams.getResumeTime();
        String pageSource = ((SkuParam) aLambdaS944S0100000_7.l0).getPageSource();
        c334620CxN.getClass();
        C334620CxN.LIZIZ(adLogExtra, promotionId, promotionSource, lValueOf, jUptimeMillis, pageSource);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        C0E2U c0e2u = (C0E2U) obj;
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZJ("OrderListHeadHelper", AFLambdaS303S0000000_7.get$arr$(585));
        OrderListHeadRefreshHelper orderListHeadRefreshHelper = (OrderListHeadRefreshHelper) aLambdaS944S0100000_7.l0;
        OrderListRefreshHelper orderListRefreshHelper = orderListHeadRefreshHelper.LIZ.G;
        if (orderListRefreshHelper != null) {
            OrderListRequestType orderListRequestType = OrderListRequestType.HEAD_REQUEST;
            new ALambdaS480S0200000_7(orderListHeadRefreshHelper, c0e2u, 146);
            new ALambdaS838S0100000_7((OrderListHeadRefreshHelper) aLambdaS944S0100000_7.l0, 879);
            orderListRefreshHelper.LIZJ(orderListRequestType);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        DoubleColorBallStatusView doubleColorBallStatusView = null;
        if (zBooleanValue) {
            DoubleColorBallStatusView doubleColorBallStatusView2 = ((SameProductListFragment) aLambdaS944S0100000_7.l0).loadingView;
            if (doubleColorBallStatusView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loadingView");
            } else {
                doubleColorBallStatusView = doubleColorBallStatusView2;
            }
            doubleColorBallStatusView.showLoading();
        } else {
            DoubleColorBallStatusView doubleColorBallStatusView3 = ((SameProductListFragment) aLambdaS944S0100000_7.l0).loadingView;
            if (doubleColorBallStatusView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loadingView");
            } else {
                doubleColorBallStatusView = doubleColorBallStatusView3;
            }
            doubleColorBallStatusView.reset();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((String) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((String) obj2, "<unused var>");
        ECExceptionMonitor.ensureNotReachHere("SkuPanel start failed");
        ((AbstractC335230CyM) aLambdaS944S0100000_7.l0).LIZIZ(false);
        ECLogService.INSTANCE.tag("SkuPanelHelperForSchema").i("tryWaitValidActivityCreated is errorCallback ");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        List list = (List) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (list != null) {
            SimilarProductFragment similarProductFragment = (SimilarProductFragment) aLambdaS944S0100000_7.l0;
            Context context = similarProductFragment.getContext();
            int size = list.size();
            C0DO2 c0do2 = new C0DO2();
            c0do2.a = String.valueOf(size);
            C0DKI.LIZ(c0do2, context);
            C0DO9 c0do9 = similarProductFragment.productFrameAdapter;
            if (c0do9 != null) {
                ArrayList arrayList = (ArrayList) c0do9.c;
                arrayList.clear();
                arrayList.addAll(list);
                c0do9.notifyDataSetChanged();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((Boolean) obj2).booleanValue();
        if (zBooleanValue) {
            ((AbstractC335230CyM) aLambdaS944S0100000_7.l0).LIZIZ(true);
            ECLogService.INSTANCE.tag("SkuSchemaHandler").i("AuthUtils.checkLawHin success");
            C349580DgP.LIZ = false;
        } else {
            ((AbstractC335230CyM) aLambdaS944S0100000_7.l0).LIZIZ(false);
            ECLogService.INSTANCE.tag("SkuSchemaHandler").i("AuthUtils.checkLawHin fail");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((Boolean) obj2).booleanValue();
        if (zBooleanValue) {
            ((AbstractC335230CyM) aLambdaS944S0100000_7.l0).LIZIZ(true);
            ECLogService.INSTANCE.tag("SkuPanelHelperForSchema").i("AuthUtils.checkLawHin success");
            SkuPanelHelperForSchema.LIZ = false;
        } else {
            ((AbstractC335230CyM) aLambdaS944S0100000_7.l0).LIZIZ(false);
            ECLogService.INSTANCE.tag("SkuPanelHelperForSchema").i("AuthUtils.checkLawHin fail");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        SkuParams skuParams = (SkuParams) obj;
        long jLongValue = ((Number) obj2).longValue();
        Intrinsics.checkNotNullParameter(skuParams, "skuParams");
        C334620CxN c334620CxN = C334620CxN.LIZ;
        ECAdLogExtra adLogExtra = skuParams.getAdLogExtra();
        String promotionId = skuParams.getPromotionId();
        Integer promotionSource = ((SkuParam) aLambdaS944S0100000_7.l0).getPromotionSource();
        Long lValueOf = Long.valueOf(jLongValue);
        long jUptimeMillis = SystemClock.uptimeMillis() - skuParams.getResumeTime();
        String pageSource = ((SkuParam) aLambdaS944S0100000_7.l0).getPageSource();
        c334620CxN.getClass();
        C334620CxN.LIZIZ(adLogExtra, promotionId, promotionSource, lValueOf, jUptimeMillis, pageSource);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((Boolean) obj2).booleanValue();
        if (zBooleanValue) {
            ((AddCartComponentAbility) aLambdaS944S0100000_7.l0).LIZ();
        } else {
            ECProcessMonitor.LIZ.getClass();
            C0D0T.LJIIIZ(ECProcessMonitor.LIZJ("ec_product_detail"), -3, null, null, null, 14);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        String str = (String) obj2;
        if (((Boolean) obj).booleanValue()) {
            ((C332280Ctb) aLambdaS944S0100000_7.l0).LIZIZ.cm1("reserve_goods_sales", null);
            ((C332280Ctb) aLambdaS944S0100000_7.l0).LIZIZ.Zl1(false);
        }
        Activity currentActivity = ECAppInfoService.INSTANCE.getCurrentActivity();
        if (currentActivity != null) {
            if (str == null) {
                str = "";
            }
            UIUtils.displayToast(currentActivity, str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((Boolean) obj2).booleanValue();
        if (zBooleanValue) {
            boolean zLIZLLL = BuyNowPerformanceOpt.LIZLLL();
            BuyComponent buyComponent = (BuyComponent) aLambdaS944S0100000_7.l0;
            buyComponent.LIZ(buyComponent.LJ, zLIZLLL);
        } else {
            ECProcessMonitor.LIZ.getClass();
            C0D0J.LJIIIZ(ECProcessMonitor.LIZLLL("ec_product_detail"), -3, null, 30);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((Boolean) obj2).booleanValue();
        if (zBooleanValue) {
            ((EnterCartComponent) aLambdaS944S0100000_7.l0).LIZ();
        } else {
            ECProcessMonitor.LIZ.getClass();
            ECProcessMonitor.LIZIZ("ec_product_detail", "enter_cart").LJIIIIZZ(-3, "");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((Boolean) obj2).booleanValue();
        if (zBooleanValue) {
            ((EnterCartComponentAbility) aLambdaS944S0100000_7.l0).LIZ();
        } else {
            ECProcessMonitor.LIZ.getClass();
            ECProcessMonitor.LIZIZ("ec_product_detail", "enter_cart").LJIIIIZZ(-3, "");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        V4NativeParams nativeParams;
        ECAdLogParams adLogParams;
        Integer numIsFromAd;
        String string;
        AnchorV4Param anchorV4Param = ((C334960Cxv) aLambdaS944S0100000_7.l0).LIZIZ.e;
        boolean z = true;
        if (anchorV4Param == null || (nativeParams = anchorV4Param.getNativeParams()) == null || (adLogParams = nativeParams.getAdLogParams()) == null || (numIsFromAd = adLogParams.isFromAd()) == null || numIsFromAd.intValue() != 1 || (obj != null && (string = obj.toString()) != null && string.length() != 0)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        V4NativeParams nativeParams;
        ECAdLogParams adLogParams;
        Integer numIsFromAd;
        AnchorV4Param anchorV4Param = ((C334960Cxv) aLambdaS944S0100000_7.l0).LIZIZ.e;
        boolean z = false;
        if (anchorV4Param != null && (nativeParams = anchorV4Param.getNativeParams()) != null && (adLogParams = nativeParams.getAdLogParams()) != null && (numIsFromAd = adLogParams.isFromAd()) != null && numIsFromAd.intValue() == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((Boolean) obj2).booleanValue();
        if (zBooleanValue) {
            IMComponent iMComponent = (IMComponent) aLambdaS944S0100000_7.l0;
            iMComponent.LIZ(iMComponent.LIZJ);
        } else {
            ECProcessMonitor.LIZ.getClass();
            ECProcessMonitor.LIZIZ("ec_product_detail", "enter_im").LJIIIIZZ(-3, "");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((Boolean) obj2).booleanValue();
        if (zBooleanValue) {
            ((IMComponentAbility) aLambdaS944S0100000_7.l0).LIZ();
        } else {
            ECProcessMonitor.LIZ.getClass();
            ECProcessMonitor.LIZIZ("ec_product_detail", "enter_im").LJIIIIZZ(-3, "");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        String str = (String) obj;
        String str2 = (String) obj2;
        if (str != null) {
            ((PdpPendantHandler) aLambdaS944S0100000_7.l0).d = str;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("show success, id=");
            sb.append(str);
            C327200ClP.LIZ(StringBuilderCache.release(sb));
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("show fail, error=");
            sb2.append(str2);
            C327200ClP.LIZ(StringBuilderCache.release(sb2));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        String id;
        ScrollNode scrollNode;
        int iIntValue = ((Number) obj).intValue();
        List<ScrollNode> list = (List) obj2;
        TabBindAndScrollReactComponent tabBindAndScrollReactComponent = (TabBindAndScrollReactComponent) aLambdaS944S0100000_7.l0;
        GlobalActionHandler globalActionHandler = tabBindAndScrollReactComponent.c.H2;
        if (globalActionHandler != null) {
            globalActionHandler.LJI(iIntValue, tabBindAndScrollReactComponent.v, list);
        }
        TabBindAndScrollReactComponent tabBindAndScrollReactComponent2 = (TabBindAndScrollReactComponent) aLambdaS944S0100000_7.l0;
        if (list != null && (scrollNode = (ScrollNode) CollectionsKt___CollectionsKt.getOrNull(list, iIntValue)) != null) {
            id = scrollNode.getId();
        } else {
            id = null;
        }
        tabBindAndScrollReactComponent2.LJJLIIIJLLLLLLLZ(iIntValue, id);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        final PendantContainerVO pendantContainerVO = (PendantContainerVO) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        PdpTaskManager pdpTaskManager = ((AnchorV4Activity) aLambdaS944S0100000_7.l0).h4().P2;
        final AnchorV4Activity anchorV4Activity = (AnchorV4Activity) aLambdaS944S0100000_7.l0;
        pdpTaskManager.LJII(new C0D3Q() { // from class: X.0Cv4
            @Override // X.C0D3Q
            public final void LIZLLL() {
                ((C333020Cun) anchorV4Activity.f7042m.getValue()).LJIILLIIL(pendantContainerVO);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }
        }, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        final ALambdaS532S0200000_7 aLambdaS532S0200000_7 = new ALambdaS532S0200000_7((AnchorV4Activity) aLambdaS944S0100000_7.l0, (C326980Cl3) obj2, 44);
        C337150D3m c337150D3m = C337140D3l.LIZ;
        ((AnchorV4Activity) aLambdaS944S0100000_7.l0).h4().P2.LJII(new C0D3Q() { // from class: X.0ClM
            @Override // X.C0D3Q
            public final void LIZLLL() {
                aLambdaS532S0200000_7.invoke();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }
        }, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        final ALambdaS532S0200000_7 aLambdaS532S0200000_7 = new ALambdaS532S0200000_7((AnchorV4Fragment) aLambdaS944S0100000_7.l0, (C326980Cl3) obj2, 45);
        C337150D3m c337150D3m = C337140D3l.LIZ;
        ((AnchorV4Fragment) aLambdaS944S0100000_7.l0).getViewModel().P2.LJII(new C0D3Q() { // from class: X.0ClN
            @Override // X.C0D3Q
            public final void LIZLLL() {
                aLambdaS532S0200000_7.invoke();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }
        }, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        final PendantContainerVO pendantContainerVO = (PendantContainerVO) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        PdpTaskManager pdpTaskManager = ((AnchorV4Fragment) aLambdaS944S0100000_7.l0).getViewModel().P2;
        final AnchorV4Fragment anchorV4Fragment = (AnchorV4Fragment) aLambdaS944S0100000_7.l0;
        pdpTaskManager.LJII(new C0D3Q() { // from class: X.0CvD
            @Override // X.C0D3Q
            public final void LIZLLL() {
                anchorV4Fragment.getPendantContainerComponentProxy().LJIILLIIL(pendantContainerVO);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }
        }, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        selectSubscribe.withState(((AnchorV4Fragment) aLambdaS944S0100000_7.l0).getViewModel(), new ALambdaS480S0200000_7((AnchorV4Fragment) aLambdaS944S0100000_7.l0, (AnchorV4Fragment) obj2, (List<String>) 36));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        selectSubscribe.withState(((AnchorV4Fragment) aLambdaS944S0100000_7.l0).getViewModel(), new ALambdaS480S0200000_7((Map) obj2, (Map<String, ? extends Object>) aLambdaS944S0100000_7.l0, (AnchorV4Fragment) 37));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        selectSubscribe.withState(((AnchorV4Fragment) aLambdaS944S0100000_7.l0).getViewModel(), new ALambdaS133S1100000_7((AnchorV4Fragment) aLambdaS944S0100000_7.l0, (String) obj2, 5));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        selectSubscribe.withState(((AnchorV4Fragment) aLambdaS944S0100000_7.l0).getViewModel(), new ALambdaS480S0200000_7((AnchorV4Fragment) aLambdaS944S0100000_7.l0, (PromotionRecommendResponse) obj2, 38));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        List list = (List) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (list != null && (!list.isEmpty())) {
            selectSubscribe.withState(((AnchorV4Fragment) aLambdaS944S0100000_7.l0).getViewModel(), new ALambdaS480S0200000_7((AnchorV4Fragment) aLambdaS944S0100000_7.l0, (AnchorV4Fragment) list, (List<String>) 39));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        selectSubscribe.withState(((AnchorV4Fragment) aLambdaS944S0100000_7.l0).getViewModel(), new ALambdaS480S0200000_7((C326790Ckk) obj2, (AnchorV4Fragment) aLambdaS944S0100000_7.l0, 40));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        selectSubscribe.withState(((AnchorV4Fragment) aLambdaS944S0100000_7.l0).getViewModel(), new ALambdaS891S0100000_7((AnchorV4Fragment) aLambdaS944S0100000_7.l0, BuildConfig.VERSION_CODE));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        BottomNavVO bottomNavVO = (BottomNavVO) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        AnchorV4Fragment anchorV4Fragment = (AnchorV4Fragment) aLambdaS944S0100000_7.l0;
        if (anchorV4Fragment.bottomNavSliceComponent != null) {
            C334970Cxw c334970CxwLIZ = C328290CnA.LIZ(anchorV4Fragment.getViewModel());
            AnchorV4Fragment anchorV4Fragment2 = (AnchorV4Fragment) aLambdaS944S0100000_7.l0;
            if (c334970CxwLIZ != null) {
                c334970CxwLIZ.LIZ();
            }
            C325920CjL c325920CjL = anchorV4Fragment2.bottomNavSliceComponent;
            if (c325920CjL != null) {
                c325920CjL.LJI(bottomNavVO);
            }
            if (c334970CxwLIZ != null) {
                c334970CxwLIZ.LIZIZ();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        selectSubscribe.withState(((AnchorV4Fragment) aLambdaS944S0100000_7.l0).getViewModel(), new ALambdaS480S0200000_7((AnchorV4Fragment) aLambdaS944S0100000_7.l0, (AnchorV4Fragment) obj2, (List<String>) 41));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        C327960Cmd c327960Cmd = (C327960Cmd) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        ((AnchorV4Fragment) aLambdaS944S0100000_7.l0).getHalfTopBannerComponent().LJJJJ(c327960Cmd, ((AnchorV4Fragment) aLambdaS944S0100000_7.l0).getStrandRelatedComponent().i);
        ((AnchorV4Fragment) aLambdaS944S0100000_7.l0).getTabBindAndScrollReactComponent().LJJJJI(c327960Cmd);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        selectSubscribe.withState(((AnchorV4Fragment) aLambdaS944S0100000_7.l0).getViewModel(), new ALambdaS891S0100000_7((AnchorV4Fragment) aLambdaS944S0100000_7.l0, 122));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        selectSubscribe.withState(((AnchorV4Fragment) aLambdaS944S0100000_7.l0).getViewModel(), new ALambdaS891S0100000_7((AnchorV4Fragment) aLambdaS944S0100000_7.l0, 123));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        selectSubscribe.withState(((BaseProductDetailPage) aLambdaS944S0100000_7.l0).LJIIIIZZ(), new ALambdaS480S0200000_7((BaseProductDetailPage) aLambdaS944S0100000_7.l0, (BaseProductDetailPage) obj2, (List<String>) 43));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        selectSubscribe.withState(((BaseProductDetailPage) aLambdaS944S0100000_7.l0).LJIIIIZZ(), new ALambdaS480S0200000_7((BaseProductDetailPage) aLambdaS944S0100000_7.l0, (C326790Ckk) obj2, 44));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        BottomNavVO bottomNavVO = (BottomNavVO) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        BaseProductDetailPage baseProductDetailPage = (BaseProductDetailPage) aLambdaS944S0100000_7.l0;
        if (baseProductDetailPage.n != null) {
            C334970Cxw c334970CxwLIZ = C328290CnA.LIZ(baseProductDetailPage.LJIIIIZZ());
            BaseProductDetailPage baseProductDetailPage2 = (BaseProductDetailPage) aLambdaS944S0100000_7.l0;
            if (c334970CxwLIZ != null) {
                c334970CxwLIZ.LIZ();
            }
            C325920CjL c325920CjL = baseProductDetailPage2.n;
            if (c325920CjL != null) {
                c325920CjL.LJI(bottomNavVO);
            }
            if (c334970CxwLIZ != null) {
                c334970CxwLIZ.LIZIZ();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        selectSubscribe.withState(((BaseProductDetailPage) aLambdaS944S0100000_7.l0).LJIIIIZZ(), new ALambdaS480S0200000_7((BaseProductDetailPage) aLambdaS944S0100000_7.l0, (BaseProductDetailPage) obj2, (List<String>) 45));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        SmallVideoWindowVO smallVideoWindowVO = (SmallVideoWindowVO) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        InterfaceC325790Cj8 interfaceC325790Cj8 = (InterfaceC325790Cj8) ((BaseProductDetailPage) aLambdaS944S0100000_7.l0).r.LIZ.LJI.LIZ(InterfaceC325790Cj8.class);
        if (interfaceC325790Cj8 != null) {
            interfaceC325790Cj8.LJII(smallVideoWindowVO);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        selectSubscribe.withState(((BaseProductDetailPage) aLambdaS944S0100000_7.l0).LJIIIIZZ(), new ALambdaS480S0200000_7((Map) obj2, (Map<String, ? extends Object>) aLambdaS944S0100000_7.l0, (BaseProductDetailPage) 46));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        selectSubscribe.withState(((BaseProductDetailPage) aLambdaS944S0100000_7.l0).LJIIIIZZ(), new ALambdaS891S0100000_7((BaseProductDetailPage) aLambdaS944S0100000_7.l0, 131));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        PlayBackEntryVO playBackEntryVO = (PlayBackEntryVO) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        InterfaceC327380Clh interfaceC327380Clh = (InterfaceC327380Clh) ((BaseProductDetailPage) aLambdaS944S0100000_7.l0).r.LIZ.LJI.LIZ(InterfaceC327380Clh.class);
        if (interfaceC327380Clh != null) {
            interfaceC327380Clh.LJIIIZ(playBackEntryVO, ((BaseProductDetailPage) aLambdaS944S0100000_7.l0).LJIIIIZZ());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        selectSubscribe.withState(((BaseProductDetailPage) aLambdaS944S0100000_7.l0).LJIIIIZZ(), new ALambdaS133S1100000_7((BaseProductDetailPage) aLambdaS944S0100000_7.l0, (String) obj2, 6));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        final C326980Cl3 c326980Cl3 = (C326980Cl3) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        PdpTaskManager pdpTaskManager = ((BaseProductDetailPage) aLambdaS944S0100000_7.l0).LJIIIIZZ().P2;
        final BaseProductDetailPage baseProductDetailPage = (BaseProductDetailPage) aLambdaS944S0100000_7.l0;
        pdpTaskManager.LJII(new C0D3Q() { // from class: X.0ClL
            @Override // X.C0D3Q
            public final void LIZLLL() {
                InterfaceC327190ClO interfaceC327190ClO;
                if (C327200ClP.LIZIZ(baseProductDetailPage.LJIIIIZZ()) == null && (interfaceC327190ClO = (InterfaceC327190ClO) baseProductDetailPage.r.LIZ.LJI.LIZ(InterfaceC327190ClO.class)) != null) {
                    interfaceC327190ClO.LJJII(c326980Cl3);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }
        }, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        final PendantContainerVO pendantContainerVO = (PendantContainerVO) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        PdpTaskManager pdpTaskManager = ((BaseProductDetailPage) aLambdaS944S0100000_7.l0).LJIIIIZZ().P2;
        final BaseProductDetailPage baseProductDetailPage = (BaseProductDetailPage) aLambdaS944S0100000_7.l0;
        pdpTaskManager.LJII(new C0D3Q() { // from class: X.0Csn
            @Override // X.C0D3Q
            public final void LIZLLL() {
                InterfaceC328330CnE interfaceC328330CnELJ = baseProductDetailPage.r.LJ();
                if (interfaceC328330CnELJ != null) {
                    interfaceC328330CnELJ.LJIILLIIL(pendantContainerVO);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }
        }, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        InterfaceC329780CpZ interfaceC329780CpZ;
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        HeadMoreVideo headMoreVideo = (HeadMoreVideo) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (headMoreVideo != null && (interfaceC329780CpZ = (InterfaceC329780CpZ) ((BaseProductDetailPage) aLambdaS944S0100000_7.l0).r.LIZ.LJI.LIZ(InterfaceC329780CpZ.class)) != null) {
            interfaceC329780CpZ.LJJI(headMoreVideo);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        selectSubscribe.withState(((BaseProductDetailPage) aLambdaS944S0100000_7.l0).LJIIIIZZ(), new ALambdaS891S0100000_7((BaseProductDetailPage) aLambdaS944S0100000_7.l0, 132));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        AnchorV4Adapter anchorV4AdapterLJIIL;
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        C319600CXz c319600CXz = (C319600CXz) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        InterfaceC325800Cj9 interfaceC325800Cj9LIZIZ = ((HalfScreenProductDetailPage) aLambdaS944S0100000_7.l0).r.LIZIZ();
        if (interfaceC325800Cj9LIZIZ != null && (anchorV4AdapterLJIIL = interfaceC325800Cj9LIZIZ.LJIIL()) != null) {
            C324620ChF.LIZ(anchorV4AdapterLJIIL, c319600CXz);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        int iIntValue;
        boolean z;
        PdpPackRequestParam req = (PdpPackRequestParam) obj;
        PackResponseDTO pack = (PackResponseDTO) obj2;
        Intrinsics.checkNotNullParameter(req, "req");
        Intrinsics.checkNotNullParameter(pack, "pack");
        ((AnchorV4Repository) aLambdaS944S0100000_7.l0).getClass();
        Integer numLJJ = AnchorV4Repository.LJJ(req);
        if (numLJJ != null) {
            iIntValue = numLJJ.intValue();
        } else {
            iIntValue = 120000;
        }
        if (System.currentTimeMillis() - pack.getTimestamp() > iIntValue) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) throws JSONException {
        int iIntValue = ((Number) obj).intValue();
        String msg = (String) obj2;
        Intrinsics.checkNotNullParameter(msg, "msg");
        C0DOI c0doiLJFF = C0DOI.LJFF((String) ((AnchorV4VM) aLambdaS944S0100000_7.l0).Q.getValue());
        if (c0doiLJFF != null) {
            String str = "0";
            c0doiLJFF.LJIIIIZZ("success", "0");
            c0doiLJFF.LJIIIIZZ("error_msg", msg);
            if (iIntValue == 7192) {
                str = ProfileManager.VERSION;
            }
            c0doiLJFF.LJIIIIZZ("force_canceled", str);
            c0doiLJFF.LJI();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) throws JSONException {
        int iIntValue = ((Number) obj).intValue();
        String msg = (String) obj2;
        Intrinsics.checkNotNullParameter(msg, "msg");
        C0DOI c0doiLJFF = C0DOI.LJFF((String) ((AnchorV4VM) aLambdaS944S0100000_7.l0).Q.getValue());
        if (c0doiLJFF != null) {
            String str = "0";
            c0doiLJFF.LJIIIIZZ("success", "0");
            c0doiLJFF.LJIIIIZZ("error_msg", msg);
            if (iIntValue == 7192) {
                str = ProfileManager.VERSION;
            }
            c0doiLJFF.LJIIIIZZ("force_canceled", str);
            c0doiLJFF.LJI();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        RectF rectF = (RectF) obj2;
        Intrinsics.checkNotNullParameter((View) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(rectF, "rectF");
        ((AnchorV4PhotoWithTitleVH) aLambdaS944S0100000_7.l0).i.setVisibility(0);
        ((AnchorV4PhotoWithTitleVH) aLambdaS944S0100000_7.l0).h.setTranslationY(rectF.bottom + AnchorV4PhotoWithTitleVH.k);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$104(kotlin.jvm.internal.ALambdaS944S0100000_7 r7, java.lang.Object r8, java.lang.Object r9) {
        /*
            com.bytedance.jedi.arch.IdentitySubscriber r8 = (com.bytedance.jedi.arch.IdentitySubscriber) r8
            X.0DHV r9 = (X.C0DHV) r9
            java.lang.String r0 = "$this$selectSubscribe"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            com.bytedance.android.ec.sdk.log.ECLogService r1 = com.bytedance.android.ec.sdk.log.ECLogService.INSTANCE
            java.lang.String r0 = "lgz_log_debug"
            com.bytedance.android.ec.sdk.log.ECLogService$ECLogger r1 = r1.tag(r0)
            java.lang.String r0 = "insert searchCard"
            r1.d(r0)
            if (r9 == 0) goto L4f
            java.lang.Object r0 = r7.l0
            com.bytedance.android.shopping.feed.fragment.ProductFeedContentFragment r0 = (com.bytedance.android.shopping.feed.fragment.ProductFeedContentFragment) r0
            X.0DF7 r5 = r0.r
            if (r5 == 0) goto L48
            com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel r0 = r5.LIZIZ
            X.0DE8 r6 = r0.N
            if (r6 == 0) goto L48
            X.0DHV r0 = r6.LJIIIIZZ()
            r4 = -1
            if (r0 == 0) goto L52
            int r3 = r0.LJIIL()
            if (r3 <= 0) goto L53
            java.util.List<X.0DE8> r0 = r5.LJFF
            int r0 = r0.size()
            if (r3 >= r0) goto L53
            java.util.List<X.0DE8> r0 = r5.LJFF
            r0.add(r3, r6)
        L40:
            int r0 = r5.LIZLLL
            if (r3 >= r0) goto L48
            int r0 = r0 + 1
            r5.LIZLLL = r0
        L48:
            java.lang.Object r0 = r7.l0
            com.bytedance.android.shopping.feed.fragment.ProductFeedContentFragment r0 = (com.bytedance.android.shopping.feed.fragment.ProductFeedContentFragment) r0
            r0.notifyListChanged()
        L4f:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L52:
            r3 = -1
        L53:
            com.bytedance.android.shopping.feed.event.FeedProductEventTracker r1 = com.bytedance.android.shopping.feed.event.FeedProductEventTracker.LIZ
            android.content.Context r2 = r5.LIZ
            X.0DHV r0 = r6.LJIIIIZZ()
            if (r0 == 0) goto L61
            int r4 = r0.LJIIZILJ()
        L61:
            r1.getClass()
            X.0DFR r1 = new X.0DFR
            r1.<init>()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            r1.a = r0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            r1.b = r0
            r0 = 0
            X.C0D93.LIZJ(r1, r2, r0)
            goto L40
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS944S0100000_7.invoke$104(kotlin.jvm.internal.ALambdaS944S0100000_7, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        C0DHV c0dhvLJIIIIZZ;
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        String prodId = (String) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (prodId != null && prodId.length() != 0) {
            C0DF7 c0df7 = ((ProductFeedContentFragment) aLambdaS944S0100000_7.l0).r;
            if (c0df7 != null) {
                Intrinsics.checkNotNullParameter(prodId, "prodId");
                Iterator<C0DE8> it = c0df7.LJFF.iterator();
                while (it.hasNext()) {
                    C0DE8 next = it.next();
                    if (Intrinsics.areEqual(next.LJ(), prodId) && (c0dhvLJIIIIZZ = next.LJIIIIZZ()) != null && c0dhvLJIIIIZZ.LIZIZ == 1001) {
                        it.remove();
                    }
                }
            }
            ((ProductFeedContentFragment) aLambdaS944S0100000_7.l0).notifyListChanged();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        C0E2U c0e2u = (C0E2U) obj;
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZJ("OrderListHeadHelper", AFLambdaS303S0000000_7.get$arr$(584));
        OrderListHeadRefreshHelper orderListHeadRefreshHelper = (OrderListHeadRefreshHelper) aLambdaS944S0100000_7.l0;
        Scroller scroller = orderListHeadRefreshHelper.LIZLLL;
        int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(orderListHeadRefreshHelper.LIZIZ);
        OrderListHeadRefreshHelper orderListHeadRefreshHelper2 = (OrderListHeadRefreshHelper) aLambdaS944S0100000_7.l0;
        scroller.startScroll(0, iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY, 0, (-orderListHeadRefreshHelper2.LJ) - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(orderListHeadRefreshHelper2.LIZIZ), ((OrderListHeadRefreshHelper) aLambdaS944S0100000_7.l0).LJFF);
        ((OrderListHeadRefreshHelper) aLambdaS944S0100000_7.l0).LIZIZ.invalidate();
        if (c0e2u != null) {
            c0e2u.LIZ(null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        C0E2U c0e2u = (C0E2U) obj;
        if (!(obj2 instanceof DownLinkDataResponse)) {
            OrderCommonErrorMonitorKt.LIZ(((OrderListHeadRefreshHelper) aLambdaS944S0100000_7.l0).LIZ.zV().c, "SERIOUS_BUSINESS_ERROR", "OrderListHeadHelper-startHeadRefresh: data is not DownLinkDataResponse", MapsKt__MapsKt.emptyMap());
        } else {
            Lazy lazy = OrderCommonLog.LIZ;
            OrderCommonLog.LIZJ("OrderListHeadHelper", AFLambdaS303S0000000_7.get$arr$(588));
            OrderListRefreshHelper orderListRefreshHelper = ((OrderListHeadRefreshHelper) aLambdaS944S0100000_7.l0).LIZ.G;
            if (orderListRefreshHelper != null) {
                orderListRefreshHelper.LIZLLL(OrderListRequestType.HEAD_REQUEST, (DownLinkDataResponse) obj2, AFLambdaS303S0000000_7.get$arr$(589));
            }
            if (c0e2u != null) {
                c0e2u.LIZ(null);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        SkuYataSkeletonLoadingStatus skuYataSkeletonLoadingStatus;
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        C351520DjX c351520DjX = (C351520DjX) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        Lazy lazy = SkuCommonLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadStatus receive(");
        if (c351520DjX != null) {
            skuYataSkeletonLoadingStatus = c351520DjX.LIZ;
        } else {
            skuYataSkeletonLoadingStatus = null;
        }
        sb.append(skuYataSkeletonLoadingStatus);
        sb.append(')');
        SkuCommonLog.LIZJ("SkuYataFragmentPage", StringBuilderCache.release(sb));
        if (c351520DjX != null) {
            int i = C351450DjQ.LIZ[c351520DjX.LIZ.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        ((SkuYataFragment) aLambdaS944S0100000_7.l0).getStatusController().LIZ(c351520DjX.LIZIZ, c351520DjX.LIZJ);
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    ((SkuYataFragment) aLambdaS944S0100000_7.l0).getStatusController().LIZIZ("LoadingSuccess");
                }
            } else {
                ((SkuYataFragment) aLambdaS944S0100000_7.l0).getStatusController().LIZJ(SkuYataStatusController.StatusType.SKELETON);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((Boolean) obj2).booleanValue();
        if (zBooleanValue) {
            ((CollectComponent) aLambdaS944S0100000_7.l0).LIZ();
        } else {
            ECProcessMonitor.LIZ.getClass();
            C335990Cza c335990CzaLIZIZ = ECProcessMonitor.LIZIZ("ec_product_detail", "collect");
            String strLIZ = C331310Cs2.LIZ(((CollectComponent) aLambdaS944S0100000_7.l0).LIZ);
            if (strLIZ == null) {
                strLIZ = "";
            }
            c335990CzaLIZIZ.LJIIJ(-3, "", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("product_type", strLIZ)));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        FindSameSource sourceType;
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        InterfaceC321780Ccf interfaceC321780Ccf = (InterfaceC321780Ccf) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (interfaceC321780Ccf != null && (sourceType = interfaceC321780Ccf.getSourceType()) != null) {
            int i = C325760Cj5.LIZ[sourceType.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        Iterator<Function1<Object, Unit>> it = ((AnchorV4Activity) aLambdaS944S0100000_7.l0).h4().F.iterator();
                        while (it.hasNext()) {
                            it.next().invoke(interfaceC321780Ccf);
                        }
                    }
                } else {
                    Iterator<Function1<Object, Unit>> it2 = ((AnchorV4Activity) aLambdaS944S0100000_7.l0).h4().E.iterator();
                    while (it2.hasNext()) {
                        it2.next().invoke(interfaceC321780Ccf);
                    }
                }
            } else {
                ((AnchorV4Activity) aLambdaS944S0100000_7.l0).a4().LJIJI(interfaceC321780Ccf.getFeedStruct());
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$35(kotlin.jvm.internal.ALambdaS944S0100000_7 r4, java.lang.Object r5, java.lang.Object r6) {
        /*
            com.bytedance.jedi.arch.IdentitySubscriber r5 = (com.bytedance.jedi.arch.IdentitySubscriber) r5
            com.bytedance.android.shopping.anchorv4.leftpan.LeftPanGuideVO r6 = (com.bytedance.android.shopping.anchorv4.leftpan.LeftPanGuideVO) r6
            java.lang.String r0 = "$this$selectSubscribe"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.Object r0 = r4.l0
            com.bytedance.android.shopping.anchorv4.containers.AnchorV4Activity r0 = (com.bytedance.android.shopping.anchorv4.containers.AnchorV4Activity) r0
            kotlin.Lazy r0 = r0.f7043t
            java.lang.Object r5 = r0.getValue()
            X.0CfB r5 = (X.C323340CfB) r5
            if (r6 == 0) goto L5b
            r5.LJ = r6
            com.bytedance.android.shopping.anchorv4.leftpan.LeftPanGuideLayout r1 = r5.LIZJ
            if (r1 == 0) goto L21
            r0 = 1
            X.C0DU9.LJII(r1, r0)
        L21:
            com.bytedance.android.shopping.anchorv4.leftpan.LeftPanGuideVO r0 = r5.LJ
            if (r0 == 0) goto L38
            com.bytedance.android.shopping.anchorv4.leftpan.LeftPanGuideDisplay r0 = r0.getLeftPanGuideDisplay()
            if (r0 == 0) goto L38
            java.lang.String r1 = r0.getText()
            if (r1 == 0) goto L38
            com.bytedance.android.shopping.anchorv4.leftpan.LeftPanGuideView r0 = r5.LIZLLL
            if (r0 == 0) goto L38
            r0.setGuideText(r1)
        L38:
            com.bytedance.android.shopping.anchorv4.leftpan.LeftPanGuideMeta r0 = r6.getLeftPanGuideMeta()
            if (r0 == 0) goto L5b
            java.lang.String r4 = r0.getJumpUrl()
            if (r4 == 0) goto L5b
            com.bytedance.android.shopping.anchorv4.leftpan.LeftPanGuideLayout r3 = r5.LIZJ
            if (r3 == 0) goto L5b
            com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM r2 = r5.LIZ
            androidx.recyclerview.widget.RecyclerView r1 = r5.LIZIZ
            java.lang.String r0 = "anchorV4VM"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            r3.c = r4
            r3.d = r2
            r3.e = r1
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != 0) goto L63
        L5b:
            com.bytedance.android.shopping.anchorv4.leftpan.LeftPanGuideLayout r1 = r5.LIZJ
            if (r1 == 0) goto L63
            r0 = 0
            X.C0DU9.LJII(r1, r0)
        L63:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS944S0100000_7.invoke$35(kotlin.jvm.internal.ALambdaS944S0100000_7, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        List<HeaderContentModel> cells;
        String findSameUrl;
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        AnchorV4HeadV2VO anchorV4HeadV2VO = (AnchorV4HeadV2VO) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (anchorV4HeadV2VO != null) {
            AnchorV4VM anchorV4VMH4 = ((AnchorV4Activity) aLambdaS944S0100000_7.l0).h4();
            Lazy<Boolean> lazy = TopGuideGaussComponent.e;
            anchorV4VMH4.M = C331420CsD.LIZ();
            ((AnchorV4Activity) aLambdaS944S0100000_7.l0).X3();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (anchorV4HeadV2VO != null && (cells = anchorV4HeadV2VO.getCells()) != null) {
            for (HeaderContentModel headerContentModel : cells) {
                HeaderMediaModel media = headerContentModel.getMedia();
                if (media != null && media.getSupportPreview() && (findSameUrl = headerContentModel.getMedia().getFindSameUrl()) != null) {
                    linkedHashMap.put(Integer.valueOf(headerContentModel.getMedia().getPreviewIndex()), findSameUrl);
                }
            }
        }
        InterfaceC330420Cqb interfaceC330420CqbMl1 = ((AnchorV4Activity) aLambdaS944S0100000_7.l0).h4().ml1();
        if (interfaceC330420CqbMl1 != null) {
            interfaceC330420CqbMl1.refreshGalleryFindSameSchema(linkedHashMap);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        BottomButtonMeta bottomButtonMeta;
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        BottomButtonVO bottomButtonVO = (BottomButtonVO) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        AnchorV4Fragment anchorV4Fragment = (AnchorV4Fragment) aLambdaS944S0100000_7.l0;
        if (anchorV4Fragment.bottomButtonComponent != null) {
            C334970Cxw c334970CxwLIZ = C328290CnA.LIZ(anchorV4Fragment.getViewModel());
            AnchorV4Fragment anchorV4Fragment2 = (AnchorV4Fragment) aLambdaS944S0100000_7.l0;
            if (c334970CxwLIZ != null) {
                c334970CxwLIZ.LIZ();
            }
            BottomButtonComponent bottomButtonComponent = anchorV4Fragment2.bottomButtonComponent;
            if (bottomButtonComponent != null) {
                bottomButtonComponent.LJ(bottomButtonVO);
            }
            if (c334970CxwLIZ != null) {
                c334970CxwLIZ.LIZIZ();
            }
        }
        AnchorV4VM viewModel = ((AnchorV4Fragment) aLambdaS944S0100000_7.l0).getViewModel();
        if (bottomButtonVO != null && (bottomButtonMeta = bottomButtonVO.getBottomButtonMeta()) != null) {
            viewModel.R = bottomButtonMeta;
        } else {
            viewModel.getClass();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        FindSameSource sourceType;
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        InterfaceC321780Ccf interfaceC321780Ccf = (InterfaceC321780Ccf) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (interfaceC321780Ccf != null && (sourceType = interfaceC321780Ccf.getSourceType()) != null) {
            int i = C325750Cj4.LIZ[sourceType.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    Iterator<Function1<Object, Unit>> it = ((AnchorV4Fragment) aLambdaS944S0100000_7.l0).getViewModel().F.iterator();
                    while (it.hasNext()) {
                        it.next().invoke(interfaceC321780Ccf);
                    }
                }
            } else {
                Iterator<Function1<Object, Unit>> it2 = ((AnchorV4Fragment) aLambdaS944S0100000_7.l0).getViewModel().E.iterator();
                while (it2.hasNext()) {
                    it2.next().invoke(interfaceC321780Ccf);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        String schema = (String) obj;
        ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(schema, "schema");
        Context context = ((AnchorV3Starter) aLambdaS944S0100000_7.l0).LIZ;
        Uri uri = Uri.parse(schema);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        AnchorV3Starter anchorV3Starter = (AnchorV3Starter) aLambdaS944S0100000_7.l0;
        new PdpStarter(context, uri, new PdpCustomizableParams(anchorV3Starter.LJIILJJIL, anchorV3Starter.LJIJJ, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null)).LJIIIIZZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        BottomButtonMeta bottomButtonMeta;
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        BottomButtonVO bottomButtonVO = (BottomButtonVO) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        BaseProductDetailPage baseProductDetailPage = (BaseProductDetailPage) aLambdaS944S0100000_7.l0;
        if (baseProductDetailPage.f7044m != null) {
            C334970Cxw c334970CxwLIZ = C328290CnA.LIZ(baseProductDetailPage.LJIIIIZZ());
            BaseProductDetailPage baseProductDetailPage2 = (BaseProductDetailPage) aLambdaS944S0100000_7.l0;
            if (c334970CxwLIZ != null) {
                c334970CxwLIZ.LIZ();
            }
            BottomButtonComponent bottomButtonComponent = baseProductDetailPage2.f7044m;
            if (bottomButtonComponent != null) {
                bottomButtonComponent.LJ(bottomButtonVO);
            }
            if (c334970CxwLIZ != null) {
                c334970CxwLIZ.LIZIZ();
            }
        }
        AnchorV4VM anchorV4VMLJIIIIZZ = ((BaseProductDetailPage) aLambdaS944S0100000_7.l0).LJIIIIZZ();
        if (bottomButtonVO != null && (bottomButtonMeta = bottomButtonVO.getBottomButtonMeta()) != null) {
            anchorV4VMLJIIIIZZ.R = bottomButtonMeta;
        } else {
            anchorV4VMLJIIIIZZ.getClass();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        IdentitySubscriber subscribe = (IdentitySubscriber) obj;
        AnchorV4State it = (AnchorV4State) obj2;
        Intrinsics.checkNotNullParameter(subscribe, "$this$subscribe");
        Intrinsics.checkNotNullParameter(it, "it");
        List<ISlcAdapterItem> componentVOS = it.getComponentVOS();
        C0CWZ detailHeadVO = it.getDetailHeadVO();
        List<C0CYK> detailImageVOS = it.getDetailImageVOS();
        List<C0CZO> unifiedTipsVOS = it.getUnifiedTipsVOS();
        List<C332620Cu9> guessUVOS = it.getGuessUVOS();
        C327490Cls showGuessULike = it.getShowGuessULike();
        C326790Ckk collapseInfo = it.getCollapseInfo();
        PromotionRecommendResponse shopRecommends = it.getShopRecommends();
        List<ISlcAdapterItem> instantRevisionRecommendData = it.getInstantRevisionRecommendData();
        C328700Cnp c328700Cnp = new C328700Cnp(showGuessULike, shopRecommends, collapseInfo, detailHeadVO, componentVOS, detailImageVOS, unifiedTipsVOS, guessUVOS, instantRevisionRecommendData);
        if (!ObjectHelper.LIZ(((BaseProductDetailPage) aLambdaS944S0100000_7.l0).o, c328700Cnp)) {
            BaseProductDetailPage baseProductDetailPage = (BaseProductDetailPage) aLambdaS944S0100000_7.l0;
            baseProductDetailPage.o = c328700Cnp;
            InterfaceC325800Cj9 interfaceC325800Cj9LIZIZ = baseProductDetailPage.r.LIZIZ();
            if (interfaceC325800Cj9LIZIZ != null) {
                interfaceC325800Cj9LIZIZ.LJJIJIL(showGuessULike, shopRecommends, collapseInfo, detailHeadVO, componentVOS, detailImageVOS, unifiedTipsVOS, guessUVOS, instantRevisionRecommendData);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        FindSameSource sourceType;
        InterfaceC325800Cj9 interfaceC325800Cj9LIZIZ;
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        InterfaceC321780Ccf interfaceC321780Ccf = (InterfaceC321780Ccf) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (interfaceC321780Ccf != null && (sourceType = interfaceC321780Ccf.getSourceType()) != null) {
            int i = C325770Cj6.LIZ[sourceType.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        Iterator<Function1<Object, Unit>> it = ((BaseProductDetailPage) aLambdaS944S0100000_7.l0).LJIIIIZZ().F.iterator();
                        while (it.hasNext()) {
                            it.next().invoke(interfaceC321780Ccf);
                        }
                    }
                } else {
                    Iterator<Function1<Object, Unit>> it2 = ((BaseProductDetailPage) aLambdaS944S0100000_7.l0).LJIIIIZZ().E.iterator();
                    while (it2.hasNext()) {
                        it2.next().invoke(interfaceC321780Ccf);
                    }
                }
            } else if (((BaseProductDetailPage) aLambdaS944S0100000_7.l0).LJIIJ() && (interfaceC325800Cj9LIZIZ = ((BaseProductDetailPage) aLambdaS944S0100000_7.l0).r.LIZIZ()) != null) {
                interfaceC325800Cj9LIZIZ.LJIJI(interfaceC321780Ccf.getFeedStruct());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        RecyclerView recyclerView;
        Integer num;
        GalleryLayerItemStateManager galleryLayerItemStateManagerLIZJ;
        View view = (View) obj;
        RectF bounds = (RectF) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        InterfaceC333330CvI interfaceC333330CvI = ((GalleryCompatAdapter) aLambdaS944S0100000_7.l0).h;
        if (interfaceC333330CvI != null && (recyclerView = interfaceC333330CvI.getRecyclerView()) != null) {
            GalleryCompatAdapter galleryCompatAdapter = (GalleryCompatAdapter) aLambdaS944S0100000_7.l0;
            Object tag = view.getTag(R.id.s9r);
            if (tag instanceof Integer) {
                num = (Integer) tag;
            } else {
                num = null;
            }
            InterfaceC333330CvI interfaceC333330CvI2 = galleryCompatAdapter.h;
            if (interfaceC333330CvI2 != null && (galleryLayerItemStateManagerLIZJ = interfaceC333330CvI2.LIZJ()) != null && recyclerView.getScrollState() == 0) {
                galleryLayerItemStateManagerLIZJ.LIZIZ(recyclerView, galleryLayerItemStateManagerLIZJ.LJIIIZ);
                int i = galleryLayerItemStateManagerLIZJ.LJIILL;
                if (num != null && num.intValue() == i) {
                    galleryLayerItemStateManagerLIZJ.LJIIIIZZ(galleryLayerItemStateManagerLIZJ.LJIIIZ);
                }
            }
            InterfaceC333330CvI interfaceC333330CvI3 = galleryCompatAdapter.h;
            if (interfaceC333330CvI3 != null) {
                interfaceC333330CvI3.LIZIZ(view, bounds);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        final GallerySliceVisibilityConfig gallerySliceVisibilityConfig;
        int animType;
        GalleryPendants pendants;
        GalleryConfig config;
        Map<String, GallerySliceVisibilityConfig> visibility;
        ISlice slice = (ISlice) obj;
        final View view = (View) obj2;
        Intrinsics.checkNotNullParameter(slice, "slice");
        Intrinsics.checkNotNullParameter(view, "view");
        GalleryVO galleryVO = ((C329170Coa) aLambdaS944S0100000_7.l0).LJII;
        if (galleryVO != null && (pendants = galleryVO.getPendants()) != null && (config = pendants.getConfig()) != null && (visibility = config.getVisibility()) != null) {
            gallerySliceVisibilityConfig = visibility.get(slice.getSliceId());
        } else {
            gallerySliceVisibilityConfig = null;
        }
        GalleryLayerItemStateManager galleryLayerItemStateManager = ((C329170Coa) aLambdaS944S0100000_7.l0).LIZ;
        if (galleryLayerItemStateManager != null) {
            if (gallerySliceVisibilityConfig != null) {
                animType = gallerySliceVisibilityConfig.getAnimType();
            } else {
                animType = 0;
            }
            final C333310CvG c333310CvG = new C333310CvG(true, animType, true, false, false, 52);
            final C329170Coa c329170Coa = (C329170Coa) aLambdaS944S0100000_7.l0;
            galleryLayerItemStateManager.LIZ(new AbstractC333320CvH(view, c333310CvG) { // from class: X.0Coc
                @Override // X.AbstractC333320CvH
                public final boolean LIZ(int i) {
                    GallerySliceVisibilityConfig gallerySliceVisibilityConfig2 = gallerySliceVisibilityConfig;
                    if (gallerySliceVisibilityConfig2 != null) {
                        c329170Coa.getClass();
                        return C329170Coa.LIZIZ(gallerySliceVisibilityConfig2, i);
                    }
                    return false;
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        C357010DsO c357010DsO;
        C357050DsS c357050DsSLIZ;
        CollectYataFirstScreenDurationMonitor collectYataFirstScreenDurationMonitor;
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        Action action = (Action) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (action != null && (c357010DsO = (C357010DsO) action.getContentIfNotHandled()) != null) {
            ((CollectYataFragment) aLambdaS944S0100000_7.l0).getClass();
            Lazy lazy = CollectCommonLog.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("refreshProtocolAction receive  queryFrom:");
            sb.append(c357010DsO.LIZ);
            CollectCommonLog.LIZJ("CollectYataFragmentPage", StringBuilderCache.release(sb));
            CollectYataQueryFetcher collectYataQueryFetcher = ((CollectYataFragment) aLambdaS944S0100000_7.l0).xV().c;
            if (collectYataQueryFetcher != null && (c357050DsSLIZ = collectYataQueryFetcher.LIZ()) != null && (collectYataFirstScreenDurationMonitor = c357050DsSLIZ.LIZJ) != null) {
                CollectYataFirstScreenDurationMonitor.LIZ(collectYataFirstScreenDurationMonitor, CollectYataFirstScreenPoint.RENDER_START);
            }
            YaTaInstance yaTaInstance = ((CollectYataFragment) aLambdaS944S0100000_7.l0).j;
            if (yaTaInstance != null) {
                DownLinkData yataData = c357010DsO.LIZIZ.getYataData();
                C0E6D c0e6d = C0E6D.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("biz_");
                sb2.append(c357010DsO.LIZ.getValue());
                yaTaInstance.LJIJJLI(yataData, c0e6d, new YataRefreshPerfMonitor(System.currentTimeMillis(), StringBuilderCache.release(sb2)), c357010DsO.LIZIZ.getLogId());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        C357320Dst c357320Dst = (C357320Dst) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        Lazy lazy = CollectCommonLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadStatus receive(");
        sb.append(c357320Dst);
        sb.append(')');
        CollectCommonLog.LIZJ("CollectYataFragmentPage", StringBuilderCache.release(sb));
        if (c357320Dst != null) {
            int i = C357200Dsh.LIZ[c357320Dst.LIZIZ.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        CollectYataFragment collectYataFragment = (CollectYataFragment) aLambdaS944S0100000_7.l0;
                        C357020DsP c357020DsP = collectYataFragment.f7086m;
                        Context contextRequireContext = collectYataFragment.requireContext();
                        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                        c357020DsP.LIZLLL(contextRequireContext, c357320Dst.LIZ, false);
                        ((CollectYataFragment) aLambdaS944S0100000_7.l0).wV().LIZIZ(c357320Dst.LIZJ);
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    CollectYataFragment collectYataFragment2 = (CollectYataFragment) aLambdaS944S0100000_7.l0;
                    C357020DsP c357020DsP2 = collectYataFragment2.f7086m;
                    Context contextRequireContext2 = collectYataFragment2.requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                    c357020DsP2.LIZLLL(contextRequireContext2, c357320Dst.LIZ, true);
                    ((CollectYataFragment) aLambdaS944S0100000_7.l0).wV().LIZJ("LoadingSuccess");
                }
            } else {
                C357020DsP c357020DsP3 = ((CollectYataFragment) aLambdaS944S0100000_7.l0).f7086m;
                CollectYataQueryFrom queryScene = c357320Dst.LIZ;
                c357020DsP3.getClass();
                Intrinsics.checkNotNullParameter(queryScene, "queryScene");
                C357030DsQ c357030DsQ = c357020DsP3.LIZJ;
                if (c357030DsQ != null) {
                    c357030DsQ.LIZLLL = true;
                    if (queryScene == CollectYataQueryFrom.LOAD_MORE) {
                        c357030DsQ.LIZJ = true;
                    }
                }
                CollectYataQueryFrom collectYataQueryFrom = c357320Dst.LIZ;
                if (collectYataQueryFrom == CollectYataQueryFrom.FIRST_ENTER) {
                    ((CollectYataFragment) aLambdaS944S0100000_7.l0).wV().LIZLLL(CollectYataStatusController.StatusType.SKELETON);
                } else if (collectYataQueryFrom == CollectYataQueryFrom.LOAD_MORE) {
                    ((CollectYataFragment) aLambdaS944S0100000_7.l0).wV().LIZLLL(CollectYataStatusController.StatusType.BOTTOM_DOUBLE_BALL_LOADING);
                } else {
                    ((CollectYataFragment) aLambdaS944S0100000_7.l0).wV().LIZLLL(CollectYataStatusController.StatusType.CENTER_DOUBLE_BALL_LOADING);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        String enterFrom;
        AnchorV3Param anchorV3ParamAl1;
        ECLogExtraData logExtraData;
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        InnerFeedPageRightWidget innerFeedPageRightWidget = ((ProductFeedContentFragment) aLambdaS944S0100000_7.l0).f;
        if (innerFeedPageRightWidget != null) {
            if (zBooleanValue && innerFeedPageRightWidget.e != null) {
                if (innerFeedPageRightWidget.d.getVisibility() != 0) {
                    innerFeedPageRightWidget.d.setVisibility(0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(innerFeedPageRightWidget.d, new ACListenerS44S0100000_7(innerFeedPageRightWidget, 33));
                }
                FeedProductEventTracker feedProductEventTracker = FeedProductEventTracker.LIZ;
                Context context = innerFeedPageRightWidget.getContext();
                ProductFeedViewModel productFeedViewModel = innerFeedPageRightWidget.f;
                if (productFeedViewModel != null && (anchorV3ParamAl1 = productFeedViewModel.al1()) != null && (logExtraData = anchorV3ParamAl1.getLogExtraData()) != null) {
                    enterFrom = logExtraData.getEnterFrom();
                } else {
                    enterFrom = null;
                }
                String enterFrom2 = String.valueOf(enterFrom);
                feedProductEventTracker.getClass();
                Intrinsics.checkNotNullParameter(enterFrom2, "enterFrom");
                Single.fromCallable(new ACallableS17S1200000_7(2, enterFrom2, context, 5)).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(182), 60), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(183), 60));
            } else {
                innerFeedPageRightWidget.d.setVisibility(8);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        String strLJ;
        C0DE8 c0de8;
        AnchorV3PromotionRequestParam requestParam;
        Integer goodPriceCardGuessLikeOpt;
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        List list = (List) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        ECLogService.INSTANCE.tag("lgz_log_debug").d("insert goodPriceCards");
        if (list != null && !list.isEmpty()) {
            AnchorV3Param anchorV3ParamAl1 = ((ProductFeedContentFragment) aLambdaS944S0100000_7.l0).xV().al1();
            if (anchorV3ParamAl1 != null && (requestParam = anchorV3ParamAl1.getRequestParam()) != null && (goodPriceCardGuessLikeOpt = requestParam.getGoodPriceCardGuessLikeOpt()) != null && goodPriceCardGuessLikeOpt.intValue() == 1) {
                C0DF7 c0df7 = ((ProductFeedContentFragment) aLambdaS944S0100000_7.l0).r;
                if (c0df7 != null) {
                    Iterator<C0DE8> it = c0df7.LIZIZ.R.iterator();
                    while (it.hasNext()) {
                        c0df7.LIZIZ(it.next());
                    }
                }
                ((ProductFeedContentFragment) aLambdaS944S0100000_7.l0).notifyListChanged();
            } else {
                C0DE8 c0de82 = (C0DE8) CollectionsKt___CollectionsKt.firstOrNull(list);
                Set<String> set = ((ProductFeedContentFragment) aLambdaS944S0100000_7.l0).xV().U;
                if (c0de82 == null || (strLJ = c0de82.LJ()) == null) {
                    strLJ = "";
                }
                boolean z = !set.contains(strLJ);
                if (c0de82 != null && z) {
                    C0DF7 c0df72 = ((ProductFeedContentFragment) aLambdaS944S0100000_7.l0).r;
                    if (c0df72 != null && (c0de8 = (C0DE8) CollectionsKt___CollectionsKt.firstOrNull((List) c0df72.LIZIZ.R)) != null) {
                        c0df72.LIZIZ(c0de8);
                    }
                    ((ProductFeedContentFragment) aLambdaS944S0100000_7.l0).notifyListChanged();
                }
            }
            ProductFeedContentFragment productFeedContentFragment = (ProductFeedContentFragment) aLambdaS944S0100000_7.l0;
            productFeedContentFragment.z.LIZ(productFeedContentFragment.xV().b.size() + ((ProductFeedContentFragment) aLambdaS944S0100000_7.l0).xV().f.size());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        StaggeredGridLayoutManager staggeredGridLayoutManager;
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        List similarProductList = (List) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        Intrinsics.checkNotNullParameter(similarProductList, "similarProductList");
        if (similarProductList.isEmpty()) {
            DoubleColorBallStatusView doubleColorBallStatusView = ((SimilarProductFragment) aLambdaS944S0100000_7.l0).loadingView;
            if (doubleColorBallStatusView != null) {
                doubleColorBallStatusView.reset();
            }
            DoubleColorBallStatusView doubleColorBallStatusView2 = ((SimilarProductFragment) aLambdaS944S0100000_7.l0).loadingView;
            if (doubleColorBallStatusView2 != null) {
                doubleColorBallStatusView2.showLoading();
            }
            RecyclerView recyclerView = ((SimilarProductFragment) aLambdaS944S0100000_7.l0).productCardRecyclerView;
            RecyclerView.LayoutManager layoutManager = null;
            if (recyclerView != null) {
                layoutManager = recyclerView.getLayoutManager();
            }
            if ((layoutManager instanceof StaggeredGridLayoutManager) && (staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager) != null) {
                staggeredGridLayoutManager.scrollToPositionWithOffset(0, 0);
            }
            RecyclerView recyclerView2 = ((SimilarProductFragment) aLambdaS944S0100000_7.l0).productCardRecyclerView;
            if (recyclerView2 != null) {
                recyclerView2.stopScroll();
            }
            RecyclerView recyclerView3 = ((SimilarProductFragment) aLambdaS944S0100000_7.l0).productCardRecyclerView;
            if (recyclerView3 != null) {
                recyclerView3.setVisibility(8);
            }
            ((SimilarProductFragment) aLambdaS944S0100000_7.l0).getSimilarProductVM().f7217m = 0;
        } else {
            DoubleColorBallStatusView doubleColorBallStatusView3 = ((SimilarProductFragment) aLambdaS944S0100000_7.l0).loadingView;
            if (doubleColorBallStatusView3 != null) {
                doubleColorBallStatusView3.reset();
            }
            RecyclerView recyclerView4 = ((SimilarProductFragment) aLambdaS944S0100000_7.l0).productCardRecyclerView;
            if (recyclerView4 != null) {
                recyclerView4.setVisibility(0);
            }
            C0DKJ c0dkj = ((SimilarProductFragment) aLambdaS944S0100000_7.l0).productCardAdapter;
            if (c0dkj != null) {
                int i = c0dkj.f1507t.f7217m;
                ArrayList arrayList = (ArrayList) c0dkj.w;
                arrayList.clear();
                arrayList.addAll(similarProductList);
                if (i == 0) {
                    c0dkj.notifyDataSetChanged();
                } else {
                    c0dkj.notifyItemRangeInserted(i, similarProductList.size() - i);
                }
                c0dkj.f1507t.f7217m = similarProductList.size();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$130(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        final C0DO3 c0do3;
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        List<SortRuleInfo> list = (List) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (list != null) {
            SimilarProductFragment similarProductFragment = (SimilarProductFragment) aLambdaS944S0100000_7.l0;
            if ((!list.isEmpty()) && (c0do3 = similarProductFragment.tabHelper) != null) {
                Context context = similarProductFragment.getContext();
                SimilarProductVM vm = similarProductFragment.getSimilarProductVM();
                TabLayout tabLayout = similarProductFragment.tabLayoutView;
                Intrinsics.checkNotNullParameter(vm, "vm");
                c0do3.LIZIZ = list;
                c0do3.LIZJ = tabLayout;
                c0do3.LIZLLL = vm;
                TabLayout.OnTabSelectedListener onTabSelectedListener = new TabLayout.OnTabSelectedListener() { // from class: X.0DO4
                    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
                    public final void onTabUnselected(TabLayout.Tab tab) {
                    }

                    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
                    public final void onTabReselected(TabLayout.Tab tab) {
                        int position;
                        List<Integer> listLIZ;
                        ImageView imageView;
                        int i;
                        int iIntValue;
                        Integer sortType;
                        C0DO3 c0do32 = c0do3;
                        c0do32.getClass();
                        if (tab != null && (listLIZ = c0do32.LIZ((position = tab.getPosition()))) != null) {
                            c0do32.LJFF++;
                            View customView = tab.getCustomView();
                            if (customView != null) {
                                imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(customView, R.id.zul);
                            } else {
                                imageView = null;
                            }
                            int iIntValue2 = 0;
                            if (c0do32.LJFF % 2 == 0) {
                                i = 1;
                            } else {
                                i = 0;
                            }
                            Integer num = (Integer) CollectionsKt___CollectionsKt.getOrNull(listLIZ, i);
                            if (num != null) {
                                if (num.intValue() == 1) {
                                    if (imageView != null) {
                                        imageView.setImageResource(R.drawable.__res_0x7f08126e);
                                    }
                                } else {
                                    if (num.intValue() != 2) {
                                        return;
                                    }
                                    if (imageView != null) {
                                        imageView.setImageResource(R.drawable.__res_0x7f08126f);
                                    }
                                }
                                StringBuilder sb = new StringBuilder();
                                SortRuleInfo sortRuleInfo = (SortRuleInfo) CollectionsKt___CollectionsKt.getOrNull(c0do32.LIZIZ, position);
                                if (sortRuleInfo != null && (sortType = sortRuleInfo.getSortType()) != null) {
                                    iIntValue = sortType.intValue();
                                } else {
                                    iIntValue = 0;
                                }
                                sb.append(iIntValue);
                                sb.append("_");
                                Integer num2 = (Integer) CollectionsKt___CollectionsKt.getOrNull(listLIZ, i);
                                if (num2 != null) {
                                    iIntValue2 = num2.intValue();
                                }
                                sb.append(iIntValue2);
                                SimilarProductVM similarProductVM = c0do32.LIZLLL;
                                if (similarProductVM != null) {
                                    similarProductVM.al1(sb.toString());
                                }
                                SimilarProductVM similarProductVM2 = c0do32.LIZLLL;
                                if (similarProductVM2 != null) {
                                    similarProductVM2.Yk1();
                                }
                                SimilarProductVM similarProductVM3 = c0do32.LIZLLL;
                                if (similarProductVM3 != null) {
                                    similarProductVM3.Zk1();
                                }
                            }
                        }
                    }

                    /* JADX WARN: Removed duplicated region for block: B:59:0x0125  */
                    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void onTabSelected(com.google.android.material.tabs.TabLayout.Tab r14) {
                        /*
                            Method dump skipped, instructions count: 300
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C0DO4.onTabSelected(com.google.android.material.tabs.TabLayout$Tab):void");
                    }
                };
                if (tabLayout != null) {
                    tabLayout.addOnTabSelectedListener(onTabSelectedListener);
                }
                for (SortRuleInfo sortRuleInfo : list) {
                    View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d0d8e, (ViewGroup) null);
                    ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.u5n)).setText(sortRuleInfo.getName());
                    if (sortRuleInfo.getSubSortType() != null) {
                        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.zul);
                        imageView.setVisibility(0);
                        imageView.setImageResource(R.drawable.__res_0x7f08126d);
                    }
                    if (tabLayout != null) {
                        TabLayout.Tab tabNewTab = tabLayout.newTab();
                        tabNewTab.setCustomView(viewInflate);
                        tabLayout.addTab(tabNewTab);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        List<HeaderContentModel> cells;
        String findSameUrl;
        View viewFindViewById;
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        AnchorV4HeadV2VO anchorV4HeadV2VO = (AnchorV4HeadV2VO) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (anchorV4HeadV2VO != null) {
            AnchorV4VM viewModel = ((AnchorV4Fragment) aLambdaS944S0100000_7.l0).getViewModel();
            Lazy<Boolean> lazy = TopGuideGaussComponent.e;
            viewModel.M = C331420CsD.LIZ();
            AnchorV4Fragment anchorV4Fragment = (AnchorV4Fragment) aLambdaS944S0100000_7.l0;
            Dialog dialog = anchorV4Fragment.getDialog();
            if (dialog != null) {
                viewFindViewById = dialog.findViewById(R.id.d2u);
            } else {
                viewFindViewById = null;
            }
            anchorV4Fragment.setContentTopMargin(viewFindViewById);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (anchorV4HeadV2VO != null && (cells = anchorV4HeadV2VO.getCells()) != null) {
            for (HeaderContentModel headerContentModel : cells) {
                HeaderMediaModel media = headerContentModel.getMedia();
                if (media != null && media.getSupportPreview() && (findSameUrl = headerContentModel.getMedia().getFindSameUrl()) != null) {
                    linkedHashMap.put(Integer.valueOf(headerContentModel.getMedia().getPreviewIndex()), findSameUrl);
                }
            }
        }
        InterfaceC330420Cqb interfaceC330420CqbMl1 = ((AnchorV4Fragment) aLambdaS944S0100000_7.l0).getViewModel().ml1();
        if (interfaceC330420CqbMl1 != null) {
            interfaceC330420CqbMl1.refreshGalleryFindSameSchema(linkedHashMap);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        List<HeaderContentModel> cells;
        String findSameUrl;
        HeadGaussRecyclerView headGaussRecyclerView;
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        AnchorV4HeadV2VO anchorV4HeadV2VO = (AnchorV4HeadV2VO) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        Lazy<Boolean> lazy = TopGuideGaussComponent.e;
        if (C331420CsD.LIZ()) {
            ((BaseProductDetailPage) aLambdaS944S0100000_7.l0).LJIIIIZZ().M = true;
            C331740Csj c331740Csj = ((BaseProductDetailPage) aLambdaS944S0100000_7.l0).k;
            if (c331740Csj != null && (headGaussRecyclerView = c331740Csj.LJ) != null) {
                headGaussRecyclerView.setVisibility(0);
            }
            ((BaseProductDetailPage) aLambdaS944S0100000_7.l0).LJIIL();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (anchorV4HeadV2VO != null && (cells = anchorV4HeadV2VO.getCells()) != null) {
            for (HeaderContentModel headerContentModel : cells) {
                HeaderMediaModel media = headerContentModel.getMedia();
                if (media != null && media.getSupportPreview() && (findSameUrl = headerContentModel.getMedia().getFindSameUrl()) != null) {
                    linkedHashMap.put(Integer.valueOf(headerContentModel.getMedia().getPreviewIndex()), findSameUrl);
                }
            }
        }
        InterfaceC330420Cqb interfaceC330420CqbMl1 = ((BaseProductDetailPage) aLambdaS944S0100000_7.l0).LJIIIIZZ().ml1();
        if (interfaceC330420CqbMl1 != null) {
            interfaceC330420CqbMl1.refreshGalleryFindSameSchema(linkedHashMap);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        LoadState state = (LoadState) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        Intrinsics.checkNotNullParameter(state, "state");
        if (state == LoadState.FAILED) {
            ((AnchorV3DualStreamActivity) aLambdaS944S0100000_7.l0).X3().setVisibility(8);
            ((View) ((AnchorV3DualStreamActivity) aLambdaS944S0100000_7.l0).e.getValue()).setVisibility(0);
            ((AnchorV3SwipeRefreshLayout) ((AnchorV3DualStreamActivity) aLambdaS944S0100000_7.l0).h.getValue()).LIZ();
            ((ECSloganLoadingAnimationView) ((AnchorV3DualStreamActivity) aLambdaS944S0100000_7.l0).g.getValue()).setVisibility(8);
        }
        if (state == LoadState.LOADING) {
            ((AnchorV3DualStreamActivity) aLambdaS944S0100000_7.l0).X3().setVisibility(0);
            ((View) ((AnchorV3DualStreamActivity) aLambdaS944S0100000_7.l0).e.getValue()).setVisibility(8);
        }
        if (state == LoadState.LOADED) {
            ((ECSloganLoadingAnimationView) ((AnchorV3DualStreamActivity) aLambdaS944S0100000_7.l0).g.getValue()).setVisibility(8);
            ((AnchorV3SwipeRefreshLayout) ((AnchorV3DualStreamActivity) aLambdaS944S0100000_7.l0).h.getValue()).LIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        LoadState state = (LoadState) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        Intrinsics.checkNotNullParameter(state, "state");
        if (state == LoadState.FAILED) {
            FixedRecyclerView fixedRecyclerView = ((AnchorV3DualStreamFragment) aLambdaS944S0100000_7.l0).e;
            if (fixedRecyclerView != null) {
                fixedRecyclerView.setVisibility(8);
            }
            View view = ((AnchorV3DualStreamFragment) aLambdaS944S0100000_7.l0).f;
            if (view != null) {
                view.setVisibility(0);
            }
            AnchorV3SwipeRefreshLayout anchorV3SwipeRefreshLayout = ((AnchorV3DualStreamFragment) aLambdaS944S0100000_7.l0).j;
            if (anchorV3SwipeRefreshLayout != null) {
                anchorV3SwipeRefreshLayout.LIZ();
            }
            ECSloganLoadingAnimationView eCSloganLoadingAnimationView = ((AnchorV3DualStreamFragment) aLambdaS944S0100000_7.l0).h;
            if (eCSloganLoadingAnimationView != null) {
                eCSloganLoadingAnimationView.setVisibility(8);
            }
        }
        if (state == LoadState.LOADING) {
            FixedRecyclerView fixedRecyclerView2 = ((AnchorV3DualStreamFragment) aLambdaS944S0100000_7.l0).e;
            if (fixedRecyclerView2 != null) {
                fixedRecyclerView2.setVisibility(0);
            }
            View view2 = ((AnchorV3DualStreamFragment) aLambdaS944S0100000_7.l0).f;
            if (view2 != null) {
                view2.setVisibility(8);
            }
        }
        if (state == LoadState.LOADED) {
            ECSloganLoadingAnimationView eCSloganLoadingAnimationView2 = ((AnchorV3DualStreamFragment) aLambdaS944S0100000_7.l0).h;
            if (eCSloganLoadingAnimationView2 != null) {
                eCSloganLoadingAnimationView2.setVisibility(8);
            }
            AnchorV3SwipeRefreshLayout anchorV3SwipeRefreshLayout2 = ((AnchorV3DualStreamFragment) aLambdaS944S0100000_7.l0).j;
            if (anchorV3SwipeRefreshLayout2 != null) {
                anchorV3SwipeRefreshLayout2.LIZ();
            }
            Context context = ((AnchorV3DualStreamFragment) aLambdaS944S0100000_7.l0).getContext();
            int iVV = ((AnchorV3DualStreamFragment) aLambdaS944S0100000_7.l0).vV();
            C344680DWl c344680DWl = new C344680DWl();
            c344680DWl.a = "selected_comment_page";
            c344680DWl.b = Integer.valueOf(iVV);
            C343730DSu.LIZ(c344680DWl, context);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        boolean z;
        String productId;
        String productId2;
        PromotionProductStruct promotionInfo;
        PromotionProductBaseStruct baseInfo;
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        List list = (List) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (list != null && !list.isEmpty()) {
            C0DF7 c0df7 = ((ProductFeedContentFragment) aLambdaS944S0100000_7.l0).r;
            if (c0df7 != null) {
                for (C0DE8 c0de8 : c0df7.LIZIZ.T) {
                    String strLJ = c0de8.LJ();
                    if (strLJ != null && strLJ.length() != 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (!(!z)) {
                        strLJ = null;
                    }
                    String str = "";
                    if (Intrinsics.areEqual(c0de8.LJIIZILJ, GoodPriceCardOrStripType.MAIN_PRODUCT_BAR.getType())) {
                        List<? extends Object> list2 = c0df7.LIZIZ.b;
                        int size = list2.size();
                        int i = 0;
                        while (true) {
                            if (i < size) {
                                Object orNull = CollectionsKt___CollectionsKt.getOrNull(list2, i);
                                if (orNull instanceof PromotionProductStruct) {
                                    PromotionProductStruct promotionProductStruct = (PromotionProductStruct) orNull;
                                    PromotionProductBaseStruct baseInfo2 = promotionProductStruct.getBaseInfo();
                                    if (baseInfo2 != null) {
                                        productId = baseInfo2.getProductId();
                                    } else {
                                        productId = null;
                                    }
                                    if (Intrinsics.areEqual(productId, strLJ)) {
                                        promotionProductStruct.setForceRefreshGoodPriceStrip(true);
                                        promotionProductStruct.setGoodPriceStripData(c0de8.LJII());
                                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                                        String strLJ2 = c0de8.LJ();
                                        if (strLJ2 == null) {
                                            strLJ2 = "";
                                        }
                                        linkedHashMap.put("sim_product_id", strLJ2);
                                        String str2 = c0de8.LJIJJ;
                                        if (str2 != null) {
                                            str = str2;
                                        }
                                        linkedHashMap.put("request_id", str);
                                        promotionProductStruct.setGoodPriceStripLogExtra(linkedHashMap);
                                    }
                                }
                                i++;
                            }
                        }
                    } else if (Intrinsics.areEqual(c0de8.LJIIZILJ, GoodPriceCardOrStripType.FAVOURITE_BAR.getType())) {
                        int size2 = c0df7.LJFF.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 >= size2) {
                                break;
                            }
                            C0DE8 c0de82 = (C0DE8) CollectionsKt___CollectionsKt.getOrNull(c0df7.LJFF, i2);
                            if (c0de82 != null) {
                                Promotion promotionLJFF = c0de82.LJFF();
                                if (promotionLJFF != null && (promotionInfo = promotionLJFF.getPromotionInfo()) != null && (baseInfo = promotionInfo.getBaseInfo()) != null) {
                                    productId2 = baseInfo.getProductId();
                                } else {
                                    productId2 = null;
                                }
                                if (Intrinsics.areEqual(productId2, strLJ)) {
                                    c0de82.LJJIIZ = true;
                                    c0de82.LJJIIZI = c0de8.LJII();
                                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                    String strLJ3 = c0de8.LJ();
                                    if (strLJ3 == null) {
                                        strLJ3 = "";
                                    }
                                    linkedHashMap2.put("sim_product_id", strLJ3);
                                    String str3 = c0de8.LJIJJ;
                                    if (str3 != null) {
                                        str = str3;
                                    }
                                    linkedHashMap2.put("request_id", str);
                                    c0de82.LJJIJ = linkedHashMap2;
                                }
                            }
                            i2++;
                        }
                    }
                }
            }
            ((ProductFeedContentFragment) aLambdaS944S0100000_7.l0).notifyListChanged();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        OrderCommonFirstScreenMonitor orderCommonFirstScreenMonitor;
        OrderCommonFirstScreenMonitor orderCommonFirstScreenMonitor2;
        C0E09 event = (C0E09) obj;
        OrderListRequestType type = (OrderListRequestType) obj2;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(type, "type");
        OrderListFragment orderListFragment = (OrderListFragment) aLambdaS944S0100000_7.l0;
        orderListFragment.getClass();
        DownLinkDataResponse downLinkDataResponseLIZLLL = event.LIZIZ.LIZLLL();
        boolean zLJ = event.LIZIZ.LJ();
        boolean z = event.LIZJ;
        if (downLinkDataResponseLIZLLL != null) {
            OrderListLinkedScrollView orderListLinkedScrollView = null;
            switch (C361970E0y.LIZ[type.ordinal()]) {
                case 1:
                    OrderListRefreshHelper orderListRefreshHelper = orderListFragment.G;
                    if (orderListRefreshHelper != null) {
                        orderListRefreshHelper.LJ();
                    }
                    orderListFragment.zV().b.LJIIJ = false;
                    OrderListRefreshHelper orderListRefreshHelper2 = orderListFragment.G;
                    if (orderListRefreshHelper2 != null) {
                        orderListRefreshHelper2.LIZLLL(type, downLinkDataResponseLIZLLL, null);
                        break;
                    }
                    break;
                case 2:
                    if (z && !zLJ) {
                        OrderListRefreshHelper orderListRefreshHelper3 = orderListFragment.G;
                        if (orderListRefreshHelper3 != null) {
                            orderListRefreshHelper3.LIZLLL(OrderListRequestType.FOOT_REQUEST, downLinkDataResponseLIZLLL, null);
                            break;
                        }
                    } else {
                        C0E05 c0e05 = orderListFragment.I;
                        if (c0e05 != null && (orderCommonFirstScreenMonitor2 = c0e05.LIZ) != null) {
                            orderCommonFirstScreenMonitor2.LIZ(FirstScreenPoint.YATA_RENDER_START);
                        }
                        OrderListRefreshHelper orderListRefreshHelper4 = orderListFragment.G;
                        if (orderListRefreshHelper4 != null) {
                            orderListRefreshHelper4.LIZLLL(OrderListRequestType.FIRST_REQUEST, downLinkDataResponseLIZLLL, null);
                            break;
                        }
                    }
                    break;
                case 3:
                    C0E05 c0e052 = orderListFragment.I;
                    if (c0e052 != null && (orderCommonFirstScreenMonitor = c0e052.LIZ) != null) {
                        orderCommonFirstScreenMonitor.LIZ(FirstScreenPoint.YATA_RENDER_START);
                    }
                    OrderListRefreshHelper orderListRefreshHelper5 = orderListFragment.G;
                    if (orderListRefreshHelper5 != null) {
                        orderListRefreshHelper5.LIZLLL(OrderListRequestType.FIRST_REQUEST, downLinkDataResponseLIZLLL, null);
                        break;
                    }
                    break;
                case 4:
                case 5:
                    OrderListRefreshHelper orderListRefreshHelper6 = orderListFragment.G;
                    if (orderListRefreshHelper6 != null) {
                        orderListRefreshHelper6.LJ();
                    }
                    orderListFragment.zV().b.LJIIJ = false;
                    OrderListRefreshHelper orderListRefreshHelper7 = orderListFragment.G;
                    if (orderListRefreshHelper7 != null) {
                        orderListRefreshHelper7.LIZLLL(type, downLinkDataResponseLIZLLL, null);
                    }
                    OrderListStickyController orderListStickyController = orderListFragment.D;
                    if (orderListStickyController != null) {
                        orderListStickyController.LIZIZ();
                        break;
                    }
                    break;
                case 6:
                    OrderListRefreshHelper orderListRefreshHelper8 = orderListFragment.G;
                    if (orderListRefreshHelper8 != null) {
                        orderListRefreshHelper8.LJ();
                    }
                    orderListFragment.zV().b.LJIIJ = false;
                    InterfaceC362180E1t headRefreshHelper = ((OrderListHeadRefreshLayout) orderListFragment.z.getValue()).getHeadRefreshHelper();
                    if (headRefreshHelper != null) {
                        headRefreshHelper.LIZ(downLinkDataResponseLIZLLL);
                    }
                    OrderListStickyController orderListStickyController2 = orderListFragment.D;
                    if (orderListStickyController2 != null) {
                        orderListStickyController2.LIZIZ();
                        break;
                    }
                    break;
                case 7:
                    OrderListRefreshHelper orderListRefreshHelper9 = orderListFragment.G;
                    if (orderListRefreshHelper9 != null) {
                        orderListRefreshHelper9.LJ();
                    }
                    orderListFragment.zV().b.LJIIJ = false;
                    OrderListLinkedScrollView orderListLinkedScrollView2 = orderListFragment.v;
                    if (orderListLinkedScrollView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("linkedScrollView");
                    } else {
                        orderListLinkedScrollView = orderListLinkedScrollView2;
                    }
                    orderListLinkedScrollView.getFootRefreshHelper().LIZIZ(downLinkDataResponseLIZLLL);
                    break;
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(ALambdaS944S0100000_7 aLambdaS944S0100000_7, Object obj, Object obj2) {
        C351400DjL c351400DjL;
        Object obj3;
        Boolean bool;
        DownLinkData yataData;
        Map<String, Object> global;
        final List list;
        DownLinkData yataData2;
        Map<String, Object> global2;
        SkuYataFirstScreenDurationMonitor skuYataFirstScreenDurationMonitor;
        IdentitySubscriber selectSubscribe = (IdentitySubscriber) obj;
        Action action = (Action) obj2;
        Intrinsics.checkNotNullParameter(selectSubscribe, "$this$selectSubscribe");
        if (action != null && (c351400DjL = (C351400DjL) action.getContentIfNotHandled()) != null) {
            SlcRenderContext slcRenderContext = ((SkuYataFragment) aLambdaS944S0100000_7.l0).getSlcRenderContext();
            if (slcRenderContext != null) {
                String logId = c351400DjL.LIZIZ.getLogId();
                if (logId == null) {
                    logId = "";
                }
                slcRenderContext.setCustomEventParams(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("log_id", logId)));
            }
            ((SkuYataFragment) aLambdaS944S0100000_7.l0).getSkuCommonAbility().LJIJJ(c351400DjL.LIZIZ);
            Lazy lazy = SkuCommonLog.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("refreshProtocolAction receive  queryFrom:");
            sb.append(c351400DjL.LIZ);
            SkuCommonLog.LIZJ("SkuYataFragmentPage", StringBuilderCache.release(sb));
            C349920Dgx c349920DgxYk1 = ((SkuYataFragment) aLambdaS944S0100000_7.l0).getViewModel().Yk1();
            if (c349920DgxYk1 != null && (skuYataFirstScreenDurationMonitor = c349920DgxYk1.LIZIZ) != null) {
                SkuYataFirstScreenDurationMonitor.LIZ(skuYataFirstScreenDurationMonitor, SkuYataFirstScreenPoint.RENDER_START);
            }
            C351390DjK c351390DjK = c351400DjL.LIZIZ;
            Object obj4 = null;
            if (c351390DjK != null && (yataData2 = c351390DjK.getYataData()) != null && (global2 = yataData2.getGlobal()) != null) {
                obj3 = global2.get("async_field_name_list");
            } else {
                obj3 = null;
            }
            if ((obj3 instanceof List) && (list = (List) obj3) != null) {
                YaTaInstance yataInstance = ((SkuYataFragment) aLambdaS944S0100000_7.l0).getYataInstance();
                if (yataInstance != null) {
                    String[] strArr = (String[]) list.toArray(new String[0]);
                    yataInstance.LJJI((String[]) Arrays.copyOf(strArr, strArr.length));
                }
                SkuCommonLog.LIZ("SkuYataFragmentPage", new Function0<String>() { // from class: com.bytedance.android.shopping.sku.inner.container.SkuYataFragment$initSubscribe$2$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ String invoke() {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("setAsyncFieldNameList:");
                        sb2.append(list);
                        return StringBuilderCache.release(sb2);
                    }
                });
            }
            C351390DjK c351390DjK2 = c351400DjL.LIZIZ;
            if (c351390DjK2 != null && (yataData = c351390DjK2.getYataData()) != null && (global = yataData.getGlobal()) != null) {
                obj4 = global.get("is_track_queue_enable");
            }
            if ((obj4 instanceof Boolean) && (bool = (Boolean) obj4) != null) {
                SkuYataFragment skuYataFragment = (SkuYataFragment) aLambdaS944S0100000_7.l0;
                boolean zBooleanValue = bool.booleanValue();
                C351870Dk6 c351870Dk6 = skuYataFragment.getViewModel().Zk1().LJII;
                c351870Dk6.LIZIZ = zBooleanValue;
                if (!zBooleanValue) {
                    for (C351820Dk1 c351820Dk1PollFirst = c351870Dk6.LIZJ.pollFirst(); c351820Dk1PollFirst != null; c351820Dk1PollFirst = c351870Dk6.LIZJ.pollFirst()) {
                        c351870Dk6.LIZ.invoke(c351820Dk1PollFirst);
                    }
                }
                SkuCommonLog.LIZ("SkuYataFragmentPage", new ALambdaS55S0010000_4(zBooleanValue, 6));
            }
            YaTaInstance yataInstance2 = ((SkuYataFragment) aLambdaS944S0100000_7.l0).getYataInstance();
            if (yataInstance2 != null) {
                yataInstance2.LJIJJLI(c351400DjL.LIZIZ.getYataData(), C0E6D.LIZIZ, new YataRefreshPerfMonitor(System.currentTimeMillis(), "biz_first_enter"), c351400DjL.LIZIZ.getLogId());
            }
        }
        return Unit.INSTANCE;
    }
}
