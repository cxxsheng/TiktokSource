package com.ss.android.ugc.aweme.search.abtest.experiment;

import X.C1IUN;
import android.app.Activity;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.DetailFeedManager;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.lang.ref.WeakReference;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchFeedbackDislikeData {

    @SerializedName("scene_trigger_in")
    public final boolean LIZ;

    @SerializedName("scene_trigger_out")
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SearchFeedbackDislikeData) {
            return CheckNpe.checkEqual(((SearchFeedbackDislikeData) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SearchFeedbackDislikeData:%s,%s", LIZ());
    }

    public final boolean isSceneTriggerIn() {
        return this.LIZ;
    }

    public final boolean isSceneTriggerOut() {
        return this.LIZIZ;
    }

    public SearchFeedbackDislikeData() {
        this(false, false);
    }

    public final boolean isOpen() {
        if (!this.LIZ && !this.LIZIZ) {
            return false;
        }
        return true;
    }

    public final boolean canDeleteInCurrentAty() {
        String simpleName;
        Activity activity;
        String simpleName2 = ActivityStack.getTopActivity().getClass().getSimpleName();
        WeakReference<Activity> weakReferenceQ = C1IUN.LIZJ.Q();
        if (weakReferenceQ != null && (activity = weakReferenceQ.get()) != null) {
            simpleName = activity.getClass().getSimpleName();
        } else {
            simpleName = null;
        }
        if (!Intrinsics.areEqual(simpleName2, simpleName)) {
            DetailFeedManager.LIZ.getClass();
            if (!Intrinsics.areEqual(simpleName2, DetailFeedManager.LIZ().getSingleTaskDetailActivity().getSuperclass().getSimpleName()) && !Intrinsics.areEqual(simpleName2, "HotSpotDetailActivity") && !Intrinsics.areEqual(simpleName2, "MixVideoPlayActivity")) {
                return false;
            }
            return true;
        }
        return true;
    }

    public SearchFeedbackDislikeData(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
