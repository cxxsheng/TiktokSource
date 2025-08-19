package com.ss.android.ugc.aweme.hamlet.impl.message;

import O.O;
import X.C12RX;
import X.C1602880rhj;
import X.C1DGR;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.hamlet.impl.message.HamletMessage;
import com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.IVBridgeModule;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.VBridgeContext;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.annotation.VBridgeMethod;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.annotation.VBridgeParam;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import com.ss.ugc.live.sdk.message.wrsc.data.Common;
import com.ss.ugc.live.sdk.msg.data.SdkMessage;
import com.ss.ugc.live.sdk.platform.MessagePlatform;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class VBChatModule implements IVBridgeModule {
    public final String tag;
    public final String tunnel;

    @Override // com.ss.android.ugc.aweme.hamlet.impl.vbridge.IVBridgeModule
    public String getBridgeTunnel() {
        return this.tunnel;
    }

    public VBChatModule(String tunnel) {
        Intrinsics.checkNotNullParameter(tunnel, "tunnel");
        this.tunnel = tunnel;
        this.tag = "VBChatModule";
    }

    @VBridgeMethod(callName = "startFetchMessage")
    public final void startFetchMessage(@VBridgeParam VBridgeContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C12RX.LIZIZ();
    }

    @VBridgeMethod(callName = "stopFetchMessage")
    public final void stopFetchMessage(@VBridgeParam VBridgeContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LogUtil.LIZ("MessageManger", "stopMessage");
        C1602880rhj c1602880rhj = C12RX.LIZ;
        if (c1602880rhj != null) {
            c1602880rhj.stopMessage(false);
        }
    }

    @VBridgeMethod(callName = "disconnectToChatRoom")
    public final void disconnectToChatRoom(@VBridgeParam(optional = true, value = "roomId") String str, @VBridgeParam VBridgeContext context) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        boolean zLIZ = C12RX.LIZ();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("res", zLIZ);
        context.callBackResult(jSONObject);
    }

    @VBridgeMethod(callName = "connectToChatRoom")
    public final void connectToChatRoom(@VBridgeParam("roomId") String str, @VBridgeParam(optional = true, value = "userId") String str2, @VBridgeParam VBridgeContext context) throws JSONException {
        String str3 = str2;
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy lazy = LogUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init, roomId:");
        sb.append(str);
        sb.append(", userId:");
        sb.append(str3);
        LogUtil.LIZ("MessageManger", StringBuilderCache.release(sb));
        boolean z = true;
        if (str != null && str.length() != 0) {
            try {
                long j = Long.parseLong(str);
                if (str3 == null || str3.length() == 0) {
                    str3 = null;
                }
                C1602880rhj c1602880rhjLIZIZ = MessagePlatform.LIZIZ(50000, "hamlet", j, str3, null, new C1DGR() { // from class: X.12TP
                    @Override // X.C1DGR
                    public final IMessage decode(SdkMessage sdkMessage) {
                        Intrinsics.checkNotNullParameter(sdkMessage, "sdkMessage");
                        try {
                            if (!Intrinsics.areEqual(sdkMessage.method, "WebcastHamletMessage")) {
                                Lazy lazy2 = LogUtil.LIZ;
                                LogUtil.LIZIZ("MessageManger", O.C("decode, method not match:", sdkMessage.method));
                                return null;
                            }
                            HamletMessage hamletMessageDecode = HamletMessage.ADAPTER.decode(sdkMessage.payload);
                            Intrinsics.checkNotNullExpressionValue(hamletMessageDecode, "decode(...)");
                            return new C12TO(hamletMessageDecode, sdkMessage.msg_type);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ham.im.mes.MessageManger$init$1", "dec", "java/lang/Throwable", ProfileManager.VERSION);
                            LogUtil.LIZJ("MessageManger", "decode, error", th);
                            return null;
                        }
                    }
                }, 752);
                c1602880rhjLIZIZ.addMessageListener("WebcastHamletMessage", new OnMessageListener() { // from class: X.12TN
                    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
                    public final void onMessage(IMessage iMessage) throws JSONException {
                        Long l;
                        if (iMessage == null) {
                            LogUtil.LIZIZ("MessageManger", "received message is null");
                            return;
                        }
                        if (iMessage instanceof C12TO) {
                            if (C12TL.LIZJ()) {
                                Lazy lazy2 = LogUtil.LIZ;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("receive message:");
                                sb2.append(((C12TO) iMessage).a);
                                LogUtil.LIZ("MessageManger", StringBuilderCache.release(sb2));
                            } else {
                                Lazy lazy3 = LogUtil.LIZ;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("receive message:");
                                Common common = ((C12TO) iMessage).a.common;
                                if (common != null) {
                                    l = common.msg_id;
                                } else {
                                    l = null;
                                }
                                sb3.append(l);
                                LogUtil.LIZ("MessageManger", StringBuilderCache.release(sb3));
                            }
                            HamletMessage hamletMessage = ((C12TO) iMessage).a;
                            Intrinsics.checkNotNullParameter(hamletMessage, "hamletMessage");
                            Pair[] pairArr = new Pair[2];
                            JSONObject jSONObject = new JSONObject();
                            Common common2 = hamletMessage.common;
                            if (common2 != null) {
                                Long msg_id = common2.msg_id;
                                Intrinsics.checkNotNullExpressionValue(msg_id, "msg_id");
                                jSONObject.put("msg_id", msg_id.longValue());
                                Long room_id = common2.room_id;
                                Intrinsics.checkNotNullExpressionValue(room_id, "room_id");
                                jSONObject.put("room_id", room_id.longValue());
                                Long create_time = common2.create_time;
                                Intrinsics.checkNotNullExpressionValue(create_time, "create_time");
                                jSONObject.put("create_time", create_time.longValue());
                                Long channel_id = common2.channel_id;
                                Intrinsics.checkNotNullExpressionValue(channel_id, "channel_id");
                                jSONObject.put("channel_id", channel_id.longValue());
                            }
                            pairArr[0] = TuplesKt.to("common", jSONObject);
                            pairArr[1] = TuplesKt.to(MiPushMessage.KEY_CONTENT, hamletMessage.content);
                            C12QL.LIZ("didReceiveGroupChat", MapsKt__MapsKt.mapOf(pairArr), null);
                            return;
                        }
                        LogUtil.LIZIZ("MessageManger", "received message is not HamletLiveMessage");
                    }
                });
                C12RX.LIZ = c1602880rhjLIZIZ;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ham.im.mes.MessageManger", "in", "java/lang/Throwable", ProfileManager.VERSION);
                LogUtil.LIZJ("MessageManger", "init, error", th);
            }
            C12RX.LIZIZ();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("res", z);
            context.callBackResult(jSONObject);
        }
        LogUtil.LIZIZ("MessageManger", "init, roomId invalid");
        z = false;
        C12RX.LIZIZ();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("res", z);
        context.callBackResult(jSONObject2);
    }
}
