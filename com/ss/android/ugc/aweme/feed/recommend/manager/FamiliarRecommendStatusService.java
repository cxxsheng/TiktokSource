package com.ss.android.ugc.aweme.feed.recommend.manager;

import X.AnonymousClass1164;
import X.C035Q;
import X.C430401f9;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.google.gson.GsonBuilder;
import com.ss.android.ugc.aweme.familiar.api.SocialFamiliarSettingData;
import com.ss.android.ugc.aweme.familiar.service.ISocialCommonBusinessInnerService;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FamiliarRecommendStatusService implements ISocialCommonBusinessInnerService {
    public static volatile FamiliarRecommendStatusService LIZIZ;

    public static FamiliarRecommendStatusService LJIILIIL() {
        if (LIZIZ == null) {
            synchronized (FamiliarRecommendStatusService.class) {
                if (LIZIZ == null) {
                    LIZIZ = new FamiliarRecommendStatusService();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.ISocialCommonBusinessInnerService
    public final void LIZ(SocialFamiliarSettingData socialFamiliarSettingData) {
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.ISocialCommonBusinessInnerService
    public final List<BaseComponent<ViewModel>> LIZIZ() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.ISocialCommonBusinessInnerService
    public final List<BaseComponent<ViewModel>> LIZJ() {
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
    public final void LJIIL(SocialFamiliarSettingData socialFamiliarSettingData) {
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
        int iLLLZLL = settings.LLLZLL();
        MutableLiveData<Integer> mutableLiveDataLJIJ = AnonymousClass1164.LIZIZ.LJIIJJI().LJIJ();
        if (mutableLiveDataLJIJ != null) {
            mutableLiveDataLJIJ.postValue(Integer.valueOf(iLLLZLL));
        }
        if (iLLLZLL == 1) {
            FansRecommendVisibilityGuideManager.LIZ.getClass();
            FansRecommendVisibilityGuideManager.LIZJ("FansRecommendVisibilityKeva setEverOpen");
            C430401f9.LIZ().storeBoolean("key_boolean_ever_set", true);
        }
    }
}
