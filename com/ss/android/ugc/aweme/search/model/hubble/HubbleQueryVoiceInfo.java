package com.ss.android.ugc.aweme.search.model.hubble;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class HubbleQueryVoiceInfo implements Serializable {

    @SerializedName("vos_duration")
    public int vosDuration;

    @SerializedName("vos_id")
    public String vosId;

    @SerializedName("vos_touch_type")
    public String vosTouchType;

    public final HubbleQueryVoiceInfo copy(String str, int i, String str2) {
        return new HubbleQueryVoiceInfo(str, i, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HubbleQueryVoiceInfo)) {
            return false;
        }
        HubbleQueryVoiceInfo hubbleQueryVoiceInfo = (HubbleQueryVoiceInfo) obj;
        return Intrinsics.areEqual(this.vosId, hubbleQueryVoiceInfo.vosId) && this.vosDuration == hubbleQueryVoiceInfo.vosDuration && Intrinsics.areEqual(this.vosTouchType, hubbleQueryVoiceInfo.vosTouchType);
    }

    public int hashCode() {
        String str = this.vosId;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.vosDuration) * 31;
        String str2 = this.vosTouchType;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HubbleQueryVoiceInfo(vosId=");
        sb.append(this.vosId);
        sb.append(", vosDuration=");
        sb.append(this.vosDuration);
        sb.append(", vosTouchType=");
        sb.append(this.vosTouchType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getVosDuration() {
        return this.vosDuration;
    }

    public final String getVosId() {
        return this.vosId;
    }

    public final String getVosTouchType() {
        return this.vosTouchType;
    }

    public HubbleQueryVoiceInfo() {
        this(null, 0, null);
    }

    public final void setVosDuration(int i) {
        this.vosDuration = i;
    }

    public final void setVosId(String str) {
        this.vosId = str;
    }

    public final void setVosTouchType(String str) {
        this.vosTouchType = str;
    }

    public HubbleQueryVoiceInfo(String str, int i, String str2) {
        this.vosId = str;
        this.vosDuration = i;
        this.vosTouchType = str2;
    }
}
