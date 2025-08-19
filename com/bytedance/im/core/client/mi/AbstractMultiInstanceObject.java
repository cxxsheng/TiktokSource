package com.bytedance.im.core.client.mi;

import X.InterfaceC20435314qy;
import android.content.Context;
import com.bytedance.im.core.ab_settings.ABSettingsManager;
import com.bytedance.im.core.abtest.GroupErrorProcessConfig;
import com.bytedance.im.core.client.IMOptions;
import com.bytedance.im.core.client.IUnReadGroupOwnerMsgConFilter;
import com.bytedance.im.core.client.OptimizeConvListPullConfig;
import com.bytedance.im.core.client.RecentLinkConfig;
import com.bytedance.im.core.dependency.IClientBridge;
import com.bytedance.im.core.dependency.IIMSdkDBHelper;
import com.bytedance.im.core.internal.db.base.IIMDBProxy;
import com.bytedance.im.core.internal.db.base.IIMDbHelperMultiInstanceExt;
import com.bytedance.im.core.internal.db.conversation.IIMConversationDaoUtil;
import com.bytedance.im.core.internal.db.wrapper.delegate.IOpenHelper;
import com.bytedance.im.core.internal.link.handler.notify.INewMsgNotifyHandlerMultiInstanceExt;
import com.bytedance.im.core.internal.manager.IMsgMultiTableOptManager;
import com.bytedance.im.core.internal.task.ITaskManager;
import com.bytedance.im.core.internal.utils.ICommonUtil;
import com.bytedance.im.core.internal.utils.IObserverUtils;
import com.bytedance.im.core.internal.utils.ISPUtilsExposeAbility;
import com.bytedance.im.core.label.ConversationLabelCalculator2;
import com.bytedance.im.core.metric.IIMMonitor;
import com.bytedance.im.core.mi.IIMSdkHandlerService;
import com.bytedance.im.core.model.IAspectWrapper;
import com.bytedance.im.core.model.ICheckRangeListStore;
import com.bytedance.im.core.model.IConversationListModel;
import com.bytedance.im.core.model.ILeakMsgRepairManager;
import com.bytedance.im.core.model.ILeakMsgRepairedRangeStore;
import com.bytedance.im.core.model.IMessageFilter;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.module.IModuleDepend;
import com.bytedance.im.core.report.IIMPerfMonitor;
import com.bytedance.im.core.report.IReportManager;
import com.bytedance.im.core.search.ISearchUtils;
import com.bytedance.im.core.stranger.IStrangerUtil;
import com.bytedance.im.core.utils.IIMModuleTag;
import com.bytedance.im.core.utils.ISendMsgCache;
import com.bytedance.im.core.utils.ImsdkModuleTag;
import com.bytedance.im.core.utils.TraceLogParams;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public class AbstractMultiInstanceObject {
    public final IIMSdkClientInternal sdkContext;

    public final boolean enableFilterSortOrder() {
        return true;
    }

    public final void logD(ImsdkModuleTag tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        logD$default(this, tag, msg, null, 4, null);
    }

    public final void logI(ImsdkModuleTag tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        logI$default(this, tag, msg, null, 4, null);
    }

    public final IIMSdkClientInternal getSdkContext() {
        return this.sdkContext;
    }

    public final boolean enableNotDisplayConversation() {
        return getOptions().enableNotDisplayConversation;
    }

    public final IAspectWrapper getAspectWrapper() {
        return this.sdkContext.getAspectWrapper();
    }

    public IClientBridge getBridge() {
        return this.sdkContext.getBridge();
    }

    public ICheckRangeListStore getCheckRangeListStore() {
        return this.sdkContext.getCheckRangeListStore();
    }

    public ConversationLabelCalculator2 getConversationLabelCalculator2() {
        return this.sdkContext.getConversationLabelCalculator2();
    }

    public IUnReadGroupOwnerMsgConFilter getGroupOwnerUnReadMsgFilter() {
        return this.sdkContext.getGroupOwnerUnReadMsgFilter();
    }

    public IMessageFilter getHintMessageFilter() {
        return this.sdkContext.getHintMessageFilter();
    }

    public IIMConversationDaoUtil getIMConversationDaoUtil() {
        return this.sdkContext.getIMConversationDaoUtil();
    }

    public IIMDBProxy getIMDBProxy() {
        return this.sdkContext.getIMDBProxy();
    }

    public final IIMSdkHandlerService getIMHandlerService() {
        return this.sdkContext.getIMSdkHandlerService();
    }

    public final IIMMonitor getIMMonitor() {
        return this.sdkContext.getIMMonitor();
    }

    public ILeakMsgRepairedRangeStore getLeakMsgRepairedRangeStore() {
        return this.sdkContext.getLeakMsgRepairedRangeStore();
    }

    public InterfaceC20435314qy getLog() {
        return this.sdkContext.getIMLogInternal();
    }

    public final IModuleDepend getModuleDepend() {
        return this.sdkContext.getModuleDepend();
    }

    public IMsgMultiTableOptManager getMsgMultiTableOptManager() {
        return this.sdkContext.getMsgMultiTableOptManager();
    }

    public INewMsgNotifyHandlerMultiInstanceExt getNewMsgNotifyHandlerMultiInstanceExt() {
        return this.sdkContext.getNewMsgNotifyHandlerMultiInstanceExt();
    }

    public IReportManager getReportManager() {
        return this.sdkContext.getReportManager();
    }

    public ISearchUtils getSearchUtils() {
        return this.sdkContext.getSearchUtils();
    }

    public ISendMsgCache getSendMsgCache() {
        return this.sdkContext.getSendMsgCache();
    }

    public IStrangerUtil getStrangerUtil() {
        return this.sdkContext.getStrangerUtil();
    }

    public long getUid() {
        return this.sdkContext.getUid();
    }

    public final boolean groupMemberOpt() {
        return getOptions().groupMemberOpt;
    }

    public boolean isDebug() {
        return this.sdkContext.isDebug();
    }

    public boolean isPagination() {
        return this.sdkContext.isPagination();
    }

    public final boolean isPaginationLoad() {
        return getOptions().paginationLoad;
    }

    public boolean isPigeon() {
        return this.sdkContext.isPigeon();
    }

    public final boolean loadFullMemberInfoIntoConversation() {
        return getOptions().loadFullMemberInfoIntoConversation;
    }

    public final boolean serializeExtOpt() {
        return getOptions().serializeExtOpt;
    }

    public final boolean useNewUnreadCount() {
        return getOptions().useNewUnreadCount;
    }

    public ICommonUtil getCommonUtil() {
        return this.sdkContext.getIIMUtilService().getCommonUtil();
    }

    public IConversationListModel getConversationListModel() {
        IConversationListModel conversationListModel = this.sdkContext.getIIMSdkModelService().getConversationListModel();
        Intrinsics.checkNotNullExpressionValue(conversationListModel, "getConversationListModel(...)");
        return conversationListModel;
    }

    public final IIMSdkDBHelper getIMDBHelper() {
        IIMSdkDBHelper iMDBHelper = this.sdkContext.getIMDBHelper();
        Intrinsics.checkNotNullExpressionValue(iMDBHelper, "getIMDBHelper(...)");
        return iMDBHelper;
    }

    public IIMDbHelperMultiInstanceExt getIMDbHelperMultiInstanceExt() {
        return this.sdkContext.getIIMUtilService().getIMDbHelperMultiInstanceExt();
    }

    public IIMPerfMonitor getIMPerfMonitor() {
        return this.sdkContext.getIIMUtilService().getIMPerfMonitor();
    }

    public ILeakMsgRepairManager getLeakMsgRepairManager() {
        return this.sdkContext.getIIMManagerService().getLeakMsgRepairManager();
    }

    public IObserverUtils getObserverUtils() {
        return this.sdkContext.getIIMUtilService().getObserverUtils();
    }

    public final OptimizeConvListPullConfig getOptimizeConvListPullConfig() {
        OptimizeConvListPullConfig optimizeConvListPullConfig = getOptions().optimizeConvListPullConfig;
        Intrinsics.checkNotNullExpressionValue(optimizeConvListPullConfig, "optimizeConvListPullConfig");
        return optimizeConvListPullConfig;
    }

    public IMOptions getOptions() {
        IMOptions options = this.sdkContext.getOptions();
        Intrinsics.checkNotNullExpressionValue(options, "getOptions(...)");
        return options;
    }

    public final RecentLinkConfig getRecentLinkConfig() {
        RecentLinkConfig recentLinkConfig = getOptions().recentLinkConfig;
        Intrinsics.checkNotNullExpressionValue(recentLinkConfig, "recentLinkConfig");
        return recentLinkConfig;
    }

    public ISPUtilsExposeAbility getSPUtils() {
        return this.sdkContext.getIIMUtilService().getSPUtils();
    }

    public final ITaskManager getTaskManager() {
        return this.sdkContext.getIIMUtilService().getTaskManager();
    }

    public final boolean isEnableMessageNotFloatAndNotHint() {
        return getBridge().isEnableMessageNotFloatAndNotHint();
    }

    public Context getContext() {
        Context context = this.sdkContext.getContext();
        if (context == null && isDebug()) {
            throw new IllegalStateException("context is null, make sure has init before call getContext");
        }
        return context;
    }

    public final int groupErrorProcessNum() {
        IIMSdkClientInternal context = this.sdkContext;
        Intrinsics.checkNotNullParameter(context, "context");
        ABSettingsManager aBSettingsManager = ABSettingsManager.LIZ;
        GroupErrorProcessConfig groupErrorProcessConfig = new GroupErrorProcessConfig();
        aBSettingsManager.getClass();
        return ((GroupErrorProcessConfig) ABSettingsManager.LIZLLL(context, "im_sdk_group_check_user_info", groupErrorProcessConfig, true)).LIZ();
    }

    public final String convertMap2(Map<String, String> map) {
        return this.sdkContext.convertMap2(map);
    }

    public final void loge(String str) {
        getLog().e(str);
    }

    public final void logw(String str) {
        getLog().w(str);
    }

    public AbstractMultiInstanceObject(IIMSdkClientInternal sdkContext) {
        Intrinsics.checkNotNullParameter(sdkContext, "sdkContext");
        this.sdkContext = sdkContext;
    }

    public final boolean needCalculate(Message lastMsg) {
        Intrinsics.checkNotNullParameter(lastMsg, "lastMsg");
        return this.sdkContext.needCalculate(lastMsg);
    }

    public final void logDbFlow(String str) {
        if (!getOptions().debuggable) {
            return;
        }
        getLog().LIZ(str);
    }

    public final void logd(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (!getOptions().debuggable) {
            return;
        }
        getLog().d(msg);
    }

    public final void logi(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        TraceLogParams.LIZLLL.getClass();
        TraceLogParams traceLogParams = (TraceLogParams) TraceLogParams.Companion.LIZ().get();
        if (traceLogParams == null) {
            getLog().i(msg);
        } else {
            logi(traceLogParams.LIZ, msg);
        }
    }

    public final void logi(String str, String str2) {
        getLog().i(str, str2);
    }

    public final void loge(String str, String str2) {
        getLog().e(str, str2);
    }

    public final void logi(String str, Throwable th) {
        getLog().LIZIZ(str, th);
    }

    public void recover(boolean z, String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        this.sdkContext.recover(z, from);
    }

    @Deprecated(message = "用无参方法替代")
    public final void logd(String str, String str2) {
        if (!getOptions().debuggable) {
            return;
        }
        getLog().d(str, str2);
    }

    public final void logi(IIMModuleTag moduleTag, String msg) {
        Intrinsics.checkNotNullParameter(moduleTag, "moduleTag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        getLog().logI(moduleTag, msg, null);
    }

    public final TraceLogParams startTrace(IIMModuleTag tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        TraceLogParams.Companion companion = TraceLogParams.LIZLLL;
        long jCurrentTimeMillis = System.currentTimeMillis();
        companion.getClass();
        TraceLogParams traceLogParamsLIZIZ = TraceLogParams.Companion.LIZIZ(tag, jCurrentTimeMillis);
        getLog().logI(tag, msg, null);
        return traceLogParamsLIZIZ;
    }

    public final void loge(String msg, Throwable e) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(e, "e");
        getLog().e(msg, e);
    }

    public final void mobSdkDbUpdateErr(int i, int i2, Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        this.sdkContext.mobSdkDbUpdateErr(i, i2, e);
    }

    public final IOpenHelper createLocalWcdbOpenHelper(Context context, String dbName, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dbName, "dbName");
        return this.sdkContext.createLocalWcdbOpenHelper(context, dbName, i);
    }

    public final void logI(ImsdkModuleTag tag, String msg, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        getLog().logI(tag, msg, map);
    }

    public final void loge(String msg, Throwable e, boolean z) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(e, "e");
        getLog().LIZJ(msg, e, Boolean.valueOf(z));
    }

    public final void logD(ImsdkModuleTag tag, String msg, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (!getOptions().debuggable) {
            return;
        }
        getLog().logD(tag, msg, map);
    }

    public final IOpenHelper createLocalWcdbOpenHelper(Context context, String name, byte[] password, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(password, "password");
        return this.sdkContext.createLocalWcdbOpenHelper(context, name, password, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void logD$default(AbstractMultiInstanceObject abstractMultiInstanceObject, ImsdkModuleTag imsdkModuleTag, String str, Map map, int i, Object obj) {
        if (obj == null) {
            if ((i & 4) != 0) {
                map = null;
            }
            abstractMultiInstanceObject.logD(imsdkModuleTag, str, map);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logD");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void logI$default(AbstractMultiInstanceObject abstractMultiInstanceObject, ImsdkModuleTag imsdkModuleTag, String str, Map map, int i, Object obj) {
        if (obj == null) {
            if ((i & 4) != 0) {
                map = null;
            }
            abstractMultiInstanceObject.logI(imsdkModuleTag, str, map);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logI");
    }
}
