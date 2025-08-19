package com.ss.android.ugc.aweme.trends.model;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flashmob.detail.FlashMobItem;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TrendsDetailAwemeModel {
    public final FlashMobItem LIZ;
    public final String LIZIZ;
    public final Lazy LIZJ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TrendsDetailAwemeModel:%s", this.LIZ);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TrendsDetailAwemeModel)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((TrendsDetailAwemeModel) obj).LIZ}, new Object[]{this.LIZ});
    }

    public TrendsDetailAwemeModel(FlashMobItem flashMobItem) {
        String str;
        Intrinsics.checkNotNullParameter(flashMobItem, "flashMobItem");
        this.LIZ = flashMobItem;
        Aweme aweme = flashMobItem.getAweme();
        if (aweme != null) {
            str = aweme.trendsEventTrack;
        } else {
            str = null;
        }
        this.LIZIZ = str;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 991));
    }
}
