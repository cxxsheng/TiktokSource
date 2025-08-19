package com.ss.android.ugc.aweme.feed.event;

import X.C1690690tzM;
import X.C2025607pr;
import X.C2025707ps;
import X.C2401111IsM;
import Y.AObjectS753S0100000_44;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService;
import com.ss.android.ugc.aweme.metrics.DislikeEvent;
import com.ss.android.ugc.aweme.profile.model.HotListStruct;
import com.ss.android.ugc.aweme.school.api.SchoolService;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.HashMap;
import org.json.JSONException;

/* loaded from: classes40.dex */
public class DislikeEventV2 extends DislikeEvent {
    public String LJLIIIL;
    public String LJLIIL;

    @Override // com.ss.android.ugc.aweme.metrics.DislikeEvent, X.AbstractC20793016Ib
    public final void LJIIJJI() throws JSONException {
        String str;
        HashMap<String, String> extra;
        super.LJIIJJI();
        LIZLLL("music_id", this.LJLIIIL);
        LIZLLL("video_tag_id", this.LJLIIL);
        LIZLLL(MiPushCommandMessage.KEY_REASON, null);
        C2401111IsM.LIZIZ.LJIJJLI().LIZIZ(this.LJJIIZ, this.LIZJ, "dislike", new AObjectS753S0100000_44(this, 8));
        SchoolService schoolService = SchoolService.INSTANCE;
        Aweme aweme = this.LJJIIZ;
        C2025607pr c2025607pr = new C2025607pr();
        c2025607pr.LIZ = this.LIZJ;
        schoolService.LJ(aweme, new C2025707ps(c2025607pr), new AObjectS753S0100000_44(this, 9));
        Aweme aweme2 = this.LJJIIZ;
        if (aweme2 != null) {
            if (aweme2.isCopyRightLongVideo()) {
                appendExtraParams(ILongVideoPlusService.CC.get().LJIJJ(null, this.LJJIIZ, this.LIZJ));
                LIZLLL("previous_page", this.LIZJ);
            }
            String strLIZ = ISearchService.CC.getOrDefault().LLZZJLIL().LIZ(this.LJJIIZ);
            strLIZ.toString();
            LJI("search_params", strLIZ);
            if (this.LJJIIZ.isSeriesAweme()) {
                Aweme aweme3 = this.LJJIIZ;
                if (aweme3.seriesHighlight != null) {
                    LIZLLL("highlight_id", aweme3.getAid());
                    LIZLLL("ce_item_id", this.LJJIIZ.seriesHighlight.parentItemId);
                    LIZLLL("current_group_type", "highlight");
                } else {
                    LIZLLL("current_group_type", LiveAudienceAvatarConfig.DEFAULT);
                }
            }
            HotListStruct hotListStruct = this.LJJIIZ.getHotListStruct();
            if (hotListStruct != null && (extra = hotListStruct.getExtra()) != null) {
                appendExtraParams(extra);
            }
        }
        if (IMProxy.get().getExperimentService().LJJLJLI(this.LJJIIZ, this.LIZJ)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        LIZLLL("is_unread_share", str);
        LIZLLL("action_moment", String.valueOf(((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition()));
    }
}
