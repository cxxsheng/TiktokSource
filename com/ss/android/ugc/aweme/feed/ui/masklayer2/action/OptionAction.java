package com.ss.android.ugc.aweme.feed.ui.masklayer2.action;

import android.view.View;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public abstract class OptionAction {
    public final ActionsManager a;
    public final Aweme b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final Lazy g;

    public abstract void LIZ(View view);

    public void LIZJ(Function1<? super Map<String, ? extends Object>, Unit> function1) {
    }

    public void LIZIZ(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        this.a.LJJJJI();
        LIZ(v);
    }

    public OptionAction(ActionsManager actionsManager) {
        Intrinsics.checkNotNullParameter(actionsManager, "actionsManager");
        this.a = actionsManager;
        this.b = actionsManager.b;
        this.c = actionsManager.c;
        this.d = actionsManager.e;
        this.e = actionsManager.h;
        this.f = actionsManager.j;
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(464));
    }
}
