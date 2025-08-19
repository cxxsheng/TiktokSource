package com.ss.android.ugc.aweme.platform.collect.base.defaults;

import android.widget.ImageView;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS140S0110000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public abstract class BaseIconCollectView extends BaseCollectView {
    public final int LIZ;
    public final int LIZIZ;
    public Boolean LIZJ;
    public final Lazy LIZLLL;

    public abstract ImageView LIZ();

    public /* synthetic */ BaseIconCollectView(Function1 function1) {
        this(R.drawable.__res_0x7f08262a, R.drawable.__res_0x7f08262b, function1, null);
    }

    @Override // X.InterfaceC1340780ksz
    public void setToCollect(boolean z) {
        getRunOnUI().invoke(new ALambdaS140S0110000_28(this, z, 4));
    }

    @Override // X.InterfaceC1340780ksz
    public void setToUnCollect(boolean z) {
        getRunOnUI().invoke(new ALambdaS140S0110000_28(this, z, 5));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseIconCollectView(int i, int i2, Function1 runOnUI, Function1 function1) {
        super(function1, runOnUI);
        Intrinsics.checkNotNullParameter(runOnUI, "runOnUI");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 539));
    }
}
