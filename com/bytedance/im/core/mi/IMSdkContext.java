package com.bytedance.im.core.mi;

import X.InterfaceC20399814lF;
import X.InterfaceC20412614nJ;
import X.InterfaceC20415414nl;
import android.content.Context;
import android.os.Message;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.ab_settings.ABSettingsManager;
import com.bytedance.im.core.ab_settings.ABSettingsValueMemoryCache;
import com.bytedance.im.core.client.GetUserMsgParams;
import com.bytedance.im.core.client.IMClient;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.client.IMOptions;
import com.bytedance.im.core.client.IUnReadGroupOwnerMsgConFilter;
import com.bytedance.im.core.client.mi.AbstractMultiInstanceObject;
import com.bytedance.im.core.client.mi.IBeanCreateService;
import com.bytedance.im.core.client.mi.IIMSdkClientInternal;
import com.bytedance.im.core.client.mi.IIMSdkDependencyInjectService;
import com.bytedance.im.core.client.mi.IIMSdkEnvService;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.dependency.IClientBridge;
import com.bytedance.im.core.dependency.IIMSdkDBHelper;
import com.bytedance.im.core.dependency.IImMonitor;
import com.bytedance.im.core.dependency.IImSDKMonitor;
import com.bytedance.im.core.exp.ImSdkDbTaskManagerAB;
import com.bytedance.im.core.exp.ImSdkKVSplitExp;
import com.bytedance.im.core.exp.ImSdkMsgNotShownFixAB;
import com.bytedance.im.core.init.InitConfig;
import com.bytedance.im.core.internal.db.base.IMDBProxy;
import com.bytedance.im.core.internal.db.conversation.IIMConversationDaoUtil;
import com.bytedance.im.core.internal.db.conversation.IMConversationDaoUtil;
import com.bytedance.im.core.internal.db.schema.DbSchemaChecker;
import com.bytedance.im.core.internal.db.wcdb.LocalDatabaseErrorWCDB2Handler;
import com.bytedance.im.core.internal.db.wcdb.LocalWcdb2OpenHelper;
import com.bytedance.im.core.internal.db.wrapper.delegate.IOpenHelper;
import com.bytedance.im.core.internal.link.handler.IIMHandlerCenter;
import com.bytedance.im.core.internal.link.handler.IMHandlerCenter;
import com.bytedance.im.core.internal.link.handler.notify.INewMsgNotifyHandlerMultiInstanceExt;
import com.bytedance.im.core.internal.link.handler.notify.NewMsgNotifyHandlerMultiInstanceExt;
import com.bytedance.im.core.internal.link.handler.notify.utils.CommandMessageCompensateUtils;
import com.bytedance.im.core.internal.manager.IMsgMultiTableOptManager;
import com.bytedance.im.core.internal.manager.MsgMultiTableOptManager;
import com.bytedance.im.core.internal.task.ExecutorFactory;
import com.bytedance.im.core.internal.task.TaskManager;
import com.bytedance.im.core.internal.utils.ConvertUtils;
import com.bytedance.im.core.internal.utils.DebugConfigUtils;
import com.bytedance.im.core.internal.utils.IMLogInternal;
import com.bytedance.im.core.internal.utils.LinkModeManager;
import com.bytedance.im.core.internal.utils.ObserverUtils;
import com.bytedance.im.core.internal.utils.SPUtils;
import com.bytedance.im.core.internal.utils.SendMsgCache;
import com.bytedance.im.core.label.ConversationLabelCalculator2;
import com.bytedance.im.core.metric.IIMMonitor;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.metric.ReceiverSendMsgMetricsHelper;
import com.bytedance.im.core.metric.TeaEventMonitorBuilder;
import com.bytedance.im.core.model.CheckRangeListStore;
import com.bytedance.im.core.model.FTSSearchModel;
import com.bytedance.im.core.model.GroupMemberHelper;
import com.bytedance.im.core.model.IAspectWrapper;
import com.bytedance.im.core.model.ICheckRangeListStore;
import com.bytedance.im.core.model.IMessageFilter;
import com.bytedance.im.core.model.LeakMsgRepairModelMultiInstanceExt;
import com.bytedance.im.core.model.LeakMsgRepairedRangeStore;
import com.bytedance.im.core.model.TraceStruct;
import com.bytedance.im.core.module.IModuleDepend;
import com.bytedance.im.core.module.ModuleDependImpl;
import com.bytedance.im.core.report.AspectWrapper;
import com.bytedance.im.core.report.IReportManager;
import com.bytedance.im.core.report.ReportManager;
import com.bytedance.im.core.search.ISearchUtils;
import com.bytedance.im.core.search.SearchUtils;
import com.bytedance.im.core.stranger.IStrangerUtil;
import com.bytedance.im.core.stranger.StrangerUtil;
import com.bytedance.im.core.utils.DeleteConversationUtil;
import com.bytedance.im.core.utils.IHostUtils;
import com.bytedance.im.core.utils.ISendMsgCache;
import com.bytedance.im.core.utils.ThreadPoolUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class IMSdkContext implements IIMSdkClientInternal {
    public final InitConfig LIZ;
    public long LIZIZ;
    public String LIZJ;
    public boolean LIZLLL;
    public final Lazy LJ;
    public IImSDKMonitor LJFF;
    public final AtomicBoolean LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final IMClient LJIIIZ;
    public IHostUtils LJIIJ;
    public final Lazy LJIIJJI;
    public long LJIIL;

    @Override // com.bytedance.im.core.client.mi.IIMSdkClientInternal
    public final IIMMonitor getIMMonitor() {
        return IMMonitor.LIZ;
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkClient
    public final long getInitTime() {
        return this.LJIIL;
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkClientInternal
    public final InterfaceC20412614nJ getABSettingsDepend() {
        return this.LIZ.getABSettingsDepend();
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkClientInternal
    public final Context getContext() {
        return this.LJIIIZ.getContext();
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkClientInternal
    public final IUnReadGroupOwnerMsgConFilter getGroupOwnerUnReadMsgFilter() {
        return this.LJIIIZ.getGroupOwnerUnReadMsgFilter();
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkClientInternal
    public final IIMSdkHandlerService getIMSdkHandlerService() {
        return new IMSdkHandlerServiceImpl(this);
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkClientInternal
    public final boolean isPagination() {
        return this.LJIIIZ.isPagination();
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkClient
    public final void refreshToken() {
        this.LJIIIZ.refreshToken();
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkClient
    public final void tryTriggerMobEnterList() {
        this.LJIIIZ.tryTriggerMobEnterList();
    }

    public final ConvertUtils LIZLLL() {
        return (ConvertUtils) LJIILJJIL(ConvertUtils.class);
    }

    public final InterfaceC20415414nl LJ() {
        return getIIMManagerService().getDbTaskManager();
    }

    public final ExecutorFactory LJFF() {
        return (ExecutorFactory) LJIILJJIL(ExecutorFactory.class);
    }

    public final GroupMemberHelper LJI() {
        return (GroupMemberHelper) LJIILJJIL(GroupMemberHelper.class);
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkClient
    /* renamed from: LJIIIIZZ, reason: merged with bridge method [inline-methods] */
    public final IMManagerServiceImpl getIIMManagerService() {
        return (IMManagerServiceImpl) LJIILJJIL(IMManagerServiceImpl.class);
    }

    public final InterfaceC20399814lF LJIIIZ() {
        return (InterfaceC20399814lF) LJIILJJIL(IMSdkDaoService.class);
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkClient
    /* renamed from: LJIIJ, reason: merged with bridge method [inline-methods] */
    public final IMSdkModelServiceImpl getIIMSdkModelService() {
        return (IMSdkModelServiceImpl) LJIILJJIL(IMSdkModelServiceImpl.class);
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkClient
    /* renamed from: LJIIJJI, reason: merged with bridge method [inline-methods] */
    public final IMUtilServiceImpl getIIMUtilService() {
        return (IMUtilServiceImpl) LJIILJJIL(IMUtilServiceImpl.class);
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkClientInternal
    /* renamed from: LJIIL, reason: merged with bridge method [inline-methods] */
    public final IMDBProxy getIMDBProxy() {
        return (IMDBProxy) LJIILJJIL(IMDBProxy.class);
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkClientInternal
    /* renamed from: LJIILIIL, reason: merged with bridge method [inline-methods] */
    public final IMLogInternal getIMLogInternal() {
        return (IMLogInternal) LJIILJJIL(IMLogInternal.class);
    }

    public final LeakMsgRepairModelMultiInstanceExt LJIILL() {
        return (LeakMsgRepairModelMultiInstanceExt) LJIILJJIL(LeakMsgRepairModelMultiInstanceExt.class);
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkClientInternal
    /* renamed from: LJIILLIIL, reason: merged with bridge method [inline-methods] */
    public final LeakMsgRepairedRangeStore getLeakMsgRepairedRangeStore() {
        return (LeakMsgRepairedRangeStore) LJIILJJIL(LeakMsgRepairedRangeStore.class);
    }

    public final LinkModeManager LJIIZILJ() {
        return (LinkModeManager) LJIILJJIL(LinkModeManager.class);
    }

    public final LocalDatabaseErrorWCDB2Handler LJIJ() {
        return (LocalDatabaseErrorWCDB2Handler) LJIILJJIL(LocalDatabaseErrorWCDB2Handler.class);
    }

    public final ObserverUtils LJIJI() {
        return (ObserverUtils) LJIILJJIL(ObserverUtils.class);
    }

    public final ReceiverSendMsgMetricsHelper LJIJJ() {
        return (ReceiverSendMsgMetricsHelper) LJIILJJIL(ReceiverSendMsgMetricsHelper.class);
    }

    public final SPUtils LJIJJLI() {
        return (SPUtils) LJIILJJIL(SPUtils.class);
    }

    public final TaskManager LJIL() {
        return (TaskManager) LJIILJJIL(TaskManager.class);
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkClientInternal
    public final ABSettingsValueMemoryCache getABSettingsCache() {
        return (ABSettingsValueMemoryCache) this.LJIIJJI.getValue();
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkClientInternal
    public final IAspectWrapper getAspectWrapper() {
        return (IAspectWrapper) LJIILJJIL(AspectWrapper.class);
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkClient
    public final IBeanCreateService getBeanCreateService() {
        return (IBeanCreateService) LJIILJJIL(BeanCreateServiceImpl.class);
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkClientInternal
    public final IClientBridge getBridge() {
        IClientBridge bridge = this.LJIIIZ.getBridge();
        Intrinsics.checkNotNullExpressionValue(bridge, "getBridge(...)");
        return bridge;
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkClientInternal
    public final ICheckRangeListStore getCheckRangeListStore() {
        return (CheckRangeListStore) LJIILJJIL(CheckRangeListStore.class);
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkClientInternal
    public final ConversationLabelCalculator2 getConversationLabelCalculator2() {
        ConversationLabelCalculator2 conversationLabelCalculator2 = this.LJIIIZ.getConversationLabelCalculator2();
        Intrinsics.checkNotNullExpressionValue(conversationLabelCalculator2, "getConversationLabelCalculator2(...)");
        return conversationLabelCalculator2;
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkClientInternal
    public final IMessageFilter getHintMessageFilter() {
        IMessageFilter hintMessageFilter = this.LJIIIZ.getHintMessageFilter();
        Intrinsics.checkNotNullExpressionValue(hintMessageFilter, "getHintMessageFilter(...)");
        return hintMessageFilter;
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkClient
    public final IIMSdkDependencyInjectService getIIMSdkDependencyInjectService() {
        return (IMSdkDependencyInjectServiceImpl) LJIILJJIL(IMSdkDependencyInjectServiceImpl.class);
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkClient
    public final IIMSdkEnvService getIIMSdkEnvService() {
        return (IMSdkEnvServiceImpl) LJIILJJIL(IMSdkEnvServiceImpl.class);
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkClientInternal
    public final IImMonitor getIImMonitor() {
        IMMonitor.LIZ.getClass();
        Intrinsics.checkNotNullParameter(this, "imSdkContext");
        return IMMonitor.LIZIZ;
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkClientInternal
    public final IIMConversationDaoUtil getIMConversationDaoUtil() {
        return (IMConversationDaoUtil) LJIILJJIL(IMConversationDaoUtil.class);
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkClient
    public final IIMSdkDBHelper getIMDBHelper() {
        return (IIMSdkDBHelper) this.LJII.getValue();
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkClient
    public final IIMHandlerCenter getIMHandlerCenter() {
        return (IMHandlerCenter) LJIILJJIL(IMHandlerCenter.class);
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkClientInternal
    public final IModuleDepend getModuleDepend() {
        return (IModuleDepend) LJIILJJIL(ModuleDependImpl.class);
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkClientInternal
    public final IMsgMultiTableOptManager getMsgMultiTableOptManager() {
        return (MsgMultiTableOptManager) LJIILJJIL(MsgMultiTableOptManager.class);
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkClientInternal
    public final INewMsgNotifyHandlerMultiInstanceExt getNewMsgNotifyHandlerMultiInstanceExt() {
        return (NewMsgNotifyHandlerMultiInstanceExt) LJIILJJIL(NewMsgNotifyHandlerMultiInstanceExt.class);
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkClient
    public final IMOptions getOptions() {
        IMOptions options = this.LJIIIZ.getOptions();
        Intrinsics.checkNotNullExpressionValue(options, "getOptions(...)");
        return options;
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkClientInternal
    public final IReportManager getReportManager() {
        return (ReportManager) LJIILJJIL(ReportManager.class);
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkClientInternal
    public final ISearchUtils getSearchUtils() {
        return (SearchUtils) LJIILJJIL(SearchUtils.class);
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkClientInternal
    public final ISendMsgCache getSendMsgCache() {
        return (SendMsgCache) LJIILJJIL(SendMsgCache.class);
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkClientInternal
    public final IStrangerUtil getStrangerUtil() {
        return (StrangerUtil) LJIILJJIL(StrangerUtil.class);
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkClientInternal
    public final boolean isDebug() {
        return ((AbstractMultiInstanceObject) LJIILJJIL(DebugConfigUtils.class)).isDebug();
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkClientInternal
    public final boolean isPigeon() {
        if (this.LIZ.getBid() == InitConfig.Bid.PIGEON) {
            return true;
        }
        return false;
    }

    public final boolean LIZJ() {
        ImSdkKVSplitExp.LIZ.getClass();
        Intrinsics.checkNotNullParameter(this, "context");
        ABSettingsManager.LIZ.getClass();
        if (ABSettingsManager.LIZIZ(this, "im_sdk_kv_split", 0, false) != 1) {
            return false;
        }
        return true;
    }

    public final IHostUtils LJII() {
        IHostUtils iHostUtils = this.LJIIJ;
        if (iHostUtils == null) {
            IHostUtils hostUtils = getBridge().getHostUtils();
            this.LJIIJ = hostUtils;
            Intrinsics.checkNotNull(hostUtils);
            return hostUtils;
        }
        return iHostUtils;
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkClient
    public final void onAppEnterForeground() {
        if (!this.LJIIIZ.isLogin()) {
            return;
        }
        LJIJI().getClass();
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkClient
    public final void onSessionListTabShow() {
        if (!this.LJIIIZ.isLogin()) {
            return;
        }
        LJIJI().getBoxPreloadHelper().g3();
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkClient
    public final void release() {
        ThreadPoolUtil threadPoolUtil = ThreadPoolUtil.LIZ;
        ALambdaS872S0100000_41 aLambdaS872S0100000_41 = new ALambdaS872S0100000_41(this, 79);
        threadPoolUtil.getClass();
        ThreadPoolUtil.LIZ(this, "IMSdkContext_release", aLambdaS872S0100000_41);
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkClient
    public final String getSecUid() {
        if (!this.LJI.get()) {
            String secUid = getBridge().getSecUid();
            Intrinsics.checkNotNullExpressionValue(secUid, "getSecUid(...)");
            return secUid;
        }
        String str = this.LIZJ;
        if (str == null || str.length() == 0) {
            String secUid2 = getBridge().getSecUid();
            Intrinsics.checkNotNullExpressionValue(secUid2, "getSecUid(...)");
            this.LIZJ = secUid2;
        }
        return this.LIZJ;
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkClient
    public final long getUid() {
        if (!this.LJI.get()) {
            return getBridge().getUid();
        }
        if (this.LIZIZ == 0) {
            this.LIZIZ = getBridge().getUid();
        }
        return this.LIZIZ;
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkClient
    public final void onAppEnterBackground() {
        if (!this.LJIIIZ.isLogin()) {
            return;
        }
        ObserverUtils observerUtilsLJIJI = LJIJI();
        observerUtilsLJIJI.getClass();
        DbSchemaChecker dbSchemaChecker = (DbSchemaChecker) observerUtilsLJIJI.getInstance(DbSchemaChecker.class);
        IMSdkContext context = dbSchemaChecker.imSdkContext;
        Intrinsics.checkNotNullParameter(context, "context");
        ABSettingsManager.LIZ.getClass();
        if (ABSettingsManager.LIZ(context, "im_sdk_db_schema_check", false, false)) {
            long jLIZIZ = dbSchemaChecker.i3().LIZIZ();
            SPUtils sPUtils = dbSchemaChecker.getSPUtils();
            if (System.currentTimeMillis() - sPUtils.a.getLong(sPUtils.f4("db_schema_check_time"), 0L) > jLIZIZ && !dbSchemaChecker.l3()) {
                dbSchemaChecker.k3().removeMessages(1);
                Message messageObtain = Message.obtain();
                messageObtain.what = 1;
                messageObtain.obj = "checkAndRepair";
                dbSchemaChecker.b = true;
                dbSchemaChecker.k3().sendMessageDelayed(messageObtain, dbSchemaChecker.i3().LIZ());
            }
        }
        if (observerUtilsLJIJI.getSearchUtils().i3()) {
            FTSSearchModel fTSSearchModel = (FTSSearchModel) observerUtilsLJIJI.getInstance(FTSSearchModel.class);
            if (!fTSSearchModel.b) {
                synchronized (fTSSearchModel) {
                    if (!fTSSearchModel.b) {
                        fTSSearchModel.h3();
                        fTSSearchModel.b = true;
                    }
                }
            }
        }
        CommandMessageCompensateUtils commandMessageCompensateUtils = observerUtilsLJIJI.getCommandMessageCompensateUtils();
        int i = commandMessageCompensateUtils.c + 1;
        commandMessageCompensateUtils.c = i;
        if (i > commandMessageCompensateUtils.imSdkContext.getOptions().maxBackgroundCompensateTimes) {
            commandMessageCompensateUtils.logi("reach max background compensate time, return");
        } else {
            commandMessageCompensateUtils.n3();
        }
        observerUtilsLJIJI.getCheckDuplicateShortIdUtils().h3();
        ((DeleteConversationUtil) observerUtilsLJIJI.getInstance(DeleteConversationUtil.class)).q3();
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkClient
    public final void setBridge(IClientBridge iClientBridge) {
        this.LJIIIZ.setBridge(iClientBridge);
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkClient
    public final void syncMsgByUser(GetUserMsgParams getUserMsgParams) {
        this.LJIIIZ.syncMsgByUser(getUserMsgParams);
    }

    public final boolean LIZ(DbType dbType) {
        Intrinsics.checkNotNullParameter(dbType, "dbType");
        return ImSdkDbTaskManagerAB.LIZ(this, dbType).LIZ();
    }

    public final boolean LIZIZ(DbType dbType) {
        Intrinsics.checkNotNullParameter(dbType, "dbType");
        return ImSdkDbTaskManagerAB.LIZ(this, dbType).LIZIZ();
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkClientInternal
    public final String convertMap2(Map<String, String> map) {
        LIZLLL().getClass();
        return ConvertUtils.s3(map);
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkClient
    public final void logout(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        this.LJIIIZ.logout(from);
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkClientInternal
    public final boolean needCalculate(com.bytedance.im.core.model.Message lastMsg) {
        Intrinsics.checkNotNullParameter(lastMsg, "lastMsg");
        return this.LJIIIZ.getSortOrderCalculator().needCalculate(lastMsg);
    }

    public IMSdkContext(InitConfig mInitConfig) {
        Intrinsics.checkNotNullParameter(mInitConfig, "mInitConfig");
        this.LIZ = mInitConfig;
        this.LIZJ = "";
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(95));
        this.LJI = new AtomicBoolean(false);
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 78));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 77));
        IMClient iMClient = new IMClient(this);
        this.LJIIIZ = iMClient;
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(68));
        this.LJIIL = -1L;
        Context appContext = mInitConfig.getAppContext();
        IClientBridge iClientBridgeLIZIZ = mInitConfig.LIZIZ();
        if (appContext != null && iClientBridgeLIZIZ != null) {
            iMClient.preInit(appContext, iClientBridgeLIZIZ, "IMSdkContext_<init>");
        }
    }

    public final <T> T LJJ(Class<T> cls) {
        try {
            return cls.getDeclaredConstructor(IMSdkContext.class).newInstance(this);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.mi.ims15", "rea1gins1", "java/lang/Exception", ProfileManager.VERSION);
            try {
                return cls.getDeclaredConstructor(IIMSdkClientInternal.class).newInstance(this);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.i.co.mi.ims15", "gimcliint1ins1", "java/lang/Exception", ProfileManager.VERSION);
                return cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> T LJIILJJIL(Class<T> clazz) {
        IMSdkContext iMSdkContext;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        T t2 = (T) ((ConcurrentHashMap) this.LJ.getValue()).get(clazz);
        if (t2 == null) {
            if (this.LIZLLL) {
                iMSdkContext = clazz;
            } else {
                iMSdkContext = this;
            }
            synchronized (iMSdkContext) {
                if (((ConcurrentHashMap) this.LJ.getValue()).get(clazz) == null) {
                    T t3 = (T) LJJ(clazz);
                    IImSDKMonitor iImSDKMonitor = this.LJFF;
                    if (iImSDKMonitor != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("new instance ");
                        if (t3 == null) {
                            numValueOf = null;
                        } else {
                            numValueOf = Integer.valueOf(t3.hashCode());
                        }
                        sb.append(numValueOf);
                        sb.append(' ');
                        sb.append(t3);
                        iImSDKMonitor.alogi("imsdk", StringBuilderCache.release(sb), null);
                    }
                    ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.LJ.getValue();
                    Intrinsics.checkNotNull(t3, "null cannot be cast to non-null type kotlin.Any");
                    concurrentHashMap.put(clazz, t3);
                    return t3;
                }
                return (T) ((ConcurrentHashMap) this.LJ.getValue()).get(clazz);
            }
        }
        return t2;
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkClient
    public final void clearData(String aid, String uid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(uid, "uid");
        this.LJIIIZ.clearData(aid, uid);
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkClient
    public final void login(String from, IMEnum.LoginSdkSource source) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(source, "source");
        this.LJIIIZ.login(from, source);
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkClientInternal
    public final void recover(boolean z, String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        this.LJIIIZ.recover(z, from);
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkClient
    public final void onGetWsMsg(String encodeType, byte[] payload, TraceStruct traceParam) {
        Intrinsics.checkNotNullParameter(encodeType, "encodeType");
        Intrinsics.checkNotNullParameter(payload, "payload");
        Intrinsics.checkNotNullParameter(traceParam, "traceParam");
        this.LJIIIZ.onGetWsMsg(encodeType, payload, traceParam);
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkClient
    public final void preInit(Context context, IClientBridge bridge, String from) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        Intrinsics.checkNotNullParameter(from, "from");
        this.LJIIIZ.preInit(context, bridge, from);
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkClientInternal
    public final IOpenHelper createLocalWcdbOpenHelper(Context context, String dbName, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dbName, "dbName");
        return new LocalWcdb2OpenHelper(this, context, dbName, i, DbType.SINGLE);
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkClientInternal
    public final void mobSdkDbUpdateErr(int i, int i2, Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this);
        teaEventMonitorBuilder.LIZ = "imsdk_db_update_err";
        teaEventMonitorBuilder.LIZ(Integer.valueOf(i), "old_version");
        teaEventMonitorBuilder.LIZ(Integer.valueOf(i2), "new_version");
        teaEventMonitorBuilder.LIZ(e, "error_stack");
        teaEventMonitorBuilder.LIZLLL();
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkClientInternal
    public final IOpenHelper createLocalWcdbOpenHelper(Context context, String name, byte[] password, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(password, "password");
        return new LocalWcdb2OpenHelper(this, context, name, password, i, DbType.SINGLE);
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkClient
    public final void init(Context context, IMOptions options, IClientBridge iClientBridge, String from, IImSDKMonitor iImSDKMonitor) {
        long uid;
        String secUid;
        IHostUtils hostUtils;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(from, "from");
        this.LJFF = iImSDKMonitor;
        this.LJIIIZ.init(context, options, iClientBridge, from);
        if (iClientBridge != null) {
            uid = iClientBridge.getUid();
        } else {
            uid = this.LIZIZ;
        }
        this.LIZIZ = uid;
        if (iClientBridge == null || (secUid = iClientBridge.getSecUid()) == null) {
            secUid = this.LIZJ;
        }
        this.LIZJ = secUid;
        this.LIZLLL = ImSdkMsgNotShownFixAB.LIZ(this).getEnableFixSdkServiceLock();
        if (iClientBridge != null) {
            hostUtils = iClientBridge.getHostUtils();
        } else {
            hostUtils = null;
        }
        this.LJIIJ = hostUtils;
        this.LJI.set(true);
        this.LJIIL = System.currentTimeMillis();
    }
}
