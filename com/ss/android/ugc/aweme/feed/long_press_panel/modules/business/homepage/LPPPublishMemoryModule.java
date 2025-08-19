package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage;

import X.C10W6;
import X.C21621719cq;
import X.C841600Wt9;
import X.InterfaceC841560Wt5;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.loader.SmartCircleImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPShareSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelCommonItemView;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LPPPublishMemoryModule extends LongPressPanelAbsModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LPPPublishMemoryModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final InterfaceC841560Wt5 LJJ() {
        return LPPShareSpace.PRIORITY_FAMILIAR_PUBLISH_MEMORY;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final int LJJIII(LongPressPanelParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!Intrinsics.areEqual(getEnterFrom(), "inside_flashback") || !C21621719cq.LJIJI(getAweme())) {
            return 8;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIJ(Context context, ViewGroup viewGroup) {
        SmartCircleImageView iconImageView;
        Intrinsics.checkNotNullParameter(context, "context");
        UrlModel urlModelLJ = C10W6.LJ(C10W6.LIZJ());
        Lazy<Integer> lazy = LongPressPanelCommonItemView.q;
        LongPressPanelCommonItemView longPressPanelCommonItemViewLIZ = C841600Wt9.LIZ(context, LJIL());
        String string = context.getString(R.string.__res_0x7f11811d);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        longPressPanelCommonItemViewLIZ.e2(string);
        if (urlModelLJ != null) {
            if (longPressPanelCommonItemViewLIZ.a.LIZIZ()) {
                iconImageView = longPressPanelCommonItemViewLIZ.getDarkIconImageView();
            } else {
                iconImageView = longPressPanelCommonItemViewLIZ.getIconImageView();
            }
            if (iconImageView != null) {
                float fApplyDimension = iconImageView.getLayoutParams().width / 2.0f;
                if (fApplyDimension <= 0.0f) {
                    fApplyDimension = TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
                }
                iconImageView.clearColorFilter();
                CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
                builderNewBuilder.cornersRadius(fApplyDimension);
                iconImageView.setCircleOptions(builderNewBuilder.build());
                FrescoHelper.LIZJ(iconImageView, urlModelLJ);
            }
        }
        LJJIJL(longPressPanelCommonItemViewLIZ, new ALambdaS913S0100000_29(this, 330));
        return longPressPanelCommonItemViewLIZ;
    }
}
