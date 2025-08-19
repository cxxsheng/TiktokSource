package com.ss.android.ugc.aweme.feed.long_press_panel.modules;

import X.C1090680eNb;
import X.InterfaceC841560Wt5;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPRootSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelViewModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LongPressPanelPlaceHolderModule extends LongPressPanelAbsModule {
    public final View g;
    public final LPPRootSpace h;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final boolean handleVisibility(int i) {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LongPressPanelPlaceHolderModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final InterfaceC841560Wt5 LJJ() {
        return this.h;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final void LJJIIJ() {
        MutableLiveData<Long> mutableLiveData;
        LongPressPanelViewModel longPressPanelViewModelLIZLLL = LJIJ().LIZLLL();
        if (longPressPanelViewModelLIZLLL != null && (mutableLiveData = longPressPanelViewModelLIZLLL.u) != null) {
            mutableLiveData.setValue(Long.valueOf(System.currentTimeMillis()));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIJ(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.g;
    }

    public LongPressPanelPlaceHolderModule(View root, C1090680eNb pUIManager, LongPressPanelParams params) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(pUIManager, "pUIManager");
        Intrinsics.checkNotNullParameter(params, "params");
        this.g = root;
        this.d = params;
        this.b = pUIManager;
        this.h = LPPRootSpace.PLACEHOLDER;
    }
}
