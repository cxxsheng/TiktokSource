package com.ss.android.ugc.aweme.setting.search.privacy;

import X.AbstractC760202rF;
import X.C03BS;
import X.C0W2B;
import X.C2397761Imx;
import X.C855730Xaq;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes13.dex */
public final class LikeAndCommentRegistry extends AbstractC760202rF {
    public static volatile LikeAndCommentRegistry LJ;
    public final String LIZJ = "like_and_comment";
    public final String LIZLLL = "aweme://privacy/setting?sub_page=like_and_comment";

    public static LikeAndCommentRegistry LJI() {
        if (LJ == null) {
            synchronized (LikeAndCommentRegistry.class) {
                if (LJ == null) {
                    LJ = new LikeAndCommentRegistry();
                }
            }
        }
        return LJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZJ;
    }

    @Override // X.AbstractC760302rG, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getPageUrl() {
        return this.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        boolean z = false;
        if (C855730Xaq.LIZJ.LIZ(0, "view_comment_block_keyword") == 1) {
            z = true;
        }
        if (!C0W2B.LIZIZ.LIZ().booleanValue() && !C2397761Imx.LIZIZ.getPushFollowerCommentUtils().canShowSwitch() && !z) {
            return C03BS.LIZ(R.string.__res_0x7f117c14);
        }
        return C03BS.LIZ(R.string.__res_0x7f117e0b);
    }
}
