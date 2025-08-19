package com.ss.android.ugc.aweme.servicimpl.aigc;

import X.C0GE0;
import X.C0GU8;
import X.C1G59;
import X.InterfaceC535770Kt2;
import android.app.Activity;
import android.os.Bundle;
import com.bytedance.objectcontainer.ObjectContainer;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS24S0001000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AsyncLoadingActivityServiceImpl implements InterfaceC535770Kt2 {
    public InjectHelper LIZ;

    @Override // X.InterfaceC535770Kt2
    public final void v7() {
        this.LIZ = null;
    }

    @Override // X.InterfaceC535770Kt2
    public final void removeScene() {
        InjectHelper injectHelper = this.LIZ;
        if (injectHelper != null) {
            injectHelper.LIZ(C0GU8.class, AFLambdaS362S0000000_9.get$arr$(326));
        }
    }

    @Override // X.InterfaceC535770Kt2
    public final void t7() {
        InjectHelper injectHelper = this.LIZ;
        if (injectHelper != null) {
            injectHelper.LIZ(C0GU8.class, AFLambdaS362S0000000_9.get$arr$(327));
        }
    }

    @Override // X.InterfaceC535770Kt2
    public final boolean w7() {
        C0GU8 c0gu8;
        InjectHelper injectHelper = this.LIZ;
        if (injectHelper == null || (c0gu8 = (C0GU8) injectHelper.b.getValue(injectHelper, InjectHelper.c[0])) == null) {
            return false;
        }
        return c0gu8.isShowing();
    }

    @Override // X.InterfaceC535770Kt2
    public final void x7() {
        InjectHelper injectHelper = this.LIZ;
        if (injectHelper != null) {
            injectHelper.LIZ(C0GU8.class, new ALambdaS24S0001000_9(100, 4));
        }
    }

    @Override // X.InterfaceC535770Kt2
    public final void y7(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.LIZ = new InjectHelper(diContainer);
        C1G59.LIZJ(C0GE0.LIZIZ, "initInjectHelper");
    }

    @Override // X.InterfaceC535770Kt2
    public final void u7(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        C1G59.LIZJ(C0GE0.LIZIZ, "startLoadingActivity");
        InjectHelper injectHelper = this.LIZ;
        if (injectHelper != null) {
            injectHelper.LIZ(C0GU8.class, new ALambdaS893S0100000_9(bundle, 470));
        }
    }
}
