package com.ss.android.ugc.aweme.basic.experiment;

import X.C547560LSt;
import X.C784210Uim;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class SubPageConfig {
    public static final C784210Uim Companion = new Object() { // from class: X.0Uim
    };

    @SerializedName("delay_time")
    public final long delayTime;

    @SerializedName("page_type_list")
    public final List<String> pageList;

    public final SubPageConfig copy(List<String> list, long j) {
        return new SubPageConfig(list, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SubPageConfig)) {
            return false;
        }
        SubPageConfig subPageConfig = (SubPageConfig) obj;
        return Intrinsics.areEqual(this.pageList, subPageConfig.pageList) && this.delayTime == subPageConfig.delayTime;
    }

    public int hashCode() {
        List<String> list = this.pageList;
        int iHashCode = list == null ? 0 : list.hashCode();
        long j = this.delayTime;
        return (iHashCode * 31) + ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SubPageConfig(pageList=");
        sb.append(this.pageList);
        sb.append(", delayTime=");
        sb.append(this.delayTime);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long getDelayTime() {
        return this.delayTime;
    }

    public final List<String> getPageList() {
        return this.pageList;
    }

    public SubPageConfig() {
        this(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{ProfileManager.VERSION, "2"}), 200L);
    }

    public final long getDelayTime(String subPageType) {
        Intrinsics.checkNotNullParameter(subPageType, "subPageType");
        if (needDelay(subPageType)) {
            return this.delayTime;
        }
        return 0L;
    }

    public final boolean needDelay(String subPageType) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(subPageType, "subPageType");
        List<String> list = this.pageList;
        if (list != null) {
            boolValueOf = Boolean.valueOf(list.contains(subPageType));
        } else {
            boolValueOf = null;
        }
        return C547560LSt.LIZLLL(boolValueOf, false);
    }

    public SubPageConfig(List<String> list, long j) {
        this.pageList = list;
        this.delayTime = j;
    }
}
