package com.ss.android.ugc.aweme.familiar;

import X.C0S0Y;
import Y.AObjectS22S0210000_17;
import android.view.View;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS885S0100000_1;

/* loaded from: classes12.dex */
public final class FamiliarDraftBegForStayStyleHelper {
    public static final C0S0Y LIZ = new C0S0Y("放弃修改", Integer.valueOf(R.drawable.__res_0x7f082593), true, null, null, 24);
    public static final C0S0Y LIZIZ = new C0S0Y("保存修改", Integer.valueOf(R.drawable.__res_0x7f08259a), false, null, null, 28);
    public static final C0S0Y LIZJ = new C0S0Y("继续拍摄", Integer.valueOf(R.drawable.__res_0x7f082592), false, null, null, 28);

    @JvmStatic
    public static final C0S0Y LIZ(AObjectS22S0210000_17 aObjectS22S0210000_17) {
        return C0S0Y.LIZ(LIZJ, null, new ALambdaS885S0100000_1(aObjectS22S0210000_17, (Function1<? super Boolean, Unit>) 103), 15);
    }

    @JvmStatic
    public static final C0S0Y LIZIZ(Function1<? super View, Unit> function1) {
        return C0S0Y.LIZ(LIZ, null, new ALambdaS885S0100000_1(function1, (Function1<? super Boolean, Unit>) 104), 15);
    }

    @JvmStatic
    public static final C0S0Y LIZJ(Function1<? super View, Unit> function1) {
        return C0S0Y.LIZ(LIZIZ, null, new ALambdaS885S0100000_1(function1, (Function1<? super Boolean, Unit>) 105), 15);
    }

    @JvmStatic
    public static final C0S0Y LIZLLL(Function1<? super View, Unit> function1) {
        return new C0S0Y("保存封面", Integer.valueOf(R.drawable.__res_0x7f082599), false, null, new ALambdaS885S0100000_1(function1, (Function1<? super Boolean, Unit>) 106), 12);
    }
}
