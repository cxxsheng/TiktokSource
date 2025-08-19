package com.ss.android.ugc.aweme.commerce.sdk.mall.abs;

import X.AbstractC977503lC;
import X.C582920Mmt;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public abstract class MallBaseComponentGroup<VM extends ViewModel, M extends C582920Mmt> extends AbstractC977503lC<MallPageState> {
    public final Fragment b;
    public final C582920Mmt c;
    public final Lazy d;

    public /* synthetic */ MallBaseComponentGroup(Fragment fragment) {
        this(fragment, new C582920Mmt());
    }

    public MallBaseComponentGroup(Fragment fragment, C582920Mmt middleware) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(middleware, "middleware");
        this.b = fragment;
        this.c = middleware;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 861));
    }
}
