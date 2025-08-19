package com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.data;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class NearbyFeedLifeRankBeans {
    public final List<NearbyFeedLifeRankBean> beans;

    private Object[] getObjects() {
        return new Object[]{this.beans};
    }

    public final NearbyFeedLifeRankBeans copy(List<NearbyFeedLifeRankBean> beans) {
        Intrinsics.checkNotNullParameter(beans, "beans");
        return new NearbyFeedLifeRankBeans(beans);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NearbyFeedLifeRankBeans) {
            return CheckNpe.checkEqual(((NearbyFeedLifeRankBeans) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("NearbyFeedLifeRankBeans:%s", getObjects());
    }

    public final List<NearbyFeedLifeRankBean> getBeans() {
        return this.beans;
    }

    public NearbyFeedLifeRankBeans() {
        this(CollectionsKt__CollectionsKt.emptyList());
    }

    public NearbyFeedLifeRankBeans(List<NearbyFeedLifeRankBean> beans) {
        Intrinsics.checkNotNullParameter(beans, "beans");
        this.beans = beans;
    }
}
