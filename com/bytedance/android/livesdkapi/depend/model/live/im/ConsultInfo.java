package com.bytedance.android.livesdkapi.depend.model.live.im;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.data.IndustryServiceInfo.ConsultInfo")
/* loaded from: classes51.dex */
public class ConsultInfo {

    @SerializedName("biz_info")
    public String info;

    @SerializedName("consult_role")
    public int roles;

    public String getInfo() {
        return this.info;
    }

    public int getRoles() {
        return this.roles;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ConsultInfo{info='");
        sb.append(this.info);
        sb.append('\'');
        sb.append(", roles=");
        sb.append(this.roles);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setInfo(String str) {
        this.info = str;
    }

    public void setRoles(int i) {
        this.roles = i;
    }
}
