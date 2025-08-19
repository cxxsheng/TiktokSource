package com.bytedance.im.core.mi;

import X.InterfaceC20369714gO;
import X.InterfaceC20373914h4;
import X.InterfaceC20374414h9;
import X.InterfaceC20377414hd;
import X.InterfaceC20377514he;
import X.InterfaceC20381214iF;
import X.InterfaceC20383114iY;
import X.InterfaceC20383414ib;
import X.InterfaceC20384814ip;
import X.InterfaceC20389114jW;
import X.InterfaceC20391414jt;
import X.InterfaceC20393114kA;
import X.InterfaceC20408614mf;
import X.InterfaceC20410714n0;
import X.InterfaceC20412514nI;
import X.InterfaceC20428814pv;
import X.InterfaceC580950Mji;
import X.InterfaceC582150Mle;
import com.bytedance.im.core.client.ICloudConfig;
import com.bytedance.im.core.client.IMClient;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.ext.NewMsgNotifyHandlerExtend;
import com.bytedance.im.core.internal.NetworkDetector;
import com.bytedance.im.core.internal.db.IMConversationDaoReadDelegate;
import com.bytedance.im.core.internal.db.base.HuoshanHook;
import com.bytedance.im.core.internal.db.base.IMDBProxy;
import com.bytedance.im.core.internal.db.base.IMDbHelperMultiInstanceExt;
import com.bytedance.im.core.internal.db.base.IMSDKDBMainThreadReporter;
import com.bytedance.im.core.internal.db.conversation.IMConversationDaoUtil;
import com.bytedance.im.core.internal.db.splitdb.dao.delegate.IMConversationCoreExtDaoDelegate;
import com.bytedance.im.core.internal.db.splitdb.dao.delegate.IMConversationSettingExtDaoDelegate;
import com.bytedance.im.core.internal.db.splitdb.migrate.SplitDBMigrateManager;
import com.bytedance.im.core.internal.db.splitdb.proxy.IMConvDBProxy;
import com.bytedance.im.core.internal.db.splitdb.proxy.IMMessageDBProxy;
import com.bytedance.im.core.internal.db.splitdb.repair.SplitDBRepairModel;
import com.bytedance.im.core.internal.db.splitdb.transaction.MultiDBTransactionOperateManager;
import com.bytedance.im.core.internal.db.splitdb.transaction.TransactionDelegate;
import com.bytedance.im.core.internal.db.splitdb.util.SplitDbAsyncWriteManager;
import com.bytedance.im.core.internal.link.handler.CommandMessageHandler;
import com.bytedance.im.core.internal.link.handler.ConversationCoreExtInterceptor;
import com.bytedance.im.core.internal.link.handler.ConversationSettingExtInterceptor;
import com.bytedance.im.core.internal.link.handler.GetUserMsgHandlerV2MultiInstanceExt;
import com.bytedance.im.core.internal.link.handler.conversation.BatchGetMultiConversationParticipantsReadIndexHelper;
import com.bytedance.im.core.internal.link.handler.conversation.DeleteConversationHandlerMultiInstanceExt;
import com.bytedance.im.core.internal.link.handler.conversation.GetConversationInfoHandlerMultiInstanceExt;
import com.bytedance.im.core.internal.link.handler.conversation.GetGroupSettingInfoHandlerMultiInstanceExt;
import com.bytedance.im.core.internal.link.handler.msg.ModifyMessageHandlerMultiInstanceExt;
import com.bytedance.im.core.internal.link.handler.msg.PullMarkMessageHandlerMultiInstanceExt;
import com.bytedance.im.core.internal.link.handler.notify.CmdMsgChainV2IntegrityChecker;
import com.bytedance.im.core.internal.link.handler.notify.CmdMsgIntegrityManager;
import com.bytedance.im.core.internal.link.handler.notify.NewMsgNotifyHandlerMultiInstanceExt;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.CmdMsgProcessUtils;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.CmdMsgProcessorProvider;
import com.bytedance.im.core.internal.queue.LongLinkMobManager;
import com.bytedance.im.core.internal.task.DbTaskParams;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.task.TaskManager;
import com.bytedance.im.core.internal.utils.AttachmentUtils;
import com.bytedance.im.core.internal.utils.BoxPreloadHelper;
import com.bytedance.im.core.internal.utils.CmdChainV1MigrateV2Helper;
import com.bytedance.im.core.internal.utils.CmdMessageChainV2Helper;
import com.bytedance.im.core.internal.utils.ConversationCheckEventUtils;
import com.bytedance.im.core.internal.utils.ConversationErrorUtils;
import com.bytedance.im.core.internal.utils.DebugConfigUtils;
import com.bytedance.im.core.internal.utils.GetUserMsgFreqUtils;
import com.bytedance.im.core.internal.utils.IMDebugUtils;
import com.bytedance.im.core.internal.utils.NewMsgNotifyOptUtils;
import com.bytedance.im.core.internal.utils.RecentCmdConvHelper;
import com.bytedance.im.core.internal.utils.SlimMessageRollBackUtils;
import com.bytedance.im.core.internal.utils.TestUtils;
import com.bytedance.im.core.internal.utils.WriteMsgCacheManager;
import com.bytedance.im.core.label.LabelManager;
import com.bytedance.im.core.live.LiveConsultBoxManager;
import com.bytedance.im.core.live.LiveUserBoxManager;
import com.bytedance.im.core.metric.TaskMetricCollect;
import com.bytedance.im.core.model.CheckRangeListStore;
import com.bytedance.im.core.model.CmdAsyncExecutedVersionRangeManager;
import com.bytedance.im.core.model.CmdExecutedVersionRangeManager;
import com.bytedance.im.core.model.CmdMsgChainV2ExecuteVersionRangeManager;
import com.bytedance.im.core.model.CmdMsgChainV2ReceivedVersionRangeManager;
import com.bytedance.im.core.model.CmdReceivedVersionRangeManager;
import com.bytedance.im.core.model.ConversationModelMultiInstanceExt;
import com.bytedance.im.core.model.LeakMsgRepairManager;
import com.bytedance.im.core.model.LeakMsgRepairModelMultiInstanceExt;
import com.bytedance.im.core.model.RecentLinkRangeManager;
import com.bytedance.im.core.model.ThreadReadVersionRangeManager;
import com.bytedance.im.core.model.ThreadVersionRangeManager;
import com.bytedance.im.core.model.TrustWorthyManager;
import com.bytedance.im.core.model.UnReadCountHelper;
import com.bytedance.im.core.notdisplay.NotDisplayConversationManager;
import com.bytedance.im.core.report.GetMsgThreadDispatchMonitor;
import com.bytedance.im.core.rollback.RollbackMsgManager;
import com.bytedance.im.core.search.SearchUtils;
import com.bytedance.im.core.stranger.StrangerUtil;
import com.bytedance.im.core.stranger.handler.mi.GetRecentStrangerHandlerMultiInstanceExt;
import com.bytedance.im.core.utils.CheckDuplicateShortIdUtils;
import com.bytedance.im.core.utils.aggregation.AggregationManager;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public class MultiInstanceBaseObject extends MultiInstanceBaseForIMClient {
    public final IMClient getIMClient() {
        return this.imSdkContext.LJIIIZ;
    }

    public final LeakMsgRepairModelMultiInstanceExt getLeakMsgRepairModelMultiInstanceExt() {
        return this.imSdkContext.LJIILL();
    }

    public String getSecUid() {
        return this.imSdkContext.getSecUid();
    }

    public final AggregationManager getAggregationManager() {
        return (AggregationManager) getInstance(AggregationManager.class);
    }

    public final AttachmentUtils getAttachmentUtils() {
        IMSdkContext iMSdkContext = this.imSdkContext;
        iMSdkContext.getClass();
        return (AttachmentUtils) iMSdkContext.LJIILJJIL(AttachmentUtils.class);
    }

    public final BatchGetMultiConversationParticipantsReadIndexHelper getBatchGetMultiConversationParticipantsReadIndexHelper() {
        IMSdkContext iMSdkContext = this.imSdkContext;
        iMSdkContext.getClass();
        return (BatchGetMultiConversationParticipantsReadIndexHelper) iMSdkContext.LJIILJJIL(BatchGetMultiConversationParticipantsReadIndexHelper.class);
    }

    public final BoxPreloadHelper getBoxPreloadHelper() {
        return (BoxPreloadHelper) getInstance(BoxPreloadHelper.class);
    }

    public final CheckDuplicateShortIdUtils getCheckDuplicateShortIdUtils() {
        return (CheckDuplicateShortIdUtils) getInstance(CheckDuplicateShortIdUtils.class);
    }

    @Override // com.bytedance.im.core.client.mi.AbstractMultiInstanceObject
    public CheckRangeListStore getCheckRangeListStore() {
        IMSdkContext iMSdkContext = this.imSdkContext;
        iMSdkContext.getClass();
        return (CheckRangeListStore) iMSdkContext.LJIILJJIL(CheckRangeListStore.class);
    }

    public final CmdAsyncExecutedVersionRangeManager getCmdAsyncExecutedVersionRangeManager() {
        return (CmdAsyncExecutedVersionRangeManager) getInstance(CmdAsyncExecutedVersionRangeManager.class);
    }

    public final CmdChainV1MigrateV2Helper getCmdChainV1MigrateV2Helper() {
        return (CmdChainV1MigrateV2Helper) getInstance(CmdChainV1MigrateV2Helper.class);
    }

    public final CmdExecutedVersionRangeManager getCmdExecutedVersionRangeManager() {
        return (CmdExecutedVersionRangeManager) getInstance(CmdExecutedVersionRangeManager.class);
    }

    public final CmdMessageChainV2Helper getCmdMessageChainV2Helper() {
        return (CmdMessageChainV2Helper) getInstance(CmdMessageChainV2Helper.class);
    }

    public final CmdMsgChainV2ExecuteVersionRangeManager getCmdMsgChainV2ExecuteVersionRangeManager() {
        return (CmdMsgChainV2ExecuteVersionRangeManager) getInstance(CmdMsgChainV2ExecuteVersionRangeManager.class);
    }

    public final CmdMsgChainV2IntegrityChecker getCmdMsgChainV2IntegrityChecker() {
        return (CmdMsgChainV2IntegrityChecker) getInstance(CmdMsgChainV2IntegrityChecker.class);
    }

    public final CmdMsgChainV2ReceivedVersionRangeManager getCmdMsgChainV2ReceivedVersionRangeManager() {
        return (CmdMsgChainV2ReceivedVersionRangeManager) getInstance(CmdMsgChainV2ReceivedVersionRangeManager.class);
    }

    public final CmdMsgIntegrityManager getCmdMsgIntegrityManager() {
        return (CmdMsgIntegrityManager) getInstance(CmdMsgIntegrityManager.class);
    }

    public final CmdMsgProcessUtils getCmdMsgProcessUtils() {
        return (CmdMsgProcessUtils) getInstance(CmdMsgProcessUtils.class);
    }

    public final CmdMsgProcessorProvider getCmdMsgProcessorProvider() {
        return (CmdMsgProcessorProvider) getInstance(CmdMsgProcessorProvider.class);
    }

    public final CmdReceivedVersionRangeManager getCmdReceivedVersionRangeManager() {
        return (CmdReceivedVersionRangeManager) getInstance(CmdReceivedVersionRangeManager.class);
    }

    public final CommandMessageHandler getCommandMessageHandler() {
        IMSdkContext iMSdkContext = this.imSdkContext;
        iMSdkContext.getClass();
        return (CommandMessageHandler) iMSdkContext.LJIILJJIL(CommandMessageHandler.class);
    }

    public final ConversationCheckEventUtils getConversationCheckEventUtils() {
        IMSdkContext iMSdkContext = this.imSdkContext;
        iMSdkContext.getClass();
        return (ConversationCheckEventUtils) iMSdkContext.LJIILJJIL(ConversationCheckEventUtils.class);
    }

    public final InterfaceC20377414hd getConversationCoreExtDaoDelegate() {
        return (InterfaceC20377414hd) getInstance(IMConversationCoreExtDaoDelegate.class);
    }

    public final ConversationCoreExtInterceptor getConversationCoreExtInterceptor() {
        return (ConversationCoreExtInterceptor) getInstance(ConversationCoreExtInterceptor.class);
    }

    public final ConversationErrorUtils getConversationErrorUtils() {
        IMSdkContext iMSdkContext = this.imSdkContext;
        iMSdkContext.getClass();
        return (ConversationErrorUtils) iMSdkContext.LJIILJJIL(ConversationErrorUtils.class);
    }

    public final InterfaceC20377514he getConversationSettingExtDaoDelegate() {
        return (InterfaceC20377514he) getInstance(IMConversationSettingExtDaoDelegate.class);
    }

    public final ConversationSettingExtInterceptor getConversationSettingExtInterceptor() {
        return (ConversationSettingExtInterceptor) getInstance(ConversationSettingExtInterceptor.class);
    }

    public final DebugConfigUtils getDebugConfigUtils() {
        IMSdkContext iMSdkContext = this.imSdkContext;
        iMSdkContext.getClass();
        return (DebugConfigUtils) iMSdkContext.LJIILJJIL(DebugConfigUtils.class);
    }

    public final DeleteConversationHandlerMultiInstanceExt getDeleteConversationHandlerMultiInstanceExt() {
        IMSdkContext iMSdkContext = this.imSdkContext;
        iMSdkContext.getClass();
        return (DeleteConversationHandlerMultiInstanceExt) iMSdkContext.LJIILJJIL(DeleteConversationHandlerMultiInstanceExt.class);
    }

    public final InterfaceC20410714n0 getFTSSearchGroupDaoDelegate() {
        return this.imSdkContext.LJIIIZ().LJFF();
    }

    public final GetConversationInfoHandlerMultiInstanceExt getGetConversationInfoHandlerMultiInstanceExt() {
        IMSdkContext iMSdkContext = this.imSdkContext;
        iMSdkContext.getClass();
        return (GetConversationInfoHandlerMultiInstanceExt) iMSdkContext.LJIILJJIL(GetConversationInfoHandlerMultiInstanceExt.class);
    }

    public final GetGroupSettingInfoHandlerMultiInstanceExt getGetGroupSettingInfoHandlerMultiInstanceExt() {
        IMSdkContext iMSdkContext = this.imSdkContext;
        iMSdkContext.getClass();
        return (GetGroupSettingInfoHandlerMultiInstanceExt) iMSdkContext.LJIILJJIL(GetGroupSettingInfoHandlerMultiInstanceExt.class);
    }

    public final GetMsgThreadDispatchMonitor getGetMsgThreadDispatchMonitor() {
        IMSdkContext iMSdkContext = this.imSdkContext;
        iMSdkContext.getClass();
        return (GetMsgThreadDispatchMonitor) iMSdkContext.LJIILJJIL(GetMsgThreadDispatchMonitor.class);
    }

    public final GetRecentStrangerHandlerMultiInstanceExt getGetRecentStrangerHandlerMultiInstanceExt() {
        IMSdkContext iMSdkContext = this.imSdkContext;
        iMSdkContext.getClass();
        return (GetRecentStrangerHandlerMultiInstanceExt) iMSdkContext.LJIILJJIL(GetRecentStrangerHandlerMultiInstanceExt.class);
    }

    public final GetUserMsgFreqUtils getGetUserMsgFreqUtils() {
        IMSdkContext iMSdkContext = this.imSdkContext;
        iMSdkContext.getClass();
        return (GetUserMsgFreqUtils) iMSdkContext.LJIILJJIL(GetUserMsgFreqUtils.class);
    }

    public final GetUserMsgHandlerV2MultiInstanceExt getGetUserMsgHandlerV2MultiInstanceExt() {
        IMSdkContext iMSdkContext = this.imSdkContext;
        iMSdkContext.getClass();
        return (GetUserMsgHandlerV2MultiInstanceExt) iMSdkContext.LJIILJJIL(GetUserMsgHandlerV2MultiInstanceExt.class);
    }

    public final HuoshanHook getHuoshanHook() {
        IMSdkContext iMSdkContext = this.imSdkContext;
        iMSdkContext.getClass();
        return (HuoshanHook) iMSdkContext.LJIILJJIL(HuoshanHook.class);
    }

    public final InterfaceC20408614mf getIMAttachmentDaoDelegate() {
        return this.imSdkContext.LJIIIZ().LJIJI();
    }

    public final InterfaceC20393114kA getIMConversationCoreDaoDelegate() {
        return this.imSdkContext.LJIIIZ().LJIIIIZZ();
    }

    public final InterfaceC20391414jt getIMConversationDaoDelegate() {
        return this.imSdkContext.LJIIIZ().LJIJ();
    }

    public final IMConversationDaoReadDelegate getIMConversationDaoReadDelegate() {
        return this.imSdkContext.LJIIIZ().LJIILL();
    }

    @Override // com.bytedance.im.core.client.mi.AbstractMultiInstanceObject
    public IMConversationDaoUtil getIMConversationDaoUtil() {
        IMSdkContext iMSdkContext = this.imSdkContext;
        iMSdkContext.getClass();
        return (IMConversationDaoUtil) iMSdkContext.LJIILJJIL(IMConversationDaoUtil.class);
    }

    public final InterfaceC20369714gO getIMConversationKvDaoDelegate() {
        return this.imSdkContext.LJIIIZ().LJIILLIIL();
    }

    public final InterfaceC20383414ib getIMConversationMemberDaoDelegate() {
        return this.imSdkContext.LJIIIZ().LJII();
    }

    public final InterfaceC20389114jW getIMConversationMemberReadDaoDelegate() {
        return this.imSdkContext.LJIIIZ().LIZJ();
    }

    public final InterfaceC20373914h4 getIMConversationSettingDaoDelegate() {
        return this.imSdkContext.LJIIIZ().LJIIJ();
    }

    public final InterfaceC20374414h9 getIMConversationSubInfoDaoDelegate() {
        return this.imSdkContext.LJIIIZ().LJIILJJIL();
    }

    public final InterfaceC20412514nI getIMConversationUnreadCountDaoDelegate() {
        return this.imSdkContext.LJIIIZ().LJ();
    }

    public final InterfaceC580950Mji getIMCopyShareMergeListDaoDelegate() {
        return this.imSdkContext.LJIIIZ().LIZ();
    }

    @Override // com.bytedance.im.core.client.mi.AbstractMultiInstanceObject
    public IMDBProxy getIMDBProxy() {
        return this.imSdkContext.getIMDBProxy();
    }

    public final IMDebugUtils getIMDebugUtils() {
        IMSdkContext iMSdkContext = this.imSdkContext;
        iMSdkContext.getClass();
        return (IMDebugUtils) iMSdkContext.LJIILJJIL(IMDebugUtils.class);
    }

    public final InterfaceC20384814ip getIMMentionDaoDelegate() {
        return this.imSdkContext.LJIIIZ().LJIIIZ();
    }

    public final IMMessageDBProxy getIMMessageDBProxy() {
        IMSdkContext iMSdkContext = this.imSdkContext;
        iMSdkContext.getClass();
        return (IMMessageDBProxy) iMSdkContext.LJIILJJIL(IMMessageDBProxy.class);
    }

    public final InterfaceC20383114iY getIMMsgDaoDelegate() {
        return this.imSdkContext.LJIIIZ().LIZLLL();
    }

    public final InterfaceC20381214iF getIMMsgKvDaoDelegate() {
        return this.imSdkContext.LJIIIZ().LJIIL();
    }

    public final InterfaceC20428814pv getIMMsgPropertyDaoDelegate() {
        return this.imSdkContext.LJIIIZ().LJIIZILJ();
    }

    public final InterfaceC582150Mle getIMShareMergeListDaoDelegate() {
        return this.imSdkContext.LJIIIZ().LJIILIIL();
    }

    public final LongLinkMobManager getLongLinkMobManager() {
        IMSdkContext iMSdkContext = this.imSdkContext;
        iMSdkContext.getClass();
        return (LongLinkMobManager) iMSdkContext.LJIILJJIL(LongLinkMobManager.class);
    }

    public final IMSDKDBMainThreadReporter getMainThreadReporter() {
        return (IMSDKDBMainThreadReporter) getInstance(IMSDKDBMainThreadReporter.class);
    }

    public final ModifyMessageHandlerMultiInstanceExt getModifyMessageHandlerMultiInstanceExt() {
        IMSdkContext iMSdkContext = this.imSdkContext;
        iMSdkContext.getClass();
        return (ModifyMessageHandlerMultiInstanceExt) iMSdkContext.LJIILJJIL(ModifyMessageHandlerMultiInstanceExt.class);
    }

    public final MultiDBTransactionOperateManager getMultiDBTransactionOperateManager() {
        IMSdkContext iMSdkContext = this.imSdkContext;
        iMSdkContext.getClass();
        return (MultiDBTransactionOperateManager) iMSdkContext.LJIILJJIL(MultiDBTransactionOperateManager.class);
    }

    public final NetworkDetector getNetworkDetector() {
        IMSdkContext iMSdkContext = this.imSdkContext;
        iMSdkContext.getClass();
        return (NetworkDetector) iMSdkContext.LJIILJJIL(NetworkDetector.class);
    }

    public final NewMsgNotifyHandlerExtend getNewMsgNotifyHandlerExtend() {
        IMSdkContext iMSdkContext = this.imSdkContext;
        iMSdkContext.getClass();
        return (NewMsgNotifyHandlerExtend) iMSdkContext.LJIILJJIL(NewMsgNotifyHandlerExtend.class);
    }

    @Override // com.bytedance.im.core.client.mi.AbstractMultiInstanceObject
    public NewMsgNotifyHandlerMultiInstanceExt getNewMsgNotifyHandlerMultiInstanceExt() {
        IMSdkContext iMSdkContext = this.imSdkContext;
        iMSdkContext.getClass();
        return (NewMsgNotifyHandlerMultiInstanceExt) iMSdkContext.LJIILJJIL(NewMsgNotifyHandlerMultiInstanceExt.class);
    }

    public final NewMsgNotifyOptUtils getNewMsgNotifyOptUtils() {
        IMSdkContext iMSdkContext = this.imSdkContext;
        iMSdkContext.getClass();
        return (NewMsgNotifyOptUtils) iMSdkContext.LJIILJJIL(NewMsgNotifyOptUtils.class);
    }

    public final NotDisplayConversationManager getNotDisplayConversationManager() {
        IMSdkContext iMSdkContext = this.imSdkContext;
        iMSdkContext.getClass();
        return (NotDisplayConversationManager) iMSdkContext.LJIILJJIL(NotDisplayConversationManager.class);
    }

    public final PullMarkMessageHandlerMultiInstanceExt getPullMarkMessageHandlerMultiInstanceExt() {
        IMSdkContext iMSdkContext = this.imSdkContext;
        iMSdkContext.getClass();
        return (PullMarkMessageHandlerMultiInstanceExt) iMSdkContext.LJIILJJIL(PullMarkMessageHandlerMultiInstanceExt.class);
    }

    public final RecentCmdConvHelper getRecentCmdConvHelper() {
        return (RecentCmdConvHelper) getInstance(RecentCmdConvHelper.class);
    }

    public final RollbackMsgManager getRollbackMsgManager() {
        IMSdkContext iMSdkContext = this.imSdkContext;
        iMSdkContext.getClass();
        return (RollbackMsgManager) iMSdkContext.LJIILJJIL(RollbackMsgManager.class);
    }

    @Override // com.bytedance.im.core.client.mi.AbstractMultiInstanceObject
    public SearchUtils getSearchUtils() {
        IMSdkContext iMSdkContext = this.imSdkContext;
        iMSdkContext.getClass();
        return (SearchUtils) iMSdkContext.LJIILJJIL(SearchUtils.class);
    }

    public final SlimMessageRollBackUtils getSlimMessageRollBackUtils() {
        IMSdkContext iMSdkContext = this.imSdkContext;
        iMSdkContext.getClass();
        return (SlimMessageRollBackUtils) iMSdkContext.LJIILJJIL(SlimMessageRollBackUtils.class);
    }

    public final IMConvDBProxy getSplitConvDBProxy() {
        IMSdkContext iMSdkContext = this.imSdkContext;
        iMSdkContext.getClass();
        return (IMConvDBProxy) iMSdkContext.LJIILJJIL(IMConvDBProxy.class);
    }

    public final SplitDBRepairModel getSplitDBRepairModel() {
        IMSdkContext iMSdkContext = this.imSdkContext;
        iMSdkContext.getClass();
        return (SplitDBRepairModel) iMSdkContext.LJIILJJIL(SplitDBRepairModel.class);
    }

    public final SplitDbAsyncWriteManager getSplitDbAsyncWriteManager() {
        IMSdkContext iMSdkContext = this.imSdkContext;
        iMSdkContext.getClass();
        return (SplitDbAsyncWriteManager) iMSdkContext.LJIILJJIL(SplitDbAsyncWriteManager.class);
    }

    @Override // com.bytedance.im.core.client.mi.AbstractMultiInstanceObject
    public StrangerUtil getStrangerUtil() {
        IMSdkContext iMSdkContext = this.imSdkContext;
        iMSdkContext.getClass();
        return (StrangerUtil) iMSdkContext.LJIILJJIL(StrangerUtil.class);
    }

    public final TaskMetricCollect getTaskMetricCollect() {
        IMSdkContext iMSdkContext = this.imSdkContext;
        iMSdkContext.getClass();
        return (TaskMetricCollect) iMSdkContext.LJIILJJIL(TaskMetricCollect.class);
    }

    public final TestUtils getTestUtils() {
        IMSdkContext iMSdkContext = this.imSdkContext;
        iMSdkContext.getClass();
        return (TestUtils) iMSdkContext.LJIILJJIL(TestUtils.class);
    }

    public final ThreadReadVersionRangeManager getThreadReadVersionManager() {
        return (ThreadReadVersionRangeManager) getInstance(ThreadReadVersionRangeManager.class);
    }

    public final ThreadVersionRangeManager getThreadVersionRangeManager() {
        return (ThreadVersionRangeManager) getInstance(ThreadVersionRangeManager.class);
    }

    public final TransactionDelegate getTransactionDelegate() {
        IMSdkContext iMSdkContext = this.imSdkContext;
        iMSdkContext.getClass();
        return (TransactionDelegate) iMSdkContext.LJIILJJIL(TransactionDelegate.class);
    }

    public final TrustWorthyManager getTrustWorthyManager() {
        IMSdkContext iMSdkContext = this.imSdkContext;
        iMSdkContext.getClass();
        return (TrustWorthyManager) iMSdkContext.LJIILJJIL(TrustWorthyManager.class);
    }

    public final UnReadCountHelper getUnReadCountHelper() {
        IMSdkContext iMSdkContext = this.imSdkContext;
        iMSdkContext.getClass();
        return (UnReadCountHelper) iMSdkContext.LJIILJJIL(UnReadCountHelper.class);
    }

    public final WriteMsgCacheManager getWriteMsgCacheManager() {
        IMSdkContext iMSdkContext = this.imSdkContext;
        iMSdkContext.getClass();
        return (WriteMsgCacheManager) iMSdkContext.LJIILJJIL(WriteMsgCacheManager.class);
    }

    public final ICloudConfig getCloudConfig() {
        IMSdkContext iMSdkContext = this.imSdkContext;
        iMSdkContext.getClass();
        return ((IMSdkEnvServiceImpl) iMSdkContext.LJIILJJIL(IMSdkEnvServiceImpl.class)).getCloudConfig();
    }

    public final ConversationModelMultiInstanceExt getConversationModelMultiInstanceExt() {
        return (ConversationModelMultiInstanceExt) this.imSdkContext.getIIMSdkModelService().LIZ.LJIILJJIL(ConversationModelMultiInstanceExt.class);
    }

    @Override // com.bytedance.im.core.client.mi.AbstractMultiInstanceObject
    public IMDbHelperMultiInstanceExt getIMDbHelperMultiInstanceExt() {
        return (IMDbHelperMultiInstanceExt) this.imSdkContext.getIIMUtilService().LIZ.LJIILJJIL(IMDbHelperMultiInstanceExt.class);
    }

    public final LabelManager getLabelManager() {
        return (LabelManager) this.imSdkContext.getIIMManagerService().LIZ.LJIILJJIL(LabelManager.class);
    }

    @Override // com.bytedance.im.core.client.mi.AbstractMultiInstanceObject
    public LeakMsgRepairManager getLeakMsgRepairManager() {
        return (LeakMsgRepairManager) this.imSdkContext.getIIMManagerService().LIZ.LJIILJJIL(LeakMsgRepairManager.class);
    }

    public final LiveConsultBoxManager getLiveConsultBoxManager() {
        return (LiveConsultBoxManager) this.imSdkContext.getIIMManagerService().LIZ.LJIILJJIL(LiveConsultBoxManager.class);
    }

    public final LiveUserBoxManager getLiveUserBoxManager() {
        return (LiveUserBoxManager) this.imSdkContext.getIIMManagerService().LIZ.LJIILJJIL(LiveUserBoxManager.class);
    }

    public final RecentLinkRangeManager getRecentLinkRangeManager() {
        return (RecentLinkRangeManager) this.imSdkContext.getIIMManagerService().LIZ.LJIILJJIL(RecentLinkRangeManager.class);
    }

    public final SplitDBMigrateManager getSplitDBMigrateManager() {
        return (SplitDBMigrateManager) this.imSdkContext.getIIMManagerService().LIZ.LJIILJJIL(SplitDBMigrateManager.class);
    }

    public final boolean useOldMixChain() {
        if (getBridge().getAppId() != 350593 && !getOptions().useOldMixChain) {
            return false;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiInstanceBaseObject(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void ensureNotReachHere(String str) {
        if (!isDebug()) {
        } else {
            throw new IllegalStateException(str);
        }
    }

    public final <T> void executeDB(DbTaskParams<T> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.imSdkContext.LJ().LIZLLL(params);
    }

    public final <T> T getInstance(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return (T) this.imSdkContext.LJIILJJIL(clazz);
    }

    public final boolean useHandlerExecutor(int i) {
        if ((this.imSdkContext.getOptions().useHandlerExecutorProp & i) == i) {
            return true;
        }
        return false;
    }

    public final void runInWorkerThread(Runnable task) {
        Intrinsics.checkNotNullParameter(task, "task");
        getExecutorFactory().LLIIIZ().execute(task);
    }

    public final void serialRun(Runnable task) {
        Intrinsics.checkNotNullParameter(task, "task");
        getExecutorFactory().LLIILII().execute(task);
    }

    public final <T> void callInReceiveThread(String taskName, ITaskRunnable<T> iTaskRunnable) {
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        TaskManager taskManagerLJIL = this.imSdkContext.LJIL();
        taskManagerLJIL.LIZ(taskName, iTaskRunnable, null, taskManagerLJIL.LIZ.getIIMUtilService().getExecutorFactory().LLLLLLLLL());
    }

    public final <T> void ensureInSubThread(String taskName, ITaskRunnable<T> iTaskRunnable) {
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        this.imSdkContext.LJIL().LIZIZ(taskName, iTaskRunnable, null, true, null, false);
    }

    public final <T> void execute(String taskName, ITaskRunnable<T> runnable) {
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        execute(taskName, runnable, null);
    }

    public final <T> void execute(String taskName, ITaskRunnable<T> iTaskRunnable, ITaskCallback<T> iTaskCallback) {
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        this.imSdkContext.LJIL().execute(taskName, iTaskRunnable, iTaskCallback);
    }

    public final <T> void execute2(String taskName, ITaskRunnable<T> iTaskRunnable, Executor executor) {
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        execute(taskName, iTaskRunnable, null, executor);
    }

    public final <T> void ensureInSubThread(String taskName, ITaskRunnable<T> iTaskRunnable, ITaskCallback<T> iTaskCallback) {
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        this.imSdkContext.LJIL().LIZIZ(taskName, iTaskRunnable, iTaskCallback, true, null, false);
    }

    public final <T> void writeKvDB(String name, DbExePriority priority, ITaskRunnable<T> task) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(priority, "priority");
        Intrinsics.checkNotNullParameter(task, "task");
        this.imSdkContext.LJIIIZ().LIZIZ(name, priority, task, null);
    }

    public final <T> void execute(String taskName, ITaskRunnable<T> iTaskRunnable, ITaskCallback<T> iTaskCallback, Executor executor) {
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        this.imSdkContext.LJIL().LIZ(taskName, iTaskRunnable, iTaskCallback, executor);
    }

    public final <T> void executeDelay(String taskName, ITaskRunnable<T> iTaskRunnable, ITaskCallback<T> iTaskCallback, long j) {
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        this.imSdkContext.LJIL().LIZJ(taskName, iTaskRunnable, iTaskCallback, j, null);
    }

    public final <T> T queryKvDBSync(String name, DbExePriority priority, T t2, ITaskRunnable<T> task) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(priority, "priority");
        Intrinsics.checkNotNullParameter(task, "task");
        return (T) this.imSdkContext.LJIIIZ().LJIIJJI(name, priority, task);
    }

    public final <T> void executeRead(String taskName, DbType dbType, DbExePriority priority, ITaskRunnable<T> runnable) {
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        Intrinsics.checkNotNullParameter(dbType, "dbType");
        Intrinsics.checkNotNullParameter(priority, "priority");
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        executeDB(new DbTaskParams<>(taskName, dbType, DbAction.READ, priority, runnable));
    }

    public final <T> void executeWrite(String taskName, DbType dbType, DbExePriority priority, ITaskRunnable<T> runnable) {
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        Intrinsics.checkNotNullParameter(dbType, "dbType");
        Intrinsics.checkNotNullParameter(priority, "priority");
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        executeDB(new DbTaskParams<>(taskName, dbType, DbAction.WRITE, priority, runnable));
    }

    public final <T> void writeKvDB(String name, DbExePriority priority, ITaskRunnable<T> task, ITaskCallback<T> iTaskCallback) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(priority, "priority");
        Intrinsics.checkNotNullParameter(task, "task");
        this.imSdkContext.LJIIIZ().LIZIZ(name, priority, task, iTaskCallback);
    }

    public final <T> void executeDelay(String taskName, ITaskRunnable<T> iTaskRunnable, ITaskCallback<T> iTaskCallback, long j, Executor executor) {
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        this.imSdkContext.LJIL().LIZJ(taskName, iTaskRunnable, iTaskCallback, j, executor);
    }

    public final <T> T executeReadBlock(String taskName, DbType dbType, DbExePriority priority, T t2, ITaskRunnable<T> runnable) {
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        Intrinsics.checkNotNullParameter(dbType, "dbType");
        Intrinsics.checkNotNullParameter(priority, "priority");
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        return (T) this.imSdkContext.LJ().LJ(taskName, dbType, priority, t2, runnable);
    }

    public final <T> void executeWrite(String taskName, DbType dbType, DbExePriority priority, ITaskRunnable<T> runnable, ITaskCallback<T> iTaskCallback) {
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        Intrinsics.checkNotNullParameter(dbType, "dbType");
        Intrinsics.checkNotNullParameter(priority, "priority");
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        DbTaskParams<T> dbTaskParams = new DbTaskParams<>(taskName, dbType, DbAction.WRITE, priority, runnable);
        dbTaskParams.LJFF = iTaskCallback;
        executeDB(dbTaskParams);
    }
}
