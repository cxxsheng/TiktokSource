package com.ss.android.ugc.aweme.filter.repository.internal.filterbox;

import X.InterfaceC1368210lbE;
import X.InterfaceC1368990lcU;
import X.InterfaceC1369000lcV;
import X.InterfaceC414080G5j;
import Y.AFunctionS462S0100000_29;
import io.reactivex.Single;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class DefaultFilterBoxRepository implements InterfaceC1369000lcV {
    public final InterfaceC414080G5j LIZ;
    public final InterfaceC1368210lbE LIZIZ;

    @Override // X.InterfaceC1369000lcV
    public final Single<InterfaceC1368990lcU> edit() {
        Single<InterfaceC1368990lcU> map = this.LIZ.request().firstOrError().map(new AFunctionS462S0100000_29((Function1) new ALambdaS913S0100000_29(this, 339), 10));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    public DefaultFilterBoxRepository(EffectPlatformFilterBoxDataSource filterBoxDataSource, InterfaceC1368210lbE filterRepository) {
        Intrinsics.checkNotNullParameter(filterBoxDataSource, "filterBoxDataSource");
        Intrinsics.checkNotNullParameter(filterRepository, "filterRepository");
        this.LIZ = filterBoxDataSource;
        this.LIZIZ = filterRepository;
    }
}
