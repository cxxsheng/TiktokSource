package com.ss.android.ugc.aweme.intelligentpopup.compensatescene;

import X.AbstractC1103200ehn;
import Y.AConsumerS112S0100000_25;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS909S0100000_25;

/* loaded from: classes19.dex */
public final class ForegroundScene extends AbstractC1103200ehn<Boolean> {
    public Boolean LIZLLL;

    public ForegroundScene() {
        AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(this, 129), 79), new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(this, 130), 79));
    }
}
