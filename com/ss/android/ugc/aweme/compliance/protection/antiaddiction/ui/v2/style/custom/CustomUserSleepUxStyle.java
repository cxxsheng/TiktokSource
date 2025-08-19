package com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.v2.style.custom;

import X.C1314450kCW;
import X.C1316320kFX;
import X.C1316710kGA;
import X.C1316730kGC;
import X.C1318010kIG;
import Y.ACListenerS42S0100000_4;
import android.content.Context;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.RemindEvent;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic.AntiAddictionNoticeComponent;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes22.dex */
public final class CustomUserSleepUxStyle extends C1316710kGA {
    public CustomUserSleepUxStyle(Context context, RemindEvent event, C1316730kGC mainButtonStyle, C1318010kIG awemeConfig) {
        String strLIZJ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(mainButtonStyle, "mainButtonStyle");
        Intrinsics.checkNotNullParameter(awemeConfig, "awemeConfig");
        ALambdaS859S0100000_28 aLambdaS859S0100000_28 = new ALambdaS859S0100000_28(context, 161);
        AntiAddictionNoticeComponent.a.getClass();
        C1314450kCW c1314450kCWLIZJ = AntiAddictionNoticeComponent.i.LIZLLL.LIZJ();
        if (c1314450kCWLIZJ != null) {
            strLIZJ = c1314450kCWLIZJ.LIZJ();
        } else {
            strLIZJ = null;
        }
        if (strLIZJ == null || StringsKt__StringsKt.isBlank(strLIZJ) || C1316320kFX.LJIIJ(context, strLIZJ, c1314450kCWLIZJ.LIZIZ())) {
            strLIZJ = (String) aLambdaS859S0100000_28.invoke();
        }
        ALambdaS859S0100000_28 aLambdaS859S0100000_282 = new ALambdaS859S0100000_28(context, 162);
        C1314450kCW c1314450kCWLIZJ2 = AntiAddictionNoticeComponent.i.LIZLLL.LIZJ();
        String strLIZIZ = (c1314450kCWLIZJ2 == null || (strLIZIZ = c1314450kCWLIZJ2.LIZIZ()) == null || StringsKt__StringsKt.isBlank(strLIZIZ)) ? (String) aLambdaS859S0100000_282.invoke() : strLIZIZ;
        String string = context.getString(R.string.__res_0x7f111e21);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        super(event, strLIZJ, strLIZIZ, mainButtonStyle, new C1316730kGC(string, new ACListenerS42S0100000_4(event, 214), null), awemeConfig, false, null, 192);
    }
}
