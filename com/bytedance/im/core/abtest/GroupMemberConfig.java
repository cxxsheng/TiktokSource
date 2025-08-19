package com.bytedance.im.core.abtest;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes17.dex */
public final class GroupMemberConfig {

    @SerializedName("enable")
    public final int LIZ;

    @SerializedName("map_max_size")
    public final int LIZIZ;

    @SerializedName("map_min_size")
    public final int LIZJ;

    @SerializedName("list_max_size")
    public final int LIZLLL;

    @SerializedName("list_min_size")
    public final int LJ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof GroupMemberConfig) {
            return CheckNpe.checkEqual(((GroupMemberConfig) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GroupMemberConfig:%s,%s,%s,%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public GroupMemberConfig() {
        this(0, LivePhotoEditExperiments.DEFAULT, 100, 50, 10);
    }

    public GroupMemberConfig(int i, int i2, int i3, int i4, int i5) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
    }
}
