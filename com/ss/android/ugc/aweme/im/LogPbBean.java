package com.ss.android.ugc.aweme.im;

import com.google.gson.annotations.SerializedName;
import com.google.gson.internal.LinkedTreeMap;
import com.squareup.wire.ProtoAdapter;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes33.dex */
public class LogPbBean implements Serializable {
    public static final ProtoAdapter<LogPbBean> ADAPTER = new ProtobufLogPbStructV2Adapter();

    @SerializedName("impr_id")
    public String imprId;

    @SerializedName("log_extra")
    public Map<String, Object> logExtra;

    public Map getExtra() {
        return this.logExtra;
    }

    public String getImprId() {
        return this.imprId;
    }

    public Map logPbToMap() {
        LinkedTreeMap linkedTreeMap = new LinkedTreeMap();
        linkedTreeMap.put("impr_id", this.imprId);
        linkedTreeMap.put("log_extra", this.logExtra);
        return linkedTreeMap;
    }

    public void setExtra(Map map) {
        this.logExtra = map;
    }

    public void setImprId(String str) {
        this.imprId = str;
    }
}
