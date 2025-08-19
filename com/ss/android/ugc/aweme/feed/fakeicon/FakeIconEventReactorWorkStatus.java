package com.ss.android.ugc.aweme.feed.fakeicon;

import X.C0I7G;
import X.C0I7H;
import Y.ACallableS108S0200000_10;
import Y.ACallableS48S0300000_10;
import android.content.Context;
import bolts.Task;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS841S0100000_10;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class FakeIconEventReactorWorkStatus extends C0I7G {
    public final C0I7H a;
    public final Lazy b;
    public boolean c;

    public FakeIconEventReactorWorkStatus(C0I7H statusManager) {
        Intrinsics.checkNotNullParameter(statusManager, "statusManager");
        this.a = statusManager;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS841S0100000_10(this, 114));
    }

    @Override // X.C0I7G, X.C0I7E
    public final void LJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!this.c && this.a.LIZJ()) {
            this.c = true;
            Task.callInBackground(new ACallableS108S0200000_10(this, context, 1));
        }
    }

    @Override // X.C0I7G, X.C0I7E
    public final void LIZ(Context context, ActionType type) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(type, "type");
        if (this.c) {
            return;
        }
        this.c = true;
        Task.callInBackground(new ACallableS48S0300000_10(type, this, context, 1));
    }
}
