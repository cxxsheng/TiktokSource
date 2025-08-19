package org.chromium.wschannel;

import X.C155Y;
import X.C1HW3;
import android.content.Context;
import android.content.Intent;
import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.common.wschannel.channel.IWsChannelClient;
import com.bytedance.common.wschannel.model.WsChannelMsg;
import com.bytedance.memoryx.StringBuilderCache;
import com.ttnet.org.chromium.net.TTWebsocketConnection;
import com.ttnet.org.chromium.net.impl.CronetFrontierClient;
import com.ttnet.org.chromium.net.impl.TTServiceInfo;
import com.ttnet.org.chromium.net.impl.UserAgent;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public class MySelfChannelImpl implements IWsChannelClient, WeakHandler.IHandler {
    public static String WSCHANNEL_ACTION_BACK;
    public static String WSCHANNEL_ACTION_FORE;
    public static String sPackageName;
    public static volatile String sUserAgent;
    public Context mContext;
    public C1HW3 mFrontierConnection;
    public IWsChannelClient mWsChannelClient;

    @Override // com.bytedance.common.wschannel.channel.IWsChannelClient
    public void onNetworkStateChanged(int i) {
    }

    public static String getDefaultUserAgent() {
        return sUserAgent;
    }

    @Override // com.bytedance.common.wschannel.channel.IWsChannelClient
    public void destroy() {
        C1HW3 c1hw3 = this.mFrontierConnection;
        if (c1hw3 != null) {
            c1hw3.LIZ();
        }
    }

    @Override // com.bytedance.common.wschannel.channel.IWsChannelClient
    public void stopConnection() {
        C1HW3 c1hw3 = this.mFrontierConnection;
        if (c1hw3 != null) {
            c1hw3.LIZ();
        }
    }

    @Override // com.bytedance.common.wschannel.channel.IWsChannelClient
    public boolean privateProtocolEnabled() {
        C1HW3 c1hw3 = this.mFrontierConnection;
        if (c1hw3 != null) {
            return c1hw3.LIZIZ.get();
        }
        return false;
    }

    @Override // com.bytedance.common.wschannel.channel.IWsChannelClient
    public boolean privateProtocolProxyEnabled() {
        C1HW3 c1hw3 = this.mFrontierConnection;
        if (c1hw3 != null) {
            return c1hw3.LIZJ.get();
        }
        return false;
    }

    @Override // com.bytedance.common.wschannel.channel.IWsChannelClient
    public boolean isConnected() {
        TTWebsocketConnection tTWebsocketConnection;
        CronetFrontierClient cronetFrontierClient;
        C1HW3 c1hw3 = this.mFrontierConnection;
        if (c1hw3 == null) {
            return false;
        }
        if (c1hw3.LIZIZ.get() && (cronetFrontierClient = c1hw3.LJII) != null) {
            return cronetFrontierClient.isConnected();
        }
        if (c1hw3.LIZIZ.get() || (tTWebsocketConnection = c1hw3.LJIIJJI) == null) {
            return false;
        }
        return tTWebsocketConnection.isConnected();
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public void handleMsg(Message message) {
        Logger.debug();
    }

    @Override // com.bytedance.common.wschannel.channel.IWsChannelClient
    public void onMessage(WsChannelMsg wsChannelMsg) {
        IWsChannelClient iWsChannelClient = this.mWsChannelClient;
        if (iWsChannelClient != null) {
            iWsChannelClient.onMessage(wsChannelMsg);
        }
    }

    @Override // com.bytedance.common.wschannel.channel.IWsChannelClient
    public void registerService(int i) {
        C1HW3 c1hw3 = this.mFrontierConnection;
        if (c1hw3 != null) {
            c1hw3.getClass();
        }
    }

    @Override // com.bytedance.common.wschannel.channel.IWsChannelClient
    public void unregisterService(int i) {
        C1HW3 c1hw3 = this.mFrontierConnection;
        if (c1hw3 != null) {
            c1hw3.getClass();
        }
    }

    @Override // com.bytedance.common.wschannel.channel.IWsChannelClient
    public void onMessage(byte[] bArr) {
        IWsChannelClient iWsChannelClient = this.mWsChannelClient;
        if (iWsChannelClient != null) {
            iWsChannelClient.onMessage(bArr);
        }
    }

    @Override // com.bytedance.common.wschannel.channel.IWsChannelClient
    public void onConnection(JSONObject jSONObject) throws JSONException {
        if (this.mWsChannelClient != null) {
            try {
                jSONObject.put("channel_type", 1);
            } catch (JSONException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            this.mWsChannelClient.onConnection(jSONObject);
        }
    }

    @Override // com.bytedance.common.wschannel.channel.IWsChannelClient
    public void onAppStateChanged(int i) {
        Intent intent = new Intent();
        if (i == 1) {
            intent.setAction(WSCHANNEL_ACTION_FORE);
            if (!TextUtils.isEmpty(sPackageName)) {
                intent.setPackage(sPackageName);
            }
            this.mContext.sendBroadcast(intent);
            return;
        }
        if (i != 2) {
            return;
        }
        intent.setAction(WSCHANNEL_ACTION_BACK);
        if (!TextUtils.isEmpty(sPackageName)) {
            intent.setPackage(sPackageName);
        }
        this.mContext.sendBroadcast(intent);
    }

    @Override // com.bytedance.common.wschannel.channel.IWsChannelClient
    public boolean sendMessage(byte[] bArr) {
        Logger.debug();
        C1HW3 c1hw3 = this.mFrontierConnection;
        if (c1hw3 == null) {
            return false;
        }
        if (c1hw3.LIZIZ.get() && this.mFrontierConnection.LIZJ.get()) {
            C1HW3 c1hw32 = this.mFrontierConnection;
            c1hw32.getClass();
            Logger.debug();
            CronetFrontierClient cronetFrontierClient = c1hw32.LJII;
            if (cronetFrontierClient == null || bArr == null) {
                return false;
            }
            if (!cronetFrontierClient.isServiceExisted(1) && c1hw32.LJII != null) {
                c1hw32.LJII.registerService(new TTServiceInfo(1, new C155Y(c1hw32)), null, null);
            }
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(bArr.length);
            byteBufferAllocateDirect.put(bArr);
            c1hw32.LJII.sendMessage(1, null, byteBufferAllocateDirect);
            return true;
        }
        C1HW3 c1hw33 = this.mFrontierConnection;
        c1hw33.getClass();
        Logger.debug();
        if (c1hw33.LJIIJJI == null) {
            return false;
        }
        ByteBuffer byteBufferAllocateDirect2 = ByteBuffer.allocateDirect(bArr.length);
        byteBufferAllocateDirect2.put(bArr);
        c1hw33.LJIIJJI.asyncSendBinary(byteBufferAllocateDirect2);
        return true;
    }

    @Override // com.bytedance.common.wschannel.channel.IWsChannelClient
    public boolean sendMessage(WsChannelMsg wsChannelMsg) {
        String[] strArr;
        Logger.debug();
        C1HW3 c1hw3 = this.mFrontierConnection;
        boolean z = false;
        if (c1hw3 == null) {
            return false;
        }
        c1hw3.getClass();
        Logger.debug();
        if (c1hw3.LJII == null || wsChannelMsg == null) {
            return false;
        }
        int service = wsChannelMsg.getService();
        if (service == 9000 && wsChannelMsg.getMethod() == 4) {
            Iterator<WsChannelMsg.MsgHeader> it = wsChannelMsg.getMsgHeaders().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                WsChannelMsg.MsgHeader next = it.next();
                if (next != null && "IsBackground".equals(next.getKey())) {
                    String value = next.getValue();
                    if (value.equals(ProfileManager.VERSION)) {
                        c1hw3.LJIIIZ = 1;
                    } else if (value.equals("0")) {
                        c1hw3.LJIIIZ = 0;
                    }
                    if (c1hw3.LJIIJ && c1hw3.LJIIIZ != -1) {
                        CronetFrontierClient cronetFrontierClient = c1hw3.LJII;
                        if (c1hw3.LJIIIZ == 1) {
                            z = true;
                        }
                        cronetFrontierClient.reportAppStateChange(z);
                    }
                }
            }
        } else {
            ArrayList arrayList = new ArrayList();
            arrayList.add("method_id");
            arrayList.add(String.valueOf(wsChannelMsg.getMethod()));
            if (!TextUtils.isEmpty(wsChannelMsg.getPayloadType())) {
                arrayList.add("payload_type");
                arrayList.add(wsChannelMsg.getPayloadType());
            }
            if (!TextUtils.isEmpty(wsChannelMsg.getPayloadEncoding())) {
                arrayList.add("payload_encoding");
                arrayList.add(wsChannelMsg.getPayloadEncoding());
            }
            if (wsChannelMsg.getMsgHeaders() == null) {
                strArr = (String[]) arrayList.toArray(new String[0]);
            } else {
                for (WsChannelMsg.MsgHeader msgHeader : wsChannelMsg.getMsgHeaders()) {
                    if (!TextUtils.isEmpty(msgHeader.getKey()) && !TextUtils.isEmpty(msgHeader.getValue())) {
                        arrayList.add(msgHeader.getKey());
                        arrayList.add(msgHeader.getValue());
                    }
                }
                strArr = (String[]) arrayList.toArray(new String[0]);
            }
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(wsChannelMsg.getPayload().length);
            byteBufferAllocateDirect.put(wsChannelMsg.getPayload());
            c1hw3.LJII.sendMessage(service, strArr, byteBufferAllocateDirect);
            Logger.debug();
        }
        return true;
    }

    @Override // com.bytedance.common.wschannel.channel.IWsChannelClient
    public void onParameterChange(Map<String, Object> map, List<String> list) throws NumberFormatException {
        C1HW3 c1hw3 = this.mFrontierConnection;
        if (c1hw3 != null) {
            c1hw3.LIZ();
        }
        openConnection(map, list);
    }

    @Override // com.bytedance.common.wschannel.channel.IWsChannelClient
    public void init(Context context, IWsChannelClient iWsChannelClient) {
        Logger.debug();
        this.mContext = context;
        sPackageName = context.getPackageName();
        this.mWsChannelClient = iWsChannelClient;
        this.mFrontierConnection = new C1HW3(this);
        if (TextUtils.isEmpty(sUserAgent)) {
            try {
                sUserAgent = UserAgent.from(context);
            } catch (Throwable unused) {
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.mContext.getPackageName());
        sb.append(".wschannel.APP_BACKGROUND");
        WSCHANNEL_ACTION_BACK = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.mContext.getPackageName());
        sb2.append(".wschannel.APP_FOREGROUND");
        WSCHANNEL_ACTION_FORE = StringBuilderCache.release(sb2);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(28:34|(1:36)(1:54)|37|(4:39|(1:41)(2:51|(0))|42|(7:58|60|(2:62|114)|68|202|69|72)(2:48|(9:196|55|(2:57|59)(0)|60|(0)|68|202|69|72)(0)))|73|(1:75)|76|(1:120)(21:79|(1:119)|84|(1:86)(2:109|(3:113|(4:116|(3:216|118|219)(1:218)|217|114)|215))|87|(2:89|(3:91|(2:93|(1:208)(3:198|99|(2:101|209)(2:102|(2:104|210)(2:105|(2:107|204)(1:211)))))(1:205)|108))|190|121|(1:125)|126|(1:130)|131|(4:133|(1:135)|136|(1:138))|141|(2:143|(3:147|(1:149)(1:162)|150))|151|(9:153|(1:155)|156|(3:158|(1:160)|161)|200|163|(1:165)|166|167)|168|(4:171|(2:173|213)(1:214)|174|169)|212|221)|(1:83)(0)|84|(0)(0)|87|(0)|190|121|(2:123|125)|126|(2:128|130)|131|(0)|141|(0)|151|(0)|168|(1:169)|212|221) */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x02b1, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x02b2, code lost:
    
        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0292 A[Catch: all -> 0x02b1, TryCatch #0 {all -> 0x02b1, blocks: (B:121:0x0267, B:123:0x0270, B:125:0x0276, B:126:0x0279, B:128:0x0281, B:130:0x0287, B:131:0x028a, B:133:0x0292, B:135:0x029c, B:136:0x02a1, B:138:0x02ab), top: B:190:0x0267 }] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x03b5  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01aa  */
    /* JADX WARN: Type inference failed for: r17v1, types: [X.19ni, java.lang.Object] */
    @Override // com.bytedance.common.wschannel.channel.IWsChannelClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void openConnection(final java.util.Map<java.lang.String, java.lang.Object> r25, final java.util.List<java.lang.String> r26) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 1025
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.chromium.wschannel.MySelfChannelImpl.openConnection(java.util.Map, java.util.List):void");
    }

    @Override // com.bytedance.common.wschannel.channel.IWsChannelClient
    public void onServiceConnectEvent(int i, boolean z, String str) {
        IWsChannelClient iWsChannelClient = this.mWsChannelClient;
        if (iWsChannelClient != null) {
            iWsChannelClient.onServiceConnectEvent(i, z, str);
        }
    }
}
