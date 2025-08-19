package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.bcm;

import X.InterfaceC1659530tB6;
import com.bytedance.android.bcm.api.BcmSDK;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.enterprise.settings.EnterpriseAnchorRangeSetting;
import com.ss.android.ugc.aweme.feed.model.Anchor;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.live.NewLiveRoomStruct;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class FeedBcmComponent extends AbsFeedComponent {
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FeedBcmComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJIIIZ() {
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null) {
            try {
                BcmParams bcmParams = new BcmParams();
                if (currentAweme.getNewRoomStruct() != null) {
                    NewLiveRoomStruct newRoomStruct = currentAweme.getNewRoomStruct();
                    Intrinsics.checkNotNull(newRoomStruct);
                    bcmParams.put("room_id", newRoomStruct.id);
                }
                if (StringExtKt.isNotNullOrEmpty(currentAweme.getAid())) {
                    bcmParams.put("video_id", currentAweme.getAid());
                }
                bcmParams.put("group_id", currentAweme.getAid());
                bcmParams.put("author_id", currentAweme.getAuthorUid());
                if (currentAweme.getAnchor() != null) {
                    Anchor anchor = currentAweme.getAnchor();
                    Intrinsics.checkNotNull(anchor);
                    bcmParams.put("anchor_id", anchor.getAnchorId());
                }
                bcmParams.put("aweme_type", currentAweme.getAwemeType());
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(currentAweme);
                if (awemeRawAdLIZIZ != null) {
                    bcmParams.put("cid", awemeRawAdLIZIZ.getCreativeId());
                    bcmParams.put("log_extra", awemeRawAdLIZIZ.getLogExtra());
                }
                AnchorInfo anchorInfo = currentAweme.getAnchorInfo();
                if (anchorInfo != null) {
                    int[] iArr = EnterpriseAnchorRangeSetting.LIZ;
                    Integer type = anchorInfo.getType();
                    Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                    if (EnterpriseAnchorRangeSetting.LIZ(type.intValue())) {
                        bcmParams.put("component_id", anchorInfo.getId());
                    }
                }
                bcmParams.put("request_id", currentAweme.getRequestId());
                BcmSDK.setPageParams(PageFinder.via(getFragment()), "page_show", bcmParams);
                if (StringExtKt.isNotNullOrEmpty(currentAweme.respFrom)) {
                    BcmParams bcmParams2 = new BcmParams();
                    bcmParams2.put("resp_from", currentAweme.respFrom);
                    BtmSDK.INSTANCE.setBcmPageParams(PageFinder.via(getFragment()), bcmParams2, false);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.con6.bc.fee238", "sebcmpagp", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedBcmComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }
}
