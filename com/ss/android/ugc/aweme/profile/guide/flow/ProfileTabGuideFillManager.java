package com.ss.android.ugc.aweme.profile.guide.flow;

import X.InterfaceC1327290kXE;
import X.InterfaceC1327330kXI;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS553S0200000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class ProfileTabGuideFillManager extends AbsGuideFillFlowManager {
    public final Lazy LIZJ;

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsGuideFillFlowManager
    public final String LIZJ(List<? extends InterfaceC1327290kXE> delegates) {
        Intrinsics.checkNotNullParameter(delegates, "delegates");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsGuideFillFlowManager
    public final void LJ(boolean z, boolean z2) {
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsGuideFillFlowManager
    public final void LJFF() {
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsGuideFillFlowManager
    public final boolean LJI() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsGuideFillFlowManager
    public final List<InterfaceC1327290kXE> LIZ() {
        return (List) this.LIZJ.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileTabGuideFillManager(InterfaceC1327330kXI scene) {
        super(scene);
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS553S0200000_28(scene, this, 68));
    }
}
