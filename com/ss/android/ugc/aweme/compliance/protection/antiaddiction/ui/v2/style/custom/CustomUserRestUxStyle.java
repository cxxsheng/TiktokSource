package com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.v2.style.custom;

import X.C1316320kFX;
import X.C1316710kGA;
import X.C1316730kGC;
import X.C1318010kIG;
import Y.ACListenerS42S0100000_4;
import android.content.Context;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.RemindEvent;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class CustomUserRestUxStyle extends C1316710kGA {
    /* JADX WARN: Illegal instructions before constructor call */
    public CustomUserRestUxStyle(Context context, RemindEvent event, C1316730kGC mainButtonStyle, C1318010kIG awemeConfig) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(mainButtonStyle, "mainButtonStyle");
        Intrinsics.checkNotNullParameter(awemeConfig, "awemeConfig");
        String strLIZIZ = C1316320kFX.LIZIZ(new ALambdaS859S0100000_28(context, 159));
        String strLIZ = C1316320kFX.LIZ(new ALambdaS859S0100000_28(context, BalanceExecutionNormalLow.ID));
        String string = context.getString(R.string.__res_0x7f111e21);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        super(event, strLIZIZ, strLIZ, mainButtonStyle, new C1316730kGC(string, new ACListenerS42S0100000_4(event, 213), null), awemeConfig, false, null, 192);
    }
}
