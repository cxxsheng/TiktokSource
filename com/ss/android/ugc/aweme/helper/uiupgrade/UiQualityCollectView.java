package com.ss.android.ugc.aweme.helper.uiupgrade;

import X.C0Z8X;
import android.view.View;
import com.ss.android.ugc.aweme.flowfeed.collect.CollectHelper;
import com.ss.android.ugc.aweme.flowfeed.collect.CollectView;
import kotlin.jvm.internal.ALambdaS112S0110000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class UiQualityCollectView extends CollectView {
    @Override // com.ss.android.ugc.aweme.flowfeed.collect.CollectView
    public final void LIZLLL(boolean z) {
        new ALambdaS112S0110000_48(z, this, 3).invoke(this.LIZJ);
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.collect.CollectView
    public final void LJ(boolean z) {
        new ALambdaS112S0110000_48(z, this, 4).invoke(this.LIZJ);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public UiQualityCollectView(View rootView, CollectHelper helper, String str) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(helper, "helper");
        if (str == null) {
            if (C0Z8X.LIZ(rootView.getContext())) {
                str = "ui_quality_collect_dark.json";
            } else {
                str = "ui_quality_collect_light.json";
            }
        }
        super(rootView, helper, null, str);
    }
}
