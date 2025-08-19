package com.ss.android.ugc.aweme.c2page.impl.newarchitecture.mob;

import X.C1BB4;
import X.C1BBI;
import X.C2018607oj;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.card.CardConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS941S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class MobEvents {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(EventMapBuilder builder, C1BBI c1bbi) {
        C1BB4 c1bb4;
        C2018607oj c2018607oj;
        Function2<String, Function2<? super String, ? super String, Unit>, Unit> function2;
        Intrinsics.checkNotNullParameter(builder, "builder");
        if (c1bbi == null) {
            return;
        }
        String str = c1bbi.LIZJ;
        CardConfig cardConfig = c1bbi.LIZIZ;
        if (cardConfig != null && (c1bb4 = cardConfig.LJIIL) != null && (c2018607oj = c1bb4.LIZJ) != null && (function2 = c2018607oj.LIZ) != null) {
            function2.invoke(str, new ALambdaS941S0100000_4(builder, 19));
        }
    }
}
