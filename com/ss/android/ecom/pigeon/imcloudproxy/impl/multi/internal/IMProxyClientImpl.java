package com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.internal;

import X.C1099910ecU;
import X.C1100740edp;
import X.C1100770eds;
import X.C1101110eeQ;
import X.C1101210eea;
import X.C1123450fES;
import X.C20403714ls;
import X.C20432014qR;
import X.C20433914qk;
import X.C20434014ql;
import X.C20435414qz;
import X.C20435514r0;
import X.C20441514ry;
import X.C20449414tF;
import X.InterfaceC20413314nQ;
import X.InterfaceC20439314rc;
import X.RunnableC20435914r4;
import android.app.Application;
import android.content.Context;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.abtest.AllExprCollection;
import com.bytedance.im.core.abtest.ContinueConfirmConfig;
import com.bytedance.im.core.client.GetUserMsgParams;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.client.IMOptions;
import com.bytedance.im.core.client.IRequestTimestampListener;
import com.bytedance.im.core.client.RequestZTInfo;
import com.bytedance.im.core.client.SortOrderCalculator;
import com.bytedance.im.core.client.UnreadCountCalculator;
import com.bytedance.im.core.client.mi.IIMSdkClient;
import com.bytedance.im.core.dependency.AbsImClientBridge;
import com.bytedance.im.core.dependency.IExtendMsgHandler;
import com.bytedance.im.core.dependency.IImSDKMonitor;
import com.bytedance.im.core.dependency.ISP;
import com.bytedance.im.core.internal.link.handler.IIMHandlerCenter;
import com.bytedance.im.core.internal.utils.IMessageUtils;
import com.bytedance.im.core.mi.IMSdkClient;
import com.bytedance.im.core.model.Attachment;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IConversationListModel;
import com.bytedance.im.core.model.IConversationModel;
import com.bytedance.im.core.model.IExtendMessageModel;
import com.bytedance.im.core.model.IMessageObserver;
import com.bytedance.im.core.model.IP2PMessageObserver;
import com.bytedance.im.core.model.IReadInfoUpdateListener;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.RequestTimestampModel;
import com.bytedance.im.core.model.SilentCommandMessage;
import com.bytedance.im.core.model.TraceStruct;
import com.bytedance.im.core.module.http.HttpCallback;
import com.bytedance.im.core.module.http.HttpRequest;
import com.bytedance.im.core.module.http.HttpResponse;
import com.bytedance.im.core.proto.MessageBody;
import com.bytedance.im.core.proto.MessageType;
import com.bytedance.im.core.utils.IHandle;
import com.bytedance.im.core.utils.IHostUtils;
import com.bytedance.im.core.utils.IIMModuleTag;
import com.bytedance.im.core.utils.IImHandler;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyAttachment;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyCallback;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyClient;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConvReadInfoHelper;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversation;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversationListModel;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversationModel;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyHttpCallback;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyHttpRequest;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyHttpResponse;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyHttpResponseBuilder;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessage;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessageBuilder;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessageModel;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessageObserver;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMonitor;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyOptions;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyReadInfoUpdateListener;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyRequestTimeListener;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyRequestTimestampModel;
import com.ss.android.ecom.pigeon.imcloudproxy.depend.IMProxyBridge;
import com.ss.android.ecom.pigeon.imcloudproxy.exp.PigeonIMSdkEnableNewCmdProcessPipeline;
import com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.ProxyClientCreator;
import com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.imsdk_extend.gson.GsonUtils;
import com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.imsdk_extend.utils.PigeonImHandler;
import com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.internal.IMProxyConversationImpl;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class IMProxyClientImpl implements IMProxyClient {
    public final IIMSdkClient LIZ;
    public final C20435414qz LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Map<Integer, IMessageObserver> LJ;
    public final Map<Integer, IReadInfoUpdateListener> LJFF;

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyClient
    public final void refreshToken() {
        this.LIZ.refreshToken();
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyClient
    public final IMProxyAttachment createAttachment() {
        return new C20449414tF(new Attachment());
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyClient
    public final IMProxyHttpResponseBuilder createHttpResponseBuilder() {
        final HttpResponse.Builder builder = new HttpResponse.Builder();
        return new IMProxyHttpResponseBuilder(builder) { // from class: X.14qS
            public final HttpResponse.Builder LIZ;

            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyHttpResponseBuilder
            public final IMProxyHttpResponse build() {
                HttpResponse httpResponseBuild = this.LIZ.build();
                Intrinsics.checkNotNullExpressionValue(httpResponseBuild, "build(...)");
                return new C20432214qT(httpResponseBuild);
            }

            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyHttpResponseBuilder
            public final IMProxyHttpResponseBuilder code(int i) {
                this.LIZ.code(i);
                return this;
            }

            {
                Intrinsics.checkNotNullParameter(builder, "builder");
                this.LIZ = builder;
            }

            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyHttpResponseBuilder
            public final IMProxyHttpResponseBuilder data(byte[] data) {
                Intrinsics.checkNotNullParameter(data, "data");
                this.LIZ.data(data);
                return this;
            }

            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyHttpResponseBuilder
            public final IMProxyHttpResponseBuilder msg(String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                this.LIZ.msg(msg);
                return this;
            }
        };
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyClient
    public final IMProxyMessageBuilder createMsgBuilder() {
        final Message.Builder builderCreateMessageBuilder = this.LIZ.getBeanCreateService().createMessageBuilder();
        return new IMProxyMessageBuilder(builderCreateMessageBuilder) { // from class: X.14qF
            public final Message.Builder LIZ;

            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessageBuilder
            public final IMProxyMessage build() {
                Message messageBuild = this.LIZ.build();
                Intrinsics.checkNotNullExpressionValue(messageBuild, "build(...)");
                return new C20441514ry(messageBuild);
            }

            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessageBuilder
            public final IMProxyMessageBuilder msgType(int i) {
                this.LIZ.msgType(i);
                return this;
            }

            {
                Intrinsics.checkNotNullParameter(builderCreateMessageBuilder, "msgBuilder");
                this.LIZ = builderCreateMessageBuilder;
            }

            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessageBuilder
            public final IMProxyMessageBuilder content(String content) {
                Intrinsics.checkNotNullParameter(content, "content");
                this.LIZ.content(content);
                return this;
            }

            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessageBuilder
            public final IMProxyMessageBuilder conversation(IMProxyConversation conversation) {
                Intrinsics.checkNotNullParameter(conversation, "conversation");
                this.LIZ.conversation(((IMProxyConversationImpl) conversation).LIZ);
                return this;
            }
        };
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyClient
    public final IMProxyConvReadInfoHelper getConvReadInfoHelper() {
        return (C1123450fES) this.LIZLLL.getValue();
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyClient
    public final IMProxyConversationListModel getConversationListModel() {
        return (IMProxyConversationListModelImpl) this.LIZJ.getValue();
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyClient
    public final boolean isLogin() {
        return this.LIZ.getIIMSdkEnvService().isLogin();
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyClient
    public final void onWsConnFailed() {
        this.LIZIZ.LIZLLL().LJ();
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyClient
    public final IMProxyOptions createDefaultOption() {
        IMOptions iMOptionsDefaultOptions = IMOptions.defaultOptions();
        ProxyClientCreator.INSTANCE.getClass();
        iMOptionsDefaultOptions.disableGetUserMsgByType = ProxyClientCreator.LIZ();
        return new C20403714ls(iMOptionsDefaultOptions);
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyClient
    public final IMProxyOptions getOption() {
        IMOptions options = this.LIZ.getOptions();
        Intrinsics.checkNotNullExpressionValue(options, "getOptions(...)");
        return new C20403714ls(options);
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyClient
    public final void logout() {
        this.LIZ.logout("IMProxyClientImpl.logout");
        this.LIZIZ.LIZLLL().getClass();
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyClient
    public final void activate() {
        C20435414qz c20435414qz = this.LIZIZ;
        ((C20435514r0) c20435414qz.LJFF.getValue()).LJ = false;
        C20433914qk c20433914qkLIZLLL = c20435414qz.LIZLLL();
        c20433914qkLIZLLL.LIZLLL = false;
        c20433914qkLIZLLL.LIZIZ.postDelayed(new RunnableC20435914r4(c20433914qkLIZLLL), 5000L);
        IIMSdkClient iIMSdkClient = c20435414qz.LIZ;
        GetUserMsgParams.Builder builder = new GetUserMsgParams.Builder(3);
        builder.withAll();
        iIMSdkClient.syncMsgByUser(builder.build());
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyClient
    public final void deactivate() {
        C20435414qz c20435414qz = this.LIZIZ;
        ((C20435514r0) c20435414qz.LJFF.getValue()).LJ = true;
        C20433914qk c20433914qkLIZLLL = c20435414qz.LIZLLL();
        c20433914qkLIZLLL.LIZLLL = true;
        c20433914qkLIZLLL.LIZJ().getIIMManagerService().getRepairManager().cancelPollingMsg();
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyClient
    public final void login() {
        this.LIZ.login("IMProxyClientImpl.login", IMEnum.LoginSdkSource.INTERNAL);
        C20435414qz c20435414qz = this.LIZIZ;
        C20433914qk c20433914qkLIZLLL = c20435414qz.LIZLLL();
        c20433914qkLIZLLL.LIZLLL = false;
        c20433914qkLIZLLL.LIZIZ.postDelayed(new RunnableC20435914r4(c20433914qkLIZLLL), 5000L);
        ((C20435514r0) c20435414qz.LJFF.getValue()).LJ = false;
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyClient
    public final void onWsConnSucc() {
        C20433914qk c20433914qkLIZLLL = this.LIZIZ.LIZLLL();
        if (c20433914qkLIZLLL.LIZJ().getIIMSdkEnvService().isLogin() && !c20433914qkLIZLLL.LIZLLL) {
            c20433914qkLIZLLL.LIZ().alogi("", "onWSConnected", new Exception());
            c20433914qkLIZLLL.LIZJ().getIIMManagerService().getRepairManager().cancelPollingMsg();
            if (!c20433914qkLIZLLL.LIZJ) {
                IIMSdkClient iIMSdkClientLIZJ = c20433914qkLIZLLL.LIZJ();
                GetUserMsgParams.Builder builder = new GetUserMsgParams.Builder(3);
                builder.withAll();
                iIMSdkClientLIZJ.syncMsgByUser(builder.build());
            }
            c20433914qkLIZLLL.LIZJ = true;
        }
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyClient
    public final void release() {
        Object objCreateFailure;
        Application application;
        C20435514r0 c20435514r0 = (C20435514r0) this.LIZIZ.LJFF.getValue();
        Context context = c20435514r0.getContext();
        if (context != null) {
            Context applicationContext = context.getApplicationContext();
            if ((applicationContext instanceof Application) && (application = (Application) applicationContext) != null) {
                application.unregisterActivityLifecycleCallbacks((C20434014ql) c20435514r0.LJI.getValue());
            }
            try {
                ((InterfaceC20439314rc) c20435514r0.LJFF.getValue()).unregister(context);
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.eco.pig.imc14.im.mul11.ims3.cli.app44", "orel11", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
        }
        this.LIZ.release();
        ((LinkedHashMap) this.LJ).clear();
        ((LinkedHashMap) this.LJFF).clear();
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyClient
    public final void setAbsBridge(IMProxyBridge bridge) {
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        this.LIZ.setBridge(new AbsImClientBridge(this) { // from class: com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.internal.IMProxyClientImpl.setAbsBridge.1
            public final C20432014qR LIZ;
            public final /* synthetic */ IMProxyClientImpl LIZJ;

            @Override // com.bytedance.im.core.dependency.IClientBridge
            public final void addGroupSilentNotice(String str, SilentCommandMessage silentCommandMessage) {
            }

            @Override // com.bytedance.im.core.dependency.IClientBridge
            public final boolean canSeeTopMsg(String str) {
                return false;
            }

            @Override // com.bytedance.im.core.dependency.IClientBridge
            public final int canShowConversation(Conversation conversation) {
                return 1;
            }

            @Override // com.bytedance.im.core.dependency.IClientBridge
            public final void connectWs() {
            }

            @Override // com.bytedance.im.core.dependency.IClientBridge
            public final boolean contentOpt() {
                return true;
            }

            @Override // com.bytedance.im.core.dependency.IClientBridge
            public final void disconnectWs() {
            }

            @Override // com.bytedance.im.core.dependency.IClientBridge
            public final boolean enableTop(Message message) {
                return true;
            }

            @Override // com.bytedance.im.core.dependency.IClientBridge
            public final boolean forbidReportUnreadCount() {
                return false;
            }

            @Override // com.bytedance.im.core.dependency.AbsImClientBridge, com.bytedance.im.core.dependency.IClientBridge
            public final String getAccess() {
                return null;
            }

            @Override // com.bytedance.im.core.dependency.IClientBridge
            public final long getAvgDeltaTimeFromServer() {
                return 0L;
            }

            @Override // com.bytedance.im.core.dependency.AbsImClientBridge, com.bytedance.im.core.dependency.IClientBridge
            public final String getBizName() {
                return null;
            }

            @Override // com.bytedance.im.core.dependency.IClientBridge
            public final InterfaceC20413314nQ getCSBBoxBridge() {
                return null;
            }

            @Override // com.bytedance.im.core.dependency.IClientBridge
            public final long getDeltaTimeFromServer() {
                return 0L;
            }

            @Override // com.bytedance.im.core.dependency.IClientBridge
            public final long getExpiredTime() {
                return -1L;
            }

            @Override // com.bytedance.im.core.dependency.IClientBridge
            public final RejectedExecutionHandler getRejectedExecutionHandler() {
                return null;
            }

            @Override // com.bytedance.im.core.dependency.IClientBridge
            public final RequestZTInfo getZTInfo(String str, String str2) {
                return null;
            }

            @Override // com.bytedance.im.core.dependency.IClientBridge
            public final void handleFeedShareEndCmd(long j, long j2) {
            }

            @Override // com.bytedance.im.core.dependency.IClientBridge
            public final void handleVoipCmd(long j, long j2, long j3, long j4, int i, boolean z, long j5, JsonElement traceInfo, JsonElement callInfo, JsonElement individual) {
                Intrinsics.checkNotNullParameter(traceInfo, "traceInfo");
                Intrinsics.checkNotNullParameter(callInfo, "callInfo");
                Intrinsics.checkNotNullParameter(individual, "individual");
            }

            @Override // com.bytedance.im.core.dependency.IClientBridge
            public final boolean imReduction() {
                return false;
            }

            @Override // com.bytedance.im.core.dependency.IClientBridge
            public final boolean isContentClassMatch(Message message, Object obj) {
                return true;
            }

            @Override // com.bytedance.im.core.dependency.IClientBridge
            public final boolean isEnableMessageNotFloatAndNotHint() {
                return false;
            }

            @Override // com.bytedance.im.core.dependency.IClientBridge
            public final boolean isLocalTest() {
                return false;
            }

            @Override // com.bytedance.im.core.dependency.IClientBridge
            public final void onIMClientLogin() {
            }

            @Override // com.bytedance.im.core.dependency.IClientBridge
            public final void pullUserMessage(int i, String str) {
            }

            @Override // com.bytedance.im.core.dependency.IClientBridge
            public final void showMainThreadDBDebug(Context context, Throwable throwable, String title) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                Intrinsics.checkNotNullParameter(title, "title");
            }

            @Override // com.bytedance.im.core.dependency.IClientBridge
            public final float uploadMainDBStackRate() {
                return 0.1f;
            }

            @Override // com.bytedance.im.core.dependency.AbsImClientBridge, com.bytedance.im.core.dependency.IClientBridge
            public final IExtendMsgHandler getExtendMsgHandler() {
                return this.LIZ;
            }

            @Override // com.bytedance.im.core.dependency.IClientBridge
            public final AllExprCollection getAllExprCollection() {
                return new AllExprCollection() { // from class: X.14rd
                    @Override // com.bytedance.im.core.abtest.AllExprCollection
                    public final boolean isSupportImEnterpriseMode() {
                        return false;
                    }
                };
            }

            @Override // com.bytedance.im.core.dependency.IClientBridge
            public final int getAppId() {
                return this.LIZIZ.getAppId();
            }

            @Override // com.bytedance.im.core.dependency.IClientBridge
            public final String getDeviceId() {
                return this.LIZIZ.getDeviceId();
            }

            @Override // com.bytedance.im.core.dependency.IClientBridge
            public final IHostUtils getHostUtils() {
                final IMProxyClientImpl iMProxyClientImpl = this.LIZJ;
                return new IHostUtils() { // from class: X.14bk
                    public final ExecutorService LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool();

                    @Override // com.bytedance.im.core.utils.IHostUtils
                    public final String getBizTag() {
                        return "pigeon";
                    }

                    @Override // com.bytedance.im.core.utils.IHostUtils
                    public final String getCurrentActivity() {
                        return "";
                    }

                    @Override // com.bytedance.im.core.utils.IHostUtils
                    public final InterfaceC788040Uox getExceptionMonitor() {
                        return null;
                    }

                    @Override // com.bytedance.im.core.utils.IHostUtils
                    public final long getFirstInstallAppTime() {
                        return 0L;
                    }

                    @Override // com.bytedance.im.core.utils.IHostUtils
                    public final int getMemorySize(Serializable serializable) {
                        return 0;
                    }

                    @Override // com.bytedance.im.core.utils.IHostUtils
                    public final int getNetWorkType(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return 1;
                    }

                    @Override // com.bytedance.im.core.utils.IHostUtils
                    public final long getPageTime() {
                        return -1L;
                    }

                    @Override // com.bytedance.im.core.utils.IHostUtils
                    public final String getSceneTag() {
                        return "pigeon";
                    }

                    @Override // com.bytedance.im.core.utils.IHostUtils
                    public final boolean isNetMonitorOpen() {
                        return true;
                    }

                    @Override // com.bytedance.im.core.utils.IHostUtils
                    public final boolean isNetPageMonitorOpen() {
                        return false;
                    }

                    @Override // com.bytedance.im.core.utils.IHostUtils
                    public final void logD(IIMModuleTag tag, String message, Map<String, ? extends Object> map) {
                        Intrinsics.checkNotNullParameter(tag, "tag");
                        Intrinsics.checkNotNullParameter(message, "message");
                    }

                    @Override // com.bytedance.im.core.utils.IHostUtils
                    public final void logE(IIMModuleTag tag, String msg, Throwable th) {
                        Intrinsics.checkNotNullParameter(tag, "tag");
                        Intrinsics.checkNotNullParameter(msg, "msg");
                    }

                    @Override // com.bytedance.im.core.utils.IHostUtils
                    public final void logI(IIMModuleTag tag, String message, Map<String, ? extends Object> map) {
                        Intrinsics.checkNotNullParameter(tag, "tag");
                        Intrinsics.checkNotNullParameter(message, "message");
                    }

                    @Override // com.bytedance.im.core.utils.IHostUtils
                    public final long getColdBootTs() {
                        return System.currentTimeMillis();
                    }

                    @Override // com.bytedance.im.core.utils.IHostUtils
                    public final Gson getGson() {
                        return GsonUtils.INSTANCE.getGsonInstance();
                    }

                    @Override // com.bytedance.im.core.utils.IHostUtils
                    public final ExecutorService getImCoroutineExecutorService() {
                        ExecutorService notUsedExecutor = this.LIZ;
                        Intrinsics.checkNotNullExpressionValue(notUsedExecutor, "notUsedExecutor");
                        return notUsedExecutor;
                    }

                    @Override // com.bytedance.im.core.utils.IHostUtils
                    public final boolean needCheckSecurityVerify(long j) {
                        return IHostUtils.DefaultImpls.needCheckSecurityVerify(this, j);
                    }

                    @Override // com.bytedance.im.core.utils.IHostUtils
                    public final String stampToDate(long j) {
                        return String.valueOf(j);
                    }

                    @Override // com.bytedance.im.core.utils.IHostUtils
                    public final void checkSecurityVerify(String str, Function1<? super Boolean, Unit> function1) {
                        IHostUtils.DefaultImpls.checkSecurityVerify(this, str, function1);
                    }

                    @Override // com.bytedance.im.core.utils.IHostUtils
                    public final void monitorMainThreadOp(String str, String str2) {
                        IHostUtils.DefaultImpls.monitorMainThreadOp(this, str, str2);
                    }

                    @Override // com.bytedance.im.core.utils.IHostUtils
                    public final <T> T monitorTask(String taskName, Function0<? extends T> block) {
                        Intrinsics.checkNotNullParameter(taskName, "taskName");
                        Intrinsics.checkNotNullParameter(block, "block");
                        return block.invoke();
                    }

                    @Override // com.bytedance.im.core.utils.IHostUtils
                    public final void postTaskAfterBootFinish(String taskName, Function0<?> function0) {
                        Intrinsics.checkNotNullParameter(taskName, "taskName");
                        if (function0 != null) {
                            function0.invoke();
                        }
                    }

                    @Override // com.bytedance.im.core.utils.IHostUtils
                    public final IImHandler getHandler(Looper looper, IHandle iHandle, boolean z) {
                        if (looper == null) {
                            looper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
                        }
                        Intrinsics.checkNotNull(looper);
                        return new PigeonImHandler(looper, iHandle, iMProxyClientImpl.LIZIZ);
                    }

                    @Override // com.bytedance.im.core.utils.IHostUtils
                    public final ThreadPoolExecutor getImThreadPoolExecutor(int i, int i2, long j, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue, ThreadFactory threadFactory) {
                        return new TransmitThreadPoolExecutor(i, i2, j, timeUnit, blockingQueue, threadFactory);
                    }
                };
            }

            @Override // com.bytedance.im.core.dependency.IClientBridge
            public final int getImAppId() {
                return this.LIZIZ.getImAppId();
            }

            @Override // com.bytedance.im.core.dependency.IClientBridge
            public final String getSecUid() {
                return this.LIZIZ.getSecUid();
            }

            @Override // com.bytedance.im.core.dependency.IClientBridge
            public final String getToken() {
                return this.LIZIZ.getToken();
            }

            @Override // com.bytedance.im.core.dependency.IClientBridge
            public final long getUid() {
                return this.LIZIZ.getUid();
            }

            @Override // com.bytedance.im.core.dependency.IClientBridge
            public final boolean isMainProcess() {
                return this.LIZIZ.isMainProcess();
            }

            @Override // com.bytedance.im.core.dependency.IClientBridge
            public final boolean isNetAvailable() {
                return this.LIZIZ.isNetAvailable();
            }

            @Override // com.bytedance.im.core.dependency.IClientBridge
            public final boolean isWsConnected() {
                return this.LIZIZ.isWsConnected();
            }

            @Override // com.bytedance.im.core.dependency.IClientBridge
            public final int getAppVersion() {
                return ((C20403714ls) this.LIZJ.getOption()).LIZ.versionCode;
            }

            @Override // com.bytedance.im.core.dependency.IClientBridge
            public final Object parseMessageContentOpt(Message message) {
                return Boolean.TRUE;
            }

            @Override // com.bytedance.im.core.dependency.AbsImClientBridge, com.bytedance.im.core.dependency.IClientBridge
            public final ISP kevaSP(final String str) {
                return new ISP(str) { // from class: com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.internal.IMProxyClientImpl$setAbsBridge$1$kevaSP$1
                    public final Lazy a;

                    @Override // com.bytedance.im.core.dependency.ISP
                    public final void clearAll() {
                        LIZ().clear();
                    }

                    public final Keva LIZ() {
                        return (Keva) this.a.getValue();
                    }

                    {
                        this.a = LazyKt__LazyJVMKt.lazy(new Function0<Keva>() { // from class: com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.internal.IMProxyClientImpl$setAbsBridge$1$kevaSP$1$keva$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Keva invoke() {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("mi_pigeon__");
                                sb.append(str);
                                return Keva.getRepo(StringBuilderCache.release(sb));
                            }
                        });
                    }

                    @Override // com.bytedance.im.core.dependency.ISP
                    public final boolean contains(String key) {
                        Intrinsics.checkNotNullParameter(key, "key");
                        return LIZ().contains(key);
                    }

                    @Override // com.bytedance.im.core.dependency.ISP
                    public final void remove(String key) {
                        Intrinsics.checkNotNullParameter(key, "key");
                        LIZ().erase(key);
                    }

                    @Override // com.bytedance.im.core.dependency.ISP
                    public final void putBoolean(String str2, boolean z) {
                        LIZ().storeBoolean(str2, z);
                    }

                    @Override // com.bytedance.im.core.dependency.ISP
                    public final void putBytes(String str2, byte[] bArr) {
                        LIZ().storeBytes(str2, bArr);
                    }

                    @Override // com.bytedance.im.core.dependency.ISP
                    public final void putInt(String str2, int i) {
                        LIZ().storeInt(str2, i);
                    }

                    @Override // com.bytedance.im.core.dependency.ISP
                    public final void putString(String str2, String str3) {
                        LIZ().storeString(str2, str3);
                    }

                    @Override // com.bytedance.im.core.dependency.ISP
                    public final boolean getBoolean(String str2, boolean z) {
                        return LIZ().getBoolean(str2, z);
                    }

                    @Override // com.bytedance.im.core.dependency.ISP
                    public final byte[] getBytes(String str2, byte[] bArr) {
                        return LIZ().getBytes(str2, bArr);
                    }

                    @Override // com.bytedance.im.core.dependency.ISP
                    public final int getInt(String str2, int i) {
                        return LIZ().getInt(str2, i);
                    }

                    @Override // com.bytedance.im.core.dependency.ISP
                    public final String getString(String str2, String str3) {
                        return LIZ().getString(str2, str3);
                    }

                    @Override // com.bytedance.im.core.dependency.ISP
                    public final Float getFloat(String str2, Float f) {
                        float fFloatValue;
                        Keva kevaLIZ = LIZ();
                        if (f != null) {
                            fFloatValue = f.floatValue();
                        } else {
                            fFloatValue = -1.0f;
                        }
                        return Float.valueOf(kevaLIZ.getFloat(str2, fFloatValue));
                    }

                    @Override // com.bytedance.im.core.dependency.ISP
                    public final long getLong(String str2, Long l) {
                        long jLongValue;
                        Keva kevaLIZ = LIZ();
                        if (l != null) {
                            jLongValue = l.longValue();
                        } else {
                            jLongValue = -1;
                        }
                        return kevaLIZ.getLong(str2, jLongValue);
                    }

                    @Override // com.bytedance.im.core.dependency.ISP
                    public final void putFloat(String str2, Float f) {
                        float fFloatValue;
                        Keva kevaLIZ = LIZ();
                        if (f != null) {
                            fFloatValue = f.floatValue();
                        } else {
                            fFloatValue = -1.0f;
                        }
                        kevaLIZ.storeFloat(str2, fFloatValue);
                    }

                    @Override // com.bytedance.im.core.dependency.ISP
                    public final void putLong(String str2, Long l) {
                        long jLongValue;
                        if (str2 == null) {
                            return;
                        }
                        Keva kevaLIZ = LIZ();
                        if (l != null) {
                            jLongValue = l.longValue();
                        } else {
                            jLongValue = 0;
                        }
                        kevaLIZ.storeLong(str2, jLongValue);
                    }
                };
            }

            @Override // com.bytedance.im.core.dependency.IClientBridge
            public final void onTokenInvalid(int i) {
                this.LIZIZ.onTokenInvalid(i);
            }

            @Override // com.bytedance.im.core.dependency.IClientBridge
            public final void onLocalPush(List<Message> list) {
                List<IMProxyMessage> mutableList;
                IMProxyBridge iMProxyBridge = this.LIZIZ;
                if (list != null) {
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new C20441514ry((Message) it.next()));
                    }
                    mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
                } else {
                    mutableList = null;
                }
                iMProxyBridge.onLocalPush(mutableList);
            }

            @Override // com.bytedance.im.core.dependency.IClientBridge
            public final Object attachMessageContent(Message message, boolean z) {
                return new Object();
            }

            @Override // com.bytedance.im.core.dependency.IClientBridge
            public final void onIMInitResult(int i, int i2) {
                this.LIZIZ.onIMInitResult(i, i2);
            }

            @Override // com.bytedance.im.core.dependency.IClientBridge
            public final void onPullMsg(int i, int i2) {
                this.LIZIZ.onPullMsg(i, i2);
            }

            /* JADX WARN: Type inference failed for: r0v0, types: [X.14qR] */
            {
                this.LIZJ = this;
                this.LIZ = new IExtendMsgHandler() { // from class: X.14qR
                    @Override // com.bytedance.im.core.dependency.IExtendMsgHandler
                    public final void hackContent(Message message) {
                    }

                    @Override // com.bytedance.im.core.dependency.IExtendMsgHandler
                    public final void notifyMessageDropped(MessageBody messageBody) {
                    }

                    @Override // com.bytedance.im.core.dependency.IExtendMsgHandler
                    public final boolean isMsgUnread(Message message) {
                        if (message == null) {
                            return false;
                        }
                        return iMProxyBridge.isMsgUnread(new C20441514ry(message));
                    }

                    @Override // com.bytedance.im.core.dependency.IExtendMsgHandler
                    public final void onNewMsgNotify(MessageBody messageBody) {
                        if (messageBody != null) {
                            iMProxyBridge.onNewMsgNotify(new C20399614lD(messageBody));
                        }
                    }

                    @Override // com.bytedance.im.core.dependency.IExtendMsgHandler
                    public final int genMsgSvrStatus(Message message, MessageBody messageBody) {
                        if (message == null) {
                            return 0;
                        }
                        return iMProxyBridge.genMsgSvrStatus(new C20441514ry(message));
                    }

                    @Override // com.bytedance.im.core.dependency.IExtendMsgHandler
                    public final MessageBody hackMessage(MessageBody body, int i) {
                        Intrinsics.checkNotNullParameter(body, "body");
                        iMProxyBridge.hackMessage(new C20399614lD(body), i);
                        return body;
                    }
                };
            }

            @Override // com.bytedance.im.core.dependency.IClientBridge
            public final void sendHttp(final HttpRequest httpRequest, final HttpCallback httpCallback) {
                if (httpRequest == null) {
                    return;
                }
                this.LIZIZ.sendHttp(new IMProxyHttpRequest(httpRequest) { // from class: X.14rC
                    public final HttpRequest LIZ;

                    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyHttpRequest
                    public final byte[] getData() {
                        byte[] data = this.LIZ.getData();
                        Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
                        return data;
                    }

                    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyHttpRequest
                    public final String getMediaType() {
                        String mediaType = this.LIZ.getMediaType();
                        Intrinsics.checkNotNullExpressionValue(mediaType, "getMediaType(...)");
                        return mediaType;
                    }

                    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyHttpRequest
                    public final String getUrl() {
                        String url = this.LIZ.getUrl();
                        Intrinsics.checkNotNullExpressionValue(url, "getUrl(...)");
                        return url;
                    }

                    {
                        Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                        this.LIZ = httpRequest;
                    }
                }, new IMProxyHttpCallback() { // from class: X.14qU
                    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyHttpCallback
                    public final void onFailure(Exception exc, String str, String str2, int i) {
                        HttpCallback httpCallback2 = httpCallback;
                        if (httpCallback2 != null) {
                            httpCallback2.onFailure(exc, str, str2, i);
                        }
                    }

                    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyHttpCallback
                    public final void onResponse(IMProxyHttpResponse iMProxyHttpResponse, String str, String str2, int i) {
                        HttpCallback httpCallback2;
                        if (iMProxyHttpResponse != null && (httpCallback2 = httpCallback) != null) {
                            httpCallback2.onResponse(((C20432214qT) iMProxyHttpResponse).LIZ, str, str2, i);
                        }
                    }
                });
            }

            @Override // com.bytedance.im.core.dependency.IClientBridge
            public final void onIMInitPageResult(int i, long j, long j2) {
                this.LIZIZ.onIMInitPageResult(i, j, j2);
            }

            @Override // com.bytedance.im.core.dependency.IClientBridge
            public final void send(String uuid, int i, long j, String str, byte[] bArr, boolean z) {
                Intrinsics.checkNotNullParameter(uuid, "uuid");
                this.LIZIZ.send(i, j, str, bArr);
            }
        });
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyClient
    public final long getUidFromConversationId(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        return this.LIZ.getIIMSdkModelService().getConversationModelMultiInstanceExt().getUidFromConversationId(conversationId);
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyClient
    public final void setRequestTimestampListener(final IMProxyRequestTimeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ.getIIMSdkDependencyInjectService().setRequestTimestampListener(new IRequestTimestampListener() { // from class: X.0eeR
            @Override // com.bytedance.im.core.client.IRequestTimestampListener
            public final void onUpdate(RequestTimestampModel requestTimestampModel) {
                IMProxyRequestTimeListener iMProxyRequestTimeListener = listener;
                IMProxyRequestTimestampModel iMProxyRequestTimestampModel = new IMProxyRequestTimestampModel();
                iMProxyRequestTimestampModel.setCmd(requestTimestampModel.cmd);
                iMProxyRequestTimestampModel.setClientStartTime(requestTimestampModel.clientStartTime);
                iMProxyRequestTimestampModel.setClientEndTime(requestTimestampModel.clientEndTime);
                iMProxyRequestTimestampModel.setServerArrivedTime(requestTimestampModel.serverArrivedTime);
                iMProxyRequestTimestampModel.setServerExecutionEndTime(requestTimestampModel.serverExecutionEndTime);
                iMProxyRequestTimeListener.onUpdate(iMProxyRequestTimestampModel);
            }
        });
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyClient
    public final void LIZIZ(C1100770eds messageObserver) {
        Intrinsics.checkNotNullParameter(messageObserver, "messageObserver");
        this.LIZ.getIIMUtilService().getObserverUtils().k2(this.LJ.remove(Integer.valueOf(System.identityHashCode(messageObserver))));
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyClient
    public final IMProxyConversationModel createConversationModel(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        IIMHandlerCenter iMHandlerCenter = this.LIZ.getIMHandlerCenter();
        Intrinsics.checkNotNullExpressionValue(iMHandlerCenter, "getIMHandlerCenter(...)");
        IConversationListModel conversationListModel = this.LIZ.getIIMSdkModelService().getConversationListModel();
        Intrinsics.checkNotNullExpressionValue(conversationListModel, "getConversationListModel(...)");
        IConversationModel iConversationModelCreateConversationModel = this.LIZ.getIIMSdkModelService().createConversationModel(conversationId);
        Intrinsics.checkNotNullExpressionValue(iConversationModelCreateConversationModel, "createConversationModel(...)");
        return new IMProxyConversationModelImpl(iMHandlerCenter, conversationListModel, iConversationModelCreateConversationModel);
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyClient
    public final void registerGlobal(IMProxyMessageObserver messageObserver) {
        Intrinsics.checkNotNullParameter(messageObserver, "messageObserver");
        C1101210eea c1101210eea = new C1101210eea(messageObserver);
        this.LJ.put(Integer.valueOf(System.identityHashCode(messageObserver)), c1101210eea);
        this.LIZ.getIIMUtilService().getObserverUtils().registerGlobal(c1101210eea);
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyClient
    public final void removeGlobal(IMProxyReadInfoUpdateListener readInfoUpdateListener) {
        Intrinsics.checkNotNullParameter(readInfoUpdateListener, "readInfoUpdateListener");
        this.LIZ.getIIMUtilService().getObserverUtils().unregisterReadInfoUpdateListeners(this.LJFF.remove(Integer.valueOf(System.identityHashCode(readInfoUpdateListener))));
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyClient
    public final void registerGlobal(final IMProxyReadInfoUpdateListener readInfoUpdateListener) {
        Intrinsics.checkNotNullParameter(readInfoUpdateListener, "readInfoUpdateListener");
        IReadInfoUpdateListener iReadInfoUpdateListener = new IReadInfoUpdateListener() { // from class: X.0eec
            @Override // com.bytedance.im.core.model.IReadInfoUpdateListener
            public final void onQueryRadInfo() {
                readInfoUpdateListener.onQueryRadInfo();
            }

            public final boolean equals(Object obj) {
                if (obj != null) {
                    return obj.equals(readInfoUpdateListener);
                }
                return false;
            }

            @Override // com.bytedance.im.core.model.IReadInfoUpdateListener
            public final void onConReadInfoUpdate(List<String> cid) {
                Intrinsics.checkNotNullParameter(cid, "cid");
                readInfoUpdateListener.onConReadInfoUpdate(cid);
            }
        };
        this.LJFF.put(Integer.valueOf(System.identityHashCode(readInfoUpdateListener)), iReadInfoUpdateListener);
        this.LIZ.getIIMUtilService().getObserverUtils().registerReadInfoUpdateListeners(iReadInfoUpdateListener);
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyClient
    public final void deleteDB(String aid, String uid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(uid, "uid");
        this.LIZ.clearData(aid, uid);
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyClient
    public final String findConversationIdByUid(int i, long j) {
        String strFindConversationIdByUid = this.LIZ.getIIMSdkModelService().getConversationModelMultiInstanceExt().findConversationIdByUid(i, j);
        Intrinsics.checkNotNullExpressionValue(strFindConversationIdByUid, "findConversationIdByUid(...)");
        return strFindConversationIdByUid;
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyClient
    public final void onGetWsMsg(String encoding, byte[] bArr) {
        Intrinsics.checkNotNullParameter(encoding, "encoding");
        if (bArr == null) {
            return;
        }
        this.LIZ.onGetWsMsg(encoding, bArr, TraceStruct.getInstance());
    }

    public IMProxyClientImpl(IMSdkClient imSDKClient, C20435414qz pigeonExtendClient) {
        Intrinsics.checkNotNullParameter(imSDKClient, "imSDKClient");
        Intrinsics.checkNotNullParameter(pigeonExtendClient, "pigeonExtendClient");
        this.LIZ = imSDKClient;
        this.LIZIZ = pigeonExtendClient;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS872S0100000_41(this, BalanceExecutionNormalLow.ID));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS872S0100000_41(this, 161));
        this.LJ = new LinkedHashMap();
        this.LJFF = new LinkedHashMap();
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyClient
    public final void addMessage(IMProxyMessage imProxyMessage, IMProxyCallback<IMProxyMessage> callback) {
        Intrinsics.checkNotNullParameter(imProxyMessage, "imProxyMessage");
        Intrinsics.checkNotNullParameter(callback, "callback");
        IMessageUtils messageUtils = this.LIZ.getIIMUtilService().getMessageUtils();
        Intrinsics.checkNotNullParameter(messageUtils, "messageUtils");
        messageUtils.addMessage(((C20441514ry) imProxyMessage).LIZ, C1101110eeQ.LIZIZ(callback, AFLambdaS383S0000000_25.get$arr$(242)));
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyClient
    public final void sendMessage(IMProxyMessage imProxyMessage, IMProxyCallback<IMProxyMessage> callback) {
        Intrinsics.checkNotNullParameter(imProxyMessage, "imProxyMessage");
        Intrinsics.checkNotNullParameter(callback, "callback");
        IMessageUtils messageUtils = this.LIZ.getIIMUtilService().getMessageUtils();
        Intrinsics.checkNotNullParameter(messageUtils, "messageUtils");
        messageUtils.sendMessage(((C20441514ry) imProxyMessage).LIZ, null, C1101110eeQ.LIZIZ(callback, AFLambdaS383S0000000_25.get$arr$(245)));
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyClient
    public final void updateMessage(IMProxyMessage imProxyMessage, IMProxyCallback<IMProxyMessage> callback) {
        Intrinsics.checkNotNullParameter(imProxyMessage, "imProxyMessage");
        Intrinsics.checkNotNullParameter(callback, "callback");
        IMessageUtils messageUtils = this.LIZ.getIIMUtilService().getMessageUtils();
        Intrinsics.checkNotNullParameter(messageUtils, "messageUtils");
        messageUtils.updateMessage(((C20441514ry) imProxyMessage).LIZ, C1101110eeQ.LIZIZ(callback, AFLambdaS383S0000000_25.get$arr$(246)));
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyClient
    public final void LIZ(IMProxyMessage imProxyMessage, boolean z, C1099910ecU callback) {
        Intrinsics.checkNotNullParameter(imProxyMessage, "imProxyMessage");
        Intrinsics.checkNotNullParameter(callback, "callback");
        IMessageUtils messageUtils = this.LIZ.getIIMUtilService().getMessageUtils();
        Intrinsics.checkNotNullParameter(messageUtils, "messageUtils");
        messageUtils.updateLocalExt(((C20441514ry) imProxyMessage).LIZ, z, C1101110eeQ.LIZIZ(callback, AFLambdaS383S0000000_25.get$arr$(247)));
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyClient
    public final void LIZJ(IMProxyMessage imProxyMessage, boolean z, C1100740edp c1100740edp) {
        Intrinsics.checkNotNullParameter(imProxyMessage, "imProxyMessage");
        IMessageUtils messageUtils = this.LIZ.getIIMUtilService().getMessageUtils();
        Intrinsics.checkNotNullParameter(messageUtils, "messageUtils");
        messageUtils.v2(((C20441514ry) imProxyMessage).LIZ, z, C1101110eeQ.LIZIZ(c1100740edp, AFLambdaS383S0000000_25.get$arr$(243)));
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyClient
    public final IMProxyMessageModel createMessageModel(String conversationId, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        final IExtendMessageModel iExtendMessageModelCreateExtendMessageModel = this.LIZ.getIIMSdkModelService().createExtendMessageModel(conversationId, z, z2);
        Intrinsics.checkNotNullExpressionValue(iExtendMessageModelCreateExtendMessageModel, "createExtendMessageModel(...)");
        final IConversationListModel conversationListModel = this.LIZ.getIIMSdkModelService().getConversationListModel();
        Intrinsics.checkNotNullExpressionValue(conversationListModel, "getConversationListModel(...)");
        return new IMProxyMessageModel(iExtendMessageModelCreateExtendMessageModel, conversationListModel) { // from class: X.14qg
            public static final /* synthetic */ int LIZJ = 0;
            public final IExtendMessageModel LIZ;
            public final IConversationListModel LIZIZ;

            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessageModel
            public final void initMessageList() {
                this.LIZ.initMessageList();
            }

            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessageModel
            public final void loadNewerMessageList() {
                this.LIZ.loadNewerMessageList();
            }

            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessageModel
            public final void loadOlderMessageList() {
                this.LIZ.loadOlderMessageList();
            }

            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessageModel
            public final void resume() {
                this.LIZ.resume();
            }

            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessageModel
            public final void stop() {
                this.LIZ.stop();
            }

            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessageModel
            public final void unregister() {
                this.LIZ.unregister();
            }

            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessageModel
            public final IMProxyConversation getConversation() {
                Conversation conversation = this.LIZ.getConversation();
                if (conversation != null) {
                    return new IMProxyConversationImpl(conversation, new WeakReference(this.LIZIZ));
                }
                return null;
            }

            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessageModel
            public final void setPageLimit(int i) {
                this.LIZ.setPageLimit(i);
            }

            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessageModel
            public final void setUpMsgReadStatus(boolean z3) {
                this.LIZ.setupMsgReadStatus(z3);
            }

            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessageModel
            public final void LIZ(long j) {
                this.LIZ.T0(j, null, "AbsMessageDataSource#initMessageListByIndex");
            }

            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessageModel
            public final void LIZIZ(final C1100900ee5 listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                this.LIZ.registerP2PMessageObserver(new IP2PMessageObserver() { // from class: X.14qG
                    @Override // com.bytedance.im.core.model.IP2PMessageObserver
                    public final int supportP2PMsgType() {
                        return MessageType.MESSAGE_TYPE_ANY.getValue();
                    }

                    @Override // com.bytedance.im.core.model.IP2PMessageObserver
                    public final void onGetP2PMessage(int i, int i2, Message message) {
                        if (message == null) {
                            return;
                        }
                        listener.LIZ(i2, new C20441514ry(message));
                    }
                });
            }

            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessageModel
            public final void register(IMProxyMessageObserver listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                this.LIZ.register(new C1101210eea(listener), true);
            }

            {
                Intrinsics.checkNotNullParameter(iExtendMessageModelCreateExtendMessageModel, "messageModel");
                Intrinsics.checkNotNullParameter(conversationListModel, "convListModel");
                this.LIZ = iExtendMessageModelCreateExtendMessageModel;
                this.LIZIZ = conversationListModel;
            }

            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessageModel
            public final List<IMProxyMessage> initMessageFromMsgDao(String conversationId2, int i) {
                Intrinsics.checkNotNullParameter(conversationId2, "conversationId");
                List<Message> listInitMessageList = this.LIZIZ.initMessageList(conversationId2, i);
                if (listInitMessageList != null) {
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listInitMessageList, 10));
                    for (Message message : listInitMessageList) {
                        Intrinsics.checkNotNull(message);
                        arrayList.add(new C20441514ry(message));
                    }
                    return arrayList;
                }
                return CollectionsKt__CollectionsKt.emptyList();
            }
        };
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyClient
    public final void getMsgByServerId(long j, IMProxyConversation conversation, IMProxyCallback<IMProxyMessage> callback) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ.getIIMUtilService().getMessageUtils().getMsgByServerId(j, ((IMProxyConversationImpl) conversation).LIZ, C1101110eeQ.LIZIZ(callback, AFLambdaS383S0000000_25.get$arr$(241)));
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyClient
    public final void queryMessage(String clientMessageID, String conversationID, IMProxyCallback<IMProxyMessage> callback) {
        Intrinsics.checkNotNullParameter(clientMessageID, "clientMessageID");
        Intrinsics.checkNotNullParameter(conversationID, "conversationID");
        Intrinsics.checkNotNullParameter(callback, "callback");
        IMessageUtils messageUtils = this.LIZ.getIIMUtilService().getMessageUtils();
        Intrinsics.checkNotNullParameter(messageUtils, "messageUtils");
        messageUtils.queryMessage(clientMessageID, conversationID, C1101110eeQ.LIZIZ(callback, AFLambdaS383S0000000_25.get$arr$(244)));
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyClient
    public final void updateMessageLocalExtOnly(String clientMsgId, Map<String, String> localExt, IMProxyCallback<IMProxyMessage> callback) {
        Intrinsics.checkNotNullParameter(clientMsgId, "clientMsgId");
        Intrinsics.checkNotNullParameter(localExt, "localExt");
        Intrinsics.checkNotNullParameter(callback, "callback");
        IMessageUtils messageUtils = this.LIZ.getIIMUtilService().getMessageUtils();
        Intrinsics.checkNotNullParameter(messageUtils, "messageUtils");
        messageUtils.updateMessageLocalExtOnly(clientMsgId, localExt, C1101110eeQ.LIZIZ(callback, AFLambdaS383S0000000_25.get$arr$(248)));
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyClient
    public final void init(Context context, IMProxyOptions option, final IMProxyMonitor monitor) {
        Object objCreateFailure;
        Application application;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(option, "option");
        Intrinsics.checkNotNullParameter(monitor, "monitor");
        C20435414qz c20435414qz = this.LIZIZ;
        c20435414qz.getClass();
        c20435414qz.LIZIZ = monitor;
        c20435414qz.LIZJ = context;
        c20435414qz.LIZLLL = option;
        c20435414qz.LIZ.getIIMSdkDependencyInjectService().setSortOrderCalculator(new SortOrderCalculator() { // from class: X.14p2
            @Override // com.bytedance.im.core.client.SortOrderCalculator
            public final boolean needCalculate(Message message) {
                return true;
            }

            @Override // com.bytedance.im.core.client.SortOrderCalculator
            public final long calculate(Conversation conversation) {
                long jPow;
                long createdAt = -1;
                if (conversation == null) {
                    return -1L;
                }
                long draftTime = conversation.getDraftTime();
                Message lastMessage = conversation.getLastMessage();
                if (lastMessage != null) {
                    createdAt = lastMessage.getCreatedAt();
                }
                long jMax = Math.max(draftTime, createdAt);
                if (conversation.isStickTop()) {
                    jPow = (long) Math.pow(10.0d, 13.0d);
                } else {
                    jPow = 0;
                }
                return jMax + jPow;
            }
        });
        C20435514r0 c20435514r0 = (C20435514r0) c20435414qz.LJFF.getValue();
        Context context2 = c20435514r0.getContext();
        if (context2 != null) {
            Context applicationContext = context2.getApplicationContext();
            if ((applicationContext instanceof Application) && (application = (Application) applicationContext) != null) {
                application.registerActivityLifecycleCallbacks((C20434014ql) c20435514r0.LJI.getValue());
            }
            try {
                ((InterfaceC20439314rc) c20435514r0.LJFF.getValue()).LIZLLL(context2);
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.eco.pig.imc14.im.mul11.ims3.cli.app44", "oin", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
        }
        this.LIZ.getIIMSdkModelService().getConversationListModel().injectUnreadCountCalculator(new UnreadCountCalculator() { // from class: X.14ra
            @Override // com.bytedance.im.core.client.UnreadCountCalculator
            public final long calculateUnreadCount(Conversation conversation) {
                return 0L;
            }

            @Override // com.bytedance.im.core.client.UnreadCountCalculator
            public final boolean forceUpdateBizUnreadCount() {
                return true;
            }

            @Override // com.bytedance.im.core.client.UnreadCountCalculator
            public final boolean shouldShowNotify(Conversation conversation) {
                return false;
            }

            @Override // com.bytedance.im.core.client.UnreadCountCalculator
            public final void updateBizUnreadCountCallBack() {
            }
        });
        IIMSdkClient iIMSdkClient = this.LIZ;
        IMOptions iMOptions = ((C20403714ls) option).LIZ;
        Intrinsics.checkNotNullParameter(iMOptions, "<this>");
        iMOptions.enableMergePiegonIMCloudSdk = true;
        iMOptions.enableDistributeInboxTypeToGetReadInfo = true;
        iMOptions.isMonitorSampleBySDK = true;
        iMOptions.preloadConversationLimit = 50;
        iMOptions.initV2GetOpt = false;
        ContinueConfirmConfig continueConfirmConfig = new ContinueConfirmConfig();
        continueConfirmConfig.setEnableFilterContinueMsgList(false);
        iMOptions.continueConfirmConfig = continueConfirmConfig;
        iMOptions.recentVersionNeedSuffix = false;
        iMOptions.crashWhenCatchExceptionInLocalTest = false;
        iMOptions.useHandlerExecutorProp = UserPublishActiveness.INVALID_VALUE;
        iMOptions.enableStranger = false;
        iMOptions.reportDBMetricByTea = true;
        iMOptions.enableNewCmdProcessPipeline = ((Boolean) PigeonIMSdkEnableNewCmdProcessPipeline.LIZ.getValue()).booleanValue();
        iIMSdkClient.init(context, iMOptions, null, "pigeon_sdk_init", new IImSDKMonitor() { // from class: X.14Ty
            @Override // com.bytedance.im.core.dependency.IImSDKMonitor
            public final void monitorTeaEvent(String event, JSONObject data) {
                Intrinsics.checkNotNullParameter(event, "event");
                Intrinsics.checkNotNullParameter(data, "data");
                monitor.monitorTeaEvent(event, data);
            }

            @Override // com.bytedance.im.core.dependency.IImSDKMonitor
            public final void alogd(String tag, String msg, Throwable th2) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(msg, "msg");
                monitor.alogd(tag, msg, th2);
            }

            @Override // com.bytedance.im.core.dependency.IImSDKMonitor
            public final void alogi(String tag, String msg, Throwable th2) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(msg, "msg");
                monitor.alogi(tag, msg, th2);
            }
        });
    }
}
