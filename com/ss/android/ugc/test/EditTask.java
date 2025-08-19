package com.ss.android.ugc.test;

import X.C0RYG;
import X.C432070GqA;
import X.C677870Qbe;
import android.app.Activity;
import com.ss.android.ugc.aweme.mediachoose.MediaQueryBusinessManager;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.social.IVideoComposerService;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposerDslKt;
import com.ss.android.ugc.aweme.social.VideoComposerServiceImpl;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS27S0001000_12;
import kotlin.jvm.internal.ALambdaS63S1000000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class EditTask {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ() {
        MediaQueryBusinessManager.LIZIZ.getClass();
        MediaQueryBusinessManager mediaQueryBusinessManagerLIZ = C677870Qbe.LIZ();
        Activity topActivity = ActivityStack.getTopActivity();
        Intrinsics.checkNotNullExpressionValue(topActivity, "getTopActivity(...)");
        String fileLocalUriPath = mediaQueryBusinessManagerLIZ.LIZIZ(topActivity, 1, 1, new C0RYG(null, 0L, 0L, "DESC", null, null, false, false, 1015), 8).get(0).getFileLocalUriPath();
        if (C432070GqA.LIZ()) {
            IComposerService iComposerServiceComposerService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).composerService();
            Activity topActivity2 = ActivityStack.getTopActivity();
            Intrinsics.checkNotNullExpressionValue(topActivity2, "getTopActivity(...)");
            IComposerService.DefaultImpls.startEditor$default(iComposerServiceComposerService, topActivity2, CreationDslKt.infiniEditor(new ALambdaS63S1000000_12(fileLocalUriPath, 189)), null, CreationDslKt.bizData(AFLambdaS365S0000000_12.get$arr$(926)), null, null, null, null, null, 256, null);
            return;
        }
        VideoComposer videoComposer = VideoComposerDslKt.videoComposer(new ALambdaS63S1000000_12(fileLocalUriPath, 192));
        IVideoComposerService iVideoComposerServiceLIZ = VideoComposerServiceImpl.LIZ();
        Activity topActivity3 = ActivityStack.getTopActivity();
        Intrinsics.checkNotNullExpressionValue(topActivity3, "getTopActivity(...)");
        IVideoComposerService.DefaultImpls.preview$default(iVideoComposerServiceLIZ, topActivity3, videoComposer, null, null, 12, null);
    }

    public static void LIZ(int i) {
        if (C432070GqA.LIZ()) {
            IComposerService iComposerServiceComposerService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).composerService();
            Activity topActivity = ActivityStack.getTopActivity();
            Intrinsics.checkNotNullExpressionValue(topActivity, "getTopActivity(...)");
            IComposerService.DefaultImpls.startEditor$default(iComposerServiceComposerService, topActivity, CreationDslKt.infiniEditor(new ALambdaS27S0001000_12(i, 8)), null, CreationDslKt.bizData(AFLambdaS365S0000000_12.get$arr$(925)), null, null, null, null, null, 256, null);
            return;
        }
        VideoComposer videoComposer = VideoComposerDslKt.videoComposer(new ALambdaS27S0001000_12(i, 10));
        IVideoComposerService iVideoComposerServiceLIZ = VideoComposerServiceImpl.LIZ();
        Activity topActivity2 = ActivityStack.getTopActivity();
        Intrinsics.checkNotNullExpressionValue(topActivity2, "getTopActivity(...)");
        IVideoComposerService.DefaultImpls.preview$default(iVideoComposerServiceLIZ, topActivity2, videoComposer, null, null, 12, null);
    }
}
