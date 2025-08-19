package com.ss.android.ugc.aweme.closefriends;

import X.C035Q;
import X.C19389610mh;
import X.C8284035j;
import androidx.lifecycle.ViewModel;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.GsonBuilder;
import com.ss.android.ugc.aweme.familiar.api.SocialFamiliarSettingData;
import com.ss.android.ugc.aweme.familiar.service.ISocialCommonBusinessInnerService;
import com.ss.android.ugc.aweme.mate.obd.ui.MateObdTabClickComponent;
import com.ss.android.ugc.aweme.mate.obd.utils.MateObdStateUtils;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FriendsSocialCommonBusinessService implements ISocialCommonBusinessInnerService {
    public static volatile FriendsSocialCommonBusinessService LIZIZ;

    public static FriendsSocialCommonBusinessService LJIILIIL() {
        if (LIZIZ == null) {
            synchronized (FriendsSocialCommonBusinessService.class) {
                if (LIZIZ == null) {
                    LIZIZ = new FriendsSocialCommonBusinessService();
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
    public final List<C035Q> LJIIIZ() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.ISocialCommonBusinessInnerService
    public final void LJIIJ() {
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.ISocialCommonBusinessInnerService
    public final List<BaseComponent<ViewModel>> LIZIZ() {
        return CollectionsKt__CollectionsJVMKt.listOf(new MateObdTabClickComponent());
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.ISocialCommonBusinessInnerService
    public final List<BaseComponent<ViewModel>> LIZJ() {
        ArrayList arrayList = new ArrayList();
        if (C8284035j.LIZ()) {
            arrayList.add(com.ss.android.ugc.aweme.closefriends.relation.sk2.CloseFriendsRelationService.LIZIZ.m8());
        }
        return arrayList;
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
        EventBusWrapper.post(new Object() { // from class: X.01Go
            public final int LIZ = 2;

            public final Object[] LIZ() {
                return new Object[]{Integer.valueOf(this.LIZ)};
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj instanceof C347901Go) {
                    return CheckNpe.checkEqual(((C347901Go) obj).LIZ(), LIZ());
                }
                return false;
            }

            public final int hashCode() {
                return Objects.hash(LIZ());
            }

            public final String toString() {
                return CheckNpe.toStringFormat("CloseFriendsRequestUnreadEvent:%s", LIZ());
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.ISocialCommonBusinessInnerService
    public final void LIZ(SocialFamiliarSettingData socialFamiliarSettingData) {
        int iIntValue;
        if (socialFamiliarSettingData == null) {
            return;
        }
        Lazy lazy = MateObdStateUtils.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update obd from setting: isCompleteMateObd=");
        sb.append(socialFamiliarSettingData.isCompleteMateObd());
        sb.append(", isShowMateObd=");
        sb.append(socialFamiliarSettingData.isShowMateObd());
        sb.append(", isShowStoryObd=");
        sb.append(socialFamiliarSettingData.isShowStoryObd());
        sb.append(", isShowPopObd=");
        sb.append(socialFamiliarSettingData.isShowPopObd());
        sb.append(", isShowMatePublishObd=");
        sb.append(socialFamiliarSettingData.isShowMatePublishObd());
        sb.append(", isShowPopRecommendObd=");
        sb.append(socialFamiliarSettingData.isShowPopRecommendObd());
        C19389610mh.LIZ(StringBuilderCache.release(sb));
        Integer numIsCompleteMateObd = socialFamiliarSettingData.isCompleteMateObd();
        if (numIsCompleteMateObd != null) {
            iIntValue = numIsCompleteMateObd.intValue();
        } else {
            iIntValue = 3;
        }
        MateObdStateUtils.LJFF(iIntValue);
        Keva kevaLIZIZ = MateObdStateUtils.LIZIZ();
        Boolean boolIsShowMateObd = socialFamiliarSettingData.isShowMateObd();
        if (boolIsShowMateObd != null) {
            kevaLIZIZ.storeBoolean("key_obd_show_tab", boolIsShowMateObd.booleanValue());
        }
        Boolean boolIsShowStoryObd = socialFamiliarSettingData.isShowStoryObd();
        if (boolIsShowStoryObd != null) {
            kevaLIZIZ.storeBoolean("key_obd_show_moment", boolIsShowStoryObd.booleanValue());
        }
        Boolean boolIsShowPopObd = socialFamiliarSettingData.isShowPopObd();
        if (boolIsShowPopObd != null) {
            kevaLIZIZ.storeBoolean("key_obd_show_profile", boolIsShowPopObd.booleanValue());
        }
        Boolean boolIsShowMatePublishObd = socialFamiliarSettingData.isShowMatePublishObd();
        if (boolIsShowMatePublishObd != null) {
            kevaLIZIZ.storeBoolean("key_obd_show_publish", boolIsShowMatePublishObd.booleanValue());
        }
        Boolean boolIsShowPopRecommendObd = socialFamiliarSettingData.isShowPopRecommendObd();
        if (boolIsShowPopRecommendObd != null) {
            kevaLIZIZ.storeBoolean("key_obd_show_rec_user_card", boolIsShowPopRecommendObd.booleanValue());
        }
    }
}
