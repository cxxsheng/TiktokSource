package com.bytedance.ies.ugc.aweme.slides.minidetail.widget;

import X.InterfaceC1075480dz5;
import android.content.Context;
import android.util.Size;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class ContainerSizeCalculator implements InterfaceC1075480dz5 {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 167));

    @Override // X.InterfaceC1075480dz5
    public final Size LIZ(Context context, Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(context, "context");
        return ((InterfaceC1075480dz5) this.LIZ.getValue()).LIZ(context, aweme);
    }
}
