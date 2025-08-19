package com.ss.android.ugc.aweme.c2page.common.newarchitecture.config;

import X.C1B8E;
import X.C1B8F;
import com.ss.android.ugc.aweme.c2page.common.C2Scene;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.page.PageStyleConfig;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class PageConfig {
    public final PageStyleConfig LIZ;
    public final C1B8F LIZIZ;

    public PageConfig() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PageConfig) {
            return CheckNpe.checkEqual(((PageConfig) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PageConfig:%s,%s", LIZ());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PageConfig(int i) {
        int i2 = 0;
        this(new PageStyleConfig(i2), new C1B8F(i2));
    }

    public static final class Builder {
        public final C2Scene LIZ;
        public Function1<? super PageStyleConfig.Builder, Unit> LIZIZ;
        public Function1<? super C1B8E, Unit> LIZJ;

        public Builder(C2Scene scene) {
            Intrinsics.checkNotNullParameter(scene, "scene");
            this.LIZ = scene;
            this.LIZIZ = AFLambdaS405S0000000_46.get$arr$(82);
            this.LIZJ = AFLambdaS405S0000000_46.get$arr$(81);
        }
    }

    public PageConfig(PageStyleConfig styleConfig, C1B8F abilityConfig) {
        Intrinsics.checkNotNullParameter(styleConfig, "styleConfig");
        Intrinsics.checkNotNullParameter(abilityConfig, "abilityConfig");
        this.LIZ = styleConfig;
        this.LIZIZ = abilityConfig;
    }
}
