package com.ss.android.ugc.aweme.profile.subtab;

import X.C10OS;
import X.C19269310Ka;
import com.ss.android.ugc.aweme.profile.ui.subtab.IProfileSubTabCreator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class SubTabItemDataWrapper {
    public final Lazy LIZ;
    public final C10OS LIZIZ;
    public String LIZJ;
    public long LIZLLL;
    public boolean LJ;
    public String LJFF;

    public final C19269310Ka LIZ() {
        return (C19269310Ka) this.LIZ.getValue();
    }

    public SubTabItemDataWrapper(IProfileSubTabCreator profileSubTabCreator, boolean z) {
        Intrinsics.checkNotNullParameter(profileSubTabCreator, "profileSubTabCreator");
        this.LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(profileSubTabCreator, 596));
        this.LIZLLL = -1L;
        this.LIZIZ = profileSubTabCreator.createFragment(z);
    }
}
