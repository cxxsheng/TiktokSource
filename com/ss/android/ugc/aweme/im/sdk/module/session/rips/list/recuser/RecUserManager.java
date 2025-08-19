package com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.recuser;

import X.C19327410cf;
import android.content.Context;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.RipsSessionListAdapter;
import com.ss.android.ugc.aweme.im.service.rips.SessionInteract;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class RecUserManager {
    public static final /* synthetic */ int LJIIJ = 0;
    public final Context LIZ;
    public RipsSessionListAdapter LIZIZ;
    public Function0<Unit> LIZJ;
    public Function0<Unit> LIZLLL;
    public List<? extends SessionInteract> LJ;
    public C19327410cf LJFF;
    public boolean LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;

    public RecUserManager(Context context, RipsSessionListAdapter ripsSessionListAdapter, Function0<Unit> function0, Function0<Unit> function02) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = ripsSessionListAdapter;
        this.LIZJ = function0;
        this.LIZLLL = function02;
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 614));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 611));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 612));
    }
}
