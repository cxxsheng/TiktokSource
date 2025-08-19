package com.ss.android.ugc.aweme.familiar.service;

import X.C035Q;
import androidx.lifecycle.ViewModel;
import com.google.gson.GsonBuilder;
import com.ss.android.ugc.aweme.familiar.api.SocialFamiliarSettingData;
import com.ss.android.ugc.aweme.familiar.landing.component.MAFamiliarTabColdLaunchRequestComponent;
import com.ss.android.ugc.aweme.familiar.landing.component.MASaveLandingFieldComponent;
import com.ss.android.ugc.aweme.familiar.repetition.VideoRecordInitTask;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FamiliarTabSocialCommonBusinessService implements ISocialCommonBusinessInnerService {
    public static volatile FamiliarTabSocialCommonBusinessService LIZIZ;

    public static FamiliarTabSocialCommonBusinessService LJIILIIL() {
        if (LIZIZ == null) {
            synchronized (FamiliarTabSocialCommonBusinessService.class) {
                if (LIZIZ == null) {
                    LIZIZ = new FamiliarTabSocialCommonBusinessService();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.ISocialCommonBusinessInnerService
    public final void LIZ(SocialFamiliarSettingData socialFamiliarSettingData) {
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
    public final void LJIIJ() {
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.ISocialCommonBusinessInnerService
    public final void LJIIL(SocialFamiliarSettingData socialFamiliarSettingData) {
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.ISocialCommonBusinessInnerService
    public final List<BaseComponent<ViewModel>> LIZIZ() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.ISocialCommonBusinessInnerService
    public final List<C035Q> LJIIIZ() {
        return CollectionsKt__CollectionsJVMKt.listOf(new C035Q() { // from class: X.035S
            @Override // X.C035Q
            public final List<Pair<Integer, LegoTask>> createAppLaunchBootFinishTask() {
                return null;
            }

            @Override // X.C035Q
            public final List<Pair<Integer, LegoTask>> createAppLaunchLegoTask() {
                return CollectionsKt__CollectionsJVMKt.listOf(TuplesKt.to(9000, new VideoRecordInitTask()));
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.ISocialCommonBusinessInnerService
    public final List<BaseComponent<ViewModel>> LIZJ() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new BaseComponent[]{new MASaveLandingFieldComponent(), new MAFamiliarTabColdLaunchRequestComponent()});
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.ISocialCommonBusinessInnerService
    public final List<BaseComponent<ViewModel>> LJ() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(FamiliarTabService.INSTANCE.dotService().LJIJI());
        return arrayList;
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
        FamiliarTabService.INSTANCE.dotService().LJIL(Integer.valueOf(settings.LLILZIL()));
    }
}
