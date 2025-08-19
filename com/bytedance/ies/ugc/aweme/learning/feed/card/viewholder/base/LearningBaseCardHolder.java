package com.bytedance.ies.ugc.aweme.learning.feed.card.viewholder.base;

import X.AbstractC2180911AGw;
import X.AbstractC2180921AGx;
import X.C14N2;
import X.C14N3;
import X.C1AHP;
import X.C1AHQ;
import X.C1AIX;
import X.C1BKR;
import android.view.View;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes42.dex */
public abstract class LearningBaseCardHolder extends AbstractC2180921AGx implements CoroutineScope {
    public final /* synthetic */ CoroutineScope f;
    public final View g;
    public final C1AIX h;
    public final C14N2 i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f7729m;

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.f.getCoroutineContext();
    }

    public abstract boolean l2();

    public abstract boolean m2();

    public abstract boolean o2();

    public abstract void onCellShow();

    public final int i2() {
        return ((Number) this.l.getValue()).intValue();
    }

    public final C1AHQ j2() {
        return (C1AHQ) this.k.getValue();
    }

    public final C1AHP k2() {
        return (C1AHP) this.j.getValue();
    }

    @Override // X.AbstractC2180911AGw
    public void onUnbind() {
        dispose();
        this.i.unbind();
        if (l2()) {
            ((ArrayList) k2().r).remove(this);
        }
    }

    @Override // X.AbstractC2180911AGw
    public void h2() {
        C14N3 c14n3LIZ;
        C14N3 c14n3LIZLLL;
        if (m2() && (c14n3LIZLLL = C1BKR.LIZIZ.getFeedService().LIZLLL(this.g, this.h)) != null) {
            this.i.LIZ(c14n3LIZLLL);
        }
        if (o2() && (c14n3LIZ = C1BKR.LIZIZ.getFeedService().LIZ(this.g, this.h)) != null) {
            this.i.LIZ(c14n3LIZ);
        }
        if (l2()) {
            ((ArrayList) k2().r).add(this);
        }
        this.i.bind(this.c, this.d);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LearningBaseCardHolder(final View view, final C1AIX vhContext) {
        new AbstractC2180911AGw(view, vhContext) { // from class: X.1AGx
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(view);
                Intrinsics.checkNotNullParameter(view, "itemView");
                Intrinsics.checkNotNullParameter(vhContext, "vhContext");
            }
        };
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        this.f = CoroutineScopeKt.MainScope();
        this.g = view;
        this.h = vhContext;
        this.i = new C14N2();
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.j = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS877S0100000_46(this, 71));
        this.k = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS877S0100000_46(this, 70));
        this.l = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS877S0100000_46(this, 69));
        this.f7729m = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS877S0100000_46(this, 68));
    }
}
