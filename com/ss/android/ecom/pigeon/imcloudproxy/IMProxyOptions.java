package com.ss.android.ecom.pigeon.imcloudproxy;

import X.C1101040eeJ;
import java.util.Map;
import java.util.concurrent.ExecutorService;

/* loaded from: classes19.dex */
public interface IMProxyOptions {
    boolean LIZ();

    boolean LIZIZ();

    void LIZJ(C1101040eeJ c1101040eeJ);

    int getHttpContentType();

    void setAuthType(int i);

    void setAutoReportUnreadCount(boolean z, boolean z2);

    void setBizRoleWhenFetchConvReadInfo(Map<Integer, String[]> map);

    void setDefaultExecutor(ExecutorService executorService);

    void setDelConversationJudgeIndex(boolean z);

    void setDisableAck(boolean z);

    void setDisableReportMetrics(boolean z);

    void setEnableDBFlowLog(boolean z);

    void setEnableTrimSubConversation(boolean z);

    void setEnableWal(boolean z);

    void setGetConvFromDatabaseBeforeCreate(boolean z);

    void setHttpHost(String str);

    void setIMInitV2SlowdownConfig(IMProxyInitV2SlowdownConfig iMProxyInitV2SlowdownConfig);

    void setIgnoreLocalIndexReadStatus(boolean z);

    void setImSdkOptionsRetryConfig(IMProxySdkOptionsRetryConfig iMProxySdkOptionsRetryConfig);

    void setIsNetChangePullMsg(boolean z);

    void setIsOpenReadInfoQuery(boolean z);

    void setIsSwitchToForegroundPullMsg(boolean z);

    void setLoadFullMemberInfoIntoConversation(boolean z);

    void setLogMode(int i);

    void setLogOpen(boolean z);

    void setMessageModelReadIndexQueryInterval(long j);

    void setMsgOrderIndexMode(int i);

    void setNeedMsgCallbackWhenConvMiss(boolean z);

    void setNoWsPullMsg(boolean z);

    void setNotCallbackWhenSnapshotIsEmpty(boolean z);

    void setOpenMultiAppId(boolean z);

    void setOptimizePullConfig(IMProxyOptimizeConvListPullConfig iMProxyOptimizeConvListPullConfig);

    void setPaginationLoad(boolean z);

    void setPassWord(String str);

    void setPreloadConversationLimit(int i);

    void setPullConversationMode(int i);

    void setRecentLinkConfig(IMProxyRecentLinkConfig iMProxyRecentLinkConfig);

    void setReportTaskInfoConfig(int i, int i2);

    void setReportUnreadCountByInbox(boolean z);

    void setSnapshotMode(boolean z);

    void setSupportInboxType(int[] iArr);

    void setUseNewUnreadCount(boolean z);

    void setUseThreadHandlerOpt(boolean z);

    void setVersionCode(int i);
}
