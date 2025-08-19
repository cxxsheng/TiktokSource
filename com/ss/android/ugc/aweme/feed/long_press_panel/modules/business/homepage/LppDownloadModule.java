package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage;

import X.C1088580eKD;
import X.C1088590eKE;
import X.C20722815wF;
import X.C21629519e6;
import X.C841600Wt9;
import X.InterfaceC841560Wt5;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPFeedbackAndControlSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelCommonItemView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.privacy.model.ActionStatus;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LppDownloadModule extends LongPressPanelAbsModule {
    public final Function1<View, Unit> g = new ALambdaS908S0100000_24(this, 455);

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LppDownloadModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final InterfaceC841560Wt5 LJJ() {
        return LPPFeedbackAndControlSpace.PRIORITY_DOWNLOAD;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final int LJJIII(LongPressPanelParams params) {
        Aweme aweme;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.getAweme() != null && !C21629519e6.LJJJJLL(params.getAweme()) && (aweme = params.getAweme()) != null) {
            C20722815wF c20722815wF = C20722815wF.LIZIZ;
            if (c20722815wF.LJ(aweme).LIZ == ActionStatus.NORMAL && c20722815wF.LJII(new C1088590eKE(new C1088580eKD(getAweme()))).LIZ != ActionStatus.HIDDEN) {
                return 0;
            }
            return 8;
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIJ(Context context, ViewGroup viewGroup) {
        Drawable drawableMutate;
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy<Integer> lazy = LongPressPanelCommonItemView.q;
        LongPressPanelCommonItemView longPressPanelCommonItemViewLIZ = C841600Wt9.LIZ(context, LJIL());
        longPressPanelCommonItemViewLIZ.d2(R.string.__res_0x7f11199c);
        Drawable drawable = ContextCompat.getDrawable(context, R.drawable.__res_0x7f082b4e);
        if (drawable != null && (drawableMutate = drawable.mutate()) != null) {
            longPressPanelCommonItemViewLIZ.V1(drawableMutate, false);
        }
        longPressPanelCommonItemViewLIZ.f2();
        LJJIJL(longPressPanelCommonItemViewLIZ, this.g);
        return longPressPanelCommonItemViewLIZ;
    }
}
