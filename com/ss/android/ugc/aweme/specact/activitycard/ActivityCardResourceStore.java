package com.ss.android.ugc.aweme.specact.activitycard;

import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.global.config.settings.pojo.ActivityCardResource;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class ActivityCardResourceStore {
    public static boolean LIZ;
    public static ActivityCardResource[] LIZIZ;
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(466));
    public static final Keva LIZLLL;
    public static final Lazy LJ;

    static {
        Keva repo = Keva.getRepo("activity_card_resource");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        LIZLLL = repo;
        LJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS323S0000000_25.get$arr$(465));
    }
}
