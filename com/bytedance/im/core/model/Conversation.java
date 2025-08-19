package com.bytedance.im.core.model;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.db.model.ConversationSubInfo;
import com.bytedance.im.core.internal.utils.GsonUtil;
import com.bytedance.im.core.model.ConversationUnreadCountInfo;
import com.bytedance.im.core.module.IModuleDepend;
import com.bytedance.im.core.proto.ThreadBubbleMessageDirection;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes37.dex */
public class Conversation implements Serializable, Comparable<Conversation>, Cloneable {
    public Message b2cInfoMessage;
    public int badgeCount;
    public List<ChatBot> chatBots;
    public ConversationUnreadCountInfo convUnreadCountInfo;
    public String conversationId;
    public long conversationShortId;
    public int conversationType;
    public ConversationCoreInfo coreInfo;
    public long deleteTime;
    public int deleted;
    public String draftContent;
    public long draftTime;
    public int inboxType;
    public boolean isFolded;
    public boolean isInStrangerBox;
    public boolean isMember;
    public boolean isStranger;
    public int labelVersion;
    public Message lastHintMessage;
    public String lastHintMessageUuid;
    public Message lastMessage;
    public long lastMessageIndex;
    public long lastMessageOrderIndex;
    public String lastShowMessageUuid;
    public ConcurrentHashMap<String, String> localExt;
    public String localExtStr;
    public Map<String, String> localKV;
    public long maxIndexV2;
    public long maxIndexV2FromServer;
    public Member member;
    public int memberCount;
    public List<Long> memberIds;
    public long[] memberIds2;
    public List<Member> members;
    public long minIndex;
    public long minIndexV2;
    public long orderTimestamp;
    public int readBadgeCount;
    public long readIndex;
    public long readIndexV2;
    public long recentLruTs;
    public int role;
    public long rootConversationShortId;
    public String rootMessageClientId;
    public long rootMessageId;
    public ConversationSettingInfo settingInfo;
    public List<Long> shootTogetherMsgIds;
    public List<Member> singleChatMembers;
    public long sortOrder;
    public volatile int status;
    public long strangerVersion;
    public ConversationSubInfo subInfo;
    public int threadImportantBadgeCount;
    public int threadImportantReadBadgeCount;
    public int threadImportantUnreadBadgeCount;
    public int threadMessageCount;
    public int threadSubscribeStatus;
    public String ticket;
    public List<TopMessageModel> topMessageModels;
    public int totalThreadImportantBadgeCount;
    public int totalThreadImportantReadBadgeCount;
    public int totalThreadImportantUnreadBadgeCount;
    public long unreadCount;
    public List<Message> unreadGroupOwnerMessages;
    public List<Message> unreadSelfMentionedMessages;
    public long updatedTime;
    public boolean hasMore = true;
    public boolean fromDB = true;
    public String labelListStr = "";
    public HashSet<String> labelSet = new HashSet<>();
    public long bizUnreadCount = 0;
    public final long instanceCreateTimeMs = System.currentTimeMillis();
    public boolean needFetchGetInfoApi = false;
    public long remainDays = 0;
    public long msgDeletedCount = 0;
    public boolean isRestoring = false;

    public Message getB2cInfoMessage() {
        return this.b2cInfoMessage;
    }

    public int getBadgeCount() {
        return this.badgeCount;
    }

    public long getBizUnreadCount() {
        return this.bizUnreadCount;
    }

    public List<ChatBot> getChatBots() {
        return this.chatBots;
    }

    public ConversationUnreadCountInfo getConvUnreadCountInfo() {
        return this.convUnreadCountInfo;
    }

    public String getConversationId() {
        return this.conversationId;
    }

    public long getConversationShortId() {
        return this.conversationShortId;
    }

    public int getConversationType() {
        return this.conversationType;
    }

    public ConversationCoreInfo getCoreInfo() {
        return this.coreInfo;
    }

    public long getDeleteTime() {
        return this.deleteTime;
    }

    public int getDeleted() {
        return this.deleted;
    }

    public String getDraftContent() {
        return this.draftContent;
    }

    public long getDraftTime() {
        return this.draftTime;
    }

