package com.ss.android.ugc.aweme.setting.utils.csr;

import X.C19270310Kk;
import X.C20641515j8;
import X.C20641815jB;
import X.C20642015jD;
import Y.AConsumerS129S0100000_42;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS186S0101000_42;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class ColorEffectManager {
    public static final ColorEffectManager LIZ = new ColorEffectManager();

    public static ColorEffectType LIZ() {
        return C20641515j8.LIZ(C20642015jD.LIZJ);
    }

    public static boolean LIZIZ() {
        return C20641515j8.LIZIZ(C20642015jD.LIZJ);
    }

    public static boolean LIZJ() {
        return C20641515j8.LIZIZ(C20642015jD.LIZIZ);
    }

    public static void LJ(int i, String str, Function0 function0, final Function0 function02) {
        C19270310Kk.LIZIZ.LIZJ().LIZIZ(i, str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS129S0100000_42((Function1) new ALambdaS893S0100000_9(function0, (Function0<Unit>) 474), 92), new AConsumerS129S0100000_42((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.setting.utils.csr.ColorEffectManager$setPushSettingValue$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                CrashlyticsWrapper.logException(th);
                function02.invoke();
                return Unit.INSTANCE;
            }
        }, 92));
    }

    public static void LIZLLL(ColorEffectType type, int i, Function0 onSuccessAction, Function0 onFailedAction) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(onSuccessAction, "onSuccessAction");
        Intrinsics.checkNotNullParameter(onFailedAction, "onFailedAction");
        int i2 = C20641815jB.LIZ[type.ordinal()];
        int i3 = 0;
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 == 5) {
                            int i4 = i + 300000;
                            LJ(i4, "color_correct_mode", new ALambdaS186S0101000_42(i4, (int) onSuccessAction, (Function0<Unit>) 1), new ALambdaS873S0100000_42(onFailedAction, 557));
                            return;
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    int i5 = i + 200000;
                    LJ(i5, "color_correct_mode", new ALambdaS186S0101000_42(i5, (int) onSuccessAction, (Function0<Unit>) 4), new ALambdaS873S0100000_42(onFailedAction, 556));
                    return;
                }
                int i6 = i + 100000;
                LJ(i6, "color_correct_mode", new ALambdaS186S0101000_42(i6, (int) onSuccessAction, (Function0<Unit>) 3), new ALambdaS873S0100000_42(onFailedAction, 561));
                return;
            }
            if (i != 0) {
                i3 = i + 100000;
            }
            LJ(i3, "eye_protect_mode", new ALambdaS186S0101000_42(i3, (int) onSuccessAction, (Function0<Unit>) 2), new ALambdaS873S0100000_42(onFailedAction, 560));
            return;
        }
        LJ(0, "color_correct_mode", new ALambdaS873S0100000_42(onSuccessAction, 558), new ALambdaS873S0100000_42(onFailedAction, 559));
    }
}
