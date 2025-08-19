package com.ss.android.ugc.aweme.views;

import X.AbstractC425590Gfi;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS847S0100000_16;

/* loaded from: classes9.dex */
public abstract class BaseRecordToolbarPrompt extends AbstractC425590Gfi {
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1102));

    public abstract String LJ();

    public abstract String LJFF();

    public final boolean LIZLLL() {
        return !((Keva) this.LIZIZ.getValue()).getBoolean(LJ(), false);
    }

    public final void LJI() {
        ((Keva) this.LIZIZ.getValue()).storeBoolean(LJ(), true);
    }
}
