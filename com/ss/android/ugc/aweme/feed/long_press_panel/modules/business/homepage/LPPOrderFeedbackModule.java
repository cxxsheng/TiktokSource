package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage;

import X.C841600Wt9;
import X.InterfaceC841560Wt5;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPFeedbackAndControlSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelCommonItemView;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LPPOrderFeedbackModule extends LongPressPanelAbsModule {
    public static final /* synthetic */ int h = 0;
    public final LPPFeedbackAndControlSpace g = LPPFeedbackAndControlSpace.PRIORITY_ORDER_FEEDBACK;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LPPOrderFeedbackModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final InterfaceC841560Wt5 LJJ() {
        return this.g;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIJ(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy<Integer> lazy = LongPressPanelCommonItemView.q;
        LongPressPanelCommonItemView longPressPanelCommonItemViewLIZ = C841600Wt9.LIZ(context, LJIL());
        String string = context.getString(R.string.__res_0x7f111b60);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        longPressPanelCommonItemViewLIZ.e2(string);
        longPressPanelCommonItemViewLIZ.T1(R.drawable.__res_0x7f081520, false);
        longPressPanelCommonItemViewLIZ.H1();
        LJJIJL(longPressPanelCommonItemViewLIZ, new ALambdaS497S0200000_24(this, context, 89));
        return longPressPanelCommonItemViewLIZ;
    }

    public static Uri LJJIL(Uri uri, String str, String str2) {
        if (str != null && str2 != null) {
            Uri.Builder builderBuildUpon = uri.buildUpon();
            if (TextUtils.isEmpty(uri.getQueryParameter(str))) {
                builderBuildUpon.appendQueryParameter(str, str2);
            } else {
                builderBuildUpon.clearQuery();
                for (String str3 : uri.getQueryParameterNames()) {
                    if (!Intrinsics.areEqual(str3, str)) {
                        Iterator<String> it = uri.getQueryParameters(str3).iterator();
                        while (it.hasNext()) {
                            builderBuildUpon.appendQueryParameter(str3, it.next());
                        }
                    } else {
                        builderBuildUpon.appendQueryParameter(str3, str2);
                    }
                }
            }
            return builderBuildUpon.build();
        }
        return uri;
    }
}
