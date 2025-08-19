package kotlin.jvm.internal;

import X.C08PE;
import X.C0E66;
import X.C0IR7;
import X.C0UUP;
import X.C1294450jgG;
import X.C13HZ;
import X.C1471205id;
import X.C1497605mt;
import X.C1497905mw;
import X.C14R0;
import X.C14VC;
import X.C14Y6;
import X.C14Y7;
import X.C158S;
import X.C159X;
import X.C15AA;
import X.C15AD;
import X.C15AF;
import X.C15AG;
import X.C15AH;
import X.C15AK;
import X.C15AN;
import X.C15AU;
import X.C15AV;
import X.C15F7;
import X.C1745020vOz;
import X.C1835810xlQ;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C19LC;
import X.C1D8Q;
import X.C20309514Sc;
import X.C20351014dN;
import X.C20351114dO;
import X.C20405914mE;
import X.C20435514r0;
import X.C20453414tt;
import X.C20456214uL;
import X.C20461914vG;
import X.C20462914vQ;
import X.C2047507tO;
import X.C205048155f;
import X.C205066155x;
import X.C559630LqQ;
import X.C855730Xaq;
import X.C960890b0G;
import X.C969770bEa;
import X.CountDownTimerC20454314u2;
import X.InterfaceC1094210eTI;
import X.InterfaceC1866910yZa;
import X.InterfaceC20413314nQ;
import X.InterfaceC205156159j;
import X.InterfaceC559030LpS;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.graphics.ColorUtils;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.alibaba.gaiax.adapter.GaiaXExpression;
import com.bytedance.android.anniex.utils.UnitExtKt;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import com.bytedance.android.live.initialize.scheduler.WTOSchedulerNotify;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.android.livesdk.chatroom.end.vip.VipLiveEndService;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.helper.GiftLongComboHelper;
import com.bytedance.android.livesdk.gift.platform.business.giftwall.GiftWallPreRequestManager;
import com.bytedance.android.livesdk.livecommerce.opt.ECLivePerformanceMonitor;
import com.bytedance.bdp.app.onecard.card.CallHostMethodCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.im.core.api.model.RebootMiscModel;
import com.bytedance.im.core.client.GetUserMsgParams;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.client.mi.IIMSdkClient;
import com.bytedance.im.core.customer_box.CSBBoxManager;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.CmdResult;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.FutureResult;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.csbbox.CSBBox;
import com.bytedance.im.core.module.http.HttpCallback;
import com.bytedance.im.core.module.http.HttpResponse;
import com.bytedance.im.core.proto.Response;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.callback.ITaskDispatchCallback;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.model.ActionTaskModel;
import com.bytedance.ug.sdk.luckydog.api.task.BaseActionTaskExecutor;
import com.bytedance.ug.sdk.luckydog.api.task.taskmanager.ActionTaskManager;
import com.google.android.material.tabs.TabLayout;
import com.google.gson.JsonObject;
import com.im.platform.PlatformAbility;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyOptions;
import com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.internal.IMProxyConversationImpl;
import com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.internal.IMProxyConversationListModelImpl;
import com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.internal.IMProxyConversationModelImpl;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.experiment.ViewHolderBootPreloadExp;
import com.ss.android.ugc.aweme.feed.adapter.LaunchContextAdapter;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant.BtnExemption;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.model.FeedBottomBtnManagerStateVM;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.switchnet.SwitchNetComponent;
import com.ss.android.ugc.aweme.feed.plato.business.pad.keyboardControl.component.PadKeyboardControlComponent;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketUtils;
import com.ss.android.ugc.aweme.homepage.cta.MFTopCornerComponent;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.business.onecardpreviewpage.OneCardMethodStatus;
import com.ss.android.ugc.aweme.im.live.IMLiveStatusViewModel;
import com.ss.android.ugc.aweme.im.sdk.iescore.api.PlatformApi;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.noticepush.NoticePushGuideUI;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.tips.AbsMsgTabLandingDsBannerUI;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.subscription.SubscriptionCard;
import com.ss.android.ugc.aweme.im.sdk.module.stranger.ImAbStrangerGrabageOpt;
import com.ss.android.ugc.aweme.im.sdk.module.stranger.StrangerListTabModeFragment;
import com.ss.android.ugc.aweme.im.sdk.module.stranger.settings.ImStrangerTabTextSettings;
import com.ss.android.ugc.aweme.im.sdk.module.subscription.SubscriptionCardUIModel;
import com.ss.android.ugc.aweme.im.sdk.module.subscription.SubscriptionMessageBoxFragment;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.security.IMSecurityUtils;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.notification.fragment.GeneralNoticeRipsFragment;
import com.ss.android.ugc.aweme.notification.general.FoldNoticeViewHolder;
import com.ss.android.ugc.aweme.notification.general.view.rips.GeneralNoticeContentUI;
import com.ss.android.ugc.aweme.notification.general.view.rips.GeneralNoticeTitleUI;
import com.ss.android.ugc.aweme.notification.general.view.rips.GeneralNoticeTopBusinessTabUI;
import com.ss.android.ugc.aweme.notification.general.view.rips.api.IGeneralNoticeContentApi;
import com.ss.android.ugc.aweme.notification.general.view.rips.api.IGeneralNoticeTitleLogicApi;
import com.ss.android.ugc.aweme.notification.general.view.rips.logic.GeneralNoticeBottomTabUILogic;
import com.ss.android.ugc.aweme.notification.general.view.rips.logic.GeneralNoticeContentUILogic;
import com.ss.android.ugc.aweme.notification.general.view.rips.logic.GeneralNoticeTitleUILogic;
import com.ss.android.ugc.aweme.notification.general.view.rips.logic.GeneralNoticeTopBusinessTabUILogic;
import com.ss.android.ugc.aweme.notification.general.view.rips.logic.GeneralNoticeTypeListLogic;
import com.ss.android.ugc.aweme.notification.general.view.rips.state.LoadingState;
import com.ss.android.ugc.aweme.notification.general.viewmodel.GeneralNotificationViewModel;
import com.ss.android.ugc.aweme.notification.session.storage.GeneralNoticeCacheManager;
import com.ss.android.ugc.aweme.notification.view.NotificationRecyclerView;
import com.ss.android.ugc.aweme.openplatform.bulletjsb.util.CompressTask;
import com.ss.android.ugc.aweme.player.ab.abs.EnableOneSurfaceViewPhase1PagesExp;
import com.ss.android.ugc.aweme.player.ab.abs.EnableSurfaceViewExp;
import com.ss.android.ugc.aweme.preload.ChainStatus;
import com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveSharePackage;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.business.hotspot.HotspotQRShareDialog;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.share.CommonSharePanel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePanelConfig;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeBusinessTabStruct;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeFoldStruct;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeResponse;
import com.ss.android.ugc.aweme.socialnotice.quick.presenter.NoticeFloaterPresenter;
import com.ss.android.ugc.aweme.socialnotice.quick.vm.NoticeTagFilterVM;
import com.ss.android.ugc.aweme.specact.utils.ActivityChangeMonitor;
import com.ss.ugc.aweme.CommonBtnBasicInfoStruct;
import com.ss.ugc.aweme.CommonBtnInfoStruct;
import com.ss.ugc.aweme.CommonBtnStruct;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public class ALambdaS925S0100000_41 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS925S0100000_41(C0IR7 c0ir7, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0ir7;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS925S0100000_41(C960890b0G c960890b0G, int i) {
        super(1);
        this.$t = i;
        this.l0 = c960890b0G;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS925S0100000_41(C14R0 c14r0, int i) {
        super(1);
        this.$t = i;
        this.l0 = c14r0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS925S0100000_41(C14VC c14vc, int i) {
        super(1);
        this.$t = i;
        this.l0 = c14vc;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS925S0100000_41(C14Y7 c14y7, int i) {
        super(1);
        this.$t = i;
        this.l0 = c14y7;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS925S0100000_41(C1D8Q c1d8q, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1d8q;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS925S0100000_41(ECBaseBridgeMethod.IReturn iReturn, int i) {
        super(1);
        this.$t = i;
        this.l0 = iReturn;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS925S0100000_41(VipLiveEndService vipLiveEndService, int i) {
        super(1);
        this.$t = i;
        this.l0 = vipLiveEndService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS925S0100000_41(GiftWallPreRequestManager giftWallPreRequestManager, int i) {
        super(1);
        this.$t = i;
        this.l0 = giftWallPreRequestManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS925S0100000_41(ECLivePerformanceMonitor eCLivePerformanceMonitor, int i) {
        super(1);
        this.$t = i;
        this.l0 = eCLivePerformanceMonitor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS925S0100000_41(IRequestListener iRequestListener, IRequestListener<RebootMiscModel> iRequestListener2) {
        super(1);
        this.$t = iRequestListener2;
        this.l0 = iRequestListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS925S0100000_41(CSBBoxManager cSBBoxManager, int i) {
        super(1);
        this.$t = i;
        this.l0 = cSBBoxManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS925S0100000_41(FutureResult futureResult, FutureResult<CmdResult> futureResult2) {
        super(1);
        this.$t = futureResult2;
        this.l0 = futureResult;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS925S0100000_41(Message message, int i) {
        super(1);
        this.$t = i;
        this.l0 = message;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS925S0100000_41(HttpCallback httpCallback, int i) {
        super(1);
        this.$t = i;
        this.l0 = httpCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS925S0100000_41(ITaskDispatchCallback iTaskDispatchCallback, int i) {
        super(1);
        this.$t = i;
        this.l0 = iTaskDispatchCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS925S0100000_41(ActionTaskModel actionTaskModel, int i) {
        super(1);
        this.$t = i;
        this.l0 = actionTaskModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS925S0100000_41(BaseActionTaskExecutor baseActionTaskExecutor, int i) {
        super(1);
        this.$t = i;
        this.l0 = baseActionTaskExecutor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS925S0100000_41(IMProxyConversationListModelImpl iMProxyConversationListModelImpl, int i) {
        super(1);
        this.$t = i;
        this.l0 = iMProxyConversationListModelImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS925S0100000_41(IMProxyConversationModelImpl iMProxyConversationModelImpl, int i) {
        super(1);
        this.$t = i;
        this.l0 = iMProxyConversationModelImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS925S0100000_41(LaunchContextAdapter launchContextAdapter, int i) {
        super(1);
        this.$t = i;
        this.l0 = launchContextAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS925S0100000_41(FeedBottomBtnManagerStateVM feedBottomBtnManagerStateVM, int i) {
        super(1);
        this.$t = i;
        this.l0 = feedBottomBtnManagerStateVM;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS925S0100000_41(SwitchNetComponent switchNetComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = switchNetComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS925S0100000_41(PadKeyboardControlComponent padKeyboardControlComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = padKeyboardControlComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS925S0100000_41(MFTopCornerComponent mFTopCornerComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = mFTopCornerComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS925S0100000_41(NoticePushGuideUI noticePushGuideUI, int i) {
        super(1);
        this.$t = i;
        this.l0 = noticePushGuideUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS925S0100000_41(AbsMsgTabLandingDsBannerUI absMsgTabLandingDsBannerUI, int i) {
        super(1);
        this.$t = i;
        this.l0 = absMsgTabLandingDsBannerUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS925S0100000_41(SubscriptionMessageBoxFragment subscriptionMessageBoxFragment, int i) {
        super(1);
        this.$t = i;
        this.l0 = subscriptionMessageBoxFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS925S0100000_41(GeneralNoticeRipsFragment generalNoticeRipsFragment, int i) {
        super(1);
        this.$t = i;
        this.l0 = generalNoticeRipsFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS925S0100000_41(FoldNoticeViewHolder foldNoticeViewHolder, int i) {
        super(1);
        this.$t = i;
        this.l0 = foldNoticeViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS925S0100000_41(GeneralNoticeContentUI generalNoticeContentUI, int i) {
        super(1);
        this.$t = i;
        this.l0 = generalNoticeContentUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS925S0100000_41(GeneralNoticeTitleUI generalNoticeTitleUI, int i) {
        super(1);
        this.$t = i;
        this.l0 = generalNoticeTitleUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS925S0100000_41(GeneralNoticeTopBusinessTabUI generalNoticeTopBusinessTabUI, int i) {
        super(1);
        this.$t = i;
        this.l0 = generalNoticeTopBusinessTabUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS925S0100000_41(GeneralNoticeBottomTabUILogic generalNoticeBottomTabUILogic, int i) {
        super(1);
        this.$t = i;
        this.l0 = generalNoticeBottomTabUILogic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS925S0100000_41(GeneralNoticeContentUILogic generalNoticeContentUILogic, int i) {
        super(1);
        this.$t = i;
        this.l0 = generalNoticeContentUILogic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS925S0100000_41(GeneralNoticeTitleUILogic generalNoticeTitleUILogic, int i) {
        super(1);
        this.$t = i;
        this.l0 = generalNoticeTitleUILogic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS925S0100000_41(GeneralNoticeTopBusinessTabUILogic generalNoticeTopBusinessTabUILogic, int i) {
        super(1);
        this.$t = i;
        this.l0 = generalNoticeTopBusinessTabUILogic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS925S0100000_41(GeneralNoticeTypeListLogic generalNoticeTypeListLogic, int i) {
        super(1);
        this.$t = i;
        this.l0 = generalNoticeTypeListLogic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS925S0100000_41(GeneralNoticeCacheManager generalNoticeCacheManager, int i) {
        super(1);
        this.$t = i;
        this.l0 = generalNoticeCacheManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS925S0100000_41(CompressTask compressTask, int i) {
        super(1);
        this.$t = i;
        this.l0 = compressTask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS925S0100000_41(CommonSharePanel.Builder builder, int i) {
        super(1);
        this.$t = i;
        this.l0 = builder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS925S0100000_41(SharePanelConfig.Builder builder, int i) {
        super(1);
        this.$t = i;
        this.l0 = builder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS925S0100000_41(BaseNotice baseNotice, int i) {
        super(1);
        this.$t = i;
        this.l0 = baseNotice;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS925S0100000_41(NoticeResponse noticeResponse, int i) {
        super(1);
        this.$t = i;
        this.l0 = noticeResponse;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS925S0100000_41(NoticeFloaterPresenter noticeFloaterPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = noticeFloaterPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS925S0100000_41(NoticeTagFilterVM noticeTagFilterVM, int i) {
        super(1);
        this.$t = i;
        this.l0 = noticeTagFilterVM;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS925S0100000_41(ActivityChangeMonitor activityChangeMonitor, int i) {
        super(1);
        this.$t = i;
        this.l0 = activityChangeMonitor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS925S0100000_41(StringBuilder sb, int i) {
        super(1);
        this.$t = i;
        this.l0 = sb;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS925S0100000_41(HashSet hashSet, HashSet<String> hashSet2) {
        super(1);
        this.$t = hashSet2;
        this.l0 = hashSet;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS925S0100000_41(List list, List<String> list2) {
        super(1);
        this.$t = list2;
        this.l0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS925S0100000_41(Function1 function1, int i) {
        super(1);
        this.$t = i;
        this.l0 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS925S0100000_41(JSONArray jSONArray, int i) {
        super(1);
        this.$t = i;
        this.l0 = jSONArray;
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
            case 99:
                return invoke$99(this, obj);
            case 100:
                return invoke$100(this, obj);
            case 101:
                return invoke$101(this, obj);
            case 102:
                return invoke$102(this, obj);
            case 103:
                return invoke$103(this, obj);
            case 104:
                return invoke$104(this, obj);
            case 105:
                return invoke$105(this, obj);
            case 106:
                return invoke$106(this, obj);
            case 107:
                return invoke$107(this, obj);
            case 108:
                return invoke$108(this, obj);
            case 109:
                return invoke$109(this, obj);
            case 110:
                return invoke$110(this, obj);
            case 111:
                return invoke$111(this, obj);
            case 112:
                return invoke$112(this, obj);
            case 113:
                return invoke$113(this, obj);
            default:
                return null;
        }
    }

    public final StringBuilder invoke$0(String str) {
        StringBuilder sb = (StringBuilder) this.l0;
        sb.append(str);
        return sb;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        return aLambdaS925S0100000_41.invoke$0((String) obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS925S0100000_41(C20435514r0 c20435514r0, int i) {
        super(1);
        this.$t = i;
        this.l0 = c20435514r0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        ((Function1) aLambdaS925S0100000_41.l0).invoke((C0E66) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        ((Function1) aLambdaS925S0100000_41.l0).invoke((C0E66) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        ((IMLiveStatusViewModel) aLambdaS925S0100000_41.l0).tr("heartBeat");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        ((IRequestListener) aLambdaS925S0100000_41.l0).onSuccess((RebootMiscModel) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        ((IRequestListener) aLambdaS925S0100000_41.l0).onSuccess((Response) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        ((IRequestListener) aLambdaS925S0100000_41.l0).onSuccess(((C1294450jgG) obj).LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        TextView textView = ((NoticePushGuideUI) aLambdaS925S0100000_41.l0).mTitleText;
        if (textView != null) {
            textView.setText(charSequence);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        ((GiftLongComboHelper) aLambdaS925S0100000_41.l0).LIZIZ(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        ((GeneralNoticeContentUILogic) aLambdaS925S0100000_41.l0).handleData((NoticeResponse) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        C2047507tO s = (C2047507tO) obj;
        Intrinsics.checkNotNullParameter(s, "s");
        ((GeneralNoticeContentUILogic) aLambdaS925S0100000_41.l0).updateNoticeId = s;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        NoticeResponse noticeResponse = (NoticeResponse) obj;
        GeneralNoticeTitleUILogic generalNoticeTitleUILogic = (GeneralNoticeTitleUILogic) aLambdaS925S0100000_41.l0;
        Intrinsics.checkNotNull(noticeResponse);
        generalNoticeTitleUILogic.hookResponse(noticeResponse);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        NoticeResponse noticeResponse = (NoticeResponse) obj;
        GeneralNoticeTopBusinessTabUILogic generalNoticeTopBusinessTabUILogic = (GeneralNoticeTopBusinessTabUILogic) aLambdaS925S0100000_41.l0;
        Intrinsics.checkNotNull(noticeResponse);
        generalNoticeTopBusinessTabUILogic.hookResponse(noticeResponse);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        ((GeneralNoticeTypeListLogic) aLambdaS925S0100000_41.l0).showTypeList(((NoticeResponse) obj).noticeTypeList);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        ((GeneralNoticeCacheManager) aLambdaS925S0100000_41.l0).LJI((List) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        ((CompressTask) aLambdaS925S0100000_41.l0).LIZJ.invoke(null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS925S0100000_41(GiftLongComboHelper giftLongComboHelper, int i) {
        super(1);
        this.$t = i;
        this.l0 = giftLongComboHelper;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        if (obj != null) {
            ((JSONArray) aLambdaS925S0100000_41.l0).put(GaiaXExpression.Companion.create(obj));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) throws JSONException {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ECBaseBridgeMethod.IReturn iReturn = (ECBaseBridgeMethod.IReturn) aLambdaS925S0100000_41.l0;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("operate_result", zBooleanValue);
        iReturn.onSuccess(jSONObject);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        SharePackage newSharePackage = (SharePackage) obj;
        Intrinsics.checkNotNullParameter(newSharePackage, "newSharePackage");
        LiveSharePackage.Companion.LJIIJJI(newSharePackage.getExtras(), ((ShareParams) aLambdaS925S0100000_41.l0).getLiveCommonShareParams());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((HotspotQRShareDialog) aLambdaS925S0100000_41.l0).dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        SharePackage newSharePackage = (SharePackage) obj;
        Intrinsics.checkNotNullParameter(newSharePackage, "newSharePackage");
        ((Function1) aLambdaS925S0100000_41.l0).invoke(newSharePackage);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        SharePackage newSharePackage = (SharePackage) obj;
        Intrinsics.checkNotNullParameter(newSharePackage, "newSharePackage");
        ((Function1) aLambdaS925S0100000_41.l0).invoke(newSharePackage);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        SharePackage newSharePackage = (SharePackage) obj;
        Intrinsics.checkNotNullParameter(newSharePackage, "newSharePackage");
        ((Function1) aLambdaS925S0100000_41.l0).invoke(newSharePackage);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        InterfaceC1094210eTI it = (InterfaceC1094210eTI) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(((SharePanelConfig.Builder) aLambdaS925S0100000_41.l0).getBannedChannels().contains(it.key()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        C20461914vG it = (C20461914vG) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(Intrinsics.areEqual(it.LJFF(), ((BaseNotice) aLambdaS925S0100000_41.l0).getNid()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        C20461914vG it = (C20461914vG) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        List list = (List) aLambdaS925S0100000_41.l0;
        String strLJFF = it.LJFF();
        if (strLJFF == null) {
            strLJFF = "";
        }
        return Boolean.valueOf(list.contains(strLJFF));
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        Boolean bool = (Boolean) obj;
        ECLivePerformanceMonitor eCLivePerformanceMonitor = (ECLivePerformanceMonitor) aLambdaS925S0100000_41.l0;
        Intrinsics.checkNotNull(bool);
        eCLivePerformanceMonitor.LJIILJJIL(2, bool.booleanValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        String scene = (String) obj;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Lazy lazy = IMSecurityUtils.LIZ;
        IMSecurityUtils.LIZIZ().LIZLLL(((NoticeFloaterPresenter) aLambdaS925S0100000_41.l0).c, scene);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        C15AV setState = (C15AV) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        List list = (List) aLambdaS925S0100000_41.l0;
        int i = setState.LIZIZ;
        setState.getClass();
        return new C15AV(list, i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        Activity activity = (Activity) obj;
        if (activity != null) {
            ActivityChangeMonitor activityChangeMonitor = (ActivityChangeMonitor) aLambdaS925S0100000_41.l0;
            String name = activity.getClass().getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            activityChangeMonitor.LIZ(name);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        Exception it = (Exception) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC20413314nQ cSBBoxBridge = ((CSBBoxManager) aLambdaS925S0100000_41.l0).getBridge().getCSBBoxBridge();
        if (cSBBoxBridge != null) {
            C20405914mE.LIZIZ(cSBBoxBridge, "CSBBoxMgr delete set hint", it, 4);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        Exception it = (Exception) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC20413314nQ cSBBoxBridge = ((CSBBoxManager) aLambdaS925S0100000_41.l0).getBridge().getCSBBoxBridge();
        if (cSBBoxBridge != null) {
            C20405914mE.LIZIZ(cSBBoxBridge, "CSBBoxMgr update set hint", it, 4);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        Exception it = (Exception) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC20413314nQ cSBBoxBridge = ((CSBBoxManager) aLambdaS925S0100000_41.l0).getBridge().getCSBBoxBridge();
        if (cSBBoxBridge != null) {
            C20405914mE.LIZIZ(cSBBoxBridge, "CSBBoxMgr rebuild set hint", it, 4);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        FutureResult futureResult = (FutureResult) aLambdaS925S0100000_41.l0;
        CmdResult cmdResult = new CmdResult(zBooleanValue, false, "");
        cmdResult.LIZIZ = true;
        futureResult.LIZ(cmdResult);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        C15F7 batchSyncTo = (C15F7) obj;
        Intrinsics.checkNotNullParameter(batchSyncTo, "$this$batchSyncTo");
        ALambdaS925S0100000_41 aLambdaS925S0100000_412 = new ALambdaS925S0100000_41((Function1) aLambdaS925S0100000_41.l0, 18);
        batchSyncTo.getClass();
        batchSyncTo.LIZIZ = aLambdaS925S0100000_412;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        C15F7 batchSyncTo = (C15F7) obj;
        Intrinsics.checkNotNullParameter(batchSyncTo, "$this$batchSyncTo");
        ALambdaS925S0100000_41 aLambdaS925S0100000_412 = new ALambdaS925S0100000_41((Function1) aLambdaS925S0100000_41.l0, 20);
        batchSyncTo.getClass();
        batchSyncTo.LIZIZ = aLambdaS925S0100000_412;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        ((Boolean) obj).booleanValue();
        ActionTaskManager actionTaskManager = ActionTaskManager.INSTANCE;
        ActionTaskModel actionTaskModel = (ActionTaskModel) aLambdaS925S0100000_41.l0;
        actionTaskManager.getClass();
        ActionTaskManager.LJJIIJZLJL(actionTaskModel, "luckydog_task_manager_open_success", null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        ((Boolean) obj).booleanValue();
        ITaskDispatchCallback iTaskDispatchCallback = (ITaskDispatchCallback) aLambdaS925S0100000_41.l0;
        if (iTaskDispatchCallback != null) {
            iTaskDispatchCallback.onDispatchFail("unique conflict");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        Conversation conversation = (Conversation) obj;
        Intrinsics.checkNotNull(conversation);
        return new IMProxyConversationImpl(conversation, new WeakReference(((IMProxyConversationListModelImpl) aLambdaS925S0100000_41.l0).LIZ));
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        Conversation conversation = (Conversation) obj;
        Intrinsics.checkNotNull(conversation);
        return new IMProxyConversationImpl(conversation, new WeakReference(((IMProxyConversationModelImpl) aLambdaS925S0100000_41.l0).LIZIZ));
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        Conversation conversation = (Conversation) obj;
        Intrinsics.checkNotNull(conversation);
        return new IMProxyConversationImpl(conversation, new WeakReference(((IMProxyConversationModelImpl) aLambdaS925S0100000_41.l0).LIZIZ));
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        Conversation conversation = (Conversation) obj;
        Intrinsics.checkNotNull(conversation);
        return new IMProxyConversationImpl(conversation, new WeakReference(((IMProxyConversationModelImpl) aLambdaS925S0100000_41.l0).LIZIZ));
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        SharePackage it = (SharePackage) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        new CommonSharePanel((CommonSharePanel.Builder) aLambdaS925S0100000_41.l0).LIZ(AFLambdaS399S0000000_41.get$arr$(26));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        Float f = (Float) obj;
        MFTopCornerComponent mFTopCornerComponent = (MFTopCornerComponent) aLambdaS925S0100000_41.l0;
        Intrinsics.checkNotNull(f);
        mFTopCornerComponent.LLIILZL(f.floatValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        IRequestListener iRequestListener = (IRequestListener) aLambdaS925S0100000_41.l0;
        PlatformApi.Companion companion = PlatformApi.Companion.LIZ;
        iRequestListener.onFailure(PlatformApi.Companion.LIZIZ((Throwable) obj));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        IRequestListener iRequestListener = (IRequestListener) aLambdaS925S0100000_41.l0;
        PlatformApi.Companion companion = PlatformApi.Companion.LIZ;
        iRequestListener.onFailure(PlatformApi.Companion.LIZIZ((Throwable) obj));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        IRequestListener iRequestListener = (IRequestListener) aLambdaS925S0100000_41.l0;
        PlatformApi.Companion companion = PlatformApi.Companion.LIZ;
        iRequestListener.onFailure(PlatformApi.Companion.LIZIZ((Throwable) obj));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        int i;
        View myView = ((NoticePushGuideUI) aLambdaS925S0100000_41.l0).getMyView();
        if (((Boolean) obj).booleanValue()) {
            i = 0;
        } else {
            i = 8;
        }
        myView.setVisibility(i);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(Intrinsics.areEqual(((VipLiveEndService) aLambdaS925S0100000_41.l0).LJFF.getValue(), Boolean.TRUE));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        ((AbsMsgTabLandingDsBannerUI) aLambdaS925S0100000_41.l0).getRipsContext().LIZLLL(((AbsMsgTabLandingDsBannerUI) aLambdaS925S0100000_41.l0).getClass());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((AbsMsgTabLandingDsBannerUI) aLambdaS925S0100000_41.l0).showWithAnimation();
        } else {
            ((AbsMsgTabLandingDsBannerUI) aLambdaS925S0100000_41.l0).dismissWithAnimation();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        CrashlyticsWrapper.logException((Throwable) obj);
        C1497605mt c1497605mt = ((SubscriptionMessageBoxFragment) aLambdaS925S0100000_41.l0).f;
        if (c1497605mt != null) {
            c1497605mt.LLLLLLZZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        InterfaceC1866910yZa scopedData = (InterfaceC1866910yZa) obj;
        Intrinsics.checkNotNullParameter(scopedData, "$this$scopedData");
        scopedData.LIZLLL(C15AD.class, ((GeneralNoticeRipsFragment) aLambdaS925S0100000_41.l0).h, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            ((GeneralNoticeContentUI) aLambdaS925S0100000_41.l0).changeLoadingViewStatus(bool.booleanValue());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        C15AU c15au;
        Integer num = (Integer) obj;
        if (num != null) {
            GeneralNoticeContentUI generalNoticeContentUI = (GeneralNoticeContentUI) aLambdaS925S0100000_41.l0;
            if (num.intValue() == 0 && (c15au = generalNoticeContentUI.mAdapter) != null) {
                c15au.z = 0;
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        List list = (List) obj;
        if (list != null) {
            GeneralNoticeContentUI generalNoticeContentUI = (GeneralNoticeContentUI) aLambdaS925S0100000_41.l0;
            C15AU c15au = generalNoticeContentUI.mAdapter;
            if (c15au != null) {
                c15au.setData(list);
            }
            C15AU c15au2 = generalNoticeContentUI.mAdapter;
            if (c15au2 != null) {
                c15au2.notifyDataSetChanged();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        List<? extends BaseNotice> list;
        boolean z;
        C15AH c15ah = (C15AH) obj;
        GeneralNoticeContentUI generalNoticeContentUI = (GeneralNoticeContentUI) aLambdaS925S0100000_41.l0;
        if (c15ah != null) {
            list = c15ah.LIZ;
            z = c15ah.LIZIZ;
        } else {
            list = null;
            z = false;
        }
        generalNoticeContentUI.onRefreshResult(list, z);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        List<? extends BaseNotice> list;
        boolean z;
        C15AK c15ak = (C15AK) obj;
        GeneralNoticeContentUI generalNoticeContentUI = (GeneralNoticeContentUI) aLambdaS925S0100000_41.l0;
        if (c15ak != null) {
            list = c15ak.LIZ;
            z = c15ak.LIZIZ;
        } else {
            list = null;
            z = false;
        }
        generalNoticeContentUI.onLoadMoreResult(list, z);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            ((GeneralNoticeTitleUI) aLambdaS925S0100000_41.l0).refreshTitle(bool.booleanValue());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        C969770bEa setState = (C969770bEa) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return new C969770bEa(((NoticeResponse) aLambdaS925S0100000_41.l0).tabStructList, setState.b);
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        C15AF setState = (C15AF) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C15AF.LIZ(setState, null, null, null, (BaseNotice) aLambdaS925S0100000_41.l0, null, false, null, null, 247);
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        C15AA setState = (C15AA) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C15AA.LIZ(setState, null, null, ((NoticeResponse) aLambdaS925S0100000_41.l0).name, null, null, null, false, 0, false, 507);
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        C15AA setState = (C15AA) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C15AA.LIZ(setState, null, ((NoticeResponse) aLambdaS925S0100000_41.l0).noticeConfigStructList, null, null, null, null, false, 0, false, 509);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) throws JSONException {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ECBaseBridgeMethod.IReturn iReturn = (ECBaseBridgeMethod.IReturn) aLambdaS925S0100000_41.l0;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("operate_result", zBooleanValue);
        iReturn.onSuccess(jSONObject);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        C0UUP setState = (C0UUP) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        List<NoticeBusinessTabStruct> list = ((NoticeResponse) aLambdaS925S0100000_41.l0).businessSubTabList;
        setState.getClass();
        return new C0UUP(list);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS925S0100000_41(StrangerListTabModeFragment strangerListTabModeFragment, int i) {
        super(1);
        this.$t = i;
        this.l0 = strangerListTabModeFragment;
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        C20462914vQ build = (C20462914vQ) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.LIZJ = null;
        build.LIZLLL = new ALambdaS872S0100000_41((C14R0) aLambdaS925S0100000_41.l0, CameraPositionSearchWaitTime.DEFAULT);
        build.LJ = new ALambdaS925S0100000_41((C14R0) aLambdaS925S0100000_41.l0, 99);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        C20462914vQ build = (C20462914vQ) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.LIZJ = new ALambdaS932S0100000_48((C1D8Q) aLambdaS925S0100000_41.l0, 344);
        build.LIZLLL = new ALambdaS872S0100000_41((C1D8Q) aLambdaS925S0100000_41.l0, 201);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        C159X c159x;
        C15AV it = (C15AV) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        NoticeTagFilterVM noticeTagFilterVM = (NoticeTagFilterVM) aLambdaS925S0100000_41.l0;
        List<C159X> list = it.LIZ;
        if (list != null) {
            c159x = (C159X) CollectionsKt___CollectionsKt.getOrNull(list, it.LIZIZ);
        } else {
            c159x = null;
        }
        noticeTagFilterVM.e = c159x;
        NoticeTagFilterVM noticeTagFilterVM2 = (NoticeTagFilterVM) aLambdaS925S0100000_41.l0;
        noticeTagFilterVM2.gl1(noticeTagFilterVM2.e);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        Response response = (Response) obj;
        HttpCallback httpCallback = (HttpCallback) aLambdaS925S0100000_41.l0;
        if (httpCallback != null) {
            HttpResponse.Builder builder = new HttpResponse.Builder();
            builder.code(CameraPositionSearchWaitTime.DEFAULT);
            builder.LIZ.LIZLLL = response;
            httpCallback.onResponse(builder.build(), "", "", CameraPositionSearchWaitTime.DEFAULT);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        ((Boolean) obj).booleanValue();
        CSBBox cSBBox = ((CSBBoxManager) aLambdaS925S0100000_41.l0).b.b;
        if (cSBBox != null) {
            CSBBoxManager cSBBoxManager = (CSBBoxManager) aLambdaS925S0100000_41.l0;
            cSBBox.LJIIIZ();
            cSBBoxManager.k3(cSBBox, "markReadAllCSBConversation");
            cSBBoxManager.getUnReadCountHelper().r3(false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Function1 function1 = (Function1) aLambdaS925S0100000_41.l0;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(it, 10));
        Iterator it2 = it.iterator();
        while (it2.hasNext()) {
            arrayList.add(function1.invoke(it2.next()));
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Function1 function1 = (Function1) aLambdaS925S0100000_41.l0;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(it, 10));
        Iterator it2 = it.iterator();
        while (it2.hasNext()) {
            arrayList.add(function1.invoke(it2.next()));
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        WTOSchedulerNotify it = (WTOSchedulerNotify) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C14Y7 listener = (C14Y7) aLambdaS925S0100000_41.l0;
        it.getClass();
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((CopyOnWriteArrayList) it.LIZIZ.getValue()).remove(listener);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        Throwable th = (Throwable) obj;
        Context context = ((PadKeyboardControlComponent) aLambdaS925S0100000_41.l0).getContext();
        if (context != null) {
            PadKeyboardControlComponent.LJLJJLL((PadKeyboardControlComponent) aLambdaS925S0100000_41.l0, context, R.string.network_unavailable);
        }
        PadKeyboardControlComponent padKeyboardControlComponent = (PadKeyboardControlComponent) aLambdaS925S0100000_41.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("r key press, dislike fail, error msg: ");
        sb.append(th);
        padKeyboardControlComponent.LJLIL(6, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        WTOSchedulerNotify it = (WTOSchedulerNotify) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C14Y6 listener = (C14Y6) aLambdaS925S0100000_41.l0;
        it.getClass();
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((CopyOnWriteArrayList) it.LIZ.getValue()).remove(listener);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        C20309514Sc it = (C20309514Sc) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Boolean boolValueOf = Boolean.valueOf(((HashSet) aLambdaS925S0100000_41.l0).contains(it.LIZ));
        if (!boolValueOf.booleanValue()) {
            C20453414tt c20453414tt = it.LIZIZ;
            synchronized (c20453414tt) {
                QmiHandler.removeCallbacksAndMessages2(c20453414tt.LIZJ, null);
                CountDownTimerC20454314u2 countDownTimerC20454314u2 = c20453414tt.LIZIZ;
                if (countDownTimerC20454314u2 != null) {
                    countDownTimerC20454314u2.cancel();
                }
            }
        }
        return boolValueOf;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        String str = ((StrangerListTabModeFragment) aLambdaS925S0100000_41.l0).c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getGarbageStrangerCount error, throwable=");
        sb.append(((Throwable) obj).getStackTrace());
        IMLog.e(str, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        String str = ((StrangerListTabModeFragment) aLambdaS925S0100000_41.l0).c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getUnReadConversationSetSize error, throwable=");
        sb.append(((Throwable) obj).getStackTrace());
        IMLog.e(str, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        C1497605mt c1497605mt;
        DmtStatusView dmtStatusView;
        Throwable th = (Throwable) obj;
        SubscriptionMessageBoxFragment subscriptionMessageBoxFragment = (SubscriptionMessageBoxFragment) aLambdaS925S0100000_41.l0;
        subscriptionMessageBoxFragment.getClass();
        CrashlyticsWrapper.logException(th);
        if (th != null && (c1497605mt = subscriptionMessageBoxFragment.f) != null) {
            if (c1497605mt.isShowFooter()) {
                c1497605mt.setShowFooter(false);
                c1497605mt.notifyDataSetChanged();
            }
            if (c1497605mt.getItemCount() == 0 && (dmtStatusView = subscriptionMessageBoxFragment.c) != null) {
                dmtStatusView.showError();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        Context context;
        GeneralNotificationViewModel generalNotificationViewModelLIZ;
        LiveData liveData;
        C2047507tO nid = (C2047507tO) obj;
        Intrinsics.checkNotNullParameter(nid, "nid");
        NotificationRecyclerView notificationRecyclerView = ((GeneralNoticeContentUI) aLambdaS925S0100000_41.l0).mRecyclerView;
        if (notificationRecyclerView != null && (context = notificationRecyclerView.getContext()) != null && (context instanceof FragmentActivity) && (generalNotificationViewModelLIZ = C1471205id.LIZ((FragmentActivity) context)) != null && (liveData = (LiveData) generalNotificationViewModelLIZ.a.getValue()) != null) {
            liveData.setValue(nid);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        ExtraResponse it = (ExtraResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DATA data = it.LIZJ;
        GiftWallPreRequestManager giftWallPreRequestManager = (GiftWallPreRequestManager) aLambdaS925S0100000_41.l0;
        JsonObject jsonObject = (JsonObject) data;
        giftWallPreRequestManager.getClass();
        C13HZ c13hz = C13HZ.LIZ;
        ALambdaS566S0200000_41 aLambdaS566S0200000_41 = new ALambdaS566S0200000_41(giftWallPreRequestManager, jsonObject, 5);
        c13hz.getClass();
        C13HZ.LIZIZ(aLambdaS566S0200000_41);
        return jsonObject;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        C15AU c15au;
        int iIntValue;
        C15AN c15an = (C15AN) obj;
        if (c15an != null && (c15au = ((GeneralNoticeContentUI) aLambdaS925S0100000_41.l0).mAdapter) != null) {
            Integer num = c15an.LIZ;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            String toastText = PlatformAbility.LIZIZ.getSocialNotice().LJFF(c15an.LIZIZ);
            Intrinsics.checkNotNullParameter(toastText, "toastText");
            c15au.z = Math.max(0, c15au.z - iIntValue);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        LoadingState loadingState = (LoadingState) obj;
        if (loadingState != null) {
            GeneralNoticeContentUI generalNoticeContentUI = (GeneralNoticeContentUI) aLambdaS925S0100000_41.l0;
            switch (C15AG.LIZ[loadingState.ordinal()]) {
                case 1:
                    generalNoticeContentUI.showLoadMoreLoading();
                    break;
                case 2:
                    generalNoticeContentUI.showLoadMoreError();
                    break;
                case 3:
                    generalNoticeContentUI.showLoadError();
                    break;
                case 4:
                    generalNoticeContentUI.netError();
                    break;
                case 5:
                    generalNoticeContentUI.showLoadEmpty();
                    break;
                case 6:
                    generalNoticeContentUI.resetStatusView();
                    break;
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        List<NoticeBusinessTabStruct> list = (List) obj;
        if (list != null) {
            RecyclerView recyclerView = ((GeneralNoticeTopBusinessTabUI) aLambdaS925S0100000_41.l0).mTopBusinessTab;
            if (recyclerView != null) {
                recyclerView.setVisibility(0);
            }
            C08PE c08pe = ((GeneralNoticeTopBusinessTabUI) aLambdaS925S0100000_41.l0).mTopBusinessTabAdapter;
            c08pe.getClass();
            c08pe.b = list;
            c08pe.notifyDataSetChanged();
            ((GeneralNoticeTopBusinessTabUI) aLambdaS925S0100000_41.l0).mTopBusinessTabAdapter.notifyDataSetChanged();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        ExtraResponse it = (ExtraResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DATA data = it.LIZJ;
        GiftWallPreRequestManager giftWallPreRequestManager = (GiftWallPreRequestManager) aLambdaS925S0100000_41.l0;
        JsonObject jsonObject = (JsonObject) data;
        giftWallPreRequestManager.getClass();
        C13HZ c13hz = C13HZ.LIZ;
        ALambdaS566S0200000_41 aLambdaS566S0200000_41 = new ALambdaS566S0200000_41(giftWallPreRequestManager, jsonObject, 6);
        c13hz.getClass();
        C13HZ.LIZIZ(aLambdaS566S0200000_41);
        return jsonObject;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        List mutableList;
        List<BaseNotice> items;
        C15AF setState = (C15AF) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        NoticeResponse noticeResponse = ((GeneralNoticeContentUILogic) aLambdaS925S0100000_41.l0).mData;
        if (noticeResponse != null && (items = noticeResponse.getItems()) != null) {
            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) items);
        } else {
            mutableList = null;
        }
        return C15AF.LIZ(setState, null, null, null, null, mutableList, false, null, null, 239);
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        List arrayList;
        boolean z;
        C15AF setState = (C15AF) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        NoticeResponse noticeResponse = ((GeneralNoticeContentUILogic) aLambdaS925S0100000_41.l0).mData;
        if (noticeResponse == null || (arrayList = noticeResponse.items) == null) {
            arrayList = new ArrayList();
        }
        NoticeResponse noticeResponse2 = ((GeneralNoticeContentUILogic) aLambdaS925S0100000_41.l0).mData;
        if (noticeResponse2 != null) {
            z = noticeResponse2.hasMore;
        } else {
            z = false;
        }
        return C15AF.LIZ(setState, null, new C15AH(arrayList, z), null, null, null, false, null, null, 253);
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        List<BaseNotice> items;
        boolean z;
        C15AF setState = (C15AF) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        NoticeResponse noticeResponse = ((GeneralNoticeContentUILogic) aLambdaS925S0100000_41.l0).mData;
        if (noticeResponse != null) {
            items = noticeResponse.getItems();
        } else {
            items = null;
        }
        NoticeResponse noticeResponse2 = ((GeneralNoticeContentUILogic) aLambdaS925S0100000_41.l0).mData;
        if (noticeResponse2 != null) {
            z = noticeResponse2.hasMore;
        } else {
            z = false;
        }
        return C15AF.LIZ(setState, null, null, new C15AK(items, z), null, null, false, null, null, 251);
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        List mutableList;
        List<BaseNotice> items;
        C15AF setState = (C15AF) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        NoticeResponse noticeResponse = ((GeneralNoticeContentUILogic) aLambdaS925S0100000_41.l0).mData;
        if (noticeResponse != null && (items = noticeResponse.getItems()) != null) {
            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) items);
        } else {
            mutableList = null;
        }
        return C15AF.LIZ(setState, null, null, null, null, mutableList, false, null, null, 239);
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        C15AA setState = (C15AA) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C15AA.LIZ(setState, null, null, null, null, null, Boolean.valueOf(((NoticeResponse) aLambdaS925S0100000_41.l0).showSettingEntrance), false, 0, false, 479);
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        C15AA setState = (C15AA) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C15AA.LIZ(setState, null, null, null, null, Boolean.valueOf(((C960890b0G) aLambdaS925S0100000_41.l0).LIZIZ), null, false, 0, false, 495);
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        C15AA setState = (C15AA) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        boolean z = true;
        if (((C0IR7) aLambdaS925S0100000_41.l0).LIZIZ != 1) {
            z = false;
        }
        return C15AA.LIZ(setState, null, null, null, Boolean.valueOf(z), null, null, false, 0, false, 503);
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        if (iIntValue == 13) {
            ((C14R0) aLambdaS925S0100000_41.l0).LIZLLL.invoke();
        } else {
            Function1<? super Integer, Unit> function1 = ((C14R0) aLambdaS925S0100000_41.l0).LIZJ;
            if (function1 != null) {
                function1.invoke(Integer.valueOf(iIntValue));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS925S0100000_41(IMLiveStatusViewModel iMLiveStatusViewModel, int i) {
        super(1);
        this.$t = i;
        this.l0 = iMLiveStatusViewModel;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        Object objCreateFailure;
        ((Boolean) obj).booleanValue();
        ActionTaskManager actionTaskManager = ActionTaskManager.INSTANCE;
        LuckyDogLogger.i(ActionTaskManager.b, "发生unique冲突, 停止老任务");
        ((BaseActionTaskExecutor) aLambdaS925S0100000_41.l0).stop();
        String globalTaskId = ((BaseActionTaskExecutor) aLambdaS925S0100000_41.l0).getSelfActionModel().getGlobalTaskId();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(MiPushCommandMessage.KEY_REASON, "unique_conflict");
            ActionTaskModel selfActionModel = ((BaseActionTaskExecutor) aLambdaS925S0100000_41.l0).getSelfActionModel();
            actionTaskManager.getClass();
            ActionTaskManager.LJJIIJZLJL(selfActionModel, "luckydog_task_manager_failure", jSONObject);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.ta.taskmanager.ActionTaskManager$getUniqueConflictJudgeResult$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            LuckyDogLogger.e(ActionTaskManager.b, thM1869exceptionOrNullimpl.getLocalizedMessage());
        }
        ActionTaskManager actionTaskManager2 = ActionTaskManager.INSTANCE;
        actionTaskManager2.LJIJI(globalTaskId);
        actionTaskManager2.LJJIIJ(globalTaskId);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        IMProxyOptions iMProxyOptionsLIZIZ;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        C20435514r0 c20435514r0 = (C20435514r0) aLambdaS925S0100000_41.l0;
        if (zBooleanValue != c20435514r0.LIZLLL && (iMProxyOptionsLIZIZ = c20435514r0.LIZIZ()) != null && iMProxyOptionsLIZIZ.LIZIZ() && ((C20435514r0) aLambdaS925S0100000_41.l0).LIZJ().getIIMSdkEnvService().isLogin()) {
            C20435514r0 c20435514r02 = (C20435514r0) aLambdaS925S0100000_41.l0;
            if (!c20435514r02.LJ) {
                IIMSdkClient iIMSdkClientLIZJ = c20435514r02.LIZJ();
                GetUserMsgParams.Builder builder = new GetUserMsgParams.Builder(3);
                builder.withAll();
                iIMSdkClientLIZJ.syncMsgByUser(builder.build());
            }
        }
        ((C20435514r0) aLambdaS925S0100000_41.l0).LIZLLL = zBooleanValue;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        ((Number) obj).intValue();
        if (((LaunchContextAdapter) aLambdaS925S0100000_41.l0).LIZ.getCount() > 1) {
            return ChainStatus.BLOCK;
        }
        if (((LaunchContextAdapter) aLambdaS925S0100000_41.l0).LIZ.getCount() == 1) {
            String eventType = ((LaunchContextAdapter) aLambdaS925S0100000_41.l0).LIZ.getEventType();
            if (ViewHolderBootPreloadExp.LIZIZ().LIZ() != 2 && (ViewHolderBootPreloadExp.LIZIZ().LIZ() != 1 || EnableSurfaceViewExp.LIZ(eventType) || EnableOneSurfaceViewPhase1PagesExp.LIZ(eventType))) {
                return ChainStatus.PASS;
            }
        }
        if (((LaunchContextAdapter) aLambdaS925S0100000_41.l0).LIZ.getCount() == 1) {
            return ChainStatus.BLOCK;
        }
        return ChainStatus.PASS;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        Integer num = (Integer) obj;
        if (num != null) {
            if (num.intValue() == 5) {
                if (C855730Xaq.LIZJ.LIZ(0, "key_switch_net_permission_r") != 1) {
                    SwitchNetComponent switchNetComponent = (SwitchNetComponent) aLambdaS925S0100000_41.l0;
                    switchNetComponent.LJJZ(new ALambdaS872S0100000_41(switchNetComponent, 170));
                }
            } else if (num.intValue() == 6) {
                SwitchNetComponent switchNetComponent2 = (SwitchNetComponent) aLambdaS925S0100000_41.l0;
                switchNetComponent2.LJL(new ALambdaS872S0100000_41(switchNetComponent2, 171));
            } else {
                num.intValue();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        boolean z;
        try {
            JSONObject jSONObject = new JSONObject((String) obj);
            C14VC c14vc = (C14VC) aLambdaS925S0100000_41.l0;
            int iOptInt = jSONObject.optInt("code");
            int iOptInt2 = jSONObject.optInt("is_cancel_pay");
            int iOptInt3 = jSONObject.optInt("dismiss_pop_up");
            boolean z2 = true;
            if (iOptInt == 1 && iOptInt2 != 1) {
                z = true;
            } else {
                z = false;
            }
            if (iOptInt3 != 1) {
                z2 = false;
            }
            c14vc.LJFF("", false, z, z2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.red.ut.RedPacketUtils$verifyByBizCode$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LJI(e, false, false, 14);
            ((C14VC) aLambdaS925S0100000_41.l0).LJFF("", false, false, false);
        }
        RedPacketUtils.LJ = null;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        Pair result = (Pair) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.getFirst() == OneCardMethodStatus.NORMAL) {
            ((CallHostMethodCallback) aLambdaS925S0100000_41.l0).onSuccess((JSONObject) result.getSecond());
        } else {
            CallHostMethodCallback callHostMethodCallback = (CallHostMethodCallback) aLambdaS925S0100000_41.l0;
            JSONObject jSONObject = (JSONObject) result.getSecond();
            callHostMethodCallback.LIZ(((OneCardMethodStatus) result.getFirst()).getStatusCode(), ((OneCardMethodStatus) result.getFirst()).getStatusMessage(), jSONObject);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) throws JSONException {
        String str;
        C1835810xlQ c1835810xlQ = (C1835810xlQ) obj;
        if (c1835810xlQ == null || (c1835810xlQ.LIZIZ == 0 && ((str = c1835810xlQ.LIZJ) == null || str.length() == 0))) {
            ((Function1) aLambdaS925S0100000_41.l0).invoke(new Pair(OneCardMethodStatus.NORMAL, null));
        } else {
            Function1 function1 = (Function1) aLambdaS925S0100000_41.l0;
            OneCardMethodStatus oneCardMethodStatus = OneCardMethodStatus.SEND_MSG_FAIL;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("status_code", c1835810xlQ.LIZIZ);
            String str2 = c1835810xlQ.LIZJ;
            if (str2 == null) {
                str2 = "消息发送失败";
            }
            jSONObject.put("status_message", str2);
            function1.invoke(new Pair(oneCardMethodStatus, jSONObject));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        Pair result = (Pair) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.getFirst() == OneCardMethodStatus.NORMAL) {
            ((CallHostMethodCallback) aLambdaS925S0100000_41.l0).onSuccess((JSONObject) result.getSecond());
        } else {
            CallHostMethodCallback callHostMethodCallback = (CallHostMethodCallback) aLambdaS925S0100000_41.l0;
            JSONObject jSONObject = (JSONObject) result.getSecond();
            callHostMethodCallback.LIZ(((OneCardMethodStatus) result.getFirst()).getStatusCode(), ((OneCardMethodStatus) result.getFirst()).getStatusMessage(), jSONObject);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        IMLog.i(((StrangerListTabModeFragment) aLambdaS925S0100000_41.l0).c, "markAllRead success");
        ImageView imageView = null;
        if (!ImAbStrangerGrabageOpt.LIZ()) {
            ImTextTitleBar imTextTitleBar = ((StrangerListTabModeFragment) aLambdaS925S0100000_41.l0).f;
            if (imTextTitleBar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("titleBar");
                imTextTitleBar = null;
            }
            imTextTitleBar.setRightText((String) ((StrangerListTabModeFragment) aLambdaS925S0100000_41.l0).w.getValue());
        }
        ImageView imageView2 = ((StrangerListTabModeFragment) aLambdaS925S0100000_41.l0).j;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingView");
        } else {
            imageView = imageView2;
        }
        imageView.setVisibility(8);
        ((StrangerListTabModeFragment) aLambdaS925S0100000_41.l0).refreshData();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        IMLog.e(((StrangerListTabModeFragment) aLambdaS925S0100000_41.l0).c, "markAllRead failed");
        ImageView imageView = null;
        if (!ImAbStrangerGrabageOpt.LIZ()) {
            ImTextTitleBar imTextTitleBar = ((StrangerListTabModeFragment) aLambdaS925S0100000_41.l0).f;
            if (imTextTitleBar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("titleBar");
                imTextTitleBar = null;
            }
            imTextTitleBar.setRightText((String) ((StrangerListTabModeFragment) aLambdaS925S0100000_41.l0).w.getValue());
        }
        ImageView imageView2 = ((StrangerListTabModeFragment) aLambdaS925S0100000_41.l0).j;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingView");
        } else {
            imageView = imageView2;
        }
        imageView.setVisibility(8);
        FragmentActivity activity = ((StrangerListTabModeFragment) aLambdaS925S0100000_41.l0).getActivity();
        if (activity != null) {
            C1745020vOz.LJII(activity, R.string.__res_0x7f114529, 0, 12);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        boolean zLIZLLL;
        C205048155f c205048155f = (C205048155f) obj;
        SubscriptionMessageBoxFragment subscriptionMessageBoxFragment = (SubscriptionMessageBoxFragment) aLambdaS925S0100000_41.l0;
        Intrinsics.checkNotNull(c205048155f);
        C1497605mt c1497605mt = subscriptionMessageBoxFragment.f;
        if (c1497605mt != null) {
            C1497905mw c1497905mw = SubscriptionCardUIModel.Companion;
            List<SubscriptionCard> listLIZJ = c205048155f.LIZJ();
            c1497905mw.getClass();
            List listLIZ = C1497905mw.LIZ(listLIZJ);
            if (listLIZ != null && !((ArrayList) listLIZ).isEmpty()) {
                zLIZLLL = c205048155f.LIZLLL();
            } else {
                zLIZLLL = false;
            }
            subscriptionMessageBoxFragment.h = c205048155f.LJFF();
            if (!zLIZLLL) {
                c1497605mt.LLLLLLLLLL();
            } else {
                c1497605mt.resetLoadMoreState();
            }
            if (listLIZ != null) {
                List<SubscriptionCardUIModel> listEmptyList = c1497605mt.w;
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                List<SubscriptionCardUIModel> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) listEmptyList);
                mutableList.addAll(listLIZ);
                c1497605mt.w = mutableList;
                c1497605mt.notifyDataSetChanged();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        String str;
        String pageEnterFrom;
        NoticeFoldStruct noticeFoldStruct = (NoticeFoldStruct) obj;
        FoldNoticeViewHolder foldNoticeViewHolder = (FoldNoticeViewHolder) aLambdaS925S0100000_41.l0;
        InterfaceC205156159j interfaceC205156159j = foldNoticeViewHolder.b;
        if (interfaceC205156159j != null && noticeFoldStruct != null) {
            interfaceC205156159j.handleClickFoldNotice(noticeFoldStruct);
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("account_type", noticeFoldStruct.getName());
            c1849320y7D.LJIL(noticeFoldStruct.LIZJ(), "group_id");
            if (noticeFoldStruct.LIZLLL()) {
                str = "yellow_dot";
            } else {
                str = "";
            }
            c1849320y7D.LJJIFFI("notice_type", str);
            c1849320y7D.LJJIFFI("status_version", IMInternalProxy.get().getB2CService().LJII());
            InterfaceC205156159j interfaceC205156159j2 = foldNoticeViewHolder.b;
            if (interfaceC205156159j2 != null) {
                pageEnterFrom = interfaceC205156159j2.getPageEnterFrom();
            } else {
                pageEnterFrom = null;
            }
            c1849320y7D.LJJIFFI("enter_from", pageEnterFrom);
            C1866710yZG.LJFF("fold_official_business_message_click", c1849320y7D.builder());
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        List<T> list;
        String str = (String) obj;
        if (str != null) {
            C158S.b.deleteNotice(str);
            GeneralNoticeContentUI generalNoticeContentUI = (GeneralNoticeContentUI) aLambdaS925S0100000_41.l0;
            C15AU c15au = generalNoticeContentUI.mAdapter;
            if (c15au != null) {
                c15au.z = 0;
                ((GeneralNoticeContentUILogic) generalNoticeContentUI.getLogic()).deleteItemByNid(str);
                Collection collection = c15au.mItems;
                if (collection != null) {
                    int size = collection.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            break;
                        }
                        if (TextUtils.equals(((BaseNotice) c15au.mItems.get(i)).getNid(), str)) {
                            Integer numValueOf = Integer.valueOf(i);
                            if (numValueOf != null) {
                                numValueOf.intValue();
                                c15au.LLLLZLL(numValueOf.intValue(), null);
                            }
                        } else {
                            i++;
                        }
                    }
                }
                C15AU c15au2 = ((GeneralNoticeContentUI) aLambdaS925S0100000_41.l0).mAdapter;
                if (c15au2 == null || (list = c15au2.mItems) == 0 || list.size() == 0) {
                    ((GeneralNoticeContentUI) aLambdaS925S0100000_41.l0).showLoadEmpty();
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        C15AU c15au;
        BaseNotice baseNotice = (BaseNotice) obj;
        if (baseNotice != null && (c15au = ((GeneralNoticeContentUI) aLambdaS925S0100000_41.l0).mAdapter) != null) {
            int size = c15au.mItems.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                if (TextUtils.equals(((BaseNotice) c15au.mItems.get(i)).getNid(), baseNotice.getNid())) {
                    if (i != -1) {
                        c15au.mItems.set(i, baseNotice);
                        c15au.notifyItemChanged(i);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("notifySingleNoticeUpdate: index->");
                        sb.append(i);
                        CrashlyticsWrapper.log(3, "notice", StringBuilderCache.release(sb));
                    }
                } else {
                    i++;
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        String centerTitleBarText;
        NoticeResponse noticeResponse = (NoticeResponse) obj;
        IGeneralNoticeTitleLogicApi iGeneralNoticeTitleApi = ((GeneralNoticeBottomTabUILogic) aLambdaS925S0100000_41.l0).getIGeneralNoticeTitleApi();
        String centerTitleBarText2 = null;
        if (iGeneralNoticeTitleApi != null) {
            centerTitleBarText = iGeneralNoticeTitleApi.getCenterTitleBarText();
        } else {
            centerTitleBarText = null;
        }
        if (!TextUtils.isEmpty(centerTitleBarText)) {
            IGeneralNoticeTitleLogicApi iGeneralNoticeTitleApi2 = ((GeneralNoticeBottomTabUILogic) aLambdaS925S0100000_41.l0).getIGeneralNoticeTitleApi();
            if (iGeneralNoticeTitleApi2 != null) {
                centerTitleBarText2 = iGeneralNoticeTitleApi2.getCenterTitleBarText();
            }
        } else {
            centerTitleBarText2 = noticeResponse.name;
        }
        if (!TextUtils.isEmpty(centerTitleBarText2)) {
            ((GeneralNoticeBottomTabUILogic) aLambdaS925S0100000_41.l0).name = centerTitleBarText2;
        }
        ((GeneralNoticeBottomTabUILogic) aLambdaS925S0100000_41.l0).setState(new ALambdaS925S0100000_41(noticeResponse, 78));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS925S0100000_41(HotspotQRShareDialog hotspotQRShareDialog, int i) {
        super(1);
        this.$t = i;
        this.l0 = hotspotQRShareDialog;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        CommonBtnStruct commonBtnStruct;
        List<CommonBtnInfoStruct> list;
        String str;
        ArrayList arrayList;
        BtnExemption btnExemption;
        VideoItemParams videoItemParams = ((FeedBottomBtnManagerStateVM) aLambdaS925S0100000_41.l0).a;
        if (videoItemParams == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Aweme aweme = videoItemParams.getAweme();
        if (aweme != null && (commonBtnStruct = aweme.commonButton) != null && (list = commonBtnStruct.buttonList) != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                CommonBtnBasicInfoStruct commonBtnBasicInfoStruct = ((CommonBtnInfoStruct) it.next()).basicInfo;
                if (commonBtnBasicInfoStruct != null && (str = commonBtnBasicInfoStruct.btnName) != null) {
                    String str2 = commonBtnBasicInfoStruct.tracerInfo;
                    String str3 = commonBtnBasicInfoStruct.btnType;
                    if (str3 == null) {
                        str3 = "undefined_btn_type";
                    }
                    String str4 = commonBtnBasicInfoStruct.btnGroup;
                    List<Integer> list2 = commonBtnBasicInfoStruct.exemptions;
                    if (list2 != null) {
                        arrayList = new ArrayList();
                        Iterator<T> it2 = list2.iterator();
                        while (it2.hasNext()) {
                            int iIntValue = ((Number) it2.next()).intValue();
                            if (iIntValue != 1) {
                                if (iIntValue == 2) {
                                    btnExemption = BtnExemption.EXIT;
                                }
                            } else {
                                btnExemption = BtnExemption.FREQUENT;
                            }
                            if (btnExemption != null) {
                                arrayList.add(btnExemption);
                            }
                        }
                    } else {
                        arrayList = null;
                    }
                    linkedHashMap.put(str, new C20351014dN(commonBtnBasicInfoStruct, str2, new C19LC(str3, str4, commonBtnBasicInfoStruct.freqExperimentKey, commonBtnBasicInfoStruct.exitExperimentKey, arrayList)));
                }
            }
        }
        if (linkedHashMap.isEmpty()) {
            return null;
        }
        return new C20351114dO(linkedHashMap);
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) throws Resources.NotFoundException {
        Resources resources;
        if (((Integer) obj).intValue() > 0) {
            StrangerListTabModeFragment strangerListTabModeFragment = (StrangerListTabModeFragment) aLambdaS925S0100000_41.l0;
            Lazy lazy = ImStrangerTabTextSettings.LIZIZ;
            String strLIZIZ = ((C205066155x) lazy.getValue()).LIZIZ();
            String str = "";
            if (strLIZIZ == null) {
                strLIZIZ = "";
            }
            strangerListTabModeFragment.l = StrangerListTabModeFragment.uV(strangerListTabModeFragment, strLIZIZ);
            StrangerListTabModeFragment strangerListTabModeFragment2 = (StrangerListTabModeFragment) aLambdaS925S0100000_41.l0;
            String strLIZ = ((C205066155x) lazy.getValue()).LIZ();
            if (strLIZ != null) {
                str = strLIZ;
            }
            strangerListTabModeFragment2.f10770m = StrangerListTabModeFragment.uV(strangerListTabModeFragment2, str);
            StrangerListTabModeFragment strangerListTabModeFragment3 = (StrangerListTabModeFragment) aLambdaS925S0100000_41.l0;
            strangerListTabModeFragment3.p = new C20456214uL(strangerListTabModeFragment3.s);
            TabLayout tabLayout = ((StrangerListTabModeFragment) aLambdaS925S0100000_41.l0).k;
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = 0;
            if (tabLayout != null) {
                tabLayout.setVisibility(0);
            }
            final StrangerListTabModeFragment strangerListTabModeFragment4 = (StrangerListTabModeFragment) aLambdaS925S0100000_41.l0;
            TabLayout tabLayout2 = strangerListTabModeFragment4.k;
            if (tabLayout2 != null) {
                tabLayout2.addOnTabSelectedListener(new TabLayout.BaseOnTabSelectedListener<TabLayout.Tab>() { // from class: X.155w
                    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
                    public final void onTabReselected(TabLayout.Tab tab) {
                    }

                    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
                    public final void onTabUnselected(TabLayout.Tab tab) {
                    }

                    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
                    public final void onTabSelected(TabLayout.Tab tab) throws Resources.NotFoundException {
                        Resources resources2;
                        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
                        Resources resources3;
                        Resources resources4;
                        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor3;
                        Resources resources5;
                        Intrinsics.checkNotNullParameter(tab, "tab");
                        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor4 = 0;
                        if (tab.getPosition() == 0) {
                            StrangerListTabModeFragment strangerListTabModeFragment5 = strangerListTabModeFragment4;
                            C20456114uK c20456114uK = strangerListTabModeFragment5.n;
                            if (c20456114uK == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("pureStrangerModel");
                                c20456114uK = null;
                            }
                            strangerListTabModeFragment5.wV(c20456114uK);
                            StrangerListTabModeFragment strangerListTabModeFragment6 = strangerListTabModeFragment4;
                            TextView textView = strangerListTabModeFragment6.l;
                            if (textView != null) {
                                FragmentActivity activity = strangerListTabModeFragment6.getActivity();
                                if (activity != null && (resources5 = activity.getResources()) != null) {
                                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources5, R.color.TextPrimary);
                                } else {
                                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor3 = 0;
                                }
                                textView.setTextColor(ColorUtils.setAlphaComponent(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor3, 255));
                            }
                            StrangerListTabModeFragment strangerListTabModeFragment7 = strangerListTabModeFragment4;
                            TextView textView2 = strangerListTabModeFragment7.f10770m;
                            if (textView2 != null) {
                                FragmentActivity activity2 = strangerListTabModeFragment7.getActivity();
                                if (activity2 != null && (resources4 = activity2.getResources()) != null) {
                                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources4, R.color.TextPrimary);
                                }
                                textView2.setTextColor(ColorUtils.setAlphaComponent(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor4, 128));
                                return;
                            }
                            return;
                        }
                        if (tab.getPosition() != 1) {
                            return;
                        }
                        StrangerListTabModeFragment strangerListTabModeFragment8 = strangerListTabModeFragment4;
                        strangerListTabModeFragment8.wV(strangerListTabModeFragment8.p);
                        StrangerListTabModeFragment strangerListTabModeFragment9 = strangerListTabModeFragment4;
                        TextView textView3 = strangerListTabModeFragment9.l;
                        if (textView3 != null) {
                            FragmentActivity activity3 = strangerListTabModeFragment9.getActivity();
                            if (activity3 != null && (resources3 = activity3.getResources()) != null) {
                                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources3, R.color.TextPrimary);
                            } else {
                                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = 0;
                            }
                            textView3.setTextColor(ColorUtils.setAlphaComponent(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, 128));
                        }
                        StrangerListTabModeFragment strangerListTabModeFragment10 = strangerListTabModeFragment4;
                        TextView textView4 = strangerListTabModeFragment10.f10770m;
                        if (textView4 == null) {
                            return;
                        }
                        FragmentActivity activity4 = strangerListTabModeFragment10.getActivity();
                        if (activity4 != null && (resources2 = activity4.getResources()) != null) {
                            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources2, R.color.TextPrimary);
                        }
                        textView4.setTextColor(ColorUtils.setAlphaComponent(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor4, 255));
                    }
                });
            }
            StrangerListTabModeFragment strangerListTabModeFragment5 = (StrangerListTabModeFragment) aLambdaS925S0100000_41.l0;
            TextView textView = strangerListTabModeFragment5.f10770m;
            if (textView != null) {
                FragmentActivity activity = strangerListTabModeFragment5.getActivity();
                if (activity != null && (resources = activity.getResources()) != null) {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.TextPrimary);
                }
                textView.setTextColor(ColorUtils.setAlphaComponent(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor, 128));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        boolean z;
        TabLayout.Tab tabAt;
        View customView;
        TextView textView;
        if (((Integer) obj).intValue() > 0) {
            z = true;
        } else {
            z = false;
        }
        TabLayout tabLayout = ((StrangerListTabModeFragment) aLambdaS925S0100000_41.l0).k;
        if (tabLayout != null && (tabAt = tabLayout.getTabAt(0)) != null && (customView = tabAt.getCustomView()) != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(customView, R.id.x_g_res_0x7f0a9eb0)) != null) {
            StrangerListTabModeFragment strangerListTabModeFragment = (StrangerListTabModeFragment) aLambdaS925S0100000_41.l0;
            String strLIZIZ = ((C205066155x) ImStrangerTabTextSettings.LIZIZ.getValue()).LIZIZ();
            if (strLIZIZ == null) {
                strLIZIZ = "";
            }
            ((Drawable) strangerListTabModeFragment.f10771t.getValue()).setBounds(0, 0, UnitExtKt.getDp2px(8.0f), UnitExtKt.getDp2px(8.0f));
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strLIZIZ);
            sb.append(" dot");
            SpannableString spannableString = new SpannableString(StringBuilderCache.release(sb));
            if (z) {
                int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) spannableString, "dot", 0, false, 6, (Object) null);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ImageSpan((Drawable) strangerListTabModeFragment.f10771t.getValue(), 2), iIndexOf$default, iIndexOf$default + 3, 33);
                textView.setText(spannableString);
            } else {
                textView.setText(strLIZIZ);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$62(kotlin.jvm.internal.ALambdaS925S0100000_41 r6, java.lang.Object r7) {
        /*
            com.ss.android.ugc.aweme.innerpush.api.model.CheckResult r7 = (com.ss.android.ugc.aweme.innerpush.api.model.CheckResult) r7
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            boolean r0 = r7.getPass()
            if (r0 == 0) goto L87
            int r0 = com.ss.android.ugc.aweme.im.sdk.notification.vibrate.VibrateManager.LIZ
            java.lang.Object r6 = r6.l0
            com.bytedance.im.core.model.Message r6 = (com.bytedance.im.core.model.Message) r6
            if (r6 == 0) goto L3c
            int r2 = r6.getMsgType()
            r0 = 1001(0x3e9, float:1.403E-42)
            r5 = 0
            r1 = 1
            if (r2 == r0) goto L84
            int r0 = r6.getMsgType()
            if (r0 == r1) goto L84
            com.bytedance.ies.ugc.appcontext.AppMonitor r0 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE
            android.app.Activity r7 = r0.getCurrentActivity()
            if (r7 == 0) goto L3c
            X.14uS r4 = new X.14uS
            boolean r0 = X.C1865790yXm.LJI()
            if (r0 == 0) goto L3f
            r5 = 3
        L36:
            r4.<init>(r5, r6)
            com.ss.android.ugc.aweme.im.sdk.notification.vibrate.VibrateManager.LIZIZ(r4)
        L3c:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L3f:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "vibrate info:"
            r1.append(r0)
            java.lang.String r0 = r7.getLocalClassName()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog.LIZ(r0)
            java.lang.String r3 = r7.getLocalClassName()
            java.lang.String r0 = "getLocalClassName(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            java.lang.String r2 = "im.business.chat.root.ChatRoomActivity"
            r1 = 2
            r0 = 0
            boolean r0 = kotlin.text.StringsKt.contains$default(r3, r2, r5, r1, r0)
            if (r0 != 0) goto L82
            X.0vBy r0 = X.C579310Mh4.LIZJ()
            r0.getClass()
            boolean r0 = X.C1736950vBy.LJII(r7, r5)
            if (r0 != 0) goto L82
            com.ss.android.ugc.aweme.im.service.INotificationManager r0 = com.ss.android.ugc.aweme.im.NotificationManager.LIZ()
            boolean r0 = r0.LJII(r7)
            if (r0 == 0) goto L36
            r5 = 1
            goto L36
        L82:
            r5 = 2
            goto L36
        L84:
            com.ss.android.ugc.aweme.im.service.utils.IMLog r0 = com.ss.android.ugc.aweme.im.service.utils.IMLog.LIZ
            goto L3c
        L87:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "can not vibrate for: "
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r0)
            goto L3c
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS925S0100000_41.invoke$62(kotlin.jvm.internal.ALambdaS925S0100000_41, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS925S0100000_41 aLambdaS925S0100000_41, Object obj) {
        Integer numValueOf;
        Integer numValueOf2;
        NoticeBusinessTabStruct noticeBusinessTabStruct = (NoticeBusinessTabStruct) obj;
        String strLIZIZ = null;
        if (noticeBusinessTabStruct != null) {
            numValueOf = Integer.valueOf(noticeBusinessTabStruct.LIZ());
        } else {
            numValueOf = null;
        }
        if (!Intrinsics.areEqual(numValueOf, ((GeneralNoticeTopBusinessTabUILogic) ((GeneralNoticeTopBusinessTabUI) aLambdaS925S0100000_41.l0).getLogic()).getMCurrentBusinessTabId())) {
            GeneralNoticeTopBusinessTabUILogic generalNoticeTopBusinessTabUILogic = (GeneralNoticeTopBusinessTabUILogic) ((GeneralNoticeTopBusinessTabUI) aLambdaS925S0100000_41.l0).getLogic();
            if (noticeBusinessTabStruct != null) {
                numValueOf2 = Integer.valueOf(noticeBusinessTabStruct.LIZ());
            } else {
                numValueOf2 = null;
            }
            generalNoticeTopBusinessTabUILogic.setMCurrentBusinessTabId(numValueOf2);
            ((GeneralNoticeTopBusinessTabUILogic) ((GeneralNoticeTopBusinessTabUI) aLambdaS925S0100000_41.l0).getLogic()).setNoticeHasRead(1);
            IGeneralNoticeContentApi iGeneralNoticeContentApi = ((GeneralNoticeTopBusinessTabUI) aLambdaS925S0100000_41.l0).getIGeneralNoticeContentApi();
            if (iGeneralNoticeContentApi != null) {
                iGeneralNoticeContentApi.onRefresh();
            }
            ((GeneralNoticeTopBusinessTabUI) aLambdaS925S0100000_41.l0).mTopBusinessTabAdapter.a = false;
            InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
            if (noticeBusinessTabStruct != null) {
                strLIZIZ = noticeBusinessTabStruct.LIZIZ();
            }
            C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
            c1849320y7D.LJJIFFI("tab_name", strLIZIZ);
            C1866710yZG.LJFF("click_official_business_tab_btn", c1849320y7D.builder());
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS925S0100000_41(C14Y6 c14y6, int i) {
        super(1);
        this.$t = i;
        this.l0 = c14y6;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$97(kotlin.jvm.internal.ALambdaS925S0100000_41 r13, java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 503
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS925S0100000_41.invoke$97(kotlin.jvm.internal.ALambdaS925S0100000_41, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS925S0100000_41(CallHostMethodCallback callHostMethodCallback, int i) {
        super(1);
        this.$t = i;
        this.l0 = callHostMethodCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS925S0100000_41(ShareParams shareParams, int i) {
        super(1);
        this.$t = i;
        this.l0 = shareParams;
    }
}
