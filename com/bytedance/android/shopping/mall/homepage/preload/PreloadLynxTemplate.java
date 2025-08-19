package com.bytedance.android.shopping.mall.homepage.preload;

import X.C0NAF;
import X.C0NAV;
import X.C0NB9;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class PreloadLynxTemplate implements C0NAF<String> {
    public final List<C0NAV> LIZ;
    public final C0NB9 LIZIZ;
    public final Lazy LIZJ;
    public final CopyOnWriteArraySet<String> LIZLLL;

    @Override // X.C0NAF
    public final boolean LIZ() {
        return false;
    }

    @Override // X.C0NAF
    public final /* bridge */ /* synthetic */ String LIZIZ(Map map) {
        return null;
    }

    public PreloadLynxTemplate(List<C0NAV> cards) {
        Intrinsics.checkNotNullParameter(cards, "cards");
        this.LIZ = cards;
        this.LIZIZ = C0NB9.LIZIZ;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(323));
        this.LIZLLL = new CopyOnWriteArraySet<>();
    }
}
