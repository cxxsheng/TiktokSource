package com.ss.android.ugc.aweme.search.voice.module;

import X.C1172920gWF;
import X.C511070JuI;
import com.ss.android.ugc.aweme.search.voice.asr.AsrController;
import com.ss.android.ugc.aweme.search.voice.asr.AsrRecorder;
import com.ss.android.ugc.aweme.search.voice.component.AbsVosComponent;
import com.ss.android.ugc.aweme.search.voice.constant.VosSignalEnum;
import com.ss.android.ugc.aweme.search.voice.viewmodel.VosViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class VosAsrModule {
    public final AbsVosComponent LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;

    public final VosViewModel LIZLLL() {
        return this.LIZ.LJIIIZ();
    }

    public final AsrController LIZIZ() {
        return (AsrController) this.LIZLLL.getValue();
    }

    public final AsrRecorder LIZJ() {
        return (AsrRecorder) this.LJ.getValue();
    }

    public final void LIZ() {
        Boolean value = LIZLLL().A.getValue();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(value, bool) && Intrinsics.areEqual(LIZLLL().B.getValue(), bool)) {
            C1172920gWF.LIZ(LIZLLL().x, VosSignalEnum.READY);
        }
    }

    public VosAsrModule(AbsVosComponent component) {
        Intrinsics.checkNotNullParameter(component, "component");
        this.LIZ = component;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1084));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1085));
        LIZLLL().w.observe(component.a.LIZIZ, new C511070JuI(new ALambdaS910S0100000_26(this, 655)));
        LIZLLL().A.observe(component.a.LIZIZ, new C511070JuI(new ALambdaS910S0100000_26(this, 656)));
        LIZLLL().B.observe(component.a.LIZIZ, new C511070JuI(new ALambdaS910S0100000_26(this, 657)));
    }
}
