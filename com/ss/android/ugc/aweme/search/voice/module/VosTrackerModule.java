package com.ss.android.ugc.aweme.search.voice.module;

import X.C1163010gGG;
import X.C1172820gW5;
import X.C511080JuJ;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchInputBarAiConfig;
import com.ss.android.ugc.aweme.search.voice.component.AbsVosComponent;
import com.ss.android.ugc.aweme.search.voice.viewmodel.VosViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS384S0000000_26;
import kotlin.jvm.internal.ALambdaS499S0200000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class VosTrackerModule {
    public final AbsVosComponent LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public String LIZLLL;
    public int LJ;
    public final boolean LJFF;

    public final VosViewModel LIZIZ() {
        return this.LIZ.LJIIIZ();
    }

    public final C1172820gW5 LIZ() {
        if (LIZIZ().cl1()) {
            return LIZIZ().l;
        }
        return null;
    }

    public VosTrackerModule(AbsVosComponent component) {
        boolean z;
        Intrinsics.checkNotNullParameter(component, "component");
        this.LIZ = component;
        this.LIZLLL = "";
        if (SearchInputBarAiConfig.LIZ().getKeyboardOnlyAi() && C1163010gGG.LIZIZ(component.a.LIZIZ().a)) {
            z = true;
        } else {
            z = false;
        }
        this.LJFF = z;
        LIZIZ().f12222t.observe(component.a.LIZIZ, new C511080JuJ(new ALambdaS910S0100000_26(this, 660)));
        if (C1163010gGG.LIZIZ(component.a.LIZIZ().a)) {
            component.LIZLLL().yl1().observe(component.a.LIZIZ, new C511080JuJ(new ALambdaS499S0200000_26(this, (VosTrackerModule) new ALambdaS857S0100000_26(this, 1086), (Function0<Unit>) 99)));
        }
        LIZIZ().u.observe(component.a.LIZIZ, new C511080JuJ(new ALambdaS910S0100000_26(this, 661)));
        LIZIZ().w.observe(component.a.LIZIZ, new C511080JuJ(new ALambdaS910S0100000_26(this, 662)));
        LIZIZ().A.observe(component.a.LIZIZ, new C511080JuJ(AFLambdaS384S0000000_26.get$arr$(104)));
        LIZIZ().B.observe(component.a.LIZIZ, new C511080JuJ(AFLambdaS384S0000000_26.get$arr$(105)));
    }
}
