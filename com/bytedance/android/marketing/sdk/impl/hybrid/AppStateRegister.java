package com.bytedance.android.marketing.sdk.impl.hybrid;

import Y.AConsumerS126S0100000_39;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS477S0200000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class AppStateRegister {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Function0 onForeground, Function0 onBackground) {
        Intrinsics.checkNotNullParameter(onForeground, "onForeground");
        Intrinsics.checkNotNullParameter(onBackground, "onBackground");
        AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS477S0200000_4(onBackground, (Function0<Unit>) onForeground, (Function0<Unit>) 6), 98));
    }
}
