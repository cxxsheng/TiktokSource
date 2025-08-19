package kotlin.jvm.internal;

import X.AbstractC20489414zh;
import X.AnonymousClass1503;
import X.C05NM;
import X.C05NN;
import X.C1146870fqE;
import X.C1155680g4R;
import X.C1222370ho0;
import X.C14JL;
import X.C14OU;
import X.C14P9;
import X.C14PA;
import X.C14R7;
import X.C14UG;
import X.C14UH;
import X.C150F;
import X.C150H;
import X.C158Z;
import X.C15AU;
import X.C15YU;
import X.C15YV;
import X.C1758220vkH;
import X.C20299314Oe;
import X.C20328414Zj;
import X.C20329214Zr;
import X.C20331914aI;
import X.C20332614aP;
import X.C20333714aa;
import X.C20334314ag;
import X.C20334614aj;
import X.C20334714ak;
import X.C20364414fX;
import X.C20460314v0;
import X.C20461914vG;
import X.C20473914xC;
import X.C20484114yq;
import X.C20489014zd;
import X.C2303881Ezv;
import X.C550301yU;
import X.C966030b8Y;
import X.InterfaceC20332914aS;
import X.InterfaceC20337114b8;
import X.InterfaceC20369714gO;
import X.InterfaceC20463214vT;
import X.InterfaceC20463314vU;
import X.InterfaceC20488214zV;
import X.InterfaceC20488614zZ;
import X.InterfaceC205015153y;
import X.InterfaceC383470Ety;
import X.RunnableC20487714zQ;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.graphics.Canvas;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.Toast;
import androidx.activity.result.ActivityResultCaller;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.impl.page.unknown.UnknownPageInfo;
import com.bytedance.android.livesdk.gift.platform.business.giftwall.GiftWallPreRequestManager;
import com.bytedance.android.monitorV2.event.CustomEvent;
import com.bytedance.android.monitorV2.event.HybridEvent;
import com.bytedance.android.monitorV2.hybridSetting.entity.BidInfo;
import com.bytedance.aweme.fluent.view.FluentButton;
import com.bytedance.aweme.fluent.view.FluentCheckBox;
import com.bytedance.aweme.fluent.view.FluentEditText;
import com.bytedance.aweme.fluent.view.FluentProgressBar;
import com.bytedance.aweme.fluent.view.FluentRadioButton;
import com.bytedance.aweme.fluent.view.FluentSeekBar;
import com.bytedance.aweme.fluent.view.FluentTextView;
import com.bytedance.aweme.fluent.view.FluentToggleButton;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.ui.common.BulletCardView;
import com.bytedance.ies.im.core.client.StrangerListModelImpl;
import com.bytedance.ies.im.core.sdk.SDKManager;
import com.bytedance.im.core.client.IUnReadGroupOwnerMsgConFilter;
import com.bytedance.im.core.client.SortOrderCalculator;
import com.bytedance.im.core.client.mi.IIMSdkModelService;
import com.bytedance.im.core.client.mi.StrangerQueryType;
import com.bytedance.im.core.customer_box.db.CSBoxDbProcessor;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.dependency.IExtendMsgHandler;
import com.bytedance.im.core.dependency.dao.ConversationCoreInfoQueryResult;
import com.bytedance.im.core.dependency.dao.ConversationSettingInfoQueryResult;
import com.bytedance.im.core.exp.ImSdkConversationExtOpAB;
import com.bytedance.im.core.internal.db.dao.conversation.ConversationCoreDaoUtils;
import com.bytedance.im.core.internal.db.dao.conversation.ConversationListKvQuery;
import com.bytedance.im.core.internal.db.dao.conversation.ConversationSettingDaoUtils;
import com.bytedance.im.core.internal.db.dao.conversation.QueryConversationListParam;
import com.bytedance.im.core.internal.db.splitdb.BaseIMDBHelper;
import com.bytedance.im.core.internal.db.splitdb.IMConvDBHelper;
import com.bytedance.im.core.internal.db.splitdb.dao.SplitDbIMConversationMemberDao;
import com.bytedance.im.core.internal.db.splitdb.dao.SplitDbIMMsgDao;
import com.bytedance.im.core.internal.db.splitdb.dao.delegate.IMMsgDaoSplitDelegate;
import com.bytedance.im.core.internal.db.splitdb.proxy.IMMessageDBProxy;
import com.bytedance.im.core.internal.db.wcdb.LocalDatabaseErrorWCDB2Handler;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.internal.db.wrapper.delegate.IOpenHelper;
import com.bytedance.im.core.internal.link.handler.CommandMessageHandler;
import com.bytedance.im.core.internal.link.handler.conversation.ClearDeletedConvListHandler;
import com.bytedance.im.core.internal.link.handler.conversation.GetConversationInfoListForRestoreHandler;
import com.bytedance.im.core.internal.link.handler.conversation.member.BatchGetConversationMemberListHandler;
import com.bytedance.im.core.internal.link.handler.conversation.member.GetConversationMemberListHandler;
import com.bytedance.im.core.internal.link.handler.conversation.member.ProcessResult;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.processors.MarkConversationReadCmdProcessor;
import com.bytedance.im.core.internal.link.handler.notify.utils.CommandMessageCompensateUtils;
import com.bytedance.im.core.internal.mi.RetryMessageCenter;
import com.bytedance.im.core.internal.mi.RetryMessageCenter$mHandler$2$1;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.GsonUtil;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.metric.TeaEventMonitorBuilder;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.AsyncRangeInfo;
import com.bytedance.im.core.model.ConvReadInfoHelper;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMessageFilter;
import com.bytedance.im.core.model.IStrangerListModel;
import com.bytedance.im.core.model.LocalPropertyItem;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.TrustWorthyManager;
import com.bytedance.im.core.model.conversation.ConversationSyncModel;
import com.bytedance.im.core.model.csbbox.CSBConversationModel;
import com.bytedance.im.core.proto.ClearDeletedConversationRequestBody;
import com.bytedance.im.core.proto.DeletedConversationBasicInfo;
import com.bytedance.im.core.proto.GetConversationInfoListV2RequestBody;
import com.bytedance.im.core.proto.GetConversationInfoV2RequestBody;
import com.bytedance.im.core.proto.MessageBody;
import com.bytedance.im.core.proto.MessageInfo;
import com.bytedance.im.core.proto.ReferenceInfo;
import com.bytedance.im.core.proto.RequestBody;
import com.bytedance.im.core.report.AspectWrapper;
import com.bytedance.im.core.rollback.RollbackMsgListByTimeHandler;
import com.bytedance.im.core.utils.CheckDuplicateShortIdUtils;
import com.bytedance.im.core.utils.DeleteConversationUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.sync.v4.presistence.DBServiceImplV4;
import com.bytedance.sync.v4.protocal.Bucket;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogAppLog;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.manager.DependManager;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.task.ILuckyDogTaskConfig;
import com.bytedance.ug.sdk.luckydog.api.task.LuckyDogTaskManager;
import com.bytedance.ug.sdk.luckydog.api.task.pendant.AbsLuckyDogPendantView;
import com.bytedance.ug.sdk.luckydog.api.task.pendant.CounterPendantState;
import com.bytedance.ug.sdk.luckydog.api.task.pendant.PendantStyle;
import com.bytedance.ug.sdk.luckydog.base.container.LuckyDogContainerService;
import com.bytedance.ug.sdk.luckydog.base.manager.LuckyDogSDKConfigManager;
import com.bytedance.ug.sdk.luckydog.base.pagerelease.ContainerInfo;
import com.bytedance.ug.sdk.luckydog.base.pagerelease.PageReleaseManager;
import com.bytedance.ug.sdk.luckydog.service.ILuckyDogContainerLifeCycleListener;
import com.bytedance.ug.sdk.luckydog.service.LuckyConstant;
import com.bytedance.ug.sdk.luckydog.task.activation.LuckyActivationTask;
import com.bytedance.ug.sdk.luckydog.task.activation.LuckyActivationTask$showAwardDialog$$inlined$let$lambda$1$1;
import com.bytedance.ug.sdk.luckydog.task.activation.utils.PopupType;
import com.bytedance.ug.sdk.luckydog.task.activation.view.AwardDialogLucky;
import com.bytedance.ug.sdk.luckydog.task.activation.view.LuckyLuckyActivationDialog;
import com.bytedance.ug.sdk.luckydog.task.newTimer.ReShowCallback;
import com.bytedance.ug.sdk.luckydog.task.newTimer.counter.pendant.LuckyDogCounterPendantViewWrapper;
import com.bytedance.ug.sdk.luckydog.task.newTimer.pendant.LuckyDogPendantViewWrapper;
import com.bytedance.ug.sdk.luckydog.task.pendant.UIExtKt;
import com.bytedance.ug.sdk.luckyhost.api.api.countTimer.LuckyCounterTaskSourceType;
import com.bytedance.ug.sdk.tools.lifecycle.LifecycleSDK;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSyntaxException;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.component.MessageTabDotHelper;
import com.ss.android.ugc.aweme.im.component.MessageTabDotHelperNew;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.notice.api.bean.NotificationIndicator;
import com.ss.android.ugc.aweme.notification.general.view.rips.GeneralNoticeBottomTabUI;
import com.ss.android.ugc.aweme.notification.general.view.rips.GeneralNoticeContentUI;
import com.ss.android.ugc.aweme.notification.general.view.rips.GeneralNoticeTitleUI;
import com.ss.android.ugc.aweme.notification.general.view.rips.GeneralNoticeTopBusinessTabUI;
import com.ss.android.ugc.aweme.notification.general.view.rips.GeneralNoticeTypeListUI;
import com.ss.android.ugc.aweme.notification.session.storage.GeneralNoticeCacheManager;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tencent.wcdb.compat.DatabaseErrorHandler;
import com.tencent.wcdb.compat.SQLiteDatabase;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS152S0110000_41;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public class ALambdaS566S0200000_41 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS566S0200000_41(C20299314Oe c20299314Oe, UnknownPageInfo unknownPageInfo, int i) {
        super(0);
        this.$t = i;
        this.l0 = c20299314Oe;
        this.l1 = unknownPageInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS566S0200000_41(C14P9 c14p9, C15YU c15yu, int i) {
        super(0);
        this.$t = i;
        this.l0 = c14p9;
        this.l1 = c15yu;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS566S0200000_41(C14PA c14pa, C15YU c15yu, int i) {
        super(0);
        this.$t = i;
        this.l0 = c14pa;
        this.l1 = c15yu;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS566S0200000_41(Activity activity, LuckyActivationTask luckyActivationTask, int i) {
        super(0);
        this.$t = i;
        this.l0 = activity;
        this.l1 = luckyActivationTask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS566S0200000_41(Activity activity, Activity activity2, List<BaseNotice> list) {
        super(0);
        this.$t = list;
        this.l0 = activity;
        this.l1 = activity2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS566S0200000_41(Context context, Intent intent, int i) {
        super(0);
        this.$t = i;
        this.l1 = context;
        this.l0 = intent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS566S0200000_41(ViewGroup viewGroup, GeneralNoticeBottomTabUI generalNoticeBottomTabUI, int i) {
        super(0);
        this.$t = i;
        this.l0 = viewGroup;
        this.l1 = generalNoticeBottomTabUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS566S0200000_41(ViewGroup viewGroup, GeneralNoticeContentUI generalNoticeContentUI, int i) {
        super(0);
        this.$t = i;
        this.l0 = viewGroup;
        this.l1 = generalNoticeContentUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS566S0200000_41(ViewGroup viewGroup, GeneralNoticeTitleUI generalNoticeTitleUI, int i) {
        super(0);
        this.$t = i;
        this.l0 = viewGroup;
        this.l1 = generalNoticeTitleUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS566S0200000_41(ViewGroup viewGroup, GeneralNoticeTopBusinessTabUI generalNoticeTopBusinessTabUI, int i) {
        super(0);
        this.$t = i;
        this.l0 = viewGroup;
        this.l1 = generalNoticeTopBusinessTabUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS566S0200000_41(ViewGroup viewGroup, GeneralNoticeTypeListUI generalNoticeTypeListUI, int i) {
        super(0);
        this.$t = i;
        this.l0 = viewGroup;
        this.l1 = generalNoticeTypeListUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS566S0200000_41(UnknownPageInfo unknownPageInfo, C2303881Ezv c2303881Ezv, int i) {
        super(0);
        this.$t = i;
        this.l1 = unknownPageInfo;
        this.l0 = c2303881Ezv;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS566S0200000_41(GiftWallPreRequestManager giftWallPreRequestManager, JsonObject jsonObject, int i) {
        super(0);
        this.$t = i;
        this.l1 = giftWallPreRequestManager;
        this.l0 = jsonObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS566S0200000_41(FluentButton fluentButton, Canvas canvas, int i) {
        super(0);
        this.$t = i;
        this.l1 = fluentButton;
        this.l0 = canvas;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS566S0200000_41(FluentCheckBox fluentCheckBox, Canvas canvas, int i) {
        super(0);
        this.$t = i;
        this.l1 = fluentCheckBox;
        this.l0 = canvas;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS566S0200000_41(FluentEditText fluentEditText, Canvas canvas, int i) {
        super(0);
        this.$t = i;
        this.l1 = fluentEditText;
        this.l0 = canvas;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS566S0200000_41(FluentProgressBar fluentProgressBar, Canvas canvas, int i) {
        super(0);
        this.$t = i;
        this.l1 = fluentProgressBar;
        this.l0 = canvas;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS566S0200000_41(FluentRadioButton fluentRadioButton, Canvas canvas, int i) {
        super(0);
        this.$t = i;
        this.l1 = fluentRadioButton;
        this.l0 = canvas;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS566S0200000_41(FluentSeekBar fluentSeekBar, Canvas canvas, int i) {
        super(0);
        this.$t = i;
        this.l1 = fluentSeekBar;
        this.l0 = canvas;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS566S0200000_41(FluentTextView fluentTextView, Canvas canvas, int i) {
        super(0);
        this.$t = i;
        this.l1 = fluentTextView;
        this.l0 = canvas;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS566S0200000_41(FluentToggleButton fluentToggleButton, Canvas canvas, int i) {
        super(0);
        this.$t = i;
        this.l1 = fluentToggleButton;
        this.l0 = canvas;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS566S0200000_41(StrangerListModelImpl strangerListModelImpl, StrangerQueryType strangerQueryType, int i) {
        super(0);
        this.$t = i;
        this.l1 = strangerListModelImpl;
        this.l0 = strangerQueryType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS566S0200000_41(SortOrderCalculator sortOrderCalculator, Conversation conversation, int i) {
        super(0);
        this.$t = i;
        this.l0 = sortOrderCalculator;
        this.l1 = conversation;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS566S0200000_41(SortOrderCalculator sortOrderCalculator, Message message, int i) {
        super(0);
        this.$t = i;
        this.l0 = sortOrderCalculator;
        this.l1 = message;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS566S0200000_41(IExtendMsgHandler iExtendMsgHandler, Message message, int i) {
        super(0);
        this.$t = i;
        this.l0 = iExtendMsgHandler;
        this.l1 = message;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS566S0200000_41(IExtendMsgHandler iExtendMsgHandler, MessageBody messageBody, int i) {
        super(0);
        this.$t = i;
        this.l0 = iExtendMsgHandler;
        this.l1 = messageBody;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS566S0200000_41(ConversationListKvQuery conversationListKvQuery, QueryConversationListParam queryConversationListParam, int i) {
        super(0);
        this.$t = i;
        this.l1 = conversationListKvQuery;
        this.l0 = queryConversationListParam;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS566S0200000_41(BaseIMDBHelper baseIMDBHelper, IMSdkContext iMSdkContext, int i) {
        super(0);
        this.$t = i;
        this.l1 = baseIMDBHelper;
        this.l0 = iMSdkContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS566S0200000_41(IMConvDBHelper iMConvDBHelper, IOpenHelper iOpenHelper, int i) {
        super(0);
        this.$t = i;
        this.l1 = iMConvDBHelper;
        this.l0 = iOpenHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS566S0200000_41(IMMsgDaoSplitDelegate iMMsgDaoSplitDelegate, Message message, int i) {
        super(0);
        this.$t = i;
        this.l1 = iMMsgDaoSplitDelegate;
        this.l0 = message;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS566S0200000_41(ClearDeletedConvListHandler clearDeletedConvListHandler, ClearDeletedConvListHandler clearDeletedConvListHandler2, List<DeletedConversationBasicInfo> list) {
        super(0);
        this.$t = list;
        this.l1 = clearDeletedConvListHandler;
        this.l0 = clearDeletedConvListHandler2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS566S0200000_41(BatchGetConversationMemberListHandler batchGetConversationMemberListHandler, BatchGetConversationMemberListHandler batchGetConversationMemberListHandler2, List<ProcessResult> list) {
        super(0);
        this.$t = list;
        this.l1 = batchGetConversationMemberListHandler;
        this.l0 = batchGetConversationMemberListHandler2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS566S0200000_41(GetConversationMemberListHandler getConversationMemberListHandler, ProcessResult processResult, int i) {
        super(0);
        this.$t = i;
        this.l1 = getConversationMemberListHandler;
        this.l0 = processResult;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS566S0200000_41(MarkConversationReadCmdProcessor markConversationReadCmdProcessor, Conversation conversation, int i) {
        super(0);
        this.$t = i;
        this.l1 = markConversationReadCmdProcessor;
        this.l0 = conversation;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS566S0200000_41(RetryMessageCenter retryMessageCenter, IMSdkContext iMSdkContext, int i) {
        super(0);
        this.$t = i;
        this.l1 = retryMessageCenter;
        this.l0 = iMSdkContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS566S0200000_41(IMessageFilter iMessageFilter, Message message, int i) {
        super(0);
        this.$t = i;
        this.l0 = iMessageFilter;
        this.l1 = message;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS566S0200000_41(TrustWorthyManager trustWorthyManager, Conversation conversation, int i) {
        super(0);
        this.$t = i;
        this.l1 = trustWorthyManager;
        this.l0 = conversation;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS566S0200000_41(ConversationSyncModel conversationSyncModel, AsyncRangeInfo asyncRangeInfo, int i) {
        super(0);
        this.$t = i;
        this.l1 = conversationSyncModel;
        this.l0 = asyncRangeInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS566S0200000_41(RollbackMsgListByTimeHandler rollbackMsgListByTimeHandler, RollbackMsgListByTimeHandler rollbackMsgListByTimeHandler2, List<MessageInfo> list) {
        super(0);
        this.$t = list;
        this.l1 = rollbackMsgListByTimeHandler;
        this.l0 = rollbackMsgListByTimeHandler2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS566S0200000_41(CheckDuplicateShortIdUtils checkDuplicateShortIdUtils, Conversation conversation, int i) {
        super(0);
        this.$t = i;
        this.l1 = checkDuplicateShortIdUtils;
        this.l0 = conversation;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS566S0200000_41(DeleteConversationUtil deleteConversationUtil, DeleteConversationUtil deleteConversationUtil2, List<String> list) {
        super(0);
        this.$t = list;
        this.l1 = deleteConversationUtil;
        this.l0 = deleteConversationUtil2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS566S0200000_41(ObjectContainer objectContainer, C14OU c14ou, int i) {
        super(0);
        this.$t = i;
        this.l0 = objectContainer;
        this.l1 = c14ou;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS566S0200000_41(DBServiceImplV4 dBServiceImplV4, C20333714aa c20333714aa, int i) {
        super(0);
        this.$t = i;
        this.l1 = dBServiceImplV4;
        this.l0 = c20333714aa;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS566S0200000_41(DBServiceImplV4 dBServiceImplV4, C20334714ak c20334714ak, int i) {
        super(0);
        this.$t = i;
        this.l1 = dBServiceImplV4;
        this.l0 = c20334714ak;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS566S0200000_41(DBServiceImplV4 dBServiceImplV4, DBServiceImplV4 dBServiceImplV42, ArrayList<C20334614aj> arrayList) {
        super(0);
        this.$t = arrayList;
        this.l1 = dBServiceImplV4;
        this.l0 = dBServiceImplV42;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS566S0200000_41(DBServiceImplV4 dBServiceImplV4, DBServiceImplV4 dBServiceImplV42, List<? extends C20334614aj> list) {
        super(0);
        this.$t = list;
        this.l1 = dBServiceImplV4;
        this.l0 = dBServiceImplV42;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS566S0200000_41(ContainerInfo containerInfo, IBulletContainer iBulletContainer, int i) {
        super(0);
        this.$t = i;
        this.l1 = containerInfo;
        this.l0 = iBulletContainer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS566S0200000_41(ReShowCallback reShowCallback, FrameLayout frameLayout, int i) {
        super(0);
        this.$t = i;
        this.l1 = reShowCallback;
        this.l0 = frameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS566S0200000_41(LuckyDogCounterPendantViewWrapper luckyDogCounterPendantViewWrapper, C1222370ho0 c1222370ho0, int i) {
        super(0);
        this.$t = i;
        this.l1 = luckyDogCounterPendantViewWrapper;
        this.l0 = c1222370ho0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS566S0200000_41(LuckyDogCounterPendantViewWrapper luckyDogCounterPendantViewWrapper, CounterPendantState counterPendantState, int i) {
        super(0);
        this.$t = i;
        this.l1 = luckyDogCounterPendantViewWrapper;
        this.l0 = counterPendantState;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS566S0200000_41(LuckyDogCounterPendantViewWrapper luckyDogCounterPendantViewWrapper, ArrayList arrayList, int i) {
        super(0);
        this.$t = i;
        this.l1 = luckyDogCounterPendantViewWrapper;
        this.l0 = arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS566S0200000_41(JsonObject jsonObject, GiftWallPreRequestManager giftWallPreRequestManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = jsonObject;
        this.l1 = giftWallPreRequestManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS566S0200000_41(NotificationIndicator notificationIndicator, MessageTabDotHelper messageTabDotHelper, int i) {
        super(0);
        this.$t = i;
        this.l0 = notificationIndicator;
        this.l1 = messageTabDotHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS566S0200000_41(NotificationIndicator notificationIndicator, MessageTabDotHelperNew messageTabDotHelperNew, int i) {
        super(0);
        this.$t = i;
        this.l0 = notificationIndicator;
        this.l1 = messageTabDotHelperNew;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS566S0200000_41(List list, List<CSBConversationModel> list2, CSBoxDbProcessor cSBoxDbProcessor) {
        super(0);
        this.$t = cSBoxDbProcessor;
        this.l0 = list;
        this.l1 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS566S0200000_41(List list, List<GetConversationInfoV2RequestBody> list2, GetConversationInfoListForRestoreHandler getConversationInfoListForRestoreHandler) {
        super(0);
        this.$t = getConversationInfoListForRestoreHandler;
        this.l0 = list;
        this.l1 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS566S0200000_41(List list, List<List<String>> list2, ConvReadInfoHelper convReadInfoHelper) {
        super(0);
        this.$t = convReadInfoHelper;
        this.l0 = list;
        this.l1 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS566S0200000_41(Function1 function1, Function1<? super C14UG, Unit> function12, HybridEvent hybridEvent) {
        super(0);
        this.$t = hybridEvent;
        this.l1 = function1;
        this.l0 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS566S0200000_41(Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2, int i) {
        super(0);
        this.$t = i;
        this.l1 = objectRef;
        this.l0 = objectRef2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS566S0200000_41 aLambdaS566S0200000_41) {
        aLambdaS566S0200000_41.invoke$0();
        return Unit.INSTANCE;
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
            default:
                return null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.util.List] */
    public final void invoke$0() {
        Ref.ObjectRef objectRef = (Ref.ObjectRef) this.l1;
        T t2 = objectRef.element;
        T t3 = ((Ref.ObjectRef) this.l0).element;
        if (t2 == t3) {
            objectRef.element = CollectionsKt___CollectionsKt.toMutableList((Collection) t3);
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS566S0200000_41 aLambdaS566S0200000_41) {
        super/*android.widget.Button*/.draw((Canvas) aLambdaS566S0200000_41.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS566S0200000_41 aLambdaS566S0200000_41) {
        super/*android.widget.CheckBox*/.draw((Canvas) aLambdaS566S0200000_41.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS566S0200000_41 aLambdaS566S0200000_41) {
        super/*android.widget.EditText*/.draw((Canvas) aLambdaS566S0200000_41.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS566S0200000_41 aLambdaS566S0200000_41) {
        super/*android.widget.ProgressBar*/.draw((Canvas) aLambdaS566S0200000_41.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS566S0200000_41 aLambdaS566S0200000_41) {
        super/*android.widget.RadioButton*/.dispatchDraw((Canvas) aLambdaS566S0200000_41.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS566S0200000_41 aLambdaS566S0200000_41) {
        super/*android.widget.RadioButton*/.draw((Canvas) aLambdaS566S0200000_41.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS566S0200000_41 aLambdaS566S0200000_41) {
        super/*android.widget.SeekBar*/.draw((Canvas) aLambdaS566S0200000_41.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS566S0200000_41 aLambdaS566S0200000_41) {
        super/*android.widget.TextView*/.draw((Canvas) aLambdaS566S0200000_41.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS566S0200000_41 aLambdaS566S0200000_41) {
        super/*android.widget.ToggleButton*/.draw((Canvas) aLambdaS566S0200000_41.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS566S0200000_41 aLambdaS566S0200000_41) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf((Context) aLambdaS566S0200000_41.l1, (Intent) aLambdaS566S0200000_41.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS566S0200000_41 aLambdaS566S0200000_41) {
        ((Lifecycle) aLambdaS566S0200000_41.l1).addObserver((LifecycleObserver) aLambdaS566S0200000_41.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS566S0200000_41 aLambdaS566S0200000_41) {
        ((Lifecycle) aLambdaS566S0200000_41.l1).removeObserver((LifecycleObserver) aLambdaS566S0200000_41.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS566S0200000_41 aLambdaS566S0200000_41) {
        ((IExtendMsgHandler) aLambdaS566S0200000_41.l0).hackContent((Message) aLambdaS566S0200000_41.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS566S0200000_41 aLambdaS566S0200000_41) {
        ((IExtendMsgHandler) aLambdaS566S0200000_41.l0).onNewMsgNotify((MessageBody) aLambdaS566S0200000_41.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS566S0200000_41 aLambdaS566S0200000_41) {
        ((RollbackMsgListByTimeHandler) aLambdaS566S0200000_41.l1).F3((List) aLambdaS566S0200000_41.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS566S0200000_41 aLambdaS566S0200000_41) {
        SDKManager sDKManager = SDKManager.a;
        IIMSdkModelService iIMSdkModelService = SDKManager.o.getIIMSdkModelService();
        int i = ((StrangerListModelImpl) aLambdaS566S0200000_41.l1).a;
        StrangerQueryType strangerQueryType = (StrangerQueryType) aLambdaS566S0200000_41.l0;
        if (strangerQueryType == null) {
            strangerQueryType = StrangerQueryType.ALL;
        }
        IStrangerListModel iStrangerListModelCreateStrangerListModel = iIMSdkModelService.createStrangerListModel(i, strangerQueryType);
        Intrinsics.checkNotNullExpressionValue(iStrangerListModelCreateStrangerListModel, "createStrangerListModel(...)");
        return iStrangerListModelCreateStrangerListModel;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS566S0200000_41 aLambdaS566S0200000_41) {
        final BaseIMDBHelper baseIMDBHelper = (BaseIMDBHelper) aLambdaS566S0200000_41.l1;
        if (baseIMDBHelper.b) {
            return new LocalDatabaseErrorWCDB2Handler((IMSdkContext) aLambdaS566S0200000_41.l0);
        }
        return new DatabaseErrorHandler() { // from class: com.bytedance.im.core.internal.db.splitdb.BaseIMDBHelper$wcdb2ErrorHandler$2$1
            @Override // com.tencent.wcdb.compat.DatabaseErrorHandler
            public final void onCorruption(SQLiteDatabase sQLiteDatabase) {
                baseIMDBHelper.J3();
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS566S0200000_41 aLambdaS566S0200000_41) {
        return Boolean.valueOf(((BatchGetConversationMemberListHandler) aLambdaS566S0200000_41.l1).O3((List) aLambdaS566S0200000_41.l0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS566S0200000_41 aLambdaS566S0200000_41) {
        return Boolean.valueOf(((GetConversationMemberListHandler) aLambdaS566S0200000_41.l1).M3((ProcessResult) aLambdaS566S0200000_41.l0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS566S0200000_41 aLambdaS566S0200000_41) {
        return Boolean.valueOf(((MarkConversationReadCmdProcessor) aLambdaS566S0200000_41.l1).getIMConversationDaoDelegate().updateConversationRead((Conversation) aLambdaS566S0200000_41.l0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS566S0200000_41 aLambdaS566S0200000_41) {
        Conversation conversation = ((TrustWorthyManager) aLambdaS566S0200000_41.l1).getIMConversationDaoDelegate().getConversation(((Conversation) aLambdaS566S0200000_41.l0).getConversationId());
        if (conversation == null) {
            return (Conversation) aLambdaS566S0200000_41.l0;
        }
        return conversation;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS566S0200000_41 aLambdaS566S0200000_41) {
        return Long.valueOf(((SortOrderCalculator) aLambdaS566S0200000_41.l0).calculate((Conversation) aLambdaS566S0200000_41.l1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS566S0200000_41 aLambdaS566S0200000_41) {
        return Boolean.valueOf(((IMessageFilter) aLambdaS566S0200000_41.l0).filter((Message) aLambdaS566S0200000_41.l1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS566S0200000_41 aLambdaS566S0200000_41) {
        return Boolean.valueOf(((IUnReadGroupOwnerMsgConFilter) aLambdaS566S0200000_41.l1).needQueryFromLocalDB((Conversation) aLambdaS566S0200000_41.l0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS566S0200000_41 aLambdaS566S0200000_41) {
        ((AspectWrapper) aLambdaS566S0200000_41.l1).getBridge().interceptBuildLocalConversation((Conversation) aLambdaS566S0200000_41.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS566S0200000_41 aLambdaS566S0200000_41) {
        return Boolean.valueOf(((SortOrderCalculator) aLambdaS566S0200000_41.l0).needCalculate((Message) aLambdaS566S0200000_41.l1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS566S0200000_41 aLambdaS566S0200000_41) {
        InterfaceC20369714gO iMConversationKvDaoDelegate = ((CheckDuplicateShortIdUtils) aLambdaS566S0200000_41.l1).getIMConversationKvDaoDelegate();
        String conversationId = ((Conversation) aLambdaS566S0200000_41.l0).getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        iMConversationKvDaoDelegate.insertOrUpdate(conversationId, "has_check_duplicate_short_id", ProfileManager.VERSION);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS566S0200000_41 aLambdaS566S0200000_41) {
        return Boolean.valueOf(((DeleteConversationUtil) aLambdaS566S0200000_41.l1).j3((List) aLambdaS566S0200000_41.l0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS566S0200000_41 aLambdaS566S0200000_41) {
        ((DBServiceImplV4) aLambdaS566S0200000_41.l1).LJLJLJ().LJIIIZ((C20333714aa) aLambdaS566S0200000_41.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS566S0200000_41 aLambdaS566S0200000_41) {
        ((InterfaceC20332914aS) ((DBServiceImplV4) aLambdaS566S0200000_41.l1).g.getValue()).LIZ((List) aLambdaS566S0200000_41.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS566S0200000_41 aLambdaS566S0200000_41) {
        return Long.valueOf(((DBServiceImplV4) aLambdaS566S0200000_41.l1).LJLJLLL().LJIIJ((C20334714ak) aLambdaS566S0200000_41.l0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS566S0200000_41 aLambdaS566S0200000_41) {
        ((DBServiceImplV4) aLambdaS566S0200000_41.l1).LJLJLLL().insert((List) aLambdaS566S0200000_41.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS566S0200000_41 aLambdaS566S0200000_41) {
        return ((DBServiceImplV4) aLambdaS566S0200000_41.l1).LJJJIL().LJIIIIZZ((List) aLambdaS566S0200000_41.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS566S0200000_41 aLambdaS566S0200000_41) {
        ((ArrayList) ((LuckyDogContainerService) aLambdaS566S0200000_41.l1).b).add((ILuckyDogContainerLifeCycleListener) aLambdaS566S0200000_41.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS566S0200000_41 aLambdaS566S0200000_41) {
        ((ArrayList) ((LuckyDogContainerService) aLambdaS566S0200000_41.l1).b).remove((ILuckyDogContainerLifeCycleListener) aLambdaS566S0200000_41.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS566S0200000_41 aLambdaS566S0200000_41) {
        ObjectContainer objectContainer = (ObjectContainer) aLambdaS566S0200000_41.l0;
        Class<?> cls = ((C14OU) aLambdaS566S0200000_41.l1).LIZ;
        objectContainer.getClass();
        objectContainer.LIZ(new C550301yU(null, cls));
        List<Class<? extends InterfaceC383470Ety>> list = ((C14OU) aLambdaS566S0200000_41.l1).LIZIZ;
        ObjectContainer objectContainer2 = (ObjectContainer) aLambdaS566S0200000_41.l0;
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            Class cls2 = (Class) it.next();
            objectContainer2.getClass();
            objectContainer2.LIZ(new C550301yU(null, cls2));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS566S0200000_41 aLambdaS566S0200000_41) {
        ObjectContainer objectContainer = (ObjectContainer) aLambdaS566S0200000_41.l0;
        Class<?> cls = ((C14OU) aLambdaS566S0200000_41.l1).LIZ;
        objectContainer.getClass();
        objectContainer.LJIILLIIL(new C550301yU(null, cls));
        List<Class<? extends InterfaceC383470Ety>> list = ((C14OU) aLambdaS566S0200000_41.l1).LIZIZ;
        ObjectContainer objectContainer2 = (ObjectContainer) aLambdaS566S0200000_41.l0;
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            Class cls2 = (Class) it.next();
            objectContainer2.getClass();
            objectContainer2.LJIILLIIL(new C550301yU(null, cls2));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS566S0200000_41 aLambdaS566S0200000_41) {
        ArrayList arrayList = new ArrayList();
        C14PA c14pa = (C14PA) aLambdaS566S0200000_41.l0;
        C15YU c15yu = (C15YU) aLambdaS566S0200000_41.l1;
        long jLIZLLL = c14pa.LIZLLL();
        long jLIZJ = c14pa.LIZJ();
        if (jLIZLLL <= jLIZJ) {
            while (true) {
                arrayList.add(C15YV.LIZ(jLIZLLL, c15yu.LIZ));
                if (jLIZLLL == jLIZJ) {
                    break;
                }
                jLIZLLL++;
            }
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS566S0200000_41 aLambdaS566S0200000_41) {
        List<Long> listLIZ = ((C14PA) aLambdaS566S0200000_41.l0).LIZ();
        if (listLIZ != null) {
            C15YU c15yu = (C15YU) aLambdaS566S0200000_41.l1;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZ, 10));
            Iterator<T> it = listLIZ.iterator();
            while (it.hasNext()) {
                arrayList.add(C15YV.LIZ(((Number) it.next()).longValue(), c15yu.LIZ));
            }
            return arrayList;
        }
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS566S0200000_41 aLambdaS566S0200000_41) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unknownInfo = ");
        sb.append((UnknownPageInfo) aLambdaS566S0200000_41.l1);
        sb.append(", pausedInfo = ");
        sb.append((C2303881Ezv) aLambdaS566S0200000_41.l0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS566S0200000_41 aLambdaS566S0200000_41) {
        ConversationListKvQuery conversationListKvQuery = (ConversationListKvQuery) aLambdaS566S0200000_41.l1;
        QueryConversationListParam queryConversationListParam = (QueryConversationListParam) aLambdaS566S0200000_41.l0;
        conversationListKvQuery.getClass();
        ConversationCoreInfoQueryResult conversationCoreInfoQueryResult = queryConversationListParam.LIZIZ;
        if (conversationCoreInfoQueryResult != null && ImSdkConversationExtOpAB.LIZ(conversationListKvQuery.imSdkContext)) {
            Map<String, Pair<Map<String, String>, Map<String, Long>>> mapC3 = conversationListKvQuery.g3().C3(conversationCoreInfoQueryResult.LIZJ);
            new ConversationCoreDaoUtils(conversationListKvQuery.imSdkContext).g3(conversationCoreInfoQueryResult.LIZJ, conversationCoreInfoQueryResult.LIZLLL, conversationCoreInfoQueryResult.LIZ, conversationCoreInfoQueryResult.LIZIZ, mapC3);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS566S0200000_41 aLambdaS566S0200000_41) {
        ConversationListKvQuery conversationListKvQuery = (ConversationListKvQuery) aLambdaS566S0200000_41.l1;
        QueryConversationListParam queryConversationListParam = (QueryConversationListParam) aLambdaS566S0200000_41.l0;
        conversationListKvQuery.getClass();
        ConversationSettingInfoQueryResult conversationSettingInfoQueryResult = queryConversationListParam.LIZJ;
        if (conversationSettingInfoQueryResult != null && ImSdkConversationExtOpAB.LIZ(conversationListKvQuery.imSdkContext)) {
            Map<String, Pair<Map<String, String>, Map<String, Long>>> mapC3 = conversationListKvQuery.h3().C3(conversationSettingInfoQueryResult.LIZJ);
            new ConversationSettingDaoUtils(conversationListKvQuery.imSdkContext).g3(conversationSettingInfoQueryResult.LIZJ, conversationSettingInfoQueryResult.LIZLLL, conversationSettingInfoQueryResult.LIZ, conversationSettingInfoQueryResult.LIZIZ, mapC3);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS566S0200000_41 aLambdaS566S0200000_41) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isHybridContainer = ");
        sb.append(((C20299314Oe) aLambdaS566S0200000_41.l0).LIZJ);
        sb.append(", unknownInfo = ");
        sb.append((UnknownPageInfo) aLambdaS566S0200000_41.l1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS566S0200000_41 aLambdaS566S0200000_41) {
        final IMConvDBHelper iMConvDBHelper = (IMConvDBHelper) aLambdaS566S0200000_41.l1;
        final ISQLiteDatabase iWritableDatabase = ((IOpenHelper) aLambdaS566S0200000_41.l0).getIWritableDatabase();
        iMConvDBHelper.getClass();
        if (iWritableDatabase != null && iWritableDatabase.isOpen()) {
            iMConvDBHelper.executeDelay("fixDuplicateConvMemberIfNeedInner", new ITaskRunnable() { // from class: com.bytedance.im.core.internal.db.splitdb.IMConvDBHelper$fixDuplicateConvMemberIfNeedInner$1
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    final IMConvDBHelper iMConvDBHelper2 = iMConvDBHelper;
                    ISQLiteDatabase iSQLiteDatabase = iWritableDatabase;
                    iMConvDBHelper2.getClass();
                    if (iSQLiteDatabase.isOpen() && iMConvDBHelper2.getSPUtils().W3()) {
                        String key = SplitDbIMConversationMemberDao.DBConversationMemberColumn.COLUMN_CONVERSATION_ID.getKey();
                        String key2 = SplitDbIMConversationMemberDao.DBConversationMemberColumn.COLUMN_USER_ID.getKey();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("DELETE FROM ");
                        sb.append("participant");
                        sb.append(" WHERE rowid NOT IN (SELECT max(rowid) FROM ");
                        sb.append("participant");
                        sb.append(" GROUP BY ");
                        sb.append(key);
                        sb.append(", ");
                        sb.append(key2);
                        sb.append(')');
                        String strRelease = StringBuilderCache.release(sb);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("DROP INDEX IF EXISTS ");
                        sb2.append("participant_conversation_user_index");
                        String strRelease2 = StringBuilderCache.release(sb2);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("CREATE UNIQUE INDEX ");
                        sb3.append("participant_conversation_user_index");
                        sb3.append(" ON ");
                        sb3.append("participant");
                        sb3.append('(');
                        sb3.append(key);
                        sb3.append(", ");
                        sb3.append(key2);
                        sb3.append(')');
                        String strRelease3 = StringBuilderCache.release(sb3);
                        try {
                            iSQLiteDatabase.beginTransactionNonExclusive();
                            iSQLiteDatabase.execSQL(strRelease);
                            iSQLiteDatabase.execSQL(strRelease2);
                            iSQLiteDatabase.execSQL(strRelease3);
                            iSQLiteDatabase.setTransactionSuccessful();
                            iMConvDBHelper2.getSPUtils().L4(false);
                        } catch (Throwable th) {
                            try {
                                CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.imc7", "fixDuplicateConvMemberIfNeed", "java/lang/Throwable", ProfileManager.VERSION);
                                iMConvDBHelper2.loge("fixDuplicateConvMemberIfNeed", th);
                                final int version = iSQLiteDatabase.getVersion();
                                iMConvDBHelper2.execute("fixDuplicateConvMemberIfNeed", new ITaskRunnable() { // from class: com.bytedance.im.core.internal.db.splitdb.IMConvDBHelper$fixDuplicateConvMemberIfNeed$3
                                    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                                    public final Object LJLJLLL() {
                                        TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(iMConvDBHelper2.imSdkContext);
                                        teaEventMonitorBuilder.LIZ = "im_sdk_fatal_event";
                                        teaEventMonitorBuilder.LIZ("fixDuplicateConvMemberIfNeed", Scene.SCENE_SERVICE);
                                        teaEventMonitorBuilder.LIZ(Integer.valueOf(version), "old_db_version");
                                        teaEventMonitorBuilder.LIZ(Integer.valueOf(version), "new_db_version");
                                        teaEventMonitorBuilder.LIZ(th.getMessage(), "error_msg");
                                        teaEventMonitorBuilder.LIZ(IMMonitor.LIZ(th), "error_stack");
                                        teaEventMonitorBuilder.LJFF();
                                        return Unit.INSTANCE;
                                    }
                                });
                            } catch (Throwable th2) {
                                try {
                                    iSQLiteDatabase.endTransaction();
                                    throw th2;
                                } finally {
                                    CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.imc7", "fixDuplicateConvMemberIfNeed", "java/lang/Throwable", ProfileManager.VERSION);
                                }
                            }
                        }
                        try {
                            iSQLiteDatabase.endTransaction();
                        } catch (Throwable th3) {
                        }
                    }
                    return Unit.INSTANCE;
                }
            }, null, TimeUnit.SECONDS.toMillis(30L));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS566S0200000_41 aLambdaS566S0200000_41) {
        final IMConvDBHelper iMConvDBHelper = (IMConvDBHelper) aLambdaS566S0200000_41.l1;
        final ISQLiteDatabase iWritableDatabase = ((IOpenHelper) aLambdaS566S0200000_41.l0).getIWritableDatabase();
        iMConvDBHelper.getClass();
        if (iWritableDatabase != null && iWritableDatabase.isOpen()) {
            iMConvDBHelper.executeDelay("rollbackFixDuplicateConvMemberIfNeedInner", new ITaskRunnable() { // from class: com.bytedance.im.core.internal.db.splitdb.IMConvDBHelper$rollbackFixDuplicateConvMemberIfNeedInner$1
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    final IMConvDBHelper iMConvDBHelper2 = iMConvDBHelper;
                    ISQLiteDatabase iSQLiteDatabase = iWritableDatabase;
                    iMConvDBHelper2.getClass();
                    if (iSQLiteDatabase.isOpen() && !iMConvDBHelper2.getSPUtils().W3()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("DROP INDEX IF EXISTS ");
                        sb.append("participant_conversation_user_index");
                        String strRelease = StringBuilderCache.release(sb);
                        try {
                            iSQLiteDatabase.beginTransactionNonExclusive();
                            iSQLiteDatabase.execSQL(strRelease);
                            iSQLiteDatabase.setTransactionSuccessful();
                            iMConvDBHelper2.getSPUtils().L4(true);
                        } catch (Throwable th) {
                            try {
                                CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.imc7", "rollbackFixDuplicateConvMemberIfNeed", "java/lang/Throwable", ProfileManager.VERSION);
                                iMConvDBHelper2.loge("rollbackFixDuplicateConvMemberIfNeed", th);
                                final int version = iSQLiteDatabase.getVersion();
                                iMConvDBHelper2.execute("rollbackFixDuplicateConvMemberIfNeed", new ITaskRunnable() { // from class: com.bytedance.im.core.internal.db.splitdb.IMConvDBHelper$rollbackFixDuplicateConvMemberIfNeed$1
                                    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                                    public final Object LJLJLLL() {
                                        TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(iMConvDBHelper2.imSdkContext);
                                        teaEventMonitorBuilder.LIZ = "im_sdk_fatal_event";
                                        teaEventMonitorBuilder.LIZ("rollbackFixDuplicateConvMemberIfNeed", Scene.SCENE_SERVICE);
                                        teaEventMonitorBuilder.LIZ(Integer.valueOf(version), "old_db_version");
                                        teaEventMonitorBuilder.LIZ(Integer.valueOf(version), "new_db_version");
                                        teaEventMonitorBuilder.LIZ(th.getMessage(), "error_msg");
                                        teaEventMonitorBuilder.LIZ(IMMonitor.LIZ(th), "error_stack");
                                        teaEventMonitorBuilder.LJFF();
                                        return Unit.INSTANCE;
                                    }
                                });
                            } catch (Throwable th2) {
                                try {
                                    iSQLiteDatabase.endTransaction();
                                    throw th2;
                                } finally {
                                    CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.imc7", "rollbackFixDuplicateConvMemberIfNeed", "java/lang/Throwable", ProfileManager.VERSION);
                                }
                            }
                        }
                        try {
                            iSQLiteDatabase.endTransaction();
                        } catch (Throwable th3) {
                        }
                    }
                    return Unit.INSTANCE;
                }
            }, null, TimeUnit.SECONDS.toMillis(30L));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS566S0200000_41 aLambdaS566S0200000_41) {
        ((ClearDeletedConvListHandler) aLambdaS566S0200000_41.l1).f.decrementAndGet();
        ClearDeletedConvListHandler clearDeletedConvListHandler = (ClearDeletedConvListHandler) aLambdaS566S0200000_41.l1;
        List<DeletedConversationBasicInfo> list = (List) aLambdaS566S0200000_41.l0;
        clearDeletedConvListHandler.getClass();
        RequestBody.Builder builder = new RequestBody.Builder();
        ClearDeletedConversationRequestBody.Builder builder2 = new ClearDeletedConversationRequestBody.Builder();
        builder2.conversations(list);
        builder.clear_deleted_conversation_body(builder2.build());
        clearDeletedConvListHandler.B3(1, builder.build(), new Object[0]);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS566S0200000_41 aLambdaS566S0200000_41) {
        RequestBody.Builder builder = new RequestBody.Builder();
        builder.get_conversation_info_list_v2_body(new GetConversationInfoListV2RequestBody((List) aLambdaS566S0200000_41.l0));
        ((GetConversationInfoListForRestoreHandler) aLambdaS566S0200000_41.l1).B3(1, builder.build(), new Object[0]);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS566S0200000_41 aLambdaS566S0200000_41) {
        CommandMessageHandler commandMessageHandler = ((CommandMessageCompensateUtils) aLambdaS566S0200000_41.l1).getCommandMessageHandler();
        MessageBody messageBody = (MessageBody) aLambdaS566S0200000_41.l0;
        commandMessageHandler.getClass();
        C20364414fX c20364414fX = new C20364414fX(commandMessageHandler, messageBody);
        DbType dbType = DbType.SINGLE;
        DbExePriority dbExePriority = DbExePriority.HIGH;
        return Boolean.valueOf(((Boolean) commandMessageHandler.l3("UpdateMinIndexCmd", c20364414fX)).booleanValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS566S0200000_41 aLambdaS566S0200000_41) {
        final Looper looperI3 = ((RetryMessageCenter) aLambdaS566S0200000_41.l1).getExecutorFactory().i3();
        if (looperI3 == null) {
            return null;
        }
        final IMSdkContext iMSdkContext = (IMSdkContext) aLambdaS566S0200000_41.l0;
        final RetryMessageCenter retryMessageCenter = (RetryMessageCenter) aLambdaS566S0200000_41.l1;
        TransmitHandler transmitHandler = new TransmitHandler(looperI3) { // from class: com.bytedance.im.core.internal.mi.RetryMessageCenter$mHandler$2$1
            @Override // android.os.Handler
            public final void handleMessage(android.os.Message msg) {
                try {
                    StackCarrier.replay(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    QmiHandler.removeMessages2(this, 1);
                    iMSdkContext.getIMLogInternal().i("handleMessage");
                    Executor executorLLIIIZ = iMSdkContext.LJFF().LLIIIZ();
                    final RetryMessageCenter retryMessageCenter2 = retryMessageCenter;
                    executorLLIIIZ.execute(new Runnable() { // from class: com.bytedance.im.core.internal.mi.RetryMessageCenter$mHandler$2$1$handleMessage$1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            retryMessageCenter2.m3();
                        }
                    });
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "RetryMessageCenter$mHandler$2_invoke");
        return (RetryMessageCenter$mHandler$2$1) transmitHandler;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS566S0200000_41 aLambdaS566S0200000_41) {
        for (List<String> list : (List) aLambdaS566S0200000_41.l0) {
            ConvReadInfoHelper convReadInfoHelper = (ConvReadInfoHelper) aLambdaS566S0200000_41.l1;
            convReadInfoHelper.a.putAll(convReadInfoHelper.getIMConversationMemberReadDaoDelegate().loadConList(list));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS566S0200000_41 aLambdaS566S0200000_41) {
        boolean z = false;
        try {
            if (((DBServiceImplV4) aLambdaS566S0200000_41.l1).LJLJLJ().delete((List) aLambdaS566S0200000_41.l0) > 0) {
                z = true;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sy.v4.presistence.DBServiceImplV4$deleteSyncLog$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            C20329214Zr.LIZJ().ensureNotReachHere(e, "execute sql failed when deleteSyncLog");
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS566S0200000_41 aLambdaS566S0200000_41) {
        ILuckyDogTaskConfig luckyDogTaskImpl;
        LuckyDogTaskManager luckyDogTaskManager = LuckyDogTaskManager.INSTANCE;
        FrameLayout frameLayout = (FrameLayout) aLambdaS566S0200000_41.l0;
        ReShowCallback reShowCallback = (ReShowCallback) aLambdaS566S0200000_41.l1;
        FrameLayout.LayoutParams layoutParams = reShowCallback.LIZIZ;
        int i = reShowCallback.LIZJ;
        PendantStyle pendantStyle = reShowCallback.LIZLLL;
        luckyDogTaskManager.getClass();
        if (frameLayout != null && (luckyDogTaskImpl = DependManager.getLuckyDogTaskImpl()) != null) {
            luckyDogTaskImpl.showPendantInFrameLayout(frameLayout, layoutParams, i, pendantStyle);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS566S0200000_41 aLambdaS566S0200000_41) {
        AbstractC20489414zh abstractC20489414zh;
        LuckyDogCounterPendantViewWrapper luckyDogCounterPendantViewWrapper = (LuckyDogCounterPendantViewWrapper) aLambdaS566S0200000_41.l1;
        ArrayList arrayList = (ArrayList) aLambdaS566S0200000_41.l0;
        luckyDogCounterPendantViewWrapper.LJIIL(null);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (luckyDogCounterPendantViewWrapper.e.get(next) != null && (abstractC20489414zh = luckyDogCounterPendantViewWrapper.e.get(next)) != null) {
                abstractC20489414zh.setVisibility(8);
            }
        }
        ((LuckyDogCounterPendantViewWrapper) aLambdaS566S0200000_41.l1).e.clear();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS566S0200000_41 aLambdaS566S0200000_41) {
        ActivityResultCaller fragment = ((InterfaceC20463314vU) ((Activity) aLambdaS566S0200000_41.l0)).getFragment();
        Intrinsics.checkNotNull(fragment, "null cannot be cast to non-null type com.ss.android.ugc.aweme.notification.IGeneralNotificationFragment");
        C15AU adapter = ((InterfaceC20463214vT) fragment).getAdapter();
        if (adapter != null) {
            adapter.setData((List) aLambdaS566S0200000_41.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS566S0200000_41 aLambdaS566S0200000_41) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(((ViewGroup) aLambdaS566S0200000_41.l0).getContext()), ((GeneralNoticeBottomTabUI) aLambdaS566S0200000_41.l1).layoutResource(), (ViewGroup) aLambdaS566S0200000_41.l0, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS566S0200000_41 aLambdaS566S0200000_41) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(((ViewGroup) aLambdaS566S0200000_41.l0).getContext()), ((GeneralNoticeContentUI) aLambdaS566S0200000_41.l1).layoutResource(), (ViewGroup) aLambdaS566S0200000_41.l0, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS566S0200000_41 aLambdaS566S0200000_41) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(((ViewGroup) aLambdaS566S0200000_41.l0).getContext()), ((GeneralNoticeTitleUI) aLambdaS566S0200000_41.l1).layoutResource(), (ViewGroup) aLambdaS566S0200000_41.l0, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS566S0200000_41 aLambdaS566S0200000_41) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(((ViewGroup) aLambdaS566S0200000_41.l0).getContext()), ((GeneralNoticeTopBusinessTabUI) aLambdaS566S0200000_41.l1).layoutResource(), (ViewGroup) aLambdaS566S0200000_41.l0, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS566S0200000_41 aLambdaS566S0200000_41) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(((ViewGroup) aLambdaS566S0200000_41.l0).getContext()), ((GeneralNoticeTypeListUI) aLambdaS566S0200000_41.l1).layoutResource(), (ViewGroup) aLambdaS566S0200000_41.l0, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS566S0200000_41 aLambdaS566S0200000_41) {
        List<Long> listLIZ = ((C14P9) aLambdaS566S0200000_41.l0).LIZ();
        if (listLIZ != null) {
            C15YU c15yu = (C15YU) aLambdaS566S0200000_41.l1;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZ, 10));
            Iterator<T> it = listLIZ.iterator();
            while (it.hasNext()) {
                arrayList.add(C15YV.LIZ(((Number) it.next()).longValue(), c15yu.LIZ));
            }
            return arrayList;
        }
        return new ArrayList();
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS566S0200000_41 aLambdaS566S0200000_41) {
        try {
            ((InterfaceC20332914aS) ((DBServiceImplV4) aLambdaS566S0200000_41.l1).g.getValue()).LIZJ((ArrayList) aLambdaS566S0200000_41.l0);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sy.v4.presistence.DBServiceImplV4$insertHistorySyncLog$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            C20332614aP.LIZIZ(Intrinsics.stringPlus(((DBServiceImplV4) aLambdaS566S0200000_41.l1).b, Log.getStackTraceString(th)));
            C20331914aI.LIZLLL(th, Intrinsics.stringPlus("insertHistorySyncLog failed, error: ", Log.getStackTraceString(th)));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS566S0200000_41 aLambdaS566S0200000_41) {
        if (((GiftWallPreRequestManager) aLambdaS566S0200000_41.l1).g.LIZIZ()) {
            JsonArray asJsonArray = ((JsonObject) aLambdaS566S0200000_41.l0).getAsJsonArray("rare_gifts");
            Intrinsics.checkNotNull(asJsonArray);
            GiftWallPreRequestManager giftWallPreRequestManager = (GiftWallPreRequestManager) aLambdaS566S0200000_41.l1;
            Iterator<JsonElement> it = asJsonArray.iterator();
            while (it.hasNext()) {
                JsonObject asJsonObject = it.next().getAsJsonObject().get("gift_item").getAsJsonObject().get("gift").getAsJsonObject().get("image").getAsJsonObject();
                Intrinsics.checkNotNull(asJsonObject);
                giftWallPreRequestManager.getClass();
                GiftWallPreRequestManager.LJIIIIZZ(asJsonObject, "~tplv-obj.png");
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS566S0200000_41 aLambdaS566S0200000_41) {
        List<C20334314ag> arrayList;
        boolean z;
        try {
            InterfaceC20337114b8 interfaceC20337114b8LJJJIL = ((DBServiceImplV4) aLambdaS566S0200000_41.l1).LJJJIL();
            String str = ((C20328414Zj) aLambdaS566S0200000_41.l0).LIZ;
            Intrinsics.checkNotNullExpressionValue(str, "deviceInfo.did");
            arrayList = interfaceC20337114b8LJJJIL.LJFF(str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sy.v4.presistence.DBServiceImplV4$queryLocalSyncCursorInfoWithDeviceInfo$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            C20332614aP.LIZIZ(Intrinsics.stringPlus(((DBServiceImplV4) aLambdaS566S0200000_41.l1).b, Log.getStackTraceString(th)));
            C20331914aI.LIZLLL(th, "exception when queryLocalSyncCursorInfo");
            arrayList = new ArrayList<>();
        }
        C20328414Zj c20328414Zj = (C20328414Zj) aLambdaS566S0200000_41.l0;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            C20334314ag c20334314ag = (C20334314ag) obj;
            if (c20334314ag.LJ != Bucket.Device && !C966030b8Y.LIZ(c20334314ag.LIZJ, c20328414Zj.LIZIZ)) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS566S0200000_41 aLambdaS566S0200000_41) throws JSONException {
        long jLongValue;
        String str;
        Activity activity = (Activity) aLambdaS566S0200000_41.l0;
        Long lLJII = ((LuckyActivationTask) aLambdaS566S0200000_41.l1).LJII();
        if (lLJII != null) {
            jLongValue = lLJII.longValue();
        } else {
            jLongValue = 0;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new AwardDialogLucky(activity, new C1758220vkH(jLongValue, 1), new LuckyActivationTask$showAwardDialog$$inlined$let$lambda$1$1(aLambdaS566S0200000_41), null));
        LuckyActivationTask luckyActivationTask = (LuckyActivationTask) aLambdaS566S0200000_41.l1;
        luckyActivationTask.getClass();
        UIExtKt.ensureMainThread(new ALambdaS872S0100000_41(luckyActivationTask, 126));
        C14R7 c14r7 = ((LuckyActivationTask) aLambdaS566S0200000_41.l1).LIZJ;
        if (c14r7 != null) {
            str = c14r7.LIZJ;
        } else {
            str = null;
        }
        C150H.LIZIZ(str, PopupType.AWARD);
        ((LuckyActivationTask) aLambdaS566S0200000_41.l1).LJIL(true);
        JSONObject jSONObjectLJIIJJI = ((LuckyActivationTask) aLambdaS566S0200000_41.l1).LJIIJJI("reward_pop", "");
        jSONObjectLJIIJJI.put("params_for_activity", "ug_activity");
        LuckyDogAppLog.onAppLogEvent("dplan_task_show", jSONObjectLJIIJJI);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS566S0200000_41 aLambdaS566S0200000_41) {
        FrameLayout frameLayoutLJ;
        AbstractC20489414zh abstractC20489414zh;
        Activity topActivity = LifecycleSDK.getTopActivity();
        if (topActivity != null) {
            C1222370ho0 c1222370ho0 = (C1222370ho0) aLambdaS566S0200000_41.l0;
            if (c1222370ho0 != null) {
                frameLayoutLJ = c1222370ho0.LIZ;
            } else {
                frameLayoutLJ = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("hidePendant() 宿主自己设置的父布局 : ");
            sb.append(frameLayoutLJ);
            sb.append(", activity = ");
            sb.append(topActivity.getClass().getSimpleName());
            LuckyDogLogger.i("LuckyDogPendantViewWrapper", StringBuilderCache.release(sb));
            if (frameLayoutLJ == null && (frameLayoutLJ = ((LuckyDogCounterPendantViewWrapper) aLambdaS566S0200000_41.l1).LJ(topActivity)) == null) {
                LuckyDogLogger.e("LuckyDogPendantViewWrapper", "hidePendant() rootView为空了");
            } else {
                LuckyDogCounterPendantViewWrapper luckyDogCounterPendantViewWrapper = (LuckyDogCounterPendantViewWrapper) aLambdaS566S0200000_41.l1;
                if (luckyDogCounterPendantViewWrapper.e.get(frameLayoutLJ) != null && (abstractC20489414zh = luckyDogCounterPendantViewWrapper.e.get(frameLayoutLJ)) != null) {
                    abstractC20489414zh.setVisibility(8);
                }
            }
        } else {
            LuckyDogLogger.e("LuckyDogPendantViewWrapper", "hidePendant() topActivity为null");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS566S0200000_41 aLambdaS566S0200000_41) {
        JsonArray asJsonArray = ((JsonObject) aLambdaS566S0200000_41.l0).getAsJsonArray("lighted_items");
        Intrinsics.checkNotNull(asJsonArray);
        GiftWallPreRequestManager giftWallPreRequestManager = (GiftWallPreRequestManager) aLambdaS566S0200000_41.l1;
        Iterator<JsonElement> it = asJsonArray.iterator();
        int i = 0;
        while (it.hasNext()) {
            JsonElement next = it.next();
            if (i < 12) {
                Intrinsics.checkNotNull(next);
                giftWallPreRequestManager.getClass();
                String strLJIIIZ = GiftWallPreRequestManager.LJIIIZ(next);
                if (strLJIIIZ != null && strLJIIIZ.length() > 0) {
                    i++;
                    giftWallPreRequestManager.LJIIJ(strLJIIIZ);
                }
            }
        }
        JsonArray asJsonArray2 = ((JsonObject) aLambdaS566S0200000_41.l0).getAsJsonArray("unlighted_items");
        Intrinsics.checkNotNull(asJsonArray2);
        GiftWallPreRequestManager giftWallPreRequestManager2 = (GiftWallPreRequestManager) aLambdaS566S0200000_41.l1;
        Iterator<JsonElement> it2 = asJsonArray2.iterator();
        while (it2.hasNext()) {
            JsonElement next2 = it2.next();
            if (i < 12) {
                Intrinsics.checkNotNull(next2);
                giftWallPreRequestManager2.getClass();
                String strLJIIIZ2 = GiftWallPreRequestManager.LJIIIZ(next2);
                if (strLJIIIZ2 != null && strLJIIIZ2.length() > 0) {
                    i++;
                    giftWallPreRequestManager2.LJIIJ(strLJIIIZ2);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS566S0200000_41 aLambdaS566S0200000_41) {
        GeneralNoticeCacheManager generalNoticeCacheManager = (GeneralNoticeCacheManager) aLambdaS566S0200000_41.l1;
        List<C20461914vG> list = (List) aLambdaS566S0200000_41.l0;
        synchronized (generalNoticeCacheManager) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            ArrayList arrayList = new ArrayList();
            for (C20461914vG c20461914vG : list) {
                C20460314v0 c20460314v0 = C20460314v0.LJIIIIZZ;
                List<Integer> listLIZLLL = c20461914vG.LIZLLL();
                Intrinsics.checkNotNull(listLIZLLL);
                int iIntValue = listLIZLLL.get(0).intValue();
                String strLJFF = c20461914vG.LJFF();
                long jLIZJ = c20461914vG.LIZJ();
                String strLJIIIZ = c20461914vG.LJIIIZ();
                String strLJ = c20461914vG.LJ();
                if (strLJFF != null && strLJIIIZ != null) {
                    C20460314v0 c20460314v02 = new C20460314v0(iIntValue, jLIZJ, strLJFF, strLJIIIZ);
                    c20460314v02.LJI = strLJ;
                    arrayList.add(c20460314v02);
                }
            }
            generalNoticeCacheManager.LJ(jElapsedRealtime, arrayList);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS566S0200000_41 aLambdaS566S0200000_41) {
        Object objCreateFailure;
        String bid;
        C14UH c14uh = C14UH.LIZLLL;
        HybridEvent hybridEvent = (HybridEvent) aLambdaS566S0200000_41.l0;
        try {
            if ((hybridEvent instanceof CustomEvent) && (bid = ((CustomEvent) hybridEvent).getCustomInfo().getBid()) != null && bid.length() != 0 && !Intrinsics.areEqual(((CustomEvent) hybridEvent).getCustomInfo().getBid(), BidInfo.DEFAULT)) {
                String bid2 = ((CustomEvent) hybridEvent).getCustomInfo().getBid();
                Intrinsics.checkNotNullExpressionValue(bid2, "bid");
                objCreateFailure = new C14UG(bid2, "custom_bid");
            } else {
                List<String> listLIZ = hybridEvent.LIZ();
                int size = listLIZ.size();
                if (size != 1) {
                    if (size != 2) {
                        objCreateFailure = c14uh.LIZIZ;
                    } else {
                        objCreateFailure = c14uh.LIZ(listLIZ.get(0), listLIZ.get(1));
                    }
                } else {
                    objCreateFailure = c14uh.LIZ(listLIZ.get(0), "");
                }
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mon1.uti.HybridBidFinder$findBid$r$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            objCreateFailure = C14UH.LIZLLL.LIZIZ;
        }
        ((Function1) aLambdaS566S0200000_41.l1).invoke(objCreateFailure);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS566S0200000_41 aLambdaS566S0200000_41) {
        String conversationId;
        boolean z;
        SplitDbIMMsgDao splitDbIMMsgDaoS3 = ((IMMsgDaoSplitDelegate) aLambdaS566S0200000_41.l1).s3();
        Message message = (Message) aLambdaS566S0200000_41.l0;
        splitDbIMMsgDaoS3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (message != null) {
            conversationId = message.getConversationId();
        } else {
            conversationId = null;
        }
        if (conversationId != null && conversationId.length() != 0 && !message.invalid()) {
            splitDbIMMsgDaoS3.getAspectWrapper().LLLZIIL(message, "SplitDbIMMsgDao.insertMessage");
            splitDbIMMsgDaoS3.getSendMsgCache().checkUpdate(message);
            splitDbIMMsgDaoS3.F3(message);
            splitDbIMMsgDaoS3.E3(message);
            long jF3 = IMMessageDBProxy.F3(splitDbIMMsgDaoS3.getIMMessageDBProxy(), conversationId, splitDbIMMsgDaoS3.getIMMessageDBProxy().C3(conversationId), splitDbIMMsgDaoS3.D3(message));
            message.setRowId(jF3);
            if (jF3 >= 0) {
                z = true;
            } else {
                z = false;
            }
            splitDbIMMsgDaoS3.getReportManager().reportDBCost("SplitDbIMMsgDao.insertMessage(Message)", jCurrentTimeMillis);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("svrId: ");
            sb.append(message.getMsgId());
            sb.append(", uuid: ");
            sb.append(message.getUuid());
            sb.append(", result: ");
            sb.append(z);
            splitDbIMMsgDaoS3.logDbFlow(StringBuilderCache.release(sb));
            if (z) {
                ((IMMsgDaoSplitDelegate) aLambdaS566S0200000_41.l1).r3().upsert((Message) aLambdaS566S0200000_41.l0);
                Map<String, List<LocalPropertyItem>> propertyItemListMap = ((Message) aLambdaS566S0200000_41.l0).getPropertyItemListMap();
                if (propertyItemListMap != null && !propertyItemListMap.isEmpty()) {
                    ((IMMsgDaoSplitDelegate) aLambdaS566S0200000_41.l1).u3().updateMessageProperty((Message) aLambdaS566S0200000_41.l0);
                }
                if (((Message) aLambdaS566S0200000_41.l0).getAttachments() != null) {
                    ((IMMsgDaoSplitDelegate) aLambdaS566S0200000_41.l1).l3().y3(((Message) aLambdaS566S0200000_41.l0).getConversationId(), ((Message) aLambdaS566S0200000_41.l0).getAttachments());
                }
            }
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS566S0200000_41 aLambdaS566S0200000_41) {
        if (((GiftWallPreRequestManager) aLambdaS566S0200000_41.l1).g.LIZIZ()) {
            JsonArray asJsonArray = ((JsonObject) aLambdaS566S0200000_41.l0).getAsJsonArray("lighted_items");
            Intrinsics.checkNotNull(asJsonArray);
            GiftWallPreRequestManager giftWallPreRequestManager = (GiftWallPreRequestManager) aLambdaS566S0200000_41.l1;
            Iterator<JsonElement> it = asJsonArray.iterator();
            while (it.hasNext()) {
                JsonObject asJsonObject = it.next().getAsJsonObject().get("gift").getAsJsonObject().get("image").getAsJsonObject();
                Intrinsics.checkNotNull(asJsonObject);
                giftWallPreRequestManager.getClass();
                GiftWallPreRequestManager.LJIIIIZZ(asJsonObject, "~tplv-obj.png");
            }
            JsonArray asJsonArray2 = ((JsonObject) aLambdaS566S0200000_41.l0).getAsJsonArray("unlighted_items");
            Intrinsics.checkNotNull(asJsonArray2);
            GiftWallPreRequestManager giftWallPreRequestManager2 = (GiftWallPreRequestManager) aLambdaS566S0200000_41.l1;
            Iterator<JsonElement> it2 = asJsonArray2.iterator();
            while (it2.hasNext()) {
                JsonObject asJsonObject2 = it2.next().getAsJsonObject().get("gift").getAsJsonObject().get("image").getAsJsonObject();
                Intrinsics.checkNotNull(asJsonObject2);
                giftWallPreRequestManager2.getClass();
                GiftWallPreRequestManager.LJIIIIZZ(asJsonObject2, "~tplv-obj.png");
            }
            JsonArray asJsonArray3 = ((JsonObject) aLambdaS566S0200000_41.l0).getAsJsonArray("inflight_gifts");
            Intrinsics.checkNotNull(asJsonArray3);
            GiftWallPreRequestManager giftWallPreRequestManager3 = (GiftWallPreRequestManager) aLambdaS566S0200000_41.l1;
            Iterator<JsonElement> it3 = asJsonArray3.iterator();
            while (it3.hasNext()) {
                JsonObject asJsonObject3 = it3.next().getAsJsonObject().get("icon").getAsJsonObject();
                Intrinsics.checkNotNull(asJsonObject3);
                giftWallPreRequestManager3.getClass();
                GiftWallPreRequestManager.LJIIIIZZ(asJsonObject3, "~tplv-obj.image");
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS566S0200000_41 aLambdaS566S0200000_41) {
        ((View) ((IBulletContainer) aLambdaS566S0200000_41.l0)).setTag(LuckyConstant.RELOAD_REASON, 1);
        ((BulletCardView) ((IBulletContainer) aLambdaS566S0200000_41.l0)).removeKitView();
        String str = ((ContainerInfo) aLambdaS566S0200000_41.l1).LIZIZ;
        LuckyDogSDKConfigManager luckyDogSDKConfigManager = C1146870fqE.LIZ;
        Intrinsics.checkExpressionValueIsNotNull(luckyDogSDKConfigManager, "LuckyDogSDKConfigManager.getInstance()");
        luckyDogSDKConfigManager.getClass();
        LuckyDogApiConfigManager luckyDogApiConfigManager = LuckyDogApiConfigManager.INSTANCE;
        if (luckyDogApiConfigManager.isDebug()) {
            Application application = luckyDogApiConfigManager.getApplication();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("已释放内存 ");
            sb.append(str);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(application, StringBuilderCache.release(sb), 0));
        }
        ContainerInfo containerInfo = (ContainerInfo) aLambdaS566S0200000_41.l1;
        if (containerInfo.LIZLLL) {
            PageReleaseManager pageReleaseManager = PageReleaseManager.j;
            String str2 = containerInfo.LIZIZ;
            pageReleaseManager.getClass();
            InterfaceC205015153y interfaceC205015153y = PageReleaseManager.e.get(str2);
            if (interfaceC205015153y != null) {
                interfaceC205015153y.LIZ();
            }
        }
        PageReleaseManager pageReleaseManager2 = PageReleaseManager.j;
        String str3 = ((ContainerInfo) aLambdaS566S0200000_41.l1).LIZIZ;
        pageReleaseManager2.getClass();
        PageReleaseManager.d.put(str3, Boolean.FALSE);
        PageReleaseManager.e.remove(str3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(final ALambdaS566S0200000_41 aLambdaS566S0200000_41) throws JSONException {
        String strLIZ;
        long jLongValue;
        String str;
        C150F c150fLIZJ;
        C14JL c14jlLIZIZ;
        Activity activity = (Activity) aLambdaS566S0200000_41.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("打开");
        AnonymousClass1503 anonymousClass1503 = ((LuckyActivationTask) aLambdaS566S0200000_41.l1).LIZLLL;
        if (anonymousClass1503 == null || (c150fLIZJ = anonymousClass1503.LIZJ()) == null || (c14jlLIZIZ = c150fLIZJ.LIZIZ()) == null || (strLIZ = c14jlLIZIZ.LIZ()) == null) {
            strLIZ = "app";
        }
        sb.append(strLIZ);
        String strRelease = StringBuilderCache.release(sb);
        Long lLJII = ((LuckyActivationTask) aLambdaS566S0200000_41.l1).LJII();
        if (lLJII != null) {
            jLongValue = lLJII.longValue();
        } else {
            jLongValue = 0;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new LuckyLuckyActivationDialog(activity, new C1758220vkH(strRelease, jLongValue), new C05NM() { // from class: X.150D
            @Override // X.C05NM
            public final void LIZIZ() throws JSONException {
                AnonymousClass1502.LIZ.onActivationPopupOrPendantClickEvent(((LuckyActivationTask) this.LIZ.l1).LJIIJJI("act_pop", "close"));
            }

            @Override // X.C05NM
            public final void LIZ() {
                boolean z;
                LuckyActivationTask luckyActivationTask = (LuckyActivationTask) this.LIZ.l1;
                C05GF c05gf = luckyActivationTask.LJIIIIZZ;
                if (c05gf != null && c05gf.getVisibility() == 8) {
                    z = true;
                } else {
                    z = false;
                }
                UIExtKt.ensureMainThread(new ALambdaS152S0110000_41(luckyActivationTask, z, 2));
                ((LuckyActivationTask) this.LIZ.l1).LJIL(false);
            }

            @Override // X.C05NM
            public final void onOpen() throws JSONException {
                C150F c150fLIZJ2;
                C14JL c14jlLIZIZ2;
                String strLIZLLL;
                AnonymousClass1503 anonymousClass15032 = ((LuckyActivationTask) this.LIZ.l1).LIZLLL;
                if (anonymousClass15032 != null && (c150fLIZJ2 = anonymousClass15032.LIZJ()) != null && (c14jlLIZIZ2 = c150fLIZJ2.LIZIZ()) != null && (strLIZLLL = c14jlLIZIZ2.LIZLLL()) != null) {
                    LuckyDogApiConfigManager luckyDogApiConfigManager = LuckyDogApiConfigManager.INSTANCE;
                    LuckyActivationTask luckyActivationTask = (LuckyActivationTask) this.LIZ.l1;
                    luckyDogApiConfigManager.openHostSchema(luckyActivationTask.LJ, luckyActivationTask.LJIILLIIL(strLIZLLL));
                }
                LuckyActivationTask luckyActivationTask2 = (LuckyActivationTask) this.LIZ.l1;
                luckyActivationTask2.getClass();
                UIExtKt.ensureMainThread(new ALambdaS872S0100000_41(luckyActivationTask2, 126));
                ((LuckyActivationTask) this.LIZ.l1).LJIL(false);
                AnonymousClass1502.LIZ.onActivationPopupOrPendantClickEvent(((LuckyActivationTask) this.LIZ.l1).LJIIJJI("act_pop", "main_button"));
            }
        }, new C05NN() { // from class: X.150J
            @Override // X.C05NN
            public final float LIZ() {
                C05GF c05gf = ((LuckyActivationTask) this.LIZ.l1).LJIIIIZZ;
                if (c05gf != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(c05gf, new int[2]);
                    float width = r1[0] + (c05gf.getWidth() / 2.0f);
                    if (width != 0.0f) {
                        return width;
                    }
                }
                return ((LuckyActivationTask) this.LIZ.l1).LJIIL;
            }

            @Override // X.C05NN
            public final float LIZIZ() {
                C05GF c05gf = ((LuckyActivationTask) this.LIZ.l1).LJIIIIZZ;
                if (c05gf != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(c05gf, new int[2]);
                    float height = r1[1] + (c05gf.getHeight() / 2.0f);
                    if (height != 0.0f) {
                        return height;
                    }
                }
                return ((LuckyActivationTask) this.LIZ.l1).LJIILIIL;
            }
        }));
        ((LuckyActivationTask) aLambdaS566S0200000_41.l1).LJIJJLI();
        C14R7 c14r7 = ((LuckyActivationTask) aLambdaS566S0200000_41.l1).LIZJ;
        if (c14r7 != null) {
            str = c14r7.LIZJ;
        } else {
            str = null;
        }
        C150H.LIZIZ(str, PopupType.ACTIVATION);
        ((LuckyActivationTask) aLambdaS566S0200000_41.l1).LJIL(true);
        JSONObject jSONObjectLJIIJJI = ((LuckyActivationTask) aLambdaS566S0200000_41.l1).LJIIJJI("act_pop", "");
        jSONObjectLJIIJJI.put("params_for_activity", "ug_activity");
        LuckyDogAppLog.onAppLogEvent("dplan_task_show", jSONObjectLJIIJJI);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS566S0200000_41 aLambdaS566S0200000_41) {
        FrameLayout frameLayoutLJIJ;
        AbsLuckyDogPendantView absLuckyDogPendantView;
        Activity topActivity = LifecycleSDK.getTopActivity();
        if (topActivity != null) {
            C1222370ho0 c1222370ho0 = (C1222370ho0) aLambdaS566S0200000_41.l0;
            if (c1222370ho0 != null) {
                frameLayoutLJIJ = c1222370ho0.LIZ;
            } else {
                frameLayoutLJIJ = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("hidePendant() 宿主自己设置的父布局 : ");
            sb.append(frameLayoutLJIJ);
            sb.append(", activity = ");
            sb.append(topActivity.getClass().getSimpleName());
            LuckyDogLogger.i("LuckyDogPendantViewWrapper", StringBuilderCache.release(sb));
            if (frameLayoutLJIJ == null && (frameLayoutLJIJ = ((LuckyDogPendantViewWrapper) aLambdaS566S0200000_41.l1).LJIJ(topActivity)) == null) {
                LuckyDogLogger.e("LuckyDogPendantViewWrapper", "hidePendant() rootView为空了");
            } else {
                Gson gson = C1155680g4R.LIZ;
                C1155680g4R.LIZJ("LuckyDogTimerComponent", "hidePendant onCall, 隐藏挂件", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("task_key", ((LuckyDogPendantViewWrapper) aLambdaS566S0200000_41.l1).c)), null);
                LuckyDogPendantViewWrapper luckyDogPendantViewWrapper = (LuckyDogPendantViewWrapper) aLambdaS566S0200000_41.l1;
                if (luckyDogPendantViewWrapper.f.get(frameLayoutLJIJ) != null && (absLuckyDogPendantView = luckyDogPendantViewWrapper.f.get(frameLayoutLJIJ)) != null) {
                    absLuckyDogPendantView.setVisibility(8);
                }
            }
        } else {
            LuckyDogLogger.e("LuckyDogPendantViewWrapper", "hidePendant() topActivity为null");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS566S0200000_41 aLambdaS566S0200000_41) {
        C158Z c158z = C158Z.LIZIZ;
        NotificationIndicator notificationIndicator = (NotificationIndicator) aLambdaS566S0200000_41.l0;
        Intrinsics.checkNotNull(notificationIndicator);
        c158z.LJIIZILJ(notificationIndicator);
        MessageTabDotHelper messageTabDotHelper = (MessageTabDotHelper) aLambdaS566S0200000_41.l1;
        NotificationIndicator notificationIndicator2 = (NotificationIndicator) aLambdaS566S0200000_41.l0;
        messageTabDotHelper.getClass();
        HashMap<Integer, Integer> map = notificationIndicator2.LJ;
        IMLog2.LJIIJ(IMModuleTag.UNREAD, "MessageTabDotHelper_onNotificationIndicatorEventInner 收到UI更新事件", MapsKt__MapsKt.mapOf(TuplesKt.to("opId", notificationIndicator2.LIZIZ()), TuplesKt.to("group", Integer.valueOf(notificationIndicator2.LIZ)), TuplesKt.to("count", Integer.valueOf(notificationIndicator2.LIZIZ)), TuplesKt.to("source", Integer.valueOf(notificationIndicator2.LIZLLL)), TuplesKt.to("unReadNoticeMergeMap", String.valueOf(map))));
        int i = notificationIndicator2.LIZLLL;
        if ((i == 99 || i == 101 || i == 1) && messageTabDotHelper.j < 0) {
            Long lLIZIZ = notificationIndicator2.LIZIZ();
            Intrinsics.checkNotNullExpressionValue(lLIZIZ, "getOpId(...)");
            messageTabDotHelper.j = lLIZIZ.longValue();
        }
        if (map != null) {
            boolean zNeedShowNoticeCount = false;
            for (Integer num : map.keySet()) {
                Intrinsics.checkNotNull(num);
                messageTabDotHelper.LIZIZ(num.intValue(), notificationIndicator2.LIZ(num.intValue()), true, notificationIndicator2.LIZLLL, notificationIndicator2);
                if (!zNeedShowNoticeCount) {
                    zNeedShowNoticeCount = messageTabDotHelper.g.needShowNoticeCount(num.intValue());
                }
            }
            if (zNeedShowNoticeCount) {
                int i2 = notificationIndicator2.LIZJ;
                int i3 = notificationIndicator2.LIZLLL;
                Long lLIZIZ2 = notificationIndicator2.LIZIZ();
                Intrinsics.checkNotNullExpressionValue(lLIZIZ2, "getOpId(...)");
                messageTabDotHelper.LJ(-1, -1, i2, i3, lLIZIZ2.longValue(), true);
            }
        } else {
            messageTabDotHelper.LIZIZ(notificationIndicator2.LIZ, notificationIndicator2.LIZIZ, false, notificationIndicator2.LIZLLL, notificationIndicator2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS566S0200000_41 aLambdaS566S0200000_41) {
        C158Z.LIZIZ.LJIIZILJ((NotificationIndicator) aLambdaS566S0200000_41.l0);
        MessageTabDotHelperNew messageTabDotHelperNew = (MessageTabDotHelperNew) aLambdaS566S0200000_41.l1;
        NotificationIndicator notificationIndicator = (NotificationIndicator) aLambdaS566S0200000_41.l0;
        messageTabDotHelperNew.getClass();
        HashMap<Integer, Integer> map = notificationIndicator.LJ;
        IMLog2.LJIIJ(IMModuleTag.UNREAD, "MessageTabDotHelperNew_onNotificationIndicatorEventInner 收到UI更新事件", MapsKt__MapsKt.mapOf(TuplesKt.to("opId", notificationIndicator.LIZIZ()), TuplesKt.to("group", Integer.valueOf(notificationIndicator.LIZ)), TuplesKt.to("count", Integer.valueOf(notificationIndicator.LIZIZ)), TuplesKt.to("source", Integer.valueOf(notificationIndicator.LIZLLL)), TuplesKt.to("unReadNoticeMergeMap", String.valueOf(map))));
        int i = notificationIndicator.LIZLLL;
        if ((i == 99 || i == 101 || i == 1) && messageTabDotHelperNew.k < 0) {
            Long lLIZIZ = notificationIndicator.LIZIZ();
            Intrinsics.checkNotNullExpressionValue(lLIZIZ, "getOpId(...)");
            messageTabDotHelperNew.k = lLIZIZ.longValue();
        }
        if (map != null) {
            boolean zNeedShowNoticeCount = false;
            for (Integer num : map.keySet()) {
                Intrinsics.checkNotNull(num);
                messageTabDotHelperNew.LIZJ(num.intValue(), notificationIndicator.LIZ(num.intValue()), true, notificationIndicator.LIZLLL, notificationIndicator);
                if (!zNeedShowNoticeCount) {
                    zNeedShowNoticeCount = messageTabDotHelperNew.g.needShowNoticeCount(num.intValue());
                }
            }
            if (zNeedShowNoticeCount) {
                int i2 = notificationIndicator.LIZJ;
                int i3 = notificationIndicator.LIZLLL;
                Long lLIZIZ2 = notificationIndicator.LIZIZ();
                Intrinsics.checkNotNullExpressionValue(lLIZIZ2, "getOpId(...)");
                messageTabDotHelperNew.LJIIIIZZ(-1, -1, i2, i3, lLIZIZ2.longValue(), true);
            } else {
                IMLog2.LJIIJ(IMModuleTag.UNREAD, "MessageTabDotHelperNew_onNotificationIndicatorEventInner 取消更新：isNeedShowNoticeCount=false ", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("opId", notificationIndicator.LIZIZ())));
            }
        } else {
            messageTabDotHelperNew.LIZJ(notificationIndicator.LIZ, notificationIndicator.LIZIZ, false, notificationIndicator.LIZLLL, notificationIndicator);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS566S0200000_41 aLambdaS566S0200000_41) {
        Object objCreateFailure;
        JsonArray asJsonArray = ((JsonObject) aLambdaS566S0200000_41.l0).getAsJsonArray("rare_gifts");
        Intrinsics.checkNotNull(asJsonArray);
        GiftWallPreRequestManager giftWallPreRequestManager = (GiftWallPreRequestManager) aLambdaS566S0200000_41.l1;
        Iterator<JsonElement> it = asJsonArray.iterator();
        while (it.hasNext()) {
            JsonElement next = it.next();
            Intrinsics.checkNotNull(next);
            giftWallPreRequestManager.getClass();
            try {
                JsonArray asJsonArray2 = next.getAsJsonObject().get("gift_item").getAsJsonObject().get("gift").getAsJsonObject().get("image").getAsJsonObject().get("url_list").getAsJsonArray();
                Intrinsics.checkNotNullExpressionValue(asJsonArray2, "getAsJsonArray(...)");
                JsonElement jsonElement = (JsonElement) CollectionsKt___CollectionsKt.firstOrNull(asJsonArray2);
                if (jsonElement != null) {
                    objCreateFailure = jsonElement.getAsString();
                } else {
                    objCreateFailure = null;
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.gi.pla.bu.giftwall.GiftWallPreRequestManager", "parseRareGiftImageUrl", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            String str = (String) objCreateFailure;
            if (str != null && str.length() > 0) {
                giftWallPreRequestManager.LJIIJ(str);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS566S0200000_41 aLambdaS566S0200000_41) {
        boolean z;
        ConversationListKvQuery conversationListKvQuery = (ConversationListKvQuery) aLambdaS566S0200000_41.l1;
        QueryConversationListParam queryConversationListParam = (QueryConversationListParam) aLambdaS566S0200000_41.l0;
        conversationListKvQuery.getClass();
        Map<String, Message> map = queryConversationListParam.LJ;
        Map<String, Message> map2 = queryConversationListParam.LJFF;
        Map<String, List<Message>> map3 = queryConversationListParam.LIZLLL;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (map != null && !map.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            Iterator<Map.Entry<String, Message>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                Message value = it.next().getValue();
                if (value != null && value.getRefMsgId() > 0) {
                    linkedHashSet.add(value);
                }
            }
        }
        if (map2 != null && !map2.isEmpty()) {
            Iterator<Map.Entry<String, Message>> it2 = map2.entrySet().iterator();
            while (it2.hasNext()) {
                Message value2 = it2.next().getValue();
                if (value2 != null && value2.getRefMsgId() > 0) {
                    linkedHashSet.add(value2);
                }
            }
        }
        if (map3 != null && !map3.isEmpty()) {
            Iterator<Map.Entry<String, List<Message>>> it3 = map3.entrySet().iterator();
            while (it3.hasNext()) {
                List<Message> value3 = it3.next().getValue();
                if (value3 != null) {
                    for (Message message : value3) {
                        if (message.getRefMsgId() > 0) {
                            linkedHashSet.add(message);
                        }
                    }
                }
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it4 = linkedHashSet.iterator();
        while (it4.hasNext()) {
            Message message2 = (Message) it4.next();
            String uuid = message2.getUuid();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ref_");
            sb.append(message2.getRefMsgId());
            linkedHashMap.put(uuid, StringBuilderCache.release(sb));
        }
        Map<String, String> mapBatchGet = conversationListKvQuery.t3().batchGet(linkedHashMap);
        if (mapBatchGet != null) {
            Iterator it5 = linkedHashSet.iterator();
            while (it5.hasNext()) {
                Message message3 = (Message) it5.next();
                String str = mapBatchGet.get(message3.getUuid());
                if (str != null && str.length() != 0) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("the reference value is ");
                    sb2.append(str);
                    conversationListKvQuery.logd(StringBuilderCache.release(sb2));
                    try {
                        message3.setRefMsg((ReferenceInfo) GsonProtectorUtils.fromJson(GsonUtil.getGson(), str, ReferenceInfo.class));
                    } catch (JsonSyntaxException e) {
                        CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.ConversationListKvQuery", "queryMsgLocalKv", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                        conversationListKvQuery.loge("queryMsgKv parse json", e);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS566S0200000_41 aLambdaS566S0200000_41) {
        int iLJ;
        C20489014zd c20489014zdLJII;
        C20489014zd c20489014zdLJII2;
        LuckyDogCounterPendantViewWrapper luckyDogCounterPendantViewWrapper = (LuckyDogCounterPendantViewWrapper) aLambdaS566S0200000_41.l1;
        CounterPendantState counterPendantState = (CounterPendantState) aLambdaS566S0200000_41.l0;
        luckyDogCounterPendantViewWrapper.getClass();
        if (counterPendantState != CounterPendantState.UNKNOW) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("切换状态到:");
            sb.append(counterPendantState.getStr());
            LuckyDogLogger.i("LuckyDogPendantViewWrapper", StringBuilderCache.release(sb));
            luckyDogCounterPendantViewWrapper.k = counterPendantState;
        }
        switch (C20484114yq.LIZLLL[counterPendantState.ordinal()]) {
            case 1:
                LuckyDogLogger.i("LuckyDogPendantViewWrapper", "当前不知道要展示什么状态, 按优先级挨个遍历下");
                C20473914xC c20473914xC = luckyDogCounterPendantViewWrapper.a;
                String currentScene = null;
                if (c20473914xC != null && (c20489014zdLJII2 = c20473914xC.LJII()) != null && c20489014zdLJII2.LJII() && !LuckyDogApiConfigManager.INSTANCE.isLogin()) {
                    luckyDogCounterPendantViewWrapper.LJIIL(null);
                    luckyDogCounterPendantViewWrapper.LJIIJJI(CounterPendantState.PENDANT_STATE_NEED_LOGIN);
                    break;
                } else if (luckyDogCounterPendantViewWrapper.i.get()) {
                    CounterPendantState counterPendantState2 = luckyDogCounterPendantViewWrapper.k;
                    CounterPendantState counterPendantState3 = CounterPendantState.PENDANT_STATE_FINISH_UNFOLD;
                    if (counterPendantState2 != counterPendantState3 && counterPendantState2 != CounterPendantState.PENDANT_STATE_FINISH_FOLD) {
                        luckyDogCounterPendantViewWrapper.LJIIJJI(counterPendantState3);
                        break;
                    } else {
                        luckyDogCounterPendantViewWrapper.LJIIJJI(counterPendantState2);
                        break;
                    }
                } else if (!luckyDogCounterPendantViewWrapper.j.get() && luckyDogCounterPendantViewWrapper.g == LuckyCounterTaskSourceType.SCHEMA) {
                    luckyDogCounterPendantViewWrapper.LJIIJJI(CounterPendantState.PENDANT_STATE_GUIDE);
                    break;
                } else {
                    InterfaceC20488214zV interfaceC20488214zV = luckyDogCounterPendantViewWrapper.r;
                    if (interfaceC20488214zV != null && interfaceC20488214zV.LIZLLL()) {
                        InterfaceC20488214zV interfaceC20488214zV2 = luckyDogCounterPendantViewWrapper.r;
                        if (interfaceC20488214zV2 != null && interfaceC20488214zV2.LJII()) {
                            luckyDogCounterPendantViewWrapper.LJIIJJI(CounterPendantState.PENDANT_STATE_TIMING_UNFOLD);
                            break;
                        } else {
                            luckyDogCounterPendantViewWrapper.LJIIJJI(CounterPendantState.PENDANT_STATE_COUNTING_UNFOLD);
                            break;
                        }
                    } else {
                        InterfaceC20488214zV interfaceC20488214zV3 = luckyDogCounterPendantViewWrapper.r;
                        if (interfaceC20488214zV3 != null && interfaceC20488214zV3.LJI()) {
                            luckyDogCounterPendantViewWrapper.LJIIJJI(CounterPendantState.PENDANT_STATE_COUNTING_UNFOLD);
                            break;
                        } else {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("不消费场景 currentScene：");
                            InterfaceC20488214zV interfaceC20488214zV4 = luckyDogCounterPendantViewWrapper.r;
                            if (interfaceC20488214zV4 != null) {
                                currentScene = interfaceC20488214zV4.getCurrentScene();
                            }
                            sb2.append(currentScene);
                            LuckyDogLogger.i("LuckyDogPendantViewWrapper", StringBuilderCache.release(sb2));
                            break;
                        }
                    }
                }
                break;
            case 2:
                InterfaceC20488614zZ interfaceC20488614zZ = luckyDogCounterPendantViewWrapper.q;
                if (interfaceC20488614zZ != null) {
                    interfaceC20488614zZ.LJIIJJI();
                    break;
                }
                break;
            case 3:
                luckyDogCounterPendantViewWrapper.LIZJ(CounterPendantState.PENDANT_STATE_GUIDE);
                if (!luckyDogCounterPendantViewWrapper.p.get()) {
                    luckyDogCounterPendantViewWrapper.p.set(true);
                    LuckyDogLogger.i("LuckyDogPendantViewWrapper", "post delay task: foldGuideRunnableTask");
                    luckyDogCounterPendantViewWrapper.s.postDelayed(luckyDogCounterPendantViewWrapper.z, luckyDogCounterPendantViewWrapper.u * 1000);
                    break;
                }
                break;
            case 4:
                luckyDogCounterPendantViewWrapper.LIZJ(CounterPendantState.PENDANT_STATE_NEED_LOGIN);
                break;
            case 5:
                luckyDogCounterPendantViewWrapper.LIZJ(CounterPendantState.PENDANT_STATE_FINISH_UNFOLD);
                if (!luckyDogCounterPendantViewWrapper.n.get()) {
                    luckyDogCounterPendantViewWrapper.n.set(true);
                    LuckyDogLogger.i("LuckyDogPendantViewWrapper", "post delay task: foldFinishRunnable");
                    luckyDogCounterPendantViewWrapper.s.postDelayed(luckyDogCounterPendantViewWrapper.x, luckyDogCounterPendantViewWrapper.u * 1000);
                }
                if (!luckyDogCounterPendantViewWrapper.o.get()) {
                    luckyDogCounterPendantViewWrapper.o.set(true);
                    LuckyDogLogger.i("LuckyDogPendantViewWrapper", "post delay task: disappearFinishRunnable");
                    TransmitHandler transmitHandler = luckyDogCounterPendantViewWrapper.s;
                    RunnableC20487714zQ runnableC20487714zQ = luckyDogCounterPendantViewWrapper.y;
                    C20473914xC c20473914xC2 = luckyDogCounterPendantViewWrapper.a;
                    if (c20473914xC2 == null || (c20489014zdLJII = c20473914xC2.LJII()) == null || (iLJ = c20489014zdLJII.LJ()) <= 0) {
                        iLJ = 60;
                    }
                    transmitHandler.postDelayed(runnableC20487714zQ, iLJ * 1000);
                    break;
                }
                break;
            case 6:
                luckyDogCounterPendantViewWrapper.LIZJ(CounterPendantState.PENDANT_STATE_FINISH_FOLD);
                break;
            case 7:
                luckyDogCounterPendantViewWrapper.LIZJ(CounterPendantState.PENDANT_STATE_TIMING_UNFOLD);
                luckyDogCounterPendantViewWrapper.h.set(true);
                if (!luckyDogCounterPendantViewWrapper.l.get()) {
                    luckyDogCounterPendantViewWrapper.l.set(true);
                    LuckyDogLogger.i("LuckyDogPendantViewWrapper", "post delay task: foldTimingRunnableTask");
                    luckyDogCounterPendantViewWrapper.s.postDelayed(luckyDogCounterPendantViewWrapper.A, luckyDogCounterPendantViewWrapper.u * 1000);
                    break;
                }
                break;
            case 8:
                luckyDogCounterPendantViewWrapper.LIZJ(CounterPendantState.PENDANT_STATE_TIMING_FOLD);
                break;
            case 9:
                luckyDogCounterPendantViewWrapper.LIZJ(CounterPendantState.PENDANT_STATE_COUNTING_FOLD);
                break;
            case 10:
                luckyDogCounterPendantViewWrapper.LIZJ(CounterPendantState.PENDANT_STATE_COUNTING_UNFOLD);
                if (!luckyDogCounterPendantViewWrapper.f8132m.get()) {
                    luckyDogCounterPendantViewWrapper.f8132m.set(true);
                    LuckyDogLogger.i("LuckyDogPendantViewWrapper", "post delay task: foldCountingRunnableTask");
                    luckyDogCounterPendantViewWrapper.s.postDelayed(luckyDogCounterPendantViewWrapper.B, luckyDogCounterPendantViewWrapper.u * 1000);
                    break;
                }
                break;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(6:4|(2:57|5)|10|51|11|48) */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x00e2, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0116, code lost:
    
        throw r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$26(kotlin.jvm.internal.ALambdaS566S0200000_41 r14) {
        /*
            Method dump skipped, instructions count: 607
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS566S0200000_41.invoke$26(kotlin.jvm.internal.ALambdaS566S0200000_41):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x021e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$43(kotlin.jvm.internal.ALambdaS566S0200000_41 r23) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 556
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS566S0200000_41.invoke$43(kotlin.jvm.internal.ALambdaS566S0200000_41):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS566S0200000_41(LuckyDogContainerService luckyDogContainerService, ILuckyDogContainerLifeCycleListener iLuckyDogContainerLifeCycleListener, int i) {
        super(0);
        this.$t = i;
        this.l1 = luckyDogContainerService;
        this.l0 = iLuckyDogContainerLifeCycleListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS566S0200000_41(GeneralNoticeCacheManager generalNoticeCacheManager, GeneralNoticeCacheManager generalNoticeCacheManager2, List<C20461914vG> list) {
        super(0);
        this.$t = list;
        this.l1 = generalNoticeCacheManager;
        this.l0 = generalNoticeCacheManager2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS566S0200000_41(CommandMessageCompensateUtils commandMessageCompensateUtils, MessageBody messageBody, int i) {
        super(0);
        this.$t = i;
        this.l1 = commandMessageCompensateUtils;
        this.l0 = messageBody;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS566S0200000_41(IUnReadGroupOwnerMsgConFilter iUnReadGroupOwnerMsgConFilter, Conversation conversation, int i) {
        super(0);
        this.$t = i;
        this.l1 = iUnReadGroupOwnerMsgConFilter;
        this.l0 = conversation;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS566S0200000_41(Lifecycle lifecycle, LifecycleObserver lifecycleObserver, int i) {
        super(0);
        this.$t = i;
        this.l1 = lifecycle;
        this.l0 = lifecycleObserver;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS566S0200000_41(AspectWrapper aspectWrapper, Conversation conversation, int i) {
        super(0);
        this.$t = i;
        this.l1 = aspectWrapper;
        this.l0 = conversation;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS566S0200000_41(DBServiceImplV4 dBServiceImplV4, C20328414Zj c20328414Zj, int i) {
        super(0);
        this.$t = i;
        this.l1 = dBServiceImplV4;
        this.l0 = c20328414Zj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS566S0200000_41(LuckyDogPendantViewWrapper luckyDogPendantViewWrapper, C1222370ho0 c1222370ho0, int i) {
        super(0);
        this.$t = i;
        this.l1 = luckyDogPendantViewWrapper;
        this.l0 = c1222370ho0;
    }
}
