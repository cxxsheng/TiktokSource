package com.ss.android.ugc.aweme.feed.older_guide;

import X.C2269551Dle;
import X.C2269641Dln;
import X.C2269651Dlo;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class OlderGuideSetting {

    @SerializedName("guide_priority")
    public final List<OlderGuideConfig> guideConfigs;

    @SerializedName("guide_interval")
    public final long guideDuration;

    @SerializedName("guide_hopper")
    public final List<String> guideHopper;

    @SerializedName("comment_breath_animation_count")
    public final int spinGuideCount;

    @SerializedName("comment_breath_animation_interval")
    public final int spinGuideInterval;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.guideDuration), this.guideConfigs, Integer.valueOf(this.spinGuideCount), Integer.valueOf(this.spinGuideInterval), this.guideHopper};
    }

    public final OlderGuideSetting copy(long j, List<OlderGuideConfig> guideConfigs, int i, int i2, List<String> guideHopper) {
        Intrinsics.checkNotNullParameter(guideConfigs, "guideConfigs");
        Intrinsics.checkNotNullParameter(guideHopper, "guideHopper");
        return new OlderGuideSetting(j, guideConfigs, i, i2, guideHopper);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OlderGuideSetting) {
            return CheckNpe.checkEqual(((OlderGuideSetting) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("OlderGuideSetting:%s,%s,%s,%s,%s", getObjects());
    }

    public final List<OlderGuideConfig> getGuideConfigs() {
        return this.guideConfigs;
    }

    public final long getGuideDuration() {
        return this.guideDuration;
    }

    public final List<String> getGuideHopper() {
        return this.guideHopper;
    }

    public final int getSpinGuideCount() {
        return this.spinGuideCount;
    }

    public final int getSpinGuideInterval() {
        return this.spinGuideInterval;
    }

    public OlderGuideSetting() {
        this(86400L, C2269551Dle.LIZ, 7, 5, CollectionsKt__CollectionsKt.emptyList());
    }

    public final List<OlderGuideConfig> getGuidePriorities() {
        List<OlderGuideConfig> listListOf;
        List<OlderGuideConfig> listListOf2;
        C2269641Dln.LIZ.getClass();
        if (C2269641Dln.LIZ() != 0) {
            Iterator<T> it = this.guideConfigs.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((OlderGuideConfig) next).type(), "COMMENT")) {
                    if (next != null && (listListOf2 = CollectionsKt__CollectionsJVMKt.listOf(next)) != null) {
                        return listListOf2;
                    }
                }
            }
            return C2269551Dle.LIZIZ;
        }
        C2269651Dlo.LIZ.getClass();
        if (C2269651Dlo.LIZ() != 0) {
            Iterator<T> it2 = this.guideConfigs.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                if (Intrinsics.areEqual(((OlderGuideConfig) next2).type(), "PROFILE")) {
                    if (next2 != null && (listListOf = CollectionsKt__CollectionsJVMKt.listOf(next2)) != null) {
                        return listListOf;
                    }
                }
            }
            return C2269551Dle.LIZIZ;
        }
        if (Intrinsics.areEqual(this.guideConfigs, C2269551Dle.LIZ)) {
            return C2269551Dle.LIZIZ;
        }
        return this.guideConfigs;
    }

    public OlderGuideSetting(long j, List<OlderGuideConfig> guideConfigs, int i, int i2, List<String> guideHopper) {
        Intrinsics.checkNotNullParameter(guideConfigs, "guideConfigs");
        Intrinsics.checkNotNullParameter(guideHopper, "guideHopper");
        this.guideDuration = j;
        this.guideConfigs = guideConfigs;
        this.spinGuideCount = i;
        this.spinGuideInterval = i2;
        this.guideHopper = guideHopper;
    }
}
