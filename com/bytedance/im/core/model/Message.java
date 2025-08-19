package com.bytedance.im.core.model;

import android.text.TextUtils;
import android.util.SparseArray;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.internal.Internal;
import com.bytedance.im.core.internal.utils.Exclude;
import com.bytedance.im.core.internal.utils.GsonUtil;
import com.bytedance.im.core.module.IModuleDepend;
import com.bytedance.im.core.proto.ConversationType;
import com.bytedance.im.core.proto.MessageBody;
import com.bytedance.im.core.proto.MessageStatus;
import com.bytedance.im.core.proto.PropertyItem;
import com.bytedance.im.core.proto.PropertyItemList;
import com.bytedance.im.core.proto.ReferenceInfo;
import com.bytedance.im.core.utils.MsgExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class Message implements Serializable, Comparable<Message>, Cloneable {
    public List<Attachment> attachments;

    @Exclude
    public String content;

    @Exclude
    public byte[] contentByte;

    @Exclude
    public transient Object contentObj;
    public String conversationId;
    public long conversationShortId;
    public int conversationType;
    public long createdAt;
    public int deleted;

    @Exclude
    public Map<String, String> ext;
    public long index;
    public long indexInConversationV2;
    public transient SparseArray<Object> localCache;

    @Exclude
    public Map<String, String> localExt;
    public transient SparseArray<WeakReference<Object>> mKeyedTags;
    public transient IModuleDepend mModuleDepend;
    public MessageStatus messageStatus;
    public long msgId;
    public int msgStatus;
    public int msgType;
    public Map<String, String> oldExt;
    public long orderIndex;
    public List<String> preloadMemberUidList;
    public Map<String, List<LocalPropertyItem>> propertyItemListMap;
    public int readStatus;
    public ReferenceInfo referenceInfo;
    public long rowid;
    public String secSender;
    public long sender;
    public SenderInfo senderInfo;
    public long subConversationShortId;
    public int svrStatus;
    public long tableFlag;
    public String threadId;
    public String uuid;
    public long version;

    @Exclude
    public Map<String, Object> risksNeedToBeenDealtWith = new HashMap();
    public int needBuildFtsIndex = 1;
    public String labelListStr = "";
    public int memoryHashCode = super.hashCode();
    public HashSet<String> labelSet = new HashSet<>();

    public List<Attachment> getAttachments() {
        return this.attachments;
    }

    public byte[] getContentByte() {
        return this.contentByte;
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

    public long getCreatedAt() {
        return this.createdAt;
    }

    public int getDeleted() {
        return this.deleted;
    }

    public long getIndex() {
        return this.index;
    }

    public long getIndexInConversationV2() {
        return this.indexInConversationV2;
    }

    public long getMsgId() {
        return this.msgId;
    }

    public int getMsgStatus() {
        return this.msgStatus;
    }

    public int getMsgType() {
        return this.msgType;
    }

    public Map<String, String> getOldExt() {
        return this.oldExt;
    }

    public long getOrderIndex() {
        return this.orderIndex;
    }

    public List<String> getPreloadMemberUidList() {
        return this.preloadMemberUidList;
    }

    public Map<String, List<LocalPropertyItem>> getPropertyItemListMap() {
        return this.propertyItemListMap;
    }

    public int getReadStatus() {
        return this.readStatus;
    }

    public ReferenceInfo getReferenceInfo() {
        return this.referenceInfo;
    }

    public Map<String, Object> getRisksNeedToBeenDealtWith() {
        return this.risksNeedToBeenDealtWith;
    }

    public long getRowId() {
        return this.rowid;
    }

    public long getSender() {
        return this.sender;
    }

    public SenderInfo getSenderInfo() {
        return this.senderInfo;
    }

    public long getSubConversationShortId() {
        return this.subConversationShortId;
    }

    public int getSvrStatus() {
        return this.svrStatus;
    }

    public long getTableFlag() {
        return this.tableFlag;
    }

    public String getUuid() {
        return this.uuid;
    }

    public long getVersion() {
        return this.version;
    }

    public int isNeedBuildFtsIndex() {
        return this.needBuildFtsIndex;
    }

    public Object peekContentObjectForReport() {
        return this.contentObj;
    }

    public String getExtStr() {
        return GsonUtil.convertMap(this.ext);
    }

    public String getLocalExtStr() {
        return GsonUtil.convertMap(this.localExt);
    }

    public List<Long> getSingleMentionIdsForSending() {
        return getMentionIds();
    }

    public boolean isDeleted() {
        if (this.deleted == 1) {
            return true;
        }
        return false;
    }

    public String getLogContent() {
        IModuleDepend iModuleDepend = this.mModuleDepend;
        if (iModuleDepend != null && !iModuleDepend.LIZJ()) {
            return this.content;
        }
        return "";
    }

    public String getSecSender() {
        if (TextUtils.isEmpty(this.secSender)) {
            this.secSender = "";
        }
        return this.secSender;
    }

    public int hashCode() {
        String str = this.uuid;
        if (str != null) {
            return str.hashCode();
        }
        return super.hashCode();
    }

    public boolean isAMentioningMsgForSending() {
        if (!isSingleMentioningMsgForSending() && !isBatchMentioningMsgForSending()) {
            return false;
        }
        return true;
    }

    public boolean isBatchMentioningMsgForSending() {
        List<Integer> batchMentionIdsForSending = getBatchMentionIdsForSending();
        if (batchMentionIdsForSending != null && !batchMentionIdsForSending.isEmpty()) {
            return true;
        }
        return false;
    }

    public boolean isBeenMentionedAnyway() {
        if (!isBeenStraightlyMentioned() && !isBeenBatchMentioned()) {
            return false;
        }
        return true;
    }

    public boolean isContentEmpty() {
        if (TextUtils.isEmpty(this.content) && this.contentObj == null) {
            return true;
        }
        return false;
    }

    public boolean isSingleMentioningMsgForSending() {
        List<Long> singleMentionIdsForSending = getSingleMentionIdsForSending();
        if (singleMentionIdsForSending != null && !singleMentionIdsForSending.isEmpty()) {
            return true;
        }
        return false;
    }

    public boolean isSuccessOrNormal() {
        int i = this.msgStatus;
        if (i != 2 && i != 5) {
            return false;
        }
        return true;
    }

    public String toString() {
        return GsonProtectorUtils.toJson(getToStringGsonByLogPrivacy(), this);
    }

    private Gson getToStringGsonByLogPrivacy() {
        IModuleDepend iModuleDepend = this.mModuleDepend;
        if (iModuleDepend != null && iModuleDepend.LIZJ()) {
            return GsonUtil.LIZLLL;
        }
        return GsonUtil.getGson();
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public Message m589clone() {
        try {
            return (Message) super.clone();
        } catch (CloneNotSupportedException e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.mo.Message", "clo1", "java/lang/CloneNotSupportedException", ProfileManager.VERSION);
            return null;
        }
    }

    public String getContent() {
        if (this.content == null && this.contentObj != null) {
            System.currentTimeMillis();
            this.content = GsonProtectorUtils.toJson(GsonUtil.getGson(), this.contentObj);
        }
        return this.content;
    }

    public Object getContentObj() {
        IModuleDepend iModuleDepend = this.mModuleDepend;
        if (iModuleDepend != null && iModuleDepend.contentOpt() && this.contentObj == null) {
            this.mModuleDepend.LIZ(this);
        }
        return this.contentObj;
    }

    public synchronized Map<String, String> getExt() {
        if (this.ext == null) {
            this.ext = new HashMap();
        }
        return this.ext;
    }

    public synchronized Map<String, String> getLocalExt() {
        if (this.localExt == null) {
            this.localExt = new HashMap();
        }
        return this.localExt;
    }

    public MessageStatus getMessageStatus() {
        MessageStatus messageStatus = this.messageStatus;
        if (messageStatus == null) {
            if (isDeleted()) {
                return MessageStatus.DELETED;
            }
            if (isRecalled()) {
                return MessageStatus.RECALLED;
            }
            return MessageStatus.INVISIBLE;
        }
        return messageStatus;
    }

    public String getThreadId() {
        if (!TextUtils.isEmpty(this.threadId)) {
            return this.threadId;
        }
        return getExt().get("a:thread_id");
    }

    public boolean isBeenStraightlyMentioned() {
        long uid;
        List<Long> mentionIds = getMentionIds();
        IModuleDepend iModuleDepend = this.mModuleDepend;
        if (iModuleDepend != null) {
            uid = iModuleDepend.getUid();
        } else {
            uid = 0;
        }
        if (mentionIds != null && mentionIds.contains(Long.valueOf(uid))) {
            return true;
        }
        return false;
    }

    public Boolean isConsultChat() {
        boolean z;
        if (ConversationType.CONSULT_CHAT.getValue() == this.conversationType) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public Boolean isGraphicSync() {
        boolean z;
        String str = getExt().get("a:group_owner_auto_send_type");
        if (str != null && str.equals("3")) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public boolean isIndexLocal() {
        return ProfileManager.VERSION.equals(getLocalExt().get("s:message_index_is_local"));
    }

    public boolean isSelfStrictly() {
        long uid;
        IModuleDepend iModuleDepend = this.mModuleDepend;
        if (iModuleDepend != null) {
            uid = iModuleDepend.getUid();
        } else {
            uid = 0;
        }
        if (uid == this.sender) {
            return true;
        }
        return false;
    }

    public Boolean isStoryWork() {
        boolean z;
        String str = getExt().get("a:is_story_work");
        if (str != null && str.equals(ProfileManager.VERSION)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public Boolean isThreadChat() {
        boolean z;
        if (ConversationType.THREAD_CHAT.getValue() == this.conversationType) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public boolean isThreadRoot() {
        return ProfileManager.VERSION.equals(getExt().get("a:is_thread_root_msg"));
    }

    public static final class Builder {
        public final Message LIZ;
        public final transient IModuleDepend LIZIZ;

        public Message build() {
            this.LIZ.uuid = UUID.randomUUID().toString();
            Message message = this.LIZ;
            message.sender = 0L;
            IModuleDepend iModuleDepend = this.LIZIZ;
            if (iModuleDepend != null) {
                message.sender = iModuleDepend.getUid();
            }
            this.LIZ.createdAt = System.currentTimeMillis();
            Message message2 = this.LIZ;
            message2.msgStatus = 0;
            message2.secSender = "";
            IModuleDepend iModuleDepend2 = this.LIZIZ;
            if (iModuleDepend2 != null) {
                message2.secSender = iModuleDepend2.getSecUid();
            }
            return this.LIZ;
        }

        public Builder content(String str) {
            this.LIZ.setContent(str);
            return this;
        }

        public Builder msgType(int i) {
            this.LIZ.msgType = i;
            return this;
        }

        public Builder(IModuleDepend iModuleDepend) {
            this.LIZIZ = iModuleDepend;
            this.LIZ = new Message(iModuleDepend);
        }

        public Builder conversation(Conversation conversation) {
            this.LIZ.conversationId = conversation.getConversationId();
            this.LIZ.conversationShortId = conversation.getConversationShortId();
            this.LIZ.conversationType = conversation.getConversationType();
            this.LIZ.orderIndex = Internal.LIZ().LIZIZ(conversation);
            this.LIZ.index = Internal.LIZ().LIZ(conversation);
            this.LIZ.indexInConversationV2 = -1L;
            if (conversation.getSubInfo() != null) {
                this.LIZ.subConversationShortId = conversation.getSubInfo().getShortId();
            }
            IModuleDepend iModuleDepend = this.LIZIZ;
            if (iModuleDepend != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Message conversation content=");
                sb.append(this.LIZ.getLogContent());
                sb.append(", index=");
                sb.append(this.LIZ.index);
                sb.append(", orderIndex=");
                sb.append(this.LIZ.orderIndex);
                iModuleDepend.logD(StringBuilderCache.release(sb));
            }
            this.LIZ.addLocalExt("s:message_index_is_local", ProfileManager.VERSION);
            return this;
        }
    }

    public Boolean disableReply() {
        String str = getExt().get("a:disable_op");
        boolean z = false;
        if (str != null) {
            try {
                if (!str.isEmpty()) {
                    if ((Integer.parseInt(str) & 1) == 1) {
                        z = true;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.mo.Message", "disableReply", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return Boolean.valueOf(z);
    }

    public String getContentAndContentObjForLog() {
        StringBuilder sb = new StringBuilder("content: ");
        if (TextUtils.isEmpty(this.content)) {
            sb.append(this.content);
        } else {
            sb.append("non-null");
        }
        sb.append("contentObj: ");
        Object obj = this.contentObj;
        if (obj == null) {
            sb.append("null");
        } else {
            sb.append(obj.getClass().getName());
        }
        return sb.toString();
    }

    public int getEditCount() {
        String str = getExt().get("s:edit_count");
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        try {
            return Integer.parseInt(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.mo.Message", "getEditCount", "java/lang/Exception", ProfileManager.VERSION);
            return 0;
        }
    }

    public EditInfo getEditInfo() {
        String str = getExt().get("s:edit_info");
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return (EditInfo) GsonUtil.getGson().fromJson(str, EditInfo.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.mo.Message", "gedi", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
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
        return this.labelListStr;
    }

    public HashSet getLabelSet() {
        if (!this.labelSet.isEmpty()) {
            return this.labelSet;
        }
        if (!TextUtils.isEmpty(this.labelListStr)) {
            for (String str : this.labelListStr.split(" ")) {
                this.labelSet.add(str.trim());
            }
        }
        return this.labelSet;
    }

    public String getPropertyItemListMapString() {
        String json = "";
        try {
            Map<String, List<LocalPropertyItem>> map = this.propertyItemListMap;
            if (map == null || map.size() <= 0) {
                return "";
            }
            json = GsonUtil.getGson().toJson(this.propertyItemListMap);
            return json;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.i.co.mo.Message", "getPropertyItemListMapString", "java/lang/Throwable", ProfileManager.VERSION);
            return json;
        }
    }

    public long getRefMsgId() {
        String str = getLocalExt().get("s:sdk_ref_msg_id");
        if (TextUtils.isEmpty(str)) {
            return -1L;
        }
        try {
            return Long.parseLong(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.mo.Message", "getRefMsgId", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return -1L;
        }
    }

    public long getThreadShortId() {
        String str = getExt().get("a:thread_short_id");
        if (TextUtils.isEmpty(str)) {
            return -1L;
        }
        try {
            return Long.parseLong(str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.i.co.mo.Message", "getThreadShortId", "java/lang/Throwable", ProfileManager.VERSION);
            return -1L;
        }
    }

    public String getUniqueId() {
        if (this.uuid != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.uuid);
            sb.append("_");
            sb.append(this.msgId);
            return StringBuilderCache.release(sb);
        }
        return String.valueOf(super.hashCode());
    }

    public boolean invalid() {
        if ((!this.mModuleDepend.LIZIZ() && this.sender <= 0) || TextUtils.isEmpty(this.conversationId) || TextUtils.isEmpty(this.uuid)) {
            return true;
        }
        return false;
    }

    public boolean isBeenBatchMentioned() {
        List<Long> mentionIds = getMentionIds();
        if (mentionIds != null && mentionIds.contains(0L)) {
            return true;
        }
        Map<String, String> map = this.ext;
        if (map != null && map.containsKey("s:mentioned_in_collections")) {
            return !TextUtils.isEmpty(this.ext.get("s:mentioned_in_collections"));
        }
        return false;
    }

    public Boolean isGraphicOrVideoSync() {
        boolean z;
        String str = getExt().get("a:group_owner_auto_send_type");
        if (str != null && (str.equals(ProfileManager.VERSION) || str.equals("3"))) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public Boolean isGroupOwnerMessage() {
        boolean z;
        String str = getExt().get("a:hint_type");
        if (str != null && (str.equals(ProfileManager.VERSION) || str.equals("2") || str.equals("3") || str.equals("4"))) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public boolean isRecalled() {
        if (!"true".equals(getExt().get("s:is_recalled")) && !"true".equals(getExt().get("s:recalled"))) {
            return false;
        }
        return true;
    }

    public boolean isSelf() {
        long uid;
        Boolean boolValueOf;
        IModuleDepend iModuleDepend = this.mModuleDepend;
        if (iModuleDepend != null) {
            uid = iModuleDepend.getUid();
        } else {
            uid = 0;
        }
        Object localCache = getLocalCache(-30003);
        if (localCache != null && (boolValueOf = Boolean.valueOf(Intrinsics.areEqual(localCache, Boolean.TRUE))) != null) {
            return boolValueOf.booleanValue();
        }
        if (uid == this.sender && !MsgExtKt.LIZIZ(this)) {
            return true;
        }
        return false;
    }

    public List<Integer> getBatchMentionIdsForSending() {
        Map<String, String> map = this.ext;
        ArrayList arrayList = null;
        if (map != null && map.containsKey("a:mentioned_collections")) {
            String str = this.ext.get("a:mentioned_collections");
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            String[] strArrSplit = str.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
            arrayList = new ArrayList();
            for (String str2 : strArrSplit) {
                try {
                    arrayList.add(Integer.valueOf(Integer.parseInt(str2)));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.i.co.mo.Message", "getBatchMentionIdsForSending", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
        return arrayList;
    }

    public List<Long> getMentionIds() {
        Map<String, String> map = this.ext;
        ArrayList arrayList = null;
        if (map != null && map.containsKey("s:mentioned_users")) {
            String str = this.ext.get("s:mentioned_users");
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            String[] strArrSplit = str.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
            arrayList = new ArrayList();
            for (String str2 : strArrSplit) {
                try {
                    arrayList.add(Long.valueOf(Long.parseLong(str2)));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.i.co.mo.Message", "getMentionIds", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
        return arrayList;
    }

    public String toSimpleString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Message{messageType:");
        sb.append(this.msgType);
        sb.append(", uuid:");
        sb.append(this.uuid);
        sb.append(", orderIndex:");
        sb.append(this.orderIndex);
        sb.append(", sender: ");
        sb.append(this.sender);
        sb.append(", createdAt: ");
        sb.append(this.createdAt);
        sb.append(", conversationId:");
        sb.append(this.conversationId);
        sb.append(", conversationShortId: ");
        sb.append(this.conversationShortId);
        sb.append(", msgId: ");
        sb.append(this.msgId);
        sb.append("}");
        return StringBuilderCache.release(sb);
    }

    public void setAttachments(List<Attachment> list) {
        this.attachments = list;
    }

    public void setContentByte(byte[] bArr) {
        this.contentByte = bArr;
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

    public void setCreatedAt(long j) {
        this.createdAt = j;
    }

    public void setDeleted(int i) {
        this.deleted = i;
    }

    public void setExt(Map<String, String> map) {
        this.ext = map;
    }

    public void setLocalExt(Map<String, String> map) {
        this.localExt = map;
    }

    public void setMessageStatus(MessageStatus messageStatus) {
        this.messageStatus = messageStatus;
    }

    public void setModuleDepend(IModuleDepend iModuleDepend) {
        this.mModuleDepend = iModuleDepend;
    }

    public void setMsgId(long j) {
        this.msgId = j;
    }

    public void setMsgStatus(int i) {
        this.msgStatus = i;
    }

    public void setMsgType(int i) {
        this.msgType = i;
    }

    public void setNeedBuildFtsIndex(int i) {
        this.needBuildFtsIndex = i;
    }

    public void setOldExt(Map<String, String> map) {
        this.oldExt = map;
    }

    public void setPreloadMemberUidList(List<String> list) {
        this.preloadMemberUidList = list;
    }

    public void setPropertyItemListMap(Map<String, List<LocalPropertyItem>> map) {
        this.propertyItemListMap = map;
    }

    public void setReadStatus(int i) {
        this.readStatus = i;
    }

    public void setRisksNeedToBeenDealtWith(Map<String, Object> map) {
        this.risksNeedToBeenDealtWith = map;
    }

    public void setRowId(long j) {
        this.rowid = j;
    }

    public void setSender(long j) {
        this.sender = j;
    }

    public void setSenderInfo(SenderInfo senderInfo) {
        this.senderInfo = senderInfo;
    }

    public void setSubConversationShortId(long j) {
        this.subConversationShortId = j;
    }

    public void setSvrStatus(int i) {
        this.svrStatus = i;
    }

    public void setTableFlag(long j) {
        this.tableFlag = j;
    }

    public void setThreadId(String str) {
        this.threadId = str;
    }

    public void setUuid(String str) {
        this.uuid = str;
    }

    public void setVersion(long j) {
        this.version = j;
    }

    public String getExtValue(String str) {
        return getMapValue(this.ext, str);
    }

    public String getLocalExtValue(String str) {
        return getMapValue(this.localExt, str);
    }

    public void setExtStr(String str) {
        this.ext = GsonUtil.convertMap(str);
    }

    public synchronized void setLocalCache(SparseArray<Object> sparseArray) {
        this.localCache = sparseArray;
    }

    public void setLocalExtStr(String str) {
        this.localExt = GsonUtil.convertMap(str);
    }

    private void setRefMsgId(String str) {
        getLocalExt().put("s:sdk_ref_msg_id", str);
    }

    public synchronized void clearLocalExt(String str) {
        Map<String, String> map = this.localExt;
        if (map != null) {
            map.remove(str);
        }
    }

    public void setIndex(long j) {
        if (this.index < j) {
            this.index = j;
        }
    }

    public void setIndexInConversationV2(long j) {
        if (this.indexInConversationV2 < j) {
            this.indexInConversationV2 = j;
        }
    }

    public void setLabelListStr(String str) {
        if (!TextUtils.equals(this.labelListStr, str)) {
            this.labelListStr = str;
            this.labelSet.clear();
        }
    }

    public void setOrderIndex(long j) {
        if (this.orderIndex < j) {
            this.orderIndex = j;
        }
    }

    public void setSecSender(String str) {
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        this.secSender = str;
    }

    public synchronized Object getLocalCache(int i) {
        SparseArray<Object> sparseArray = this.localCache;
        if (sparseArray == null) {
            return null;
        }
        return sparseArray.get(i);
    }

    public Object getTag(int i) {
        SparseArray<WeakReference<Object>> sparseArray = this.mKeyedTags;
        if (sparseArray != null && sparseArray.get(i) != null) {
            return this.mKeyedTags.get(i).get();
        }
        return null;
    }

    public synchronized void putExt(Map<String, String> map) {
        if (this.ext == null) {
            this.ext = new HashMap();
        }
        this.ext.putAll(map);
    }

    public synchronized void putLocalExt(Map<String, String> map) {
        if (this.localExt == null) {
            this.localExt = new HashMap();
        }
        this.localExt.putAll(map);
    }

    public void setContent(String str) {
        if (str != null && !TextUtils.equals(str, this.content)) {
            setContentObj(null);
            setContentByte(null);
        }
        this.content = str;
    }

    public void setContentObj(Object obj) {
        if (obj == null) {
            this.contentObj = obj;
            return;
        }
        IModuleDepend iModuleDepend = this.mModuleDepend;
        if (iModuleDepend == null || iModuleDepend.isContentClassMatch(this, obj)) {
            this.contentObj = obj;
        }
    }

    public Message(IModuleDepend iModuleDepend) {
        this.mModuleDepend = iModuleDepend;
    }

    @Override // java.lang.Comparable
    public int compareTo(Message message) {
        if (equals(message)) {
            return 0;
        }
        long orderIndex = message.getOrderIndex() - getOrderIndex();
        if (orderIndex > 0) {
            return 1;
        }
        if (orderIndex < 0) {
            return -1;
        }
        long createdAt = message.getCreatedAt() - getCreatedAt();
        if (createdAt > 0) {
            return 1;
        }
        if (createdAt >= 0) {
            return 0;
        }
        return -1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Message.class != obj.getClass()) {
            return false;
        }
        String str = this.uuid;
        String str2 = ((Message) obj).uuid;
        if (str != null) {
            return str.equals(str2);
        }
        if (str2 == null) {
            return true;
        }
        return false;
    }

    public List<String> getExtKeysByPrefix(String str) {
        ArrayList arrayList = new ArrayList();
        if (str.isEmpty()) {
            return arrayList;
        }
        for (String str2 : this.ext.keySet()) {
            if (str2.startsWith(str)) {
                arrayList.add(str2);
            }
        }
        return arrayList;
    }

    public void setPropertyItemListMapByString(String str) {
        try {
            this.propertyItemListMap = (Map) GsonUtil.getGson().fromJson(str, new TypeToken<Map<String, PropertyItemList>>(this) { // from class: com.bytedance.im.core.model.Message.1
            }.getType());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.i.co.mo.Message", "setPropertyItemListMapByString", "java/lang/Throwable", ProfileManager.VERSION);
            this.propertyItemListMap = null;
        }
    }

    public void setRefMsg(ReferenceInfo referenceInfo) {
        if (referenceInfo != null && referenceInfo.referenced_message_id.longValue() > 0) {
            this.referenceInfo = referenceInfo.newBuilder().build();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(referenceInfo.referenced_message_id);
            sb.append("");
            setRefMsgId(StringBuilderCache.release(sb));
            return;
        }
        this.referenceInfo = null;
        setRefMsgId("");
    }

    public void updateContent(Object obj) {
        try {
            if (getContent() == null) {
                setContent(GsonUtil.getGson().toJson(obj));
                return;
            }
            JsonObject jsonObject = (JsonObject) GsonUtil.getGson().fromJson(getContent(), JsonObject.class);
            JsonElement jsonTree = GsonUtil.getGson().toJsonTree(obj);
            if (jsonTree.isJsonObject()) {
                for (Map.Entry<String, JsonElement> entry : jsonTree.getAsJsonObject().entrySet()) {
                    jsonObject.add(entry.getKey(), entry.getValue());
                }
                setContent(jsonObject.toString());
                return;
            }
            throw new IllegalStateException("content is not a JsonObject! content = " + obj);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.i.co.mo.Message", "ucon2", "java/lang/Throwable", ProfileManager.VERSION);
            IModuleDepend iModuleDepend = this.mModuleDepend;
            if (iModuleDepend != null && iModuleDepend.isDebug()) {
                throw th;
            }
        }
    }

    public void updatePropertyFromServer(MessageBody messageBody) {
        Long l;
        LocalPropertyItem localPropertyItem;
        if (messageBody != null && (l = messageBody.version) != null && l.longValue() >= this.version) {
            String str = this.uuid;
            String str2 = this.conversationId;
            HashMap map = null;
            if (messageBody.property_list != null) {
                HashMap map2 = new HashMap();
                for (Map.Entry<String, PropertyItemList> entry : messageBody.property_list.entrySet()) {
                    String key = entry.getKey();
                    if (key != null) {
                        ArrayList arrayList = new ArrayList();
                        map2.put(key, arrayList);
                        PropertyItemList value = entry.getValue();
                        List<PropertyItem> list = value.Items;
                        if (list != null && !list.isEmpty()) {
                            for (PropertyItem propertyItem : value.Items) {
                                if (propertyItem == null) {
                                    localPropertyItem = null;
                                } else {
                                    localPropertyItem = new LocalPropertyItem();
                                    localPropertyItem.msgUuid = str;
                                    localPropertyItem.conversationId = str2;
                                    localPropertyItem.uid = propertyItem.uid;
                                    localPropertyItem.sec_uid = propertyItem.sec_uid;
                                    localPropertyItem.create_time = propertyItem.create_time;
                                    localPropertyItem.idempotent_id = propertyItem.idempotent_id;
                                    localPropertyItem.value = propertyItem.value;
                                    localPropertyItem.key = key;
                                }
                                arrayList.add(localPropertyItem);
                            }
                        }
                    }
                }
                map = map2;
            }
            this.propertyItemListMap = map;
        }
    }

    private String getMapValue(Map<String, String> map, String str) {
        if (map != null && !map.isEmpty() && !TextUtils.isEmpty(str)) {
            return map.get(str);
        }
        return null;
    }

    public synchronized void addExt(String str, String str2) {
        if (this.ext == null) {
            this.ext = new HashMap();
        }
        this.ext.put(str, str2);
    }

    public synchronized void addLocalExt(String str, String str2) {
        if (this.localExt == null) {
            this.localExt = new HashMap();
        }
        this.localExt.put(str, str2);
    }

    public synchronized void putLocalCache(int i, Object obj) {
        if (this.localCache == null) {
            this.localCache = new SparseArray<>();
        }
        this.localCache.put(i, obj);
    }

    public void setTag(int i, Object obj) {
        if (this.mKeyedTags == null) {
            this.mKeyedTags = new SparseArray<>(2);
        }
        this.mKeyedTags.put(i, new WeakReference<>(obj));
    }
}
