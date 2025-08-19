package com.bytedance.im.core.internal.utils;

import X.InterfaceC20369714gO;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.im.core.client.IMClient;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.exp.IMSdkUnreadCountLogSwitch;
import com.bytedance.im.core.exp.ImGroupMemberVersionExp;
import com.bytedance.im.core.internal.task.DbTaskParams;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.ChatBot;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.MuteBadgeCountInfo;
import com.bytedance.im.core.proto.MuteMessageType;
import com.bytedance.im.core.proto.MuteReadBadgeCountInfo;
import com.bytedance.im.core.proto.ThreadBadgeCountInfo;
import com.bytedance.im.core.proto.ThreadBubbleMessageDirection;
import com.bytedance.im.core.proto.ThreadReadBadgeCountInfo;
import com.bytedance.im.core.utils.ImsdkModuleTag;
import com.bytedance.im.core.utils.aggregation.AggregationManager;
import com.bytedance.im.core.utils.aggregation.ConvKvWriteTask;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS160S0400000_41;
import kotlin.jvm.internal.ALambdaS167S1200000_41;
import kotlin.jvm.internal.ALambdaS19S1200100_41;
import kotlin.jvm.internal.ALambdaS79S2100000_41;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes37.dex */
public final class ConversationExtUtilKt {
    public static final long LJIIJ(Conversation conversation) {
        String localKV;
        Long longOrNull;
        if (conversation != null && (localKV = conversation.getLocalKV("start_index")) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(localKV)) != null) {
            long jLongValue = longOrNull.longValue();
            if (jLongValue > 0) {
                return jLongValue;
            }
        }
        return 0L;
    }

    public static final boolean LJIILIIL(Conversation conversation) {
        String str;
        Map<String, String> ext;
        ConversationCoreInfo coreInfo = conversation.getCoreInfo();
        if (coreInfo != null && (ext = coreInfo.getExt()) != null) {
            str = ext.get("a:s_group_create_type");
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, "2") && !Intrinsics.areEqual(str, "5")) {
            return false;
        }
        return true;
    }

    public static final void LJJIII(Conversation conversation) {
        conversation.setThreadImportantUnreadBadgeCount(Math.max(conversation.getThreadImportantBadgeCount() - conversation.getThreadImportantReadBadgeCount(), 0));
        conversation.setTotalThreadImportantUnreadBadgeCount(Math.max(conversation.getTotalThreadImportantBadgeCount() - conversation.getTotalThreadImportantReadBadgeCount(), 0));
    }

    public static final Map<String, String> LJI(Conversation conversation) {
        JsonObject jsonObject;
        String str;
        Intrinsics.checkNotNullParameter(conversation, "<this>");
        if (conversation.getSettingInfo() == null || conversation.getSettingInfo().getExt() == null || (str = conversation.getSettingInfo().getExt().get("a:push_part_disable_config")) == null || (jsonObject = GsonProtectorUtils.parse(new JsonParser(), str).getAsJsonObject()) == null) {
            jsonObject = new JsonObject();
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add("mentioned_by_user");
        arrayList.add("send_by_group_owner");
        HashMap map = new HashMap();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            JsonElement jsonElement = jsonObject.get(str2);
            if (jsonElement != null) {
                map.put(str2, jsonElement.getAsString());
            } else if (Intrinsics.areEqual(str2, "mentioned_by_user")) {
                map.put(str2, ProfileManager.VERSION);
            } else {
                map.put(str2, "0");
            }
        }
        return map;
    }

    public static final long LIZLLL(Conversation conversation, IMSdkContext imSdkContext) {
        String str;
        Long longOrNull;
        Intrinsics.checkNotNullParameter(conversation, "<this>");
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        int iLIZIZ = ImGroupMemberVersionExp.LIZIZ(imSdkContext.LJI().imSdkContext);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("local_group_member_version_");
        sb.append(iLIZIZ);
        String strRelease = StringBuilderCache.release(sb);
        Map<String, String> localKV = conversation.getLocalKV();
        if (localKV != null && (str = localKV.get(strRelease)) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null) {
            return longOrNull.longValue();
        }
        return -1L;
    }

    public static final long LJII(Conversation conversation, IMSdkContext imSdkContext) {
        String str;
        Long longOrNull;
        Intrinsics.checkNotNullParameter(conversation, "<this>");
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        imSdkContext.LJI().getClass();
        Map<String, String> localKV = conversation.getLocalKV();
        if (localKV != null && (str = localKV.get("server_group_member_version")) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null) {
            return longOrNull.longValue();
        }
        return -1L;
    }

    public static final void LJIILJJIL(final Conversation conversation, final IMSdkContext imSdkContext) {
        Intrinsics.checkNotNullParameter(conversation, "<this>");
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        for (MuteMessageType muteMessageType : MuteMessageType.values()) {
            imSdkContext.LIZLLL().getClass();
            final String strX3 = ConvertUtils.x3(muteMessageType);
            if (!Intrinsics.areEqual(strX3, "") && LIZ(conversation, strX3)) {
                LIZIZ(imSdkContext, new ITaskRunnable() { // from class: com.bytedance.im.core.internal.utils.ConversationExtUtilKt$markReadAllUnreadSkipMuteMsg$task$1
                    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                    public final Object LJLJLLL() {
                        InterfaceC20369714gO interfaceC20369714gOLJIILLIIL = imSdkContext.LJIIIZ().LJIILLIIL();
                        String conversationId = conversation.getConversationId();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(strX3);
                        sb.append("_read_badge_count");
                        String strRelease = StringBuilderCache.release(sb);
                        Conversation conversation2 = conversation;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(strX3);
                        sb2.append("_badge_count");
                        return Boolean.valueOf(interfaceC20369714gOLJIILLIIL.insertOrUpdateKV(conversationId, strRelease, conversation2.getLocalKV(StringBuilderCache.release(sb2))));
                    }
                }, "markReadAllUnreadSkipMuteMsg");
            }
        }
        LJJIIJ(conversation, imSdkContext);
    }

    public static final void LJJII(Conversation conversation, ThreadReadBadgeCountInfo threadReadBadgeCountInfo) {
        int iIntValue;
        if (threadReadBadgeCountInfo == null) {
            return;
        }
        Integer num = threadReadBadgeCountInfo.total_thread_important_read_badge_count;
        int iIntValue2 = 0;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        conversation.setTotalThreadImportantReadBadgeCount(Math.max(iIntValue, conversation.getTotalThreadImportantReadBadgeCount()));
        Integer num2 = threadReadBadgeCountInfo.thread_important_read_badge_count;
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        }
        conversation.setThreadImportantReadBadgeCount(Math.max(iIntValue2, conversation.getThreadImportantReadBadgeCount()));
    }

    public static final boolean LIZ(Conversation conversation, String type) {
        Intrinsics.checkNotNullParameter(conversation, "<this>");
        Intrinsics.checkNotNullParameter(type, "type");
        Map<String, String> localKV = conversation.getLocalKV();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(type);
        sb.append("_read_badge_count");
        String str = localKV.get(StringBuilderCache.release(sb));
        Map<String, String> localKV2 = conversation.getLocalKV();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(type);
        sb2.append("_badge_count");
        String str2 = localKV2.get(StringBuilderCache.release(sb2));
        if (str2 != null) {
            if (str == null || Integer.parseInt(str) < Integer.parseInt(str2)) {
                Map<String, String> localKV3 = conversation.getLocalKV();
                Intrinsics.checkNotNullExpressionValue(localKV3, "getLocalKV(...)");
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(type);
                sb3.append("_read_badge_count");
                localKV3.put(StringBuilderCache.release(sb3), str2);
                return true;
            }
            return false;
        }
        return false;
    }

    public static final long LIZJ(IMSdkContext imSdkContext, String str) {
        String str2;
        Long longOrNull;
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        int iLIZIZ = ImGroupMemberVersionExp.LIZIZ(imSdkContext.LJI().imSdkContext);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("local_group_member_version_");
        sb.append(iLIZIZ);
        ALambdaS79S2100000_41 aLambdaS79S2100000_41 = new ALambdaS79S2100000_41(imSdkContext, str, StringBuilderCache.release(sb), 0);
        if (imSdkContext.LIZJ()) {
            str2 = (String) imSdkContext.LJIIIZ().LJIIJJI("getLocalGroupMemberVersion", DbExePriority.NORMAL, new ConversationExtUtilKt$sam$com_bytedance_im_core_internal_task_ITaskRunnable$0(aLambdaS79S2100000_41));
        } else {
            str2 = (String) imSdkContext.LJ().LJ("getLocalGroupMemberVersion", DbType.CONV, DbExePriority.NORMAL, GeckoXAdapter.INVALID_BUCKET_ID, new ConversationExtUtilKt$sam$com_bytedance_im_core_internal_task_ITaskRunnable$0(aLambdaS79S2100000_41));
        }
        if (str2 != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str2)) != null) {
            return longOrNull.longValue();
        }
        return -1L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Map<String, String> LJFF(Conversation conversation, IMSdkContext imSdkContext) {
        Intrinsics.checkNotNullParameter(conversation, "<this>");
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        Map<String, String> mapLJI = LJI(conversation);
        HashMap map = new HashMap();
        for (Map.Entry entry : ((HashMap) mapLJI).entrySet()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("msg_reminder_config_");
            sb.append((String) entry.getKey());
            String strRelease = StringBuilderCache.release(sb);
            String str = conversation.getLocalKV().get(strRelease);
            if (str == null) {
                str = "";
            }
            if (!Intrinsics.areEqual(str, entry.getValue())) {
                map.put(strRelease, entry.getValue());
                Map<String, String> localKV = conversation.getLocalKV();
                Intrinsics.checkNotNullExpressionValue(localKV, "getLocalKV(...)");
                localKV.put(strRelease, entry.getValue());
            }
        }
        return map;
    }

    public static final List<MuteBadgeCountInfo> LJIIIIZZ(Conversation conversation, IMSdkContext imSdkContext) {
        Intrinsics.checkNotNullParameter(conversation, "<this>");
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        ArrayList arrayList = new ArrayList();
        for (MuteMessageType muteMessageType : MuteMessageType.values()) {
            imSdkContext.LIZLLL().getClass();
            String strX3 = ConvertUtils.x3(muteMessageType);
            if (!Intrinsics.areEqual(strX3, "")) {
                Map<String, String> localKV = conversation.getLocalKV();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strX3);
                sb.append("_badge_count");
                String str = localKV.get(StringBuilderCache.release(sb));
                if (str != null) {
                    arrayList.add(new MuteBadgeCountInfo(muteMessageType, Integer.valueOf(Integer.parseInt(str))));
                }
            }
        }
        return arrayList;
    }

    public static final List<MuteReadBadgeCountInfo> LJIIIZ(Conversation conversation, IMSdkContext imSdkContext) {
        Intrinsics.checkNotNullParameter(conversation, "<this>");
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        ArrayList arrayList = new ArrayList();
        for (MuteMessageType muteMessageType : MuteMessageType.values()) {
            imSdkContext.LIZLLL().getClass();
            String strX3 = ConvertUtils.x3(muteMessageType);
            if (!Intrinsics.areEqual(strX3, "")) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strX3);
                sb.append("_read_badge_count");
                String str = conversation.getLocalKV().get(StringBuilderCache.release(sb));
                if (str != null) {
                    arrayList.add(new MuteReadBadgeCountInfo(muteMessageType, Integer.valueOf(Integer.parseInt(str))));
                }
            }
        }
        return arrayList;
    }

    public static final boolean LJIIL(Conversation conversation, IMSdkContext imSdkContext) {
        Message lastMessage;
        String uuid;
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        if (conversation == null || (lastMessage = conversation.getLastMessage()) == null || (uuid = lastMessage.getUuid()) == null || uuid.length() == 0) {
            return false;
        }
        String uuid2 = conversation.getLastMessage().getUuid();
        if (Intrinsics.areEqual(uuid2, conversation.getLocalKV("last_check_msg_leak_id"))) {
            return true;
        }
        conversation.addLocalKV("last_check_msg_leak_id", uuid2);
        ALambdaS167S1200000_41 aLambdaS167S1200000_41 = new ALambdaS167S1200000_41(imSdkContext, conversation, uuid2, 4);
        if (imSdkContext.LIZJ()) {
            imSdkContext.LJIIIZ().LIZIZ("update_last_check_msg_uuid", DbExePriority.NORMAL, new ConversationExtUtilKt$sam$com_bytedance_im_core_internal_task_ITaskRunnable$0(aLambdaS167S1200000_41), null);
            return false;
        }
        imSdkContext.LJ().LIZLLL(new DbTaskParams("update_last_check_msg_uuid", DbType.CONV, DbAction.WRITE, DbExePriority.LOW, new ConversationExtUtilKt$sam$com_bytedance_im_core_internal_task_ITaskRunnable$0(aLambdaS167S1200000_41)));
        return false;
    }

    public static final void LJIIZILJ(Conversation conversation, IMSdkContext imSdkContext) {
        Message lastMessage;
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        if (conversation != null && (lastMessage = conversation.getLastMessage()) != null && !lastMessage.isDeleted() && lastMessage.getSvrStatus() == 0) {
            if (TextUtils.equals(lastMessage.getUuid(), conversation.getLastHintMessageUuid())) {
                conversation.setLastHintMessage(lastMessage);
                return;
            }
            IMClient iMClient = imSdkContext.LJIIIZ;
            boolean zW2 = imSdkContext.getAspectWrapper().w2(lastMessage, "ConversationExtUtil.getLastHintMessageOpt");
            if (iMClient.getBridge().isEnableMessageNotFloatAndNotHint() && zW2) {
                conversation.setLastHintMessage(lastMessage);
            }
        }
    }

    public static final void LJJI(Conversation conversation, ThreadBadgeCountInfo threadBadgeCountInfo) {
        int iIntValue;
        int iIntValue2;
        if (threadBadgeCountInfo == null) {
            return;
        }
        Integer num = threadBadgeCountInfo.total_thread_important_badge_count;
        int iIntValue3 = 0;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        conversation.setTotalThreadImportantBadgeCount(Math.max(iIntValue, conversation.getTotalThreadImportantBadgeCount()));
        Integer num2 = threadBadgeCountInfo.thread_important_badge_count;
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        } else {
            iIntValue2 = 0;
        }
        conversation.setThreadImportantBadgeCount(Math.max(iIntValue2, conversation.getThreadImportantBadgeCount()));
        Integer num3 = threadBadgeCountInfo.thread_total_count;
        if (num3 != null) {
            iIntValue3 = num3.intValue();
        }
        conversation.setThreadMessageCount(Math.max(iIntValue3, conversation.getThreadMessageCount()));
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [T, java.lang.Object, java.lang.String] */
    public static final void LJJIIJ(final Conversation conversation, final IMSdkContext imSdkContext) {
        Intrinsics.checkNotNullParameter(conversation, "<this>");
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        if (conversation.getLocalKV() == null) {
            conversation.setLocalKV(new HashMap());
        }
        String str = conversation.getLocalKV().get("unread_skip_mute_msg_count");
        String strValueOf = String.valueOf(LJ(conversation, imSdkContext, false));
        Map<String, String> localKV = conversation.getLocalKV();
        Intrinsics.checkNotNullExpressionValue(localKV, "getLocalKV(...)");
        localKV.put("unread_skip_mute_msg_count", strValueOf);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        if (IMSdkUnreadCountLogSwitch.LIZ(imSdkContext)) {
            ?? stackTraceString = Log.getStackTraceString(new Exception());
            Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
            objectRef.element = stackTraceString;
        }
        if (!Intrinsics.areEqual(str, strValueOf)) {
            LIZIZ(imSdkContext, new ITaskRunnable() { // from class: com.bytedance.im.core.internal.utils.ConversationExtUtilKt$updateUnreadSkipMuteCount$task$1
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    if (IMSdkUnreadCountLogSwitch.LIZ(imSdkContext)) {
                        HashMap map = new HashMap();
                        map.put("unread_skip_mute_msg_count", String.valueOf(conversation.getUnreadSkipMuteCount()));
                        map.put("from", objectRef.element);
                        imSdkContext.getIMLogInternal().logI(ImsdkModuleTag.UNREAD, "updateUnreadSkipMuteCount", map);
                    }
                    return Boolean.valueOf(imSdkContext.LJIIIZ().LJIILLIIL().insertOrUpdateKV(conversation.getConversationId(), "unread_skip_mute_msg_count", String.valueOf(conversation.getUnreadSkipMuteCount())));
                }
            }, "updateUnreadSkipMuteCount");
        }
        if (conversation.getLocalKV() == null) {
            conversation.setLocalKV(new HashMap());
        }
        String str2 = conversation.getLocalKV().get("unread_important_msg_count");
        final String strValueOf2 = String.valueOf(LJ(conversation, imSdkContext, true));
        Map<String, String> localKV2 = conversation.getLocalKV();
        Intrinsics.checkNotNullExpressionValue(localKV2, "getLocalKV(...)");
        localKV2.put("unread_important_msg_count", strValueOf2);
        if (!Intrinsics.areEqual(str2, strValueOf2)) {
            LIZIZ(imSdkContext, new ITaskRunnable() { // from class: com.bytedance.im.core.internal.utils.ConversationExtUtilKt$updateUnreadImportantMsgCount$task$1
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    return Boolean.valueOf(imSdkContext.LJIIIZ().LJIILLIIL().insertOrUpdateKV(conversation.getConversationId(), "unread_important_msg_count", strValueOf2));
                }
            }, "updateUnreadImportantMsgCount");
        }
    }

    public static final void LJJIIJZLJL(Conversation conversation, IMSdkContext imSdkContext) {
        Intrinsics.checkNotNullParameter(conversation, "<this>");
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        if (conversation.getLocalKV() == null) {
            conversation.setLocalKV(new HashMap());
        }
        String str = conversation.getLocalKV().get("unread_skip_mute_msg_count");
        String strValueOf = String.valueOf(LJ(conversation, imSdkContext, false));
        if (IMSdkUnreadCountLogSwitch.LIZ(imSdkContext)) {
            HashMap map = new HashMap();
            map.put("unread_skip_mute_msg_count", strValueOf);
            map.put("from", Log.getStackTraceString(new Exception()));
            imSdkContext.getIMLogInternal().logI(ImsdkModuleTag.UNREAD, "updateUnreadSkipMuteCount2", map);
        }
        Map<String, String> localKV = conversation.getLocalKV();
        Intrinsics.checkNotNullExpressionValue(localKV, "getLocalKV(...)");
        localKV.put("unread_skip_mute_msg_count", strValueOf);
        if (!Intrinsics.areEqual(str, strValueOf)) {
            ((AggregationManager) imSdkContext.LJIILJJIL(AggregationManager.class)).g3(new ConvKvWriteTask(conversation.getConversationId(), "unread_skip_mute_msg_count", String.valueOf(conversation.getUnreadSkipMuteCount()), false, null, null, false));
        }
        if (conversation.getLocalKV() == null) {
            conversation.setLocalKV(new HashMap());
        }
        String str2 = conversation.getLocalKV().get("unread_important_msg_count");
        String strValueOf2 = String.valueOf(LJ(conversation, imSdkContext, true));
        Map<String, String> localKV2 = conversation.getLocalKV();
        Intrinsics.checkNotNullExpressionValue(localKV2, "getLocalKV(...)");
        localKV2.put("unread_important_msg_count", strValueOf2);
        if (!Intrinsics.areEqual(str2, strValueOf2)) {
            ((AggregationManager) imSdkContext.LJIILJJIL(AggregationManager.class)).g3(new ConvKvWriteTask(conversation.getConversationId(), "unread_important_msg_count", strValueOf2, false, null, null, false));
        }
    }

    public static final <T> void LIZIZ(IMSdkContext iMSdkContext, ITaskRunnable<T> iTaskRunnable, String str) {
        if (iMSdkContext.LIZJ()) {
            iMSdkContext.LJIIIZ().LIZIZ(str, DbExePriority.NORMAL, iTaskRunnable, null);
            return;
        }
        DbType dbType = DbType.CONV;
        if (iMSdkContext.LIZIZ(dbType)) {
            iMSdkContext.LJ().LIZ(str, dbType, DbExePriority.NORMAL, iTaskRunnable);
        } else {
            iTaskRunnable.LJLJLLL();
        }
    }

    public static final boolean LJIILLIIL(int i, Conversation conversation, String type) {
        Intrinsics.checkNotNullParameter(conversation, "<this>");
        Intrinsics.checkNotNullParameter(type, "type");
        if (conversation.getLocalKV() == null) {
            conversation.setLocalKV(new HashMap());
        }
        String str = conversation.getLocalKV().get(type);
        if (str != null && i <= Integer.parseInt(str)) {
            return false;
        }
        Map<String, String> localKV = conversation.getLocalKV();
        Intrinsics.checkNotNullExpressionValue(localKV, "getLocalKV(...)");
        localKV.put(type, String.valueOf(i));
        return true;
    }

    public static final void LJIJI(Conversation conversation, IMSdkContext imSdkContext, long j) {
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        if (conversation == null) {
            return;
        }
        conversation.setOrderTimestamp(j);
        conversation.addLocalKV("order_timestamp", String.valueOf(j));
        ConvKvWriteTask convKvWriteTask = new ConvKvWriteTask(conversation.getConversationId(), "order_timestamp", String.valueOf(j), false, null, null, false);
        imSdkContext.getClass();
        ((AggregationManager) imSdkContext.LJIILJJIL(AggregationManager.class)).g3(convKvWriteTask);
    }

    public static final void LJJIFFI(final Conversation conversation, final IMSdkContext imSdkContext, ThreadBubbleMessageDirection threadBubbleMessageDirection) {
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        if (conversation != null && threadBubbleMessageDirection != null) {
            final String str = "thread_bubble_msg_direction";
            String localKV = conversation.getLocalKV("thread_bubble_msg_direction");
            if (localKV == null) {
                localKV = "";
            }
            if (localKV.length() <= 0 && threadBubbleMessageDirection != ThreadBubbleMessageDirection.NEW) {
                final String strValueOf = String.valueOf(threadBubbleMessageDirection.getValue());
                conversation.addLocalKV("thread_bubble_msg_direction", strValueOf);
                LIZIZ(imSdkContext, new ConversationExtUtilKt$sam$com_bytedance_im_core_internal_task_ITaskRunnable$0(new Function0<Boolean>() { // from class: com.bytedance.im.core.internal.utils.ConversationExtUtilKt$updateThreadBubbleMsgDirection$task$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Boolean invoke() {
                        return Boolean.valueOf(imSdkContext.LJIIIZ().LJIILLIIL().insertOrUpdateKV(conversation.getConversationId(), str, strValueOf));
                    }
                }), "updateThreadBubbleMsgDirection");
            }
        }
    }

    public static final void LJIJJ(Conversation conversation, IMSdkContext imSdkContext, long j) throws NumberFormatException {
        long j2;
        Intrinsics.checkNotNullParameter(conversation, "<this>");
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        if (conversation.getLocalKV() == null) {
            conversation.setLocalKV(new HashMap());
        }
        imSdkContext.LJI().getClass();
        String str = conversation.getLocalKV().get("server_group_member_version");
        if (str != null) {
            j2 = Long.parseLong(str);
        } else {
            j2 = -1;
        }
        if (j > j2) {
            Map<String, String> localKV = conversation.getLocalKV();
            Intrinsics.checkNotNullExpressionValue(localKV, "getLocalKV(...)");
            localKV.put("server_group_member_version", String.valueOf(j));
            LIZIZ(imSdkContext, new ConversationExtUtilKt$sam$com_bytedance_im_core_internal_task_ITaskRunnable$0(new ALambdaS19S1200100_41(imSdkContext, conversation, "server_group_member_version", j, 2)), "updateServerGroupMemberVersion");
            return;
        }
        IMLogInternal iMLogInternal = imSdkContext.getIMLogInternal();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateServerGroupMemberVersion localServerVersion: ");
        sb.append(j2);
        sb.append(", updateVersion: ");
        sb.append(j);
        iMLogInternal.i(StringBuilderCache.release(sb));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v0, types: [T, java.lang.String] */
    public static final void LJIL(Conversation conversation, IMSdkContext imSdkContext, List<MuteBadgeCountInfo> muteBadgeCountInfos) {
        Intrinsics.checkNotNullParameter(conversation, "<this>");
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        Intrinsics.checkNotNullParameter(muteBadgeCountInfos, "muteBadgeCountInfos");
        for (MuteBadgeCountInfo muteBadgeCountInfo : muteBadgeCountInfos) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            ConvertUtils convertUtilsLIZLLL = imSdkContext.LIZLLL();
            MuteMessageType muteMessageType = muteBadgeCountInfo.message_type;
            convertUtilsLIZLLL.getClass();
            ?? X3 = ConvertUtils.x3(muteMessageType);
            objectRef.element = X3;
            if (!Intrinsics.areEqual((Object) X3, "")) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append((String) objectRef.element);
                sb.append("_badge_count");
                ?? Release = StringBuilderCache.release(sb);
                objectRef.element = Release;
                Integer badge_count = muteBadgeCountInfo.badge_count;
                Intrinsics.checkNotNullExpressionValue(badge_count, "badge_count");
                if (LJIILLIIL(badge_count.intValue(), conversation, Release)) {
                    LIZIZ(imSdkContext, new ConversationExtUtilKt$sam$com_bytedance_im_core_internal_task_ITaskRunnable$0(new ALambdaS160S0400000_41(imSdkContext, (IMSdkContext) conversation, (Conversation) objectRef, (Ref.ObjectRef<String>) muteBadgeCountInfo, (MuteBadgeCountInfo) 2)), "updateSkipMuteBadgeCount");
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v0, types: [T, java.lang.String] */
    public static final void LJJ(Conversation conversation, IMSdkContext imSdkContext, List<MuteReadBadgeCountInfo> muteReadBadgeCountInfos) {
        Intrinsics.checkNotNullParameter(conversation, "<this>");
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        Intrinsics.checkNotNullParameter(muteReadBadgeCountInfos, "muteReadBadgeCountInfos");
        ConvertUtils convertUtilsLIZLLL = imSdkContext.LIZLLL();
        for (MuteReadBadgeCountInfo muteReadBadgeCountInfo : muteReadBadgeCountInfos) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            MuteMessageType muteMessageType = muteReadBadgeCountInfo.message_type;
            convertUtilsLIZLLL.getClass();
            ?? X3 = ConvertUtils.x3(muteMessageType);
            objectRef.element = X3;
            if (!Intrinsics.areEqual((Object) X3, "")) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append((String) objectRef.element);
                sb.append("_read_badge_count");
                ?? Release = StringBuilderCache.release(sb);
                objectRef.element = Release;
                Integer read_badge_count = muteReadBadgeCountInfo.read_badge_count;
                Intrinsics.checkNotNullExpressionValue(read_badge_count, "read_badge_count");
                if (LJIILLIIL(read_badge_count.intValue(), conversation, Release)) {
                    LIZIZ(imSdkContext, new ConversationExtUtilKt$sam$com_bytedance_im_core_internal_task_ITaskRunnable$0(new ALambdaS160S0400000_41(imSdkContext, (IMSdkContext) conversation, (Conversation) objectRef, (Ref.ObjectRef<String>) muteReadBadgeCountInfo, (MuteReadBadgeCountInfo) 3)), "updateSkipMuteReadBadgeCount");
                }
            }
        }
    }

    public static final int LJ(Conversation conversation, IMSdkContext imSdkContext, boolean z) {
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        Map<String, String> mapLJI = LJI(conversation);
        imSdkContext.getClass();
        HashMap map = (HashMap) mapLJI;
        int i = 0;
        int i2 = 0;
        for (Map.Entry entry : map.entrySet()) {
            if (z || Intrinsics.areEqual(entry.getValue(), ProfileManager.VERSION)) {
                Map<String, String> localKV = conversation.getLocalKV();
                StringBuilder sb = StringBuilderCache.get();
                sb.append((String) entry.getKey());
                sb.append("_read_badge_count");
                String str = localKV.get(StringBuilderCache.release(sb));
                Map<String, String> localKV2 = conversation.getLocalKV();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append((String) entry.getKey());
                sb2.append("_badge_count");
                String str2 = localKV2.get(StringBuilderCache.release(sb2));
                if (str != null && str2 != null) {
                    int i3 = Integer.parseInt(str2) - Integer.parseInt(str);
                    if (i3 < 0) {
                        i3 = 0;
                    }
                    i2 += i3;
                }
            }
        }
        if (z || Intrinsics.areEqual(map.get("mentioned_by_user"), ProfileManager.VERSION) || Intrinsics.areEqual(map.get("send_by_group_owner"), ProfileManager.VERSION)) {
            String str3 = conversation.getLocalKV().get("mention_and_send_by_group_owner_read_badge_count");
            String str4 = conversation.getLocalKV().get("mention_and_send_by_group_owner_badge_count");
            if (str3 != null && str4 != null) {
                int i4 = Integer.parseInt(str4) - Integer.parseInt(str3);
                if (i4 >= 0) {
                    i = i4;
                }
                return i2 + i;
            }
            return i2;
        }
        return i2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0064, code lost:
    
        r3.add(r7);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJIIJJI(final com.bytedance.im.core.model.Conversation r10, final com.bytedance.im.core.mi.IMSdkContext r11, java.util.List<com.bytedance.im.core.model.ChatBot> r12) {
        /*
            java.lang.String r6 = ""
            java.lang.String r0 = "imSdkContext"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.util.List r3 = r10.getChatBots()
            if (r3 != 0) goto L12
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
        L12:
            java.util.Iterator r9 = r12.iterator()
        L16:
            boolean r0 = r9.hasNext()
            java.lang.String r5 = "a:group_bots_info"
            if (r0 == 0) goto L68
            java.lang.Object r7 = r9.next()
            com.bytedance.im.core.model.ChatBot r7 = (com.bytedance.im.core.model.ChatBot) r7
            java.util.Iterator r8 = r3.iterator()
        L28:
            boolean r0 = r8.hasNext()
            r4 = 0
            if (r0 == 0) goto L64
            java.lang.Object r2 = r8.next()
            r0 = r2
            com.bytedance.im.core.model.ChatBot r0 = (com.bytedance.im.core.model.ChatBot) r0
            java.lang.Long r1 = r0.getUid()
            java.lang.Long r0 = r7.getUid()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L28
            if (r2 == 0) goto L64
            com.bytedance.im.core.internal.utils.IMLogInternal r2 = r11.getIMLogInternal()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "insertBots bot exist, uid="
            r1.append(r0)
            java.lang.Long r0 = r7.getUid()
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r2.LIZLLL(r5, r1, r4, r0)
            goto L16
        L64:
            r3.add(r7)
            goto L16
        L68:
            r10.setChatBots(r3)
            com.google.gson.Gson r0 = com.bytedance.im.core.internal.utils.GsonUtil.getGson()     // Catch: java.lang.Exception -> L74
            java.lang.String r2 = r0.toJson(r3)     // Catch: java.lang.Exception -> L74
            goto L81
        L74:
            r4 = move-exception
            java.lang.String r3 = "c.b.i.co.in.ut.con33"
            java.lang.String r2 = "insbot1"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            r2 = r6
        L81:
            java.util.Map r0 = r10.getLocalKV()
            java.lang.Object r0 = r0.get(r5)
            if (r0 != 0) goto L8c
            r0 = r6
        L8c:
            if (r2 == 0) goto L8f
            r6 = r2
        L8f:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
            if (r0 == 0) goto L96
            return
        L96:
            java.util.Map r0 = r10.getLocalKV()
            if (r0 == 0) goto L9f
            r0.put(r5, r2)
        L9f:
            com.bytedance.im.core.internal.utils.ConversationExtUtilKt$insertBots$task$1 r1 = new com.bytedance.im.core.internal.utils.ConversationExtUtilKt$insertBots$task$1
            r1.<init>()
            java.lang.String r0 = "insertBots"
            LIZIZ(r11, r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.utils.ConversationExtUtilKt.LJIIJJI(com.bytedance.im.core.model.Conversation, com.bytedance.im.core.mi.IMSdkContext, java.util.List):void");
    }

    public static final void LJIILL(Conversation conversation, IMSdkContext imSdkContext, List<Long> list) {
        String json;
        String str = "";
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        List<ChatBot> chatBots = conversation.getChatBots();
        if (chatBots == null) {
            chatBots = new ArrayList<>();
        }
        ArrayList arrayList = new ArrayList();
        for (ChatBot chatBot : chatBots) {
            if (!CollectionsKt___CollectionsKt.contains(list, chatBot.getUid())) {
                Intrinsics.checkNotNull(chatBot);
                arrayList.add(chatBot);
            }
        }
        conversation.setChatBots(arrayList);
        try {
            json = GsonUtil.getGson().toJson(arrayList);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.ut.con33", "rembot1", "java/lang/Exception", ProfileManager.VERSION);
            json = "";
        }
        String str2 = conversation.getLocalKV().get("a:group_bots_info");
        if (str2 == null) {
            str2 = "";
        }
        if (json != null) {
            str = json;
        }
        if (Intrinsics.areEqual(str2, str)) {
            return;
        }
        Map<String, String> localKV = conversation.getLocalKV();
        if (localKV != null) {
            localKV.put("a:group_bots_info", json);
        }
        LIZIZ(imSdkContext, new ConversationExtUtilKt$sam$com_bytedance_im_core_internal_task_ITaskRunnable$0(new ALambdaS167S1200000_41(imSdkContext, conversation, json, 5)), "removeBots");
    }

    public static final void LJIJ(Conversation conversation, IMSdkContext imSdkContext, long j) throws NumberFormatException {
        long j2;
        Intrinsics.checkNotNullParameter(conversation, "<this>");
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        if (conversation.getLocalKV() == null) {
            conversation.setLocalKV(new HashMap());
        }
        int iLIZIZ = ImGroupMemberVersionExp.LIZIZ(imSdkContext.LJI().imSdkContext);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("local_group_member_version_");
        sb.append(iLIZIZ);
        String strRelease = StringBuilderCache.release(sb);
        String str = conversation.getLocalKV().get(strRelease);
        if (str != null) {
            j2 = Long.parseLong(str);
        } else {
            j2 = -1;
        }
        if (j > j2) {
            Map<String, String> localKV = conversation.getLocalKV();
            Intrinsics.checkNotNullExpressionValue(localKV, "getLocalKV(...)");
            localKV.put(strRelease, String.valueOf(j));
            LIZIZ(imSdkContext, new ConversationExtUtilKt$sam$com_bytedance_im_core_internal_task_ITaskRunnable$0(new ALambdaS19S1200100_41(imSdkContext, conversation, strRelease, j, 1)), "updateLocalGroupMemberVersion");
            return;
        }
        IMLogInternal iMLogInternal = imSdkContext.getIMLogInternal();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("updateLocalGroupMemberVersion localVersion: ");
        sb2.append(j2);
        sb2.append(", updateVersion: ");
        sb2.append(j);
        iMLogInternal.i(StringBuilderCache.release(sb2));
    }

    public static final void LJIJJLI(final Conversation conversation, final IMSdkContext imSdkContext, Long l, HashMap<String, String> map) {
        final String json;
        String str;
        Map<String, String> ext;
        String str2 = "";
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        List<ChatBot> chatBots = conversation.getChatBots();
        if (chatBots == null) {
            chatBots = new ArrayList<>();
        }
        for (ChatBot chatBot : chatBots) {
            if (Intrinsics.areEqual(chatBot.getUid(), l) && (str = map.get("a:bot_perm")) != null && (ext = chatBot.getExt()) != null) {
                ext.put("a:bot_perm", str);
            }
        }
        try {
            json = GsonUtil.getGson().toJson(chatBots);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.ut.con33", "usinbot4pe", "java/lang/Exception", ProfileManager.VERSION);
            json = "";
        }
        conversation.setChatBots(chatBots);
        String str3 = conversation.getLocalKV().get("a:group_bots_info");
        if (str3 == null) {
            str3 = "";
        }
        if (json != null) {
            str2 = json;
        }
        if (Intrinsics.areEqual(str3, str2)) {
            return;
        }
        Map<String, String> localKV = conversation.getLocalKV();
        if (localKV != null) {
            localKV.put("a:group_bots_info", json);
        }
        LIZIZ(imSdkContext, new ITaskRunnable() { // from class: com.bytedance.im.core.internal.utils.ConversationExtUtilKt$updateSingleBotPermission$task$1
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                String conversationId;
                InterfaceC20369714gO interfaceC20369714gOLJIILLIIL = imSdkContext.LJIIIZ().LJIILLIIL();
                Conversation conversation2 = conversation;
                if (conversation2 != null) {
                    conversationId = conversation2.getConversationId();
                } else {
                    conversationId = null;
                }
                return Boolean.valueOf(interfaceC20369714gOLJIILLIIL.insertOrUpdateKV(conversationId, "a:group_bots_info", json));
            }
        }, "updateSingleBotPermission");
    }
}
