package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage;

import X.C841600Wt9;
import X.InterfaceC841560Wt5;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import bytekn.foundation.logger.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPFeedbackAndControlSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelCommonItemView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeExtension;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LPPIMMessageIndexToPositionModule extends LongPressPanelAbsModule {
    public static final LPPFeedbackAndControlSpace h = LPPFeedbackAndControlSpace.PRIORITY_IM_MEDIA_MESSAGE_INDEX_TO_POSITION;
    public final LPPFeedbackAndControlSpace g = h;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LPPIMMessageIndexToPositionModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final InterfaceC841560Wt5 LJJ() {
        return this.g;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final int LJJIII(LongPressPanelParams params) {
        boolean zLJIIIIZZ;
        Intrinsics.checkNotNullParameter(params, "params");
        Aweme aweme = getAweme();
        if (aweme != null) {
            zLJIIIIZZ = AwemeExtension.LJIIIIZZ(aweme);
        } else {
            zLJIIIIZZ = false;
        }
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("supportIndexToPosition ");
        sb.append(zLJIIIIZZ);
        log.d("ch.kb", StringBuilderCache.release(sb));
        if (zLJIIIIZZ) {
            if (Intrinsics.areEqual(params.b, "chat_setting") || Intrinsics.areEqual(params.b, "chat")) {
                return 0;
            }
            return 8;
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIJ(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy<Integer> lazy = LongPressPanelCommonItemView.q;
        LongPressPanelCommonItemView longPressPanelCommonItemViewLIZ = C841600Wt9.LIZ(context, LJIL());
        longPressPanelCommonItemViewLIZ.e2("定位到聊天位置");
        longPressPanelCommonItemViewLIZ.T1(R.drawable.__res_0x7f082b9d, false);
        longPressPanelCommonItemViewLIZ.f2();
        LJJIJL(longPressPanelCommonItemViewLIZ, new ALambdaS908S0100000_24(this, 432));
        return longPressPanelCommonItemViewLIZ;
    }
}
