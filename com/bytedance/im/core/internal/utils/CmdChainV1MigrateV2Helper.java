package com.bytedance.im.core.internal.utils;

import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.ab_settings.ABSettingsManager;
import com.bytedance.im.core.exp.IMSdkCmdV2ArchOpAB;
import com.bytedance.im.core.exp.IMSdkCmdV2DowngradeConfig;
import com.bytedance.im.core.exp.IMSdkCmdV2DowngradeSettings;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.metric.TeaEventMonitorBuilder;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.CmdMsgChainV2ExecuteVersionRangeManager;
import com.bytedance.im.core.model.CmdReceivedVersionRangeManager;
import com.bytedance.im.core.model.Range;
import com.bytedance.im.core.proto.GetCmdMessageChainV2RespBody;
import com.bytedance.im.core.proto.GetCmdMessageRespBody;
import com.bytedance.im.core.proto.GetUserMessageResponseBody;
import com.bytedance.im.core.proto.MessageBody;
import com.bytedance.im.core.proto.Response;
import com.bytedance.im.core.proto.ResponseBody;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class CmdChainV1MigrateV2Helper extends MultiInstanceBaseObject {

    public static final class Companion {
    }

    static {
        new Companion();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CmdChainV1MigrateV2Helper(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final synchronized long g3(int i) {
        long jI3;
        if (IMSdkCmdV2ArchOpAB.LIZ(this.imSdkContext)) {
            jI3 = h3(i);
        } else {
            jI3 = i3(i);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getCmdIndexForRequestMixChain ");
        sb.append(jI3);
        logi("CmdChainV1MigrateV2Helper", StringBuilderCache.release(sb));
        return jI3;
    }

    public final long h3(int i) {
        long jG3 = getCmdMessageChainV2Helper().g3(i);
        long jG32 = getRecentCmdConvHelper().g3(i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getCmdIndexWhenInV2 cmdMessageChainV2Index:");
        sb.append(jG3);
        sb.append(" maxCmdMessageConvVersion:");
        sb.append(jG32);
        logi("CmdChainV1MigrateV2Helper", StringBuilderCache.release(sb));
        if (jG3 != -1 && jG32 != -1) {
            return -1L;
        }
        return getSPUtils().l3(i);
    }

    public final synchronized Long j3(int i) {
        Long lValueOf;
        if (IMSdkCmdV2ArchOpAB.LIZ(this.imSdkContext)) {
            long jG3 = getCmdMessageChainV2Helper().g3(i);
            long jG32 = getRecentCmdConvHelper().g3(i);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getCmdMessageChainV2IndexForRequestMixChain currentCmdMessageChainV2Index:");
            sb.append(jG3);
            sb.append(" currentCmdConvVersion:");
            sb.append(jG32);
            logi("CmdChainV1MigrateV2Helper", StringBuilderCache.release(sb));
            if (jG3 == -1 || jG32 == -1) {
                jG3 = -1;
            }
            lValueOf = Long.valueOf(jG3);
        } else {
            lValueOf = null;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getCmdMessageChainV2IndexForRequestMixChain ");
        sb2.append(lValueOf);
        logi("CmdChainV1MigrateV2Helper", StringBuilderCache.release(sb2));
        return lValueOf;
    }

    public final void m3(int i) {
        getCmdMessageChainV2Helper().j3(i, -1L);
        getRecentCmdConvHelper().i3(i, -1L);
        CmdMsgChainV2ExecuteVersionRangeManager cmdMsgChainV2ExecuteVersionRangeManager = getCmdMsgChainV2ExecuteVersionRangeManager();
        synchronized (cmdMsgChainV2ExecuteVersionRangeManager) {
            cmdMsgChainV2ExecuteVersionRangeManager.j3(i).ranges.clear();
            cmdMsgChainV2ExecuteVersionRangeManager.n3(i);
        }
        CmdMsgChainV2ExecuteVersionRangeManager cmdMsgChainV2ExecuteVersionRangeManager2 = getCmdMsgChainV2ExecuteVersionRangeManager();
        cmdMsgChainV2ExecuteVersionRangeManager2.getSPUtils().X4(i, -1L, cmdMsgChainV2ExecuteVersionRangeManager2.p3("cmd_message_chain_v2_integrity_last_check_index"));
        getCmdMsgChainV2ReceivedVersionRangeManager().g3(i);
    }

    public final synchronized void n3(RequestItem item) {
        ResponseBody responseBody;
        GetUserMessageResponseBody getUserMessageResponseBody;
        Integer num;
        Boolean bool;
        Long l;
        Boolean bool2;
        Long l2;
        Intrinsics.checkNotNullParameter(item, "item");
        if (!IMSdkCmdV2ArchOpAB.LIZ(this.imSdkContext)) {
            return;
        }
        Response response = item.e;
        if (response != null && (responseBody = response.body) != null && (getUserMessageResponseBody = responseBody.get_user_message) != null) {
            Response response2 = item.e;
            if (response2 != null && (num = response2.inbox_type) != null) {
                int iIntValue = num.intValue();
                long jG3 = getCmdMessageChainV2Helper().g3(iIntValue);
                long jG32 = getRecentCmdConvHelper().g3(iIntValue);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("tryHandleV1MigrateV2 currentCmdMessageChainV2Index:");
                sb.append(jG3);
                sb.append(" currentCmdConvVersion:");
                sb.append(jG32);
                sb.append(" hasMore:");
                GetCmdMessageRespBody getCmdMessageRespBody = getUserMessageResponseBody.cmd_messages;
                Long l3 = null;
                if (getCmdMessageRespBody != null) {
                    bool = getCmdMessageRespBody.has_more;
                } else {
                    bool = null;
                }
                sb.append(bool);
                sb.append(" next_cmd_index:");
                GetCmdMessageRespBody getCmdMessageRespBody2 = getUserMessageResponseBody.cmd_messages;
                if (getCmdMessageRespBody2 != null) {
                    l = getCmdMessageRespBody2.next_cmd_index;
                } else {
                    l = null;
                }
                sb.append(l);
                sb.append(" next_cmd_message_chain_v2_index:");
                GetCmdMessageChainV2RespBody getCmdMessageChainV2RespBody = getUserMessageResponseBody.cmd_message_chain_v2;
                if (getCmdMessageChainV2RespBody != null) {
                    l3 = getCmdMessageChainV2RespBody.next_cmd_message_chain_v2_index;
                }
                sb.append(l3);
                sb.append(" max_cmd_message_conv_version:");
                sb.append(getUserMessageResponseBody.max_cmd_message_conv_version);
                logi("CmdChainV1MigrateV2Helper", StringBuilderCache.release(sb));
                if (jG32 != -1 && jG3 != -1) {
                    return;
                }
                GetCmdMessageRespBody getCmdMessageRespBody3 = getUserMessageResponseBody.cmd_messages;
                if (getCmdMessageRespBody3 != null && (bool2 = getCmdMessageRespBody3.has_more) != null) {
                    if (bool2.booleanValue()) {
                        return;
                    }
                    GetCmdMessageChainV2RespBody getCmdMessageChainV2RespBody2 = getUserMessageResponseBody.cmd_message_chain_v2;
                    if (getCmdMessageChainV2RespBody2 != null && (l2 = getCmdMessageChainV2RespBody2.next_cmd_message_chain_v2_index) != null) {
                        getCmdMessageChainV2Helper().j3(iIntValue, l2.longValue());
                    }
                    Long l4 = getUserMessageResponseBody.max_cmd_message_conv_version;
                    if (l4 != null) {
                        getRecentCmdConvHelper().i3(iIntValue, l4.longValue());
                    }
                }
            }
        }
    }

    public final long i3(int i) {
        long jLongValue;
        long jG3 = getCmdMessageChainV2Helper().g3(i);
        long jG32 = getRecentCmdConvHelper().g3(i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getCmdIndexWhenOutOfV2 cmdMessageChainV2Index:");
        sb.append(jG3);
        sb.append(" maxCmdMessageConvVersion:");
        sb.append(jG32);
        logi("CmdChainV1MigrateV2Helper", StringBuilderCache.release(sb));
        if (jG3 == -1 && jG32 == -1) {
            m3(i);
            return getSPUtils().l3(i);
        }
        m3(i);
        long jL3 = getSPUtils().l3(i);
        IMSdkContext context = this.imSdkContext;
        Intrinsics.checkNotNullParameter(context, "context");
        ABSettingsManager aBSettingsManager = ABSettingsManager.LIZ;
        IMSdkCmdV2DowngradeConfig iMSdkCmdV2DowngradeConfig = IMSdkCmdV2DowngradeSettings.LIZ;
        aBSettingsManager.getClass();
        if (((IMSdkCmdV2DowngradeConfig) ABSettingsManager.LIZLLL(context, "im_sdk_cmd_v2_downgrade_settings", iMSdkCmdV2DowngradeConfig, true)).LIZ() == 0) {
            logi("CmdChainV1MigrateV2Helper", "DOWNGRADE_TO_V1_TYPE_ORIGINAL");
            jLongValue = getSPUtils().l3(i);
        } else {
            Long l = (Long) getSPUtils().Q3(i, -1L, "cmd_index_backup");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getBackupCmdIndex inboxType ");
            sb2.append(i);
            sb2.append(" => ");
            sb2.append(l);
            logi("CmdChainV1MigrateV2Helper", StringBuilderCache.release(sb2));
            Intrinsics.checkNotNull(l);
            jLongValue = l.longValue();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("DOWNGRADE_TO_V1_TYPE_LATEST last cmd index:");
            sb3.append(jLongValue);
            sb3.append(" origin cmd index:");
            sb3.append(getSPUtils().l3(i));
            logi("CmdChainV1MigrateV2Helper", StringBuilderCache.release(sb3));
            if (jLongValue != -1) {
                getSPUtils().LLIZ(i, jLongValue);
            } else {
                jLongValue = getSPUtils().l3(i);
            }
        }
        logi("CmdChainV1MigrateV2Helper", "getCmdIndexWhenDowngradeV2ToV1 " + jLongValue);
        TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.imSdkContext);
        teaEventMonitorBuilder.LIZ = "cmd_msg_chain_v2_to_v1";
        teaEventMonitorBuilder.LIZ(Long.valueOf(jL3), "origin_cmd_index");
        teaEventMonitorBuilder.LIZ(Long.valueOf(jLongValue), "current_cmd_index");
        teaEventMonitorBuilder.LIZ(Long.valueOf(jG3), "cmd_msg_chain_v2_index");
        teaEventMonitorBuilder.LIZ(Long.valueOf(jG32), "cmd_conv_version");
        teaEventMonitorBuilder.LJFF();
        return jLongValue;
    }

    public final void l3(int i, long j) {
        String stackTraceString;
        long j2;
        Range range;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setBackupCmdIndex inboxType ");
        sb.append(i);
        sb.append(" => ");
        sb.append(j);
        sb.append(' ');
        if (j == -1) {
            stackTraceString = Log.getStackTraceString(new Exception());
        } else {
            stackTraceString = "";
        }
        sb.append(stackTraceString);
        logi("CmdChainV1MigrateV2Helper", StringBuilderCache.release(sb));
        getSPUtils().X4(i, Long.valueOf(j), "cmd_index_backup");
        CmdReceivedVersionRangeManager cmdReceivedVersionRangeManager = getCmdReceivedVersionRangeManager();
        synchronized (cmdReceivedVersionRangeManager) {
            List<Range> list = cmdReceivedVersionRangeManager.i3().ranges;
            if (list != null && (range = (Range) CollectionsKt___CollectionsKt.lastOrNull((List) list)) != null) {
                j2 = range.end;
            } else {
                j2 = 0;
            }
        }
        Range range2 = new Range(j2, j);
        if (range2.isValid()) {
            getCmdReceivedVersionRangeManager().k3(range2);
            getCmdReceivedVersionRangeManager().l3();
        }
        Range range3 = new Range(getCmdExecutedVersionRangeManager().h3(), j);
        if (range3.isValid()) {
            getCmdExecutedVersionRangeManager().i3(range3);
            getCmdExecutedVersionRangeManager().j3();
        }
        getSPUtils().F4(j);
        getSPUtils().E4(j);
    }

    public final void k3(int i, List<MessageBody> list, boolean z) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        int size = 0;
        if (list != null) {
            size = list.size();
        }
        SPUtils sPUtils = getSPUtils();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("last_cmd_count_check_time");
        sb.append('_');
        String str6 = ProfileManager.VERSION;
        if (!z) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        sb.append(str);
        Long lValueOf = (Long) sPUtils.Q3(i, -1L, StringBuilderCache.release(sb));
        if (lValueOf != null && lValueOf.longValue() == -1) {
            lValueOf = Long.valueOf(System.currentTimeMillis());
            SPUtils sPUtils2 = getSPUtils();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("last_cmd_count_check_time");
            sb2.append('_');
            if (!z) {
                str5 = "0";
            } else {
                str5 = ProfileManager.VERSION;
            }
            sb2.append(str5);
            sPUtils2.X4(i, lValueOf, StringBuilderCache.release(sb2));
        }
        SPUtils sPUtils3 = getSPUtils();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("cmd_count_from_mix_chain");
        sb3.append('_');
        if (!z) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        sb3.append(str2);
        int iIntValue = ((Integer) sPUtils3.Q3(i, 0, StringBuilderCache.release(sb3))).intValue() + size;
        SPUtils sPUtils4 = getSPUtils();
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("cmd_count_from_mix_chain");
        sb4.append('_');
        if (!z) {
            str3 = "0";
        } else {
            str3 = ProfileManager.VERSION;
        }
        sb4.append(str3);
        sPUtils4.X4(i, Integer.valueOf(iIntValue), StringBuilderCache.release(sb4));
        long jCurrentTimeMillis = System.currentTimeMillis();
        Intrinsics.checkNotNull(lValueOf);
        if (jCurrentTimeMillis - lValueOf.longValue() <= 86400000) {
            return;
        }
        TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.imSdkContext);
        teaEventMonitorBuilder.LIZ = "cmd_msg_count_from_cmd_chain";
        teaEventMonitorBuilder.LIZ(Integer.valueOf(iIntValue), "cmd_msg_count");
        teaEventMonitorBuilder.LIZ(Integer.valueOf(z ? 1 : 0), "cmd_msg_is_from_chain_v2");
        teaEventMonitorBuilder.LIZ(Integer.valueOf(i), "inbox_type");
        teaEventMonitorBuilder.LJFF();
        SPUtils sPUtils5 = getSPUtils();
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("last_cmd_count_check_time");
        sb5.append('_');
        if (!z) {
            str4 = "0";
        } else {
            str4 = ProfileManager.VERSION;
        }
        sb5.append(str4);
        sPUtils5.X4(i, Long.valueOf(System.currentTimeMillis()), StringBuilderCache.release(sb5));
        SPUtils sPUtils6 = getSPUtils();
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("cmd_count_from_mix_chain");
        sb6.append('_');
        if (!z) {
            str6 = "0";
        }
        sb6.append(str6);
        sPUtils6.X4(i, 0, StringBuilderCache.release(sb6));
    }
}
