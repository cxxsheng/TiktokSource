package com.ss.android.ugc.aweme.basic.experiment;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes13.dex */
public final class TopToolConfig {

    @SerializedName("move_city_entrance")
    public final boolean moveCityEntrance;

    @SerializedName("page_group_enable")
    public final boolean pageGrouponEnable;

    @SerializedName("top_tools")
    public final boolean topTools;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.topTools), Boolean.valueOf(this.moveCityEntrance), Boolean.valueOf(this.pageGrouponEnable)};
    }

    public final TopToolConfig copy(boolean z, boolean z2, boolean z3) {
        return new TopToolConfig(z, z2, z3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TopToolConfig) {
            return CheckNpe.checkEqual(((TopToolConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("TopToolConfig:%s,%s,%s", getObjects());
    }

    public final boolean getMoveCityEntrance() {
        return this.moveCityEntrance;
    }

    public final boolean getPageGrouponEnable() {
        return this.pageGrouponEnable;
    }

    public final boolean getTopTools() {
        return this.topTools;
    }

    public TopToolConfig() {
        this(false, false, false);
    }

    public TopToolConfig(boolean z, boolean z2, boolean z3) {
        this.topTools = z;
        this.moveCityEntrance = z2;
        this.pageGrouponEnable = z3;
    }
}
