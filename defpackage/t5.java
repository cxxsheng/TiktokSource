package defpackage;

import X.C1489940olZ;
import X.C16EJ;
import X.C16EO;
import X.InterfaceC207680168l;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.event.tag.annotation.EventAssembler;
import com.bytedance.event.tag.annotation.EventParams;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.poi.mob.PoiMobUtils;
import com.ss.ugc.aweme.FeedComponentHideCtrl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class t5 extends C16EJ {
    @EventAssembler(targets = {"video_client_show"})
    public final void build(InterfaceC207680168l event, @EventParams(name = "aweme") Aweme aweme, @EventParams(name = "feed_param") FeedParam feedParam) {
        String id;
        boolean z;
        Intrinsics.checkNotNullParameter(event, "event");
        if (aweme == null) {
            return;
        }
        event.put("group_id", aweme.getAid());
        AnchorInfo anchorInfo = aweme.getAnchorInfo();
        Integer type = null;
        if (anchorInfo != null) {
            id = anchorInfo.getId();
        } else {
            id = null;
        }
        event.put("anchor_id", id);
        AnchorInfo anchorInfo2 = aweme.getAnchorInfo();
        if (anchorInfo2 != null) {
            type = anchorInfo2.getType();
        }
        event.put("anchor_number_type", type);
        event.put("group_id", aweme.getAid());
        if (aweme.isLifeItem) {
            event.put("has_life_anchor", ProfileManager.VERSION);
        } else {
            event.put("has_life_anchor", "0");
        }
        FeedComponentHideCtrl feedComponentHideCtrl = aweme.feedComponentHideCtrl;
        int pageType = 0;
        if (feedComponentHideCtrl != null && feedComponentHideCtrl.hideAnchor) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            event.put("hide_anchor", ProfileManager.VERSION);
        } else {
            event.put("hide_anchor", "0");
        }
        if (feedParam != null) {
            pageType = feedParam.getPageType();
        }
        event.put("log_pb", C16EO.LJJIIZ(pageType, aweme));
        PoiMobUtils.LJFF(new C1489940olZ(aweme), event, true);
    }
}
