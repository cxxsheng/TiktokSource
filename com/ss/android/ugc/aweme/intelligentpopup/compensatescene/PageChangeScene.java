package com.ss.android.ugc.aweme.intelligentpopup.compensatescene;

import X.AbstractC1103200ehn;
import X.C1025390cgI;
import X.C1103230ehq;
import X.C390401Wx;
import X.InterfaceC1101920efj;
import Y.AObjectS163S0100000_25;
import com.ss.android.ugc.aweme.intelligentpopup.IntelligentPopupExperiment;
import com.ss.android.ugc.aweme.task.utils.ThreadPoolUtils;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class PageChangeScene extends AbstractC1103200ehn<C1025390cgI> {
    public static final List<String> LJI = CollectionsKt__CollectionsKt.mutableListOf("recommend");
    public C1025390cgI LIZLLL;
    public final List<String> LJ;
    public final AObjectS163S0100000_25 LJFF;

    public PageChangeScene() {
        List<String> listLIZIZ;
        C390401Wx c390401WxLIZIZ = ((C1103230ehq) IntelligentPopupExperiment.LIZIZ.getValue()).LIZIZ();
        this.LJ = (c390401WxLIZIZ == null || (listLIZIZ = c390401WxLIZIZ.LIZIZ()) == null) ? LJI : listLIZIZ;
        this.LJFF = new AObjectS163S0100000_25(this, 11);
    }

    @Override // X.C1101930efk
    public final void LIZ(InterfaceC1101920efj<Boolean> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        super.LIZ(observer);
        ThreadPoolUtils threadPoolUtils = ThreadPoolUtils.INSTANCE;
        ALambdaS856S0100000_25 aLambdaS856S0100000_25 = new ALambdaS856S0100000_25(this, 204);
        threadPoolUtils.getClass();
        ThreadPoolUtils.LJ(aLambdaS856S0100000_25);
    }

    @Override // X.C1101930efk
    public final void LIZJ(InterfaceC1101920efj<Boolean> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        super.LIZJ(observer);
        ThreadPoolUtils threadPoolUtils = ThreadPoolUtils.INSTANCE;
        ALambdaS856S0100000_25 aLambdaS856S0100000_25 = new ALambdaS856S0100000_25(this, 205);
        threadPoolUtils.getClass();
        ThreadPoolUtils.LJ(aLambdaS856S0100000_25);
    }
}
