package com.bytedance.ies.im.core.sdk;

import X.C0UNM;
import X.C1249350iVW;
import X.C1354600lFH;
import X.C1740710vI2;
import X.C1747000vSB;
import X.C1754610veS;
import X.C1856470yIk;
import X.C1858500yM1;
import X.C1858520yM3;
import X.C1858540yM5;
import X.C1858550yM6;
import X.C1866710yZG;
import X.C20429814q5;
import X.C20432514qW;
import X.C20432914qa;
import X.C20433614qh;
import X.C20436514rA;
import X.C20436914rE;
import X.C20437714rM;
import X.C20437814rN;
import X.C20437914rO;
import X.C20440214rl;
import X.C20440614rp;
import X.C208700kU;
import X.C395901Za;
import X.C532280KnP;
import X.InterfaceC20352914dg;
import X.InterfaceC20412614nJ;
import X.InterfaceC20413014nN;
import X.InterfaceC20422614ov;
import X.InterfaceC20440314rm;
import X.InterfaceC20452714tm;
import Y.AConsumerS106S0100000_19;
import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.concurrent.ThreadPlus;
import com.bytedance.common.wschannel.WsChannelSdk;
import com.bytedance.common.wschannel.model.WsChannelMsg;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.im.core.api.account.AccountChangeType;
import com.bytedance.ies.im.core.api.def.PlatformEnum$IMBizScene;
import com.bytedance.ies.im.core.api.exp.EventSampleRate;
import com.bytedance.ies.im.core.api.exp.IMServiceInitOptAB;
import com.bytedance.ies.im.core.client.LiveConsultBoxModelImpl;
import com.bytedance.ies.im.core.client.LiveUserBoxModelImpl;
import com.bytedance.ies.im.core.client.StrangerBoxModelImpl;
import com.bytedance.ies.im.core.core.GlobalCommandMsgObserver;
import com.bytedance.ies.im.core.core.GlobalMsgObserver;
import com.bytedance.ies.im.core.core.GlobalP2PMsgObserver;
import com.bytedance.ies.im.core.core.TokenManager;
import com.bytedance.ies.im.core.exp.ImSdkReuseImSdkClientExperiment;
import com.bytedance.ies.im.core.opt.SDKConversationNotLoadBugFixer;
import com.bytedance.ies.im.core.opt.SDKMessagePuller;
import com.bytedance.ies.im.core.opt.SDKRetryConfigExperiment;
import com.bytedance.ies.im.core.sdk.SDKManager;
import com.bytedance.ies.im.core.send.ConversationQueue;
import com.bytedance.ies.im.core.send.MessageQueue;
import com.bytedance.ies.im.core.send.MessageSender;
import com.bytedance.ies.im.core.service.ServiceProvider;
import com.bytedance.ies.im.core.utils.ThreadUtils;
import com.bytedance.ies.im.core.ws.WsBridge;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.client.IMOptions;
import com.bytedance.im.core.client.IMSdkTraceConfig;
import com.bytedance.im.core.client.IRequestTimestampListener;
import com.bytedance.im.core.client.LogEliminator;
import com.bytedance.im.core.client.ReportDBInfoConfig;
import com.bytedance.im.core.client.ReportTaskInfoConfig;
import com.bytedance.im.core.client.mi.IIMSdkClient;
import com.bytedance.im.core.client.mi.IIMSdkDependencyInjectService;
import com.bytedance.im.core.client.mi.IMSdkClientCreator;
import com.bytedance.im.core.dependency.IImSDKMonitor;
import com.bytedance.im.core.dependency.IStaticDependency;
import com.bytedance.im.core.init.InitConfig;
import com.bytedance.im.core.internal.utils.IGsonDepend;
import com.bytedance.im.core.mi.IMSdkClient;
import com.bytedance.im.core.model.IConversationListModel;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.PreAsyncInfo;
import com.bytedance.im.core.model.RequestTimestampModel;
import com.bytedance.im.core.model.TraceStruct;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.utils.DelayTask;
import com.bytedance.im.core.utils.IImHandler;
import com.bytedance.im.core.utils.ImsdkModuleTag;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttnet.TTNetInit;
import com.google.gson.Gson;
import com.im.platform.PlatformAbility;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.sdk.iescore.client.ClientBridgeImpl;
import com.ss.android.ugc.aweme.im.sdk.iescore.depend.CommonDependImpl$getBusinessDepend$1;
import com.ss.android.ugc.aweme.im.sdk.iescore.depend.NetworkDependImpl;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.verify.CommonCheckMsg;
import com.ss.android.ugc.aweme.im.sdk.verify.RealNameManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.AFLambdaS399S0000000_41;
import kotlin.jvm.internal.ALambdaS217S1100000_41;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.ALambdaS92S1000000_41;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class SDKManager implements InterfaceC20452714tm, InterfaceC20440314rm, InterfaceC20352914dg {
    public static volatile int c;
    public static boolean d;
    public static boolean e;
    public static volatile boolean g;
    public static volatile boolean j;
    public static IIMSdkClient o;
    public static final SDKManager a = new SDKManager();
    public static volatile InitState b = InitState.DEFAULT;
    public static final AtomicBoolean f = new AtomicBoolean(false);
    public static boolean h = true;
    public static volatile boolean i = true;
    public static final Lazy k = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(90));
    public static final Lazy l = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(58));

    /* renamed from: m, reason: collision with root package name */
    public static final Lazy f7595m = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(57));
    public static long n = -1;
    public static final Lazy p = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(126));

    public static List LJI() {
        return (List) l.getValue();
    }

    public static void LJIILL() {
        Lazy<ScheduledThreadPoolExecutor> lazy = ThreadUtils.LIZ;
        C1249350iVW.LIZ(AFLambdaS339S0000000_41.get$arr$(56));
    }

    public final void LIZIZ() {
        Lazy<ScheduledThreadPoolExecutor> lazy = ThreadUtils.LIZ;
        C1249350iVW.LIZ(AFLambdaS339S0000000_41.get$arr$(55));
    }

    public static IIMSdkClient LJIILIIL() throws NumberFormatException {
        if (ImSdkReuseImSdkClientExperiment.INSTANCE.isEnable()) {
            long j2 = Long.parseLong(C20437814rN.LIZ().LIZLLL());
            Lazy lazy = p;
            IIMSdkClient iIMSdkClient = (IIMSdkClient) ((ConcurrentHashMap) lazy.getValue()).get(Long.valueOf(j2));
            if (iIMSdkClient == null) {
                IMSdkClient iMSdkClientLJFF = LJFF();
                ((ConcurrentHashMap) lazy.getValue()).put(Long.valueOf(j2), iMSdkClientLJFF);
                return iMSdkClientLJFF;
            }
            return iIMSdkClient;
        }
        return LJFF();
    }

    public static IMSdkClient LJFF() {
        InitConfig.Builder builder = new InitConfig.Builder(InitConfig.Bid.DOUYIN);
        C20437814rN.LJI();
        C20437814rN.LJI();
        builder.setIsDebugOrLocalTest(false);
        C20437814rN.LJI();
        builder.LJFF = ToolUtils.isMainProcess(C1740710vI2.LIZJ());
        builder.LIZLLL = new IImSDKMonitor() { // from class: X.14r8
            @Override // com.bytedance.im.core.dependency.IImSDKMonitor
            public final void alogd(String tag, String msg, Throwable th) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(msg, "msg");
            }

            @Override // com.bytedance.im.core.dependency.IImSDKMonitor
            public final void monitorTeaEvent(String event, JSONObject data) {
                Intrinsics.checkNotNullParameter(event, "event");
                Intrinsics.checkNotNullParameter(data, "data");
                C20437714rM.LIZ.LJ(event, data);
            }

            @Override // com.bytedance.im.core.dependency.IImSDKMonitor
            public final void alogi(String tag, String msg, Throwable th) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(msg, "msg");
                C20437714rM.LJII(tag, msg, th);
            }
        };
        builder.LJI = new InterfaceC20412614nJ() { // from class: X.01Hg
            @Override // X.InterfaceC20412614nJ
            public final String getStringValue() {
                String stringValue = SettingsManager.getInstance().getStringValue("im_un_read_group_owner_msg_fallback_setting", "");
                Intrinsics.checkNotNull(stringValue);
                return stringValue;
            }

            @Override // X.InterfaceC20412614nJ
            public final double LIZIZ(double d2) {
                return SettingsManager.getInstance().getDoubleValue("im_pull_user_msg_sampling", d2);
            }

            @Override // X.InterfaceC20412614nJ
            public final long LIZ(long j2, String key) {
                Intrinsics.checkNotNullParameter(key, "key");
                return SettingsManager.getInstance().getLongValue(key, j2);
            }

            @Override // X.InterfaceC20412614nJ
            public final int LIZJ(int i2, String key, boolean z) {
                Intrinsics.checkNotNullParameter(key, "key");
                if (z) {
                    return SettingsManager.getInstance().getIntValue(key, i2);
                }
                return ABManager.getInstance().getIntValue(true, key, 1, i2);
            }

            @Override // X.InterfaceC20412614nJ
            public final boolean getBooleanValue(String key, boolean z, boolean z2) {
                Intrinsics.checkNotNullParameter(key, "key");
                if (z2) {
                    return SettingsManager.getInstance().getBooleanValue(key, z);
                }
                return ABManager.getInstance().getBooleanValue(true, key, 1, z);
            }

            @Override // X.InterfaceC20412614nJ
            public final Object getValue(String key, Object obj, boolean z) {
                Intrinsics.checkNotNullParameter(key, "key");
                if (z) {
                    SettingsManager settingsManager = SettingsManager.getInstance();
                    Intrinsics.checkNotNull(obj);
                    return settingsManager.getValue(key, obj.getClass());
                }
                ABManager aBManager = ABManager.getInstance();
                Intrinsics.checkNotNull(obj);
                return aBManager.getValue(true, key, 1, obj.getClass());
            }
        };
        C20437814rN.LJI();
        Context context = C1740710vI2.LIZJ();
        Intrinsics.checkNotNullParameter(context, "context");
        builder.LJII = context;
        SDKBridge bridge = SDKBridge.LIZ;
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        builder.LJIIIIZZ = bridge;
        return new IMSdkClient(builder.build());
    }

    static {
        C1754610veS.LIZ("start instance imsdk client");
        IMSdkClientCreator.injectStaticDependency(new IStaticDependency() { // from class: X.14rI
            @Override // com.bytedance.im.core.dependency.IStaticDependency
            public final IGsonDepend getGsonDependency() {
                return new IGsonDepend() { // from class: X.14rJ
                    @Override // com.bytedance.im.core.internal.utils.IGsonDepend
                    public final Gson getGson() {
                        C20437814rN.LJFF().getHostUtils();
                        return C20348514cy.LIZ.getGson();
                    }
                };
            }
        });
        o = LJIILIIL();
        PlatformAbility.LIZIZ.getApplication().LIZIZ(false).observeOn(Schedulers.io()).subscribe(new AConsumerS106S0100000_19((Function1) AFLambdaS399S0000000_41.get$arr$(14), 26));
    }

    public final void LJIILLIIL() {
        Lazy lazy = ServiceProvider.LIZ;
        lazy.getValue().getClass();
        StrangerBoxModelImpl strangerBoxModelImpl = StrangerBoxModelImpl.b;
        strangerBoxModelImpl.getClass();
        C20433614qh.LJIJJ().A2();
        C20437814rN.LJ();
        NetworkDependImpl networkDependImpl = NetworkDependImpl.LIZ;
        networkDependImpl.LJ(strangerBoxModelImpl);
        C20432514qW c20432514qW = C20432914qa.LIZ;
        c20432514qW.getClass();
        C20433614qh.LJIJ().LLJZIJLIL(c20432514qW);
        C20433614qh.LJIJ().R1(c20432514qW);
        C532280KnP c532280KnP = C532280KnP.LIZIZ;
        C20433614qh.LJIJ().R1(c532280KnP);
        LiveUserBoxModelImpl.LIZIZ.getClass();
        C20433614qh.LJIILLIIL().LLFFF((C1858550yM6) LiveUserBoxModelImpl.LJ.getValue());
        C20433614qh.LJIILLIIL().LJLLLL((C1858540yM5) LiveUserBoxModelImpl.LJFF.getValue());
        LiveConsultBoxModelImpl.LIZIZ.getClass();
        C20433614qh.LJIILL().q((C1858520yM3) LiveConsultBoxModelImpl.LJ.getValue());
        C20433614qh.LJIILL().l2((C1858500yM1) LiveConsultBoxModelImpl.LJFF.getValue());
        if (!ImSdkReuseImSdkClientExperiment.INSTANCE.isEnable()) {
            o.release();
        }
        C1754610veS.LIZ("release last imsdk client end");
        synchronized (this) {
            b = InitState.DEFAULT;
            C1754610veS.LIZ("reset init state to default");
        }
        o = LJIILIIL();
        C1754610veS.LIZ("new imsdk client end");
        IIMSdkClient iIMSdkClient = o;
        C20437814rN.LJI();
        iIMSdkClient.preInit(C1740710vI2.LIZJ(), SDKBridge.LIZ, "new_instance");
        lazy.getValue().getClass();
        C20433614qh.LJIJJ().U2(strangerBoxModelImpl);
        C20437814rN.LJ();
        networkDependImpl.LIZ(strangerBoxModelImpl);
        C20433614qh.LJIJ().LLLLLJIL(c20432514qW);
        C20433614qh.LJIJ().W2(c20432514qW);
        C20433614qh.LJIJ().W2(c532280KnP);
        C1754610veS.LIZ("after new imsdk client");
    }

    public static void LJIIL() {
        C20437814rN.LIZLLL();
        C20437914rO c20437914rO = C20437914rO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("session_list logoutSDK: ");
        sb.append(C20437814rN.LIZ().LIZLLL());
        sb.append(", ");
        sb.append(TokenManager.r.LJIIIZ());
        sb.append(", ");
        sb.append(C20437814rN.LIZ().LJ());
        sb.append(", ");
        sb.append(c);
        sb.append(C20433614qh.LJJ());
        sb.append(", ");
        c20437914rO.LIZJ("SDKManager", StringBuilderCache.release(sb));
        c = 0;
        synchronized (LJI()) {
            C20437814rN.LIZLLL();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("tasksAfterReady clear all task:");
            sb2.append(LJI().size());
            c20437914rO.LIZJ("SDKManager", StringBuilderCache.release(sb2));
            LJI().clear();
            QmiHandler.removeCallbacksAndMessages2((Handler) k.getValue(), null);
        }
        if (!C20433614qh.LJJ()) {
            return;
        }
        SDKConversationNotLoadBugFixer.LIZ("onLogout");
        QmiHandler.removeCallbacksAndMessages2((Handler) SDKConversationNotLoadBugFixer.LIZ.getValue(), null);
        C20437814rN.LIZLLL();
        c20437914rO.LIZJ("SDKManager", C20436514rA.LIZ());
        C20437814rN.LIZLLL();
        c20437914rO.LIZJ("SDKManager", "session_list logoutSDK real");
        Lazy lazy = MessageSender.LIZ;
        C20437814rN.LIZLLL();
        c20437914rO.LIZIZ("MsgSender", "onSDKLogout");
        ConversationQueue conversationQueue = (ConversationQueue) MessageSender.LIZIZ.getValue();
        conversationQueue.getClass();
        C20437814rN.LIZLLL();
        c20437914rO.LIZJ("MsgSender_CQ", "clear");
        conversationQueue.LJ().clear();
        MessageQueue messageQueue = (MessageQueue) MessageSender.LIZ.getValue();
        messageQueue.getClass();
        C20437814rN.LIZLLL();
        c20437914rO.LIZJ("MsgSender_MQ", "clear");
        ((Map) messageQueue.r.getValue()).clear();
        o.logout("SdkManager_logoutSDK");
        if (IMServiceInitOptAB.LIZ()) {
            C20437814rN.LIZIZ();
            ClientBridgeImpl.LIZ.LIZJ();
        } else {
            C20437814rN.LIZIZ();
            ClientBridgeImpl.LIZ.LJII(AFLambdaS399S0000000_41.get$arr$(15));
        }
        C20437814rN.LIZLLL();
        c20437914rO.LIZJ("SDKManager", "logoutSDK finish");
    }

    @Override // X.InterfaceC20352914dg
    public void onLogConnectEvent(String str) {
        C1856470yIk.onLogConnectEvent(this, str);
    }

    @Override // X.InterfaceC20352914dg
    public final void LJIIJJI(C1354600lFH stateInfo) {
        Intrinsics.checkNotNullParameter(stateInfo, "stateInfo");
    }

    public static void LJIILJJIL(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("receive msg ability open from: ");
        sb.append(from);
        sb.append(" closeReceiveMsg: ");
        sb.append(g);
        C1754610veS.LIZ(StringBuilderCache.release(sb));
        if (C395901Za.LIZ(from) && g) {
            g = false;
            if (!Intrinsics.areEqual(from, "enter_session_list")) {
                SDKMessagePuller.LIZ.LIZLLL(4, "resume receive msg");
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("receive msg ability open from: ");
            sb2.append(from);
            sb2.append(" closeReceiveMsg: ");
            sb2.append(g);
            C1754610veS.LIZ(StringBuilderCache.release(sb2));
        }
    }

    public final void LIZJ(PlatformEnum$IMBizScene platformEnum$IMBizScene) {
        C20437814rN.LIZLLL();
        C20437914rO c20437914rO = C20437914rO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ensure: ");
        sb.append(b);
        sb.append(", ");
        sb.append(c);
        sb.append(", ");
        sb.append(C20433614qh.LJJ());
        c20437914rO.LIZJ("SDKManager", StringBuilderCache.release(sb));
        if (platformEnum$IMBizScene == PlatformEnum$IMBizScene.ENTER_CHAT_ROOM) {
            LJIILJJIL("enter_chat_room");
        }
        IMEnum.LoginSdkSource loginSdkSource = IMEnum.LoginSdkSource.INTERNAL;
        LJII("ensure", loginSdkSource);
        if (c != 1 && !C20433614qh.LJJ() && !f.get()) {
            LJIIIZ("ensure", loginSdkSource);
        }
    }

    public static void LIZLLL(final DelayTask delayTask) {
        Intrinsics.checkNotNullParameter(delayTask, "delayTask");
        if (!C20437814rN.LIZ().LJ()) {
            C20437814rN.LIZLLL();
            C20437914rO c20437914rO = C20437914rO.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("executeAfterReady, account not login: ");
            sb.append(delayTask.LIZ);
            c20437914rO.LIZIZ("SDKManager", StringBuilderCache.release(sb));
            return;
        }
        if (C20433614qh.LJJ()) {
            C20437814rN.LIZLLL();
            C20437914rO c20437914rO2 = C20437914rO.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("executeAfterReady, run immediately: ");
            sb2.append(delayTask.LIZ);
            c20437914rO2.LIZIZ("SDKManager", StringBuilderCache.release(sb2));
            o.getIIMUtilService().getExecutor(delayTask).execute(delayTask.LIZIZ);
            return;
        }
        synchronized (LJI()) {
            C20437814rN.LIZLLL();
            C20437914rO c20437914rO3 = C20437914rO.LIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("executeAfterReady, add to pool: ");
            sb3.append(delayTask.LIZ);
            c20437914rO3.LIZIZ("SDKManager", StringBuilderCache.release(sb3));
            ((Handler) k.getValue()).postDelayed(new Runnable() { // from class: X.14rD
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    SDKManager sDKManager = SDKManager.a;
                    SDKManager.LJI().remove(delayTask);
                }
            }, delayTask.LIZJ);
            LJI().add(delayTask);
        }
    }

    public final void LJIIIIZZ(IMEnum.LoginSdkSource loginSdkSource) {
        C20437814rN.LJI();
        Context contextLIZJ = C1740710vI2.LIZJ();
        C20437814rN.LIZLLL();
        C20437914rO c20437914rO = C20437914rO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("session_list init: ");
        sb.append(b);
        sb.append(", ");
        sb.append(C20437814rN.LIZ().LJ());
        sb.append(", ");
        sb.append(C20437814rN.LIZ().LIZLLL());
        sb.append(", ");
        sb.append(contextLIZJ);
        c20437914rO.LIZJ("SDKManager", StringBuilderCache.release(sb));
        int i2 = C0UNM.LIZ[b.ordinal()];
        if (i2 != 1 && i2 != 2) {
            if (i2 == 3) {
                b = InitState.INIT_START;
                TokenManager.r.getClass();
                Intrinsics.checkNotNullParameter(this, "callback");
                ((CopyOnWriteArraySet) TokenManager.w.getValue()).add(this);
                WsBridge.a.LJFF(this);
                o.getIIMSdkDependencyInjectService().registerGlobal(GlobalMsgObserver.a);
                o.getIIMSdkDependencyInjectService().registerGlobalP2PMessageObserver(GlobalP2PMsgObserver.a);
                o.getIIMSdkDependencyInjectService().registerGlobalCommandMessageObserver(GlobalCommandMsgObserver.LIZ);
                IIMSdkDependencyInjectService iIMSdkDependencyInjectService = o.getIIMSdkDependencyInjectService();
                C20437814rN.LIZJ();
                iIMSdkDependencyInjectService.registerGlobalHandlerErrorCallback(new InterfaceC20413014nN() { // from class: X.0yJZ
                    @Override // X.InterfaceC20413014nN
                    public final void LIZ(int i3, IMError iMError) {
                        Integer numValueOf;
                        RealNameManager.LIZ.getClass();
                        if (RealNameManager.LIZLLL.contains(Integer.valueOf(i3)) && iMError != null) {
                            if (i3 == IMCMD.UPDATE_GROUP.getValue()) {
                                RealNameManager.LIZIZ(Integer.valueOf(iMError.getStatus()));
                                return;
                            }
                            String checkMsg = iMError.getCheckMsg();
                            if (checkMsg == null || !C1748690vUu.LIZ(checkMsg)) {
                                return;
                            }
                            CommonCheckMsg commonCheckMsg = (CommonCheckMsg) GsonUtil.LJ(CommonCheckMsg.class, iMError.getCheckMsg());
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("process checkMsg:");
                            sb2.append(commonCheckMsg);
                            IMLog.i("RealNameManager", StringBuilderCache.release(sb2));
                            if (commonCheckMsg != null) {
                                numValueOf = Integer.valueOf(commonCheckMsg.getStatusCode());
                            } else {
                                numValueOf = null;
                            }
                            RealNameManager.LIZIZ(numValueOf);
                        }
                    }
                });
                IIMSdkDependencyInjectService iIMSdkDependencyInjectService2 = o.getIIMSdkDependencyInjectService();
                C20437814rN.LIZJ();
                iIMSdkDependencyInjectService2.injectBusinessDepend(new CommonDependImpl$getBusinessDepend$1());
                IIMSdkClient iIMSdkClient = o;
                C1754610veS.LIZIZ("IMOptionsProvider", "buildSdkOptions start");
                long jCurrentTimeMillis = System.currentTimeMillis();
                IMOptions iMOptions = new IMOptions();
                C20437814rN.LJI();
                C20437814rN.LIZIZ();
                C20436914rE c20436914rELJIJ = ClientBridgeImpl.LIZ.LJIJ();
                iMOptions.isResetLocalData = c20436914rELJIJ.LIZJ;
                iMOptions.authType = c20436914rELJIJ.LJ.ordinal();
                iMOptions.enableLiveConsult = c20436914rELJIJ.LIZLLL;
                iMOptions.preloadConversationLimit = c20436914rELJIJ.LIZIZ;
                iMOptions.versionCode = (int) C1740710vI2.LIZLLL();
                PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                iMOptions.channel = platformAbility.getApplication().getChannel();
                iMOptions.traceImTask = false;
                iMOptions.debuggable = false;
                platformAbility.getHostEnv().LJ();
                iMOptions.httpHost = "https://imapi.snssdk.com/";
                iMOptions.logMode = 2;
                iMOptions.httpDataMode = 1;
                iMOptions.maxConversation = 1000;
                iMOptions.updateTimeWhenStickTop = true;
                iMOptions.optOfflineMsgPullCost = true;
                iMOptions.sendIgnoreTicket = true;
                iMOptions.isAllowReBuildMsgDb = false;
                iMOptions.allowDBReconstructExp = true;
                iMOptions.logPrivacy = true;
                iMOptions.privacySettingOptExpVal = 1;
                iMOptions.initInboxType = new int[]{1};
                iMOptions.supportInboxType = new int[]{0, 2};
                iMOptions.queryOnlyOnceWhenBuildMsgList = true;
                iMOptions.stickTopByLastMsgTime = true;
                iMOptions.msgListMemMaxSize = -1;
                iMOptions.loadHistoryMsgUseSendExecutor = false;
                iMOptions.groupMemberOpt = true;
                iMOptions.strangerModelRequestMoreOpt = true;
                C20437814rN.LJI();
                C20437814rN.LJI();
                iMOptions.monitorExceptionByBiz = false;
                iMOptions.sendMsgFallbackPush = true;
                iMOptions.enableWal = true;
                ReportDBInfoConfig reportDBInfoConfig = new ReportDBInfoConfig();
                reportDBInfoConfig.enable = 1;
                iMOptions.reportDBInfoConfig = reportDBInfoConfig;
                iMOptions.reportDBMetricByTea = true;
                iMOptions.retryDelConMode = 1;
                iMOptions.delConversationJudgeIndex = true;
                iMOptions.useHandlerExecutorProp = UserPublishActiveness.INVALID_VALUE;
                iMOptions.autoRetrySend = true;
                iMOptions.autoRetryTimeoutMs = 43200000L;
                iMOptions.markReadOnline = true;
                iMOptions.markReadFastOnline = true;
                iMOptions.preRepair = true;
                iMOptions.serializeExtOpt = true;
                iMOptions.adjustConversationCheck = true;
                iMOptions.optRecentLinkIntegrity = true;
                iMOptions.optLoadOlder = true;
                iMOptions.aggressiveConversationCache = true;
                iMOptions.reconstructDBErrorRetryTimes = 4;
                iMOptions.threadNum = 50;
                iMOptions.commitLimit = 50;
                iMOptions.commitErrorLimit = 50;
                iMOptions.enableOptMarkRead = true;
                iMOptions.enableRequestAsync = true;
                iMOptions.clearTaskCallback = true;
                iMOptions.enableNotDisplayConversation = true;
                iMOptions.logOpen = false;
                iMOptions.crashWhenCatchExceptionInLocalTest = false;
                iMOptions.enableMarkRetryInfo = true;
                iMOptions.appStartTime = n;
                iMOptions.isProblemLeftTagOpen = false;
                iMOptions.retryConfig = SDKRetryConfigExperiment.INSTANCE.getValue();
                iMOptions.getUserMsgOptConfig.LIZJ();
                iMOptions.checkConvPages = 1;
                ReportTaskInfoConfig reportTaskInfoConfig = new ReportTaskInfoConfig();
                reportTaskInfoConfig.enable = 1;
                reportTaskInfoConfig.timeoutDurationMs = 30000L;
                reportTaskInfoConfig.executeTooLongMs = 30000L;
                reportTaskInfoConfig.callbackTooLongMs = 5000L;
                iMOptions.reportTaskInfoConfig = reportTaskInfoConfig;
                IMSdkTraceConfig iMSdkTraceConfig = new IMSdkTraceConfig();
                iMSdkTraceConfig.enableNetworkTrace = true;
                iMSdkTraceConfig.logCmdUsage = true;
                iMSdkTraceConfig.enableCrash = false;
                iMOptions.imSdkTraceConfig = iMSdkTraceConfig;
                iMOptions.optConfig = IMServiceInitOptAB.LIZIZ();
                iMOptions.initOptionsCost = System.currentTimeMillis() - jCurrentTimeMillis;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("build im options cost ");
                sb2.append(iMOptions.initOptionsCost);
                C1754610veS.LIZIZ("IMOptionsProvider", StringBuilderCache.release(sb2));
                iIMSdkClient.init(contextLIZJ, iMOptions, SDKBridge.LIZ, "initInner", null);
                if (!j) {
                    j = true;
                    Lazy lazy = f7595m;
                    synchronized (lazy.getValue()) {
                        QmiHandler.removeCallbacksAndMessages2((Handler) k.getValue(), null);
                        for (DelayTask delayTask : (List) lazy.getValue()) {
                            C20437814rN.LIZLLL();
                            C20437914rO c20437914rO2 = C20437914rO.LIZ;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("tasksAfterInit execute ");
                            sb3.append(delayTask.LIZ);
                            c20437914rO2.LIZJ("SDKManager", StringBuilderCache.release(sb3));
                            o.getIIMUtilService().getExecutor(delayTask).execute(delayTask.LIZIZ);
                        }
                    }
                }
                o.getIIMSdkDependencyInjectService().setLogReporter(new InterfaceC20422614ov() { // from class: X.14r9
                    @Override // X.InterfaceC20422614ov
                    public final void LIZ(JSONObject jSONObject) {
                        C20437814rN.LIZLLL();
                        C20437914rO c20437914rO3 = C20437914rO.LIZ;
                        Intrinsics.checkNotNull("sdk_enter_chat");
                        c20437914rO3.LIZLLL("sdk_enter_chat", jSONObject);
                    }
                });
                C1747000vSB c1747000vSB = C1747000vSB.b;
                IIMSdkClient client = o;
                c1747000vSB.getClass();
                Intrinsics.checkNotNullParameter(client, "client");
                C20437814rN.LIZLLL();
                C20437914rO.LIZ.LIZJ("TimeSyncService", "syncTimeInit success!");
                if (IMServiceInitOptAB.LIZ()) {
                    client.getIIMSdkDependencyInjectService().setRequestTimestampListener(new IRequestTimestampListener() { // from class: X.14qm
                        @Override // com.bytedance.im.core.client.IRequestTimestampListener
                        public final void onUpdate(RequestTimestampModel requestTimestampModel) {
                            C1747000vSB c1747000vSB2 = C1747000vSB.b;
                            c1747000vSB2.getClass();
                            IImHandler iImHandlerB3 = C20433614qh.LJII().b3(c1747000vSB2);
                            Intrinsics.checkNotNullExpressionValue(iImHandlerB3, "getWorkHandler(...)");
                            if (iImHandlerB3.hasMessages(19970116)) {
                                C20437814rN.LIZLLL();
                                C20437914rO c20437914rO3 = C20437914rO.LIZ;
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("already has this message in process,we shouldn't do it again!cmd:");
                                sb4.append(requestTimestampModel.cmd);
                                c20437914rO3.LIZJ("TimeSyncService", StringBuilderCache.release(sb4));
                                return;
                            }
                            Message messageObtain = Message.obtain();
                            messageObtain.what = 19970116;
                            messageObtain.obj = requestTimestampModel;
                            iImHandlerB3.sendMessageDelayed(messageObtain, 5000L);
                        }
                    });
                } else {
                    final IImHandler iImHandlerB3 = C20433614qh.LJII().b3(c1747000vSB);
                    Intrinsics.checkNotNullExpressionValue(iImHandlerB3, "getWorkHandler(...)");
                    client.getIIMSdkDependencyInjectService().setRequestTimestampListener(new IRequestTimestampListener() { // from class: X.14qx
                        @Override // com.bytedance.im.core.client.IRequestTimestampListener
                        public final void onUpdate(RequestTimestampModel requestTimestampModel) {
                            if (iImHandlerB3.hasMessages(19970116)) {
                                C20437814rN.LIZLLL();
                                C20437914rO c20437914rO3 = C20437914rO.LIZ;
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("already has this message in process,we shouldn't do it again!cmd:");
                                sb4.append(requestTimestampModel.cmd);
                                c20437914rO3.LIZJ("TimeSyncService", StringBuilderCache.release(sb4));
                                return;
                            }
                            IImHandler iImHandler = iImHandlerB3;
                            Message messageObtain = Message.obtain();
                            messageObtain.what = 19970116;
                            messageObtain.obj = requestTimestampModel;
                            iImHandler.sendMessageDelayed(messageObtain, 5000L);
                        }
                    });
                }
                b = InitState.INIT_END;
                o.getIIMSdkDependencyInjectService().setLogEliminator(new LogEliminator() { // from class: X.14mm
                    @Override // com.bytedance.im.core.client.LogEliminator
                    public final boolean eliminateLog(Integer num) {
                        int value = IMCMD.REPORT_CLIENT_METRICS.getValue();
                        if (num == null || num.intValue() != value) {
                            int value2 = IMCMD.GET_CONVERSATION_PARTICIPANTS_READ_INDEX_V3.getValue();
                            if (num != null && num.intValue() == value2) {
                                return true;
                            }
                            return false;
                        }
                        return true;
                    }
                });
                o.getIIMSdkDependencyInjectService().setImMonitor(C20437714rM.LIZ);
                LJIIIZ("initEnd", loginSdkSource);
                if (!IMServiceInitOptAB.LIZ() || !i) {
                    ServiceProvider.LIZ.getValue().getClass();
                    LiveUserBoxModelImpl.LIZIZ.getClass();
                    C20433614qh.LJIILLIIL().LLLFF((C1858550yM6) LiveUserBoxModelImpl.LJ.getValue());
                    C20433614qh.LJIILLIIL().P0((C1858540yM5) LiveUserBoxModelImpl.LJFF.getValue());
                    LiveConsultBoxModelImpl.LIZIZ.getClass();
                    C20433614qh.LJIILL().n1((C1858520yM3) LiveConsultBoxModelImpl.LJ.getValue());
                    C20433614qh.LJIILL().a((C1858500yM1) LiveConsultBoxModelImpl.LJFF.getValue());
                }
                i = false;
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        C20437814rN.LIZLLL();
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("no need to init,currentState:");
        sb4.append(b);
        c20437914rO.LIZJ("SDKManager", StringBuilderCache.release(sb4));
    }

    public static void LJIIIZ(String str, IMEnum.LoginSdkSource loginSdkSource) {
        Lazy<ScheduledThreadPoolExecutor> lazy = ThreadUtils.LIZ;
        C1249350iVW.LIZ(new ALambdaS217S1100000_41(str, loginSdkSource, 2));
    }

    @Override // X.InterfaceC20440314rm
    public final void LIZ(final String str, final String str2) {
        Lazy<ScheduledThreadPoolExecutor> lazy = ThreadUtils.LIZ;
        C1249350iVW.LIZ(new Function0<Unit>() { // from class: com.bytedance.ies.im.core.sdk.SDKManager$onTokenChanged$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                C20437814rN.LIZLLL();
                C20437914rO c20437914rO = C20437914rO.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onTokenChanged: ");
                sb.append(str);
                sb.append(", ");
                sb.append(str2);
                sb.append(", ");
                SDKManager sDKManager = SDKManager.a;
                sb.append(C20433614qh.LJJ());
                c20437914rO.LIZJ("SDKManager", StringBuilderCache.release(sb));
                String str3 = str2;
                if (str3 != null && str3.length() != 0) {
                    C20437814rN.LIZLLL();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("rebuild im client ");
                    sb2.append(C20433614qh.LJJ());
                    c20437914rO.LIZJ("SDKManager", StringBuilderCache.release(sb2));
                    if (C20433614qh.LJJ()) {
                        C20437814rN.LIZLLL();
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("refreshSDKToken: ");
                        sb3.append(TokenManager.r.LJIIIZ());
                        c20437914rO.LIZJ("SDKManager", StringBuilderCache.release(sb3));
                        SDKMessagePuller sDKMessagePuller = SDKMessagePuller.LIZ;
                        sDKMessagePuller.getClass();
                        C20437814rN.LIZLLL();
                        C20429814q5.LIZ(c20437914rO, ImsdkModuleTag.PullUserMsg, "tokenPullMessage");
                        if (sDKMessagePuller.LIZ(5000, 6, "tokenPullMessage")) {
                            C20437814rN.LIZLLL();
                            c20437914rO.LIZJ("SDKMessagePuller", "tokenPullMessage real");
                            SDKMessagePuller.LIZJ = SystemClock.uptimeMillis();
                            SDKManager.o.refreshToken();
                        }
                    } else {
                        SDKManager.LJIIIZ("tokenChanged", IMEnum.LoginSdkSource.TOKEN_CHANGE);
                    }
                    SDKManager.f.set(false);
                } else if (C20433614qh.LJJ()) {
                    SDKManager.LJIIL();
                }
                return Unit.INSTANCE;
            }
        });
    }

    @Override // X.InterfaceC20452714tm
    public final void onAccountChange(final AccountChangeType type, final C20440214rl c20440214rl) {
        String str;
        Intrinsics.checkNotNullParameter(type, "type");
        if (type == AccountChangeType.SWITCH) {
            C20440614rp.LIZ = SystemClock.uptimeMillis();
        }
        C20437814rN.LIZLLL();
        C20437914rO c20437914rO = C20437914rO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAccountChange: ");
        sb.append(type);
        sb.append(", ");
        if (c20440214rl != null) {
            str = c20440214rl.LIZ;
        } else {
            str = null;
        }
        sb.append(str);
        c20437914rO.LIZJ("SDKManager", StringBuilderCache.release(sb));
        ThreadPlus.submitRunnable(new Runnable() { // from class: X.14r2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String str2;
                Lazy lazy = SDKConversationNotLoadBugFixer.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onAccountChange: ");
                sb2.append(type);
                sb2.append(", ");
                C20440214rl c20440214rl2 = c20440214rl;
                if (c20440214rl2 != null) {
                    str2 = c20440214rl2.LIZ;
                } else {
                    str2 = null;
                }
                sb2.append(str2);
                SDKConversationNotLoadBugFixer.LIZ(StringBuilderCache.release(sb2));
            }
        });
        Lazy<ScheduledThreadPoolExecutor> lazy = ThreadUtils.LIZ;
        C1249350iVW.LIZ(new ALambdaS872S0100000_41(type, 27));
    }

    @Override // X.InterfaceC20352914dg
    public final void LJ(WsChannelMsg channelMsg, TraceStruct traceStruct) throws JSONException {
        Intrinsics.checkNotNullParameter(channelMsg, "channelMsg");
        Intrinsics.checkNotNullParameter(traceStruct, "traceStruct");
        int service = channelMsg.getService();
        int method = channelMsg.getMethod();
        if (service == 5) {
            if (method != 1) {
                return;
            }
        } else if (service != 33554856 || method != 1) {
            return;
        }
        JSONObject jSONObjectReportFrontierMessageMetrics = WsChannelSdk.reportFrontierMessageMetrics(channelMsg, 1239108);
        if (jSONObjectReportFrontierMessageMetrics != null) {
            TTNetInit.getTTNetDepend().monitorLogSend("user_msg", jSONObjectReportFrontierMessageMetrics);
        }
        if (!C20437814rN.LIZ().LJ()) {
            C20437814rN.LIZLLL();
            C20437914rO.LIZ.LIZIZ("SDKManager", "onReceivedMsg but not login");
            return;
        }
        if (g && !C208700kU.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("receive msg ability open: ");
            sb.append(g);
            sb.append(' ');
            C1754610veS.LIZ(StringBuilderCache.release(sb));
            return;
        }
        if (!o.getIIMSdkEnvService().isLogin()) {
            return;
        }
        if (!PlatformAbility.LIZIZ.getAccount().LJI()) {
            o.onGetWsMsg(channelMsg.getPayloadEncoding(), channelMsg.getPayload(), traceStruct);
        } else {
            C1754610veS.LIZ("receive msg but user is overSeaNewUser");
        }
    }

    public final void LJII(String from, IMEnum.LoginSdkSource source) {
        Exception exc;
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(source, "source");
        C1754610veS.LIZ("sdkManager init from: ".concat(from));
        try {
            if (b != InitState.INIT_START && b != InitState.INIT_END) {
                synchronized (this) {
                    a.LJIIIIZZ(source);
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.i.co.sd.sdk6", "in", "java/lang/Throwable", ProfileManager.VERSION);
            C20437814rN.LIZLLL();
            if (Intrinsics.areEqual("SDKManager", "imsdk2")) {
                IMLog.LIZLLL("SDKManager", "init error", th);
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SDKManager");
                sb.append(": ");
                sb.append("init error");
                IMLog.LIZLLL("iesimcore", StringBuilderCache.release(sb), th);
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String str = "";
            String message = th.getMessage();
            if (message != null) {
                str = message;
            }
            linkedHashMap.put("error_msg", str);
            String stackTraceString = Log.getStackTraceString(th);
            Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
            if (stackTraceString.length() > 2000) {
                stackTraceString = stackTraceString.substring(0, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
                Intrinsics.checkNotNullExpressionValue(stackTraceString, "substring(...)");
            }
            linkedHashMap.put("error_stack", stackTraceString);
            C20437814rN.LIZLLL();
            if (EventSampleRate.LIZ(1.0f, "im_sdk_init_error")) {
                C1866710yZG.LJFF("im_sdk_init_error", linkedHashMap);
            }
            C20437814rN.LIZLLL();
            if (!(th instanceof Exception) || (exc = th) == null) {
                exc = new Exception(th);
            }
            CrashlyticsWrapper.catchException(exc);
        }
    }

    public final void LJIIJ(String str, IMEnum.LoginSdkSource loginSdkSource) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loginSDK from:");
        sb.append(str);
        sb.append(", source:");
        sb.append(loginSdkSource);
        sb.append(", initState:");
        sb.append(b);
        C1754610veS.LIZ(StringBuilderCache.release(sb));
        C20437814rN.LIZLLL();
        C20437914rO c20437914rO = C20437914rO.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("loginSDK from:");
        sb2.append(str);
        sb2.append(", source:");
        sb2.append(loginSdkSource);
        sb2.append(", initState:");
        sb2.append(b);
        c20437914rO.LIZJ("SDKManager", StringBuilderCache.release(sb2));
        int i2 = C0UNM.LIZ[b.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                C20437814rN.LIZ().getClass();
                if (C20437814rN.LIZ().LJI()) {
                    h = false;
                    return;
                }
                C20437814rN.LIZLLL();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("session_list loginSDK: uid:");
                sb3.append(C20437814rN.LIZ().LIZLLL());
                sb3.append(", token:");
                TokenManager tokenManager = TokenManager.r;
                sb3.append(tokenManager.LJIIIZ());
                sb3.append(", login State:");
                sb3.append(C20437814rN.LIZ().LJ());
                sb3.append(", current initState:");
                sb3.append(c);
                sb3.append(',');
                sb3.append(C20433614qh.LJJ());
                sb3.append(", ");
                c20437914rO.LIZJ("SDKManager", StringBuilderCache.release(sb3));
                if (!C20433614qh.LJJ() && C20437814rN.LIZ().LJ() && tokenManager.LJIIIZ().length() != 0) {
                    o.getIIMUtilService().getWaitChecker().LLLLLILLIL();
                    C20437814rN.LIZLLL();
                    c20437914rO.LIZJ("SDKManager", C20436514rA.LIZ());
                    C20437814rN.LIZLLL();
                    c20437914rO.LIZJ("SDKManager", "loginSDK real");
                    C1754610veS.LIZ("loginSDK real");
                    c = 1;
                    C20437814rN.LIZIZ();
                    ClientBridgeImpl clientBridgeImpl = ClientBridgeImpl.LIZ;
                    clientBridgeImpl.LJI();
                    if (IMServiceInitOptAB.LIZ()) {
                        C20437814rN.LIZIZ();
                        clientBridgeImpl.LIZLLL(str);
                    } else {
                        C20437814rN.LIZIZ();
                        clientBridgeImpl.LJII(new ALambdaS92S1000000_41(str, 2));
                        SDKConversationNotLoadBugFixer.LIZ("onLogin");
                        Lazy lazy = SDKConversationNotLoadBugFixer.LIZ;
                        QmiHandler.removeCallbacksAndMessages2((Handler) lazy.getValue(), null);
                        ((Handler) lazy.getValue()).postDelayed(new Runnable() { // from class: X.14qj
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                if (!SDKManager.o.getIIMSdkEnvService().getOptions().paginationLoad && !C20433614qh.LJ().LJLL()) {
                                    Lazy lazy2 = SDKConversationNotLoadBugFixer.LIZ;
                                    C20437814rN.LIZLLL();
                                    C20437914rO.LIZ.LIZIZ("SDKConNotLoadBugFixer", "conversationNotAllLoaded");
                                    QmiHandler.removeCallbacksAndMessages2((Handler) SDKConversationNotLoadBugFixer.LIZ.getValue(), null);
                                    try {
                                        StringBuilder sb4 = new StringBuilder();
                                        Iterator it = ((List) SDKConversationNotLoadBugFixer.LIZIZ.getValue()).iterator();
                                        while (it.hasNext()) {
                                            sb4.append((String) it.next());
                                            sb4.append("\n");
                                        }
                                        JSONObject jSONObject = new JSONObject();
                                        jSONObject.put("error_stack", sb4.toString());
                                        C20437814rN.LIZLLL();
                                        C20437914rO c20437914rO2 = C20437914rO.LIZ;
                                        if (EventSampleRate.LIZ(1.0f, "im_sdk_con_not_loaded")) {
                                            c20437914rO2.LIZLLL("im_sdk_con_not_loaded", jSONObject);
                                        }
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.b.ie.i.co.op.sdk4", "con3not1alloa2", "java/lang/Throwable", ProfileManager.VERSION);
                                        C20437814rN.LIZLLL();
                                        if (Intrinsics.areEqual("SDKConNotLoadBugFixer", "imsdk2")) {
                                            IMLog.e("SDKConNotLoadBugFixer", th);
                                        } else {
                                            IMLog.LIZLLL("iesimcore", "SDKConNotLoadBugFixer", th);
                                        }
                                    }
                                    IConversationListModel iConversationListModelLJ = C20433614qh.LJ();
                                    PreAsyncInfo.Builder builderCreatePreAsyncInfoBuilder = SDKManager.o.getBeanCreateService().createPreAsyncInfoBuilder();
                                    builderCreatePreAsyncInfoBuilder.LIZIZ("conversationNotAllLoaded");
                                    iConversationListModelLJ.P2(builderCreatePreAsyncInfoBuilder.LIZ());
                                }
                            }
                        }, 40000L);
                    }
                    o.login("SdkManager_loginSDKInternal", loginSdkSource);
                    synchronized (LJI()) {
                        QmiHandler.removeCallbacksAndMessages2((Handler) k.getValue(), null);
                        for (DelayTask delayTask : LJI()) {
                            C20437814rN.LIZLLL();
                            C20437914rO c20437914rO2 = C20437914rO.LIZ;
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("tasksAfterReady execute ");
                            sb4.append(delayTask.LIZ);
                            c20437914rO2.LIZJ("SDKManager", StringBuilderCache.release(sb4));
                            o.getIIMUtilService().getExecutor(delayTask).execute(delayTask.LIZIZ);
                        }
                    }
                    return;
                }
                h = false;
                return;
            }
        }
        C20437814rN.LIZLLL();
        c20437914rO.LIZIZ("SDKManager", "loginSDK before init!");
        C1754610veS.LIZ("init no end to init");
        LJII("loginSDK", loginSdkSource);
    }
}
