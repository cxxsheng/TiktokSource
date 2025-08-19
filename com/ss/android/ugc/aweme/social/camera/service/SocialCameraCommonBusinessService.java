package com.ss.android.ugc.aweme.social.camera.service;

import X.C035Q;
import androidx.lifecycle.ViewModel;
import com.google.gson.GsonBuilder;
import com.ss.android.ugc.aweme.familiar.api.SocialFamiliarSettingData;
import com.ss.android.ugc.aweme.familiar.service.ISocialCommonBusinessInnerService;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SocialCameraCommonBusinessService implements ISocialCommonBusinessInnerService {
    public static volatile SocialCameraCommonBusinessService LIZIZ;

    public static SocialCameraCommonBusinessService LJIILIIL() {
        if (LIZIZ == null) {
            synchronized (SocialCameraCommonBusinessService.class) {
                if (LIZIZ == null) {
                    LIZIZ = new SocialCameraCommonBusinessService();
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
    public final void LJIIJ() {
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.ISocialCommonBusinessInnerService
    public final void LJIIL(SocialFamiliarSettingData socialFamiliarSettingData) {
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.ISocialCommonBusinessInnerService
    public final List<C035Q> LJIIIZ() {
        return CollectionsKt__CollectionsJVMKt.listOf(new C035Q() { // from class: X.035J
            @Override // X.C035Q
            public final List<Pair<Integer, LegoTask>> createAppLaunchBootFinishTask() {
                return CollectionsKt__CollectionsKt.emptyList();
            }

            @Override // X.C035Q
            public final List<Pair<Integer, LegoTask>> createAppLaunchLegoTask() {
                return CollectionsKt__CollectionsKt.emptyList();
            }
        });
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
}
