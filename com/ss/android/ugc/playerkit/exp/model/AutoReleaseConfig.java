package com.ss.android.ugc.playerkit.exp.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class AutoReleaseConfig {

    @SerializedName("rules")
    public final List<AutoReleaseRule> autoReleaseRules;

    @SerializedName("subtag")
    public final String subtag;

    @SerializedName("tag")
    public final String tag;

    private Object[] getObjects() {
        return new Object[]{this.tag, this.subtag, this.autoReleaseRules};
    }

    public final AutoReleaseConfig copy(String tag, String subtag, List<AutoReleaseRule> autoReleaseRules) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(subtag, "subtag");
        Intrinsics.checkNotNullParameter(autoReleaseRules, "autoReleaseRules");
        return new AutoReleaseConfig(tag, subtag, autoReleaseRules);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AutoReleaseConfig) {
            return CheckNpe.checkEqual(((AutoReleaseConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("AutoReleaseConfig:%s,%s,%s", getObjects());
    }

    public final List<AutoReleaseRule> getAutoReleaseRules() {
        return this.autoReleaseRules;
    }

    public final String getSubtag() {
        return this.subtag;
    }

    public final String getTag() {
        return this.tag;
    }

    public AutoReleaseConfig() {
        this("", "", CollectionsKt__CollectionsKt.emptyList());
    }

    public AutoReleaseConfig(String tag, String subtag, List<AutoReleaseRule> autoReleaseRules) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(subtag, "subtag");
        Intrinsics.checkNotNullParameter(autoReleaseRules, "autoReleaseRules");
        this.tag = tag;
        this.subtag = subtag;
        this.autoReleaseRules = autoReleaseRules;
    }
}
