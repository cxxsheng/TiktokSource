package com.bytedance.bdp.app.miniapp.lynx.view;

import X.C2226501ByP;
import android.app.Activity;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS572S0200000_47;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class PopupDialog {
    public final BdpAppContext LIZ;
    public final C2226501ByP LIZIZ;
    public boolean LIZJ;
    public Function0<Unit> LIZLLL;
    public Function0<Unit> LJ;
    public Function1<? super String, Unit> LJFF;
    public Function1<? super Throwable, Unit> LJI;
    public Function1<? super String, Unit> LJII;

    public final void LIZ() {
        if (this.LIZJ) {
            return;
        }
        Activity currentActivity = this.LIZ.getCurrentActivity();
        if (currentActivity == null) {
            Function1<? super String, Unit> function1 = this.LJII;
            if (function1 != null) {
                function1.invoke("context == null");
                return;
            }
            return;
        }
        BdpPool.runOnMain(new ALambdaS572S0200000_47(currentActivity, this, 7));
    }

    public PopupDialog(BdpAppContext bdpAppContext, C2226501ByP bdpBulletContext) {
        Intrinsics.checkNotNullParameter(bdpAppContext, "bdpAppContext");
        Intrinsics.checkNotNullParameter(bdpBulletContext, "bdpBulletContext");
        this.LIZ = bdpAppContext;
        this.LIZIZ = bdpBulletContext;
    }
}
