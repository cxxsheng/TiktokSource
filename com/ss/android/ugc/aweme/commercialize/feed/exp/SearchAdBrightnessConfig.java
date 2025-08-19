package com.ss.android.ugc.aweme.commercialize.feed.exp;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class SearchAdBrightnessConfig {

    @SerializedName("filter_standard")
    public boolean needFilterStandard;

    @SerializedName("restore_delay")
    public long restoreDelay;

    @SerializedName("scale")
    public float scale;

    @SerializedName("scale_adjust")
    public float scaleAdjust;

    @SerializedName("refer")
    public List<String> scenes;

    @SerializedName("start_delay")
    public long startDelay;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.startDelay), Float.valueOf(this.scale), Float.valueOf(this.scaleAdjust), this.scenes, Long.valueOf(this.restoreDelay), Boolean.valueOf(this.needFilterStandard)};
    }

    public final SearchAdBrightnessConfig copy(long j, float f, float f2, List<String> scenes, long j2, boolean z) {
        Intrinsics.checkNotNullParameter(scenes, "scenes");
        return new SearchAdBrightnessConfig(j, f, f2, scenes, j2, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SearchAdBrightnessConfig) {
            return CheckNpe.checkEqual(((SearchAdBrightnessConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SearchAdBrightnessConfig:%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final boolean getNeedFilterStandard() {
        return this.needFilterStandard;
    }

    public final long getRestoreDelay() {
        return this.restoreDelay;
    }

    public final float getScale() {
        return this.scale;
    }

    public final float getScaleAdjust() {
        return this.scaleAdjust;
    }

    public final List<String> getScenes() {
        return this.scenes;
    }

    public final long getStartDelay() {
        return this.startDelay;
    }

    public SearchAdBrightnessConfig() {
        this(-1L, 1.0f, 1.0f, CollectionsKt__CollectionsKt.emptyList(), -1L, false);
    }

    public final void setNeedFilterStandard(boolean z) {
        this.needFilterStandard = z;
    }

    public final void setRestoreDelay(long j) {
        this.restoreDelay = j;
    }

    public final void setScale(float f) {
        this.scale = f;
    }

    public final void setScaleAdjust(float f) {
        this.scaleAdjust = f;
    }

    public final void setStartDelay(long j) {
        this.startDelay = j;
    }

    public final void setScenes(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.scenes = list;
    }

    public SearchAdBrightnessConfig(long j, float f, float f2, List<String> scenes, long j2, boolean z) {
        Intrinsics.checkNotNullParameter(scenes, "scenes");
        this.startDelay = j;
        this.scale = f;
        this.scaleAdjust = f2;
        this.scenes = scenes;
        this.restoreDelay = j2;
        this.needFilterStandard = z;
    }
}
