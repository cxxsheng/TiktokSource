package kotlin.jvm.internal;

import X.AbstractC20457614uZ;
import X.AbstractC20490614zt;
import X.AnonymousClass1502;
import X.C05GF;
import X.C0AQV;
import X.C0HKM;
import X.C0MCU;
import X.C0UUI;
import X.C0UUP;
import X.C1139700fef;
import X.C13HZ;
import X.C1498005mx;
import X.C14R0;
import X.C14T0;
import X.C14Y2;
import X.C14YG;
import X.C14YI;
import X.C14ZR;
import X.C15AA;
import X.C15AF;
import X.C1666050tLc;
import X.C1728470uyI;
import X.C1D6N;
import X.C1D6Q;
import X.C1D8Q;
import X.C20304614Qf;
import X.C20328114Zg;
import X.C20329214Zr;
import X.C20331214aB;
import X.C20332614aP;
import X.C20334014ad;
import X.C20347014cj;
import X.C20347514co;
import X.C20433914qk;
import X.C20435414qz;
import X.C20435514r0;
import X.C20448014t1;
import X.C20448114t2;
import X.C20449014tB;
import X.C20449114tC;
import X.C20449314tE;
import X.C204932150t;
import X.C205055155m;
import X.C205094156z;
import X.C205154159h;
import X.C20517515Ac;
import X.C21719719se;
import X.C446040HUh;
import X.C540660L2f;
import X.C965960b8R;
import X.C969770bEa;
import X.InterfaceC1728110uxi;
import X.InterfaceC20423914p8;
import X.InterfaceC20443614sJ;
import X.InterfaceC775130UMa;
import X.RunnableC20310114Si;
import X.RunnableC20310214Sj;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS78S0100000_41;
import Y.AConsumerS128S0100000_41;
import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.Choreographer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.impl.page.unknown.UnknownPageInfo;
import com.bytedance.android.live.annotation.AutoRegisterTask;
import com.bytedance.android.live.initialize.IWTOSingleTask;
import com.bytedance.android.live.initialize.IWTOTask;
import com.bytedance.android.live.initialize.WTOExecutePeriod;
import com.bytedance.android.live.initialize.WTOThreadType;
import com.bytedance.android.live.initialize.model.WTOTaskProxy;
import com.bytedance.android.live.initialize.scheduler.WTOSchedulerNotify;
import com.bytedance.android.live.initialize.scheduler.WTOTaskScheduler;
import com.bytedance.android.livesdk.gift.platform.business.giftwall.GiftWallPreRequestManager;
import com.bytedance.aweme.fluent.view.FluentButton;
import com.bytedance.aweme.fluent.view.FluentCheckBox;
import com.bytedance.aweme.fluent.view.FluentEditText;
import com.bytedance.aweme.fluent.view.FluentProgressBar;
import com.bytedance.aweme.fluent.view.FluentRadioButton;
import com.bytedance.aweme.fluent.view.FluentSeekBar;
import com.bytedance.aweme.fluent.view.FluentToggleButton;
import com.bytedance.bdp.appbase.base.info.BdpAppInfoUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.beat.data.storage.SpStorage;
import com.bytedance.ies.im.core.api.account.AccountChangeType;
import com.bytedance.ies.im.core.api.exp.IMAccountChangeOptExperiment;
import com.bytedance.ies.im.core.client.ConversationModelImpl;
import com.bytedance.ies.im.core.core.TokenManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.im.core.sdk.SDKManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.hunter.jsbmethod.HunterFpsMonitor;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.bytedance.im.core.client.GetUserMsgParams;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.client.mi.IIMSdkClient;
import com.bytedance.im.core.customer_box.CSBBoxManager;
import com.bytedance.im.core.customer_box.CSBSpUtils;
import com.bytedance.im.core.customer_box.db.CSBoxDbProcessor;
import com.bytedance.im.core.customer_box.handler.CSBMsgInitHandler;
import com.bytedance.im.core.customer_box.handler.GetCSBUserMsgHandler;
import com.bytedance.im.core.customer_box.manager.BoxTempVersionManager;
import com.bytedance.im.core.customer_box.manager.BoxVersionRangerFactory;
import com.bytedance.im.core.customer_box.manager.CSBConversationGetWaiterManager;
import com.bytedance.im.core.customer_box.manager.CSBDBProcessorFactory;
import com.bytedance.im.core.customer_box.manager.CSBoxCacheManager;
import com.bytedance.im.core.customer_box.notify.BoxBaseNotifyUtils;
import com.bytedance.im.core.customer_box.notify.BoxNotifyContinueUtil;
import com.bytedance.im.core.customer_box.notify.BoxNotifyDiscontinueUtil;
import com.bytedance.im.core.customer_box.notify.BoxNotifyProcessor;
import com.bytedance.im.core.customer_box.notify.handler.BoxNewMsgHandler;
import com.bytedance.im.core.customer_box.utils.CSBConverter;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.dependency.ICmdToPathMapService;
import com.bytedance.im.core.dependency.IDaoProxyImplClassService;
import com.bytedance.im.core.dependency.IIMSdkDBHelper;
import com.bytedance.im.core.dependency.IUtilsProxyImplClassService;
import com.bytedance.im.core.dependency.dao.IIMAttachmentDao;
import com.bytedance.im.core.dependency.dao.IIMConversationCoreDao;
import com.bytedance.im.core.dependency.dao.IIMConversationDao;
import com.bytedance.im.core.dependency.dao.IIMConversationKvDao;
import com.bytedance.im.core.dependency.dao.IIMConversationMemberDao;
import com.bytedance.im.core.dependency.dao.IIMConversationMemberReadDao;
import com.bytedance.im.core.dependency.dao.IIMConversationSettingDao;
import com.bytedance.im.core.dependency.dao.IIMConversationSubInfoDao;
import com.bytedance.im.core.dependency.dao.IIMConversationUnreadCountDao;
import com.bytedance.im.core.dependency.dao.IIMMentionDao;
import com.bytedance.im.core.dependency.dao.IIMMsgDao;
import com.bytedance.im.core.dependency.dao.IIMMsgKvDao;
import com.bytedance.im.core.dependency.dao.IIMMsgPropertyDao;
import com.bytedance.im.core.dependency.dao.IIMShareMergeListDao;
import com.bytedance.im.core.exp.ImConversationCacheOptAB;
import com.bytedance.im.core.init.InitConfig;
import com.bytedance.im.core.internal.db.IMConversationCoreDao;
import com.bytedance.im.core.internal.db.IMConversationKvDao;
import com.bytedance.im.core.internal.db.IMConversationSettingDao;
import com.bytedance.im.core.internal.db.IMCopyShareMergeListDao;
import com.bytedance.im.core.internal.db.IMMentionDao;
import com.bytedance.im.core.internal.db.base.IMDBHelper;
import com.bytedance.im.core.internal.db.base.SingleDaoProvider;
import com.bytedance.im.core.internal.db.migrate.AbsDBMigration;
import com.bytedance.im.core.internal.db.schema.DbSchemaChecker;
import com.bytedance.im.core.internal.db.splitdb.IMDBManager;
import com.bytedance.im.core.internal.db.splitdb.IMMessageDBHelper;
import com.bytedance.im.core.internal.db.splitdb.dao.SplitDbIMConversationDao;
import com.bytedance.im.core.internal.db.splitdb.dao.SplitDbIMMsgDao;
import com.bytedance.im.core.internal.db.splitdb.migrate.MigrateStateReporter;
import com.bytedance.im.core.internal.db.splitdb.migrate.SplitDBMigrateManager;
import com.bytedance.im.core.internal.db.wcdb.SQLiteDatabaseWCDB2Impl;
import com.bytedance.im.core.internal.db.wcdb.Wcdb2SplitDBOpenHelper;
import com.bytedance.im.core.internal.mi.RetryMessageCenter;
import com.bytedance.im.core.internal.queue.IMRequestQueueManager;
import com.bytedance.im.core.internal.queue.optimize.CmdToPathServiceDouyinImpl;
import com.bytedance.im.core.internal.task.DbTaskParams;
import com.bytedance.im.core.internal.task.ExecutorFactory;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.task.db.DbExecutorMonitor;
import com.bytedance.im.core.internal.utils.GsonUtil;
import com.bytedance.im.core.internal.utils.ObserverUtils;
import com.bytedance.im.core.internal.utils.RecentConMsgListCache;
import com.bytedance.im.core.internal.utils.SPUtils;
import com.bytedance.im.core.internal.utils.ThreadUtils;
import com.bytedance.im.core.label.LabelManager;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.CmdAsyncExecutedVersionRangeManager;
import com.bytedance.im.core.model.CmdExecutedVersionRangeManager;
import com.bytedance.im.core.model.CmdReceivedVersionRangeManager;
import com.bytedance.im.core.model.ConvReadInfoHelper;
import com.bytedance.im.core.model.ConvReadInfoHelper$mHandler$2$1;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IConvReadInfoHelper;
import com.bytedance.im.core.model.IConversationListModel;
import com.bytedance.im.core.model.MessageReadStatusModel;
import com.bytedance.im.core.model.ParticipantIndexInfo;
import com.bytedance.im.core.model.Range;
import com.bytedance.im.core.model.RangeList;
import com.bytedance.im.core.model.SingleConReadInfoHelper;
import com.bytedance.im.core.model.SingleConReadInfoHelper$mHandler$2$1;
import com.bytedance.im.core.model.TempVersionRangeManager;
import com.bytedance.im.core.model.conversation.ConversationSyncModel;
import com.bytedance.im.core.rollback.RollbackMsgManager;
import com.bytedance.im.core.search.split.FtsMsgUpdateHelper;
import com.bytedance.im.core.search.split.FtsMsgUpdateHelper$handler$2$1;
import com.bytedance.im.core.search.split.FtsSplitExpHelper;
import com.bytedance.im.core.stranger.handler.mi.GetRecentStrangerHandlerMultiInstanceExt;
import com.bytedance.im.core.utils.DeleteConversationUtil;
import com.bytedance.im.core.utils.aggregation.AggregationManager;
import com.bytedance.im.core.utils.aggregation.AggregationTrigger;
import com.bytedance.im.core.utils.aggregation.BaseAggregation;
import com.bytedance.im.core.utils.aggregation.BaseAggregation$handler$2$1;
import com.bytedance.im.core.utils.aggregation.ConvKvWriteAggregationTaskProcessor;
import com.bytedance.im.core.utils.aggregation.CustomizeAggregation;
import com.bytedance.im.core.utils.aggregation.GetConvMemberListAggregationTaskProcessor;
import com.bytedance.im.core.utils.aggregation.GetConvMemberListManualTriggerAggregationProcessor;
import com.bytedance.im.core.utils.aggregation.ManualTriggerAggregation;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.account.monitor.AccountMonitorDefaultConfigServiceImpl;
import com.bytedance.sync.v4.notify.MsgNotifierV4;
import com.bytedance.sync.v4.presistence.AppDatabaseV4;
import com.bytedance.sync.v4.presistence.DBServiceImplV4;
import com.bytedance.sync.v4.process.ProtocolProcessorV4;
import com.bytedance.sync.v4.process.flag.AbsDataMsgHandlerV4;
import com.bytedance.sync.v4.process.flag.DataMsgHandlerV4;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.model.ActionTaskModel;
import com.bytedance.ug.sdk.luckydog.api.settings.commonsettings.defaulttrigger.PollingTrigger;
import com.bytedance.ug.sdk.luckydog.api.settings.commonsettings.defaulttrigger.PollingTrigger$mAppLifecycleCallback$1;
import com.bytedance.ug.sdk.luckydog.api.time.TimeManager;
import com.bytedance.ug.sdk.luckydog.api.util.SharePrefHelper;
import com.bytedance.ug.sdk.luckydog.task.activation.LuckyActivationTask;
import com.bytedance.ug.sdk.luckydog.task.activation.LuckyActivationTask$showAwardDialog$$inlined$let$lambda$1$1;
import com.bytedance.ug.sdk.luckydog.task.newTimer.TaskReShowCallback;
import com.bytedance.ug.sdk.luckydog.task.newTimer.network.LuckyTimerReportWrapper;
import com.bytedance.ug.sdk.luckydog.task.pendant.LuckyDogPendantManager;
import com.bytedance.ug.sdk.luckydog.task.tasktimer.executor.NormalTimerTaskExecutor$addPendantView$2;
import com.bytedance.ug.sdk.luckydog.task.tasktimer.view.LuckyCoinPendantView;
import com.bytedance.ug.sdk.luckydog.task.tasktimer.view.LuckyCoinPendantView$requestNextTaskInfo$2;
import com.bytedance.ug.sdk.luckydog.task.tasktimer.view.LuckyCommonPendantView;
import com.bytedance.ug.sdk.tools.lifecycle.callback.EmptyLifecycleCallback;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConvReadInfoHelper;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversationReadInfoModel;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessage;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessageReadStatusModel;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyOptions;
import com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.imsdk_extend.dao.AbsDaoProvider;
import com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.imsdk_extend.dao.IMAttachmentDao;
import com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.imsdk_extend.dao.IMConversationDao;
import com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.imsdk_extend.dao.IMConversationMemberDao;
import com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.imsdk_extend.dao.IMConversationMemberReadDao;
import com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.imsdk_extend.dao.IMConversationSubInfoDao;
import com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.imsdk_extend.dao.IMConversationUnreadCountDao;
import com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.imsdk_extend.dao.IMMsgDao;
import com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.imsdk_extend.dao.IMMsgKvDao;
import com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.imsdk_extend.dao.IMMsgPropertyDao;
import com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.imsdk_extend.dao.IMShareMergeListDao;
import com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.internal.IMProxyClientImpl;
import com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.internal.IMProxyConversationListModelImpl;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.IMAccountDataManager;
import com.ss.android.ugc.aweme.c2recommend.component.feed.C2PinchEntranceComponent;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.experiment.ViewHolderSlidePreloadExp;
import com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter;
import com.ss.android.ugc.aweme.feed.adapter.BaseViewHolderContextAdapter;
import com.ss.android.ugc.aweme.feed.adapter.load.LoadFactoryEnum;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.model.FeedBottomBtnManagerStateVM;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.switchnet.SwitchNetComponent;
import com.ss.android.ugc.aweme.homepage.cta.MFTopCornerComponent;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.video.compile.CommandExecutor;
import com.ss.android.ugc.aweme.im.live.IMLiveStatusRepository;
import com.ss.android.ugc.aweme.im.live.IMLiveStatusViewModel;
import com.ss.android.ugc.aweme.im.sdk.core.task2.IMTaskHelper;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.SubscriptionBoxSessionInteract;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.noticepush.NoticePushGuideUI;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.subscription.SubscriptionMessageRepo;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.subscription.SubscriptionMessageSession;
import com.ss.android.ugc.aweme.im.sdk.module.stranger.StrangerGarbageFragmentV2;
import com.ss.android.ugc.aweme.im.sdk.module.stranger.StrangerListTabModeFragment;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImChatRoomThreadExecutor;
import com.ss.android.ugc.aweme.im.thread.ImHandler;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.im.zoom.Field;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.legoImp.task.allProcessTask.HybridMultiMonitorInit$initJsonOptConfig$1;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveTabRecomCacheService;
import com.ss.android.ugc.aweme.notification.api.model.GeneralNoticeCaptionResponse;
import com.ss.android.ugc.aweme.notification.fragment.GeneralNoticeRipsFragment;
import com.ss.android.ugc.aweme.notification.general.view.rips.GeneralNoticeBottomTabUI;
import com.ss.android.ugc.aweme.notification.general.view.rips.GeneralNoticeContentUI;
import com.ss.android.ugc.aweme.notification.general.view.rips.GeneralNoticeTitleUI;
import com.ss.android.ugc.aweme.notification.general.view.rips.GeneralNoticeTopBusinessTabUI;
import com.ss.android.ugc.aweme.notification.general.view.rips.GeneralNoticeTypeListUI;
import com.ss.android.ugc.aweme.notification.general.view.rips.logic.GeneralNoticeBottomTabUILogic;
import com.ss.android.ugc.aweme.notification.general.view.rips.logic.GeneralNoticeContentUILogic;
import com.ss.android.ugc.aweme.notification.general.view.rips.logic.GeneralNoticeTitleUILogic;
import com.ss.android.ugc.aweme.notification.general.view.rips.logic.GeneralNoticeTopBusinessTabUILogic;
import com.ss.android.ugc.aweme.notification.general.view.rips.logic.GeneralNoticeTypeListLogic;
import com.ss.android.ugc.aweme.openplatform.bulletjsb.util.CompressTask;
import com.ss.android.ugc.aweme.openplatform.viewmodel.BaseAuthViewModel;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.quick.vm.NoticeContentVM;
import com.ss.android.ugc.aweme.socialnotice.quick.vm.NoticePageMultiContentVM;
import com.ss.android.ugc.aweme.socialnotice.quick.vm.NoticeRootVM;
import com.ss.android.ugc.aweme.socialnotice.quick.vm.NoticeTagFilterVM;
import com.ss.android.ugc.aweme.socialnotice.quick.vm.header.NoticeCompositeIndicatorVM;
import com.ss.android.ugc.aweme.specact.common.CampaignPageReleaseStrategy;
import com.ss.android.ugc.aweme.specact.feedtab.FeedTabCampaignFragment;
import com.ss.android.ugc.aweme.specact.xtab.container.FlowerBulletCampaignView;
import com.ss.android.ugc.aweme.specact.xtab.downgrade.XTabPageDowngradeDetector;
import com.ss.android.ugc.aweme.transition.fragment.RelatedVideoTransitionFragmentV2;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditGenericEffectPanelEnable;
import com.ss.android.ugc.gamora.editor.effectsticker.ui.EditPageSlideEffectUIConfig;
import com.ss.ttm.player.MediaPlayer;
import com.tt.miniapp.stoploss.StopLossEventReport;
import com.tt.miniapp.stoploss.block.BlockConfigModel;
import com.tt.miniapp.stoploss.block.BlockStrategyModel;
import com.tt.miniapp.stoploss.lineupnew.LineUpNewConfigModel;
import com.tt.miniapp.stoploss.lineupnew.LineUpNewStrategyModel;
import com.xiaomi.camera.sdk.BuildConfig;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ExecutorService;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public class ALambdaS872S0100000_41 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(C14R0 c14r0, int i) {
        super(0);
        this.$t = i;
        this.l0 = c14r0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(C20331214aB c20331214aB, int i) {
        super(0);
        this.$t = i;
        this.l0 = c20331214aB;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(C20347514co c20347514co, int i) {
        super(0);
        this.$t = i;
        this.l0 = c20347514co;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(C20435414qz c20435414qz, int i) {
        super(0);
        this.$t = i;
        this.l0 = c20435414qz;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(C20435514r0 c20435514r0, int i) {
        super(0);
        this.$t = i;
        this.l0 = c20435514r0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(AbstractC20457614uZ abstractC20457614uZ, int i) {
        super(0);
        this.$t = i;
        this.l0 = abstractC20457614uZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(C204932150t c204932150t, int i) {
        super(0);
        this.$t = i;
        this.l0 = c204932150t;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(C1D8Q c1d8q, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1d8q;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(Activity activity, int i) {
        super(0);
        this.$t = i;
        this.l0 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(View view, int i) {
        super(0);
        this.$t = i;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(FrameLayout frameLayout, int i) {
        super(0);
        this.$t = i;
        this.l0 = frameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(UnknownPageInfo unknownPageInfo, int i) {
        super(0);
        this.$t = i;
        this.l0 = unknownPageInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(WTOTaskProxy wTOTaskProxy, int i) {
        super(0);
        this.$t = i;
        this.l0 = wTOTaskProxy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(WTOSchedulerNotify wTOSchedulerNotify, int i) {
        super(0);
        this.$t = i;
        this.l0 = wTOSchedulerNotify;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(WTOTaskScheduler wTOTaskScheduler, int i) {
        super(0);
        this.$t = i;
        this.l0 = wTOTaskScheduler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(GiftWallPreRequestManager giftWallPreRequestManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = giftWallPreRequestManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(FluentButton fluentButton, int i) {
        super(0);
        this.$t = i;
        this.l0 = fluentButton;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(FluentProgressBar fluentProgressBar, int i) {
        super(0);
        this.$t = i;
        this.l0 = fluentProgressBar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(FluentRadioButton fluentRadioButton, int i) {
        super(0);
        this.$t = i;
        this.l0 = fluentRadioButton;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(FluentSeekBar fluentSeekBar, int i) {
        super(0);
        this.$t = i;
        this.l0 = fluentSeekBar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(FluentToggleButton fluentToggleButton, int i) {
        super(0);
        this.$t = i;
        this.l0 = fluentToggleButton;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(SpStorage spStorage, int i) {
        super(0);
        this.$t = i;
        this.l0 = spStorage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(AccountChangeType accountChangeType, int i) {
        super(0);
        this.$t = i;
        this.l0 = accountChangeType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(ConversationModelImpl conversationModelImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = conversationModelImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(HunterFpsMonitor hunterFpsMonitor, int i) {
        super(0);
        this.$t = i;
        this.l0 = hunterFpsMonitor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(CSBBoxManager cSBBoxManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = cSBBoxManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(CSBoxDbProcessor cSBoxDbProcessor, int i) {
        super(0);
        this.$t = i;
        this.l0 = cSBoxDbProcessor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(CSBMsgInitHandler cSBMsgInitHandler, int i) {
        super(0);
        this.$t = i;
        this.l0 = cSBMsgInitHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(GetCSBUserMsgHandler getCSBUserMsgHandler, int i) {
        super(0);
        this.$t = i;
        this.l0 = getCSBUserMsgHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(BoxBaseNotifyUtils boxBaseNotifyUtils, int i) {
        super(0);
        this.$t = i;
        this.l0 = boxBaseNotifyUtils;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(BoxNotifyContinueUtil boxNotifyContinueUtil, int i) {
        super(0);
        this.$t = i;
        this.l0 = boxNotifyContinueUtil;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(BoxNotifyProcessor boxNotifyProcessor, int i) {
        super(0);
        this.$t = i;
        this.l0 = boxNotifyProcessor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(BoxNewMsgHandler boxNewMsgHandler, int i) {
        super(0);
        this.$t = i;
        this.l0 = boxNewMsgHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(SingleDaoProvider singleDaoProvider, int i) {
        super(0);
        this.$t = i;
        this.l0 = singleDaoProvider;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(AbsDBMigration absDBMigration, int i) {
        super(0);
        this.$t = i;
        this.l0 = absDBMigration;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(DbSchemaChecker dbSchemaChecker, int i) {
        super(0);
        this.$t = i;
        this.l0 = dbSchemaChecker;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(IMDBManager iMDBManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = iMDBManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(MigrateStateReporter migrateStateReporter, int i) {
        super(0);
        this.$t = i;
        this.l0 = migrateStateReporter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(SplitDBMigrateManager splitDBMigrateManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = splitDBMigrateManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(Wcdb2SplitDBOpenHelper wcdb2SplitDBOpenHelper, int i) {
        super(0);
        this.$t = i;
        this.l0 = wcdb2SplitDBOpenHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(DbExecutorMonitor dbExecutorMonitor, int i) {
        super(0);
        this.$t = i;
        this.l0 = dbExecutorMonitor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(IMSdkContext iMSdkContext, int i) {
        super(0);
        this.$t = i;
        this.l0 = iMSdkContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(CmdAsyncExecutedVersionRangeManager cmdAsyncExecutedVersionRangeManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = cmdAsyncExecutedVersionRangeManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(CmdExecutedVersionRangeManager cmdExecutedVersionRangeManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = cmdExecutedVersionRangeManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(CmdReceivedVersionRangeManager cmdReceivedVersionRangeManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = cmdReceivedVersionRangeManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(ConvReadInfoHelper convReadInfoHelper, int i) {
        super(0);
        this.$t = i;
        this.l0 = convReadInfoHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(SingleConReadInfoHelper singleConReadInfoHelper, int i) {
        super(0);
        this.$t = i;
        this.l0 = singleConReadInfoHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(ConversationSyncModel conversationSyncModel, int i) {
        super(0);
        this.$t = i;
        this.l0 = conversationSyncModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(FtsMsgUpdateHelper ftsMsgUpdateHelper, int i) {
        super(0);
        this.$t = i;
        this.l0 = ftsMsgUpdateHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(FtsSplitExpHelper ftsSplitExpHelper, int i) {
        super(0);
        this.$t = i;
        this.l0 = ftsSplitExpHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(DeleteConversationUtil deleteConversationUtil, int i) {
        super(0);
        this.$t = i;
        this.l0 = deleteConversationUtil;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(AggregationManager aggregationManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = aggregationManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(BaseAggregation baseAggregation, int i) {
        super(0);
        this.$t = i;
        this.l0 = baseAggregation;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(AccountMonitorDefaultConfigServiceImpl accountMonitorDefaultConfigServiceImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = accountMonitorDefaultConfigServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(MsgNotifierV4 msgNotifierV4, int i) {
        super(0);
        this.$t = i;
        this.l0 = msgNotifierV4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(DBServiceImplV4 dBServiceImplV4, int i) {
        super(0);
        this.$t = i;
        this.l0 = dBServiceImplV4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(ProtocolProcessorV4 protocolProcessorV4, int i) {
        super(0);
        this.$t = i;
        this.l0 = protocolProcessorV4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(AbsDataMsgHandlerV4 absDataMsgHandlerV4, int i) {
        super(0);
        this.$t = i;
        this.l0 = absDataMsgHandlerV4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(DataMsgHandlerV4 dataMsgHandlerV4, int i) {
        super(0);
        this.$t = i;
        this.l0 = dataMsgHandlerV4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(PollingTrigger$mAppLifecycleCallback$1 pollingTrigger$mAppLifecycleCallback$1, int i) {
        super(0);
        this.$t = i;
        this.l0 = pollingTrigger$mAppLifecycleCallback$1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(PollingTrigger pollingTrigger, int i) {
        super(0);
        this.$t = i;
        this.l0 = pollingTrigger;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(LuckyActivationTask$showAwardDialog$$inlined$let$lambda$1$1 luckyActivationTask$showAwardDialog$$inlined$let$lambda$1$1, int i) {
        super(0);
        this.$t = i;
        this.l0 = luckyActivationTask$showAwardDialog$$inlined$let$lambda$1$1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(LuckyActivationTask luckyActivationTask, int i) {
        super(0);
        this.$t = i;
        this.l0 = luckyActivationTask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(TaskReShowCallback taskReShowCallback, int i) {
        super(0);
        this.$t = i;
        this.l0 = taskReShowCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(LuckyTimerReportWrapper luckyTimerReportWrapper, int i) {
        super(0);
        this.$t = i;
        this.l0 = luckyTimerReportWrapper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(NormalTimerTaskExecutor$addPendantView$2 normalTimerTaskExecutor$addPendantView$2, int i) {
        super(0);
        this.$t = i;
        this.l0 = normalTimerTaskExecutor$addPendantView$2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(LuckyCoinPendantView$requestNextTaskInfo$2 luckyCoinPendantView$requestNextTaskInfo$2, int i) {
        super(0);
        this.$t = i;
        this.l0 = luckyCoinPendantView$requestNextTaskInfo$2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(LuckyCoinPendantView luckyCoinPendantView, int i) {
        super(0);
        this.$t = i;
        this.l0 = luckyCoinPendantView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(LuckyCommonPendantView luckyCommonPendantView, int i) {
        super(0);
        this.$t = i;
        this.l0 = luckyCommonPendantView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(AbsDaoProvider absDaoProvider, int i) {
        super(0);
        this.$t = i;
        this.l0 = absDaoProvider;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(IMProxyClientImpl iMProxyClientImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = iMProxyClientImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(C2PinchEntranceComponent c2PinchEntranceComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = c2PinchEntranceComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(AbstractFeedAdapter abstractFeedAdapter, int i) {
        super(0);
        this.$t = i;
        this.l0 = abstractFeedAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(BaseViewHolderContextAdapter baseViewHolderContextAdapter, int i) {
        super(0);
        this.$t = i;
        this.l0 = baseViewHolderContextAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(FeedBottomBtnManagerStateVM feedBottomBtnManagerStateVM, int i) {
        super(0);
        this.$t = i;
        this.l0 = feedBottomBtnManagerStateVM;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(SwitchNetComponent switchNetComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = switchNetComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(MFTopCornerComponent mFTopCornerComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = mFTopCornerComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(AbsMessageCardRequestHandler absMessageCardRequestHandler, int i) {
        super(0);
        this.$t = i;
        this.l0 = absMessageCardRequestHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(CommandExecutor commandExecutor, int i) {
        super(0);
        this.$t = i;
        this.l0 = commandExecutor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(IMLiveStatusViewModel iMLiveStatusViewModel, int i) {
        super(0);
        this.$t = i;
        this.l0 = iMLiveStatusViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(SubscriptionBoxSessionInteract subscriptionBoxSessionInteract, int i) {
        super(0);
        this.$t = i;
        this.l0 = subscriptionBoxSessionInteract;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(SubscriptionMessageSession subscriptionMessageSession, int i) {
        super(0);
        this.$t = i;
        this.l0 = subscriptionMessageSession;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(StrangerGarbageFragmentV2 strangerGarbageFragmentV2, int i) {
        super(0);
        this.$t = i;
        this.l0 = strangerGarbageFragmentV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(StrangerListTabModeFragment strangerListTabModeFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = strangerListTabModeFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(ImChatRoomThreadExecutor imChatRoomThreadExecutor, int i) {
        super(0);
        this.$t = i;
        this.l0 = imChatRoomThreadExecutor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(Field field, int i) {
        super(0);
        this.$t = i;
        this.l0 = field;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(HybridMultiMonitorInit$initJsonOptConfig$1 hybridMultiMonitorInit$initJsonOptConfig$1, int i) {
        super(0);
        this.$t = i;
        this.l0 = hybridMultiMonitorInit$initJsonOptConfig$1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(LiveTabRecomCacheService liveTabRecomCacheService, int i) {
        super(0);
        this.$t = i;
        this.l0 = liveTabRecomCacheService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(GeneralNoticeCaptionResponse generalNoticeCaptionResponse, int i) {
        super(0);
        this.$t = i;
        this.l0 = generalNoticeCaptionResponse;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(GeneralNoticeRipsFragment generalNoticeRipsFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = generalNoticeRipsFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(CompressTask compressTask, int i) {
        super(0);
        this.$t = i;
        this.l0 = compressTask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(BaseAuthViewModel baseAuthViewModel, int i) {
        super(0);
        this.$t = i;
        this.l0 = baseAuthViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(NoticeContentVM noticeContentVM, int i) {
        super(0);
        this.$t = i;
        this.l0 = noticeContentVM;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(NoticePageMultiContentVM noticePageMultiContentVM, int i) {
        super(0);
        this.$t = i;
        this.l0 = noticePageMultiContentVM;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(NoticeRootVM noticeRootVM, int i) {
        super(0);
        this.$t = i;
        this.l0 = noticeRootVM;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(FeedTabCampaignFragment feedTabCampaignFragment, int i) {
        super(0);
        this.$t = i;
        this.l0 = feedTabCampaignFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(FlowerBulletCampaignView flowerBulletCampaignView, int i) {
        super(0);
        this.$t = i;
        this.l0 = flowerBulletCampaignView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(XTabPageDowngradeDetector xTabPageDowngradeDetector, int i) {
        super(0);
        this.$t = i;
        this.l0 = xTabPageDowngradeDetector;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(RelatedVideoTransitionFragmentV2 relatedVideoTransitionFragmentV2, int i) {
        super(0);
        this.$t = i;
        this.l0 = relatedVideoTransitionFragmentV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(EditPageSlideEffectUIConfig editPageSlideEffectUIConfig, int i) {
        super(0);
        this.$t = i;
        this.l0 = editPageSlideEffectUIConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(BlockConfigModel blockConfigModel, int i) {
        super(0);
        this.$t = i;
        this.l0 = blockConfigModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(BlockStrategyModel blockStrategyModel, int i) {
        super(0);
        this.$t = i;
        this.l0 = blockStrategyModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(LineUpNewConfigModel lineUpNewConfigModel, int i) {
        super(0);
        this.$t = i;
        this.l0 = lineUpNewConfigModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(LineUpNewStrategyModel lineUpNewStrategyModel, int i) {
        super(0);
        this.$t = i;
        this.l0 = lineUpNewStrategyModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS872S0100000_41(Class cls, Class<?> cls2) {
        super(0);
        this.$t = cls2;
        this.l0 = cls;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(Runnable runnable, int i) {
        super(0);
        this.$t = i;
        this.l0 = runnable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(Thread thread, int i) {
        super(0);
        this.$t = i;
        this.l0 = thread;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(ArrayList arrayList, int i) {
        super(0);
        this.$t = i;
        this.l0 = arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS872S0100000_41(Callable callable, Callable<TResult> callable2) {
        super(0);
        this.$t = callable2;
        this.l0 = callable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS872S0100000_41(Function0 function0, Function0<Unit> function02) {
        super(0);
        this.$t = function02;
        this.l0 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(JSONObject jSONObject, int i) {
        super(0);
        this.$t = i;
        this.l0 = jSONObject;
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
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return invoke$59(this);
            case 60:
                return invoke$60(this);
            case 61:
                return invoke$61(this);
            case BaseNotice.CREATOR /* 62 */:
                return invoke$62(this);
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                return invoke$63(this);
            case 64:
                return invoke$64(this);
            case 65:
                return invoke$65(this);
            case 66:
                return invoke$66(this);
            case 67:
                return invoke$67(this);
            case 68:
                return invoke$68(this);
            case 69:
                return invoke$69(this);
            case 70:
                return invoke$70(this);
            case 71:
                return invoke$71(this);
            case 72:
                return invoke$72(this);
            case 73:
                return invoke$73(this);
            case 74:
                return invoke$74(this);
            case 75:
                return invoke$75(this);
            case 76:
                return invoke$76(this);
            case 77:
                return invoke$77(this);
            case 78:
                return invoke$78(this);
            case 79:
                return invoke$79(this);
            case 80:
                return invoke$80(this);
            case 81:
                return invoke$81(this);
            case 82:
                return invoke$82(this);
            case 83:
                return invoke$83(this);
            case 84:
                return invoke$84(this);
            case 85:
                return invoke$85(this);
            case 86:
                return invoke$86(this);
            case 87:
                return invoke$87(this);
            case 88:
                return invoke$88(this);
            case 89:
                return invoke$89(this);
            case 90:
                return invoke$90(this);
            case 91:
                return invoke$91(this);
            case 92:
                return invoke$92(this);
            case 93:
                return invoke$93(this);
            case 94:
                return invoke$94(this);
            case 95:
                return invoke$95(this);
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                return invoke$96(this);
            case 97:
                return invoke$97(this);
            case 98:
                return invoke$98(this);
            case 99:
                return invoke$99(this);
            case 100:
                return invoke$100(this);
            case 101:
                return invoke$101(this);
            case 102:
                return invoke$102(this);
            case 103:
                return invoke$103(this);
            case 104:
                return invoke$104(this);
            case 105:
                return invoke$105(this);
            case 106:
                return invoke$106(this);
            case 107:
                return invoke$107(this);
            case 108:
                return invoke$108(this);
            case 109:
                return invoke$109(this);
            case 110:
                return invoke$110(this);
            case 111:
                return invoke$111(this);
            case 112:
                return invoke$112(this);
            case 113:
                return invoke$113(this);
            case 114:
                return invoke$114(this);
            case 115:
                return invoke$115(this);
            case 116:
                return invoke$116(this);
            case 117:
                return invoke$117(this);
            case 118:
                return invoke$118(this);
            case 119:
                return invoke$119(this);
            case 120:
                return invoke$120(this);
            case BuildConfig.VERSION_CODE /* 121 */:
                return invoke$121(this);
            case 122:
                return invoke$122(this);
            case 123:
                return invoke$123(this);
            case 124:
                return invoke$124(this);
            case 125:
                return invoke$125(this);
            case 126:
                return invoke$126(this);
            case NitaOptAB.OPEN_ALL /* 127 */:
                return invoke$127(this);
            case 128:
                return invoke$128(this);
            case 129:
                return invoke$129(this);
            case 130:
                return invoke$130(this);
            case 131:
                return invoke$131(this);
            case 132:
                return invoke$132(this);
            case 133:
                return invoke$133(this);
            case 134:
                return invoke$134(this);
            case 135:
                return invoke$135(this);
            case 136:
                return invoke$136(this);
            case 137:
                return invoke$137(this);
            case 138:
                return invoke$138(this);
            case 139:
                return invoke$139(this);
            case 140:
                return invoke$140(this);
            case 141:
                return invoke$141(this);
            case 142:
                return invoke$142(this);
            case 143:
                return invoke$143(this);
            case 144:
                return invoke$144(this);
            case 145:
                return invoke$145(this);
            case 146:
                return invoke$146(this);
            case MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO /* 147 */:
                return invoke$147(this);
            case 148:
                return invoke$148(this);
            case 149:
                return invoke$149(this);
            case 150:
                return invoke$150(this);
            case 151:
                return invoke$151(this);
            case 152:
                return invoke$152(this);
            case 153:
                return invoke$153(this);
            case 154:
                return invoke$154(this);
            case 155:
                return invoke$155(this);
            case 156:
                return invoke$156(this);
            case 157:
                return invoke$157(this);
            case 158:
                return invoke$158(this);
            case 159:
                return invoke$159(this);
            case BalanceExecutionNormalLow.ID /* 160 */:
                return invoke$160(this);
            case 161:
                return invoke$161(this);
            case 162:
                return invoke$162(this);
            case 163:
                return invoke$163(this);
            case 164:
                return invoke$164(this);
            case 165:
                return invoke$165(this);
            case 166:
                return invoke$166(this);
            case 167:
                return invoke$167(this);
            case 168:
                return invoke$168(this);
            case 169:
                return invoke$169(this);
            case 170:
                return invoke$170(this);
            case 171:
                return invoke$171(this);
            case 172:
                return invoke$172(this);
            case 173:
                return invoke$173(this);
            case 174:
                return invoke$174(this);
            case 175:
                return invoke$175(this);
            case 176:
                return invoke$176(this);
            case 177:
                return invoke$177(this);
            case 178:
                return invoke$178(this);
            case 179:
                return invoke$179(this);
            case 180:
                return invoke$180(this);
            case 181:
                return invoke$181(this);
            case 182:
                return invoke$182(this);
            case 183:
                return invoke$183(this);
            case 184:
                return invoke$184(this);
            case 185:
                return invoke$185(this);
            case 186:
                return invoke$186(this);
            case 187:
                return invoke$187(this);
            case 188:
                return invoke$188(this);
            case 189:
                return invoke$189(this);
            case com.bytedance.vcloud.vctrace.BuildConfig.VERSION_CODE /* 190 */:
                return invoke$190(this);
            case 191:
                return invoke$191(this);
            case 192:
                return invoke$192(this);
            case 193:
                return invoke$193(this);
            case 194:
                return invoke$194(this);
            case 195:
                return invoke$195(this);
            case 196:
                return invoke$196(this);
            case 197:
                return invoke$197(this);
            case 198:
                return invoke$198(this);
            case 199:
                return invoke$199(this);
            case CameraPositionSearchWaitTime.DEFAULT /* 200 */:
                return invoke$200(this);
            case 201:
                return invoke$201(this);
            case 202:
                return invoke$202(this);
            case 203:
                return invoke$203(this);
            case 204:
                return invoke$204(this);
            case 205:
                return invoke$205(this);
            case 206:
                return invoke$206(this);
            case 207:
                return invoke$207(this);
            case 208:
                return invoke$208(this);
            case 209:
                return invoke$209(this);
            case 210:
                return invoke$210(this);
            case 211:
                return invoke$211(this);
            case 212:
                return invoke$212(this);
            case 213:
                return invoke$213(this);
            case 214:
                return invoke$214(this);
            case 215:
                return invoke$215(this);
            case 216:
                return invoke$216(this);
            case 217:
                return invoke$217(this);
            case 218:
                return invoke$218(this);
            case 219:
                return invoke$219(this);
            case 220:
                return invoke$220(this);
            case 221:
                return invoke$221(this);
            case 222:
                return invoke$222(this);
            case 223:
                return invoke$223(this);
            case 224:
                return invoke$224(this);
            case 225:
                return invoke$225(this);
            case 226:
                return invoke$226(this);
            case 227:
                return invoke$227(this);
            case 228:
                return invoke$228(this);
            case 229:
                return invoke$229(this);
            case 230:
                return invoke$230(this);
            case 231:
                return invoke$231(this);
            case 232:
                return invoke$232(this);
            case 233:
                return invoke$233(this);
            case 234:
                return invoke$234(this);
            case 235:
                return invoke$235(this);
            case 236:
                return invoke$236(this);
            case 237:
                return invoke$237(this);
            case 238:
                return invoke$238(this);
            case 239:
                return invoke$239(this);
            case ReportExperiment.MASK_REPORT /* 240 */:
                return invoke$240(this);
            case 241:
                return invoke$241(this);
            case 242:
                return invoke$242(this);
            case 243:
                return invoke$243(this);
            case 244:
                return invoke$244(this);
            case 245:
                return invoke$245(this);
            case 246:
                return invoke$246(this);
            case 247:
                return invoke$247(this);
            case 248:
                return invoke$248(this);
            case 249:
                return invoke$249(this);
            case 250:
                return invoke$250(this);
            case 251:
                return invoke$251(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(final ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        return new EmptyLifecycleCallback() { // from class: X.150u
            @Override // com.bytedance.ug.sdk.tools.lifecycle.callback.EmptyLifecycleCallback, com.bytedance.ug.sdk.tools.lifecycle.callback.AppStatusCallback
            public final void onEnterForeground(Activity activity) {
                LuckyDogLogger.i(((C204932150t) this.a.l0).LJ, "onEnterForeground");
            }

            @Override // com.bytedance.ug.sdk.tools.lifecycle.callback.EmptyLifecycleCallback, com.bytedance.ug.sdk.tools.lifecycle.callback.AppStatusCallback
            public final void onEnterBackground(Activity activity) throws JSONException {
                C204932150t c204932150t = (C204932150t) this.a.l0;
                c204932150t.getClass();
                JSONObject jSONObject = new JSONObject();
                for (Map.Entry<String, JSONObject> entry : c204932150t.LIZ.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
                SharePrefHelper sharePrefHelper = c204932150t.LIZJ;
                if (sharePrefHelper != null) {
                    sharePrefHelper.setPref(c204932150t.LJ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        ((Runnable) aLambdaS872S0100000_41.l0).run();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        ((Runnable) aLambdaS872S0100000_41.l0).run();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        DeleteConversationUtil.PendingDeleteThreadManager pendingDeleteThreadManager = new DeleteConversationUtil.PendingDeleteThreadManager((IMSdkContext) aLambdaS872S0100000_41.l0);
        pendingDeleteThreadManager.init();
        return pendingDeleteThreadManager;
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        return new CustomizeAggregation(((AggregationManager) aLambdaS872S0100000_41.l0).imSdkContext);
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        return new ManualTriggerAggregation(((AggregationManager) aLambdaS872S0100000_41.l0).imSdkContext);
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        ((DBServiceImplV4) aLambdaS872S0100000_41.l0).LJLJLLL().LIZIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        return ((DBServiceImplV4) aLambdaS872S0100000_41.l0).LJLJJLL().LIZJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        return ((DBServiceImplV4) aLambdaS872S0100000_41.l0).LJLJJLL().LIZLLL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(((DBServiceImplV4) aLambdaS872S0100000_41.l0).a).getAbsoluteFile();
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        return ((DBServiceImplV4) aLambdaS872S0100000_41.l0).LJLJJLL().LJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        return ((DBServiceImplV4) aLambdaS872S0100000_41.l0).LJLJJLL().LJFF();
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        return C20328114Zg.LIZJ(((AbsDataMsgHandlerV4) aLambdaS872S0100000_41.l0).a).LIZIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        return ((GiftWallPreRequestManager) aLambdaS872S0100000_41.l0).a.getRoom().getAnchorId();
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        final PollingTrigger pollingTrigger = (PollingTrigger) aLambdaS872S0100000_41.l0;
        pollingTrigger.getClass();
        return new Runnable() { // from class: X.151w
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                pollingTrigger.postValue("polling");
                PollingTrigger pollingTrigger2 = pollingTrigger;
                pollingTrigger2.LJFF = C151W.LIZ(pollingTrigger.LJIIJ, pollingTrigger2.LIZIZ());
                pollingTrigger.LJI.set(false);
                pollingTrigger.LIZJ = SystemClock.elapsedRealtime();
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        ((LuckyActivationTask) aLambdaS872S0100000_41.l0).LJIIJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        ((LuckyActivationTask) aLambdaS872S0100000_41.l0).LJIIJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        C05GF c05gf = ((LuckyActivationTask) aLambdaS872S0100000_41.l0).LJIIIIZZ;
        if (c05gf != null) {
            c05gf.setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$129(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        LuckyDogPendantManager.p.LJIJI((FrameLayout) aLambdaS872S0100000_41.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        return Boolean.valueOf(((GiftWallPreRequestManager) aLambdaS872S0100000_41.l0).a.isAnchor());
    }

    public static /* bridge */ /* synthetic */ Object invoke$140(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        Class cls = (Class) aLambdaS872S0100000_41.l0;
        if (cls != null) {
            return cls.getDeclaredField("flingRunnable");
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$141(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        final C20435514r0 c20435514r0 = (C20435514r0) aLambdaS872S0100000_41.l0;
        return new Application.ActivityLifecycleCallbacks() { // from class: X.14ql
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityCreated(Activity activity, Bundle bundle) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityPaused(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(outState, "outState");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStarted(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityDestroyed(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                c20435514r0.LIZJ.remove(Integer.valueOf(System.identityHashCode(activity)));
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStopped(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                c20435514r0.LIZJ.remove(Integer.valueOf(System.identityHashCode(activity)));
                if (c20435514r0.LIZJ.isEmpty()) {
                    c20435514r0.LIZ().alogi("imsdk_extend", "switchToBackground", null);
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityResumed(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                if (c20435514r0.LIZJ.isEmpty()) {
                    C20435514r0 c20435514r02 = c20435514r0;
                    c20435514r02.LIZ().alogi("imsdk_extend", "switchToForeground", null);
                    IMProxyOptions iMProxyOptionsLIZIZ = c20435514r02.LIZIZ();
                    if (iMProxyOptionsLIZIZ != null && iMProxyOptionsLIZIZ.LIZ() && c20435514r02.LIZJ().getIIMSdkEnvService().isLogin() && !c20435514r02.LJ) {
                        IIMSdkClient iIMSdkClientLIZJ = c20435514r02.LIZJ();
                        GetUserMsgParams.Builder builder = new GetUserMsgParams.Builder(-118);
                        builder.withAll();
                        iIMSdkClientLIZJ.syncMsgByUser(builder.build());
                    }
                }
                int iIdentityHashCode = System.identityHashCode(activity);
                c20435514r0.LIZJ.remove(Integer.valueOf(iIdentityHashCode));
                c20435514r0.LIZJ.add(Integer.valueOf(iIdentityHashCode));
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$142(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        C20435514r0 c20435514r0 = (C20435514r0) aLambdaS872S0100000_41.l0;
        return new C21719719se(c20435514r0.LJII, c20435514r0.LIZIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$143(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        return new C20435514r0((C20435414qz) aLambdaS872S0100000_41.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$144(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        return new C20433914qk((C20435414qz) aLambdaS872S0100000_41.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$145(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        return new IMAttachmentDao(((AbsDaoProvider) aLambdaS872S0100000_41.l0).a);
    }

    public static /* bridge */ /* synthetic */ Object invoke$146(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        return new C20448114t2(((AbsDaoProvider) aLambdaS872S0100000_41.l0).a);
    }

    public static /* bridge */ /* synthetic */ Object invoke$147(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        return new IMConversationDao(((AbsDaoProvider) aLambdaS872S0100000_41.l0).a);
    }

    public static /* bridge */ /* synthetic */ Object invoke$148(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        return new C20449314tE(((AbsDaoProvider) aLambdaS872S0100000_41.l0).a);
    }

    public static /* bridge */ /* synthetic */ Object invoke$149(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        return new C20448014t1(((AbsDaoProvider) aLambdaS872S0100000_41.l0).a);
    }

    public static /* bridge */ /* synthetic */ Object invoke$150(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        return new IMConversationSubInfoDao(((AbsDaoProvider) aLambdaS872S0100000_41.l0).a);
    }

    public static /* bridge */ /* synthetic */ Object invoke$151(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        return new IMConversationMemberDao(((AbsDaoProvider) aLambdaS872S0100000_41.l0).a);
    }

    public static /* bridge */ /* synthetic */ Object invoke$152(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        return new IMConversationMemberReadDao(((AbsDaoProvider) aLambdaS872S0100000_41.l0).a);
    }

    public static /* bridge */ /* synthetic */ Object invoke$153(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        return new C20449114tC(((AbsDaoProvider) aLambdaS872S0100000_41.l0).a);
    }

    public static /* bridge */ /* synthetic */ Object invoke$154(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        return new IMMsgDao(((AbsDaoProvider) aLambdaS872S0100000_41.l0).a);
    }

    public static /* bridge */ /* synthetic */ Object invoke$155(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        return new IMMsgKvDao(((AbsDaoProvider) aLambdaS872S0100000_41.l0).a);
    }

    public static /* bridge */ /* synthetic */ Object invoke$156(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        return new IMMsgPropertyDao(((AbsDaoProvider) aLambdaS872S0100000_41.l0).a);
    }

    public static /* bridge */ /* synthetic */ Object invoke$157(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        return new IMShareMergeListDao(((AbsDaoProvider) aLambdaS872S0100000_41.l0).a);
    }

    public static /* bridge */ /* synthetic */ Object invoke$158(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        return new IMConversationUnreadCountDao(((AbsDaoProvider) aLambdaS872S0100000_41.l0).a);
    }

    public static /* bridge */ /* synthetic */ Object invoke$163(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ((BaseViewHolderContextAdapter) aLambdaS872S0100000_41.l0).LJI(linkedHashMap);
        return linkedHashMap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$164(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        ((C20347514co) aLambdaS872S0100000_41.l0).LJI++;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$165(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        ((C20347514co) aLambdaS872S0100000_41.l0).LJI++;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$167(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        VideoItemParams videoItemParams = ((FeedBottomBtnManagerStateVM) aLambdaS872S0100000_41.l0).a;
        if (videoItemParams != null) {
            return videoItemParams.getAweme();
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        ((Function0) aLambdaS872S0100000_41.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$172(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        Fragment fragment = ((MFTopCornerComponent) aLambdaS872S0100000_41.l0).getFragment();
        Intrinsics.checkNotNull(fragment, "null cannot be cast to non-null type com.bytedance.ies.uikit.base.AbsFragment");
        return (AbsFragment) fragment;
    }

    public static /* bridge */ /* synthetic */ Object invoke$173(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        return ((AbsMessageCardRequestHandler) aLambdaS872S0100000_41.l0).LJ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        super/*android.widget.Button*/.requestLayout();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$186(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        return ((StrangerListTabModeFragment) aLambdaS872S0100000_41.l0).getResources().getDrawable(R.drawable.im_bottom_tab_dot);
    }

    public static /* bridge */ /* synthetic */ Object invoke$187(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        ((ImChatRoomThreadExecutor) aLambdaS872S0100000_41.l0).getClass();
        return Unit.INSTANCE;
    }

    public static final Object invoke$188(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        return ((Callable) aLambdaS872S0100000_41.l0).call();
    }

    public static final Object invoke$189(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        return ((Callable) aLambdaS872S0100000_41.l0).call();
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        super/*android.widget.CheckBox*/.requestLayout();
        return Unit.INSTANCE;
    }

    public static final Object invoke$190(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        return ((Callable) aLambdaS872S0100000_41.l0).call();
    }

    public static /* bridge */ /* synthetic */ Object invoke$194(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(((LiveTabRecomCacheService) aLambdaS872S0100000_41.l0).LIZ, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$196(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        return (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS872S0100000_41.l0, R.id._0x__res_0x7f0aaf4b);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        return new NoticePushGuideUI((InterfaceC1728110uxi) aLambdaS872S0100000_41.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        super/*android.widget.EditText*/.requestLayout();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$200(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        ((C14R0) aLambdaS872S0100000_41.l0).LIZLLL.invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$201(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        ((C1D8Q) aLambdaS872S0100000_41.l0).LIZJ.invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$207(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        final FeedTabCampaignFragment feedTabCampaignFragment = (FeedTabCampaignFragment) aLambdaS872S0100000_41.l0;
        return new C14YG() { // from class: X.14YF
            /* JADX WARN: Removed duplicated region for block: B:20:0x0064  */
            @Override // X.C14YG
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(java.lang.String r6) {
                /*
                    r5 = this;
                    java.lang.String r0 = "activityClassName"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                    java.lang.String r4 = com.ss.android.ugc.aweme.specact.common.CampaignPageReleaseStrategy.LIZ(r6)
                    int r0 = r4.length()
                    r3 = 1
                    if (r0 <= 0) goto L64
                    com.ss.android.ugc.aweme.specact.common.CampaignPageReleaseStrategy$StrategyConfig r0 = com.ss.android.ugc.aweme.specact.common.CampaignPageReleaseStrategy.LIZJ()
                    com.ss.android.ugc.aweme.specact.common.CampaignPageReleaseStrategy$XTabSceneList r0 = r0.getXTabSceneList()
                    if (r0 == 0) goto L64
                    com.ss.android.ugc.aweme.specact.common.CampaignPageReleaseStrategy$SceneConfig r0 = r0.getNativeCall()
                    if (r0 == 0) goto L64
                    int r1 = r0.getReleaseStrategy()
                    if (r1 == r3) goto L31
                    r0 = 2
                    if (r1 != r0) goto L64
                    com.ss.android.ugc.aweme.specact.common.CampaignPageReleaseMemoryMonitor r0 = com.ss.android.ugc.aweme.specact.common.CampaignPageReleaseMemoryMonitor.LIZ
                    boolean r0 = com.ss.android.ugc.aweme.specact.common.CampaignPageReleaseMemoryMonitor.LIZLLL(r4)
                    if (r0 != 0) goto L64
                L31:
                    com.ss.android.ugc.campaign.log.CampaignLogger r2 = com.ss.android.ugc.campaign.log.CampaignLogger.INSTANCE
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "activityName="
                    r1.append(r0)
                    r1.append(r6)
                    java.lang.String r0 = ", memoryLevel="
                    r1.append(r0)
                    r1.append(r4)
                    java.lang.String r0 = ", shouldDowngrade="
                    r1.append(r0)
                    r1.append(r3)
                    java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    java.lang.String r0 = "FeedTabCampaignFragment"
                    r2.d(r0, r1)
                    if (r3 == 0) goto L63
                    com.ss.android.ugc.aweme.specact.feedtab.FeedTabCampaignFragment r0 = r1
                    X.1FNv r0 = r0.L
                    if (r0 == 0) goto L63
                    r0.LJI(r6)
                L63:
                    return
                L64:
                    r3 = 0
                    goto L31
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C14YF.LIZ(java.lang.String):void");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$208(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        final FeedTabCampaignFragment feedTabCampaignFragment = (FeedTabCampaignFragment) aLambdaS872S0100000_41.l0;
        return new Runnable() { // from class: X.14YX
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("actID:");
                sb.append(feedTabCampaignFragment.p);
                sb.append(" page refresh timeout. timeoutLimit=");
                sb.append(((Number) feedTabCampaignFragment.E.getValue()).longValue());
                campaignLogger.w("FeedTabCampaignFragment", StringBuilderCache.release(sb));
                feedTabCampaignFragment.Zw(false);
            }
        };
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.14YC] */
    public static /* bridge */ /* synthetic */ Object invoke$209(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        final FlowerBulletCampaignView flowerBulletCampaignView = (FlowerBulletCampaignView) aLambdaS872S0100000_41.l0;
        return new XTabPageDowngradeDetector(new InterfaceC775130UMa() { // from class: X.14YC
            @Override // X.InterfaceC775130UMa
            public final void LIZ(XTabPageDowngradeDetector.State state) {
                int releaseStrategy;
                String memoryLevel;
                CampaignPageReleaseStrategy.SceneConfig pageHide;
                CampaignPageReleaseStrategy.SceneConfig pageHide2;
                Intrinsics.checkNotNullParameter(state, "state");
                FlowerBulletCampaignView flowerBulletCampaignView2 = flowerBulletCampaignView;
                flowerBulletCampaignView2.p = "page_hide";
                CampaignPageReleaseStrategy.XTabSceneList xTabSceneList = CampaignPageReleaseStrategy.LIZJ().getXTabSceneList();
                int iIntValue = 0;
                if (xTabSceneList != null && (pageHide2 = xTabSceneList.getPageHide()) != null) {
                    releaseStrategy = pageHide2.getReleaseStrategy();
                } else {
                    releaseStrategy = 0;
                }
                flowerBulletCampaignView2.q = releaseStrategy;
                FlowerBulletCampaignView flowerBulletCampaignView3 = flowerBulletCampaignView;
                CampaignPageReleaseStrategy.XTabSceneList xTabSceneList2 = CampaignPageReleaseStrategy.LIZJ().getXTabSceneList();
                if (xTabSceneList2 == null || (pageHide = xTabSceneList2.getPageHide()) == null || (memoryLevel = pageHide.getMemoryLevel()) == null) {
                    memoryLevel = "";
                }
                flowerBulletCampaignView3.r = memoryLevel;
                FlowerBulletCampaignView flowerBulletCampaignView4 = flowerBulletCampaignView;
                Integer numLIZIZ = CampaignPageReleaseStrategy.LIZIZ(flowerBulletCampaignView4.r);
                if (numLIZIZ != null) {
                    iIntValue = numLIZIZ.intValue();
                }
                flowerBulletCampaignView4.s = iIntValue;
                flowerBulletCampaignView.LJIL(state);
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        super/*android.widget.ProgressBar*/.requestLayout();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$210(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        final XTabPageDowngradeDetector xTabPageDowngradeDetector = (XTabPageDowngradeDetector) aLambdaS872S0100000_41.l0;
        return new C14YI() { // from class: X.14YD
            @Override // X.C14YI
            public final void LIZ(int i) {
                xTabPageDowngradeDetector.LIZ();
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$211(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS872S0100000_41.l0, R.id._3u9_res_0x7f0ac1b5);
    }

    public static /* bridge */ /* synthetic */ Object invoke$212(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS872S0100000_41.l0, R.id.y4i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$213(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS872S0100000_41.l0, R.id._3u9_res_0x7f0ac1b5);
    }

    public static /* bridge */ /* synthetic */ Object invoke$214(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        FragmentActivity activity = ((RelatedVideoTransitionFragmentV2) aLambdaS872S0100000_41.l0).getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$216(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        return ((EditPageSlideEffectUIConfig) aLambdaS872S0100000_41.l0).LIZLLL.invoke();
    }

    public static /* bridge */ /* synthetic */ Object invoke$217(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        return ((EditPageSlideEffectUIConfig) aLambdaS872S0100000_41.l0).LJI.invoke();
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        super/*android.widget.RadioButton*/.requestLayout();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        super/*android.widget.SeekBar*/.requestLayout();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        super/*android.widget.ToggleButton*/.requestLayout();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        final HunterFpsMonitor hunterFpsMonitor = (HunterFpsMonitor) aLambdaS872S0100000_41.l0;
        return new Choreographer.FrameCallback() { // from class: X.14Ye
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j) {
                int iIntValue;
                HunterFpsMonitor hunterFpsMonitor2 = hunterFpsMonitor;
                if (hunterFpsMonitor2.LJ <= 0) {
                    hunterFpsMonitor2.LJ = j;
                } else {
                    hunterFpsMonitor2.LJFF++;
                }
                if (hunterFpsMonitor2.LIZLLL <= 0) {
                    hunterFpsMonitor2.LIZLLL = j;
                }
                Integer numValueOf = Integer.valueOf((int) ((j - hunterFpsMonitor2.LIZLLL) / (hunterFpsMonitor2.LJI * hunterFpsMonitor2.LIZIZ)));
                int iIntValue2 = numValueOf.intValue();
                if (1 <= iIntValue2 && iIntValue2 < 60) {
                    iIntValue = numValueOf.intValue();
                    if (iIntValue > 0) {
                        hunterFpsMonitor.LJII.LIZIZ++;
                        if (iIntValue >= 3) {
                            hunterFpsMonitor.LJII.LJ++;
                            if (iIntValue >= 7) {
                                hunterFpsMonitor.LJII.LJFF++;
                            }
                        }
                    }
                } else {
                    iIntValue = 0;
                }
                HunterFpsMonitor hunterFpsMonitor3 = hunterFpsMonitor;
                C20325414Yf c20325414Yf = hunterFpsMonitor3.LJII;
                if (iIntValue > c20325414Yf.LIZLLL) {
                    c20325414Yf.LIZLLL = iIntValue;
                }
                hunterFpsMonitor3.LIZLLL = j;
                try {
                    hunterFpsMonitor3.LIZ.postFrameCallback(this);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.hu.jsb.HunterFpsMonitor$frameCallback$2$1", "doFrame", "java/lang/Throwable", ProfileManager.VERSION);
                    hunterFpsMonitor.LIZJ = false;
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        return (CSBoxCacheManager) ((CSBBoxManager) aLambdaS872S0100000_41.l0).getInstance(CSBoxCacheManager.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        return (CSBConverter) ((CSBBoxManager) aLambdaS872S0100000_41.l0).getInstance(CSBConverter.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        ((CSBBoxManager) aLambdaS872S0100000_41.l0).l3().r3();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        return (CSBoxCacheManager) ((CSBoxDbProcessor) aLambdaS872S0100000_41.l0).getInstance(CSBoxCacheManager.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        return (CSBConverter) ((CSBMsgInitHandler) aLambdaS872S0100000_41.l0).getInstance(CSBConverter.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        CSBSpUtils.Companion companion = CSBSpUtils.a;
        IMSdkContext iMSdkContext = ((CSBMsgInitHandler) aLambdaS872S0100000_41.l0).imSdkContext;
        companion.getClass();
        return CSBSpUtils.Companion.LIZ(iMSdkContext);
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        return (CSBConverter) ((GetCSBUserMsgHandler) aLambdaS872S0100000_41.l0).getInstance(CSBConverter.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        CSBSpUtils.Companion companion = CSBSpUtils.a;
        IMSdkContext iMSdkContext = ((GetCSBUserMsgHandler) aLambdaS872S0100000_41.l0).imSdkContext;
        companion.getClass();
        return CSBSpUtils.Companion.LIZ(iMSdkContext);
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        return (CSBConversationGetWaiterManager) ((BoxBaseNotifyUtils) aLambdaS872S0100000_41.l0).getInstance(CSBConversationGetWaiterManager.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        return (BoxTempVersionManager) ((BoxNotifyContinueUtil) aLambdaS872S0100000_41.l0).getInstance(BoxTempVersionManager.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        return ((Thread) aLambdaS872S0100000_41.l0).getName();
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        return (BoxVersionRangerFactory) ((BoxNotifyContinueUtil) aLambdaS872S0100000_41.l0).getInstance(BoxVersionRangerFactory.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        return (BoxNotifyContinueUtil) ((BoxNotifyProcessor) aLambdaS872S0100000_41.l0).getInstance(BoxNotifyContinueUtil.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        return (BoxNotifyDiscontinueUtil) ((BoxNotifyProcessor) aLambdaS872S0100000_41.l0).getInstance(BoxNotifyDiscontinueUtil.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        return (BoxTempVersionManager) ((BoxNotifyProcessor) aLambdaS872S0100000_41.l0).getInstance(BoxTempVersionManager.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        return (BoxVersionRangerFactory) ((BoxNotifyProcessor) aLambdaS872S0100000_41.l0).getInstance(BoxVersionRangerFactory.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        return (CSBConverter) ((BoxNewMsgHandler) aLambdaS872S0100000_41.l0).getInstance(CSBConverter.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        AbsDBMigration absDBMigration = (AbsDBMigration) aLambdaS872S0100000_41.l0;
        absDBMigration.loge(absDBMigration.h, "target db null");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        return (com.bytedance.im.core.internal.db.IMConversationDao) ((IMSdkContext) aLambdaS872S0100000_41.l0).LJIILJJIL(com.bytedance.im.core.internal.db.IMConversationDao.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        return (com.bytedance.im.core.internal.db.IMMsgDao) ((IMSdkContext) aLambdaS872S0100000_41.l0).LJIILJJIL(com.bytedance.im.core.internal.db.IMMsgDao.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        return (SplitDbIMConversationDao) ((IMSdkContext) aLambdaS872S0100000_41.l0).LJIILJJIL(SplitDbIMConversationDao.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        return (SplitDbIMMsgDao) ((IMSdkContext) aLambdaS872S0100000_41.l0).LJIILJJIL(SplitDbIMMsgDao.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        return ((WTOTaskProxy) aLambdaS872S0100000_41.l0).LIZ.taskBusinessInfo();
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        Wcdb2SplitDBOpenHelper wcdb2SplitDBOpenHelper = (Wcdb2SplitDBOpenHelper) aLambdaS872S0100000_41.l0;
        return new SQLiteDatabaseWCDB2Impl(wcdb2SplitDBOpenHelper.LIZ, null, wcdb2SplitDBOpenHelper.LIZJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        return ((LabelManager) aLambdaS872S0100000_41.l0).getIMConversationDaoDelegate().LLZZZIL();
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        return new IMSdkContext((InitConfig) aLambdaS872S0100000_41.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        return Integer.valueOf(ImConversationCacheOptAB.LIZ((IMSdkContext) aLambdaS872S0100000_41.l0).LIZIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        return Boolean.valueOf(ImConversationCacheOptAB.LIZ((IMSdkContext) aLambdaS872S0100000_41.l0).LIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        return new TempVersionRangeManager.TempVersionRange((IMSdkContext) aLambdaS872S0100000_41.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        return new TempVersionRangeManager.TempVersionRange((IMSdkContext) aLambdaS872S0100000_41.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        return new TempVersionRangeManager.TempVersionRange((IMSdkContext) aLambdaS872S0100000_41.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        return new TempVersionRangeManager.TempVersionRange((IMSdkContext) aLambdaS872S0100000_41.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        return new TempVersionRangeManager.TempVersionRange((IMSdkContext) aLambdaS872S0100000_41.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        DeleteConversationUtil.PendingDeleteConvMsgManager pendingDeleteConvMsgManager = new DeleteConversationUtil.PendingDeleteConvMsgManager((IMSdkContext) aLambdaS872S0100000_41.l0);
        pendingDeleteConvMsgManager.init();
        return pendingDeleteConvMsgManager;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        final WTOSchedulerNotify wTOSchedulerNotify = (WTOSchedulerNotify) aLambdaS872S0100000_41.l0;
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.14Y2
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message msg) {
                WTOExecutePeriod wTOExecutePeriod;
                WTOExecutePeriod wTOExecutePeriod2;
                WTOTaskProxy wTOTaskProxy;
                WTOTaskProxy wTOTaskProxy2;
                WTOTaskProxy wTOTaskProxy3;
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
                switch (msg.what) {
                    case 10001:
                        Object obj = msg.obj;
                        if ((obj instanceof WTOTaskProxy) && (wTOTaskProxy3 = (WTOTaskProxy) obj) != null) {
                            Iterator it = ((CopyOnWriteArrayList) wTOSchedulerNotify.LIZ.getValue()).iterator();
                            while (it.hasNext()) {
                                ((C14Y6) it.next()).LIZIZ(wTOTaskProxy3);
                            }
                            break;
                        }
                        break;
                    case com.byted.mgl.merge.local.BuildConfig.VERSION_CODE /* 10002 */:
                        Object obj2 = msg.obj;
                        if ((obj2 instanceof WTOTaskProxy) && (wTOTaskProxy2 = (WTOTaskProxy) obj2) != null) {
                            Iterator it2 = ((CopyOnWriteArrayList) wTOSchedulerNotify.LIZ.getValue()).iterator();
                            while (it2.hasNext()) {
                                ((C14Y6) it2.next()).LIZJ(wTOTaskProxy2);
                            }
                            break;
                        }
                        break;
                    case 10003:
                        Object obj3 = msg.obj;
                        if ((obj3 instanceof WTOTaskProxy) && (wTOTaskProxy = (WTOTaskProxy) obj3) != null) {
                            Iterator it3 = ((CopyOnWriteArrayList) wTOSchedulerNotify.LIZ.getValue()).iterator();
                            while (it3.hasNext()) {
                                ((C14Y6) it3.next()).LIZ(wTOTaskProxy);
                            }
                            break;
                        }
                        break;
                    case 10004:
                        Iterator it4 = ((CopyOnWriteArrayList) wTOSchedulerNotify.LIZIZ.getValue()).iterator();
                        while (it4.hasNext()) {
                            C14Y7 c14y7 = (C14Y7) it4.next();
                            Object obj4 = msg.obj;
                            if (obj4 instanceof WTOExecutePeriod) {
                                wTOExecutePeriod2 = (WTOExecutePeriod) obj4;
                            } else {
                                wTOExecutePeriod2 = null;
                            }
                            c14y7.LIZIZ(wTOExecutePeriod2);
                        }
                        break;
                    case 10005:
                        Iterator it5 = ((CopyOnWriteArrayList) wTOSchedulerNotify.LIZIZ.getValue()).iterator();
                        while (it5.hasNext()) {
                            C14Y7 c14y72 = (C14Y7) it5.next();
                            Object obj5 = msg.obj;
                            if (obj5 instanceof WTOExecutePeriod) {
                                wTOExecutePeriod = (WTOExecutePeriod) obj5;
                            } else {
                                wTOExecutePeriod = null;
                            }
                            c14y72.LIZ(wTOExecutePeriod);
                        }
                        break;
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "WTOSchedulerNotify$msgDispatcher$2_invoke");
        return (C14Y2) transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        return ((AccountMonitorDefaultConfigServiceImpl) aLambdaS872S0100000_41.l0).buildConfig(AFLambdaS399S0000000_41.get$arr$(22));
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        TransmitHandler transmitHandler = new TransmitHandler(((C14T0) C0HKM.LIZ(C14T0.class)).get(), (MsgNotifierV4) aLambdaS872S0100000_41.l0);
        QmiHandler.setName2(transmitHandler, "MsgNotifierV4$mHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        boolean z;
        if (((WTOTaskScheduler) aLambdaS872S0100000_41.l0).LJIIL.isHeldByCurrentThread()) {
            ((WTOTaskScheduler) aLambdaS872S0100000_41.l0).LJIIL.unlock();
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        RoomDatabase.Builder builderDatabaseBuilder = Room.databaseBuilder(((DBServiceImplV4) aLambdaS872S0100000_41.l0).a, AppDatabaseV4.class, "bd_sync_sdk_v4.db");
        Intrinsics.checkNotNullExpressionValue(builderDatabaseBuilder, "databaseBuilder(mContext…ava, SyncConstants.DB_V4)");
        RoomDatabase roomDatabaseBuild = builderDatabaseBuilder.build();
        Intrinsics.checkNotNullExpressionValue(roomDatabaseBuild, "dbBuilder.build()");
        return (AppDatabaseV4) roomDatabaseBuild;
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        Object value = ((DBServiceImplV4) aLambdaS872S0100000_41.l0).h.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-mProcessLockFileDir>(...)");
        return new C446040HUh((File) value);
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        ((DBServiceImplV4) aLambdaS872S0100000_41.l0).LJLJJLL().LIZJ().LJII();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        TransmitHandler transmitHandler = new TransmitHandler(((C14T0) C0HKM.LIZ(C14T0.class)).get(), (DataMsgHandlerV4) aLambdaS872S0100000_41.l0);
        QmiHandler.setName2(transmitHandler, "DataMsgHandlerV4$mHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        TransmitHandler transmitHandler = new TransmitHandler(((C14T0) C0HKM.LIZ(C14T0.class)).get(), (C20331214aB) aLambdaS872S0100000_41.l0);
        QmiHandler.setName2(transmitHandler, "PayloadSendServiceV4$mHandler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        ((PollingTrigger$mAppLifecycleCallback$1) aLambdaS872S0100000_41.l0).a.LIZJ = SystemClock.elapsedRealtime();
        ((PollingTrigger$mAppLifecycleCallback$1) aLambdaS872S0100000_41.l0).a.postValue("polling");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        C05GF c05gf = ((LuckyActivationTask) ((LuckyActivationTask$showAwardDialog$$inlined$let$lambda$1$1) aLambdaS872S0100000_41.l0).LIZ.l1).LJIIIIZZ;
        if (c05gf != null) {
            c05gf.setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        LuckyDogPendantManager luckyDogPendantManager = LuckyDogPendantManager.p;
        FrameLayout frameLayoutLJIJ = luckyDogPendantManager.LJIJ((Activity) aLambdaS872S0100000_41.l0);
        if (frameLayoutLJIJ != null) {
            luckyDogPendantManager.LJIJI(frameLayoutLJIJ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$135(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        ((LuckyCoinPendantView$requestNextTaskInfo$2) aLambdaS872S0100000_41.l0).LIZ.LJIIIZ(false);
        ((LuckyCoinPendantView$requestNextTaskInfo$2) aLambdaS872S0100000_41.l0).LIZ.LJII();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$136(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        ((LuckyCoinPendantView$requestNextTaskInfo$2) aLambdaS872S0100000_41.l0).LIZ.LJIIIZ(false);
        ((LuckyCoinPendantView$requestNextTaskInfo$2) aLambdaS872S0100000_41.l0).LIZ.LJII();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$137(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        ((LuckyCoinPendantView$requestNextTaskInfo$2) aLambdaS872S0100000_41.l0).LIZ.LJIIIZ(false);
        ((LuckyCoinPendantView$requestNextTaskInfo$2) aLambdaS872S0100000_41.l0).LIZ.LJII();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$139(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        ((LuckyCommonPendantView) aLambdaS872S0100000_41.l0).LJII();
        ((LuckyCommonPendantView) aLambdaS872S0100000_41.l0).LJI();
        ((LuckyCommonPendantView) aLambdaS872S0100000_41.l0).setIcon(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        return Long.valueOf(((GiftWallPreRequestManager) aLambdaS872S0100000_41.l0).a.getRoom().getRoomId());
    }

    public static /* bridge */ /* synthetic */ Object invoke$159(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        return Boolean.valueOf(((IMProxyClientImpl) aLambdaS872S0100000_41.l0).LIZ.getIIMSdkEnvService().getOptions().paginationLoad);
    }

    public static /* bridge */ /* synthetic */ Object invoke$161(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        final IConvReadInfoHelper convReadInfoHelper = ((IMProxyClientImpl) aLambdaS872S0100000_41.l0).LIZ.getIIMUtilService().getConvReadInfoHelper();
        return new IMProxyConvReadInfoHelper(convReadInfoHelper) { // from class: X.0fES
            public final IConvReadInfoHelper LIZ;

            {
                Intrinsics.checkNotNullParameter(convReadInfoHelper, "convReadInfoHelper");
                this.LIZ = convReadInfoHelper;
            }

            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConvReadInfoHelper
            public final IMProxyMessageReadStatusModel getMsgReadInfo(IMProxyMessage message) {
                Intrinsics.checkNotNullParameter(message, "message");
                MessageReadStatusModel msgReadInfo = this.LIZ.getMsgReadInfo(((C20441514ry) message).LIZ);
                if (msgReadInfo == null) {
                    return null;
                }
                return new IMProxyMessageReadStatusModel(msgReadInfo) { // from class: X.0fER
                    public final MessageReadStatusModel LIZ;

                    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessageReadStatusModel
                    public final int getReadCount() {
                        return this.LIZ.getReadCount();
                    }

                    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessageReadStatusModel
                    public final List<Long> getReadUidList() {
                        List<Long> readUidList = this.LIZ.getReadUidList();
                        if (readUidList == null) {
                            return CollectionsKt__CollectionsKt.emptyList();
                        }
                        return readUidList;
                    }

                    {
                        Intrinsics.checkNotNullParameter(msgReadInfo, "msgReadInfo");
                        this.LIZ = msgReadInfo;
                    }
                };
            }

            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConvReadInfoHelper
            public final List<IMProxyConversationReadInfoModel> getConversationReadInfo(String cid) {
                Intrinsics.checkNotNullParameter(cid, "cid");
                HashMap<Long, ParticipantIndexInfo> conReadInfo = this.LIZ.getConReadInfo(cid);
                if (conReadInfo == null) {
                    return CollectionsKt__CollectionsKt.emptyList();
                }
                ArrayList arrayList = new ArrayList(conReadInfo.size());
                Iterator<Map.Entry<Long, ParticipantIndexInfo>> it = conReadInfo.entrySet().iterator();
                while (it.hasNext()) {
                    final ParticipantIndexInfo value = it.next().getValue();
                    arrayList.add(new IMProxyConversationReadInfoModel(value) { // from class: X.0fET
                        public final ParticipantIndexInfo LIZ;

                        @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversationReadInfoModel
                        public final long getReadIndex() {
                            return this.LIZ.getReadIndex();
                        }

                        @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversationReadInfoModel
                        public final long getUserId() {
                            return this.LIZ.getUid();
                        }

                        {
                            Intrinsics.checkNotNullParameter(value, "info");
                            this.LIZ = value;
                        }
                    });
                }
                return arrayList;
            }

            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConvReadInfoHelper
            public final void updateNetReadInfo(List<String> cidList, String from) {
                Intrinsics.checkNotNullParameter(cidList, "cidList");
                Intrinsics.checkNotNullParameter(from, "from");
                this.LIZ.updateNetReadInfo(cidList, from);
            }
        };
    }

    public static final Object invoke$162(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        return new Pair(((C2PinchEntranceComponent) aLambdaS872S0100000_41.l0).x.getValue(), new Bundle());
    }

    public static /* bridge */ /* synthetic */ Object invoke$168(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        SwitchNetComponent switchNetComponent = (SwitchNetComponent) aLambdaS872S0100000_41.l0;
        switchNetComponent.getClass();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SwitchNetComponent_doShowNotice");
        transmitHandler.post(new RunnableC20310214Sj(switchNetComponent));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$169(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        SwitchNetComponent switchNetComponent = (SwitchNetComponent) aLambdaS872S0100000_41.l0;
        switchNetComponent.getClass();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SwitchNetComponent_doShowToast");
        transmitHandler.post(new RunnableC20310114Si(switchNetComponent));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$170(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        SwitchNetComponent switchNetComponent = (SwitchNetComponent) aLambdaS872S0100000_41.l0;
        switchNetComponent.getClass();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SwitchNetComponent_doShowNotice");
        transmitHandler.post(new RunnableC20310214Sj(switchNetComponent));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$171(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        SwitchNetComponent switchNetComponent = (SwitchNetComponent) aLambdaS872S0100000_41.l0;
        switchNetComponent.getClass();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SwitchNetComponent_doShowToast");
        transmitHandler.post(new RunnableC20310114Si(switchNetComponent));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$174(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        Looper looper = ((HandlerThread) ((CommandExecutor) aLambdaS872S0100000_41.l0).LIZ.getValue()).getLooper();
        Intrinsics.checkNotNullExpressionValue(looper, "getLooper(...)");
        return new ImHandler(looper);
    }

    public static /* bridge */ /* synthetic */ Object invoke$178(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        ExecutorService executorServiceLIZLLL = IMTaskHelper.LIZLLL();
        final AbstractC20457614uZ abstractC20457614uZ = (AbstractC20457614uZ) aLambdaS872S0100000_41.l0;
        executorServiceLIZLLL.submit(new Runnable() { // from class: X.14uY
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                abstractC20457614uZ.run();
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$185(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        String string = ((StrangerListTabModeFragment) aLambdaS872S0100000_41.l0).getString(R.string.__res_0x7f114424);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static /* bridge */ /* synthetic */ Object invoke$191(ALambdaS872S0100000_41 aLambdaS872S0100000_41) throws NoSuchFieldException, SecurityException {
        try {
            Field field = (Field) aLambdaS872S0100000_41.l0;
            java.lang.reflect.Field declaredField = field.LIZ.getDeclaredField(field.LIZIZ);
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.zo.Field$field$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$202(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        QContext qContextAl1 = ((NoticeContentVM) aLambdaS872S0100000_41.l0).al1();
        if (qContextAl1 != null) {
            return (C0MCU) qContextAl1.vmOfFragment(C0MCU.class);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$203(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        QContext qContextAl1 = ((NoticeContentVM) aLambdaS872S0100000_41.l0).al1();
        if (qContextAl1 != null) {
            return (NoticeRootVM) qContextAl1.vmOfFragment(NoticeRootVM.class);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$204(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        QContext qContextAl1 = ((NoticeContentVM) aLambdaS872S0100000_41.l0).al1();
        if (qContextAl1 != null) {
            return (NoticeTagFilterVM) qContextAl1.vmOfFragment(NoticeTagFilterVM.class);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$205(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        QContext qContextAl1 = ((NoticePageMultiContentVM) aLambdaS872S0100000_41.l0).al1();
        if (qContextAl1 != null) {
            return (NoticeCompositeIndicatorVM) qContextAl1.vmOfFragment(NoticeCompositeIndicatorVM.class);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$206(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        QContext qContextAl1 = ((NoticeRootVM) aLambdaS872S0100000_41.l0).al1();
        if (qContextAl1 != null) {
            return (NoticeTagFilterVM) qContextAl1.vmOfFragment(NoticeTagFilterVM.class);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$219(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        JSONObject jSONObject = ((BlockConfigModel) aLambdaS872S0100000_41.l0).configMeta;
        if (jSONObject != null) {
            return jSONObject.optJSONObject("block");
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$221(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        JSONObject blockConfig = ((BlockConfigModel) aLambdaS872S0100000_41.l0).getBlockConfig();
        boolean zOptBoolean = false;
        if (blockConfig != null) {
            zOptBoolean = blockConfig.optBoolean("finallySwitch", false);
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$222(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        String strOptString;
        JSONObject blockConfig = ((BlockConfigModel) aLambdaS872S0100000_41.l0).getBlockConfig();
        if (blockConfig == null || (strOptString = blockConfig.optString("pushSource", "")) == null) {
            return "";
        }
        return strOptString;
    }

    public static /* bridge */ /* synthetic */ Object invoke$225(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        BlockStrategyModel blockStrategyModel = (BlockStrategyModel) aLambdaS872S0100000_41.l0;
        String issueId = blockStrategyModel.getIssueId();
        String deviceId = ((BlockStrategyModel) aLambdaS872S0100000_41.l0).getDeviceId();
        Intrinsics.checkNotNullExpressionValue(deviceId, "deviceId");
        return Integer.valueOf(blockStrategyModel.computeBucket(issueId, deviceId));
    }

    public static /* bridge */ /* synthetic */ Object invoke$227(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        return BdpAppInfoUtil.getInstance().getDeviceId(((BlockStrategyModel) aLambdaS872S0100000_41.l0).getMpId());
    }

    public static /* bridge */ /* synthetic */ Object invoke$229(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        JSONObject jSONObject = ((BlockStrategyModel) aLambdaS872S0100000_41.l0).issueConfig;
        int iOptInt = 0;
        if (jSONObject != null) {
            iOptInt = jSONObject.optInt("randomRatio", 0);
        }
        return Integer.valueOf(iOptInt);
    }

    public static /* bridge */ /* synthetic */ Object invoke$232(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        JSONObject queue = ((LineUpNewConfigModel) aLambdaS872S0100000_41.l0).getQueue();
        boolean zOptBoolean = false;
        if (queue != null) {
            zOptBoolean = queue.optBoolean("finallySwitch", false);
        }
        return Boolean.valueOf(zOptBoolean);
    }

    public static /* bridge */ /* synthetic */ Object invoke$234(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        String strOptString;
        JSONObject queue = ((LineUpNewConfigModel) aLambdaS872S0100000_41.l0).getQueue();
        if (queue == null || (strOptString = queue.optString("pushSource")) == null) {
            return "";
        }
        return strOptString;
    }

    public static /* bridge */ /* synthetic */ Object invoke$235(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        JSONObject jSONObject = ((LineUpNewConfigModel) aLambdaS872S0100000_41.l0).configMeta;
        if (jSONObject != null) {
            return jSONObject.optJSONObject("queue");
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$239(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("com.tt.miniapp.shared_prefs_prefix_lineup_status_");
        sb.append(((LineUpNewStrategyModel) aLambdaS872S0100000_41.l0).mpId);
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(StringBuilderCache.release(sb), 1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$240(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        JSONObject jSONObject = ((LineUpNewStrategyModel) aLambdaS872S0100000_41.l0).issueConfig;
        boolean z = false;
        if (Integer.valueOf(jSONObject.optInt("sceneStrategy", 0)).intValue() == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$241(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        JSONObject jSONObject = ((LineUpNewStrategyModel) aLambdaS872S0100000_41.l0).issueConfig;
        boolean z = false;
        if (Integer.valueOf(jSONObject.optInt("pageStrategy", 0)).intValue() == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$242(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        boolean z = false;
        if (Integer.valueOf(((LineUpNewStrategyModel) aLambdaS872S0100000_41.l0).issueConfig.optInt("pageStrategy", 0)).intValue() == 0) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$243(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        boolean z = false;
        if (Integer.valueOf(((LineUpNewStrategyModel) aLambdaS872S0100000_41.l0).issueConfig.optInt("sceneStrategy", 0)).intValue() == 0) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$247(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        JSONObject jSONObject = ((LineUpNewStrategyModel) aLambdaS872S0100000_41.l0).issueConfig;
        int iIntValue = 1;
        Integer numValueOf = Integer.valueOf(jSONObject.optInt("down", 1));
        if (numValueOf.intValue() > 0) {
            iIntValue = numValueOf.intValue();
        }
        return Integer.valueOf(iIntValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        C1D6Q c1d6qLIZ = C1D6N.LIZJ.LIZ();
        Intrinsics.checkNotNull(c1d6qLIZ);
        return KevaSpAopHook.getSharedPreferences(c1d6qLIZ.LIZ, ((SpStorage) aLambdaS872S0100000_41.l0).LIZIZ, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$250(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        int iOptInt = ((LineUpNewStrategyModel) aLambdaS872S0100000_41.l0).issueConfig.optInt("reduplicationStrategy", 0);
        if (iOptInt != 0) {
            if (iOptInt != 1) {
                return LineUpNewStrategyModel.ReduplicationStrategy.UNKNOWN;
            }
            return LineUpNewStrategyModel.ReduplicationStrategy.ONCE_IN_LAUNCH;
        }
        return LineUpNewStrategyModel.ReduplicationStrategy.ONCE_IN_STRATEGY;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        SDKManager sDKManager = SDKManager.a;
        return SDKManager.o.getIIMSdkModelService().createConversationModel(((ConversationModelImpl) aLambdaS872S0100000_41.l0).LIZIZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unknownInfo = ");
        sb.append((UnknownPageInfo) aLambdaS872S0100000_41.l0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        CSBDBProcessorFactory.Companion companion = CSBDBProcessorFactory.b;
        IMSdkContext iMSdkContext = ((CSBBoxManager) aLambdaS872S0100000_41.l0).imSdkContext;
        companion.getClass();
        return CSBDBProcessorFactory.Companion.LIZ(iMSdkContext).g3(((CSBBoxManager) aLambdaS872S0100000_41.l0).a);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        boolean zLockPeriod;
        AutoRegisterTask autoRegisterTask = (AutoRegisterTask) ((WTOTaskProxy) aLambdaS872S0100000_41.l0).LIZ.getClass().getAnnotation(AutoRegisterTask.class);
        if (autoRegisterTask != null) {
            zLockPeriod = autoRegisterTask.lockPeriod();
        } else {
            zLockPeriod = true;
        }
        return Boolean.valueOf(zLockPeriod);
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        return ((DbSchemaChecker) aLambdaS872S0100000_41.l0).getExecutorFactory().b3((DbSchemaChecker) aLambdaS872S0100000_41.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        ((SplitDBMigrateManager) aLambdaS872S0100000_41.l0).getIMPerfMonitor().D3("rollback_with_error_count", "0", true, true, "", true, new LinkedHashMap());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        return Boolean.valueOf(((LabelManager) aLambdaS872S0100000_41.l0).getIMConversationSettingDaoDelegate().hasLocalMuteConversations());
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        ICmdToPathMapService iCmdToPathMapServiceLIZ = ((IMSdkContext) aLambdaS872S0100000_41.l0).LIZ.LIZ();
        if (iCmdToPathMapServiceLIZ == null) {
            return new CmdToPathServiceDouyinImpl();
        }
        return iCmdToPathMapServiceLIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        IIMSdkDBHelper iMDBHelperProxyClass;
        IUtilsProxyImplClassService iUtilsProxyImplClassServiceLIZLLL = ((IMSdkContext) aLambdaS872S0100000_41.l0).LIZ.LIZLLL();
        if (iUtilsProxyImplClassServiceLIZLLL == null || (iMDBHelperProxyClass = iUtilsProxyImplClassServiceLIZLLL.getIMDBHelperProxyClass((IMSdkContext) aLambdaS872S0100000_41.l0)) == null) {
            return new IMDBHelper((IMSdkContext) aLambdaS872S0100000_41.l0);
        }
        return iMDBHelperProxyClass;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        String strName;
        AutoRegisterTask autoRegisterTask = (AutoRegisterTask) ((WTOTaskProxy) aLambdaS872S0100000_41.l0).LIZ.getClass().getAnnotation(AutoRegisterTask.class);
        if (autoRegisterTask == null || (strName = autoRegisterTask.name()) == null) {
            return "";
        }
        return strName;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        WTOThreadType wTOThreadTypeThreadType;
        AutoRegisterTask autoRegisterTask = (AutoRegisterTask) ((WTOTaskProxy) aLambdaS872S0100000_41.l0).LIZ.getClass().getAnnotation(AutoRegisterTask.class);
        if (autoRegisterTask == null || (wTOThreadTypeThreadType = autoRegisterTask.threadType()) == null) {
            return WTOThreadType.PeriodThread;
        }
        return wTOThreadTypeThreadType;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        ((ConversationSyncModel) aLambdaS872S0100000_41.l0).getBoxPreloadHelper().g3();
        ((ConversationSyncModel) aLambdaS872S0100000_41.l0).logi("call boot finish task in preSyncConversionList");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        return ((RollbackMsgManager) aLambdaS872S0100000_41.l0).getIMConversationDaoDelegate().s2(((RollbackMsgManager) aLambdaS872S0100000_41.l0).imSdkContext.getOptions().rollBackMsgConfig.LIZIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        final FtsSplitExpHelper ftsSplitExpHelper = (FtsSplitExpHelper) aLambdaS872S0100000_41.l0;
        ftsSplitExpHelper.executeDB(new DbTaskParams("rebuildConversationIndex", DbType.CONV, DbAction.READ, DbExePriority.LOW, new ITaskRunnable() { // from class: com.bytedance.im.core.search.split.FtsSplitExpHelper$rebuildConversationIndex$1$1
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                ftsSplitExpHelper.k3().buildIndex();
                return Unit.INSTANCE;
            }
        }));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        return Long.valueOf(((GetRecentStrangerHandlerMultiInstanceExt) aLambdaS872S0100000_41.l0).getIMConversationDaoDelegate().mayTrimStranger());
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        try {
            ((DeleteConversationUtil) aLambdaS872S0100000_41.l0).o3();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.i.co.ut.DeleteConversationUtil$handleRollback$taskRunnable$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            ((DeleteConversationUtil) aLambdaS872S0100000_41.l0).loge("handleRollback", th);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        final Looper looperI3 = ((BaseAggregation) aLambdaS872S0100000_41.l0).getExecutorFactory().i3();
        if (looperI3 == null) {
            return null;
        }
        final BaseAggregation baseAggregation = (BaseAggregation) aLambdaS872S0100000_41.l0;
        TransmitHandler transmitHandler = new TransmitHandler(looperI3) { // from class: com.bytedance.im.core.utils.aggregation.BaseAggregation$handler$2$1
            @Override // android.os.Handler
            public final void handleMessage(Message msg) {
                try {
                    StackCarrier.replay(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    BaseAggregation baseAggregation2 = baseAggregation;
                    baseAggregation2.getClass();
                    AggregationTrigger[] aggregationTriggerArrValues = AggregationTrigger.values();
                    int i = msg.what;
                    if (i <= aggregationTriggerArrValues.length) {
                        baseAggregation2.g3(aggregationTriggerArrValues[i]);
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "BaseAggregation$handler$2_invoke");
        return (BaseAggregation$handler$2$1) transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        ArrayList arrayList = new ArrayList();
        C20334014ad c20334014adLJL = ((C14ZR) C0HKM.LIZ(C14ZR.class)).LJL();
        Intrinsics.checkNotNullExpressionValue(c20334014adLJL, "getService(IHistoryMgr::…istoryHandlerWithMethod()");
        arrayList.add(c20334014adLJL);
        arrayList.add(new DataMsgHandlerV4(((ProtocolProcessorV4) aLambdaS872S0100000_41.l0).LIZ));
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$132(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        LuckyDogPendantManager luckyDogPendantManager = LuckyDogPendantManager.p;
        ArrayList arrayList = (ArrayList) aLambdaS872S0100000_41.l0;
        luckyDogPendantManager.getClass();
        LuckyDogPendantManager.d = null;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((View) it.next()).setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$133(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        NormalTimerTaskExecutor$addPendantView$2 normalTimerTaskExecutor$addPendantView$2 = (NormalTimerTaskExecutor$addPendantView$2) aLambdaS872S0100000_41.l0;
        AbstractC20490614zt abstractC20490614zt = normalTimerTaskExecutor$addPendantView$2.LIZ.LIZLLL.get(normalTimerTaskExecutor$addPendantView$2.LIZIZ);
        if (abstractC20490614zt != null) {
            abstractC20490614zt.setVisibility(8);
        }
        NormalTimerTaskExecutor$addPendantView$2 normalTimerTaskExecutor$addPendantView$22 = (NormalTimerTaskExecutor$addPendantView$2) aLambdaS872S0100000_41.l0;
        normalTimerTaskExecutor$addPendantView$22.LIZ.LIZLLL.remove(normalTimerTaskExecutor$addPendantView$22.LIZIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$160(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        IConversationListModel conversationListModel = ((IMProxyClientImpl) aLambdaS872S0100000_41.l0).LIZ.getIIMSdkModelService().getConversationListModel();
        Intrinsics.checkNotNullExpressionValue(conversationListModel, "getConversationListModel(...)");
        return new IMProxyConversationListModelImpl(conversationListModel, ((IMProxyClientImpl) aLambdaS872S0100000_41.l0).LIZ.getIIMManagerService().getConversionListModelHelper(), new ALambdaS872S0100000_41((IMProxyClientImpl) aLambdaS872S0100000_41.l0, 159));
    }

    public static /* bridge */ /* synthetic */ Object invoke$175(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        Long l;
        ILiveOuterService iLiveOuterService = (ILiveOuterService) ((IMLiveStatusRepository) aLambdaS872S0100000_41.l0).d.getValue();
        long jLongValue = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
        if (iLiveOuterService != null && (l = (Long) iLiveOuterService.getLiveSettingValue("live_im_list_room_cache_expire_time", Long.valueOf(Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL))) != null) {
            jLongValue = l.longValue();
        }
        return Long.valueOf(jLongValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$176(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        boolean zBooleanValue;
        Boolean bool;
        ILiveOuterService iLiveOuterService = (ILiveOuterService) ((IMLiveStatusViewModel) aLambdaS872S0100000_41.l0).d.getValue();
        if (iLiveOuterService != null && (bool = (Boolean) iLiveOuterService.getLiveSettingValue("enable_im_list_fetch_room_info", Boolean.FALSE)) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        return Boolean.valueOf(zBooleanValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$177(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        Integer num;
        ILiveOuterService iLiveOuterService = (ILiveOuterService) ((IMLiveStatusViewModel) aLambdaS872S0100000_41.l0).d.getValue();
        int iIntValue = -1;
        if (iLiveOuterService != null && (num = (Integer) iLiveOuterService.getLiveSettingValue("enable_im_list_fetch_room_consume_level", -1)) != null) {
            iIntValue = num.intValue();
        }
        return Integer.valueOf(iIntValue);
    }

    public static /* bridge */ /* synthetic */ Object invoke$183(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        View view = ((StrangerGarbageFragmentV2) aLambdaS872S0100000_41.l0).k;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ldv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        StrangerGarbageFragmentV2 strangerGarbageFragmentV2 = (StrangerGarbageFragmentV2) aLambdaS872S0100000_41.l0;
        return new C20517515Ac((ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, strangerGarbageFragmentV2.f10769m, strangerGarbageFragmentV2, strangerGarbageFragmentV2.l);
    }

    public static /* bridge */ /* synthetic */ Object invoke$184(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        View view = ((StrangerListTabModeFragment) aLambdaS872S0100000_41.l0).v;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ldv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        StrangerListTabModeFragment strangerListTabModeFragment = (StrangerListTabModeFragment) aLambdaS872S0100000_41.l0;
        return new C20517515Ac((ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, strangerListTabModeFragment.h, strangerListTabModeFragment, strangerListTabModeFragment.q);
    }

    public static /* bridge */ /* synthetic */ Object invoke$193(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        ((HybridMultiMonitorInit$initJsonOptConfig$1) aLambdaS872S0100000_41.l0).getClass();
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("hybrid_setting_opt_repo", 1);
        HybridMultiMonitorInit$initJsonOptConfig$1 hybridMultiMonitorInit$initJsonOptConfig$1 = (HybridMultiMonitorInit$initJsonOptConfig$1) aLambdaS872S0100000_41.l0;
        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.clear();
        hybridMultiMonitorInit$initJsonOptConfig$1.getClass();
        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeLong(Constants.EXTRA_KEY_APP_VERSION, AppContextManager.INSTANCE.getUpdateVersionCode());
        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeInt("phone_version", ((Number) hybridMultiMonitorInit$initJsonOptConfig$1.LIZ.getValue()).intValue());
        return kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
    }

    public static /* bridge */ /* synthetic */ Object invoke$197(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        long jLongValue;
        Long lLIZ;
        Keva keva = C205094156z.LIZ;
        C965960b8R notice = ((GeneralNoticeCaptionResponse) aLambdaS872S0100000_41.l0).getNotice();
        if (notice != null && (lLIZ = notice.LIZ()) != null) {
            jLongValue = lLIZ.longValue();
        } else {
            jLongValue = 0;
        }
        C205094156z.LIZ.storeLong("key_sidebar_notice_last_caption_nid", jLongValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$215(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        boolean z;
        if (!((EditPageSlideEffectUIConfig) aLambdaS872S0100000_41.l0).LIZJ.invoke().booleanValue() && !((EditPageSlideEffectUIConfig) aLambdaS872S0100000_41.l0).LJ.invoke().booleanValue()) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$218(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        boolean z;
        if (EditGenericEffectPanelEnable.LIZ() && !((EditPageSlideEffectUIConfig) aLambdaS872S0100000_41.l0).LIZJ.invoke().booleanValue() && !((EditPageSlideEffectUIConfig) aLambdaS872S0100000_41.l0).LJ.invoke().booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$223(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        Integer numValueOf;
        JSONObject jSONObject = ((BlockStrategyModel) aLambdaS872S0100000_41.l0).issueConfig;
        boolean z = false;
        if (jSONObject != null && (numValueOf = Integer.valueOf(jSONObject.optInt("sceneStrategy", 0))) != null && numValueOf.intValue() == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$224(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        JSONObject jSONObject = ((BlockStrategyModel) aLambdaS872S0100000_41.l0).issueConfig;
        boolean z = true;
        if (jSONObject == null || Integer.valueOf(jSONObject.optInt("sceneStrategy", 0)).intValue() != 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$226(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        String strOptString;
        JSONObject jSONObject = ((BlockStrategyModel) aLambdaS872S0100000_41.l0).issueConfig;
        String str = "";
        if (jSONObject != null && (strOptString = jSONObject.optString("detailDesc", "")) != null) {
            str = strOptString;
        }
        BlockStrategyModel blockStrategyModel = (BlockStrategyModel) aLambdaS872S0100000_41.l0;
        if (StringsKt__StringsKt.isBlank(str)) {
            StopLossEventReport stopLossEventReport = StopLossEventReport.INSTANCE;
            BdpAppContext context = blockStrategyModel.getContext();
            StopLossEventReport.ReportParams reportParams = blockStrategyModel.reportParams;
            reportParams.setErrorReason("content error");
            stopLossEventReport.reportBlockError(context, reportParams);
        }
        return str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$228(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        String strOptString;
        JSONObject jSONObject = ((BlockStrategyModel) aLambdaS872S0100000_41.l0).issueConfig;
        if (jSONObject == null || (strOptString = jSONObject.optString("issueID")) == null) {
            strOptString = "";
        }
        BlockStrategyModel blockStrategyModel = (BlockStrategyModel) aLambdaS872S0100000_41.l0;
        if (StringsKt__StringsKt.isBlank(strOptString)) {
            StopLossEventReport stopLossEventReport = StopLossEventReport.INSTANCE;
            BdpAppContext context = blockStrategyModel.getContext();
            StopLossEventReport.ReportParams reportParams = blockStrategyModel.reportParams;
            reportParams.setErrorReason("issueID error");
            stopLossEventReport.reportBlockError(context, reportParams);
        }
        return strOptString;
    }

    public static /* bridge */ /* synthetic */ Object invoke$231(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        String strOptString;
        JSONObject jSONObject = ((BlockStrategyModel) aLambdaS872S0100000_41.l0).issueConfig;
        String str = "";
        if (jSONObject != null && (strOptString = jSONObject.optString(MiPushMessage.KEY_TITLE, "")) != null) {
            str = strOptString;
        }
        BlockStrategyModel blockStrategyModel = (BlockStrategyModel) aLambdaS872S0100000_41.l0;
        if (StringsKt__StringsKt.isBlank(str)) {
            StopLossEventReport stopLossEventReport = StopLossEventReport.INSTANCE;
            BdpAppContext context = blockStrategyModel.getContext();
            StopLossEventReport.ReportParams reportParams = blockStrategyModel.reportParams;
            reportParams.setErrorReason("content error");
            stopLossEventReport.reportBlockError(context, reportParams);
        }
        return str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$237(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        LineUpNewStrategyModel lineUpNewStrategyModel = (LineUpNewStrategyModel) aLambdaS872S0100000_41.l0;
        String issueId = lineUpNewStrategyModel.getIssueId();
        String deviceId = BdpAppInfoUtil.getInstance().getDeviceId(((LineUpNewStrategyModel) aLambdaS872S0100000_41.l0).mpId);
        Intrinsics.checkNotNullExpressionValue(deviceId, "getInstance().getDeviceId(mpId)");
        return Integer.valueOf(lineUpNewStrategyModel.computeBucket(issueId, deviceId));
    }

    public static /* bridge */ /* synthetic */ Object invoke$238(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        String strOptString = ((LineUpNewStrategyModel) aLambdaS872S0100000_41.l0).issueConfig.optString("issueID");
        if (strOptString == null) {
            strOptString = "";
        }
        LineUpNewStrategyModel lineUpNewStrategyModel = (LineUpNewStrategyModel) aLambdaS872S0100000_41.l0;
        lineUpNewStrategyModel.reportParams.setIssueId(strOptString);
        if (StringsKt__StringsKt.isBlank(strOptString)) {
            StopLossEventReport stopLossEventReport = StopLossEventReport.INSTANCE;
            BdpAppContext bdpAppContext = lineUpNewStrategyModel.context;
            StopLossEventReport.ReportParams reportParams = lineUpNewStrategyModel.reportParams;
            reportParams.setErrorReason("issueID error");
            stopLossEventReport.reportLineUpError(bdpAppContext, reportParams);
        }
        return strOptString;
    }

    public static /* bridge */ /* synthetic */ Object invoke$248(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        Integer numValueOf = Integer.valueOf(((LineUpNewStrategyModel) aLambdaS872S0100000_41.l0).issueConfig.optInt("up"));
        LineUpNewStrategyModel lineUpNewStrategyModel = (LineUpNewStrategyModel) aLambdaS872S0100000_41.l0;
        if (numValueOf.intValue() < lineUpNewStrategyModel.getLineUpTimeDown()) {
            StopLossEventReport stopLossEventReport = StopLossEventReport.INSTANCE;
            BdpAppContext bdpAppContext = lineUpNewStrategyModel.context;
            StopLossEventReport.ReportParams reportParams = lineUpNewStrategyModel.reportParams;
            reportParams.setErrorReason("time info error");
            stopLossEventReport.reportLineUpError(bdpAppContext, reportParams);
        }
        return numValueOf;
    }

    public static /* bridge */ /* synthetic */ Object invoke$249(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        String strOptString = ((LineUpNewStrategyModel) aLambdaS872S0100000_41.l0).issueConfig.optString("tips");
        if (strOptString == null) {
            strOptString = "";
        }
        LineUpNewStrategyModel lineUpNewStrategyModel = (LineUpNewStrategyModel) aLambdaS872S0100000_41.l0;
        if (StringsKt__StringsKt.isBlank(strOptString)) {
            StopLossEventReport stopLossEventReport = StopLossEventReport.INSTANCE;
            BdpAppContext bdpAppContext = lineUpNewStrategyModel.context;
            StopLossEventReport.ReportParams reportParams = lineUpNewStrategyModel.reportParams;
            reportParams.setErrorReason("content error");
            stopLossEventReport.reportLineUpError(bdpAppContext, reportParams);
        }
        return strOptString;
    }

    public static /* bridge */ /* synthetic */ Object invoke$251(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        String strOptString = ((LineUpNewStrategyModel) aLambdaS872S0100000_41.l0).issueConfig.optString("strategyID");
        if (strOptString == null) {
            strOptString = "";
        }
        LineUpNewStrategyModel lineUpNewStrategyModel = (LineUpNewStrategyModel) aLambdaS872S0100000_41.l0;
        lineUpNewStrategyModel.reportParams.setStrategyId(strOptString);
        if (StringsKt__StringsKt.isBlank(strOptString)) {
            StopLossEventReport stopLossEventReport = StopLossEventReport.INSTANCE;
            BdpAppContext bdpAppContext = lineUpNewStrategyModel.context;
            StopLossEventReport.ReportParams reportParams = lineUpNewStrategyModel.reportParams;
            reportParams.setErrorReason("strategyID error");
            stopLossEventReport.reportLineUpError(bdpAppContext, reportParams);
        }
        return strOptString;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        IIMConversationUnreadCountDao iMConversationUnreadCountDaoProxyClass;
        IDaoProxyImplClassService iDaoProxyImplClassServiceI3 = ((SingleDaoProvider) aLambdaS872S0100000_41.l0).i3();
        if (iDaoProxyImplClassServiceI3 == null || (iMConversationUnreadCountDaoProxyClass = iDaoProxyImplClassServiceI3.getIMConversationUnreadCountDaoProxyClass(((SingleDaoProvider) aLambdaS872S0100000_41.l0).imSdkContext)) == null) {
            return (IIMConversationUnreadCountDao) ((SingleDaoProvider) aLambdaS872S0100000_41.l0).getInstance(com.bytedance.im.core.internal.db.IMConversationUnreadCountDao.class);
        }
        return iMConversationUnreadCountDaoProxyClass;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        IIMAttachmentDao iMAttachmentDaoProxyClass;
        IDaoProxyImplClassService iDaoProxyImplClassServiceI3 = ((SingleDaoProvider) aLambdaS872S0100000_41.l0).i3();
        if (iDaoProxyImplClassServiceI3 == null || (iMAttachmentDaoProxyClass = iDaoProxyImplClassServiceI3.getIMAttachmentDaoProxyClass(((SingleDaoProvider) aLambdaS872S0100000_41.l0).imSdkContext)) == null) {
            return (IIMAttachmentDao) ((SingleDaoProvider) aLambdaS872S0100000_41.l0).getInstance(com.bytedance.im.core.internal.db.IMAttachmentDao.class);
        }
        return iMAttachmentDaoProxyClass;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        IIMConversationCoreDao iMConversationCoreDaoProxyClass;
        IDaoProxyImplClassService iDaoProxyImplClassServiceI3 = ((SingleDaoProvider) aLambdaS872S0100000_41.l0).i3();
        if (iDaoProxyImplClassServiceI3 == null || (iMConversationCoreDaoProxyClass = iDaoProxyImplClassServiceI3.getIMConversationCoreDaoProxyClass(((SingleDaoProvider) aLambdaS872S0100000_41.l0).imSdkContext)) == null) {
            return (IIMConversationCoreDao) ((SingleDaoProvider) aLambdaS872S0100000_41.l0).getInstance(IMConversationCoreDao.class);
        }
        return iMConversationCoreDaoProxyClass;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        IIMConversationDao iMConversationDaoProxyClass;
        IDaoProxyImplClassService iDaoProxyImplClassServiceI3 = ((SingleDaoProvider) aLambdaS872S0100000_41.l0).i3();
        if (iDaoProxyImplClassServiceI3 == null || (iMConversationDaoProxyClass = iDaoProxyImplClassServiceI3.getIMConversationDaoProxyClass(((SingleDaoProvider) aLambdaS872S0100000_41.l0).imSdkContext)) == null) {
            return (IIMConversationDao) ((SingleDaoProvider) aLambdaS872S0100000_41.l0).getInstance(com.bytedance.im.core.internal.db.IMConversationDao.class);
        }
        return iMConversationDaoProxyClass;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        IIMConversationKvDao iMConversationKvDaoProxyClass;
        IDaoProxyImplClassService iDaoProxyImplClassServiceI3 = ((SingleDaoProvider) aLambdaS872S0100000_41.l0).i3();
        if (iDaoProxyImplClassServiceI3 == null || (iMConversationKvDaoProxyClass = iDaoProxyImplClassServiceI3.getIMConversationKvDaoProxyClass(((SingleDaoProvider) aLambdaS872S0100000_41.l0).imSdkContext)) == null) {
            return (IIMConversationKvDao) ((SingleDaoProvider) aLambdaS872S0100000_41.l0).getInstance(IMConversationKvDao.class);
        }
        return iMConversationKvDaoProxyClass;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        IIMConversationMemberDao iMConversationMemberDaoProxyClass;
        IDaoProxyImplClassService iDaoProxyImplClassServiceI3 = ((SingleDaoProvider) aLambdaS872S0100000_41.l0).i3();
        if (iDaoProxyImplClassServiceI3 == null || (iMConversationMemberDaoProxyClass = iDaoProxyImplClassServiceI3.getIMConversationMemberDaoProxyClass(((SingleDaoProvider) aLambdaS872S0100000_41.l0).imSdkContext)) == null) {
            return (IIMConversationMemberDao) ((SingleDaoProvider) aLambdaS872S0100000_41.l0).getInstance(com.bytedance.im.core.internal.db.IMConversationMemberDao.class);
        }
        return iMConversationMemberDaoProxyClass;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        IIMConversationMemberReadDao iMConversationMemberReadDaoProxyClass;
        IDaoProxyImplClassService iDaoProxyImplClassServiceI3 = ((SingleDaoProvider) aLambdaS872S0100000_41.l0).i3();
        if (iDaoProxyImplClassServiceI3 == null || (iMConversationMemberReadDaoProxyClass = iDaoProxyImplClassServiceI3.getIMConversationMemberReadDaoProxyClass(((SingleDaoProvider) aLambdaS872S0100000_41.l0).imSdkContext)) == null) {
            return (IIMConversationMemberReadDao) ((SingleDaoProvider) aLambdaS872S0100000_41.l0).getInstance(com.bytedance.im.core.internal.db.IMConversationMemberReadDao.class);
        }
        return iMConversationMemberReadDaoProxyClass;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        IIMConversationSettingDao iMConversationSettingDaoProxyClass;
        IDaoProxyImplClassService iDaoProxyImplClassServiceI3 = ((SingleDaoProvider) aLambdaS872S0100000_41.l0).i3();
        if (iDaoProxyImplClassServiceI3 == null || (iMConversationSettingDaoProxyClass = iDaoProxyImplClassServiceI3.getIMConversationSettingDaoProxyClass(((SingleDaoProvider) aLambdaS872S0100000_41.l0).imSdkContext)) == null) {
            return (IIMConversationSettingDao) ((SingleDaoProvider) aLambdaS872S0100000_41.l0).getInstance(IMConversationSettingDao.class);
        }
        return iMConversationSettingDaoProxyClass;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        IIMConversationSubInfoDao iMConversationSubInfoDaoProxyClass;
        IDaoProxyImplClassService iDaoProxyImplClassServiceI3 = ((SingleDaoProvider) aLambdaS872S0100000_41.l0).i3();
        if (iDaoProxyImplClassServiceI3 == null || (iMConversationSubInfoDaoProxyClass = iDaoProxyImplClassServiceI3.getIMConversationSubInfoDaoProxyClass(((SingleDaoProvider) aLambdaS872S0100000_41.l0).imSdkContext)) == null) {
            return (IIMConversationSubInfoDao) ((SingleDaoProvider) aLambdaS872S0100000_41.l0).getInstance(com.bytedance.im.core.internal.db.IMConversationSubInfoDao.class);
        }
        return iMConversationSubInfoDaoProxyClass;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        C20449014tB c20449014tBLIZ;
        IDaoProxyImplClassService iDaoProxyImplClassServiceI3 = ((SingleDaoProvider) aLambdaS872S0100000_41.l0).i3();
        if (iDaoProxyImplClassServiceI3 == null || (c20449014tBLIZ = iDaoProxyImplClassServiceI3.LIZ(((SingleDaoProvider) aLambdaS872S0100000_41.l0).imSdkContext)) == null) {
            return (InterfaceC20443614sJ) ((SingleDaoProvider) aLambdaS872S0100000_41.l0).getInstance(IMCopyShareMergeListDao.class);
        }
        return c20449014tBLIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        IIMMentionDao iMMentionDaoProxyClass;
        IDaoProxyImplClassService iDaoProxyImplClassServiceI3 = ((SingleDaoProvider) aLambdaS872S0100000_41.l0).i3();
        if (iDaoProxyImplClassServiceI3 == null || (iMMentionDaoProxyClass = iDaoProxyImplClassServiceI3.getIMMentionDaoProxyClass(((SingleDaoProvider) aLambdaS872S0100000_41.l0).imSdkContext)) == null) {
            return (IIMMentionDao) ((SingleDaoProvider) aLambdaS872S0100000_41.l0).getInstance(IMMentionDao.class);
        }
        return iMMentionDaoProxyClass;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        IIMMsgKvDao iMMsgKvDaoProxyClass;
        IDaoProxyImplClassService iDaoProxyImplClassServiceI3 = ((SingleDaoProvider) aLambdaS872S0100000_41.l0).i3();
        if (iDaoProxyImplClassServiceI3 == null || (iMMsgKvDaoProxyClass = iDaoProxyImplClassServiceI3.getIMMsgKvDaoProxyClass(((SingleDaoProvider) aLambdaS872S0100000_41.l0).imSdkContext)) == null) {
            return (IIMMsgKvDao) ((SingleDaoProvider) aLambdaS872S0100000_41.l0).getInstance(com.bytedance.im.core.internal.db.IMMsgKvDao.class);
        }
        return iMMsgKvDaoProxyClass;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        IIMMsgPropertyDao iMMsgPropertyDaoProxyClass;
        IDaoProxyImplClassService iDaoProxyImplClassServiceI3 = ((SingleDaoProvider) aLambdaS872S0100000_41.l0).i3();
        if (iDaoProxyImplClassServiceI3 == null || (iMMsgPropertyDaoProxyClass = iDaoProxyImplClassServiceI3.getIMMsgPropertyDaoProxyClass(((SingleDaoProvider) aLambdaS872S0100000_41.l0).imSdkContext)) == null) {
            return (IIMMsgPropertyDao) ((SingleDaoProvider) aLambdaS872S0100000_41.l0).getInstance(com.bytedance.im.core.internal.db.IMMsgPropertyDao.class);
        }
        return iMMsgPropertyDaoProxyClass;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        IIMShareMergeListDao iMShareMergeListDaoProxyClass;
        IDaoProxyImplClassService iDaoProxyImplClassServiceI3 = ((SingleDaoProvider) aLambdaS872S0100000_41.l0).i3();
        if (iDaoProxyImplClassServiceI3 == null || (iMShareMergeListDaoProxyClass = iDaoProxyImplClassServiceI3.getIMShareMergeListDaoProxyClass(((SingleDaoProvider) aLambdaS872S0100000_41.l0).imSdkContext)) == null) {
            return (IIMShareMergeListDao) ((SingleDaoProvider) aLambdaS872S0100000_41.l0).getInstance(com.bytedance.im.core.internal.db.IMShareMergeListDao.class);
        }
        return iMShareMergeListDaoProxyClass;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        IIMMsgDao iMMsgDaoProxyClass;
        IDaoProxyImplClassService iDaoProxyImplClassServiceI3 = ((SingleDaoProvider) aLambdaS872S0100000_41.l0).i3();
        if (iDaoProxyImplClassServiceI3 == null || (iMMsgDaoProxyClass = iDaoProxyImplClassServiceI3.getIMMsgDaoProxyClass(((SingleDaoProvider) aLambdaS872S0100000_41.l0).imSdkContext)) == null) {
            return (IIMMsgDao) ((SingleDaoProvider) aLambdaS872S0100000_41.l0).getInstance(com.bytedance.im.core.internal.db.IMMsgDao.class);
        }
        return iMMsgDaoProxyClass;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        IMDBManager iMDBManager = (IMDBManager) aLambdaS872S0100000_41.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SplitDBMigrate execute delay migrate task ");
        sb.append(((IMDBManager) aLambdaS872S0100000_41.l0).b);
        iMDBManager.logi(StringBuilderCache.release(sb));
        final IMDBManager iMDBManager2 = (IMDBManager) aLambdaS872S0100000_41.l0;
        iMDBManager2.executeDelay("IMDBManager_needUseSplitDb", new ITaskRunnable() { // from class: com.bytedance.im.core.internal.db.splitdb.IMDBManager$needUseSplitDb$1$1$1
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:47:0x01bf  */
            /* JADX WARN: Removed duplicated region for block: B:48:0x01c3  */
            /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.String] */
            /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.String] */
            /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.Object] */
            /* JADX WARN: Type inference failed for: r6v0, types: [com.bytedance.im.core.internal.utils.CommonUtil, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r6v1, types: [com.bytedance.im.core.client.mi.AbstractMultiInstanceObject] */
            /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.Object] */
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object LJLJLLL() {
                /*
                    Method dump skipped, instructions count: 463
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.db.splitdb.IMDBManager$needUseSplitDb$1$1$1.LJLJLLL():java.lang.Object");
            }
        }, null, 30000L);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        ((SplitDBMigrateManager) aLambdaS872S0100000_41.l0).x3("split_db_rollback");
        SplitDBMigrateManager splitDBMigrateManager = (SplitDBMigrateManager) aLambdaS872S0100000_41.l0;
        splitDBMigrateManager.getSPUtils().Q4(false);
        splitDBMigrateManager.getIMPerfMonitor().W3("rollbackEnd");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        Looper looperI3 = ((DbExecutorMonitor) aLambdaS872S0100000_41.l0).imSdkContext.LJFF().i3();
        if (looperI3 == null) {
            return null;
        }
        TransmitHandler transmitHandler = new TransmitHandler(looperI3, (DbExecutorMonitor) aLambdaS872S0100000_41.l0);
        QmiHandler.setName2(transmitHandler, "DbExecutorMonitor$handler$2_invoke");
        return transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        final Looper looperI3 = ((ConvReadInfoHelper) aLambdaS872S0100000_41.l0).getExecutorFactory().i3();
        if (looperI3 == null) {
            return null;
        }
        final ConvReadInfoHelper convReadInfoHelper = (ConvReadInfoHelper) aLambdaS872S0100000_41.l0;
        TransmitHandler transmitHandler = new TransmitHandler(looperI3) { // from class: com.bytedance.im.core.model.ConvReadInfoHelper$mHandler$2$1
            @Override // android.os.Handler
            public final void handleMessage(android.os.Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(android.os.Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                int i = msg.what;
                ConvReadInfoHelper.g.getClass();
                if (i == ConvReadInfoHelper.h) {
                    ConvReadInfoHelper convReadInfoHelper2 = convReadInfoHelper;
                    synchronized (convReadInfoHelper2.d) {
                        convReadInfoHelper2.updateNetReadInfo(convReadInfoHelper2.c, "conv_update");
                        ((ArrayList) convReadInfoHelper2.c).clear();
                    }
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "ConvReadInfoHelper$mHandler$2_invoke");
        return (ConvReadInfoHelper$mHandler$2$1) transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        final Looper looperI3 = ((SingleConReadInfoHelper) aLambdaS872S0100000_41.l0).getExecutorFactory().i3();
        if (looperI3 == null) {
            return null;
        }
        final SingleConReadInfoHelper singleConReadInfoHelper = (SingleConReadInfoHelper) aLambdaS872S0100000_41.l0;
        TransmitHandler transmitHandler = new TransmitHandler(looperI3) { // from class: com.bytedance.im.core.model.SingleConReadInfoHelper$mHandler$2$1
            @Override // android.os.Handler
            public final void handleMessage(android.os.Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(android.os.Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                int i = msg.what;
                SingleConReadInfoHelper singleConReadInfoHelper2 = singleConReadInfoHelper;
                if (i == singleConReadInfoHelper2.c) {
                    long index = 0;
                    for (Message message : singleConReadInfoHelper2.e) {
                        if (message.isSelf() && message.getIndex() > index) {
                            index = message.getIndex();
                        }
                    }
                    HashMap<Long, ParticipantIndexInfo> conReadInfo = singleConReadInfoHelper2.getConvReadInfoHelper().getConReadInfo(singleConReadInfoHelper2.a);
                    boolean z = true;
                    if (conReadInfo != null) {
                        Iterator<ParticipantIndexInfo> it = conReadInfo.values().iterator();
                        while (true) {
                            if (it.hasNext()) {
                                ParticipantIndexInfo next = it.next();
                                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                                if (next.getReadIndex() < index) {
                                    break;
                                }
                            } else {
                                z = false;
                                break;
                            }
                        }
                    }
                    SingleConReadInfoHelper singleConReadInfoHelper3 = singleConReadInfoHelper;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(" ConvReadInfoHelperSingleConReadInfoHelper cid = ");
                    sb.append(singleConReadInfoHelper.a);
                    sb.append(" shouldQueryMsg = ");
                    sb.append(z);
                    singleConReadInfoHelper3.logd(StringBuilderCache.release(sb));
                    if (z) {
                        singleConReadInfoHelper.g3();
                    }
                    QmiHandler.removeMessages2(this, singleConReadInfoHelper.c);
                    SingleConReadInfoHelper singleConReadInfoHelper4 = singleConReadInfoHelper;
                    sendEmptyMessageDelayed(singleConReadInfoHelper4.c, singleConReadInfoHelper4.d);
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "SingleConReadInfoHelper$mHandler$2_invoke");
        return (SingleConReadInfoHelper$mHandler$2$1) transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        final Looper looperI3 = ((FtsMsgUpdateHelper) aLambdaS872S0100000_41.l0).getExecutorFactory().i3();
        if (looperI3 == null) {
            return null;
        }
        final FtsMsgUpdateHelper ftsMsgUpdateHelper = (FtsMsgUpdateHelper) aLambdaS872S0100000_41.l0;
        TransmitHandler transmitHandler = new TransmitHandler(looperI3) { // from class: com.bytedance.im.core.search.split.FtsMsgUpdateHelper$handler$2$1
            @Override // android.os.Handler
            public final void handleMessage(Message msg) {
                try {
                    StackCarrier.replay(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    if (msg.what == 1) {
                        ftsMsgUpdateHelper.logi("fts trigger insert AUTO");
                        ftsMsgUpdateHelper.i3();
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "FtsMsgUpdateHelper$handler$2_invoke");
        return (FtsMsgUpdateHelper$handler$2$1) transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to(AggregationTrigger.CONV_KV_WRITE, new ConvKvWriteAggregationTaskProcessor(((AggregationManager) aLambdaS872S0100000_41.l0).imSdkContext)), TuplesKt.to(AggregationTrigger.GET_CONV_MEMBER_LIST, new GetConvMemberListAggregationTaskProcessor(((AggregationManager) aLambdaS872S0100000_41.l0).imSdkContext)), TuplesKt.to(AggregationTrigger.MANUAL_TRIGGER_GET_CONV_MEMBER_LIST, new GetConvMemberListManualTriggerAggregationProcessor(((AggregationManager) aLambdaS872S0100000_41.l0).imSdkContext)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        try {
            ((DBServiceImplV4) aLambdaS872S0100000_41.l0).LJLJJLL().clearAllTables();
            C20332614aP.LIZJ(Intrinsics.stringPlus(((DBServiceImplV4) aLambdaS872S0100000_41.l0).b, "try to clear all table data"));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sy.v4.presistence.DBServiceImplV4$deleteAllTableData$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            C20332614aP.LIZIZ(Intrinsics.stringPlus(((DBServiceImplV4) aLambdaS872S0100000_41.l0).b, Log.getStackTraceString(e)));
            C20329214Zr.LIZJ().ensureNotReachHere(e, "error when delete syncLogV3 and syncCursor all data ");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$130(kotlin.jvm.internal.ALambdaS872S0100000_41 r6) {
        /*
            java.lang.Object r0 = r6.l0
            com.bytedance.ug.sdk.luckydog.task.newTimer.TaskReShowCallback r0 = (com.bytedance.ug.sdk.luckydog.task.newTimer.TaskReShowCallback) r0
            java.lang.ref.WeakReference<android.widget.FrameLayout> r0 = r0.LIZIZ
            java.lang.Object r5 = r0.get()
            android.widget.FrameLayout r5 = (android.widget.FrameLayout) r5
            if (r5 == 0) goto L66
            java.lang.Object r1 = r6.l0
            com.bytedance.ug.sdk.luckydog.task.newTimer.TaskReShowCallback r1 = (com.bytedance.ug.sdk.luckydog.task.newTimer.TaskReShowCallback) r1
            java.lang.String r0 = r1.LIZ
            if (r0 == 0) goto L66
            java.lang.String r1 = r1.LJ
            java.lang.String r0 = "normal"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L3d
            com.bytedance.ug.sdk.luckydog.api.task.LuckyDogTaskManager r4 = com.bytedance.ug.sdk.luckydog.api.task.LuckyDogTaskManager.INSTANCE
            java.lang.Object r0 = r6.l0
            com.bytedance.ug.sdk.luckydog.task.newTimer.TaskReShowCallback r0 = (com.bytedance.ug.sdk.luckydog.task.newTimer.TaskReShowCallback) r0
            java.lang.String r3 = r0.LIZ
            android.widget.FrameLayout$LayoutParams r2 = r0.LIZJ
            int r1 = r0.LIZLLL
            r4.getClass()
            if (r3 == 0) goto L3a
            com.bytedance.ug.sdk.luckydog.api.task.ILuckyDogTaskConfig r0 = com.bytedance.ug.sdk.luckydog.api.manager.DependManager.getLuckyDogTaskImpl()
            if (r0 == 0) goto L3a
            r0.showTimerTaskPendant(r3, r5, r2, r1)
        L3a:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L3d:
            java.lang.Object r0 = r6.l0
            com.bytedance.ug.sdk.luckydog.task.newTimer.TaskReShowCallback r0 = (com.bytedance.ug.sdk.luckydog.task.newTimer.TaskReShowCallback) r0
            java.lang.String r1 = r0.LJ
            java.lang.String r0 = "robust"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L3a
            com.bytedance.ug.sdk.luckydog.api.task.LuckyDogTaskManager r4 = com.bytedance.ug.sdk.luckydog.api.task.LuckyDogTaskManager.INSTANCE
            java.lang.Object r0 = r6.l0
            com.bytedance.ug.sdk.luckydog.task.newTimer.TaskReShowCallback r0 = (com.bytedance.ug.sdk.luckydog.task.newTimer.TaskReShowCallback) r0
            java.lang.String r3 = r0.LIZ
            android.widget.FrameLayout$LayoutParams r2 = r0.LIZJ
            int r1 = r0.LIZLLL
            r4.getClass()
            if (r3 == 0) goto L3a
            com.bytedance.ug.sdk.luckydog.api.task.ILuckyDogTaskConfig r0 = com.bytedance.ug.sdk.luckydog.api.manager.DependManager.getLuckyDogTaskImpl()
            if (r0 == 0) goto L3a
            r0.showTimerTaskPendantRobust(r3, r5, r2, r1)
            goto L3a
        L66:
            java.lang.String r1 = "TaskReShowCallback"
            java.lang.String r0 = "TaskReShowCallback root is null"
            com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger.i(r1, r0)
            goto L3a
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS872S0100000_41.invoke$130(kotlin.jvm.internal.ALambdaS872S0100000_41):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$131(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        C1139700fef c1139700fefLJ = ((LuckyTimerReportWrapper) aLambdaS872S0100000_41.l0).q.LJ();
        if (c1139700fefLJ != null && c1139700fefLJ.LIZJ() == -1) {
            LuckyTimerReportWrapper luckyTimerReportWrapper = (LuckyTimerReportWrapper) aLambdaS872S0100000_41.l0;
            luckyTimerReportWrapper.getClass();
            TimeManager timeManagerInst = TimeManager.inst();
            Intrinsics.checkExpressionValueIsNotNull(timeManagerInst, "TimeManager.inst()");
            long currentTimeStamp = timeManagerInst.getCurrentTimeStamp();
            Intrinsics.checkExpressionValueIsNotNull(TimeZone.getDefault(), "TimeZone.getDefault()");
            return Long.valueOf(((currentTimeStamp - ((r1.getRawOffset() + currentTimeStamp) % luckyTimerReportWrapper.c.get())) + luckyTimerReportWrapper.c.get()) / 1000);
        }
        C1139700fef c1139700fefLJ2 = ((LuckyTimerReportWrapper) aLambdaS872S0100000_41.l0).q.LJ();
        if (c1139700fefLJ2 != null) {
            return Long.valueOf(c1139700fefLJ2.LIZJ());
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(JSONObjectProtectorUtils.getJSONObject(JSONObjectProtectorUtils.getJSONObject((JSONObject) aLambdaS872S0100000_41.l0, "raw"), "data"), "rare_gifts");
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(JSONObjectProtectorUtils.getJSONObject(JSONObjectProtectorUtils.getJSONObject(JSONArrayProtectorUtils.getJSONObject(jSONArray, i), "gift_item"), "gift"), "image");
            C13HZ c13hz = C13HZ.LIZ;
            Intrinsics.checkNotNull(jSONObject);
            c13hz.getClass();
            C13HZ.LIZ("~tplv-obj.png", jSONObject);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$166(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        ((AbstractFeedAdapter) aLambdaS872S0100000_41.l0).LJJLIIIJL().LIZIZ();
        int iLIZ = C1666050tLc.LIZ((AbstractFeedAdapter) aLambdaS872S0100000_41.l0, 2);
        ((AbstractFeedAdapter) aLambdaS872S0100000_41.l0).LJJLIIIJL().getClass();
        int[] iArrLIZ = ViewHolderSlidePreloadExp.LIZ().LIZ();
        if (iArrLIZ != null && ArraysKt___ArraysKt.indexOf(iArrLIZ, iLIZ) > 0) {
            return null;
        }
        List<LoadFactoryEnum> list = (List) ((Map) ViewHolderSlidePreloadExp.LIZIZ.getValue()).get(Integer.valueOf(iLIZ));
        if (list == null) {
            list = ViewHolderSlidePreloadExp.LIZJ;
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new C20347014cj(iLIZ, (LoadFactoryEnum) it.next()));
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$179(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        String str;
        IMLog.i("SubscriptionBoxSessionData", "long click for mute");
        boolean z = ((SubscriptionBoxSessionInteract) aLambdaS872S0100000_41.l0).f10759m;
        SubscriptionMessageRepo subscriptionMessageRepo = IMAccountDataManager.a;
        if (subscriptionMessageRepo != null) {
            boolean z2 = !z;
            if (z2) {
                str = "no_receive";
            } else {
                str = "receive_notice";
            }
            C1498005mx.LIZJ(str);
            IMAccountDataManager.LIZJ(subscriptionMessageRepo.LIZJ(z2).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS128S0100000_41((Function1) new ALambdaS47S0010000_41(z2, 0), 30), new AConsumerS128S0100000_41((Function1) AFLambdaS356S0000000_4.get$arr$(383), 30)));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$180(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        ((SubscriptionBoxSessionInteract) aLambdaS872S0100000_41.l0).getClass();
        C1498005mx.LIZJ("delete");
        if (IMAccountDataManager.a != null) {
            IMAccountDataManager.LIZJ(C205055155m.LIZ.deleteBox().subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS128S0100000_41((Function1) AFLambdaS365S0000000_12.get$arr$(418), 30), new AConsumerS128S0100000_41((Function1) AFLambdaS356S0000000_4.get$arr$(382), 30)));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$181(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        String str;
        IMLog.i("SubscriptionMessage", "long click for mute");
        boolean zLJJIJIIJIL = ((SubscriptionMessageSession) aLambdaS872S0100000_41.l0).LJJIJIIJIL();
        SubscriptionMessageRepo subscriptionMessageRepo = IMAccountDataManager.a;
        if (subscriptionMessageRepo != null) {
            boolean z = !zLJJIJIIJIL;
            if (z) {
                str = "no_receive";
            } else {
                str = "receive_notice";
            }
            C1498005mx.LIZJ(str);
            IMAccountDataManager.LIZJ(subscriptionMessageRepo.LIZJ(z).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS128S0100000_41((Function1) new ALambdaS47S0010000_41(z, 1), 35), new AConsumerS128S0100000_41((Function1) AFLambdaS356S0000000_4.get$arr$(386), 35)));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$182(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        ((SubscriptionMessageSession) aLambdaS872S0100000_41.l0).getClass();
        C1498005mx.LIZJ("delete");
        if (IMAccountDataManager.a != null) {
            IMAccountDataManager.LIZJ(C205055155m.LIZ.deleteBox().subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS128S0100000_41((Function1) AFLambdaS365S0000000_12.get$arr$(430), 35), new AConsumerS128S0100000_41((Function1) AFLambdaS356S0000000_4.get$arr$(385), 35)));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$192(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        ((HybridMultiMonitorInit$initJsonOptConfig$1) aLambdaS872S0100000_41.l0).getClass();
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("hybrid_setting_opt_repo", 1);
        ((HybridMultiMonitorInit$initJsonOptConfig$1) aLambdaS872S0100000_41.l0).getClass();
        if (kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getLong(Constants.EXTRA_KEY_APP_VERSION, 0L) == AppContextManager.INSTANCE.getUpdateVersionCode()) {
            ((HybridMultiMonitorInit$initJsonOptConfig$1) aLambdaS872S0100000_41.l0).getClass();
            if (kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getInt("phone_version", 0) == ((Number) ((HybridMultiMonitorInit$initJsonOptConfig$1) aLambdaS872S0100000_41.l0).LIZ.getValue()).intValue()) {
                return kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
            }
        }
        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.clear();
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$198(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        Pair pair;
        C20304614Qf c20304614Qf = ((CompressTask) aLambdaS872S0100000_41.l0).LIZIZ;
        int i = c20304614Qf.LIZIZ;
        if (i > 0 && c20304614Qf.LIZJ > 0) {
            pair = new Pair(Integer.valueOf(i), Integer.valueOf(((CompressTask) aLambdaS872S0100000_41.l0).LIZIZ.LIZJ));
        } else {
            int[] iArrLIZLLL = C540660L2f.LIZLLL(c20304614Qf.LIZ);
            pair = new Pair(Integer.valueOf(iArrLIZLLL[0]), Integer.valueOf(iArrLIZLLL[1]));
        }
        long j = 1024;
        return Long.valueOf(((((((Number) pair.getFirst()).longValue() * 1) * ((Number) pair.getSecond()).longValue()) * 4) / j) / j);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0069, code lost:
    
        if (kotlin.Unit.INSTANCE == null) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$220(kotlin.jvm.internal.ALambdaS872S0100000_41 r10) {
        /*
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.lang.Object r9 = r10.l0
            com.tt.miniapp.stoploss.block.BlockConfigModel r9 = (com.tt.miniapp.stoploss.block.BlockConfigModel) r9
            org.json.JSONObject r1 = r9.getBlockConfig()
            java.lang.String r8 = "issue error"
            if (r1 == 0) goto L6b
            java.lang.String r0 = "issueList"
            org.json.JSONArray r10 = r1.optJSONArray(r0)
            if (r10 == 0) goto L6b
            int r0 = r10.length()
            if (r0 != 0) goto L34
            boolean r0 = r9.getBlockSwitch()
            if (r0 == 0) goto L34
            com.tt.miniapp.stoploss.StopLossEventReport r2 = com.tt.miniapp.stoploss.StopLossEventReport.INSTANCE
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r9.getContext()
            com.tt.miniapp.stoploss.StopLossEventReport$ReportParams r0 = r9.reportParams
            r0.setErrorReason(r8)
            r2.reportBlockError(r1, r0)
        L33:
            return r7
        L34:
            int r6 = r10.length()
            r5 = 0
        L39:
            if (r5 >= r6) goto L67
            org.json.JSONObject r4 = r10.optJSONObject(r5)
            if (r4 == 0) goto L58
            com.tt.miniapp.stoploss.block.BlockStrategyModel r3 = new com.tt.miniapp.stoploss.block.BlockStrategyModel
            com.bytedance.bdp.appbase.context.BdpAppContext r2 = r9.getContext()
            java.lang.String r1 = r9.getMpId()
            java.lang.String r0 = r9.getPushSource()
            r3.<init>(r2, r1, r0, r4)
            r7.add(r3)
        L55:
            int r5 = r5 + 1
            goto L39
        L58:
            com.tt.miniapp.stoploss.StopLossEventReport r2 = com.tt.miniapp.stoploss.StopLossEventReport.INSTANCE
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r9.getContext()
            com.tt.miniapp.stoploss.StopLossEventReport$ReportParams r0 = r9.reportParams
            r0.setErrorReason(r8)
            r2.reportBlockError(r1, r0)
            goto L55
        L67:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != 0) goto L33
        L6b:
            com.tt.miniapp.stoploss.StopLossEventReport r2 = com.tt.miniapp.stoploss.StopLossEventReport.INSTANCE
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r9.getContext()
            com.tt.miniapp.stoploss.StopLossEventReport$ReportParams r0 = r9.reportParams
            r0.setErrorReason(r8)
            r2.reportBlockError(r1, r0)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS872S0100000_41.invoke$220(kotlin.jvm.internal.ALambdaS872S0100000_41):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x006d, code lost:
    
        if (kotlin.Unit.INSTANCE == null) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$230(kotlin.jvm.internal.ALambdaS872S0100000_41 r8) {
        /*
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.lang.Object r6 = r8.l0
            com.tt.miniapp.stoploss.block.BlockStrategyModel r6 = (com.tt.miniapp.stoploss.block.BlockStrategyModel) r6
            boolean r0 = r6.getBlockBySomeScene()
            if (r0 == 0) goto L31
            org.json.JSONObject r1 = r6.issueConfig
            java.lang.String r5 = "scene error"
            if (r1 == 0) goto L6f
            java.lang.String r0 = "sceneList"
            org.json.JSONArray r8 = r1.optJSONArray(r0)
            if (r8 == 0) goto L6f
            int r0 = r8.length()
            if (r0 != 0) goto L32
            com.tt.miniapp.stoploss.StopLossEventReport r2 = com.tt.miniapp.stoploss.StopLossEventReport.INSTANCE
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r6.getContext()
            com.tt.miniapp.stoploss.StopLossEventReport$ReportParams r0 = r6.reportParams
            r0.setErrorReason(r5)
            r2.reportBlockError(r1, r0)
        L31:
            return r4
        L32:
            int r7 = r8.length()
            r3 = 0
        L37:
            if (r3 >= r7) goto L6b
            org.json.JSONObject r1 = r8.optJSONObject(r3)
            if (r1 == 0) goto L5c
            com.tt.miniapp.stoploss.AbsStopLossStrategyModel$SceneModel$Companion r0 = com.tt.miniapp.stoploss.AbsStopLossStrategyModel.SceneModel.Companion
            com.tt.miniapp.stoploss.AbsStopLossStrategyModel$SceneModel r0 = r0.create(r1)
            if (r0 == 0) goto L4d
            r4.add(r0)
        L4a:
            int r3 = r3 + 1
            goto L37
        L4d:
            com.tt.miniapp.stoploss.StopLossEventReport r2 = com.tt.miniapp.stoploss.StopLossEventReport.INSTANCE
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r6.getContext()
            com.tt.miniapp.stoploss.StopLossEventReport$ReportParams r0 = r6.reportParams
            r0.setErrorReason(r5)
            r2.reportBlockError(r1, r0)
            goto L4a
        L5c:
            com.tt.miniapp.stoploss.StopLossEventReport r2 = com.tt.miniapp.stoploss.StopLossEventReport.INSTANCE
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r6.getContext()
            com.tt.miniapp.stoploss.StopLossEventReport$ReportParams r0 = r6.reportParams
            r0.setErrorReason(r5)
            r2.reportBlockError(r1, r0)
            goto L4a
        L6b:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != 0) goto L31
        L6f:
            com.tt.miniapp.stoploss.StopLossEventReport r2 = com.tt.miniapp.stoploss.StopLossEventReport.INSTANCE
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r6.getContext()
            com.tt.miniapp.stoploss.StopLossEventReport$ReportParams r0 = r6.reportParams
            r0.setErrorReason(r5)
            r2.reportBlockError(r1, r0)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS872S0100000_41.invoke$230(kotlin.jvm.internal.ALambdaS872S0100000_41):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$233(kotlin.jvm.internal.ALambdaS872S0100000_41 r10) {
        /*
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.lang.Object r9 = r10.l0
            com.tt.miniapp.stoploss.lineupnew.LineUpNewConfigModel r9 = (com.tt.miniapp.stoploss.lineupnew.LineUpNewConfigModel) r9
            org.json.JSONObject r1 = r9.getRandomConfigV2()
            java.lang.String r8 = "issue error"
            if (r1 == 0) goto L5c
            java.lang.String r0 = "issueList"
            org.json.JSONArray r10 = r1.optJSONArray(r0)
            if (r10 == 0) goto L5c
            int r0 = r10.length()
            if (r0 != 0) goto L2b
            com.tt.miniapp.stoploss.StopLossEventReport r2 = com.tt.miniapp.stoploss.StopLossEventReport.INSTANCE
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r9.context
            com.tt.miniapp.stoploss.StopLossEventReport$ReportParams r0 = r9.errReportParams
            r0.setErrorReason(r8)
            r2.reportLineUpError(r1, r0)
        L2b:
            int r6 = r10.length()
            r5 = 0
        L30:
            if (r5 >= r6) goto L58
            org.json.JSONObject r4 = r10.optJSONObject(r5)
            if (r4 == 0) goto L4b
            com.tt.miniapp.stoploss.lineupnew.LineUpNewStrategyModel r3 = new com.tt.miniapp.stoploss.lineupnew.LineUpNewStrategyModel
            com.bytedance.bdp.appbase.context.BdpAppContext r2 = r9.context
            java.lang.String r1 = r9.mpId
            java.lang.String r0 = r9.getPushSource()
            r3.<init>(r2, r1, r0, r4)
            r7.add(r3)
        L48:
            int r5 = r5 + 1
            goto L30
        L4b:
            com.tt.miniapp.stoploss.StopLossEventReport r2 = com.tt.miniapp.stoploss.StopLossEventReport.INSTANCE
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r9.context
            com.tt.miniapp.stoploss.StopLossEventReport$ReportParams r0 = r9.errReportParams
            r0.setErrorReason(r8)
            r2.reportLineUpError(r1, r0)
            goto L48
        L58:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != 0) goto L68
        L5c:
            com.tt.miniapp.stoploss.StopLossEventReport r2 = com.tt.miniapp.stoploss.StopLossEventReport.INSTANCE
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r9.context
            com.tt.miniapp.stoploss.StopLossEventReport$ReportParams r0 = r9.errReportParams
            r0.setErrorReason(r8)
            r2.reportLineUpError(r1, r0)
        L68:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS872S0100000_41.invoke$233(kotlin.jvm.internal.ALambdaS872S0100000_41):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$236(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject queue = ((LineUpNewConfigModel) aLambdaS872S0100000_41.l0).getQueue();
        if (queue != null && (jSONObjectOptJSONObject = queue.optJSONObject("randomConfigV2")) != null) {
            LineUpNewConfigModel lineUpNewConfigModel = (LineUpNewConfigModel) aLambdaS872S0100000_41.l0;
            if (jSONObjectOptJSONObject.length() == 0 && lineUpNewConfigModel.getEnableLineUp()) {
                StopLossEventReport stopLossEventReport = StopLossEventReport.INSTANCE;
                BdpAppContext bdpAppContext = lineUpNewConfigModel.context;
                StopLossEventReport.ReportParams reportParams = lineUpNewConfigModel.errReportParams;
                reportParams.setErrorReason("randomConfigV2 error");
                stopLossEventReport.reportLineUpError(bdpAppContext, reportParams);
            }
            return jSONObjectOptJSONObject;
        }
        LineUpNewConfigModel lineUpNewConfigModel2 = (LineUpNewConfigModel) aLambdaS872S0100000_41.l0;
        StopLossEventReport stopLossEventReport2 = StopLossEventReport.INSTANCE;
        BdpAppContext bdpAppContext2 = lineUpNewConfigModel2.context;
        StopLossEventReport.ReportParams reportParams2 = lineUpNewConfigModel2.errReportParams;
        reportParams2.setErrorReason("randomConfigV2 error");
        stopLossEventReport2.reportLineUpError(bdpAppContext2, reportParams2);
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0058, code lost:
    
        if (kotlin.Unit.INSTANCE == null) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$244(kotlin.jvm.internal.ALambdaS872S0100000_41 r8) {
        /*
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.lang.Object r7 = r8.l0
            com.tt.miniapp.stoploss.lineupnew.LineUpNewStrategyModel r7 = (com.tt.miniapp.stoploss.lineupnew.LineUpNewStrategyModel) r7
            boolean r0 = r7.getLineUpByPage()
            if (r0 == 0) goto L2d
            org.json.JSONObject r1 = r7.issueConfig
            java.lang.String r0 = "pageList"
            org.json.JSONArray r8 = r1.optJSONArray(r0)
            java.lang.String r6 = "page error"
            if (r8 == 0) goto L5a
            int r0 = r8.length()
            if (r0 != 0) goto L2e
            com.tt.miniapp.stoploss.StopLossEventReport r2 = com.tt.miniapp.stoploss.StopLossEventReport.INSTANCE
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r7.context
            com.tt.miniapp.stoploss.StopLossEventReport$ReportParams r0 = r7.reportParams
            r0.setErrorReason(r6)
            r2.reportLineUpError(r1, r0)
        L2d:
            return r5
        L2e:
            int r4 = r8.length()
            r3 = 0
        L33:
            if (r3 >= r4) goto L56
            java.lang.String r1 = r8.optString(r3)
            r5.add(r1)
            java.lang.String r0 = "invoke$lambda$6$lambda$3$lambda$2"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            boolean r0 = kotlin.text.StringsKt.isBlank(r1)
            if (r0 == 0) goto L53
            com.tt.miniapp.stoploss.StopLossEventReport r2 = com.tt.miniapp.stoploss.StopLossEventReport.INSTANCE
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r7.context
            com.tt.miniapp.stoploss.StopLossEventReport$ReportParams r0 = r7.reportParams
            r0.setErrorReason(r6)
            r2.reportLineUpError(r1, r0)
        L53:
            int r3 = r3 + 1
            goto L33
        L56:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != 0) goto L2d
        L5a:
            com.tt.miniapp.stoploss.StopLossEventReport r2 = com.tt.miniapp.stoploss.StopLossEventReport.INSTANCE
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r7.context
            com.tt.miniapp.stoploss.StopLossEventReport$ReportParams r0 = r7.reportParams
            r0.setErrorReason(r6)
            r2.reportLineUpError(r1, r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS872S0100000_41.invoke$244(kotlin.jvm.internal.ALambdaS872S0100000_41):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0060, code lost:
    
        if (kotlin.Unit.INSTANCE == null) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$245(kotlin.jvm.internal.ALambdaS872S0100000_41 r8) {
        /*
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.lang.Object r5 = r8.l0
            com.tt.miniapp.stoploss.lineupnew.LineUpNewStrategyModel r5 = (com.tt.miniapp.stoploss.lineupnew.LineUpNewStrategyModel) r5
            org.json.JSONObject r1 = r5.issueConfig
            java.lang.String r0 = "rangeList"
            org.json.JSONArray r8 = r1.optJSONArray(r0)
            java.lang.String r4 = "range error"
            if (r8 == 0) goto L62
            int r0 = r8.length()
            if (r0 != 0) goto L28
            com.tt.miniapp.stoploss.StopLossEventReport r2 = com.tt.miniapp.stoploss.StopLossEventReport.INSTANCE
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r5.context
            com.tt.miniapp.stoploss.StopLossEventReport$ReportParams r0 = r5.reportParams
            r0.setErrorReason(r4)
            r2.reportLineUpError(r1, r0)
        L27:
            return r3
        L28:
            int r7 = r8.length()
            r6 = 0
        L2d:
            if (r6 >= r7) goto L5e
            org.json.JSONObject r1 = r8.optJSONObject(r6)
            if (r1 == 0) goto L4f
            java.lang.String r0 = "start"
            int r2 = r1.optInt(r0)
            java.lang.String r0 = "end"
            int r1 = r1.optInt(r0)
            if (r2 > r1) goto L4b
            com.tt.miniapp.stoploss.lineupnew.LineUpNewStrategyModel$RangeModel r0 = new com.tt.miniapp.stoploss.lineupnew.LineUpNewStrategyModel$RangeModel
            r0.<init>(r2, r1)
            r3.add(r0)
        L4b:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != 0) goto L5b
        L4f:
            com.tt.miniapp.stoploss.StopLossEventReport r2 = com.tt.miniapp.stoploss.StopLossEventReport.INSTANCE
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r5.context
            com.tt.miniapp.stoploss.StopLossEventReport$ReportParams r0 = r5.reportParams
            r0.setErrorReason(r4)
            r2.reportLineUpError(r1, r0)
        L5b:
            int r6 = r6 + 1
            goto L2d
        L5e:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != 0) goto L27
        L62:
            com.tt.miniapp.stoploss.StopLossEventReport r2 = com.tt.miniapp.stoploss.StopLossEventReport.INSTANCE
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r5.context
            com.tt.miniapp.stoploss.StopLossEventReport$ReportParams r0 = r5.reportParams
            r0.setErrorReason(r4)
            r2.reportLineUpError(r1, r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS872S0100000_41.invoke$245(kotlin.jvm.internal.ALambdaS872S0100000_41):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0065, code lost:
    
        if (kotlin.Unit.INSTANCE == null) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$246(kotlin.jvm.internal.ALambdaS872S0100000_41 r8) {
        /*
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.lang.Object r6 = r8.l0
            com.tt.miniapp.stoploss.lineupnew.LineUpNewStrategyModel r6 = (com.tt.miniapp.stoploss.lineupnew.LineUpNewStrategyModel) r6
            boolean r0 = r6.getLineUpBySomeScene()
            if (r0 == 0) goto L2d
            org.json.JSONObject r1 = r6.issueConfig
            java.lang.String r0 = "sceneList"
            org.json.JSONArray r8 = r1.optJSONArray(r0)
            java.lang.String r5 = "scene error"
            if (r8 == 0) goto L67
            int r0 = r8.length()
            if (r0 != 0) goto L2e
            com.tt.miniapp.stoploss.StopLossEventReport r2 = com.tt.miniapp.stoploss.StopLossEventReport.INSTANCE
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r6.context
            com.tt.miniapp.stoploss.StopLossEventReport$ReportParams r0 = r6.reportParams
            r0.setErrorReason(r5)
            r2.reportLineUpError(r1, r0)
        L2d:
            return r4
        L2e:
            int r7 = r8.length()
            r3 = 0
        L33:
            if (r3 >= r7) goto L63
            org.json.JSONObject r1 = r8.optJSONObject(r3)
            if (r1 == 0) goto L56
            com.tt.miniapp.stoploss.AbsStopLossStrategyModel$SceneModel$Companion r0 = com.tt.miniapp.stoploss.AbsStopLossStrategyModel.SceneModel.Companion
            com.tt.miniapp.stoploss.AbsStopLossStrategyModel$SceneModel r0 = r0.create(r1)
            if (r0 == 0) goto L49
            r4.add(r0)
        L46:
            int r3 = r3 + 1
            goto L33
        L49:
            com.tt.miniapp.stoploss.StopLossEventReport r2 = com.tt.miniapp.stoploss.StopLossEventReport.INSTANCE
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r6.context
            com.tt.miniapp.stoploss.StopLossEventReport$ReportParams r0 = r6.reportParams
            r0.setErrorReason(r5)
            r2.reportLineUpError(r1, r0)
            goto L46
        L56:
            com.tt.miniapp.stoploss.StopLossEventReport r2 = com.tt.miniapp.stoploss.StopLossEventReport.INSTANCE
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r6.context
            com.tt.miniapp.stoploss.StopLossEventReport$ReportParams r0 = r6.reportParams
            r0.setErrorReason(r5)
            r2.reportLineUpError(r1, r0)
            goto L46
        L63:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != 0) goto L2d
        L67:
            com.tt.miniapp.stoploss.StopLossEventReport r2 = com.tt.miniapp.stoploss.StopLossEventReport.INSTANCE
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r6.context
            com.tt.miniapp.stoploss.StopLossEventReport$ReportParams r0 = r6.reportParams
            r0.setErrorReason(r5)
            r2.reportLineUpError(r1, r0)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS872S0100000_41.invoke$246(kotlin.jvm.internal.ALambdaS872S0100000_41):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        AccountChangeType accountChangeType = (AccountChangeType) aLambdaS872S0100000_41.l0;
        if (accountChangeType == AccountChangeType.LOGOUT) {
            SDKManager.f.set(true);
            SDKManager sDKManager = SDKManager.a;
            SDKManager.LJIIL();
        } else if (accountChangeType == AccountChangeType.SWITCH) {
            SDKManager.f.set(true);
            SDKManager sDKManager2 = SDKManager.a;
            SDKManager.LJIIL();
            sDKManager2.LJIILLIIL();
        } else if (TokenManager.r.LJIIIZ().length() > 0) {
            if (IMAccountChangeOptExperiment.LIZ()) {
                SDKManager sDKManager3 = SDKManager.a;
                SDKManager.LJIIL();
            }
            SDKManager.a.LJIILLIIL();
            SDKManager.LJIIIZ("accountChange", IMEnum.LoginSdkSource.LOGIN);
        } else {
            if (IMAccountChangeOptExperiment.LIZ()) {
                SDKManager sDKManager4 = SDKManager.a;
                SDKManager.LJIIL();
            }
            SDKManager.a.LJIILLIIL();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS872S0100000_41 aLambdaS872S0100000_41) throws JSONException {
        WTOTaskProxy wTOTaskProxy = (WTOTaskProxy) aLambdaS872S0100000_41.l0;
        wTOTaskProxy.getClass();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("taskName", (String) wTOTaskProxy.LJFF.getValue());
            jSONObject.put("taskBusinessInfo", wTOTaskProxy.LIZ.taskBusinessInfo());
            jSONObject.put("taskId", wTOTaskProxy.LIZ.taskID());
            jSONObject.put("threadType", ((WTOThreadType) wTOTaskProxy.LJ.getValue()).getTag());
            jSONObject.put("blockPeriod", ((Boolean) wTOTaskProxy.LIZLLL.getValue()).booleanValue());
            IWTOTask iWTOTask = wTOTaskProxy.LIZ;
            if (iWTOTask instanceof IWTOSingleTask) {
                jSONObject.put("dependencies", ((IWTOSingleTask) iWTOTask).taskDependencies());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.ini1.mo.wt", "basi", "java/lang/Exception", ProfileManager.VERSION);
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        if (!((AbsDBMigration) aLambdaS872S0100000_41.l0).j) {
            ((AbsDBMigration) aLambdaS872S0100000_41.l0).j = true;
            AbsDBMigration absDBMigration = (AbsDBMigration) aLambdaS872S0100000_41.l0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(((AbsDBMigration) aLambdaS872S0100000_41.l0).h);
            sb.append(" delay trigger ");
            sb.append(((AbsDBMigration) aLambdaS872S0100000_41.l0).l3());
            absDBMigration.logi(StringBuilderCache.release(sb));
            ((Handler) ((AbsDBMigration) aLambdaS872S0100000_41.l0).f7843m.getValue()).sendEmptyMessageDelayed(1, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$134(ALambdaS872S0100000_41 aLambdaS872S0100000_41) throws Throwable {
        String strOptString;
        String strOptString2;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        LuckyCoinPendantView luckyCoinPendantView = (LuckyCoinPendantView) aLambdaS872S0100000_41.l0;
        luckyCoinPendantView.getClass();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(luckyCoinPendantView.getContext()), R.layout.__res_0x7f0d234e, luckyCoinPendantView, true);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.ta.tasktimer.v.LuckyCoinPendantView", "inv", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(LuckyDogApiConfigManager.INSTANCE.getApplication()), R.layout.__res_0x7f0d234e, luckyCoinPendantView, true);
        }
        View top_bubble_tv = luckyCoinPendantView.LIZIZ(R.id._0xc_res_0x7f0aaf26);
        Intrinsics.checkExpressionValueIsNotNull(top_bubble_tv, "top_bubble_tv");
        top_bubble_tv.setVisibility(4);
        luckyCoinPendantView.LJII();
        luckyCoinPendantView.LJIIIZ(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(luckyCoinPendantView.LIZIZ(R.id.b6a), new ACListenerS40S0100000_2(luckyCoinPendantView, 1185));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(luckyCoinPendantView.LIZIZ(R.id.p9__res_0x7f0a6bc4), new ACListenerS40S0100000_2(luckyCoinPendantView, 1186));
        AnonymousClass1502 anonymousClass1502 = AnonymousClass1502.LIZ;
        ActionTaskModel actionTaskModel = luckyCoinPendantView.i;
        String strOptString3 = null;
        if (actionTaskModel != null && (jSONObject3 = actionTaskModel.LJII) != null) {
            strOptString = jSONObject3.optString("luckydog_activity_id");
        } else {
            strOptString = null;
        }
        ActionTaskModel actionTaskModel2 = luckyCoinPendantView.i;
        if (actionTaskModel2 != null && (jSONObject2 = actionTaskModel2.LJII) != null) {
            strOptString2 = jSONObject2.optString("enter_from");
        } else {
            strOptString2 = null;
        }
        String taskID = luckyCoinPendantView.getTaskID();
        ActionTaskModel actionTaskModel3 = luckyCoinPendantView.i;
        if (actionTaskModel3 != null && (jSONObject = actionTaskModel3.LJII) != null) {
            strOptString3 = jSONObject.optString("task_name");
        }
        anonymousClass1502.onTimerPendantShowEvent(strOptString, strOptString2, taskID, strOptString3, "time_icon", luckyCoinPendantView.getEventTaskStatus());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(JSONObjectProtectorUtils.getJSONObject((JSONObject) aLambdaS872S0100000_41.l0, "raw"), "data");
        JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, "lighted_items");
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(JSONObjectProtectorUtils.getJSONObject(JSONArrayProtectorUtils.getJSONObject(jSONArray, i), "gift"), "image");
            C13HZ c13hz = C13HZ.LIZ;
            Intrinsics.checkNotNull(jSONObject2);
            c13hz.getClass();
            C13HZ.LIZ("~tplv-obj.png", jSONObject2);
        }
        JSONArray jSONArray2 = JSONObjectProtectorUtils.getJSONArray(jSONObject, "unlighted_items");
        int length2 = jSONArray2.length();
        for (int i2 = 0; i2 < length2; i2++) {
            JSONObject jSONObject3 = JSONObjectProtectorUtils.getJSONObject(JSONObjectProtectorUtils.getJSONObject(JSONArrayProtectorUtils.getJSONObject(jSONArray2, i2), "gift"), "image");
            C13HZ c13hz2 = C13HZ.LIZ;
            Intrinsics.checkNotNull(jSONObject3);
            c13hz2.getClass();
            C13HZ.LIZ("~tplv-obj.png", jSONObject3);
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("inflight_gifts");
        if (jSONArrayOptJSONArray == null) {
            jSONArrayOptJSONArray = new JSONArray();
        }
        int length3 = jSONArrayOptJSONArray.length();
        for (int i3 = 0; i3 < length3; i3++) {
            JSONObject jSONObject4 = JSONObjectProtectorUtils.getJSONObject(JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i3), "icon");
            C13HZ c13hz3 = C13HZ.LIZ;
            Intrinsics.checkNotNull(jSONObject4);
            c13hz3.getClass();
            C13HZ.LIZ("~tplv-obj.image", jSONObject4);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$195(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        if (C205154159h.LIZ(((GeneralNoticeRipsFragment) aLambdaS872S0100000_41.l0).h.LIZIZ)) {
            GeneralNoticeRipsFragment generalNoticeRipsFragment = (GeneralNoticeRipsFragment) aLambdaS872S0100000_41.l0;
            GeneralNoticeTypeListUI generalNoticeTypeListUI = new GeneralNoticeTypeListUI(((GeneralNoticeRipsFragment) aLambdaS872S0100000_41.l0).c);
            generalNoticeRipsFragment.getClass();
            C1728470uyI.LIZ(generalNoticeRipsFragment, generalNoticeTypeListUI, R.id.bin, GeneralNoticeTypeListUI.class, GeneralNoticeTypeListLogic.class, C0UUI.class);
        }
        GeneralNoticeRipsFragment generalNoticeRipsFragment2 = (GeneralNoticeRipsFragment) aLambdaS872S0100000_41.l0;
        C1728470uyI.LIZ(generalNoticeRipsFragment2, new GeneralNoticeBottomTabUI(generalNoticeRipsFragment2.c), R.id.ptg, GeneralNoticeBottomTabUI.class, GeneralNoticeBottomTabUILogic.class, C969770bEa.class);
        GeneralNoticeRipsFragment generalNoticeRipsFragment3 = (GeneralNoticeRipsFragment) aLambdaS872S0100000_41.l0;
        GeneralNoticeContentUI generalNoticeContentUI = new GeneralNoticeContentUI(((GeneralNoticeRipsFragment) aLambdaS872S0100000_41.l0).c);
        generalNoticeRipsFragment3.getClass();
        C1728470uyI.LIZ(generalNoticeRipsFragment3, generalNoticeContentUI, R.id.sd_, GeneralNoticeContentUI.class, GeneralNoticeContentUILogic.class, C15AF.class);
        GeneralNoticeRipsFragment generalNoticeRipsFragment4 = (GeneralNoticeRipsFragment) aLambdaS872S0100000_41.l0;
        C1728470uyI.LIZ(generalNoticeRipsFragment4, new GeneralNoticeTitleUI(generalNoticeRipsFragment4.c), R.id.oi9, GeneralNoticeTitleUI.class, GeneralNoticeTitleUILogic.class, C15AA.class);
        GeneralNoticeRipsFragment generalNoticeRipsFragment5 = (GeneralNoticeRipsFragment) aLambdaS872S0100000_41.l0;
        GeneralNoticeTopBusinessTabUI generalNoticeTopBusinessTabUI = new GeneralNoticeTopBusinessTabUI(((GeneralNoticeRipsFragment) aLambdaS872S0100000_41.l0).c);
        generalNoticeRipsFragment5.getClass();
        C1728470uyI.LIZ(generalNoticeRipsFragment5, generalNoticeTopBusinessTabUI, R.id._0xe_res_0x7f0aaf28, GeneralNoticeTopBusinessTabUI.class, GeneralNoticeTopBusinessTabUILogic.class, C0UUP.class);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$199(kotlin.jvm.internal.ALambdaS872S0100000_41 r6) {
        /*
            kotlin.Lazy<java.util.HashMap<java.lang.String, java.lang.String>> r0 = com.ss.android.ugc.aweme.openplatform.viewmodel.LocalAuthorizedScopesManager.LIZ
            java.lang.Object r0 = r6.l0
            com.ss.android.ugc.aweme.openplatform.viewmodel.BaseAuthViewModel r0 = (com.ss.android.ugc.aweme.openplatform.viewmodel.BaseAuthViewModel) r0
            com.ss.android.ugc.aweme.openplatform.auth.AuthParams r5 = r0.cl1()
            java.lang.String r0 = "authParams"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            X.0wbt r6 = X.C1791420wbp.LIZ()
            boolean r0 = r6.LJ()
            r2 = 0
            r4 = 0
            if (r0 == 0) goto Lce
            java.util.HashMap r1 = r6.LIZIZ()
            if (r1 == 0) goto L45
            java.lang.String r0 = r5.LIZJ()
            java.lang.Object r3 = r1.get(r0)
            X.14QN r3 = (X.C14QN) r3
            if (r3 == 0) goto L45
            boolean r0 = r6.LIZ()
            if (r0 == 0) goto L4a
            kotlin.Lazy r0 = r5.LJJIJLIJ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L4a
            r5.LJJIJIL = r4
            r5.LJJIJL = r4
        L45:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            return r0
        L4a:
            java.lang.String r0 = r5.LJIIL()
            r6 = 1
            if (r0 != 0) goto L73
            java.util.HashMap r0 = r5.LJI()
            if (r0 != 0) goto L73
            kotlin.Lazy r0 = r5.LJJIJLIJ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L45
            java.lang.String r0 = r3.LIZIZ()
            r5.LJJIJIL = r0
            java.util.HashMap r0 = r3.LIZ()
            r5.LJJIJL = r0
        L71:
            r2 = r6
            goto L45
        L73:
            java.lang.String r0 = r5.LJIIL()
            if (r0 == 0) goto L90
            java.util.List r0 = r3.LIZLLL()
            if (r0 == 0) goto L90
            java.util.List r1 = r3.LIZLLL()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            java.lang.String r0 = r5.LJIIL()
            boolean r0 = kotlin.collections.CollectionsKt.contains(r1, r0)
            if (r0 != 0) goto L93
        L90:
            r5.LJJIJIL = r4
            r6 = 0
        L93:
            java.util.HashMap r0 = r5.LJI()
            if (r0 == 0) goto Lca
            java.util.List r0 = r3.LIZJ()
            if (r0 == 0) goto Lca
            java.util.HashMap r0 = r5.LJI()
            if (r0 == 0) goto L71
            java.util.Set r0 = r0.keySet()
            if (r0 == 0) goto L71
            java.util.Iterator r2 = r0.iterator()
        Laf:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L71
            java.lang.Object r1 = r2.next()
            java.util.List r0 = r3.LIZJ()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r0.contains(r1)
            if (r0 != 0) goto Laf
            r5.LJJIJL = r4
            r6 = 0
            goto Laf
        Lca:
            r5.LJJIJL = r4
            goto L45
        Lce:
            r5.LJJIJIL = r4
            r5.LJJIJL = r4
            goto L45
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS872S0100000_41.invoke$199(kotlin.jvm.internal.ALambdaS872S0100000_41):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        try {
            List<String> allConversationId = ((com.bytedance.im.core.internal.db.IMConversationDao) ((MigrateStateReporter) aLambdaS872S0100000_41.l0).a.getValue()).getAllConversationId();
            if (allConversationId == null) {
                allConversationId = CollectionsKt__CollectionsKt.emptyList();
            }
            MigrateStateReporter migrateStateReporter = (MigrateStateReporter) aLambdaS872S0100000_41.l0;
            for (String str : allConversationId) {
                migrateStateReporter.e.put(str, Integer.valueOf(((com.bytedance.im.core.internal.db.IMMsgDao) migrateStateReporter.b.getValue()).L3(str)));
            }
            MigrateStateReporter migrateStateReporter2 = (MigrateStateReporter) aLambdaS872S0100000_41.l0;
            migrateStateReporter2.f = migrateStateReporter2.getSPUtils().I3(false);
            MigrateStateReporter migrateStateReporter3 = (MigrateStateReporter) aLambdaS872S0100000_41.l0;
            SPUtils sPUtils = migrateStateReporter3.getSPUtils();
            String string = sPUtils.a.getString(sPUtils.i4(1, "recent_conv_range", false), "");
            Intrinsics.checkNotNullExpressionValue(string, "getRecentLinkRange(...)");
            migrateStateReporter3.g = string;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.sp.mig1.MigrateStateReporter$onMigrateStart$task$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            ((MigrateStateReporter) aLambdaS872S0100000_41.l0).loge("SplitDBMigrateState onMigrateStart", e);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        if (((IMSdkContext) aLambdaS872S0100000_41.l0).getIIMManagerService().getIMDBManager().o3()) {
            IMDBManager iMDBManagerLIZ = ((IMSdkContext) aLambdaS872S0100000_41.l0).getIIMManagerService().getIMDBManager();
            iMDBManagerLIZ.c.close();
            iMDBManagerLIZ.d.close();
            Iterator<IMMessageDBHelper> it = iMDBManagerLIZ.k3().iterator();
            while (it.hasNext()) {
                it.next().close();
            }
        } else {
            ((IMSdkContext) aLambdaS872S0100000_41.l0).getIMDBHelper().closeDatabaseConnection();
        }
        QmiHandler.removeMessages2(((RecentConMsgListCache) ((IMSdkContext) aLambdaS872S0100000_41.l0).getIIMUtilService().LIZ.LJIILJJIL(RecentConMsgListCache.class)).b, 10);
        IMSdkContext iMSdkContext = (IMSdkContext) aLambdaS872S0100000_41.l0;
        iMSdkContext.getClass();
        iMSdkContext.LJIILJJIL(RetryMessageCenter.class).getClass();
        IMSdkContext iMSdkContext2 = (IMSdkContext) aLambdaS872S0100000_41.l0;
        iMSdkContext2.getClass();
        Iterator it2 = ((ArrayList) ((IMRequestQueueManager) iMSdkContext2.LJIILJJIL(IMRequestQueueManager.class)).a).iterator();
        while (it2.hasNext()) {
            ((InterfaceC20423914p8) it2.next()).LIZ().release();
        }
        ((IMSdkContext) aLambdaS872S0100000_41.l0).getIIMUtilService().LIZ.LJIILJJIL(ConvReadInfoHelper.class).getClass();
        ExecutorFactory executorFactoryLJFF = ((IMSdkContext) aLambdaS872S0100000_41.l0).LJFF();
        executorFactoryLJFF.j3();
        executorFactoryLJFF.D.quitSafely();
        ((IMSdkContext) aLambdaS872S0100000_41.l0).LJ().release();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        ArrayList arrayList;
        CmdAsyncExecutedVersionRangeManager cmdAsyncExecutedVersionRangeManager = (CmdAsyncExecutedVersionRangeManager) aLambdaS872S0100000_41.l0;
        SPUtils sPUtils = cmdAsyncExecutedVersionRangeManager.getSPUtils();
        String strG4 = sPUtils.g4(1, "cmd_async_executed_version_range");
        String string = sPUtils.a.getString(strG4, "");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMSDK_SPUtils getCmdAsyncExecutedVersionRange key=");
        sb.append(strG4);
        sb.append(", value=");
        sb.append(string);
        sPUtils.logi(StringBuilderCache.release(sb));
        if (TextUtils.isEmpty(string)) {
            arrayList = new ArrayList();
        } else {
            try {
                arrayList = (ArrayList) GsonUtil.getGson().fromJson(string, new TypeToken<ArrayList<Range>>() { // from class: com.bytedance.im.core.model.CmdAsyncExecutedVersionRangeManager$loadRangeList$rangeList$1
                }.getType());
                cmdAsyncExecutedVersionRangeManager.logi("loadRangeList success, rangeList:" + arrayList);
                Intrinsics.checkNotNull(arrayList);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.i.co.mo.cmd2", "loranli", "java/lang/Throwable", ProfileManager.VERSION);
                cmdAsyncExecutedVersionRangeManager.loge("loadRangeList failed! json:" + string, th);
                arrayList = new ArrayList();
            }
        }
        return new RangeList(arrayList);
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        ArrayList arrayList;
        CmdExecutedVersionRangeManager cmdExecutedVersionRangeManager = (CmdExecutedVersionRangeManager) aLambdaS872S0100000_41.l0;
        SPUtils sPUtils = cmdExecutedVersionRangeManager.getSPUtils();
        String strG4 = sPUtils.g4(1, "cmd_executed_version_range_4");
        String string = sPUtils.a.getString(strG4, "");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMSDK_SPUtils getCmdExecutedVersionRange key=");
        sb.append(strG4);
        sb.append(", value=");
        sb.append(string);
        sPUtils.logi(StringBuilderCache.release(sb));
        if (TextUtils.isEmpty(string)) {
            arrayList = new ArrayList();
        } else {
            try {
                arrayList = (ArrayList) GsonUtil.getGson().fromJson(string, new TypeToken<ArrayList<Range>>() { // from class: com.bytedance.im.core.model.CmdExecutedVersionRangeManager$loadRangeList$rangeList$1
                }.getType());
                cmdExecutedVersionRangeManager.logi("loadRangeList success, rangeList:" + arrayList);
                Intrinsics.checkNotNull(arrayList);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.i.co.mo.cmd", "loranli", "java/lang/Throwable", ProfileManager.VERSION);
                cmdExecutedVersionRangeManager.loge("loadRangeList failed! json:" + string, th);
                arrayList = new ArrayList();
            }
        }
        return new RangeList(arrayList);
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        ArrayList arrayList;
        CmdReceivedVersionRangeManager cmdReceivedVersionRangeManager = (CmdReceivedVersionRangeManager) aLambdaS872S0100000_41.l0;
        SPUtils sPUtils = cmdReceivedVersionRangeManager.getSPUtils();
        String strG4 = sPUtils.g4(1, "cmd_received_version_range");
        String string = sPUtils.a.getString(strG4, "");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMSDK_SPUtils getCmdReceivedVersionRange key=");
        sb.append(strG4);
        sb.append(", value=");
        sb.append(string);
        sPUtils.logi(StringBuilderCache.release(sb));
        if (TextUtils.isEmpty(string)) {
            arrayList = new ArrayList();
        } else {
            try {
                arrayList = (ArrayList) GsonUtil.getGson().fromJson(string, new TypeToken<ArrayList<Range>>() { // from class: com.bytedance.im.core.model.CmdReceivedVersionRangeManager$loadRangeList$rangeList$1
                }.getType());
                cmdReceivedVersionRangeManager.logi("loadRangeList success, rangeList:" + arrayList);
                Intrinsics.checkNotNull(arrayList);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.i.co.mo.cmd1", "loranli", "java/lang/Throwable", ProfileManager.VERSION);
                cmdReceivedVersionRangeManager.loge("loadRangeList failed! json:" + string, th);
                arrayList = new ArrayList();
            }
        }
        return new RangeList(arrayList);
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS872S0100000_41 aLambdaS872S0100000_41) {
        ArrayList arrayList;
        List<Conversation> allConversationSync = ((ConvReadInfoHelper) aLambdaS872S0100000_41.l0).getConversationListModel().getAllConversationSync();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator it = ((ArrayList) allConversationSync).iterator();
        while (it.hasNext()) {
            Conversation conversation = (Conversation) it.next();
            if (conversation.getLastMessage() != null) {
                arrayList2.add(conversation.getLastMessage());
                arrayList3.add(conversation.getConversationId());
            }
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it2 = arrayList3.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        loop1: while (true) {
            arrayList = null;
            while (it2.hasNext()) {
                Object next = it2.next();
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(next);
                if (arrayList.size() == 100) {
                    break;
                }
            }
            arrayList4.add(arrayList);
        }
        if (arrayList != null) {
            arrayList4.add(arrayList);
        }
        final ALambdaS566S0200000_41 aLambdaS566S0200000_41 = new ALambdaS566S0200000_41((List) arrayList4, (List<List<String>>) aLambdaS872S0100000_41.l0, (ConvReadInfoHelper) 41);
        ((ConvReadInfoHelper) aLambdaS872S0100000_41.l0).executeReadBlock("loadAllConReadInfo", DbType.CONV, DbExePriority.NORMAL, null, new ITaskRunnable(aLambdaS566S0200000_41) { // from class: com.bytedance.im.core.model.ConvReadInfoHelper$sam$com_bytedance_im_core_internal_task_ITaskRunnable$0
            public final /* synthetic */ Function0 a;

            {
                Intrinsics.checkNotNullParameter(aLambdaS566S0200000_41, "function");
                this.a = aLambdaS566S0200000_41;
            }

            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final /* synthetic */ Object LJLJLLL() {
                return this.a.invoke();
            }
        });
        ConvReadInfoHelper convReadInfoHelper = (ConvReadInfoHelper) aLambdaS872S0100000_41.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" ConvReadInfoHelperimczy loadAllConReadInfo readIndexMap = ");
        sb.append(((ConvReadInfoHelper) aLambdaS872S0100000_41.l0).a);
        convReadInfoHelper.logd(StringBuilderCache.release(sb));
        final ObserverUtils observerUtils = ((ConvReadInfoHelper) aLambdaS872S0100000_41.l0).getObserverUtils();
        ThreadUtils.LIZJ(new Runnable() { // from class: com.bytedance.im.core.model.ConvReadInfoHelper$loadAllConReadInfo$1$2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Iterator it3 = ((CopyOnWriteArraySet) observerUtils.f7858m).iterator();
                while (it3.hasNext()) {
                    ((IReadInfoUpdateListener) it3.next()).onQueryRadInfo();
                }
            }
        });
        ConvReadInfoHelper convReadInfoHelper2 = (ConvReadInfoHelper) aLambdaS872S0100000_41.l0;
        if (!convReadInfoHelper2.b) {
            convReadInfoHelper2.g3();
        }
        ((ConvReadInfoHelper) aLambdaS872S0100000_41.l0).getConversationListModel().addObserver(((ConvReadInfoHelper) aLambdaS872S0100000_41.l0).f);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$138(ALambdaS872S0100000_41 aLambdaS872S0100000_41) throws Throwable {
        LuckyCommonPendantView luckyCommonPendantView = (LuckyCommonPendantView) aLambdaS872S0100000_41.l0;
        luckyCommonPendantView.getClass();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(luckyCommonPendantView.getContext()), R.layout.__res_0x7f0d2350, luckyCommonPendantView, true);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.ta.tasktimer.v.LuckyCommonPendantView", "inv", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(LuckyDogApiConfigManager.INSTANCE.getApplication()), R.layout.__res_0x7f0d2350, luckyCommonPendantView, true);
        }
        LuckyDogLogger.i("LuckyCommonPendantView", "initPendant() is called");
        try {
            if (luckyCommonPendantView.LIZLLL(luckyCommonPendantView.f.LJIIL())) {
                ((TextView) luckyCommonPendantView.LIZIZ(R.id.p_d_res_0x7f0a6bc8)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(luckyCommonPendantView.f.LJIIL()));
            }
            LinearLayout lucky_common_pendant_content_layout = (LinearLayout) luckyCommonPendantView.LIZIZ(R.id.p_e_res_0x7f0a6bc9);
            Intrinsics.checkExpressionValueIsNotNull(lucky_common_pendant_content_layout, "lucky_common_pendant_content_layout");
            luckyCommonPendantView.LJ(lucky_common_pendant_content_layout, luckyCommonPendantView.f.LJIIJJI(), true);
            luckyCommonPendantView.LJFF();
            luckyCommonPendantView.LJII();
            luckyCommonPendantView.LJI();
            luckyCommonPendantView.setIcon(true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((RelativeLayout) luckyCommonPendantView.LIZIZ(R.id.p_g_res_0x7f0a6bcb), new ACListenerS78S0100000_41(luckyCommonPendantView, 1));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((ImageView) luckyCommonPendantView.LIZIZ(R.id.p_c_res_0x7f0a6bc7), new ACListenerS40S0100000_2(luckyCommonPendantView, 1187));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.ta.tasktimer.v.LuckyCommonPendantView", "initPendant", "java/lang/Exception", ProfileManager.VERSION);
            LuckyDogLogger.e("LuckyCommonPendantView", "setPendant(), " + e.getMessage());
        }
        C0AQV c0aqvLJIILIIL = luckyCommonPendantView.f.LJIILIIL();
        if (c0aqvLJIILIIL != null && c0aqvLJIILIIL.LJ()) {
            int iLJFF = 3;
            if (luckyCommonPendantView.e < 3 && !TextUtils.isEmpty(c0aqvLJIILIIL.LIZIZ())) {
                LuckyDogLogger.i("LuckyCommonPendantView", "show tips");
                try {
                    if (!luckyCommonPendantView.i) {
                        ((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(luckyCommonPendantView, R.id.p_m_res_0x7f0a6bd1)).inflate();
                        ImageView lucky_common_pendant_left_arrow = (ImageView) luckyCommonPendantView.LIZIZ(R.id.p_h_res_0x7f0a6bcc);
                        Intrinsics.checkExpressionValueIsNotNull(lucky_common_pendant_left_arrow, "lucky_common_pendant_left_arrow");
                        lucky_common_pendant_left_arrow.setVisibility(8);
                        ImageView lucky_common_pendant_right_arrow = (ImageView) luckyCommonPendantView.LIZIZ(R.id.p_j_res_0x7f0a6bce);
                        Intrinsics.checkExpressionValueIsNotNull(lucky_common_pendant_right_arrow, "lucky_common_pendant_right_arrow");
                        lucky_common_pendant_right_arrow.setVisibility(0);
                        String strLIZJ = luckyCommonPendantView.LIZJ(c0aqvLJIILIIL.LIZ());
                        if (strLIZJ != null) {
                            ((ImageView) luckyCommonPendantView.LIZIZ(R.id.p_j_res_0x7f0a6bce)).setColorFilter(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLIZJ));
                        }
                    } else {
                        ((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(luckyCommonPendantView, R.id.p_n_res_0x7f0a6bd2)).inflate();
                        ImageView lucky_common_pendant_right_arrow2 = (ImageView) luckyCommonPendantView.LIZIZ(R.id.p_j_res_0x7f0a6bce);
                        Intrinsics.checkExpressionValueIsNotNull(lucky_common_pendant_right_arrow2, "lucky_common_pendant_right_arrow");
                        lucky_common_pendant_right_arrow2.setVisibility(8);
                        ImageView lucky_common_pendant_left_arrow2 = (ImageView) luckyCommonPendantView.LIZIZ(R.id.p_h_res_0x7f0a6bcc);
                        Intrinsics.checkExpressionValueIsNotNull(lucky_common_pendant_left_arrow2, "lucky_common_pendant_left_arrow");
                        lucky_common_pendant_left_arrow2.setVisibility(0);
                        String strLIZJ2 = luckyCommonPendantView.LIZJ(c0aqvLJIILIIL.LIZ());
                        if (strLIZJ2 != null) {
                            ((ImageView) luckyCommonPendantView.LIZIZ(R.id.p_h_res_0x7f0a6bcc)).setColorFilter(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLIZJ2));
                        }
                    }
                    if (c0aqvLJIILIIL.LJFF() > 0) {
                        iLJFF = (int) c0aqvLJIILIIL.LJFF();
                    }
                    luckyCommonPendantView.b.sendEmptyMessageDelayed(0, iLJFF * 1000);
                    ImageView lucky_common_pendant_icon = (ImageView) luckyCommonPendantView.LIZIZ(R.id.p_f_res_0x7f0a6bca);
                    Intrinsics.checkExpressionValueIsNotNull(lucky_common_pendant_icon, "lucky_common_pendant_icon");
                    if (lucky_common_pendant_icon.getVisibility() == 0) {
                        LinearLayout lucky_common_pendant_tips_layout = (LinearLayout) luckyCommonPendantView.LIZIZ(R.id.p_k_res_0x7f0a6bcf);
                        Intrinsics.checkExpressionValueIsNotNull(lucky_common_pendant_tips_layout, "lucky_common_pendant_tips_layout");
                        ViewGroup.LayoutParams layoutParams = lucky_common_pendant_tips_layout.getLayoutParams();
                        if (layoutParams != null) {
                            ((LinearLayout.LayoutParams) layoutParams).topMargin = (int) UIUtils.dip2Px(luckyCommonPendantView.getContext(), 13.0f);
                        } else {
                            throw new TypeCastException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                        }
                    }
                    TextView lucky_common_pendant_tips_tv = (TextView) luckyCommonPendantView.LIZIZ(R.id.p_l_res_0x7f0a6bd0);
                    Intrinsics.checkExpressionValueIsNotNull(lucky_common_pendant_tips_tv, "lucky_common_pendant_tips_tv");
                    lucky_common_pendant_tips_tv.setText(c0aqvLJIILIIL.LIZIZ());
                    if (luckyCommonPendantView.LIZLLL(c0aqvLJIILIIL.LIZLLL())) {
                        ((TextView) luckyCommonPendantView.LIZIZ(R.id.p_l_res_0x7f0a6bd0)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(c0aqvLJIILIIL.LIZLLL()));
                    }
                    TextView lucky_common_pendant_tips_tv2 = (TextView) luckyCommonPendantView.LIZIZ(R.id.p_l_res_0x7f0a6bd0);
                    Intrinsics.checkExpressionValueIsNotNull(lucky_common_pendant_tips_tv2, "lucky_common_pendant_tips_tv");
                    luckyCommonPendantView.LJ(lucky_common_pendant_tips_tv2, c0aqvLJIILIIL.LIZ(), false);
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.ug.sd.luc.ta.tasktimer.v.LuckyCommonPendantView", "initTips", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("setTips(), ");
                    sb.append(e2.getMessage());
                    LuckyDogLogger.e("LuckyCommonPendantView", StringBuilderCache.release(sb));
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(LabelManager labelManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = labelManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(InitConfig initConfig, int i) {
        super(0);
        this.$t = i;
        this.l0 = initConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(RollbackMsgManager rollbackMsgManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = rollbackMsgManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(InterfaceC1728110uxi interfaceC1728110uxi, int i) {
        super(0);
        this.$t = i;
        this.l0 = interfaceC1728110uxi;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(GetRecentStrangerHandlerMultiInstanceExt getRecentStrangerHandlerMultiInstanceExt, int i) {
        super(0);
        this.$t = i;
        this.l0 = getRecentStrangerHandlerMultiInstanceExt;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(FluentCheckBox fluentCheckBox, int i) {
        super(0);
        this.$t = i;
        this.l0 = fluentCheckBox;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(IMLiveStatusRepository iMLiveStatusRepository, int i) {
        super(0);
        this.$t = i;
        this.l0 = iMLiveStatusRepository;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS872S0100000_41(FluentEditText fluentEditText, int i) {
        super(0);
        this.$t = i;
        this.l0 = fluentEditText;
    }
}
