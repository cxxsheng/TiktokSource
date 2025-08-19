package kotlin.jvm.internal;

import X.AbstractC1069060doj;
import X.AbstractC1846960y3P;
import X.AbstractC20650415kZ;
import X.AbstractC20719615vj;
import X.ActivityC20710815uJ;
import X.C022I;
import X.C05WL;
import X.C0DMV;
import X.C1002310c54;
import X.C1027390cjW;
import X.C1069070dok;
import X.C1076700e13;
import X.C1092190eQ2;
import X.C1093850eSi;
import X.C1098204Bd;
import X.C11HE;
import X.C1280360jJX;
import X.C1365210lWO;
import X.C15D6;
import X.C15N6;
import X.C15NA;
import X.C15NZ;
import X.C15RP;
import X.C15S3;
import X.C15S7;
import X.C15UM;
import X.C166C;
import X.C16DD;
import X.C16J5;
import X.C16JC;
import X.C16UI;
import X.C16UM;
import X.C16V5;
import X.C16V9;
import X.C16XU;
import X.C1748690vUu;
import X.C19404610p7;
import X.C20586515aG;
import X.C20586615aH;
import X.C20626915gm;
import X.C20627015gn;
import X.C20637415iT;
import X.C20650815kd;
import X.C20651015kf;
import X.C20651215kh;
import X.C20652215kr;
import X.C20656215lV;
import X.C20681315pY;
import X.C20685515qE;
import X.C20700715sg;
import X.C20705515tS;
import X.C20719515vi;
import X.C20719715vk;
import X.C20723415wL;
import X.C20727115ww;
import X.C20728915xE;
import X.C207521162i;
import X.C207526162n;
import X.C20820216Sn;
import X.C20820316So;
import X.C20835716Ym;
import X.C550160Lb9;
import X.C559630LqQ;
import X.C756090TeW;
import X.InterfaceC1094210eTI;
import X.InterfaceC20650615kb;
import X.InterfaceC20702915t2;
import X.InterfaceC20710615uH;
import X.InterfaceC20723815wP;
import X.InterfaceC2248808kl;
import X.InterfaceC2249108ko;
import Y.ADListenerS722S0100000_42;
import Y.ASListenerS14S0200000_42;
import android.app.Activity;
import android.app.Dialog;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.topview.GiftMVIGroupTopView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.topview.GiftMVIGroupView;
import com.bytedance.android.shopping.anchorv3.AnchorV3ParamKt;
import com.bytedance.android.shopping.anchorv3.comment.adapter.CommentAdapter;
import com.bytedance.android.shopping.anchorv3.comment.view.CommentFragment;
import com.bytedance.android.shopping.anchorv3.comment.widget.CommentTitleBarView;
import com.bytedance.android.shopping.anchorv3.commentv2.oldtitle.CommentTitleBarViewV2;
import com.bytedance.android.shopping.anchorv3.commentv2.view.CommentExpandableTextView;
import com.bytedance.android.shopping.commentgallery.view.CommentGalleryViewer;
import com.bytedance.android.shopping.commentgallery.view.newcommentgallery.NewCommentGalleryViewer;
import com.bytedance.android.shopping.commentv3.action.handler.tracker.EntranceType;
import com.bytedance.android.shopping.commentv3.action.handler.tracker.EventName;
import com.bytedance.android.shopping.commentv3.uitree.list.CommentListUI;
import com.bytedance.android.shopping.commentv3.view.CommentGalleryDialog;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.android.ug.UGPermissionsCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToastCenterLocation;
import com.bytedance.dux.toast.DuxToastContent;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.ies.ugc.aweme.plugin.v2.abs.ServiceLoadSuccessCallback;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.dito.data.DitoActionModel;
import com.bytedance.locallife.dito.data.DitoNode;
import com.bytedance.locallife.pdp.container.view.GoodsDetailNewLynxView;
import com.bytedance.locallife.poi.view.mall.filter.PoiMallFilterPanelView;
import com.bytedance.locallife.poi.view.mall.model.MallFilterStruct;
import com.bytedance.locallife.poi.view.mall.model.SelectorLevel;
import com.bytedance.locallife.poi.view.mall.model.SelectorType;
import com.bytedance.locallife.poi.view.mall.view.PoiMallFilterDitoView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.scene.Scene;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.bytedane.aweme.map.api.IMarker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.ad.log.AdAppendLogUtils;
import com.ss.android.ugc.aweme.app.DownloadMessageMonitorUtils;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.backflow.command.inviteenterpriseuser.InviteEnterpriseUserTextTokenShareDialog;
import com.ss.android.ugc.aweme.backflow.command.inviteenterpriseuser.InviteEnterpriseUserTextTokenShareDialog$mDelegate$2$1;
import com.ss.android.ugc.aweme.base.MainThreadExecutor;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.collect.component.DitoPoiCollectFilterView;
import com.ss.android.ugc.aweme.collect.component.DitoPoiCollectGroupBuyCard;
import com.ss.android.ugc.aweme.commerce.sdk.anchor.publish.extension.ECCommonPublishExtension;
import com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.AnchorV3GoodSharePackage;
import com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.goodsposter.GoodSharePosterTemplateView;
import com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.goodsposter.GoodsPosterHelper;
import com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.goodsposter.GoodsPosterPresenter;
import com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.goodsposter.GoodsPosterPresenter$initGoodsPoster$1$1$4;
import com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.jsbpanel.EcomActivityLynxQrCodeParams;
import com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.jsbpanel.EcomActivityPosterPresenter;
import com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.jsbpanel.EcomActivityPosterPresenter$initGoodsPoster$1$1$4;
import com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.jsbpanel.EcomActivityPosterTemplateView;
import com.ss.android.ugc.aweme.commerce.sdk.collection.CollectionGood;
import com.ss.android.ugc.aweme.commerce.sdk.share.qrcode.GoodShareLynxQrCodeParams;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorPublishStruct;
import com.ss.android.ugc.aweme.commercialize.log.IAdAppendLogService;
import com.ss.android.ugc.aweme.commercialize.star.StarAtlasPublishExtension;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.discover.hitrank.IHitRankService;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.model.BottomListItemType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.model.VideoMuteStruct;
import com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct;
import com.ss.android.ugc.aweme.feed.presenter.comment.FeedPoiCommentCardPresenter;
import com.ss.android.ugc.aweme.feed.screenshot_panel.framework.ScreenshotPanelContext;
import com.ss.android.ugc.aweme.feed.ui.comps.FamiliarCompUiTopBar;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.im.abtest.ImBigFontModeLockAndMemOpt;
import com.ss.android.ugc.aweme.im.search.groupowner.exp.viewholder.ImExpandableTextView;
import com.ss.android.ugc.aweme.im.service.experiment.OutsideShareRecomIMExperiment;
import com.ss.android.ugc.aweme.im.streak.core.ui.StreakLabelUI;
import com.ss.android.ugc.aweme.im.zoom.IMViewZoomProxyActivityWrapper;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.newdetail.component.feed.coi.AbsCoiFeedView;
import com.ss.android.ugc.aweme.pad_impl.device_connect.ble.BleScannerManager;
import com.ss.android.ugc.aweme.poi.anchor.goods.publish.EditGoodsAnchorExtension;
import com.ss.android.ugc.aweme.poi.anchor.poi.publish.PoiPublishExtension;
import com.ss.android.ugc.aweme.poi.anchor.poi.publish.PoiPublishExtension$mRecommendViewClickListener$1;
import com.ss.android.ugc.aweme.poi.coi.model.ADInfoData;
import com.ss.android.ugc.aweme.poi.coi.model.RelationPoiCommonItem;
import com.ss.android.ugc.aweme.poi.content.rank.ui.inner.PoiTradeDouRankListAdapter;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiSpuStruct;
import com.ss.android.ugc.aweme.poi.model.feed.PoiRankFeedResStruct;
import com.ss.android.ugc.aweme.poi.photodraweeview.PoiMultiPreviewDialog;
import com.ss.android.ugc.aweme.poi.photodraweeview.indicator.LifeServiceMultiCommentLynxIndicatorView;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.qrcode.data.QRStyleModel;
import com.ss.android.ugc.aweme.qrcode.model.QRCodeInfo;
import com.ss.android.ugc.aweme.qrcode.userqr.vm.QRSaveModule;
import com.ss.android.ugc.aweme.qrcode.userqr.vm.QRSaveModule$saveFile$1;
import com.ss.android.ugc.aweme.qrcode.userqr.vm.QrCodeStyleDisplayLooper;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.business.BusinessQRShareDialog;
import com.ss.android.ugc.aweme.search.vision.share.ShareItemAction;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.IABTestService;
import com.ss.android.ugc.aweme.services.external.ui.IStoryService;
import com.ss.android.ugc.aweme.services.publish.AnchorTransData;
import com.ss.android.ugc.aweme.services.publish.ExtensionMisc;
import com.ss.android.ugc.aweme.services.publish.IAVPublishExtension;
import com.ss.android.ugc.aweme.setting.model.ShareSettings;
import com.ss.android.ugc.aweme.share.AwemeACLStruct;
import com.ss.android.ugc.aweme.share.VideoOutWrapChannel;
import com.ss.android.ugc.aweme.share.config.QrCodeMessage;
import com.ss.android.ugc.aweme.share.config.QrCodeMessageV2;
import com.ss.android.ugc.aweme.share.config.QrShowInfo;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.share.improve.action.DownloadAction;
import com.ss.android.ugc.aweme.share.improve.ui.BottomSheetDownloadDialog;
import com.ss.android.ugc.aweme.share.improve.ui.ShareBottomListDialog;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.shortvideo.ui.AnchorPublishExtension;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.trade.goods.container.view.GoodsDetailBaseLynxView;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.virgo.strategy.base.BaseStrategyResultChangedListener;
import com.ss.android.ugc.awemepushapi.IPushPermissionGuideData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.ImageUrlStruct;
import com.ss.ugc.aweme.commerce.CommerceModel;
import com.ss.ugc.aweme.commerce.Mission;
import dmt.viewpager.DmtViewPager;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.ALambdaS35S0310000_42;
import kotlin.jvm.internal.ALambdaS515S0200000_42;
import kotlin.jvm.internal.ALambdaS65S0210000_42;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public class ALambdaS567S0200000_42 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS567S0200000_42(C1098204Bd c1098204Bd, IMarker iMarker, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1098204Bd;
        this.l1 = iMarker;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS567S0200000_42(C15D6 c15d6, IPushPermissionGuideData iPushPermissionGuideData, int i) {
        super(0);
        this.$t = i;
        this.l1 = c15d6;
        this.l0 = iPushPermissionGuideData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS567S0200000_42(C15NA c15na, C15N6 c15n6, int i) {
        super(0);
        this.$t = i;
        this.l0 = c15na;
        this.l1 = c15n6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS567S0200000_42(C20820216Sn c20820216Sn, IPoiLynxKitDelegate iPoiLynxKitDelegate, int i) {
        super(0);
        this.$t = i;
        this.l1 = c20820216Sn;
        this.l0 = iPoiLynxKitDelegate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS567S0200000_42(C20820316So c20820316So, com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate iPoiLynxKitDelegate, int i) {
        super(0);
        this.$t = i;
        this.l1 = c20820316So;
        this.l0 = iPoiLynxKitDelegate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS567S0200000_42(C16UM c16um, C16UI c16ui, int i) {
        super(0);
        this.$t = i;
        this.l0 = c16um;
        this.l1 = c16ui;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS567S0200000_42(C16V9 c16v9, C16V5 c16v5, int i) {
        super(0);
        this.$t = i;
        this.l0 = c16v9;
        this.l1 = c16v5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS567S0200000_42(BluetoothDevice bluetoothDevice, BleScannerManager bleScannerManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = bluetoothDevice;
        this.l1 = bleScannerManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS567S0200000_42(Context context, CommentTitleBarView commentTitleBarView, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = commentTitleBarView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS567S0200000_42(Context context, CommentTitleBarViewV2 commentTitleBarViewV2, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = commentTitleBarViewV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS567S0200000_42(Context context, PoiMallFilterDitoView poiMallFilterDitoView, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = poiMallFilterDitoView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS567S0200000_42(Context context, InviteEnterpriseUserTextTokenShareDialog inviteEnterpriseUserTextTokenShareDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = inviteEnterpriseUserTextTokenShareDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS567S0200000_42(Context context, DitoPoiCollectFilterView ditoPoiCollectFilterView, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = ditoPoiCollectFilterView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS567S0200000_42(Context context, AbsCoiFeedView absCoiFeedView, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = absCoiFeedView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS567S0200000_42(Context context, PoiTradeDouRankListAdapter poiTradeDouRankListAdapter, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = poiTradeDouRankListAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS567S0200000_42(Context context, com.ss.android.ugc.aweme.poi.mall.view.PoiMallFilterDitoView poiMallFilterDitoView, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = poiMallFilterDitoView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS567S0200000_42(View view, FamiliarCompUiTopBar familiarCompUiTopBar, int i) {
        super(0);
        this.$t = i;
        this.l0 = view;
        this.l1 = familiarCompUiTopBar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS567S0200000_42(ViewGroup viewGroup, DmtViewPager dmtViewPager, int i) {
        super(0);
        this.$t = i;
        this.l0 = viewGroup;
        this.l1 = dmtViewPager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS567S0200000_42(GiftMVIGroupTopView giftMVIGroupTopView, Context context, int i) {
        super(0);
        this.$t = i;
        this.l1 = giftMVIGroupTopView;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS567S0200000_42(CommentFragment commentFragment, CommentAdapter commentAdapter, int i) {
        super(0);
        this.$t = i;
        this.l1 = commentFragment;
        this.l0 = commentAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS567S0200000_42(CommentExpandableTextView commentExpandableTextView, CommentExpandableTextView commentExpandableTextView2, Ref.ObjectRef<SpannableStringBuilder> objectRef) {
        super(0);
        this.$t = objectRef;
        this.l1 = commentExpandableTextView;
        this.l0 = commentExpandableTextView2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS567S0200000_42(CommentGalleryDialog commentGalleryDialog, Context context, int i) {
        super(0);
        this.$t = i;
        this.l1 = commentGalleryDialog;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS567S0200000_42(GoodsDetailNewLynxView goodsDetailNewLynxView, View view, int i) {
        super(0);
        this.$t = i;
        this.l1 = goodsDetailNewLynxView;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS567S0200000_42(DitoPoiCollectGroupBuyCard ditoPoiCollectGroupBuyCard, C207526162n c207526162n, int i) {
        super(0);
        this.$t = i;
        this.l1 = ditoPoiCollectGroupBuyCard;
        this.l0 = c207526162n;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS567S0200000_42(ECCommonPublishExtension eCCommonPublishExtension, ExtensionMisc extensionMisc, int i) {
        super(0);
        this.$t = i;
        this.l1 = eCCommonPublishExtension;
        this.l0 = extensionMisc;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS567S0200000_42(CollectionGood collectionGood, C20626915gm c20626915gm, int i) {
        super(0);
        this.$t = i;
        this.l0 = collectionGood;
        this.l1 = c20626915gm;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS567S0200000_42(CollectionGood collectionGood, C20627015gn c20627015gn, int i) {
        super(0);
        this.$t = i;
        this.l0 = collectionGood;
        this.l1 = c20627015gn;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS567S0200000_42(StarAtlasPublishExtension starAtlasPublishExtension, IAVPublishExtension.Callback callback, int i) {
        super(0);
        this.$t = i;
        this.l1 = starAtlasPublishExtension;
        this.l0 = callback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS567S0200000_42(FeedPoiCommentCardPresenter feedPoiCommentCardPresenter, VideoItemParams videoItemParams, int i) {
        super(0);
        this.$t = i;
        this.l1 = feedPoiCommentCardPresenter;
        this.l0 = videoItemParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS567S0200000_42(ScreenshotPanelContext screenshotPanelContext, C20656215lV c20656215lV, int i) {
        super(0);
        this.$t = i;
        this.l0 = screenshotPanelContext;
        this.l1 = c20656215lV;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS567S0200000_42(StreakLabelUI streakLabelUI, C15NZ c15nz, int i) {
        super(0);
        this.$t = i;
        this.l1 = streakLabelUI;
        this.l0 = c15nz;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS567S0200000_42(IMViewZoomProxyActivityWrapper iMViewZoomProxyActivityWrapper, AbstractC1846960y3P abstractC1846960y3P, int i) {
        super(0);
        this.$t = i;
        this.l1 = iMViewZoomProxyActivityWrapper;
        this.l0 = abstractC1846960y3P;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS567S0200000_42(QModel qModel, GoodsPosterPresenter goodsPosterPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = qModel;
        this.l1 = goodsPosterPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS567S0200000_42(QModel qModel, EcomActivityPosterPresenter ecomActivityPosterPresenter, int i) {
        super(0);
        this.$t = i;
        this.l0 = qModel;
        this.l1 = ecomActivityPosterPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS567S0200000_42(EditGoodsAnchorExtension editGoodsAnchorExtension, ExtensionMisc extensionMisc, int i) {
        super(0);
        this.$t = i;
        this.l1 = editGoodsAnchorExtension;
        this.l0 = extensionMisc;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS567S0200000_42(PoiPublishExtension$mRecommendViewClickListener$1 poiPublishExtension$mRecommendViewClickListener$1, C16XU c16xu, int i) {
        super(0);
        this.$t = i;
        this.l1 = poiPublishExtension$mRecommendViewClickListener$1;
        this.l0 = c16xu;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS567S0200000_42(QRSaveModule qRSaveModule, Activity activity, int i) {
        super(0);
        this.$t = i;
        this.l1 = qRSaveModule;
        this.l0 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS567S0200000_42(BusinessQRShareDialog businessQRShareDialog, InterfaceC1094210eTI interfaceC1094210eTI, int i) {
        super(0);
        this.$t = i;
        this.l1 = businessQRShareDialog;
        this.l0 = interfaceC1094210eTI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS567S0200000_42(VideoOutWrapChannel videoOutWrapChannel, Context context, int i) {
        super(0);
        this.$t = i;
        this.l1 = videoOutWrapChannel;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS567S0200000_42(DownloadAction downloadAction, SharePackage sharePackage, int i) {
        super(0);
        this.$t = i;
        this.l1 = downloadAction;
        this.l0 = sharePackage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS567S0200000_42(AnchorPublishExtension anchorPublishExtension, AnchorPublishStruct anchorPublishStruct, int i) {
        super(0);
        this.$t = i;
        this.l1 = anchorPublishExtension;
        this.l0 = anchorPublishStruct;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS567S0200000_42(AnchorPublishExtension anchorPublishExtension, AnchorTransData anchorTransData, int i) {
        super(0);
        this.$t = i;
        this.l1 = anchorPublishExtension;
        this.l0 = anchorTransData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS567S0200000_42(AnchorPublishExtension anchorPublishExtension, ExtensionMisc extensionMisc, int i) {
        super(0);
        this.$t = i;
        this.l1 = anchorPublishExtension;
        this.l0 = extensionMisc;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS567S0200000_42(GoodsDetailBaseLynxView goodsDetailBaseLynxView, View view, int i) {
        super(0);
        this.$t = i;
        this.l1 = goodsDetailBaseLynxView;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS567S0200000_42(com.ss.android.ugc.aweme.trade.goods.container.view.GoodsDetailNewLynxView goodsDetailNewLynxView, View view, int i) {
        super(0);
        this.$t = i;
        this.l1 = goodsDetailNewLynxView;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS567S0200000_42(CommerceModel commerceModel, StarAtlasPublishExtension starAtlasPublishExtension, int i) {
        super(0);
        this.$t = i;
        this.l0 = commerceModel;
        this.l1 = starAtlasPublishExtension;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS567S0200000_42(Function1 function1, Function1<? super AbstractC20719615vj, Unit> function12, AbstractC20719615vj abstractC20719615vj) {
        super(0);
        this.$t = abstractC20719615vj;
        this.l0 = function1;
        this.l1 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS567S0200000_42(Ref.ObjectRef objectRef, Ref.ObjectRef<SpannableStringBuilder> objectRef2, ImExpandableTextView imExpandableTextView) {
        super(0);
        this.$t = imExpandableTextView;
        this.l0 = objectRef;
        this.l1 = objectRef2;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this);
            case 18:
                return invoke$18(this);
            case 19:
                return invoke$19(this);
            case 20:
                return invoke$20(this);
            case 21:
                return invoke$21(this);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this);
            case 24:
                return invoke$24(this);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this);
            case 26:
                return invoke$26(this);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this);
            case 28:
                return invoke$28(this);
            case 29:
                return invoke$29(this);
            case 30:
                return invoke$30(this);
            case 31:
                return invoke$31(this);
            case 32:
                return invoke$32(this);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this);
            case 40:
                return invoke$40(this);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this);
            case 48:
                return invoke$48(this);
            case 49:
                return invoke$49(this);
            case 50:
                return invoke$50(this);
            case 51:
                return invoke$51(this);
            case 52:
                return invoke$52(this);
            case 53:
                return invoke$53(this);
            case 54:
                return invoke$54(this);
            case 55:
                return invoke$55(this);
            case 56:
                return invoke$56(this);
            case 57:
                return invoke$57(this);
            case 58:
                return invoke$58(this);
            default:
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x03c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$52(kotlin.jvm.internal.ALambdaS567S0200000_42 r17) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 2161
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS567S0200000_42.invoke$52(kotlin.jvm.internal.ALambdaS567S0200000_42):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS567S0200000_42 aLambdaS567S0200000_42) {
        ((ECCommonPublishExtension) aLambdaS567S0200000_42.l1).LIZJ((ExtensionMisc) aLambdaS567S0200000_42.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS567S0200000_42 aLambdaS567S0200000_42) {
        ((IAVPublishExtension.Callback) aLambdaS567S0200000_42.l0).onPrepared();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS567S0200000_42 aLambdaS567S0200000_42) {
        ((FeedPoiCommentCardPresenter) aLambdaS567S0200000_42.l1).LJJJJLI((VideoItemParams) aLambdaS567S0200000_42.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS567S0200000_42 aLambdaS567S0200000_42) {
        ((C15NA) aLambdaS567S0200000_42.l0).LIZ((C15N6) aLambdaS567S0200000_42.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS567S0200000_42 aLambdaS567S0200000_42) {
        ((StreakLabelUI) aLambdaS567S0200000_42.l1).LJI((C15NZ) aLambdaS567S0200000_42.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS567S0200000_42 aLambdaS567S0200000_42) {
        ((StreakLabelUI) aLambdaS567S0200000_42.l1).LJIIIIZZ((C15NZ) aLambdaS567S0200000_42.l0, true, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS567S0200000_42 aLambdaS567S0200000_42) {
        ((StreakLabelUI) aLambdaS567S0200000_42.l1).LJIIIIZZ((C15NZ) aLambdaS567S0200000_42.l0, true, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS567S0200000_42 aLambdaS567S0200000_42) {
        ((PoiPublishExtension$mRecommendViewClickListener$1) aLambdaS567S0200000_42.l1).LIZJ((C16XU) aLambdaS567S0200000_42.l0, PoiPublishExtension.ClickSource.REPLACE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS567S0200000_42 aLambdaS567S0200000_42) {
        ((PoiMultiPreviewDialog) aLambdaS567S0200000_42.l1).removeIndicatorView((LifeServiceMultiCommentLynxIndicatorView) aLambdaS567S0200000_42.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS567S0200000_42 aLambdaS567S0200000_42) {
        ((PoiMultiPreviewDialog) aLambdaS567S0200000_42.l1).removeIndicatorView((LifeServiceMultiCommentLynxIndicatorView) aLambdaS567S0200000_42.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS567S0200000_42 aLambdaS567S0200000_42) {
        ((AnchorPublishExtension) aLambdaS567S0200000_42.l1).LJI((AnchorTransData) aLambdaS567S0200000_42.l0, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS567S0200000_42 aLambdaS567S0200000_42) {
        ((C20820316So) aLambdaS567S0200000_42.l1).LIZ(true, ((com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate) aLambdaS567S0200000_42.l0).getCubeContext());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS567S0200000_42 aLambdaS567S0200000_42) {
        final PoiMallFilterPanelView poiMallFilterPanelView = new PoiMallFilterPanelView((Context) aLambdaS567S0200000_42.l0);
        final PoiMallFilterDitoView poiMallFilterDitoView = (PoiMallFilterDitoView) aLambdaS567S0200000_42.l1;
        poiMallFilterPanelView.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: X.16Iv
            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                PoiMallFilterDitoView poiMallFilterDitoView2 = poiMallFilterDitoView;
                if (poiMallFilterDitoView2.D == poiMallFilterPanelView.LJIIIIZZ) {
                    poiMallFilterDitoView2.LJJJJL(SelectorType.NONE);
                }
            }
        });
        poiMallFilterPanelView.LJI = new InterfaceC2248808kl() { // from class: X.16Im
            @Override // X.InterfaceC2248808kl
            public final void LIZ(MallFilterStruct mallFilterStruct, MallFilterStruct mallFilterStruct2) {
                String optionText;
                String optionText2;
                String optionText3;
                String optionText4;
                String optionValue;
                DitoNode ditoNode;
                List<DitoActionModel> actions;
                String str;
                String optionText5;
                String optionText6;
                String optionValue2;
                String optionText7;
                String optionValue3;
                String optionText8;
                int i = C20794716Is.LIZ[poiMallFilterPanelView.LJIIIIZZ.ordinal()];
                String str2 = "";
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3 && mallFilterStruct != null && (optionText8 = mallFilterStruct.getOptionText()) != null) {
                            PoiMallFilterDitoView poiMallFilterDitoView2 = poiMallFilterDitoView;
                            DuxTextView duxTextView = poiMallFilterDitoView2.T;
                            if (duxTextView == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("tv_poi_mall_filter_sort");
                                duxTextView = null;
                            }
                            String string = duxTextView.getText().toString();
                            DuxTextView duxTextView2 = poiMallFilterDitoView2.T;
                            if (duxTextView2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("tv_poi_mall_filter_sort");
                                duxTextView2 = null;
                            }
                            duxTextView2.setText(optionText8);
                            SelectorType selectorType = SelectorType.SORT;
                            poiMallFilterDitoView2.LJJJLIIL(optionText8, selectorType, SelectorLevel.SECOND_TYPE);
                            C20794416Ip c20794416Ip = poiMallFilterDitoView2.G;
                            if (c20794416Ip != null) {
                                c20794416Ip.LIZLLL = new Pair<>(optionText8, mallFilterStruct.getOptionValue());
                            }
                            DuxTextView duxTextView3 = poiMallFilterDitoView2.T;
                            if (duxTextView3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("tv_poi_mall_filter_sort");
                                duxTextView3 = null;
                            }
                            poiMallFilterDitoView2.LJJJLL(duxTextView3, selectorType);
                            poiMallFilterDitoView2.LJJJJZI(poiMallFilterDitoView2.U, poiMallFilterDitoView2.G, string, optionText8);
                        }
                    } else {
                        DuxTextView duxTextView4 = poiMallFilterDitoView.S;
                        if (duxTextView4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tv_poi_mall_filter_category");
                            duxTextView4 = null;
                        }
                        String string2 = duxTextView4.getText().toString();
                        if (mallFilterStruct2 != null) {
                            String optionText9 = mallFilterStruct2.getOptionText();
                            if (optionText9 != null) {
                                PoiMallFilterDitoView poiMallFilterDitoView3 = poiMallFilterDitoView;
                                DuxTextView duxTextView5 = poiMallFilterDitoView3.S;
                                if (duxTextView5 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("tv_poi_mall_filter_category");
                                    duxTextView5 = null;
                                }
                                duxTextView5.setText(optionText9);
                                poiMallFilterDitoView3.LJJJLIIL(optionText9, SelectorType.CATEGORY, SelectorLevel.THIRD_TYPE);
                            }
                        } else if (mallFilterStruct != null) {
                            if (mallFilterStruct.getChildOptions() != null) {
                                String optionText10 = mallFilterStruct.getOptionText();
                                if (optionText10 != null) {
                                    poiMallFilterDitoView.LJJJLIIL(optionText10, SelectorType.CATEGORY, SelectorLevel.SECOND_TYPE);
                                    return;
                                }
                                return;
                            }
                            if (mallFilterStruct != null && (optionText5 = mallFilterStruct.getOptionText()) != null) {
                                PoiMallFilterDitoView poiMallFilterDitoView4 = poiMallFilterDitoView;
                                DuxTextView duxTextView6 = poiMallFilterDitoView4.S;
                                if (duxTextView6 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("tv_poi_mall_filter_category");
                                    duxTextView6 = null;
                                }
                                duxTextView6.setText(optionText5);
                                poiMallFilterDitoView4.LJJJLIIL(optionText5, SelectorType.CATEGORY, SelectorLevel.SECOND_TYPE);
                            }
                        }
                        C20794416Ip c20794416Ip2 = poiMallFilterDitoView.G;
                        if (c20794416Ip2 != null) {
                            if (mallFilterStruct != null) {
                                optionText7 = mallFilterStruct.getOptionText();
                                optionValue3 = mallFilterStruct.getOptionValue();
                            } else {
                                optionText7 = null;
                                optionValue3 = null;
                            }
                            c20794416Ip2.LIZIZ = new Pair<>(optionText7, optionValue3);
                        }
                        C20794416Ip c20794416Ip3 = poiMallFilterDitoView.G;
                        if (c20794416Ip3 != null) {
                            if (mallFilterStruct2 != null) {
                                optionText6 = mallFilterStruct2.getOptionText();
                                optionValue2 = mallFilterStruct2.getOptionValue();
                            } else {
                                optionText6 = null;
                                optionValue2 = null;
                            }
                            c20794416Ip3.LIZJ = new Pair<>(optionText6, optionValue2);
                        }
                        PoiMallFilterDitoView poiMallFilterDitoView5 = poiMallFilterDitoView;
                        DuxTextView duxTextView7 = poiMallFilterDitoView5.S;
                        if (duxTextView7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tv_poi_mall_filter_category");
                            duxTextView7 = null;
                        }
                        poiMallFilterDitoView5.LJJJLL(duxTextView7, SelectorType.CATEGORY);
                        PoiMallFilterDitoView poiMallFilterDitoView6 = poiMallFilterDitoView;
                        PoiBundle poiBundle = poiMallFilterDitoView6.U;
                        C20794416Ip c20794416Ip4 = poiMallFilterDitoView6.G;
                        DuxTextView duxTextView8 = poiMallFilterDitoView6.S;
                        if (duxTextView8 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tv_poi_mall_filter_category");
                            duxTextView8 = null;
                        }
                        poiMallFilterDitoView6.LJJJJZI(poiBundle, c20794416Ip4, string2, duxTextView8.getText().toString());
                    }
                } else {
                    DuxTextView duxTextView9 = poiMallFilterDitoView.K;
                    if (duxTextView9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tv_poi_mall_filter_floor");
                        duxTextView9 = null;
                    }
                    String string3 = duxTextView9.getText().toString();
                    DuxTextView duxTextView10 = poiMallFilterDitoView.K;
                    if (duxTextView10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tv_poi_mall_filter_floor");
                        duxTextView10 = null;
                    }
                    if (mallFilterStruct == null || (optionText = mallFilterStruct.getOptionText()) == null) {
                        optionText = "";
                    }
                    duxTextView10.setText(optionText);
                    C20794416Ip c20794416Ip5 = poiMallFilterDitoView.G;
                    if (c20794416Ip5 != null) {
                        if (mallFilterStruct != null) {
                            optionText4 = mallFilterStruct.getOptionText();
                            optionValue = mallFilterStruct.getOptionValue();
                        } else {
                            optionText4 = null;
                            optionValue = null;
                        }
                        c20794416Ip5.LIZ = new Pair<>(optionText4, optionValue);
                    }
                    PoiMallFilterDitoView poiMallFilterDitoView7 = poiMallFilterDitoView;
                    DuxTextView duxTextView11 = poiMallFilterDitoView7.K;
                    if (duxTextView11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tv_poi_mall_filter_floor");
                        duxTextView11 = null;
                    }
                    SelectorType selectorType2 = SelectorType.FLOOR;
                    poiMallFilterDitoView7.LJJJLL(duxTextView11, selectorType2);
                    PoiMallFilterDitoView poiMallFilterDitoView8 = poiMallFilterDitoView;
                    if (mallFilterStruct != null) {
                        optionText2 = mallFilterStruct.getOptionText();
                    } else {
                        optionText2 = null;
                    }
                    poiMallFilterDitoView8.LJJJLIIL(optionText2, selectorType2, SelectorLevel.SECOND_TYPE);
                    PoiMallFilterDitoView poiMallFilterDitoView9 = poiMallFilterDitoView;
                    PoiBundle poiBundle2 = poiMallFilterDitoView9.U;
                    C20794416Ip c20794416Ip6 = poiMallFilterDitoView9.G;
                    if (mallFilterStruct != null) {
                        optionText3 = mallFilterStruct.getOptionText();
                    } else {
                        optionText3 = null;
                    }
                    poiMallFilterDitoView9.LJJJJZI(poiBundle2, c20794416Ip6, string3, optionText3);
                }
                poiMallFilterDitoView.LJJJJL(SelectorType.NONE);
                poiMallFilterDitoView.getDataCenter().LJLIL().setValue(new C1911500zjV(poiMallFilterDitoView.getModel(), 0, true, 0.0f, 0, false, false, false, null, 506));
                PoiMallFilterDitoView poiMallFilterDitoView10 = poiMallFilterDitoView;
                C977070bQM model = poiMallFilterDitoView10.getModel();
                if (model != null && (ditoNode = model.LIZIZ.LIZ) != null && (actions = ditoNode.getActions("mall_feed_refresh")) != null) {
                    C20794416Ip c20794416Ip7 = poiMallFilterDitoView10.G;
                    if (c20794416Ip7 != null) {
                        DitoViewModel ditoViewModel = poiMallFilterDitoView10.getDitoViewModel();
                        Pair[] pairArr = new Pair[5];
                        String second = c20794416Ip7.LIZ.getSecond();
                        if (second == null) {
                            second = "";
                        }
                        pairArr[0] = TuplesKt.to("floor", second);
                        String second2 = c20794416Ip7.LIZIZ.getSecond();
                        if (second2 == null) {
                            second2 = "";
                        }
                        pairArr[1] = TuplesKt.to("type_code", second2);
                        String second3 = c20794416Ip7.LIZJ.getSecond();
                        if (second3 == null) {
                            second3 = "";
                        }
                        pairArr[2] = TuplesKt.to("backend_type_code", second3);
                        String second4 = c20794416Ip7.LIZLLL.getSecond();
                        if (second4 == null) {
                            second4 = "";
                        }
                        pairArr[3] = TuplesKt.to("sort_code", second4);
                        PoiBundle poiBundle3 = poiMallFilterDitoView10.U;
                        if (poiBundle3 != null && (str = poiBundle3.poiId) != null) {
                            str2 = str;
                        }
                        pairArr[4] = TuplesKt.to("poi_id", str2);
                        DitoViewModel.LIZIZ(ditoViewModel, actions, MapsKt__MapsKt.mutableMapOf(pairArr), null, null, null, 28);
                    }
                    poiMallFilterDitoView10.H = false;
                }
            }
        };
        return poiMallFilterPanelView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS567S0200000_42 aLambdaS567S0200000_42) {
        final C16J5 c16j5 = new C16J5((Context) aLambdaS567S0200000_42.l0);
        final DitoPoiCollectFilterView ditoPoiCollectFilterView = (DitoPoiCollectFilterView) aLambdaS567S0200000_42.l1;
        c16j5.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: X.16J9
            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                DitoPoiCollectFilterView ditoPoiCollectFilterView2 = ditoPoiCollectFilterView;
                if (ditoPoiCollectFilterView2.G == c16j5.LJII) {
                    ditoPoiCollectFilterView2.LJJJLIIL(0);
                }
            }
        });
        c16j5.LJFF = new C16JC() { // from class: X.16J1
            /* JADX WARN: Removed duplicated region for block: B:79:0x0138  */
            @Override // X.C16JC
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZIZ(X.C16J4 r12, X.C16J4 r13) throws java.lang.NumberFormatException {
                /*
                    Method dump skipped, instructions count: 363
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C16J1.LIZIZ(X.16J4, X.16J4):void");
            }

            @Override // X.C16JC
            public final boolean LIZ(int i, View target, C16J4 c16j4, C16J4 c16j42) {
                Integer numLIZ;
                Integer numLIZ2;
                Intrinsics.checkNotNullParameter(target, "target");
                if (i != 0 ? !(c16j42 == null || (numLIZ = c16j42.LIZ()) == null || numLIZ.intValue() != 1) : !(c16j4 == null || (numLIZ2 = c16j4.LIZ()) == null || numLIZ2.intValue() != 1)) {
                    if (!SimpleLocationHelper.Companion.isLocationEnabled()) {
                        ditoPoiCollectFilterView.LJJLIIIJ();
                        DitoPoiCollectFilterView ditoPoiCollectFilterView2 = ditoPoiCollectFilterView;
                        ditoPoiCollectFilterView2.M = true;
                        ditoPoiCollectFilterView2.f8944J = i;
                        ditoPoiCollectFilterView2.K = target;
                        if (i != 0) {
                            c16j4 = c16j42;
                        }
                        ditoPoiCollectFilterView2.L = c16j4;
                        ditoPoiCollectFilterView2.LJJLIIIIJ();
                        return true;
                    }
                }
                return false;
            }
        };
        return c16j5;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS567S0200000_42 aLambdaS567S0200000_42) {
        int currentItem;
        ViewGroup viewGroup = (ViewGroup) aLambdaS567S0200000_42.l0;
        DmtViewPager dmtViewPager = (DmtViewPager) aLambdaS567S0200000_42.l1;
        if (dmtViewPager != null) {
            currentItem = dmtViewPager.getCurrentItem();
        } else {
            currentItem = 0;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, currentItem);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof C1365210lWO) {
            return (C1365210lWO) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS567S0200000_42 aLambdaS567S0200000_42) {
        C20637415iT c20637415iT = C20637415iT.LIZ;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS567S0200000_42.l0, R.id.h_7);
        FragmentActivity fragmentActivityLJJLIIJ = ((FamiliarCompUiTopBar) aLambdaS567S0200000_42.l1).LJJLIIJ();
        c20637415iT.getClass();
        C20637415iT.LIZ(fragmentActivityLJJLIIJ, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS567S0200000_42 aLambdaS567S0200000_42) {
        ((CommentTitleBarView) aLambdaS567S0200000_42.l1).f.setBackgroundColor(ResourceHelper.Companion.getColor((Context) aLambdaS567S0200000_42.l0, R.color.__res_0x7f06073c));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS567S0200000_42 aLambdaS567S0200000_42) {
        if (!ImBigFontModeLockAndMemOpt.LIZ()) {
            C559630LqQ.LJFF("对照组不应该new这个activity", false, false, false, 14);
        }
        return new ActivityC20710815uJ(((IMViewZoomProxyActivityWrapper) aLambdaS567S0200000_42.l1).a, (AbstractC1846960y3P) aLambdaS567S0200000_42.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS567S0200000_42 aLambdaS567S0200000_42) {
        Activity mainActivity = ActivityStack.getMainActivity();
        if (mainActivity != null) {
            return ((BluetoothDevice) aLambdaS567S0200000_42.l0).connectGatt(mainActivity, false, ((BleScannerManager) aLambdaS567S0200000_42.l1).LJI, 2);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS567S0200000_42 aLambdaS567S0200000_42) {
        ((CommentTitleBarViewV2) aLambdaS567S0200000_42.l1).e.setBackgroundColor(ResourceHelper.Companion.getColor((Context) aLambdaS567S0200000_42.l0, R.color.__res_0x7f06073c));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS567S0200000_42 aLambdaS567S0200000_42) {
        final com.ss.android.ugc.aweme.poi.mall.filter.PoiMallFilterPanelView poiMallFilterPanelView = new com.ss.android.ugc.aweme.poi.mall.filter.PoiMallFilterPanelView((Context) aLambdaS567S0200000_42.l0);
        final com.ss.android.ugc.aweme.poi.mall.view.PoiMallFilterDitoView poiMallFilterDitoView = (com.ss.android.ugc.aweme.poi.mall.view.PoiMallFilterDitoView) aLambdaS567S0200000_42.l1;
        poiMallFilterPanelView.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: X.16Iw
            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                com.ss.android.ugc.aweme.poi.mall.view.PoiMallFilterDitoView poiMallFilterDitoView2 = poiMallFilterDitoView;
                if (poiMallFilterDitoView2.E == poiMallFilterPanelView.LJIIIIZZ) {
                    poiMallFilterDitoView2.LJJJZ(com.ss.android.ugc.aweme.poi.mall.model.SelectorType.NONE);
                }
            }
        });
        poiMallFilterPanelView.LJI = new InterfaceC2249108ko() { // from class: X.16In
            @Override // X.InterfaceC2249108ko
            public final void LIZ(com.ss.android.ugc.aweme.poi.mall.model.MallFilterStruct mallFilterStruct, com.ss.android.ugc.aweme.poi.mall.model.MallFilterStruct mallFilterStruct2) {
                String optionText;
                String optionText2;
                String optionText3;
                String optionText4;
                String optionValue;
                com.bytedance.ies.ugc.aweme.dito.data.DitoNode ditoNode;
                List<com.bytedance.ies.ugc.aweme.dito.data.DitoActionModel> actions;
                String str;
                String optionText5;
                String optionText6;
                String optionValue2;
                String optionText7;
                String optionValue3;
                String optionText8;
                int i = C20794916Iu.LIZ[poiMallFilterPanelView.LJIIIIZZ.ordinal()];
                String str2 = "";
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3 && mallFilterStruct != null && (optionText8 = mallFilterStruct.getOptionText()) != null) {
                            com.ss.android.ugc.aweme.poi.mall.view.PoiMallFilterDitoView poiMallFilterDitoView2 = poiMallFilterDitoView;
                            String string = ((DmtTextView) poiMallFilterDitoView2.LJJJJZI(R.id._2yu_res_0x7f0abbf3)).getText().toString();
                            ((TextView) poiMallFilterDitoView2.LJJJJZI(R.id._2yu_res_0x7f0abbf3)).setText(optionText8);
                            com.ss.android.ugc.aweme.poi.mall.model.SelectorType selectorType = com.ss.android.ugc.aweme.poi.mall.model.SelectorType.SORT;
                            poiMallFilterDitoView2.LJJLIIIJILLIZJL(optionText8, selectorType, com.ss.android.ugc.aweme.poi.mall.model.SelectorLevel.SECOND_TYPE);
                            C20794516Iq c20794516Iq = poiMallFilterDitoView2.H;
                            if (c20794516Iq != null) {
                                c20794516Iq.LIZLLL = new Pair<>(optionText8, mallFilterStruct.getOptionValue());
                            }
                            poiMallFilterDitoView2.LJJLIIIJJI((DmtTextView) poiMallFilterDitoView2.LJJJJZI(R.id._2yu_res_0x7f0abbf3), selectorType);
                            poiMallFilterDitoView2.LJJLIIIJ(poiMallFilterDitoView2.L, poiMallFilterDitoView2.H, string, optionText8);
                        }
                    } else {
                        String string2 = ((DmtTextView) poiMallFilterDitoView.LJJJJZI(R.id._2ys_res_0x7f0abbf1)).getText().toString();
                        if (mallFilterStruct2 != null) {
                            String optionText9 = mallFilterStruct2.getOptionText();
                            if (optionText9 != null) {
                                com.ss.android.ugc.aweme.poi.mall.view.PoiMallFilterDitoView poiMallFilterDitoView3 = poiMallFilterDitoView;
                                ((TextView) poiMallFilterDitoView3.LJJJJZI(R.id._2ys_res_0x7f0abbf1)).setText(optionText9);
                                poiMallFilterDitoView3.LJJLIIIJILLIZJL(optionText9, com.ss.android.ugc.aweme.poi.mall.model.SelectorType.CATEGORY, com.ss.android.ugc.aweme.poi.mall.model.SelectorLevel.THIRD_TYPE);
                            }
                        } else if (mallFilterStruct != null) {
                            if (mallFilterStruct.getChildOptions() != null) {
                                String optionText10 = mallFilterStruct.getOptionText();
                                if (optionText10 != null) {
                                    poiMallFilterDitoView.LJJLIIIJILLIZJL(optionText10, com.ss.android.ugc.aweme.poi.mall.model.SelectorType.CATEGORY, com.ss.android.ugc.aweme.poi.mall.model.SelectorLevel.SECOND_TYPE);
                                    return;
                                }
                                return;
                            }
                            if (mallFilterStruct != null && (optionText5 = mallFilterStruct.getOptionText()) != null) {
                                com.ss.android.ugc.aweme.poi.mall.view.PoiMallFilterDitoView poiMallFilterDitoView4 = poiMallFilterDitoView;
                                ((TextView) poiMallFilterDitoView4.LJJJJZI(R.id._2ys_res_0x7f0abbf1)).setText(optionText5);
                                poiMallFilterDitoView4.LJJLIIIJILLIZJL(optionText5, com.ss.android.ugc.aweme.poi.mall.model.SelectorType.CATEGORY, com.ss.android.ugc.aweme.poi.mall.model.SelectorLevel.SECOND_TYPE);
                            }
                        }
                        C20794516Iq c20794516Iq2 = poiMallFilterDitoView.H;
                        if (c20794516Iq2 != null) {
                            if (mallFilterStruct != null) {
                                optionText7 = mallFilterStruct.getOptionText();
                                optionValue3 = mallFilterStruct.getOptionValue();
                            } else {
                                optionText7 = null;
                                optionValue3 = null;
                            }
                            c20794516Iq2.LIZIZ = new Pair<>(optionText7, optionValue3);
                        }
                        C20794516Iq c20794516Iq3 = poiMallFilterDitoView.H;
                        if (c20794516Iq3 != null) {
                            if (mallFilterStruct2 != null) {
                                optionText6 = mallFilterStruct2.getOptionText();
                                optionValue2 = mallFilterStruct2.getOptionValue();
                            } else {
                                optionText6 = null;
                                optionValue2 = null;
                            }
                            c20794516Iq3.LIZJ = new Pair<>(optionText6, optionValue2);
                        }
                        com.ss.android.ugc.aweme.poi.mall.view.PoiMallFilterDitoView poiMallFilterDitoView5 = poiMallFilterDitoView;
                        poiMallFilterDitoView5.LJJLIIIJJI((DmtTextView) poiMallFilterDitoView5.LJJJJZI(R.id._2ys_res_0x7f0abbf1), com.ss.android.ugc.aweme.poi.mall.model.SelectorType.CATEGORY);
                        com.ss.android.ugc.aweme.poi.mall.view.PoiMallFilterDitoView poiMallFilterDitoView6 = poiMallFilterDitoView;
                        poiMallFilterDitoView6.LJJLIIIJ(poiMallFilterDitoView6.L, poiMallFilterDitoView6.H, string2, ((DmtTextView) poiMallFilterDitoView6.LJJJJZI(R.id._2ys_res_0x7f0abbf1)).getText().toString());
                    }
                } else {
                    String string3 = ((DmtTextView) poiMallFilterDitoView.LJJJJZI(R.id._2yt_res_0x7f0abbf2)).getText().toString();
                    TextView textView = (TextView) poiMallFilterDitoView.LJJJJZI(R.id._2yt_res_0x7f0abbf2);
                    if (mallFilterStruct == null || (optionText = mallFilterStruct.getOptionText()) == null) {
                        optionText = "";
                    }
                    textView.setText(optionText);
                    C20794516Iq c20794516Iq4 = poiMallFilterDitoView.H;
                    if (c20794516Iq4 != null) {
                        if (mallFilterStruct != null) {
                            optionText4 = mallFilterStruct.getOptionText();
                            optionValue = mallFilterStruct.getOptionValue();
                        } else {
                            optionText4 = null;
                            optionValue = null;
                        }
                        c20794516Iq4.LIZ = new Pair<>(optionText4, optionValue);
                    }
                    com.ss.android.ugc.aweme.poi.mall.view.PoiMallFilterDitoView poiMallFilterDitoView7 = poiMallFilterDitoView;
                    DmtTextView dmtTextView = (DmtTextView) poiMallFilterDitoView7.LJJJJZI(R.id._2yt_res_0x7f0abbf2);
                    com.ss.android.ugc.aweme.poi.mall.model.SelectorType selectorType2 = com.ss.android.ugc.aweme.poi.mall.model.SelectorType.FLOOR;
                    poiMallFilterDitoView7.LJJLIIIJJI(dmtTextView, selectorType2);
                    com.ss.android.ugc.aweme.poi.mall.view.PoiMallFilterDitoView poiMallFilterDitoView8 = poiMallFilterDitoView;
                    if (mallFilterStruct != null) {
                        optionText2 = mallFilterStruct.getOptionText();
                    } else {
                        optionText2 = null;
                    }
                    poiMallFilterDitoView8.LJJLIIIJILLIZJL(optionText2, selectorType2, com.ss.android.ugc.aweme.poi.mall.model.SelectorLevel.SECOND_TYPE);
                    com.ss.android.ugc.aweme.poi.mall.view.PoiMallFilterDitoView poiMallFilterDitoView9 = poiMallFilterDitoView;
                    PoiBundle poiBundle = poiMallFilterDitoView9.L;
                    C20794516Iq c20794516Iq5 = poiMallFilterDitoView9.H;
                    if (mallFilterStruct != null) {
                        optionText3 = mallFilterStruct.getOptionText();
                    } else {
                        optionText3 = null;
                    }
                    poiMallFilterDitoView9.LJJLIIIJ(poiBundle, c20794516Iq5, string3, optionText3);
                }
                poiMallFilterDitoView.LJJJZ(com.ss.android.ugc.aweme.poi.mall.model.SelectorType.NONE);
                poiMallFilterDitoView.getDataCenter().LJLIIL().setValue(new C1911490zjU(poiMallFilterDitoView.getModel(), 0, true, 0.0f, 0, false, false, false, null, 506));
                com.ss.android.ugc.aweme.poi.mall.view.PoiMallFilterDitoView poiMallFilterDitoView10 = poiMallFilterDitoView;
                C977090bQO model = poiMallFilterDitoView10.getModel();
                if (model != null && (ditoNode = model.LIZIZ.LIZ) != null && (actions = ditoNode.getActions("mall_feed_refresh")) != null) {
                    C20794516Iq c20794516Iq6 = poiMallFilterDitoView10.H;
                    if (c20794516Iq6 != null) {
                        com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel ditoViewModel = poiMallFilterDitoView10.getDitoViewModel();
                        Pair[] pairArr = new Pair[5];
                        String second = c20794516Iq6.LIZ.getSecond();
                        if (second == null) {
                            second = "";
                        }
                        pairArr[0] = TuplesKt.to("floor", second);
                        String second2 = c20794516Iq6.LIZIZ.getSecond();
                        if (second2 == null) {
                            second2 = "";
                        }
                        pairArr[1] = TuplesKt.to("type_code", second2);
                        String second3 = c20794516Iq6.LIZJ.getSecond();
                        if (second3 == null) {
                            second3 = "";
                        }
                        pairArr[2] = TuplesKt.to("backend_type_code", second3);
                        String second4 = c20794516Iq6.LIZLLL.getSecond();
                        if (second4 == null) {
                            second4 = "";
                        }
                        pairArr[3] = TuplesKt.to("sort_code", second4);
                        PoiBundle poiBundle2 = poiMallFilterDitoView10.L;
                        if (poiBundle2 != null && (str = poiBundle2.poiId) != null) {
                            str2 = str;
                        }
                        pairArr[4] = TuplesKt.to("poi_id", str2);
                        com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel.LIZJ(ditoViewModel, actions, MapsKt__MapsKt.mutableMapOf(pairArr), null, null, null, 28);
                    }
                    poiMallFilterDitoView10.I = false;
                }
            }
        };
        return poiMallFilterPanelView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS567S0200000_42 aLambdaS567S0200000_42) {
        BusinessQRShareDialog businessQRShareDialog = (BusinessQRShareDialog) aLambdaS567S0200000_42.l1;
        if (businessQRShareDialog.mQrCodeImgLoadSuccess) {
            businessQRShareDialog.saveShareImg((InterfaceC1094210eTI) aLambdaS567S0200000_42.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS567S0200000_42 aLambdaS567S0200000_42) {
        return new ShareItemAction(((ScreenshotPanelContext) aLambdaS567S0200000_42.l0).getOutsideQrCodeModel(), ((C20656215lV) aLambdaS567S0200000_42.l1).LJIIIIZZ, AFLambdaS365S0000000_12.get$arr$(669));
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS567S0200000_42 aLambdaS567S0200000_42) {
        ((C20820216Sn) aLambdaS567S0200000_42.l1).LIZ(true, ((IPoiLynxKitDelegate) aLambdaS567S0200000_42.l0).getCubeContext());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS567S0200000_42 aLambdaS567S0200000_42) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((GiftMVIGroupTopView) aLambdaS567S0200000_42.l1).LJIIZILJ(), R.id.jz__res_0x7f0a43ec);
        Context context = (Context) aLambdaS567S0200000_42.l0;
        GiftMVIGroupTopView giftMVIGroupTopView = (GiftMVIGroupTopView) aLambdaS567S0200000_42.l1;
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        recyclerView.setLayoutManager(new C20586515aG(context));
        recyclerView.addOnScrollListener(new ASListenerS14S0200000_42(giftMVIGroupTopView, recyclerView, 0));
        return recyclerView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS567S0200000_42 aLambdaS567S0200000_42) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((GiftMVIGroupView) aLambdaS567S0200000_42.l1).LJIIZILJ(), R.id.jz__res_0x7f0a43ec);
        Context context = (Context) aLambdaS567S0200000_42.l0;
        GiftMVIGroupView giftMVIGroupView = (GiftMVIGroupView) aLambdaS567S0200000_42.l1;
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        recyclerView.setLayoutManager(new C20586615aH(context));
        recyclerView.addOnScrollListener(new ASListenerS14S0200000_42(giftMVIGroupView, recyclerView, 1));
        return recyclerView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS567S0200000_42 aLambdaS567S0200000_42) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(((C16UM) aLambdaS567S0200000_42.l0).getViewTag());
        sb.append("] changeVisibleDuration:");
        sb.append(SystemClock.elapsedRealtime() - ((C16UI) aLambdaS567S0200000_42.l1).LIZIZ);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS567S0200000_42 aLambdaS567S0200000_42) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(((com.bytedance.locallife.pdp.container.view.GoodsDetailBaseLynxView) aLambdaS567S0200000_42.l1).getViewTag());
        sb.append("]isSizeInvalid:width:");
        sb.append(((View) aLambdaS567S0200000_42.l0).getWidth());
        sb.append(",height:");
        sb.append(((View) aLambdaS567S0200000_42.l0).getHeight());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS567S0200000_42 aLambdaS567S0200000_42) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(((GoodsDetailNewLynxView) aLambdaS567S0200000_42.l1).getViewTag());
        sb.append("]isSizeInvalid:width:");
        sb.append(((View) aLambdaS567S0200000_42.l0).getWidth());
        sb.append(",height:");
        sb.append(((View) aLambdaS567S0200000_42.l0).getHeight());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS567S0200000_42 aLambdaS567S0200000_42) {
        Context context = (Context) aLambdaS567S0200000_42.l0;
        InviteEnterpriseUserTextTokenShareDialog inviteEnterpriseUserTextTokenShareDialog = (InviteEnterpriseUserTextTokenShareDialog) aLambdaS567S0200000_42.l1;
        View view = inviteEnterpriseUserTextTokenShareDialog.mRootView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view = null;
        }
        return new C20681315pY(context, inviteEnterpriseUserTextTokenShareDialog, view, new InviteEnterpriseUserTextTokenShareDialog$mDelegate$2$1((InviteEnterpriseUserTextTokenShareDialog) aLambdaS567S0200000_42.l1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS567S0200000_42 aLambdaS567S0200000_42) {
        Mission mission = ((CommerceModel) aLambdaS567S0200000_42.l0).getMission();
        if (mission != null && !mission.getMissionEditable()) {
            Mission mission2 = ((CommerceModel) aLambdaS567S0200000_42.l0).getMission();
            if (mission2 != null) {
                mission2.setMissionEditable(true);
            }
            ((StarAtlasPublishExtension) aLambdaS567S0200000_42.l1).LIZLLL();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS567S0200000_42 aLambdaS567S0200000_42) {
        Integer numValueOf;
        EditGoodsAnchorExtension editGoodsAnchorExtension = (EditGoodsAnchorExtension) aLambdaS567S0200000_42.l1;
        if (!editGoodsAnchorExtension.d) {
            editGoodsAnchorExtension.LIZJ((ExtensionMisc) aLambdaS567S0200000_42.l0);
            EditGoodsAnchorExtension editGoodsAnchorExtension2 = (EditGoodsAnchorExtension) aLambdaS567S0200000_42.l1;
            AnchorPublishStruct anchorPublishStruct = editGoodsAnchorExtension2.b;
            if (anchorPublishStruct != null) {
                numValueOf = Integer.valueOf(anchorPublishStruct.getType());
            } else {
                numValueOf = null;
            }
            editGoodsAnchorExtension2.mobDelete(numValueOf);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS567S0200000_42 aLambdaS567S0200000_42) {
        String rankUrlBottom;
        PoiRankFeedResStruct poiRankFeedResStruct;
        Context context = (Context) aLambdaS567S0200000_42.l0;
        C16DD c16dd = ((PoiTradeDouRankListAdapter) aLambdaS567S0200000_42.l1).K;
        if (c16dd != null && (poiRankFeedResStruct = c16dd.LJ) != null) {
            rankUrlBottom = poiRankFeedResStruct.getRankUrlBottom();
        } else {
            rankUrlBottom = null;
        }
        SmartRouter.buildRoute(context, rankUrlBottom).open();
        C1002310c54.LIZJ("inner_store_detail_leaderboard_click", ((PoiTradeDouRankListAdapter) aLambdaS567S0200000_42.l1).LLLLZIL());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS567S0200000_42 aLambdaS567S0200000_42) {
        ViewGroup viewGroup;
        ViewParent parent = ((C1098204Bd) aLambdaS567S0200000_42.l0).getParent();
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, (C1098204Bd) aLambdaS567S0200000_42.l0);
        }
        IMarker iMarker = (IMarker) aLambdaS567S0200000_42.l1;
        if (iMarker != null) {
            iMarker.updateMarkerIcon((C1098204Bd) aLambdaS567S0200000_42.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS567S0200000_42 aLambdaS567S0200000_42) {
        InterfaceC20710615uH interfaceC20710615uH = ((DownloadAction) aLambdaS567S0200000_42.l1).l;
        if (interfaceC20710615uH != null) {
            interfaceC20710615uH.onDownloadStart();
        }
        MainThreadExecutor mainThreadExecutor = MainThreadExecutor.INSTANCE;
        final DownloadAction downloadAction = (DownloadAction) aLambdaS567S0200000_42.l1;
        final SharePackage sharePackage = (SharePackage) aLambdaS567S0200000_42.l0;
        mainThreadExecutor.LIZ(500L, new Runnable() { // from class: X.15wK
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException, Resources.NotFoundException {
                VideoMuteStruct videoMuteStatus;
                IABTestService iABTestServiceAbTestService;
                String str;
                C1ISK c1isk;
                InterfaceC1658650t9g interfaceC1658650t9gLJIILIIL;
                String string;
                C20728915xE c20728915xE;
                InterfaceC1658650t9g interfaceC1658650t9gLJIILIIL2;
                final DownloadAction downloadAction2 = downloadAction;
                final SharePackage sharePackage2 = sharePackage;
                downloadAction2.getClass();
                C20726415wp c20726415wp = C20726415wp.LIZIZ;
                ToolsLogUtil.i(c20726415wp, "realDownload");
                C20722815wF.LIZIZ.LIZIZ(downloadAction2.b, downloadAction2.c);
                IHitRankService.LIZ.getClass();
                C194868115r.LIZ();
                C421970GZs.LIZ.LIZ(3, downloadAction2.b);
                final boolean z = false;
                if (C1086910eHW.LIZIZ(downloadAction2.b)) {
                    Aweme aweme = downloadAction2.b;
                    Activity activity = downloadAction2.a;
                    ToolsLogUtil.i(c20726415wp, "downloadImage");
                    if (!C21629519e6.LJJJJLL(aweme) && PrivacyPermissionService.LIZIZ.LIZ(aweme)) {
                        AwemeACLStruct.ACLCommonStruct aCLCommonStructLIZ = AwemeACLStruct.LIZ();
                        String string2 = activity.getResources().getString(R.string.__res_0x7f11b6e2);
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        aCLCommonStructLIZ.setToastMsg(string2);
                        C1086980eHd.LIZIZ(aweme, downloadAction2.c);
                        Activity validTopActivity = ActivityStack.getValidTopActivity();
                        if (validTopActivity != null) {
                            DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                            String string3 = downloadAction2.a.getString(R.string.__res_0x7f11b6e2);
                            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                            duxToastV2.LJFF(validTopActivity, new DuxToastContent.DuxToastTextContent(string3), null, new DuxToastCenterLocation(0, 0), 3000, true, false, false);
                            return;
                        }
                        return;
                    }
                    if (downloadAction2.j == null) {
                        downloadAction2.j = new C20724315wU(activity);
                    }
                    C20724315wU c20724315wU = downloadAction2.j;
                    if (c20724315wU != null) {
                        c20724315wU.LIZLLL(aweme, false);
                    }
                    C1086980eHd.LIZIZ(aweme, downloadAction2.c);
                    return;
                }
                String str2 = "";
                if (downloadAction2.b.getAwemeType() == 68 || ((interfaceC1658650t9gLJIILIIL = (c1isk = C1ISK.LIZIZ).LJIILIIL()) != null && interfaceC1658650t9gLJIILIIL.LJ(downloadAction2.b))) {
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", downloadAction2.c);
                    String aid = downloadAction2.b.getAid();
                    if (aid == null) {
                        aid = "";
                    }
                    eventMapBuilderNewBuilder.appendParam("group_id", aid);
                    eventMapBuilderNewBuilder.appendParam("author_id", downloadAction2.b.getAuthorUid());
                    Object obj = downloadAction2.b.isMultiContent;
                    if (obj == null) {
                        obj = "";
                    }
                    eventMapBuilderNewBuilder.appendParam("is_multi_content", obj);
                    eventMapBuilderNewBuilder.appendParam("content_type", "multi_photo");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3(downloadAction2.o, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.share.improve.action.DownloadAction", "com.ss.android.ugc.aweme.share.improve.action.DownloadAction", "mobClickDownloadIcon", "()V", "0");
                    Aweme aweme2 = downloadAction2.b;
                    if (aweme2.getAwemeType() == 122) {
                        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder2.appendParam("enter_from", downloadAction2.c);
                        eventMapBuilderNewBuilder2.appendParam("group_id", aweme2.getAid());
                        eventMapBuilderNewBuilder2.appendParam("aweme_type", aweme2.getAwemeType());
                        eventMapBuilderNewBuilder2.appendParam("is_video_close_friend_visible", C1ISK.LIZIZ.LJIIIIZZ(aweme2) ? 1 : 0);
                        eventMapBuilderNewBuilder2.appendParam("video_visible_status", PrivacyPermissionService.LIZIZ.LIZLLL(aweme2));
                        eventMapBuilderNewBuilder2.appendParam("moment_type", C21629519e6.LJI(aweme2));
                        eventMapBuilderNewBuilder2.appendParam("download_method", downloadAction2.f);
                        eventMapBuilderNewBuilder2.appendParam("author_id", downloadAction2.b.getAuthorUid());
                        if (C21629519e6.LJJJJLL(downloadAction2.b)) {
                            str = "self";
                        } else {
                            str = "other";
                        }
                        eventMapBuilderNewBuilder2.appendParam("download_type", str);
                        IAdAppendLogService iAdAppendLogServiceLJIIIIZZ = AdAppendLogUtils.LJIIIIZZ();
                        Aweme aweme3 = downloadAction2.b;
                        Intrinsics.checkNotNull(eventMapBuilderNewBuilder2);
                        iAdAppendLogServiceLJIIIIZZ.LIZJ(aweme3, eventMapBuilderNewBuilder2);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("download", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.share.improve.action.DownloadAction", "com.ss.android.ugc.aweme.share.improve.action.DownloadAction", "mobClickDownloadIcon", "()V", "0");
                    }
                    C1ISK c1isk2 = C1ISK.LIZIZ;
                    InterfaceC1658650t9g interfaceC1658650t9gLJIILIIL3 = c1isk2.LJIILIIL();
                    if (interfaceC1658650t9gLJIILIIL3 != null && interfaceC1658650t9gLJIILIIL3.LJ(downloadAction2.b)) {
                        c1isk2.LJII(downloadAction2.a, downloadAction2.b, downloadAction2.c);
                        return;
                    }
                    if (C21629519e6.LJJJJZI(downloadAction2.b)) {
                        final Activity activity2 = downloadAction2.a;
                        if (IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abTestService().getCanSaveLivePhotoToLocal()) {
                            if (downloadAction2.f12333m == null) {
                                C2320431FlW c2320431FlWLIZ = Hive.INSTANCE.loadService(IExternalService.class).LIZ();
                                c2320431FlWLIZ.addOnSuccess(new ServiceLoadSuccessCallback() { // from class: X.15wN
                                    @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.ServiceLoadSuccessCallback
                                    public final void onSuccess(Object obj2, String str3) {
                                        final Activity activity3 = activity2;
                                        final DownloadAction downloadAction3 = downloadAction2;
                                        final SharePackage sharePackage3 = sharePackage2;
                                        ((IExternalService) obj2).asyncService(activity3, "", new IExternalService.ServiceLoadCallback() { // from class: com.ss.android.ugc.aweme.share.improve.action.DownloadAction$showSaveDialogForLivePhoto$1$1
                                            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                                            public final void onDismiss() {
                                                IExternalService.ServiceLoadCallback.DefaultImpls.onDismiss(this);
                                            }

                                            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                                            public final void onFailed() {
                                                IExternalService.ServiceLoadCallback.DefaultImpls.onFailed(this);
                                            }

                                            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                                            public final void onOK() {
                                                IExternalService.ServiceLoadCallback.DefaultImpls.onOK(this);
                                            }

                                            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                                            public final void onLoad(AsyncAVService service, long j) throws Resources.NotFoundException {
                                                String string4;
                                                InterfaceC20723815wP interfaceC20723815wP;
                                                String string5;
                                                Intrinsics.checkNotNullParameter(service, "service");
                                                DownloadAction downloadAction4 = downloadAction3;
                                                IStoryService iStoryServiceStoryService = service.uiService().storyService();
                                                Activity activity4 = activity3;
                                                Resources resources = activity4.getResources();
                                                String str4 = "";
                                                if (resources == null || (string4 = resources.getString(R.string.__res_0x7f117736)) == null) {
                                                    string4 = "";
                                                }
                                                List<C756090TeW> listListOf = CollectionsKt__CollectionsJVMKt.listOf(new C756090TeW(string4, R.drawable.__res_0x7f08530c, null, null, 26));
                                                Resources resources2 = activity3.getResources();
                                                if (resources2 != null && (string5 = resources2.getString(R.string.__res_0x7f117753)) != null) {
                                                    str4 = string5;
                                                }
                                                C756090TeW c756090TeW = new C756090TeW(str4, R.drawable.__res_0x7f08064a, BottomListItemType.SAVE_CURRENT_ITEM, null, 18);
                                                String string6 = activity3.getResources().getString(R.string.__res_0x7f11775e);
                                                Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                                                downloadAction4.f12333m = iStoryServiceStoryService.createDownloadDialog(activity4, listListOf, c756090TeW, new C05WL(string6), new ALambdaS515S0200000_42(downloadAction3, sharePackage3, 86), new ALambdaS873S0100000_42(downloadAction3, 566), new ALambdaS873S0100000_42(downloadAction3, 567));
                                                InterfaceC20723815wP interfaceC20723815wP2 = downloadAction3.f12333m;
                                                if (interfaceC20723815wP2 != null && !interfaceC20723815wP2.isShow() && (interfaceC20723815wP = downloadAction3.f12333m) != null) {
                                                    interfaceC20723815wP.showSheet();
                                                }
                                            }
                                        });
                                    }
                                });
                                c2320431FlWLIZ.requireByUser("DownloadAction.showSaveDialogForLivePhoto");
                            }
                            InterfaceC20723815wP interfaceC20723815wP = downloadAction2.f12333m;
                            if (interfaceC20723815wP == null || interfaceC20723815wP.isShow()) {
                                return;
                            }
                            InterfaceC20723815wP interfaceC20723815wP2 = downloadAction2.f12333m;
                            if (interfaceC20723815wP2 != null) {
                                interfaceC20723815wP2.showSheet();
                            }
                            Iterator<T> it = C20723415wL.LIZIZ.iterator();
                            while (it.hasNext()) {
                                C1093850eSi.LIZIZ(downloadAction2.g, "download_share", downloadAction2.c, (String) it.next());
                            }
                            C1093850eSi.LIZJ(downloadAction2.g, "download_share", downloadAction2.c);
                            return;
                        }
                        String string4 = activity2.getResources().getString(R.string.__res_0x7f117753);
                        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                        downloadAction2.LJIJ(sharePackage2, string4);
                        return;
                    }
                    if (!downloadAction2.LJIIZILJ() || downloadAction2.b.getMusic() == null || ((videoMuteStatus = downloadAction2.b.getVideoMuteStatus()) != null && videoMuteStatus.isMute())) {
                        downloadAction2.LJIILL(downloadAction2.b, downloadAction2.a, sharePackage2, false);
                        return;
                    }
                    ToolsLogUtil.i(c20726415wp, "downloadCanvasToImageMode");
                    if (downloadAction2.f12333m == null) {
                        IExternalService orNull = IExternalService.Companion.getOrNull();
                        if (orNull != null && (iABTestServiceAbTestService = orNull.abTestService()) != null && iABTestServiceAbTestService.enableConvertImgListToVideo()) {
                            ((IExternalService) ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).ensureReady()).asyncService(downloadAction2.a, "", new IExternalService.ServiceLoadCallback() { // from class: com.ss.android.ugc.aweme.share.improve.action.DownloadAction$downloadCanvasToImageMode$1
                                @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                                public final void onDismiss() {
                                    IExternalService.ServiceLoadCallback.DefaultImpls.onDismiss(this);
                                }

                                @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                                public final void onFailed() {
                                    IExternalService.ServiceLoadCallback.DefaultImpls.onFailed(this);
                                }

                                @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                                public final void onOK() {
                                    IExternalService.ServiceLoadCallback.DefaultImpls.onOK(this);
                                }

                                @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                                public final void onLoad(AsyncAVService service, long j) throws JSONException, Resources.NotFoundException {
                                    String string5;
                                    String string6;
                                    Intrinsics.checkNotNullParameter(service, "service");
                                    DownloadAction downloadAction3 = downloadAction2;
                                    Activity activity3 = downloadAction3.a;
                                    if (activity3 != null) {
                                        boolean z2 = z;
                                        SharePackage sharePackage3 = sharePackage2;
                                        if (C1748690vUu.LIZIZ(downloadAction3.b.images)) {
                                            List<ImageUrlStruct> list = downloadAction3.b.images;
                                            Intrinsics.checkNotNull(list);
                                            ImageUrlStruct imageUrlStruct = list.get(0);
                                            if (imageUrlStruct != null && imageUrlStruct.video != null) {
                                                downloadAction3.LJIILLIIL(z2);
                                                C20685515qE.LIZ(downloadAction3.b.getAwemeType(), downloadAction3.c, "save_as_video");
                                                return;
                                            }
                                        }
                                        IStoryService iStoryServiceStoryService = service.uiService().storyService();
                                        Resources resources = activity3.getResources();
                                        String str3 = "";
                                        if (resources == null || (string5 = resources.getString(R.string.__res_0x7f117752)) == null) {
                                            string5 = "";
                                        }
                                        BottomListItemType bottomListItemType = BottomListItemType.SAVE_CURRENT_ITEM;
                                        List<C756090TeW> listListOf = CollectionsKt__CollectionsJVMKt.listOf(new C756090TeW(string5, R.drawable.__res_0x7f080646, bottomListItemType, null, 18));
                                        Resources resources2 = activity3.getResources();
                                        if (resources2 != null && (string6 = resources2.getString(R.string.__res_0x7f117753)) != null) {
                                            str3 = string6;
                                        }
                                        C756090TeW c756090TeW = new C756090TeW(str3, R.drawable.__res_0x7f08064a, bottomListItemType, null, 18);
                                        String string7 = activity3.getResources().getString(R.string.__res_0x7f11775e);
                                        Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                                        downloadAction3.f12333m = iStoryServiceStoryService.createDownloadDialog(activity3, listListOf, c756090TeW, new C05WL(string7), new ALambdaS35S0310000_42(downloadAction3, activity3, sharePackage3, z2, 4), new ALambdaS873S0100000_42(downloadAction3, 562), new ALambdaS873S0100000_42(downloadAction3, 563));
                                        Iterator<T> it2 = C20723415wL.LIZ.iterator();
                                        while (it2.hasNext()) {
                                            C1093850eSi.LIZIZ(downloadAction3.g, "download_share", downloadAction3.c, (String) it2.next());
                                        }
                                        C1093850eSi.LIZJ(downloadAction3.g, "download_share", downloadAction3.c);
                                    }
                                }
                            });
                        } else {
                            Activity activity3 = downloadAction2.a;
                            Intrinsics.checkNotNullParameter(activity3, "activity");
                            String string5 = activity3.getResources().getString(R.string.__res_0x7f117752);
                            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                            List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new AnonymousClass0553(string5, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(activity3.getResources(), R.color.__res_0x7f0618e4)), 4));
                            String string6 = activity3.getResources().getString(R.string.__res_0x7f117753);
                            Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                            listMutableListOf.add(new AnonymousClass0553(string6, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(activity3.getResources(), R.color.__res_0x7f0618e4)), 4));
                            downloadAction2.f12333m = new ShareBottomListDialog(activity3, listMutableListOf, null, new ALambdaS65S0210000_42(downloadAction2, sharePackage2, false, 4), AFLambdaS340S0000000_42.get$arr$(302));
                            Iterator<T> it2 = C20723415wL.LIZ.iterator();
                            while (it2.hasNext()) {
                                C1093850eSi.LIZIZ(downloadAction2.g, "download_share", downloadAction2.c, (String) it2.next());
                            }
                            C1093850eSi.LIZJ(downloadAction2.g, "download_share", downloadAction2.c);
                        }
                    }
                    InterfaceC20723815wP interfaceC20723815wP3 = downloadAction2.f12333m;
                    if (interfaceC20723815wP3 == null) {
                        return;
                    }
                    interfaceC20723815wP3.showSheet();
                    return;
                }
                Aweme aweme4 = downloadAction2.b;
                final Activity activity4 = downloadAction2.a;
                if (!C21629519e6.LJJJJLL(aweme4) && aweme4.getStatus() != null && PrivacyPermissionService.LIZIZ.LIZ(aweme4)) {
                    AwemeACLStruct.ACLCommonStruct aCLCommonStructLIZ2 = AwemeACLStruct.LIZ();
                    String string7 = activity4.getResources().getString(R.string.__res_0x7f11b6e2);
                    Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                    aCLCommonStructLIZ2.setToastMsg(string7);
                    C1086980eHd.LIZIZ(aweme4, downloadAction2.c);
                    Activity validTopActivity2 = ActivityStack.getValidTopActivity();
                    if (validTopActivity2 != null) {
                        DuxToastV2 duxToastV22 = DuxToastV2.INSTANCE;
                        String string8 = activity4.getString(R.string.__res_0x7f11b6e2);
                        Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
                        duxToastV22.LJFF(validTopActivity2, new DuxToastContent.DuxToastTextContent(string8), null, new DuxToastCenterLocation(0, 0), 3000, true, false, false);
                    }
                    DownloadMessageMonitorUtils.LIZ(DownloadMessageMonitorUtils.ForbidType.PRIVATE, aweme4);
                    return;
                }
                int i = sharePackage2.getExtras().getInt("page_type");
                if (downloadAction2.k == null) {
                    C20728915xE c20728915xE2 = new C20728915xE(activity4, i, sharePackage2, "download");
                    downloadAction2.k = c20728915xE2;
                    c20728915xE2.LJJJJLI = downloadAction2.f;
                    c20728915xE2.LJJJJJ = downloadAction2.c;
                    c20728915xE2.LJJJJJL = downloadAction2.g;
                    if (downloadAction2.i) {
                        c20728915xE2.LJJJJL = 2;
                    } else {
                        c20728915xE2.LJJJJL = 1;
                    }
                }
                C20728915xE c20728915xE3 = downloadAction2.k;
                if (c20728915xE3 != null) {
                    c20728915xE3.LIZ("btm_id", sharePackage2.getExtras().getString("btm_id"));
                }
                C20728915xE c20728915xE4 = downloadAction2.k;
                if (c20728915xE4 != null) {
                    c20728915xE4.LIZ("pinch_zoom", String.valueOf(FeedPinchService.INSTANCE.isFromPinchStableView(activity4, downloadAction2.c, aweme4)));
                    C1994307ko.b.getClass();
                    String previousPage = C562730LvQ.LIZ(activity4).getPreviousPage();
                    if (previousPage == null) {
                        previousPage = "";
                    }
                    c20728915xE4.LIZ("previous_page", previousPage);
                    if (c1isk.LJIILLIIL(aweme4) && (interfaceC1658650t9gLJIILIIL2 = c1isk.LJIILIIL()) != null && !interfaceC1658650t9gLJIILIIL2.LJ(aweme4)) {
                        c20728915xE4.LIZ("moment_type", UGCMonitor.TYPE_VIDEO);
                    }
                    new Object(sharePackage2, aweme4, new WeakReference(activity4)) { // from class: X.0cY0
                        {
                            Intrinsics.checkNotNullParameter(sharePackage2, "sharePackage");
                            Intrinsics.checkNotNullParameter(aweme4, "aweme");
                            Intrinsics.checkNotNullParameter(weakActivity, "weakActivity");
                        }
                    };
                    c20728915xE4.getClass();
                    if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
                        InterfaceC20710615uH interfaceC20710615uH2 = downloadAction2.h;
                        if (interfaceC20710615uH2 != null && (c20728915xE = downloadAction2.k) != null) {
                            c20728915xE.LJJLIIIIJ = interfaceC20710615uH2;
                        }
                        c20728915xE4.LJIJI(aweme4, DownloadAction.p);
                    } else if (activity4.getResources().getConfiguration().orientation != 1) {
                        c20728915xE4.LJIJI(aweme4, DownloadAction.p);
                    } else if (downloadAction2.i) {
                        C20728915xE c20728915xE5 = downloadAction2.k;
                        if (c20728915xE5 != null) {
                            Intrinsics.checkNotNullParameter(aweme4, "aweme");
                            C20724015wR.LIZ.LIZJ(0, activity4);
                            c20728915xE5.LJJLIIIIJ = new InterfaceC20702915t2() { // from class: X.15wO
                                @Override // X.InterfaceC20702915t2
                                public final void onDownloadFailure() {
                                    C20724015wR.LIZ.LIZ(activity4, false);
                                }

                                @Override // X.InterfaceC20702915t2
                                public final void onDownloadProgress(int i2, long j) {
                                    C20724015wR.LIZ.onProgress(i2);
                                }

                                @Override // X.InterfaceC20702915t2
                                public final void onDownloadSuccess(String str3, Boolean bool) {
                                    C20724015wR.LIZ.LIZ(activity4, true);
                                }
                            };
                            c20728915xE5.LJIJI(aweme4, ChannelKey.download.getValue());
                        }
                    } else {
                        ShareSettings shareSettings = C1295080jhH.LIZJ().c;
                        if (shareSettings != null && shareSettings.LJJLJ()) {
                            C20728915xE c20728915xE6 = downloadAction2.k;
                            if (c20728915xE6 != null) {
                                Intrinsics.checkNotNullParameter(aweme4, "aweme");
                                C20705515tS.LIZIZ.LIZJ(0, activity4);
                                c20728915xE6.LJJLIIIIJ = new InterfaceC20702915t2() { // from class: X.15tQ
                                    @Override // X.InterfaceC20702915t2
                                    public final void onDownloadFailure() {
                                        C20705515tS.LIZIZ.LIZ(activity4, false);
                                    }

                                    @Override // X.InterfaceC20702915t2
                                    public final void onDownloadProgress(int i2, long j) {
                                        C20705515tS.LIZIZ.onProgress(i2);
                                    }

                                    @Override // X.InterfaceC20702915t2
                                    public final void onDownloadSuccess(String str3, Boolean bool) {
                                        C20705515tS.LIZIZ.LIZ(activity4, true);
                                    }
                                };
                                c20728915xE6.LJIJI(aweme4, ChannelKey.download.getValue());
                            }
                        } else {
                            String str3 = downloadAction2.c;
                            Bundle extras = sharePackage2.getExtras();
                            if (extras != null && (string = extras.getString(Scene.SCENE_SERVICE)) != null) {
                                str2 = string;
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new BottomSheetDownloadDialog(activity4, aweme4, str3, c20728915xE4, str2, sharePackage2, downloadAction2.g));
                        }
                    }
                }
                C1086980eHd.LIZIZ(aweme4, downloadAction2.c);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS567S0200000_42 aLambdaS567S0200000_42) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(((C16V9) aLambdaS567S0200000_42.l0).getViewTag());
        sb.append("] changeVisibleDuration:");
        sb.append(SystemClock.elapsedRealtime() - ((C16V5) aLambdaS567S0200000_42.l1).LIZIZ);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS567S0200000_42 aLambdaS567S0200000_42) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(((GoodsDetailBaseLynxView) aLambdaS567S0200000_42.l1).getViewTag());
        sb.append("]isSizeInvalid:width:");
        sb.append(((View) aLambdaS567S0200000_42.l0).getWidth());
        sb.append(",height:");
        sb.append(((View) aLambdaS567S0200000_42.l0).getHeight());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS567S0200000_42 aLambdaS567S0200000_42) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(((com.ss.android.ugc.aweme.trade.goods.container.view.GoodsDetailNewLynxView) aLambdaS567S0200000_42.l1).getViewTag());
        sb.append("]isSizeInvalid:width:");
        sb.append(((View) aLambdaS567S0200000_42.l0).getWidth());
        sb.append(",height:");
        sb.append(((View) aLambdaS567S0200000_42.l0).getHeight());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS567S0200000_42 aLambdaS567S0200000_42) {
        Observer observer = (Observer) ((LinkedHashMap) ((BaseStrategyResultChangedListener) aLambdaS567S0200000_42.l1).LIZ).get((LiveData) aLambdaS567S0200000_42.l0);
        if (observer != null) {
            LiveData liveData = (LiveData) aLambdaS567S0200000_42.l0;
            BaseStrategyResultChangedListener baseStrategyResultChangedListener = (BaseStrategyResultChangedListener) aLambdaS567S0200000_42.l1;
            liveData.removeObserver(observer);
            baseStrategyResultChangedListener.LIZ.remove(liveData);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS567S0200000_42 aLambdaS567S0200000_42) {
        ((CommentGalleryViewer) aLambdaS567S0200000_42.l1).dismiss();
        Function0<Unit> function0 = ((CommentGalleryViewer) aLambdaS567S0200000_42.l1).enterMultipicModeCb;
        if (function0 != null) {
            function0.invoke();
        }
        C15UM c15um = C15UM.LIZ;
        Context context = (Context) aLambdaS567S0200000_42.l0;
        c15um.getClass();
        C0DMV.LIZIZ(new C15S7(), context, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS567S0200000_42 aLambdaS567S0200000_42) {
        ((NewCommentGalleryViewer) aLambdaS567S0200000_42.l1).dismiss();
        Function0<Unit> function0 = ((NewCommentGalleryViewer) aLambdaS567S0200000_42.l1).enterMultipicModeCb;
        if (function0 != null) {
            function0.invoke();
        }
        C15UM c15um = C15UM.LIZ;
        Context context = (Context) aLambdaS567S0200000_42.l0;
        c15um.getClass();
        C0DMV.LIZIZ(new C15S7(), context, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS567S0200000_42 aLambdaS567S0200000_42) {
        RecyclerView recyclerView = ((CommentListUI) aLambdaS567S0200000_42.l1).i;
        RecyclerView.LayoutManager layoutManager = null;
        if (recyclerView != null) {
            layoutManager = recyclerView.getLayoutManager();
        }
        if ((layoutManager instanceof GridLayoutManager) && layoutManager != null) {
            CommentListUI commentListUI = (CommentListUI) aLambdaS567S0200000_42.l1;
            com.bytedance.android.shopping.commentv3.uitree.list.rvkit.CommentAdapter commentAdapter = (com.bytedance.android.shopping.commentv3.uitree.list.rvkit.CommentAdapter) aLambdaS567S0200000_42.l0;
            C15RP c15rp = commentListUI.e;
            if (c15rp != null && c15rp.LIZIZ()) {
                commentAdapter.showLoadMoreLoading();
                C15RP c15rp2 = commentListUI.e;
                if (c15rp2 != null) {
                    c15rp2.LIZLLL();
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS567S0200000_42 aLambdaS567S0200000_42) {
        String str;
        Object obj = ((DitoPoiCollectGroupBuyCard) aLambdaS567S0200000_42.l1).getDitoViewModel().z.get("enter_from");
        SimplePoiInfoStruct poiInfo = null;
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        int position = ((DitoPoiCollectGroupBuyCard) aLambdaS567S0200000_42.l1).getPosition();
        PoiSpuStruct poiSpuStructLJFF = ((C207526162n) aLambdaS567S0200000_42.l0).LJFF();
        if (poiSpuStructLJFF != null) {
            poiInfo = poiSpuStructLJFF.getPoiInfo();
        }
        EventMapBuilder eventMapBuilderLIZLLL = C207521162i.LIZLLL("collection_goods", null, str, position, poiInfo, "collection_poi");
        eventMapBuilderLIZLLL.appendParam("page_name", "collection_goods");
        Map<String, String> mapBuilder = eventMapBuilderLIZLLL.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        return mapBuilder;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS567S0200000_42 aLambdaS567S0200000_42) {
        LinearLayoutManager linearLayoutManager;
        RecyclerView recyclerView = ((CommentFragment) aLambdaS567S0200000_42.l1).e;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commentRecyclerView");
            recyclerView = null;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if ((layoutManager instanceof GridLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
            CommentAdapter commentAdapter = (CommentAdapter) aLambdaS567S0200000_42.l0;
            CommentFragment commentFragment = (CommentFragment) aLambdaS567S0200000_42.l1;
            int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
            if (commentAdapter.getItemCount() > 3 && (commentAdapter.getItemCount() - 1) - iFindLastVisibleItemPosition <= 3) {
                commentAdapter.showLoadMoreLoading();
                commentFragment.u.LJIILJJIL();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS567S0200000_42 aLambdaS567S0200000_42) {
        final ImExpandableTextView imExpandableTextView = (ImExpandableTextView) aLambdaS567S0200000_42.l1;
        ClickableSpan clickableSpan = new ClickableSpan() { // from class: X.15Or
            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                ds.setColor(imExpandableTextView.d);
                ds.setUnderlineText(false);
            }

            @Override // android.text.style.ClickableSpan
            public final void onClick(View widget) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                final ImExpandableTextView imExpandableTextView2 = imExpandableTextView;
                Layout layoutLJIJJ = imExpandableTextView2.LJIJJ(imExpandableTextView2.a);
                SpannableStringBuilder spannableStringBuilderAppend = new SpannableStringBuilder().append((CharSequence) imExpandableTextView2.a).append((CharSequence) " ").append((CharSequence) imExpandableTextView2.c);
                SpannableString spannableStringValueOf = SpannableString.valueOf(spannableStringBuilderAppend);
                Intrinsics.checkNotNullExpressionValue(spannableStringValueOf, "valueOf(...)");
                Layout layoutLJIJJ2 = imExpandableTextView2.LJIJJ(spannableStringValueOf);
                if (layoutLJIJJ.getLineCount() != layoutLJIJJ2.getLineCount()) {
                    spannableStringBuilderAppend = new SpannableStringBuilder().append((CharSequence) imExpandableTextView2.a).append((CharSequence) "\n").append((CharSequence) imExpandableTextView2.c);
                    SpannableString spannableStringValueOf2 = SpannableString.valueOf(spannableStringBuilderAppend);
                    Intrinsics.checkNotNullExpressionValue(spannableStringValueOf2, "valueOf(...)");
                    layoutLJIJJ2 = imExpandableTextView2.LJIJJ(spannableStringValueOf2);
                }
                ClickableSpan clickableSpan2 = new ClickableSpan() { // from class: X.15Os
                    @Override // android.text.style.ClickableSpan
                    public final void onClick(View widget2) {
                        Intrinsics.checkNotNullParameter(widget2, "widget");
                        imExpandableTextView2.LJIJJLI(false);
                    }

                    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                    public final void updateDrawState(TextPaint ds) {
                        Intrinsics.checkNotNullParameter(ds, "ds");
                        ds.setColor(imExpandableTextView2.e);
                        ds.setUnderlineText(false);
                    }
                };
                int length = spannableStringBuilderAppend.length() - imExpandableTextView2.c.length();
                if (length < 0) {
                    length = 0;
                }
                spannableStringBuilderAppend.setSpan(clickableSpan2, length, spannableStringBuilderAppend.length(), 34);
                imExpandableTextView2.setMovementMethod(LinkMovementMethod.getInstance());
                imExpandableTextView2.setText(spannableStringBuilderAppend);
                InterfaceC20555715Ou interfaceC20555715Ou = imExpandableTextView2.g;
                if (interfaceC20555715Ou != null) {
                    interfaceC20555715Ou.LIZ(layoutLJIJJ2.getHeight(), true, null);
                }
            }
        };
        int length = ((SpannableStringBuilder) ((Ref.ObjectRef) aLambdaS567S0200000_42.l0).element).length() - ((ImExpandableTextView) aLambdaS567S0200000_42.l1).b.length();
        T t2 = ((Ref.ObjectRef) aLambdaS567S0200000_42.l0).element;
        SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) t2;
        if (length < 0) {
            length = 0;
        }
        spannableStringBuilder.setSpan(clickableSpan, length, ((SpannableStringBuilder) t2).length(), 34);
        ImExpandableTextView imExpandableTextView2 = (ImExpandableTextView) aLambdaS567S0200000_42.l1;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(imExpandableTextView2, imExpandableTextView2.getLinkClickListener());
        ((ImExpandableTextView) aLambdaS567S0200000_42.l1).setText((CharSequence) ((Ref.ObjectRef) aLambdaS567S0200000_42.l0).element);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS567S0200000_42 aLambdaS567S0200000_42) {
        String adExtra;
        ADInfoData adInfo;
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute((Context) aLambdaS567S0200000_42.l0, "//poi/detail");
        smartRouteBuildRoute.withParam("poi_bundle", C166C.LIZLLL(((AbsCoiFeedView) aLambdaS567S0200000_42.l1).getData(), ((AbsCoiFeedView) aLambdaS567S0200000_42.l1).getPoiBundle(), ((AbsCoiFeedView) aLambdaS567S0200000_42.l1).getPosition() + 1));
        RelationPoiCommonItem data = ((AbsCoiFeedView) aLambdaS567S0200000_42.l1).getData();
        if (data == null || (adInfo = data.getAdInfo()) == null || (adExtra = adInfo.getAdExtra()) == null) {
            adExtra = "";
        }
        smartRouteBuildRoute.withParam("ad_extra_data", adExtra);
        smartRouteBuildRoute.open();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS567S0200000_42 aLambdaS567S0200000_42) {
        ((Function1) aLambdaS567S0200000_42.l0).invoke((AbstractC20719615vj) aLambdaS567S0200000_42.l1);
        AbstractC20719615vj abstractC20719615vj = (AbstractC20719615vj) aLambdaS567S0200000_42.l1;
        if (abstractC20719615vj instanceof C20719515vi) {
            CrashlyticsWrapper.log(4, "MediaQRCodeScanner", "scan success");
        } else if (abstractC20719615vj instanceof C20719715vk) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("scan failed! status:");
            sb.append(((AbstractC20719615vj) aLambdaS567S0200000_42.l1).LIZ);
            sb.append(" ext:");
            sb.append(((AbstractC20719615vj) aLambdaS567S0200000_42.l1).LIZIZ);
            sb.append(",message:");
            sb.append(((C20719715vk) ((AbstractC20719615vj) aLambdaS567S0200000_42.l1)).LIZLLL);
            CrashlyticsWrapper.log(5, "MediaQRCodeScanner", StringBuilderCache.release(sb));
        } else {
            throw new NoWhenBranchMatchedException();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS567S0200000_42 aLambdaS567S0200000_42) {
        C20727115ww c20727115ww = C20705515tS.LIZIZ;
        final VideoOutWrapChannel videoOutWrapChannel = (VideoOutWrapChannel) aLambdaS567S0200000_42.l1;
        Aweme aweme = videoOutWrapChannel.c;
        Activity activity = videoOutWrapChannel.b;
        SharePackage sharePackage = videoOutWrapChannel.d;
        final Context context = (Context) aLambdaS567S0200000_42.l0;
        InterfaceC20702915t2 interfaceC20702915t2 = new InterfaceC20702915t2() { // from class: X.15tP
            @Override // X.InterfaceC20702915t2
            public final void onDownloadFailure() {
                C20705515tS.LIZIZ.LIZ(videoOutWrapChannel.b, false);
            }

            @Override // X.InterfaceC20702915t2
            public final void onDownloadProgress(int i, long j) {
                C20705515tS.LIZIZ.onProgress(i);
            }

            @Override // X.InterfaceC20702915t2
            public final void onDownloadSuccess(String str, Boolean bool) {
                C20705515tS.LIZIZ.LIZ(videoOutWrapChannel.b, true);
                UGPermissionsCert.LIZ.getClass();
                super/*com.ss.android.ugc.aweme.sharer.ForwardChannel*/.LJIIJJI(new C20693115rS(UGFileUtilsKt.createUri(str, true, UGPermissionsCert.LJIJI), 60), context);
            }
        };
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (C20705515tS.LIZ == null) {
            String string = sharePackage.getExtras().getString("enter_from");
            if (string == null) {
                string = "";
            }
            C20728915xE c20728915xE = new C20728915xE(activity, sharePackage.getExtras().getInt("page_type"), sharePackage, "download");
            c20728915xE.LJJJJLI = "instagram";
            c20728915xE.LJJJJJ = string;
            C20705515tS.LIZ = c20728915xE;
        }
        C20728915xE c20728915xE2 = C20705515tS.LIZ;
        if (c20728915xE2 != null) {
            c20727115ww.LIZJ(0, activity);
            C20728915xE c20728915xE3 = C20705515tS.LIZ;
            if (c20728915xE3 != null) {
                c20728915xE3.LJJLIIIIJ = interfaceC20702915t2;
            }
            c20728915xE2.LJIJI(aweme, ChannelKey.download.getValue());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS567S0200000_42 aLambdaS567S0200000_42) {
        try {
            BottomSheetDownloadDialog bottomSheetDownloadDialog = (BottomSheetDownloadDialog) aLambdaS567S0200000_42.l1;
            C1093850eSi.LIZ(bottomSheetDownloadDialog.schemaType, "download_share", bottomSheetDownloadDialog.getEnterFrom(), "album");
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(((BottomSheetDownloadDialog) aLambdaS567S0200000_42.l1).getContext(), (Intent) aLambdaS567S0200000_42.l0);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", ((BottomSheetDownloadDialog) aLambdaS567S0200000_42.l1).getEnterFrom());
            eventMapBuilderNewBuilder.appendParam("group_id", ((BottomSheetDownloadDialog) aLambdaS567S0200000_42.l1).aweme.getAid());
            eventMapBuilderNewBuilder.appendParam("author_id", ((BottomSheetDownloadDialog) aLambdaS567S0200000_42.l1).aweme.getAuthorUid());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("to_album", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.share.improve.ui.BottomSheetDownloadDialog", "com.ss.android.ugc.aweme.share.improve.ui.BottomSheetDownloadDialog$getProgressChannel$1", "invoke", "()V", "0");
            if (!OutsideShareRecomIMExperiment.LIZIZ()) {
                ((BottomSheetDownloadDialog) aLambdaS567S0200000_42.l1).dismiss();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha.imp.ui.BottomSheetDownloadDialog$getProgressChannel$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS567S0200000_42 aLambdaS567S0200000_42) {
        final CommentExpandableTextView commentExpandableTextView = (CommentExpandableTextView) aLambdaS567S0200000_42.l1;
        ClickableSpan clickableSpan = new ClickableSpan() { // from class: X.15Oq
            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                ds.setColor(commentExpandableTextView.f);
                ds.setTextSize(commentExpandableTextView.d);
            }

            @Override // android.text.style.ClickableSpan
            public final void onClick(View widget) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                final CommentExpandableTextView commentExpandableTextView2 = commentExpandableTextView;
                Layout layoutLJIL = commentExpandableTextView2.LJIL(commentExpandableTextView2.a);
                SpannableStringBuilder spannableStringBuilderAppend = new SpannableStringBuilder(commentExpandableTextView2.a).append((CharSequence) " ").append((CharSequence) commentExpandableTextView2.c);
                SpannableString spannableStringValueOf = SpannableString.valueOf(spannableStringBuilderAppend);
                Intrinsics.checkNotNullExpressionValue(spannableStringValueOf, "valueOf(...)");
                Layout layoutLJIL2 = commentExpandableTextView2.LJIL(spannableStringValueOf);
                if (layoutLJIL.getLineCount() != layoutLJIL2.getLineCount()) {
                    spannableStringBuilderAppend = new SpannableStringBuilder(commentExpandableTextView2.a).append((CharSequence) "\n").append((CharSequence) commentExpandableTextView2.c);
                }
                ClickableSpan clickableSpan2 = new ClickableSpan() { // from class: X.15Oo
                    @Override // android.text.style.ClickableSpan
                    public final void onClick(View widget2) {
                        Intrinsics.checkNotNullParameter(widget2, "widget");
                        commentExpandableTextView2.LJIJJLI(true);
                    }

                    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                    public final void updateDrawState(TextPaint ds) {
                        Intrinsics.checkNotNullParameter(ds, "ds");
                        ds.setColor(commentExpandableTextView2.g);
                        ds.setTextSize(commentExpandableTextView2.e);
                    }
                };
                commentExpandableTextView2.setMovementMethod(LinkMovementMethod.getInstance());
                spannableStringBuilderAppend.setSpan(clickableSpan2, spannableStringBuilderAppend.length() - commentExpandableTextView2.c.length(), spannableStringBuilderAppend.length(), 34);
                commentExpandableTextView2.setText(spannableStringBuilderAppend);
                commentExpandableTextView2.LJIJJ(layoutLJIL2.getHeight(), null, true);
            }
        };
        ((CommentExpandableTextView) aLambdaS567S0200000_42.l1).setMovementMethod(LinkMovementMethod.getInstance());
        T t2 = ((Ref.ObjectRef) aLambdaS567S0200000_42.l0).element;
        ((SpannableStringBuilder) t2).setSpan(clickableSpan, ((SpannableStringBuilder) t2).length() - ((CommentExpandableTextView) aLambdaS567S0200000_42.l1).b.length(), ((SpannableStringBuilder) ((Ref.ObjectRef) aLambdaS567S0200000_42.l0).element).length(), 34);
        CommentExpandableTextView commentExpandableTextView2 = (CommentExpandableTextView) aLambdaS567S0200000_42.l1;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(commentExpandableTextView2, commentExpandableTextView2.getLinkClickListener());
        ((CommentExpandableTextView) aLambdaS567S0200000_42.l1).setText((CharSequence) ((Ref.ObjectRef) aLambdaS567S0200000_42.l0).element);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS567S0200000_42 aLambdaS567S0200000_42) {
        C20835716Ym c20835716YmLJIILLIIL;
        AnchorPublishExtension anchorPublishExtension = (AnchorPublishExtension) aLambdaS567S0200000_42.l1;
        if (anchorPublishExtension.k && (c20835716YmLJIILLIIL = anchorPublishExtension.LJIILLIIL()) != null) {
            c20835716YmLJIILLIIL.setVisibility(8);
        }
        ((ExtensionMisc) aLambdaS567S0200000_42.l0).getExtensionDataRepo().getUpdateAnchor().setValue(null);
        ((ExtensionMisc) aLambdaS567S0200000_42.l0).getExtensionDataRepo().getAnchorExtensionShowPoi().setValue(Boolean.FALSE);
        ((ExtensionMisc) aLambdaS567S0200000_42.l0).getExtensionDataRepo().getAnchorState().setValue(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS567S0200000_42 aLambdaS567S0200000_42) {
        ((CommentGalleryDialog) aLambdaS567S0200000_42.l1).dismiss();
        Function0<Unit> function0 = ((CommentGalleryDialog) aLambdaS567S0200000_42.l1).enterMultipicModeCb;
        if (function0 != null) {
            function0.invoke();
        }
        C15UM c15um = C15UM.LIZ;
        Context context = (Context) aLambdaS567S0200000_42.l0;
        c15um.getClass();
        C0DMV.LIZIZ(new C15S7(), context, null);
        C15S3.LIZ(((CommentGalleryDialog) aLambdaS567S0200000_42.l1).viewModel.LIZIZ, EventName.CLICK.getEvent(), EntranceType.LIST_IMAGE_PREVIEW_ALBUM.getType(), new LinkedHashMap(), null, null, ReportExperiment.MASK_REPORT);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS567S0200000_42 aLambdaS567S0200000_42) {
        SharePackage sharePackageLIZIZ;
        AbstractC1069060doj abstractC1069060doj = ((C1069070dok) ((QModel) aLambdaS567S0200000_42.l0)).l;
        String shareScene = null;
        if (abstractC1069060doj == null || (sharePackageLIZIZ = abstractC1069060doj.LIZIZ()) == null) {
            return null;
        }
        GoodsPosterPresenter goodsPosterPresenter = (GoodsPosterPresenter) aLambdaS567S0200000_42.l1;
        QModel qModel = (QModel) aLambdaS567S0200000_42.l0;
        final ShareQrcodeConfig config = GoodsPosterHelper.LIZ(GoodShareLynxQrCodeParams.INSTANCE, sharePackageLIZIZ, goodsPosterPresenter.getQContext().context());
        C1069070dok model = (C1069070dok) qModel;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(model, "model");
        C1092190eQ2 c1092190eQ2 = new C1092190eQ2();
        c1092190eQ2.LIZ = 0;
        final GoodSharePosterTemplateView goodSharePosterTemplateView = (GoodSharePosterTemplateView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(goodsPosterPresenter.getView(), R.id.j6__res_0x7f0a4506);
        if (sharePackageLIZIZ instanceof AnchorV3GoodSharePackage) {
            goodSharePosterTemplateView.LJJ(sharePackageLIZIZ, new C11HE(sharePackageLIZIZ.getExtras().getString("goods_poster_lynx_url"), sharePackageLIZIZ.getExtras().getString("goods_poster_json_data", "")));
            goodSharePosterTemplateView.setCloseCallBack(new ALambdaS873S0100000_42(model, 143));
            goodSharePosterTemplateView.setDownloadQrCallBack(new ALambdaS17S0600000_42(sharePackageLIZIZ, goodsPosterPresenter, c1092190eQ2, config, goodSharePosterTemplateView, model, 0));
            goodSharePosterTemplateView.setQrRenderFinishCallBack(new ALambdaS873S0100000_42(goodsPosterPresenter, 145));
            if (!C20652215kr.LIZ()) {
                if (C20652215kr.LIZIZ()) {
                    QrCodeMessage qrCodeMessage = config.LIZJ;
                    if (qrCodeMessage instanceof QrCodeMessageV2) {
                        int i = config.LIZIZ;
                        String objectId = qrCodeMessage.getObjectId();
                        QrCodeMessageV2 qrCodeMessageV2 = (QrCodeMessageV2) qrCodeMessage;
                        String strLIZIZ = C022I.LIZIZ(qrCodeMessageV2.getMetaParams());
                        int qrCodeType = qrCodeMessageV2.getQrCodeType();
                        HashMap<String, String> activityInfo = qrCodeMessageV2.getActivityInfo();
                        String shareScene2 = qrCodeMessageV2.getShareScene();
                        if (shareScene2 != null && shareScene2.length() != 0) {
                            shareScene = qrCodeMessageV2.getShareScene();
                        }
                        C1076700e13.LIZ(i, objectId, strLIZIZ, qrCodeType, activityInfo, shareScene, new ALambdaS618S0200000_42(goodSharePosterTemplateView, sharePackageLIZIZ, 6));
                    }
                } else {
                    GoodsPosterHelper.LIZJ(config, new InterfaceC20650615kb() { // from class: X.15kW
                        @Override // X.InterfaceC20650615kb
                        public final void onFailed() {
                            C20648215kD.LIZIZ(config.LJIIL, "share_qr_code_request_qr_info", null, 6);
                        }

                        @Override // X.InterfaceC20650615kb
                        public final void LIZ(QRCodeInfo qrCodeInfo) {
                            String str;
                            List<String> urlList;
                            Intrinsics.checkNotNullParameter(qrCodeInfo, "qrCodeInfo");
                            GoodSharePosterTemplateView goodSharePosterTemplateView2 = goodSharePosterTemplateView;
                            UrlModel urlModelLJJLJ = qrCodeInfo.LJJLJ();
                            if (urlModelLJJLJ != null && (urlList = urlModelLJJLJ.getUrlList()) != null) {
                                str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList);
                            } else {
                                str = null;
                            }
                            GoodSharePosterTemplateView.LJJI(goodSharePosterTemplateView2, str);
                        }
                    });
                }
            } else {
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new GoodsPosterPresenter$initGoodsPoster$1$1$4(config, goodSharePosterTemplateView, null), 2, null);
            }
        }
        Dialog dialog = model.e;
        if (dialog != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(dialog, new ADListenerS722S0100000_42(goodSharePosterTemplateView, 4));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS567S0200000_42 aLambdaS567S0200000_42) throws JSONException {
        String str;
        BcmParams bcmParams;
        JSONObject jSONObjectLIZLLL = C1027390cjW.LIZLLL(Uri.parse(((CollectionGood) aLambdaS567S0200000_42.l0).getSchema()).getQueryParameter("meta_params"));
        JSONObject jSONObjectLIZLLL2 = C1027390cjW.LIZLLL(jSONObjectLIZLLL.optString("entrance_info"));
        String str2 = ((C20626915gm) aLambdaS567S0200000_42.l1).b;
        if (str2 != null && str2.length() != 0) {
            str = ((C20626915gm) aLambdaS567S0200000_42.l1).b;
        } else {
            str = "personal_homepage";
        }
        jSONObjectLIZLLL.put("entrance_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZLLL2.put("previous_page", str)));
        Uri.Builder builderBuildUpon = Uri.parse(((CollectionGood) aLambdaS567S0200000_42.l0).getSchema()).buildUpon();
        builderBuildUpon.appendQueryParameter("meta_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZLLL));
        String strLIZ = C550160Lb9.LIZ(((CollectionGood) aLambdaS567S0200000_42.l0).getExtraInfo());
        if (strLIZ != null) {
            CollectionGood collectionGood = (CollectionGood) aLambdaS567S0200000_42.l0;
            JSONObject jSONObjectLIZLLL3 = C1027390cjW.LIZLLL(strLIZ);
            String strOptString = jSONObjectLIZLLL3.optString("btm_show_id");
            String strOptString2 = jSONObjectLIZLLL3.optString("want_time");
            bcmParams = new BcmParams();
            bcmParams.put("product_id", collectionGood.getProductId());
            bcmParams.put("btm_show_id", strOptString);
            bcmParams.put("want_time", strOptString2);
        } else {
            bcmParams = null;
        }
        C20626915gm c20626915gm = (C20626915gm) aLambdaS567S0200000_42.l1;
        String strK2 = c20626915gm.k2(c20626915gm.a, bcmParams);
        if (AnchorV3ParamKt.isNotNullOrEmpty(strK2)) {
            builderBuildUpon.appendQueryParameter("source_btm_token", strK2);
        }
        SmartRouter.buildRoute(((C20626915gm) aLambdaS567S0200000_42.l1).a.getContext(), builderBuildUpon.build().toString()).open();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS567S0200000_42 aLambdaS567S0200000_42) throws JSONException {
        String str;
        BcmParams bcmParams;
        JSONObject jSONObjectLIZLLL = C1027390cjW.LIZLLL(Uri.parse(((CollectionGood) aLambdaS567S0200000_42.l0).getSchema()).getQueryParameter("meta_params"));
        JSONObject jSONObjectLIZLLL2 = C1027390cjW.LIZLLL(jSONObjectLIZLLL.optString("entrance_info"));
        String str2 = ((C20627015gn) aLambdaS567S0200000_42.l1).b;
        if (str2 != null && str2.length() != 0) {
            str = ((C20627015gn) aLambdaS567S0200000_42.l1).b;
        } else {
            str = "personal_homepage";
        }
        jSONObjectLIZLLL.put("entrance_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZLLL2.put("previous_page", str)));
        Uri.Builder builderBuildUpon = Uri.parse(((CollectionGood) aLambdaS567S0200000_42.l0).getSchema()).buildUpon();
        builderBuildUpon.appendQueryParameter("meta_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZLLL));
        String strLIZ = C550160Lb9.LIZ(((CollectionGood) aLambdaS567S0200000_42.l0).getExtraInfo());
        if (strLIZ != null) {
            CollectionGood collectionGood = (CollectionGood) aLambdaS567S0200000_42.l0;
            JSONObject jSONObjectLIZLLL3 = C1027390cjW.LIZLLL(strLIZ);
            String strOptString = jSONObjectLIZLLL3.optString("btm_show_id");
            String strOptString2 = jSONObjectLIZLLL3.optString("want_time");
            bcmParams = new BcmParams();
            bcmParams.put("product_id", collectionGood.getProductId());
            bcmParams.put("btm_show_id", strOptString);
            bcmParams.put("want_time", strOptString2);
        } else {
            bcmParams = null;
        }
        C20627015gn c20627015gn = (C20627015gn) aLambdaS567S0200000_42.l1;
        String strJ2 = c20627015gn.j2(c20627015gn.a, bcmParams);
        if (AnchorV3ParamKt.isNotNullOrEmpty(strJ2)) {
            builderBuildUpon.appendQueryParameter("source_btm_token", strJ2);
        }
        SmartRouter.buildRoute(((C20627015gn) aLambdaS567S0200000_42.l1).a.getContext(), builderBuildUpon.build().toString()).open();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS567S0200000_42 aLambdaS567S0200000_42) {
        boolean zIsAigc;
        View viewInvoke;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        QrCodeStyleDisplayLooper qrCodeStyleDisplayLooper;
        QRStyleModel qRStyleModelLIZ;
        QRSaveModule qRSaveModule = (QRSaveModule) aLambdaS567S0200000_42.l1;
        Function0<Unit> function0 = qRSaveModule.LJ;
        if (function0 != null) {
            function0.invoke();
        }
        C20700715sg c20700715sg = qRSaveModule.LIZJ;
        boolean z = false;
        if (c20700715sg != null && (qrCodeStyleDisplayLooper = c20700715sg.c) != null && (qRStyleModelLIZ = qrCodeStyleDisplayLooper.LIZ()) != null) {
            zIsAigc = qRStyleModelLIZ.isAigc();
        } else {
            zIsAigc = false;
        }
        User curUser = AccountProxyService.userService().getCurUser();
        Intrinsics.checkNotNullExpressionValue(curUser, "getCurUser(...)");
        qRSaveModule.LIZIZ(curUser, "", zIsAigc);
        C19404610p7.LIZ("qrcode which is saved starts saving");
        Function0<? extends View> function02 = ((QRSaveModule) aLambdaS567S0200000_42.l1).LIZLLL;
        if (function02 != null && (viewInvoke = function02.invoke()) != null) {
            viewInvoke.destroyDrawingCache();
            viewInvoke.setDrawingCacheEnabled(true);
            viewInvoke.buildDrawingCache();
            if (viewInvoke.getDrawingCache() != null) {
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(viewInvoke.getDrawingCache());
            } else {
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("clickSave getBitmapValid,");
            if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap != null) {
                z = true;
            }
            sb.append(z);
            C19404610p7.LIZ(StringBuilderCache.release(sb));
            if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap != null) {
                QRSaveModule qRSaveModule2 = (QRSaveModule) aLambdaS567S0200000_42.l1;
                Activity activity = (Activity) aLambdaS567S0200000_42.l0;
                qRSaveModule2.getClass();
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new QRSaveModule$saveFile$1(qRSaveModule2, activity, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, null), 2, null);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0072 A[PHI: r4
      0x0072: PHI (r4v3 androidx.fragment.app.FragmentManager) = (r4v2 androidx.fragment.app.FragmentManager), (r4v4 androidx.fragment.app.FragmentManager) binds: [B:17:0x003c, B:26:0x0058] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x008b A[PHI: r1
      0x008b: PHI (r1v5 androidx.fragment.app.DialogFragment) = (r1v4 androidx.fragment.app.DialogFragment), (r1v6 androidx.fragment.app.DialogFragment) binds: [B:36:0x00a1, B:33:0x0089] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$58(kotlin.jvm.internal.ALambdaS567S0200000_42 r5) {
        /*
            java.lang.Object r0 = r5.l1
            X.15D6 r0 = (X.C15D6) r0
            java.lang.ref.WeakReference<androidx.fragment.app.FragmentActivity> r0 = r0.LIZ
            r1 = 0
            if (r0 == 0) goto La4
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.Object r2 = r0.get()
            androidx.fragment.app.FragmentActivity r2 = (androidx.fragment.app.FragmentActivity) r2
            if (r2 == 0) goto La4
            boolean r0 = r2.isFinishing()
            if (r0 != 0) goto La4
            androidx.fragment.app.FragmentManager r4 = r2.getSupportFragmentManager()
        L1e:
            java.lang.Object r0 = r5.l1
            X.15D6 r0 = (X.C15D6) r0
            java.lang.ref.WeakReference<androidx.fragment.app.Fragment> r0 = r0.LIZIZ
            if (r0 == 0) goto L3b
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.Object r2 = r0.get()
            androidx.fragment.app.Fragment r2 = (androidx.fragment.app.Fragment) r2
            if (r2 == 0) goto L3b
            boolean r0 = r2.isResumed()
            if (r0 == 0) goto L3b
            androidx.fragment.app.FragmentManager r4 = r2.getChildFragmentManager()
        L3b:
            r2 = 0
            if (r4 != 0) goto L72
            com.ss.android.ugc.awemepushapi.IPushApi r0 = com.ss.android.ugc.awemepushlib.interaction.PushService.createIPushApibyMonsterPlugin(r2)
            if (r0 == 0) goto L48
            android.app.Activity r1 = r0.getValidTopActivity()
        L48:
            boolean r0 = r1 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L5a
            androidx.fragment.app.FragmentActivity r1 = (androidx.fragment.app.FragmentActivity) r1
            boolean r0 = r1.isFinishing()
            if (r0 != 0) goto L5a
            androidx.fragment.app.FragmentManager r4 = r1.getSupportFragmentManager()
            if (r4 != 0) goto L72
        L5a:
            com.ss.android.ugc.awemepushapi.IPushApi r3 = com.ss.android.ugc.awemepushlib.interaction.PushService.createIPushApibyMonsterPlugin(r2)
            java.lang.Object r0 = r5.l0
            com.ss.android.ugc.awemepushapi.IPushPermissionGuideData r0 = (com.ss.android.ugc.awemepushapi.IPushPermissionGuideData) r0
            java.lang.String r2 = r0.getEnterFrom()
            java.lang.Object r1 = r5.l0
            com.ss.android.ugc.awemepushapi.IPushPermissionGuideData r1 = (com.ss.android.ugc.awemepushapi.IPushPermissionGuideData) r1
            java.lang.String r0 = "fragmentManager error"
            r3.reportDialogShowFailedEvent(r2, r1, r0)
        L6f:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L72:
            java.lang.String r3 = "MultiSystemDialogFragment"
            androidx.fragment.app.Fragment r1 = r4.findFragmentByTag(r3)
            boolean r0 = r1 instanceof androidx.fragment.app.DialogFragment
            if (r0 == 0) goto L8f
            androidx.fragment.app.DialogFragment r1 = (androidx.fragment.app.DialogFragment) r1
            android.app.Dialog r0 = r1.getDialog()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r0.isShowing()
            if (r0 == 0) goto L8f
        L8b:
            r1.showNow(r4, r3)
            goto L6f
        L8f:
            com.ss.android.ugc.awemepushapi.IPushApi r2 = com.ss.android.ugc.awemepushlib.interaction.PushService.createIPushApibyMonsterPlugin(r2)
            java.lang.Object r1 = r5.l0
            com.ss.android.ugc.awemepushapi.IPushPermissionGuideData r1 = (com.ss.android.ugc.awemepushapi.IPushPermissionGuideData) r1
            java.lang.Object r0 = r5.l1
            X.15D6 r0 = (X.C15D6) r0
            X.15DS r0 = r0.LIZJ
            androidx.fragment.app.DialogFragment r1 = r2.makeSystemLikeGuideDialog(r1, r0)
            if (r1 == 0) goto L6f
            goto L8b
        La4:
            r4 = r1
            goto L1e
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS567S0200000_42.invoke$58(kotlin.jvm.internal.ALambdaS567S0200000_42):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS567S0200000_42 aLambdaS567S0200000_42) throws JSONException {
        final SharePackage sharePackageLIZIZ;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        AbstractC1069060doj abstractC1069060doj = ((C1069070dok) ((QModel) aLambdaS567S0200000_42.l0)).l;
        String shareScene = null;
        if (abstractC1069060doj == null || (sharePackageLIZIZ = abstractC1069060doj.LIZIZ()) == null) {
            return null;
        }
        EcomActivityPosterPresenter ecomActivityPosterPresenter = (EcomActivityPosterPresenter) aLambdaS567S0200000_42.l1;
        QModel qModel = (QModel) aLambdaS567S0200000_42.l0;
        final EcomActivityLynxQrCodeParams params = EcomActivityLynxQrCodeParams.INSTANCE;
        Context context = ecomActivityPosterPresenter.getQContext().context();
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        QrShowInfo qrShowInfoLJIIL = params.LJIIL(C1280360jJX.LIZIZ(context), sharePackageLIZIZ);
        C20651215kh c20651215kh = new C20651215kh(new AbstractC20650415kZ() { // from class: X.15km
            @Override // X.AbstractC20650415kZ
            public final ViewGroup LIZIZ(ShareQrcodeConfig config) {
                Intrinsics.checkNotNullParameter(config, "config");
                return params.LJIILJJIL(config, sharePackageLIZIZ);
            }

            @Override // X.AbstractC20650415kZ
            public final ViewGroup LIZJ(ShareQrcodeConfig config) {
                Intrinsics.checkNotNullParameter(config, "config");
                return params.LJIILL(config, sharePackageLIZIZ);
            }

            @Override // X.AbstractC20650415kZ
            public final void LJ(ShareQrcodeConfig config) {
                Intrinsics.checkNotNullParameter(config, "config");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("startShare config ");
                sb.append(config);
                CrashlyticsWrapper.log("EcomActivityPosterHelper", StringBuilderCache.release(sb));
            }

            @Override // X.AbstractC20650415kZ
            public final ViewGroup LIZLLL(ShareQrcodeConfig config, String viewType) {
                Intrinsics.checkNotNullParameter(config, "config");
                Intrinsics.checkNotNullParameter(viewType, "viewType");
                return params.LJIILLIIL(config, sharePackageLIZIZ, viewType);
            }
        });
        c20651215kh.LJIIIIZZ = new Bundle();
        c20651215kh.LIZIZ = 60;
        Map<C20650815kd, Integer> mapLJIIIIZZ = params.LJIIIIZZ(sharePackageLIZIZ);
        Intrinsics.checkNotNullParameter(mapLJIIIIZZ, "<set-?>");
        c20651215kh.LJ = mapLJIIIIZZ;
        QrCodeMessage qrCodeMessageLJIIJ = params.LJIIJ(sharePackageLIZIZ);
        Intrinsics.checkNotNullParameter(qrCodeMessageLJIIJ, "<set-?>");
        c20651215kh.LIZJ = qrCodeMessageLJIIJ;
        c20651215kh.LJIIJ = sharePackageLIZIZ.getIdentifier();
        c20651215kh.LJIIJJI = sharePackageLIZIZ.getExtras().getString("enter_from");
        Intrinsics.checkNotNullParameter(qrShowInfoLJIIL, "<set-?>");
        c20651215kh.LIZLLL = qrShowInfoLJIIL;
        Activity activityLIZIZ = C1280360jJX.LIZIZ(context);
        Intrinsics.checkNotNullParameter(activityLIZIZ, "<set-?>");
        c20651215kh.LJFF = activityLIZIZ;
        c20651215kh.LJI = Integer.valueOf(sharePackageLIZIZ.getExtras().getInt("SHARE_QR_TYPE", 1));
        List<String> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"goods_qr", "default"});
        Intrinsics.checkNotNullParameter(listListOf, "<set-?>");
        c20651215kh.LJII = listListOf;
        QrShowInfo qrShowInfo = c20651215kh.LIZLLL;
        if (qrShowInfo == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrShowInfo");
            qrShowInfo = null;
        }
        qrShowInfo.b = true;
        final ShareQrcodeConfig shareQrcodeConfig = new ShareQrcodeConfig(c20651215kh);
        shareQrcodeConfig.LJII.put("channel", "save_local");
        C1069070dok model = (C1069070dok) qModel;
        Intrinsics.checkNotNullParameter(model, "model");
        C1092190eQ2 c1092190eQ2 = new C1092190eQ2();
        c1092190eQ2.LIZ = 0;
        final EcomActivityPosterTemplateView ecomActivityPosterTemplateView = (EcomActivityPosterTemplateView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(ecomActivityPosterPresenter.getView(), R.id.j6__res_0x7f0a4506);
        String string = sharePackageLIZIZ.getExtras().getString("shopping_poster_lynx_url");
        try {
            Bundle extras = sharePackageLIZIZ.getExtras();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("base_poster_json_data", extras.getString("shopping_poster_json_data"));
            jSONObject.put("extra_poster_json_data", extras.getString("before_share_data"));
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.anc.sha.jsb4.eco18", "gecacpos2jstr2", "java/lang/Exception", ProfileManager.VERSION);
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
            EnsureManager.ensureNotReachHere("");
        }
        ecomActivityPosterTemplateView.LJJ(sharePackageLIZIZ, new C11HE(string, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString));
        ecomActivityPosterTemplateView.setCloseCallBack(new ALambdaS873S0100000_42(model, 146));
        ecomActivityPosterTemplateView.setDownloadQrCallBack(new ALambdaS17S0600000_42(sharePackageLIZIZ, ecomActivityPosterPresenter, model, c1092190eQ2, shareQrcodeConfig, ecomActivityPosterTemplateView, 1));
        ecomActivityPosterTemplateView.setQrRenderFinishCallBack(new ALambdaS873S0100000_42(ecomActivityPosterPresenter, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
        if (!C20652215kr.LIZ()) {
            if (C20652215kr.LIZIZ()) {
                QrCodeMessage qrCodeMessage = shareQrcodeConfig.LIZJ;
                if (qrCodeMessage instanceof QrCodeMessageV2) {
                    int i = shareQrcodeConfig.LIZIZ;
                    String objectId = qrCodeMessage.getObjectId();
                    QrCodeMessageV2 qrCodeMessageV2 = (QrCodeMessageV2) qrCodeMessage;
                    String strLIZIZ = C022I.LIZIZ(qrCodeMessageV2.getMetaParams());
                    int qrCodeType = qrCodeMessageV2.getQrCodeType();
                    HashMap<String, String> activityInfo = qrCodeMessageV2.getActivityInfo();
                    String shareScene2 = qrCodeMessageV2.getShareScene();
                    if (shareScene2 != null && shareScene2.length() != 0) {
                        shareScene = qrCodeMessageV2.getShareScene();
                    }
                    C1076700e13.LIZ(i, objectId, strLIZIZ, qrCodeType, activityInfo, shareScene, new ALambdaS979S0100000_42(ecomActivityPosterTemplateView, 26));
                }
            } else {
                C20651015kf.LIZ(shareQrcodeConfig, new InterfaceC20650615kb() { // from class: X.15kU
                    @Override // X.InterfaceC20650615kb
                    public final void onFailed() {
                        C20648215kD.LIZIZ(shareQrcodeConfig.LJIIL, "share_qr_code_request_qr_info", null, 6);
                    }

                    @Override // X.InterfaceC20650615kb
                    public final void LIZ(QRCodeInfo qrCodeInfo) {
                        String str;
                        List<String> urlList;
                        Intrinsics.checkNotNullParameter(qrCodeInfo, "qrCodeInfo");
                        EcomActivityPosterTemplateView ecomActivityPosterTemplateView2 = ecomActivityPosterTemplateView;
                        UrlModel urlModelLJJLJ = qrCodeInfo.LJJLJ();
                        if (urlModelLJJLJ != null && (urlList = urlModelLJJLJ.getUrlList()) != null) {
                            str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList);
                        } else {
                            str = null;
                        }
                        EcomActivityPosterTemplateView.LJJI(ecomActivityPosterTemplateView2, str);
                    }
                });
            }
        } else {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new EcomActivityPosterPresenter$initGoodsPoster$1$1$4(shareQrcodeConfig, ecomActivityPosterTemplateView, null), 2, null);
        }
        Dialog dialog = model.e;
        if (dialog != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(dialog, new ADListenerS722S0100000_42(ecomActivityPosterTemplateView, 6));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS567S0200000_42(com.bytedance.locallife.pdp.container.view.GoodsDetailBaseLynxView goodsDetailBaseLynxView, View view, int i) {
        super(0);
        this.$t = i;
        this.l1 = goodsDetailBaseLynxView;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS567S0200000_42(CommentGalleryViewer commentGalleryViewer, Context context, int i) {
        super(0);
        this.$t = i;
        this.l1 = commentGalleryViewer;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS567S0200000_42(CommentListUI commentListUI, com.bytedance.android.shopping.commentv3.uitree.list.rvkit.CommentAdapter commentAdapter, int i) {
        super(0);
        this.$t = i;
        this.l1 = commentListUI;
        this.l0 = commentAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS567S0200000_42(BottomSheetDownloadDialog bottomSheetDownloadDialog, Intent intent, int i) {
        super(0);
        this.$t = i;
        this.l1 = bottomSheetDownloadDialog;
        this.l0 = intent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS567S0200000_42(NewCommentGalleryViewer newCommentGalleryViewer, Context context, int i) {
        super(0);
        this.$t = i;
        this.l1 = newCommentGalleryViewer;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS567S0200000_42(PoiMultiPreviewDialog poiMultiPreviewDialog, LifeServiceMultiCommentLynxIndicatorView lifeServiceMultiCommentLynxIndicatorView, int i) {
        super(0);
        this.$t = i;
        this.l1 = poiMultiPreviewDialog;
        this.l0 = lifeServiceMultiCommentLynxIndicatorView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS567S0200000_42(GiftMVIGroupView giftMVIGroupView, Context context, int i) {
        super(0);
        this.$t = i;
        this.l1 = giftMVIGroupView;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS567S0200000_42(BaseStrategyResultChangedListener baseStrategyResultChangedListener, BaseStrategyResultChangedListener baseStrategyResultChangedListener2, LiveData<Object> liveData) {
        super(0);
        this.$t = liveData;
        this.l1 = baseStrategyResultChangedListener;
        this.l0 = baseStrategyResultChangedListener2;
    }
}
