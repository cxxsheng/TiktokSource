package kotlin.jvm.internal;

import X.AbstractC327660Cm9;
import X.C0CSY;
import X.C0CXH;
import X.C0CYG;
import X.C0D2W;
import X.C0D3Q;
import X.C0D6C;
import X.C0D6D;
import X.C0D93;
import X.C0D9D;
import X.C0D9L;
import X.C0DAQ;
import X.C0DCA;
import X.C0DDJ;
import X.C0DDL;
import X.C0DE8;
import X.C0DEY;
import X.C0DJO;
import X.C0DKQ;
import X.C0DKY;
import X.C0DQJ;
import X.C0DQM;
import X.C0DQN;
import X.C0DQO;
import X.C0DWN;
import X.C0DWO;
import X.C0DWP;
import X.C0E05;
import X.C0E07;
import X.C0E26;
import X.C0E2C;
import X.C0E62;
import X.C319420CXh;
import X.C321260Cbp;
import X.C321570CcK;
import X.C323690Cfk;
import X.C324500Ch3;
import X.C325450Cia;
import X.C326790Ckk;
import X.C326980Cl3;
import X.C327620Cm5;
import X.C327790CmM;
import X.C328180Cmz;
import X.C328220Cn3;
import X.C328650Cnk;
import X.C328690Cno;
import X.C328710Cnq;
import X.C328720Cnr;
import X.C328730Cns;
import X.C329240Coh;
import X.C330710Cr4;
import X.C332300Ctd;
import X.C333640Cvn;
import X.C336390D0o;
import X.C336400D0p;
import X.C336420D0r;
import X.C337290D4a;
import X.C338820D9x;
import X.C339410DCe;
import X.C339620DCz;
import X.C341290DJk;
import X.C343040DQd;
import X.C349920Dgx;
import X.C350140DhJ;
import X.C351410DjM;
import X.C351520DjX;
import X.C352090DkS;
import X.C357010DsO;
import X.C357050DsS;
import X.C357100DsX;
import X.C357290Dsq;
import X.C357320Dst;
import X.C363370E6i;
import X.HandlerC361130Dz2;
import X.InterfaceC319430CXi;
import X.InterfaceC321340Cbx;
import X.InterfaceC338530D8u;
import X.InterfaceC349760Dgh;
import X.InterfaceC359500DwP;
import Y.ACallableS0S0700000_7;
import Y.ACallableS17S1200000_7;
import Y.AConsumerS95S0100000_7;
import android.animation.Animator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.common.api.IECCommonService;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.bullet.widgets.ShoppingBulletBottomDialog;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.core.widget.RoundedLinearLayout;
import com.bytedance.android.ec.core.widget.price.PriceBuilder;
import com.bytedance.android.ec.hybrid.card.event.ECEvent;
import com.bytedance.android.ec.hybrid.card.event.ECEventCenter;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.event.ICartAnimationListener;
import com.bytedance.android.ec.model.event.ReserveCommodityEvent;
import com.bytedance.android.ec.model.inflowfeed.Promotion;
import com.bytedance.android.ec.model.promotion.ECResultDialogContentVO;
import com.bytedance.android.ec.model.response.PromotionProductCommentDTO;
import com.bytedance.android.ec.model.response.anchorv3.MarketingBanner;
import com.bytedance.android.ec.model.response.anchorv3.ProductLeaderBoardEntryStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionAppointment;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductActivitiesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductAuthorEntriesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductExtraStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductPrivilegesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.ec.model.sku.SkuCartResult;
import com.bytedance.android.ec.model.sku.SkuParams;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.ec.yata.common.biz.ability.YataHeader;
import com.bytedance.android.ec.yata.common.protocol.data.DownLinkDataResponse;
import com.bytedance.android.ecom.arch.slice.ISlice;
import com.bytedance.android.ecom.arch.slice.SlcContext;
import com.bytedance.android.ecom.arch.slice.action.ActionContext;
import com.bytedance.android.ecom.arch.slice.action.ActionExtensionKt;
import com.bytedance.android.ecom.arch.slice.action.ActionUIContext;
import com.bytedance.android.ecom.arch.slice.action.ExecuteContext;
import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.android.ecom.arch.slice.action.SlcCommonAction;
import com.bytedance.android.ecom.arch.slice.adapter.ISlcAdapterItem;
import com.bytedance.android.ecom.arch.slice.render.SlcElement;
import com.bytedance.android.shopping.anchorv3.AnchorV3Param;
import com.bytedance.android.shopping.anchorv3.activities.vo.ActivityVO;
import com.bytedance.android.shopping.anchorv3.comment.widget.CommentProductCardView;
import com.bytedance.android.shopping.anchorv3.detail.widget.VideoHolder;
import com.bytedance.android.shopping.anchorv3.dualstream.model.DualStreamState;
import com.bytedance.android.shopping.anchorv3.dualstream.model.LoadSource;
import com.bytedance.android.shopping.anchorv3.dualstream.model.LoadState;
import com.bytedance.android.shopping.anchorv3.repository.api.PdpPackRequestParam;
import com.bytedance.android.shopping.anchorv4.bottom.BottomButtonVO;
import com.bytedance.android.shopping.anchorv4.bottomnav.BottomNavVO;
import com.bytedance.android.shopping.anchorv4.data.AnchorV4DataManager;
import com.bytedance.android.shopping.anchorv4.data.AnchorV4Repository;
import com.bytedance.android.shopping.anchorv4.dto.PackParsedDTO;
import com.bytedance.android.shopping.anchorv4.dto.PackResponseDTO;
import com.bytedance.android.shopping.anchorv4.dto.PendantContainer;
import com.bytedance.android.shopping.anchorv4.dto.QuestionnaireEntrance;
import com.bytedance.android.shopping.anchorv4.dto.ScrollNode;
import com.bytedance.android.shopping.anchorv4.dto.base.Action;
import com.bytedance.android.shopping.anchorv4.dto.business.GalleryVO;
import com.bytedance.android.shopping.anchorv4.dto.business.HeadMoreVideo;
import com.bytedance.android.shopping.anchorv4.dto.elements.MediaBoxElement;
import com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta;
import com.bytedance.android.shopping.anchorv4.dto.meta.PageMeta;
import com.bytedance.android.shopping.anchorv4.floatwidget.pendantContainer.PendantContainerVO;
import com.bytedance.android.shopping.anchorv4.nav.controls.TopRightControlsVO;
import com.bytedance.android.shopping.anchorv4.topbanner.TopBannerVO;
import com.bytedance.android.shopping.anchorv4.topnav.TopNavVO;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4State;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.anchorv4.voavhs.base.elements.MediaBoxElementView;
import com.bytedance.android.shopping.anchorv4.voavhs.head.view.AnchorV4VideoView;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.AnchorV4HeadV2VO;
import com.bytedance.android.shopping.api.anchorv3.ECLogExtraData;
import com.bytedance.android.shopping.collect.container.CollectYataQueryFrom;
import com.bytedance.android.shopping.collect.container.CollectYataSkeletonLoadingStatus;
import com.bytedance.android.shopping.collect.container.CollectYataViewModel;
import com.bytedance.android.shopping.collect.monitor.duration.CollectYataFirstScreenDurationMonitor;
import com.bytedance.android.shopping.collect.monitor.duration.CollectYataFirstScreenPoint;
import com.bytedance.android.shopping.collect.repo.CollectYataQueryFetcher;
import com.bytedance.android.shopping.collect.util.CollectCommonLog;
import com.bytedance.android.shopping.commentfeed.model.CommentListResponse;
import com.bytedance.android.shopping.feed.cardlist.anchor.view.mainproduct.BaseMainProductView;
import com.bytedance.android.shopping.feed.fragment.ProductFeedContentFragment;
import com.bytedance.android.shopping.feed.fullproductinflow.enums.ButtonStatus;
import com.bytedance.android.shopping.feed.fullproductinflow.enums.ButtonType;
import com.bytedance.android.shopping.feed.fullproductinflow.enums.SellPointTagType;
import com.bytedance.android.shopping.feed.fullproductinflow.event.InflowFullProductTracker;
import com.bytedance.android.shopping.feed.fullproductinflow.utils.EventPostUtils;
import com.bytedance.android.shopping.feed.fullproductinflow.view.buybuttonsview.InflowFullBuyButtonsView;
import com.bytedance.android.shopping.feed.fullproductinflow.view.sellingpointview.InflowFullSellingPointView;
import com.bytedance.android.shopping.feed.fullproductinflow.viewmodel.ProductCardViewModel;
import com.bytedance.android.shopping.feed.model.SaveMoneyCardMarketingInfoResponse;
import com.bytedance.android.shopping.feed.view.ECLoadingDialog;
import com.bytedance.android.shopping.feed.viewmodel.ProductFeedState;
import com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel;
import com.bytedance.android.shopping.feed.widget.BaseCardDetailView;
import com.bytedance.android.shopping.inflow.common.params.InFeedParams;
import com.bytedance.android.shopping.inflow.common.viewmodel.InFeedCardViewModel;
import com.bytedance.android.shopping.inflow.detail.viewholder.info.MarketingBannerLayout;
import com.bytedance.android.shopping.inflow.product.ProductFeedActivity;
import com.bytedance.android.shopping.inflow.product.model.FeedCard;
import com.bytedance.android.shopping.orderlist.common.monitor.business.OrderCommonBusinessMonitor;
import com.bytedance.android.shopping.orderlist.common.monitor.error.OrderCommonErrorMonitorKt;
import com.bytedance.android.shopping.orderlist.common.monitor.firstscreen.FirstScreenPoint;
import com.bytedance.android.shopping.orderlist.common.monitor.firstscreen.OrderCommonFirstScreenMonitor;
import com.bytedance.android.shopping.orderlist.common.utils.OrderCommonLog;
import com.bytedance.android.shopping.orderlist.common.utils.OrderCommonThreadUtils;
import com.bytedance.android.shopping.orderlist.list.container.OrderListFragment;
import com.bytedance.android.shopping.orderlist.list.container.OrderListRefreshHelper;
import com.bytedance.android.shopping.orderlist.list.network.OrderListRequestViewModel;
import com.bytedance.android.shopping.orderlist.list.slice.elements.tab.OrderListTabLayout;
import com.bytedance.android.shopping.router.ProductFeedRouter;
import com.bytedance.android.shopping.sku.common.monitor.chain.SkuYataOpenSkuChain;
import com.bytedance.android.shopping.sku.common.monitor.chain.SkuYataPageShowChain;
import com.bytedance.android.shopping.sku.common.utils.SkuCommonLog;
import com.bytedance.android.shopping.sku.inner.container.SkuYataQueryFrom;
import com.bytedance.android.shopping.sku.inner.container.SkuYataSkeletonLoadingStatus;
import com.bytedance.android.shopping.sku.inner.repo.SkuYataQueryFetcher;
import com.bytedance.android.shopping.sku.params.schema.SkuBizContext;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.apm6.util.Tools;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.helios.statichook.window.WindowViewHook;
import com.bytedance.jedi.arch.Async;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.Tuple1;
import com.bytedance.jedi.arch.Tuple3;
import com.bytedance.jedi.arch.ext.list.IListState;
import com.bytedance.jedi.arch.ext.list.ListState;
import com.bytedance.jedi.arch.ext.list.ListViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.view.DoubleFeedProductCardView;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.reflect.KProperty1;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public class ALambdaS230S0300000_7 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S0300000_7(C0CYG c0cyg, ViewPager viewPager, C321260Cbp c321260Cbp, int i) {
        super(1);
        this.$t = i;
        this.l1 = c0cyg;
        this.l0 = viewPager;
        this.l2 = c321260Cbp;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S0300000_7(C325450Cia c325450Cia, ActionContext actionContext, ActionUIContext actionUIContext, int i) {
        super(1);
        this.$t = i;
        this.l2 = c325450Cia;
        this.l0 = actionContext;
        this.l1 = actionUIContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S0300000_7(C327620Cm5 c327620Cm5, PackResponseDTO packResponseDTO, AnchorV4VM anchorV4VM, int i) {
        super(1);
        this.$t = i;
        this.l0 = c327620Cm5;
        this.l1 = packResponseDTO;
        this.l2 = anchorV4VM;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS230S0300000_7(C332300Ctd c332300Ctd, C332300Ctd c332300Ctd2, Function0<Unit> function0, Function0<Unit> function02) {
        super(1);
        this.$t = function02;
        this.l2 = c332300Ctd;
        this.l1 = c332300Ctd2;
        this.l0 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S0300000_7(C336420D0r c336420D0r, C336390D0o c336390D0o, ActionUIContext actionUIContext, int i) {
        super(1);
        this.$t = i;
        this.l0 = c336420D0r;
        this.l2 = c336390D0o;
        this.l1 = actionUIContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S0300000_7(C337290D4a c337290D4a, PromotionProductStruct promotionProductStruct, AnchorV3Param anchorV3Param, int i) {
        super(1);
        this.$t = i;
        this.l2 = c337290D4a;
        this.l1 = promotionProductStruct;
        this.l0 = anchorV3Param;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS230S0300000_7(InterfaceC338530D8u interfaceC338530D8u, InterfaceC338530D8u interfaceC338530D8u2, C0D2W<String> c0d2w, Function1<? super String, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = interfaceC338530D8u;
        this.l2 = interfaceC338530D8u2;
        this.l0 = c0d2w;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S0300000_7(C339410DCe c339410DCe, InflowFullBuyButtonsView inflowFullBuyButtonsView, FrameLayout frameLayout, int i) {
        super(1);
        this.$t = i;
        this.l0 = c339410DCe;
        this.l2 = inflowFullBuyButtonsView;
        this.l1 = frameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S0300000_7(C339410DCe c339410DCe, InflowFullBuyButtonsView inflowFullBuyButtonsView, ECDraweeView eCDraweeView, int i) {
        super(1);
        this.$t = i;
        this.l0 = c339410DCe;
        this.l2 = inflowFullBuyButtonsView;
        this.l1 = eCDraweeView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S0300000_7(C0DKY c0dky, C0DE8 c0de8, C0DJO c0djo, int i) {
        super(1);
        this.$t = i;
        this.l1 = c0dky;
        this.l0 = c0de8;
        this.l2 = c0djo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S0300000_7(C0DQJ c0dqj, Context context, InFeedParams inFeedParams, int i) {
        super(1);
        this.$t = i;
        this.l2 = c0dqj;
        this.l0 = context;
        this.l1 = inFeedParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S0300000_7(C0DQN c0dqn, Context context, InFeedParams inFeedParams, int i) {
        super(1);
        this.$t = i;
        this.l2 = c0dqn;
        this.l0 = context;
        this.l1 = inFeedParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S0300000_7(C0E07 c0e07, OrderListRequestViewModel orderListRequestViewModel, Ref.LongRef longRef, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0e07;
        this.l2 = orderListRequestViewModel;
        this.l1 = longRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S0300000_7(C363370E6i c363370E6i, C0E62 c0e62, Function1 function1, int i) {
        super(1);
        this.$t = i;
        this.l2 = c363370E6i;
        this.l0 = c0e62;
        this.l1 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S0300000_7(View view, WindowManager windowManager, ICartAnimationListener iCartAnimationListener, int i) {
        super(1);
        this.$t = i;
        this.l1 = view;
        this.l2 = windowManager;
        this.l0 = iCartAnimationListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S0300000_7(PromotionProductStruct promotionProductStruct, InFeedCardViewModel inFeedCardViewModel, FeedCard feedCard, int i) {
        super(1);
        this.$t = i;
        this.l1 = promotionProductStruct;
        this.l2 = inFeedCardViewModel;
        this.l0 = feedCard;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS230S0300000_7(PromotionProductStruct promotionProductStruct, PromotionProductStruct promotionProductStruct2, Function0<Unit> function0, Function0<Unit> function02) {
        super(1);
        this.$t = function02;
        this.l2 = promotionProductStruct;
        this.l0 = promotionProductStruct2;
        this.l1 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S0300000_7(ExecuteContext executeContext, C327790CmM c327790CmM, ActionUIContext actionUIContext, int i) {
        super(1);
        this.$t = i;
        this.l1 = executeContext;
        this.l2 = c327790CmM;
        this.l0 = actionUIContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S0300000_7(ActivityVO activityVO, C341290DJk c341290DJk, C338820D9x c338820D9x, int i) {
        super(1);
        this.$t = i;
        this.l0 = activityVO;
        this.l2 = c341290DJk;
        this.l1 = c338820D9x;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S0300000_7(ActivityVO activityVO, Long l, C341290DJk c341290DJk, int i) {
        super(1);
        this.$t = i;
        this.l0 = activityVO;
        this.l1 = l;
        this.l2 = c341290DJk;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS230S0300000_7(LoadSource loadSource, LoadSource loadSource2, List<PromotionProductCommentDTO> list, CommentListResponse commentListResponse) {
        super(1);
        this.$t = commentListResponse;
        this.l2 = loadSource;
        this.l0 = loadSource2;
        this.l1 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S0300000_7(MediaBoxElement mediaBoxElement, MediaBoxElementView mediaBoxElementView, VideoHolder videoHolder, int i) {
        super(1);
        this.$t = i;
        this.l0 = mediaBoxElement;
        this.l2 = mediaBoxElementView;
        this.l1 = videoHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S0300000_7(AnchorV4VideoView anchorV4VideoView, C321570CcK c321570CcK, C0CSY c0csy, int i) {
        super(1);
        this.$t = i;
        this.l2 = anchorV4VideoView;
        this.l1 = c321570CcK;
        this.l0 = c0csy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S0300000_7(CollectYataQueryFetcher collectYataQueryFetcher, CollectYataQueryFrom collectYataQueryFrom, CollectYataViewModel collectYataViewModel, int i) {
        super(1);
        this.$t = i;
        this.l2 = collectYataQueryFetcher;
        this.l0 = collectYataQueryFrom;
        this.l1 = collectYataViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS230S0300000_7(ProductFeedViewModel productFeedViewModel, ProductFeedViewModel productFeedViewModel2, SaveMoneyCardMarketingInfoResponse saveMoneyCardMarketingInfoResponse, Set<Long> set) {
        super(1);
        this.$t = set;
        this.l2 = productFeedViewModel;
        this.l1 = productFeedViewModel2;
        this.l0 = saveMoneyCardMarketingInfoResponse;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S0300000_7(ProductFeedRouter productFeedRouter, Context context, InFeedParams inFeedParams, int i) {
        super(1);
        this.$t = i;
        this.l2 = productFeedRouter;
        this.l0 = context;
        this.l1 = inFeedParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S0300000_7(SkuYataQueryFrom skuYataQueryFrom, SkuYataQueryFetcher skuYataQueryFetcher, C350140DhJ c350140DhJ, int i) {
        super(1);
        this.$t = i;
        this.l0 = skuYataQueryFrom;
        this.l2 = skuYataQueryFetcher;
        this.l1 = c350140DhJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S0300000_7(SkuYataQueryFetcher skuYataQueryFetcher, SkuYataQueryFrom skuYataQueryFrom, C350140DhJ c350140DhJ, int i) {
        super(1);
        this.$t = i;
        this.l2 = skuYataQueryFetcher;
        this.l0 = skuYataQueryFrom;
        this.l1 = c350140DhJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S0300000_7(SkuBizContext skuBizContext, Uri uri, SkuParams skuParams, int i) {
        super(1);
        this.$t = i;
        this.l0 = skuBizContext;
        this.l2 = uri;
        this.l1 = skuParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS230S0300000_7(ListViewModel listViewModel, ListViewModel<T, P, S> listViewModel2, Function1<? super S, ? extends Observable<Pair<List<T>, P>>> function1, Function2<? super List<? extends T>, ? super List<? extends T>, ? extends List<? extends T>> function2) {
        super(1);
        this.$t = function2;
        this.l2 = listViewModel;
        this.l0 = listViewModel2;
        this.l1 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS230S0300000_7(List list, List<ISlcAdapterItem> list2, PackResponseDTO packResponseDTO, AnchorV4VM anchorV4VM) {
        super(1);
        this.$t = anchorV4VM;
        this.l0 = list;
        this.l1 = list2;
        this.l2 = packResponseDTO;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS230S0300000_7(Function0 function0, Function0<Unit> function02, InterfaceC359500DwP interfaceC359500DwP, Function1<? super SsResponse<String>, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l2 = function0;
        this.l1 = function02;
        this.l0 = interfaceC359500DwP;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS230S0300000_7(Function0 function0, Function0<OrderListFragment> function02, OrderListTabLayout orderListTabLayout, C0E26 c0e26) {
        super(1);
        this.$t = c0e26;
        this.l0 = function0;
        this.l2 = function02;
        this.l1 = orderListTabLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS230S0300000_7(Function1 function1, Function1<? super T, Boolean> function12, Function1<? super T, ? extends T> function13, ListViewModel<T, P, S> listViewModel) {
        super(1);
        this.$t = listViewModel;
        this.l0 = function1;
        this.l1 = function12;
        this.l2 = function13;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S0300000_7(KProperty1 kProperty1, KProperty1 kProperty12, KProperty1 kProperty13, int i) {
        super(1);
        this.$t = i;
        this.l0 = kProperty1;
        this.l1 = kProperty12;
        this.l2 = kProperty13;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            case 20:
                return invoke$20(this, obj);
            case 21:
                return invoke$21(this, obj);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj);
            case 24:
                return invoke$24(this, obj);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj);
            case 26:
                return invoke$26(this, obj);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj);
            case 28:
                return invoke$28(this, obj);
            case 29:
                return invoke$29(this, obj);
            case 30:
                return invoke$30(this, obj);
            case 31:
                return invoke$31(this, obj);
            case 32:
                return invoke$32(this, obj);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this, obj);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this, obj);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this, obj);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this, obj);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this, obj);
            case 40:
                return invoke$40(this, obj);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this, obj);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this, obj);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this, obj);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this, obj);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this, obj);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this, obj);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this, obj);
            case 48:
                return invoke$48(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS230S0300000_7 aLambdaS230S0300000_7, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (((PromotionProductStruct) aLambdaS230S0300000_7.l1) != null) {
            ((Function3) aLambdaS230S0300000_7.l0).invoke((C0DEY) aLambdaS230S0300000_7.l2, "click", "pic");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS230S0300000_7 aLambdaS230S0300000_7, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (((PromotionProductStruct) aLambdaS230S0300000_7.l1) != null) {
            ((Function3) aLambdaS230S0300000_7.l0).invoke((C0DEY) aLambdaS230S0300000_7.l2, "click", "pic");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS230S0300000_7 aLambdaS230S0300000_7, Object obj) {
        ((Number) obj).intValue();
        IAction iActionLIZIZ = ((C325450Cia) aLambdaS230S0300000_7.l2).LIZIZ();
        if (iActionLIZIZ != null) {
            ((ActionContext) aLambdaS230S0300000_7.l0).handleAction(iActionLIZIZ, (ActionUIContext) aLambdaS230S0300000_7.l1, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS230S0300000_7 aLambdaS230S0300000_7, Object obj) {
        C363370E6i c363370E6i = (C363370E6i) aLambdaS230S0300000_7.l2;
        C0E62 c0e62 = (C0E62) aLambdaS230S0300000_7.l0;
        if (obj != null) {
            c363370E6i.getClass();
            c0e62.LIZJ(obj, "request-dispatch");
        }
        Map<String, ? extends Object> mapEmptyMap = c363370E6i.LIZJ;
        if (mapEmptyMap == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        c0e62.LJJIIZI(mapEmptyMap);
        c0e62.LJJIIJZLJL(c363370E6i.LIZJ);
        ((Function1) aLambdaS230S0300000_7.l1).invoke(obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS230S0300000_7 aLambdaS230S0300000_7, Object obj) {
        C0CSY c0csy;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        AnchorV4VideoView anchorV4VideoView = (AnchorV4VideoView) aLambdaS230S0300000_7.l2;
        anchorV4VideoView.f7066t = "click_button";
        if (zBooleanValue && !anchorV4VideoView.o && ((C321570CcK) aLambdaS230S0300000_7.l1).LJIIIZ != null && (c0csy = (C0CSY) aLambdaS230S0300000_7.l0) != null) {
            c0csy.LIZ(0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS230S0300000_7 aLambdaS230S0300000_7, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C0DKQ c0dkq = (C0DKQ) aLambdaS230S0300000_7.l1;
        if (c0dkq != null) {
            c0dkq.LIZ((BaseMainProductView) aLambdaS230S0300000_7.l2, (C0DE8) aLambdaS230S0300000_7.l0, ((BaseMainProductView) aLambdaS230S0300000_7.l2).getInflowMainCardLocationType(), "blank");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS230S0300000_7 aLambdaS230S0300000_7, Object obj) {
        long jCurrentTimeMillis;
        String str = (String) obj;
        InterfaceC338530D8u interfaceC338530D8u = (InterfaceC338530D8u) aLambdaS230S0300000_7.l1;
        if (interfaceC338530D8u != null) {
            Long l = ((C0D2W) aLambdaS230S0300000_7.l2).LIZLLL;
            if (l != null) {
                jCurrentTimeMillis = l.longValue();
            } else {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            interfaceC338530D8u.LIZJ(jCurrentTimeMillis, "request_end");
        }
        Function1 function1 = (Function1) aLambdaS230S0300000_7.l0;
        Intrinsics.checkNotNull(str);
        function1.invoke(str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS230S0300000_7 aLambdaS230S0300000_7, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Integer numLIZ = ((C339410DCe) aLambdaS230S0300000_7.l0).LIZ();
        int status = ButtonStatus.CAN_BUY.getStatus();
        if (numLIZ != null && numLIZ.intValue() == status) {
            ((InflowFullBuyButtonsView) aLambdaS230S0300000_7.l2).LIZIZ((ECDraweeView) aLambdaS230S0300000_7.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS230S0300000_7 aLambdaS230S0300000_7, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C0DKY c0dky = (C0DKY) aLambdaS230S0300000_7.l1;
        if (c0dky != null) {
            c0dky.LIZ((C0DE8) aLambdaS230S0300000_7.l0, ((C0DJO) aLambdaS230S0300000_7.l2).getInflowMainCardLocationType(), "blank");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS230S0300000_7 aLambdaS230S0300000_7, Object obj) {
        PromotionProductActivitiesStruct activities;
        PromotionAppointment appointActivity;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        PromotionProductPrivilegesStruct privilegeInfo = ((PromotionProductStruct) aLambdaS230S0300000_7.l1).getPrivilegeInfo();
        if (privilegeInfo != null && (activities = privilegeInfo.getActivities()) != null && (appointActivity = activities.getAppointActivity()) != null) {
            appointActivity.setAppointment(zBooleanValue);
        }
        MutableLiveData mutableLiveData = ((InFeedCardViewModel) aLambdaS230S0300000_7.l2).h;
        Intrinsics.checkNotNullParameter(mutableLiveData, "<this>");
        mutableLiveData.setValue((FeedCard) aLambdaS230S0300000_7.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS230S0300000_7 aLambdaS230S0300000_7, Object obj) {
        IListState rawState = (IListState) obj;
        Intrinsics.checkNotNullParameter(rawState, "rawState");
        if (!(rawState.getSubstate().getRefresh() instanceof C0DWO)) {
            ((ListViewModel) aLambdaS230S0300000_7.l2).execute((Observable) ((Function1) aLambdaS230S0300000_7.l0).invoke(rawState), new ALambdaS583S0200000_7((Function2) aLambdaS230S0300000_7.l1, (ListViewModel) aLambdaS230S0300000_7.l2, 22));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS230S0300000_7 aLambdaS230S0300000_7, Object obj) {
        Function1 function1;
        Async async = (Async) ((Tuple1) obj).LIZ;
        if (async instanceof C0DWO) {
            Function0 function0 = (Function0) aLambdaS230S0300000_7.l1;
            if (function0 != null) {
                function0.invoke();
            }
        } else if (async instanceof C0DWN) {
            Function1 function12 = (Function1) aLambdaS230S0300000_7.l0;
            if (function12 != null) {
                function12.invoke(((C0DWN) async).LIZ);
            }
        } else if ((async instanceof C0DWP) && (function1 = (Function1) aLambdaS230S0300000_7.l2) != null) {
            function1.invoke(((C0DWP) async).LIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS230S0300000_7 aLambdaS230S0300000_7, Object obj) {
        State it = (State) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new Tuple3(((KProperty1) aLambdaS230S0300000_7.l0).invoke(it), ((KProperty1) aLambdaS230S0300000_7.l1).invoke(it), ((KProperty1) aLambdaS230S0300000_7.l2).invoke(it));
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS230S0300000_7 aLambdaS230S0300000_7, Object obj) {
        State it = (State) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new Tuple3(((KProperty1) aLambdaS230S0300000_7.l0).get(it), ((KProperty1) aLambdaS230S0300000_7.l1).get(it), ((KProperty1) aLambdaS230S0300000_7.l2).get(it));
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS230S0300000_7 aLambdaS230S0300000_7, Object obj) {
        String message;
        Throwable th = (Throwable) obj;
        AnchorV4DataManager anchorV4DataManager = AnchorV4DataManager.LIZ;
        PdpPackRequestParam pdpPackRequestParam = (PdpPackRequestParam) aLambdaS230S0300000_7.l1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchChunk exception2:");
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        sb.append(message);
        String strRelease = StringBuilderCache.release(sb);
        anchorV4DataManager.getClass();
        AnchorV4DataManager.LJ(pdpPackRequestParam, strRelease);
        Function3 function3 = (Function3) aLambdaS230S0300000_7.l0;
        if (function3 != null) {
            function3.invoke(-1, "network error!", th);
        }
        ((AnchorV4Repository) aLambdaS230S0300000_7.l2).LJJIIZI();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS230S0300000_7 aLambdaS230S0300000_7, Object obj) {
        Action action;
        if (!((Boolean) obj).booleanValue() && (action = ((MediaBoxElement) aLambdaS230S0300000_7.l0).getAction()) != null) {
            MediaBoxElementView mediaBoxElementView = (MediaBoxElementView) aLambdaS230S0300000_7.l2;
            VideoHolder videoHolder = (VideoHolder) aLambdaS230S0300000_7.l1;
            InterfaceC319430CXi interfaceC319430CXi = mediaBoxElementView.a;
            if (interfaceC319430CXi != null) {
                interfaceC319430CXi.h0(mediaBoxElementView, action, new C319420CXh("forbid_play", videoHolder));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS230S0300000_7 aLambdaS230S0300000_7, Object obj) {
        PriceBuilder it = (PriceBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long j = (Long) aLambdaS230S0300000_7.l1;
        if (j == null && (j = (Long) aLambdaS230S0300000_7.l0) == null) {
            j = 0L;
        }
        it.setPriceInFen(j);
        it.setYuanSymbolTextSizeRatio(1.0f);
        it.setYuanSymbolBold(true);
        it.setPriceBold(true);
        Long l = (Long) aLambdaS230S0300000_7.l0;
        if (l != null && !Intrinsics.areEqual((Long) aLambdaS230S0300000_7.l1, l)) {
            Context context = ((CommentProductCardView) aLambdaS230S0300000_7.l2).getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            it.setSuffixText(PluginResourcesKt.string(context, R.string.__res_0x7f11193c));
        }
        it.setSuffixTextSizeRatio(1.0f);
        it.setPriceDecimalTextSizeRatio(1.0f);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS230S0300000_7 aLambdaS230S0300000_7, Object obj) {
        Throwable th = (Throwable) obj;
        ((CollectYataQueryFetcher) aLambdaS230S0300000_7.l2).LJI = false;
        Lazy lazy = CollectCommonLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((CollectYataQueryFrom) aLambdaS230S0300000_7.l0).getValue());
        sb.append(":接口请求网络异常  ");
        sb.append(th);
        CollectCommonLog.LIZIZ("CollectYataQueryFetcher", StringBuilderCache.release(sb));
        if (((CollectYataQueryFrom) aLambdaS230S0300000_7.l0) == CollectYataQueryFrom.FIRST_ENTER) {
            C357100DsX.LIZ("net_fail", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("msg", th.toString())), (CollectYataViewModel) aLambdaS230S0300000_7.l1);
        }
        CollectYataQueryFetcher collectYataQueryFetcher = (CollectYataQueryFetcher) aLambdaS230S0300000_7.l2;
        CollectYataQueryFrom collectYataQueryFrom = (CollectYataQueryFrom) aLambdaS230S0300000_7.l0;
        C357290Dsq c357290Dsq = new C357290Dsq(collectYataQueryFrom, null, new C357320Dst(collectYataQueryFrom, CollectYataSkeletonLoadingStatus.ERROR, 0));
        collectYataQueryFetcher.LJII = c357290Dsq;
        Function1<? super C357290Dsq, Unit> function1 = collectYataQueryFetcher.LIZLLL;
        if (function1 != null) {
            function1.invoke(c357290Dsq);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS230S0300000_7 aLambdaS230S0300000_7, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Integer numLIZ = ((C339410DCe) aLambdaS230S0300000_7.l0).LIZ();
        int status = ButtonStatus.CAN_BUY.getStatus();
        if (numLIZ != null && numLIZ.intValue() == status) {
            Integer numLIZIZ = ((C339410DCe) aLambdaS230S0300000_7.l0).LIZIZ();
            int type = ButtonType.SINGLE_BUY.getType();
            if (numLIZIZ != null && numLIZIZ.intValue() == type) {
                ((InflowFullBuyButtonsView) aLambdaS230S0300000_7.l2).LIZJ((FrameLayout) aLambdaS230S0300000_7.l1, false);
            } else {
                ((InflowFullBuyButtonsView) aLambdaS230S0300000_7.l2).LIZJ((FrameLayout) aLambdaS230S0300000_7.l1, true);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS230S0300000_7 aLambdaS230S0300000_7, Object obj) {
        DualStreamState setState = (DualStreamState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        if (((LoadSource) aLambdaS230S0300000_7.l2) == LoadSource.LOAD_MORE) {
            ((List) aLambdaS230S0300000_7.l0).addAll(setState.getDualStreamVO());
        }
        List<PromotionProductCommentDTO> comments = ((CommentListResponse) aLambdaS230S0300000_7.l1).getComments();
        if (comments != null) {
            ((List) aLambdaS230S0300000_7.l0).addAll(comments);
        }
        return setState.copy((List) aLambdaS230S0300000_7.l0, ((CommentListResponse) aLambdaS230S0300000_7.l1).getHasMore(), ((CommentListResponse) aLambdaS230S0300000_7.l1).getCursor(), false, false, LoadState.LOADED, ((CommentListResponse) aLambdaS230S0300000_7.l1).getSurveyV2(), ((CommentListResponse) aLambdaS230S0300000_7.l1).getNewNpsInfo());
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS230S0300000_7 aLambdaS230S0300000_7, Object obj) {
        OrderCommonFirstScreenMonitor orderCommonFirstScreenMonitor;
        SsResponse rawResponse = (SsResponse) obj;
        Intrinsics.checkNotNullParameter(rawResponse, "rawResponse");
        if (((C0E07) aLambdaS230S0300000_7.l0).LIZJ) {
            C0E05 c0e05 = ((OrderListRequestViewModel) aLambdaS230S0300000_7.l2).i;
            if (c0e05 != null && (orderCommonFirstScreenMonitor = c0e05.LIZ) != null) {
                orderCommonFirstScreenMonitor.LIZ(FirstScreenPoint.PARSE_RESPONSE_END);
            }
            if (rawResponse.isSuccessful()) {
                HandlerC361130Dz2 handlerC361130Dz2 = OrderCommonThreadUtils.LIZ;
                OrderCommonThreadUtils.LIZIZ(new ALambdaS281S0300000_7(rawResponse, (SsResponse<String>) aLambdaS230S0300000_7.l1, (Ref.LongRef) aLambdaS230S0300000_7.l2, (OrderListRequestViewModel) 58));
            }
        }
        Function1<? super SsResponse<String>, Unit> function1 = ((C0E07) aLambdaS230S0300000_7.l0).LJI;
        if (function1 != null) {
            function1.invoke(rawResponse);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS230S0300000_7 aLambdaS230S0300000_7, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ProductFeedRouter productFeedRouter = (ProductFeedRouter) aLambdaS230S0300000_7.l2;
            productFeedRouter.LIZ = false;
            ECLoadingDialog eCLoadingDialog = productFeedRouter.LIZIZ;
            if (eCLoadingDialog != null) {
                eCLoadingDialog.dismiss();
            }
            Context context = (Context) aLambdaS230S0300000_7.l0;
            InFeedParams param = (InFeedParams) aLambdaS230S0300000_7.l1;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(param, "param");
            Intent intent = new Intent(context, (Class<?>) ProductFeedActivity.class);
            Bundle bundle = new Bundle();
            bundle.putSerializable("inflow_feed_params", param);
            intent.putExtras(bundle);
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        } else {
            ProductFeedRouter productFeedRouter2 = (ProductFeedRouter) aLambdaS230S0300000_7.l2;
            productFeedRouter2.LIZ = false;
            ECLoadingDialog eCLoadingDialog2 = productFeedRouter2.LIZIZ;
            if (eCLoadingDialog2 != null) {
                eCLoadingDialog2.dismiss();
            }
            UIUtils.displayToast((Context) aLambdaS230S0300000_7.l0, C333640Cvn.LIZJ(R.string.__res_0x7f1182c9));
            C0DQM.LIZ((InFeedParams) aLambdaS230S0300000_7.l1);
            C0DQO.LIZLLL(1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS230S0300000_7 aLambdaS230S0300000_7, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            C0DQN c0dqn = (C0DQN) aLambdaS230S0300000_7.l2;
            c0dqn.LIZ = false;
            ECLoadingDialog eCLoadingDialog = c0dqn.LIZIZ;
            if (eCLoadingDialog != null) {
                eCLoadingDialog.dismiss();
            }
            C0D6C.LIZ((Context) aLambdaS230S0300000_7.l0, (InFeedParams) aLambdaS230S0300000_7.l1);
        } else {
            C0DQN c0dqn2 = (C0DQN) aLambdaS230S0300000_7.l2;
            c0dqn2.LIZ = false;
            ECLoadingDialog eCLoadingDialog2 = c0dqn2.LIZIZ;
            if (eCLoadingDialog2 != null) {
                eCLoadingDialog2.dismiss();
            }
            UIUtils.displayToast((Context) aLambdaS230S0300000_7.l0, C333640Cvn.LIZJ(R.string.__res_0x7f1182c9));
            C0DQM.LIZ((InFeedParams) aLambdaS230S0300000_7.l1);
            C343040DQd.LIZ((InFeedParams) aLambdaS230S0300000_7.l1);
            C0DQO.LIZLLL(2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS230S0300000_7 aLambdaS230S0300000_7, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            C0DQN c0dqn = (C0DQN) aLambdaS230S0300000_7.l2;
            c0dqn.LIZ = false;
            ECLoadingDialog eCLoadingDialog = c0dqn.LIZIZ;
            if (eCLoadingDialog != null) {
                eCLoadingDialog.dismiss();
            }
            C0D6C.LIZ((Context) aLambdaS230S0300000_7.l0, (InFeedParams) aLambdaS230S0300000_7.l1);
        } else {
            C0DQN c0dqn2 = (C0DQN) aLambdaS230S0300000_7.l2;
            c0dqn2.LIZ = false;
            ECLoadingDialog eCLoadingDialog2 = c0dqn2.LIZIZ;
            if (eCLoadingDialog2 != null) {
                eCLoadingDialog2.dismiss();
            }
            UIUtils.displayToast((Context) aLambdaS230S0300000_7.l0, C333640Cvn.LIZJ(R.string.__res_0x7f1182c9));
            C0DQM.LIZ((InFeedParams) aLambdaS230S0300000_7.l1);
            C343040DQd.LIZ((InFeedParams) aLambdaS230S0300000_7.l1);
            C0DQO.LIZLLL(2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS230S0300000_7 aLambdaS230S0300000_7, Object obj) {
        String productId;
        IECCommonService iECCommonService;
        if (((Boolean) obj).booleanValue()) {
            Activity currentActivity = ECAppInfoService.INSTANCE.getCurrentActivity();
            if (currentActivity != null) {
                PromotionProductStruct promotionProductStruct = (PromotionProductStruct) aLambdaS230S0300000_7.l2;
                Function0 function0 = (Function0) aLambdaS230S0300000_7.l0;
                Function0 function02 = (Function0) aLambdaS230S0300000_7.l1;
                C0D9L.LIZ.getClass();
                ECResultDialogContentVO appointment_result_dialog = ECSettingKeys.getAPPOINTMENT_RESULT_DIALOG();
                PromotionProductBaseStruct baseInfo = promotionProductStruct.getBaseInfo();
                if (baseInfo == null || (productId = baseInfo.getProductId()) == null) {
                    productId = "";
                }
                EventBusWrapper.post(new ReserveCommodityEvent(productId));
                if (appointment_result_dialog != null && (iECCommonService = (IECCommonService) ECSdk.INSTANCE.getService(IECCommonService.class)) != null) {
                    IECCommonService.DefaultImpls.showResultDialog$default(iECCommonService, currentActivity, appointment_result_dialog, 0, function0, null, function02, null, 80, null);
                }
            }
        } else {
            Activity currentActivity2 = ECAppInfoService.INSTANCE.getCurrentActivity();
            if (currentActivity2 != null) {
                UIUtils.displayToast(currentActivity2, PluginResourcesKt.string(currentActivity2, R.string.__res_0x7f112342));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS230S0300000_7 aLambdaS230S0300000_7, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            C0DQJ c0dqj = (C0DQJ) aLambdaS230S0300000_7.l2;
            c0dqj.LIZ = false;
            ECLoadingDialog eCLoadingDialog = c0dqj.LIZIZ;
            if (eCLoadingDialog != null) {
                eCLoadingDialog.dismiss();
            }
            C0D6D.LIZ((Context) aLambdaS230S0300000_7.l0, (InFeedParams) aLambdaS230S0300000_7.l1);
        } else {
            C0DQJ c0dqj2 = (C0DQJ) aLambdaS230S0300000_7.l2;
            c0dqj2.LIZ = false;
            ECLoadingDialog eCLoadingDialog2 = c0dqj2.LIZIZ;
            if (eCLoadingDialog2 != null) {
                eCLoadingDialog2.dismiss();
            }
            UIUtils.displayToast((Context) aLambdaS230S0300000_7.l0, C333640Cvn.LIZJ(R.string.__res_0x7f1182c9));
            C0DQM.LIZ((InFeedParams) aLambdaS230S0300000_7.l1);
            C0DQO.LIZLLL(2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS230S0300000_7 aLambdaS230S0300000_7, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            C0DQJ c0dqj = (C0DQJ) aLambdaS230S0300000_7.l2;
            c0dqj.LIZ = false;
            ECLoadingDialog eCLoadingDialog = c0dqj.LIZIZ;
            if (eCLoadingDialog != null) {
                eCLoadingDialog.dismiss();
            }
            C0D6D.LIZ((Context) aLambdaS230S0300000_7.l0, (InFeedParams) aLambdaS230S0300000_7.l1);
        } else {
            C0DQJ c0dqj2 = (C0DQJ) aLambdaS230S0300000_7.l2;
            c0dqj2.LIZ = false;
            ECLoadingDialog eCLoadingDialog2 = c0dqj2.LIZIZ;
            if (eCLoadingDialog2 != null) {
                eCLoadingDialog2.dismiss();
            }
            UIUtils.displayToast((Context) aLambdaS230S0300000_7.l0, C333640Cvn.LIZJ(R.string.__res_0x7f1182c9));
            C0DQM.LIZ((InFeedParams) aLambdaS230S0300000_7.l1);
            C0DQO.LIZLLL(2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS230S0300000_7 aLambdaS230S0300000_7, Object obj) {
        PriceBuilder priceBuilder = (PriceBuilder) obj;
        Intrinsics.checkNotNullParameter(priceBuilder, "priceBuilder");
        ActivityVO activityVO = (ActivityVO) aLambdaS230S0300000_7.l0;
        if (activityVO != null && activityVO.getActivityType() == 8 && ((Long) aLambdaS230S0300000_7.l1) != null) {
            RoundedLinearLayout roundedLinearLayout = ((C341290DJk) aLambdaS230S0300000_7.l2).j;
            if (roundedLinearLayout != null) {
                roundedLinearLayout.setVisibility(0);
            }
            Context context = ((C341290DJk) aLambdaS230S0300000_7.l2).getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            priceBuilder.setPrefixText(PluginResourcesKt.pluginResources(context).getString(R.string.__res_0x7f118364));
            priceBuilder.setPriceInFen((Long) aLambdaS230S0300000_7.l1);
        } else {
            RoundedLinearLayout roundedLinearLayout2 = ((C341290DJk) aLambdaS230S0300000_7.l2).j;
            if (roundedLinearLayout2 != null) {
                roundedLinearLayout2.setVisibility(8);
            }
            priceBuilder.setPrefixText(null);
            priceBuilder.setPriceInFen(0L);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS230S0300000_7 aLambdaS230S0300000_7, Object obj) {
        SkuYataPageShowChain skuYataPageShowChain;
        SkuYataOpenSkuChain skuYataOpenSkuChain;
        Throwable th = (Throwable) obj;
        Lazy lazy = SkuCommonLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((SkuYataQueryFrom) aLambdaS230S0300000_7.l0).getValue());
        sb.append(":接口请求网络异常  ");
        sb.append(th);
        SkuCommonLog.LIZIZ("SkuYataQueryFetcher", StringBuilderCache.release(sb));
        SkuYataQueryFetcher skuYataQueryFetcher = (SkuYataQueryFetcher) aLambdaS230S0300000_7.l2;
        C351410DjM c351410DjM = new C351410DjM(null, new C351520DjX(SkuYataSkeletonLoadingStatus.ERROR, 0, 0));
        skuYataQueryFetcher.LJIIJJI = c351410DjM;
        Function1<? super C351410DjM, Unit> function1 = skuYataQueryFetcher.LJII;
        if (function1 != null) {
            function1.invoke(c351410DjM);
        }
        C349920Dgx c349920DgxLIZ = ((SkuYataQueryFetcher) aLambdaS230S0300000_7.l2).LIZ();
        if (c349920DgxLIZ != null && (skuYataOpenSkuChain = c349920DgxLIZ.LJIIIIZZ) != null) {
            skuYataOpenSkuChain.LIZJ((C350140DhJ) aLambdaS230S0300000_7.l1, null, th);
        }
        C349920Dgx c349920DgxLIZ2 = ((SkuYataQueryFetcher) aLambdaS230S0300000_7.l2).LIZ();
        if (c349920DgxLIZ2 != null && (skuYataPageShowChain = c349920DgxLIZ2.LJII) != null) {
            skuYataPageShowChain.LIZIZ((C350140DhJ) aLambdaS230S0300000_7.l1, null, th);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS230S0300000_7 aLambdaS230S0300000_7, Object obj) {
        Animator it = (Animator) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        try {
            View view = (View) aLambdaS230S0300000_7.l1;
            Intrinsics.checkNotNull(view);
            view.setVisibility(4);
            WindowManager windowManager = (WindowManager) aLambdaS230S0300000_7.l2;
            if (windowManager != null) {
                View view2 = (View) aLambdaS230S0300000_7.l1;
                WindowViewHook.onWindowViewRemoved(new Object[]{view2});
                windowManager.removeView(view2);
            }
            ICartAnimationListener iCartAnimationListener = (ICartAnimationListener) aLambdaS230S0300000_7.l0;
            if (iCartAnimationListener != null) {
                iCartAnimationListener.onAnimationEnd();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.sl.act1.PDPInstantHomeJumpBallActionHandler$doScaleAnimation$animatorSet$1$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(th);
            View view3 = (View) aLambdaS230S0300000_7.l1;
            Intrinsics.checkNotNull(view3);
            view3.setVisibility(4);
            ICartAnimationListener iCartAnimationListener2 = (ICartAnimationListener) aLambdaS230S0300000_7.l0;
            if (iCartAnimationListener2 != null) {
                iCartAnimationListener2.onAnimationEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS230S0300000_7 aLambdaS230S0300000_7, Object obj) {
        View view;
        String strLIZIZ;
        C330710Cr4 c330710Cr4LIZ;
        C330710Cr4 c330710Cr4LIZ2;
        Map<String, String> mapLIZLLL;
        InterfaceC349760Dgh schemaModel = (InterfaceC349760Dgh) obj;
        Intrinsics.checkNotNullParameter(schemaModel, "schemaModel");
        C336420D0r c336420D0r = (C336420D0r) aLambdaS230S0300000_7.l0;
        if (c336420D0r != null && (mapLIZLLL = c336420D0r.LIZLLL()) != null) {
            for (Map.Entry<String, String> entry : mapLIZLLL.entrySet()) {
                schemaModel.replaceOrAppendParam(entry.getKey(), entry.getValue());
            }
        }
        String str = C336400D0p.LIZ;
        C336400D0p.LIZ(schemaModel, ((C336390D0o) aLambdaS230S0300000_7.l2).a);
        ActionUIContext actionUIContext = (ActionUIContext) aLambdaS230S0300000_7.l1;
        Map<String, Object> mapLIZ = null;
        if (actionUIContext != null) {
            view = actionUIContext.getView();
        } else {
            view = null;
        }
        C336420D0r c336420D0r2 = (C336420D0r) aLambdaS230S0300000_7.l0;
        if (c336420D0r2 == null || (c330710Cr4LIZ2 = c336420D0r2.LIZ()) == null || (strLIZIZ = c330710Cr4LIZ2.LIZIZ()) == null) {
            strLIZIZ = "";
        }
        C336420D0r c336420D0r3 = (C336420D0r) aLambdaS230S0300000_7.l0;
        if (c336420D0r3 != null && (c330710Cr4LIZ = c336420D0r3.LIZ()) != null) {
            mapLIZ = c330710Cr4LIZ.LIZ();
        }
        schemaModel.appendBtmToken(view, strLIZIZ, mapLIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS230S0300000_7 aLambdaS230S0300000_7, Object obj) {
        IECCommonService iECCommonService;
        if (((Boolean) obj).booleanValue()) {
            Activity currentActivity = ECAppInfoService.INSTANCE.getCurrentActivity();
            if (currentActivity != null) {
                C332300Ctd c332300Ctd = (C332300Ctd) aLambdaS230S0300000_7.l2;
                Function0 function0 = (Function0) aLambdaS230S0300000_7.l1;
                Function0 function02 = (Function0) aLambdaS230S0300000_7.l0;
                ECResultDialogContentVO appointment_result_dialog = ECSettingKeys.getAPPOINTMENT_RESULT_DIALOG();
                String str = c332300Ctd.LIZ.LIZJ;
                if (str == null) {
                    str = "";
                }
                EventBusWrapper.post(new ReserveCommodityEvent(str));
                if (appointment_result_dialog != null && (iECCommonService = (IECCommonService) ECSdk.INSTANCE.getService(IECCommonService.class)) != null) {
                    IECCommonService.DefaultImpls.showResultDialog$default(iECCommonService, currentActivity, appointment_result_dialog, 0, function0, null, null, function02, 48, null);
                }
            }
        } else {
            Activity currentActivity2 = ECAppInfoService.INSTANCE.getCurrentActivity();
            if (currentActivity2 != null) {
                UIUtils.displayToast(currentActivity2, C333640Cvn.LIZJ(R.string.__res_0x7f112342));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS230S0300000_7 aLambdaS230S0300000_7, Object obj) {
        IListState rawState = (IListState) obj;
        Intrinsics.checkNotNullParameter(rawState, "rawState");
        ListState substate = rawState.getSubstate();
        if (substate.getHasMore().getValue() && !(substate.getLoadMore() instanceof C0DWO)) {
            ((ListViewModel) aLambdaS230S0300000_7.l2).execute((Observable) ((Function1) aLambdaS230S0300000_7.l0).invoke(rawState), new ALambdaS583S0200000_7((ListViewModel) aLambdaS230S0300000_7.l2, (Function2) aLambdaS230S0300000_7.l1, 21));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS230S0300000_7 aLambdaS230S0300000_7, Object obj) {
        IListState it = (IListState) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        List list = it.getSubstate().getList();
        Function1 function1 = (Function1) aLambdaS230S0300000_7.l1;
        Iterator it2 = list.iterator();
        int i = 0;
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            if (((Boolean) function1.invoke(it2.next())).booleanValue()) {
                if (i != -1) {
                    List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) it.getSubstate().getList());
                    mutableList.set(i, aLambdaS230S0300000_7.l0);
                    ((ListViewModel) aLambdaS230S0300000_7.l2).updateList(mutableList);
                }
            } else {
                i++;
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS230S0300000_7 aLambdaS230S0300000_7, Object obj) {
        IListState it = (IListState) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        List list = it.getSubstate().getList();
        Function1 function1 = (Function1) aLambdaS230S0300000_7.l0;
        Iterator it2 = list.iterator();
        int i = 0;
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            if (((Boolean) function1.invoke(it2.next())).booleanValue()) {
                if (i != -1) {
                    List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) it.getSubstate().getList());
                    mutableList.set(i, ((Function1) aLambdaS230S0300000_7.l1).invoke(mutableList.get(i)));
                    ((ListViewModel) aLambdaS230S0300000_7.l2).updateList(mutableList);
                }
            } else {
                i++;
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS230S0300000_7 aLambdaS230S0300000_7, Object obj) throws Resources.NotFoundException {
        int size;
        String str;
        List<ECUrlModel> list;
        Integer num = (Integer) obj;
        if (num != null && num.intValue() >= 0) {
            int iIntValue = num.intValue();
            C0CYG c0cyg = (C0CYG) aLambdaS230S0300000_7.l1;
            if (c0cyg != null && (list = c0cyg.LIZ) != null) {
                size = list.size();
            } else {
                size = 0;
            }
            if (iIntValue < size) {
                ((ViewPager) aLambdaS230S0300000_7.l0).setCurrentItem(num.intValue());
                C321260Cbp c321260Cbp = (C321260Cbp) aLambdaS230S0300000_7.l2;
                InterfaceC321340Cbx interfaceC321340Cbx = c321260Cbp.c;
                if (interfaceC321340Cbx != null) {
                    List<String> list2 = c321260Cbp.j;
                    Integer numValueOf = null;
                    if (list2 != null) {
                        str = (String) CollectionsKt___CollectionsKt.getOrNull(list2, num.intValue());
                    } else {
                        str = null;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(num.intValue() + 1);
                    sb.append('/');
                    List<String> list3 = ((C321260Cbp) aLambdaS230S0300000_7.l2).j;
                    if (list3 != null) {
                        numValueOf = Integer.valueOf(list3.size());
                    }
                    sb.append(numValueOf);
                    interfaceC321340Cbx.LJIIIZ(str, StringBuilderCache.release(sb), true);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS230S0300000_7 aLambdaS230S0300000_7, Object obj) {
        String str = (String) obj;
        if (str != null) {
            C337290D4a c337290D4a = (C337290D4a) aLambdaS230S0300000_7.l2;
            PromotionProductStruct promotionProductStruct = (PromotionProductStruct) aLambdaS230S0300000_7.l1;
            AnchorV3Param anchorV3Param = (AnchorV3Param) aLambdaS230S0300000_7.l0;
            ShoppingBulletBottomDialog.Companion companion = ShoppingBulletBottomDialog.Companion;
            Context context = c337290D4a.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            companion.popUp(context, str, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C0D9D.LIZIZ(promotionProductStruct, anchorV3Param)), (int) (ScreenUtils.getScreenHeight(c337290D4a.getContext()) * 0.73f), CameraPositionSearchWaitTime.DEFAULT, true);
            Context context2 = c337290D4a.getContext();
            if (!C0DAQ.LIZLLL()) {
                C0D93.LIZLLL(new C323690Cfk(null), context2);
            } else {
                Single.fromCallable(new ACallableS17S1200000_7(0, null, context2, 1)).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(182), 60), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(183), 60));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS230S0300000_7 aLambdaS230S0300000_7, Object obj) throws NumberFormatException {
        PromotionProductStruct promotionInfo;
        PromotionProductStruct promotionProductStructVl1;
        long j;
        String promotionId;
        PromotionProductStruct promotionProductStruct;
        PromotionProductBaseStruct baseInfo;
        String promotionId2;
        ProductFeedState state = (ProductFeedState) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        List<Object> headerList = state.getHeaderList();
        ProductFeedViewModel productFeedViewModel = (ProductFeedViewModel) aLambdaS230S0300000_7.l2;
        SaveMoneyCardMarketingInfoResponse saveMoneyCardMarketingInfoResponse = (SaveMoneyCardMarketingInfoResponse) aLambdaS230S0300000_7.l1;
        Set set = (Set) aLambdaS230S0300000_7.l0;
        for (Object obj2 : headerList) {
            if ((obj2 instanceof PromotionProductStruct) && (promotionProductStruct = (PromotionProductStruct) obj2) != null) {
                productFeedViewModel.getClass();
                PromotionProductStruct promotionProductStructVl12 = ProductFeedViewModel.vl1(promotionProductStruct, saveMoneyCardMarketingInfoResponse);
                if (promotionProductStructVl12 != null && (baseInfo = promotionProductStructVl12.getBaseInfo()) != null && (promotionId2 = baseInfo.getPromotionId()) != null) {
                    set.add(Long.valueOf(Long.parseLong(promotionId2)));
                }
            }
        }
        ProductFeedViewModel productFeedViewModel2 = (ProductFeedViewModel) aLambdaS230S0300000_7.l2;
        List<C0DE8> guessULikeList = state.getGuessULikeList();
        SaveMoneyCardMarketingInfoResponse saveMoneyCardMarketingInfoResponse2 = (SaveMoneyCardMarketingInfoResponse) aLambdaS230S0300000_7.l1;
        productFeedViewModel2.getClass();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (C0DE8 c0de8 : guessULikeList) {
            Promotion promotionLJFF = c0de8.LJFF();
            if (promotionLJFF != null && (promotionInfo = promotionLJFF.getPromotionInfo()) != null && (promotionProductStructVl1 = ProductFeedViewModel.vl1(promotionInfo, saveMoneyCardMarketingInfoResponse2)) != null) {
                Promotion promotionLJFF2 = c0de8.LJFF();
                if (promotionLJFF2 != null) {
                    promotionLJFF2.setPromotionInfo(promotionProductStructVl1);
                }
                PromotionProductBaseStruct baseInfo2 = promotionProductStructVl1.getBaseInfo();
                if (baseInfo2 != null && (promotionId = baseInfo2.getPromotionId()) != null) {
                    j = Long.parseLong(promotionId);
                } else {
                    j = 0;
                }
                arrayList2.add(Long.valueOf(j));
            }
            arrayList.add(c0de8);
        }
        Pair pair = new Pair(arrayList2, arrayList);
        List list = (List) pair.getFirst();
        List guessULikeList2 = (List) pair.getSecond();
        ProductFeedViewModel productFeedViewModel3 = (ProductFeedViewModel) aLambdaS230S0300000_7.l2;
        productFeedViewModel3.getClass();
        Intrinsics.checkNotNullParameter(guessULikeList2, "guessULikeList");
        productFeedViewModel3.setState(new ALambdaS891S0100000_7(guessULikeList2, (List<C0D3Q>) 368));
        ((Set) aLambdaS230S0300000_7.l0).addAll(list);
        final ProductFeedViewModel productFeedViewModel4 = (ProductFeedViewModel) aLambdaS230S0300000_7.l2;
        final Set set2 = (Set) aLambdaS230S0300000_7.l0;
        final SaveMoneyCardMarketingInfoResponse saveMoneyCardMarketingInfoResponse3 = (SaveMoneyCardMarketingInfoResponse) aLambdaS230S0300000_7.l1;
        Tools.runOnUiThread(new Runnable() { // from class: X.0DEn
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ProductFeedContentFragment productFeedContentFragment;
                C0DEN c0den;
                MarketingBanner marketingBannerLIZ;
                boolean z;
                Fragment fragment = productFeedViewModel4.g;
                if ((fragment instanceof ProductFeedContentFragment) && (productFeedContentFragment = (ProductFeedContentFragment) fragment) != null) {
                    List promotionIds = CollectionsKt___CollectionsKt.toList(set2);
                    C340100DEv marketingInfo = saveMoneyCardMarketingInfoResponse3.getMarketingInfo();
                    Intrinsics.checkNotNullParameter(promotionIds, "promotionIds");
                    Iterator it = promotionIds.iterator();
                    while (it.hasNext()) {
                        RecyclerView.ViewHolder second = productFeedContentFragment.vV(String.valueOf(((Number) it.next()).longValue())).getSecond();
                        if ((second instanceof C0DEN) && (c0den = (C0DEN) second) != null && marketingInfo != null) {
                            BaseCardDetailView baseCardDetailView = c0den.c;
                            baseCardDetailView.getClass();
                            if (baseCardDetailView.A.getVisibility() == 0 && (marketingBannerLIZ = marketingInfo.LIZ()) != null) {
                                MarketingBannerLayout marketingBannerLayout = baseCardDetailView.A;
                                if (baseCardDetailView instanceof C0DEP) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                marketingBannerLayout.LIZ(marketingBannerLIZ, z);
                            }
                            if (baseCardDetailView.y.getVisibility() == 0) {
                                baseCardDetailView.LIZJ(marketingInfo.LIZIZ());
                            }
                        }
                    }
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS230S0300000_7 aLambdaS230S0300000_7, Object obj) {
        SsResponse it = (SsResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Function0 function0 = (Function0) aLambdaS230S0300000_7.l2;
        if (function0 != null) {
            function0.invoke();
        }
        DownLinkDataResponse downLinkDataResponse = (DownLinkDataResponse) GsonProtectorUtils.fromJson(GsonUtil.LIZ(), (String) it.body(), DownLinkDataResponse.class);
        List<Header> listHeaders = it.headers();
        Intrinsics.checkNotNullExpressionValue(listHeaders, "headers(...)");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listHeaders, 10));
        for (Header header : listHeaders) {
            String name = header.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            String value = header.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            arrayList.add(new YataHeader(name, value));
        }
        downLinkDataResponse.setHeaders(arrayList);
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZJ("OrderCommonRepository", new ALambdaS838S0100000_7(downLinkDataResponse, 798));
        if (downLinkDataResponse.isError()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("OrderCommonRepository-mapQueryResponse: code:");
            sb.append(downLinkDataResponse.getStatusCode());
            sb.append(" msg:");
            sb.append(downLinkDataResponse.getStatusMsg());
            OrderCommonErrorMonitorKt.LIZ((InterfaceC359500DwP) aLambdaS230S0300000_7.l1, "API_ERROR", StringBuilderCache.release(sb), MapsKt__MapsJVMKt.mapOf(TuplesKt.to("log_id", downLinkDataResponse.getLogId())));
        }
        Function1 function1 = (Function1) aLambdaS230S0300000_7.l0;
        if (function1 != null) {
            function1.invoke(it);
        }
        return downLinkDataResponse;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS230S0300000_7 aLambdaS230S0300000_7, Object obj) {
        C0E2C c0e2c;
        C0E26 c0e26;
        OrderListFragment orderListFragment;
        OrderListRefreshHelper orderListRefreshHelper;
        OrderListRefreshHelper orderListRefreshHelper2;
        OrderListRefreshHelper orderListRefreshHelper3;
        OrderListFragment orderListFragment2;
        C0E05 c0e05;
        OrderCommonBusinessMonitor orderCommonBusinessMonitor;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        OrderListFragment orderListFragment3 = (OrderListFragment) ((Function0) aLambdaS230S0300000_7.l0).invoke();
        if (orderListFragment3 != null && (orderListRefreshHelper3 = orderListFragment3.G) != null && orderListRefreshHelper3.LJFF && (orderListFragment2 = (OrderListFragment) ((Function0) aLambdaS230S0300000_7.l0).invoke()) != null && (c0e05 = orderListFragment2.I) != null && (orderCommonBusinessMonitor = c0e05.LIZJ) != null) {
            orderCommonBusinessMonitor.LIZ("clickTab");
        }
        OrderListFragment orderListFragment4 = (OrderListFragment) ((Function0) aLambdaS230S0300000_7.l0).invoke();
        if ((orderListFragment4 == null || (orderListRefreshHelper2 = orderListFragment4.G) == null || !orderListRefreshHelper2.LJFF) && (c0e2c = ((OrderListTabLayout) aLambdaS230S0300000_7.l2).f.get(Integer.valueOf(((C0E26) aLambdaS230S0300000_7.l1).LIZLLL))) != null && (c0e26 = c0e2c.LIZ) != null && !c0e26.LJFF && (orderListFragment = (OrderListFragment) ((Function0) aLambdaS230S0300000_7.l0).invoke()) != null && (orderListRefreshHelper = orderListFragment.G) != null) {
            orderListRefreshHelper.LJFF(((C0E26) aLambdaS230S0300000_7.l1).LIZLLL);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS230S0300000_7 aLambdaS230S0300000_7, Object obj) {
        Long l;
        PriceBuilder priceBuilder = (PriceBuilder) obj;
        Intrinsics.checkNotNullParameter(priceBuilder, "priceBuilder");
        if (((ActivityVO) aLambdaS230S0300000_7.l0).getActivityType() == 1 && ((ActivityVO) aLambdaS230S0300000_7.l0).isOnActivity()) {
            Context context = ((C341290DJk) aLambdaS230S0300000_7.l2).getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            priceBuilder.setPrefixText(PluginResourcesKt.pluginResources(context).getString(R.string.__res_0x7f117a36));
        } else if (((ActivityVO) aLambdaS230S0300000_7.l0).getActivityType() == 6) {
            Context context2 = ((C341290DJk) aLambdaS230S0300000_7.l2).getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            priceBuilder.setPrefixText(PluginResourcesKt.pluginResources(context2).getString(R.string.__res_0x7f1182ee));
        } else if (((ActivityVO) aLambdaS230S0300000_7.l0).getActivityType() == 3) {
            Context context3 = ((C341290DJk) aLambdaS230S0300000_7.l2).getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            priceBuilder.setPrefixText(PluginResourcesKt.pluginResources(context3).getString(R.string.__res_0x7f1182e6));
        } else if (((ActivityVO) aLambdaS230S0300000_7.l0).getActivityType() == 2) {
            Context context4 = ((C341290DJk) aLambdaS230S0300000_7.l2).getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            priceBuilder.setPrefixText(PluginResourcesKt.pluginResources(context4).getString(R.string.__res_0x7f1182f1));
        } else {
            Long minPrice = ((C338820D9x) aLambdaS230S0300000_7.l1).q.getMinPrice();
            if (((C338820D9x) aLambdaS230S0300000_7.l1).q.getHeader().length() > 0 && minPrice != null && minPrice.longValue() > 0 && (l = ((C338820D9x) aLambdaS230S0300000_7.l1).c) != null && l.longValue() > minPrice.longValue()) {
                priceBuilder.setPrefixText(((C338820D9x) aLambdaS230S0300000_7.l1).q.getHeader());
            } else {
                priceBuilder.setPrefixText(null);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$48(kotlin.jvm.internal.ALambdaS230S0300000_7 r10, java.lang.Object r11) {
        /*
            X.0DcR r11 = (X.C347120DcR) r11
            java.lang.String r0 = "priceBuilder"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.Object r0 = r10.l1
            com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct r0 = (com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct) r0
            r6 = 0
            if (r0 == 0) goto L90
            com.bytedance.android.ec.model.response.anchorv3.PromotionProductPrivilegesStruct r0 = r0.getPrivilegeInfo()
            r9 = 1
            if (r0 == 0) goto L90
            com.bytedance.android.ec.model.response.anchorv3.PromotionProductActivitiesStruct r0 = r0.getActivities()
            if (r0 == 0) goto L90
            com.bytedance.android.ec.model.PromotionDepositPresaleActivity r0 = r0.getDepositPresaleActivity()
            if (r0 == 0) goto L90
            long r7 = r0.getBeginTime()
            long r4 = r0.getEndTime()
            long r2 = java.lang.System.currentTimeMillis()
            r0 = 1000(0x3e8, float:1.401E-42)
            long r0 = (long) r0
            long r2 = r2 / r0
            int r0 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r0 > 0) goto L90
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 > 0) goto L90
        L39:
            r2 = 0
            if (r9 == 0) goto L7d
            java.lang.Object r0 = r10.l0
            java.lang.Long r0 = (java.lang.Long) r0
            if (r0 == 0) goto L7d
            long r4 = r0.longValue()
            int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r0 <= 0) goto L7d
            java.lang.Object r0 = r10.l2
            com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.view.DoubleFeedProductCardView r0 = (com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.view.DoubleFeedProductCardView) r0
            com.ss.android.ugc.aweme.commerce.sdk.widget.RoundedLinearLayout r0 = r0.f
            if (r0 == 0) goto L56
            r0.setVisibility(r6)
        L56:
            java.lang.Object r0 = r10.l2
            com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.view.DoubleFeedProductCardView r0 = (com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.view.DoubleFeedProductCardView) r0
            android.content.Context r1 = r0.getContext()
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            android.content.res.Resources r1 = X.C618600O7z.LIZLLL(r1)
            r0 = 2131827003(0x7f11193b, float:1.9286906E38)
            java.lang.String r0 = r1.getString(r0)
            r11.LJIILIIL = r0
            java.lang.Object r0 = r10.l0
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r11.LIZJ = r0
        L7a:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L7d:
            java.lang.Object r0 = r10.l2
            com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.view.DoubleFeedProductCardView r0 = (com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.view.DoubleFeedProductCardView) r0
            com.ss.android.ugc.aweme.commerce.sdk.widget.RoundedLinearLayout r1 = r0.f
            if (r1 == 0) goto L8a
            r0 = 8
            r1.setVisibility(r0)
        L8a:
            r0 = 0
            r11.LJIILIIL = r0
            r11.LIZJ = r2
            goto L7a
        L90:
            r9 = 0
            goto L39
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS230S0300000_7.invoke$48(kotlin.jvm.internal.ALambdaS230S0300000_7, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS230S0300000_7 aLambdaS230S0300000_7, Object obj) throws JSONException {
        CollectYataFirstScreenDurationMonitor collectYataFirstScreenDurationMonitor;
        String logId;
        int iIntValue = 0;
        ((CollectYataQueryFetcher) aLambdaS230S0300000_7.l2).LJI = false;
        DownLinkDataResponse downLinkDataResponse = (DownLinkDataResponse) ((Pair) obj).getFirst();
        if (downLinkDataResponse.isSuccess()) {
            C357050DsS c357050DsSLIZ = ((CollectYataQueryFetcher) aLambdaS230S0300000_7.l2).LIZ();
            if (c357050DsSLIZ != null && (logId = downLinkDataResponse.getLogId()) != null && !StringsKt__StringsKt.isBlank(logId)) {
                c357050DsSLIZ.LJFF = c357050DsSLIZ.LJI;
                c357050DsSLIZ.LJI = logId;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("pre_log_id", c357050DsSLIZ.LJFF);
                jSONObject.put("cur_log_id", c357050DsSLIZ.LJI);
                C352090DkS c352090DkS = c357050DsSLIZ.LIZLLL;
                if (c352090DkS != null) {
                    Iterator<String> itKeys = jSONObject.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        c352090DkS.LIZ.put(next, jSONObject.opt(next));
                    }
                }
            }
            Lazy lazy = CollectCommonLog.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(((CollectYataQueryFrom) aLambdaS230S0300000_7.l0).getValue());
            sb.append(":接口请求成功  logId:");
            sb.append(downLinkDataResponse.getLogId());
            CollectCommonLog.LIZJ("CollectYataQueryFetcher", StringBuilderCache.release(sb));
            C357050DsS c357050DsSLIZ2 = ((CollectYataQueryFetcher) aLambdaS230S0300000_7.l2).LIZ();
            if (c357050DsSLIZ2 != null && (collectYataFirstScreenDurationMonitor = c357050DsSLIZ2.LIZJ) != null) {
                CollectYataFirstScreenDurationMonitor.LIZ(collectYataFirstScreenDurationMonitor, CollectYataFirstScreenPoint.REQUEST_END);
            }
            CollectYataQueryFetcher collectYataQueryFetcher = (CollectYataQueryFetcher) aLambdaS230S0300000_7.l2;
            CollectYataQueryFrom collectYataQueryFrom = (CollectYataQueryFrom) aLambdaS230S0300000_7.l0;
            C357290Dsq c357290Dsq = new C357290Dsq(collectYataQueryFrom, new C357010DsO(collectYataQueryFrom, downLinkDataResponse), new C357320Dst((CollectYataQueryFrom) aLambdaS230S0300000_7.l0, CollectYataSkeletonLoadingStatus.SUCCESS, 0));
            collectYataQueryFetcher.LJII = c357290Dsq;
            Function1<? super C357290Dsq, Unit> function1 = collectYataQueryFetcher.LIZLLL;
            if (function1 != null) {
                function1.invoke(c357290Dsq);
            }
        } else {
            Lazy lazy2 = CollectCommonLog.LIZ;
            CollectYataQueryFrom collectYataQueryFrom2 = (CollectYataQueryFrom) aLambdaS230S0300000_7.l0;
            StringBuilder sb2 = new StringBuilder();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(collectYataQueryFrom2.getValue());
            sb3.append(":接口请求失败  statusCode:");
            sb3.append(downLinkDataResponse.getStatusCode());
            sb3.append("  statusmsg:");
            sb3.append(downLinkDataResponse.getStatusMsg());
            sb3.append("  logId:");
            sb3.append(downLinkDataResponse.getLogId());
            sb2.append(StringBuilderCache.release(sb3));
            String string = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            CollectCommonLog.LIZIZ("CollectYataQueryFetcher", string);
            CollectYataQueryFetcher collectYataQueryFetcher2 = (CollectYataQueryFetcher) aLambdaS230S0300000_7.l2;
            CollectYataQueryFrom collectYataQueryFrom3 = (CollectYataQueryFrom) aLambdaS230S0300000_7.l0;
            C357010DsO c357010DsO = new C357010DsO(collectYataQueryFrom3, downLinkDataResponse);
            CollectYataQueryFrom collectYataQueryFrom4 = (CollectYataQueryFrom) aLambdaS230S0300000_7.l0;
            CollectYataSkeletonLoadingStatus collectYataSkeletonLoadingStatus = CollectYataSkeletonLoadingStatus.ERROR;
            Integer statusCode = downLinkDataResponse.getStatusCode();
            if (statusCode != null) {
                iIntValue = statusCode.intValue();
            }
            C357290Dsq c357290Dsq2 = new C357290Dsq(collectYataQueryFrom3, c357010DsO, new C357320Dst(collectYataQueryFrom4, collectYataSkeletonLoadingStatus, iIntValue));
            collectYataQueryFetcher2.LJII = c357290Dsq2;
            Function1<? super C357290Dsq, Unit> function12 = collectYataQueryFetcher2.LIZLLL;
            if (function12 != null) {
                function12.invoke(c357290Dsq2);
            }
            if (((CollectYataQueryFrom) aLambdaS230S0300000_7.l0) == CollectYataQueryFrom.FIRST_ENTER) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("error_code", String.valueOf(downLinkDataResponse.getStatusCode()));
                String statusMsg = downLinkDataResponse.getStatusMsg();
                if (statusMsg == null) {
                    statusMsg = "";
                }
                linkedHashMap.put("error_msg", statusMsg);
                linkedHashMap.put("log_id", downLinkDataResponse.getLogId());
                C357100DsX.LIZ("res_fail", linkedHashMap, (CollectYataViewModel) aLambdaS230S0300000_7.l1);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS230S0300000_7 aLambdaS230S0300000_7, Object obj) throws JSONException {
        SkuCartResult skuCartResult = (SkuCartResult) obj;
        Intrinsics.checkNotNullParameter(skuCartResult, "skuCartResult");
        if (Intrinsics.areEqual(((SkuBizContext) aLambdaS230S0300000_7.l0).getSceneType(), "1600")) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("spec", skuCartResult.getSpec());
            jSONObject.put("sku_id", skuCartResult.getSkuId());
            jSONObject.put("combo_num", skuCartResult.getComboNum());
            jSONObject.put("custom_property_list", skuCartResult.getFoodTakeoutCustomPropertyList());
            jSONObject.put("sale_package_list", skuCartResult.getFoodTakeoutSalePackageList());
            ECEventCenter.enqueueEvent(new ECEvent(System.currentTimeMillis(), "send_sku", "", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("skuInfo", ECHybridGsonUtilKt.toJSONString(jSONObject))), true, false));
        } else if (Intrinsics.areEqual(((SkuBizContext) aLambdaS230S0300000_7.l0).getSceneType(), "901")) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("spec", skuCartResult.getSpec());
            jSONObject2.put("sku_id", skuCartResult.getSkuId());
            jSONObject2.put("combo_num", skuCartResult.getComboNum());
            jSONObject2.put("custom_property_list", skuCartResult.getFoodTakeoutCustomPropertyList());
            jSONObject2.put("sale_package_list", skuCartResult.getFoodTakeoutSalePackageList());
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("uri", ((Uri) aLambdaS230S0300000_7.l2).toString());
            jSONObject3.put("skuInfo", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            ECLiveHybridUtil.enqueueEvent("cart_change_sku", jSONObject3);
        } else {
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("sku_session_id", ((SkuParams) aLambdaS230S0300000_7.l1).getSkuSessionId());
            jSONObject4.put("spec", skuCartResult.getSpec());
            jSONObject4.put("sku_id", skuCartResult.getSkuId());
            jSONObject4.put("combo_num", skuCartResult.getComboNum());
            jSONObject4.put("product_price", skuCartResult.getPrice());
            jSONObject4.put("product_price_prefix", skuCartResult.getPricePrefix());
            jSONObject4.put("custom_property_list", skuCartResult.getFoodTakeoutCustomPropertyList());
            jSONObject4.put("sale_package_list", skuCartResult.getFoodTakeoutSalePackageList());
            jSONObject4.put("supermarket_pop_extra_params", skuCartResult.getSupermarketPopExtraParams());
            ECLiveHybridUtil.enqueueEvent("send_sku_select_result", jSONObject4);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS230S0300000_7 aLambdaS230S0300000_7, Object obj) throws JSONException {
        Map<String, ? extends Object> mapLJFF;
        ISlice slice;
        ActionContext actionContext;
        List<Map> list;
        Object obj2;
        String str;
        Map map;
        ActionContext actionContext2;
        SsResponse ssResponse = (SsResponse) obj;
        JSONObject jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull((String) ssResponse.body());
        if (jSONObjectOrNull != null) {
            mapLJFF = StringExtensionsKt.LJFF(jSONObjectOrNull);
        } else {
            mapLJFF = null;
        }
        if (ssResponse.code() == 200 && mapLJFF != null && Intrinsics.areEqual(mapLJFF.get("status_code"), (Object) 0)) {
            ExecuteContext executeContext = (ExecuteContext) aLambdaS230S0300000_7.l1;
            if (executeContext != null) {
                ((C327790CmM) aLambdaS230S0300000_7.l2).getClass();
                AbstractC327660Cm9.LIZIZ(executeContext, mapLJFF);
            }
            ActionUIContext actionUIContext = (ActionUIContext) aLambdaS230S0300000_7.l0;
            if (actionUIContext != null && (slice = ActionExtensionKt.getSlice(actionUIContext)) != null) {
                C327790CmM c327790CmM = (C327790CmM) aLambdaS230S0300000_7.l2;
                SlcContext slcContext = ActionExtensionKt.getSlcContext((ActionUIContext) aLambdaS230S0300000_7.l0);
                c327790CmM.getClass();
                Object obj3 = mapLJFF.get("slice_group");
                if ((obj3 instanceof List) && (list = (List) obj3) != null) {
                    for (Map map2 : list) {
                        if (map2 != null) {
                            obj2 = map2.get("slice_id");
                        } else {
                            obj2 = null;
                        }
                        if (!(obj2 instanceof String) || (str = (String) obj2) == null) {
                            break;
                        }
                        Object obj4 = map2.get("incoming_data");
                        if (!(obj4 instanceof Map) || (map = (Map) obj4) == null) {
                            break;
                        }
                        if (slcContext != null && (actionContext2 = slcContext.getActionContext()) != null) {
                            C0CXH.LIZLLL.getClass();
                            SlcCommonAction slcCommonActionLIZ = C324500Ch3.LIZ(str, null, map);
                            ActionUIContext actionUIContext2 = new ActionUIContext(null, null, null, 4, null);
                            ActionExtensionKt.setSlcContext(actionUIContext2, slcContext);
                            actionContext2.handleAction(slcCommonActionLIZ, actionUIContext2, null);
                        }
                        String sliceId = slice.getSliceId();
                        if (sliceId != null) {
                            c327790CmM.a.P3.put(sliceId, Boolean.TRUE);
                        }
                    }
                    if (slcContext != null) {
                        C324500Ch3 c324500Ch3 = C0CXH.LIZLLL;
                        String sliceId2 = slice.getSliceId();
                        c324500Ch3.getClass();
                        SlcCommonAction slcCommonActionLIZ2 = C324500Ch3.LIZ(sliceId2, null, mapLJFF);
                        ActionUIContext actionUIContext3 = new ActionUIContext(null, null, null, 4, null);
                        ActionExtensionKt.setSlcContext(actionUIContext3, slcContext);
                        actionContext.handleAction(slcCommonActionLIZ2, actionUIContext3, null);
                    }
                } else if (slcContext != null && (actionContext = slcContext.getActionContext()) != null) {
                    C324500Ch3 c324500Ch32 = C0CXH.LIZLLL;
                    String sliceId22 = slice.getSliceId();
                    c324500Ch32.getClass();
                    SlcCommonAction slcCommonActionLIZ22 = C324500Ch3.LIZ(sliceId22, null, mapLJFF);
                    ActionUIContext actionUIContext32 = new ActionUIContext(null, null, null, 4, null);
                    ActionExtensionKt.setSlcContext(actionUIContext32, slcContext);
                    actionContext.handleAction(slcCommonActionLIZ22, actionUIContext32, null);
                }
            }
        } else {
            ExecuteContext executeContext2 = (ExecuteContext) aLambdaS230S0300000_7.l1;
            if (executeContext2 != null) {
                ((C327790CmM) aLambdaS230S0300000_7.l2).getClass();
                executeContext2.getNext().invoke("failed", mapLJFF);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS230S0300000_7 aLambdaS230S0300000_7, Object obj) {
        String strLIZ;
        PendantContainer pendantContainer;
        GalleryVO galleryVO;
        C328690Cno global;
        AnchorV4State setState = (AnchorV4State) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        List<? extends ISlcAdapterItem> list = (List) aLambdaS230S0300000_7.l0;
        ((AnchorV4VM) aLambdaS230S0300000_7.l2).v2.LIZJ(list);
        PackParsedDTO parsedDTO = ((PackResponseDTO) aLambdaS230S0300000_7.l1).getParsedDTO();
        HeadMoreVideo moreVideo = null;
        if (parsedDTO != null && (global = parsedDTO.getGlobal()) != null) {
            strLIZ = global.LIZ();
        } else {
            strLIZ = null;
        }
        C329240Coh c329240Coh = PendantContainerVO.Companion;
        PackParsedDTO parsedDTO2 = ((PackResponseDTO) aLambdaS230S0300000_7.l1).getParsedDTO();
        if (parsedDTO2 != null) {
            pendantContainer = parsedDTO2.getPendantContainer();
        } else {
            pendantContainer = null;
        }
        c329240Coh.getClass();
        PendantContainerVO pendantContainerVOLIZJ = C329240Coh.LIZJ(pendantContainer);
        PackParsedDTO parsedDTO3 = ((PackResponseDTO) aLambdaS230S0300000_7.l1).getParsedDTO();
        if (parsedDTO3 != null) {
            galleryVO = parsedDTO3.getGalleryVO();
        } else {
            galleryVO = null;
        }
        PackParsedDTO parsedDTO4 = ((PackResponseDTO) aLambdaS230S0300000_7.l1).getParsedDTO();
        if (parsedDTO4 != null) {
            moreVideo = parsedDTO4.getMoreVideo();
        }
        return setState.copy(list, setState.templates, setState.detailHeadVO, setState.detailImageVOS, setState.unifiedTipsVOS, setState.guessUVOS, setState.showGuessULike, setState.bottomButtonVO, setState.topRightControlsVO, setState.halfStrandVO, setState.questionnaireEntrance, pendantContainerVOLIZJ, setState.showMoreEntrance, setState.smallVideoWindowVO, setState.shopFloatEntry, setState.playBackEntryVO, setState.headV2, setState.shopRecommends, setState.IFindSameGoods, setState.searchSuggest, setState.scrollNodes, setState.collapseInfo, setState.loadingMore, setState.hasMore, setState.lastPageState, setState.pendantsVOS, setState.leftPanGuideVO, setState.interactTime, setState.addCartGuide, setState.bottomTipsVisible, setState.globalAction, setState.pdpLynxDataAfterPack, setState.detailImageList, setState.supermarketCartBarData, setState.topNavVO, setState.bottomNavVO, setState.topBannerVO, setState.titleSingleLineData, galleryVO, strLIZ, setState.instantRevisionRecommendData, moreVideo, setState.containerLayout);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS230S0300000_7 aLambdaS230S0300000_7, Object obj) {
        Map<String, SlcElement> templates;
        List<ScrollNode> scrollNodes;
        Long lValueOf;
        JSONObject jSONObjectLIZLLL;
        TopBannerVO topBannerVO;
        QuestionnaireEntrance questionnaireEntrance;
        PendantContainer pendantContainer;
        PageMeta pageMeta;
        CommonMeta commonMeta;
        AnchorV4State setState = (AnchorV4State) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        C326790Ckk c326790Ckk = ((C327620Cm5) aLambdaS230S0300000_7.l0).LIZ;
        PackParsedDTO parsedDTO = ((PackResponseDTO) aLambdaS230S0300000_7.l1).getParsedDTO();
        AnchorV4HeadV2VO headerV2 = null;
        if (parsedDTO != null) {
            templates = parsedDTO.getTemplates();
        } else {
            templates = null;
        }
        PackParsedDTO parsedDTO2 = ((PackResponseDTO) aLambdaS230S0300000_7.l1).getParsedDTO();
        if (parsedDTO2 != null) {
            scrollNodes = parsedDTO2.getScrollNodes();
        } else {
            scrollNodes = null;
        }
        List<ISlcAdapterItem> list = ((C327620Cm5) aLambdaS230S0300000_7.l0).LIZIZ;
        C328220Cn3 c328220Cn3Pl1 = ((AnchorV4VM) aLambdaS230S0300000_7.l2).pl1();
        c328220Cn3Pl1.getClass();
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        c328220Cn3Pl1.LJIILIIL = list;
        C327620Cm5 c327620Cm5 = (C327620Cm5) aLambdaS230S0300000_7.l0;
        BottomButtonVO bottomButtonVO = c327620Cm5.LIZJ;
        TopRightControlsVO topRightControlsVO = c327620Cm5.LIZLLL;
        com.bytedance.android.shopping.anchorv4.voavhs.baseinfo.ActivityVO activityVOTl1 = ((AnchorV4VM) aLambdaS230S0300000_7.l2).Tl1(null);
        if (activityVOTl1 != null) {
            lValueOf = Long.valueOf(activityVOTl1.getAuctionStatus());
        } else {
            lValueOf = null;
        }
        C328710Cnq c328710Cnq = new C328710Cnq(lValueOf);
        C328650Cnk c328650CnkLIZ = C328720Cnr.LIZ((PackResponseDTO) aLambdaS230S0300000_7.l1);
        PackParsedDTO parsedDTO3 = ((PackResponseDTO) aLambdaS230S0300000_7.l1).getParsedDTO();
        if (parsedDTO3 != null && (pageMeta = parsedDTO3.getPageMeta()) != null && (commonMeta = pageMeta.getCommonMeta()) != null) {
            jSONObjectLIZLLL = C328180Cmz.LIZLLL(commonMeta);
        } else {
            jSONObjectLIZLLL = null;
        }
        C327620Cm5 c327620Cm52 = (C327620Cm5) aLambdaS230S0300000_7.l0;
        TopNavVO topNavVO = c327620Cm52.LJ;
        BottomNavVO bottomNavVO = c327620Cm52.LJFF;
        PackParsedDTO parsedDTO4 = ((PackResponseDTO) aLambdaS230S0300000_7.l1).getParsedDTO();
        if (parsedDTO4 != null) {
            topBannerVO = parsedDTO4.getTopBannerVO();
        } else {
            topBannerVO = null;
        }
        PackParsedDTO parsedDTO5 = ((PackResponseDTO) aLambdaS230S0300000_7.l1).getParsedDTO();
        if (parsedDTO5 != null) {
            questionnaireEntrance = parsedDTO5.getQuestionnaireEntrance();
        } else {
            questionnaireEntrance = null;
        }
        C326980Cl3 c326980Cl3LIZ = C328730Cns.LIZ(questionnaireEntrance);
        C329240Coh c329240Coh = PendantContainerVO.Companion;
        PackParsedDTO parsedDTO6 = ((PackResponseDTO) aLambdaS230S0300000_7.l1).getParsedDTO();
        if (parsedDTO6 != null) {
            pendantContainer = parsedDTO6.getPendantContainer();
        } else {
            pendantContainer = null;
        }
        c329240Coh.getClass();
        PendantContainerVO pendantContainerVOLIZJ = C329240Coh.LIZJ(pendantContainer);
        PackParsedDTO parsedDTO7 = ((PackResponseDTO) aLambdaS230S0300000_7.l1).getParsedDTO();
        if (parsedDTO7 != null) {
            headerV2 = parsedDTO7.getHeaderV2();
        }
        return setState.copy(list, templates, setState.detailHeadVO, setState.detailImageVOS, setState.unifiedTipsVOS, setState.guessUVOS, setState.showGuessULike, bottomButtonVO, topRightControlsVO, setState.halfStrandVO, c326980Cl3LIZ, pendantContainerVOLIZJ, setState.showMoreEntrance, setState.smallVideoWindowVO, setState.shopFloatEntry, setState.playBackEntryVO, headerV2, setState.shopRecommends, setState.IFindSameGoods, setState.searchSuggest, scrollNodes, c326790Ckk, setState.loadingMore, setState.hasMore, c328710Cnq, setState.pendantsVOS, setState.leftPanGuideVO, setState.interactTime, setState.addCartGuide, setState.bottomTipsVisible, c328650CnkLIZ, jSONObjectLIZLLL, setState.detailImageList, setState.supermarketCartBarData, topNavVO, bottomNavVO, topBannerVO, setState.titleSingleLineData, setState.galleryVO, setState.commentPreloadData, setState.instantRevisionRecommendData, setState.moreVideo, setState.containerLayout);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v79, types: [T, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v81, types: [T, java.lang.Object, java.lang.String] */
    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS230S0300000_7 aLambdaS230S0300000_7, Object obj) {
        C0DE8 c0de8LIZIZ;
        ProductCardViewModel productCardViewModel;
        AnchorV3Param anchorV3ParamLIZ;
        Promotion promotionLJFF;
        PromotionProductStruct promotionInfo;
        String eComEntranceForm;
        String promotionId;
        Integer promotionSource;
        String str;
        String string;
        String productId;
        ProductLeaderBoardEntryStruct leaderBoardEntry;
        Integer rank;
        String logExtra;
        JSONObject jSONObjectOrNull;
        JSONObject jSONObjectOrNull2;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ECRouterService.INSTANCE.openSchema(((LinearLayout) aLambdaS230S0300000_7.l1).getContext(), ((C0DDJ) aLambdaS230S0300000_7.l0).LIZ());
        Integer numLJ = ((C0DDJ) aLambdaS230S0300000_7.l0).LJ();
        int type = SellPointTagType.RANK_BOARD.getType();
        if (numLJ != null && numLJ.intValue() == type) {
            InflowFullProductTracker inflowFullProductTracker = InflowFullProductTracker.LIZ;
            Context context = ((LinearLayout) aLambdaS230S0300000_7.l1).getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C339620DCz c339620DCz = ((InflowFullSellingPointView) aLambdaS230S0300000_7.l2).e;
            inflowFullProductTracker.getClass();
            if (c339620DCz != null && (productCardViewModel = (c0de8LIZIZ = c339620DCz.LIZIZ()).LJIJI) != null && (anchorV3ParamLIZ = productCardViewModel.LIZ()) != null && (promotionLJFF = c0de8LIZIZ.LJFF()) != null && (promotionInfo = promotionLJFF.getPromotionInfo()) != null) {
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                String str2 = "";
                objectRef.element = "";
                String entranceInfo = anchorV3ParamLIZ.getEntranceInfo();
                if (entranceInfo != null && (jSONObjectOrNull2 = StringExtensionsKt.toJSONObjectOrNull(entranceInfo)) != null) {
                    String strOptString = jSONObjectOrNull2.optString("product_source_page", "");
                    T t2 = strOptString;
                    if (strOptString == null) {
                        t2 = "";
                    }
                    objectRef.element = t2;
                }
                Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                objectRef2.element = "";
                Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                objectRef3.element = "";
                PromotionProductExtraStruct extraInfo = promotionInfo.getExtraInfo();
                if (extraInfo != null && (logExtra = extraInfo.getLogExtra()) != null && (jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(logExtra)) != null) {
                    ?? OptString = jSONObjectOrNull.optString("inflow_list_type", "");
                    Intrinsics.checkNotNullExpressionValue(OptString, "optString(...)");
                    objectRef2.element = OptString;
                    ?? OptString2 = jSONObjectOrNull.optString("rank_id", "");
                    Intrinsics.checkNotNullExpressionValue(OptString2, "optString(...)");
                    objectRef3.element = OptString2;
                }
                if (!C0DCA.LJIJJ()) {
                    Single.fromCallable(new ACallableS0S0700000_7(c339620DCz, c0de8LIZIZ, anchorV3ParamLIZ, promotionInfo, objectRef, objectRef2, objectRef3, 0)).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(186), 62), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(187), 62));
                } else {
                    Activity activityFindActivity = ECUIExtensionsKt.findActivity(context);
                    if ((activityFindActivity instanceof LifecycleOwner) && activityFindActivity != null) {
                        C0DDL c0ddl = new C0DDL();
                        c0ddl.a = "product_flow_page";
                        if (c0de8LIZIZ.LJIJJLI) {
                            eComEntranceForm = "guess_you_like";
                        } else {
                            ECLogExtraData logExtraData = anchorV3ParamLIZ.getLogExtraData();
                            if (logExtraData == null || (eComEntranceForm = logExtraData.getEComEntranceForm()) == null) {
                                eComEntranceForm = "";
                            }
                        }
                        c0ddl.b = eComEntranceForm;
                        c0ddl.c = String.valueOf(c0de8LIZIZ.LJIL);
                        PromotionProductBaseStruct baseInfo = promotionInfo.getBaseInfo();
                        if (baseInfo == null || (promotionId = baseInfo.getPromotionId()) == null) {
                            promotionId = "";
                        }
                        c0ddl.d = promotionId;
                        PromotionProductBaseStruct baseInfo2 = promotionInfo.getBaseInfo();
                        if (baseInfo2 != null) {
                            promotionSource = baseInfo2.getPromotionSource();
                        } else {
                            promotionSource = null;
                        }
                        c0ddl.e = String.valueOf(promotionSource);
                        c0ddl.f = (String) objectRef.element;
                        if (!c0de8LIZIZ.LJIJJLI) {
                            str = "";
                        } else {
                            str = "guess_you_like_product";
                        }
                        c0ddl.g = str;
                        c0ddl.h = "product_card";
                        PromotionProductAuthorEntriesStruct entryInfo = promotionInfo.getEntryInfo();
                        if (entryInfo != null && (leaderBoardEntry = entryInfo.getLeaderBoardEntry()) != null && (rank = leaderBoardEntry.getRank()) != null) {
                            string = rank.toString();
                        } else {
                            string = null;
                        }
                        c0ddl.i = string;
                        c0ddl.j = (String) objectRef2.element;
                        c0ddl.k = (String) objectRef3.element;
                        PromotionProductBaseStruct baseInfo3 = promotionInfo.getBaseInfo();
                        if (baseInfo3 != null && (productId = baseInfo3.getProductId()) != null) {
                            str2 = productId;
                        }
                        c0ddl.l = str2;
                        c0ddl.appendParam("entrance_info", InflowFullProductTracker.LIZIZ(c339620DCz, InflowFullProductTracker.LIZLLL()));
                        c0ddl.appendParam(InflowFullProductTracker.LIZ(c339620DCz.LIZIZ()));
                        EventPostUtils.LIZ(c0ddl, InflowFullProductTracker.LIZIZ.get(activityFindActivity), false, null);
                    } else {
                        Single.fromCallable(new ACallableS0S0700000_7(c339620DCz, c0de8LIZIZ, anchorV3ParamLIZ, promotionInfo, objectRef, objectRef2, objectRef3, 1)).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(186), 62), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(187), 62));
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00eb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$34(kotlin.jvm.internal.ALambdaS230S0300000_7 r10, java.lang.Object r11) throws org.json.JSONException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 529
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS230S0300000_7.invoke$34(kotlin.jvm.internal.ALambdaS230S0300000_7, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS230S0300000_7(PdpPackRequestParam pdpPackRequestParam, PdpPackRequestParam pdpPackRequestParam2, Function3<? super Integer, ? super String, ? super Throwable, Unit> function3, AnchorV4Repository anchorV4Repository) {
        super(1);
        this.$t = anchorV4Repository;
        this.l1 = pdpPackRequestParam;
        this.l0 = pdpPackRequestParam2;
        this.l2 = function3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS230S0300000_7(PromotionProductStruct promotionProductStruct, PromotionProductStruct promotionProductStruct2, Function3<? super View, ? super String, ? super String, Unit> function3, C0DEY c0dey) {
        super(1);
        this.$t = c0dey;
        this.l1 = promotionProductStruct;
        this.l0 = promotionProductStruct2;
        this.l2 = function3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS230S0300000_7(Function1 function1, Function1<? super T, Boolean> function12, T t2, ListViewModel<T, P, S> listViewModel) {
        super(1);
        this.$t = listViewModel;
        this.l1 = function1;
        this.l0 = function12;
        this.l2 = t2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S0300000_7(Long l, Long l2, CommentProductCardView commentProductCardView, int i) {
        super(1);
        this.$t = i;
        this.l1 = l;
        this.l0 = l2;
        this.l2 = commentProductCardView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S0300000_7(PromotionProductStruct promotionProductStruct, Long l, DoubleFeedProductCardView doubleFeedProductCardView, int i) {
        super(1);
        this.$t = i;
        this.l1 = promotionProductStruct;
        this.l0 = l;
        this.l2 = doubleFeedProductCardView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S0300000_7(LinearLayout linearLayout, C0DDJ c0ddj, InflowFullSellingPointView inflowFullSellingPointView, int i) {
        super(1);
        this.$t = i;
        this.l1 = linearLayout;
        this.l0 = c0ddj;
        this.l2 = inflowFullSellingPointView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S0300000_7(C0DKQ c0dkq, C0DE8 c0de8, BaseMainProductView baseMainProductView, int i) {
        super(1);
        this.$t = i;
        this.l1 = c0dkq;
        this.l0 = c0de8;
        this.l2 = baseMainProductView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS230S0300000_7(Function0 function0, Function1 function1, Function1 function12, int i) {
        super(1);
        this.$t = i;
        this.l1 = function0;
        this.l0 = function1;
        this.l2 = function12;
    }
}
