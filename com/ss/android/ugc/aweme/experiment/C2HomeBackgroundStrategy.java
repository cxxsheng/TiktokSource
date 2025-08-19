package com.ss.android.ugc.aweme.experiment;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class C2HomeBackgroundStrategy {

    @SerializedName("background_reason_black_list")
    public final List<String> backgroundReasonBlackList;

    @SerializedName("background_reason_white_list")
    public final List<String> backgroundReasonWhiteList;

    @SerializedName("background_time")
    public final long backgroundTime;

    @SerializedName("homepage_home_only")
    public final boolean homepageHomeOnly;

    @SerializedName("scroll_to_next_unread_video")
    public final boolean scrollToNextUnreadVideo;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.backgroundTime), this.backgroundReasonWhiteList, this.backgroundReasonBlackList, Boolean.valueOf(this.scrollToNextUnreadVideo), Boolean.valueOf(this.homepageHomeOnly)};
    }

    public final C2HomeBackgroundStrategy copy(long j, List<String> backgroundReasonWhiteList, List<String> backgroundReasonBlackList, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(backgroundReasonWhiteList, "backgroundReasonWhiteList");
        Intrinsics.checkNotNullParameter(backgroundReasonBlackList, "backgroundReasonBlackList");
        return new C2HomeBackgroundStrategy(j, backgroundReasonWhiteList, backgroundReasonBlackList, z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2HomeBackgroundStrategy) {
            return CheckNpe.checkEqual(((C2HomeBackgroundStrategy) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("C2HomeBackgroundStrategy:%s,%s,%s,%s,%s", getObjects());
    }

    public final List<String> getBackgroundReasonBlackList() {
        return this.backgroundReasonBlackList;
    }

    public final List<String> getBackgroundReasonWhiteList() {
        return this.backgroundReasonWhiteList;
    }

    public final long getBackgroundTime() {
        return this.backgroundTime;
    }

    public final boolean getHomepageHomeOnly() {
        return this.homepageHomeOnly;
    }

    public final boolean getScrollToNextUnreadVideo() {
        return this.scrollToNextUnreadVideo;
    }

    public C2HomeBackgroundStrategy() {
        this(60000L, CollectionsKt__CollectionsJVMKt.listOf("all"), CollectionsKt__CollectionsKt.emptyList(), false, false);
    }

    public C2HomeBackgroundStrategy(long j, List<String> backgroundReasonWhiteList, List<String> backgroundReasonBlackList, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(backgroundReasonWhiteList, "backgroundReasonWhiteList");
        Intrinsics.checkNotNullParameter(backgroundReasonBlackList, "backgroundReasonBlackList");
        this.backgroundTime = j;
        this.backgroundReasonWhiteList = backgroundReasonWhiteList;
        this.backgroundReasonBlackList = backgroundReasonBlackList;
        this.scrollToNextUnreadVideo = z;
        this.homepageHomeOnly = z2;
    }
}
