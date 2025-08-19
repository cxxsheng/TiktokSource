package com.ss.android.ugc.aweme.ad.comment;

import X.C19818112Zc;
import com.ss.android.ugc.aweme.ad.comment.service.IAdCommentSearchMobService;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class AdCommentSearchMobServiceImpl implements IAdCommentSearchMobService {
    public static volatile AdCommentSearchMobServiceImpl LIZ;

    public static AdCommentSearchMobServiceImpl LIZLLL() {
        if (LIZ == null) {
            synchronized (AdCommentSearchMobServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new AdCommentSearchMobServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.ad.comment.service.IAdCommentSearchMobService
    public final void LIZIZ(AwemeRawAd awemeRawAd, String searchWord) {
        Intrinsics.checkNotNullParameter(searchWord, "searchWord");
        C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ("draw_ad", awemeRawAd, "othershow", null);
        c19818112ZcLJ.LIZLLL("comment_up", "refer");
        c19818112ZcLJ.LIZJ(searchWord, "search_word");
        c19818112ZcLJ.LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.ad.comment.service.IAdCommentSearchMobService
    public final void LIZJ(AwemeRawAd awemeRawAd, String searchWord) {
        Intrinsics.checkNotNullParameter(searchWord, "searchWord");
        C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ("draw_ad", awemeRawAd, "othershow_fail", null);
        c19818112ZcLJ.LIZLLL("comment_up", "refer");
        c19818112ZcLJ.LIZJ(searchWord, "search_word");
        c19818112ZcLJ.LIZJ("app_tech_problem", "fail_reason");
        c19818112ZcLJ.LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.ad.comment.service.IAdCommentSearchMobService
    public final void LIZ(AwemeRawAd awemeRawAd, String searchWord) {
        boolean z;
        Intrinsics.checkNotNullParameter(searchWord, "searchWord");
        C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ("draw_ad", awemeRawAd, "otherclick", null);
        String str = "comment_up";
        c19818112ZcLJ.LIZLLL("comment_up", "refer");
        c19818112ZcLJ.LIZJ(searchWord, "search_word");
        c19818112ZcLJ.LJIIIZ();
        if (awemeRawAd != null && awemeRawAd.getPlantGrassType() == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z || (awemeRawAd != null && awemeRawAd.getPlantGrassType() == 2)) {
            str = "comments_top_search";
        }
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
        c19818112ZcLIZIZ.LIZLLL(str, "refer");
        c19818112ZcLIZIZ.LIZJ(searchWord, "search_word");
        c19818112ZcLIZIZ.LJIIIZ();
    }
}
