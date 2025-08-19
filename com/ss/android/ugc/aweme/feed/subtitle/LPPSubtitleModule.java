package com.ss.android.ugc.aweme.feed.subtitle;

import X.C841570Wt6;
import X.C841600Wt9;
import X.InterfaceC841560Wt5;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPFeedbackAndControlSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelCommonItemView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.ClaInfo;
import com.ss.ugc.aweme.SubtitleItem;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS493S0200000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class LPPSubtitleModule extends LongPressPanelAbsModule {
    public DuxBasicPanel g;
    public DuxBasicPanel h;
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 402));

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LPPSubtitleModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final InterfaceC841560Wt5 LJJ() {
        return LPPFeedbackAndControlSpace.PRIORITY_SUBTITLE_AND_TRANS;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final int LJJIII(LongPressPanelParams params) {
        Aweme aweme;
        ClaInfo claInfo;
        List<SubtitleItem> list;
        Intrinsics.checkNotNullParameter(params, "params");
        C841570Wt6 c841570Wt6 = SubtitleAndTranslationExp.LIZ;
        if (!SubtitleAndTranslationExp.LIZ(params.b) || !AccountProxyService.userService().isLogin() || (aweme = params.getAweme()) == null || (claInfo = aweme.claInfo) == null || (list = claInfo.list) == null || !(!list.isEmpty())) {
            return 8;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIJ(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy<Integer> lazy = LongPressPanelCommonItemView.q;
        LongPressPanelCommonItemView longPressPanelCommonItemViewLIZ = C841600Wt9.LIZ(context, LJIL());
        longPressPanelCommonItemViewLIZ.T1(R.drawable.__res_0x7f082f2f, false);
        longPressPanelCommonItemViewLIZ.d2(R.string.__res_0x7f111afd);
        LJJIJL(longPressPanelCommonItemViewLIZ, new ALambdaS493S0200000_20(this, context, 53));
        return longPressPanelCommonItemViewLIZ;
    }
}
