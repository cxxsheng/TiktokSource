package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.preview_card;

import X.C1090680eNb;
import android.view.View;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.LongPressPanelConfigModule;
import java.util.List;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "不应该出现预览卡这个通用概念，每个场景都需要细分，也不应该这么写代码")
/* loaded from: classes18.dex */
public final class LongPressPanelConfigFilterModule extends LongPressPanelConfigModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LongPressPanelConfigFilterModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.LongPressPanelConfigModule, com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final List<LongPressPanelAbsModule> LJJIJLIJ() {
        return super.LJJIJLIJ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LongPressPanelConfigFilterModule(View root, C1090680eNb pUIManager, LongPressPanelParams params) {
        super(root, pUIManager, params);
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(pUIManager, "pUIManager");
        Intrinsics.checkNotNullParameter(params, "params");
    }
}
