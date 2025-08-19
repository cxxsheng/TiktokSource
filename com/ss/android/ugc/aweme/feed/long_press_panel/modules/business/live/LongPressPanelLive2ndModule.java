package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.live;

import X.C1090680eNb;
import X.C1092860eR7;
import X.InterfaceC841560Wt5;
import Y.AComparatorS77S0000000_24;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.feed.long_press_panel.ItemType;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPPanelSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPLiveDefaultItemModule;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LongPressPanelLive2ndModule extends LongPressPanelAbsModule {
    public final View g;
    public final LPPPanelSpace h;

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final void LJJIIJ() {
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LongPressPanelLive2ndModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final InterfaceC841560Wt5 LJJ() {
        return this.h;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final List<QUIModule> LJJIJLIJ() {
        ArrayList arrayList = new ArrayList();
        List<C1092860eR7> list = LJIL().F;
        if (list != null) {
            for (C1092860eR7 c1092860eR7 : list) {
                if (c1092860eR7.LIZJ == ItemType.LIVE_2ND.getValue()) {
                    arrayList.add(new LPPLiveDefaultItemModule(c1092860eR7));
                }
            }
        }
        return CollectionsKt___CollectionsKt.toMutableList((Collection) CollectionsKt___CollectionsKt.sortedWith(arrayList, new AComparatorS77S0000000_24(8)));
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final int LJJIII(LongPressPanelParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        List<QUIModule> subModules = getSubModules();
        if (subModules != null && !subModules.isEmpty()) {
            return 0;
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIJ(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.g;
    }

    public LongPressPanelLive2ndModule(View root, C1090680eNb pUIManager, LongPressPanelParams params) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(pUIManager, "pUIManager");
        Intrinsics.checkNotNullParameter(params, "params");
        this.g = root;
        this.h = LPPPanelSpace.PRIORITY_LIVE_2TH;
        this.d = params;
        this.b = pUIManager;
    }
}
