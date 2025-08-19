package com.ss.android.ugc.aweme.tools.infini.exit.v2;

import X.C1385750m3W;
import X.C716270RwU;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.view.DuxMultiStylePrompt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class ExitDialog {
    public final FragmentActivity LIZ;
    public final DuxMultiStylePrompt LIZIZ;

    public ExitDialog(FragmentActivity activity, C1385750m3W state) {
        DuxMultiStylePrompt duxMultiStylePromptLIZJ;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(state, "state");
        this.LIZ = activity;
        DuxMultiStylePrompt.Style style = DuxMultiStylePrompt.Style.POP_OVER;
        DuxMultiStylePrompt.Style style2 = state.LIZJ;
        if (style == style2) {
            duxMultiStylePromptLIZJ = C716270RwU.LIZ(activity, state.LIZ, state.LIZIZ, new ALambdaS860S0100000_29(this, 943));
        } else {
            duxMultiStylePromptLIZJ = C716270RwU.LIZJ(activity, style2, state.LIZ, state.LIZIZ.LIZ, new ALambdaS860S0100000_29(this, 944));
        }
        this.LIZIZ = duxMultiStylePromptLIZJ;
        duxMultiStylePromptLIZJ.LJ(new ALambdaS913S0100000_29(this, 802));
    }
}
