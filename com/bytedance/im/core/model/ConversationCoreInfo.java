package com.bytedance.im.core.model;

import com.bytedance.im.core.internal.utils.GsonUtil;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes37.dex */
public class ConversationCoreInfo implements Serializable {
    public String conversationId;
    public long createTime;
    public long creatorUid;
    public String desc;
    public Map<String, String> ext;
    public String extStr;
    public Map<String, Long> extVersion;
    public String icon;
    public int mode;
    public String name;
    public String notice;
    public long owner;
    public long parentConvShort_id;
    public String rootClientMessage_id;
    public long rootMessageId;
    public String secOwner;
    public int silent;
    public int silentNormalOnly;
    public int silentSource;
    public long silentUtilTime;
    public long version;

    public String getConversationId() {
        return this.conversationId;
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public long getCreatorUid() {
        return this.creatorUid;
    }

    public String getDesc() {
        return this.desc;
    }

    public String getIcon() {
        return this.icon;
    }

    public int getMode() {
        return this.mode;
    }

    public String getName() {
        return this.name;
    }

    public String getNotice() {
        return this.notice;
    }

    public long getOwner() {
        return this.owner;
    }

    public long getParentConvShort_id() {
        return this.parentConvShort_id;
    }

    public String getRootClientMessage_id() {
        return this.rootClientMessage_id;
    }

    public long getRootMessageId() {
        return this.rootMessageId;
    }

    public String getSecOwner() {
        return this.secOwner;
    }

    public int getSilent() {
        return this.silent;
    }

    public int getSilentNormalOnly() {
        return this.silentNormalOnly;
    }

    public int getSilentSource() {
        return this.silentSource;
    }

    public long getSilentUtilTime() {
        return this.silentUtilTime;
    }

    public long getVersion() {
        return this.version;
    }

    public synchronized String getExtStr() {
        return GsonUtil.convertMap(this.ext);
    }

    public Map<String, Long> getExtVersion() {
        if (this.extVersion == null) {
            this.extVersion = new HashMap();
        }
        return this.extVersion;
    }

    public synchronized String getExtStrOpt() {
        Map<String, String> map = this.ext;
        if (map != null) {
            return GsonUtil.convertMap(map);
        }
        return this.extStr;
    }

    public synchronized Map<String, String> getExt() {
        String str = this.extStr;
        if (str != null) {
            this.ext = GsonUtil.convertMap(str);
            setExtStrOpt(null);
        }
        if (this.ext == null) {
            this.ext = new HashMap();
        }
        return this.ext;
    }

    public void setConversationId(String str) {
        this.conversationId = str;
    }

    public void setCreateTime(long j) {
        this.createTime = j;
    }

    public void setCreatorUid(long j) {
        this.creatorUid = j;
    }

    public void setDesc(String str) {
        this.desc = str;
    }

    public void setExtVersionMap(Map<String, Long> map) {
        this.extVersion = map;
    }

    public void setIcon(String str) {
        this.icon = str;
    }

    public void setMode(int i) {
        this.mode = i;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setNotice(String str) {
        this.notice = str;
    }

    public void setOwner(long j) {
        this.owner = j;
    }

    public void setParentConvShort_id(long j) {
        this.parentConvShort_id = j;
    }

    public void setRootClientMessage_id(String str) {
        this.rootClientMessage_id = str;
    }

    public void setRootMessageId(long j) {
        this.rootMessageId = j;
    }

    public void setSecOwner(String str) {
        this.secOwner = str;
    }

    public void setSilent(int i) {
        this.silent = i;
    }

    public void setSilentNormalOnly(int i) {
        this.silentNormalOnly = i;
    }

    public void setSilentSource(int i) {
        this.silentSource = i;
    }

    public void setSilentUtilTime(long j) {
        this.silentUtilTime = j;
    }

    public void setVersion(long j) {
        this.version = j;
    }

    public synchronized void setExtStrOpt(String str) {
        this.extStr = str;
    }

    public synchronized void setExt(Map<String, String> map) {
        this.ext = map;
        setExtStrOpt(null);
    }

    public synchronized void setExtStr(String str) {
        this.ext = GsonUtil.convertMap(str);
    }

    public Long getExtVersionByKey(String str) {
        Map<String, Long> map = this.extVersion;
        if (map != null && map.containsKey(str)) {
            return this.extVersion.get(str);
        }
        return 0L;
    }

    public Long removeExtVersionByKey(String str) {
        Map<String, Long> map = this.extVersion;
        if (map != null) {
            return map.remove(str);
        }
        return 0L;
    }

    public void setExtVersionByKey(String str, Long l) {
        if (this.extVersion == null) {
            this.extVersion = new HashMap();
        }
        this.extVersion.put(str, l);
    }
}
