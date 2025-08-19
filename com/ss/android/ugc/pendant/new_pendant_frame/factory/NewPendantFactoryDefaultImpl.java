package com.ss.android.ugc.pendant.new_pendant_frame.factory;

import X.C1128420fMT;
import X.InterfaceC1128400fMR;
import com.ss.android.ugc.pendant.ability.IGoldPendantAbility;
import com.ss.android.ugc.pendant.config.PendantState;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class NewPendantFactoryDefaultImpl implements INewPendantFactory {
    @Override // com.ss.android.ugc.pendant.new_pendant_frame.factory.INewPendantFactory
    public final InterfaceC1128400fMR LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return null;
    }

    @Override // com.ss.android.ugc.pendant.new_pendant_frame.factory.INewPendantFactory
    public final InterfaceC1128400fMR LIZIZ() {
        return null;
    }

    @Override // com.ss.android.ugc.pendant.new_pendant_frame.factory.INewPendantFactory
    public final InterfaceC1128400fMR LIZLLL() {
        return null;
    }

    @Override // com.ss.android.ugc.pendant.new_pendant_frame.factory.INewPendantFactory
    public final InterfaceC1128400fMR LIZJ(C1128420fMT pipelineConfig) {
        Intrinsics.checkNotNullParameter(pipelineConfig, "pipelineConfig");
        return new InterfaceC1128400fMR() { // from class: X.0fNJ
            @Override // X.InterfaceC1128400fMR
            public final <T extends IGoldPendantAbility> T query(Class<T> clazz) {
                Intrinsics.checkNotNullParameter(clazz, "clazz");
                return null;
            }

            @Override // X.InterfaceC1128400fMR
            public final void setPendantGray(boolean z) {
            }

            @Override // X.InterfaceC1128400fMR
            public final void updatePendantState(PendantState state, boolean z) {
                Intrinsics.checkNotNullParameter(state, "state");
            }
        };
    }
}
