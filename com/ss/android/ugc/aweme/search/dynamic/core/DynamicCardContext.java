package com.ss.android.ugc.aweme.search.dynamic.core;

import X.C893420YuX;
import X.C893570Yum;
import X.C893980YvR;
import X.InterfaceC889010YnQ;
import X.InterfaceC890160YpH;
import X.InterfaceC893540Yuj;
import X.InterfaceC893620Yur;
import android.content.Context;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.ss.android.ugc.aweme.search.dynamic.business.ISearchDynamicHost;
import com.ss.android.ugc.aweme.search.dynamic.core.ability.SearchAbilityDispatcher;
import com.ss.android.ugc.aweme.search.dynamic.core.monitor.DefaultPerformanceMonitor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class DynamicCardContext extends DynamicContext {
    public final DynamicDocument c;
    public final String d;
    public final boolean e;
    public final InterfaceC890160YpH f;
    public final DefaultPerformanceMonitor g;
    public final C893420YuX h;
    public final Lazy i;
    public final C893570Yum j;
    public final InterfaceC893620Yur k;
    public final InterfaceC893540Yuj l;

    /* renamed from: m, reason: collision with root package name */
    public final SearchAbilityDispatcher f12103m;
    public String n;
    public InterfaceC889010YnQ o;

    public final InterfaceC889010YnQ LJ() {
        return this.o;
    }

    public final int LIZLLL() {
        return this.l.getCurrentSessionId();
    }

    public final ContextProviderFactory LIZJ() {
        return (ContextProviderFactory) this.i.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DynamicCardContext(DynamicDocument document, Context context, String businessName, boolean z) {
        super(context);
        Intrinsics.checkNotNullParameter(document, "document");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(businessName, "businessName");
        this.c = document;
        this.d = businessName;
        this.e = z;
        this.f = document.i;
        this.g = new DefaultPerformanceMonitor(this);
        this.h = new C893420YuX(0);
        this.i = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(517));
        this.j = C893570Yum.LIZ(document.e);
        this.k = document.c.LJ;
        ISearchDynamicHost.LIZ.getClass();
        this.l = C893980YvR.LIZ().LJFF();
        this.f12103m = new SearchAbilityDispatcher();
        this.n = "";
        this.o = document.g.LIZ(this);
    }
}
