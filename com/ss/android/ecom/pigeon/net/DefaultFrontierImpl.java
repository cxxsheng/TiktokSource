package com.ss.android.ecom.pigeon.net;

import O.O;
import X.C0HCV;
import X.C0HGS;
import X.C1099760ecF;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.wschannel.ChannelInfo;
import com.bytedance.common.wschannel.MsgSendListener;
import com.bytedance.common.wschannel.WsChannel;
import com.bytedance.common.wschannel.WsChannelSdk2;
import com.bytedance.common.wschannel.app.OnMessageReceiveListener;
import com.bytedance.common.wschannel.event.ConnectEvent;
import com.bytedance.common.wschannel.model.WsChannelMsg;
import com.bytedance.common.wschannel.server.NetworkUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ecom.pigeon.depend.frontier.FrontierMessage;
import com.ss.android.ecom.pigeon.depend.frontier.IFrontierCallBack;
import com.ss.android.ecom.pigeon.depend.frontier.IPigeonFrontierDepend;
import com.ss.android.ecom.pigeon.net.DefaultFrontierImpl;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class DefaultFrontierImpl implements IPigeonFrontierDepend {
    public ChannelInfo LIZ;
    public ChannelInfo.Builder LIZIZ;
    public WsChannel LIZJ;
    public int LIZLLL;
    public boolean LJ;
    public String LJFF = "";
    public final Set<IFrontierCallBack> LJI = new LinkedHashSet();
    public final C1099760ecF LJII = new OnMessageReceiveListener() { // from class: X.0ecF
        @Override // com.bytedance.common.wschannel.app.OnMessageReceiveListener
        public final void onReceiveMsg(WsChannelMsg wsChannelMsg) {
            if (wsChannelMsg == null) {
                return;
            }
            DefaultFrontierImpl defaultFrontierImpl = this.LIZ;
            synchronized (defaultFrontierImpl.LJI) {
                for (IFrontierCallBack iFrontierCallBack : defaultFrontierImpl.LJI) {
                    FrontierMessage frontierMessage = new FrontierMessage();
                    frontierMessage.setMethod(wsChannelMsg.getMethod());
                    frontierMessage.setService(wsChannelMsg.getService());
                    String payloadEncoding = wsChannelMsg.getPayloadEncoding();
                    Intrinsics.checkNotNullExpressionValue(payloadEncoding, "wsChannelMsg.payloadEncoding");
                    frontierMessage.setPayloadEncoding(payloadEncoding);
                    frontierMessage.setPayload(wsChannelMsg.getPayload());
                    iFrontierCallBack.onReceiveFrontierMessage(frontierMessage);
                }
            }
        }

        @Override // com.bytedance.common.wschannel.app.OnMessageReceiveListener
        public void onReceiveConnectEvent(ConnectEvent connectEvent, JSONObject jSONObject) {
            if (connectEvent == null) {
                return;
            }
            DefaultFrontierImpl defaultFrontierImpl = this.LIZ;
            synchronized (defaultFrontierImpl.LJI) {
                Iterator<IFrontierCallBack> it = defaultFrontierImpl.LJI.iterator();
                while (it.hasNext()) {
                    it.next().onFrontierEvent(connectEvent.connectionState.getTypeValue(), jSONObject);
                }
            }
        }
    };

    @Override // com.ss.android.ecom.pigeon.depend.frontier.IPigeonFrontierDepend
    public final boolean isFrontierConnected() {
        WsChannel wsChannel = this.LIZJ;
        if (wsChannel != null) {
            return wsChannel.isConnected();
        }
        return false;
    }

    @Override // com.ss.android.ecom.pigeon.depend.frontier.IPigeonFrontierDepend
    public final void tryDisconnect() {
        synchronized (this) {
            WsChannel wsChannel = this.LIZJ;
            if (wsChannel != null) {
                wsChannel.unregister();
            }
            this.LIZJ = null;
        }
    }

    @Override // com.ss.android.ecom.pigeon.depend.frontier.IPigeonFrontierDepend
    public final void addPsmIdentifier(int i) {
        IPigeonFrontierDepend.DefaultImpls.addPsmIdentifier(this, i);
    }

    @Override // com.ss.android.ecom.pigeon.depend.frontier.IPigeonFrontierDepend
    public final void onFrontierHeaderChanged(Map<String, String> extraArg) {
        Intrinsics.checkNotNullParameter(extraArg, "extraArg");
        synchronized (this) {
            ChannelInfo.Builder builder = this.LIZIZ;
            if (builder != null) {
                builder.extras(extraArg);
                ChannelInfo channelInfoBuilder = builder.builder();
                this.LIZ = channelInfoBuilder;
                WsChannel wsChannel = this.LIZJ;
                if (wsChannel != null) {
                    wsChannel.onParamChanged(channelInfoBuilder);
                }
            }
        }
    }

    @Override // com.ss.android.ecom.pigeon.depend.frontier.IPigeonFrontierDepend
    public final void registerListener(IFrontierCallBack frontierCallBack) {
        Intrinsics.checkNotNullParameter(frontierCallBack, "frontierCallBack");
        synchronized (this.LJI) {
            this.LJI.add(frontierCallBack);
        }
    }

    @Override // com.ss.android.ecom.pigeon.depend.frontier.IPigeonFrontierDepend
    public final void removeListener(IFrontierCallBack frontierCallBack) {
        Intrinsics.checkNotNullParameter(frontierCallBack, "frontierCallBack");
        synchronized (this.LJI) {
            this.LJI.remove(frontierCallBack);
        }
    }

    @Override // com.ss.android.ecom.pigeon.depend.frontier.IPigeonFrontierDepend
    public final void tryConnect(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        synchronized (this) {
            ChannelInfo channelInfo = this.LIZ;
            if (channelInfo != null) {
                if (this.LIZJ != null) {
                    if (!isFrontierConnected()) {
                        onFrontierHeaderChanged(MapsKt__MapsKt.emptyMap());
                    }
                    return;
                }
                this.LIZJ = WsChannelSdk2.registerChannel(context, channelInfo, this.LJII);
            }
        }
    }

    @Override // com.ss.android.ecom.pigeon.depend.frontier.IPigeonFrontierDepend
    public final void initFrontierConfig(IPigeonFrontierDepend.FrontierConfig config) {
        int i;
        Intrinsics.checkNotNullParameter(config, "config");
        synchronized (this) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(config.getUrl());
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("access_key", LIZ(String.valueOf(config.getFpId()), config.getAppKey(), config.getDeviceId()));
            linkedHashMap.put("wid", "0");
            NetworkUtils.NetworkType networkType = NetworkUtils.getNetworkType(config.getContext());
            Intrinsics.checkNotNullExpressionValue(networkType, "getNetworkType(config.context)");
            int i2 = C0HCV.LIZ[networkType.ordinal()];
            if (i2 != 1) {
                i = 2;
                if (i2 != 2) {
                    i = 3;
                    if (i2 != 3) {
                        i = 4;
                        if (i2 != 4) {
                            i = 0;
                        }
                    }
                }
            } else {
                i = 1;
            }
            linkedHashMap.put("ne", String.valueOf(i));
            linkedHashMap.put("device_platform", "android");
            linkedHashMap.put("client_version", String.valueOf(config.getUpdateVersionCode()));
            this.LIZLLL = config.getPigeonChannelId();
            this.LJ = config.getUsingBOE();
            if (config.getEnv().length() > 0) {
                this.LJFF = config.getEnv();
                linkedHashMap.put("x-tt-env", config.getEnv());
                if (!this.LJ) {
                    linkedHashMap.put("x-use-ppe", ProfileManager.VERSION);
                } else {
                    linkedHashMap.put("x-use-boe", ProfileManager.VERSION);
                }
            }
            if (config.getToken().length() > 0) {
                linkedHashMap.put("token", config.getToken());
            }
            for (Map.Entry<String, String> entry : config.getExtraArg().entrySet()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
            ChannelInfo.Builder builderCreate = ChannelInfo.Builder.create(this.LIZLLL);
            builderCreate.setFPID(config.getFpId());
            builderCreate.setAid(config.getAppId());
            builderCreate.setAppVersion(config.getUpdateVersionCode());
            builderCreate.setAppKey(config.getAppKey());
            builderCreate.setDeviceId(config.getDeviceId());
            builderCreate.setInstallId(config.getInstallId());
            builderCreate.urls(arrayList);
            builderCreate.extras(linkedHashMap);
            this.LIZIZ = builderCreate;
            this.LIZ = builderCreate.builder();
            tryDisconnect();
        }
    }

    public final String LIZ(String str, String str2, String str3) throws NoSuchAlgorithmException {
        String strC = O.C(str, str2, str3, "f8a69f1719916z");
        if (strC != null) {
            try {
                if (strC.length() != 0) {
                    MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                    Charset charsetForName = Charset.forName("UTF-8");
                    Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(charsetName)");
                    byte[] bytes = strC.getBytes(charsetForName);
                    Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
                    messageDigest.update(bytes);
                    return C0HGS.LIZ(messageDigest.digest());
                }
                return "";
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.ne.DigestUtilsForNet", "mdhex", "java/lang/Exception", ProfileManager.VERSION);
                return "";
            }
        }
        return "";
    }

    @Override // com.ss.android.ecom.pigeon.depend.frontier.IPigeonFrontierDepend
    public final void sendFrontierMessage(Context context, String payloadType, int i, int i2, String encodeType, byte[] payload, long j, List<Pair<String, String>> list) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(payloadType, "payloadType");
        Intrinsics.checkNotNullParameter(encodeType, "encodeType");
        Intrinsics.checkNotNullParameter(payload, "payload");
        if (!isFrontierConnected()) {
            tryConnect(context);
        }
        WsChannelMsg.Builder builderCreate = WsChannelMsg.Builder.create(this.LIZLLL);
        builderCreate.setService(i);
        builderCreate.setMethod(i2);
        builderCreate.setPayload(payload);
        builderCreate.setPayloadType(payloadType);
        builderCreate.setPayloadEncoding(encodeType);
        builderCreate.setSeqId(j);
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                builderCreate.addMsgHeader((String) pair.getFirst(), (String) pair.getSecond());
            }
        }
        if (this.LJFF.length() > 0) {
            builderCreate.addMsgHeader("x-tt-env", this.LJFF);
            if (!this.LJ) {
                builderCreate.addMsgHeader("x-use-ppe", ProfileManager.VERSION);
            } else {
                builderCreate.addMsgHeader("x-use-boe", ProfileManager.VERSION);
            }
        }
        WsChannel wsChannel = this.LIZJ;
        if (wsChannel != null) {
            wsChannel.sendMsg(builderCreate.build(), new MsgSendListener() { // from class: X.1DF8
                @Override // com.bytedance.common.wschannel.MsgSendListener
                public final void onSendResult(WsChannelMsg wsChannelMsg, boolean z) {
                }
            });
        }
    }
}
