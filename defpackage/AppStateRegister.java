package defpackage;

import Y.AConsumerS89S0100000_1;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class AppStateRegister {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Function1 onChanged) {
        Intrinsics.checkNotNullParameter(onChanged, "onChanged");
        AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS89S0100000_1(new ALambdaS885S0100000_1(onChanged, (Function1<? super Boolean, Unit>) 0), 0));
    }
}
