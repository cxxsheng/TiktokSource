package com.ss.android.ugc.aweme.playlet.cinema.component;

import X.C1B1F;
import X.C1B1H;
import X.C1B1I;
import com.ss.android.ugc.aweme.playlet.cinema.component.base.IPlayletCinemaComponentFactory;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SkyViewComponentFactory implements IPlayletCinemaComponentFactory {
    public static SkyViewComponentFactory LIZIZ() {
        return new SkyViewComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.playlet.cinema.component.base.IPlayletCinemaComponentFactory
    public final C1B1I LIZ(C1B1H context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C1B1F(context);
    }
}
