package com.ss.android.ugc.aweme.modules.topBar.more;

import X.C841600Wt9;
import X.InterfaceC841560Wt5;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelCommonItemView;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class RelatedReportModule extends LongPressPanelAbsModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "RelatedReportModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final InterfaceC841560Wt5 LJJ() {
        return RelatedPriority.REPORT;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIJ(Context context, ViewGroup viewGroup) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy<Integer> lazy = LongPressPanelCommonItemView.q;
        LongPressPanelCommonItemView longPressPanelCommonItemViewLIZ = C841600Wt9.LIZ(context, LJIL());
        String string = context.getResources().getString(R.string.__res_0x7f117568);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        longPressPanelCommonItemViewLIZ.e2(string);
        longPressPanelCommonItemViewLIZ.setContentDescription(context.getResources().getString(R.string.__res_0x7f117568));
        longPressPanelCommonItemViewLIZ.T1(R.drawable.__res_0x7f083012, false);
        LJJIJL(longPressPanelCommonItemViewLIZ, new ALambdaS497S0200000_24(this, context, 125));
        return longPressPanelCommonItemViewLIZ;
    }
}
