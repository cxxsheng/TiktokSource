package com.ss.android.ugc.closefriends.camera.ui;

import X.C1772870w7u;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public class ShootBottomActionLayout {
    public final View LIZ;
    public final View LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final List<View> LJII;

    public List<View> LJ() {
        throw null;
    }

    public final ImageView LIZ() {
        return (ImageView) this.LIZLLL.getValue();
    }

    public final ImageView LIZIZ() {
        return (ImageView) this.LJFF.getValue();
    }

    public final View LIZJ() {
        return (View) this.LIZJ.getValue();
    }

    public final ImageView LIZLLL() {
        return (ImageView) this.LJ.getValue();
    }

    public ShootBottomActionLayout(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = view;
        this.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._36e_res_0x7f0ac378);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS866S0100000_35(this, 333));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS866S0100000_35(this, 331));
        this.LJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS866S0100000_35(this, 334));
        this.LJFF = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS866S0100000_35(this, 332));
        this.LJI = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS866S0100000_35(this, 335));
        this.LJII = CollectionsKt__CollectionsKt.listOf((Object[]) new View[]{LIZJ(), LIZLLL()});
        for (View view2 : LJ()) {
            if (view2 != null) {
                C1772870w7u.LIZ(view2);
            }
        }
    }
}
