package com.ss.android.ugc.aweme.awemepaas_adapt.douyin;

import X.C1365220lWP;
import X.C19362310iI;
import X.C20639015ij;
import X.C442201h3;
import android.content.Context;
import com.ss.android.ugc.aweme.awemepaas_adapt.service.IFamiliarPageFlavorService;
import com.ss.android.ugc.aweme.familiar.friends_story.exp.StoryExpManager;
import com.ss.android.ugc.aweme.familiar.multitab.ui.FamiliarPagerBuilder;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class FamiliarPageFlavorServiceImpl implements IFamiliarPageFlavorService {
    public static volatile FamiliarPageFlavorServiceImpl LIZ;

    public static FamiliarPageFlavorServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (FamiliarPageFlavorServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new FamiliarPageFlavorServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.IFamiliarPageFlavorService
    public final Integer getIndicatorVisibilityOnSwipeRefreshOverScroll() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.IFamiliarPageFlavorService
    public final Integer getTabTitleLayoutVisibilityOnSwipeRefreshStartManually() {
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.IFamiliarPageFlavorService
    public final boolean shouldForceSwitchToFriendsFeed() {
        return C20639015ij.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.IFamiliarPageFlavorService
    public final String getFamiliarHomeTabTitle(String defaultTitle) {
        Intrinsics.checkNotNullParameter(defaultTitle, "defaultTitle");
        return "朋友";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.IFamiliarPageFlavorService
    public final List<C1365220lWP> buildFamiliarPageTab(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        FamiliarPagerBuilder familiarPagerBuilder = new FamiliarPagerBuilder(context);
        Lazy lazy = StoryExpManager.LIZ;
        if (C19362310iI.LIZIZ.LJIIIIZZ() && StoryExpManager.LIZ()) {
            return CollectionsKt__CollectionsJVMKt.listOf(familiarPagerBuilder.LIZJ.getValue());
        }
        if (C442201h3.LIZ()) {
            return CollectionsKt__CollectionsJVMKt.listOf(familiarPagerBuilder.LIZIZ.getValue());
        }
        return CollectionsKt__CollectionsKt.listOf((Object[]) new C1365220lWP[]{familiarPagerBuilder.LIZ.getValue(), familiarPagerBuilder.LIZIZ.getValue()});
    }
}
