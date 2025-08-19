package com.ss.android.ugc.aweme.usercenter.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class UCNotesInfo implements Serializable {

    @SerializedName("create_time")
    public final Long createTime;

    @SerializedName("duration")
    public final Double duration;

    @SerializedName("has_digged")
    public final boolean hasDigg;

    @SerializedName("item_id")
    public final String itemId;

    @SerializedName("notes_type")
    public final Integer notesType;

    @SerializedName("text")
    public final String text;

    @SerializedName("text_ttl")
    public final Long textTtl;

    @SerializedName("texts")
    public final List<String> texts;

    public final UCNotesInfo copy(String str, String str2, boolean z, Long l, Long l2, Integer num, Double d, List<String> list) {
        return new UCNotesInfo(str, str2, z, l, l2, num, d, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UCNotesInfo)) {
            return false;
        }
        UCNotesInfo uCNotesInfo = (UCNotesInfo) obj;
        return Intrinsics.areEqual(this.itemId, uCNotesInfo.itemId) && Intrinsics.areEqual(this.text, uCNotesInfo.text) && this.hasDigg == uCNotesInfo.hasDigg && Intrinsics.areEqual(this.createTime, uCNotesInfo.createTime) && Intrinsics.areEqual(this.textTtl, uCNotesInfo.textTtl) && Intrinsics.areEqual(this.notesType, uCNotesInfo.notesType) && Intrinsics.areEqual((Object) this.duration, (Object) uCNotesInfo.duration) && Intrinsics.areEqual(this.texts, uCNotesInfo.texts);
    }

    public int hashCode() {
        String str = this.itemId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.text;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.hasDigg ? 1231 : 1237)) * 31;
        Long l = this.createTime;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.textTtl;
        int iHashCode4 = (iHashCode3 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Integer num = this.notesType;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Double d = this.duration;
        int iHashCode6 = (iHashCode5 + (d == null ? 0 : d.hashCode())) * 31;
        List<String> list = this.texts;
        return iHashCode6 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UCNotesInfo(itemId=");
        sb.append(this.itemId);
        sb.append(", text=");
        sb.append(this.text);
        sb.append(", hasDigg=");
        sb.append(this.hasDigg);
        sb.append(", createTime=");
        sb.append(this.createTime);
        sb.append(", textTtl=");
        sb.append(this.textTtl);
        sb.append(", notesType=");
        sb.append(this.notesType);
        sb.append(", duration=");
        sb.append(this.duration);
        sb.append(", texts=");
        sb.append(this.texts);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long getCreateTime() {
        return this.createTime;
    }

    public final Double getDuration() {
        return this.duration;
    }

    public final boolean getHasDigg() {
        return this.hasDigg;
    }

    public final String getItemId() {
        return this.itemId;
    }

    public final Integer getNotesType() {
        return this.notesType;
    }

    public final String getText() {
        return this.text;
    }

    public final Long getTextTtl() {
        return this.textTtl;
    }

    public final List<String> getTexts() {
        return this.texts;
    }

    public UCNotesInfo() {
        this(null, null, false, null, null, null, null, null);
    }

    public UCNotesInfo(String str, String str2, boolean z, Long l, Long l2, Integer num, Double d, List<String> list) {
        this.itemId = str;
        this.text = str2;
        this.hasDigg = z;
        this.createTime = l;
        this.textTtl = l2;
        this.notesType = num;
        this.duration = d;
        this.texts = list;
    }
}
