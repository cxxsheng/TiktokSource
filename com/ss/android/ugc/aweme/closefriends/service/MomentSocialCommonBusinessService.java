package com.ss.android.ugc.aweme.closefriends.service;

import X.C035B;
import X.C035Q;
import X.C039I;
import X.C1407020mbp;
import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.GsonBuilder;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.closefriends.homepage.ProfileMomentStateComponent;
import com.ss.android.ugc.aweme.familiar.api.SocialFamiliarSettingData;
import com.ss.android.ugc.aweme.familiar.service.ISocialCommonBusinessInnerService;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MomentSocialCommonBusinessService implements ISocialCommonBusinessInnerService {
    public static volatile MomentSocialCommonBusinessService LIZIZ;

    public static MomentSocialCommonBusinessService LJIILIIL() {
        if (LIZIZ == null) {
            synchronized (MomentSocialCommonBusinessService.class) {
                if (LIZIZ == null) {
                    LIZIZ = new MomentSocialCommonBusinessService();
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
        return CollectionsKt__CollectionsJVMKt.listOf(new C035Q() { // from class: X.035C
            @Override // X.C035Q
            public final List<Pair<Integer, LegoTask>> createAppLaunchLegoTask() {
                return null;
            }

            @Override // X.C035Q
            public final List<Pair<Integer, LegoTask>> createAppLaunchBootFinishTask() {
                return CollectionsKt__CollectionsJVMKt.listOf(TuplesKt.to(8800, C035B.LIZIZ.LIZIZ()));
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.ISocialCommonBusinessInnerService
    public final List<BaseComponent<ViewModel>> LIZJ() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new BaseComponent[]{new ProfileMomentStateComponent(), C035B.LIZIZ.LIZ()});
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.ISocialCommonBusinessInnerService
    public final void LJIIJ() {
        ALog.i("moment_bAccountDemotionEnable", "when bAccountDemotionEnable change , send refresh event to im skyline");
        EventBusWrapper.post(new C1407020mbp(6, null));
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.ISocialCommonBusinessInnerService
    public final void LIZ(SocialFamiliarSettingData socialFamiliarSettingData) {
        MomentService.INSTANCE.LJIIIIZZ();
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
    public final void LJIIL(SocialFamiliarSettingData socialFamiliarSettingData) {
        CompositeDisposable compositeDisposable = C039I.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update obd from setting: isShowCfCommentObd=");
        sb.append(socialFamiliarSettingData.isShowCfCommentObd());
        StringBuilderCache.release(sb);
        Boolean boolIsShowCfCommentObd = socialFamiliarSettingData.isShowCfCommentObd();
        if (boolIsShowCfCommentObd != null) {
            C039I.LIZ().storeBoolean("key_obd_show_comment", boolIsShowCfCommentObd.booleanValue());
        }
    }
}
