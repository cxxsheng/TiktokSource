package com.ss.android.ugc.aweme.mix.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRoute;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class MixPageConfig {
    public final Function1<SmartRoute, Unit> LIZ;
    public final boolean LIZIZ;
    public final int LIZJ;

    public MixPageConfig() {
        this(null, false, 0, 7, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MixPageConfig)) {
            return false;
        }
        MixPageConfig mixPageConfig = (MixPageConfig) obj;
        return Intrinsics.areEqual(this.LIZ, mixPageConfig.LIZ) && this.LIZIZ == mixPageConfig.LIZIZ && this.LIZJ == mixPageConfig.LIZJ;
    }

    public final int hashCode() {
        Function1<SmartRoute, Unit> function1 = this.LIZ;
        return ((((function1 == null ? 0 : function1.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MixPageConfig(customBlock=");
        sb.append(this.LIZ);
        sb.append(", continuePlay=");
        sb.append(this.LIZIZ);
        sb.append(", openForResultCode=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public MixPageConfig(Function1 function1, boolean z, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        function1 = (i2 & 1) != 0 ? null : function1;
        z = (i2 & 2) != 0 ? false : z;
        i = (i2 & 4) != 0 ? Integer.MIN_VALUE : i;
        this.LIZ = function1;
        this.LIZIZ = z;
        this.LIZJ = i;
    }
}
