package com.ss.android.ugc.aweme.teen.detailfeed.service;

import X.C1306160jz9;
import X.C1306170jzA;
import android.view.View;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.detailfeed.api.ITeenDetailFeedService;
import java.util.List;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenDetailFeedServiceImpl implements ITeenDetailFeedService {
    public static volatile TeenDetailFeedServiceImpl LIZ;

    public static TeenDetailFeedServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (TeenDetailFeedServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new TeenDetailFeedServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.teen.detailfeed.api.ITeenDetailFeedService
    public final void openMineWorkDetailFeed(View clickView, String mobEnterFrom, List<? extends Aweme> awemeList) {
        Intrinsics.checkNotNullParameter(clickView, "clickView");
        Intrinsics.checkNotNullParameter(mobEnterFrom, "mobEnterFrom");
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
        Boolean boolLJIJ = UiExtKt.LJIJ();
        if (boolLJIJ != null) {
            boolLJIJ.booleanValue();
            C1306160jz9 c1306160jz9 = new C1306160jz9(null, null, null, null, null, null, null, null, null);
            c1306160jz9.LJIIJ().LJ = clickView;
            c1306160jz9.LJIIJ().LIZ = awemeList;
            c1306160jz9.LJIILIIL(mobEnterFrom);
            c1306160jz9.LJIILLIIL(9);
            c1306160jz9.LJIIJ().LJI = C1306170jzA.LIZ();
            C1306160jz9 c1306160jz9LIZJ = C1306170jzA.LIZJ(c1306160jz9);
            if (c1306160jz9LIZJ != null) {
                C1306170jzA.LIZIZ(c1306160jz9LIZJ);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.detailfeed.api.ITeenDetailFeedService
    public final void openMineWorkDetailFeed(View clickView, String mobEnterFrom, String aid, ViewModel outerViewModel) {
        Intrinsics.checkNotNullParameter(clickView, "clickView");
        Intrinsics.checkNotNullParameter(mobEnterFrom, "mobEnterFrom");
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(outerViewModel, "outerViewModel");
        ALambdaS912S0100000_28 aLambdaS912S0100000_28 = new ALambdaS912S0100000_28(outerViewModel, 442);
        Boolean boolLJIJ = UiExtKt.LJIJ();
        if (boolLJIJ != null) {
            boolLJIJ.booleanValue();
            C1306160jz9 c1306160jz9 = new C1306160jz9(null, null, null, null, null, null, null, null, null);
            c1306160jz9.LJIIJ().LJFF = clickView;
            c1306160jz9.LJIILIIL(mobEnterFrom);
            c1306160jz9.LJIIL(aid);
            c1306160jz9.LJIILLIIL(9);
            c1306160jz9.LJIIJ().LJI = C1306170jzA.LIZ();
            aLambdaS912S0100000_28.invoke(c1306160jz9);
            C1306160jz9 c1306160jz9LIZJ = C1306170jzA.LIZJ(c1306160jz9);
            if (c1306160jz9LIZJ != null) {
                C1306170jzA.LIZIZ(c1306160jz9LIZJ);
            }
        }
    }
}
