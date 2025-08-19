package com.ss.android.ugc.aweme.common;

import X.C035Q;
import X.C8293035s;
import androidx.lifecycle.ViewModel;
import com.google.gson.GsonBuilder;
import com.ss.android.ugc.aweme.aggregation.component.MAStoryLoopPlayComponent;
import com.ss.android.ugc.aweme.aggregation.story.service.MAFamiliarStory24Component;
import com.ss.android.ugc.aweme.familiar.api.SocialFamiliarSettingData;
import com.ss.android.ugc.aweme.familiar.service.ISocialCommonBusinessInnerService;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FamiliarFeedSocialCommonBusinessInnerService implements ISocialCommonBusinessInnerService {
    public static volatile FamiliarFeedSocialCommonBusinessInnerService LIZIZ;

    public static FamiliarFeedSocialCommonBusinessInnerService LJIILIIL() {
        if (LIZIZ == null) {
            synchronized (FamiliarFeedSocialCommonBusinessInnerService.class) {
                if (LIZIZ == null) {
                    LIZIZ = new FamiliarFeedSocialCommonBusinessInnerService();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.ISocialCommonBusinessInnerService
    public final List<BaseComponent<ViewModel>> LIZIZ() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.ISocialCommonBusinessInnerService
    public final List<BaseComponent<ViewModel>> LJ() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.ISocialCommonBusinessInnerService
    public final void LJFF() {
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.ISocialCommonBusinessInnerService
    public final void LJI() {
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.ISocialCommonBusinessInnerService
    public final void LJII() {
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.ISocialCommonBusinessInnerService
    public final List<C035Q> LJIIIZ() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.ISocialCommonBusinessInnerService
    public final void LJIIJ() {
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.ISocialCommonBusinessInnerService
    public final List<BaseComponent<ViewModel>> LIZJ() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new BaseComponent[]{new MAStoryLoopPlayComponent(), new MAFamiliarStory24Component()});
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.ISocialCommonBusinessInnerService
    public final void LJIIL(SocialFamiliarSettingData socialFamiliarSettingData) {
        LIZ(socialFamiliarSettingData);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.ISocialCommonBusinessInnerService
    public final void LIZLLL(GsonBuilder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.ISocialCommonBusinessInnerService
    public final void LJIIIIZZ(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.ISocialCommonBusinessInnerService
    public final void LJIIJJI(PushSettings settings) {
        Intrinsics.checkNotNullParameter(settings, "settings");
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.ISocialCommonBusinessInnerService
    public final void LIZ(SocialFamiliarSettingData socialFamiliarSettingData) {
        Boolean boolIsCfStoryNewStyle;
        if (socialFamiliarSettingData != null && (boolIsCfStoryNewStyle = socialFamiliarSettingData.isCfStoryNewStyle()) != null) {
            C8293035s.LIZ().storeBoolean("key_fusion_is_cf_story_new_style", boolIsCfStoryNewStyle.booleanValue());
        }
    }
}
