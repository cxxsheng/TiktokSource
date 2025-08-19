package com.bytedance.android.shopping.mall.homepage.card.common.feedback;

import X.C320330CaK;
import com.bytedance.android.shopping.mall.homepage.card.common.feedback.FeedbackData;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class FeedbackModel {
    public final List<C320330CaK> LIZ;
    public final List<C320330CaK> LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;
    public final boolean LJ;
    public final String LJFF;
    public Function1<? super FeedbackData.Item, Unit> LJI;
    public Function0<Unit> LJII;
    public Function0<Unit> LJIIIIZZ;
    public Function0<Unit> LJIIIZ;
    public Function0<Unit> LJIIJ;

    public FeedbackModel(List<C320330CaK> pageOneList, List<C320330CaK> pageTwoList, boolean z, String moreText, boolean z2, String toastMsg) {
        Intrinsics.checkNotNullParameter(pageOneList, "pageOneList");
        Intrinsics.checkNotNullParameter(pageTwoList, "pageTwoList");
        Intrinsics.checkNotNullParameter(moreText, "moreText");
        Intrinsics.checkNotNullParameter(toastMsg, "toastMsg");
        this.LIZ = pageOneList;
        this.LIZIZ = pageTwoList;
        this.LIZJ = z;
        this.LIZLLL = moreText;
        this.LJ = z2;
        this.LJFF = toastMsg;
        this.LJI = AFLambdaS368S0000000_14.get$arr$(120);
        this.LJII = AFLambdaS311S0000000_14.get$arr$(283);
        this.LJIIIIZZ = AFLambdaS311S0000000_14.get$arr$(284);
        this.LJIIIZ = AFLambdaS311S0000000_14.get$arr$(282);
        this.LJIIJ = AFLambdaS311S0000000_14.get$arr$(285);
    }
}
