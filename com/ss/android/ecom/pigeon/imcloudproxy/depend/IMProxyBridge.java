package com.ss.android.ecom.pigeon.imcloudproxy.depend;

import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyHttpCallback;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyHttpRequest;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessage;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessageBody;
import java.util.List;

/* loaded from: classes37.dex */
public interface IMProxyBridge {
    int genMsgSvrStatus(IMProxyMessage iMProxyMessage);

    int getAppId();

    String getDeviceId();

    int getImAppId();

    String getSecUid();

    String getToken();

    long getUid();

    void hackMessage(IMProxyMessageBody iMProxyMessageBody, int i);

    boolean interceptNoWsPullLink();

    boolean isMainProcess();

    boolean isMsgUnread(IMProxyMessage iMProxyMessage);

    boolean isNetAvailable();

    boolean isWsConnected();

    void onIMInitPageResult(int i, long j, long j2);

    void onIMInitResult(int i, int i2);

    void onLocalPush(List<IMProxyMessage> list);

    void onNewMsgNotify(IMProxyMessageBody iMProxyMessageBody);

    void onPullMsg(int i, int i2);

    void onTokenInvalid(int i);

    void send(int i, long j, String str, byte[] bArr);

    void sendHttp(IMProxyHttpRequest iMProxyHttpRequest, IMProxyHttpCallback iMProxyHttpCallback);
}
