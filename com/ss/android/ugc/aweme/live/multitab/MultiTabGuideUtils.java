package com.ss.android.ugc.aweme.live.multitab;

import X.C04ZS;
import X.C509880JsN;
import X.C858480XfH;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.keva.Keva;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class MultiTabGuideUtils {
    public static boolean LJIIIIZZ;
    public final FragmentActivity LIZ;
    public final LiveRoomPagerAdapter LIZIZ;
    public final C858480XfH LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public Disposable LJI;
    public RecyclerView LJII;

    public static Keva LIZ() {
        Keva repo = Keva.getRepo("keva_multi_tab_guide_repo");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        return repo;
    }

    public final C04ZS LIZIZ() {
        return (C04ZS) this.LIZLLL.getValue();
    }

    public MultiTabGuideUtils(FragmentActivity activity, LiveRoomPagerAdapter adapter) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.LIZ = activity;
        this.LIZIZ = adapter;
        this.LIZJ = new C858480XfH();
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 486));
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(341));
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(435));
        LIZIZ().a.observe(activity, new C509880JsN(new MultiTabGuideUtils$initViewModel$1(this)));
        LIZIZ().d.observe(activity, new C509880JsN(new MultiTabGuideUtils$initViewModel$2(this)));
        LIZIZ().c.observe(activity, new C509880JsN(new MultiTabGuideUtils$initViewModel$3(this)));
        LIZIZ().l.observe(activity, new C509880JsN(new MultiTabGuideUtils$initViewModel$4(this)));
    }
}
