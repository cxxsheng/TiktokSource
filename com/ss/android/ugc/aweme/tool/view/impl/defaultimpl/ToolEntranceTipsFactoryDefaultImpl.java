package com.ss.android.ugc.aweme.tool.view.impl.defaultimpl;

import X.C1147590frO;
import X.InterfaceC1147540frJ;
import com.ss.android.ugc.aweme.tool.view.IToolEntranceTipsFactory;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class ToolEntranceTipsFactoryDefaultImpl implements IToolEntranceTipsFactory {
    public static volatile ToolEntranceTipsFactoryDefaultImpl LIZ;

    public static ToolEntranceTipsFactoryDefaultImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (ToolEntranceTipsFactoryDefaultImpl.class) {
                if (LIZ == null) {
                    LIZ = new ToolEntranceTipsFactoryDefaultImpl();
                }
            }
        }
        return LIZ;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0frO] */
    @Override // com.ss.android.ugc.aweme.tool.view.IToolEntranceTipsFactory
    public final C1147590frO LIZ(final WeakReference activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return new InterfaceC1147540frJ(activity) { // from class: X.0frO
            @Override // X.InterfaceC1147540frJ
            public final void LIZ() {
            }

            @Override // X.InterfaceC1147540frJ
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC1147540frJ
            public final void init() {
            }

            @Override // X.InterfaceC1147540frJ
            public final void isShowing() {
            }

            {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }
        };
    }
}
