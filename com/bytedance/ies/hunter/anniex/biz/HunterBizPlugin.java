package com.bytedance.ies.hunter.anniex.biz;

import android.content.Context;
import android.net.Uri;
import com.bytedance.ies.hunter.ability.IHunterAbility;
import com.bytedance.ies.hunter.base.HunterContext;
import com.bytedance.ies.hunter.base.IHunterUri;
import com.bytedance.router.RouteIntent;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class HunterBizPlugin {
    public final Context LIZ;
    public final Uri LIZIZ;
    public final RouteIntent LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final Lazy LJIIJ;
    public final Lazy LJIIJJI;

    public final List<IHunterAbility> LIZ() {
        return (List) this.LJIIIIZZ.getValue();
    }

    public final HunterContext LIZIZ() {
        return (HunterContext) this.LJII.getValue();
    }

    public final Uri LIZJ() {
        Uri uri;
        IHunterUri iHunterUri = LIZIZ().LJIIL;
        if (iHunterUri == null || (uri = iHunterUri.getUri()) == null) {
            return this.LIZIZ;
        }
        return uri;
    }

    public HunterBizPlugin(Context context, Uri schema, RouteIntent route) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(route, "route");
        this.LIZ = context;
        this.LIZIZ = schema;
        this.LIZJ = route;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(256));
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(259));
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(257));
        this.LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(258));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 97));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 96));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 98));
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(33));
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 95));
    }
}
