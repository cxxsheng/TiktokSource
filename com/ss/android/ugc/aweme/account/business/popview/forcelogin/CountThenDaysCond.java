package com.ss.android.ugc.aweme.account.business.popview.forcelogin;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class CountThenDaysCond {
    public static final /* synthetic */ int LIZJ = 0;
    public final String LIZ;
    public final Lazy LIZIZ;

    public CountThenDaysCond(String repoName) {
        Intrinsics.checkNotNullParameter(repoName, "repoName");
        this.LIZ = repoName;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 301));
    }
}
