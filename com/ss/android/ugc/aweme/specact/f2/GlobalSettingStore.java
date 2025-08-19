package com.ss.android.ugc.aweme.specact.f2;

import X.C2310931FQy;
import android.content.Context;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class GlobalSettingStore {
    public final Context LIZ;
    public final String LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public C2310931FQy LJ;

    public GlobalSettingStore(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = "GlobalPopupManager";
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 979));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 980));
    }
}
