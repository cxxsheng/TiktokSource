package com.ss.android.ecom.pigeon.imcloudproxy;

import X.C1099910ecU;
import X.C1100740edp;
import X.C1100770eds;
import android.content.Context;
import com.ss.android.ecom.pigeon.imcloudproxy.depend.IMProxyBridge;
import java.util.Map;

/* loaded from: classes19.dex */
public interface IMProxyClient {
    void LIZ(IMProxyMessage iMProxyMessage, boolean z, C1099910ecU c1099910ecU);

    void LIZIZ(C1100770eds c1100770eds);

    void LIZJ(IMProxyMessage iMProxyMessage, boolean z, C1100740edp c1100740edp);

    void activate();

    void addMessage(IMProxyMessage iMProxyMessage, IMProxyCallback<IMProxyMessage> iMProxyCallback);

    IMProxyAttachment createAttachment();

    IMProxyConversationModel createConversationModel(String str);

    IMProxyOptions createDefaultOption();

    IMProxyHttpResponseBuilder createHttpResponseBuilder();

    IMProxyMessageModel createMessageModel(String str, boolean z, boolean z2);

    IMProxyMessageBuilder createMsgBuilder();

    void deactivate();

    void deleteDB(String str, String str2);

    String findConversationIdByUid(int i, long j);

    IMProxyConvReadInfoHelper getConvReadInfoHelper();

    IMProxyConversationListModel getConversationListModel();

    void getMsgByServerId(long j, IMProxyConversation iMProxyConversation, IMProxyCallback<IMProxyMessage> iMProxyCallback);

    IMProxyOptions getOption();

    long getUidFromConversationId(String str);

    void init(Context context, IMProxyOptions iMProxyOptions, IMProxyMonitor iMProxyMonitor);

    boolean isLogin();

    void login();

    void logout();

    void onGetWsMsg(String str, byte[] bArr);

    void onWsConnFailed();

    void onWsConnSucc();

    void queryMessage(String str, String str2, IMProxyCallback<IMProxyMessage> iMProxyCallback);

    void refreshToken();

    void registerGlobal(IMProxyMessageObserver iMProxyMessageObserver);

    void registerGlobal(IMProxyReadInfoUpdateListener iMProxyReadInfoUpdateListener);

    void release();

    void removeGlobal(IMProxyReadInfoUpdateListener iMProxyReadInfoUpdateListener);

    void sendMessage(IMProxyMessage iMProxyMessage, IMProxyCallback<IMProxyMessage> iMProxyCallback);

    void setAbsBridge(IMProxyBridge iMProxyBridge);

    void setRequestTimestampListener(IMProxyRequestTimeListener iMProxyRequestTimeListener);

    void updateMessage(IMProxyMessage iMProxyMessage, IMProxyCallback<IMProxyMessage> iMProxyCallback);

    void updateMessageLocalExtOnly(String str, Map<String, String> map, IMProxyCallback<IMProxyMessage> iMProxyCallback);

    public static final class DefaultImpls {
        public static void activate(IMProxyClient iMProxyClient) {
            iMProxyClient.login();
        }

        public static void deactivate(IMProxyClient iMProxyClient) {
            iMProxyClient.logout();
        }
    }
}
