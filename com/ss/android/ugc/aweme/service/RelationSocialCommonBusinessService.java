package com.ss.android.ugc.aweme.service;

import X.C035Q;
import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.GsonBuilder;
import com.ss.android.ugc.aweme.closefriends.relation.sk2.CloseFriendsRelationService;
import com.ss.android.ugc.aweme.common.circle.MAAbFilterComponent;
import com.ss.android.ugc.aweme.common.launch.MARelationComponent;
import com.ss.android.ugc.aweme.common.lego.RelationBootFinishAsSoonLegoTask;
import com.ss.android.ugc.aweme.common.lego.RelationLaunchImmediatelyLegoTask;
import com.ss.android.ugc.aweme.face2face.component.MAShakeAndFriendComponent;
import com.ss.android.ugc.aweme.familiar.api.SocialFamiliarSettingData;
import com.ss.android.ugc.aweme.familiar.service.ISocialCommonBusinessInnerService;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.recommend.MPFRecommendComponent;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.utils.SocialLog;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class RelationSocialCommonBusinessService implements ISocialCommonBusinessInnerService {
    public static volatile RelationSocialCommonBusinessService LIZIZ;

    public static RelationSocialCommonBusinessService LJIILIIL() {
        if (LIZIZ == null) {
            synchronized (RelationSocialCommonBusinessService.class) {
                if (LIZIZ == null) {
                    LIZIZ = new RelationSocialCommonBusinessService();
                }
            }
        }
        return LIZIZ;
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
    public final List<BaseComponent<ViewModel>> LIZIZ() {
        return CollectionsKt__CollectionsJVMKt.listOf(new MPFRecommendComponent());
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.ISocialCommonBusinessInnerService
    public final List<BaseComponent<ViewModel>> LIZJ() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new BaseComponent[]{new MARelationComponent(), new MAAbFilterComponent(), new MAShakeAndFriendComponent()});
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.ISocialCommonBusinessInnerService
    public final List<C035Q> LJIIIZ() {
        SocialLog.LIZ.LIZLLL("relation_launch", "createSocialAppLaunchTask");
        return CollectionsKt__CollectionsJVMKt.listOf(new C035Q() { // from class: X.03CQ
            @Override // X.C035Q
            public final List<Pair<Integer, LegoTask>> createAppLaunchBootFinishTask() {
                SocialLog.LIZ.LIZLLL("relation_launch", "createAppLaunchBootFinishTask");
                return null;
            }

            @Override // X.C035Q
            public final List<Pair<Integer, LegoTask>> createAppLaunchLegoTask() {
                SocialLog.LIZ.LIZLLL("relation_launch", "createSocialAppLaunchTask");
                return CollectionsKt__CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(8000, new RelationLaunchImmediatelyLegoTask()), TuplesKt.to(8900, new RelationBootFinishAsSoonLegoTask())});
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
    public final void LIZ(SocialFamiliarSettingData socialFamiliarSettingData) {
        Long sk2Onboard;
        CloseFriendsRelationService closeFriendsRelationService = CloseFriendsRelationService.LIZIZ;
        if (socialFamiliarSettingData != null) {
            sk2Onboard = socialFamiliarSettingData.getSk2Onboard();
        } else {
            sk2Onboard = null;
        }
        closeFriendsRelationService.p8(sk2Onboard);
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.ISocialCommonBusinessInnerService
    public final void LJIIJJI(PushSettings settings) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        StringBuilder sb = new StringBuilder("load success, ");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("contactUploadFrequency:");
        sb2.append(settings.LJLLI());
        sb.append(StringBuilderCache.release(sb2));
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        SocialLog.LIZ.LIZLLL("familiar_user_settings", string);
        RelationService relationService = RelationService.INSTANCE;
        relationService.setAutoFollowBackToggleStatus(settings.LJJLJLI());
        relationService.f2fService().LIZIZ(settings);
    }
}
