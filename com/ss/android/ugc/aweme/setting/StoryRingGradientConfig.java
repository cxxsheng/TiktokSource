package com.ss.android.ugc.aweme.setting;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class StoryRingGradientConfig {

    @SerializedName("angle")
    public final int angle;

    @SerializedName("color")
    public final String color;

    @SerializedName("colors")
    public final List<String> colors;

    @SerializedName("locations")
    public final List<Double> locations;

    private Object[] getObjects() {
        return new Object[]{this.colors, this.locations, Integer.valueOf(this.angle), this.color};
    }

    public final StoryRingGradientConfig copy(List<String> colors, List<Double> locations, int i, String color) {
        Intrinsics.checkNotNullParameter(colors, "colors");
        Intrinsics.checkNotNullParameter(locations, "locations");
        Intrinsics.checkNotNullParameter(color, "color");
        return new StoryRingGradientConfig(colors, locations, i, color);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof StoryRingGradientConfig) {
            return CheckNpe.checkEqual(((StoryRingGradientConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("StoryRingGradientConfig:%s,%s,%s,%s", getObjects());
    }

    public final int getAngle() {
        return this.angle;
    }

    public final String getColor() {
        return this.color;
    }

    public final List<String> getColors() {
        return this.colors;
    }

    public final List<Double> getLocations() {
        return this.locations;
    }

    public StoryRingGradientConfig() {
        this(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"#9159FF", "#FF2983", "#FF2121", "#FFC400"}), CollectionsKt__CollectionsKt.listOf((Object[]) new Double[]{Double.valueOf(0.1181d), Double.valueOf(0.3339d), Double.valueOf(0.667d), Double.valueOf(0.8858d)}), 135, "#FF1764");
    }

    public StoryRingGradientConfig(List<String> colors, List<Double> locations, int i, String color) {
        Intrinsics.checkNotNullParameter(colors, "colors");
        Intrinsics.checkNotNullParameter(locations, "locations");
        Intrinsics.checkNotNullParameter(color, "color");
        this.colors = colors;
        this.locations = locations;
        this.angle = i;
        this.color = color;
    }
}
