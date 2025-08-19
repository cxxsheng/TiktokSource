package com.bytedance.im.core.internal.queue;

import X.InterfaceC20423614p5;
import X.InterfaceC20452514tk;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.client.IMSdkOptionsRetryConfig;
import com.bytedance.im.core.exp.ImOptionsConfigAB;
import com.bytedance.im.core.internal.link.handler.IMBaseHandler;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.TraceStruct;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.Request;
import com.bytedance.im.core.proto.Response;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes37.dex */
public class RequestItem extends MultiInstanceBaseObject implements InterfaceC20452514tk, Comparable<RequestItem> {
    public volatile InterfaceC20423614p5 A;
    public final long a;
    public boolean b;
    public Object[] c;
    public volatile Request d;
    public volatile Response e;
    public TraceStruct f;
    public IMBaseHandler g;
    public int h;
    public long i;
    public long j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public long f7850m;
    public long n;
    public boolean o;
    public boolean p;
    public int q;
    public int r;
    public long s;

    /* renamed from: t, reason: collision with root package name */
    public long f7851t;
    public String u;
    public long v;
    public int w;
    public Map<String, String> x;
    public final long y;
    public TraceLog z;

    @Override // X.InterfaceC20452514tk
    public final int getCode() {
        return this.h;
    }

    @Override // X.InterfaceC20452514tk
    public final String getExt() {
        return this.u;
    }

    @Override // X.InterfaceC20452514tk
    public final String LJLLI() {
        if (this.e == null) {
            return null;
        }
        return this.e.log_id;
    }

    public final String i3() {
        if (this.e != null) {
            return this.e.error_desc;
        }
        return "";
    }

