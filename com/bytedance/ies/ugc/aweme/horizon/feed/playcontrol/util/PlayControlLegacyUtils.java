package com.bytedance.ies.ugc.aweme.horizon.feed.playcontrol.util;

import X.C0G0D;
import X.C1657110t7C;
import X.C1657730t8C;
import X.C1660490tCe;
import X.C21629519e6;
import com.bytedance.android.horizon.base.IPlayController;
import com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS144S0110000_33;
import kotlin.jvm.internal.ALambdaS864S0100000_33;

/* loaded from: classes28.dex */
public final class PlayControlLegacyUtils {
    public static final PlayControlLegacyUtils LIZ = new PlayControlLegacyUtils();

    /* JADX WARN: Removed duplicated region for block: B:30:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZIZ(com.ss.android.ugc.aweme.feed.model.VideoItemParams r6) {
        /*
            r5 = 0
            if (r6 != 0) goto L4
            return r5
        L4:
            com.ss.android.ugc.aweme.feed.model.Aweme r4 = r6.getAweme()
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r6.LJJ()
            java.lang.String r1 = r0.getPhotosKeepPlayerPauseAid()
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r6.LJJ()
            java.lang.String r3 = r0.getPhotosDisableAutoPlayAid()
            if (r1 == 0) goto L5b
            boolean r0 = kotlin.text.StringsKt.isBlank(r1)
            if (r0 != 0) goto L5b
            r0 = 0
        L21:
            r2 = 0
            if (r0 != 0) goto L59
            if (r4 == 0) goto L57
            java.lang.String r0 = r4.getAid()
        L2a:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L59
            r1 = 0
        L31:
            if (r3 == 0) goto L55
            boolean r0 = kotlin.text.StringsKt.isBlank(r3)
            if (r0 != 0) goto L55
            if (r4 == 0) goto L53
            java.lang.String r0 = r4.getAid()
        L3f:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 == 0) goto L55
            r0 = 0
        L46:
            if (r1 == 0) goto L52
            if (r0 != 0) goto L52
            r5 = 1
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r6.LJJ()
            r0.setPhotosDisableAutoPlayAid(r2)
        L52:
            return r5
        L53:
            r0 = r2
            goto L3f
        L55:
            r0 = 1
            goto L46
        L57:
            r0 = r2
            goto L2a
        L59:
            r1 = 1
            goto L31
        L5b:
            r0 = 1
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.horizon.feed.playcontrol.util.PlayControlLegacyUtils.LIZIZ(com.ss.android.ugc.aweme.feed.model.VideoItemParams):boolean");
    }

    public final void LIZLLL(ICommonHorizonView iCommonHorizonView, IPlayController iPlayController, VideoItemParams videoItemParams, C1657110t7C c1657110t7C, boolean z) {
        Aweme aweme;
        if (iCommonHorizonView != null && iPlayController != null && videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
            if (!iCommonHorizonView.isLooping() || !iCommonHorizonView.isSingleLooping()) {
                if (iCommonHorizonView.isPaused()) {
                    C1657730t8C.LIZ(iCommonHorizonView, new ALambdaS864S0100000_33(iPlayController, 51));
                    return;
                }
                if (z) {
                    if (C1660490tCe.LJFF(aweme, iCommonHorizonView.getCurrentPosition()) && iCommonHorizonView.isStoppedByDrag()) {
                        iPlayController.startSingleLoop();
                        return;
                    } else {
                        LIZJ(this, iCommonHorizonView, iPlayController, videoItemParams, c1657110t7C, true, false, 32);
                        return;
                    }
                }
                LIZJ(this, iCommonHorizonView, iPlayController, videoItemParams, c1657110t7C, true, false, 32);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(ICommonHorizonView iCommonHorizonView, IPlayController iPlayController, CommonHorizonConfig commonHorizonConfig, IFeedSlidesPhotosVM iFeedSlidesPhotosVM, VideoItemParams videoItemParams, C1657110t7C c1657110t7C, boolean z) {
        Aweme aweme;
        if (iCommonHorizonView == null || iPlayController == null || commonHorizonConfig == null || iFeedSlidesPhotosVM == null || videoItemParams == null || c1657110t7C == null || (aweme = videoItemParams.getAweme()) == null) {
            return;
        }
        if (C1660490tCe.LJFF(aweme, iCommonHorizonView.getCurrentPosition())) {
            if (C0G0D.LIZLLL((Boolean) iFeedSlidesPhotosVM.NK0().getValue()) && commonHorizonConfig.LJIJJ) {
                iCommonHorizonView.startSingleLoop();
            } else {
                LIZLLL(iCommonHorizonView, iPlayController, videoItemParams, c1657110t7C, z);
            }
        } else if (z) {
            if (!iCommonHorizonView.isStoppedByDrag()) {
                if (iCommonHorizonView.isPaused()) {
                    C1657730t8C.LIZ(iCommonHorizonView, new ALambdaS864S0100000_33(iPlayController, 47));
                } else {
                    C1657730t8C.LIZ(iCommonHorizonView, new ALambdaS864S0100000_33(iPlayController, 48));
                }
            }
        } else if (!LIZIZ(videoItemParams)) {
            if (iCommonHorizonView.isPaused()) {
                C1657730t8C.LIZ(iCommonHorizonView, new ALambdaS864S0100000_33(iPlayController, 49));
            } else {
                C1657730t8C.LIZ(iCommonHorizonView, new ALambdaS864S0100000_33(iPlayController, 50));
            }
        }
        iCommonHorizonView.getCurrentPosition();
    }

    public static void LIZJ(PlayControlLegacyUtils playControlLegacyUtils, ICommonHorizonView iCommonHorizonView, IPlayController iPlayController, VideoItemParams videoItemParams, C1657110t7C c1657110t7C, boolean z, boolean z2, int i) {
        Aweme aweme;
        if ((i & 16) != 0) {
            z = false;
        }
        boolean z3 = true;
        if ((i & 32) != 0) {
            z2 = true;
        }
        playControlLegacyUtils.getClass();
        if (iCommonHorizonView != null && iPlayController != null && videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
            if (C1660490tCe.LJIIJJI(aweme)) {
                if (!AwemeRawAdExtensions.LJIJ(aweme) || !CommonAdDataBaseUtils.LJJJ(aweme) || CommonAdDataBaseUtils.LJJJI(aweme) || iCommonHorizonView.getVideoPlayState() != 3) {
                    z3 = false;
                }
                if (z2 && !z3) {
                    iPlayController.startLoop(false);
                    return;
                }
                return;
            }
            if (!z2 || !C1657730t8C.LIZ(iCommonHorizonView, new ALambdaS144S0110000_33(iPlayController, z, 0)) || !C21629519e6.LJJJLIIL(aweme) || c1657110t7C == null) {
                return;
            }
            c1657110t7C.LIZ = System.currentTimeMillis();
            Function1<? super Long, Unit> function1 = c1657110t7C.LIZIZ;
            if (function1 == null) {
                return;
            }
            function1.invoke(4000L);
        }
    }
}
