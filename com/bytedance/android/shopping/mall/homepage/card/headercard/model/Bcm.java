package com.bytedance.android.shopping.mall.homepage.card.headercard.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class Bcm {

    @SerializedName("bcm_em")
    public final String bcmEm;

    @SerializedName("bcm_em_id")
    public final String bcmEmId;

    @SerializedName("em_data")
    public final Object emData;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final Map<String, Object> extra;

    public final Bcm copy(String str, String str2, Object obj, Map<String, ? extends Object> map) {
        return new Bcm(str, str2, obj, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Bcm)) {
            return false;
        }
        Bcm bcm = (Bcm) obj;
        return Intrinsics.areEqual(this.bcmEmId, bcm.bcmEmId) && Intrinsics.areEqual(this.bcmEm, bcm.bcmEm) && Intrinsics.areEqual(this.emData, bcm.emData) && Intrinsics.areEqual(this.extra, bcm.extra);
    }

    public int hashCode() {
        String str = this.bcmEmId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.bcmEm;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Object obj = this.emData;
        int iHashCode3 = (iHashCode2 + (obj == null ? 0 : obj.hashCode())) * 31;
        Map<String, Object> map = this.extra;
        return iHashCode3 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Bcm(bcmEmId=");
        sb.append(this.bcmEmId);
        sb.append(", bcmEm=");
        sb.append(this.bcmEm);
        sb.append(", emData=");
        sb.append(this.emData);
        sb.append(", extra=");
        sb.append(this.extra);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBcmEm() {
        return this.bcmEm;
    }

    public final String getBcmEmId() {
        return this.bcmEmId;
    }

    public final Object getEmData() {
        return this.emData;
    }

    public final Map<String, Object> getExtra() {
        return this.extra;
    }

    public Bcm() {
        this(null, null, null, null);
    }

    public final Map<String, Object> getBcmMap() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str = this.bcmEmId;
        if (str != null && str.length() != 0) {
            linkedHashMap.put("bcm_em_id", this.bcmEmId);
        }
        String str2 = this.bcmEm;
        if (str2 != null && str2.length() != 0) {
            linkedHashMap.put("bcm_em", this.bcmEm);
        }
        Object obj = this.emData;
        if (obj != null) {
            linkedHashMap.put("em_data", obj);
        }
        Map<String, Object> map = this.extra;
        if (map != null) {
            linkedHashMap.put(MiPushMessage.KEY_EXTRA, map);
        }
        return linkedHashMap;
    }

    public Bcm(String str, String str2, Object obj, Map<String, ? extends Object> map) {
        this.bcmEmId = str;
        this.bcmEm = str2;
        this.emData = obj;
        this.extra = map;
    }
}