    public final int l3() {
        Integer num = (Integer) k3(2);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public final int h3() {
        if (this.d != null && this.d.cmd != null) {
            return this.d.cmd.intValue();
        }
        return IMCMD.IMCMD_NOT_USED.getValue();
    }

    public final String j3() {
        if (this.d == null || this.d.cmd == null || IMCMD.fromValue(this.d.cmd.intValue()) != IMCMD.SEND_MESSAGE || this.d.body == null || this.d.body.send_message_body == null) {
            return "";
        }
        return this.d.body.send_message_body.client_message_id;
    }

    public final boolean o3() {
        try {
            if (getCloudConfig().isForceHttpCmd(h3())) {
                return true;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.qu.req", "isfor2ht", "java/lang/Exception", ProfileManager.VERSION);
            loge("isForceHttp exception", e);
        }
        return this.b;
    }

    public final boolean p3() {
        if (this.e != null && this.e.status_code != null) {
            if (this.e.status_code.intValue() == IMEnum.StatusCode.OK || this.e.status_code.intValue() == 200) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RequestItem[cmd:");
        sb.append(h3());
        sb.append(", seqId:");
        sb.append(this.a);
        sb.append("]");
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC20452514tk
    public final String getCheckMsg() {
        IMCMD imcmdFromValue;
        if (this.d == null) {
            return "";
        }
        try {
            imcmdFromValue = IMCMD.fromValue(this.d.cmd.intValue());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.qu.req", "gchms", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (imcmdFromValue == null) {
            return "";
        }
        if (imcmdFromValue == IMCMD.SEND_MESSAGE) {
            return this.e.body.send_message_body.check_message;
        }
        if (imcmdFromValue == IMCMD.CREATE_CONVERSATION_V2) {
            return this.e.body.create_conversation_v2_body.check_message;
        }
        if (imcmdFromValue == IMCMD.ADD_CONVERSATION_PARTICIPANTS) {
            return this.e.body.conversation_add_participants_body.check_message;
        }
        if (imcmdFromValue == IMCMD.REMOVE_CONVERSATION_PARTICIPANTS) {
            return this.e.body.conversation_remove_participants_body.check_message;
        }
        if (imcmdFromValue == IMCMD.ADD_CONVERSATION_BOTS) {
            return this.e.body.conversation_add_bots_body.check_message;
        }
        if (imcmdFromValue == IMCMD.REMOVE_CONVERSATION_BOTS) {
            return this.e.body.conversation_remove_bots_body.check_message;
        }
        if (imcmdFromValue == IMCMD.UPDATE_CONVERSATION_BOT) {
            return this.e.body.conversation_update_bot_body.check_message;
        }
        if (imcmdFromValue == IMCMD.UPDATE_CONVERSATION_PARTICIPANT) {
            return this.e.body.update_conversation_participant_body.check_message;
        }
        if (imcmdFromValue == IMCMD.SET_CONVERSATION_CORE_INFO) {
            return this.e.body.set_conversation_core_info_body.check_message;
        }
        if (imcmdFromValue == IMCMD.UPSERT_CONVERSATION_CORE_EXT_INFO) {
            return this.e.body.upsert_conversation_core_ext_info_body.check_message;
        }
        if (imcmdFromValue == IMCMD.SET_CONVERSATION_SETTING_INFO) {
            return this.e.body.set_conversation_setting_info_body.check_message;
        }
        if (imcmdFromValue == IMCMD.UPSERT_CONVERSATION_SETTING_EXT_INFO) {
            return this.e.body.upsert_conversation_setting_ext_info_body.check_message;
        }
        if (imcmdFromValue == IMCMD.UPDATE_CONVERSATION_AUDIT_SWITCH) {
            return this.e.body.update_conversation_audit_switch_body.check_message;
        }
        if (imcmdFromValue == IMCMD.SEND_CONVERSATION_APPLY) {
            return this.e.body.send_conversation_apply_body.check_message;
        }
        if (imcmdFromValue == IMCMD.ACK_CONVERSATION_APPLY) {
            return this.e.body.ack_conversation_apply_body.check_message;
        }
        if (imcmdFromValue == IMCMD.CALL_VOIP) {
            return this.e.body.call_voip_body.check_message;
        }
        if (imcmdFromValue == IMCMD.BROADCAST_SEND_MESSAGE) {
            return this.e.body.broadcast_send_message_body.check_message;
        }
        return "";
    }

    @Override // X.InterfaceC20452514tk
    public final String getExtraInfo() {
        IMCMD imcmdFromValue;
        if (this.d == null) {
            return "";
        }
        try {
            imcmdFromValue = IMCMD.fromValue(this.d.cmd.intValue());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.qu.req", "gexi", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (imcmdFromValue == null) {
            return "";
        }
        if (imcmdFromValue == IMCMD.SEND_MESSAGE) {
            return this.e.body.send_message_body.extra_info;
        }
        if (imcmdFromValue == IMCMD.CREATE_CONVERSATION_V2) {
            return this.e.body.create_conversation_v2_body.extra_info;
        }
        if (imcmdFromValue == IMCMD.ADD_CONVERSATION_PARTICIPANTS) {
            return this.e.body.conversation_add_participants_body.extra_info;
        }
        if (imcmdFromValue == IMCMD.REMOVE_CONVERSATION_PARTICIPANTS) {
            return this.e.body.conversation_remove_participants_body.extra_info;
        }
        if (imcmdFromValue == IMCMD.ADD_CONVERSATION_BOTS) {
            return this.e.body.conversation_add_bots_body.extra_info;
        }
        if (imcmdFromValue == IMCMD.REMOVE_CONVERSATION_BOTS) {
            return this.e.body.conversation_remove_bots_body.extra_info;
        }
        if (imcmdFromValue == IMCMD.UPDATE_CONVERSATION_BOT) {
            return this.e.body.conversation_update_bot_body.extra_info;
        }
        if (imcmdFromValue == IMCMD.UPDATE_CONVERSATION_PARTICIPANT) {
            return this.e.body.update_conversation_participant_body.extra_info;
        }
        if (imcmdFromValue == IMCMD.SET_CONVERSATION_CORE_INFO) {
            return this.e.body.set_conversation_core_info_body.extra_info;
        }
        if (imcmdFromValue == IMCMD.UPSERT_CONVERSATION_CORE_EXT_INFO) {
            return this.e.body.upsert_conversation_core_ext_info_body.extra_info;
        }
        if (imcmdFromValue == IMCMD.SET_CONVERSATION_SETTING_INFO) {
            return this.e.body.set_conversation_setting_info_body.extra_info;
        }
        if (imcmdFromValue == IMCMD.UPSERT_CONVERSATION_SETTING_EXT_INFO) {
            return this.e.body.upsert_conversation_setting_ext_info_body.extra_info;
        }
        if (imcmdFromValue == IMCMD.CALL_VOIP) {
            return this.e.body.call_voip_body.extra_info;
        }
        if (imcmdFromValue == IMCMD.BROADCAST_SEND_MESSAGE) {
            return this.e.body.broadcast_send_message_body.extra_info;
        }
        if (imcmdFromValue == IMCMD.RECALL_MESSAGE) {
            return this.e.body.recall_message_body.toast;
        }
        return "";
    }

    @Override // X.InterfaceC20452514tk
    public final long getCheckCode() {
        Long l;
        if (this.d == null) {
            return -1000L;
        }
        try {
            IMCMD imcmdFromValue = IMCMD.fromValue(this.d.cmd.intValue());
            if (imcmdFromValue == null) {
                return -1000L;
            }
            if (imcmdFromValue == IMCMD.SEND_MESSAGE) {
                l = this.e.body.send_message_body.check_code;
            } else if (imcmdFromValue == IMCMD.CREATE_CONVERSATION_V2) {
                l = this.e.body.create_conversation_v2_body.check_code;
            } else if (imcmdFromValue == IMCMD.ADD_CONVERSATION_PARTICIPANTS) {
                l = this.e.body.conversation_add_participants_body.check_code;
            } else if (imcmdFromValue == IMCMD.REMOVE_CONVERSATION_PARTICIPANTS) {
                l = this.e.body.conversation_remove_participants_body.check_code;
            } else if (imcmdFromValue == IMCMD.ADD_CONVERSATION_BOTS) {
                l = this.e.body.conversation_add_bots_body.check_code;
            } else if (imcmdFromValue == IMCMD.REMOVE_CONVERSATION_BOTS) {
                l = this.e.body.conversation_remove_bots_body.check_code;
            } else if (imcmdFromValue == IMCMD.UPDATE_CONVERSATION_BOT) {
                l = this.e.body.conversation_update_bot_body.check_code;
            } else if (imcmdFromValue == IMCMD.UPDATE_CONVERSATION_PARTICIPANT) {
                l = this.e.body.update_conversation_participant_body.check_code;
            } else if (imcmdFromValue == IMCMD.SET_CONVERSATION_CORE_INFO) {
                l = this.e.body.set_conversation_core_info_body.check_code;
            } else if (imcmdFromValue == IMCMD.UPSERT_CONVERSATION_CORE_EXT_INFO) {
                l = this.e.body.upsert_conversation_core_ext_info_body.check_code;
            } else if (imcmdFromValue == IMCMD.SET_CONVERSATION_SETTING_INFO) {
                l = this.e.body.set_conversation_setting_info_body.check_code;
            } else if (imcmdFromValue == IMCMD.UPSERT_CONVERSATION_SETTING_EXT_INFO) {
                l = this.e.body.upsert_conversation_setting_ext_info_body.check_code;
            } else if (imcmdFromValue == IMCMD.UPDATE_CONVERSATION_AUDIT_SWITCH) {
                l = this.e.body.update_conversation_audit_switch_body.check_code;
            } else if (imcmdFromValue == IMCMD.SEND_CONVERSATION_APPLY) {
                l = this.e.body.send_conversation_apply_body.check_code;
            } else if (imcmdFromValue == IMCMD.ACK_CONVERSATION_APPLY) {
                l = this.e.body.ack_conversation_apply_body.check_code;
            } else if (imcmdFromValue == IMCMD.CALL_VOIP) {
                l = this.e.body.call_voip_body.check_code;
            } else if (imcmdFromValue == IMCMD.BROADCAST_SEND_MESSAGE) {
                l = this.e.body.broadcast_send_message_body.check_code;
            } else if (imcmdFromValue == IMCMD.GET_CONVERSATION_MEMBER_LIST) {
                l = this.e.body.get_conversation_member_list_body.member_list.check_code;
            } else {
                return 0L;
            }
            if (l != null) {
                return l.longValue();
            }
            return 0L;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.qu.req", "gchcod", "java/lang/Exception", ProfileManager.VERSION);
            return 0L;
        }
    }

    @Override // X.InterfaceC20452514tk
    public final int getStatus() {
        IMCMD imcmdFromValue;
        Integer num;
        if (this.d == null) {
            return this.h;
        }
        try {
            imcmdFromValue = IMCMD.fromValue(this.d.cmd.intValue());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.qu.req", "gsta", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (imcmdFromValue == null) {
            return IMEnum.StatusCode.OK;
        }
        if (imcmdFromValue == IMCMD.SEND_MESSAGE) {
            num = this.e.body.send_message_body.status;
        } else if (imcmdFromValue == IMCMD.CREATE_CONVERSATION_V2) {
            num = this.e.body.create_conversation_v2_body.status;
        } else if (imcmdFromValue == IMCMD.ADD_CONVERSATION_PARTICIPANTS) {
            num = this.e.body.conversation_add_participants_body.status;
        } else if (imcmdFromValue == IMCMD.REMOVE_CONVERSATION_PARTICIPANTS) {
            num = this.e.body.conversation_remove_participants_body.status;
        } else if (imcmdFromValue == IMCMD.ADD_CONVERSATION_BOTS) {
            num = this.e.body.conversation_add_bots_body.status;
        } else if (imcmdFromValue == IMCMD.REMOVE_CONVERSATION_BOTS) {
            num = this.e.body.conversation_remove_bots_body.status;
        } else if (imcmdFromValue == IMCMD.UPDATE_CONVERSATION_BOT) {
            num = this.e.body.conversation_update_bot_body.status;
        } else if (imcmdFromValue == IMCMD.UPDATE_CONVERSATION_PARTICIPANT) {
            num = this.e.body.update_conversation_participant_body.status;
        } else if (imcmdFromValue == IMCMD.SET_CONVERSATION_CORE_INFO) {
            num = this.e.body.set_conversation_core_info_body.status;
        } else if (imcmdFromValue == IMCMD.UPSERT_CONVERSATION_CORE_EXT_INFO) {
            num = this.e.body.upsert_conversation_core_ext_info_body.status;
        } else if (imcmdFromValue == IMCMD.SET_CONVERSATION_SETTING_INFO) {
            num = this.e.body.set_conversation_setting_info_body.status;
        } else if (imcmdFromValue == IMCMD.UPSERT_CONVERSATION_SETTING_EXT_INFO) {
            num = this.e.body.upsert_conversation_setting_ext_info_body.status;
        } else if (imcmdFromValue == IMCMD.UPDATE_CONVERSATION_AUDIT_SWITCH) {
            num = this.e.body.update_conversation_audit_switch_body.status;
        } else if (imcmdFromValue == IMCMD.SEND_CONVERSATION_APPLY) {
            num = this.e.body.send_conversation_apply_body.status;
        } else if (imcmdFromValue == IMCMD.ACK_CONVERSATION_APPLY) {
            num = this.e.body.ack_conversation_apply_body.status;
        } else if (imcmdFromValue == IMCMD.MULTI_ACK_CONVERSATION_APPLY) {
            num = this.e.body.multi_ack_conversation_apply_body.status;
        } else if (imcmdFromValue == IMCMD.CALL_VOIP) {
            num = this.e.body.call_voip_body.status;
        } else {
            if (imcmdFromValue == IMCMD.BROADCAST_SEND_MESSAGE) {
                num = this.e.body.broadcast_send_message_body.status;
            }
            return IMEnum.StatusCode.OK;
        }
        if (num != null) {
            return num.intValue();
        }
        return IMEnum.StatusCode.OK;
    }

    public final Object k3(int i) {
        Object[] objArr = this.c;
        if (objArr != null && i < objArr.length) {
            return objArr[i];
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0027  */
    @Override // java.lang.Comparable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int compareTo(com.bytedance.im.core.internal.queue.RequestItem r7) {
        /*
            r6 = this;
            com.bytedance.im.core.internal.queue.RequestItem r7 = (com.bytedance.im.core.internal.queue.RequestItem) r7
            boolean r0 = r6.equals(r7)
            r5 = 0
            if (r0 != 0) goto L26
            int r1 = r6.h3()
            int r0 = r7.h3()
            if (r1 == r0) goto L27
            com.bytedance.im.core.proto.IMCMD r2 = com.bytedance.im.core.proto.IMCMD.SEND_MESSAGE
            int r0 = r2.getValue()
            if (r1 == r0) goto L34
            int r1 = r7.h3()
            int r0 = r2.getValue()
            if (r1 != r0) goto L27
        L25:
            r5 = 1
        L26:
            return r5
        L27:
            long r3 = r6.a
            long r0 = r7.a
            long r3 = r3 - r0
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 > 0) goto L25
            if (r0 >= 0) goto L26
        L34:
            r5 = -1
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.queue.RequestItem.compareTo(java.lang.Object):int");
    }

    public final int m3(int i) {
        int iLJFF;
        int iLJFF2;
        try {
            IMSdkOptionsRetryConfig iMSdkOptionsRetryConfig = getIMClient().getOptions().retryConfig;
            if (iMSdkOptionsRetryConfig != null && iMSdkOptionsRetryConfig.getEnable()) {
                ArrayList<Integer> statusCodeList = iMSdkOptionsRetryConfig.getStatusCodeList();
                if (statusCodeList != null && statusCodeList.contains(Integer.valueOf(this.h))) {
                    return 0;
                }
                Map<String, String> cmdMap = iMSdkOptionsRetryConfig.getCmdMap();
                iLJFF2 = ImOptionsConfigAB.LIZ(this.imSdkContext).LJFF();
                if (cmdMap != null) {
                    String str = cmdMap.get(String.valueOf(i));
                    if (str == null) {
                        str = ProfileManager.VERSION;
                    }
                    Map<String, Integer> retryNumWsMap = iMSdkOptionsRetryConfig.getRetryNumWsMap();
                    if (retryNumWsMap != null && retryNumWsMap.get(str) != null) {
                        iLJFF2 = retryNumWsMap.get(str).intValue();
                    }
                }
                iLJFF = this.q;
                if (iLJFF > 0) {
                }
                logd("WsRetry, getWsMaxRetryCountOpt, wsRetryCount=" + iLJFF2 + ", cmd=" + i);
                return iLJFF2;
            }
            iLJFF = this.q;
            if (iLJFF <= 0) {
                iLJFF = ImOptionsConfigAB.LIZ(this.imSdkContext).LJFF();
            }
            iLJFF2 = iLJFF;
            logd("WsRetry, getWsMaxRetryCountOpt, wsRetryCount=" + iLJFF2 + ", cmd=" + i);
            return iLJFF2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.qu.req", "gwsmaxretcouopt", "java/lang/Exception", ProfileManager.VERSION);
            logi("getWsMaxRetryCountOpt exception");
            int i2 = this.q;
            if (i2 <= 0) {
                return ImOptionsConfigAB.LIZ(this.imSdkContext).LJFF();
            }
            return i2;
        }
    }

    public final int n3(int i) {
        int iLJ;
        int iLJ2;
        try {
            IMSdkOptionsRetryConfig iMSdkOptionsRetryConfig = getIMClient().getOptions().retryConfig;
            if (iMSdkOptionsRetryConfig != null && iMSdkOptionsRetryConfig.getEnable()) {
                ArrayList<Integer> statusCodeList = iMSdkOptionsRetryConfig.getStatusCodeList();
                if (statusCodeList != null && statusCodeList.contains(Integer.valueOf(this.h))) {
                    return 0;
                }
                Map<String, String> cmdMap = iMSdkOptionsRetryConfig.getCmdMap();
                iLJ2 = ImOptionsConfigAB.LIZ(this.imSdkContext).LJ();
                if (cmdMap != null) {
                    String str = cmdMap.get(String.valueOf(i));
                    if (str == null) {
                        str = ProfileManager.VERSION;
                    }
                    Map<String, Integer> intervalMap = iMSdkOptionsRetryConfig.getIntervalMap();
                    if (intervalMap != null && intervalMap.get(str) != null) {
                        iLJ2 = intervalMap.get(str).intValue();
                    }
                }
                iLJ = this.r;
                if (iLJ > 0) {
                }
                logd("WsRetry, getWsRetryIntervalOpt, wsInterval=" + iLJ2 + ", cmd=" + i);
                return iLJ2;
            }
            iLJ = this.r;
            if (iLJ <= 0) {
                iLJ = ImOptionsConfigAB.LIZ(this.imSdkContext).LJ();
            }
            iLJ2 = iLJ;
            logd("WsRetry, getWsRetryIntervalOpt, wsInterval=" + iLJ2 + ", cmd=" + i);
            return iLJ2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.qu.req", "gwsretint6opt", "java/lang/Exception", ProfileManager.VERSION);
            logi("getWsRetryIntervalOpt exception");
            int i2 = this.r;
            if (i2 <= 0) {
                return ImOptionsConfigAB.LIZ(this.imSdkContext).LJ();
            }
            return i2;
        }
    }

    public static RequestItem g3(IMSdkContext iMSdkContext, int i) {
        RequestItem requestItem = new RequestItem(iMSdkContext, -1L, null);
        requestItem.h = i;
        return requestItem;
    }

    public final void q3(int i, String str) {
        if (this.d != null) {
            Response.Builder builder = new Response.Builder();
            builder.cmd(this.d.cmd);
            builder.inbox_type(this.d.inbox_type);
            builder.error_desc(str);
            builder.sequence_id(Long.valueOf(this.a));
            builder.status_code(Integer.valueOf(i));
            this.e = builder.build();
            this.h = i;
        }
    }

    public RequestItem(IMSdkContext iMSdkContext, long j, IMBaseHandler iMBaseHandler) {
        super(iMSdkContext);
        this.w = 1;
        this.a = j;
        this.g = iMBaseHandler;
        this.y = getUid();
        this.i = SystemClock.uptimeMillis();
    }
}
