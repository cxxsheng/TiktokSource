package com.ss.android.ugc.aweme.ml.video.channel.newarch.component.feature;

import X.C03PM;
import X.C0ME3;
import X.C1685470tqw;
import X.C1686070tru;
import X.C1686080trv;
import X.C1686090trw;
import X.C1686100trx;
import X.C1B63;
import X.C1B74;
import X.C1B8J;
import X.C882903Qi;
import Y.ASListenerS32S0100000_46;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes42.dex */
public final class FeatureProviderComponent extends C1B8J {
    public final C03PM b = new C03PM();
    public final C882903Qi c = new C882903Qi();
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(714));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 353));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 352));
    public final String g = "homepage_mediumvideo";

    @Override // X.C1B8J
    public final void LJIJ() {
        C0ME3 c0me3LJIILIIL = LJIILIIL();
        c0me3LJIILIIL.WE0(Reflection.getOrCreateKotlinClass(C1685470tqw.class), c0me3LJIILIIL.getFragment(), Dispatchers.getMain().getImmediate(), AFLambdaS405S0000000_46.get$arr$(231));
        C0ME3 c0me3LJIILIIL2 = LJIILIIL();
        c0me3LJIILIIL2.WE0(Reflection.getOrCreateKotlinClass(C1686070tru.class), c0me3LJIILIIL2.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS930S0100000_46(this, 639));
        C0ME3 c0me3LJIILIIL3 = LJIILIIL();
        c0me3LJIILIIL3.WE0(Reflection.getOrCreateKotlinClass(C1686080trv.class), c0me3LJIILIIL3.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS930S0100000_46(this, 640));
        C0ME3 c0me3LJIILIIL4 = LJIILIIL();
        c0me3LJIILIIL4.WE0(Reflection.getOrCreateKotlinClass(C1686100trx.class), c0me3LJIILIIL4.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS930S0100000_46(this, 641));
        C0ME3 c0me3LJIILIIL5 = LJIILIIL();
        c0me3LJIILIIL5.WE0(Reflection.getOrCreateKotlinClass(C1686090trw.class), c0me3LJIILIIL5.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS930S0100000_46(this, 642));
    }

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(view, "view");
        C1B63 c1b63 = LJIILIIL().getViewContext().LIZ;
        if (c1b63 != null && (recyclerView = c1b63.getRecyclerView()) != null) {
            recyclerView.addOnScrollListener(new ASListenerS32S0100000_46(this, 14));
        }
        C0ME3 c0me3LJIILIIL = LJIILIIL();
        c0me3LJIILIIL.WE0(Reflection.getOrCreateKotlinClass(C1B74.class), c0me3LJIILIIL.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS930S0100000_46(this, 643));
    }
}
