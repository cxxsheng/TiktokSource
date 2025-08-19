package com.bytedance.android.livesdk.overscroll.config;

import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class OverScrollDecoratorConfig {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final int LIZJ;

    public static final class Builder {
        public boolean LIZ;
        public boolean LIZIZ;
        public int LIZJ;

        public final Builder setEnableRefresh(boolean z) {
            this.LIZIZ = z;
            return this;
        }

        public final Builder setFootViewStyle(int i) {
            this.LIZJ = i;
            return this;
        }

        public final Builder setIsVs(boolean z) {
            this.LIZ = z;
            return this;
        }
    }

    public OverScrollDecoratorConfig(Builder builder) {
        boolean z = builder.LIZ;
        boolean z2 = builder.LIZIZ;
        int i = builder.LIZJ;
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = i;
    }

    @JvmStatic
    public static final OverScrollDecoratorConfig build(Function1<? super Builder, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        Builder builder = new Builder();
        block.invoke(builder);
        return new OverScrollDecoratorConfig(builder);
    }
}
