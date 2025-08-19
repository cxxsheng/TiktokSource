package com.bytedance.ies.ugc.aweme.classroom.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class CourseMaterialInfo implements Serializable {

    @SerializedName("materials_num")
    public final Long materialsNum;

    public final CourseMaterialInfo copy(Long l) {
        return new CourseMaterialInfo(l);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof CourseMaterialInfo) && Intrinsics.areEqual(this.materialsNum, ((CourseMaterialInfo) obj).materialsNum);
    }

    public int hashCode() {
        Long l = this.materialsNum;
        if (l == null) {
            return 0;
        }
        return l.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CourseMaterialInfo(materialsNum=");
        sb.append(this.materialsNum);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long getMaterialsNum() {
        return this.materialsNum;
    }

    public CourseMaterialInfo() {
        this(0L);
    }

    public CourseMaterialInfo(Long l) {
        this.materialsNum = l;
    }
}
