package com.bytedance.android.livesdk.widgetdescriptor.template.utils;

import com.bytedance.android.livesdkapi.depend.model.live.Room;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS528S0200000_3;

/* loaded from: classes34.dex */
public final class TemplateDataOperator {
    public final boolean LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;

    public TemplateDataOperator(Room room, boolean z) {
        this.LIZ = z;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS528S0200000_3(room, this, 38));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS528S0200000_3(room, this, 37));
    }
}
