package com.ss.android.ugc.gamora.editor.text.content;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class InteractInfo implements Serializable {

    @SerializedName("end")
    public int end;

    @SerializedName("id")
    public String id;

    @SerializedName("name")
    public String name;

    @SerializedName("start")
    public int start;

    @SerializedName("type")
    public int type;

    @SerializedName("uid")
    public String uid;

    public final InteractInfo copy(int i, int i2, int i3, String str, String str2, String str3) {
        return new InteractInfo(i, i2, i3, str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InteractInfo)) {
            return false;
        }
        InteractInfo interactInfo = (InteractInfo) obj;
        return this.start == interactInfo.start && this.end == interactInfo.end && this.type == interactInfo.type && Intrinsics.areEqual(this.name, interactInfo.name) && Intrinsics.areEqual(this.id, interactInfo.id) && Intrinsics.areEqual(this.uid, interactInfo.uid);
    }

    public int hashCode() {
        int i = ((((this.start * 31) + this.end) * 31) + this.type) * 31;
        String str = this.name;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.id;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.uid;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InteractInfo(start=");
        sb.append(this.start);
        sb.append(", end=");
        sb.append(this.end);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", name=");
        sb.append(this.name);
        sb.append(", id=");
        sb.append(this.id);
        sb.append(", uid=");
        sb.append(this.uid);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getEnd() {
        return this.end;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final int getStart() {
        return this.start;
    }

    public final int getType() {
        return this.type;
    }

    public final String getUid() {
        return this.uid;
    }

    public InteractInfo() {
        this(0, 0, 0, "", "", "");
    }

    public final void setEnd(int i) {
        this.end = i;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setStart(int i) {
        this.start = i;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public final void setUid(String str) {
        this.uid = str;
    }

    public InteractInfo(int i, int i2, int i3, String str, String str2, String str3) {
        this.start = i;
        this.end = i2;
        this.type = i3;
        this.name = str;
        this.id = str2;
        this.uid = str3;
    }
}
