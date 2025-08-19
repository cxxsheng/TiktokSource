package com.ss.android.ugc.aweme.search.vos.model;

import X.C1173580gXJ;
import X.C511140JuP;
import com.ss.android.ugc.aweme.search.vos.asr.AsrController;
import com.ss.android.ugc.aweme.search.vos.asr.AsrRecorder;
import com.ss.android.ugc.aweme.search.vos.component.VosComponent;
import com.ss.android.ugc.aweme.search.vos.constant.VosSignalEnum;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class VosAsrModule {
    public final VosComponent LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;

    public final AsrController LIZIZ() {
        return (AsrController) this.LIZLLL.getValue();
    }

    public final AsrRecorder LIZJ() {
        return (AsrRecorder) this.LJ.getValue();
    }

    public final void LIZ() {
        Boolean value = this.LIZ.LJII.f2973m.getValue();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(value, bool) && Intrinsics.areEqual(this.LIZ.LJII.n.getValue(), bool)) {
            C1173580gXJ.LIZ(this.LIZ.LJII.h, VosSignalEnum.READY);
        }
    }

    public VosAsrModule(VosComponent component) {
        Intrinsics.checkNotNullParameter(component, "component");
        this.LIZ = component;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1129));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1130));
        component.LJII.i.observe(component.LIZIZ, new C511140JuP(new ALambdaS910S0100000_26(this, 670)));
        component.LJII.f2973m.observe(component.LIZIZ, new C511140JuP(new ALambdaS910S0100000_26(this, 671)));
        component.LJII.n.observe(component.LIZIZ, new C511140JuP(new ALambdaS910S0100000_26(this, 672)));
    }
}
