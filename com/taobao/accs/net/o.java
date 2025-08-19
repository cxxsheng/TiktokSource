package com.taobao.accs.net;

import anet.channel.Session;
import anet.channel.SessionCenter;
import anet.channel.entity.ConnType;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.taobao.accs.data.Message;
import com.taobao.accs.utl.ALog;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.Objects;

/* loaded from: classes3.dex */
public class o implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Message a;
    public final /* synthetic */ k b;

    @Override // java.lang.Runnable
    public void run() {
        boolean z;
        int length;
        int id;
        int length2;
        int type = this.a.getType();
        try {
            if (ALog.isPrintLog(ALog.Level.D) || "accs-impaas".equals(this.a.serviceId)) {
                ALog.e(this.b.c(), "sendMessage start", "dataId", this.a.getDataId(), "type", Message.MsgType.name(type));
            }
            if (type == 1) {
                Message message = this.a;
                if (message.host == null) {
                    this.b.e.a(message, -5);
                } else {
                    SessionCenter sessionCenter = SessionCenter.getInstance(this.b.i.getAppKey());
                    this.b.a(sessionCenter, this.a.host.getHost(), false);
                    try {
                        Session throwsException = sessionCenter.getThrowsException(this.a.host.toString(), ConnType.TypeLevel.SPDY, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
                        if (throwsException != null) {
                            Message message2 = this.a;
                            k kVar = this.b;
                            byte[] bArrBuild = message2.build(kVar.d, kVar.c);
                            if (!"accs".equals(this.a.serviceId) && !"accs-impaas".equals(this.a.serviceId)) {
                                if (ALog.isPrintLog(ALog.Level.I)) {
                                    String strC = this.b.c();
                                    Object[] objArr = new Object[10];
                                    objArr[0] = "dataId";
                                    objArr[1] = this.a.getDataId();
                                    objArr[2] = MiPushCommandMessage.KEY_COMMAND;
                                    Message message3 = this.a;
                                    objArr[3] = message3.command;
                                    objArr[4] = "host";
                                    objArr[5] = message3.host;
                                    objArr[6] = "len";
                                    if (bArrBuild == null) {
                                        length2 = 0;
                                    } else {
                                        length2 = bArrBuild.length;
                                    }
                                    objArr[7] = Integer.valueOf(length2);
                                    objArr[8] = "utdid";
                                    objArr[9] = this.b.j;
                                    ALog.d(strC, "sendMessage", objArr);
                                }
                            } else {
                                String strC2 = this.b.c();
                                Object[] objArr2 = new Object[10];
                                objArr2[0] = "dataId";
                                objArr2[1] = this.a.getDataId();
                                objArr2[2] = MiPushCommandMessage.KEY_COMMAND;
                                Message message4 = this.a;
                                objArr2[3] = message4.command;
                                objArr2[4] = "host";
                                objArr2[5] = message4.host;
                                objArr2[6] = "len";
                                if (bArrBuild == null) {
                                    length = 0;
                                } else {
                                    length = bArrBuild.length;
                                }
                                objArr2[7] = Integer.valueOf(length);
                                objArr2[8] = "utdid";
                                objArr2[9] = this.b.j;
                                ALog.e(strC2, "sendMessage", objArr2);
                            }
                            this.a.setSendTime(System.currentTimeMillis());
                            Objects.requireNonNull(bArrBuild);
                            if (bArrBuild.length > 49152 && this.a.command.intValue() != 102) {
                                this.b.e.a(this.a, -4);
                            } else {
                                this.b.e.a(this.a);
                                Message message5 = this.a;
                                if (message5.isAck) {
                                    id = -message5.getMsgId().getId();
                                } else {
                                    id = message5.getMsgId().getId();
                                }
                                if (this.a.isAck) {
                                    this.b.l.put(Integer.valueOf(id), this.a);
                                }
                                throwsException.sendCustomFrame(id, bArrBuild, CameraPositionSearchWaitTime.DEFAULT);
                                this.b.a(this.a.getDataId(), this.b.i.isQuickReconnect(), this.a.timeout);
                            }
                        }
                    } catch (Exception e) {
                        ALog.e(this.b.c(), "get session null", e, new Object[0]);
                    }
                    z = false;
                    if (type != 1 || this.a.isTimeOut() || !this.b.a(this.a, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL)) {
                        this.b.e.a(this.a, -11);
                    }
                    if ("accs".equals(this.a.serviceId) && !"accs-impaas".equals(this.a.serviceId)) {
                        ALog.e(this.b.c(), "sendMessage end", "dataId", this.a.getDataId(), "status", Boolean.valueOf(z));
                        return;
                    } else {
                        ALog.e(this.b.c(), "sendMessage end", "dataId", this.a.getDataId(), "status", Boolean.valueOf(z));
                    }
                }
            } else {
                ALog.e(this.b.c(), "sendMessage skip", "type", Message.MsgType.name(type));
            }
            z = true;
            if ("accs".equals(this.a.serviceId)) {
            }
            ALog.e(this.b.c(), "sendMessage end", "dataId", this.a.getDataId(), "status", Boolean.valueOf(z));
        } catch (Throwable th) {
            try {
                ALog.e(this.b.c(), "sendMessage", th, new Object[0]);
                if (!"accs".equals(this.a.serviceId) && !"accs-impaas".equals(this.a.serviceId)) {
                    ALog.e(this.b.c(), "sendMessage end", "dataId", this.a.getDataId(), "status", Boolean.TRUE);
                } else {
                    ALog.e(this.b.c(), "sendMessage end", "dataId", this.a.getDataId(), "status", Boolean.TRUE);
                }
            } catch (Throwable th2) {
                if (!"accs".equals(this.a.serviceId) && !"accs-impaas".equals(this.a.serviceId)) {
                    ALog.e(this.b.c(), "sendMessage end", "dataId", this.a.getDataId(), "status", Boolean.TRUE);
                    throw th2;
                }
                ALog.e(this.b.c(), "sendMessage end", "dataId", this.a.getDataId(), "status", Boolean.TRUE);
                throw th2;
            }
        }
    }

    public o(k kVar, Message message) {
        this.b = kVar;
        this.a = message;
    }
}
