package com.bytedance.im.core.internal.utils;

import X.RunnableC20408714mg;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.db.model.ConversationSubInfo;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.exp.IMSdkUnreadCountLogSwitch;
import com.bytedance.im.core.exp.ImSdkConversationExtOpAB;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.ConvertUtils;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.ConversationSettingInfo;
import com.bytedance.im.core.model.ConversationUnreadCountInfo;
import com.bytedance.im.core.model.ConvertConvResult;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ParticipantDiffInfo;
import com.bytedance.im.core.model.SenderInfo;
import com.bytedance.im.core.proto.BlockSource;
import com.bytedance.im.core.proto.BlockStatus;
import com.bytedance.im.core.proto.ConvUnreadUnion;
import com.bytedance.im.core.proto.ConversationInfoV2;
import com.bytedance.im.core.proto.ExtVersion;
import com.bytedance.im.core.proto.MessageBody;
import com.bytedance.im.core.proto.MessageType;
import com.bytedance.im.core.proto.MuteMessageType;
import com.bytedance.im.core.proto.Participant;
import com.bytedance.im.core.proto.SubConversation;
import com.bytedance.im.core.utils.MergePigeonHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public class ConvertUtils extends MultiInstanceBaseObject {

    /* renamed from: com.bytedance.im.core.internal.utils.ConvertUtils$1, reason: invalid class name */
    /* loaded from: classes45.dex */
    public class AnonymousClass1 extends TypeToken<Map<String, String>> {
        public AnonymousClass1(ConvertUtils convertUtils) {
        }
    }

    public ConvertUtils(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
    }

    public static String s3(Map map) {
        if (map != null) {
            try {
                if (map.size() > 0) {
                    return GsonUtil.getGson().toJson(map);
                }
                return "";
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.ut.con14", "con1ma", "java/lang/Exception", ProfileManager.VERSION);
                return "";
            }
        }
        return "";
    }

    public final long computeUnreadCount(final Conversation conversation) {
        return ((Long) executeReadBlock("computeUnreadCount", DbType.CONV, DbExePriority.NORMAL, 0L, new ITaskRunnable() { // from class: X.14l8
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                ConvertUtils convertUtils = this.a;
                return Long.valueOf(convertUtils.getIMConversationDaoDelegate().computeUnreadCount(conversation));
            }
        })).longValue();
    }

    public static SenderInfo o3(Map map) {
        if (map != null && !map.isEmpty()) {
            return new SenderInfo((String) map.get("s:protrait"), (String) map.get("s:nick_name"), (String) map.get("s:basic_ext_info"));
        }
        return null;
    }

    public static Map r3(JSONObject jSONObject) {
        HashMap map = new HashMap();
        if (jSONObject == null) {
            return map;
        }
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                map.put(next, JSONObjectProtectorUtils.getString(jSONObject, next));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.ut.con14", "con1jsontma", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return map;
    }

    public static JSONObject t3(Map map) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (map != null && !map.isEmpty()) {
            for (Map.Entry entry : map.entrySet()) {
                try {
                    jSONObject.put((String) entry.getKey(), entry.getValue());
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.i.co.in.ut.con14", "con1matjson", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
        return jSONObject;
    }

    public static MuteMessageType v3(int i) {
        try {
            for (MuteMessageType muteMessageType : MuteMessageType.values()) {
                if (muteMessageType.getValue() == i) {
                    return muteMessageType;
                }
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.ut.con14", "con1mutmety", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static String x3(MuteMessageType muteMessageType) {
        if (muteMessageType == null) {
            return "";
        }
        try {
            if (muteMessageType == MuteMessageType.TYPE_MENTION) {
                return "mentioned_by_user";
            }
            if (muteMessageType == MuteMessageType.TYPE_SEND_BY_GROUP_OWNER) {
                return "send_by_group_owner";
            }
            if (muteMessageType == MuteMessageType.TYPE_AUTO_SEND_BY_SERVER) {
                return "auto_send_by_server";
            }
            if (muteMessageType != MuteMessageType.TYPE_MENTION_AND_SEND_BY_GROUP_OWNER) {
                return "";
            }
            return "mention_and_send_by_group_owner";
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.ut.con14", "con1str", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    public final Message w3(MessageBody messageBody) {
        String string;
        HashMap map = null;
        if (messageBody == null) {
            return null;
        }
        Map<String, String> map2 = messageBody.ext;
        if (map2 != null && map2.containsKey("s:client_message_id") && !TextUtils.isEmpty(messageBody.ext.get("s:client_message_id"))) {
            string = messageBody.ext.get("s:client_message_id");
        } else {
            string = "";
        }
        Message message = new Message(getModuleDepend());
        message.setMsgId(messageBody.server_message_id.longValue());
        message.setSecSender(messageBody.sec_sender);
        if (TextUtils.isEmpty(string)) {
            string = UUID.randomUUID().toString();
        }
        message.setUuid(string);
        Long l = messageBody.create_time;
        if (l != null) {
            message.setCreatedAt(l.longValue());
        }
        message.setMsgType(messageBody.message_type.intValue());
        message.setConversationId(messageBody.conversation_id);
        message.setConversationType(messageBody.conversation_type.intValue());
        message.setSender(messageBody.sender.longValue());
        message.setContent(messageBody.content);
        int iIntValue = 0;
        message.setDeleted(0);
        message.setMsgStatus(5);
        if (getIMClient().getOptions().autoMergeAttachment) {
            getAttachmentUtils().g3(message);
        }
        message.setConversationShortId(messageBody.conversation_short_id.longValue());
        Long l2 = messageBody.index_in_conversation;
        if (l2 != null) {
            message.setIndex(l2.longValue());
            message.getLocalExt().remove("s:message_index_is_local");
        }
        Long l3 = messageBody.index_in_conversation_v2;
        if (l3 != null) {
            message.setIndexInConversationV2(l3.longValue());
        }
        message.setOrderIndex(0L);
        Integer num = messageBody.status;
        if (num != null) {
            iIntValue = num.intValue();
        }
        message.setSvrStatus(iIntValue);
        message.updatePropertyFromServer(messageBody);
        Long l4 = messageBody.version;
        if (l4 != null && l4.longValue() >= message.getVersion()) {
            message.setVersion(messageBody.version.longValue());
            if (messageBody.ext != null) {
                map = new HashMap(messageBody.ext);
            }
            message.setExt(map);
        }
        message.setReadStatus(1);
        if (message.getSvrStatus() == 0) {
            message.setSvrStatus(getAspectWrapper().LLLLLLL(message, messageBody, "ConvertUtils.convertStrangerMessage"));
        }
        if (messageBody.reference_info != null && message.getReferenceInfo() == null) {
            message.setRefMsg(messageBody.reference_info);
        }
        getIMClient().getBridge().attachMessageContent(message, true);
        return message;
    }

    public final void A3(Member member, Participant participant) {
        Long l = participant.left_block_time;
        if (l != null && l.longValue() > 0) {
            member.setSilentUtilTime(System.currentTimeMillis() + getIMClient().getBridge().getDeltaTimeFromServer() + (participant.left_block_time.longValue() * 1000));
        } else {
            member.setSilentUtilTime(-1L);
        }
    }

    public final void z3(Conversation conversation, List<Member> list) {
        if (list != null && list.size() > 0) {
            ArrayList arrayList = new ArrayList();
            Iterator<Member> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(Long.valueOf(it.next().getUid()));
            }
            conversation.setMemberIds(arrayList);
            return;
        }
        conversation.setMemberIds(getIMConversationMemberDaoDelegate().getMemberIdList(conversation.getConversationId()));
    }

    public final ConversationSubInfo g3(ConversationSubInfo conversationSubInfo, SubConversation subConversation) {
        if (conversationSubInfo == null) {
            conversationSubInfo = new ConversationSubInfo();
        }
        Long l = subConversation.version;
        if (l != null && l.longValue() >= conversationSubInfo.getVersion()) {
            conversationSubInfo.setParentConversationId(subConversation.parent_con_id);
            conversationSubInfo.setShortId(subConversation.sub_con_short_id.longValue());
            conversationSubInfo.setConversationId(subConversation.sub_con_id);
            conversationSubInfo.setConversationType(subConversation.conversation_type.intValue());
            conversationSubInfo.setParentConversationShortId(subConversation.parent_con_short_id.longValue());
            conversationSubInfo.setStatus(subConversation.status.intValue());
            conversationSubInfo.setBizStatus(subConversation.biz_status);
            conversationSubInfo.setCreateTime(subConversation.create_time.longValue());
            conversationSubInfo.setModifyTime(subConversation.modify_time.longValue());
            conversationSubInfo.LJIIIZ = subConversation.extra;
            conversationSubInfo.setInbox(subConversation.inbox_type.intValue());
            conversationSubInfo.setVersion(subConversation.version.longValue());
            conversationSubInfo.setMemberList(getIMConversationMemberDaoDelegate().getMemberList(subConversation.sub_con_id));
        }
        return conversationSubInfo;
    }

    public final Member l3(String str, Participant participant) {
        if (participant != null && participant.user_id != null) {
            Member member = new Member();
            member.setConversationId(str);
            member.setUid(participant.user_id.longValue());
            member.setSecUid(participant.sec_uid);
            Integer num = participant.role;
            if (num != null) {
                member.setRole(num.intValue());
            }
            member.setAlias(participant.alias);
            Long l = participant.sort_order;
            if (l != null) {
                member.setSortOrder(l.longValue());
            }
            BlockStatus blockStatus = participant.blocked;
            if (blockStatus != null) {
                member.setSilent(blockStatus.getValue());
            }
            A3(member, participant);
            MergePigeonHelper.LIZ(this, new RunnableC20408714mg(member, participant));
            return member;
        }
        return null;
    }

    public final ConversationSettingInfo i3(ConversationSettingInfo conversationSettingInfo, final com.bytedance.im.core.proto.ConversationSettingInfo conversationSettingInfo2) {
        int iIntValue;
        int iIntValue2;
        List<ExtVersion> list;
        int iIntValue3;
        Long l;
        final ConversationSettingInfo conversationSettingInfo3 = conversationSettingInfo;
        if (conversationSettingInfo3 == null) {
            conversationSettingInfo3 = new ConversationSettingInfo();
            conversationSettingInfo3.setConversationId(conversationSettingInfo2.conversation_id);
        }
        int iIntValue4 = 0;
        if (!isPigeon() ? conversationSettingInfo2.setting_version != null : !((l = conversationSettingInfo2.setting_version) == null || l.longValue() < conversationSettingInfo3.getVersion())) {
            if (IMSdkUnreadCountLogSwitch.LIZ(this.imSdkContext)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("origin is mute: ");
                sb.append(conversationSettingInfo3.isMute());
                sb.append(" set is mute: ");
                Integer num = conversationSettingInfo2.mute;
                if (num != null) {
                    iIntValue3 = num.intValue();
                } else {
                    iIntValue3 = 0;
                }
                sb.append(iIntValue3);
                logi(StringBuilderCache.release(sb));
            }
            Integer num2 = conversationSettingInfo2.mute;
            if (num2 != null) {
                iIntValue = num2.intValue();
            } else {
                iIntValue = 0;
            }
            conversationSettingInfo3.setMute(iIntValue);
            Integer num3 = conversationSettingInfo2.stick_on_top;
            if (num3 != null) {
                iIntValue2 = num3.intValue();
            } else {
                iIntValue2 = 0;
            }
            conversationSettingInfo3.setStickTop(iIntValue2);
            MergePigeonHelper.LIZ(this, new Runnable() { // from class: X.14lA
                @Override // java.lang.Runnable
                public final void run() {
                    com.bytedance.im.core.proto.ConversationSettingInfo conversationSettingInfo4 = conversationSettingInfo2;
                    ConversationSettingInfo conversationSettingInfo5 = conversationSettingInfo3;
                    Long l2 = conversationSettingInfo4.set_top_time;
                    if (l2 != null) {
                        conversationSettingInfo5.addExt("set_top_time", l2.toString());
                    }
                }
            });
            Integer num4 = conversationSettingInfo2.favorite;
            if (num4 != null) {
                iIntValue4 = num4.intValue();
            }
            conversationSettingInfo3.setFavor(iIntValue4);
            conversationSettingInfo3.setVersion(conversationSettingInfo2.setting_version.longValue());
            if (ImSdkConversationExtOpAB.LIZ(this.imSdkContext) && (list = conversationSettingInfo2.ext_version) != null && list.size() > 0) {
                HashMap map = new HashMap(conversationSettingInfo3.getExt());
                Map<String, String> map2 = conversationSettingInfo2.ext;
                List<ExtVersion> list2 = conversationSettingInfo2.ext_version;
                HashMap map3 = new HashMap();
                for (ExtVersion extVersion : list2) {
                    map3.put(extVersion.key, extVersion.version);
                }
                boolean zBooleanValue = conversationSettingInfo2.ext_full.booleanValue();
                for (Map.Entry<String, String> entry : map2.entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    Long l2 = (Long) map3.get(key);
                    if (l2 == null) {
                        l2 = 0L;
                    }
                    if (l2.longValue() >= conversationSettingInfo3.getExtVersionByKey(key).longValue()) {
                        map.put(key, value);
                        conversationSettingInfo3.setExtVersionByKey(key, l2);
                    } else if (l2.longValue() == 0) {
                        logi("default version, just modify value");
                        map.put(key, value);
                        ((ConvExtCheckReportUtils) getInstance(ConvExtCheckReportUtils.class)).g3(1, conversationSettingInfo3.getConversationId(), "setting");
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("key ");
                        sb2.append(key);
                        sb2.append(" version not big than local, server: ");
                        sb2.append(l2);
                        sb2.append(" local: ");
                        sb2.append(conversationSettingInfo3.getExtVersionByKey(key));
                        logi(StringBuilderCache.release(sb2));
                        ((ConvExtCheckReportUtils) getInstance(ConvExtCheckReportUtils.class)).g3(1, conversationSettingInfo3.getConversationId(), "setting");
                    }
                }
                if (zBooleanValue) {
                    final ArrayList arrayList = new ArrayList();
                    for (Object obj : map.keySet()) {
                        if (!map2.containsKey(obj)) {
                            arrayList.add(obj);
                        }
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        String str = (String) it.next();
                        map.remove(str);
                        conversationSettingInfo3.removeExtVersionByKey(str);
                    }
                    writeKvDB("handleSettingExtData", DbExePriority.NORMAL, new ITaskRunnable() { // from class: X.14hX
                        @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                        public final Object LJLJLLL() {
                            ConvertUtils convertUtils = this.a;
                            ConversationSettingInfo conversationSettingInfo4 = conversationSettingInfo3;
                            return Boolean.valueOf(convertUtils.getConversationSettingExtDaoDelegate().LJJIJIIJIL(conversationSettingInfo4.getConversationId(), arrayList));
                        }
                    });
                } else {
                    logw("server response data is incomplete");
                    ((ConvExtCheckReportUtils) getInstance(ConvExtCheckReportUtils.class)).g3(4, conversationSettingInfo3.getConversationId(), "setting");
                }
                conversationSettingInfo3.setExt(map);
            } else {
                if (ImSdkConversationExtOpAB.LIZ(this.imSdkContext)) {
                    ((ConvExtCheckReportUtils) getInstance(ConvExtCheckReportUtils.class)).g3(2, conversationSettingInfo3.getConversationId(), "setting");
                }
                conversationSettingInfo3.setExt(conversationSettingInfo2.ext);
                return conversationSettingInfo3;
            }
        }
        return conversationSettingInfo3;
    }

    public final Message m3(Message message, MessageBody messageBody, String str) {
        return n3(str, message, messageBody, false, MessageType.MESSAGE_TYPE_NOT_USED.getValue(), true);
    }

    public final Message y3(Message message, MessageBody messageBody, String str) {
        return n3(str, message, messageBody, false, MessageType.MESSAGE_TYPE_NOT_USED.getValue(), false);
    }

    public static List u3(String str, List list, Map map) {
        Member member;
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ParticipantDiffInfo participantDiffInfo = (ParticipantDiffInfo) it.next();
                if (participantDiffInfo.LJI() != null) {
                    Member member2 = new Member();
                    member2.setUid(participantDiffInfo.LJI().longValue());
                    member2.setSecUid(participantDiffInfo.LJ());
                    member2.setConversationId(str);
                    member2.setAlias(participantDiffInfo.LIZ());
                    if (participantDiffInfo.LIZLLL() != null) {
                        member2.setRole(participantDiffInfo.LIZLLL().intValue());
                    }
                    if (participantDiffInfo.LJFF() != null) {
                        member2.setSortOrder(participantDiffInfo.LJFF().longValue());
                    }
                    if (participantDiffInfo.LIZJ() != null) {
                        member2.setSilent(participantDiffInfo.LIZJ().intValue());
                    }
                    if (participantDiffInfo.LIZIZ() != null) {
                        member2.setSilentUtilTime(participantDiffInfo.LIZIZ().longValue() * 1000);
                    }
                    if (map != null && (member = (Member) map.get(Long.valueOf(member2.getUid()))) != null) {
                        member2.setMentionTime(member.getMentionTime());
                    }
                    arrayList.add(member2);
                }
            }
            return arrayList;
        }
        return Collections.emptyList();
    }

    public final List p3(String str, List list, Map map) {
        Member member;
        if (list != null && list.size() != 0) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Participant participant = (Participant) it.next();
                if (participant.user_id != null) {
                    Member member2 = new Member();
                    member2.setConversationId(str);
                    member2.setAlias(participant.alias);
                    Integer num = participant.role;
                    if (num != null) {
                        member2.setRole(num.intValue());
                    }
                    Long l = participant.sort_order;
                    if (l != null) {
                        member2.setSortOrder(l.longValue());
                    }
                    BlockStatus blockStatus = participant.blocked;
                    if (blockStatus != null) {
                        member2.setSilent(blockStatus.getValue());
                    }
                    A3(member2, participant);
                    MergePigeonHelper.LIZ(this, new RunnableC20408714mg(member2, participant));
                    member2.setUid(participant.user_id.longValue());
                    member2.setSecUid(participant.sec_uid);
                    if (map != null && (member = (Member) map.get(participant.user_id)) != null) {
                        member2.setMentionTime(member.getMentionTime());
                    }
                    arrayList.add(member2);
                }
            }
            return arrayList;
        }
        return Collections.emptyList();
    }

    public final ConversationCoreInfo h3(String str, ConversationCoreInfo conversationCoreInfo, com.bytedance.im.core.proto.ConversationCoreInfo conversationCoreInfo2) {
        long jLongValue;
        int iIntValue;
        long jLongValue2;
        long jLongValue3;
        List<ExtVersion> list;
        Long l;
        final ConversationCoreInfo conversationCoreInfo3 = conversationCoreInfo;
        if (conversationCoreInfo3 == null) {
            conversationCoreInfo3 = new ConversationCoreInfo();
            String str2 = conversationCoreInfo2.conversation_id;
            if (str2 == null) {
                str2 = str;
            }
            conversationCoreInfo3.setConversationId(str2);
        }
        int i = 0;
        if (!isPigeon() ? conversationCoreInfo2.info_version != null : !((l = conversationCoreInfo2.info_version) == null || l.longValue() < conversationCoreInfo3.getVersion())) {
            conversationCoreInfo3.setName(conversationCoreInfo2.name);
            conversationCoreInfo3.setIcon(conversationCoreInfo2.icon);
            conversationCoreInfo3.setDesc(conversationCoreInfo2.desc);
            conversationCoreInfo3.setNotice(conversationCoreInfo2.notice);
            conversationCoreInfo3.setVersion(conversationCoreInfo2.info_version.longValue());
            Long l2 = conversationCoreInfo2.owner;
            long jLongValue4 = -1;
            if (l2 != null) {
                jLongValue = l2.longValue();
            } else {
                jLongValue = -1;
            }
            conversationCoreInfo3.setOwner(jLongValue);
            conversationCoreInfo3.setSecOwner(conversationCoreInfo2.sec_owner);
            BlockStatus blockStatus = conversationCoreInfo2.block_status;
            if (blockStatus == null) {
                blockStatus = BlockStatus.UNBLOCK;
            }
            conversationCoreInfo3.setSilent(blockStatus.getValue());
            Boolean bool = conversationCoreInfo2.block_normal_only;
            if (bool != null && bool.booleanValue()) {
                i = 1;
            }
            conversationCoreInfo3.setSilentNormalOnly(i);
            Integer num = conversationCoreInfo2.mode;
            if (num == null) {
                iIntValue = -1;
            } else {
                iIntValue = num.intValue();
            }
            conversationCoreInfo3.setMode(iIntValue);
            Long l3 = conversationCoreInfo2.creator_uid;
            if (l3 != null) {
                jLongValue4 = l3.longValue();
            }
            conversationCoreInfo3.setCreatorUid(jLongValue4);
            Long l4 = conversationCoreInfo2.create_time;
            if (l4 != null) {
                jLongValue2 = l4.longValue();
            } else {
                jLongValue2 = 0;
            }
            conversationCoreInfo3.setCreateTime(jLongValue2);
            BlockSource blockSource = conversationCoreInfo2.block_source;
            if (blockSource == null) {
                blockSource = BlockSource.BlockType_None;
            }
            conversationCoreInfo3.setSilentSource(blockSource.getValue());
            Long l5 = conversationCoreInfo2.left_block_time;
            if (l5 != null) {
                jLongValue3 = l5.longValue();
            } else {
                jLongValue3 = 0;
            }
            conversationCoreInfo3.setSilentUtilTime(jLongValue3);
            if (ImSdkConversationExtOpAB.LIZ(this.imSdkContext) && (list = conversationCoreInfo2.ext_version) != null && list.size() > 0) {
                HashMap map = new HashMap(conversationCoreInfo3.getExt());
                Map<String, String> map2 = conversationCoreInfo2.ext;
                List<ExtVersion> list2 = conversationCoreInfo2.ext_version;
                HashMap map3 = new HashMap();
                for (ExtVersion extVersion : list2) {
                    map3.put(extVersion.key, extVersion.version);
                }
                boolean zBooleanValue = conversationCoreInfo2.ext_full.booleanValue();
                for (Map.Entry<String, String> entry : map2.entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    Long l6 = (Long) map3.get(key);
                    if (l6 == null) {
                        l6 = 0L;
                    }
                    if (l6.longValue() >= conversationCoreInfo3.getExtVersionByKey(key).longValue()) {
                        map.put(key, value);
                        conversationCoreInfo3.setExtVersionByKey(key, l6);
                    } else if (l6.longValue() == 0) {
                        logi("default version, just modify value");
                        map.put(key, value);
                        ((ConvExtCheckReportUtils) getInstance(ConvExtCheckReportUtils.class)).g3(1, conversationCoreInfo3.getConversationId(), "core");
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("key ");
                        sb.append(key);
                        sb.append(" version not big than local, server: ");
                        sb.append(l6);
                        sb.append(" local: ");
                        sb.append(conversationCoreInfo3.getExtVersionByKey(key));
                        logi(StringBuilderCache.release(sb));
                        ((ConvExtCheckReportUtils) getInstance(ConvExtCheckReportUtils.class)).g3(1, conversationCoreInfo3.getConversationId(), "core");
                    }
                }
                if (zBooleanValue) {
                    final ArrayList arrayList = new ArrayList();
                    for (Object obj : map.keySet()) {
                        if (!map2.containsKey(obj)) {
                            arrayList.add(obj);
                        }
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        String str3 = (String) it.next();
                        map.remove(str3);
                        conversationCoreInfo3.removeExtVersionByKey(str3);
                    }
                    writeKvDB("handleCoreExtData", DbExePriority.NORMAL, new ITaskRunnable() { // from class: X.14hW
                        @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                        public final Object LJLJLLL() {
                            ConvertUtils convertUtils = this.a;
                            ConversationCoreInfo conversationCoreInfo4 = conversationCoreInfo3;
                            return Boolean.valueOf(convertUtils.getConversationCoreExtDaoDelegate().LJJIJIIJIL(conversationCoreInfo4.getConversationId(), arrayList));
                        }
                    });
                } else {
                    logw("server response data is incomplete");
                    ((ConvExtCheckReportUtils) getInstance(ConvExtCheckReportUtils.class)).g3(4, conversationCoreInfo3.getConversationId(), "core");
                }
                conversationCoreInfo3.setExt(map);
            } else {
                if (ImSdkConversationExtOpAB.LIZ(this.imSdkContext)) {
                    ((ConvExtCheckReportUtils) getInstance(ConvExtCheckReportUtils.class)).g3(2, conversationCoreInfo3.getConversationId(), "core");
                }
                conversationCoreInfo3.setExt(conversationCoreInfo2.ext);
                return conversationCoreInfo3;
            }
        }
        return conversationCoreInfo3;
    }

    public final ConvertConvResult j3(String str, int i, Conversation conversation, ConversationInfoV2 conversationInfoV2, long j) {
        return k3(str, i, conversation, conversationInfoV2, j, null, null, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Conversation q3(int i, ConversationInfoV2 conversationInfoV2, Message message, List list, boolean z) {
        long createdAt;
        Integer num;
        com.bytedance.im.core.proto.ConversationCoreInfo conversationCoreInfo = conversationInfoV2.conversation_core_info;
        com.bytedance.im.core.proto.ConversationSettingInfo conversationSettingInfo = conversationInfoV2.conversation_setting_info;
        SubConversation subConversation = conversationInfoV2.current_sub_conv;
        Conversation conversation = new Conversation(getModuleDepend());
        conversation.setConversationId(conversationInfoV2.conversation_id);
        Integer num2 = conversationInfoV2.conversation_type;
        if (num2 != null) {
            conversation.setConversationType(num2.intValue());
        }
        if (message != null) {
            conversation.setLastMessage(message);
        } else {
            conversation.setLastMessage(getIMMsgDaoDelegate().getLastShowMsg(conversationInfoV2.conversation_id));
        }
        Long l = conversationInfoV2.conversation_short_id;
        if (l != null) {
            conversation.setConversationShortId(l.longValue());
        }
        long updatedTime = conversation.getUpdatedTime();
        if (conversation.getLastMessage() != null) {
            createdAt = conversation.getLastMessage().getCreatedAt();
        } else {
            createdAt = 0;
        }
        conversation.setUpdatedTime(Math.max(updatedTime, createdAt));
        if (message != null) {
            getMessageUtils().getClass();
            conversation.setLastMessageIndex(MessageUtils.n3(message));
            getMessageUtils().getClass();
            conversation.setMaxIndexV2(MessageUtils.o3(message));
        } else {
            conversation.setLastMessageIndex(getIMMsgDaoDelegate().getLastMsgIndex(conversationInfoV2.conversation_id));
            conversation.setMaxIndexV2(getIMMsgDaoDelegate().getMaxIndexV2(conversationInfoV2.conversation_id));
        }
        Long l2 = conversationInfoV2.last_message_indexv2;
        if (l2 != null && l2.longValue() > 0) {
            conversation.setMaxIndexV2FromServer(conversationInfoV2.last_message_indexv2.longValue());
        }
        if (conversationSettingInfo != null) {
            Long l3 = conversationSettingInfo.min_index;
            if (l3 != null && l3.longValue() > conversation.getMinIndex()) {
                conversation.setMinIndex(conversationSettingInfo.min_index.longValue());
            }
            Long l4 = conversationSettingInfo.read_index;
            if (l4 != null && l4.longValue() > conversation.getReadIndex()) {
                conversation.setReadIndex(conversationSettingInfo.read_index.longValue());
            }
            Long l5 = conversationSettingInfo.min_index_v2;
            if (l5 != null) {
                conversation.setMinIndexV2(l5.longValue());
            }
            Long l6 = conversationSettingInfo.read_index_v2;
            if (l6 != null) {
                conversation.setReadIndexV2(l6.longValue());
            }
        }
        if (getIMClient().getOptions().loadFullMemberInfoIntoConversation) {
            ArrayList arrayList = new ArrayList();
            if ((list == null || list.isEmpty()) && (list = getIMConversationMemberDaoDelegate().getMemberList(conversationInfoV2.conversation_id)) == null) {
                list = new ArrayList();
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(Long.valueOf(((Member) it.next()).getUid()));
            }
            conversation.setMembers(list);
            conversation.setMemberIds(arrayList);
        } else if (list != null && list.size() > 0) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList2.add(Long.valueOf(((Member) it2.next()).getUid()));
            }
            conversation.setMemberIds(arrayList2);
        } else {
            conversation.setMemberIds(getIMConversationMemberDaoDelegate().getMemberIdList(conversationInfoV2.conversation_id));
        }
        Integer num3 = conversationInfoV2.participants_count;
        if (num3 != null) {
            conversation.setMemberCount(num3.intValue());
        }
        if (conversationInfoV2.badge_count != null && conversation.getBadgeCount() <= 0) {
            conversation.setBadgeCount(conversationInfoV2.badge_count.intValue());
        }
        if (conversationSettingInfo != null && (num = conversationSettingInfo.read_badge_count) != null) {
            conversation.setReadBadgeCount(num.intValue());
            conversation.getLocalExt().put("s:read_badge_count_update", ProfileManager.VERSION);
        }
        ConvUnreadUnion convUnreadUnion = conversationInfoV2.conv_unread_union;
        if (convUnreadUnion != null) {
            ConversationUnreadCountInfo.Factory factory = ConversationUnreadCountInfo.LIZIZ;
            String str = conversationInfoV2.conversation_id;
            factory.getClass();
            conversation.setConvUnreadCountInfo(ConversationUnreadCountInfo.Factory.LIZ(str, convUnreadUnion));
        }
        if (z && conversationSettingInfo != null && (conversationSettingInfo.read_index != null || conversationSettingInfo.read_index_v2 != null || conversationSettingInfo.read_badge_count != null)) {
            conversation.setUnreadCount(computeUnreadCount(conversation));
        }
        conversation.setInboxType(i);
        if (conversationCoreInfo != null) {
            conversation.setCoreInfo(h3(conversationInfoV2.conversation_id, conversation.getCoreInfo(), conversationCoreInfo));
        }
        if (conversationSettingInfo != null) {
            conversation.setSettingInfo(i3(conversation.getSettingInfo(), conversationSettingInfo));
        }
        if (subConversation != null) {
            conversation.setSubInfo(g3(conversation.getSubInfo(), subConversation));
        }
        if (!TextUtils.isEmpty(conversationInfoV2.ticket)) {
            conversation.setTicket(conversationInfoV2.ticket);
        }
        Boolean bool = conversationInfoV2.is_participant;
        if (bool != null) {
            conversation.setIsMember(bool.booleanValue());
        }
        conversation.setMember(l3(conversationInfoV2.conversation_id, conversationInfoV2.user_info));
        Map<String, String> localExt = conversation.getLocalExt();
        if (localExt != null && localExt.containsKey("s:conv_wait_info")) {
            localExt.remove("s:conv_wait_info");
            conversation.setLocalExt(localExt);
        }
        return conversation;
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.im.core.model.Message n3(java.lang.String r13, final com.bytedance.im.core.model.Message r14, final com.bytedance.im.core.proto.MessageBody r15, boolean r16, int r17, boolean r18) {
        /*
            Method dump skipped, instructions count: 775
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.utils.ConvertUtils.n3(java.lang.String, com.bytedance.im.core.model.Message, com.bytedance.im.core.proto.MessageBody, boolean, int, boolean):com.bytedance.im.core.model.Message");
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0395  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0399  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x03fd  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x048c  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0526  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x054f  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x05d9  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0606  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x071a  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0722  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0728  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x072d  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0730  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01f7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.im.core.model.ConvertConvResult k3(java.lang.String r24, int r25, com.bytedance.im.core.model.Conversation r26, final com.bytedance.im.core.proto.ConversationInfoV2 r27, long r28, com.bytedance.im.core.model.Message r30, java.util.List<com.bytedance.im.core.model.Member> r31, boolean r32) {
        /*
            Method dump skipped, instructions count: 1844
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.utils.ConvertUtils.k3(java.lang.String, int, com.bytedance.im.core.model.Conversation, com.bytedance.im.core.proto.ConversationInfoV2, long, com.bytedance.im.core.model.Message, java.util.List, boolean):com.bytedance.im.core.model.ConvertConvResult");
    }
}
