package com.bytedance.im.core.client;

import X.C20463414vV;
import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.im.core.abtest.ContinueConfirmConfig;
import com.bytedance.im.core.abtest.GetUserMsgOptConfig;
import com.bytedance.im.core.abtest.InitUnreadConfig;
import com.bytedance.im.core.abtest.MessageSendRetryConfig;
import com.bytedance.im.core.abtest.RollBackMsgConfig;
import com.bytedance.im.core.dependency.config.IMInitV2SlowdownConfig;
import com.bytedance.im.core.exp.OptConfig;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Map;
import java.util.concurrent.ExecutorService;

/* loaded from: classes37.dex */
public final class IMOptions implements Parcelable {
    public static final Parcelable.Creator<IMOptions> CREATOR = new C445510HSg(IMOptions.class);
    public int ConsultConversationLruSize;
    public boolean adjustConversationCheck;
    public boolean aggressiveConversationCache;
    public boolean allowDBReconstructExp;
    public long appStartTime;
    public int authType;
    public boolean autoMergeAttachment;
    public boolean autoRetrySend;
    public long autoRetryTimeoutMs;
    public long batchGetConversionParticipantsReadIndexFrequency;
    public Map<Integer, String[]> bizRoleWhenFetchConvReadInfo;
    public String channel;
    public int checkConvPages;
    public boolean clearTaskCallback;
    public int commitErrorLimit;
    public int commitLimit;
    public ContinueConfirmConfig continueConfirmConfig;
    public boolean crashWhenCatchExceptionInLocalTest;
    public int creatorChatOptExpVal;
    public boolean debuggable;
    public double defaultApplogRate;
    public ExecutorService defaultExecutor;
    public boolean delConversationJudgeIndex;
    public boolean disableAck;
    public boolean disableGetUserMsgByType;
    public boolean disableReportMetrics;
    public boolean enableDistributeInboxTypeToGetReadInfo;
    public boolean enableIncrementLabelConversation;
    public boolean enableInitVersionOpt;
    public boolean enableLiveConsult;
    public boolean enableMarkRetryInfo;
    public boolean enableMergePiegonIMCloudSdk;
    public boolean enableNewCmdProcessPipeline;
    public boolean enableNotDisplayConversation;
    public boolean enableOptMarkRead;
    public boolean enableRequestAsync;
    public boolean enableStranger;
    public boolean enableTrimSubConversation;
    public boolean enableTrustedCertAuth;
    public boolean enableWal;
    public int firstLoadConversationCount;
    public int fixConvMergeNum;
    public boolean getConvFromDatabaseBeforeCreate;
    public int getMsgReadStatusMinNetRequestInterval;
    public GetUserMsgOptConfig getUserMsgOptConfig;
    public boolean groupMemberOpt;
    public boolean handlerThreadOp;
    public int httpContentType;
    public int httpDataMode;
    public String httpHost;
    public boolean ignoreLocalIndexReadStatus;
    public IMInitV2SlowdownConfig imInitV2SlowdownConfig;
    public IMSdkTraceConfig imSdkTraceConfig;
    public long initConversationLimit;
    public int[] initInboxType;
    public long initOptionsCost;
    public Integer initSubType;
    public boolean initV2GetOpt;
    public long initV2MillisTimeLimit;
    public boolean isAllowReBuildMsgDb;
    public boolean isAsyncAfterIMInit;
    public boolean isAutoPollingWhenNoWs;
    public boolean isMonitorSampleBySDK;
    public boolean isNeedMsgCallbackWhenConvMiss;
    public boolean isNewMemberCalculateInRead;
    public boolean isOpenReadInfoQuery;
    public boolean isProblemLeftTagOpen;
    public boolean isResetLocalData;
    public boolean isSkipSenderZeroInvalidCheck;
    public boolean loadFullMemberInfoIntoConversation;
    public boolean loadHistoryMsgUseSendExecutor;
    public int logMode;
    public boolean logOpen;
    public boolean logPrivacy;
    public boolean markReadFastOnline;
    public boolean markReadOnline;
    public int maxBackgroundCompensateTimes;
    public int maxConversation;
    public long maxCountReBuildMsgDb;
    public int maxStrangerConversationCount;
    public int maxTimesRetryBuildMsgDb;
    public long messageModelReadIndexQueryInterval;
    public MessageSendRetryConfig messageSendRetryConfig;
    public boolean monitorExceptionByBiz;
    public int msgListMemMaxSize;
    public int msgOrderIndexMode;
    public String msgTabEnterMethod;
    public long msgTabEnterTime;
    public int netType;
    public boolean openMultiAppId;
    public OptConfig optConfig;
    public boolean optLoadOlder;
    public boolean optOfflineMsgPullCost;
    public boolean optRecentLinkIntegrity;
    public OptimizeConvListPullConfig optimizeConvListPullConfig;
    public boolean paginationLoad;
    public String passWord;
    public int payloadCompressStartPoint;
    public boolean preRepair;
    public int preloadConversationLimit;
    public int privacySettingOptExpVal;
    public int pullConversationMode;
    public boolean queryOnlyOnceWhenBuildMsgList;
    public RecentLinkConfig recentLinkConfig;
    public boolean recentVersionNeedSuffix;
    public int reconstructDBErrorRetryTimes;
    public int referMsgOptimizerCacheSize;
    public ReportDBInfoConfig reportDBInfoConfig;
    public boolean reportDBMetricByTea;
    public ReportTaskInfoConfig reportTaskInfoConfig;
    public boolean reportUnreadCountByInbox;
    public IMSdkOptionsRetryConfig retryConfig;
    public int retryDelConMode;
    public int retryMsgConMode;
    public RollBackMsgConfig rollBackMsgConfig;
    public boolean sendIgnoreTicket;
    public boolean sendMsgFallbackPush;
    public int sendMsgOptimizerCacheSize;
    public boolean serializeExtOpt;
    public boolean stickTopByLastMsgTime;
    public int strangerConversationLruSize;
    public boolean strangerModelRequestMoreOpt;
    public int[] supportCmdMsgIntegrityInboxTypeList;
    public int[] supportInboxType;
    public int threadNum;
    public boolean traceImTask;
    public InitUnreadConfig unreadConfig;
    public boolean updateTimeWhenStickTop;
    public int useHandlerExecutorProp;
    public boolean useNewUnreadCount;
    public boolean useOldMixChain;
    public int versionCode;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.maxCountReBuildMsgDb);
        parcel.writeInt(this.strangerConversationLruSize);
        parcel.writeInt(this.getMsgReadStatusMinNetRequestInterval);
        parcel.writeInt(this.firstLoadConversationCount);
        parcel.writeInt(this.checkConvPages);
        parcel.writeInt(this.retryMsgConMode);
        parcel.writeParcelable(this.messageSendRetryConfig, i);
        parcel.writeInt(this.sendMsgOptimizerCacheSize);
        parcel.writeDouble(this.defaultApplogRate);
        parcel.writeInt(this.maxTimesRetryBuildMsgDb);
        parcel.writeInt(this.payloadCompressStartPoint);
        parcel.writeInt(this.fixConvMergeNum);
        parcel.writeInt(this.referMsgOptimizerCacheSize);
        parcel.writeByte(this.logOpen ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.logMode);
        parcel.writeByte(this.debuggable ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.traceImTask ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.logPrivacy ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.versionCode);
        parcel.writeString(this.channel);
        parcel.writeByte(this.isAllowReBuildMsgDb ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.allowDBReconstructExp ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.initV2GetOpt ? (byte) 1 : (byte) 0);
        parcel.writeString(this.httpHost);
        parcel.writeInt(this.maxConversation);
        parcel.writeInt(this.netType);
        parcel.writeInt(this.httpContentType);
        parcel.writeParcelable(this.retryConfig, i);
        parcel.writeIntArray(this.supportInboxType);
        parcel.writeIntArray(this.initInboxType);
        parcel.writeInt(this.httpDataMode);
        parcel.writeInt(this.msgOrderIndexMode);
        parcel.writeInt(this.pullConversationMode);
        parcel.writeByte(this.sendMsgFallbackPush ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.autoMergeAttachment ? (byte) 1 : (byte) 0);
        parcel.writeString(this.passWord);
        parcel.writeByte(this.updateTimeWhenStickTop ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.stickTopByLastMsgTime ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.enableMarkRetryInfo ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.preloadConversationLimit);
        parcel.writeParcelable(this.optimizeConvListPullConfig, i);
        parcel.writeInt(this.authType);
        parcel.writeByte(this.paginationLoad ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.monitorExceptionByBiz ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.enableWal ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.recentLinkConfig, i);
        parcel.writeParcelable(this.getUserMsgOptConfig, i);
        parcel.writeByte(this.delConversationJudgeIndex ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.msgListMemMaxSize);
        parcel.writeByte(this.loadHistoryMsgUseSendExecutor ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.reportDBInfoConfig, i);
        parcel.writeByte(this.reportDBMetricByTea ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.retryDelConMode);
        parcel.writeByte(this.queryOnlyOnceWhenBuildMsgList ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.batchGetConversionParticipantsReadIndexFrequency);
        parcel.writeInt(this.creatorChatOptExpVal);
        parcel.writeByte(this.enableStranger ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.optOfflineMsgPullCost ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.useHandlerExecutorProp);
        parcel.writeByte(this.markReadFastOnline ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.markReadOnline ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.adjustConversationCheck ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.optRecentLinkIntegrity ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.preRepair ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.autoRetrySend ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.autoRetryTimeoutMs);
        parcel.writeByte(this.optLoadOlder ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.serializeExtOpt ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.sendIgnoreTicket ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.privacySettingOptExpVal);
        parcel.writeByte(this.enableRequestAsync ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isResetLocalData ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.aggressiveConversationCache ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.enableLiveConsult ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.ConsultConversationLruSize);
        parcel.writeParcelable(this.unreadConfig, i);
        parcel.writeByte(this.strangerModelRequestMoreOpt ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.enableOptMarkRead ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.reconstructDBErrorRetryTimes);
        parcel.writeInt(this.threadNum);
        parcel.writeInt(this.commitLimit);
        parcel.writeInt(this.commitErrorLimit);
        parcel.writeByte(this.enableInitVersionOpt ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.clearTaskCallback ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.initOptionsCost);
        parcel.writeParcelable(this.continueConfirmConfig, i);
        parcel.writeByte(this.enableNotDisplayConversation ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.appStartTime);
        parcel.writeLong(this.msgTabEnterTime);
        parcel.writeString(this.msgTabEnterMethod);
        parcel.writeByte(this.groupMemberOpt ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.enableMergePiegonIMCloudSdk ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.reportUnreadCountByInbox ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.loadFullMemberInfoIntoConversation ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isAutoPollingWhenNoWs ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.openMultiAppId ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.enableTrimSubConversation ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.disableAck ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.disableReportMetrics ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.getConvFromDatabaseBeforeCreate ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.imInitV2SlowdownConfig, i);
        parcel.writeByte(this.isOpenReadInfoQuery ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isNewMemberCalculateInRead ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.ignoreLocalIndexReadStatus ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.messageModelReadIndexQueryInterval);
        parcel.writeByte(this.useNewUnreadCount ? (byte) 1 : (byte) 0);
        parcel.writeMap(this.bizRoleWhenFetchConvReadInfo);
        parcel.writeByte(this.isNeedMsgCallbackWhenConvMiss ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.enableDistributeInboxTypeToGetReadInfo ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isMonitorSampleBySDK ? (byte) 1 : (byte) 0);
        if (this.initSubType == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.initSubType.intValue());
        }
        parcel.writeByte(this.isAsyncAfterIMInit ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isProblemLeftTagOpen ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.useOldMixChain ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.recentVersionNeedSuffix ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.crashWhenCatchExceptionInLocalTest ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.enableTrustedCertAuth ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.enableIncrementLabelConversation ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.disableGetUserMsgByType ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isSkipSenderZeroInvalidCheck ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.handlerThreadOp ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.maxBackgroundCompensateTimes);
        parcel.writeInt(this.maxStrangerConversationCount);
        parcel.writeLong(this.initConversationLimit);
        parcel.writeLong(this.initV2MillisTimeLimit);
        parcel.writeParcelable(this.rollBackMsgConfig, i);
        parcel.writeParcelable(this.reportTaskInfoConfig, i);
        parcel.writeParcelable(this.imSdkTraceConfig, i);
        parcel.writeIntArray(this.supportCmdMsgIntegrityInboxTypeList);
        parcel.writeByte(this.enableNewCmdProcessPipeline ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.optConfig, i);
    }

    public static IMOptions defaultOptions() {
        return new IMOptions();
    }

    public IMOptions() {
        this.maxCountReBuildMsgDb = 500L;
        this.strangerConversationLruSize = 30;
        this.getMsgReadStatusMinNetRequestInterval = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
        this.firstLoadConversationCount = -1;
        this.checkConvPages = 5;
        this.retryMsgConMode = 1;
        this.messageSendRetryConfig = new MessageSendRetryConfig();
        this.sendMsgOptimizerCacheSize = 10;
        this.defaultApplogRate = 1.0d;
        this.maxTimesRetryBuildMsgDb = 3;
        this.payloadCompressStartPoint = 1024;
        this.fixConvMergeNum = 30;
        this.referMsgOptimizerCacheSize = 50;
        this.logOpen = false;
        this.logMode = 0;
        this.debuggable = false;
        this.traceImTask = false;
        this.logPrivacy = false;
        this.isAllowReBuildMsgDb = false;
        this.allowDBReconstructExp = false;
        this.initV2GetOpt = true;
        this.maxConversation = -1;
        this.netType = 0;
        this.httpContentType = 0;
        this.retryConfig = new IMSdkOptionsRetryConfig();
        this.supportInboxType = new int[]{0};
        this.initInboxType = null;
        this.httpDataMode = 0;
        this.msgOrderIndexMode = 0;
        this.pullConversationMode = 1;
        this.sendMsgFallbackPush = false;
        this.autoMergeAttachment = false;
        this.passWord = null;
        this.updateTimeWhenStickTop = false;
        this.stickTopByLastMsgTime = false;
        this.enableMarkRetryInfo = false;
        this.defaultExecutor = null;
        this.preloadConversationLimit = -1;
        this.optimizeConvListPullConfig = new OptimizeConvListPullConfig();
        this.authType = 0;
        this.paginationLoad = true;
        this.monitorExceptionByBiz = true;
        this.enableWal = true;
        this.recentLinkConfig = new RecentLinkConfig();
        this.getUserMsgOptConfig = new GetUserMsgOptConfig();
        this.delConversationJudgeIndex = false;
        this.msgListMemMaxSize = 0;
        this.loadHistoryMsgUseSendExecutor = false;
        this.reportDBInfoConfig = new ReportDBInfoConfig();
        this.reportDBMetricByTea = false;
        this.retryDelConMode = 0;
        this.queryOnlyOnceWhenBuildMsgList = false;
        this.batchGetConversionParticipantsReadIndexFrequency = 2000L;
        this.creatorChatOptExpVal = 0;
        this.enableStranger = true;
        this.optOfflineMsgPullCost = false;
        this.useHandlerExecutorProp = 0;
        this.markReadFastOnline = false;
        this.markReadOnline = false;
        this.adjustConversationCheck = false;
        this.optRecentLinkIntegrity = false;
        this.preRepair = false;
        this.autoRetrySend = false;
        this.autoRetryTimeoutMs = 0L;
        this.optLoadOlder = false;
        this.serializeExtOpt = false;
        this.sendIgnoreTicket = false;
        this.privacySettingOptExpVal = 0;
        this.enableRequestAsync = false;
        this.isResetLocalData = false;
        this.aggressiveConversationCache = false;
        this.enableLiveConsult = false;
        this.ConsultConversationLruSize = 30;
        this.unreadConfig = new InitUnreadConfig();
        this.strangerModelRequestMoreOpt = false;
        this.enableOptMarkRead = false;
        this.reconstructDBErrorRetryTimes = 4;
        this.threadNum = -1;
        this.commitLimit = 50;
        this.commitErrorLimit = 10;
        this.enableInitVersionOpt = true;
        this.clearTaskCallback = true;
        this.initOptionsCost = 0L;
        this.continueConfirmConfig = new ContinueConfirmConfig();
        this.enableNotDisplayConversation = false;
        this.appStartTime = 0L;
        this.msgTabEnterTime = 0L;
        this.msgTabEnterMethod = "";
        this.groupMemberOpt = false;
        this.enableMergePiegonIMCloudSdk = false;
        this.reportUnreadCountByInbox = false;
        this.loadFullMemberInfoIntoConversation = false;
        this.isAutoPollingWhenNoWs = false;
        this.openMultiAppId = false;
        this.enableTrimSubConversation = false;
        this.disableAck = false;
        this.disableReportMetrics = false;
        this.getConvFromDatabaseBeforeCreate = false;
        this.imInitV2SlowdownConfig = new IMInitV2SlowdownConfig();
        this.isOpenReadInfoQuery = false;
        this.isNewMemberCalculateInRead = false;
        this.ignoreLocalIndexReadStatus = false;
        this.messageModelReadIndexQueryInterval = PageSessionHandleDelay.DEFAULT;
        this.useNewUnreadCount = false;
        this.bizRoleWhenFetchConvReadInfo = null;
        this.isNeedMsgCallbackWhenConvMiss = false;
        this.enableDistributeInboxTypeToGetReadInfo = false;
        this.isMonitorSampleBySDK = false;
        this.initSubType = null;
        this.isAsyncAfterIMInit = false;
        this.isProblemLeftTagOpen = false;
        this.useOldMixChain = false;
        this.recentVersionNeedSuffix = true;
        this.crashWhenCatchExceptionInLocalTest = true;
        this.enableTrustedCertAuth = false;
        this.enableIncrementLabelConversation = false;
        this.disableGetUserMsgByType = false;
        this.isSkipSenderZeroInvalidCheck = false;
        this.handlerThreadOp = false;
        this.maxBackgroundCompensateTimes = 3;
        this.maxStrangerConversationCount = 1000;
        this.initConversationLimit = 200L;
        this.initV2MillisTimeLimit = 30000L;
        this.rollBackMsgConfig = new RollBackMsgConfig();
        this.reportTaskInfoConfig = new ReportTaskInfoConfig();
        this.imSdkTraceConfig = IMSdkTraceConfig.DEFAULT;
        this.supportCmdMsgIntegrityInboxTypeList = new int[]{1};
        this.enableNewCmdProcessPipeline = false;
        this.optConfig = C20463414vV.LIZ;
    }

    public IMOptions(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        boolean z20;
        boolean z21;
        boolean z22;
        boolean z23;
        boolean z24;
        boolean z25;
        boolean z26;
        boolean z27;
        boolean z28;
        boolean z29;
        boolean z30;
        boolean z31;
        boolean z32;
        boolean z33;
        boolean z34;
        boolean z35;
        boolean z36;
        boolean z37;
        boolean z38;
        boolean z39;
        boolean z40;
        boolean z41;
        boolean z42;
        boolean z43;
        boolean z44;
        boolean z45;
        boolean z46;
        boolean z47;
        boolean z48;
        boolean z49;
        boolean z50;
        boolean z51;
        boolean z52;
        boolean z53;
        boolean z54;
        boolean z55;
        boolean z56;
        boolean z57;
        boolean z58;
        boolean z59;
        boolean z60;
        boolean z61;
        boolean z62;
        boolean z63;
        boolean z64;
        boolean z65;
        boolean z66;
        this.maxCountReBuildMsgDb = 500L;
        this.strangerConversationLruSize = 30;
        this.getMsgReadStatusMinNetRequestInterval = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
        this.firstLoadConversationCount = -1;
        this.checkConvPages = 5;
        this.retryMsgConMode = 1;
        this.messageSendRetryConfig = new MessageSendRetryConfig();
        this.sendMsgOptimizerCacheSize = 10;
        this.defaultApplogRate = 1.0d;
        this.maxTimesRetryBuildMsgDb = 3;
        this.payloadCompressStartPoint = 1024;
        this.fixConvMergeNum = 30;
        this.referMsgOptimizerCacheSize = 50;
        this.logOpen = false;
        this.logMode = 0;
        this.debuggable = false;
        this.traceImTask = false;
        this.logPrivacy = false;
        this.isAllowReBuildMsgDb = false;
        this.allowDBReconstructExp = false;
        this.initV2GetOpt = true;
        this.maxConversation = -1;
        this.netType = 0;
        this.httpContentType = 0;
        this.retryConfig = new IMSdkOptionsRetryConfig();
        this.supportInboxType = new int[]{0};
        this.initInboxType = null;
        this.httpDataMode = 0;
        this.msgOrderIndexMode = 0;
        this.pullConversationMode = 1;
        this.sendMsgFallbackPush = false;
        this.autoMergeAttachment = false;
        this.passWord = null;
        this.updateTimeWhenStickTop = false;
        this.stickTopByLastMsgTime = false;
        this.enableMarkRetryInfo = false;
        this.defaultExecutor = null;
        this.preloadConversationLimit = -1;
        this.optimizeConvListPullConfig = new OptimizeConvListPullConfig();
        this.authType = 0;
        this.paginationLoad = true;
        this.monitorExceptionByBiz = true;
        this.enableWal = true;
        this.recentLinkConfig = new RecentLinkConfig();
        this.getUserMsgOptConfig = new GetUserMsgOptConfig();
        this.delConversationJudgeIndex = false;
        this.msgListMemMaxSize = 0;
        this.loadHistoryMsgUseSendExecutor = false;
        this.reportDBInfoConfig = new ReportDBInfoConfig();
        this.reportDBMetricByTea = false;
        this.retryDelConMode = 0;
        this.queryOnlyOnceWhenBuildMsgList = false;
        this.batchGetConversionParticipantsReadIndexFrequency = 2000L;
        this.creatorChatOptExpVal = 0;
        this.enableStranger = true;
        this.optOfflineMsgPullCost = false;
        this.useHandlerExecutorProp = 0;
        this.markReadFastOnline = false;
        this.markReadOnline = false;
        this.adjustConversationCheck = false;
        this.optRecentLinkIntegrity = false;
        this.preRepair = false;
        this.autoRetrySend = false;
        this.autoRetryTimeoutMs = 0L;
        this.optLoadOlder = false;
        this.serializeExtOpt = false;
        this.sendIgnoreTicket = false;
        this.privacySettingOptExpVal = 0;
        this.enableRequestAsync = false;
        this.isResetLocalData = false;
        this.aggressiveConversationCache = false;
        this.enableLiveConsult = false;
        this.ConsultConversationLruSize = 30;
        this.unreadConfig = new InitUnreadConfig();
        this.strangerModelRequestMoreOpt = false;
        this.enableOptMarkRead = false;
        this.reconstructDBErrorRetryTimes = 4;
        this.threadNum = -1;
        this.commitLimit = 50;
        this.commitErrorLimit = 10;
        this.enableInitVersionOpt = true;
        this.clearTaskCallback = true;
        this.initOptionsCost = 0L;
        this.continueConfirmConfig = new ContinueConfirmConfig();
        this.enableNotDisplayConversation = false;
        this.appStartTime = 0L;
        this.msgTabEnterTime = 0L;
        this.msgTabEnterMethod = "";
        this.groupMemberOpt = false;
        this.enableMergePiegonIMCloudSdk = false;
        this.reportUnreadCountByInbox = false;
        this.loadFullMemberInfoIntoConversation = false;
        this.isAutoPollingWhenNoWs = false;
        this.openMultiAppId = false;
        this.enableTrimSubConversation = false;
        this.disableAck = false;
        this.disableReportMetrics = false;
        this.getConvFromDatabaseBeforeCreate = false;
        this.imInitV2SlowdownConfig = new IMInitV2SlowdownConfig();
        this.isOpenReadInfoQuery = false;
        this.isNewMemberCalculateInRead = false;
        this.ignoreLocalIndexReadStatus = false;
        this.messageModelReadIndexQueryInterval = PageSessionHandleDelay.DEFAULT;
        this.useNewUnreadCount = false;
        this.bizRoleWhenFetchConvReadInfo = null;
        this.isNeedMsgCallbackWhenConvMiss = false;
        this.enableDistributeInboxTypeToGetReadInfo = false;
        this.isMonitorSampleBySDK = false;
        this.initSubType = null;
        this.isAsyncAfterIMInit = false;
        this.isProblemLeftTagOpen = false;
        this.useOldMixChain = false;
        this.recentVersionNeedSuffix = true;
        this.crashWhenCatchExceptionInLocalTest = true;
        this.enableTrustedCertAuth = false;
        this.enableIncrementLabelConversation = false;
        this.disableGetUserMsgByType = false;
        this.isSkipSenderZeroInvalidCheck = false;
        this.handlerThreadOp = false;
        this.maxBackgroundCompensateTimes = 3;
        this.maxStrangerConversationCount = 1000;
        this.initConversationLimit = 200L;
        this.initV2MillisTimeLimit = 30000L;
        this.rollBackMsgConfig = new RollBackMsgConfig();
        this.reportTaskInfoConfig = new ReportTaskInfoConfig();
        this.imSdkTraceConfig = IMSdkTraceConfig.DEFAULT;
        this.supportCmdMsgIntegrityInboxTypeList = new int[]{1};
        this.enableNewCmdProcessPipeline = false;
        this.optConfig = C20463414vV.LIZ;
        this.maxCountReBuildMsgDb = parcel.readLong();
        this.strangerConversationLruSize = parcel.readInt();
        this.getMsgReadStatusMinNetRequestInterval = parcel.readInt();
        this.firstLoadConversationCount = parcel.readInt();
        this.checkConvPages = parcel.readInt();
        this.retryMsgConMode = parcel.readInt();
        this.messageSendRetryConfig = (MessageSendRetryConfig) parcel.readParcelable(MessageSendRetryConfig.class.getClassLoader());
        this.sendMsgOptimizerCacheSize = parcel.readInt();
        this.defaultApplogRate = parcel.readDouble();
        this.maxTimesRetryBuildMsgDb = parcel.readInt();
        this.payloadCompressStartPoint = parcel.readInt();
        this.fixConvMergeNum = parcel.readInt();
        this.referMsgOptimizerCacheSize = parcel.readInt();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.logOpen = z;
        this.logMode = parcel.readInt();
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.debuggable = z2;
        if (parcel.readByte() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.traceImTask = z3;
        if (parcel.readByte() != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.logPrivacy = z4;
        this.versionCode = parcel.readInt();
        this.channel = parcel.readString();
        if (parcel.readByte() != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.isAllowReBuildMsgDb = z5;
        if (parcel.readByte() != 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.allowDBReconstructExp = z6;
        if (parcel.readByte() != 0) {
            z7 = true;
        } else {
            z7 = false;
        }
        this.initV2GetOpt = z7;
        this.httpHost = parcel.readString();
        this.maxConversation = parcel.readInt();
        this.netType = parcel.readInt();
        this.httpContentType = parcel.readInt();
        this.retryConfig = (IMSdkOptionsRetryConfig) parcel.readParcelable(IMSdkOptionsRetryConfig.class.getClassLoader());
        this.supportInboxType = parcel.createIntArray();
        this.initInboxType = parcel.createIntArray();
        this.httpDataMode = parcel.readInt();
        this.msgOrderIndexMode = parcel.readInt();
        this.pullConversationMode = parcel.readInt();
        if (parcel.readByte() != 0) {
            z8 = true;
        } else {
            z8 = false;
        }
        this.sendMsgFallbackPush = z8;
        if (parcel.readByte() != 0) {
            z9 = true;
        } else {
            z9 = false;
        }
        this.autoMergeAttachment = z9;
        this.passWord = parcel.readString();
        if (parcel.readByte() != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.updateTimeWhenStickTop = z10;
        if (parcel.readByte() != 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.stickTopByLastMsgTime = z11;
        if (parcel.readByte() != 0) {
            z12 = true;
        } else {
            z12 = false;
        }
        this.enableMarkRetryInfo = z12;
        this.preloadConversationLimit = parcel.readInt();
        this.optimizeConvListPullConfig = (OptimizeConvListPullConfig) parcel.readParcelable(OptimizeConvListPullConfig.class.getClassLoader());
        this.authType = parcel.readInt();
        if (parcel.readByte() != 0) {
            z13 = true;
        } else {
            z13 = false;
        }
        this.paginationLoad = z13;
        if (parcel.readByte() != 0) {
            z14 = true;
        } else {
            z14 = false;
        }
        this.monitorExceptionByBiz = z14;
        if (parcel.readByte() != 0) {
            z15 = true;
        } else {
            z15 = false;
        }
        this.enableWal = z15;
        this.recentLinkConfig = (RecentLinkConfig) parcel.readParcelable(RecentLinkConfig.class.getClassLoader());
        this.getUserMsgOptConfig = (GetUserMsgOptConfig) parcel.readParcelable(GetUserMsgOptConfig.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z16 = true;
        } else {
            z16 = false;
        }
        this.delConversationJudgeIndex = z16;
        this.msgListMemMaxSize = parcel.readInt();
        if (parcel.readByte() != 0) {
            z17 = true;
        } else {
            z17 = false;
        }
        this.loadHistoryMsgUseSendExecutor = z17;
        this.reportDBInfoConfig = (ReportDBInfoConfig) parcel.readParcelable(ReportDBInfoConfig.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z18 = true;
        } else {
            z18 = false;
        }
        this.reportDBMetricByTea = z18;
        this.retryDelConMode = parcel.readInt();
        if (parcel.readByte() != 0) {
            z19 = true;
        } else {
            z19 = false;
        }
        this.queryOnlyOnceWhenBuildMsgList = z19;
        this.batchGetConversionParticipantsReadIndexFrequency = parcel.readLong();
        this.creatorChatOptExpVal = parcel.readInt();
        if (parcel.readByte() != 0) {
            z20 = true;
        } else {
            z20 = false;
        }
        this.enableStranger = z20;
        if (parcel.readByte() != 0) {
            z21 = true;
        } else {
            z21 = false;
        }
        this.optOfflineMsgPullCost = z21;
        this.useHandlerExecutorProp = parcel.readInt();
        if (parcel.readByte() != 0) {
            z22 = true;
        } else {
            z22 = false;
        }
        this.markReadFastOnline = z22;
        if (parcel.readByte() != 0) {
            z23 = true;
        } else {
            z23 = false;
        }
        this.markReadOnline = z23;
        if (parcel.readByte() != 0) {
            z24 = true;
        } else {
            z24 = false;
        }
        this.adjustConversationCheck = z24;
        if (parcel.readByte() != 0) {
            z25 = true;
        } else {
            z25 = false;
        }
        this.optRecentLinkIntegrity = z25;
        if (parcel.readByte() != 0) {
            z26 = true;
        } else {
            z26 = false;
        }
        this.preRepair = z26;
        if (parcel.readByte() != 0) {
            z27 = true;
        } else {
            z27 = false;
        }
        this.autoRetrySend = z27;
        this.autoRetryTimeoutMs = parcel.readLong();
        if (parcel.readByte() != 0) {
            z28 = true;
        } else {
            z28 = false;
        }
        this.optLoadOlder = z28;
        if (parcel.readByte() != 0) {
            z29 = true;
        } else {
            z29 = false;
        }
        this.serializeExtOpt = z29;
        if (parcel.readByte() != 0) {
            z30 = true;
        } else {
            z30 = false;
        }
        this.sendIgnoreTicket = z30;
        this.privacySettingOptExpVal = parcel.readInt();
        if (parcel.readByte() != 0) {
            z31 = true;
        } else {
            z31 = false;
        }
        this.enableRequestAsync = z31;
        if (parcel.readByte() != 0) {
            z32 = true;
        } else {
            z32 = false;
        }
        this.isResetLocalData = z32;
        if (parcel.readByte() != 0) {
            z33 = true;
        } else {
            z33 = false;
        }
        this.aggressiveConversationCache = z33;
        if (parcel.readByte() != 0) {
            z34 = true;
        } else {
            z34 = false;
        }
        this.enableLiveConsult = z34;
        this.ConsultConversationLruSize = parcel.readInt();
        this.unreadConfig = (InitUnreadConfig) parcel.readParcelable(InitUnreadConfig.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z35 = true;
        } else {
            z35 = false;
        }
        this.strangerModelRequestMoreOpt = z35;
        if (parcel.readByte() != 0) {
            z36 = true;
        } else {
            z36 = false;
        }
        this.enableOptMarkRead = z36;
        this.reconstructDBErrorRetryTimes = parcel.readInt();
        this.threadNum = parcel.readInt();
        this.commitLimit = parcel.readInt();
        this.commitErrorLimit = parcel.readInt();
        if (parcel.readByte() != 0) {
            z37 = true;
        } else {
            z37 = false;
        }
        this.enableInitVersionOpt = z37;
        if (parcel.readByte() != 0) {
            z38 = true;
        } else {
            z38 = false;
        }
        this.clearTaskCallback = z38;
        this.initOptionsCost = parcel.readLong();
        this.continueConfirmConfig = (ContinueConfirmConfig) parcel.readParcelable(ContinueConfirmConfig.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z39 = true;
        } else {
            z39 = false;
        }
        this.enableNotDisplayConversation = z39;
        this.appStartTime = parcel.readLong();
        this.msgTabEnterTime = parcel.readLong();
        this.msgTabEnterMethod = parcel.readString();
        if (parcel.readByte() != 0) {
            z40 = true;
        } else {
            z40 = false;
        }
        this.groupMemberOpt = z40;
        if (parcel.readByte() != 0) {
            z41 = true;
        } else {
            z41 = false;
        }
        this.enableMergePiegonIMCloudSdk = z41;
        if (parcel.readByte() != 0) {
            z42 = true;
        } else {
            z42 = false;
        }
        this.reportUnreadCountByInbox = z42;
        if (parcel.readByte() != 0) {
            z43 = true;
        } else {
            z43 = false;
        }
        this.loadFullMemberInfoIntoConversation = z43;
        if (parcel.readByte() != 0) {
            z44 = true;
        } else {
            z44 = false;
        }
        this.isAutoPollingWhenNoWs = z44;
        if (parcel.readByte() != 0) {
            z45 = true;
        } else {
            z45 = false;
        }
        this.openMultiAppId = z45;
        if (parcel.readByte() != 0) {
            z46 = true;
        } else {
            z46 = false;
        }
        this.enableTrimSubConversation = z46;
        if (parcel.readByte() != 0) {
            z47 = true;
        } else {
            z47 = false;
        }
        this.disableAck = z47;
        if (parcel.readByte() != 0) {
            z48 = true;
        } else {
            z48 = false;
        }
        this.disableReportMetrics = z48;
        if (parcel.readByte() != 0) {
            z49 = true;
        } else {
            z49 = false;
        }
        this.getConvFromDatabaseBeforeCreate = z49;
        this.imInitV2SlowdownConfig = (IMInitV2SlowdownConfig) parcel.readParcelable(IMInitV2SlowdownConfig.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z50 = true;
        } else {
            z50 = false;
        }
        this.isOpenReadInfoQuery = z50;
        if (parcel.readByte() != 0) {
            z51 = true;
        } else {
            z51 = false;
        }
        this.isNewMemberCalculateInRead = z51;
        if (parcel.readByte() != 0) {
            z52 = true;
        } else {
            z52 = false;
        }
        this.ignoreLocalIndexReadStatus = z52;
        this.messageModelReadIndexQueryInterval = parcel.readLong();
        if (parcel.readByte() != 0) {
            z53 = true;
        } else {
            z53 = false;
        }
        this.useNewUnreadCount = z53;
        this.bizRoleWhenFetchConvReadInfo = parcel.readHashMap(IMOptions.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z54 = true;
        } else {
            z54 = false;
        }
        this.isNeedMsgCallbackWhenConvMiss = z54;
        if (parcel.readByte() != 0) {
            z55 = true;
        } else {
            z55 = false;
        }
        this.enableDistributeInboxTypeToGetReadInfo = z55;
        if (parcel.readByte() != 0) {
            z56 = true;
        } else {
            z56 = false;
        }
        this.isMonitorSampleBySDK = z56;
        if (parcel.readByte() == 0) {
            this.initSubType = null;
        } else {
            this.initSubType = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() != 0) {
            z57 = true;
        } else {
            z57 = false;
        }
        this.isAsyncAfterIMInit = z57;
        if (parcel.readByte() != 0) {
            z58 = true;
        } else {
            z58 = false;
        }
        this.isProblemLeftTagOpen = z58;
        if (parcel.readByte() != 0) {
            z59 = true;
        } else {
            z59 = false;
        }
        this.useOldMixChain = z59;
        if (parcel.readByte() != 0) {
            z60 = true;
        } else {
            z60 = false;
        }
        this.recentVersionNeedSuffix = z60;
        if (parcel.readByte() != 0) {
            z61 = true;
        } else {
            z61 = false;
        }
        this.crashWhenCatchExceptionInLocalTest = z61;
        if (parcel.readByte() != 0) {
            z62 = true;
        } else {
            z62 = false;
        }
        this.enableTrustedCertAuth = z62;
        if (parcel.readByte() != 0) {
            z63 = true;
        } else {
            z63 = false;
        }
        this.enableIncrementLabelConversation = z63;
        if (parcel.readByte() != 0) {
            z64 = true;
        } else {
            z64 = false;
        }
        this.disableGetUserMsgByType = z64;
        if (parcel.readByte() != 0) {
            z65 = true;
        } else {
            z65 = false;
        }
        this.isSkipSenderZeroInvalidCheck = z65;
        if (parcel.readByte() != 0) {
            z66 = true;
        } else {
            z66 = false;
        }
        this.handlerThreadOp = z66;
        this.maxBackgroundCompensateTimes = parcel.readInt();
        this.maxStrangerConversationCount = parcel.readInt();
        this.initConversationLimit = parcel.readLong();
        this.initV2MillisTimeLimit = parcel.readLong();
        this.rollBackMsgConfig = (RollBackMsgConfig) parcel.readParcelable(RollBackMsgConfig.class.getClassLoader());
        this.reportTaskInfoConfig = (ReportTaskInfoConfig) parcel.readParcelable(ReportTaskInfoConfig.class.getClassLoader());
        this.imSdkTraceConfig = (IMSdkTraceConfig) parcel.readParcelable(IMSdkTraceConfig.class.getClassLoader());
        this.supportCmdMsgIntegrityInboxTypeList = parcel.createIntArray();
        this.enableNewCmdProcessPipeline = parcel.readByte() != 0;
        this.optConfig = (OptConfig) parcel.readParcelable(OptConfig.class.getClassLoader());
    }
}
