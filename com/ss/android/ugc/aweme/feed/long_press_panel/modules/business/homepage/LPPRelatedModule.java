package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage;

import X.C841600Wt9;
import X.InterfaceC841560Wt5;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPFeedbackAndControlSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelCommonItemView;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LPPRelatedModule extends LongPressPanelAbsModule {
    public static final /* synthetic */ int h = 0;
    public final LPPFeedbackAndControlSpace g = LPPFeedbackAndControlSpace.PRIORITY_RELATED;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LPPRelatedModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final InterfaceC841560Wt5 LJJ() {
        return this.g;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIJ(Context context, ViewGroup viewGroup) {
        String str;
        Drawable drawableMutate;
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy<Integer> lazy = LongPressPanelCommonItemView.q;
        LongPressPanelCommonItemView longPressPanelCommonItemViewLIZ = C841600Wt9.LIZ(context, LJIL());
        if (Intrinsics.areEqual(LJIL().b, "homepage_follow")) {
            str = "查看同作者更新";
        } else {
            str = "查看相关推荐";
        }
        longPressPanelCommonItemViewLIZ.e2(str);
        longPressPanelCommonItemViewLIZ.f2();
        Drawable drawable = context.getDrawable(R.drawable.__res_0x7f082f0b);
        if (drawable != null && (drawableMutate = drawable.mutate()) != null) {
            longPressPanelCommonItemViewLIZ.V1(drawableMutate, false);
        }
        LJJIJL(longPressPanelCommonItemViewLIZ, new ALambdaS908S0100000_24(this, 444));
        return longPressPanelCommonItemViewLIZ;
    }
}
