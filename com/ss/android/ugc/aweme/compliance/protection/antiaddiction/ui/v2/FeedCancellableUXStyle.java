package com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.v2;

import X.C1316320kFX;
import X.C1316710kGA;
import X.C1316730kGC;
import X.C1318010kIG;
import Y.ACListenerS42S0100000_4;
import android.content.Context;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.RemindEvent;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class FeedCancellableUXStyle extends C1316710kGA {
    /* JADX WARN: Illegal instructions before constructor call */
    public FeedCancellableUXStyle(Context context, RemindEvent event, C1316730kGC mainButtonStyle, C1318010kIG awemeConfig, String downgradeInfo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(mainButtonStyle, "mainButtonStyle");
        Intrinsics.checkNotNullParameter(awemeConfig, "awemeConfig");
        Intrinsics.checkNotNullParameter(downgradeInfo, "downgradeInfo");
        String strLJ = C1316320kFX.LJ(new ALambdaS850S0100000_19(context, 395));
        String strLIZLLL = C1316320kFX.LIZLLL(new ALambdaS859S0100000_28(context, 152));
        String string = context.getString(R.string.__res_0x7f111e21);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        super(event, strLJ, strLIZLLL, mainButtonStyle, new C1316730kGC(string, new ACListenerS42S0100000_4(event, 208), null), awemeConfig, false, downgradeInfo, 64);
    }
}
