package com.ss.android.ugc.aweme.userview.name;

import X.AbstractC19374210kD;
import X.C19368510jI;
import X.C19370010jX;
import X.C19371210jj;
import X.C19374410kF;
import X.C556800Llr;
import X.InterfaceC19370810jf;
import X.InterfaceC19371310jk;
import X.InterfaceC19371510jm;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes33.dex */
public final class UserNameUI extends AbstractC19374210kD<InterfaceC19371510jm, C19370010jX, InterfaceC19371310jk, C19371210jj, InterfaceC19370810jf> {
    @Override // X.AbstractC19374210kD, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.AbstractC19374210kD
    public final void onCreate() {
        super.onCreate();
        C556800Llr.LIZ(LIZLLL(), this.a.LIZIZ, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.userview.name.UserNameUI$observeStateChanged$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19371210jj) obj).LIZ;
            }
        }, new ALambdaS922S0100000_38(this, 980));
        Function1<C19374410kF<C19371210jj, InterfaceC19371310jk, C19370010jX>, Unit> function1LIZ = this.c.LIZ();
        if (function1LIZ != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, this.b.asView(), new ALambdaS511S0200000_38((Function1) function1LIZ, (Function1<? super C19374410kF<C19371210jj, InterfaceC19371310jk, C19370010jX>, Unit>) this, (UserNameUI) 172));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserNameUI(C19368510jI context, InterfaceC19371510jm view, InterfaceC19370810jf logic) {
        super(context, view, logic);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(logic, "logic");
    }
}
