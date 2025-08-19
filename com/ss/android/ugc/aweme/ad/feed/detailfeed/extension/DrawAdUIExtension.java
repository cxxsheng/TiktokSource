package com.ss.android.ugc.aweme.ad.feed.detailfeed.extension;

import X.C21574619Or;
import com.ss.android.ugc.aweme.ad.feed.detailfeed.AdDetailFeedParam;
import com.ss.android.ugc.aweme.ad.feed.detailfeed.AdDetailFeedRewardModel;
import com.ss.android.ugc.aweme.ad.feed.detailfeed.ab.DrawV2FullscreenAb;
import com.ss.android.ugc.aweme.ad.feed.detailfeed.ui.AdDetailFeedFrontLayerUIModule;
import com.ss.android.ugc.aweme.ad.feed.detailfeed.ui.AdDetailFeedTopUIModule;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailUIConfig;
import com.ss.android.ugc.aweme.draw.model.DrawTrackModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class DrawAdUIExtension extends DetailFeedUIExtension<AdDetailFeedParam> {
    public static final C21574619Or Companion = new Object() { // from class: X.19Or
    };
    public boolean isExitDialogShowing;

    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension
    public DetailUIConfig uiConfig() {
        DetailUIConfig detailUIConfig = new DetailUIConfig();
        detailUIConfig.LIZJ = Boolean.FALSE;
        boolean z = true;
        detailUIConfig.setDisableCoinPendant(true);
        AdDetailFeedRewardModel adDetailFeedRewardModel = ((AdDetailFeedParam) getDetailFeedContext().LJJIL()).getAdDetailFeedRewardModel();
        if (adDetailFeedRewardModel != null && adDetailFeedRewardModel.isV2() && DrawV2FullscreenAb.INSTANCE.get()) {
            z = false;
        }
        detailUIConfig.LIZ = Boolean.valueOf(z);
        return detailUIConfig;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension
    public QUIModule frontLayerUIModule(int i) {
        return new AdDetailFeedFrontLayerUIModule(i, getDetailFeedContext());
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension
    public QUIModule topUIModule(int i) {
        return new AdDetailFeedTopUIModule(i, getDetailFeedContext());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008b A[PHI: r1
      0x008b: PHI (r1v15 java.lang.String) = (r1v2 java.lang.String), (r1v16 java.lang.String) binds: [B:32:0x0089, B:30:0x0086] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008f A[PHI: r1
      0x008f: PHI (r1v14 java.lang.String) = (r1v2 java.lang.String), (r1v15 java.lang.String) binds: [B:32:0x0089, B:34:0x008d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0092 A[PHI: r1 r4
      0x0092: PHI (r1v3 java.lang.String) = (r1v14 java.lang.String), (r1v15 java.lang.String) binds: [B:36:0x0090, B:34:0x008d] A[DONT_GENERATE, DONT_INLINE]
      0x0092: PHI (r4v0 java.lang.String) = (r4v12 java.lang.String), (r4v13 java.lang.String) binds: [B:36:0x0090, B:34:0x008d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x013d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0143  */
    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean interceptOnBack(X.InterfaceC21575019Ov r20) {
        /*
            Method dump skipped, instructions count: 631
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ad.feed.detailfeed.extension.DrawAdUIExtension.interceptOnBack(X.19Ov):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void sendDialogEvent(String str, JSONObject jSONObject) {
        String pageName;
        JSONObject jSONObject2 = jSONObject;
        DrawTrackModel trackModel = ((AdDetailFeedParam) getFeedParam()).getTrackModel();
        if (trackModel != null) {
            DrawTrackModel.Companion.getClass();
            if (Intrinsics.areEqual(trackModel.getPageName(), "game_video_task")) {
                if (jSONObject2 == null) {
                    jSONObject2 = new JSONObject();
                }
                DrawTrackModel trackModel2 = ((AdDetailFeedParam) getFeedParam()).getTrackModel();
                String enterFrom = null;
                if (trackModel2 != null) {
                    pageName = trackModel2.getPageName();
                } else {
                    pageName = null;
                }
                jSONObject2.putOpt("page_name", pageName);
                DrawTrackModel trackModel3 = ((AdDetailFeedParam) getFeedParam()).getTrackModel();
                if (trackModel3 != null) {
                    enterFrom = trackModel3.getEnterFrom();
                }
                jSONObject2.putOpt("enter_from", enterFrom);
                jSONObject2.putOpt("pop_name", "game_video_keep");
                TrackerAttributionWrapper.appLogNewUtilsOnEventV3(str, jSONObject2, "com.ss.android.ugc.aweme.ad.feed.detailfeed.extension.DrawAdUIExtension", "com.ss.android.ugc.aweme.ad.feed.detailfeed.extension.DrawAdUIExtension", "sendDialogEvent", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
            }
        }
    }
}
