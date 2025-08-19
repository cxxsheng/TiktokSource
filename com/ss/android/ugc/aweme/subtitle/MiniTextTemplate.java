package com.ss.android.ugc.aweme.subtitle;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;

/* loaded from: classes24.dex */
public final class MiniTextTemplate implements Serializable {

    @SerializedName("clip")
    public final Clip clip;

    @SerializedName("material")
    public final Material material;

    @SerializedName("move_flag")
    public final String move_flag;

    @SerializedName("resource_texts")
    public final List<String> resource_texts;

    @SerializedName("time_range")
    public final TimeRangeXX time_range;

    private Object[] getObjects() {
        return new Object[]{this.clip, this.material, this.move_flag, this.resource_texts, this.time_range};
    }

    public final MiniTextTemplate copy(Clip clip, Material material, String str, List<String> list, TimeRangeXX timeRangeXX) {
        return new MiniTextTemplate(clip, material, str, list, timeRangeXX);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MiniTextTemplate) {
            return CheckNpe.checkEqual(((MiniTextTemplate) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("MiniTextTemplate:%s,%s,%s,%s,%s", getObjects());
    }

    public final Clip getClip() {
        return this.clip;
    }

    public final Material getMaterial() {
        return this.material;
    }

    public final String getMove_flag() {
        return this.move_flag;
    }

    public final List<String> getResource_texts() {
        return this.resource_texts;
    }

    public final TimeRangeXX getTime_range() {
        return this.time_range;
    }

    public MiniTextTemplate(Clip clip, Material material, String str, List<String> list, TimeRangeXX timeRangeXX) {
        this.clip = clip;
        this.material = material;
        this.move_flag = str;
        this.resource_texts = list;
        this.time_range = timeRangeXX;
    }
}
