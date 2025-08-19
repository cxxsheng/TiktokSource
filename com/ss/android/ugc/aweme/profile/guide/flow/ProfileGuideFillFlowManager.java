package com.ss.android.ugc.aweme.profile.guide.flow;

import X.C1327490kXY;
import X.InterfaceC1327290kXE;
import X.InterfaceC1327330kXI;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class ProfileGuideFillFlowManager extends AbsGuideFillFlowManager {
    public final C1327490kXY LIZJ;
    public final Lazy LIZLLL;

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsGuideFillFlowManager
    public final String LIZJ(List<? extends InterfaceC1327290kXE> delegates) {
        Intrinsics.checkNotNullParameter(delegates, "delegates");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsGuideFillFlowManager
    public final List<InterfaceC1327290kXE> LIZ() {
        return (List) this.LIZLLL.getValue();
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsGuideFillFlowManager
    public final void LJFF() {
        this.LIZJ.getClass();
        C1327490kXY.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsGuideFillFlowManager
    public final boolean LJI() {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 579));
        if (!OptProfileEditGuideFillFlow.LIZ() ? ((Number) lazy.getValue()).floatValue() >= 0.7d || ((Number) lazy.getValue()).floatValue() < 0.0f : (((Number) lazy.getValue()).floatValue() >= 0.7d || ((Number) lazy.getValue()).floatValue() < 0.0f) && !AbsGuideFillFlowManager.LIZIZ().nicknameUpdateReminder() && !AbsGuideFillFlowManager.LIZIZ().avatarUpdateReminder()) {
            return false;
        }
        C1327490kXY c1327490kXY = this.LIZJ;
        String tag = this.LIZ.getTag();
        c1327490kXY.getClass();
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (OptProfileEditGuideFillFlow.LIZ()) {
            if (C1327490kXY.LIZ().getLong("last_show_timestamp", 0L) + (C1327490kXY.LIZ().getLong("DYNAMIC_INTERVAL", ((Number) ProfileGuideFillFlowInterval.LIZ.getValue()).intValue()) * 86400000) < System.currentTimeMillis()) {
                return true;
            }
        } else {
            int i = C1327490kXY.LIZ().getInt("impression_times", 0);
            if (!Intrinsics.areEqual(tag, "my_tab") ? !(!Intrinsics.areEqual(tag, "profile_edit_page") || i >= 2) : i < 1) {
                if (C1327490kXY.LIZ().getLong("last_show_timestamp", 0L) + 604800000 <= System.currentTimeMillis()) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileGuideFillFlowManager(InterfaceC1327330kXI scene) {
        super(scene);
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZJ = C1327490kXY.LIZ;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS859S0100000_28(this, 578));
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.flow.AbsGuideFillFlowManager
    public final void LJ(boolean z, boolean z2) {
        if (!z && OptProfileEditGuideFillFlow.LIZ()) {
            C1327490kXY.LIZJ();
        }
    }
}
