package com.bytedance.im.core.dependency;

import X.InterfaceC20413314nQ;
import X.InterfaceC20431714qO;
import android.content.Context;
import com.bytedance.im.core.abtest.AllExprCollection;
import com.bytedance.im.core.client.RequestZTInfo;
import com.bytedance.im.core.client.TrustedCertAuth;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.SilentCommandMessage;
import com.bytedance.im.core.module.http.HttpCallback;
import com.bytedance.im.core.module.http.HttpRequest;
import com.bytedance.im.core.utils.IHostUtils;
import com.google.gson.JsonElement;
import com.tencent.wcdb.base.WCDBException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.RejectedExecutionHandler;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public interface IClientBridge {

    /* renamed from: com.bytedance.im.core.dependency.IClientBridge$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static boolean $default$canShowEmptyConversation(IClientBridge iClientBridge, Conversation conversation) {
            return false;
        }

        public static boolean $default$dropWSRequest(IClientBridge iClientBridge, String str) {
            return false;
        }

        public static boolean $default$enableNewUserSplitDbAB(IClientBridge iClientBridge) {
            return false;
        }

        public static boolean $default$enableStranger(IClientBridge iClientBridge) {
            return true;
        }

        public static String $default$getAccess(IClientBridge iClientBridge) {
            return "douyin_main";
        }

        public static byte[] $default$getAiChatContext(IClientBridge iClientBridge, Conversation conversation, Message message) {
            return null;
        }

        public static String $default$getBizInfo(IClientBridge iClientBridge) {
            return "";
        }

        public static String $default$getBizName(IClientBridge iClientBridge) {
            return "douyin";
        }

        public static String $default$getPrefix(IClientBridge iClientBridge) {
            return "";
        }

        public static TrustedCertAuth $default$getTrustedCertAuth(IClientBridge iClientBridge) {
            return null;
        }

        public static void $default$interceptBuildLocalConversation(IClientBridge iClientBridge, Conversation conversation) {
        }

        public static boolean $default$isAppBackground(IClientBridge iClientBridge) {
            return false;
        }

        public static void $default$logD(IClientBridge iClientBridge, String str) {
        }

        public static boolean $default$matchNewUserSingleAB(IClientBridge iClientBridge) {
            return false;
        }

        public static boolean $default$matchNewUserSplitAB(IClientBridge iClientBridge) {
            return false;
        }

        public static boolean $default$needUpdateConvTime(IClientBridge iClientBridge, Message message) {
            return true;
        }

        public static void $default$onAuthError(IClientBridge iClientBridge, int i) {
        }

        public static boolean $default$onDiskFullDbCorruption(IClientBridge iClientBridge, boolean z, String str, WCDBException wCDBException, Function1 function1) {
            return false;
        }

        public static void $default$onGlobalMsgPulled(IClientBridge iClientBridge, boolean z, boolean z2) {
        }

        public static void $default$onInitMsgMetrics(IClientBridge iClientBridge, String str, JSONObject jSONObject) {
        }

        public static void $default$onRecentLinkEnd(IClientBridge iClientBridge, int i, String str, int i2, int i3, boolean z) {
        }

        public static void $default$onRecentLinkStart(IClientBridge iClientBridge, int i, String str) {
        }

        public static void $default$reportException(IClientBridge iClientBridge, Throwable th, String str) {
        }

        public static void $default$transformSafeReaders(IClientBridge iClientBridge, Map map, Function2 function2) {
        }

        public static boolean $default$updateMsgWhenWriteFail(IClientBridge iClientBridge, int i) {
            return false;
        }

        public static boolean $default$waitForNoWait(IClientBridge iClientBridge) {
            return false;
        }
    }

    void addGroupSilentNotice(String str, SilentCommandMessage silentCommandMessage);

    Object attachMessageContent(Message message, boolean z);

    boolean canSeeTopMsg(String str);

    int canShowConversation(Conversation conversation);

    boolean canShowEmptyConversation(Conversation conversation);

    boolean canUpdateMsgTableFlag();

    void connectWs();

    boolean contentOpt();

    void disconnectWs();

    void doDBProxy();

    boolean dropWSRequest(String str);

    boolean enableNewUserSplitDbAB();

    boolean enableStranger();

    boolean enableTop(Message message);

    boolean forbidReportUnreadCount();

    String getAccess();

    byte[] getAiChatContext(Conversation conversation, Message message);

    AllExprCollection getAllExprCollection();

    int getAppId();

    int getAppVersion();

    long getAvgDeltaTimeFromServer();

    String getBizInfo();

    String getBizName();

    InterfaceC20413314nQ getCSBBoxBridge();

    long getDeltaTimeFromServer();

    String getDeviceId();

    long getExpiredTime();

    IExtendMsgHandler getExtendMsgHandler();

    IHostUtils getHostUtils();

    int getImAppId();

    String getPrefix();

    RejectedExecutionHandler getRejectedExecutionHandler();

    Map<String, String> getRequestCommonHeader();

    InterfaceC20431714qO getSearchBridge();

    String getSecUid();

    String getToken();

    TrustedCertAuth getTrustedCertAuth();

    long getUid();

    RequestZTInfo getZTInfo(String str, String str2);

    void handleFeedShareEndCmd(long j, long j2);

    void handleVoipCmd(long j, long j2, long j3, long j4, int i, boolean z, long j5, JsonElement jsonElement, JsonElement jsonElement2, JsonElement jsonElement3);

    boolean imReduction();

    void interceptBuildLocalConversation(Conversation conversation);

    boolean interceptNoWsPullLink();

    boolean isAppBackground();

    boolean isContentClassMatch(Message message, Object obj);

    boolean isEnableMessageNotFloatAndNotHint();

    boolean isLocalTest();

    boolean isMainProcess();

    boolean isNetAvailable();

    boolean isNewUser();

    boolean isWsConnected();

    ISP kevaSP(String str);

    void logD(String str);

    void logRequest(int i);

    boolean matchNewUserSingleAB();

    boolean matchNewUserSplitAB();

    boolean needUpdateConvTime(Message message);

    void onAuthError(int i);

    boolean onDiskFullDbCorruption(boolean z, String str, WCDBException wCDBException, Function1<Double, Unit> function1);

    void onGlobalMsgPulled(boolean z, boolean z2);

    void onGlobalPulling(int i, int i2);

    void onIMClientLogin();

    void onIMInitPageResult(int i, long j, long j2);

    void onIMInitResult(int i, int i2);

    void onInitMsgMetrics(String str, JSONObject jSONObject);

    void onLocalPush(List<Message> list);

    void onPullMsg(int i, int i2);

    void onPullRecentMsg(int i, String str, int i2);

    void onRecentLinkEnd(int i, String str, int i2, int i3, boolean z);

    void onRecentLinkStart(int i, String str);

    void onTokenInvalid(int i);

    Object parseMessageContentOpt(Message message);

    void pullUserMessage(int i, String str);

    void reportException(Throwable th, String str);

    void send(String str, int i, long j, String str2, byte[] bArr, boolean z);

    void sendHttp(HttpRequest httpRequest, HttpCallback httpCallback);

    void showMainThreadDBDebug(Context context, Throwable th, String str);

    void transformSafeReaders(Map<Message, Pair<List<Long>, List<Long>>> map, Function2<Map<Long, List<Long>>, List<Long>, Unit> function2);

    boolean updateMsgWhenWriteFail(int i);

    float uploadMainDBStackRate();

    boolean waitForNoWait();
}
