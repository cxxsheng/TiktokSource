package com.ss.android.ugc.aweme.ml.video.channel.newarch.component.ug;

import X.C0ME3;
import X.C0MEY;
import X.C1013680cNP;
import X.C1B8J;
import X.C547260LRp;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes6.dex */
public final class UgFeatureComponent extends C1B8J implements ActivityStack.OnAppBackGroundListener {
    public long b = -1;

    @Override // X.C1B8J
    public final void onDestroy() {
        ActivityStack.removeAppBackGroundListener(this);
    }

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public final void onAppBackground() {
        long jCurrentTimeMillis;
        if (C1013680cNP.LIZ()) {
            jCurrentTimeMillis = System.currentTimeMillis();
        } else {
            jCurrentTimeMillis = -1;
        }
        this.b = jCurrentTimeMillis;
    }

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public final void onAppForeground() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.b;
        if (j != -1 && (jCurrentTimeMillis - j) / 3600000 >= 24) {
            C1013680cNP.LIZLLL = null;
        }
    }

    @Override // X.C1B8J
    public final void LJIJ() {
        C0ME3 c0me3LJIILIIL = LJIILIIL();
        c0me3LJIILIIL.WE0(Reflection.getOrCreateKotlinClass(C547260LRp.class), c0me3LJIILIIL.getFragment(), Dispatchers.getMain().getImmediate(), AFLambdaS367S0000000_13.get$arr$(180));
        C0ME3 c0me3LJIILIIL2 = LJIILIIL();
        c0me3LJIILIIL2.WE0(Reflection.getOrCreateKotlinClass(C0MEY.class), c0me3LJIILIIL2.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS897S0100000_13(this, 587));
        ActivityStack.addAppBackGroundListener(this);
    }
}
