package com.ss.android.ugc.aweme.search.entrance.visual.lpp;

import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.LPPConfigModuleId;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LPPSearchVideoSnapshotModuleFactory implements ILPPConfigModuleFactory {
    public static volatile LPPSearchVideoSnapshotModuleFactory LIZ;

    public static LPPSearchVideoSnapshotModuleFactory LIZJ() {
        if (LIZ == null) {
            synchronized (LPPSearchVideoSnapshotModuleFactory.class) {
                if (LIZ == null) {
                    LIZ = new LPPSearchVideoSnapshotModuleFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory
    public final LongPressPanelAbsModule module() {
        return new LPPSearchVideoSnapshotModule();
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory
    public final LPPConfigModuleId LIZ(LongPressPanelParams lppParams) {
        Intrinsics.checkNotNullParameter(lppParams, "lppParams");
        return LPPConfigModuleId.VIDEO_PICTURE_SEARCH;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003c  */
    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.ILPPConfigModuleFactory
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZIZ(com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams r7) {
        /*
            r6 = this;
            java.lang.String r0 = "lppParams"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.feed.search_picture.ab.VisionSearchVideoLongpressEnableExperiment.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r5 = 0
            if (r0 == 0) goto L64
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.getAweme()
            r4 = 0
            if (r0 == 0) goto L65
            java.util.List<com.ss.android.ugc.aweme.feed.model.BottomBarInfo> r0 = r0.commonBarInfo
            if (r0 == 0) goto L65
            java.util.Iterator r2 = r0.iterator()
        L23:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L65
            java.lang.Object r3 = r2.next()
            com.ss.android.ugc.aweme.feed.model.BottomBarInfo r3 = (com.ss.android.ugc.aweme.feed.model.BottomBarInfo) r3
            java.lang.String r1 = r3.id
            java.lang.String r0 = "video_deconstruct_search"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L23
        L39:
            r2 = 1
            if (r3 == 0) goto L67
            X.0eO7 r1 = com.ss.android.ugc.aweme.feed.bottombar.provider.VideoSearchBarType.Companion
            com.ss.android.ugc.aweme.feed.bottombar.provider.VideoDeconstructSearchExtra r0 = X.C1190020gxp.LJ(r3)
            if (r0 == 0) goto L4c
            int r0 = r0.getEntryType()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
        L4c:
            r1.getClass()
            com.ss.android.ugc.aweme.feed.bottombar.provider.VideoSearchBarType r1 = X.C1091000eO7.LIZ(r4)
            com.ss.android.ugc.aweme.feed.bottombar.provider.VideoSearchBarType r0 = com.ss.android.ugc.aweme.feed.bottombar.provider.VideoSearchBarType.FEED_BOTTOM_BAR
            if (r1 == r0) goto L67
            com.ss.android.ugc.aweme.feed.model.Aweme r3 = r7.getAweme()
            java.lang.String r2 = r7.b
            java.lang.String r1 = "video_visual_longpress"
            com.ss.android.ugc.aweme.feed.search_picture.util.FeedSearchPictureTracker$UnShownReason r0 = com.ss.android.ugc.aweme.feed.search_picture.util.FeedSearchPictureTracker.UnShownReason.VIDEO_DECONSTRUCT_SHIELD
            com.ss.android.ugc.aweme.feed.search_picture.util.FeedSearchPictureTracker.LIZ(r3, r2, r1, r0)
        L64:
            return r5
        L65:
            r3 = r4
            goto L39
        L67:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.entrance.visual.lpp.LPPSearchVideoSnapshotModuleFactory.LIZIZ(com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams):boolean");
    }
}
