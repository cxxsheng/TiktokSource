package com.bytedance.bdp.appbase.cpapi.contextservice.entity;

/* loaded from: classes4.dex */
public final class ForeBackStrategyInfoEntity {
    public static final Companion Companion = new Companion();
    public static final ForeBackStrategyInfoEntity DEFAULT = new ForeBackStrategyInfoEntity(false, false);
    public final boolean LIZ;
    public final boolean LIZIZ;

    public static final class Companion {
    }

    public final boolean getInterceptWhenBackgroundOverLimitTime() {
        return this.LIZ;
    }

    public final boolean getNotBlockWhenBackground() {
        return this.LIZIZ;
    }

    public ForeBackStrategyInfoEntity(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
