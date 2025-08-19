package com.ss.android.ugc.aweme.commercialize.bottombar;

import X.C19818112Zc;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.commercialize.feed.IAdFeedSearchBarMobService;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class AdFeedSearchBarMobServiceImpl implements IAdFeedSearchBarMobService {
    public static volatile AdFeedSearchBarMobServiceImpl LIZ;

    public static AdFeedSearchBarMobServiceImpl LIZJ() {
        if (LIZ == null) {
            synchronized (AdFeedSearchBarMobServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new AdFeedSearchBarMobServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IAdFeedSearchBarMobService
    public final void LIZ(AwemeRawAd awemeRawAd, String searchWord) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(searchWord, "searchWord");
        C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ("draw_ad", awemeRawAd, "othershow", null);
        if (awemeRawAd != null && awemeRawAd.getSearchWordType() == 1) {
            str = "button_bar";
        } else {
            str = "endbar";
        }
        c19818112ZcLJ.LIZLLL(str, "refer");
        c19818112ZcLJ.LIZJ(searchWord, "search_word");
        if (awemeRawAd != null && awemeRawAd.getAdSourceType() == 1) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        c19818112ZcLJ.LIZJ(str2, "aweme_dou_plus");
        c19818112ZcLJ.LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IAdFeedSearchBarMobService
    public final void LIZIZ(AwemeRawAd awemeRawAd, String searchWord) {
        boolean z;
        Object obj;
        String str;
        Intrinsics.checkNotNullParameter(searchWord, "searchWord");
        C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ("draw_ad", awemeRawAd, "otherclick", null);
        if (awemeRawAd != null && awemeRawAd.getSearchWordType() == 1) {
            z = true;
        } else {
            z = false;
        }
        String str2 = "button_bar";
        if (z) {
            obj = "button_bar";
        } else {
            obj = "endbar";
        }
        c19818112ZcLJ.LIZLLL(obj, "refer");
        c19818112ZcLJ.LIZJ(searchWord, "search_word");
        if (awemeRawAd != null && awemeRawAd.getAdSourceType() == 1) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        c19818112ZcLJ.LIZJ(str, "aweme_dou_plus");
        c19818112ZcLJ.LJIIIZ();
        if (!CommonAdDataBaseUtils.LJJJJI(awemeRawAd)) {
            if (awemeRawAd != null) {
                if (awemeRawAd.getPlantGrassType() != 1 && awemeRawAd.getPlantGrassType() != 2) {
                    return;
                }
            } else {
                return;
            }
        }
        C19818112Zc c19818112ZcLIZIZ = AdLogService.LJI().LIZIZ("draw_ad", "click", awemeRawAd, null, Boolean.TRUE, null);
        if (awemeRawAd == null || awemeRawAd.getSearchWordType() != 1) {
            str2 = "endbar";
        }
        c19818112ZcLIZIZ.LIZLLL(str2, "refer");
        c19818112ZcLIZIZ.LIZJ(searchWord, "search_word");
        c19818112ZcLIZIZ.LJIIIZ();
    }
}
