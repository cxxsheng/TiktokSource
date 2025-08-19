package com.ss.android.ugc.aweme.account.service;

import X.C801660VQb;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class AvoidRestartData implements Serializable {
    public static final C801660VQb Companion = new C801660VQb();
    public final boolean avoidRestart;
    public final List<String> keepActivities;
    public final boolean keepTopActivity;
    public final boolean recreateMainActivity;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.avoidRestart), this.keepActivities, Boolean.valueOf(this.recreateMainActivity), Boolean.valueOf(this.keepTopActivity)};
    }

    public final AvoidRestartData copy(boolean z, List<String> keepActivities, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(keepActivities, "keepActivities");
        return new AvoidRestartData(z, keepActivities, z2, z3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AvoidRestartData) {
            return CheckNpe.checkEqual(((AvoidRestartData) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("AvoidRestartData:%s,%s,%s,%s", LIZ());
    }

    public final boolean getAvoidRestart() {
        return this.avoidRestart;
    }

    public final List<String> getKeepActivities() {
        return this.keepActivities;
    }

    public final boolean getKeepTopActivity() {
        return this.keepTopActivity;
    }

    public final boolean getRecreateMainActivity() {
        return this.recreateMainActivity;
    }

    public AvoidRestartData() {
        this(false, CollectionsKt__CollectionsKt.emptyList(), false, false);
    }

    public AvoidRestartData(boolean z, List<String> keepActivities, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(keepActivities, "keepActivities");
        this.avoidRestart = z;
        this.keepActivities = keepActivities;
        this.recreateMainActivity = z2;
        this.keepTopActivity = z3;
    }
}
