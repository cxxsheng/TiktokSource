package com.bytedance.android.livesdk.vscore_api.paidlive.scope;

import X.C07PT;
import X.C07U5;
import X.C21101717bA;
import X.InterfaceC1530005s7;
import X.InterfaceC21081417Uz;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneViewEntry;
import kotlin.UninitializedPropertyAccessException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public interface IPaidSceneScope extends IPaidScope {
    C07U5 getSceneContext();

    PaidSceneEnum getSceneEnum();

    public static final class __ScopeImpl implements IPaidSceneScope, InterfaceC21081417Uz<IPaidScope> {
        public Object fragmentHashCode;
        public Object id;
        public Object paidSceneViewEntry;
        public Object paidScopeDataProvider;
        public final IPaidScope parentScope;
        public Object sceneContext;
        public Object sceneEnum;

        public __ScopeImpl(IPaidScope parentScope) {
            Intrinsics.checkNotNullParameter(parentScope, "parentScope");
            Object obj = C21101717bA.LIZ;
            this.sceneEnum = obj;
            this.sceneContext = obj;
            this.id = Long.valueOf(parentScope.getId());
            this.fragmentHashCode = Integer.valueOf(parentScope.getFragmentHashCode());
            this.paidSceneViewEntry = parentScope.getPaidSceneViewEntry();
            this.paidScopeDataProvider = parentScope.getPaidScopeDataProvider();
            this.parentScope = parentScope;
        }

        public final IPaidSceneScope __buildScope() {
            String str;
            Object obj = C21101717bA.LIZ;
            if (this.sceneEnum == obj) {
                str = "sceneEnum";
            } else if (this.sceneContext == obj) {
                str = "sceneContext";
            } else if (this.id == obj) {
                str = "id";
            } else if (this.fragmentHashCode == obj) {
                str = "fragmentHashCode";
            } else if (this.paidSceneViewEntry == obj) {
                str = "paidSceneViewEntry";
            } else {
                if (this.paidScopeDataProvider != obj) {
                    return this;
                }
                str = "paidScopeDataProvider";
            }
            throw new UninitializedPropertyAccessException(str);
        }

        @Override // com.bytedance.android.livesdk.vscore_api.paidlive.scope.IPaidScope
        public final int getFragmentHashCode() {
            return ((Number) this.fragmentHashCode).intValue();
        }

        @Override // com.bytedance.android.livesdk.vscore_api.paidlive.scope.IPaidScope
        public final long getId() {
            return ((Number) this.id).longValue();
        }

        @Override // com.bytedance.android.livesdk.vscore_api.paidlive.scope.IPaidScope
        public final PaidSceneViewEntry getPaidSceneViewEntry() {
            return (PaidSceneViewEntry) this.paidSceneViewEntry;
        }

        @Override // com.bytedance.android.livesdk.vscore_api.paidlive.scope.IPaidScope
        public final C07PT getPaidScopeDataProvider() {
            return (C07PT) this.paidScopeDataProvider;
        }

        @Override // X.InterfaceC21081417Uz
        public final IPaidScope getParentScope() {
            return this.parentScope;
        }

        @Override // com.bytedance.android.livesdk.vscore_api.paidlive.scope.IPaidSceneScope
        public final C07U5 getSceneContext() {
            return (C07U5) this.sceneContext;
        }

        @Override // com.bytedance.android.livesdk.vscore_api.paidlive.scope.IPaidSceneScope
        public final PaidSceneEnum getSceneEnum() {
            return (PaidSceneEnum) this.sceneEnum;
        }

        public final void setFragmentHashCode(int i) {
            this.fragmentHashCode = Integer.valueOf(i);
        }

        public final void setId(long j) {
            this.id = Long.valueOf(j);
        }

        public final void setPaidSceneViewEntry(PaidSceneViewEntry paidSceneViewEntry) {
            Intrinsics.checkNotNullParameter(paidSceneViewEntry, "<set-?>");
            this.paidSceneViewEntry = paidSceneViewEntry;
        }

        public final void setPaidScopeDataProvider(C07PT c07pt) {
            Intrinsics.checkNotNullParameter(c07pt, "<set-?>");
            this.paidScopeDataProvider = c07pt;
        }

        public final void setSceneContext(C07U5 c07u5) {
            Intrinsics.checkNotNullParameter(c07u5, "<set-?>");
            this.sceneContext = c07u5;
        }

        public final void setSceneEnum(PaidSceneEnum paidSceneEnum) {
            Intrinsics.checkNotNullParameter(paidSceneEnum, "<set-?>");
            this.sceneEnum = paidSceneEnum;
        }

        @Override // X.InterfaceC21081417Uz
        public /* bridge */ /* synthetic */ InterfaceC1530005s7 getParentScope() {
            return this.parentScope;
        }
    }
}