    public int getInboxType() {
        return this.inboxType;
    }

    public long getInstanceCreateTimeMs() {
        return this.instanceCreateTimeMs;
    }

    public HashSet getLabelSet() {
        return this.labelSet;
    }

    public int getLabelVersion() {
        return this.labelVersion;
    }

    public Message getLastHintMessage() {
        return this.lastHintMessage;
    }

    public String getLastHintMessageUuid() {
        return this.lastHintMessageUuid;
    }

    public Message getLastMessage() {
        return this.lastMessage;
    }

    public long getLastMessageIndex() {
        return this.lastMessageIndex;
    }

    public long getLastMessageOrderIndex() {
        return this.lastMessageOrderIndex;
    }

    public String getLastShowMessageUuid() {
        return this.lastShowMessageUuid;
    }

    public long getMaxIndexV2() {
        return this.maxIndexV2;
    }

    public long getMaxIndexV2FromServer() {
        return this.maxIndexV2FromServer;
    }

    public Member getMember() {
        return this.member;
    }

    public int getMemberCount() {
        return this.memberCount;
    }

    public List<Member> getMembers() {
        return this.members;
    }

    public long getMinIndex() {
        return this.minIndex;
    }

    public long getMinIndexV2() {
        return this.minIndexV2;
    }

    public long getOrderTimestamp() {
        return this.orderTimestamp;
    }

    public int getReadBadgeCount() {
        return this.readBadgeCount;
    }

    public long getReadIndex() {
        return this.readIndex;
    }

    public long getReadIndexV2() {
        return this.readIndexV2;
    }

    public long getRecentLruTs() {
        return this.recentLruTs;
    }

    public int getRole() {
        return this.role;
    }

    public long getRootConversationShortId() {
        return this.rootConversationShortId;
    }

    public String getRootMessageClientId() {
        return this.rootMessageClientId;
    }

    public long getRootMessageId() {
        return this.rootMessageId;
    }

    public ConversationSettingInfo getSettingInfo() {
        return this.settingInfo;
    }

    public List<Long> getShootTogetherMsgIds() {
        return this.shootTogetherMsgIds;
    }

    public List<Member> getSingleChatMembers() {
        return this.singleChatMembers;
    }

    public long getSortOrder() {
        return this.sortOrder;
    }

    public int getStatus() {
        return this.status;
    }

    public long getStrangerVersion() {
        return this.strangerVersion;
    }

    public ConversationSubInfo getSubInfo() {
        return this.subInfo;
    }

    public int getThreadImportantBadgeCount() {
        return this.threadImportantBadgeCount;
    }

    public int getThreadImportantReadBadgeCount() {
        return this.threadImportantReadBadgeCount;
    }

    public int getThreadImportantUnreadBadgeCount() {
        return this.threadImportantUnreadBadgeCount;
    }

    public int getThreadMessageCount() {
        return this.threadMessageCount;
    }

    public int getThreadSubscribeStatus() {
        return this.threadSubscribeStatus;
    }

    public String getTicket() {
        return this.ticket;
    }

    public List<TopMessageModel> getTopMessageModels() {
        return this.topMessageModels;
    }

    public int getTotalThreadImportantBadgeCount() {
        return this.totalThreadImportantBadgeCount;
    }

    public int getTotalThreadImportantReadBadgeCount() {
        return this.totalThreadImportantReadBadgeCount;
    }

    public int getTotalThreadImportantUnreadBadgeCount() {
        return this.totalThreadImportantUnreadBadgeCount;
    }

    public long getUnreadCount() {
        return this.unreadCount;
    }

    public long getUnreadDemoteTime() {
        return this.orderTimestamp;
    }

    public List<Message> getUnreadGroupOwnerMessages() {
        return this.unreadGroupOwnerMessages;
    }

    public List<Message> getUnreadSelfMentionedMessages() {
        return this.unreadSelfMentionedMessages;
    }

    public long getUpdatedTime() {
        return this.updatedTime;
    }

    public boolean hasMore() {
        return this.hasMore;
    }

    public boolean isFolded() {
        return this.isFolded;
    }

