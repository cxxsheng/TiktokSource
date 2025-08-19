package com.bytedance.android.shopping.anchorv4.dto.base;

import com.bytedance.memoryx.StringBuilderCache;
import com.coremedia.iso.boxes.MetaBox;
import com.google.gson.annotations.SerializedName;
import com.google.gson.internal.LinkedTreeMap;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ShowEvent implements Serializable {

    @SerializedName("btm_id")
    public final String btmId;

    @SerializedName("event_name")
    public final String eventName;

    @SerializedName("id")
    public final String id;

    @SerializedName(MetaBox.TYPE)
    public final LinkedTreeMap<String, Object> meta;

    public final ShowEvent copy(String str, String str2, LinkedTreeMap<String, Object> linkedTreeMap, String str3) {
        return new ShowEvent(str, str2, linkedTreeMap, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShowEvent)) {
            return false;
        }
        ShowEvent showEvent = (ShowEvent) obj;
        return Intrinsics.areEqual(this.id, showEvent.id) && Intrinsics.areEqual(this.eventName, showEvent.eventName) && Intrinsics.areEqual(this.meta, showEvent.meta) && Intrinsics.areEqual(this.btmId, showEvent.btmId);
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.eventName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        LinkedTreeMap<String, Object> linkedTreeMap = this.meta;
        int iHashCode3 = (iHashCode2 + (linkedTreeMap == null ? 0 : linkedTreeMap.hashCode())) * 31;
        String str3 = this.btmId;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShowEvent(id=");
        sb.append(this.id);
        sb.append(", eventName=");
        sb.append(this.eventName);
        sb.append(", meta=");
        sb.append(this.meta);
        sb.append(", btmId=");
        sb.append(this.btmId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBtmId() {
        return this.btmId;
    }

    public final String getEventName() {
        return this.eventName;
    }

    public final String getId() {
        return this.id;
    }

    public final LinkedTreeMap<String, Object> getMeta() {
        return this.meta;
    }

    public ShowEvent() {
        this(null, null, null, null);
    }

    public ShowEvent(String str, String str2, LinkedTreeMap<String, Object> linkedTreeMap, String str3) {
        this.id = str;
        this.eventName = str2;
        this.meta = linkedTreeMap;
        this.btmId = str3;
    }
}
