package com.ss.android.ugc.aweme.commercialize.service;

import X.C1288470jWc;
import X.C1554250qRI;
import X.C1558370qXw;
import X.C18RZ;
import X.C19592211eH;
import X.C19774312Ig;
import X.C21397818hp;
import X.C788050Uoy;
import X.C951690alQ;
import android.content.Context;
import android.net.Uri;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ad.base.lifecycle.player.AdFeedPlayerVM;
import com.ss.android.ugc.aweme.commercialize.utils.TrueViewPlayRecorder;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class CommercializeServiceImpl implements ICommercializeService {
    public static volatile CommercializeServiceImpl LIZ;

    public static CommercializeServiceImpl LJIILIIL() {
        if (LIZ == null) {
            synchronized (CommercializeServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new CommercializeServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeService
    public final C788050Uoy LIZIZ() {
        return C788050Uoy.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeService
    public final void LIZLLL() {
        TrueViewPlayRecorder trueViewPlayRecorder = TrueViewPlayRecorder.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeService
    public final void LJI() {
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeService
    public final void LJII() {
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeService
    public final C19592211eH LIZJ() {
        return new C19592211eH();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeService
    public final C1554250qRI LJ() {
        return new C1554250qRI();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeService
    public final AdRouterTaskFactoryServiceImpl LJIIIIZZ() {
        return new AdRouterTaskFactoryServiceImpl();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeService
    public final SendTrackServiceImpl LJIIIZ() {
        return new SendTrackServiceImpl();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeService
    public final C21397818hp LJIIJ() {
        return new C21397818hp();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeService
    public final C1288470jWc LJIIJJI() {
        return new C1288470jWc();
    }

    public static ICommercializeService LJIIL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICommercializeService.class, false);
        if (serviceFromMap != null) {
            return (ICommercializeService) serviceFromMap;
        }
        return LJIILIIL();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeService
    public final boolean LJFF(Uri uri) {
        return C19774312Ig.LIZIZ(uri, "draw_ad", true, false);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeService
    public final boolean startAdsAppActivity(Context context, String str) {
        return C1558370qXw.LIZ(context, str, "");
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeService
    public final void LIZ(Fragment feedItemFragment, Runnable callBack, Integer num) {
        AdFeedPlayerVM adFeedPlayerVM;
        Intrinsics.checkNotNullParameter(feedItemFragment, "feedItemFragment");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(feedItemFragment, null, true);
        if (viewModelProviderLIZ != null && (adFeedPlayerVM = (AdFeedPlayerVM) viewModelProviderLIZ.get(AdFeedPlayerVM.class)) != null && num != null) {
            num.intValue();
            adFeedPlayerVM.v.setValue(new C18RZ(new ALambdaS835S0100000_4(num, 170), new ALambdaS886S0100000_2(callBack, 191)));
        }
    }
}
