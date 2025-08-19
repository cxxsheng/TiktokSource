package com.ss.android.ugc.aweme.specact.pendant.manager;

import X.C1FPV;
import X.C512390JwQ;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.keva.Keva;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class PendantBubbleManager {
    public final C1FPV LIZ;
    public DuxPopover LIZIZ;

    public PendantBubbleManager(FragmentActivity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1FPV c1fpv = (C1FPV) ViewModelProviders.of(context).get(C1FPV.class);
        this.LIZ = c1fpv;
        c1fpv.g.observe(context, new C512390JwQ(new ALambdaS913S0100000_29(this, 565)));
        c1fpv.f.observe(context, new C512390JwQ(new ALambdaS913S0100000_29(this, 566)));
        Keva.getRepo("pendant_popup_manager");
    }
}
