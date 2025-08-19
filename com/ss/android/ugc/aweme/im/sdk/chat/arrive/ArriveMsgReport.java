package com.ss.android.ugc.aweme.im.sdk.chat.arrive;

import X.C1711950uXe;
import X.C1717280ugF;
import X.C1723450uqC;
import X.C1730050v0q;
import X.C1746940vS5;
import X.C1746950vS6;
import X.C1747000vSB;
import X.C1866710yZG;
import X.C20431214qJ;
import X.C20433614qh;
import X.C20433714qi;
import X.C559630LqQ;
import Y.AConsumerS121S0100000_34;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ReceiveMsgMetrics;
import com.bytedance.im.core.model.ReceiveMsgTraceConstants;
import com.bytedance.im.core.model.TraceStruct;
import com.bytedance.im.core.proto.MsgTracePath;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.monitor.ImExceptionMonitor;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import io.reactivex.Observable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes29.dex */
public final class ArriveMsgReport {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(List list, Integer num, final ReceiveMsgMetrics receiveMsgMetrics, long j) {
        final int i;
        long jLongValue;
        if (num != null && num.intValue() == 0 && list != null) {
            try {
                final boolean z = !PlatformAbility.LIZIZ.getApplication().isAppBackground();
                if (receiveMsgMetrics != null) {
                    i = receiveMsgMetrics.LIZJ;
                } else {
                    i = -1;
                }
                final Ref.IntRef intRef = new Ref.IntRef();
                ((C20433714qi) C1730050v0q.LIZ()).getClass();
                C1747000vSB.b.getClass();
                Long l = C1747000vSB.f;
                if (l != null) {
                    intRef.element = 2;
                    jLongValue = l.longValue();
                } else {
                    jLongValue = 0;
                }
                final long j2 = j + jLongValue;
                Observable.fromIterable(CollectionsKt___CollectionsKt.filterNotNull(list)).subscribeOn(ImThreadManager.LIZLLL()).subscribe(new AConsumerS121S0100000_34(new Function1<Message, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.arrive.ArriveMsgReport$onGetMessage$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Message message) throws JSONException {
                        String str;
                        String str2;
                        String str3;
                        String str4;
                        String str5;
                        String str6;
                        Long lValueOf;
                        Long lValueOf2;
                        long jLongValue2;
                        String str7;
                        String str8;
                        String str9;
                        String str10;
                        boolean z2;
                        JSONObject jSONObject;
                        Map<String, Long> map;
                        TraceStruct traceStruct;
                        String strName;
                        long jLongValue3;
                        String str11;
                        Double doubleOrNull;
                        Double doubleOrNull2;
                        Message message2 = message;
                        long createdAt = message2.getCreatedAt();
                        Intrinsics.checkNotNull(message2);
                        Map<String, String> ext = message2.getExt();
                        if (ext != null) {
                            str = ext.get("im_client_send_msg_time");
                        } else {
                            str = null;
                        }
                        Map<String, String> ext2 = message2.getExt();
                        if (ext2 != null) {
                            str2 = ext2.get("a:im_client_send_msg_time");
                        } else {
                            str2 = null;
                        }
                        Map<String, String> ext3 = message2.getExt();
                        if (ext3 != null) {
                            str3 = ext3.get("a:im_general_send_msg_time");
                        } else {
                            str3 = null;
                        }
                        if (!StringUtilKt.isNotNullOrEmpty(str)) {
                            if (StringUtilKt.isNotNullOrEmpty(str2)) {
                                str = str2;
                            } else if (StringUtilKt.isNotNullOrEmpty(str3)) {
                                str = str3;
                            } else {
                                str = null;
                            }
                        }
                        Map<String, String> ext4 = message2.getExt();
                        if (ext4 != null) {
                            str4 = ext4.get("a:send_time_source");
                        } else {
                            str4 = null;
                        }
                        boolean zIsNotNullOrEmpty = StringUtilKt.isNotNullOrEmpty(str4);
                        Map<String, String> ext5 = message2.getExt();
                        if (ext5 != null && ext5.containsKey("im_client_send_msg_time")) {
                            str5 = "Android";
                        } else {
                            Map<String, String> ext6 = message2.getExt();
                            if (ext6 != null && ext6.containsKey("a:im_client_send_msg_time")) {
                                str5 = "iOS";
                            } else {
                                str5 = null;
                            }
                        }
                        Map<String, String> ext7 = message2.getExt();
                        if (ext7 != null) {
                            str6 = ext7.get("a:ntp_ready");
                        } else {
                            str6 = null;
                        }
                        String conversationId = message2.getConversationId();
                        if (conversationId == null) {
                            conversationId = "";
                        }
                        long msgId = message2.getMsgId();
                        if (str != null && (doubleOrNull2 = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(str)) != null) {
                            lValueOf = Long.valueOf((long) doubleOrNull2.doubleValue());
                        } else {
                            lValueOf = null;
                        }
                        Map<String, String> ext8 = message2.getExt();
                        if (ext8 != null && (str11 = ext8.get("im_sdk_client_send_msg_time")) != null && (doubleOrNull = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(str11)) != null) {
                            lValueOf2 = Long.valueOf((long) doubleOrNull.doubleValue());
                        } else {
                            lValueOf2 = null;
                        }
                        long j3 = j2;
                        if (lValueOf != null) {
                            jLongValue2 = lValueOf.longValue();
                        } else {
                            jLongValue2 = createdAt;
                        }
                        long j4 = j3 - jLongValue2;
                        if (j4 <= 0) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("msgId:");
                            sb.append(msgId);
                            sb.append(",duration is negative->realSendTimeString:");
                            sb.append(str);
                            sb.append(",localServerTime:");
                            sb.append(j2);
                            sb.append(",createdAt:");
                            sb.append(createdAt);
                            IMLog.e("ArriveMsgReport", StringBuilderCache.release(sb));
                        } else {
                            C1723450uqC.LIZ().getClass();
                            boolean zIsConversationForeground = C20433614qh.LJ().isConversationForeground(conversationId);
                            Map<String, String> ext9 = message2.getExt();
                            if (ext9 != null) {
                                str7 = ext9.get("a:send_msg_ws_retry_config");
                            } else {
                                str7 = null;
                            }
                            Map<String, String> ext10 = message2.getExt();
                            if (ext10 == null || (str8 = ext10.get("a:msg_scene")) == null) {
                                str8 = "";
                            }
                            Map<String, String> ext11 = message2.getExt();
                            if (ext11 != null) {
                                str9 = ext11.get("a:send_msg_hint_zt_cache");
                            } else {
                                str9 = null;
                            }
                            if (zIsNotNullOrEmpty) {
                                str10 = "receive_message_performance_general";
                            } else {
                                str10 = "receive_message_performance";
                            }
                            JSONObject jSONObject2 = new JSONObject();
                            boolean z3 = z;
                            int i2 = i;
                            Ref.IntRef intRef2 = intRef;
                            ReceiveMsgMetrics receiveMsgMetrics2 = receiveMsgMetrics;
                            long j5 = j2;
                            jSONObject2.put("msg_id", msgId);
                            jSONObject2.put("is_foreground", z3);
                            jSONObject2.put("conn_status", i2);
                            jSONObject2.put("conv_foreground", zIsConversationForeground);
                            jSONObject2.put("duration", j4);
                            jSONObject2.put("conversation_id", conversationId);
                            jSONObject2.put("real_message_type", message2.getMsgType());
                            jSONObject2.put("conversation_type", message2.getConversationType());
                            Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
                            if (conversationLJII != null && conversationLJII.isGroupChat()) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                try {
                                    for (Map.Entry entry : C1711950uXe.LIZ(conversationId, null).entrySet()) {
                                        if (jSONObject2.opt((String) entry.getKey()) == null) {
                                            jSONObject2.put((String) entry.getKey(), entry.getValue());
                                        }
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.arr.ArriveMsgReport$onGetMessage$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                                    C559630LqQ.LJI(e, false, false, 14);
                                }
                            }
                            ImExceptionMonitor imExceptionMonitor = ImExceptionMonitor.LIZ;
                            for (Map.Entry entry2 : ImExceptionMonitor.LJIIL().entrySet()) {
                                jSONObject2.put((String) entry2.getKey(), entry2.getValue());
                            }
                            jSONObject2.put("msg_scene", str8);
                            if (conversationLJII != null) {
                                for (Map.Entry entry3 : C1717280ugF.LJ(conversationLJII).entrySet()) {
                                    try {
                                        jSONObject2.put((String) entry3.getKey(), entry3.getValue());
                                    } catch (Exception e2) {
                                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.sd.cha.arr.ArriveMsgReport$onGetMessage$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                                        C559630LqQ.LJI(e2, false, false, 14);
                                    }
                                }
                            }
                            jSONObject2.put("ntp_ready", String.valueOf(intRef2.element));
                            if (StringUtilKt.isNotNullOrEmpty(str6)) {
                                jSONObject2.put("send_ntp_ready", str6);
                            }
                            if (StringUtilKt.isNotNullOrEmpty(str5)) {
                                jSONObject2.put("send_client_os", str5);
                            }
                            jSONObject2.put("server_receive_msg_time", createdAt);
                            if (lValueOf != null) {
                                jSONObject2.put("send_msg_time", lValueOf.longValue());
                            }
                            if (StringUtilKt.isNotNullOrEmpty(str4)) {
                                jSONObject2.put("source", str4);
                            }
                            if (str7 != null) {
                                jSONObject2.put("send_msg_ws_config", str7);
                            }
                            if (str9 != null) {
                                jSONObject2.put("send_msg_hint_zt_cache", str9);
                            }
                            if (receiveMsgMetrics2 != null && (traceStruct = receiveMsgMetrics2.traceStruct) != null) {
                                MsgTracePath msgTracePath = receiveMsgMetrics2.LIZ;
                                if (lValueOf != null) {
                                    long jLongValue4 = lValueOf.longValue();
                                    int i3 = C1746940vS5.LIZ;
                                    traceStruct.LIZ(Integer.MIN_VALUE, jLongValue4 * 1000000);
                                }
                                traceStruct.LIZ(C1746940vS5.LIZ, j5 * 1000000);
                                if (lValueOf2 != null) {
                                    traceStruct.LIZ(C1746940vS5.LIZIZ, lValueOf2.longValue() * 1000000);
                                }
                                jSONObject = new JSONObject();
                                if (msgTracePath != null) {
                                    try {
                                        strName = msgTracePath.name();
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.cha.arr.arr1", "apmorspe3k", "java/lang/Throwable", ProfileManager.VERSION);
                                    }
                                } else {
                                    strName = null;
                                }
                                jSONObject.put("forward_from", strName);
                                ((C20433714qi) C1730050v0q.LIZ()).getClass();
                                C1747000vSB.b.getClass();
                                jSONObject.put("server_delta_time", C1747000vSB.f);
                                Map<Integer, Long> map2 = traceStruct.innerStorage;
                                int i4 = ReceiveMsgTraceConstants.LIZ;
                                Long l2 = map2.get(-1000);
                                if (l2 == null) {
                                    jLongValue3 = -1;
                                } else {
                                    jLongValue3 = ((l2.longValue() - C1746940vS5.LIZJ) + C1746940vS5.LIZLLL) / 1000000;
                                }
                                jSONObject.put("raw_receive_time", jLongValue3);
                                Iterator<T> it = C20431214qJ.LIZIZ.iterator();
                                while (it.hasNext()) {
                                    try {
                                        C1746940vS5.LIZIZ((C1746950vS6) it.next(), traceStruct, jSONObject);
                                    } catch (DurationIllegalException e3) {
                                        CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.i.sd.cha.arr.arr1", "apmorspe3k", "com/ss/android/ugc/aweme/im/sdk/chat/arrive/DurationIllegalException", ProfileManager.VERSION);
                                        CrashlyticsWrapper.catchException(e3);
                                    }
                                }
                            } else {
                                jSONObject = null;
                            }
                            CommonExtKt.LJJL(jSONObject2, jSONObject);
                            if (receiveMsgMetrics2 != null && (map = receiveMsgMetrics2.LIZIZ) != null) {
                                for (Map.Entry<String, Long> entry4 : map.entrySet()) {
                                    String key = entry4.getKey();
                                    Long value = entry4.getValue();
                                    Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
                                    jSONObject2.put(key, value.longValue());
                                }
                            }
                            jSONObject2.put("is_batch_msg_opt", "0");
                            C1866710yZG.LJI(str10, jSONObject2);
                        }
                        return Unit.INSTANCE;
                    }
                }, 89), new AConsumerS121S0100000_34(AFLambdaS356S0000000_4.get$arr$(366), 89));
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.arr.arr1", "ogme", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LJI(e, false, false, 14);
                return;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ArriveMsgReport return cause:");
        sb.append(num);
        IMLog.i("ArriveMsgReport", StringBuilderCache.release(sb));
    }
}
