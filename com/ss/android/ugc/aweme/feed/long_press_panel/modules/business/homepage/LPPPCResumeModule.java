package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage;

import X.C1679480thH;
import X.C1D7C;
import X.C841600Wt9;
import X.InterfaceC841560Wt5;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPFeedbackAndControlSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelCommonItemView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeExtensionsKt;
import com.ss.android.ugc.aweme.feed.multi_device_resume.ab.PCResumeLongPressPanelEntranceExp;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LPPPCResumeModule extends LongPressPanelAbsModule {
    public static final /* synthetic */ int h = 0;
    public final LPPFeedbackAndControlSpace g = LPPFeedbackAndControlSpace.PRIORITY_PC_RESUME;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LPPPCResumeModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final InterfaceC841560Wt5 LJJ() {
        return this.g;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final void onShow() {
        String str;
        String string;
        String strLIZJ;
        String aid;
        Integer num;
        String str2 = LJIL().b;
        Aweme aweme = LJIL().getAweme();
        int iIntValue = 0;
        if (aweme != null && aweme.isLive()) {
            str = "live";
        } else {
            str = UGCMonitor.TYPE_VIDEO;
        }
        String str3 = LJIL().d;
        Aweme aweme2 = LJIL().getAweme();
        if (aweme2 != null && (num = aweme2.duration) != null) {
            iIntValue = num.intValue();
        }
        String strValueOf = String.valueOf(iIntValue);
        Aweme aweme3 = LJIL().getAweme();
        String requestId = null;
        if (aweme3 != null) {
            string = Integer.valueOf(aweme3.getAwemeType()).toString();
        } else {
            string = null;
        }
        Aweme aweme4 = LJIL().getAweme();
        if (aweme4 != null) {
            strLIZJ = AwemeExtensionsKt.LIZJ(aweme4);
        } else {
            strLIZJ = null;
        }
        Aweme aweme5 = LJIL().getAweme();
        if (aweme5 != null) {
            aid = aweme5.getAid();
        } else {
            aid = null;
        }
        Aweme aweme6 = LJIL().getAweme();
        if (aweme6 != null) {
            requestId = aweme6.getRequestId();
        }
        C1679480thH.LJIILL(str2, "trans_pannel", str, str3, strValueOf, string, strLIZJ, aid, 1, 0, requestId, false);
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final int LJJIII(LongPressPanelParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!C1D7C.LIZJ()) {
            return 8;
        }
        Lazy lazy = PCResumeLongPressPanelEntranceExp.LIZ;
        if (!PCResumeLongPressPanelEntranceExp.LIZ(params.getAweme(), params.b)) {
            return 8;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIJ(Context context, ViewGroup viewGroup) {
        Drawable drawableMutate;
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy<Integer> lazy = LongPressPanelCommonItemView.q;
        LongPressPanelCommonItemView longPressPanelCommonItemViewLIZ = C841600Wt9.LIZ(context, LJIL());
        Drawable drawable = ContextCompat.getDrawable(context, R.drawable.__res_0x7f082de7);
        if (drawable != null && (drawableMutate = drawable.mutate()) != null) {
            longPressPanelCommonItemViewLIZ.V1(drawableMutate, false);
        }
        longPressPanelCommonItemViewLIZ.d2(R.string.__res_0x7f111c0b);
        LJJIJL(longPressPanelCommonItemViewLIZ, new ALambdaS908S0100000_24(this, 442));
        longPressPanelCommonItemViewLIZ.f2();
        return longPressPanelCommonItemViewLIZ;
    }
}
