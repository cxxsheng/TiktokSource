package com.bytedance.ies.im.core.sdk;

import X.C1103850eiq;
import X.C1740710vI2;
import X.C1745310vPS;
import X.C1747000vSB;
import X.C1748690vUu;
import X.C1754040vdX;
import X.C1863830yUc;
import X.C20348514cy;
import X.C20433614qh;
import X.C20437814rN;
import X.C20437914rO;
import X.C20438014rP;
import X.C20438414rT;
import X.C20438514rU;
import X.C20438714rW;
import X.C20440114rk;
import X.C20440214rl;
import X.C20440614rp;
import X.C20442514s8;
import X.C568800MCl;
import X.C575160MaN;
import X.InterfaceC20413314nQ;
import X.InterfaceC20431714qO;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.wschannel.model.WsChannelMsg;
import com.bytedance.ies.im.core.core.TokenManager;
import com.bytedance.ies.im.core.exp.IMNewUserSplitDBExperiment;
import com.bytedance.ies.im.core.exp.IMUseNewUserSplitSetting;
import com.bytedance.ies.im.core.exp.UploadMainDBStackSetting;
import com.bytedance.ies.im.core.opt.SDKMessagePuller;
import com.bytedance.ies.im.core.opt.SDKOptionsExperiment;
import com.bytedance.ies.im.core.ws.WsBridge;
import com.bytedance.im.core.abtest.AllExprCollection;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.client.TrustedCertAuth;
import com.bytedance.im.core.dependency.IClientBridge;
import com.bytedance.im.core.dependency.IExtendMsgHandler;
import com.bytedance.im.core.dependency.ISP;
import com.bytedance.im.core.internal.queue.CoderException;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.SilentCommandMessage;
import com.bytedance.im.core.module.http.HttpCallback;
import com.bytedance.im.core.module.http.HttpRequest;
import com.bytedance.im.core.module.http.HttpResponse;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.MessageBody;
import com.bytedance.im.core.proto.Request;
import com.bytedance.im.core.proto.Response;
import com.bytedance.im.core.proto.ResponseBody;
import com.bytedance.im.core.proto.SendMessageResponseBody;
import com.bytedance.im.core.proto.SendMessageStatus;
import com.bytedance.im.core.utils.IHostUtils;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.ttnet.http.RequestContext;
import com.google.gson.JsonElement;
import com.im.platform.PlatformAbility;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABContentParseOptExperiment;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImEnterChatPushLoadingExp;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.iescore.client.ClientBridgeImpl;
import com.ss.android.ugc.aweme.im.sdk.iescore.depend.NetworkDependImpl;
import com.ss.android.ugc.aweme.im.search.utils.SearchUtils;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.tencent.wcdb.base.WCDBException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadPoolExecutor;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS399S0000000_41;
import kotlin.jvm.internal.ALambdaS11S0002000_41;
import kotlin.jvm.internal.ALambdaS514S0200000_41;
import kotlin.jvm.internal.ALambdaS925S0100000_41;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class SDKBridge implements IClientBridge {
    public static final SDKBridge LIZ = new SDKBridge();

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final boolean forbidReportUnreadCount() {
        return true;
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final int getImAppId() {
        return 0;
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final /* synthetic */ TrustedCertAuth getTrustedCertAuth() {
        return IClientBridge.CC.$default$getTrustedCertAuth(this);
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final boolean interceptNoWsPullLink() {
        return false;
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final /* synthetic */ void onAuthError(int i) {
        IClientBridge.CC.$default$onAuthError(this, i);
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final void onGlobalPulling(int i, int i2) {
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final void onIMInitPageResult(int i, long j, long j2) {
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final void onLocalPush(List<Message> list) {
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final void onPullRecentMsg(int i, String str, int i2) {
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final IExtendMsgHandler getExtendMsgHandler() {
        return new IExtendMsgHandler() { // from class: X.14qr
            @Override // com.bytedance.im.core.dependency.IExtendMsgHandler
            public final boolean isMsgUnread(Message message) {
                return true;
            }

            @Override // com.bytedance.im.core.dependency.IExtendMsgHandler
            public final void notifyMessageDropped(MessageBody messageBody) {
            }

            @Override // com.bytedance.im.core.dependency.IExtendMsgHandler
            public final void hackContent(Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                C20437814rN.LIZIZ();
                ClientBridgeImpl.LIZ.LJJII(msg);
            }

            @Override // com.bytedance.im.core.dependency.IExtendMsgHandler
            public final void onNewMsgNotify(MessageBody messageBody) {
                SDKMessagePuller.LIZ.getClass();
                SDKMessagePuller.LJIIIZ = SystemClock.uptimeMillis();
                if (SDKMessagePuller.LIZLLL.LIZLLL()) {
                    SDKMessagePuller.LIZJ = RangesKt___RangesKt.coerceAtLeast(SDKMessagePuller.LIZJ, SDKMessagePuller.LJIIIZ);
                }
                SDKMessagePuller.LJIIIIZZ = 0L;
            }

            @Override // com.bytedance.im.core.dependency.IExtendMsgHandler
            public final int genMsgSvrStatus(Message message, MessageBody messageBody) {
                C20437814rN.LIZIZ();
                ClientBridgeImpl clientBridgeImpl = ClientBridgeImpl.LIZ;
                return !ClientBridgeImpl.LJJIIZI(messageBody) ? 1 : 0;
            }

            @Override // com.bytedance.im.core.dependency.IExtendMsgHandler
            public final MessageBody hackMessage(MessageBody messageBody, int i) {
                if (messageBody == null) {
                    return null;
                }
                if (messageBody.message_type.intValue() > 50000) {
                    return messageBody;
                }
                if (messageBody.message_type.intValue() >= 0 && messageBody.message_type.intValue() <= 1999) {
                    C20437814rN.LIZIZ();
                    return ClientBridgeImpl.LIZ.LJJIII(messageBody);
                }
                MessageBody.Builder builderNewBuilder = messageBody.newBuilder();
                builderNewBuilder.status(1);
                return builderNewBuilder.build();
            }
        };
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final RejectedExecutionHandler getRejectedExecutionHandler() {
        return new RejectedExecutionHandler() { // from class: X.14rV
            @Override // java.util.concurrent.RejectedExecutionHandler
            public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) throws JSONException {
                String strLLLLIILL = C20433614qh.LJII().LLLLIILL(threadPoolExecutor);
                C20437714rM c20437714rM = C20437714rM.LIZ;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("action_type", "reject");
                jSONObject.put("executor_name", strLLLLIILL);
                c20437714rM.monitorTeaEvent("im_sdk_task_execute_issue", jSONObject);
            }
        };
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final boolean isLocalTest() {
        return false;
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final void connectWs() {
        WsBridge.a.LIZ();
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final void disconnectWs() {
        WsBridge.a.LIZIZ();
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final boolean enableStranger() {
        C20437814rN.LIZIZ();
        ClientBridgeImpl clientBridgeImpl = ClientBridgeImpl.LIZ;
        return true;
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final int getAppId() {
        C20437814rN.LJI();
        return C1740710vI2.LIZ();
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final long getDeltaTimeFromServer() {
        return C1747000vSB.b.LIZ();
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final String getPrefix() {
        C20437814rN.LIZIZ();
        ClientBridgeImpl clientBridgeImpl = ClientBridgeImpl.LIZ;
        return "";
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final String getToken() {
        return TokenManager.r.LJIIIZ();
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final boolean isAppBackground() {
        return ActivityStack.isAppBackGround();
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final boolean isEnableMessageNotFloatAndNotHint() {
        C20437814rN.LIZIZ();
        ClientBridgeImpl clientBridgeImpl = ClientBridgeImpl.LIZ;
        return true;
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final boolean matchNewUserSingleAB() {
        return IMNewUserSplitDBExperiment.getUseSingle();
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final boolean matchNewUserSplitAB() {
        return IMNewUserSplitDBExperiment.getUseSplit();
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final float uploadMainDBStackRate() {
        return UploadMainDBStackSetting.INSTANCE.getRate();
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final boolean canUpdateMsgTableFlag() {
        C20437814rN.LIZIZ();
        return ClientBridgeImpl.LIZ.LJIIIIZZ();
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final boolean contentOpt() {
        C20437814rN.LIZIZ();
        ClientBridgeImpl clientBridgeImpl = ClientBridgeImpl.LIZ;
        return ABContentParseOptExperiment.LIZ();
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final void doDBProxy() {
        C20437814rN.LIZIZ();
        ClientBridgeImpl.LIZ.LJIIJJI();
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final boolean enableNewUserSplitDbAB() {
        return ((Boolean) IMUseNewUserSplitSetting.LIZ.getValue()).booleanValue();
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final AllExprCollection getAllExprCollection() {
        return C20437814rN.LJFF().getAllExprCollection();
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final int getAppVersion() {
        C20437814rN.LJI();
        return (int) C1740710vI2.LIZLLL();
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final String getBizInfo() {
        C20437814rN.LIZIZ();
        return ClientBridgeImpl.LIZ.LJIILLIIL();
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final InterfaceC20413314nQ getCSBBoxBridge() {
        C20437814rN.LJFF().LIZLLL();
        return C20442514s8.LIZ;
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final String getDeviceId() {
        C20437814rN.LJI();
        return C568800MCl.LIZIZ().toString();
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final long getExpiredTime() {
        C20437814rN.LIZIZ();
        return ClientBridgeImpl.LIZ.LJIJI();
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final IHostUtils getHostUtils() {
        C20437814rN.LJFF().getHostUtils();
        return C20348514cy.LIZ;
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final InterfaceC20431714qO getSearchBridge() {
        C20437814rN.LJFF().getSearchBridge();
        return SearchUtils.LIZ;
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final boolean imReduction() {
        C20437814rN.LIZIZ();
        return ClientBridgeImpl.LIZ.LJIL();
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final boolean isMainProcess() {
        C20437814rN.LJI();
        return ToolUtils.isMainProcess(C1740710vI2.LIZJ());
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final boolean isNetAvailable() {
        C20437814rN.LJ();
        return NetworkDependImpl.LIZ.LIZJ();
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final boolean isNewUser() {
        return C20437814rN.LIZ().LJFF();
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final boolean waitForNoWait() {
        C20437814rN.LIZIZ();
        ClientBridgeImpl clientBridgeImpl = ClientBridgeImpl.LIZ;
        return ImEnterChatPushLoadingExp.LIZ();
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final String getAccess() {
        C20437814rN.LIZIZ();
        ClientBridgeImpl.LIZ.LJIILJJIL();
        String str$default$getAccess = IClientBridge.CC.$default$getAccess(this);
        Intrinsics.checkNotNullExpressionValue(str$default$getAccess, "getAccess(...)");
        return str$default$getAccess;
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final long getAvgDeltaTimeFromServer() {
        C1747000vSB.b.getClass();
        Long l = C1747000vSB.e;
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final String getBizName() {
        C20437814rN.LIZIZ();
        ClientBridgeImpl.LIZ.LJIIZILJ();
        String str$default$getBizName = IClientBridge.CC.$default$getBizName(this);
        Intrinsics.checkNotNullExpressionValue(str$default$getBizName, "getBizName(...)");
        return str$default$getBizName;
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final String getSecUid() {
        String str;
        C20440214rl c20440214rlLIZIZ = C20437814rN.LIZ().LIZIZ();
        if (c20440214rlLIZIZ == null || (str = c20440214rlLIZIZ.LIZIZ) == null) {
            return "";
        }
        return str;
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final void onIMClientLogin() {
        C20437814rN.LIZIZ();
        ClientBridgeImpl.LIZ.LJII(AFLambdaS399S0000000_41.get$arr$(13));
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final Map<String, String> getRequestCommonHeader() {
        Map<String, String> map;
        synchronized (C20438414rT.a) {
            if (C20438414rT.b == null || C20438414rT.c) {
                C20438414rT.b = C20438414rT.LIZ();
            }
            Map<String, String> map2 = C20438414rT.b;
            Intrinsics.checkNotNull(map2);
            C20437814rN.LJI();
            String strLIZLLL = PlatformAbility.LIZIZ.getMobEvent().LIZLLL();
            if (strLIZLLL == null) {
                strLIZLLL = "";
            }
            map2.put("iid", strLIZLLL);
            map = C20438414rT.b;
            Intrinsics.checkNotNull(map);
        }
        return map;
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final boolean isWsConnected() {
        if (C20440614rp.LIZ > 0) {
            if (SystemClock.uptimeMillis() - C20440614rp.LIZ <= 120000) {
                return false;
            }
            C20440614rp.LIZ = 0L;
        }
        if (!WsBridge.a.LIZLLL()) {
            return false;
        }
        return true;
    }

    public static void LIZ() {
        String strLJLJI = C20433614qh.LJIJI().LJLJI();
        if (strLJLJI != null && strLJLJI.length() > 0) {
            String strLIZIZ = C1103850eiq.LIZIZ();
            String strLIZJ = C20437814rN.LIZ().LIZJ();
            if (strLIZJ == null) {
                strLIZJ = "";
            }
            C20437814rN.LIZLLL();
            C20437914rO c20437914rO = C20437914rO.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("checkTokenAndReport checkSwitch tokenInSp: ");
            sb.append(strLIZIZ);
            sb.append(" xttToken: ");
            sb.append(strLIZJ);
            sb.append(" preToken: ");
            sb.append(strLJLJI);
            c20437914rO.LIZJ("SDKBridge", StringBuilderCache.release(sb));
            if (Intrinsics.areEqual(strLJLJI, C20433614qh.LJIIJ().getToken())) {
                SDKManager.o.getIIMUtilService().getIMPerfMonitor().l0(strLJLJI, strLIZIZ, strLIZJ);
            }
            C20433614qh.LJIJI().LLIIIL("");
        }
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final long getUid() throws NumberFormatException {
        long j = Long.parseLong(C20437814rN.LIZ().LIZLLL());
        if (j <= 0) {
            C20437814rN.LIZLLL();
            C20437914rO c20437914rO = C20437914rO.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getUid uid invalid: ");
            sb.append(C20437814rN.LIZ().LIZLLL());
            sb.append(", ");
            sb.append(C20437814rN.LIZ().LJ());
            c20437914rO.LIZIZ("SDKBridge", StringBuilderCache.release(sb));
        }
        return j;
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final boolean canSeeTopMsg(String str) {
        C20437814rN.LIZIZ();
        ClientBridgeImpl clientBridgeImpl = ClientBridgeImpl.LIZ;
        return C575160MaN.LIZ(str);
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final int canShowConversation(Conversation conversation) {
        return C1863830yUc.LIZ(LIZ.getUid(), conversation);
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final boolean canShowEmptyConversation(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        C20437814rN.LIZIZ();
        ClientBridgeImpl clientBridgeImpl = ClientBridgeImpl.LIZ;
        return ConversationExtKt.LIZIZ(conversation);
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final boolean dropWSRequest(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        C20437814rN.LIZIZ();
        return ClientBridgeImpl.LIZ.LJIIL(path);
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final boolean enableTop(Message message) {
        C20437814rN.LIZIZ();
        return ClientBridgeImpl.LIZ.LJIILIIL(message);
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final void interceptBuildLocalConversation(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        C20437814rN.LIZIZ();
        ClientBridgeImpl.LIZ.LJJI(conversation);
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final ISP kevaSP(final String spName) {
        Intrinsics.checkNotNullParameter(spName, "spName");
        return new ISP(spName) { // from class: X.14rR
            public final Keva a;

            @Override // com.bytedance.im.core.dependency.ISP
            public final void clearAll() {
                this.a.clear();
            }

            @Override // com.bytedance.im.core.dependency.ISP
            public final boolean contains(String key) {
                Intrinsics.checkNotNullParameter(key, "key");
                return this.a.contains(key);
            }

            @Override // com.bytedance.im.core.dependency.ISP
            public final void remove(String key) {
                Intrinsics.checkNotNullParameter(key, "key");
                this.a.erase(key);
            }

            {
                Intrinsics.checkNotNullParameter(spName, "spName");
                Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp(C20433614qh.LIZJ(), spName, 0);
                Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp, "getRepoFromSp(...)");
                this.a = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SDKSP constructor, spName:");
                sb.append(spName);
                C20437714rM.LJII("SDKSP", StringBuilderCache.release(sb), null);
                if (C20437814rN.LIZ().LJ()) {
                    try {
                        Iterator it = Regex.findAll$default(new Regex("\\d+"), spName, 0, 2, null).iterator();
                        while (it.hasNext()) {
                            Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(((MatchResult) it.next()).getValue());
                            if (longOrNull != null && longOrNull.longValue() == 0) {
                                C20437714rM c20437714rM = C20437714rM.LIZ;
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("type", "sp_uid_0");
                                jSONObject.put("sp_name", spName);
                                jSONObject.put("current_uid", C20437814rN.LIZ().LIZLLL());
                                jSONObject.put("stack", Log.getStackTraceString(new Exception()));
                                c20437714rM.LJ("im_sdk_use_default_sp", jSONObject);
                            }
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.ie.i.co.sd.SDKSP", "checkSpName", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }

            @Override // com.bytedance.im.core.dependency.ISP
            public final boolean getBoolean(String key, boolean z) {
                Intrinsics.checkNotNullParameter(key, "key");
                return this.a.getBoolean(key, z);
            }

            @Override // com.bytedance.im.core.dependency.ISP
            public final byte[] getBytes(String key, byte[] bArr) {
                Intrinsics.checkNotNullParameter(key, "key");
                return this.a.getBytes(key, bArr);
            }

            @Override // com.bytedance.im.core.dependency.ISP
            public final int getInt(String key, int i) {
                Intrinsics.checkNotNullParameter(key, "key");
                return this.a.getInt(key, i);
            }

            @Override // com.bytedance.im.core.dependency.ISP
            public final long getLong(String key, Long l) {
                long jLongValue = l.longValue();
                Intrinsics.checkNotNullParameter(key, "key");
                return this.a.getLong(key, jLongValue);
            }

            @Override // com.bytedance.im.core.dependency.ISP
            public final void putBoolean(String key, boolean z) {
                Intrinsics.checkNotNullParameter(key, "key");
                this.a.storeBoolean(key, z);
            }

            @Override // com.bytedance.im.core.dependency.ISP
            public final void putBytes(String key, byte[] bArr) {
                Intrinsics.checkNotNullParameter(key, "key");
                this.a.storeBytes(key, bArr);
            }

            @Override // com.bytedance.im.core.dependency.ISP
            public final void putFloat(String key, Float f) {
                float fFloatValue = f.floatValue();
                Intrinsics.checkNotNullParameter(key, "key");
                this.a.storeFloat(key, fFloatValue);
            }

            @Override // com.bytedance.im.core.dependency.ISP
            public final void putInt(String key, int i) {
                Intrinsics.checkNotNullParameter(key, "key");
                this.a.storeInt(key, i);
            }

            @Override // com.bytedance.im.core.dependency.ISP
            public final void putString(String key, String value) {
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(value, "value");
                this.a.storeString(key, value);
            }

            @Override // com.bytedance.im.core.dependency.ISP
            public final Float getFloat(String key, Float f) {
                float fFloatValue = f.floatValue();
                Intrinsics.checkNotNullParameter(key, "key");
                return Float.valueOf(this.a.getFloat(key, fFloatValue));
            }

            @Override // com.bytedance.im.core.dependency.ISP
            public final String getString(String key, String str) {
                Intrinsics.checkNotNullParameter(key, "key");
                String string = this.a.getString(key, str);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            }

            @Override // com.bytedance.im.core.dependency.ISP
            public final void putLong(String key, Long l) throws JSONException {
                long jLongValue = l.longValue();
                Intrinsics.checkNotNullParameter(key, "key");
                if (jLongValue == -1 && StringsKt__StringsKt.contains$default((CharSequence) key, (CharSequence) "_cmd_index_", false, 2, (Object) null)) {
                    String stackTraceString = Log.getStackTraceString(new Exception());
                    Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("SDKSP_putLong set cmd index to -1 from \n");
                    sb.append(stackTraceString);
                    C1754610veS.LIZ(StringBuilderCache.release(sb));
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("stack", stackTraceString);
                    jSONObject.put("type", "set_cmd_index_-1_in_putLong");
                    C20437714rM.LIZ.LJ("im_sdk_uid_not_match", jSONObject);
                }
                this.a.storeLong(key, jLongValue);
            }
        };
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final void logRequest(int i) {
        C1754040vdX c1754040vdX = new C1754040vdX(i);
        C20437814rN.LIZIZ();
        ClientBridgeImpl.LIZ.LJJIIZ(c1754040vdX);
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final boolean needUpdateConvTime(Message message) {
        C20437814rN.LIZIZ();
        return ClientBridgeImpl.LIZ.LJJIJ(message);
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final Object parseMessageContentOpt(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C20437814rN.LIZIZ();
        return ClientBridgeImpl.LIZ.LJJIJLIJ(msg);
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final boolean updateMsgWhenWriteFail(int i) {
        C20437814rN.LIZIZ();
        return ClientBridgeImpl.LIZ.LJJJIL(i);
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final void logD(String str) {
        C20440114rk.LIZ.getClass();
        if (C20440114rk.LIZIZ && C1748690vUu.LIZ(str)) {
            C20437814rN.LIZLLL();
            C20437914rO c20437914rO = C20437914rO.LIZ;
            Intrinsics.checkNotNull(str);
            c20437914rO.LIZ("imsdk2", str);
        }
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final void onTokenInvalid(int i) {
        C20437814rN.LIZLLL();
        C20437914rO c20437914rO = C20437914rO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onTokenInvalid: ");
        sb.append(i);
        c20437914rO.LIZIZ("SDKBridge", StringBuilderCache.release(sb));
        TokenManager tokenManager = TokenManager.r;
        tokenManager.getClass();
        C20437814rN.LIZLLL();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onSDKTokenInvalid: ");
        sb2.append(tokenManager.LJIIIZ());
        c20437914rO.LIZIZ("TokenManager", StringBuilderCache.release(sb2));
        tokenManager.LJII();
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final void addGroupSilentNotice(String cid, SilentCommandMessage silentCommandMessage) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        C20437814rN.LIZIZ();
        ClientBridgeImpl.LIZ.LJ(cid, silentCommandMessage);
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final Object attachMessageContent(Message message, boolean z) {
        Intrinsics.checkNotNullParameter(message, "message");
        C20437814rN.LIZIZ();
        return ClientBridgeImpl.LIZ.LJFF(message, z);
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final void handleFeedShareEndCmd(long j, long j2) {
        C20437814rN.LIZIZ();
        ClientBridgeImpl.LIZ.LJIJJ(j, j2);
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final boolean isContentClassMatch(Message message, Object obj) {
        C20437814rN.LIZIZ();
        ClientBridgeImpl.LIZ.LJJIIJZLJL(message, obj);
        return true;
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final void onGlobalMsgPulled(boolean z, boolean z2) {
        C20437814rN.LIZIZ();
        ClientBridgeImpl.LIZ.LJJIJIIJIL(z);
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final void onIMInitResult(int i, int i2) {
        C20437814rN.LIZIZ();
        ClientBridgeImpl.LIZ.LJII(new ALambdaS11S0002000_41(i, i2, 0));
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final void onInitMsgMetrics(String str, JSONObject jSONObject) {
        C20437814rN.LIZIZ();
        ClientBridgeImpl.LIZ.LJJ(str, jSONObject);
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final void onPullMsg(int i, int i2) {
        C20437814rN.LIZIZ();
        ClientBridgeImpl.LIZ.LJII(new ALambdaS11S0002000_41(i, i2, 1));
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final void onRecentLinkStart(int i, String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        C20437814rN.LIZIZ();
        ClientBridgeImpl.LIZ.LJJIJIL(i, from);
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final void pullUserMessage(int i, String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        SDKMessagePuller.LIZ.LIZLLL(i, from);
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final void reportException(Throwable throwable, String msg) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Intrinsics.checkNotNullParameter(msg, "msg");
        EnsureManager.ensureNotReachHere(throwable, msg);
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final void transformSafeReaders(Map<Message, ? extends Pair<? extends List<Long>, ? extends List<Long>>> map, Function2<? super Map<Long, ? extends List<Long>>, ? super List<Long>, Unit> function2) {
        if (map != null && function2 != null) {
            C20437814rN.LIZIZ();
            ClientBridgeImpl.LIZ.LJJJ(map, function2);
        }
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final byte[] getAiChatContext(Conversation conversation, Message message) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intrinsics.checkNotNullParameter(message, "message");
        C20437814rN.LIZIZ();
        return ClientBridgeImpl.LIZ.LJIILL(conversation, message);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b4  */
    @Override // com.bytedance.im.core.dependency.IClientBridge
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.im.core.client.RequestZTInfo getZTInfo(java.lang.String r19, java.lang.String r20) {
        /*
            r18 = this;
            boolean r1 = com.ss.android.token.TTTokenManager.LIZ
            r0 = 0
            if (r1 == 0) goto Lb6
            X.0VZ8 r1 = X.C0VZ8.LJII()
            X.0HKd r2 = r1.LJIIL()
        Ld:
            r13 = 1
            r11 = 0
            boolean r1 = com.ss.android.token.TTTokenManager.LIZ
            if (r1 == 0) goto Lb4
            if (r2 == 0) goto Lb4
            long r3 = java.lang.System.currentTimeMillis()
            X.0VZP r5 = new X.0VZP
            java.lang.String r6 = r2.LIZIZ
            java.lang.String r7 = r2.LIZ
            java.lang.String r10 = "x-tt-token"
            X.0VZ8 r1 = X.C0VZ8.LJII()
            long r15 = r1.LJFF()
            r9 = r20
            r8 = r19
            r12 = r11
            r14 = r13
            r17 = r11
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r17)
            X.0VZ8 r1 = X.C0VZ8.LJII()
            r1.getClass()
            X.0VoI r1 = X.C0VZ8.LJIILJJIL(r5)
            long r10 = java.lang.System.currentTimeMillis()
            long r10 = r10 - r3
            java.lang.String r12 = "outer"
            r5 = 0
            r4 = r13
            r7 = r8
            r8 = r13
            r9 = r9
            com.ss.android.token.TTTokenMonitor.LJIIL(r4, r5, r7, r8, r9, r10, r12)
            if (r1 == 0) goto Lb4
            java.util.List<android.util.Pair<java.lang.String, java.lang.String>> r1 = r1.LIZIZ
        L53:
            if (r2 == 0) goto L57
            java.lang.String r0 = r2.LIZ
        L57:
            java.lang.String r7 = ""
            if (r1 == 0) goto Lb9
            java.util.Iterator r4 = r1.iterator()
            r8 = r7
            r5 = r7
            r6 = r7
        L62:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto Lbc
            java.lang.Object r1 = r4.next()
            android.util.Pair r1 = (android.util.Pair) r1
            java.lang.Object r3 = r1.first
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r2 = r1.second
            java.lang.String r2 = (java.lang.String) r2
            if (r3 == 0) goto L62
            int r1 = r3.hashCode()
            switch(r1) {
                case -1778439576: goto La7;
                case -1778413586: goto L9a;
                case -1357093910: goto L8d;
                case 787667540: goto L80;
                default: goto L7f;
            }
        L7f:
            goto L62
        L80:
            java.lang.String r1 = "bd-ticket-guard-ree-public-key"
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L62
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            r7 = r2
            goto L62
        L8d:
            java.lang.String r1 = "bd-ticket-guard-iteration-version"
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L62
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            r8 = r2
            goto L62
        L9a:
            java.lang.String r1 = "bd-ticket-guard-client-data"
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L62
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            r6 = r2
            goto L62
        La7:
            java.lang.String r1 = "bd-ticket-guard-client-cert"
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L62
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            r5 = r2
            goto L62
        Lb4:
            r1 = r0
            goto L53
        Lb6:
            r2 = r0
            goto Ld
        Lb9:
            r5 = r7
            r6 = r7
            r8 = r7
        Lbc:
            com.bytedance.im.core.client.RequestZTInfo r3 = new com.bytedance.im.core.client.RequestZTInfo
            r4 = r0
            r3.<init>(r4, r5, r6, r7, r8)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.im.core.sdk.SDKBridge.getZTInfo(java.lang.String, java.lang.String):com.bytedance.im.core.client.RequestZTInfo");
    }

    /* JADX WARN: Type inference failed for: r1v7, types: [REQUEST_BODY, com.bytedance.im.core.proto.Request, java.lang.Object] */
    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final void sendHttp(HttpRequest httpRequest, HttpCallback httpCallback) {
        Request request;
        String str = "";
        if (PlatformAbility.LIZIZ.getAccount().LJI()) {
            C20437814rN.LIZLLL();
            C20437914rO.LIZ.LIZJ("SDKBridge", "sendHttp, but user is overseaNewUser");
            if (httpRequest != null && (request = httpRequest.LJ) != null) {
                Integer num = request.cmd;
                int value = IMCMD.SEND_MESSAGE.getValue();
                if (num != null && num.intValue() == value) {
                    Response.Builder builder = new Response.Builder();
                    builder.cmd(Integer.valueOf(IMCMD.SEND_MESSAGE.getValue()));
                    builder.sequence_id(httpRequest.LJ.sequence_id);
                    builder.status_code(Integer.valueOf(CameraPositionSearchWaitTime.DEFAULT));
                    builder.inbox_type(httpRequest.LJ.inbox_type);
                    ResponseBody.Builder builder2 = new ResponseBody.Builder();
                    SendMessageResponseBody.Builder builder3 = new SendMessageResponseBody.Builder();
                    builder3.status(Integer.valueOf(SendMessageStatus.USER_HAS_BEEN_BLOCKED.getValue()));
                    builder2.send_message_body(builder3.build());
                    builder.body(builder2.build());
                    Response responseBuild = builder.build();
                    if (httpCallback != null) {
                        HttpResponse.Builder builder4 = new HttpResponse.Builder();
                        builder4.code(CameraPositionSearchWaitTime.DEFAULT);
                        builder4.LIZ.LIZLLL = responseBuild;
                        httpCallback.onResponse(builder4.build(), "", "", CameraPositionSearchWaitTime.DEFAULT);
                        return;
                    }
                    return;
                }
            }
            if (httpCallback != null) {
                httpCallback.onFailure(new Exception("user is overseaNewUser"), "", "", IMEnum.StatusCode.INVALID_REQUEST);
                return;
            }
            return;
        }
        C20437814rN.LIZLLL();
        C20437914rO c20437914rO = C20437914rO.LIZ;
        c20437914rO.LIZIZ("SDKBridgeSDKBridge", "sendHttp");
        if (httpRequest == null) {
            C20437814rN.LIZLLL();
            c20437914rO.LIZIZ("SDKBridge", "sendHttp request null");
            return;
        }
        C20438714rW c20438714rW = new C20438714rW();
        String url = httpRequest.getUrl();
        C20438514rU<REQUEST_BODY> c20438514rU = c20438714rW.LIZ;
        if (url == null) {
            url = "";
        }
        c20438514rU.LIZ = url;
        String path = httpRequest.getPath();
        C20438514rU<REQUEST_BODY> c20438514rU2 = c20438714rW.LIZ;
        if (path != null) {
            str = path;
        }
        c20438514rU2.LIZIZ = str;
        c20438714rW.LIZIZ.put("Content-Type", httpRequest.getMediaType());
        Map<String, String> map = httpRequest.LJII;
        if (map != null) {
            c20438714rW.LIZIZ.putAll(map);
        }
        Map<String, String> map2 = httpRequest.LJI;
        if (map2 != null) {
            c20438714rW.LIZJ.putAll(map2);
        }
        ?? r1 = httpRequest.LJ;
        Intrinsics.checkNotNullExpressionValue(r1, "getBody(...)");
        c20438714rW.LIZ.LJ = r1;
        String str2 = httpRequest.LJFF;
        Intrinsics.checkNotNullExpressionValue(str2, "getTag(...)");
        c20438714rW.LIZ.LJI = str2;
        RequestContext httpRequestContext = SDKOptionsExperiment.INSTANCE.getHttpRequestContext();
        C20438514rU<REQUEST_BODY> c20438514rU3 = c20438714rW.LIZ;
        c20438514rU3.LJFF = httpRequestContext;
        c20438514rU3.LIZJ = MapsKt__MapsKt.toMap(c20438714rW.LIZIZ);
        c20438714rW.LIZ.LIZLLL = MapsKt__MapsKt.toMap(c20438714rW.LIZJ);
        C20438514rU c20438514rU4 = c20438714rW.LIZ;
        C20437814rN.LJ();
        NetworkDependImpl.LIZ.LIZLLL(c20438514rU4, new C1745310vPS(new ALambdaS925S0100000_41(httpCallback, 12), new ALambdaS514S0200000_41(c20438514rU4, (C20438514rU<Request>) httpCallback, (HttpCallback) 1)));
        LIZ();
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final void showMainThreadDBDebug(Context context, Throwable throwable, String title) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Intrinsics.checkNotNullParameter(title, "title");
        PlatformAbility.LIZIZ.getLocalTest().showMainThreadDBDebug(context, throwable, title);
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final boolean onDiskFullDbCorruption(boolean z, String str, WCDBException wCDBException, Function1<? super Double, Unit> function1) {
        return C20438014rP.LIZ(str, wCDBException);
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final void onRecentLinkEnd(int i, String from, int i2, int i3, boolean z) {
        Intrinsics.checkNotNullParameter(from, "from");
        C20437814rN.LIZIZ();
        ClientBridgeImpl.LIZ.LJJIJIIJI(i, i2, i3, from, z);
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final void send(String str, int i, long j, String str2, byte[] bArr, boolean z) throws CoderException {
        String str3;
        if (!PlatformAbility.LIZIZ.getAccount().LJI()) {
            WsBridge wsBridge = WsBridge.a;
            boolean zLIZLLL = wsBridge.LIZLLL();
            C20437814rN.LIZLLL();
            C20437914rO.LIZ.LIZJ("SDKBridgeSDKBridge", "send");
            if (!zLIZLLL) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            if (!TextUtils.isEmpty(str)) {
                WsChannelMsg.MsgHeader msgHeader = new WsChannelMsg.MsgHeader();
                msgHeader.setKey("msg_uuid");
                msgHeader.setValue(str);
                arrayList.add(msgHeader);
            }
            WsChannelMsg.MsgHeader msgHeader2 = new WsChannelMsg.MsgHeader();
            msgHeader2.setKey("msg_type");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cmd");
            sb.append(i);
            msgHeader2.setValue(StringBuilderCache.release(sb));
            arrayList.add(msgHeader2);
            WsChannelMsg.MsgHeader msgHeader3 = new WsChannelMsg.MsgHeader();
            msgHeader3.setKey("cmd");
            msgHeader3.setValue(String.valueOf(i));
            arrayList.add(msgHeader3);
            WsChannelMsg.MsgHeader msgHeader4 = new WsChannelMsg.MsgHeader();
            msgHeader4.setKey("seq_id");
            msgHeader4.setValue(String.valueOf(j));
            arrayList.add(msgHeader4);
            WsChannelMsg.MsgHeader msgHeader5 = new WsChannelMsg.MsgHeader();
            msgHeader5.setKey("is-retry");
            if (z) {
                str3 = ProfileManager.VERSION;
            } else {
                str3 = "0";
            }
            msgHeader5.setValue(str3);
            arrayList.add(msgHeader5);
            WsChannelMsg.MsgHeader msgHeader6 = new WsChannelMsg.MsgHeader();
            msgHeader6.setKey("msg_send_time");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("");
            sb2.append(System.currentTimeMillis());
            msgHeader6.setValue(StringBuilderCache.release(sb2));
            arrayList.add(msgHeader6);
            WsChannelMsg.MsgHeader msgHeader7 = new WsChannelMsg.MsgHeader();
            msgHeader7.setKey("flow-tag");
            msgHeader7.setValue("new");
            arrayList.add(msgHeader7);
            WsChannelMsg wsChannelMsg = new WsChannelMsg();
            wsChannelMsg.setMsgHeaders(arrayList);
            wsChannelMsg.setService(5);
            wsChannelMsg.setSeqId(j);
            wsChannelMsg.setLogId(0L);
            wsChannelMsg.setMethod(1);
            wsChannelMsg.setPayload(bArr);
            wsChannelMsg.setPayloadType("pb");
            wsChannelMsg.setPayloadEncoding(str2);
            wsBridge.LJI(wsChannelMsg);
            LIZ();
            return;
        }
        C20437814rN.LIZLLL();
        C20437914rO.LIZ.LIZJ("SDKBridge", "send, but user is overseaNewUser");
        throw new CoderException(-2004);
    }

    @Override // com.bytedance.im.core.dependency.IClientBridge
    public final void handleVoipCmd(long j, long j2, long j3, long j4, int i, boolean z, long j5, JsonElement traceInfo, JsonElement callInfo, JsonElement individual) {
        Intrinsics.checkNotNullParameter(traceInfo, "traceInfo");
        Intrinsics.checkNotNullParameter(callInfo, "callInfo");
        Intrinsics.checkNotNullParameter(individual, "individual");
        C20437814rN.LIZIZ();
        ClientBridgeImpl.LIZ.LJIJJLI(j, j2, j3, j4, i, z, j5, traceInfo, callInfo, individual);
    }
}
