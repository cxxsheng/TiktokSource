package com.ss.android.ugc.aweme.storytab.ui;

import X.C11B6;
import X.C2264311DdC;
import android.content.Context;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.familiar.api.SocialFamiliarSettingData;
import com.ss.android.ugc.aweme.mate.guide.AddMateBannerScene;
import com.ss.android.ugc.aweme.mate.guide.ISocialTipBannerProvider;
import com.ss.android.ugc.aweme.mate.guide.SocialTipBannerProviderPriority;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class MomentMigrationBannerProvider implements ISocialTipBannerProvider {
    public static MomentMigrationBannerProvider LIZJ() {
        return new MomentMigrationBannerProvider();
    }

    @Override // com.ss.android.ugc.aweme.mate.guide.ISocialTipBannerProvider
    public final SocialTipBannerProviderPriority getPriority() {
        return SocialTipBannerProviderPriority.MomentMigrationBanner;
    }

    @Override // com.ss.android.ugc.aweme.mate.guide.ISocialTipBannerProvider
    public final boolean LIZ(AddMateBannerScene scene) {
        SocialFamiliarSettingData socialFamiliarSettingData;
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (!MomentService.INSTANCE.LJFF() || scene != AddMateBannerScene.STORY_TAB || (socialFamiliarSettingData = C2264311DdC.LIZIZ.LJIIJJI().get()) == null || !Intrinsics.areEqual(socialFamiliarSettingData.isMomentStoryAssetsMigrated(), Boolean.FALSE)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.mate.guide.ISocialTipBannerProvider
    public final C11B6 LIZIZ(Context context, AddMateBannerScene scene) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scene, "scene");
        return new MomentMigrateBanner(context);
    }
}
