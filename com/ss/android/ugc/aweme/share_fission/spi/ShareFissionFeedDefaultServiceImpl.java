package com.ss.android.ugc.aweme.share_fission.spi;

import android.animation.Animator;
import android.app.Activity;
import android.view.View;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.goldbooster_api.share_fission.model.ShareRightButtonData;
import com.ss.android.ugc.aweme.goldbooster_api.share_fission.spi.IShareFissionFeedService;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes12.dex */
public final class ShareFissionFeedDefaultServiceImpl implements IShareFissionFeedService {
    public static volatile ShareFissionFeedDefaultServiceImpl LIZ;

    public static ShareFissionFeedDefaultServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (ShareFissionFeedDefaultServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new ShareFissionFeedDefaultServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.share_fission.spi.IShareFissionFeedService
    public final boolean isFeedShareDecoupleOptEnable() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.share_fission.spi.IShareFissionFeedService
    public final boolean isInShareFissionFeedPage(Activity activity, String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.share_fission.spi.IShareFissionFeedService
    public final boolean isMatchShareFissionRule() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.share_fission.spi.IShareFissionFeedService
    public final void mobReflowDialogClose(String str) {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.share_fission.spi.IShareFissionFeedService
    public final void mobReflowDialogOpen(String str) {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.share_fission.spi.IShareFissionFeedService
    public final void mobReflowDialogShow(String str) {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.share_fission.spi.IShareFissionFeedService
    public final void mobRightShareButtonClick() {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.share_fission.spi.IShareFissionFeedService
    public final void mobSharePanelShow(Activity activity) {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.share_fission.spi.IShareFissionFeedService
    public final QLiveData<ShareRightButtonData> provideShareRightButtonLiveData(Activity activity) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.share_fission.spi.IShareFissionFeedService
    public final Animator provideShareRightIconSwitchAnimator(View view, View view2) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.share_fission.spi.IShareFissionFeedService
    public final void reflowDone(String str, String str2, String str3, Integer num, String str4) {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.share_fission.spi.IShareFissionFeedService
    public final void shareVideo(Activity activity, String str) {
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.share_fission.spi.IShareFissionFeedService
    public final void tryReflowDone(String str) {
    }

    public static IShareFissionFeedService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IShareFissionFeedService.class, false);
        if (serviceFromMap != null) {
            return (IShareFissionFeedService) serviceFromMap;
        }
        return LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.share_fission.spi.IShareFissionFeedService
    public final boolean isShareFissionInnerFeedSchema(String str) {
        if (str != null && str.length() != 0 && StringsKt__StringsJVMKt.startsWith$default(str, "aweme://aweme/lite_share_video_fission_detaillist", false, 2, null)) {
            return true;
        }
        return false;
    }
}