    public boolean isFromDB() {
        return this.fromDB;
    }

    public boolean isInStrangerBox() {
        return this.isInStrangerBox;
    }

    public boolean isMember() {
        return this.isMember;
    }

    public boolean isStranger() {
        return this.isStranger;
    }

    public String getLocalExtStr() {
        return GsonUtil.convertMap(this.localExt);
    }

    public boolean isDeleted() {
        if (this.deleted == 1) {
            return true;
        }
        return false;
    }

    public int memoryHashCode() {
        return super.hashCode();
    }

    public synchronized Map<String, String> getExt() {
        Map<String, String> ext;
        ConversationSettingInfo conversationSettingInfo = this.settingInfo;
        if (conversationSettingInfo != null) {
            ext = conversationSettingInfo.getExt();
        } else {
            ext = null;
        }
        return ext;
    }

    public long getLastMessageCreateTime() {
        Message lastMessage = getLastMessage();
        if (lastMessage != null) {
            return lastMessage.getCreatedAt();
        }
        return 0L;
    }

    public String getLocalExtStrOpt() {
        ConcurrentHashMap<String, String> concurrentHashMap = this.localExt;
        if (concurrentHashMap != null) {
            return GsonUtil.convertMap(concurrentHashMap);
        }
        return this.localExtStr;
    }

    public List<Long> getMemberIds() {
        List<Long> list = this.memberIds;
        if (list != null) {
            return list;
        }
        List<Long> memberIds = parseMemberIds(this.conversationId, this.conversationType);
        this.memberIds = memberIds;
        return memberIds;
    }

    public int getMuted() {
        ConversationSettingInfo conversationSettingInfo = this.settingInfo;
        if (conversationSettingInfo != null) {
            return conversationSettingInfo.getMute();
        }
        return 0;
    }

    public int getStickTop() {
        ConversationSettingInfo conversationSettingInfo = this.settingInfo;
        if (conversationSettingInfo != null) {
            return conversationSettingInfo.getStickTop();
        }
        return 0;
    }

