package com.bytedance.im.core.client;

import X.InterfaceC20386414j5;
import X.InterfaceC20399514lC;
import X.InterfaceC20412414nH;
import X.InterfaceC20413014nN;
import X.InterfaceC20413314nQ;
import X.InterfaceC20414714ne;
import X.InterfaceC20422614ov;
import X.InterfaceC20423914p8;
import X.InterfaceC20431714qO;
import X.InterfaceC788040Uox;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.LruCache;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.ab_settings.ABSettingsManager;
import com.bytedance.im.core.abtest.AllExprCollection;
import com.bytedance.im.core.client.GetUserMsgParams;
import com.bytedance.im.core.client.IMClient;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.client.callback.IInitListener;
import com.bytedance.im.core.customer_box.manager.BoxTempVersionManager;
import com.bytedance.im.core.dependency.IClientBridge;
import com.bytedance.im.core.dependency.IExtendMsgHandler;
import com.bytedance.im.core.dependency.ISP;
import com.bytedance.im.core.exp.ImSdkCloseDBAndCleanOpenHelperExp;
import com.bytedance.im.core.exp.ImSdkConversationExtOpAB;
import com.bytedance.im.core.exp.ImSdkDbTaskManagerAB;
import com.bytedance.im.core.fold.FoldGroupBoxManager;
import com.bytedance.im.core.internal.db.kv.KVDBMigration;
import com.bytedance.im.core.internal.db.splitdb.repair.DBRepairModelDelegate;
import com.bytedance.im.core.internal.db.splitdb.repair.SplitDBRepairModel;
import com.bytedance.im.core.internal.link.handler.conversation.BatchGetMultiConversationParticipantsReadIndexHelper;
import com.bytedance.im.core.internal.manager.ConCoreInfoUpdateCreatorManager;
import com.bytedance.im.core.internal.manager.MsgMultiTableOptManager;
import com.bytedance.im.core.internal.queue.CoderException;
import com.bytedance.im.core.internal.queue.IMRequestQueueManager;
import com.bytedance.im.core.internal.queue.SSEncodeAndDecode;
import com.bytedance.im.core.internal.task.db.DbExecutorMonitor;
import com.bytedance.im.core.internal.utils.LinkModeManager;
import com.bytedance.im.core.internal.utils.ObserverUtils;
import com.bytedance.im.core.internal.utils.SPUtils;
import com.bytedance.im.core.internal.utils.SendMsgCache;
import com.bytedance.im.core.label.ConversationLabelCalculator2;
import com.bytedance.im.core.label.ConversationLabelCalculatorDefaultImpl2;
import com.bytedance.im.core.label.LabelManager;
import com.bytedance.im.core.live.LiveConsultBoxManager;
import com.bytedance.im.core.live.LiveUserBoxManager;
import com.bytedance.im.core.metric.IMEventMonitorBuilder;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.metric.TeaEventMonitorBuilder;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseForIMClient;
import com.bytedance.im.core.model.ConvReadInfoHelper;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMessageFilter;
import com.bytedance.im.core.model.IMessageObserver;
import com.bytedance.im.core.model.IP2PMessageObserver;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ReceiveMsgTraceConstants;
import com.bytedance.im.core.model.RecentLinkRangeManager;
import com.bytedance.im.core.model.SilentCommandMessage;
import com.bytedance.im.core.model.StrangerModel;
import com.bytedance.im.core.model.TempVersionRangeManager;
import com.bytedance.im.core.model.TraceStruct;
import com.bytedance.im.core.model.csbbox.BusinessBoxType;
import com.bytedance.im.core.module.DefaultBusinessDepend;
import com.bytedance.im.core.module.http.HttpCallback;
import com.bytedance.im.core.module.http.HttpRequest;
import com.bytedance.im.core.notdisplay.NotDisplayConversationManager;
import com.bytedance.im.core.proto.Response;
import com.bytedance.im.core.repair.RepairManager;
import com.bytedance.im.core.report.IMPerfMonitor;
import com.bytedance.im.core.utils.IHandle;
import com.bytedance.im.core.utils.IHostUtils;
import com.bytedance.im.core.utils.IIMModuleTag;
import com.bytedance.im.core.utils.IImHandler;
import com.bytedance.im.core.utils.ImsdkModuleTag;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tencent.wcdb.base.WCDBException;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class IMClient extends MultiInstanceBaseForIMClient {
    public volatile long appStartTime;
    public InterfaceC20399514lC businessDepend;
    public volatile boolean isFirstShutDown;
    public List<IInitListener> listeners;
    public volatile long loginTime;
    public Context mAppContext;
    public volatile IClientBridge mBridge;
    public Comparator<Conversation> mConversationComparator;
    public volatile ConversationLabelCalculator2 mConversationLabelCalculator2;
    public InterfaceC20386414j5 mDbReconstructObserver;
    public volatile IMessageFilter mHintMessageFilter;
    public String mInitContextName;
    public InitObserver mInitObserver;
    public long mInitTime;
    public AtomicBoolean mIsFirstLogin;
    public volatile boolean mIsInited;
    public volatile boolean mIsLogin;
    public volatile boolean mIsPagination;
    public volatile boolean mIsRecoverChecked;
    public LogEliminator mLogEliminator;
    public IMOptions mOptions;
    public IRequestTimestampListener mRequestTimestampListener;
    public volatile SortOrderCalculator mSortOrderCalculator;
    public InterfaceC20422614ov reporter;
    public volatile IUnReadGroupOwnerMsgConFilter unReadGroupOwnerMsgFilter;

    public static /* synthetic */ boolean lambda$getHintMessageFilter$2(Message message) {
        return true;
    }

    public static /* synthetic */ boolean lambda$new$0(Message message) {
        return true;
    }

    public static /* synthetic */ boolean lambda$setHintMessageFilter$1(Message message) {
        return true;
    }

    public static class EmptyBridge implements IClientBridge {
        public static /* synthetic */ void lambda$getRejectedExecutionHandler$0(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
        }

        @Override // com.bytedance.im.core.dependency.IClientBridge
        public void addGroupSilentNotice(String str, SilentCommandMessage silentCommandMessage) {
        }

        @Override // com.bytedance.im.core.dependency.IClientBridge
        public Object attachMessageContent(Message message, boolean z) {
            return null;
        }

        @Override // com.bytedance.im.core.dependency.IClientBridge
        public boolean canSeeTopMsg(String str) {
            return false;
        }

        @Override // com.bytedance.im.core.dependency.IClientBridge
        public int canShowConversation(Conversation conversation) {
            return 1;
        }

        @Override // com.bytedance.im.core.dependency.IClientBridge
        public /* bridge */ /* synthetic */ boolean canShowEmptyConversation(Conversation conversation) {
            return IClientBridge.CC.$default$canShowEmptyConversation(this, conversation);
        }

        @Override // com.bytedance.im.core.dependency.IClientBridge
        public boolean canUpdateMsgTableFlag() {
            return false;
        }

        @Override // com.bytedance.im.core.dependency.IClientBridge
        public void connectWs() {
        }

        @Override // com.bytedance.im.core.dependency.IClientBridge
        public boolean contentOpt() {
            return false;
        }

        @Override // com.bytedance.im.core.dependency.IClientBridge
        public void disconnectWs() {
        }

        @Override // com.bytedance.im.core.dependency.IClientBridge
        public void doDBProxy() {
        }

        @Override // com.bytedance.im.core.dependency.IClientBridge
        public /* bridge */ /* synthetic */ boolean dropWSRequest(String str) {
            return IClientBridge.CC.$default$dropWSRequest(this, str);
        }

        @Override // com.bytedance.im.core.dependency.IClientBridge
        public /* bridge */ /* synthetic */ boolean enableNewUserSplitDbAB() {
            return IClientBridge.CC.$default$enableNewUserSplitDbAB(this);
        }

        @Override // com.bytedance.im.core.dependency.IClientBridge
        public /* bridge */ /* synthetic */ boolean enableStranger() {
            return IClientBridge.CC.$default$enableStranger(this);
        }

        @Override // com.bytedance.im.core.dependency.IClientBridge
        public boolean enableTop(Message message) {
            return false;
        }

        @Override // com.bytedance.im.core.dependency.IClientBridge
        public boolean forbidReportUnreadCount() {
            return true;
        }

        @Override // com.bytedance.im.core.dependency.IClientBridge
        public final /* synthetic */ String getAccess() {
            return IClientBridge.CC.$default$getAccess(this);
        }

        @Override // com.bytedance.im.core.dependency.IClientBridge
        public /* bridge */ /* synthetic */ byte[] getAiChatContext(Conversation conversation, Message message) {
            return IClientBridge.CC.$default$getAiChatContext(this, conversation, message);
        }

        @Override // com.bytedance.im.core.dependency.IClientBridge
        public int getAppId() {
            return -1;
        }

        @Override // com.bytedance.im.core.dependency.IClientBridge
        public int getAppVersion() {
            return -1;
        }

        @Override // com.bytedance.im.core.dependency.IClientBridge
        public long getAvgDeltaTimeFromServer() {
            return 0L;
        }

        @Override // com.bytedance.im.core.dependency.IClientBridge
        public final /* synthetic */ String getBizInfo() {
            return IClientBridge.CC.$default$getBizInfo(this);
        }

        @Override // com.bytedance.im.core.dependency.IClientBridge
        public final /* synthetic */ String getBizName() {
            return IClientBridge.CC.$default$getBizName(this);
        }

        @Override // com.bytedance.im.core.dependency.IClientBridge
        public InterfaceC20413314nQ getCSBBoxBridge() {
            return null;
        }

        @Override // com.bytedance.im.core.dependency.IClientBridge
        public long getDeltaTimeFromServer() {
            return 0L;
        }

        @Override // com.bytedance.im.core.dependency.IClientBridge
        public String getDeviceId() {
            return "";
        }

        @Override // com.bytedance.im.core.dependency.IClientBridge
        public long getExpiredTime() {
            return -1L;
        }

        @Override // com.bytedance.im.core.dependency.IClientBridge
        public IExtendMsgHandler getExtendMsgHandler() {
            return null;
        }

        @Override // com.bytedance.im.core.dependency.IClientBridge
        public int getImAppId() {
            return 0;
        }

        @Override // com.bytedance.im.core.dependency.IClientBridge
        public final /* synthetic */ String getPrefix() {
            return IClientBridge.CC.$default$getPrefix(this);
        }

        @Override // com.bytedance.im.core.dependency.IClientBridge
        public Map<String, String> getRequestCommonHeader() {
            return null;
        }

        @Override // com.bytedance.im.core.dependency.IClientBridge
        public InterfaceC20431714qO getSearchBridge() {
            return null;
        }

        @Override // com.bytedance.im.core.dependency.IClientBridge
        public String getSecUid() {
            return "";
        }

        @Override // com.bytedance.im.core.dependency.IClientBridge
        public String getToken() {
            return "";
        }

        @Override // com.bytedance.im.core.dependency.IClientBridge
        public final /* synthetic */ TrustedCertAuth getTrustedCertAuth() {
            return IClientBridge.CC.$default$getTrustedCertAuth(this);
        }

        @Override // com.bytedance.im.core.dependency.IClientBridge
        public long getUid() {
            return -1L;
        }

        @Override // com.bytedance.im.core.dependency.IClientBridge
        public RequestZTInfo getZTInfo(String str, String str2) {
            return null;
        }

        @Override // com.bytedance.im.core.dependency.IClientBridge
        public void handleFeedShareEndCmd(long j, long j2) {
        }

        @Override // com.bytedance.im.core.dependency.IClientBridge
        public void handleVoipCmd(long j, long j2, long j3, long j4, int i, boolean z, long j5, JsonElement jsonElement, JsonElement jsonElement2, JsonElement jsonElement3) {
        }

        @Override // com.bytedance.im.core.dependency.IClientBridge
        public boolean imReduction() {
            return false;
        }

        @Override // com.bytedance.im.core.dependency.IClientBridge
        public final /* synthetic */ void interceptBuildLocalConversation(Conversation conversation) {
            IClientBridge.CC.$default$interceptBuildLocalConversation(this, conversation);
        }

        @Override // com.bytedance.im.core.dependency.IClientBridge
        public boolean interceptNoWsPullLink() {
            return false;
        }

        @Override // com.bytedance.im.core.dependency.IClientBridge
        public /* bridge */ /* synthetic */ boolean isAppBackground() {
            return IClientBridge.CC.$default$isAppBackground(this);
        }

        @Override // com.bytedance.im.core.dependency.IClientBridge
        public boolean isContentClassMatch(Message message, Object obj) {
            return true;
        }

        @Override // com.bytedance.im.core.dependency.IClientBridge
        public boolean isEnableMessageNotFloatAndNotHint() {
            return false;
        }

        @Override // com.bytedance.im.core.dependency.IClientBridge
        public boolean isLocalTest() {
            return false;
        }

        @Override // com.bytedance.im.core.dependency.IClientBridge
        public boolean isMainProcess() {
            return true;
        }

        @Override // com.bytedance.im.core.dependency.IClientBridge
        public boolean isNetAvailable() {
            return false;
        }

        @Override // com.bytedance.im.core.dependency.IClientBridge
        public boolean isNewUser() {
            return false;
        }

        public boolean isSortOrderOptExpGroup() {
            return false;
        }

        @Override // com.bytedance.im.core.dependency.IClientBridge
        public boolean isWsConnected() {
            return false;
        }

        @Override // com.bytedance.im.core.dependency.IClientBridge
        public ISP kevaSP(String str) {
            return null;
        }

        @Override // com.bytedance.im.core.dependency.IClientBridge
        public final /* synthetic */ void logD(String str) {
            IClientBridge.CC.$default$logD(this, str);
        }

        @Override // com.bytedance.im.core.dependency.IClientBridge
        public void logRequest(int i) {
        }

        @Override // com.bytedance.im.core.dependency.IClientBridge
        public /* bridge */ /* synthetic */ boolean matchNewUserSingleAB() {
            return IClientBridge.CC.$default$matchNewUserSingleAB(this);
        }

        @Override // com.bytedance.im.core.dependency.IClientBridge
        public /* bridge */ /* synthetic */ boolean matchNewUserSplitAB() {
            return IClientBridge.CC.$default$matchNewUserSplitAB(this);
        }

        @Override // com.bytedance.im.core.dependency.IClientBridge
        public /* bridge */ /* synthetic */ boolean needUpdateConvTime(Message message) {
            return IClientBridge.CC.$default$needUpdateConvTime(this, message);
        }

        @Override // com.bytedance.im.core.dependency.IClientBridge
        public final /* synthetic */ void onAuthError(int i) {
            IClientBridge.CC.$default$onAuthError(this, i);
        }

        @Override // com.bytedance.im.core.dependency.IClientBridge
        public /* bridge */ /* synthetic */ boolean onDiskFullDbCorruption(boolean z, String str, WCDBException wCDBException, Function1 function1) {
            return IClientBridge.CC.$default$onDiskFullDbCorruption(this, z, str, wCDBException, function1);
        }

        @Override // com.bytedance.im.core.dependency.IClientBridge
        public /* bridge */ /* synthetic */ void onGlobalMsgPulled(boolean z, boolean z2) {
            IClientBridge.CC.$default$onGlobalMsgPulled(this, z, z2);
        }

        @Override // com.bytedance.im.core.dependency.IClientBridge
        public void onGlobalPulling(int i, int i2) {
        }

        @Override // com.bytedance.im.core.dependency.IClientBridge
        public void onIMClientLogin() {
        }

        @Override // com.bytedance.im.core.dependency.IClientBridge
        public void onIMInitPageResult(int i, long j, long j2) {
        }

        @Override // com.bytedance.im.core.dependency.IClientBridge
        public void onIMInitResult(int i, int i2) {
        }

        @Override // com.bytedance.im.core.dependency.IClientBridge
        public final /* synthetic */ void onInitMsgMetrics(String str, JSONObject jSONObject) {
            IClientBridge.CC.$default$onInitMsgMetrics(this, str, jSONObject);
        }

        @Override // com.bytedance.im.core.dependency.IClientBridge
        public void onLocalPush(List<Message> list) {
        }

        @Override // com.bytedance.im.core.dependency.IClientBridge
        public void onPullMsg(int i, int i2) {
        }

        @Override // com.bytedance.im.core.dependency.IClientBridge
        public void onPullRecentMsg(int i, String str, int i2) {
        }

        @Override // com.bytedance.im.core.dependency.IClientBridge
        public /* bridge */ /* synthetic */ void onRecentLinkEnd(int i, String str, int i2, int i3, boolean z) {
            IClientBridge.CC.$default$onRecentLinkEnd(this, i, str, i2, i3, z);
        }

        @Override // com.bytedance.im.core.dependency.IClientBridge
        public /* bridge */ /* synthetic */ void onRecentLinkStart(int i, String str) {
            IClientBridge.CC.$default$onRecentLinkStart(this, i, str);
        }

        @Override // com.bytedance.im.core.dependency.IClientBridge
        public void onTokenInvalid(int i) {
        }

        @Override // com.bytedance.im.core.dependency.IClientBridge
        public Object parseMessageContentOpt(Message message) {
            return null;
        }

        @Override // com.bytedance.im.core.dependency.IClientBridge
        public void pullUserMessage(int i, String str) {
        }

        @Override // com.bytedance.im.core.dependency.IClientBridge
        public final /* synthetic */ void reportException(Throwable th, String str) {
            IClientBridge.CC.$default$reportException(this, th, str);
        }

        @Override // com.bytedance.im.core.dependency.IClientBridge
        public void send(String str, int i, long j, String str2, byte[] bArr, boolean z) {
        }

        @Override // com.bytedance.im.core.dependency.IClientBridge
        public void sendHttp(HttpRequest httpRequest, HttpCallback httpCallback) {
        }

        @Override // com.bytedance.im.core.dependency.IClientBridge
        public void showMainThreadDBDebug(Context context, Throwable th, String str) {
        }

        @Override // com.bytedance.im.core.dependency.IClientBridge
        public /* bridge */ /* synthetic */ boolean updateMsgWhenWriteFail(int i) {
            return IClientBridge.CC.$default$updateMsgWhenWriteFail(this, i);
        }

        @Override // com.bytedance.im.core.dependency.IClientBridge
        public float uploadMainDBStackRate() {
            return 0.0f;
        }

        @Override // com.bytedance.im.core.dependency.IClientBridge
        public /* bridge */ /* synthetic */ boolean waitForNoWait() {
            return IClientBridge.CC.$default$waitForNoWait(this);
        }

        public EmptyBridge() {
        }

        @Override // com.bytedance.im.core.dependency.IClientBridge
        public AllExprCollection getAllExprCollection() {
            return new AllExprCollection() { // from class: com.bytedance.im.core.client.IMClient.EmptyBridge.2
                @Override // com.bytedance.im.core.abtest.AllExprCollection
                public boolean isSupportImEnterpriseMode() {
                    return false;
                }
            };
        }

        @Override // com.bytedance.im.core.dependency.IClientBridge
        public IHostUtils getHostUtils() {
            return new IHostUtils() { // from class: com.bytedance.im.core.client.IMClient.EmptyBridge.1
                @Override // com.bytedance.im.core.utils.IHostUtils
                public void checkSecurityVerify(String str, Function1<? super Boolean, Unit> function1) {
                }

                @Override // com.bytedance.im.core.utils.IHostUtils
                public String getBizTag() {
                    return null;
                }

                @Override // com.bytedance.im.core.utils.IHostUtils
                public long getColdBootTs() {
                    return 0L;
                }

                @Override // com.bytedance.im.core.utils.IHostUtils
                public String getCurrentActivity() {
                    return null;
                }

                @Override // com.bytedance.im.core.utils.IHostUtils
                public InterfaceC788040Uox getExceptionMonitor() {
                    return null;
                }

                @Override // com.bytedance.im.core.utils.IHostUtils
                public long getFirstInstallAppTime() {
                    return 0L;
                }

                @Override // com.bytedance.im.core.utils.IHostUtils
                public ExecutorService getImCoroutineExecutorService() {
                    return null;
                }

                @Override // com.bytedance.im.core.utils.IHostUtils
                public ThreadPoolExecutor getImThreadPoolExecutor(int i, int i2, long j, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue, ThreadFactory threadFactory) {
                    return null;
                }

                @Override // com.bytedance.im.core.utils.IHostUtils
                public int getMemorySize(Serializable serializable) {
                    return 0;
                }

                @Override // com.bytedance.im.core.utils.IHostUtils
                public int getNetWorkType(Context context) {
                    return 0;
                }

                @Override // com.bytedance.im.core.utils.IHostUtils
                public long getPageTime() {
                    return -1L;
                }

                @Override // com.bytedance.im.core.utils.IHostUtils
                public String getSceneTag() {
                    return null;
                }

                @Override // com.bytedance.im.core.utils.IHostUtils
                public boolean isNetMonitorOpen() {
                    return false;
                }

                @Override // com.bytedance.im.core.utils.IHostUtils
                public boolean isNetPageMonitorOpen() {
                    return false;
                }

                @Override // com.bytedance.im.core.utils.IHostUtils
                public void logD(IIMModuleTag iIMModuleTag, String str, Map<String, ? extends Object> map) {
                }

                @Override // com.bytedance.im.core.utils.IHostUtils
                public void logE(IIMModuleTag iIMModuleTag, String str, Throwable th) {
                }

                @Override // com.bytedance.im.core.utils.IHostUtils
                public void logI(IIMModuleTag iIMModuleTag, String str, Map<String, ? extends Object> map) {
                }

                @Override // com.bytedance.im.core.utils.IHostUtils
                public void monitorMainThreadOp(String str, String str2) {
                }

                @Override // com.bytedance.im.core.utils.IHostUtils
                public boolean needCheckSecurityVerify(long j) {
                    return false;
                }

                @Override // com.bytedance.im.core.utils.IHostUtils
                public void postTaskAfterBootFinish(String str, Function0 function0) {
                }

                @Override // com.bytedance.im.core.utils.IHostUtils
                public String stampToDate(long j) {
                    return "";
                }

                @Override // com.bytedance.im.core.utils.IHostUtils
                public Gson getGson() {
                    return new Gson();
                }

                @Override // com.bytedance.im.core.utils.IHostUtils
                public <T> T monitorTask(String str, Function0<? extends T> function0) {
                    if (function0 != null) {
                        return function0.invoke();
                    }
                    return null;
                }

                @Override // com.bytedance.im.core.utils.IHostUtils
                public IImHandler getHandler(Looper looper, IHandle iHandle, boolean z) {
                    return new DefaultIMHandler(looper);
                }
            };
        }

        @Override // com.bytedance.im.core.dependency.IClientBridge
        public RejectedExecutionHandler getRejectedExecutionHandler() {
            return new RejectedExecutionHandler() { // from class: X.14tT
                @Override // java.util.concurrent.RejectedExecutionHandler
                public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
                    IMClient.EmptyBridge.lambda$getRejectedExecutionHandler$0(runnable, threadPoolExecutor);
                }
            };
        }

        @Override // com.bytedance.im.core.dependency.IClientBridge
        public void transformSafeReaders(Map<Message, Pair<List<Long>, List<Long>>> map, Function2<Map<Long, List<Long>>, List<Long>, Unit> function2) {
            if (function2 != null) {
                function2.invoke(Collections.emptyMap(), Collections.emptyList());
            }
        }
    }

    @Override // com.bytedance.im.core.client.mi.AbstractMultiInstanceObject
    public Context getContext() {
        return this.mAppContext;
    }

    public Comparator<Conversation> getConversationComparator() {
        return this.mConversationComparator;
    }

    @Override // com.bytedance.im.core.client.mi.AbstractMultiInstanceObject
    public ConversationLabelCalculator2 getConversationLabelCalculator2() {
        return this.mConversationLabelCalculator2;
    }

    public InterfaceC20386414j5 getDBReconstructObserver() {
        return this.mDbReconstructObserver;
    }

    @Override // com.bytedance.im.core.client.mi.AbstractMultiInstanceObject
    public IUnReadGroupOwnerMsgConFilter getGroupOwnerUnReadMsgFilter() {
        return this.unReadGroupOwnerMsgFilter;
    }

    public InitObserver getInitObserver() {
        return this.mInitObserver;
    }

    public LogEliminator getLogEliminator() {
        return this.mLogEliminator;
    }

    public InterfaceC20422614ov getLogReporter() {
        return this.reporter;
    }

    public IRequestTimestampListener getRequestTimestampListener() {
        return this.mRequestTimestampListener;
    }

    public SortOrderCalculator getSortOrderCalculator() {
        return this.mSortOrderCalculator;
    }

    public boolean isClientInited() {
        return this.mIsInited;
    }

    public boolean isLogin() {
        return this.mIsLogin;
    }

    @Override // com.bytedance.im.core.client.mi.AbstractMultiInstanceObject
    public boolean isPagination() {
        return this.mIsPagination;
    }

    @Override // com.bytedance.im.core.client.mi.AbstractMultiInstanceObject
    public IClientBridge getBridge() {
        if (this.mBridge == null) {
            this.mBridge = new EmptyBridge();
        }
        return this.mBridge;
    }

    public InterfaceC20399514lC getBusinessDepend() {
        InterfaceC20399514lC interfaceC20399514lC = this.businessDepend;
        if (interfaceC20399514lC == null) {
            return new DefaultBusinessDepend();
        }
        return interfaceC20399514lC;
    }

    @Override // com.bytedance.im.core.client.mi.AbstractMultiInstanceObject
    public IMessageFilter getHintMessageFilter() {
        IMessageFilter iMessageFilter = this.mHintMessageFilter;
        if (iMessageFilter == null) {
            return new IMessageFilter() { // from class: X.14mr
                @Override // com.bytedance.im.core.model.IMessageFilter
                public final boolean filter(Message message) {
                    return IMClient.lambda$getHintMessageFilter$2(message);
                }
            };
        }
        return iMessageFilter;
    }

    @Override // com.bytedance.im.core.client.mi.AbstractMultiInstanceObject
    public IMOptions getOptions() {
        IMOptions iMOptions = this.mOptions;
        if (iMOptions == null) {
            return IMOptions.defaultOptions();
        }
        return iMOptions;
    }

    public void tryTriggerMobEnterList() {
        getEnterListMober().setHasEnterMsgTab(true);
        getEnterListMober().tryTriggerMob();
    }

    public boolean updatePaginationFlag() {
        this.mIsPagination = getSPUtils().isAllowPagination();
        return this.mIsPagination;
    }

    public synchronized void refreshToken() {
        GetUserMsgParams.Builder builder = new GetUserMsgParams.Builder(6);
        builder.withAll();
        builder.from("refreshToken");
        syncMsgByUser(builder.build());
    }

    public void setLabelHistoryConv() {
        ((LabelManager) this.imSdkContext.getIIMManagerService().LIZ.LJIILJJIL(LabelManager.class)).F2(0, "handleInitMessageEnd");
    }

    public List<Integer> getWsPerformanceList() {
        if (this.mOptions == null) {
            this.mOptions = new IMOptions();
        }
        IMSdkContext context = this.imSdkContext;
        Intrinsics.checkNotNullParameter(context, "context");
        ABSettingsManager.LIZ.getClass();
        return ArraysKt___ArraysKt.toList((int[]) ABSettingsManager.LIZLLL(context, "im_sdk_ws_performance_monitor_white_list", new int[0], true));
    }

    private String getOnCallInfo() {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("firstInstallTime=");
            sb.append(getHostUtils().getFirstInstallAppTime());
            sb.append(",reconstructTime=");
            sb.append(getSPUtils().K3());
            sb.append(",dbOpFailedCount=");
            sb.append(getSPUtils().H3());
            ArrayList arrayList = new ArrayList(4);
            for (int i = 0; i < 4; i++) {
                arrayList.add(Long.valueOf(getSPUtils().t3(i)));
            }
            sb.append(",ftsBuildCursor=[");
            sb.append(getCommonUtil().LLLLIIL(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP));
            sb.append("]");
            return sb.toString();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.i.co.cli.imc10", "gocali", "java/lang/Throwable", ProfileManager.VERSION);
            return "";
        }
    }

    public void checkRecover() {
        if (this.mIsRecoverChecked) {
            return;
        }
        boolean z = true;
        this.mIsRecoverChecked = true;
        IMSdkContext context = this.imSdkContext;
        Intrinsics.checkNotNullParameter(context, "context");
        ABSettingsManager.LIZ.getClass();
        final int iLIZIZ = ABSettingsManager.LIZIZ(context, "im_sdk_recover_version", 0, true);
        if (iLIZIZ <= 0) {
            HashMap map = new HashMap();
            map.put("hashCode", Integer.toHexString(hashCode()));
            map.put("version", Integer.valueOf(iLIZIZ));
            logI(ImsdkModuleTag.SESSION_LIST, "IMClient_checkRecover version invalid", map);
            return;
        }
        SPUtils sPUtils = getSPUtils();
        int i = sPUtils.a.getInt(sPUtils.f4("recover_version"), 0);
        if (iLIZIZ <= i) {
            HashMap map2 = new HashMap();
            map2.put("hashCode", Integer.toHexString(hashCode()));
            map2.put("version", Integer.valueOf(iLIZIZ));
            map2.put("lastVersion", Integer.valueOf(i));
            logI(ImsdkModuleTag.SESSION_LIST, "IMClient_checkRecover already recover", map2);
            return;
        }
        HashMap map3 = new HashMap();
        map3.put("hashCode", Integer.toHexString(hashCode()));
        map3.put("version", Integer.valueOf(iLIZIZ));
        map3.put("lastVersion", Integer.valueOf(i));
        logI(ImsdkModuleTag.SESSION_LIST, "IMClient_checkRecover begin", map3);
        SPUtils sPUtils2 = getSPUtils();
        sPUtils2.a.putInt(sPUtils2.f4("recover_version"), iLIZIZ);
        IMPerfMonitor iMPerfMonitor = getIMPerfMonitor();
        if (!iMPerfMonitor.getIMDBManager().o3() && !iMPerfMonitor.getIMDBHelper().isEncrypt()) {
            z = false;
        }
        TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(iMPerfMonitor.imSdkContext);
        teaEventMonitorBuilder.LIZ = "im_sdk_recover";
        teaEventMonitorBuilder.LIZ(String.valueOf(iLIZIZ), "version");
        teaEventMonitorBuilder.LIZ(String.valueOf(i), "last_version");
        teaEventMonitorBuilder.LIZIZ(iMPerfMonitor.h3());
        teaEventMonitorBuilder.LIZ(Boolean.valueOf(z), "encrypted");
        teaEventMonitorBuilder.LJ(1.0f);
        getIMHandlerCenter().postRunnable(new Runnable() { // from class: X.14n2
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$checkRecover$5(iLIZIZ);
            }
        });
    }

    public synchronized void cleanAllTask() {
        if (this.isFirstShutDown) {
            this.isFirstShutDown = false;
        } else {
            getExecutorFactory().j3();
            getDbTaskManager().shutdown();
        }
        getTaskCheckerManager().clearAll();
        getWaitChecker().p3();
        getConversationListModel().clear();
        StrangerModel strangerModel = getStrangerModel();
        strangerModel.a = 0;
        strangerModel.b = 0L;
        Iterator it = ((ArrayList) getIMRequestQueueManager().a).iterator();
        while (it.hasNext()) {
            ((InterfaceC20423914p8) it.next()).LIZ().clear();
        }
        RepairManager repairManager = getRepairManager();
        if (repairManager.c) {
            repairManager.m3();
            TransmitHandler transmitHandler = repairManager.e;
            if (transmitHandler != null) {
                QmiHandler.removeCallbacksAndMessages2(transmitHandler, null);
            }
        }
        getObserverUtils().o = false;
        getReportManager().release();
        getStrangerManager().reset();
        SendMsgCache sendMsgCache = getSendMsgCache();
        sendMsgCache.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lru:");
        sb.append(sendMsgCache.a.size());
        sendMsgCache.logi(StringBuilderCache.release(sb));
        sendMsgCache.a.evictAll();
        getLeakMsgRepairedRangeStore().a.evictAll();
        FoldGroupBoxManager foldGroupBoxManager = getFoldGroupBoxManager();
        if (foldGroupBoxManager.g3()) {
            foldGroupBoxManager.logi("reset");
            foldGroupBoxManager.d = null;
            foldGroupBoxManager.c = new ConcurrentHashMap();
        }
        TempVersionRangeManager tempVersionRangeManager = getTempVersionRangeManager();
        ((TempVersionRangeManager.TempVersionRange) tempVersionRangeManager.a.getValue()).reset();
        ((TempVersionRangeManager.TempVersionRange) tempVersionRangeManager.b.getValue()).reset();
        ((TempVersionRangeManager.TempVersionRange) tempVersionRangeManager.c.getValue()).reset();
        LabelManager labelManager = (LabelManager) this.imSdkContext.getIIMManagerService().LIZ.LJIILJJIL(LabelManager.class);
        labelManager.logi("reset");
        labelManager.a = 0;
        labelManager.b = 0;
        labelManager.d = 0L;
        LiveConsultBoxManager liveConsultBoxManager = (LiveConsultBoxManager) this.imSdkContext.getIIMManagerService().LIZ.LJIILJJIL(LiveConsultBoxManager.class);
        if (liveConsultBoxManager.h3()) {
            liveConsultBoxManager.logi("reset consult box");
            liveConsultBoxManager.d = null;
            liveConsultBoxManager.b.evictAll();
            Map<String, Conversation> map = liveConsultBoxManager.c;
            if (map != null) {
                map.clear();
            }
            liveConsultBoxManager.i.clear();
        }
        LiveUserBoxManager liveUserBoxManager = (LiveUserBoxManager) this.imSdkContext.getIIMManagerService().LIZ.LJIILJJIL(LiveUserBoxManager.class);
        if (liveUserBoxManager.h3()) {
            liveUserBoxManager.logi("reset user box");
            liveUserBoxManager.d = null;
            liveUserBoxManager.b.evictAll();
            Map<String, Conversation> map2 = liveUserBoxManager.c;
            if (map2 != null) {
                map2.clear();
            }
            liveUserBoxManager.i.clear();
        }
        IMSdkContext iMSdkContext = this.imSdkContext;
        iMSdkContext.getClass();
        NotDisplayConversationManager notDisplayConversationManager = (NotDisplayConversationManager) iMSdkContext.LJIILJJIL(NotDisplayConversationManager.class);
        if (notDisplayConversationManager.getIMClient().getOptions().enableNotDisplayConversation) {
            notDisplayConversationManager.a.clear();
        }
        ((RecentLinkRangeManager) this.imSdkContext.getIIMManagerService().LIZ.LJIILJJIL(RecentLinkRangeManager.class)).reset();
        getBoxManagerFactory().reset();
        Iterator<Map.Entry<BusinessBoxType, TempVersionRangeManager.TempVersionRange>> it2 = ((BoxTempVersionManager) this.imSdkContext.LJIILJJIL(BoxTempVersionManager.class)).a.entrySet().iterator();
        while (it2.hasNext()) {
            it2.next().getValue().reset();
        }
        IMSdkContext context = this.imSdkContext;
        Intrinsics.checkNotNullParameter(context, "context");
        ABSettingsManager.LIZ.getClass();
        if (ABSettingsManager.LIZ(context, "im_sdk_reuse_im_sdk_client", false, false)) {
            getCommandMessageCompensateUtils().a.clear();
            getThreadConversationManager().reset();
        }
        DbExecutorMonitor dbExecutorMonitor = (DbExecutorMonitor) this.imSdkContext.LJIILJJIL(DbExecutorMonitor.class);
        if (ImSdkDbTaskManagerAB.LIZIZ(dbExecutorMonitor.imSdkContext)) {
            Handler handler = (Handler) dbExecutorMonitor.d.getValue();
            if (handler != null) {
                QmiHandler.removeMessages2(handler, 1);
            }
            dbExecutorMonitor.b.clear();
            dbExecutorMonitor.c = -1L;
            dbExecutorMonitor.a = false;
        }
    }

    public void setConversationComparator(Comparator<Conversation> comparator) {
        this.mConversationComparator = comparator;
    }

    public void setDBReconstructObserver(InterfaceC20386414j5 interfaceC20386414j5) {
        this.mDbReconstructObserver = interfaceC20386414j5;
    }

    public void setGroupOwnerUnReadMsgFilter(IUnReadGroupOwnerMsgConFilter iUnReadGroupOwnerMsgConFilter) {
        this.unReadGroupOwnerMsgFilter = iUnReadGroupOwnerMsgConFilter;
    }

    public void setLogEliminator(LogEliminator logEliminator) {
        this.mLogEliminator = logEliminator;
    }

    public void setLogReporter(InterfaceC20422614ov interfaceC20422614ov) {
        this.reporter = interfaceC20422614ov;
    }

    public void setRequestTimestampListener(IRequestTimestampListener iRequestTimestampListener) {
        this.mRequestTimestampListener = iRequestTimestampListener;
    }

    public void injectBusinessDepend(InterfaceC20399514lC interfaceC20399514lC) {
        if (interfaceC20399514lC == null) {
            return;
        }
        this.businessDepend = interfaceC20399514lC;
    }

    public void registerGlobal(IMessageObserver iMessageObserver) {
        getObserverUtils().registerGlobal(iMessageObserver);
    }

    public void registerGlobalP2PMessageObserver(IP2PMessageObserver iP2PMessageObserver) {
        getObserverUtils().registerP2PMessageObserver(iP2PMessageObserver);
    }

    public void removeInitListener(IInitListener iInitListener) {
        this.listeners.remove(iInitListener);
    }

    public void unregisterGlobalP2PMessageObserver(IP2PMessageObserver iP2PMessageObserver) {
        getObserverUtils().c2(iP2PMessageObserver);
    }

    public void recover(String str) {
        recover(false, str);
    }

    public void setHintMessageFilter(IMessageFilter iMessageFilter) {
        if (iMessageFilter != null) {
            this.mHintMessageFilter = iMessageFilter;
        } else {
            this.mHintMessageFilter = new IMessageFilter() { // from class: X.14ms
                @Override // com.bytedance.im.core.model.IMessageFilter
                public final boolean filter(Message message) {
                    return IMClient.lambda$setHintMessageFilter$1(message);
                }
            };
        }
    }

    public void addInitListener(IInitListener iInitListener) {
        if (this.mInitObserver == null) {
            this.mInitObserver = new InitObserver() { // from class: com.bytedance.im.core.client.IMClient.1
                @Override // com.bytedance.im.core.client.InitObserver
                public void onInitEnd() {
                    super.onInitEnd();
                    Iterator<IInitListener> it = IMClient.this.listeners.iterator();
                    while (it.hasNext()) {
                        it.next().onInitEnd();
                    }
                }

                @Override // com.bytedance.im.core.client.InitObserver
                public void onInitMessageEnd() {
                    super.onInitMessageEnd();
                    Iterator<IInitListener> it = IMClient.this.listeners.iterator();
                    while (it.hasNext()) {
                        it.next().onInitMessageEnd();
                    }
                }

                @Override // com.bytedance.im.core.client.InitObserver
                public void onInboxInitEnd(int i) {
                    super.onInboxInitEnd(i);
                    Iterator<IInitListener> it = IMClient.this.listeners.iterator();
                    while (it.hasNext()) {
                        it.next().onInboxInitEnd(i);
                    }
                }

                @Override // com.bytedance.im.core.client.InitObserver
                public void onInboxInitMessageEnd(int i) {
                    super.onInboxInitMessageEnd(i);
                    Iterator<IInitListener> it = IMClient.this.listeners.iterator();
                    while (it.hasNext()) {
                        it.next().onInboxInitMessageEnd(i);
                    }
                }
            };
        }
        this.listeners.add(iInitListener);
    }

    public void registerGlobalCommandMessageObserver(InterfaceC20412414nH interfaceC20412414nH) {
        ObserverUtils observerUtils = getObserverUtils();
        if (interfaceC20412414nH != null) {
            ((CopyOnWriteArraySet) observerUtils.n).add(interfaceC20412414nH);
        } else {
            observerUtils.getClass();
        }
    }

    public void registerGlobalHandlerErrorCallback(InterfaceC20413014nN interfaceC20413014nN) {
        ObserverUtils observerUtils = getObserverUtils();
        if (interfaceC20413014nN != null) {
            ((CopyOnWriteArraySet) observerUtils.g).add(interfaceC20413014nN);
        } else {
            observerUtils.getClass();
        }
    }

    public void unregisterGlobalCommandMessageObserver(InterfaceC20412414nH interfaceC20412414nH) {
        ObserverUtils observerUtils = getObserverUtils();
        if (interfaceC20412414nH != null) {
            ((CopyOnWriteArraySet) observerUtils.n).remove(interfaceC20412414nH);
        } else {
            observerUtils.getClass();
        }
    }

    public boolean isInited(int i) {
        if (!this.mIsInited) {
            return false;
        }
        SPUtils sPUtils = getSPUtils();
        if (!sPUtils.a.getBoolean(sPUtils.e4(i, "im_init_v2"), false)) {
            SPUtils sPUtils2 = getSPUtils();
            if (!sPUtils2.a.getBoolean(sPUtils2.e4(i, "im_init"), false) && getSPUtils().y3(i) <= 0) {
                return false;
            }
        }
        return true;
    }

    public void setBridge(IClientBridge iClientBridge) {
        if (iClientBridge != null) {
            HashMap map = new HashMap();
            map.put("hashCode", Integer.toHexString(hashCode()));
            map.put("bridge.getAppId", Integer.valueOf(iClientBridge.getAppId()));
            logI(ImsdkModuleTag.SESSION_LIST, "IMClient_setBridge", map);
            this.mBridge = iClientBridge;
        }
    }

    public void setConversationLabelCalculator2(ConversationLabelCalculator2 conversationLabelCalculator2) {
        String string;
        HashMap map = new HashMap();
        map.put("hashCode", Integer.toHexString(hashCode()));
        if (conversationLabelCalculator2 != null) {
            string = conversationLabelCalculator2.toString();
        } else {
            string = null;
        }
        map.put("calculator", string);
        logI(ImsdkModuleTag.SESSION_LIST, "IMClient_setConversationLabelCalculator2", map);
        this.mConversationLabelCalculator2 = conversationLabelCalculator2;
    }

    public void setSortOrderCalculator(SortOrderCalculator sortOrderCalculator) {
        String string;
        HashMap map = new HashMap();
        map.put("hashCode", Integer.toHexString(hashCode()));
        if (sortOrderCalculator != null) {
            string = sortOrderCalculator.toString();
        } else {
            string = null;
        }
        map.put("calculator", string);
        logI(ImsdkModuleTag.SESSION_LIST, "IMClient_setSortOrderCalculator", map);
        this.mSortOrderCalculator = sortOrderCalculator;
    }

    public synchronized void syncMsgByUser(GetUserMsgParams getUserMsgParams) {
        if (this.mIsLogin) {
            int[] iArrC1 = getCommonUtil().c1();
            if (iArrC1 == null) {
            } else {
                getMsgByUser(iArrC1, getUserMsgParams);
            }
        } else {
            HashMap map = new HashMap();
            map.put("hashCode", Integer.toHexString(hashCode()));
            logI(ImsdkModuleTag.SESSION_LIST, "IMClient_syncMsgByUser but not login", map);
        }
    }

    public IMClient(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
        this.mBridge = new EmptyBridge();
        this.mSortOrderCalculator = new SortOrderCalDefaultImpl();
        this.mConversationLabelCalculator2 = new ConversationLabelCalculatorDefaultImpl2();
        this.mHintMessageFilter = new IMessageFilter() { // from class: X.14mt
            @Override // com.bytedance.im.core.model.IMessageFilter
            public final boolean filter(Message message) {
                return IMClient.lambda$new$0(message);
            }
        };
        this.listeners = new ArrayList();
        this.mIsRecoverChecked = false;
        this.mInitTime = 0L;
        this.businessDepend = new DefaultBusinessDepend();
        this.isFirstShutDown = true;
        this.loginTime = -1L;
        this.appStartTime = -1L;
        this.mIsFirstLogin = new AtomicBoolean(true);
        getInitCostMonitor().setClientInstanceTime(System.currentTimeMillis());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$checkRecover$5(int i) {
        logout("checkRecover");
        if (getIMDBManager().o3()) {
            getIMDBManager().deleteDatabase("check recover base config");
        } else {
            getIMDBHelper().deleteDatabase("check recover base config");
        }
        getSPUtils().i3(null);
        SPUtils sPUtils = getSPUtils();
        sPUtils.a.putInt(sPUtils.f4("recover_version"), i);
        login("checkRecover", IMEnum.LoginSdkSource.INTERNAL);
        HashMap map = new HashMap();
        map.put("hashCode", Integer.toHexString(hashCode()));
        logI(ImsdkModuleTag.SESSION_LIST, "IMClient_checkRecover end", map);
    }

    public synchronized void logout(String str) {
        HashMap map = new HashMap();
        map.put("hashCode", Integer.toHexString(hashCode()));
        map.put("from", str);
        logI(ImsdkModuleTag.SESSION_LIST, "IMClient_logout", map);
        try {
            getWaitChecker().i = false;
            this.mIsLogin = false;
            this.mIsRecoverChecked = false;
            getRetryMessageCenter().l3(false, true);
            getWaitDelConversationManager().c = null;
            if (getOptions().enableMergePiegonIMCloudSdk) {
                getWaitDelMessageManager().c = null;
            }
            getIMHandlerCenter().sendOffline();
            cleanAllTask();
            getMsgMultiTableOptManager().getClass();
            MsgMultiTableOptManager.b = false;
            MsgMultiTableOptManager.c = true;
            getConCoreInfoUpdateCreatorManager().getClass();
            ConCoreInfoUpdateCreatorManager.b = false;
            Iterator it = ((CopyOnWriteArraySet) getObserverUtils().k).iterator();
            while (it.hasNext()) {
                ((InterfaceC20414714ne) it.next()).LIZ(false);
            }
            DBRepairModelDelegate dBRepairModelDelegate = getDBRepairModelDelegate();
            if (dBRepairModelDelegate.g3()) {
                dBRepairModelDelegate.getSplitDBRepairModel().h = false;
            } else {
                dBRepairModelDelegate.getDBRepairModel().d = false;
            }
            ConvReadInfoHelper convReadInfoHelper = getConvReadInfoHelper();
            convReadInfoHelper.a.clear();
            convReadInfoHelper.b = false;
            ((KVDBMigration) this.imSdkContext.LJIILJJIL(KVDBMigration.class)).reset();
            if (isPigeon()) {
                IMSdkContext iMSdkContext = this.imSdkContext;
                iMSdkContext.getClass();
                ((BatchGetMultiConversationParticipantsReadIndexHelper) iMSdkContext.LJIILJJIL(BatchGetMultiConversationParticipantsReadIndexHelper.class)).l3();
                this.imSdkContext.LJIIZILJ().d = -1;
            }
            getCmdPerformanceManager().g3();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.i.co.cli.imc10", "log4", "java/lang/Throwable", ProfileManager.VERSION);
            HashMap map2 = new HashMap();
            map2.put("hashCode", Integer.toHexString(hashCode()));
            map2.put("error", Log.getStackTraceString(th));
            logI(ImsdkModuleTag.SESSION_LIST, "IMClient_logout error", map2);
            getIMPerfMonitor().L3(false, th, this.mInitTime, this.mInitContextName, this.mAppContext);
            IMMonitor.LIZLLL(this.imSdkContext, th);
        }
    }

    @Override // com.bytedance.im.core.client.mi.AbstractMultiInstanceObject
    public void recover(boolean z, String str) {
        recover(z, false, str);
    }

    private void getMsgByUser(int[] iArr, GetUserMsgParams getUserMsgParams) {
        if (iArr == null) {
            return;
        }
        for (int i : iArr) {
            if (i != -1) {
                ImsdkModuleTag imsdkModuleTag = ImsdkModuleTag.PullUserMsg;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getMsgByUser from = ");
                sb.append(getUserMsgParams.getFrom());
                sb.append(" reason = ");
                sb.append(getUserMsgParams.getReason());
                logI(imsdkModuleTag, StringBuilderCache.release(sb), null);
                getIMHandlerCenter().getMessageByUser(i, getUserMsgParams);
            }
        }
    }

    public void reconstruct(final List<String> list, final Function1<Integer, Unit> function1) {
        HashMap map = new HashMap();
        map.put("hashCode", Integer.toHexString(hashCode()));
        map.put("dbName", getCommonUtil().LLLLIIL(list, Constants.ACCEPT_TIME_SEPARATOR_SP));
        logI(ImsdkModuleTag.SESSION_LIST, "IMClient_reconstruct2", map);
        final String strP3 = getSPUtils().p3();
        getIMHandlerCenter().postRunnable(new Runnable() { // from class: X.14n3
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$reconstruct$4(list, function1, strP3);
            }
        });
    }

    public void clearData(String str, String str2) {
        HashMap map = new HashMap();
        map.put("hashCode", Integer.toHexString(hashCode()));
        map.put("aid", str);
        map.put("uid", str2);
        map.put("mIsLogin", Boolean.valueOf(this.mIsLogin));
        logI(ImsdkModuleTag.SESSION_LIST, "IMClient_clearData", map);
        getIMDBHelper().deleteDatabaseFor(str, str2);
        getSPUtils().n4(str, str2);
        if (this.mIsLogin) {
            logout("clearData");
        }
    }

    public void reconstruct(final String str, final Function1<Integer, Unit> function1) {
        HashMap map = new HashMap();
        map.put("hashCode", Integer.toHexString(hashCode()));
        map.put("dbName", str);
        logI(ImsdkModuleTag.SESSION_LIST, "IMClient_reconstruct", map);
        final String strP3 = getSPUtils().p3();
        getIMHandlerCenter().postRunnable(new Runnable() { // from class: com.bytedance.im.core.client.IMClient.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                if (IMClient.this.getContext() != null) {
                    try {
                        IMClient.this.logout("reconstruct");
                        ImSdkCloseDBAndCleanOpenHelperExp imSdkCloseDBAndCleanOpenHelperExp = ImSdkCloseDBAndCleanOpenHelperExp.LIZ;
                        IMSdkContext iMSdkContext = IMClient.this.imSdkContext;
                        imSdkCloseDBAndCleanOpenHelperExp.getClass();
                        if (!ImSdkCloseDBAndCleanOpenHelperExp.LIZ(iMSdkContext)) {
                            IMClient.this.getContext().deleteDatabase(str);
                        }
                        IMClient.this.getSPUtils().j3();
                        IMClient.this.getSPUtils().k4();
                        IMClient.this.login("reconstruct", IMEnum.LoginSdkSource.INTERNAL);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.i.co.cli.IMClient$2", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        function1.invoke(0);
                        TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(IMClient.this.imSdkContext);
                        teaEventMonitorBuilder.LIZ = "im_sdk_fatal_event";
                        teaEventMonitorBuilder.LIZ("reconstruct", Scene.SCENE_SERVICE);
                        teaEventMonitorBuilder.LIZ(Log.getStackTraceString(th), "error_stack");
                        teaEventMonitorBuilder.LIZ(th.getMessage(), "error_msg");
                        teaEventMonitorBuilder.LJ(1.0f);
                    }
                    try {
                        IMClient.this.getDbReconstructUtils().g3(strP3, function1);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.i.co.cli.IMClient$2", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        function1.invoke(4);
                        TeaEventMonitorBuilder teaEventMonitorBuilder2 = new TeaEventMonitorBuilder(IMClient.this.imSdkContext);
                        teaEventMonitorBuilder2.LIZ = "im_sdk_fatal_event";
                        teaEventMonitorBuilder2.LIZ("pullDataAfterReconstruct", Scene.SCENE_SERVICE);
                        teaEventMonitorBuilder2.LIZ(Log.getStackTraceString(th2), "error_stack");
                        teaEventMonitorBuilder2.LIZ(th2.getMessage(), "error_msg");
                        teaEventMonitorBuilder2.LJ(1.0f);
                    }
                }
            }
        });
        try {
            getIMPerfMonitor().y3(str, "reconstruct");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.i.co.cli.imc10", "rec19", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public synchronized void login(String str, IMEnum.LoginSdkSource loginSdkSource) {
        boolean z;
        getInitCostMonitor().setClientLoginStartTime(System.currentTimeMillis());
        HashMap map = new HashMap();
        map.put("hashCode", Integer.toHexString(hashCode()));
        map.put("from", str);
        ImsdkModuleTag imsdkModuleTag = ImsdkModuleTag.SESSION_LIST;
        logI(imsdkModuleTag, "IMClient_login begin", map);
        try {
            this.loginTime = System.currentTimeMillis();
            this.appStartTime = getOptions().appStartTime;
            if (getOptions().allowDBReconstructExp) {
                setDBReconstructObserver(getDBRepairModelDelegate());
            }
            if (!getSPUtils().U3() && getOptions().isResetLocalData) {
                SPUtils sPUtils = getSPUtils();
                boolean z2 = sPUtils.c.getBoolean("reset_local_data", false);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("IMSDK_SPUtils isResetLocalData:");
                sb.append(z2);
                sPUtils.logi(StringBuilderCache.release(sb));
                if (!z2) {
                    recover(true, true, "dyLite update db recover");
                    return;
                }
            }
            long j = getSPUtils().c.getLong("last_login_uid", 0L);
            long uid = getUid();
            getSPUtils().c.putLong("last_login_uid", Long.valueOf(uid));
            if (j != uid) {
                z = true;
            } else {
                z = false;
            }
            getWaitChecker().i = true;
            this.mIsLogin = true;
            updatePaginationFlag();
            this.mIsFirstLogin.set(false);
            IMSdkContext context = this.imSdkContext;
            Intrinsics.checkNotNullParameter(context, "context");
            if (!context.getOptions().optConfig.LIZLLL()) {
                cleanAllTask();
            }
            getRetryMessageCenter().l3(true, z);
            getWaitDelConversationManager().g3();
            if (getOptions().enableMergePiegonIMCloudSdk) {
                getWaitDelMessageManager().g3();
            }
            getIMHandlerCenter().sendOnline(loginSdkSource);
            getMsgMultiTableOptManager().getClass();
            MsgMultiTableOptManager.b = true;
            getConCoreInfoUpdateCreatorManager().getClass();
            ConCoreInfoUpdateCreatorManager.b = true;
            Iterator it = ((CopyOnWriteArraySet) getObserverUtils().k).iterator();
            while (it.hasNext()) {
                ((InterfaceC20414714ne) it.next()).LIZ(true);
            }
            getDBRepairModelDelegate().i3(z);
            if (isPigeon()) {
                LinkModeManager linkModeManagerLJIIZILJ = this.imSdkContext.LJIIZILJ();
                if (linkModeManagerLJIIZILJ.i3() == 1) {
                    linkModeManagerLJIIZILJ.getSPUtils().o4(linkModeManagerLJIIZILJ.getOptions().recentLinkConfig.baseIndexV2);
                }
            }
            HashMap map2 = new HashMap();
            map2.put("hashCode", Integer.toHexString(hashCode()));
            map2.put("appStartTime", Long.valueOf(this.appStartTime));
            map2.put("cost", Long.valueOf(System.currentTimeMillis() - this.appStartTime));
            map2.put("info", getOnCallInfo());
            logI(imsdkModuleTag, "IMClient_login end", map2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.i.co.cli.imc10", "log", "java/lang/Throwable", ProfileManager.VERSION);
            HashMap map3 = new HashMap();
            map3.put("hashCode", Integer.toHexString(hashCode()));
            map3.put("error", Log.getStackTraceString(th));
            logI(ImsdkModuleTag.SESSION_LIST, "IMClient_login error", map3);
            getIMPerfMonitor().L3(true, th, this.mInitTime, this.mInitContextName, this.mAppContext);
            IMMonitor.LIZLLL(this.imSdkContext, th);
        }
        getBridge().onIMClientLogin();
        getInitCostMonitor().setClientLoginFinishTime(System.currentTimeMillis());
    }

    public void preInit(Context context, IClientBridge iClientBridge, String str) {
        String name;
        Context applicationContext;
        if (context == null) {
            name = "null";
        } else {
            name = context.getClass().getName();
        }
        this.mInitContextName = name;
        if (context == null) {
            applicationContext = this.mAppContext;
        } else {
            applicationContext = context.getApplicationContext();
        }
        this.mAppContext = applicationContext;
        if (iClientBridge == null) {
            iClientBridge = this.mBridge;
        }
        this.mBridge = iClientBridge;
        this.mIsInited = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$reconstruct$4(List list, Function1 function1, String str) {
        Context context = getContext();
        if (context != null) {
            try {
                logout("reconstruct2");
                ImSdkCloseDBAndCleanOpenHelperExp imSdkCloseDBAndCleanOpenHelperExp = ImSdkCloseDBAndCleanOpenHelperExp.LIZ;
                IMSdkContext iMSdkContext = this.imSdkContext;
                imSdkCloseDBAndCleanOpenHelperExp.getClass();
                if (!ImSdkCloseDBAndCleanOpenHelperExp.LIZ(iMSdkContext)) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        String str2 = (String) it.next();
                        if (!TextUtils.isEmpty(str2)) {
                            context.deleteDatabase(str2);
                        }
                    }
                }
                getSPUtils().j3();
                getSPUtils().k4();
                login("reconstruct2", IMEnum.LoginSdkSource.INTERNAL);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.i.co.cli.imc10", "lambda$reconstruct$4", "java/lang/Throwable", ProfileManager.VERSION);
                function1.invoke(0);
            }
            try {
                getDbReconstructUtils().g3(str, function1);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.i.co.cli.imc10", "lambda$reconstruct$4", "java/lang/Throwable", ProfileManager.VERSION);
                function1.invoke(4);
            }
        }
    }

    public void recover(final boolean z, final boolean z2, final String str) {
        HashMap map = new HashMap();
        map.put("hashCode", Integer.toHexString(hashCode()));
        map.put("deleteDB", Boolean.valueOf(z));
        map.put("needResetLocalData", Boolean.valueOf(z2));
        map.put("from", str);
        logI(ImsdkModuleTag.SESSION_LIST, "IMClient_recover", map);
        IMEventMonitorBuilder iMEventMonitorBuilderLIZIZ = IMEventMonitorBuilder.LIZIZ(this.imSdkContext);
        iMEventMonitorBuilderLIZIZ.LIZ = "core";
        iMEventMonitorBuilderLIZIZ.LIZIZ = "db_crash";
        iMEventMonitorBuilderLIZIZ.LIZJ.put("last_reset_time", Long.valueOf(getSPUtils().LJJZZIII()));
        iMEventMonitorBuilderLIZIZ.LIZJ.put("reset_count", Integer.valueOf(getSPUtils().LJJLJLI()));
        iMEventMonitorBuilderLIZIZ.LIZ();
        getIMHandlerCenter().postRunnable(new Runnable() { // from class: X.14n1
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$recover$3(z, str, z2);
            }
        });
    }

    public void onGetWsMsg(String str, byte[] bArr, TraceStruct traceStruct) {
        if (this.mIsLogin) {
            IMRequestQueueManager iMRequestQueueManager = getIMRequestQueueManager();
            iMRequestQueueManager.getClass();
            if (traceStruct == null) {
                traceStruct = TraceStruct.getInstance();
            }
            iMRequestQueueManager.logi("encodeType: " + str + ", payload size: " + bArr.length);
            traceStruct.LIZ(ReceiveMsgTraceConstants.LJJI, System.currentTimeMillis());
            traceStruct.LIZ(ReceiveMsgTraceConstants.LJ, SystemClock.elapsedRealtimeNanos());
            Response responseLIZ = null;
            try {
                responseLIZ = SSEncodeAndDecode.LIZ(iMRequestQueueManager.imSdkContext, str, bArr);
                traceStruct.LIZ(ReceiveMsgTraceConstants.LJFF, SystemClock.elapsedRealtimeNanos());
            } catch (CoderException e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.qu.imr9", "rec1", "com/bytedance/im/core/internal/queue/CoderException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                iMRequestQueueManager.loge("receive", e);
                IMMonitor.LJ(iMRequestQueueManager.imSdkContext, "im_pbdecode_error", "decode");
                IMEventMonitorBuilder iMEventMonitorBuilderLIZIZ = IMEventMonitorBuilder.LIZIZ(iMRequestQueueManager.imSdkContext);
                iMEventMonitorBuilderLIZIZ.LIZ = "network";
                iMEventMonitorBuilderLIZIZ.LIZIZ = "ws";
                iMEventMonitorBuilderLIZIZ.LIZJ.put("error", e);
                iMEventMonitorBuilderLIZIZ.LIZJ.put("error_stack", IMMonitor.LIZ(e));
                iMEventMonitorBuilderLIZIZ.LIZJ.put("success", 0);
                iMEventMonitorBuilderLIZIZ.LIZ();
            }
            if (responseLIZ == null) {
                iMRequestQueueManager.logw("response is null!");
                return;
            }
            if (responseLIZ.start_time_stamp != null && (!iMRequestQueueManager.getIMClient().getOptions().enableMergePiegonIMCloudSdk || !iMRequestQueueManager.getIMClient().getOptions().disableAck)) {
                iMRequestQueueManager.getIMHandlerCenter().clientAckHandler(responseLIZ);
            }
            traceStruct.LIZ(ReceiveMsgTraceConstants.LJI, SystemClock.elapsedRealtimeNanos());
            Iterator it = ((ArrayList) iMRequestQueueManager.a).iterator();
            while (it.hasNext()) {
                InterfaceC20423914p8 interfaceC20423914p8 = (InterfaceC20423914p8) it.next();
                if (interfaceC20423914p8.LIZJ(responseLIZ)) {
                    interfaceC20423914p8.LIZ().z(responseLIZ, traceStruct);
                    return;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$recover$3(boolean z, String str, boolean z2) {
        logout("recover");
        if (z) {
            if (getIMDBManager().o3()) {
                getIMDBManager().deleteDatabase(str);
            } else {
                getIMDBHelper().deleteDatabase(str);
            }
            if (getOptions().allowDBReconstructExp) {
                DBRepairModelDelegate dBRepairModelDelegate = getDBRepairModelDelegate();
                if (dBRepairModelDelegate.h3()) {
                    SplitDBRepairModel splitDBRepairModel = dBRepairModelDelegate.getSplitDBRepairModel();
                    LruCache<String, String> lruCache = splitDBRepairModel.b;
                    if (lruCache != null) {
                        lruCache.evictAll();
                    }
                    LruCache<String, String> lruCache2 = splitDBRepairModel.c;
                    if (lruCache2 != null) {
                        lruCache2.evictAll();
                    }
                } else {
                    dBRepairModelDelegate.getDBRepairModel().j3();
                }
            }
        }
        SPUtils sPUtils = getSPUtils();
        sPUtils.logi("IMSDK_SPUtils reset");
        int iLJJLJLI = sPUtils.LJJLJLI();
        android.util.Pair<Long, Long> pairJ3 = sPUtils.J3();
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (jUptimeMillis - sPUtils.LJJZZIII() > 3600000) {
            long j = sPUtils.a.getLong(sPUtils.f4("last_db_open_error_time"), 0L);
            long j2 = sPUtils.a.getLong(sPUtils.f4("last_db_op_error_time"), 0L);
            sPUtils.i3(null);
            sPUtils.a.putLong(sPUtils.f4("im_reconstruct_time"), Long.valueOf(System.currentTimeMillis()));
            sPUtils.a.putLong(sPUtils.f4("im_reset_time"), Long.valueOf(jUptimeMillis));
            sPUtils.a.putLong(sPUtils.f4("last_db_open_error_time"), Long.valueOf(j));
            sPUtils.a.putLong(sPUtils.f4("im_reset_count"), Long.valueOf(j2));
        }
        sPUtils.a.putInt(sPUtils.f4("im_reset_count"), iLJJLJLI + 1);
        sPUtils.N4(pairJ3);
        if (z2) {
            SPUtils sPUtils2 = getSPUtils();
            sPUtils2.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("IMSDK_SPUtils setResetLocalData:");
            sb.append(true);
            sPUtils2.logi(StringBuilderCache.release(sb));
            sPUtils2.c.putBoolean("reset_local_data", true);
        }
        login("recover", IMEnum.LoginSdkSource.INTERNAL);
    }

    public void init(Context context, IMOptions iMOptions, IClientBridge iClientBridge, String str) {
        int appId;
        String name;
        Context applicationContext;
        getInitCostMonitor().setClientInitStartTime(System.currentTimeMillis());
        if (iClientBridge != null) {
            appId = iClientBridge.getAppId();
        } else {
            appId = 0;
        }
        HashMap map = new HashMap();
        map.put("hashCode", Integer.toHexString(hashCode()));
        map.put("from", str);
        map.put("mInitTime", Long.valueOf(this.mInitTime));
        map.put("appId", Integer.valueOf(appId));
        ImsdkModuleTag imsdkModuleTag = ImsdkModuleTag.SESSION_LIST;
        logI(imsdkModuleTag, "IMClient_init 1", map);
        if (this.mInitTime <= 0) {
            if (iClientBridge == null) {
                iClientBridge = this.mBridge;
            }
            this.mBridge = iClientBridge;
            if (iMOptions == null) {
                iMOptions = new IMOptions();
            }
            this.mOptions = iMOptions;
            this.mInitTime = System.currentTimeMillis();
            if (context == null) {
                name = "null";
            } else {
                name = context.getClass().getName();
            }
            this.mInitContextName = name;
            if (context == null) {
                applicationContext = null;
            } else {
                applicationContext = context.getApplicationContext();
            }
            this.mAppContext = applicationContext;
            getLog().getClass();
            HashMap map2 = new HashMap();
            map2.put("hashCode", Integer.toHexString(hashCode()));
            map2.put("mInitContextName", this.mInitContextName);
            map2.put("im_sdk_conv_ext_op", Boolean.valueOf(ImSdkConversationExtOpAB.LIZ(this.imSdkContext)));
            logI(imsdkModuleTag, "IMClient_init 2", map2);
            getInitCostMonitor().setClientInitFinishTime(System.currentTimeMillis());
            this.mIsInited = true;
        }
    }
}
