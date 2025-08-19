package com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.utils;

import X.C1002310c54;
import X.C1004110c7y;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class MobCardPicLoadHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(355));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(354));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(353));

    public static void LIZ(C1004110c7y c1004110c7y) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("card_type", c1004110c7y.LIZ.getValue());
        eventMapBuilderNewBuilder.appendParam("succeed", c1004110c7y.LJI);
        eventMapBuilderNewBuilder.appendParam("load_time", c1004110c7y.LJ);
        eventMapBuilderNewBuilder.appendParam("category", c1004110c7y.LIZLLL.getValue());
        eventMapBuilderNewBuilder.appendParam("from", c1004110c7y.LJII);
        eventMapBuilderNewBuilder.appendParam("dur_card_show", c1004110c7y.LJFF);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("nearby_card_img_monitor", mapBuilder);
    }
}
