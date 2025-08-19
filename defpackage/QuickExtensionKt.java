package defpackage;

import android.content.Context;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import kotlin.jvm.internal.ALambdaS21S0001000_4;
import kotlin.jvm.internal.ALambdaS55S1000000_4;

/* loaded from: classes45.dex */
public final class QuickExtensionKt {
    public static final void LIZ(QContext qContext, int i) {
        Context context;
        ALambdaS21S0001000_4 aLambdaS21S0001000_4 = new ALambdaS21S0001000_4(i, 0);
        if (qContext != null && (context = qContext.context()) != null) {
            aLambdaS21S0001000_4.invoke(context);
        }
    }

    public static final void LIZIZ(QContext qContext, String str) {
        Context context;
        ALambdaS55S1000000_4 aLambdaS55S1000000_4 = new ALambdaS55S1000000_4(str, 0);
        if (qContext != null && (context = qContext.context()) != null) {
            aLambdaS55S1000000_4.invoke(context);
        }
    }
}
