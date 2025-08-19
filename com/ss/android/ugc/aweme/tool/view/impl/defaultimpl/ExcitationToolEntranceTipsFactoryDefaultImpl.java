package com.ss.android.ugc.aweme.tool.view.impl.defaultimpl;

import X.C1147520frH;
import X.InterfaceC1147510frG;
import com.ss.android.ugc.aweme.tool.view.IExcitationToolEntranceTipsFactory;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class ExcitationToolEntranceTipsFactoryDefaultImpl implements IExcitationToolEntranceTipsFactory {
    public static volatile ExcitationToolEntranceTipsFactoryDefaultImpl LIZ;

    public static ExcitationToolEntranceTipsFactoryDefaultImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (ExcitationToolEntranceTipsFactoryDefaultImpl.class) {
                if (LIZ == null) {
                    LIZ = new ExcitationToolEntranceTipsFactoryDefaultImpl();
                }
            }
        }
        return LIZ;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0frH] */
    @Override // com.ss.android.ugc.aweme.tool.view.IExcitationToolEntranceTipsFactory
    public final C1147520frH LIZ(final WeakReference activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return new InterfaceC1147510frG(activity) { // from class: X.0frH
            @Override // X.InterfaceC1147510frG
            public final void LIZ() {
            }

            @Override // X.InterfaceC1147510frG
            public final void LIZIZ(C1147150fqg shotExcitationDataViewModel) {
                Intrinsics.checkNotNullParameter(shotExcitationDataViewModel, "shotExcitationDataViewModel");
            }

            @Override // X.InterfaceC1147510frG
            public final void LIZJ() {
            }

            @Override // X.InterfaceC1147510frG
            public final void LIZLLL(C1147150fqg shotExcitationDataViewModel) {
                Intrinsics.checkNotNullParameter(shotExcitationDataViewModel, "shotExcitationDataViewModel");
            }

            @Override // X.InterfaceC1147510frG
            public final void LJ() {
            }

            @Override // X.InterfaceC1147510frG
            public final void isShowing() {
            }

            {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }
        };
    }
}
