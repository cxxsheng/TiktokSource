package com.ss.android.ugc.aweme.search.abtest.settings;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes17.dex */
public final class SearchVTagSettingsData {

    @SerializedName("tag_max_count")
    public final int LIZ;

    @SerializedName("tag_text_ellipsis_count")
    public final int LIZIZ;

    @SerializedName("fix_play_status_enable")
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SearchVTagSettingsData) {
            return CheckNpe.checkEqual(((SearchVTagSettingsData) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SearchVTagSettingsData:%s,%s,%s", LIZ());
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public final boolean getFixPlayStatusEnable() {
        return this.LIZJ;
    }

    public SearchVTagSettingsData() {
        this(3, 8, true);
    }

    public SearchVTagSettingsData(int i, int i2, boolean z) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = z;
    }
}
