package com.ss.android.ugc.aweme.commercialize.depend;

import X.C1555470qTG;
import X.InterfaceC1553080qPP;
import android.app.Activity;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import com.ss.android.ugc.aweme.ad.container.api.IAdContainerDependProvider;
import com.ss.android.ugc.aweme.ad.preload.AdLandPagePreloadServiceImpl;
import com.ss.android.ugc.aweme.ad.preload.PreloadAdWebHelper;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.commercialize.feed.FeedLandPageClickUploadExp;
import com.ss.android.ugc.aweme.commercialize.hybrid.AdFeedbackServiceImpl;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.landpage.AdLandpagePlayerService;
import com.ss.android.ugc.aweme.landpage.IAdFeedbackService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class AdContainerDependProviderImpl implements IAdContainerDependProvider {
    public static AdContainerDependProviderImpl LIZIZ() {
        return new AdContainerDependProviderImpl();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0qTG] */
    @Override // com.ss.android.ugc.aweme.ad.container.api.IAdContainerDependProvider
    public final C1555470qTG LIZ() {
        return new InterfaceC1553080qPP() { // from class: X.0qTG
            @Override // X.InterfaceC1553080qPP
            public final void LJ() {
                FeedLandPageClickUploadExp.onLandPageContentLoaded();
            }

            @Override // X.InterfaceC1553080qPP
            public final boolean LJIIIIZZ() {
                IAdFeedbackService iAdFeedbackServiceLJII = AdFeedbackServiceImpl.LJII();
                if (iAdFeedbackServiceLJII != null) {
                    return iAdFeedbackServiceLJII.LJ();
                }
                return false;
            }

            @Override // X.InterfaceC1553080qPP
            public final int LJFF(String str) {
                AdLandPagePreloadServiceImpl.LJIILL().LIZLLL();
                return PreloadAdWebHelper.LIZ.LIZ(str);
            }

            @Override // X.InterfaceC1553080qPP
            public final void LIZLLL(Activity activity, String str) {
                IAdFeedbackService iAdFeedbackServiceLJII;
                IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
                Aweme awemeLJI = iAwemeServiceLJIJI.LJI(str);
                if ((awemeLJI != null || (awemeLJI = iAwemeServiceLJIJI.LJIIJJI(str)) != null) && (iAdFeedbackServiceLJII = AdFeedbackServiceImpl.LJII()) != null) {
                    iAdFeedbackServiceLJII.LIZJ(activity, awemeLJI);
                }
            }

            @Override // X.InterfaceC1553080qPP
            public final void LIZ(Lifecycle lifecycle, View rootView, String creativeId) {
                Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                Intrinsics.checkNotNullParameter(creativeId, "creativeId");
                AdLandpagePlayerService.LIZLLL().LIZ(lifecycle, rootView, creativeId);
            }

            @Override // X.InterfaceC1553080qPP
            public final boolean LIZIZ(Activity activity, String str, Runnable runnable, String str2) {
                IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
                Aweme awemeLJI = iAwemeServiceLJIJI.LJI(str);
                if (awemeLJI == null && (awemeLJI = iAwemeServiceLJIJI.LJIIJJI(str)) == null) {
                    return false;
                }
                IAdFeedbackService iAdFeedbackServiceLJII = AdFeedbackServiceImpl.LJII();
                if (iAdFeedbackServiceLJII != null) {
                    iAdFeedbackServiceLJII.LJI(activity, awemeLJI, runnable, str2);
                    return true;
                }
                return true;
            }

            @Override // X.InterfaceC1553080qPP
            public final void LIZJ(String label, String creativeId, String str, String str2) {
                Intrinsics.checkNotNullParameter(label, "label");
                Intrinsics.checkNotNullParameter(creativeId, "creativeId");
                C19818112Zc c19818112ZcLIZ = AdLogService.LJI().LIZ("views_product_item", label, creativeId, str, str2, null);
                c19818112ZcLIZ.LIZLLL("sticker", "refer");
                c19818112ZcLIZ.LIZ(null);
                c19818112ZcLIZ.LJIIIZ();
            }

            @Override // X.InterfaceC1553080qPP
            public final void LJI(String str, String str2, int i, String str3, Long l, int i2, Long l2) {
                AdLandPagePreloadServiceImpl.LJIILL().LIZLLL();
                PreloadAdWebHelper.LIZ.LJFF(str, str2, i, str3, l, i2, l2);
            }
        };
    }
}
