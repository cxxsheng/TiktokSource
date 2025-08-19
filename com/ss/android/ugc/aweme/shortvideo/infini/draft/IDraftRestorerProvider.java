package com.ss.android.ugc.aweme.shortvideo.infini.draft;

import X.C0GJR;
import X.C0GJT;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

/* loaded from: classes2.dex */
public interface IDraftRestorerProvider {
    public static final Companion LIZ = Companion.LIZ;

    /* loaded from: classes12.dex */
    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<List<IDraftRestorerProvider>> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(857));
    }

    C0GJT LIZ(C0GJR c0gjr);

    boolean LIZIZ(C0GJR c0gjr);

    String scene();
}
