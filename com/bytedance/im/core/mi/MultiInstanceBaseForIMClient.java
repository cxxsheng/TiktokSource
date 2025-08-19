package com.bytedance.im.core.mi;

import X.InterfaceC20405414m9;
import X.InterfaceC20411514n8;
import X.InterfaceC20415414nl;
import com.bytedance.im.core.client.IMEnterListMobHelper;
import com.bytedance.im.core.client.IMSDKClientTimeCostMonitor;
import com.bytedance.im.core.client.mi.AbstractMultiInstanceObject;
import com.bytedance.im.core.customer_box.manager.BoxManagerFactory;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.fold.FoldGroupBoxManager;
import com.bytedance.im.core.init.InitConfig;
import com.bytedance.im.core.internal.db.splitdb.IMDBManager;
import com.bytedance.im.core.internal.db.splitdb.repair.DBRepairModelDelegate;
import com.bytedance.im.core.internal.link.handler.IMHandlerCenter;
import com.bytedance.im.core.internal.link.handler.notify.utils.CommandMessageCompensateUtils;
import com.bytedance.im.core.internal.link.mi.WaitChecker;
import com.bytedance.im.core.internal.manager.ConCoreInfoUpdateCreatorManager;
import com.bytedance.im.core.internal.manager.MsgMultiTableOptManager;
import com.bytedance.im.core.internal.mi.RetryMessageCenter;
import com.bytedance.im.core.internal.queue.IMRequestQueueManager;
import com.bytedance.im.core.internal.task.ExecutorFactory;
import com.bytedance.im.core.internal.task_manage.delay_task.DelayTaskWrapperManager;
import com.bytedance.im.core.internal.task_manage.task_checker.TaskCheckerManager;
import com.bytedance.im.core.internal.utils.CommonUtil;
import com.bytedance.im.core.internal.utils.ConvertUtils;
import com.bytedance.im.core.internal.utils.DbReconstructUtils;
import com.bytedance.im.core.internal.utils.IMLogInternal;
import com.bytedance.im.core.internal.utils.MessageUtils;
import com.bytedance.im.core.internal.utils.ObserverUtils;
import com.bytedance.im.core.internal.utils.RecentConMsgListCache;
import com.bytedance.im.core.internal.utils.SPUtils;
import com.bytedance.im.core.internal.utils.SendMsgCache;
import com.bytedance.im.core.model.CmdPerformanceManager;
import com.bytedance.im.core.model.CmdVersionRangeManager;
import com.bytedance.im.core.model.ConvReadInfoHelper;
import com.bytedance.im.core.model.ConversationListModel;
import com.bytedance.im.core.model.GroupMemberHelper;
import com.bytedance.im.core.model.LeakMsgRepairedRangeStore;
import com.bytedance.im.core.model.MarkReadVersionRangeManager;
import com.bytedance.im.core.model.StrangerModel;
import com.bytedance.im.core.model.TempVersionRangeManager;
import com.bytedance.im.core.model.WaitDelConversationManager;
import com.bytedance.im.core.model.WaitDelMessageManager;
import com.bytedance.im.core.repair.RepairManager;
import com.bytedance.im.core.repair.db.DBRepairModel;
import com.bytedance.im.core.report.IMPerfMonitor;
import com.bytedance.im.core.report.ImSdkExceptionMonitor;
import com.bytedance.im.core.report.ReportManager;
import com.bytedance.im.core.stranger.StrangerManager;
import com.bytedance.im.core.utils.IHostUtils;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public class MultiInstanceBaseForIMClient extends AbstractMultiInstanceObject {
    public final IMSdkContext imSdkContext;

    public final boolean enableKVSplit() {
        return this.imSdkContext.LIZJ();
    }

    public final ConvertUtils getConvertUtils() {
        return this.imSdkContext.LIZLLL();
    }

    public final InterfaceC20415414nl getDbTaskManager() {
        return this.imSdkContext.LJ();
    }

    public final GroupMemberHelper getGroupMemberHelper() {
        return this.imSdkContext.LJI();
    }

    public final IHostUtils getHostUtils() {
        return this.imSdkContext.LJII();
    }

    @Override // com.bytedance.im.core.client.mi.AbstractMultiInstanceObject
    public ObserverUtils getObserverUtils() {
        return this.imSdkContext.LJIJI();
    }

    @Override // com.bytedance.im.core.client.mi.AbstractMultiInstanceObject
    public long getUid() {
        return this.imSdkContext.getUid();
    }

    public final BoxManagerFactory getBoxManagerFactory() {
        return (BoxManagerFactory) this.imSdkContext.LJIILJJIL(BoxManagerFactory.class);
    }

    public final CmdPerformanceManager getCmdPerformanceManager() {
        return (CmdPerformanceManager) this.imSdkContext.LJIILJJIL(CmdPerformanceManager.class);
    }

    public final CmdVersionRangeManager getCmdVersionRangeManager() {
        IMSdkContext iMSdkContext = this.imSdkContext;
        iMSdkContext.getClass();
        return (CmdVersionRangeManager) iMSdkContext.LJIILJJIL(CmdVersionRangeManager.class);
    }

    public final CommandMessageCompensateUtils getCommandMessageCompensateUtils() {
        return (CommandMessageCompensateUtils) this.imSdkContext.LJIILJJIL(CommandMessageCompensateUtils.class);
    }

    @Override // com.bytedance.im.core.client.mi.AbstractMultiInstanceObject
    public CommonUtil getCommonUtil() {
        return this.imSdkContext.getIIMUtilService().getCommonUtil();
    }

    public final ConCoreInfoUpdateCreatorManager getConCoreInfoUpdateCreatorManager() {
        IMSdkContext iMSdkContext = this.imSdkContext;
        iMSdkContext.getClass();
        return (ConCoreInfoUpdateCreatorManager) iMSdkContext.LJIILJJIL(ConCoreInfoUpdateCreatorManager.class);
    }

    public final DbReconstructUtils getDbReconstructUtils() {
        IMSdkContext iMSdkContext = this.imSdkContext;
        iMSdkContext.getClass();
        return (DbReconstructUtils) iMSdkContext.LJIILJJIL(DbReconstructUtils.class);
    }

    public final DelayTaskWrapperManager getDelayTaskWrapperManager() {
        IMSdkContext iMSdkContext = this.imSdkContext;
        iMSdkContext.getClass();
        return (DelayTaskWrapperManager) iMSdkContext.LJIILJJIL(DelayTaskWrapperManager.class);
    }

    public final IMEnterListMobHelper getEnterListMober() {
        return (IMEnterListMobHelper) this.imSdkContext.LJIILJJIL(IMEnterListMobHelper.class);
    }

    public final ExecutorFactory getExecutorFactory() {
        return this.imSdkContext.getIIMUtilService().getExecutorFactory();
    }

    public final InterfaceC20411514n8 getFTSSearchMsgBizDaoDelegate() {
        return this.imSdkContext.LJIIIZ().LJI();
    }

    public final IMDBManager getIMDBManager() {
        return this.imSdkContext.getIIMManagerService().getIMDBManager();
    }

    public final IMHandlerCenter getIMHandlerCenter() {
        IMSdkContext iMSdkContext = this.imSdkContext;
        iMSdkContext.getClass();
        return (IMHandlerCenter) iMSdkContext.LJIILJJIL(IMHandlerCenter.class);
    }

    @Override // com.bytedance.im.core.client.mi.AbstractMultiInstanceObject
    public IMPerfMonitor getIMPerfMonitor() {
        return this.imSdkContext.getIIMUtilService().getIMPerfMonitor();
    }

    public final IMRequestQueueManager getIMRequestQueueManager() {
        IMSdkContext iMSdkContext = this.imSdkContext;
        iMSdkContext.getClass();
        return (IMRequestQueueManager) iMSdkContext.LJIILJJIL(IMRequestQueueManager.class);
    }

    public final ImSdkExceptionMonitor getImSdkExceptionMonitor() {
        return (ImSdkExceptionMonitor) this.imSdkContext.LJIILJJIL(ImSdkExceptionMonitor.class);
    }

    public final IMSDKClientTimeCostMonitor getInitCostMonitor() {
        return (IMSDKClientTimeCostMonitor) this.imSdkContext.LJIILJJIL(IMSDKClientTimeCostMonitor.class);
    }

    @Override // com.bytedance.im.core.client.mi.AbstractMultiInstanceObject
    public LeakMsgRepairedRangeStore getLeakMsgRepairedRangeStore() {
        return this.imSdkContext.getLeakMsgRepairedRangeStore();
    }

    @Override // com.bytedance.im.core.client.mi.AbstractMultiInstanceObject
    public IMLogInternal getLog() {
        return this.imSdkContext.getIMLogInternal();
    }

    public final MarkReadVersionRangeManager getMarkReadVersionRangeManager() {
        IMSdkContext iMSdkContext = this.imSdkContext;
        iMSdkContext.getClass();
        return (MarkReadVersionRangeManager) iMSdkContext.LJIILJJIL(MarkReadVersionRangeManager.class);
    }

    @Override // com.bytedance.im.core.client.mi.AbstractMultiInstanceObject
    public MsgMultiTableOptManager getMsgMultiTableOptManager() {
        IMSdkContext iMSdkContext = this.imSdkContext;
        iMSdkContext.getClass();
        return (MsgMultiTableOptManager) iMSdkContext.LJIILJJIL(MsgMultiTableOptManager.class);
    }

    public final RepairManager getRepairManager() {
        IMSdkContext iMSdkContext = this.imSdkContext;
        iMSdkContext.getClass();
        return (RepairManager) iMSdkContext.LJIILJJIL(RepairManager.class);
    }

    @Override // com.bytedance.im.core.client.mi.AbstractMultiInstanceObject
    public ReportManager getReportManager() {
        IMSdkContext iMSdkContext = this.imSdkContext;
        iMSdkContext.getClass();
        return (ReportManager) iMSdkContext.LJIILJJIL(ReportManager.class);
    }

    public final RetryMessageCenter getRetryMessageCenter() {
        IMSdkContext iMSdkContext = this.imSdkContext;
        iMSdkContext.getClass();
        return (RetryMessageCenter) iMSdkContext.LJIILJJIL(RetryMessageCenter.class);
    }

    @Override // com.bytedance.im.core.client.mi.AbstractMultiInstanceObject
    public SPUtils getSPUtils() {
        return this.imSdkContext.LJIJJLI();
    }

    @Override // com.bytedance.im.core.client.mi.AbstractMultiInstanceObject
    public SendMsgCache getSendMsgCache() {
        IMSdkContext iMSdkContext = this.imSdkContext;
        iMSdkContext.getClass();
        return (SendMsgCache) iMSdkContext.LJIILJJIL(SendMsgCache.class);
    }

    public final StrangerModel getStrangerModel() {
        IMSdkContext iMSdkContext = this.imSdkContext;
        iMSdkContext.getClass();
        return (StrangerModel) iMSdkContext.LJIILJJIL(StrangerModel.class);
    }

    public final TaskCheckerManager getTaskCheckerManager() {
        IMSdkContext iMSdkContext = this.imSdkContext;
        iMSdkContext.getClass();
        return (TaskCheckerManager) iMSdkContext.LJIILJJIL(TaskCheckerManager.class);
    }

    public final TempVersionRangeManager getTempVersionRangeManager() {
        IMSdkContext iMSdkContext = this.imSdkContext;
        iMSdkContext.getClass();
        return (TempVersionRangeManager) iMSdkContext.LJIILJJIL(TempVersionRangeManager.class);
    }

    public final InterfaceC20405414m9 getThreadConversationManager() {
        return this.imSdkContext.getIIMManagerService().getThreadConversationManager();
    }

    @Deprecated(message = "WaitChecker后面会被干掉，不要添加新的功能和方法", replaceWith = @ReplaceWith(expression = "getDelayTaskWrapperManager", imports = {}))
    public final WaitChecker getWaitChecker() {
        IMSdkContext iMSdkContext = this.imSdkContext;
        iMSdkContext.getClass();
        return (WaitChecker) iMSdkContext.LJIILJJIL(WaitChecker.class);
    }

    public final WaitDelConversationManager getWaitDelConversationManager() {
        IMSdkContext iMSdkContext = this.imSdkContext;
        iMSdkContext.getClass();
        return (WaitDelConversationManager) iMSdkContext.LJIILJJIL(WaitDelConversationManager.class);
    }

    public final WaitDelMessageManager getWaitDelMessageManager() {
        IMSdkContext iMSdkContext = this.imSdkContext;
        iMSdkContext.getClass();
        return (WaitDelMessageManager) iMSdkContext.LJIILJJIL(WaitDelMessageManager.class);
    }

    public final boolean isDouyin() {
        if (this.imSdkContext.LIZ.getBid() == InitConfig.Bid.DOUYIN) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.im.core.client.mi.AbstractMultiInstanceObject
    public boolean isPigeon() {
        if (this.imSdkContext.LIZ.getBid() == InitConfig.Bid.PIGEON) {
            return true;
        }
        return false;
    }

    public final ConvReadInfoHelper getConvReadInfoHelper() {
        return (ConvReadInfoHelper) this.imSdkContext.getIIMUtilService().LIZ.LJIILJJIL(ConvReadInfoHelper.class);
    }

    @Override // com.bytedance.im.core.client.mi.AbstractMultiInstanceObject
    public ConversationListModel getConversationListModel() {
        return (ConversationListModel) this.imSdkContext.getIIMSdkModelService().LIZ.LJIILJJIL(ConversationListModel.class);
    }

    public final DBRepairModel getDBRepairModel() {
        return (DBRepairModel) this.imSdkContext.getIIMSdkModelService().LIZ.LJIILJJIL(DBRepairModel.class);
    }

    public final DBRepairModelDelegate getDBRepairModelDelegate() {
        return (DBRepairModelDelegate) this.imSdkContext.getIIMSdkModelService().LIZ.LJIILJJIL(DBRepairModelDelegate.class);
    }

    public final FoldGroupBoxManager getFoldGroupBoxManager() {
        return (FoldGroupBoxManager) this.imSdkContext.getIIMManagerService().LIZ.LJIILJJIL(FoldGroupBoxManager.class);
    }

    public final MessageUtils getMessageUtils() {
        return (MessageUtils) this.imSdkContext.getIIMUtilService().LIZ.LJIILJJIL(MessageUtils.class);
    }

    public final RecentConMsgListCache getRecentConMsgListCache() {
        return (RecentConMsgListCache) this.imSdkContext.getIIMUtilService().LIZ.LJIILJJIL(RecentConMsgListCache.class);
    }

    public final StrangerManager getStrangerManager() {
        return (StrangerManager) this.imSdkContext.getIIMManagerService().LIZ.LJIILJJIL(StrangerManager.class);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiInstanceBaseForIMClient(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        this.imSdkContext = imSdkContext;
    }

    public final boolean controlDbWrite(DbType dbType) {
        Intrinsics.checkNotNullParameter(dbType, "dbType");
        return this.imSdkContext.LIZIZ(dbType);
    }
}
