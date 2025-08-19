package com.ss.android.ugc.aweme.poi.photopage.view;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.p;
import com.ss.android.ugc.aweme.metrics.VideoPlayTimeEvent;
import com.ss.android.ugc.aweme.newdetail.component.feed.video.PoiFeedVideoView;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class PoiAlbumVideoView extends PoiFeedVideoView {
    @Override // com.ss.android.ugc.aweme.newdetail.component.feed.video.PoiFeedVideoView, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPausePlay(String str) {
    }

    @Override // com.ss.android.ugc.aweme.newdetail.component.feed.video.PoiFeedVideoView
    public final void LJII() {
        String aid;
        String authorUid;
        super.LJII();
        p shareInfo = getShareInfo();
        if (shareInfo != null && shareInfo.LIZLLL != -1 && this.x != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("enter_from", "poi_page");
            Aweme aweme = getAweme();
            String str = "";
            if (aweme == null || (aid = aweme.getAid()) == null) {
                aid = "";
            }
            linkedHashMap.put("group_id", aid);
            Aweme aweme2 = getAweme();
            if (aweme2 != null && (authorUid = aweme2.getAuthorUid()) != null) {
                str = authorUid;
            }
            linkedHashMap.put("author_id", str);
            linkedHashMap.put("enter_method", "auto");
            Map<String, String> videoPlayMobParams = getVideoPlayMobParams();
            if (videoPlayMobParams != null) {
                linkedHashMap.putAll(videoPlayMobParams);
            }
            VideoPlayTimeEvent videoPlayTimeEvent = new VideoPlayTimeEvent();
            videoPlayTimeEvent.LJJJLIIL = System.currentTimeMillis() - shareInfo.LIZLLL;
            videoPlayTimeEvent.appendExtraParams(linkedHashMap);
            videoPlayTimeEvent.post();
            shareInfo.LIZLLL = -1L;
        }
    }

    @Override // com.ss.android.ugc.aweme.newdetail.component.feed.video.PoiFeedVideoView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.pho28.v.PoiAlbumVideoView", "com_ss_android_ugc_aweme_poi_photopage_view_PoiAlbumVideoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiAlbumVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
