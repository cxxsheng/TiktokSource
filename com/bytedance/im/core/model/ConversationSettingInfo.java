package com.bytedance.im.core.model;

import com.bytedance.im.core.internal.utils.GsonUtil;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes37.dex */
public class ConversationSettingInfo implements Serializable {
    public String conversationId;
    public Map<String, String> ext;
    public String extStr;
    public Map<String, Long> extVersion;
    public int favor;
    public int mute;
    public int stickTop;
    public long version;

    public String getConversationId() {
        return this.conversationId;
    }

    public int getFavor() {
        return this.favor;
    }

    public int getMute() {
        return this.mute;
    }

    public int getStickTop() {
        return this.stickTop;
    }

    public long getVersion() {
        return this.version;
    }

    public String getExtStr() {
        return GsonUtil.convertMap(this.ext);
    }

    public boolean isFavor() {
        if (this.favor == 1) {
            return true;
        }
        return false;
    }

    public boolean isMute() {
        if (this.mute == 1) {
            return true;
        }
        return false;
    }

    public boolean isStickTop() {
        if (this.stickTop == 1) {
            return true;
        }
        return false;
    }

    public String getExtStrOpt() {
        Map<String, String> map = this.ext;
        if (map != null) {
            return GsonUtil.convertMap(map);
        }
        return this.extStr;
    }

    public Map<String, Long> getExtVersion() {
        if (this.extVersion == null) {
            this.extVersion = new HashMap();
        }
        return this.extVersion;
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

    public void setExtVersionMap(Map<String, Long> map) {
        this.extVersion = map;
    }

    public void setFavor(int i) {
        this.favor = i;
    }

    public void setMute(int i) {
        this.mute = i;
    }

    public void setStickTop(int i) {
        this.stickTop = i;
    }

    public void setVersion(long j) {
        this.version = j;
    }

    public synchronized void setExtStrOpt(String str) {
        this.extStr = str;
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

    public synchronized void setExt(Map<String, String> map) {
        if (map == null) {
            this.ext = null;
        } else {
            this.ext = new HashMap(map);
        }
        setExtStrOpt(null);
    }

    public void addExt(String str, String str2) {
        if (this.ext == null) {
            this.ext = new HashMap();
        }
        this.ext.put(str, str2);
    }

    public void setExtVersionByKey(String str, Long l) {
        if (this.extVersion == null) {
            this.extVersion = new HashMap();
        }
        this.extVersion.put(str, l);
    }
}
