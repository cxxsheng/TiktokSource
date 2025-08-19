package kotlin.jvm.internal;

import X.AbstractC20671015nt;
import X.AbstractC20844716ao;
import X.AnonymousClass1618;
import X.AnonymousClass1662;
import X.C047S;
import X.C096Q;
import X.C0D3C;
import X.C0DSS;
import X.C0DXR;
import X.C0TDB;
import X.C1002310c54;
import X.C1009530cGi;
import X.C1015870cQw;
import X.C1015880cQx;
import X.C1018403rn;
import X.C1032070cr4;
import X.C1032480crj;
import X.C1081320e8V;
import X.C1094360eTX;
import X.C1155670g4Q;
import X.C1155710g4U;
import X.C11HX;
import X.C15F6;
import X.C15F8;
import X.C15IV;
import X.C15LT;
import X.C15LU;
import X.C15LY;
import X.C15LZ;
import X.C15MI;
import X.C15NB;
import X.C15NF;
import X.C15NM;
import X.C15NV;
import X.C15NY;
import X.C15NZ;
import X.C15RP;
import X.C15S3;
import X.C15UM;
import X.C15YB;
import X.C15YJ;
import X.C15YU;
import X.C15Z8;
import X.C15ZL;
import X.C160M;
import X.C163L;
import X.C163M;
import X.C163N;
import X.C1641606Od;
import X.C166Q;
import X.C1696880u9L;
import X.C16DW;
import X.C16EO;
import X.C16H1;
import X.C16H2;
import X.C16MO;
import X.C16MX;
import X.C16MZ;
import X.C16O1;
import X.C16O2;
import X.C16UZ;
import X.C16XT;
import X.C16XU;
import X.C16YO;
import X.C16YQ;
import X.C16YX;
import X.C1748600vUl;
import X.C1754050vdY;
import X.C1835810xlQ;
import X.C1909120zff;
import X.C1914680zod;
import X.C1916750zry;
import X.C19870812i7;
import X.C20545915La;
import X.C20551015Mz;
import X.C20562215Rh;
import X.C20562315Ri;
import X.C20581015Yn;
import X.C20592015b9;
import X.C20611215eF;
import X.C20611815eL;
import X.C20612115eO;
import X.C20617015fB;
import X.C20618315fO;
import X.C20618815fT;
import X.C20619115fW;
import X.C20619315fY;
import X.C20620015ff;
import X.C20628315h0;
import X.C20633415hp;
import X.C20646215jt;
import X.C20657915lm;
import X.C20660515mC;
import X.C20662215mT;
import X.C20663015mb;
import X.C20670515no;
import X.C20670915ns;
import X.C20692615rN;
import X.C20738215yj;
import X.C20741615zH;
import X.C207613165w;
import X.C207624166h;
import X.C207639166w;
import X.C207643167a;
import X.C20803516Mc;
import X.C20808016Nv;
import X.C20808416Nz;
import X.C2227408hJ;
import X.C2263808nB;
import X.C2286201ETv;
import X.C2320308wI;
import X.C2359291HGy;
import X.C410910Fx8;
import X.C470470IQg;
import X.C556350Ll8;
import X.C562600LvD;
import X.C756090TeW;
import X.C902903Ya;
import X.InterfaceC1094210eTI;
import X.InterfaceC1659530tB6;
import X.InterfaceC1913610zmu;
import X.InterfaceC1916910zsE;
import X.InterfaceC1918100zu9;
import X.InterfaceC20546415Lf;
import X.InterfaceC20706915tg;
import X.InterfaceC20739115ys;
import X.InterfaceC20812516Po;
import X.InterfaceC20812616Pp;
import X.InterfaceC20824116Ua;
import X.InterfaceC20830816Wp;
import X.InterfaceC20840316a6;
import X.InterfaceC21314318Mo;
import Y.ACListenerS77S1100000_42;
import Y.AContinuationS687S0100000_42;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.Json;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.core.widget.price.PriceBuilder;
import com.bytedance.android.ec.core.widget.price.PriceView;
import com.bytedance.android.ec.model.response.PromotionProductCommentAppendDTO;
import com.bytedance.android.ec.model.response.PromotionProductCommentDTO;
import com.bytedance.android.ec.model.response.ReplyData;
import com.bytedance.android.ecom.arch.slice.action.SlcCommonAction;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.livesdk.livecommerce.broadcast.ui.LiveFlashViewModel;
import com.bytedance.android.livesdk.livecommerce.broadcast.ui.flash.LiveFlashNewFragment;
import com.bytedance.android.livesdk.livecommerce.event.ECEventV3;
import com.bytedance.android.livesdk.livecommerce.room.widgets.bottom_right_kmp.slice.component.ECLivePriceLabel;
import com.bytedance.android.livesdk.livecommerce.room.widgets.start_live.StartLivePromotionButton;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentNodeVO;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentParams;
import com.bytedance.android.shopping.anchorv3.comment.widget.CommentInteractiveView;
import com.bytedance.android.shopping.anchorv3.dualstream.DualStreamVM;
import com.bytedance.android.shopping.anchorv3.dualstream.model.DualStreamState;
import com.bytedance.android.shopping.commentgallery.view.CommentGalleryViewer;
import com.bytedance.android.shopping.commentgallery.view.newcommentgallery.NewCommentGalleryViewer;
import com.bytedance.android.shopping.commentv3.action.handler.FetchActionHandler;
import com.bytedance.android.shopping.commentv3.action.handler.SliceUpdateHandler;
import com.bytedance.android.shopping.commentv3.action.handler.tracker.EntranceType;
import com.bytedance.android.shopping.commentv3.action.handler.tracker.EventName;
import com.bytedance.android.shopping.commentv3.base.BaseCommentLogic;
import com.bytedance.android.shopping.commentv3.data.ComponentType;
import com.bytedance.android.shopping.commentv3.data.FetchFrom;
import com.bytedance.android.shopping.commentv3.uitree.title.CommentTitleUI;
import com.bytedance.android.shopping.commentv3.view.CommentGalleryDialog;
import com.bytedance.android.shopping.deepfeed.data.DeepFeedQueryParam;
import com.bytedance.android.shopping.deepfeed.data.repo.DeepFeedProductRepository;
import com.bytedance.android.shopping.infeed.data.idl.InFeedProductPackData;
import com.bytedance.android.shopping.infeed.data.idl.InFeedProductPackDataElements;
import com.bytedance.android.shopping.infeed.data.idl.InFeedProductV2;
import com.bytedance.android.shopping.infeed.data.idl.InFeedUrlModel;
import com.bytedance.android.ug.OnPermissionResult;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.android.ug.UGPermissionsCert;
import com.bytedance.android.ui.ec.widget.dialog.ECAlertDialog;
import com.bytedance.android.ui.ec.widget.toast.ECToast;
import com.bytedance.android.uicomponent.loading.UIProgressDialog;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.io.FileUtils;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.dux.tips.DuxTips;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.poi.toolkit.mob.event.EventType;
import com.bytedance.ies.ui_for_d.viewModel.ProfileNaviOnboardingViewModel;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.model.sync.SynckerImpl;
import com.bytedance.keva.Keva;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.cube.api.config.LynxLoadConfig;
import com.bytedance.locallife.host.poi.view.PoiCityFeedDitoView;
import com.bytedance.locallife.model.poi.resp.PoiDetail;
import com.bytedance.locallife.pdp.biz.common.cache.DefaultCachePageProvider;
import com.bytedance.locallife.pdp.container.GoodsDetailBizContainerFragment;
import com.bytedance.locallife.poi.dito.poi.component.PoiDetailNavigationBar;
import com.bytedance.locallife.poi.dito.poi.entity.PoiTagOptionType;
import com.bytedance.locallife.poi.experiment.PoiNavigationBarAndHeadImageDelayExp;
import com.bytedance.locallife.poi.newdetail.component.BottomBar;
import com.bytedance.locallife.poi.newdetail.component.feed.coi.AbsCoiFeedView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.backflow.textcode.ImageTokenQRCodeViewModel;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.bizlogic.diffusion.sharereflow.ShareRecommendFrequency;
import com.ss.android.ugc.aweme.comment.helper.download.DownloadListenerProviderFactory$createWithLoadingAndSaveToAlbumProvider$1$getListener$listener$1;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.aggr.ShoppingAIGuideAggrFragmentViewModel;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.aggr.presenter.AggrFragmentSwitchPresenter;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.aggr.presenter.AggrTopBarSwitchPresenter;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.viewmodel.ShoppingGuideActivityViewModel;
import com.ss.android.ugc.aweme.commerce.sdk.share.GoodV3WindowSharePackage;
import com.ss.android.ugc.aweme.commerce.sdk.tagdetail.api.TagDetailRelatedProductResponse;
import com.ss.android.ugc.aweme.commerce.sdk.tagdetail.model.TagDetailState;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.familiar.innerview.leftcorner.manager.FamiliarLeftCornerManager;
import com.ss.android.ugc.aweme.familiar.innerview.titlebar.BaseFamiliarTitleBarForm;
import com.ss.android.ugc.aweme.familiar.ui.CornerExtensionsView;
import com.ss.android.ugc.aweme.feed.bottombar.provider.FeedBottomPoiSupplementProvider;
import com.ss.android.ugc.aweme.feed.bottombar.provider.FeedBottomXiGuaRelativeBarProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.feed.model.MixStatisStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.PoiFeedParam;
import com.ss.android.ugc.aweme.feed.presenter.comment.FeedPoiCommentCardPresenter;
import com.ss.android.ugc.aweme.feed.share.command.Command;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.tips.TabPushBannerLogicV2;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.tips.TabPushBannerUIV2;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.IMPushBannerManager;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.model.RelationPanelData;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.streak.constant.StreakDataSource;
import com.ss.android.ugc.aweme.im.streak.constant.StreakState;
import com.ss.android.ugc.aweme.im.streak.core.model.repo.StreakDataRepository;
import com.ss.android.ugc.aweme.im.streak.core.ui.StreakLabelUI;
import com.ss.android.ugc.aweme.im.streak.core.vm.StreakLabelVM;
import com.ss.android.ugc.aweme.jingxuan.core.api.IAwemeJingxuanService;
import com.ss.android.ugc.aweme.jingxuan.core.api.praise.JXPraiseTriggerScene;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.live.controller.LiveLocalLifeRefluxController;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.miniapp_api.listener.MpResultCallback;
import com.ss.android.ugc.aweme.minigame_impl.merge.dependImpl.MiniGameBaseLibDependImpl;
import com.ss.android.ugc.aweme.mix.flow.CompilationCollectionListFlow;
import com.ss.android.ugc.aweme.mix.publish.AddCompilationViewModel;
import com.ss.android.ugc.aweme.mix.publish.ui.AddCompilationPublishExtension;
import com.ss.android.ugc.aweme.newdetail.component.feed.ugc.PoiUgcFlowFeedView;
import com.ss.android.ugc.aweme.newdetail.widget.contentplayer.PoiContentPlayerView;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.anchor.poi.publish.POISearchLynxPlatform;
import com.ss.android.ugc.aweme.poi.bean.GuideViewType;
import com.ss.android.ugc.aweme.poi.detail.bottom.BottomPoiWidget;
import com.ss.android.ugc.aweme.poi.model.CollectTextConfig;
import com.ss.android.ugc.aweme.poi.model.NearbyHotRankPoiStruct;
import com.ss.android.ugc.aweme.poi.model.PoiAddress;
import com.ss.android.ugc.aweme.poi.model.PoiAwemeTagRateCardStruct;
import com.ss.android.ugc.aweme.poi.model.PoiBizStruct;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiExtJsonStruct;
import com.ss.android.ugc.aweme.poi.model.PoiImageUrlModel;
import com.ss.android.ugc.aweme.poi.model.PoiItemAnchorInfo;
import com.ss.android.ugc.aweme.poi.model.PoiItemExtStruct;
import com.ss.android.ugc.aweme.poi.model.PoiPhoto;
import com.ss.android.ugc.aweme.poi.model.PoiSchema;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.model.PoiTagRateGradeStruct;
import com.ss.android.ugc.aweme.poi.model.feed.PoiUgcFeedItem;
import com.ss.android.ugc.aweme.poi.model.feed.UserInfo;
import com.ss.android.ugc.aweme.poi.photopage.model.AlbumPageModel;
import com.ss.android.ugc.aweme.poi.photopage.model.RequestStatus;
import com.ss.android.ugc.aweme.poi.photopage.model.TabInfo;
import com.ss.android.ugc.aweme.poi.photopage.view.PoiAlbumTagLayout;
import com.ss.android.ugc.aweme.poi.photopage.view.ScrollFlexViewPager;
import com.ss.android.ugc.aweme.poi.rate.adapter.PoiOrderRateWithVideoViewHolder;
import com.ss.android.ugc.aweme.poi.rate.api.PoiRateAwemeResponse;
import com.ss.android.ugc.aweme.poi.rate.viewmodel.PoiSpuRateListState;
import com.ss.android.ugc.aweme.poi.rate.viewmodel.PoiSpuRateListViewModel;
import com.ss.android.ugc.aweme.poi.service.IPoiService;
import com.ss.android.ugc.aweme.poi.utils.PoiMobConstants;
import com.ss.android.ugc.aweme.refactor.douyin.live.share.channel.LiveSaveSubscribeImageChannel;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.business.BusinessQRShareDialog;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.business.HotSearchShareDialog;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.services.IAVMobService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.familiar.IAVExternalFamiliarService;
import com.ss.android.ugc.aweme.services.publish.AnchorTransData;
import com.ss.android.ugc.aweme.services.publish.ExtensionDataRepo;
import com.ss.android.ugc.aweme.services.publish.ExtensionMisc;
import com.ss.android.ugc.aweme.services.publish.IExtensionEditModelDelegate;
import com.ss.android.ugc.aweme.share.CommonCommandChannel;
import com.ss.android.ugc.aweme.share.CommonCommandChannel$shareByCommand$disposable$1$1;
import com.ss.android.ugc.aweme.share.CommonCommandChannel$shareByCommand$disposable$1$2;
import com.ss.android.ugc.aweme.share.ShareDependService;
import com.ss.android.ugc.aweme.share.ShareExtService;
import com.ss.android.ugc.aweme.share.ShareLinkParams;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.share.action.LinkSharePlatformAction;
import com.ss.android.ugc.aweme.share.action.QrCodeSharePlatformAction;
import com.ss.android.ugc.aweme.share.improve.action.DownloadAction;
import com.ss.android.ugc.aweme.share.improve.pkg.UserSharePackage;
import com.ss.android.ugc.aweme.share.improve.strategy.LinkShareChannel;
import com.ss.android.ugc.aweme.share.service.IShareUtilService;
import com.ss.android.ugc.aweme.share.utils.ShareAppJumpUtils;
import com.ss.android.ugc.aweme.share.utils.ShareHelper;
import com.ss.android.ugc.aweme.share.utils.ShareManager;
import com.ss.android.ugc.aweme.sharer.ext.QQChannel;
import com.ss.android.ugc.aweme.sharer.ext.QzoneChannel;
import com.ss.android.ugc.aweme.sharer.ext.WechatChannel;
import com.ss.android.ugc.aweme.sharer.ext.WechatMomentChannel;
import com.ss.android.ugc.aweme.sharer.ext.WeiboChannel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePanelConfig;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.ui.AnchorPublishExtension;
import com.ss.android.ugc.aweme.shortvideo.ui.JxReeditAnchorPublishExtension;
import com.ss.android.ugc.aweme.shortvideo.ui.MicroAppPublishExtension;
import com.ss.android.ugc.aweme.snackbar_control.NoticeBizProxy;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.trade.goods.container.view.PayFooterVisibleChecker;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.aweme.utils.permission.PermissionUtils;
import com.ss.android.ugc.aweme.views.DmtLoadingDialog;
import com.ss.android.ugc.awemepushapi.BannerStruct;
import com.ss.android.ugc.awemepushapi.PushGuideGroups;
import com.ss.android.ugc.awemepushapi.PushGuideMessage;
import com.ss.android.ugc.awemepushapi.PushGuideSelection;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.push.permission_dialog.unionview.OptionUnionDialogFragment;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.ugc.aweme.MixChargeStruct;
import com.ss.ugc.aweme.creative.AddCompilationModel;
import com.ss.ugc.aweme.creative.PublishModel;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public class ALambdaS515S0200000_42 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS515S0200000_42(InterfaceC1913610zmu interfaceC1913610zmu, InterfaceC1913610zmu interfaceC1913610zmu2, Function1<? super C1914680zod, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = interfaceC1913610zmu;
        this.l0 = interfaceC1913610zmu2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS515S0200000_42(C15NB c15nb, StreakLabelVM streakLabelVM, int i) {
        super(1);
        this.$t = i;
        this.l0 = c15nb;
        this.l1 = streakLabelVM;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS515S0200000_42(C15NY c15ny, StreakLabelUI streakLabelUI, int i) {
        super(1);
        this.$t = i;
        this.l0 = c15ny;
        this.l1 = streakLabelUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS515S0200000_42(C15YB c15yb, LiveFlashNewFragment liveFlashNewFragment, int i) {
        super(1);
        this.$t = i;
        this.l0 = c15yb;
        this.l1 = liveFlashNewFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS515S0200000_42(C20581015Yn c20581015Yn, LiveFlashNewFragment liveFlashNewFragment, int i) {
        super(1);
        this.$t = i;
        this.l0 = c20581015Yn;
        this.l1 = liveFlashNewFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS515S0200000_42(C20660515mC c20660515mC, SharePackage sharePackage, int i) {
        super(1);
        this.$t = i;
        this.l1 = c20660515mC;
        this.l0 = sharePackage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS515S0200000_42(InterfaceC20706915tg interfaceC20706915tg, InterfaceC20706915tg interfaceC20706915tg2, HashMap<String, String> map) {
        super(1);
        this.$t = map;
        this.l0 = interfaceC20706915tg;
        this.l1 = interfaceC20706915tg2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS515S0200000_42(C16H1 c16h1, AlbumPageModel albumPageModel, int i) {
        super(1);
        this.$t = i;
        this.l0 = c16h1;
        this.l1 = albumPageModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS515S0200000_42(C16H2 c16h2, C16H2 c16h22, List<TabInfo> list) {
        super(1);
        this.$t = list;
        this.l1 = c16h2;
        this.l0 = c16h22;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS515S0200000_42(C16MZ c16mz, C16MX c16mx, int i) {
        super(1);
        this.$t = i;
        this.l1 = c16mz;
        this.l0 = c16mx;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS515S0200000_42(C16XT c16xt, PoiStruct poiStruct, int i) {
        super(1);
        this.$t = i;
        this.l1 = c16xt;
        this.l0 = poiStruct;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS515S0200000_42(C16YQ c16yq, C16YQ c16yq2, List<? extends C16YO<?>> list) {
        super(1);
        this.$t = list;
        this.l1 = c16yq;
        this.l0 = c16yq2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS515S0200000_42(Context context, PoiCityFeedDitoView poiCityFeedDitoView, int i) {
        super(1);
        this.$t = i;
        this.l0 = context;
        this.l1 = poiCityFeedDitoView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS515S0200000_42(Context context, LiveSaveSubscribeImageChannel liveSaveSubscribeImageChannel, int i) {
        super(1);
        this.$t = i;
        this.l0 = context;
        this.l1 = liveSaveSubscribeImageChannel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS515S0200000_42(View view, PoiUgcFlowFeedView poiUgcFlowFeedView, int i) {
        super(1);
        this.$t = i;
        this.l0 = view;
        this.l1 = poiUgcFlowFeedView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS515S0200000_42(StartLivePromotionButton startLivePromotionButton, Context context, int i) {
        super(1);
        this.$t = i;
        this.l1 = startLivePromotionButton;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS515S0200000_42(CommentInteractiveView commentInteractiveView, CommentNodeVO commentNodeVO, int i) {
        super(1);
        this.$t = i;
        this.l1 = commentInteractiveView;
        this.l0 = commentNodeVO;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS515S0200000_42(DualStreamVM dualStreamVM, DualStreamVM dualStreamVM2, List<PromotionProductCommentDTO> list) {
        super(1);
        this.$t = list;
        this.l1 = dualStreamVM;
        this.l0 = dualStreamVM2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS515S0200000_42(CommentGalleryViewer commentGalleryViewer, CommentNodeVO commentNodeVO, int i) {
        super(1);
        this.$t = i;
        this.l1 = commentGalleryViewer;
        this.l0 = commentNodeVO;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS515S0200000_42(NewCommentGalleryViewer newCommentGalleryViewer, CommentNodeVO commentNodeVO, int i) {
        super(1);
        this.$t = i;
        this.l1 = newCommentGalleryViewer;
        this.l0 = commentNodeVO;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS515S0200000_42(FetchActionHandler fetchActionHandler, C20562215Rh c20562215Rh, int i) {
        super(1);
        this.$t = i;
        this.l1 = fetchActionHandler;
        this.l0 = c20562215Rh;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS515S0200000_42(CommentTitleUI commentTitleUI, FragmentActivity fragmentActivity, int i) {
        super(1);
        this.$t = i;
        this.l1 = commentTitleUI;
        this.l0 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS515S0200000_42(CommentGalleryDialog commentGalleryDialog, CommentNodeVO commentNodeVO, int i) {
        super(1);
        this.$t = i;
        this.l1 = commentGalleryDialog;
        this.l0 = commentNodeVO;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS515S0200000_42(DeepFeedProductRepository deepFeedProductRepository, DeepFeedProductRepository deepFeedProductRepository2, Function1<? super Boolean, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = deepFeedProductRepository;
        this.l0 = deepFeedProductRepository2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS515S0200000_42(DuxTips duxTips, DuxTips duxTips2, Function1<? super View, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = duxTips;
        this.l0 = duxTips2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS515S0200000_42(ProfileNaviOnboardingViewModel profileNaviOnboardingViewModel, Context context, int i) {
        super(1);
        this.$t = i;
        this.l1 = profileNaviOnboardingViewModel;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS515S0200000_42(Js2NativeEvent js2NativeEvent, POISearchLynxPlatform pOISearchLynxPlatform, int i) {
        super(1);
        this.$t = i;
        this.l0 = js2NativeEvent;
        this.l1 = pOISearchLynxPlatform;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS515S0200000_42(SynckerImpl.SyncTransformer syncTransformer, SynckerImpl.SyncTransformer<K, V, K1, V1> syncTransformer2, V v) {
        super(1);
        this.$t = v;
        this.l1 = syncTransformer;
        this.l0 = syncTransformer2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS515S0200000_42(PoiCityFeedDitoView poiCityFeedDitoView, Context context, int i) {
        super(1);
        this.$t = i;
        this.l1 = poiCityFeedDitoView;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS515S0200000_42(DefaultCachePageProvider defaultCachePageProvider, InterfaceC1916910zsE interfaceC1916910zsE, int i) {
        super(1);
        this.$t = i;
        this.l1 = defaultCachePageProvider;
        this.l0 = interfaceC1916910zsE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS515S0200000_42(GoodsDetailBizContainerFragment goodsDetailBizContainerFragment, C1916750zry c1916750zry, int i) {
        super(1);
        this.$t = i;
        this.l1 = goodsDetailBizContainerFragment;
        this.l0 = c1916750zry;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS515S0200000_42(PoiDetailNavigationBar poiDetailNavigationBar, PoiDetailNavigationBar poiDetailNavigationBar2, Ref.ObjectRef<String> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l1 = poiDetailNavigationBar;
        this.l0 = poiDetailNavigationBar2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS515S0200000_42(BottomBar bottomBar, Activity activity, int i) {
        super(1);
        this.$t = i;
        this.l1 = bottomBar;
        this.l0 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS515S0200000_42(AbsCoiFeedView absCoiFeedView, Context context, int i) {
        super(1);
        this.$t = i;
        this.l1 = absCoiFeedView;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS515S0200000_42(ImageTokenQRCodeViewModel imageTokenQRCodeViewModel, UrlModel urlModel, int i) {
        super(1);
        this.$t = i;
        this.l1 = imageTokenQRCodeViewModel;
        this.l0 = urlModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS515S0200000_42(DownloadListenerProviderFactory$createWithLoadingAndSaveToAlbumProvider$1$getListener$listener$1 downloadListenerProviderFactory$createWithLoadingAndSaveToAlbumProvider$1$getListener$listener$1, C207639166w c207639166w, int i) {
        super(1);
        this.$t = i;
        this.l1 = downloadListenerProviderFactory$createWithLoadingAndSaveToAlbumProvider$1$getListener$listener$1;
        this.l0 = c207639166w;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS515S0200000_42(AggrFragmentSwitchPresenter aggrFragmentSwitchPresenter, ShoppingAIGuideAggrFragmentViewModel shoppingAIGuideAggrFragmentViewModel, int i) {
        super(1);
        this.$t = i;
        this.l1 = aggrFragmentSwitchPresenter;
        this.l0 = shoppingAIGuideAggrFragmentViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS515S0200000_42(AggrTopBarSwitchPresenter aggrTopBarSwitchPresenter, ShoppingAIGuideAggrFragmentViewModel shoppingAIGuideAggrFragmentViewModel, int i) {
        super(1);
        this.$t = i;
        this.l1 = aggrTopBarSwitchPresenter;
        this.l0 = shoppingAIGuideAggrFragmentViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS515S0200000_42(GoodV3WindowSharePackage goodV3WindowSharePackage, Activity activity, int i) {
        super(1);
        this.$t = i;
        this.l1 = goodV3WindowSharePackage;
        this.l0 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS515S0200000_42(TagDetailRelatedProductResponse tagDetailRelatedProductResponse, TagDetailRelatedProductResponse tagDetailRelatedProductResponse2, List<C20628315h0> list) {
        super(1);
        this.$t = list;
        this.l1 = tagDetailRelatedProductResponse;
        this.l0 = tagDetailRelatedProductResponse2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS515S0200000_42(com.ss.android.ugc.aweme.dito.poi.component.PoiCityFeedDitoView poiCityFeedDitoView, Context context, int i) {
        super(1);
        this.$t = i;
        this.l1 = poiCityFeedDitoView;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS515S0200000_42(BaseFamiliarTitleBarForm baseFamiliarTitleBarForm, CornerExtensionsView cornerExtensionsView, int i) {
        super(1);
        this.$t = i;
        this.l1 = baseFamiliarTitleBarForm;
        this.l0 = cornerExtensionsView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS515S0200000_42(FeedBottomPoiSupplementProvider feedBottomPoiSupplementProvider, View view, int i) {
        super(1);
        this.$t = i;
        this.l1 = feedBottomPoiSupplementProvider;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS515S0200000_42(TabPushBannerUIV2 tabPushBannerUIV2, BannerStruct bannerStruct, int i) {
        super(1);
        this.$t = i;
        this.l1 = tabPushBannerUIV2;
        this.l0 = bannerStruct;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS515S0200000_42(StreakDataSource streakDataSource, Conversation conversation, int i) {
        super(1);
        this.$t = i;
        this.l0 = streakDataSource;
        this.l1 = conversation;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS515S0200000_42(StreakLabelUI streakLabelUI, C15NZ c15nz, int i) {
        super(1);
        this.$t = i;
        this.l1 = streakLabelUI;
        this.l0 = c15nz;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS515S0200000_42(LiveLocalLifeRefluxController liveLocalLifeRefluxController, LiveLocalLifeRefluxController liveLocalLifeRefluxController2, HashMap<String, String> map) {
        super(1);
        this.$t = map;
        this.l1 = liveLocalLifeRefluxController;
        this.l0 = liveLocalLifeRefluxController2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS515S0200000_42(com.ss.android.ugc.aweme.location.permission.BottomBar bottomBar, Activity activity, int i) {
        super(1);
        this.$t = i;
        this.l1 = bottomBar;
        this.l0 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS515S0200000_42(MiniGameBaseLibDependImpl miniGameBaseLibDependImpl, MpResultCallback mpResultCallback, int i) {
        super(1);
        this.$t = i;
        this.l1 = miniGameBaseLibDependImpl;
        this.l0 = mpResultCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS515S0200000_42(AddCompilationPublishExtension addCompilationPublishExtension, InterfaceC20840316a6 interfaceC20840316a6, int i) {
        super(1);
        this.$t = i;
        this.l1 = addCompilationPublishExtension;
        this.l0 = interfaceC20840316a6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS515S0200000_42(AddCompilationPublishExtension addCompilationPublishExtension, CompilationCollectionListFlow compilationCollectionListFlow, int i) {
        super(1);
        this.$t = i;
        this.l1 = addCompilationPublishExtension;
        this.l0 = compilationCollectionListFlow;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS515S0200000_42(PoiUgcFlowFeedView poiUgcFlowFeedView, PoiUgcFeedItem poiUgcFeedItem, int i) {
        super(1);
        this.$t = i;
        this.l1 = poiUgcFlowFeedView;
        this.l0 = poiUgcFeedItem;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS515S0200000_42(PoiContentPlayerView poiContentPlayerView, PoiContentPlayerView poiContentPlayerView2, List<C20646215jt> list) {
        super(1);
        this.$t = list;
        this.l1 = poiContentPlayerView;
        this.l0 = poiContentPlayerView2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS515S0200000_42(BottomPoiWidget bottomPoiWidget, PoiBizStruct poiBizStruct, int i) {
        super(1);
        this.$t = i;
        this.l1 = bottomPoiWidget;
        this.l0 = poiBizStruct;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS515S0200000_42(PoiOrderRateWithVideoViewHolder poiOrderRateWithVideoViewHolder, Aweme aweme, int i) {
        super(1);
        this.$t = i;
        this.l1 = poiOrderRateWithVideoViewHolder;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS515S0200000_42(BusinessQRShareDialog businessQRShareDialog, InterfaceC1094210eTI interfaceC1094210eTI, int i) {
        super(1);
        this.$t = i;
        this.l1 = businessQRShareDialog;
        this.l0 = interfaceC1094210eTI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS515S0200000_42(HotSearchShareDialog.AnonymousClass1 anonymousClass1, InterfaceC1094210eTI interfaceC1094210eTI, int i) {
        super(1);
        this.$t = i;
        this.l1 = anonymousClass1;
        this.l0 = interfaceC1094210eTI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS515S0200000_42(ExtensionDataRepo extensionDataRepo, MicroAppPublishExtension microAppPublishExtension, int i) {
        super(1);
        this.$t = i;
        this.l0 = extensionDataRepo;
        this.l1 = microAppPublishExtension;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS515S0200000_42(ExtensionMisc extensionMisc, AnchorPublishExtension anchorPublishExtension, int i) {
        super(1);
        this.$t = i;
        this.l0 = extensionMisc;
        this.l1 = anchorPublishExtension;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS515S0200000_42(CommonCommandChannel commonCommandChannel, Context context, int i) {
        super(1);
        this.$t = i;
        this.l1 = commonCommandChannel;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS515S0200000_42(DownloadAction downloadAction, SharePackage sharePackage, int i) {
        super(1);
        this.$t = i;
        this.l1 = downloadAction;
        this.l0 = sharePackage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS515S0200000_42(LinkShareChannel linkShareChannel, Context context, int i) {
        super(1);
        this.$t = i;
        this.l1 = linkShareChannel;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS515S0200000_42(SharePackage sharePackage, LinkSharePlatformAction linkSharePlatformAction, int i) {
        super(1);
        this.$t = i;
        this.l0 = sharePackage;
        this.l1 = linkSharePlatformAction;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS515S0200000_42(AnchorPublishExtension anchorPublishExtension, View view, int i) {
        super(1);
        this.$t = i;
        this.l1 = anchorPublishExtension;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS515S0200000_42(AnchorPublishExtension anchorPublishExtension, ExtensionMisc extensionMisc, int i) {
        super(1);
        this.$t = i;
        this.l1 = anchorPublishExtension;
        this.l0 = extensionMisc;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS515S0200000_42(JxReeditAnchorPublishExtension jxReeditAnchorPublishExtension, ExtensionMisc extensionMisc, int i) {
        super(1);
        this.$t = i;
        this.l1 = jxReeditAnchorPublishExtension;
        this.l0 = extensionMisc;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS515S0200000_42(com.ss.android.ugc.aweme.trade.goods.biz.common.cache.DefaultCachePageProvider defaultCachePageProvider, InterfaceC1918100zu9 interfaceC1918100zu9, int i) {
        super(1);
        this.$t = i;
        this.l1 = defaultCachePageProvider;
        this.l0 = interfaceC1918100zu9;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS515S0200000_42(PayFooterVisibleChecker payFooterVisibleChecker, View view, int i) {
        super(1);
        this.$t = i;
        this.l1 = payFooterVisibleChecker;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS515S0200000_42(OptionUnionDialogFragment optionUnionDialogFragment, View view, int i) {
        super(1);
        this.$t = i;
        this.l1 = optionUnionDialogFragment;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS515S0200000_42(Object obj, V v, SynckerImpl.SyncTransformer<K, V, K1, V1> syncTransformer) {
        super(1);
        this.$t = syncTransformer;
        this.l0 = obj;
        this.l1 = v;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS515S0200000_42(Map map, Map<String, Object> map2, C16UZ c16uz) {
        super(1);
        this.$t = c16uz;
        this.l0 = map;
        this.l1 = map2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS515S0200000_42(Map map, Map<String, Object> map2, InterfaceC20824116Ua interfaceC20824116Ua) {
        super(1);
        this.$t = interfaceC20824116Ua;
        this.l0 = map;
        this.l1 = map2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS515S0200000_42(Map map, Map<String, ? extends Object> map2, ECLivePriceLabel eCLivePriceLabel) {
        super(1);
        this.$t = eCLivePriceLabel;
        this.l0 = map;
        this.l1 = map2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS515S0200000_42(Function1 function1, Function1<? super C15NZ, Unit> function12, StreakLabelVM streakLabelVM) {
        super(1);
        this.$t = streakLabelVM;
        this.l0 = function1;
        this.l1 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS515S0200000_42(Function1 function1, Function1<? super K, ? extends K1> function12, Function1<? super V, ? extends V1> function13) {
        super(1);
        this.$t = function13;
        this.l1 = function1;
        this.l0 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS515S0200000_42(Function1 function1, Function1<? super K, ? extends K1> function12, Function2<? super V1, ? super V, ? extends V1> function2) {
        super(1);
        this.$t = function2;
        this.l1 = function1;
        this.l0 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS515S0200000_42(Function2 function2, AppCompatActivity appCompatActivity, int i) {
        super(1);
        this.$t = i;
        this.l0 = function2;
        this.l1 = appCompatActivity;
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
            case 49:
                return invoke$49(this, obj);
            case 50:
                return invoke$50(this, obj);
            case 51:
                return invoke$51(this, obj);
            case 52:
                return invoke$52(this, obj);
            case 53:
                return invoke$53(this, obj);
            case 54:
                return invoke$54(this, obj);
            case 55:
                return invoke$55(this, obj);
            case 56:
                return invoke$56(this, obj);
            case 57:
                return invoke$57(this, obj);
            case 58:
                return invoke$58(this, obj);
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return invoke$59(this, obj);
            case 60:
                return invoke$60(this, obj);
            case 61:
                return invoke$61(this, obj);
            case BaseNotice.CREATOR /* 62 */:
                return invoke$62(this, obj);
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                return invoke$63(this, obj);
            case 64:
                return invoke$64(this, obj);
            case 65:
                return invoke$65(this, obj);
            case 66:
                return invoke$66(this, obj);
            case 67:
                return invoke$67(this, obj);
            case 68:
                return invoke$68(this, obj);
            case 69:
                return invoke$69(this, obj);
            case 70:
                return invoke$70(this, obj);
            case 71:
                return invoke$71(this, obj);
            case 72:
                return invoke$72(this, obj);
            case 73:
                return invoke$73(this, obj);
            case 74:
                return invoke$74(this, obj);
            case 75:
                return invoke$75(this, obj);
            case 76:
                return invoke$76(this, obj);
            case 77:
                return invoke$77(this, obj);
            case 78:
                return invoke$78(this, obj);
            case 79:
                return invoke$79(this, obj);
            case 80:
                return invoke$80(this, obj);
            case 81:
                return invoke$81(this, obj);
            case 82:
                return invoke$82(this, obj);
            case 83:
                return invoke$83(this, obj);
            case 84:
                return invoke$84(this, obj);
            case 85:
                return invoke$85(this, obj);
            case 86:
                return invoke$86(this, obj);
            case 87:
                return invoke$87(this, obj);
            case 88:
                return invoke$88(this, obj);
            case 89:
                return invoke$89(this, obj);
            case 90:
                return invoke$90(this, obj);
            case 91:
                return invoke$91(this, obj);
            case 92:
                return invoke$92(this, obj);
            case 93:
                return invoke$93(this, obj);
            case 94:
                return invoke$94(this, obj);
            case 95:
                return invoke$95(this, obj);
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                return invoke$96(this, obj);
            case 97:
                return invoke$97(this, obj);
            case 98:
                return invoke$98(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        ((HotSearchShareDialog.AnonymousClass1) aLambdaS515S0200000_42.l1).onChannelClicked((InterfaceC1094210eTI) aLambdaS515S0200000_42.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        LynxLoadConfig load = (LynxLoadConfig) obj;
        Intrinsics.checkNotNullParameter(load, "$this$load");
        load.setInitData((Map) aLambdaS515S0200000_42.l0);
        load.setMonitorContext(((C16UZ) aLambdaS515S0200000_42.l1).LIZ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        ((Boolean) obj).booleanValue();
        ((ImageTokenQRCodeViewModel) aLambdaS515S0200000_42.l1).Yk1((UrlModel) aLambdaS515S0200000_42.l0);
        ((ImageTokenQRCodeViewModel) aLambdaS515S0200000_42.l1).bl1(2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        ((DownloadListenerProviderFactory$createWithLoadingAndSaveToAlbumProvider$1$getListener$listener$1) aLambdaS515S0200000_42.l1).LIZ(((C207639166w) aLambdaS515S0200000_42.l0).LIZ, ((Boolean) obj).booleanValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        State initialize = (State) obj;
        Intrinsics.checkNotNullParameter(initialize, "$this$initialize");
        return (State) ((Function2) aLambdaS515S0200000_42.l0).invoke(initialize, ((Fragment) aLambdaS515S0200000_42.l1).getArguments());
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        C16YQ c16yq = (C16YQ) aLambdaS515S0200000_42.l1;
        List list = (List) aLambdaS515S0200000_42.l0;
        c16yq.getClass();
        creativeMobEvent.appendParam("task_type", C16YQ.LIZ(list));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        State initialize = (State) obj;
        Intrinsics.checkNotNullParameter(initialize, "$this$initialize");
        return (State) ((Function2) aLambdaS515S0200000_42.l0).invoke(initialize, ((Fragment) aLambdaS515S0200000_42.l1).getArguments());
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        ((StreakLabelUI) aLambdaS515S0200000_42.l1).LJIIIIZZ((C15NZ) aLambdaS515S0200000_42.l0, true, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        C15NB it = (C15NB) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Function1 function1 = (Function1) aLambdaS515S0200000_42.l0;
        if (function1 != null) {
            function1.invoke(((StreakLabelVM) aLambdaS515S0200000_42.l1).LIZIZ(it));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        String message = ((Throwable) obj).getMessage();
        if (message == null) {
            message = "领券接口错误";
        }
        ((LiveLocalLifeRefluxController) aLambdaS515S0200000_42.l1).LJIJ(message, (HashMap) aLambdaS515S0200000_42.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        ((PoiContentPlayerView) aLambdaS515S0200000_42.l1).n.setOffscreenPageLimit(((List) aLambdaS515S0200000_42.l0).size());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ViewExtensionsKt.makeGone((DuxTips) aLambdaS515S0200000_42.l1);
        ((Function1) aLambdaS515S0200000_42.l0).invoke(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        DuxToast.showText((Context) aLambdaS515S0200000_42.l0, "保存失败，请稍后重试");
        ((LiveSaveSubscribeImageChannel) aLambdaS515S0200000_42.l1).c.LIZ((Throwable) obj);
        ((LiveSaveSubscribeImageChannel) aLambdaS515S0200000_42.l1).d.clear();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        C756090TeW it = (C756090TeW) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((DownloadAction) aLambdaS515S0200000_42.l1).LJIJ((SharePackage) aLambdaS515S0200000_42.l0, it.LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        C756090TeW it = (C756090TeW) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((DownloadAction) aLambdaS515S0200000_42.l1).LJIJ((SharePackage) aLambdaS515S0200000_42.l0, it.LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        AnchorTransData value = ((ExtensionMisc) aLambdaS515S0200000_42.l0).getExtensionDataRepo().getUpdateAnchor().getValue();
        if (value != null) {
            ((AnchorPublishExtension) aLambdaS515S0200000_42.l1).LJI(value, false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        State initialize = (State) obj;
        Intrinsics.checkNotNullParameter(initialize, "$this$initialize");
        return (State) ((Function2) aLambdaS515S0200000_42.l0).invoke(initialize, ((AppCompatActivity) aLambdaS515S0200000_42.l1).getIntent().getExtras());
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        C1914680zod c1914680zod = (C1914680zod) obj;
        C16MO.LIZ.remove((InterfaceC1913610zmu) aLambdaS515S0200000_42.l1);
        Function1 function1 = (Function1) aLambdaS515S0200000_42.l0;
        if (function1 != null) {
            function1.invoke(c1914680zod);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        com.bytedance.ies.ugc.aweme.cube.api.config.LynxLoadConfig load = (com.bytedance.ies.ugc.aweme.cube.api.config.LynxLoadConfig) obj;
        Intrinsics.checkNotNullParameter(load, "$this$load");
        load.setInitData((Map) aLambdaS515S0200000_42.l0);
        load.setMonitorContext(((InterfaceC20824116Ua) aLambdaS515S0200000_42.l1).LIZ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        C15F6 keySyncTo = (C15F6) obj;
        Intrinsics.checkNotNullParameter(keySyncTo, "$this$keySyncTo");
        ALambdaS979S0100000_42 aLambdaS979S0100000_42 = new ALambdaS979S0100000_42((Function1) aLambdaS515S0200000_42.l1, 9);
        keySyncTo.getClass();
        keySyncTo.LIZIZ = aLambdaS979S0100000_42;
        keySyncTo.LIZJ = new ALambdaS1026S0100000_42((Function1) aLambdaS515S0200000_42.l0, 2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        C15F8 predicatedSyncTo = (C15F8) obj;
        Intrinsics.checkNotNullParameter(predicatedSyncTo, "$this$predicatedSyncTo");
        AFLambdaS457S0000000_42 block = AFLambdaS457S0000000_42.get$arr$(2);
        predicatedSyncTo.getClass();
        Intrinsics.checkNotNullParameter(block, "block");
        predicatedSyncTo.LIZIZ = block;
        predicatedSyncTo.LIZJ = new ALambdaS618S0200000_42((Function2) aLambdaS515S0200000_42.l0, (Function2) aLambdaS515S0200000_42.l1, 4);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        C15F6 keySyncTo = (C15F6) obj;
        Intrinsics.checkNotNullParameter(keySyncTo, "$this$keySyncTo");
        ALambdaS979S0100000_42 aLambdaS979S0100000_42 = new ALambdaS979S0100000_42((Function1) aLambdaS515S0200000_42.l1, 12);
        keySyncTo.getClass();
        keySyncTo.LIZIZ = aLambdaS979S0100000_42;
        keySyncTo.LIZJ = new ALambdaS1026S0100000_42((Function2) aLambdaS515S0200000_42.l0, 3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        C15F8 predicatedSyncTo = (C15F8) obj;
        Intrinsics.checkNotNullParameter(predicatedSyncTo, "$this$predicatedSyncTo");
        AFLambdaS457S0000000_42 block = AFLambdaS457S0000000_42.get$arr$(3);
        predicatedSyncTo.getClass();
        Intrinsics.checkNotNullParameter(block, "block");
        predicatedSyncTo.LIZIZ = block;
        predicatedSyncTo.LIZJ = new ALambdaS618S0200000_42((Function2) aLambdaS515S0200000_42.l0, (Function2) aLambdaS515S0200000_42.l1, 5);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        C15F6 keySyncTo = (C15F6) obj;
        Intrinsics.checkNotNullParameter(keySyncTo, "$this$keySyncTo");
        ALambdaS979S0100000_42 aLambdaS979S0100000_42 = new ALambdaS979S0100000_42((Function1) aLambdaS515S0200000_42.l1, 14);
        keySyncTo.getClass();
        keySyncTo.LIZIZ = aLambdaS979S0100000_42;
        keySyncTo.LIZJ = new ALambdaS1026S0100000_42((Function2) aLambdaS515S0200000_42.l0, 4);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        Pair pair = (Pair) obj;
        Intrinsics.checkNotNullParameter(pair, "<name for destructuring parameter 0>");
        Object first = pair.getFirst();
        Object second = pair.getSecond();
        Function2<? super V, ? super V1, ? extends V1> function2 = ((C15F8) ((SynckerImpl.SyncTransformer) aLambdaS515S0200000_42.l1).b).LIZJ;
        Object obj2 = aLambdaS515S0200000_42.l0;
        Intrinsics.checkNotNull(obj2);
        Intrinsics.checkNotNull(second);
        Object objInvoke = function2.invoke(obj2, second);
        if (C19870812i7.LIZ(objInvoke, second)) {
            objInvoke = null;
        }
        return TuplesKt.to(first, objInvoke);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        ((Boolean) obj).booleanValue();
        if (PoiNavigationBarAndHeadImageDelayExp.LIZ() != 1 && PoiNavigationBarAndHeadImageDelayExp.LIZ() != 2) {
            ((PoiDetailNavigationBar) aLambdaS515S0200000_42.l1).LJJJJJ((String) ((Ref.ObjectRef) aLambdaS515S0200000_42.l0).element);
        } else {
            final PoiDetailNavigationBar poiDetailNavigationBar = (PoiDetailNavigationBar) aLambdaS515S0200000_42.l1;
            final Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS515S0200000_42.l0;
            TimonTransmit.android_view_View_post(poiDetailNavigationBar, new Runnable() { // from class: X.163l
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    poiDetailNavigationBar.LJJJJJ(objectRef.element);
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        List<C20581015Yn> value;
        MutableLiveData<List<C20581015Yn>> mutableLiveDataBl1;
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((C15YB) aLambdaS515S0200000_42.l0).LJIIIIZZ = it;
        LiveFlashNewFragment liveFlashNewFragment = (LiveFlashNewFragment) aLambdaS515S0200000_42.l1;
        C15YU c15yu = liveFlashNewFragment.flashHelper;
        if (c15yu != null) {
            LiveFlashViewModel viewModel = liveFlashNewFragment.getViewModel();
            if (viewModel != null && (mutableLiveDataBl1 = viewModel.bl1()) != null) {
                value = mutableLiveDataBl1.getValue();
            } else {
                value = null;
            }
            c15yu.LJFF(value);
        }
        LiveFlashNewFragment.updateListView$default((LiveFlashNewFragment) aLambdaS515S0200000_42.l1, null, 1, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        BottomBar bottomBar = (BottomBar) aLambdaS515S0200000_42.l1;
        Activity activity = (Activity) aLambdaS515S0200000_42.l0;
        bottomBar.getClass();
        C15MI c15miLJJIIZI = HostServiceUtilsKt.LJJIIZI();
        String str = bottomBar.LIZ;
        InterfaceC20546415Lf interfaceC20546415Lf = bottomBar.LIZIZ;
        bottomBar.getClass();
        c15miLJJIIZI.LJIIL(activity, str, interfaceC20546415Lf, null);
        ((BottomBar) aLambdaS515S0200000_42.l1).LIZ(false);
        BottomBar bottomBar2 = (BottomBar) aLambdaS515S0200000_42.l1;
        String str2 = bottomBar2.LIZ;
        bottomBar2.getClass();
        BottomBar.LIZIZ("location_float_guide_bar_click", str2, "open", null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        AbstractC20671015nt it = (AbstractC20671015nt) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof C20670915ns) {
            CrashlyticsWrapper.log(4, "DouLiteMotivateSharePanel", " linkCallBack ，gen link success");
            C20660515mC c20660515mC = (C20660515mC) aLambdaS515S0200000_42.l1;
            SharePackage sharePackage = (SharePackage) aLambdaS515S0200000_42.l0;
            c20660515mC.getClass();
            C20660515mC.LJFF(sharePackage, 3000);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        RelationPanelData relationPanelData = (RelationPanelData) obj;
        Intrinsics.checkNotNullParameter(relationPanelData, "relationPanelData");
        if (relationPanelData.getShareStatus() == 1) {
            C20660515mC c20660515mC = (C20660515mC) aLambdaS515S0200000_42.l1;
            SharePackage sharePackage = (SharePackage) aLambdaS515S0200000_42.l0;
            c20660515mC.getClass();
            C20660515mC.LJFF(sharePackage, 0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        String strLIZ;
        TagDetailState setState = (TagDetailState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        boolean hasMore = ((TagDetailRelatedProductResponse) aLambdaS515S0200000_42.l1).getHasMore();
        C20633415hp globalDoodleConfig = ((TagDetailRelatedProductResponse) aLambdaS515S0200000_42.l1).getGlobalDoodleConfig();
        if (globalDoodleConfig != null) {
            strLIZ = globalDoodleConfig.LIZ();
        } else {
            strLIZ = null;
        }
        return setState.copy(setState.id, setState.isVideoLoadingMore, setState.hasMore, setState.cursor, setState.mixedFeedItemList, setState.tagDetailHeadResponse, hasMore, strLIZ, setState.isHeaderTitleReady, true, setState.isProductCardApiFail, setState.isHeaderTitleReady(), (List) aLambdaS515S0200000_42.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        FeedBottomPoiSupplementProvider feedBottomPoiSupplementProvider = (FeedBottomPoiSupplementProvider) aLambdaS515S0200000_42.l1;
        Context context = ((View) aLambdaS515S0200000_42.l0).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        DmtLoadingDialog dmtLoadingDialog = feedBottomPoiSupplementProvider.s;
        if (dmtLoadingDialog == null || !dmtLoadingDialog.isShowing()) {
            DmtLoadingDialog dmtLoadingDialog2 = new DmtLoadingDialog(context, "加载中");
            feedBottomPoiSupplementProvider.s = dmtLoadingDialog2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(dmtLoadingDialog2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        FeedBottomPoiSupplementProvider feedBottomPoiSupplementProvider = (FeedBottomPoiSupplementProvider) aLambdaS515S0200000_42.l1;
        DmtLoadingDialog dmtLoadingDialog = feedBottomPoiSupplementProvider.s;
        if (dmtLoadingDialog != null) {
            dmtLoadingDialog.dismiss();
            feedBottomPoiSupplementProvider.s = null;
        }
        DmtToast.makeNeutralToast(((View) aLambdaS515S0200000_42.l0).getContext(), R.string.__res_0x7f111bb4).show();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        InterfaceC1659530tB6 interfaceC1659530tB6;
        Context contextP;
        Intent intent = new Intent("android.intent.action.VIEW", (Uri) ((Ref.ObjectRef) aLambdaS515S0200000_42.l0).element);
        intent.addFlags(268435456);
        intent.addFlags(67108864);
        VideoItemParams videoItemParams = ((FeedBottomXiGuaRelativeBarProvider) aLambdaS515S0200000_42.l1).d;
        if (videoItemParams != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null && (contextP = interfaceC1659530tB6.getContextP()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(contextP, intent);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        View v = (View) obj;
        Intrinsics.checkNotNullParameter(v, "v");
        ((TabPushBannerUIV2) aLambdaS515S0200000_42.l1).getLogic().handleIncentivePushGuideClicked(v, ((BannerStruct) aLambdaS515S0200000_42.l0).getIncentiveTaskToken(), ((BannerStruct) aLambdaS515S0200000_42.l0).getIncentiveTaskExpireTime());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        String incentiveTaskToken;
        View v = (View) obj;
        Intrinsics.checkNotNullParameter(v, "v");
        TabPushBannerUIV2 tabPushBannerUIV2 = (TabPushBannerUIV2) aLambdaS515S0200000_42.l1;
        if (tabPushBannerUIV2.isCashType) {
            TabPushBannerLogicV2 logic = tabPushBannerUIV2.getLogic();
            BannerStruct bannerStruct = (BannerStruct) aLambdaS515S0200000_42.l0;
            Long incentiveTaskExpireTime = null;
            if (bannerStruct != null) {
                incentiveTaskToken = bannerStruct.getIncentiveTaskToken();
            } else {
                incentiveTaskToken = null;
            }
            BannerStruct bannerStruct2 = (BannerStruct) aLambdaS515S0200000_42.l0;
            if (bannerStruct2 != null) {
                incentiveTaskExpireTime = bannerStruct2.getIncentiveTaskExpireTime();
            }
            logic.handleBannerClickOptCash(v, incentiveTaskToken, incentiveTaskExpireTime);
        } else {
            tabPushBannerUIV2.getLogic().handleBannerClickOptNormal(v);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        Function0 function0 = (Function0) aLambdaS515S0200000_42.l0;
        if (function0 != null) {
            function0.invoke();
        }
        ((IMPushBannerManager) aLambdaS515S0200000_42.l1).LJIIJJI(0);
        IMLog.LIZJ("Network request error");
        ((IMPushBannerManager) aLambdaS515S0200000_42.l1).LJIIIZ(null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        if (((C1835810xlQ) obj) == null) {
            MiniGameBaseLibDependImpl miniGameBaseLibDependImpl = (MiniGameBaseLibDependImpl) aLambdaS515S0200000_42.l1;
            MpResultCallback mpResultCallback = (MpResultCallback) aLambdaS515S0200000_42.l0;
            miniGameBaseLibDependImpl.getClass();
            MiniGameBaseLibDependImpl.LIZLLL(true, "share to group success", mpResultCallback);
        } else {
            MiniGameBaseLibDependImpl miniGameBaseLibDependImpl2 = (MiniGameBaseLibDependImpl) aLambdaS515S0200000_42.l1;
            MpResultCallback mpResultCallback2 = (MpResultCallback) aLambdaS515S0200000_42.l0;
            miniGameBaseLibDependImpl2.getClass();
            MiniGameBaseLibDependImpl.LIZLLL(false, "share to group fail", mpResultCallback2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        PoiStruct poiStruct;
        String str;
        C16XU item = (C16XU) obj;
        Intrinsics.checkNotNullParameter(item, "item");
        C16XT c16xt = (C16XT) aLambdaS515S0200000_42.l1;
        PoiStruct poiStruct2 = (PoiStruct) aLambdaS515S0200000_42.l0;
        c16xt.getClass();
        boolean z = false;
        if (poiStruct2 != null && (poiStruct = item.LIZ) != null && (str = poiStruct.poiId) != null && StringsKt__StringsJVMKt.equals(str, poiStruct2.poiId, true)) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        PoiStruct poiStruct;
        String str;
        C16XU item = (C16XU) obj;
        Intrinsics.checkNotNullParameter(item, "item");
        C16XT c16xt = (C16XT) aLambdaS515S0200000_42.l1;
        PoiStruct poiStruct2 = (PoiStruct) aLambdaS515S0200000_42.l0;
        c16xt.getClass();
        boolean z = false;
        if (poiStruct2 != null && (poiStruct = item.LIZ) != null && (str = poiStruct.poiId) != null && StringsKt__StringsJVMKt.equals(str, poiStruct2.poiId, true)) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        String extra;
        NearbyHotRankPoiStruct nearbyHotRankInfo;
        BottomPoiWidget bottomPoiWidget = (BottomPoiWidget) aLambdaS515S0200000_42.l1;
        if (bottomPoiWidget.f != null) {
            String eventType = bottomPoiWidget.getParams().getEventType();
            Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
            PoiBizStruct poiBizStruct = (PoiBizStruct) aLambdaS515S0200000_42.l0;
            if (poiBizStruct != null && (nearbyHotRankInfo = poiBizStruct.getNearbyHotRankInfo()) != null) {
                extra = nearbyHotRankInfo.getExtra();
            } else {
                extra = null;
            }
            C20741615zH.LIZIZ("cityhotspot_bottom_bar_show", eventType, extra, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        ((C16H1) aLambdaS515S0200000_42.l0).w.setValue(RequestStatus.FAIL);
        C16H1 c16h1 = (C16H1) aLambdaS515S0200000_42.l0;
        String strValueOf = String.valueOf(((Throwable) obj).getMessage());
        c16h1.getClass();
        Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
        c16h1.x = strValueOf;
        ((AlbumPageModel) aLambdaS515S0200000_42.l1).LIZIZ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((InterfaceC20706915tg) aLambdaS515S0200000_42.l0).onSuccess();
        } else {
            ((HashMap) aLambdaS515S0200000_42.l1).put("msg", "onFail top clip board");
            C1155670g4Q c1155670g4Q = C1155710g4U.LIZ;
            C1155710g4U.LIZ(" check clipboard permission", (HashMap) aLambdaS515S0200000_42.l1);
            ((InterfaceC20706915tg) aLambdaS515S0200000_42.l0).onFail();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        BusinessQRShareDialog businessQRShareDialog = (BusinessQRShareDialog) aLambdaS515S0200000_42.l1;
        Activity activity = businessQRShareDialog.context;
        final ALambdaS567S0200000_42 aLambdaS567S0200000_42 = new ALambdaS567S0200000_42(businessQRShareDialog, (InterfaceC1094210eTI) aLambdaS515S0200000_42.l0, 45);
        AFLambdaS340S0000000_42 onRequestStoragePermissionFail = AFLambdaS340S0000000_42.get$arr$(264);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(onRequestStoragePermissionFail, "onRequestStoragePermissionFail");
        UGPermissionsCert.LIZ.getClass();
        UGFileUtilsKt.doWithStoragePermission(activity, UGPermissionsCert.LJ, new OnPermissionResult() { // from class: X.15sf
            @Override // com.bytedance.android.ug.OnPermissionResult
            public final void onSuccess() {
                aLambdaS567S0200000_42.invoke();
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ShareAppJumpUtils.LIZ(ShareManager.inst().getShareItem(((LinkShareChannel) aLambdaS515S0200000_42.l1).a.key()), (Context) aLambdaS515S0200000_42.l0, C20657915lm.LIZ(), true);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("shareLink success, linkDesc: ");
        sb.append(it);
        CrashlyticsWrapper.log(4, "LinkOutWrapChannel", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        AnchorTransData value;
        PoiStruct poiStruct = (PoiStruct) obj;
        ((JxReeditAnchorPublishExtension) aLambdaS515S0200000_42.l1).LIZLLL();
        if (poiStruct != null && (value = ((ExtensionMisc) aLambdaS515S0200000_42.l0).getExtensionDataRepo().getUpdateAnchor().getValue()) != null && value.getBusinessType() == AnchorBusinessType.JINGXUAN_ANCHOR.getTYPE()) {
            ((ExtensionMisc) aLambdaS515S0200000_42.l0).getExtensionDataRepo().getUpdateAnchor().setValue(null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            ExtensionDataRepo extensionDataRepo = (ExtensionDataRepo) aLambdaS515S0200000_42.l0;
            MicroAppPublishExtension microAppPublishExtension = (MicroAppPublishExtension) aLambdaS515S0200000_42.l1;
            boolean zBooleanValue = bool.booleanValue();
            if (Intrinsics.areEqual(extensionDataRepo.getAnchorForceDisable().getValue(), Boolean.FALSE)) {
                microAppPublishExtension.LIZIZ(zBooleanValue);
            } else {
                microAppPublishExtension.LIZIZ(false);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        List<C20581015Yn> value;
        MutableLiveData<List<C20581015Yn>> mutableLiveDataBl1;
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C20581015Yn c20581015Yn = (C20581015Yn) aLambdaS515S0200000_42.l0;
        if (c20581015Yn instanceof C15YB) {
            ((C15YB) c20581015Yn).LJIIIIZZ = it;
        } else if (c20581015Yn instanceof C15YJ) {
            ((C15YJ) c20581015Yn).LIZLLL = it;
        }
        ((LiveFlashNewFragment) aLambdaS515S0200000_42.l1).checkInputValidAndUpdate(false, false);
        LiveFlashNewFragment liveFlashNewFragment = (LiveFlashNewFragment) aLambdaS515S0200000_42.l1;
        C15YU c15yu = liveFlashNewFragment.flashHelper;
        if (c15yu != null) {
            LiveFlashViewModel viewModel = liveFlashNewFragment.getViewModel();
            if (viewModel != null && (mutableLiveDataBl1 = viewModel.bl1()) != null) {
                value = mutableLiveDataBl1.getValue();
            } else {
                value = null;
            }
            c15yu.LJFF(value);
        }
        LiveFlashNewFragment.updateListView$default((LiveFlashNewFragment) aLambdaS515S0200000_42.l1, null, 1, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        Integer numValueOf;
        JSONObject jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull((String) obj);
        if (jSONObjectOrNull != null && (numValueOf = Integer.valueOf(jSONObjectOrNull.optInt("status_code"))) != null && numValueOf.intValue() == 0) {
            FetchActionHandler fetchActionHandler = (FetchActionHandler) aLambdaS515S0200000_42.l1;
            C20562215Rh c20562215Rh = (C20562215Rh) aLambdaS515S0200000_42.l0;
            SlcCommonAction slcCommonAction = (SlcCommonAction) ((LinkedHashMap) fetchActionHandler.LJ).get("success");
            if (slcCommonAction != null) {
                fetchActionHandler.LIZ().LIZ(C20562215Rh.LIZ(c20562215Rh, slcCommonAction));
            }
        } else {
            ((FetchActionHandler) aLambdaS515S0200000_42.l1).LJI((C20562215Rh) aLambdaS515S0200000_42.l0);
        }
        Disposable disposable = ((FetchActionHandler) aLambdaS515S0200000_42.l1).LJI;
        if (disposable != null) {
            disposable.dispose();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        Map<String, String> map;
        Map<? extends String, ? extends String> selectedSku = (Map) obj;
        Intrinsics.checkNotNullParameter(selectedSku, "selectedSku");
        BaseCommentLogic baseCommentLogic = ((CommentTitleUI) aLambdaS515S0200000_42.l1).a;
        if (baseCommentLogic != null) {
            C15RP c15rp = baseCommentLogic.LIZLLL;
            if (c15rp != null && (map = c15rp.LIZLLL) != null) {
                ((LinkedHashMap) map).clear();
                map.putAll(selectedSku);
            }
            C15RP c15rp2 = baseCommentLogic.LIZLLL;
            if (c15rp2 != null) {
                FetchFrom fetchFrom = FetchFrom.SKU_SWITCH;
                FetchFrom.monitorInteractionStart$default(fetchFrom, false, 1, null);
                c15rp2.LJ(fetchFrom);
            }
        }
        if (!selectedSku.isEmpty()) {
            ECToast eCToast = ECToast.INSTANCE;
            FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS515S0200000_42.l0;
            eCToast.showToast(fragmentActivity, ResourceHelper.Companion.getString(fragmentActivity, R.string.__res_0x7f11191d, new Object[0]), null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        DuxButton duxButton = (DuxButton) obj;
        Intrinsics.checkNotNullParameter(duxButton, "<this>");
        Activity activity = (Activity) aLambdaS515S0200000_42.l0;
        Number linkGrade = ((InterfaceC21314318Mo) aLambdaS515S0200000_42.l1).getLinkGrade();
        boolean zAreEqual = Intrinsics.areEqual((Object) linkGrade, (Object) 0);
        int i = R.color.TextPrimary;
        if (!zAreEqual) {
            if (Intrinsics.areEqual((Object) linkGrade, (Object) 1)) {
                i = R.color.__res_0x7f060156;
            } else if (Intrinsics.areEqual((Object) linkGrade, (Object) 2)) {
                i = R.color.__res_0x7f0611af;
            } else if (Intrinsics.areEqual((Object) linkGrade, (Object) 3)) {
                i = R.color.__res_0x7f060198;
            }
        }
        duxButton.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, i));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        List<C20581015Yn> value;
        MutableLiveData<List<C20581015Yn>> mutableLiveDataBl1;
        List<String> it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C15YB c15yb = (C15YB) aLambdaS515S0200000_42.l0;
        c15yb.getClass();
        c15yb.LJIILL = it;
        ((C15YB) aLambdaS515S0200000_42.l0).LJIIIIZZ = CollectionsKt___CollectionsKt.joinToString$default(it, "，", null, null, 0, null, null, 62, null);
        ((LiveFlashNewFragment) aLambdaS515S0200000_42.l1).checkInputValidAndUpdate(false, false);
        LiveFlashNewFragment liveFlashNewFragment = (LiveFlashNewFragment) aLambdaS515S0200000_42.l1;
        C15YU c15yu = liveFlashNewFragment.flashHelper;
        if (c15yu != null) {
            LiveFlashViewModel viewModel = liveFlashNewFragment.getViewModel();
            if (viewModel != null && (mutableLiveDataBl1 = viewModel.bl1()) != null) {
                value = mutableLiveDataBl1.getValue();
            } else {
                value = null;
            }
            c15yu.LJFF(value);
        }
        LiveFlashNewFragment.updateListView$default((LiveFlashNewFragment) aLambdaS515S0200000_42.l1, null, 1, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        Pair pair = (Pair) obj;
        Intrinsics.checkNotNullParameter(pair, "<name for destructuring parameter 0>");
        Object second = pair.getSecond();
        Object obj2 = aLambdaS515S0200000_42.l0;
        boolean zBooleanValue = false;
        Object[] objArr = {obj2, second};
        SynckerImpl.SyncTransformer syncTransformer = (SynckerImpl.SyncTransformer) aLambdaS515S0200000_42.l1;
        if (ArraysKt___ArraysKt.filterNotNull(objArr).size() == 2) {
            Function2<? super V, ? super V1, Boolean> function2 = ((C15F8) syncTransformer.b).LIZIZ;
            Intrinsics.checkNotNull(obj2);
            Intrinsics.checkNotNull(second);
            Boolean boolValueOf = Boolean.valueOf(function2.invoke(obj2, second).booleanValue());
            if (boolValueOf != null) {
                zBooleanValue = boolValueOf.booleanValue();
            }
        }
        return Boolean.valueOf(zBooleanValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        Boolean bool = (Boolean) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("displayQRCode, from remote finish,ret=");
        sb.append(bool);
        C20670515no.LIZIZ(StringBuilderCache.release(sb));
        if (bool.booleanValue()) {
            ((ImageTokenQRCodeViewModel) aLambdaS515S0200000_42.l1).getClass();
            if (PermissionUtils.checkExternalStoragePermission(AppContextManager.INSTANCE.getApplicationContext()) == 0) {
                ImageTokenQRCodeViewModel imageTokenQRCodeViewModel = (ImageTokenQRCodeViewModel) aLambdaS515S0200000_42.l1;
                imageTokenQRCodeViewModel.cl1(new ALambdaS515S0200000_42(imageTokenQRCodeViewModel, (UrlModel) aLambdaS515S0200000_42.l0, 32));
                return Unit.INSTANCE;
            }
            ((ImageTokenQRCodeViewModel) aLambdaS515S0200000_42.l1).bl1(2);
        } else {
            ((ImageTokenQRCodeViewModel) aLambdaS515S0200000_42.l1).bl1(3);
        }
        ((ImageTokenQRCodeViewModel) aLambdaS515S0200000_42.l1).Yk1((UrlModel) aLambdaS515S0200000_42.l0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r8v0, types: [com.ss.android.ugc.aweme.bizlogic.diffusion.sharereflow.profile.ShareProfileLinkSnackBarLauncher$copyLink$1] */
    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C556350Ll8 c556350Ll8 = C556350Ll8.LIZ;
        C1018403rn c1018403rn = (C1018403rn) aLambdaS515S0200000_42.l0;
        c556350Ll8.getClass();
        C20662215mT c20662215mT = null;
        UserSharePackage userSharePackageLJIILLIIL = ShareUtilImpl.LJJJLIIL().LJIILLIIL(c1018403rn.LIZ, c1018403rn.LIZJ, null, null);
        if (userSharePackageLJIILLIIL == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("userSharePackage is null, uid=");
            sb.append(c1018403rn.LIZJ.getUid());
            sb.append(", nickname=");
            sb.append(c1018403rn.LIZJ.getNickname());
            EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb));
        } else {
            int i = 4;
            new LinkSharePlatformAction(i, userSharePackageLJIILLIIL, c20662215mT, new ShareLinkParams() { // from class: com.ss.android.ugc.aweme.bizlogic.diffusion.sharereflow.profile.ShareProfileLinkSnackBarLauncher$copyLink$1
                @Override // com.ss.android.ugc.aweme.share.ShareLinkParams
                public final Integer LJIILLIIL() {
                    return Integer.valueOf(R.string.__res_0x7f117593);
                }

                @Override // com.ss.android.ugc.aweme.share.ShareLinkParams
                public final boolean LJIIIIZZ() {
                    Lazy<Map<String, String>> lazy = LinkSharePlatformAction.h;
                    return !RelationService.INSTANCE.shouldShowShowShareHint();
                }

                @Override // com.ss.android.ugc.aweme.share.ShareLinkParams
                public final HashMap<String, String> LJIIL(SharePackage sharePackage) {
                    Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                    HashMap<String, String> map = new HashMap<>();
                    map.put("share_entry", "profile_screenshot");
                    return map;
                }
            }, i).execute(c1018403rn.LIZ, userSharePackageLJIILLIIL);
        }
        C556350Ll8.LIZ("click", ((C1018403rn) aLambdaS515S0200000_42.l0).LIZJ.getUid());
        DuxPopupNotice popupNoticeDelegate = ((DuxPopupNotice.Builder) aLambdaS515S0200000_42.l1).getPopupNoticeDelegate();
        if (popupNoticeDelegate != null) {
            popupNoticeDelegate.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        DuxButton duxButton = (DuxButton) obj;
        Intrinsics.checkNotNullParameter(duxButton, "<this>");
        duxButton.setText(C20692615rN.LIZ().LIZJ());
        duxButton.setTypeface(duxButton.getTypeface(), 0);
        duxButton.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(((C1018403rn) aLambdaS515S0200000_42.l0).LIZ, R.color.__res_0x7f0601f4));
        ViewExtensionFunctionsKt.onDebounceClick(500L, duxButton, new ALambdaS515S0200000_42((C1018403rn) aLambdaS515S0200000_42.l0, (DuxPopupNotice.Builder) aLambdaS515S0200000_42.l1, 34));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        MutableLiveData<Boolean> mutableLiveData;
        Context context;
        if (((Boolean) obj).booleanValue()) {
            AggrTopBarSwitchPresenter aggrTopBarSwitchPresenter = (AggrTopBarSwitchPresenter) aLambdaS515S0200000_42.l1;
            ShoppingAIGuideAggrFragmentViewModel shoppingAIGuideAggrFragmentViewModel = (ShoppingAIGuideAggrFragmentViewModel) aLambdaS515S0200000_42.l0;
            if (aggrTopBarSwitchPresenter.LIZIZ == null && (context = shoppingAIGuideAggrFragmentViewModel.Yk1().getContext()) != null) {
                ViewGroup viewGroup = aggrTopBarSwitchPresenter.LIZ;
                if (viewGroup != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
                }
                C20738215yj c20738215yj = new C20738215yj(context);
                aggrTopBarSwitchPresenter.LIZIZ = c20738215yj;
                c20738215yj.LIZ((List) shoppingAIGuideAggrFragmentViewModel.g.getValue(), shoppingAIGuideAggrFragmentViewModel, new ALambdaS979S0100000_42(shoppingAIGuideAggrFragmentViewModel, 21));
                ViewGroup viewGroup2 = aggrTopBarSwitchPresenter.LIZ;
                if (viewGroup2 != null) {
                    viewGroup2.addView(aggrTopBarSwitchPresenter.LIZIZ);
                }
            }
            C20738215yj c20738215yj2 = aggrTopBarSwitchPresenter.LIZIZ;
            if (c20738215yj2 != null) {
                if (c20738215yj2.getVisibility() == 0) {
                    c20738215yj2.LIZIZ();
                } else {
                    ShoppingGuideActivityViewModel shoppingGuideActivityViewModelLIZ = C1641606Od.LIZ(c20738215yj2.getContext());
                    if (shoppingGuideActivityViewModelLIZ != null && (mutableLiveData = shoppingGuideActivityViewModelLIZ.e) != null) {
                        mutableLiveData.setValue(Boolean.TRUE);
                    }
                    c20738215yj2.setVisibility(0);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        List<C20581015Yn> value;
        MutableLiveData<List<C20581015Yn>> mutableLiveDataBl1;
        String str = (String) obj;
        Intrinsics.checkNotNullParameter(str, "str");
        C15YB c15yb = (C15YB) aLambdaS515S0200000_42.l0;
        c15yb.LJIIIIZZ = str;
        List<String> listListOf = CollectionsKt__CollectionsJVMKt.listOf(str);
        Intrinsics.checkNotNullParameter(listListOf, "<set-?>");
        c15yb.LJIILL = listListOf;
        ((LiveFlashNewFragment) aLambdaS515S0200000_42.l1).checkInputValidAndUpdate(false, false);
        LiveFlashNewFragment liveFlashNewFragment = (LiveFlashNewFragment) aLambdaS515S0200000_42.l1;
        C15YU c15yu = liveFlashNewFragment.flashHelper;
        if (c15yu != null) {
            LiveFlashViewModel viewModel = liveFlashNewFragment.getViewModel();
            if (viewModel != null && (mutableLiveDataBl1 = viewModel.bl1()) != null) {
                value = mutableLiveDataBl1.getValue();
            } else {
                value = null;
            }
            c15yu.LJFF(value);
        }
        LiveFlashNewFragment.updateListView$default((LiveFlashNewFragment) aLambdaS515S0200000_42.l1, null, 1, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        DmtTextView dmtTextView;
        int iIntValue = ((Number) obj).intValue();
        List<PoiTagRateGradeStruct> rateGrade = ((PoiAwemeTagRateCardStruct) aLambdaS515S0200000_42.l0).getRateGrade();
        Object obj2 = null;
        if (rateGrade != null) {
            Iterator<T> it = rateGrade.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((PoiTagRateGradeStruct) next).type == iIntValue) {
                    obj2 = next;
                    break;
                }
            }
            PoiTagRateGradeStruct poiTagRateGradeStruct = (PoiTagRateGradeStruct) obj2;
            if (poiTagRateGradeStruct != null && AnonymousClass1618.LIZLLL(((PoiAwemeTagRateCardStruct) aLambdaS515S0200000_42.l0).getExpGroups()) && (dmtTextView = ((FeedPoiCommentCardPresenter) aLambdaS515S0200000_42.l1).y) != null) {
                dmtTextView.setText(poiTagRateGradeStruct.text);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        DmtTextView dmtTextView;
        int iIntValue = ((Number) obj).intValue();
        List<PoiTagRateGradeStruct> rateGrade = ((PoiAwemeTagRateCardStruct) aLambdaS515S0200000_42.l0).getRateGrade();
        if (rateGrade != null) {
            Iterator<T> it = rateGrade.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((PoiTagRateGradeStruct) next).type == iIntValue) {
                    if (next != null) {
                        ((FeedPoiCommentCardPresenter) aLambdaS515S0200000_42.l1).H.invoke(next);
                        if (AnonymousClass1618.LIZLLL(((PoiAwemeTagRateCardStruct) aLambdaS515S0200000_42.l0).getExpGroups()) && (dmtTextView = ((FeedPoiCommentCardPresenter) aLambdaS515S0200000_42.l1).y) != null) {
                            dmtTextView.setText("");
                        }
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        StreakLabelVM streakLabelVM;
        C15NB it = (C15NB) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(it.h, ((C15NY) aLambdaS515S0200000_42.l0).LIZIZ)) {
            C1748600vUl c1748600vUl = C1748600vUl.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SRootUI: bindV1 state");
            sb.append(it.a);
            C1748600vUl.LJFF(c1748600vUl, StringBuilderCache.release(sb), ((C15NY) aLambdaS515S0200000_42.l0).LIZIZ, 4);
            StreakLabelUI streakLabelUI = (StreakLabelUI) aLambdaS515S0200000_42.l1;
            StreakLabelVM streakLabelVM2 = streakLabelUI.LIZJ;
            if (streakLabelVM2 != null) {
                C15NV noStreakChangecCallback = streakLabelUI.LJIJJ;
                Intrinsics.checkNotNullParameter(noStreakChangecCallback, "noStreakChangecCallback");
                ConcurrentHashMap<String, ConcurrentHashSet<C15NF>> concurrentHashMap = StreakDataRepository.LIZ;
                StreakDataRepository.LJIIIIZZ(streakLabelVM2.LIZ.LIZIZ, noStreakChangecCallback, false);
            }
            if (it.a != StreakState.LIGHT_DOWN && (streakLabelVM = ((StreakLabelUI) aLambdaS515S0200000_42.l1).LIZJ) != null) {
                ((StreakLabelUI) aLambdaS515S0200000_42.l1).LJFF(streakLabelVM.LIZIZ(it));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        C15IV c15iv = (C15IV) obj;
        Map<String, Map<String, Long>> map = C20551015Mz.LIZ;
        Map<String, Long> map2 = map.get(((StreakDataSource) aLambdaS515S0200000_42.l0).getSource());
        if (map2 != null) {
            map2.put(((Conversation) aLambdaS515S0200000_42.l1).getConversationId(), c15iv.LIZ());
        }
        C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
        String source = ((StreakDataSource) aLambdaS515S0200000_42.l0).getSource();
        Map<String, Long> map3 = map.get(((StreakDataSource) aLambdaS515S0200000_42.l0).getSource());
        c1754050vdYLJ.getClass();
        try {
            String strLJIIJJI = GsonUtil.LJIIJJI(map3);
            Keva keva = c1754050vdYLJ.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("key_streak_light_report_freq");
            sb.append(source);
            keva.storeString(StringBuilderCache.release(sb), strLJIIJJI);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.ims", "sestr16ligrfre1ma", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.e("setStreakLightReportFreqMap error:", e);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        final com.ss.android.ugc.aweme.location.permission.BottomBar bottomBar = (com.ss.android.ugc.aweme.location.permission.BottomBar) aLambdaS515S0200000_42.l1;
        Activity activity = (Activity) aLambdaS515S0200000_42.l0;
        bottomBar.getClass();
        IPoiService iPoiServiceLLJJJJLIIL = PoiServiceImpl.LLJJJJLIIL();
        Cert cert = bottomBar.LIZIZ;
        String str = bottomBar.LIZ;
        C15LU c15lu = new C15LU() { // from class: X.15Ld
            @Override // X.C15LU
            public final void onPermissionGranted() {
                InterfaceC20546415Lf interfaceC20546415Lf = bottomBar.LJ;
                if (interfaceC20546415Lf != null) {
                    interfaceC20546415Lf.onPermissionGranted();
                }
            }

            @Override // X.C15LU
            public void onPermissionEvent(int i, String str2) {
                C20546815Lj.onPermissionEvent(this, i, str2);
            }

            @Override // X.C15LU
            public final void LIZ(int i, String errorMsg) {
                Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                InterfaceC20546415Lf interfaceC20546415Lf = bottomBar.LJ;
                if (interfaceC20546415Lf != null) {
                    interfaceC20546415Lf.onPermissionDenied();
                }
            }
        };
        boolean zIsLocationPermissionsGranted = SimpleLocationHelper.Companion.isLocationPermissionsGranted();
        C15LT c15lt = new C15LT();
        c15lt.LJII = true;
        C15LZ c15lz = new C15LZ(null, null, null, null);
        c15lz.LJ = true;
        C20545915La c20545915La = new C20545915La(true, zIsLocationPermissionsGranted, c15lt, c15lz);
        String str2 = bottomBar.LJII;
        if (str2 != null) {
            c20545915La.LJI = str2;
        }
        c20545915La.LJFF = GuideViewType.BOTTOM_BAR;
        c20545915La.LJ = true;
        iPoiServiceLLJJJJLIIL.LJJJJL(activity, cert, str, c15lu, c20545915La, Boolean.FALSE);
        ((com.ss.android.ugc.aweme.location.permission.BottomBar) aLambdaS515S0200000_42.l1).LIZ(false);
        com.ss.android.ugc.aweme.location.permission.BottomBar bottomBar2 = (com.ss.android.ugc.aweme.location.permission.BottomBar) aLambdaS515S0200000_42.l1;
        C15LY.LIZ("location_float_guide_bar_click", bottomBar2.LIZ, "open", bottomBar2.LJII);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        PoiUgcFeedItem poiUgcFeedItemLIZJ;
        C1015880cQx with = (C1015880cQx) obj;
        Intrinsics.checkNotNullParameter(with, "$this$with");
        View view = (View) aLambdaS515S0200000_42.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("c9108.d");
        PoiUgcFlowFeedView poiUgcFlowFeedView = (PoiUgcFlowFeedView) aLambdaS515S0200000_42.l1;
        C1909120zff model = poiUgcFlowFeedView.getModel();
        if (model != null) {
            poiUgcFeedItemLIZJ = model.LIZJ();
        } else {
            poiUgcFeedItemLIZJ = null;
        }
        sb.append(poiUgcFlowFeedView.LJJLJLI(poiUgcFeedItemLIZJ));
        sb.append("_morecontent");
        C1015880cQx.LIZ(with, view, StringBuilderCache.release(sb), false, false, 24);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        PoiUgcFeedItem poiUgcFeedItemLIZJ;
        String avatarFrameCenterUrl;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        PoiUgcFlowFeedView poiUgcFlowFeedView = (PoiUgcFlowFeedView) aLambdaS515S0200000_42.l1;
        Context context = it.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        PoiUgcFeedItem poiUgcFeedItem = (PoiUgcFeedItem) aLambdaS515S0200000_42.l0;
        poiUgcFlowFeedView.getClass();
        UserInfo userInfo = poiUgcFeedItem.getUserInfo();
        if (userInfo != null && (avatarFrameCenterUrl = userInfo.getAvatarFrameCenterUrl()) != null) {
            SmartRouter.buildRoute(context, avatarFrameCenterUrl).open();
        }
        C1909120zff model = poiUgcFlowFeedView.getModel();
        if (model != null) {
            poiUgcFeedItemLIZJ = model.LIZJ();
        } else {
            poiUgcFeedItemLIZJ = null;
        }
        Map<String, String> mapBuilder = poiUgcFlowFeedView.LJJLIIIJJIZ(poiUgcFeedItemLIZJ).builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("comment_head_decoration_click", mapBuilder);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        String string;
        long jLongValue = ((Number) obj).longValue();
        CommentInteractiveView commentInteractiveView = (CommentInteractiveView) aLambdaS515S0200000_42.l1;
        TextView textView = commentInteractiveView.f;
        if (jLongValue > 0) {
            string = String.valueOf(jLongValue);
        } else {
            ResourceHelper.Companion companion = ResourceHelper.Companion;
            Context context = commentInteractiveView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            string = companion.getString(context, R.string.__res_0x7f11276b, new Object[0]);
        }
        textView.setText(string);
        ReplyData replyData = ((CommentNodeVO) aLambdaS515S0200000_42.l0).getReplyData();
        if (replyData != null) {
            replyData.setCount(Long.valueOf(jLongValue));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) throws Resources.NotFoundException {
        PoiAlbumTagLayout poiAlbumTagLayout;
        int iIntValue = ((Number) obj).intValue();
        ScrollFlexViewPager scrollFlexViewPager = ((C16H2) aLambdaS515S0200000_42.l1).e;
        if (scrollFlexViewPager != null) {
            scrollFlexViewPager.setCurrentItem(iIntValue, false);
        }
        String tabId = ((TabInfo) ((List) aLambdaS515S0200000_42.l0).get(iIntValue)).getTabId();
        if (tabId == null) {
            tabId = "";
        }
        EventBusWrapper.post(new C470470IQg(tabId));
        if (!((C16H2) aLambdaS515S0200000_42.l1).uV() && (poiAlbumTagLayout = ((C16H2) aLambdaS515S0200000_42.l1).d) != null) {
            poiAlbumTagLayout.LJI(false);
        }
        C16H2 c16h2 = (C16H2) aLambdaS515S0200000_42.l1;
        c16h2.o = 0;
        c16h2.p = 0;
        c16h2.q = 0;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) throws IOException {
        String cacheDirPath = FileUtils.getCacheDirPath((Context) aLambdaS515S0200000_42.l0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(cacheDirPath);
        sb.append("/temp_screen.png");
        String strRelease = StringBuilderCache.release(sb);
        FileOutputStream fileOutputStream = new FileOutputStream(strRelease);
        ((Bitmap) obj).compress(Bitmap.CompressFormat.PNG, 50, fileOutputStream);
        fileOutputStream.close();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("douyin_");
        sb2.append(System.currentTimeMillis());
        sb2.append(".png");
        FileAdapterUtils.LJJ((Context) aLambdaS515S0200000_42.l0, strRelease, StringBuilderCache.release(sb2), null, null, false);
        DuxToast.showToast((Context) aLambdaS515S0200000_42.l0, "保存成功", R.drawable.__res_0x7f0832ce);
        ((LiveSaveSubscribeImageChannel) aLambdaS515S0200000_42.l1).d.clear();
        ((LiveSaveSubscribeImageChannel) aLambdaS515S0200000_42.l1).c.onSuccess("generate_image", "screenshot");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$89(kotlin.jvm.internal.ALambdaS515S0200000_42 r4, java.lang.Object r5) {
        /*
            com.ss.android.ugc.aweme.services.publish.AnchorTransData r5 = (com.ss.android.ugc.aweme.services.publish.AnchorTransData) r5
            java.lang.Object r0 = r4.l1
            com.ss.android.ugc.aweme.shortvideo.ui.AnchorPublishExtension r0 = (com.ss.android.ugc.aweme.shortvideo.ui.AnchorPublishExtension) r0
            boolean r0 = r0.LJIIZILJ()
            if (r0 == 0) goto L4f
            java.lang.Object r0 = r4.l0
            com.ss.android.ugc.aweme.services.publish.ExtensionMisc r0 = (com.ss.android.ugc.aweme.services.publish.ExtensionMisc) r0
            com.ss.android.ugc.aweme.services.publish.ExtensionDataRepo r0 = r0.getExtensionDataRepo()
            androidx.lifecycle.MutableLiveData r0 = r0.isPoiAdd()
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 != 0) goto L3a
            java.lang.Object r0 = r4.l0
            com.ss.android.ugc.aweme.services.publish.ExtensionMisc r0 = (com.ss.android.ugc.aweme.services.publish.ExtensionMisc) r0
            com.ss.android.ugc.aweme.services.publish.ExtensionDataRepo r0 = r0.getExtensionDataRepo()
            androidx.lifecycle.MutableLiveData r0 = r0.isPoiGoodsAdd()
            java.lang.Object r0 = r0.getValue()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L4f
        L3a:
            java.lang.Object r3 = r4.l1
            com.ss.android.ugc.aweme.shortvideo.ui.AnchorPublishExtension r3 = (com.ss.android.ugc.aweme.shortvideo.ui.AnchorPublishExtension) r3
            kotlin.jvm.internal.ALambdaS316S0300000_42 r2 = new kotlin.jvm.internal.ALambdaS316S0300000_42
            java.lang.Object r1 = r4.l0
            com.ss.android.ugc.aweme.services.publish.ExtensionMisc r1 = (com.ss.android.ugc.aweme.services.publish.ExtensionMisc) r1
            r0 = 14
            r2.<init>(r3, r1, r5, r0)
            r3.LJJ(r2)
        L4c:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L4f:
            java.lang.Object r0 = r4.l1
            com.ss.android.ugc.aweme.shortvideo.ui.AnchorPublishExtension r0 = (com.ss.android.ugc.aweme.shortvideo.ui.AnchorPublishExtension) r0
            android.view.View r1 = r0.q
            if (r1 == 0) goto L5c
            r0 = 8
            r1.setVisibility(r0)
        L5c:
            java.lang.Object r0 = r4.l0
            com.ss.android.ugc.aweme.services.publish.ExtensionMisc r0 = (com.ss.android.ugc.aweme.services.publish.ExtensionMisc) r0
            com.ss.android.ugc.aweme.services.publish.ExtensionDataRepo r0 = r0.getExtensionDataRepo()
            com.ss.android.ugc.aweme.utils.AnchorUpdater r0 = r0.getUpdateAnchor()
            r0.setValue(r5)
            goto L4c
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS515S0200000_42.invoke$89(kotlin.jvm.internal.ALambdaS515S0200000_42, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        PayFooterVisibleChecker payFooterVisibleChecker = (PayFooterVisibleChecker) aLambdaS515S0200000_42.l1;
        View view = (View) aLambdaS515S0200000_42.l0;
        if (payFooterVisibleChecker.LIZIZ.LJIJJLI()) {
            int width = view.getWidth();
            int height = view.getHeight();
            int i = payFooterVisibleChecker.LJI;
            int i2 = payFooterVisibleChecker.LJII;
            Rect rect = new Rect(i, i2, width + i, height + i2);
            if (rect.isEmpty()) {
                payFooterVisibleChecker.LIZJ.LJIJI(2, rect);
            } else {
                Rect rect2 = payFooterVisibleChecker.LJ;
                if (rect.left < rect2.left || rect.top < rect2.top || rect.right > rect2.right || rect.bottom > rect2.bottom) {
                    payFooterVisibleChecker.LIZJ.LJIJI(1, rect);
                }
            }
        } else {
            payFooterVisibleChecker.LIZJ.LJIJI(0, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        List<PushGuideSelection> selections;
        PushGuideSelection pushGuideSelection;
        List<PushGuideGroups> pushGroups;
        PushGuideGroups pushGuideGroups;
        int iIntValue = ((Number) obj).intValue();
        PushGuideMessage pushGuideMessage = ((OptionUnionDialogFragment) aLambdaS515S0200000_42.l1).pushGuideMessage;
        if (pushGuideMessage != null && (selections = pushGuideMessage.getSelections()) != null && (pushGuideSelection = selections.get(iIntValue)) != null && (pushGroups = pushGuideSelection.getPushGroups()) != null && (pushGuideGroups = pushGroups.get(0)) != null) {
            OptionUnionDialogFragment optionUnionDialogFragment = (OptionUnionDialogFragment) aLambdaS515S0200000_42.l1;
            View view = (View) aLambdaS515S0200000_42.l0;
            DmtTextView dmtTextView = optionUnionDialogFragment.mPushTitle;
            RemoteImageView remoteImageView = null;
            if (dmtTextView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPushTitle");
                dmtTextView = null;
            }
            dmtTextView.setText(pushGuideGroups.getPushTitle());
            DmtTextView dmtTextView2 = optionUnionDialogFragment.mPushContent;
            if (dmtTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPushContent");
                dmtTextView2 = null;
            }
            dmtTextView2.setText(pushGuideGroups.getPushContent());
            if (view.getContext() != null) {
                RemoteImageView remoteImageView2 = optionUnionDialogFragment.mPushAvatar;
                if (remoteImageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPushAvatar");
                } else {
                    remoteImageView = remoteImageView2;
                }
                remoteImageView.setImageURI(pushGuideGroups.getAvatarUrl());
            }
        }
        ((OptionUnionDialogFragment) aLambdaS515S0200000_42.l1).setSelectionType();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        UIProgressDialog uIProgressDialog = ((C16MZ) aLambdaS515S0200000_42.l1).e;
        if (uIProgressDialog != null) {
            uIProgressDialog.dismiss();
        }
        ToastUtil.centerToast(R.string.__res_0x7f11adcf);
        C16MZ c16mz = (C16MZ) aLambdaS515S0200000_42.l1;
        C16MX c16mx = (C16MX) aLambdaS515S0200000_42.l0;
        c16mz.getClass();
        C11HX c11hx = new C11HX();
        String anchorId = c16mx.LJIIJJI().LIZ();
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        ((HashMap) c11hx.LIZ).put("anchor_id", anchorId);
        String roomId = c16mx.LJFF();
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        ((HashMap) c11hx.LIZ).put("room_id", roomId);
        String commodityId = c16mx.LJIIJJI().LIZIZ();
        Intrinsics.checkNotNullParameter(commodityId, "commodityId");
        ((HashMap) c11hx.LIZ).put("commodity_id", commodityId);
        String commodityType = String.valueOf(c16mx.LJIIJJI().LIZJ());
        Intrinsics.checkNotNullParameter(commodityType, "commodityType");
        ((HashMap) c11hx.LIZ).put("commodity_type", commodityType);
        String isECom = c16mx.LJIIJJI().LJI();
        Intrinsics.checkNotNullParameter(isECom, "isECom");
        ((HashMap) c11hx.LIZ).put("is_ecom", isECom);
        String videoId = c16mx.LJIILIIL();
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        ((HashMap) c11hx.LIZ).put("video_id", videoId);
        String pageName = c16mx.LJIIJJI().LJ();
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        ((HashMap) c11hx.LIZ).put("page_name", pageName);
        String sourcePage = c16mx.LJIIJJI().LJFF();
        Intrinsics.checkNotNullParameter(sourcePage, "sourcePage");
        ((HashMap) c11hx.LIZ).put("source_page", sourcePage);
        C20803516Mc c20803516Mc = new C20803516Mc("livesdk_product_video_save_fail", c11hx.LIZ);
        C2359291HGy.LIZLLL().sendLog(c20803516Mc.LIZ, c20803516Mc.LIZIZ, new Object[0]);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        String str;
        C0DXR commentDiggData = (C0DXR) obj;
        Intrinsics.checkNotNullParameter(commentDiggData, "commentDiggData");
        ((NewCommentGalleryViewer) aLambdaS515S0200000_42.l1).getViewModel().LJIJI(((CommentNodeVO) aLambdaS515S0200000_42.l0).isSameComment(), (CommentNodeVO) aLambdaS515S0200000_42.l0);
        ((NewCommentGalleryViewer) aLambdaS515S0200000_42.l1).getCommentGalleryIndicator().W4(commentDiggData.LIZJ, commentDiggData.LIZIZ);
        ((CommentNodeVO) aLambdaS515S0200000_42.l0).setLiked(commentDiggData.LIZIZ);
        ((CommentNodeVO) aLambdaS515S0200000_42.l0).setLikes(commentDiggData.LIZJ);
        C15UM c15um = C15UM.LIZ;
        CommentNodeVO commentNodeVO = (CommentNodeVO) aLambdaS515S0200000_42.l0;
        Context context = ((NewCommentGalleryViewer) aLambdaS515S0200000_42.l1).getContext();
        if (((NewCommentGalleryViewer) aLambdaS515S0200000_42.l1).getViewModel().LJIIL()) {
            str = "pic";
        } else {
            str = "list";
        }
        c15um.getClass();
        C15UM.LIZIZ(commentNodeVO, context, str, true);
        C0D3C c0d3c = C0D3C.LIZ;
        CommentParams commentParamsLJI = ((NewCommentGalleryViewer) aLambdaS515S0200000_42.l1).getViewModel().LJI();
        c0d3c.getClass();
        C0D3C.LIZ(commentParamsLJI);
        Function0<Unit> function0 = ((NewCommentGalleryViewer) aLambdaS515S0200000_42.l1).notifyCommentLikeListener;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        String str;
        String strValueOf;
        String strValueOf2;
        String string;
        C20808016Nv c20808016Nv;
        String str2;
        C20808016Nv c20808016Nv2;
        C16O2 c16o2 = (C16O2) obj;
        DefaultCachePageProvider defaultCachePageProvider = (DefaultCachePageProvider) aLambdaS515S0200000_42.l1;
        InterfaceC1916910zsE context = (InterfaceC1916910zsE) aLambdaS515S0200000_42.l0;
        defaultCachePageProvider.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC20812516Po interfaceC20812516PoLLLZZIL = context.g1().LLLZZIL();
        Pair[] pairArr = new Pair[5];
        if (c16o2 == null) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        pairArr[0] = TuplesKt.to("is_hit", str);
        String str3 = "";
        if (c16o2 == null) {
            strValueOf = "";
        } else {
            strValueOf = String.valueOf(System.currentTimeMillis() - c16o2.LIZJ);
        }
        pairArr[1] = TuplesKt.to("cache_time", strValueOf);
        if (c16o2 == null) {
            strValueOf2 = "";
        } else {
            strValueOf2 = String.valueOf((System.currentTimeMillis() - c16o2.LIZJ) / 60000);
        }
        pairArr[2] = TuplesKt.to("cache_time_in_minutes", strValueOf2);
        if (c16o2 == null || (c20808016Nv2 = c16o2.LIZIZ) == null || (string = Long.valueOf(c20808016Nv2.LIZJ).toString()) == null) {
            string = "";
        }
        pairArr[3] = TuplesKt.to("expire_time", string);
        if (c16o2 != null && (c20808016Nv = c16o2.LIZIZ) != null && (str2 = c20808016Nv.LIZIZ) != null) {
            str3 = str2;
        }
        pairArr[4] = TuplesKt.to("cache_scene", str3);
        interfaceC20812516PoLLLZZIL.LIZIZ("goodsdetail_cache_page_usage", MapsKt__MapsKt.mapOf(pairArr));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        SharePackage it = (SharePackage) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        SharePanelConfig.Builder builder = new SharePanelConfig.Builder();
        ShareProxyService.shareService().injectUniversalConfig(builder, (Activity) aLambdaS515S0200000_42.l0, true);
        C20663015mb c20663015mb = GoodV3WindowSharePackage.a;
        WechatMomentChannel wechatMomentChannel = new WechatMomentChannel();
        GoodV3WindowSharePackage goodV3WindowSharePackage = (GoodV3WindowSharePackage) aLambdaS515S0200000_42.l1;
        c20663015mb.getClass();
        builder.addChannel(C20663015mb.LIZIZ(goodV3WindowSharePackage, wechatMomentChannel));
        builder.addChannel(C20663015mb.LIZIZ((GoodV3WindowSharePackage) aLambdaS515S0200000_42.l1, new WechatChannel()));
        builder.addChannel(C20663015mb.LIZIZ((GoodV3WindowSharePackage) aLambdaS515S0200000_42.l1, new QQChannel()));
        builder.addChannel(C20663015mb.LIZIZ((GoodV3WindowSharePackage) aLambdaS515S0200000_42.l1, new QzoneChannel()));
        builder.addChannel(C20663015mb.LIZIZ((GoodV3WindowSharePackage) aLambdaS515S0200000_42.l1, new WeiboChannel((Activity) aLambdaS515S0200000_42.l0, null, 2, null)));
        builder.setSchemeType(38);
        builder.sharePackage((GoodV3WindowSharePackage) aLambdaS515S0200000_42.l1);
        builder.supportIm(true);
        builder.addSheetAction(new QrCodeSharePlatformAction(38, (GoodV3WindowSharePackage) aLambdaS515S0200000_42.l1, null, 0 == true ? 1 : 0, 12));
        ShareDependService.LIZ.getClass();
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(C1081320e8V.LIZ().LJIIIIZZ((Activity) aLambdaS515S0200000_42.l0, builder.build(), -1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        BaseFamiliarTitleBarForm baseFamiliarTitleBarForm = (BaseFamiliarTitleBarForm) aLambdaS515S0200000_42.l1;
        baseFamiliarTitleBarForm.getClass();
        if (!ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            Keva keva = baseFamiliarTitleBarForm.i;
            String str = BaseFamiliarTitleBarForm.j;
            if (!keva.contains(str) || System.currentTimeMillis() - baseFamiliarTitleBarForm.i.getLong(str, Long.MAX_VALUE) >= TimeUnit.DAYS.toMillis(1L)) {
                List listLIZIZ = FamiliarLeftCornerManager.LIZIZ();
                if (!(listLIZIZ instanceof Collection) || !listLIZIZ.isEmpty()) {
                    Iterator it2 = listLIZIZ.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        if (Intrinsics.areEqual(((C20611215eF) it2.next()).LIZJ, "familiar_ktv")) {
                            IAVExternalFamiliarService iAVExternalFamiliarServiceExternalFamiliarService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).externalFamiliarService();
                            if (iAVExternalFamiliarServiceExternalFamiliarService.disableLivePodcastApi()) {
                                baseFamiliarTitleBarForm.i.storeLong(BaseFamiliarTitleBarForm.j, System.currentTimeMillis());
                                FamiliarLeftCornerManager.LIZJ(true);
                            } else {
                                Task<Boolean> taskIsLiveEnable = iAVExternalFamiliarServiceExternalFamiliarService.isLiveEnable();
                                if (taskIsLiveEnable != null) {
                                    taskIsLiveEnable.continueWith(new AContinuationS687S0100000_42(baseFamiliarTitleBarForm, 4));
                                }
                            }
                        }
                    }
                }
            }
        }
        Keva keva2 = FamiliarLeftCornerManager.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("extensions_entry_has_clicked_");
        sb.append(AccountProxyService.userService().getCurUserId());
        keva2.storeBoolean(StringBuilderCache.release(sb), true);
        C20612115eO.LIZ(true);
        final CornerExtensionsView cornerExtensionsView = (CornerExtensionsView) aLambdaS515S0200000_42.l0;
        TimonTransmit.android_view_View_postDelayed(cornerExtensionsView, new Runnable() { // from class: X.15eP
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                cornerExtensionsView.setDotVisible(FamiliarLeftCornerManager.LIZ());
            }
        }, 100L);
        if (C20611815eL.LIZLLL()) {
            FragmentActivity fragmentActivity = ((BaseFamiliarTitleBarForm) aLambdaS515S0200000_42.l1).a.LIZLLL;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("aweme://studio/create?shoot_way=diary_shoot&enter_method=diary_shoot&enter_from=");
            sb2.append(((BaseFamiliarTitleBarForm) aLambdaS515S0200000_42.l1).a.LIZJ);
            SmartRouter.buildRoute(fragmentActivity, StringBuilderCache.release(sb2)).open();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        Map<?, ?> mapEmptyMap;
        Map<?, ?> mapEmptyMap2;
        Object objCreateFailure;
        Object objCreateFailure2;
        PriceBuilder it = (PriceBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Object obj2 = ((Map) aLambdaS515S0200000_42.l0).get("font_style");
        PriceView priceView = null;
        if (!(obj2 instanceof Map) || (mapEmptyMap = (Map) obj2) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        if (!Intrinsics.areEqual(mapEmptyMap, ((ECLivePriceLabel) aLambdaS515S0200000_42.l1).I4)) {
            ECLivePriceLabel eCLivePriceLabel = (ECLivePriceLabel) aLambdaS515S0200000_42.l1;
            eCLivePriceLabel.I4 = mapEmptyMap;
            try {
                objCreateFailure2 = (C2286201ETv) GsonProtectorUtils.fromJson((Gson) Json.LIZ.getValue(), Json.INSTANCE.toJson(mapEmptyMap), C2286201ETv.class);
                Result.m1866constructorimpl(objCreateFailure2);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.liv.r.wid.bottom_right_kmp.sl.com3.ECLivePriceLabel", "setupPriceLabelByFontStyleMap", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure2 = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure2);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure2);
            if (thM1869exceptionOrNullimpl != null) {
                ECExceptionMonitor.ensureNotReachHere(thM1869exceptionOrNullimpl);
            }
            if (Result.m1872isFailureimpl(objCreateFailure2)) {
                objCreateFailure2 = null;
            }
            C2286201ETv c2286201ETv = (C2286201ETv) objCreateFailure2;
            PriceView priceView2 = eCLivePriceLabel.H4;
            if (priceView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("priceView");
                priceView2 = null;
            }
            priceView2.updatePrice(new ALambdaS521S0200000_49(c2286201ETv, eCLivePriceLabel, 17));
        }
        Object obj3 = ((Map) aLambdaS515S0200000_42.l0).get("price");
        if (!(obj3 instanceof Map) || (mapEmptyMap2 = (Map) obj3) == null) {
            mapEmptyMap2 = MapsKt__MapsKt.emptyMap();
        }
        ECLivePriceLabel eCLivePriceLabel2 = (ECLivePriceLabel) aLambdaS515S0200000_42.l1;
        eCLivePriceLabel2.J4 = mapEmptyMap2;
        try {
            objCreateFailure = (C20592015b9) GsonProtectorUtils.fromJson((Gson) Json.LIZ.getValue(), Json.INSTANCE.toJson(mapEmptyMap2), C20592015b9.class);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.li.liv.r.wid.bottom_right_kmp.sl.com3.ECLivePriceLabel", "setupPriceLabelByPriceModelMap", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl2 = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl2 != null) {
            ECExceptionMonitor.ensureNotReachHere(thM1869exceptionOrNullimpl2);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        C20592015b9 c20592015b9 = (C20592015b9) objCreateFailure;
        if (c20592015b9 != null) {
            PriceView priceView3 = eCLivePriceLabel2.H4;
            if (priceView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("priceView");
            } else {
                priceView = priceView3;
            }
            priceView.updatePrice(new ALambdaS926S0100000_42(c20592015b9, 7));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        C15Z8 it = (C15Z8) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String str = "";
        if (it.LIZ()) {
            StartLivePromotionButton startLivePromotionButton = (StartLivePromotionButton) aLambdaS515S0200000_42.l1;
            Context context = (Context) aLambdaS515S0200000_42.l0;
            String strLIZIZ = it.LIZIZ();
            startLivePromotionButton.getClass();
            ECAlertDialog eCAlertDialog = new ECAlertDialog(context);
            eCAlertDialog.setTitle(R.string.__res_0x7f11272f);
            eCAlertDialog.setCancelable(false);
            eCAlertDialog.setCanceledOnTouchOutside(false);
            if (strLIZIZ != null) {
                str = strLIZIZ;
            }
            eCAlertDialog.setMessage(str);
            eCAlertDialog.setPositiveButton(PluginResourcesKt.string(context, R.string.__res_0x7f11272e), new DialogInterface.OnClickListener() { // from class: X.15Z9
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    new ECEventV3() { // from class: X.15ZB
                    }.LJII();
                    dialogInterface.dismiss();
                }
            });
            eCAlertDialog.hideNegativeButton();
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(eCAlertDialog);
            new ECEventV3() { // from class: X.15ZC
            }.LJII();
        } else {
            StartLivePromotionButton startLivePromotionButton2 = (StartLivePromotionButton) aLambdaS515S0200000_42.l1;
            Context context2 = (Context) aLambdaS515S0200000_42.l0;
            String strLIZIZ2 = it.LIZIZ();
            String strLIZJ = it.LIZJ();
            startLivePromotionButton2.getClass();
            ECAlertDialog eCAlertDialog2 = new ECAlertDialog(context2);
            eCAlertDialog2.setTitle(R.string.__res_0x7f11272d);
            eCAlertDialog2.setCancelable(false);
            eCAlertDialog2.setCanceledOnTouchOutside(false);
            if (strLIZIZ2 != null) {
                str = strLIZIZ2;
            }
            eCAlertDialog2.setMessage(str);
            eCAlertDialog2.setPositiveButton(PluginResourcesKt.string(context2, R.string.__res_0x7f11272b), new ACListenerS77S1100000_42(context2, strLIZJ, 0));
            eCAlertDialog2.setNegativeButton(PluginResourcesKt.string(context2, R.string.__res_0x7f11272c), new DialogInterface.OnClickListener() { // from class: X.15ZA
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    dialogInterface.dismiss();
                }
            });
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(eCAlertDialog2);
            new ECEventV3() { // from class: X.15ZD
            }.LJII();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        boolean z;
        C15NZ setState = (C15NZ) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        int state = ((C15NB) aLambdaS515S0200000_42.l0).a.getState();
        C15NB c15nb = (C15NB) aLambdaS515S0200000_42.l0;
        String str = c15nb.c;
        int i = c15nb.b;
        String strLIZ = C15NM.LIZ(c15nb);
        Integer num = ((StreakLabelVM) aLambdaS515S0200000_42.l1).LJ;
        if (num != null && num.intValue() == 0) {
            z = true;
        } else {
            z = false;
        }
        StreakLabelVM streakLabelVM = (StreakLabelVM) aLambdaS515S0200000_42.l1;
        C15NB c15nb2 = (C15NB) aLambdaS515S0200000_42.l0;
        streakLabelVM.getClass();
        Drawable drawableLIZJ = StreakLabelVM.LIZJ(c15nb2);
        C15NB c15nb3 = (C15NB) aLambdaS515S0200000_42.l0;
        C15NY c15ny = ((StreakLabelVM) aLambdaS515S0200000_42.l1).LIZ;
        String strLIZIZ = C15NM.LIZIZ(c15nb3, c15ny.LJ, c15ny.LIZJ);
        C15NB c15nb4 = (C15NB) aLambdaS515S0200000_42.l0;
        C15NY c15ny2 = ((StreakLabelVM) aLambdaS515S0200000_42.l1).LIZ;
        int iLIZJ = C15NM.LIZJ(c15nb4, c15ny2.LJ, c15ny2.LIZ());
        boolean zLJFF = ((StreakLabelVM) aLambdaS515S0200000_42.l1).LJFF((C15NB) aLambdaS515S0200000_42.l0);
        boolean zLJI = ((StreakLabelVM) aLambdaS515S0200000_42.l1).LJI((C15NB) aLambdaS515S0200000_42.l0);
        C15NB c15nb5 = (C15NB) aLambdaS515S0200000_42.l0;
        C15NY c15ny3 = ((StreakLabelVM) aLambdaS515S0200000_42.l1).LIZ;
        List listLIZLLL = C15NM.LIZLLL(c15nb5, c15ny3.LJ, c15ny3.LIZJ);
        Map<String, String> map = ((C15NB) aLambdaS515S0200000_42.l0).p;
        setState.getClass();
        return C15NZ.LIZ(state, str, z, i, strLIZIZ, iLIZJ, strLIZ, drawableLIZJ, zLJFF, zLJI, listLIZLLL, map);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0096  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$66(kotlin.jvm.internal.ALambdaS515S0200000_42 r6, java.lang.Object r7) {
        /*
            java.lang.Integer r7 = (java.lang.Integer) r7
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "permission changed: "
            r1.append(r0)
            r1.append(r7)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "AddCompilation"
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r0, r1)
            java.lang.Object r1 = r6.l1
            com.ss.android.ugc.aweme.mix.publish.ui.AddCompilationPublishExtension r1 = (com.ss.android.ugc.aweme.mix.publish.ui.AddCompilationPublishExtension) r1
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7)
            int r0 = r7.intValue()
            r1.getClass()
            com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService r3 = com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService.LIZIZ
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            boolean r0 = r3.LJJJJZ(r0)
            r2 = 1
            if (r0 != 0) goto L96
            java.lang.Object r1 = r6.l1
            com.ss.android.ugc.aweme.mix.publish.ui.AddCompilationPublishExtension r1 = (com.ss.android.ugc.aweme.mix.publish.ui.AddCompilationPublishExtension) r1
            boolean r0 = r1.o
            if (r0 == 0) goto L96
            r5 = 0
            r1.o = r5
            com.ss.android.ugc.aweme.mix.publish.AddCompilationViewModel r1 = r1.n
            if (r1 == 0) goto L8c
            com.ss.android.ugc.aweme.feed.model.MixStruct r0 = r1.e
            if (r0 == 0) goto L8c
            if (r1 == 0) goto L59
            com.ss.android.ugc.aweme.mix.flow.CompilationCollectionListFlow r0 = r1.g
            if (r0 == 0) goto L59
            java.util.List r0 = r0.nl1()
            if (r0 == 0) goto L59
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r0 = r0.size()
            if (r0 != 0) goto L5a
        L59:
            r5 = 1
        L5a:
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            r4.<init>()
            r3 = 2131844471(0x7f115d77, float:1.9322336E38)
            java.lang.String r1 = X.C817760Vvn.LJFF(r3)
            if (r1 != 0) goto L6a
            java.lang.String r1 = ""
        L6a:
            java.lang.String r0 = "toast_content"
            r4.put(r0, r1)
            java.lang.String r0 = "video_post_page"
            X.C20840716aA.LIZIZ(r0, r4, r5)
            java.lang.Object r0 = r6.l0
            X.16a6 r0 = (X.InterfaceC20840316a6) r0
            androidx.fragment.app.FragmentActivity r1 = r0.getActivity()
            if (r1 == 0) goto L85
            java.lang.String r0 = X.C817760Vvn.LJFF(r3)
            com.bytedance.dux.toast.DuxToast.showText(r1, r0)
        L85:
            java.lang.Object r0 = r6.l1
            com.ss.android.ugc.aweme.mix.publish.ui.AddCompilationPublishExtension r0 = (com.ss.android.ugc.aweme.mix.publish.ui.AddCompilationPublishExtension) r0
            r0.LIZ(r2)
        L8c:
            java.lang.Object r0 = r6.l1
            com.ss.android.ugc.aweme.mix.publish.ui.AddCompilationPublishExtension r0 = (com.ss.android.ugc.aweme.mix.publish.ui.AddCompilationPublishExtension) r0
            r0.LIZLLL()
        L93:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L96:
            java.lang.Object r1 = r6.l1
            com.ss.android.ugc.aweme.mix.publish.ui.AddCompilationPublishExtension r1 = (com.ss.android.ugc.aweme.mix.publish.ui.AddCompilationPublishExtension) r1
            int r0 = r7.intValue()
            r1.getClass()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            boolean r0 = r3.LJJJJZ(r0)
            if (r0 == 0) goto L93
            java.lang.Object r1 = r6.l1
            com.ss.android.ugc.aweme.mix.publish.ui.AddCompilationPublishExtension r1 = (com.ss.android.ugc.aweme.mix.publish.ui.AddCompilationPublishExtension) r1
            boolean r0 = r1.o
            if (r0 != 0) goto L93
            r1.o = r2
            r1.LIZLLL()
            goto L93
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS515S0200000_42.invoke$66(kotlin.jvm.internal.ALambdaS515S0200000_42, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        POISearchLynxPlatform pOISearchLynxPlatform;
        InterfaceC20830816Wp interfaceC20830816Wp;
        String eventName = ((Js2NativeEvent) aLambdaS515S0200000_42.l0).getEventName();
        switch (eventName.hashCode()) {
            case -1718064669:
                if (eventName.equals("lynx_publish_poi_update_track_params")) {
                    ((POISearchLynxPlatform) aLambdaS515S0200000_42.l1).LJII((Js2NativeEvent) aLambdaS515S0200000_42.l0);
                    break;
                }
                break;
            case -1637693553:
                if (eventName.equals("lynx_publish_poi_update_title")) {
                    ((POISearchLynxPlatform) aLambdaS515S0200000_42.l1).LJI((Js2NativeEvent) aLambdaS515S0200000_42.l0);
                    break;
                }
                break;
            case -1404789015:
                if (eventName.equals("lynx_publish_poi_select")) {
                    ((POISearchLynxPlatform) aLambdaS515S0200000_42.l1).LJ((Js2NativeEvent) aLambdaS515S0200000_42.l0);
                    break;
                }
                break;
            case 1315557773:
                if (eventName.equals("poi_publish_page_close") && (interfaceC20830816Wp = (pOISearchLynxPlatform = (POISearchLynxPlatform) aLambdaS515S0200000_42.l1).LIZ) != null) {
                    interfaceC20830816Wp.onDismiss(pOISearchLynxPlatform.LIZIZ);
                    break;
                }
                break;
            case 1329188152:
                if (eventName.equals("poi_publish_page_ready")) {
                    synchronized (((POISearchLynxPlatform) aLambdaS515S0200000_42.l1)) {
                        break;
                    }
                }
                break;
            case 1746814116:
                if (eventName.equals("lynx_publish_product_select")) {
                    POISearchLynxPlatform pOISearchLynxPlatform2 = (POISearchLynxPlatform) aLambdaS515S0200000_42.l1;
                    Js2NativeEvent js2NativeEvent = (Js2NativeEvent) aLambdaS515S0200000_42.l0;
                    pOISearchLynxPlatform2.getClass();
                    POISearchLynxPlatform.LJFF(js2NativeEvent);
                    break;
                }
                break;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        PoiSpuRateListState state = (PoiSpuRateListState) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        PoiSpuRateListViewModel viewModel = (PoiSpuRateListViewModel) ((PoiOrderRateWithVideoViewHolder) aLambdaS515S0200000_42.l1).e.getValue();
        PoiRateAwemeResponse data = state.getPoiRateAwemeResponse();
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(data, "data");
        C562600LvD.LIZ = new C410910Fx8(viewModel, data);
        Bundle bundle = new Bundle();
        bundle.putString("id", ((Aweme) aLambdaS515S0200000_42.l0).getAid());
        bundle.putString("video_from", "poi_rate_list");
        bundle.putString("refer", "poi_rate_list");
        bundle.putInt("profile_enterprise_type", ((Aweme) aLambdaS515S0200000_42.l0).getEnterpriseType());
        bundle.putInt("page_type", 20);
        bundle.putString("content_source", "rate");
        bundle.putString("tracker_data", ((PoiOrderRateWithVideoViewHolder) aLambdaS515S0200000_42.l1).b);
        Context context = ((PoiOrderRateWithVideoViewHolder) aLambdaS515S0200000_42.l1).itemView.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        AnonymousClass1662.LIZ((Activity) context, bundle, ((PoiOrderRateWithVideoViewHolder) aLambdaS515S0200000_42.l1).itemView, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        String strReplace$default;
        Command command = (Command) obj;
        String tokenTemplate = command.getTokenTemplate();
        if (tokenTemplate != null) {
            strReplace$default = StringsKt__StringsJVMKt.replace$default(tokenTemplate, "{0}", ((CommonCommandChannel) aLambdaS515S0200000_42.l1).LJIILJJIL(), false, 4, (Object) null);
        } else {
            strReplace$default = null;
        }
        String str = "";
        if (strReplace$default == null) {
            strReplace$default = "";
        }
        ShareProxyService.extService().LJJIII((Context) aLambdaS515S0200000_42.l0, strReplace$default, null);
        IShareUtilService iShareUtilServiceLJJJLIIL = ShareUtilImpl.LJJJLIIL();
        Context context = (Context) aLambdaS515S0200000_42.l0;
        String strKey = ((CommonCommandChannel) aLambdaS515S0200000_42.l1).a.key();
        String strLIZ = ShareHelper.LIZJ(((CommonCommandChannel) aLambdaS515S0200000_42.l1).a.key(), ShareHelper.LIZLLL()).LIZ();
        if (strLIZ == null) {
            strLIZ = "";
        }
        iShareUtilServiceLJJJLIIL.LJJIJIIJI(context, strKey, strLIZ, strReplace$default, R.string.__res_0x7f118035, R.string.__res_0x7f118034, new CommonCommandChannel$shareByCommand$disposable$1$1((CommonCommandChannel) aLambdaS515S0200000_42.l1), new CommonCommandChannel$shareByCommand$disposable$1$2((CommonCommandChannel) aLambdaS515S0200000_42.l1));
        ((CommonCommandChannel) aLambdaS515S0200000_42.l1).getClass();
        ShareExtService shareExtServiceExtService = ShareProxyService.extService();
        Context context2 = (Context) aLambdaS515S0200000_42.l0;
        String command2 = command.getCommand();
        if (command2 != null) {
            str = command2;
        }
        shareExtServiceExtService.markLocalCommand(context2, str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        AbstractC20671015nt abstractC20671015nt;
        Function1<? super String, Unit> function1;
        Function1<? super AbstractC20671015nt, Unit> function12;
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        IAwemeJingxuanService iAwemeJingxuanService = (IAwemeJingxuanService) ServiceManager.get().getService(IAwemeJingxuanService.class);
        JXPraiseTriggerScene jXPraiseTriggerScene = JXPraiseTriggerScene.SHARE;
        ((SharePackage) aLambdaS515S0200000_42.l0).getExtras().getString("enter_from");
        iAwemeJingxuanService.LJIILJJIL(jXPraiseTriggerScene);
        Lazy<Map<String, String>> lazy = LinkSharePlatformAction.h;
        RelationService relationService = RelationService.INSTANCE;
        if (relationService.shouldShowShowShareHint()) {
            relationService.updateBackFlowHint();
            DuxPopupNotice.Companion companion = DuxPopupNotice.Companion;
            Activity topActivity = ActivityStack.getTopActivity();
            Intrinsics.checkNotNullExpressionValue(topActivity, "getTopActivity(...)");
            DuxPopupNotice.Builder builder = new DuxPopupNotice.Builder(topActivity, NoticeBizProxy.INSTANCE.LIZ());
            builder.setOutsideTouchable(false);
            builder.setDuration(((ShareRecommendFrequency.ShareRecommendFrequencyConfig) ShareRecommendFrequency.LIZIZ.getValue()).getSnackBarDuration() * 1000);
            builder.setRightAction(new ALambdaS93S1000000_42("share", 5));
            builder.setLeftTextAttrs(new ALambdaS93S1000000_42("share", 7));
            builder.setLeftIconAttrs(AFLambdaS377S0000000_19.get$arr$(483));
            builder.setRightIconAttrs(AFLambdaS353S0000000_1.get$arr$(397));
            builder.setUseButtonStyleAtEnd(true);
            builder.build().show();
            C1094360eTX.LIZIZ("show", "share");
            abstractC20671015nt = new AbstractC20671015nt() { // from class: X.15ns
            };
        } else {
            abstractC20671015nt = new AbstractC20671015nt() { // from class: X.15ns
            };
        }
        LinkSharePlatformAction linkSharePlatformAction = (LinkSharePlatformAction) aLambdaS515S0200000_42.l1;
        linkSharePlatformAction.f.LJII(linkSharePlatformAction.c, (SharePackage) aLambdaS515S0200000_42.l0, linkSharePlatformAction.e);
        C20662215mT c20662215mT = ((LinkSharePlatformAction) aLambdaS515S0200000_42.l1).e;
        if (c20662215mT != null && (function12 = c20662215mT.LIZLLL) != null) {
            function12.invoke(abstractC20671015nt);
        }
        C20662215mT c20662215mT2 = ((LinkSharePlatformAction) aLambdaS515S0200000_42.l1).e;
        if (c20662215mT2 != null && (function1 = c20662215mT2.LJ) != null) {
            function1.invoke(it);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("shareLink success, linkDesc: ");
        sb.append(it);
        CrashlyticsWrapper.log(4, "LinkSharePlatformAction", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        String str;
        C0DXR commentDiggData = (C0DXR) obj;
        Intrinsics.checkNotNullParameter(commentDiggData, "commentDiggData");
        ((CommentGalleryViewer) aLambdaS515S0200000_42.l1).getCommentViewModel().LJIJI(((CommentNodeVO) aLambdaS515S0200000_42.l0).isSameComment(), (CommentNodeVO) aLambdaS515S0200000_42.l0);
        ((CommentGalleryViewer) aLambdaS515S0200000_42.l1).getCommentGalleryIndicator().W4(commentDiggData.LIZJ, commentDiggData.LIZIZ);
        ((CommentNodeVO) aLambdaS515S0200000_42.l0).setLiked(commentDiggData.LIZIZ);
        ((CommentNodeVO) aLambdaS515S0200000_42.l0).setLikes(commentDiggData.LIZJ);
        C15UM c15um = C15UM.LIZ;
        CommentNodeVO commentNodeVO = (CommentNodeVO) aLambdaS515S0200000_42.l0;
        Context context = ((CommentGalleryViewer) aLambdaS515S0200000_42.l1).getContext();
        if (((CommentGalleryViewer) aLambdaS515S0200000_42.l1).getCommentViewModel().LJIIL()) {
            str = "pic";
        } else {
            str = "list";
        }
        c15um.getClass();
        C15UM.LIZIZ(commentNodeVO, context, str, true);
        C0D3C c0d3c = C0D3C.LIZ;
        CommentParams commentParams = ((CommentGalleryViewer) aLambdaS515S0200000_42.l1).getCommentViewModel().b;
        c0d3c.getClass();
        C0D3C.LIZ(commentParams);
        Function0<Unit> function0 = ((CommentGalleryViewer) aLambdaS515S0200000_42.l1).notifyCommentLikeListener;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        String str;
        String strValueOf;
        String strValueOf2;
        String string;
        C20808416Nz c20808416Nz;
        String str2;
        C20808416Nz c20808416Nz2;
        C16O1 c16o1 = (C16O1) obj;
        com.ss.android.ugc.aweme.trade.goods.biz.common.cache.DefaultCachePageProvider defaultCachePageProvider = (com.ss.android.ugc.aweme.trade.goods.biz.common.cache.DefaultCachePageProvider) aLambdaS515S0200000_42.l1;
        InterfaceC1918100zu9 context = (InterfaceC1918100zu9) aLambdaS515S0200000_42.l0;
        defaultCachePageProvider.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC20812616Pp interfaceC20812616PpLLLZZIL = context.g1().LLLZZIL();
        Pair[] pairArr = new Pair[5];
        if (c16o1 == null) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        pairArr[0] = TuplesKt.to("is_hit", str);
        String str3 = "";
        if (c16o1 == null) {
            strValueOf = "";
        } else {
            strValueOf = String.valueOf(System.currentTimeMillis() - c16o1.LIZJ);
        }
        pairArr[1] = TuplesKt.to("cache_time", strValueOf);
        if (c16o1 == null) {
            strValueOf2 = "";
        } else {
            strValueOf2 = String.valueOf((System.currentTimeMillis() - c16o1.LIZJ) / 60000);
        }
        pairArr[2] = TuplesKt.to("cache_time_in_minutes", strValueOf2);
        if (c16o1 == null || (c20808416Nz2 = c16o1.LIZIZ) == null || (string = Long.valueOf(c20808416Nz2.LIZJ).toString()) == null) {
            string = "";
        }
        pairArr[3] = TuplesKt.to("expire_time", string);
        if (c16o1 != null && (c20808416Nz = c16o1.LIZIZ) != null && (str2 = c20808416Nz.LIZIZ) != null) {
            str3 = str2;
        }
        pairArr[4] = TuplesKt.to("cache_scene", str3);
        interfaceC20812616PpLLLZZIL.LIZIZ("goodsdetail_cache_page_usage", MapsKt__MapsKt.mapOf(pairArr));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        String str;
        String str2;
        String str3;
        C0DXR commentDiggData = (C0DXR) obj;
        Intrinsics.checkNotNullParameter(commentDiggData, "commentDiggData");
        ((CommentGalleryDialog) aLambdaS515S0200000_42.l1).commentGalleryIndicator.W4(commentDiggData.LIZJ, commentDiggData.LIZIZ);
        ((CommentNodeVO) aLambdaS515S0200000_42.l0).setLiked(commentDiggData.LIZIZ);
        ((CommentNodeVO) aLambdaS515S0200000_42.l0).setLikes(commentDiggData.LIZJ);
        C15UM c15um = C15UM.LIZ;
        CommentNodeVO commentNodeVO = (CommentNodeVO) aLambdaS515S0200000_42.l0;
        Context context = ((CommentGalleryDialog) aLambdaS515S0200000_42.l1).getContext();
        String str4 = "pic";
        if (((CommentGalleryDialog) aLambdaS515S0200000_42.l1).viewModel.LIZJ()) {
            str = "pic";
        } else {
            str = "list";
        }
        c15um.getClass();
        C15UM.LIZIZ(commentNodeVO, context, str, true);
        C20562315Ri c20562315Ri = ((CommentGalleryDialog) aLambdaS515S0200000_42.l1).viewModel.LIZIZ;
        String event = EventName.CLICK.getEvent();
        String type = EntranceType.LIST_IMAGE_PREVIEW_LIKE.getType();
        Pair[] pairArr = new Pair[5];
        int size = 0;
        pairArr[0] = TuplesKt.to("comment_id", Long.valueOf(((CommentNodeVO) aLambdaS515S0200000_42.l0).getId()));
        if (((CommentNodeVO) aLambdaS515S0200000_42.l0).getLiked()) {
            str2 = "like";
        } else {
            str2 = "cancel";
        }
        pairArr[1] = TuplesKt.to("type", str2);
        List<PromotionProductCommentAppendDTO> appendComment = ((CommentNodeVO) aLambdaS515S0200000_42.l0).getAppendComment();
        if (appendComment != null) {
            size = appendComment.size();
        }
        if (size > 0) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        pairArr[2] = TuplesKt.to("is_append", str3);
        if (!((CommentGalleryDialog) aLambdaS515S0200000_42.l1).viewModel.LIZJ()) {
            str4 = "list";
        }
        pairArr[3] = TuplesKt.to("comment_switch_type", str4);
        pairArr[4] = TuplesKt.to("is_comment_big_pic_like", ProfileManager.VERSION);
        View view = null;
        C15S3.LIZ(c20562315Ri, event, type, MapsKt__MapsKt.mutableMapOf(pairArr), null, null, ReportExperiment.MASK_REPORT);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(ComponentType.COMMENT_BROWSE.getType());
        sb.append('_');
        sb.append(((CommentNodeVO) aLambdaS515S0200000_42.l0).getId());
        String strRelease = StringBuilderCache.release(sb);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("liked", Boolean.valueOf(commentDiggData.LIZIZ));
        SlcCommonAction slcCommonActionLIZ = SliceUpdateHandler.Companion.LIZ(strRelease, linkedHashMap);
        C20562315Ri c20562315Ri2 = ((CommentGalleryDialog) aLambdaS515S0200000_42.l1).viewModel.LIZIZ;
        if (c20562315Ri2 != null) {
            c20562315Ri2.LIZ(new C20562215Rh(slcCommonActionLIZ, view, 14));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        String strLIZ;
        String strLIZ2;
        InFeedProductPackData packData;
        InFeedProductPackDataElements elements;
        List<C20618315fO> products;
        C20618315fO c20618315fO;
        InFeedProductPackData packData2;
        InFeedProductPackDataElements elements2;
        List<C20618315fO> products2;
        C20618315fO c20618315fO2;
        C20618815fT c20618815fTLJI;
        C20618815fT c20618815fTLJI2;
        List<C15ZL> listLIZJ;
        InFeedProductPackData packData3;
        InFeedProductPackDataElements elements3;
        List<C20618315fO> products3;
        C20618315fO c20618315fO3;
        C20620015ff c20620015ffLIZ;
        C20619315fY c20619315fY = (C20619315fY) obj;
        List<InFeedProductV2> listLIZ = c20619315fY.LIZ();
        if (listLIZ != null && !listLIZ.isEmpty()) {
            DeepFeedProductRepository deepFeedProductRepository = (DeepFeedProductRepository) aLambdaS515S0200000_42.l1;
            C20619115fW c20619115fWLIZIZ = c20619315fY.LIZIZ();
            List<InFeedUrlModel> listLIZIZ = null;
            if (c20619115fWLIZIZ != null) {
                strLIZ = c20619115fWLIZIZ.LIZ();
            } else {
                strLIZ = null;
            }
            deepFeedProductRepository.f7104m = strLIZ;
            DeepFeedQueryParam deepFeedQueryParam = ((DeepFeedProductRepository) aLambdaS515S0200000_42.l1).b;
            InFeedProductV2 inFeedProductV2 = (InFeedProductV2) CollectionsKt___CollectionsKt.firstOrNull((List) c20619315fY.LIZ());
            if (inFeedProductV2 != null && (packData3 = inFeedProductV2.getPackData()) != null && (elements3 = packData3.getElements()) != null && (products3 = elements3.getProducts()) != null && (c20618315fO3 = (C20618315fO) CollectionsKt___CollectionsKt.firstOrNull((List) products3)) != null && (c20620015ffLIZ = c20618315fO3.LIZ()) != null) {
                strLIZ2 = c20620015ffLIZ.LIZ();
            } else {
                strLIZ2 = null;
            }
            deepFeedQueryParam.setFirstCardProductId(strLIZ2);
            ((DeepFeedProductRepository) aLambdaS515S0200000_42.l1).LJJI(c20619315fY.LIZ(), c20619315fY.LIZIZ(), true);
            if (((ArrayList) ((DeepFeedProductRepository) aLambdaS515S0200000_42.l1).i).size() > 1) {
                ((ArrayList) ((DeepFeedProductRepository) aLambdaS515S0200000_42.l1).i).clear();
            }
            if (((ArrayList) ((DeepFeedProductRepository) aLambdaS515S0200000_42.l1).i).size() == 1 && c20619315fY.LIZ().size() == 1) {
                InFeedProductV2 inFeedProductV22 = (InFeedProductV2) CollectionsKt___CollectionsKt.getOrNull(c20619315fY.LIZ(), 0);
                if (inFeedProductV22 != null && (packData = inFeedProductV22.getPackData()) != null && (elements = packData.getElements()) != null && (products = elements.getProducts()) != null && (c20618315fO = (C20618315fO) CollectionsKt___CollectionsKt.firstOrNull((List) products)) != null) {
                    DeepFeedProductRepository deepFeedProductRepository2 = (DeepFeedProductRepository) aLambdaS515S0200000_42.l1;
                    InFeedProductV2 inFeedProductV23 = (InFeedProductV2) CollectionsKt___CollectionsKt.getOrNull(deepFeedProductRepository2.i, 0);
                    if (inFeedProductV23 != null && (packData2 = inFeedProductV23.getPackData()) != null && (elements2 = packData2.getElements()) != null && (products2 = elements2.getProducts()) != null && (c20618315fO2 = (C20618315fO) CollectionsKt___CollectionsKt.firstOrNull((List) products2)) != null) {
                        c20618315fO.LJIJJ(c20618315fO2.LJIIJJI());
                        C20618815fT c20618815fTLJI3 = c20618315fO2.LJI();
                        if (c20618815fTLJI3 != null && c20618815fTLJI3.LIZJ() != null && (c20618815fTLJI2 = c20618315fO.LJI()) != null) {
                            C20618815fT c20618815fTLJI4 = c20618315fO2.LJI();
                            if (c20618815fTLJI4 != null) {
                                listLIZJ = c20618815fTLJI4.LIZJ();
                            } else {
                                listLIZJ = null;
                            }
                            c20618815fTLJI2.LJFF(listLIZJ);
                        }
                        C20618815fT c20618815fTLJI5 = c20618315fO2.LJI();
                        if (c20618815fTLJI5 != null && c20618815fTLJI5.LIZIZ() != null && (c20618815fTLJI = c20618315fO.LJI()) != null) {
                            C20618815fT c20618815fTLJI6 = c20618315fO2.LJI();
                            if (c20618815fTLJI6 != null) {
                                listLIZIZ = c20618815fTLJI6.LIZIZ();
                            }
                            c20618815fTLJI.LJ(listLIZIZ);
                        }
                        ((ArrayList) deepFeedProductRepository2.i).clear();
                        ((ArrayList) deepFeedProductRepository2.i).addAll(0, c20619315fY.LIZ());
                    }
                }
            } else {
                ((ArrayList) ((DeepFeedProductRepository) aLambdaS515S0200000_42.l1).i).addAll(0, c20619315fY.LIZ());
            }
            DeepFeedProductRepository deepFeedProductRepository3 = (DeepFeedProductRepository) aLambdaS515S0200000_42.l1;
            deepFeedProductRepository3.q = true;
            try {
                Consumer<C20617015fB> consumer = deepFeedProductRepository3.j;
                if (consumer != null) {
                    consumer.accept(new C20617015fB(true, false, deepFeedProductRepository3.i, Boolean.TRUE));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.deepfeed.dat.rep3.DeepFeedProductRepository$loadProductPack$1$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                String message = e.getMessage();
                if (message == null) {
                    message = "";
                }
                ECExceptionMonitor.ensureNotReachHere(message);
            }
            ((Function1) aLambdaS515S0200000_42.l0).invoke(Boolean.TRUE);
        } else {
            ((Function1) aLambdaS515S0200000_42.l0).invoke(Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a8  */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.bytedance.ies.ui_for_d.viewModel.ProfileNaviOnboardingViewModel] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$16(kotlin.jvm.internal.ALambdaS515S0200000_42 r23, java.lang.Object r24) {
        /*
            Method dump skipped, instructions count: 442
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS515S0200000_42.invoke$16(kotlin.jvm.internal.ALambdaS515S0200000_42, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        String poiId;
        String str;
        PoiItemExtStruct poiItemExtStruct;
        PoiItemAnchorInfo poiItemAnchorInfo;
        PoiSchema schema;
        String openUrl;
        String poiId2;
        String backendType;
        String str2;
        String str3;
        String cityCode;
        Aweme aweme = (Aweme) obj;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        PoiDetail poiDetail = ((PoiCityFeedDitoView) aLambdaS515S0200000_42.l1).w;
        PoiBundle poiBundleLJI = null;
        String str4 = null;
        if (poiDetail != null) {
            poiId = poiDetail.getPoiId();
        } else {
            poiId = null;
        }
        PoiStruct poiStruct = aweme.getPoiStruct();
        if (poiStruct != null) {
            str = poiStruct.poiId;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(poiId, str)) {
            Context context = (Context) aLambdaS515S0200000_42.l0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("已在");
            PoiStruct poiStruct2 = aweme.getPoiStruct();
            if (poiStruct2 != null) {
                str4 = poiStruct2.poiName;
            }
            sb.append(str4);
            DmtToast.makeNeutralToast(context, StringBuilderCache.release(sb)).show();
        } else {
            PoiStruct poiStruct3 = aweme.getPoiStruct();
            IPoiService iPoiServiceLLJJJJLIIL = PoiServiceImpl.LLJJJJLIIL();
            Intrinsics.checkNotNull(poiStruct3);
            String str5 = "";
            C207643167a c207643167aLLJJI = iPoiServiceLLJJJJLIIL.LLJJI(aweme, poiStruct3, "", null, false);
            if (c207643167aLLJJI != null) {
                c207643167aLLJJI.LJJJJIZL = "click_outer_anchor";
                c207643167aLLJJI.LJIILIIL = "poi_page";
                c207643167aLLJJI.LJJJLIIL = poiStruct3.getBackendTypeCode();
                c207643167aLLJJI.LJII = poiStruct3.poiId;
                c207643167aLLJJI.LJJIFFI = aweme.getAid();
                c207643167aLLJJI.LIZ = ((PoiCityFeedDitoView) aLambdaS515S0200000_42.l1).getDitoViewModel().z.get("dito_trace_session_id");
                PoiDetail poiDetail2 = ((PoiCityFeedDitoView) aLambdaS515S0200000_42.l1).w;
                if (poiDetail2 != null) {
                    poiId2 = poiDetail2.getPoiId();
                } else {
                    poiId2 = null;
                }
                c207643167aLLJJI.LJJLIIIJILLIZJL = poiId2;
                PoiDetail poiDetail3 = ((PoiCityFeedDitoView) aLambdaS515S0200000_42.l1).w;
                if (poiDetail3 != null) {
                    backendType = poiDetail3.getBackendType();
                } else {
                    backendType = null;
                }
                c207643167aLLJJI.LJJLIIIJJI = backendType;
                PoiCityFeedDitoView poiCityFeedDitoView = (PoiCityFeedDitoView) aLambdaS515S0200000_42.l1;
                PoiBundle poiBundle = poiCityFeedDitoView.v;
                if (poiBundle != null) {
                    str2 = poiBundle.enterId;
                } else {
                    str2 = null;
                }
                c207643167aLLJJI.LLIIIL = str2;
                if (poiBundle != null) {
                    str3 = poiBundle.enterId;
                } else {
                    str3 = null;
                }
                c207643167aLLJJI.LLIIJLIL = str3;
                PoiDetail poiDetail4 = poiCityFeedDitoView.w;
                if (poiDetail4 != null) {
                    cityCode = poiDetail4.getCityCode();
                } else {
                    cityCode = null;
                }
                c207643167aLLJJI.LJJLIIIJJIZ = Boolean.valueOf(C160M.LIZJ(cityCode));
            }
            PoiExtJsonStruct poiExtJsonStruct = poiStruct3.poiJsonStruct;
            if (poiExtJsonStruct != null && (poiItemExtStruct = poiExtJsonStruct.getPoiItemExtStruct()) != null && (poiItemAnchorInfo = poiItemExtStruct.getPoiItemAnchorInfo()) != null && (schema = poiItemAnchorInfo.getSchema()) != null && (openUrl = schema.getOpenUrl()) != null) {
                str5 = openUrl;
            }
            if (str5.length() == 0) {
                str5 = "//poi/detail";
            }
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute((Context) aLambdaS515S0200000_42.l0, str5);
            if (c207643167aLLJJI != null) {
                poiBundleLJI = c207643167aLLJJI.LJI();
            }
            smartRouteBuildRoute.withParam("poi_bundle", poiBundleLJI);
            smartRouteBuildRoute.open();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) throws JSONException {
        Integer num;
        String str;
        Map linkedHashMap;
        String str2;
        Aweme aweme = (Aweme) obj;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        AwemeStatus status = aweme.getStatus();
        if (status != null && status.isDelete()) {
            DmtToast.makeNeutralToast((Context) aLambdaS515S0200000_42.l0, R.string.__res_0x7f11b6e3).show();
        } else {
            Object obj2 = ((PoiCityFeedDitoView) aLambdaS515S0200000_42.l1).getDitoViewModel().A.get("city_tab_option_type");
            String str3 = null;
            if (obj2 instanceof Integer) {
                num = (Integer) obj2;
            } else {
                num = null;
            }
            int value = PoiTagOptionType.CityTravelOnSite.getValue();
            if (num == null || num.intValue() != value) {
                str = "poi_page";
            } else {
                str = "poi_page_scenic_mark_video";
            }
            PoiCityFeedDitoView poiCityFeedDitoView = (PoiCityFeedDitoView) aLambdaS515S0200000_42.l1;
            C1009530cGi model = poiCityFeedDitoView.getModel();
            Intrinsics.checkNotNull(model);
            C207624166h.LIZJ(model);
            AnonymousClass1662.LIZ(C096Q.LIZ(poiCityFeedDitoView), C163L.LIZ(aweme, str, poiCityFeedDitoView.v, poiCityFeedDitoView.x, poiCityFeedDitoView.getDitoViewModel().z.get("dito_trace_session_id")), poiCityFeedDitoView, null);
            C1696880u9L.LIZ(aweme);
            JSONObject jSONObjectLIZ = RequestIdService.LJ().LIZ(10, aweme);
            Intrinsics.checkNotNullExpressionValue(jSONObjectLIZ, "getRequestIdAndOrderJsonObject(...)");
            jSONObjectLIZ.put("order", ((PoiCityFeedDitoView) aLambdaS515S0200000_42.l1).getPosition());
            jSONObjectLIZ.put("is_photo", C16EO.LJIILLIIL(aweme));
            MobClick mobClickObtain = MobClick.obtain();
            mobClickObtain.setEventName("feed_enter");
            mobClickObtain.setLabelName("poi_page");
            mobClickObtain.setValue(aweme.getAid());
            mobClickObtain.setJsonObject(jSONObjectLIZ);
            MobClickHelper.onEvent(mobClickObtain);
            Object obj3 = ((PoiCityFeedDitoView) aLambdaS515S0200000_42.l1).getParams().get("component_mob_map");
            if (!(obj3 instanceof Map) || (linkedHashMap = (Map) obj3) == null) {
                linkedHashMap = new LinkedHashMap();
            }
            C1002310c54.LIZJ("poi_video_click", linkedHashMap);
            PoiBundle poiBundle = ((PoiCityFeedDitoView) aLambdaS515S0200000_42.l1).v;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "poi_page");
            eventMapBuilderNewBuilder.appendParam("group_id", C16EO.LIZIZ(aweme));
            eventMapBuilderNewBuilder.appendParam("author_id", C16EO.LIZJ(aweme));
            eventMapBuilderNewBuilder.appendParam("poi_id", C16EO.LJJIFFI(aweme));
            eventMapBuilderNewBuilder.appendParam("city_info", C16EO.LJI());
            PoiBundle poiBundle2 = ((PoiCityFeedDitoView) aLambdaS515S0200000_42.l1).v;
            if (poiBundle2 != null) {
                str3 = poiBundle2.from;
            }
            eventMapBuilderNewBuilder.appendParam("previous_page", str3);
            PoiBundle poiBundle3 = ((PoiCityFeedDitoView) aLambdaS515S0200000_42.l1).v;
            if (poiBundle3 == null || (str2 = poiBundle3.enterId) == null) {
                str2 = "";
            }
            eventMapBuilderNewBuilder.appendParam("poi_enter_id", str2);
            C1015870cQw.LIZLLL(eventMapBuilderNewBuilder, (PoiCityFeedDitoView) aLambdaS515S0200000_42.l1, "c4045.d1949", true);
            C1002310c54.LIZ(eventMapBuilderNewBuilder, EventType.CLICK);
            C207613165w.LIZLLL(poiBundle, "feed_enter", eventMapBuilderNewBuilder);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        AbstractC20844716ao abstractC20844716ao;
        AbstractC20844716ao abstractC20844716ao2;
        AbstractC20844716ao abstractC20844716ao3;
        Fragment fragment;
        Fragment fragment2;
        InterfaceC20739115ys interfaceC20739115ys;
        View viewLLLLLLL;
        InterfaceC20739115ys interfaceC20739115ys2;
        View viewLLLLLLL2;
        View view;
        View view2;
        Integer num = (Integer) obj;
        int i = ((AggrFragmentSwitchPresenter) aLambdaS515S0200000_42.l1).LIZLLL;
        if ((num == null || i != num.intValue()) && num.intValue() >= 0 && num.intValue() <= ((ArrayList) ((AggrFragmentSwitchPresenter) aLambdaS515S0200000_42.l1).LIZJ).size() - 1) {
            AggrFragmentSwitchPresenter aggrFragmentSwitchPresenter = (AggrFragmentSwitchPresenter) aLambdaS515S0200000_42.l1;
            Intrinsics.checkNotNull(num);
            aggrFragmentSwitchPresenter.LIZLLL = num.intValue();
            AggrFragmentSwitchPresenter aggrFragmentSwitchPresenter2 = (AggrFragmentSwitchPresenter) aLambdaS515S0200000_42.l1;
            int iIntValue = num.intValue();
            ShoppingAIGuideAggrFragmentViewModel shoppingAIGuideAggrFragmentViewModel = (ShoppingAIGuideAggrFragmentViewModel) aLambdaS515S0200000_42.l0;
            AbstractC20844716ao abstractC20844716ao4 = (AbstractC20844716ao) CollectionsKt___CollectionsKt.getOrNull(aggrFragmentSwitchPresenter2.LIZJ, iIntValue);
            if (abstractC20844716ao4 != null && (abstractC20844716ao = (AbstractC20844716ao) CollectionsKt___CollectionsKt.getOrNull(aggrFragmentSwitchPresenter2.LIZJ, i)) != null && !aggrFragmentSwitchPresenter2.LIZ(abstractC20844716ao, abstractC20844716ao4, shoppingAIGuideAggrFragmentViewModel) && (abstractC20844716ao2 = (AbstractC20844716ao) CollectionsKt___CollectionsKt.getOrNull(aggrFragmentSwitchPresenter2.LIZJ, i)) != null && (abstractC20844716ao3 = (AbstractC20844716ao) CollectionsKt___CollectionsKt.getOrNull(aggrFragmentSwitchPresenter2.LIZJ, iIntValue)) != null) {
                Object objLIZJ = aggrFragmentSwitchPresenter2.LIZJ(abstractC20844716ao2, shoppingAIGuideAggrFragmentViewModel);
                if ((objLIZJ instanceof Fragment) && (fragment = (Fragment) objLIZJ) != 0) {
                    Object objLIZJ2 = aggrFragmentSwitchPresenter2.LIZJ(abstractC20844716ao3, shoppingAIGuideAggrFragmentViewModel);
                    if ((objLIZJ2 instanceof Fragment) && (fragment2 = (Fragment) objLIZJ2) != 0 && (fragment instanceof InterfaceC20739115ys) && (interfaceC20739115ys = (InterfaceC20739115ys) fragment) != null && (viewLLLLLLL = interfaceC20739115ys.LLLLLLL()) != null && (fragment2 instanceof InterfaceC20739115ys) && (interfaceC20739115ys2 = (InterfaceC20739115ys) fragment2) != null && (viewLLLLLLL2 = interfaceC20739115ys2.LLLLLLL()) != null && (view = fragment.getView()) != null && (view2 = fragment2.getView()) != null) {
                        view2.setAlpha(0.0f);
                        view.setAlpha(1.0f);
                        viewLLLLLLL.setAlpha(1.0f);
                        viewLLLLLLL2.setAlpha(0.0f);
                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewLLLLLLL, "alpha", 1.0f, 0.0f);
                        objectAnimatorOfFloat.setDuration(200L);
                        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(viewLLLLLLL, "translationY", 0.0f, C047S.LIZ(-50));
                        objectAnimatorOfFloat2.setDuration(200L);
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
                        animatorSet.setInterpolator(new DecelerateInterpolator());
                        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(viewLLLLLLL2, "alpha", 0.0f, 1.0f);
                        objectAnimatorOfFloat3.setDuration(200L);
                        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(viewLLLLLLL2, "translationY", C047S.LIZ(100), 0.0f);
                        objectAnimatorOfFloat4.setDuration(200L);
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        animatorSet2.playTogether(objectAnimatorOfFloat3, objectAnimatorOfFloat4);
                        animatorSet2.setInterpolator(new DecelerateInterpolator());
                        C902903Ya.LIZ(animatorSet, new ALambdaS40S0500000_42(shoppingAIGuideAggrFragmentViewModel, fragment2, fragment, view2, animatorSet2, 1));
                        animatorSet.start();
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        String poiId;
        String str;
        PoiItemExtStruct poiItemExtStruct;
        PoiItemAnchorInfo poiItemAnchorInfo;
        PoiSchema schema;
        String openUrl;
        String poiId2;
        String backendType;
        String str2;
        String str3;
        String cityCode;
        Aweme aweme = (Aweme) obj;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        com.ss.android.ugc.aweme.poi.model.PoiDetail poiDetail = ((com.ss.android.ugc.aweme.dito.poi.component.PoiCityFeedDitoView) aLambdaS515S0200000_42.l1).w;
        PoiBundle poiBundleLJI = null;
        String str4 = null;
        if (poiDetail != null) {
            poiId = poiDetail.getPoiId();
        } else {
            poiId = null;
        }
        PoiStruct poiStruct = aweme.getPoiStruct();
        if (poiStruct != null) {
            str = poiStruct.poiId;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(poiId, str)) {
            Context context = (Context) aLambdaS515S0200000_42.l0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("已在");
            PoiStruct poiStruct2 = aweme.getPoiStruct();
            if (poiStruct2 != null) {
                str4 = poiStruct2.poiName;
            }
            sb.append(str4);
            DmtToast.makeNeutralToast(context, StringBuilderCache.release(sb)).show();
        } else {
            PoiStruct poiStruct3 = aweme.getPoiStruct();
            IPoiService iPoiServiceLLJJJJLIIL = PoiServiceImpl.LLJJJJLIIL();
            Intrinsics.checkNotNull(poiStruct3);
            String str5 = "";
            C207643167a c207643167aLLJJI = iPoiServiceLLJJJJLIIL.LLJJI(aweme, poiStruct3, "", null, false);
            if (c207643167aLLJJI != null) {
                c207643167aLLJJI.LJJJJIZL = "click_outer_anchor";
                c207643167aLLJJI.LJIILIIL = "poi_page";
                c207643167aLLJJI.LJJJLIIL = poiStruct3.getBackendTypeCode();
                c207643167aLLJJI.LJII = poiStruct3.poiId;
                c207643167aLLJJI.LJJIFFI = aweme.getAid();
                c207643167aLLJJI.LIZ = ((com.ss.android.ugc.aweme.dito.poi.component.PoiCityFeedDitoView) aLambdaS515S0200000_42.l1).getDitoViewModel().y.get("dito_trace_session_id");
                com.ss.android.ugc.aweme.poi.model.PoiDetail poiDetail2 = ((com.ss.android.ugc.aweme.dito.poi.component.PoiCityFeedDitoView) aLambdaS515S0200000_42.l1).w;
                if (poiDetail2 != null) {
                    poiId2 = poiDetail2.getPoiId();
                } else {
                    poiId2 = null;
                }
                c207643167aLLJJI.LJJLIIIJILLIZJL = poiId2;
                com.ss.android.ugc.aweme.poi.model.PoiDetail poiDetail3 = ((com.ss.android.ugc.aweme.dito.poi.component.PoiCityFeedDitoView) aLambdaS515S0200000_42.l1).w;
                if (poiDetail3 != null) {
                    backendType = poiDetail3.getBackendType();
                } else {
                    backendType = null;
                }
                c207643167aLLJJI.LJJLIIIJJI = backendType;
                com.ss.android.ugc.aweme.dito.poi.component.PoiCityFeedDitoView poiCityFeedDitoView = (com.ss.android.ugc.aweme.dito.poi.component.PoiCityFeedDitoView) aLambdaS515S0200000_42.l1;
                PoiBundle poiBundle = poiCityFeedDitoView.v;
                if (poiBundle != null) {
                    str2 = poiBundle.enterId;
                } else {
                    str2 = null;
                }
                c207643167aLLJJI.LLIIIL = str2;
                if (poiBundle != null) {
                    str3 = poiBundle.enterId;
                } else {
                    str3 = null;
                }
                c207643167aLLJJI.LLIIJLIL = str3;
                com.ss.android.ugc.aweme.poi.model.PoiDetail poiDetail4 = poiCityFeedDitoView.w;
                if (poiDetail4 != null) {
                    cityCode = poiDetail4.getCityCode();
                } else {
                    cityCode = null;
                }
                c207643167aLLJJI.LJJLIIIJJIZ = Boolean.valueOf(C160M.LIZJ(cityCode));
            }
            PoiExtJsonStruct poiExtJsonStruct = poiStruct3.poiJsonStruct;
            if (poiExtJsonStruct != null && (poiItemExtStruct = poiExtJsonStruct.getPoiItemExtStruct()) != null && (poiItemAnchorInfo = poiItemExtStruct.getPoiItemAnchorInfo()) != null && (schema = poiItemAnchorInfo.getSchema()) != null && (openUrl = schema.getOpenUrl()) != null) {
                str5 = openUrl;
            }
            if (str5.length() == 0) {
                str5 = "//poi/detail";
            }
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute((Context) aLambdaS515S0200000_42.l0, str5);
            if (c207643167aLLJJI != null) {
                poiBundleLJI = c207643167aLLJJI.LJI();
            }
            smartRouteBuildRoute.withParam("poi_bundle", poiBundleLJI);
            smartRouteBuildRoute.open();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        DualStreamState it = (DualStreamState) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        List<PromotionProductCommentDTO> dualStreamVO = it.getDualStreamVO();
        List list = (List) aLambdaS515S0200000_42.l0;
        for (PromotionProductCommentDTO promotionProductCommentDTO : dualStreamVO) {
            list.add(promotionProductCommentDTO.copy(promotionProductCommentDTO.id, promotionProductCommentDTO.productId, promotionProductCommentDTO.orderId, promotionProductCommentDTO.parentId, promotionProductCommentDTO.content, promotionProductCommentDTO.highlights, promotionProductCommentDTO.origContent, promotionProductCommentDTO.shopReply, promotionProductCommentDTO.commentTime, promotionProductCommentDTO.sku, promotionProductCommentDTO.shopDescription, promotionProductCommentDTO.isSelected, promotionProductCommentDTO.userId, promotionProductCommentDTO.userType, promotionProductCommentDTO.userName, promotionProductCommentDTO.userAvatar, promotionProductCommentDTO.appId, promotionProductCommentDTO.likes, promotionProductCommentDTO.liked, promotionProductCommentDTO.consed, promotionProductCommentDTO.recommend, promotionProductCommentDTO.rank, promotionProductCommentDTO.rankShop, promotionProductCommentDTO.rankLogistic, promotionProductCommentDTO.rankProduct, promotionProductCommentDTO.rankType, promotionProductCommentDTO.appends, promotionProductCommentDTO.photos, promotionProductCommentDTO.videos, promotionProductCommentDTO.videosV2, promotionProductCommentDTO.posterUrl, promotionProductCommentDTO.productCard, promotionProductCommentDTO.tags, promotionProductCommentDTO.photoPoster, promotionProductCommentDTO.videoPoster, promotionProductCommentDTO.browseCount, promotionProductCommentDTO.rankTypeIcon, promotionProductCommentDTO.replyCount, promotionProductCommentDTO.showOrderInfo, promotionProductCommentDTO.isAnonymous, promotionProductCommentDTO.userPageSchema, promotionProductCommentDTO.lowQualityType, promotionProductCommentDTO.logMap, promotionProductCommentDTO.moreActions, promotionProductCommentDTO.isAuthor, promotionProductCommentDTO.replyData));
        }
        String productId = ((DualStreamVM) aLambdaS515S0200000_42.l1).b;
        List<PromotionProductCommentDTO> comments = (List) aLambdaS515S0200000_42.l0;
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(comments, "comments");
        C0DSS.LIZ.put(productId, comments);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        RecyclerView recyclerView;
        int type;
        String str;
        int size;
        C1032070cr4 c1032070cr4;
        Integer numLJI;
        BaseShortVideoContext editModel;
        EditReportModel editReportModel;
        String contentSource;
        List list = (List) obj;
        IExternalService.Companion companion = IExternalService.Companion;
        IExternalService.Companion.getOrDefault$default(companion, null, 1, null).publishService().saveRecommendCameraPositioCache(((AnchorPublishExtension) aLambdaS515S0200000_42.l1).getExtensionMisc().getMobParam().getCreationId(), list);
        ExtensionMisc extensionMisc = ((AnchorPublishExtension) aLambdaS515S0200000_42.l1).getExtensionMisc();
        Intrinsics.checkNotNullParameter(extensionMisc, "extensionMisc");
        try {
            IAVMobService iAVMobServiceProvideMobService = IExternalService.Companion.getOrDefault$default(companion, null, 1, null).monitorService().provideMobService();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            String creationId = extensionMisc.getMobParam().getCreationId();
            String str2 = "";
            if (creationId == null) {
                creationId = "";
            }
            eventMapBuilderNewBuilder.appendParam("creation_id", creationId);
            String shootWay = extensionMisc.getMobParam().getShootWay();
            if (shootWay == null) {
                shootWay = "";
            }
            eventMapBuilderNewBuilder.appendParam("shoot_way", shootWay);
            eventMapBuilderNewBuilder.appendParam("content_type", extensionMisc.getContentType());
            IExtensionEditModelDelegate modelDelegate = extensionMisc.getModelDelegate();
            if (modelDelegate != null && (editModel = modelDelegate.getEditModel()) != null && (editReportModel = editModel.getEditReportModel()) != null && (contentSource = editReportModel.getContentSource()) != null) {
                str2 = contentSource;
            }
            eventMapBuilderNewBuilder.appendParam("content_source", str2);
            eventMapBuilderNewBuilder.appendParam("is_shoot_postion_recommend", ProfileManager.VERSION);
            eventMapBuilderNewBuilder.appendParam("enter_from", "video_post_page");
            if (list != null && (c1032070cr4 = (C1032070cr4) CollectionsKt___CollectionsKt.firstOrNull(list)) != null && (numLJI = c1032070cr4.LJI()) != null) {
                type = numLJI.intValue();
            } else {
                type = AnchorBusinessType.NO_TYPE.getTYPE();
            }
            eventMapBuilderNewBuilder.appendParam("label_type", type);
            if (list == null) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            eventMapBuilderNewBuilder.appendParam("success", str);
            if (list != null) {
                size = list.size();
            } else {
                size = 0;
            }
            eventMapBuilderNewBuilder.appendParam("recommend_anchor_count", size);
            iAVMobServiceProvideMobService.onEventV3("shoot_position_recommend_info_back", eventMapBuilderNewBuilder.builder());
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.ui.rec2.RecommendAnchorMob", "mobRequest", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if (list != null && !list.isEmpty()) {
            AnchorPublishExtension anchorPublishExtension = (AnchorPublishExtension) aLambdaS515S0200000_42.l1;
            if (anchorPublishExtension.q == null) {
                View view = (View) aLambdaS515S0200000_42.l0;
                anchorPublishExtension.q = view;
                if (view != null) {
                    view.setVisibility(0);
                }
            }
            if (((AnchorPublishExtension) aLambdaS515S0200000_42.l1).getExtensionMisc().getExtensionDataRepo().getUpdateAnchor().getValue() == null && ((AnchorPublishExtension) aLambdaS515S0200000_42.l1).LJIILLIIL().q) {
                C16YX.LIZ(list, ((AnchorPublishExtension) aLambdaS515S0200000_42.l1).getExtensionMisc());
            } else {
                View view2 = ((AnchorPublishExtension) aLambdaS515S0200000_42.l1).q;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
            }
            View view3 = ((AnchorPublishExtension) aLambdaS515S0200000_42.l1).q;
            if (view3 != null && (recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.wpl)) != null) {
                AnchorPublishExtension anchorPublishExtension2 = (AnchorPublishExtension) aLambdaS515S0200000_42.l1;
                recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
                C1032480crj c1032480crj = new C1032480crj(list, anchorPublishExtension2.getExtensionMisc());
                anchorPublishExtension2.r = c1032480crj;
                recyclerView.setAdapter(c1032480crj);
                final int iDip2Px = (int) UIUtils.dip2Px(recyclerView.getContext(), 12.0f);
                recyclerView.addItemDecoration(new RecyclerView.ItemDecoration(iDip2Px) { // from class: X.05UM
                    public final int a;

                    {
                        this.a = iDip2Px;
                    }

                    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                    public final void getItemOffsets(Rect outRect, View view4, RecyclerView parent, RecyclerView.State state) {
                        Intrinsics.checkNotNullParameter(outRect, "outRect");
                        Intrinsics.checkNotNullParameter(view4, "view");
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        Intrinsics.checkNotNullParameter(state, "state");
                        int childAdapterPosition = parent.getChildAdapterPosition(view4);
                        if (childAdapterPosition == 0) {
                            outRect.left = this.a;
                        } else {
                            outRect.left = this.a;
                        }
                        if (childAdapterPosition == state.getItemCount() - 1) {
                            outRect.right = this.a;
                        }
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:126:0x029b A[PHI: r1
      0x029b: PHI (r1v21 java.lang.String) = (r1v20 java.lang.String), (r1v24 java.lang.String) binds: [B:125:0x0299, B:123:0x0296] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ec A[PHI: r8
      0x00ec: PHI (r8v2 java.lang.String) = (r8v1 java.lang.String), (r8v4 java.lang.String) binds: [B:40:0x00ea, B:38:0x00e7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.HashMap, java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.Map] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$27(kotlin.jvm.internal.ALambdaS515S0200000_42 r15, java.lang.Object r16) {
        /*
            Method dump skipped, instructions count: 740
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS515S0200000_42.invoke$27(kotlin.jvm.internal.ALambdaS515S0200000_42, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) throws JSONException {
        Integer num;
        String str;
        String str2;
        String str3;
        PoiPhoto poiPhoto;
        PoiSchema schema;
        String str4;
        String str5;
        String str6;
        String str7;
        String backendType;
        boolean z;
        PoiAddress poiAddress;
        String poiName;
        String poiId;
        UrlModel urlModelLIZ;
        boolean z2;
        String lat;
        String lng;
        String collectCount;
        String viewCount;
        String backendType2;
        String str8;
        String str9;
        String poiId2;
        String backendType3;
        boolean z3;
        String str10;
        CollectTextConfig collectTextConfig;
        Map linkedHashMap;
        String str11;
        PoiStruct poiStruct;
        PoiImageUrlModel poiImageUrlModel;
        PoiStruct poiStruct2;
        PoiExtJsonStruct poiExtJsonStruct;
        PoiItemExtStruct poiItemExtStruct;
        PoiItemAnchorInfo poiItemAnchorInfo;
        List<PoiPhoto> poiTopPhoto;
        Aweme aweme = (Aweme) obj;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        AwemeStatus status = aweme.getStatus();
        if (status != null && status.isDelete()) {
            DmtToast.makeNeutralToast((Context) aLambdaS515S0200000_42.l0, R.string.__res_0x7f11b6e3).show();
        } else {
            Object obj2 = ((com.ss.android.ugc.aweme.dito.poi.component.PoiCityFeedDitoView) aLambdaS515S0200000_42.l1).getDitoViewModel().z.get("city_tab_option_type");
            String str12 = null;
            if (obj2 instanceof Integer) {
                num = (Integer) obj2;
            } else {
                num = null;
            }
            int value = com.ss.android.ugc.aweme.dito.poi.entity.PoiTagOptionType.CityTravelOnSite.getValue();
            if (num == null || num.intValue() != value) {
                str = "poi_page";
            } else {
                str = "poi_page_scenic_mark_video";
            }
            com.ss.android.ugc.aweme.dito.poi.component.PoiCityFeedDitoView poiCityFeedDitoView = (com.ss.android.ugc.aweme.dito.poi.component.PoiCityFeedDitoView) aLambdaS515S0200000_42.l1;
            C2263808nB model = poiCityFeedDitoView.getModel();
            Intrinsics.checkNotNull(model);
            C166Q.LIZJ("poi_page", model);
            Bundle bundle = new Bundle();
            bundle.putString("id", aweme.getAid());
            bundle.putString("refer", str);
            bundle.putString("video_from", "poi_page");
            bundle.putInt("profile_enterprise_type", aweme.getEnterpriseType());
            bundle.putInt("page_type", 10);
            PoiBundle poiBundle = poiCityFeedDitoView.v;
            if (poiBundle != null) {
                str2 = poiBundle.from;
            } else {
                str2 = null;
            }
            bundle.putString("previous_page", str2);
            PoiBundle poiBundle2 = poiCityFeedDitoView.v;
            if (poiBundle2 != null) {
                str3 = poiBundle2.awemeid;
            } else {
                str3 = null;
            }
            bundle.putString("related_gid", str3);
            com.ss.android.ugc.aweme.poi.model.PoiDetail poiDetail = poiCityFeedDitoView.w;
            if (poiDetail != null && (poiTopPhoto = poiDetail.getPoiTopPhoto()) != null && poiTopPhoto.size() > 0) {
                poiPhoto = poiTopPhoto.get(0);
            } else {
                poiPhoto = null;
            }
            com.ss.android.ugc.aweme.poi.model.PoiDetail poiDetail2 = poiCityFeedDitoView.w;
            if (poiDetail2 != null && (poiStruct2 = poiDetail2.poiStruct) != null && (poiExtJsonStruct = poiStruct2.poiJsonStruct) != null && (poiItemExtStruct = poiExtJsonStruct.getPoiItemExtStruct()) != null && (poiItemAnchorInfo = poiItemExtStruct.getPoiItemAnchorInfo()) != null) {
                schema = poiItemAnchorInfo.getSchema();
            } else {
                schema = null;
            }
            C16DW c16dw = new C16DW();
            PoiBundle poiBundle3 = poiCityFeedDitoView.v;
            String str13 = "";
            if (poiBundle3 == null || (str4 = poiBundle3.from) == null) {
                str4 = "";
            }
            c16dw.LJI = str4;
            PoiBundle poiBundle4 = poiCityFeedDitoView.v;
            if (poiBundle4 == null || (str5 = poiBundle4.enterMethod) == null) {
                str5 = "";
            }
            c16dw.LJII = str5;
            if (C160M.LIZIZ(aweme.getPoiStruct())) {
                str6 = ProfileManager.VERSION;
            } else {
                str6 = "0";
            }
            c16dw.LJJIL = str6;
            PoiBundle poiBundle5 = poiCityFeedDitoView.v;
            if (poiBundle5 == null || (str7 = poiBundle5.previousEnterFrom) == null) {
                str7 = "";
            }
            c16dw.LJIIIZ = str7;
            com.ss.android.ugc.aweme.poi.model.PoiDetail poiDetail3 = poiCityFeedDitoView.w;
            if (poiDetail3 != null) {
                backendType = poiDetail3.getBackendType();
            } else {
                backendType = null;
            }
            c16dw.LJJIIJZLJL = backendType;
            com.ss.android.ugc.aweme.poi.model.PoiDetail poiDetail4 = poiCityFeedDitoView.w;
            if (poiDetail4 != null && poiDetail4.poiKeyUserRateInfoStruct != null) {
                z = true;
            } else {
                z = false;
            }
            c16dw.LJJLIIIJILLIZJL = z;
            if (poiDetail4 != null) {
                poiAddress = poiDetail4.getPoiAddress();
            } else {
                poiAddress = null;
            }
            c16dw.LJJJJJL = poiAddress;
            com.ss.android.ugc.aweme.poi.model.PoiDetail poiDetail5 = poiCityFeedDitoView.w;
            if (poiDetail5 != null) {
                poiName = poiDetail5.getPoiName();
            } else {
                poiName = null;
            }
            c16dw.LJJJJ = poiName;
            com.ss.android.ugc.aweme.poi.model.PoiDetail poiDetail6 = poiCityFeedDitoView.w;
            if (poiDetail6 != null) {
                poiId = poiDetail6.getPoiId();
            } else {
                poiId = null;
            }
            c16dw.LJIIL = poiId;
            if (poiPhoto != null && (poiImageUrlModel = poiPhoto.picMedium) != null) {
                urlModelLIZ = C2227408hJ.LIZ(poiImageUrlModel);
            } else {
                urlModelLIZ = null;
            }
            c16dw.LJJJIL = urlModelLIZ;
            com.ss.android.ugc.aweme.poi.model.PoiDetail poiDetail7 = poiCityFeedDitoView.w;
            if (poiDetail7 != null && poiDetail7.isCollected()) {
                z2 = true;
            } else {
                z2 = false;
            }
            c16dw.LJJJJIZL = z2;
            com.ss.android.ugc.aweme.poi.model.PoiDetail poiDetail8 = poiCityFeedDitoView.w;
            if (poiDetail8 != null) {
                lat = poiDetail8.getLat();
            } else {
                lat = null;
            }
            c16dw.LJJJ = lat;
            com.ss.android.ugc.aweme.poi.model.PoiDetail poiDetail9 = poiCityFeedDitoView.w;
            if (poiDetail9 != null) {
                lng = poiDetail9.getLng();
            } else {
                lng = null;
            }
            c16dw.LJJJI = lng;
            com.ss.android.ugc.aweme.poi.model.PoiDetail poiDetail10 = poiCityFeedDitoView.w;
            if (poiDetail10 != null) {
                collectCount = poiDetail10.getCollectCount();
            } else {
                collectCount = null;
            }
            c16dw.LJJJJI = collectCount;
            com.ss.android.ugc.aweme.poi.model.PoiDetail poiDetail11 = poiCityFeedDitoView.w;
            if (poiDetail11 != null) {
                viewCount = poiDetail11.getViewCount();
            } else {
                viewCount = null;
            }
            c16dw.LJJJJJ = viewCount;
            com.ss.android.ugc.aweme.poi.model.PoiDetail poiDetail12 = poiCityFeedDitoView.w;
            if (poiDetail12 != null) {
                backendType2 = poiDetail12.getBackendType();
            } else {
                backendType2 = null;
            }
            c16dw.LJJJJLI = PoiMobConstants.LIZIZ(backendType2);
            PoiBundle poiBundle6 = poiCityFeedDitoView.v;
            if (poiBundle6 != null) {
                str8 = poiBundle6.awemeid;
            } else {
                str8 = null;
            }
            c16dw.LJJJJLL = str8;
            if (poiBundle6 != null) {
                str9 = poiBundle6.enterId;
            } else {
                str9 = null;
            }
            c16dw.LIZIZ = str9;
            com.ss.android.ugc.aweme.poi.model.PoiDetail poiDetail13 = poiCityFeedDitoView.w;
            if (poiDetail13 != null) {
                poiId2 = poiDetail13.getPoiId();
            } else {
                poiId2 = null;
            }
            c16dw.LJJIJL = poiId2;
            com.ss.android.ugc.aweme.poi.model.PoiDetail poiDetail14 = poiCityFeedDitoView.w;
            if (poiDetail14 != null) {
                backendType3 = poiDetail14.getBackendType();
            } else {
                backendType3 = null;
            }
            c16dw.LJJIJLIJ = backendType3;
            com.ss.android.ugc.aweme.poi.model.PoiDetail poiDetail15 = poiCityFeedDitoView.w;
            if (poiDetail15 != null && (poiStruct = poiDetail15.poiStruct) != null) {
                z3 = poiStruct.isAdminArea;
            } else {
                z3 = false;
            }
            c16dw.LJJJJL = z3;
            String str14 = poiCityFeedDitoView.getDitoViewModel().y.get("dito_trace_session_id");
            if (str14 == null) {
                str14 = "";
            }
            c16dw.LJJLIIIJL = str14;
            HashMap<String, String> mobParams = aweme.getMobParams();
            if (mobParams != null) {
                str10 = mobParams.get("tt_log_id");
            } else {
                str10 = null;
            }
            c16dw.LIZ = str10;
            String str15 = C163N.LIZ;
            c16dw.LIZ(C163M.LIZ());
            c16dw.LJJIZ = "poi_city";
            c16dw.LJJLIIIJLJLI = schema;
            bundle.putString("page_type", "xiang_guang_shi_ping");
            bundle.putString("tab_name", "xiang_guang_shi_ping");
            PoiFeedParam poiFeedParamLIZIZ = c16dw.LIZIZ();
            com.ss.android.ugc.aweme.poi.model.PoiDetail poiDetail16 = poiCityFeedDitoView.w;
            if (poiDetail16 != null) {
                collectTextConfig = poiDetail16.collectTextConfig;
            } else {
                collectTextConfig = null;
            }
            poiFeedParamLIZIZ.setCollectConfig(collectTextConfig);
            bundle.putSerializable("poi_feed_param", poiFeedParamLIZIZ);
            AnonymousClass1662.LIZ(C2320308wI.LIZ(poiCityFeedDitoView), bundle, poiCityFeedDitoView, null);
            C1696880u9L.LIZ(aweme);
            JSONObject jSONObjectLIZ = RequestIdService.LJ().LIZ(10, aweme);
            Intrinsics.checkNotNullExpressionValue(jSONObjectLIZ, "getRequestIdAndOrderJsonObject(...)");
            jSONObjectLIZ.put("order", ((com.ss.android.ugc.aweme.dito.poi.component.PoiCityFeedDitoView) aLambdaS515S0200000_42.l1).getPosition());
            jSONObjectLIZ.put("is_photo", C16EO.LJIILLIIL(aweme));
            MobClick mobClickObtain = MobClick.obtain();
            mobClickObtain.setEventName("feed_enter");
            mobClickObtain.setLabelName("poi_page");
            mobClickObtain.setValue(aweme.getAid());
            mobClickObtain.setJsonObject(jSONObjectLIZ);
            MobClickHelper.onEvent(mobClickObtain);
            Object obj3 = ((com.ss.android.ugc.aweme.dito.poi.component.PoiCityFeedDitoView) aLambdaS515S0200000_42.l1).getParams().get("component_mob_map");
            if (!(obj3 instanceof Map) || (linkedHashMap = (Map) obj3) == null) {
                linkedHashMap = new LinkedHashMap();
            }
            C1002310c54.LIZJ("poi_video_click", linkedHashMap);
            PoiBundle poiBundle7 = ((com.ss.android.ugc.aweme.dito.poi.component.PoiCityFeedDitoView) aLambdaS515S0200000_42.l1).v;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "poi_page");
            eventMapBuilderNewBuilder.appendParam("group_id", C16EO.LIZIZ(aweme));
            eventMapBuilderNewBuilder.appendParam("author_id", C16EO.LIZJ(aweme));
            eventMapBuilderNewBuilder.appendParam("poi_id", C16EO.LJJIFFI(aweme));
            eventMapBuilderNewBuilder.appendParam("city_info", C16EO.LJI());
            PoiBundle poiBundle8 = ((com.ss.android.ugc.aweme.dito.poi.component.PoiCityFeedDitoView) aLambdaS515S0200000_42.l1).v;
            if (poiBundle8 != null) {
                str12 = poiBundle8.from;
            }
            eventMapBuilderNewBuilder.appendParam("previous_page", str12);
            PoiBundle poiBundle9 = ((com.ss.android.ugc.aweme.dito.poi.component.PoiCityFeedDitoView) aLambdaS515S0200000_42.l1).v;
            if (poiBundle9 != null && (str11 = poiBundle9.enterId) != null) {
                str13 = str11;
            }
            eventMapBuilderNewBuilder.appendParam("poi_enter_id", str13);
            C1015870cQw.LIZLLL(eventMapBuilderNewBuilder, (com.ss.android.ugc.aweme.dito.poi.component.PoiCityFeedDitoView) aLambdaS515S0200000_42.l1, "c4045.d1949", true);
            C1002310c54.LIZ(eventMapBuilderNewBuilder, EventType.CLICK);
            C207613165w.LIZLLL(poiBundle7, "feed_enter", eventMapBuilderNewBuilder);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS515S0200000_42 aLambdaS515S0200000_42, Object obj) {
        BaseShortVideoContext editModel;
        MixStruct mixStruct;
        BaseShortVideoContext editModel2;
        PublishModel publishModel;
        AddCompilationModel addCompilationModel;
        boolean zBooleanValue;
        Object next;
        BaseShortVideoContext editModel3;
        PublishModel publishModel2;
        AddCompilationModel addCompilationModel2;
        String str;
        CompilationCollectionListFlow compilationCollectionListFlow;
        List<MixStruct> listNl1;
        MixStruct mixStruct2;
        MixStruct mixStruct3;
        int iIntValue = 0;
        MixStruct mixStruct4 = null;
        str = null;
        String str2 = null;
        if (((AddCompilationPublishExtension) aLambdaS515S0200000_42.l1).j) {
            if (!((ArrayList) ((CompilationCollectionListFlow) aLambdaS515S0200000_42.l0).nl1()).isEmpty()) {
                Object obj2 = ((ArrayList) ((CompilationCollectionListFlow) aLambdaS515S0200000_42.l0).nl1()).get(0);
                String str3 = ((MixStruct) obj2).mixId;
                AddCompilationViewModel addCompilationViewModel = ((AddCompilationPublishExtension) aLambdaS515S0200000_42.l1).n;
                if (addCompilationViewModel != null && (mixStruct3 = addCompilationViewModel.e) != null) {
                    str2 = mixStruct3.mixId;
                }
                if (Intrinsics.areEqual(str3, str2) && ((ArrayList) ((CompilationCollectionListFlow) aLambdaS515S0200000_42.l0).nl1()).size() > 1 && (mixStruct2 = (MixStruct) CollectionsKt___CollectionsKt.getOrNull(((CompilationCollectionListFlow) aLambdaS515S0200000_42.l0).nl1(), 1)) != null) {
                    obj2 = mixStruct2;
                }
                AddCompilationViewModel addCompilationViewModel2 = ((AddCompilationPublishExtension) aLambdaS515S0200000_42.l1).n;
                if (addCompilationViewModel2 != null) {
                    addCompilationViewModel2.e = (MixStruct) obj2;
                    NextLiveData<Unit> nextLiveData = addCompilationViewModel2.h;
                    if (nextLiveData != null) {
                        nextLiveData.setValue(Unit.INSTANCE);
                    }
                }
                AddCompilationPublishExtension addCompilationPublishExtension = (AddCompilationPublishExtension) aLambdaS515S0200000_42.l1;
                String str4 = ((MixStruct) obj2).mixId;
                if (str4 == null) {
                    str4 = addCompilationPublishExtension.f;
                }
                addCompilationPublishExtension.g = str4;
                addCompilationPublishExtension.j = Intrinsics.areEqual(str4, addCompilationPublishExtension.f);
                IExtensionEditModelDelegate iExtensionEditModelDelegate = ((AddCompilationPublishExtension) aLambdaS515S0200000_42.l1).e;
                if (iExtensionEditModelDelegate != null && (editModel3 = iExtensionEditModelDelegate.getEditModel()) != null && (publishModel2 = editModel3.getPublishModel()) != null && (addCompilationModel2 = publishModel2.getAddCompilationModel()) != null) {
                    AddCompilationPublishExtension addCompilationPublishExtension2 = (AddCompilationPublishExtension) aLambdaS515S0200000_42.l1;
                    if (!addCompilationPublishExtension2.j && !Intrinsics.areEqual(addCompilationPublishExtension2.g, addCompilationPublishExtension2.f)) {
                        str = "add_compilation";
                    } else {
                        AddCompilationViewModel addCompilationViewModel3 = ((AddCompilationPublishExtension) aLambdaS515S0200000_42.l1).n;
                        if (addCompilationViewModel3 != null && (compilationCollectionListFlow = addCompilationViewModel3.g) != null && (listNl1 = compilationCollectionListFlow.nl1()) != null && ((ArrayList) listNl1).size() == 1) {
                            str = "default";
                        } else {
                            str = "click_create_btn";
                        }
                    }
                    addCompilationModel2.setEnterMethod(str);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("create mix from jsb and refresh load success!, newMixId = ");
                sb.append(((AddCompilationPublishExtension) aLambdaS515S0200000_42.l1).g);
                CrashlyticsWrapper.log("AddCompilation", StringBuilderCache.release(sb));
            }
        } else {
            CrashlyticsWrapper.log("AddCompilation", "refresh success!");
            IExtensionEditModelDelegate iExtensionEditModelDelegate2 = ((AddCompilationPublishExtension) aLambdaS515S0200000_42.l1).e;
            if (iExtensionEditModelDelegate2 != null && (editModel2 = iExtensionEditModelDelegate2.getEditModel()) != null && (publishModel = editModel2.getPublishModel()) != null && (addCompilationModel = publishModel.getAddCompilationModel()) != null) {
                AddCompilationPublishExtension addCompilationPublishExtension3 = (AddCompilationPublishExtension) aLambdaS515S0200000_42.l1;
                CompilationCollectionListFlow compilationCollectionListFlow2 = (CompilationCollectionListFlow) aLambdaS515S0200000_42.l0;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("recover selected compilation from draft, compilation id=");
                sb2.append(addCompilationModel.getFirstMixId());
                CrashlyticsWrapper.log("AddCompilation", StringBuilderCache.release(sb2));
                addCompilationPublishExtension3.f = addCompilationModel.getFirstMixId();
                addCompilationPublishExtension3.i = addCompilationModel.getMixItemIndex();
                Boolean boolIsNewMix = addCompilationModel.isNewMix();
                if (boolIsNewMix != null) {
                    zBooleanValue = boolIsNewMix.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                addCompilationPublishExtension3.j = zBooleanValue;
                String mixName = addCompilationModel.getMixName();
                String str5 = "";
                if (mixName == null) {
                    mixName = "";
                }
                addCompilationPublishExtension3.h = mixName;
                String coverUrl = addCompilationModel.getCoverUrl();
                if (coverUrl != null) {
                    str5 = coverUrl;
                }
                addCompilationPublishExtension3.k = str5;
                Integer chargeType = addCompilationModel.getChargeType();
                if (chargeType != null) {
                    iIntValue = chargeType.intValue();
                }
                addCompilationPublishExtension3.l = iIntValue;
                Iterator it = ((ArrayList) compilationCollectionListFlow2.nl1()).iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(((MixStruct) next).mixId, addCompilationModel.getFirstMixId())) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                MixStruct mixStruct5 = (MixStruct) next;
                if (mixStruct5 != null) {
                    MixChargeStruct mixChargeStruct = new MixChargeStruct();
                    mixChargeStruct.chargeType = addCompilationPublishExtension3.l;
                    mixStruct5.chargeInfo = mixChargeStruct;
                    AddCompilationViewModel addCompilationViewModel4 = addCompilationPublishExtension3.n;
                    if (addCompilationViewModel4 != null) {
                        addCompilationViewModel4.e = mixStruct5;
                    }
                }
                AddCompilationViewModel addCompilationViewModel5 = addCompilationPublishExtension3.n;
                if ((addCompilationViewModel5 == null || addCompilationViewModel5.e == null) && StringUtilsKt.isNonNullOrEmpty(addCompilationModel.getFirstMixId())) {
                    MixStruct mixStruct6 = new MixStruct();
                    mixStruct6.mixId = addCompilationModel.getFirstMixId();
                    mixStruct6.mixName = addCompilationModel.getMixName();
                    MixChargeStruct mixChargeStruct2 = new MixChargeStruct();
                    mixChargeStruct2.chargeType = addCompilationPublishExtension3.l;
                    mixStruct6.chargeInfo = mixChargeStruct2;
                    MixStatisStruct mixStatisStruct = new MixStatisStruct();
                    mixStatisStruct.updatedToEpisode = addCompilationModel.getMixItemIndex();
                    mixStruct6.statis = mixStatisStruct;
                    UrlModel urlModel = new UrlModel();
                    urlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(addCompilationModel.getCoverUrl()));
                    mixStruct6.cover = urlModel;
                    AddCompilationViewModel addCompilationViewModel6 = addCompilationPublishExtension3.n;
                    if (addCompilationViewModel6 != null) {
                        addCompilationViewModel6.e = mixStruct6;
                    }
                }
            }
            AddCompilationPublishExtension addCompilationPublishExtension4 = (AddCompilationPublishExtension) aLambdaS515S0200000_42.l1;
            AddCompilationViewModel addCompilationViewModel7 = addCompilationPublishExtension4.n;
            if (addCompilationViewModel7 != null) {
                mixStruct4 = addCompilationViewModel7.e;
            }
            addCompilationPublishExtension4.LIZJ(mixStruct4);
            AddCompilationViewModel addCompilationViewModel8 = ((AddCompilationPublishExtension) aLambdaS515S0200000_42.l1).n;
            if (addCompilationViewModel8 != null && (mixStruct = addCompilationViewModel8.e) != null) {
                ((CompilationCollectionListFlow) aLambdaS515S0200000_42.l0).Gl1(mixStruct);
            }
            IExtensionEditModelDelegate iExtensionEditModelDelegate3 = ((AddCompilationPublishExtension) aLambdaS515S0200000_42.l1).e;
            if (iExtensionEditModelDelegate3 != null && (editModel = iExtensionEditModelDelegate3.getEditModel()) != null) {
                AddCompilationPublishExtension addCompilationPublishExtension5 = (AddCompilationPublishExtension) aLambdaS515S0200000_42.l1;
                addCompilationPublishExtension5.o = C0TDB.LJIIIIZZ(editModel);
                addCompilationPublishExtension5.LIZLLL();
            }
            ((AddCompilationPublishExtension) aLambdaS515S0200000_42.l1).refreshAnchorShow();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x043f  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0494  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x04cc  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x04f8  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x04fe  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0504  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x050a  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0530  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0538  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x054d  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0566  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0579  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x058a  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x058c  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x058e  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0590  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0592  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0595  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0598  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x059b  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x059e  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x05a1  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x05a4  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x05a7  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x05aa  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x05b7  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x05e7  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x05f2  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x05fa  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0602  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0613  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0651  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x0657  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x0659  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x065b  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x065e  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x0660  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x0662  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x0672 A[Catch: Exception -> 0x06a4, TryCatch #13 {Exception -> 0x06a4, blocks: (B:322:0x0666, B:324:0x0672, B:325:0x0676, B:327:0x067e, B:328:0x0684, B:330:0x068c, B:331:0x0692), top: B:381:0x0666 }] */
    /* JADX WARN: Removed duplicated region for block: B:327:0x067e A[Catch: Exception -> 0x06a4, TryCatch #13 {Exception -> 0x06a4, blocks: (B:322:0x0666, B:324:0x0672, B:325:0x0676, B:327:0x067e, B:328:0x0684, B:330:0x068c, B:331:0x0692), top: B:381:0x0666 }] */
    /* JADX WARN: Removed duplicated region for block: B:330:0x068c A[Catch: Exception -> 0x06a4, TryCatch #13 {Exception -> 0x06a4, blocks: (B:322:0x0666, B:324:0x0672, B:325:0x0676, B:327:0x067e, B:328:0x0684, B:330:0x068c, B:331:0x0692), top: B:381:0x0666 }] */
    /* JADX WARN: Removed duplicated region for block: B:332:0x06a0  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x06a2  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x06eb  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x06f3  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x0710  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x071d  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x05ad A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01d5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$31(kotlin.jvm.internal.ALambdaS515S0200000_42 r31, java.lang.Object r32) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1845
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS515S0200000_42.invoke$31(kotlin.jvm.internal.ALambdaS515S0200000_42, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS515S0200000_42(Activity activity, InterfaceC21314318Mo interfaceC21314318Mo, int i) {
        super(1);
        this.$t = i;
        this.l0 = activity;
        this.l1 = interfaceC21314318Mo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS515S0200000_42(C1018403rn c1018403rn, DuxPopupNotice.Builder builder, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1018403rn;
        this.l1 = builder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS515S0200000_42(Ref.ObjectRef objectRef, Ref.ObjectRef<Uri> objectRef2, FeedBottomXiGuaRelativeBarProvider feedBottomXiGuaRelativeBarProvider) {
        super(1);
        this.$t = feedBottomXiGuaRelativeBarProvider;
        this.l0 = objectRef;
        this.l1 = objectRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS515S0200000_42(Context context, com.ss.android.ugc.aweme.dito.poi.component.PoiCityFeedDitoView poiCityFeedDitoView, int i) {
        super(1);
        this.$t = i;
        this.l0 = context;
        this.l1 = poiCityFeedDitoView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS515S0200000_42(Function2 function2, Function2<? super V1, ? super V, Boolean> function22, Function2<? super V1, ? super V, ? extends V1> function23) {
        super(1);
        this.$t = function23;
        this.l0 = function2;
        this.l1 = function22;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS515S0200000_42(Function0 function0, Function0<Unit> function02, IMPushBannerManager iMPushBannerManager) {
        super(1);
        this.$t = iMPushBannerManager;
        this.l0 = function0;
        this.l1 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS515S0200000_42(Function2 function2, Fragment fragment, int i) {
        super(1);
        this.$t = i;
        this.l0 = function2;
        this.l1 = fragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS515S0200000_42(PoiAwemeTagRateCardStruct poiAwemeTagRateCardStruct, FeedPoiCommentCardPresenter feedPoiCommentCardPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = poiAwemeTagRateCardStruct;
        this.l1 = feedPoiCommentCardPresenter;
    }
}
