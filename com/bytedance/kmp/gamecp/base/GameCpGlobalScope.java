package com.bytedance.kmp.gamecp.base;

import X.InterfaceC1530005s7;
import X.InterfaceC21081417Uz;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public interface GameCpGlobalScope extends RevenueGlobalScope {
    public static final Companion Companion = Companion.$$INSTANCE;

    public static final class __ScopeImpl implements GameCpGlobalScope, InterfaceC21081417Uz<RevenueGlobalScope> {
        public final RevenueGlobalScope parentScope;

        public __ScopeImpl(RevenueGlobalScope parentScope) {
            Intrinsics.checkNotNullParameter(parentScope, "parentScope");
            this.parentScope = parentScope;
        }

        public final GameCpGlobalScope __buildScope() {
            return this;
        }

        @Override // X.InterfaceC21081417Uz
        public final RevenueGlobalScope getParentScope() {
            return this.parentScope;
        }

        @Override // X.InterfaceC21081417Uz
        public /* bridge */ /* synthetic */ InterfaceC1530005s7 getParentScope() {
            return this.parentScope;
        }
    }

    public static final class Companion implements GameCpGlobalScope {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public final /* synthetic */ GameCpGlobalScope $$delegate_0;

        public Companion() {
            __ScopeImpl __scopeimpl = new __ScopeImpl(RevenueGlobalScope.Companion);
            __scopeimpl.__buildScope();
            this.$$delegate_0 = __scopeimpl;
        }
    }
}
