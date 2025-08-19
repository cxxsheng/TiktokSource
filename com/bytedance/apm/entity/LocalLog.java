package com.bytedance.apm.entity;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class LocalLog {
    public long createTime;
    public JSONObject data;
    public long id;
    public boolean isSampled;
    public String type;
    public String type2;
    public long versionId;

    public LocalLog() {
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LocalLog{id=");
        sb.append(this.id);
        sb.append(", type='");
        sb.append(this.type);
        sb.append('\'');
        sb.append(", type2='");
        sb.append(this.type2);
        sb.append('\'');
        sb.append(", data='");
        sb.append(this.data);
        sb.append('\'');
        sb.append(", versionId=");
        sb.append(this.versionId);
        sb.append(", createTime=");
        sb.append(this.createTime);
        sb.append(", isSampled=");
        sb.append(this.isSampled);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public LocalLog setData(JSONObject jSONObject) {
        this.data = jSONObject;
        return this;
    }

    public LocalLog setId(long j) {
        this.id = j;
        return this;
    }

    public LocalLog setIsSampled(boolean z) {
        this.isSampled = z;
        return this;
    }

    public LocalLog setTimestamp(long j) {
        this.createTime = j;
        return this;
    }

    public LocalLog setType(String str) {
        this.type = str;
        return this;
    }

    public LocalLog setType2(String str) {
        this.type2 = str;
        return this;
    }

    public LocalLog setVersionId(long j) {
        this.versionId = j;
        return this;
    }

    public static LocalLog newLocalLog(String str) {
        str.getClass();
        if (!str.equals("api_all")) {
            LocalLog localLog = new LocalLog();
            localLog.setType(str);
            return localLog;
        }
        ApiAllLocalLog apiAllLocalLog = new ApiAllLocalLog();
        apiAllLocalLog.setType(str);
        return apiAllLocalLog;
    }

    public LocalLog(long j, String str, long j2, JSONObject jSONObject) {
        this.id = j;
        this.type = str;
        this.data = jSONObject;
        this.versionId = j2;
    }

    public LocalLog(long j, String str, long j2, String str2) {
        this.id = j;
        this.type = str;
        try {
            this.data = new JSONObject(str2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.ent1.LocalLog", "<i", "java/lang/Exception", ProfileManager.VERSION);
        }
        this.versionId = j2;
    }
}
