package com.bytedance.ies.ugc.aweme.classroom.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class LessonUnit implements Serializable {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    @SerializedName("unit_id")
    public final String unitId;

    @SerializedName("version")
    public final Integer version;

    public final LessonUnit copy(String str, Integer num, String str2) {
        return new LessonUnit(str, num, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LessonUnit)) {
            return false;
        }
        LessonUnit lessonUnit = (LessonUnit) obj;
        return Intrinsics.areEqual(this.unitId, lessonUnit.unitId) && Intrinsics.areEqual(this.version, lessonUnit.version) && Intrinsics.areEqual(this.title, lessonUnit.title);
    }

    public int hashCode() {
        String str = this.unitId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.version;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.title;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LessonUnit(unitId=");
        sb.append(this.unitId);
        sb.append(", version=");
        sb.append(this.version);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUnitId() {
        return this.unitId;
    }

    public final Integer getVersion() {
        return this.version;
    }

    public LessonUnit() {
        this("", null, null);
    }

    public LessonUnit(String str, Integer num, String str2) {
        this.unitId = str;
        this.version = num;
        this.title = str2;
    }
}
