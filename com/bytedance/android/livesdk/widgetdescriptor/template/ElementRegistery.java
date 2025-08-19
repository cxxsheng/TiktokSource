package com.bytedance.android.livesdk.widgetdescriptor.template;

import X.C1567305y8;
import com.bytedance.android.live.core.tetris.template.config.IElementConfig;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ElementRegistery {
    public final C1567305y8 LIZ;
    public final Map<String, Function0<IElementConfig<C1567305y8>>> LIZIZ;

    public ElementRegistery(C1567305y8 layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        this.LIZ = layerContext;
        this.LIZIZ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("media_title", new ALambdaS834S0100000_3(this, 490)), TuplesKt.to("media_count", new ALambdaS834S0100000_3(this, 491)), TuplesKt.to("media_avator", new ALambdaS834S0100000_3(this, 492)), TuplesKt.to("multicam", new ALambdaS834S0100000_3(this, 493)), TuplesKt.to("dynamic_dsl", new ALambdaS834S0100000_3(this, 494)), TuplesKt.to("interactive", new ALambdaS834S0100000_3(this, 495)), TuplesKt.to("public_screen", new ALambdaS834S0100000_3(this, 496)), TuplesKt.to("anchor_avatar", new ALambdaS834S0100000_3(this, 497)), TuplesKt.to("user_rank", new ALambdaS834S0100000_3(this, 498)), TuplesKt.to("full_screen", new ALambdaS834S0100000_3(this, 482)), TuplesKt.to("discovery", new ALambdaS834S0100000_3(this, 483)), TuplesKt.to("more_live", new ALambdaS834S0100000_3(this, 484)), TuplesKt.to("user_count", new ALambdaS834S0100000_3(this, 485)), TuplesKt.to("short_touch", new ALambdaS834S0100000_3(this, 486)), TuplesKt.to("long_touch", new ALambdaS834S0100000_3(this, 487)), TuplesKt.to("banner", new ALambdaS834S0100000_3(this, 488)), TuplesKt.to("enter_anim", new ALambdaS834S0100000_3(this, 489)));
    }
}
