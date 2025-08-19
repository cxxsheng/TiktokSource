package com.bytedance.android.livesdk.vscore_api.paidlive.scope;

import X.C07PT;
import X.C21101717bA;
import X.InterfaceC1530005s7;
import X.InterfaceC21081417Uz;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneViewEntry;
import kotlin.UninitializedPropertyAccessException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public interface IPaidScope extends InterfaceC1530005s7 {

    public static final class __ScopeImpl implements IPaidScope, InterfaceC21081417Uz<InterfaceC1530005s7> {
        public Object fragmentHashCode;
        public Object id;
        public Object paidSceneViewEntry;
        public Object paidScopeDataProvider;
        public final InterfaceC1530005s7 parentScope;

        public __ScopeImpl(InterfaceC1530005s7 parentScope) {
            Intrinsics.checkNotNullParameter(parentScope, "parentScope");
            Object obj = C21101717bA.LIZ;
            this.id = obj;
            this.fragmentHashCode = obj;
            this.paidSceneViewEntry = obj;
            this.paidScopeDataProvider = obj;
            this.parentScope = parentScope;
        }

        public final IPaidScope __buildScope() {
            String str;
            Object obj = C21101717bA.LIZ;
            if (this.id == obj) {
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
        public final InterfaceC1530005s7 getParentScope() {
            return this.parentScope;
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
    }

    int getFragmentHashCode();

    long getId();

    PaidSceneViewEntry getPaidSceneViewEntry();

    C07PT getPaidScopeDataProvider();
}
