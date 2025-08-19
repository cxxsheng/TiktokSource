package com.ss.android.ugc.aweme.awemepaas_adapt.maya;

import X.C1365220lWP;
import android.content.Context;
import com.ss.android.ugc.aweme.awemepaas_adapt.service.IFamiliarPageFlavorService;
import com.ss.android.ugc.aweme.familiar.multitab.ui.FamiliarPagerBuilder;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class FamiliarPageFlavorServiceImplForMaya implements IFamiliarPageFlavorService {
    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.IFamiliarPageFlavorService
    public String getFamiliarHomeTabTitle(String defaultTitle) {
        Intrinsics.checkNotNullParameter(defaultTitle, "defaultTitle");
        return defaultTitle;
    }

    public boolean hideStoryIconAndCustomTitleBarSize() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.IFamiliarPageFlavorService
    public boolean shouldForceSwitchToFriendsFeed() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.IFamiliarPageFlavorService
    public Integer getIndicatorVisibilityOnSwipeRefreshOverScroll() {
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.IFamiliarPageFlavorService
    public Integer getTabTitleLayoutVisibilityOnSwipeRefreshStartManually() {
        return 4;
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.IFamiliarPageFlavorService
    public List<C1365220lWP> buildFamiliarPageTab(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return CollectionsKt__CollectionsJVMKt.listOf(new FamiliarPagerBuilder(context).LIZIZ.getValue());
    }
}
