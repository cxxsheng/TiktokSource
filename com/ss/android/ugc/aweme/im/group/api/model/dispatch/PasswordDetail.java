package com.ss.android.ugc.aweme.im.group.api.model.dispatch;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class PasswordDetail implements Serializable {

    @SerializedName("aid")
    public String aid;

    @SerializedName("desc")
    public String desc;

    @SerializedName("expireIntervalMs")
    public Long expireIntervalMs;

    @SerializedName("localUpdateTimeMs")
    public Long localUpdateTimeMs;

    @SerializedName("token")
    public String token;

    @SerializedName("type")
    public Integer type;

    public final String getAid() {
        return this.aid;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final Long getExpireIntervalMs() {
        return this.expireIntervalMs;
    }

    public final Long getLocalUpdateTimeMs() {
        return this.localUpdateTimeMs;
    }

    public final String getToken() {
        return this.token;
    }

    public final Integer getType() {
        return this.type;
    }

    public PasswordDetail() {
        this.type = 0;
        this.token = "";
        this.desc = "";
        this.expireIntervalMs = 0L;
        this.aid = "";
        this.localUpdateTimeMs = 0L;
    }

    public String toString() {
        long jLongValue;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("the aid is ");
        String str = this.aid;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        sb.append(str);
        sb.append(" the desc is ");
        String str3 = this.desc;
        if (str3 == null) {
            str3 = "";
        }
        sb.append(str3);
        sb.append(" the token is ");
        String str4 = this.token;
        if (str4 != null) {
            str2 = str4;
        }
        sb.append(str2);
        sb.append(" the expireIntervalMs ");
        Long l = this.expireIntervalMs;
        long jLongValue2 = 0;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        sb.append(jLongValue);
        sb.append(" the localUpdateTimeMs ");
        Long l2 = this.localUpdateTimeMs;
        if (l2 != null) {
            jLongValue2 = l2.longValue();
        }
        sb.append(jLongValue2);
        return StringBuilderCache.release(sb);
    }

    public final void setAid(String str) {
        this.aid = str;
    }

    public final void setDesc(String str) {
        this.desc = str;
    }

    public final void setExpireIntervalMs(Long l) {
        this.expireIntervalMs = l;
    }

    public final void setLocalUpdateTimeMs(Long l) {
        this.localUpdateTimeMs = l;
    }

    public final void setToken(String str) {
        this.token = str;
    }

    public final void setType(Integer num) {
        this.type = num;
    }

    public PasswordDetail(int i, String token, String desc, long j, String str, long j2) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(desc, "desc");
        this.type = 0;
        this.token = "";
        this.desc = "";
        this.expireIntervalMs = 0L;
        this.aid = "";
        this.localUpdateTimeMs = 0L;
        this.type = Integer.valueOf(i);
        this.token = token;
        this.desc = desc;
        this.expireIntervalMs = Long.valueOf(j);
        this.aid = str;
        this.localUpdateTimeMs = Long.valueOf(j2);
    }
}
