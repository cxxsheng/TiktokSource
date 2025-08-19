package com.ss.android.ugc.aweme.openplatform.manager;

import X.C544530LHc;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class OneActionCheck {
    public static final C544530LHc LJFF = new Object() { // from class: X.0LHc
    };
    public static final Lazy<OneActionCheck> LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(337));
    public final String LIZ;
    public final Function1<JSONObject, Unit> LIZIZ;
    public final Function1<JSONObject, Unit> LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;

    public final Keva LIZ() {
        return (Keva) this.LJ.getValue();
    }

    public OneActionCheck(Function1 onLoseMob, Function1 onMoreMob) {
        Intrinsics.checkNotNullParameter(onLoseMob, "onLoseMob");
        Intrinsics.checkNotNullParameter(onMoreMob, "onMoreMob");
        this.LIZ = "open_platform_share_mob_check";
        this.LIZIZ = onLoseMob;
        this.LIZJ = onMoreMob;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(331));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 235));
    }
}
