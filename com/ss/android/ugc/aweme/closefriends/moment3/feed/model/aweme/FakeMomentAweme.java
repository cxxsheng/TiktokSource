package com.ss.android.ugc.aweme.closefriends.moment3.feed.model.aweme;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;

/* loaded from: classes24.dex */
public abstract class FakeMomentAweme {
    public static final /* synthetic */ int LIZIZ = 0;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 172));

    public abstract String LJJ();

    public abstract void LJJI(Aweme aweme);

    public final Aweme LJJIFFI() {
        return (Aweme) this.LIZ.getValue();
    }
}