    public int hashCode() {
        String str = this.conversationId;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public boolean isConsultChat() {
        if (this.conversationType == IMEnum.ConversationType.CONSULT_CHAT) {
            return true;
        }
        return false;
    }

    public boolean isDisplayed() {
        if (IMEnum.ConversationStatus.Display.get(this.status) == 0) {
            return true;
        }
        return false;
    }

    public boolean isDissolved() {
        if (IMEnum.ConversationStatus.Dissolve.get(this.status) == 1) {
            return true;
        }
        return false;
    }

    public boolean isFavorite() {
        ConversationSettingInfo conversationSettingInfo = this.settingInfo;
        if (conversationSettingInfo != null && conversationSettingInfo.isFavor()) {
            return true;
        }
        return false;
    }

    public boolean isGroupChat() {
        if (this.conversationType == IMEnum.ConversationType.GROUP_CHAT) {
            return true;
        }
        return false;
    }

    public boolean isLastHintMessageUpdated() {
        if (getLastHintMessageUuid() != null) {
            return true;
        }
        return false;
    }

    public boolean isLiveChat() {
        if (this.conversationType == IMEnum.ConversationType.LIVE_CHAT) {
            return true;
        }
        return false;
    }

    public boolean isLocal() {
        if (this.conversationShortId <= 0) {
            return true;
        }
        return false;
    }

    public boolean isMute() {
        ConversationSettingInfo conversationSettingInfo = this.settingInfo;
        if (conversationSettingInfo != null && conversationSettingInfo.isMute()) {
            return true;
        }
        return false;
    }

    public boolean isSingleChat() {
        if (this.conversationType == IMEnum.ConversationType.SINGLE_CHAT) {
            return true;
        }
        return false;
    }

    public boolean isStickTop() {
        ConversationSettingInfo conversationSettingInfo = this.settingInfo;
        if (conversationSettingInfo != null && conversationSettingInfo.isStickTop()) {
            return true;
        }
        return false;
    }

    public boolean isTemp() {
        if (this.conversationShortId <= 0) {
            return true;
        }
        return false;
    }

    public boolean isThreadChat() {
        if (this.conversationType == IMEnum.ConversationType.THREAD_CHAT) {
            return true;
        }
        return false;
    }

    public boolean isWaitingInfo() {
        ConcurrentHashMap<String, String> concurrentHashMap = this.localExt;
        if (concurrentHashMap != null && concurrentHashMap.containsKey("s:conv_wait_info")) {
            return true;
        }
        return false;
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public Conversation m588clone() {
        try {
            return (Conversation) super.clone();
        } catch (CloneNotSupportedException e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.mo.con59", "clo1", "java/lang/CloneNotSupportedException", ProfileManager.VERSION);
            return null;
        }
    }

    public long getLastUpdateConversationInfoTime() {
        String str = getLocalExt().get("a:s_last_update_conv_info_time");
        if (str == null) {
            str = "0";
        }
        return Long.parseLong(str);
    }

    public String getLegalFrom() {
        String str = getLocalKV().get("conversation_legal_from");
        if (str == null) {
            return "";
        }
        return str;
    }

    public long getLegalUid() {
        String str = getLocalKV().get("conversation_legal_uid");
        if (str == null) {
            str = "-2";
        }
        return Long.parseLong(str);
    }

    public String getMemberStr() {
        Member member = this.member;
        if (member != null) {
            try {
                return GsonUtil.getGson().toJson(member);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.ut.mod6", "con1mem1tj", "java/lang/Exception", ProfileManager.VERSION);
                return "";
            }
        }
        return "";
    }

    public ThreadBubbleMessageDirection getThreadBubbleMsgDirection() {
        String localKV = getLocalKV("thread_bubble_msg_direction");
        if (TextUtils.isEmpty(localKV)) {
            return ThreadBubbleMessageDirection.NEW;
        }
        ThreadBubbleMessageDirection threadBubbleMessageDirectionFromValue = ThreadBubbleMessageDirection.fromValue(Integer.parseInt(localKV));
        if (threadBubbleMessageDirectionFromValue == null) {
            return ThreadBubbleMessageDirection.NEW;
        }
        return threadBubbleMessageDirectionFromValue;
    }

    public int getUnreadImportantMsgCount() {
        String str;
        Map<String, String> map = this.localKV;
        if (map == null || (str = map.get("unread_important_msg_count")) == null) {
            return 0;
        }
        return Integer.parseInt(str);
    }

    public int getUnreadSkipMuteCount() {
        String str;
        Map<String, String> map = this.localKV;
        if (map == null || (str = map.get("unread_skip_mute_msg_count")) == null || TextUtils.isEmpty(str)) {
            return 0;
        }
        return Integer.parseInt(str);
    }

    public boolean isReadBadgeCountUpdated() {
        if (this.readBadgeCount <= 0 && !TextUtils.equals(getLocalExt().get("s:read_badge_count_update"), ProfileManager.VERSION)) {
            return false;
        }
        return true;
    }

    public String getLabelListStr() {
        if (!this.labelSet.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            Iterator<String> it = this.labelSet.iterator();
            while (it.hasNext()) {
                String next = it.next();
                sb.append(" ");
                sb.append(next);
            }
            sb.append(" ");
            return sb.toString();
        }
        return "";
    }

    public Map<String, String> getLocalExt() {
        String str = this.localExtStr;
        if (str != null) {
            Map<String, String> mapConvertMap = GsonUtil.convertMap(str);
            if (mapConvertMap != null) {
                this.localExt = new ConcurrentHashMap<>(mapConvertMap);
            } else {
                this.localExt = null;
            }
            setLocalExtStrOpt(null);
        }
        if (this.localExt == null) {
            this.localExt = new ConcurrentHashMap<>();
        }
        return this.localExt;
    }

    public synchronized Map<String, String> getLocalKV() {
        if (this.localKV == null) {
            this.localKV = new HashMap();
        }
        return this.localKV;
    }

    public String toString() {
        String uuid;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Conversation{conversationId='");
        sb.append(this.conversationId);
        sb.append('\'');
        sb.append(", conversationShortId=");
        sb.append(this.conversationShortId);
        sb.append(", conversationType=");
        sb.append(this.conversationType);
        sb.append(", isMember=");
        sb.append(this.isMember);
        sb.append(", memberCount=");
        sb.append(this.memberCount);
        sb.append(", unreadCount=");
        sb.append(this.unreadCount);
        sb.append(", updatedTime=");
        sb.append(this.updatedTime);
        sb.append(", readIndex=");
        sb.append(this.readIndex);
        sb.append(", lastMessageIndex=");
        sb.append(this.lastMessageIndex);
        sb.append(", ticket='");
        sb.append(this.ticket);
        sb.append('\'');
        sb.append(", inboxType=");
        sb.append(this.inboxType);
        sb.append(", hasMore=");
        sb.append(this.hasMore);
        sb.append(", draftTime=");
        sb.append(this.draftTime);
        sb.append(", draftContent='");
        sb.append(this.draftContent);
        sb.append('\'');
        sb.append(", sortOrder=");
        sb.append(this.sortOrder);
        sb.append(", localExt=");
        sb.append(this.localExt);
        sb.append(", memberIds=");
        Object obj = this.memberIds2;
        if (obj == null) {
            obj = this.memberIds;
        }
        sb.append(obj);
        sb.append(", lastMessage=");
        Message message = this.lastMessage;
        if (message != null) {
            uuid = message.getUuid();
        } else {
            uuid = "null";
        }
        sb.append(uuid);
        sb.append(", member=");
        sb.append(this.member);
        sb.append(", isStranger=");
        sb.append(this.isStranger);
        sb.append(", subConversationInfo");
        sb.append(this.subInfo);
        sb.append(", rootMessageId ");
        sb.append(this.rootMessageId);
        sb.append(", rootConversationShortId ");
        sb.append(this.rootConversationShortId);
        sb.append(", rootMessageClientId ");
        sb.append(this.rootMessageClientId);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setB2cInfoMessage(Message message) {
        this.b2cInfoMessage = message;
    }

    public void setBizUnreadCount(long j) {
        this.bizUnreadCount = j;
    }

    public void setChatBots(List<ChatBot> list) {
        this.chatBots = list;
    }

    public void setConversationId(String str) {
        this.conversationId = str;
    }

    public void setConversationShortId(long j) {
        this.conversationShortId = j;
    }

    public void setConversationType(int i) {
        this.conversationType = i;
    }

    public void setCoreInfo(ConversationCoreInfo conversationCoreInfo) {
        this.coreInfo = conversationCoreInfo;
    }

    public void setDeleteTime(long j) {
        this.deleteTime = j;
    }

    public void setDeleted(int i) {
        this.deleted = i;
    }

    public void setDraftContent(String str) {
        this.draftContent = str;
    }

    public void setDraftTime(long j) {
        this.draftTime = j;
    }

    public void setFolded(boolean z) {
        this.isFolded = z;
    }

    public void setFromDB(boolean z) {
        this.fromDB = z;
    }

    public void setHasMore(boolean z) {
        this.hasMore = z;
    }

    public void setInStrangerBox(boolean z) {
        this.isInStrangerBox = z;
    }

    public void setInboxType(int i) {
        this.inboxType = i;
    }

    public void setIsMember(boolean z) {
        this.isMember = z;
    }

    public void setLabelVersion(int i) {
        this.labelVersion = i;
    }

    public void setLastHintMessageUuid(String str) {
        this.lastHintMessageUuid = str;
    }

    public void setLastMessageIndex(long j) {
        this.lastMessageIndex = j;
    }

    public void setLastShowMessageUuid(String str) {
        this.lastShowMessageUuid = str;
    }

    public void setMember(Member member) {
        this.member = member;
    }

    public void setMemberCount(int i) {
        this.memberCount = i;
    }

    public void setMemberIds(List<Long> list) {
        this.memberIds = list;
    }

    public void setMembers(List<Member> list) {
        this.members = list;
    }

    public void setReadIndex(long j) {
        this.readIndex = j;
    }

    public void setRecentLruTs(long j) {
        this.recentLruTs = j;
    }

    public void setRole(int i) {
        this.role = i;
    }

    public void setRootConversationShortId(long j) {
        this.rootConversationShortId = j;
    }

    public void setRootMessageClientId(String str) {
        this.rootMessageClientId = str;
    }

    public void setRootMessageId(long j) {
        this.rootMessageId = j;
    }

    public void setSettingInfo(ConversationSettingInfo conversationSettingInfo) {
        this.settingInfo = conversationSettingInfo;
    }

    public void setShootTogetherMsgIds(List<Long> list) {
        this.shootTogetherMsgIds = list;
    }

    public void setSingleChatMembers(List<Member> list) {
        this.singleChatMembers = list;
    }

    public void setSortOrder(long j) {
        this.sortOrder = j;
    }

    public void setStranger(boolean z) {
        this.isStranger = z;
    }

    public void setSubInfo(ConversationSubInfo conversationSubInfo) {
        this.subInfo = conversationSubInfo;
    }

    public void setThreadImportantUnreadBadgeCount(int i) {
        this.threadImportantUnreadBadgeCount = i;
    }

    public void setThreadMessageCount(int i) {
        this.threadMessageCount = i;
    }

    public void setThreadSubscribeStatus(int i) {
        this.threadSubscribeStatus = i;
    }

    public void setTicket(String str) {
        this.ticket = str;
    }

    public void setTopMessageModels(List<TopMessageModel> list) {
        this.topMessageModels = list;
    }

    public void setTotalThreadImportantUnreadBadgeCount(int i) {
        this.totalThreadImportantUnreadBadgeCount = i;
    }

    public void setUnreadCount(long j) {
        this.unreadCount = j;
    }

    public void setUnreadGroupOwnerMessages(List<Message> list) {
        this.unreadGroupOwnerMessages = list;
    }

    public void setUnreadSelfMentionedMessages(List<Message> list) {
        this.unreadSelfMentionedMessages = list;
    }

    public void setUpdatedTime(long j) {
        this.updatedTime = j;
    }

    public void setBadgeCount(int i) {
        if (i > this.badgeCount) {
            this.badgeCount = i;
        }
    }

    public synchronized void setLocalExtStrOpt(String str) {
        this.localExtStr = str;
    }

    public synchronized void setLocalKV(Map<String, String> map) {
        this.localKV = map;
    }

    public void setReadBadgeCount(int i) {
        if (i > this.readBadgeCount) {
            this.readBadgeCount = i;
        }
    }

    public synchronized void setStatus(int i) {
        this.status = i;
    }

    public void setThreadImportantBadgeCount(int i) {
        if (i > this.threadImportantBadgeCount) {
            this.threadImportantBadgeCount = i;
        }
    }

    public void setThreadImportantReadBadgeCount(int i) {
        if (i > this.threadImportantReadBadgeCount) {
            this.threadImportantReadBadgeCount = i;
        }
    }

    public void setTotalThreadImportantBadgeCount(int i) {
        if (i > this.totalThreadImportantBadgeCount) {
            this.totalThreadImportantBadgeCount = i;
        }
    }

    public void setTotalThreadImportantReadBadgeCount(int i) {
        if (i > this.totalThreadImportantReadBadgeCount) {
            this.totalThreadImportantReadBadgeCount = i;
        }
    }

    public synchronized void removeLocalKV(String str) {
        Map<String, String> map = this.localKV;
        if (map != null) {
            map.remove(str);
        }
    }

    public void setDisplayed(int i) {
        setStatus(IMEnum.ConversationStatus.Display.set(this.status, i));
    }

    public void setDissolved(int i) {
        setStatus(IMEnum.ConversationStatus.Dissolve.set(this.status, i));
    }

    public void setLastMessageOrderIndex(long j) {
        if (this.lastMessageOrderIndex < j) {
            this.lastMessageOrderIndex = j;
        }
    }

    public void setLastUpdateConversationInfoTime(long j) {
        getLocalExt().put("a:s_last_update_conv_info_time", String.valueOf(j));
    }

    public void setLegalFrom(String str) {
        getLocalKV().put("conversation_legal_from", str);
    }

    public void setLegalUid(long j) {
        getLocalKV().put("conversation_legal_uid", String.valueOf(j));
    }

    public void setMaxIndexV2(long j) {
        if (j > this.maxIndexV2) {
            this.maxIndexV2 = j;
        }
    }

    public void setMaxIndexV2FromServer(long j) {
        if (j > this.maxIndexV2FromServer) {
            this.maxIndexV2FromServer = j;
        }
    }

    public void setMinIndex(long j) {
        if (j > this.minIndex) {
            this.minIndex = j;
        }
    }

    public void setMinIndexV2(long j) {
        if (j > this.minIndexV2) {
            this.minIndexV2 = j;
        }
    }

    public void setOrderTimestamp(long j) {
        if (this.orderTimestamp < j) {
            this.orderTimestamp = j;
        }
    }

    public void setReadIndexV2(long j) {
        if (j > this.readIndexV2) {
            this.readIndexV2 = j;
        }
    }

    public void setStrangerVersion(long j) {
        if (j > this.strangerVersion) {
            this.strangerVersion = j;
        }
    }

    public void setUnreadDemoteTime(long j) {
        if (this.orderTimestamp < j) {
            this.orderTimestamp = j;
        }
    }

    public synchronized void addLocalKV(Map<String, String> map) {
        if (this.localKV == null) {
            this.localKV = new HashMap();
        }
        this.localKV.putAll(map);
    }

    public synchronized String getLocalKV(String str) {
        Map<String, String> map = this.localKV;
        if (map != null) {
            return map.get(str);
        }
        return null;
    }

    public synchronized void setLocalExt(Map<String, String> map) {
        if (map == null) {
            this.localExt = null;
        } else {
            this.localExt = new ConcurrentHashMap<>(map);
        }
        setLocalExtStrOpt(null);
    }

    public synchronized void setLocalExtStr(String str) {
        Map<String, String> mapConvertMap = GsonUtil.convertMap(str);
        if (mapConvertMap != null) {
            this.localExt = new ConcurrentHashMap<>(mapConvertMap);
        } else {
            this.localExt = null;
        }
    }

    public Conversation(IModuleDepend iModuleDepend) {
    }

    @Override // java.lang.Comparable
    public int compareTo(Conversation conversation) {
        if (conversation.getStickTop() != getStickTop()) {
            return conversation.getStickTop() - getStickTop();
        }
        long jMax = Math.max(conversation.getUpdatedTime(), conversation.getDraftTime()) - Math.max(getUpdatedTime(), getDraftTime());
        if (jMax > 0) {
            return 1;
        }
        if (jMax < 0) {
            return -1;
        }
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        String str = this.conversationId;
        String str2 = ((Conversation) obj).conversationId;
        if (str != null) {
            return str.equals(str2);
        }
        if (str2 == null) {
            return true;
        }
        return false;
    }

    public boolean removeMentionMessage(String str) {
        List<Message> list = this.unreadSelfMentionedMessages;
        if (list != null && !list.isEmpty()) {
            for (Message message : this.unreadSelfMentionedMessages) {
                if (TextUtils.equals(str, message.getUuid())) {
                    this.unreadSelfMentionedMessages.remove(message);
                    return true;
                }
            }
        }
        return false;
    }

    public void setLabelListStr(String str) {
        this.labelSet.clear();
        if (!TextUtils.isEmpty(str)) {
            for (String str2 : str.split(" ")) {
                String strTrim = str2.trim();
                if (!TextUtils.isEmpty(strTrim)) {
                    this.labelSet.add(strTrim);
                }
            }
        }
    }

    public void setLastHintMessage(Message message) {
        this.lastHintMessage = message;
        if (message != null) {
            Message lastMessage = getLastMessage();
            if (lastMessage != null && message.getIndex() > lastMessage.getIndex()) {
                this.lastHintMessage = null;
                setLastHintMessageUuid(null);
                return;
            } else {
                setLastHintMessageUuid(message.getUuid());
                return;
            }
        }
        setLastHintMessageUuid("");
    }

    public void setLastMessage(Message message) {
        this.lastMessage = message;
        if (message != null) {
            long orderIndex = message.getOrderIndex();
            Object localCache = message.getLocalCache(-30002);
            if (localCache instanceof Long) {
                orderIndex = Math.max(orderIndex, ((Long) localCache).longValue());
            }
            setLastMessageOrderIndex(orderIndex);
            setLastShowMessageUuid(message.getUuid());
            return;
        }
        setLastShowMessageUuid("");
    }

    public void setMemberStr(String str) {
        Member member = null;
        try {
            if (!TextUtils.isEmpty(str)) {
                member = (Member) GsonUtil.getGson().fromJson(str, Member.class);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.ut.mod6", "con1tmem1", "java/lang/Exception", ProfileManager.VERSION);
        }
        this.member = member;
    }

    public void setConvUnreadCountInfo(ConversationUnreadCountInfo conversationUnreadCountInfo) {
        Integer num;
        if (conversationUnreadCountInfo != null && (!conversationUnreadCountInfo.LIZ.isEmpty())) {
            ConversationUnreadCountInfo conversationUnreadCountInfo2 = this.convUnreadCountInfo;
            if (conversationUnreadCountInfo2 == null) {
                this.convUnreadCountInfo = conversationUnreadCountInfo;
                return;
            }
            if (!conversationUnreadCountInfo.LIZ.isEmpty()) {
                for (ConversationUnreadCountInfo.ConversationUnreadCount conversationUnreadCount : conversationUnreadCountInfo.getUnreadCountList()) {
                    if (conversationUnreadCount != null) {
                        ConversationUnreadCountInfo.ConversationUnreadCount conversationUnreadCount2 = (ConversationUnreadCountInfo.ConversationUnreadCount) ((LinkedHashMap) conversationUnreadCountInfo2.LIZ).get(conversationUnreadCount.getUnreadCountType());
                        if (conversationUnreadCount2 == null) {
                            conversationUnreadCountInfo2.LIZ.put(conversationUnreadCount.getUnreadCountType(), conversationUnreadCount);
                        } else {
                            Integer num2 = conversationUnreadCount.LIZJ;
                            Integer num3 = conversationUnreadCount.LIZIZ;
                            if (num2 != null) {
                                if (num3 == null || num3.intValue() <= num2.intValue()) {
                                    Integer num4 = conversationUnreadCount2.LIZJ;
                                    if (num4 == null || num4.intValue() < num2.intValue()) {
                                        conversationUnreadCount2.LIZJ = num2;
                                    }
                                    if (num3 != null) {
                                        conversationUnreadCount2.LIZIZ = num3;
                                    }
                                }
                                conversationUnreadCountInfo2.LIZ.put(conversationUnreadCount2.getUnreadCountType(), conversationUnreadCount2);
                            } else {
                                if (num3 != null && ((num = conversationUnreadCount2.LIZIZ) == null || num.intValue() < num3.intValue())) {
                                    conversationUnreadCount2.LIZIZ = num3;
                                }
                                conversationUnreadCountInfo2.LIZ.put(conversationUnreadCount2.getUnreadCountType(), conversationUnreadCount2);
                            }
                        }
                    }
                }
            }
        }
    }

    public void setMinIndexWithOutCheck(long j, String str) {
        this.minIndex = j;
    }

    public static Long parseLong(String str, long j) {
        try {
            j = Long.parseLong(str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.i.co.mo.con59", "palon", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return Long.valueOf(j);
    }

    public static List<Long> parseMemberIds(String str, int i) {
        if (!TextUtils.isEmpty(str) && i == IMEnum.ConversationType.SINGLE_CHAT) {
            String[] strArrSplit = str.split(Constants.COLON_SEPARATOR);
            if (strArrSplit.length != 4) {
                return new ArrayList();
            }
            ArrayList arrayList = new ArrayList(2);
            arrayList.add(parseLong(strArrSplit[2], -1L));
            arrayList.add(parseLong(strArrSplit[3], -1L));
            return arrayList;
        }
        return new ArrayList();
    }

    public synchronized void addLocalKV(String str, String str2) {
        if (this.localKV == null) {
            this.localKV = new HashMap();
        }
        this.localKV.put(str, str2);
    }
}
