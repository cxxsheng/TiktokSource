package com.ss.android.ugc.closefriends.camera.shoot.effect;

import X.C1374660lld;
import X.C1773540w8z;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.services.camera.IMomentFilterController;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public /* synthetic */ class MomentFilterWidget$attach$1$1 extends FunctionReferenceImpl implements Function3<C1773540w8z, C1773540w8z, Float, Unit> {
    public MomentFilterWidget$attach$1$1(Object obj) {
        super(3, obj, MomentFilterWidget.class, "setLeftRightFiler", "setLeftRightFiler(Lcom/ss/android/ugc/aweme/closefriends/runtime/widget/FilterItemModel;Lcom/ss/android/ugc/aweme/closefriends/runtime/widget/FilterItemModel;F)V", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(C1773540w8z c1773540w8z, C1773540w8z c1773540w8z2, Float f) {
        invoke(c1773540w8z, c1773540w8z2, f.floatValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C1773540w8z p0, C1773540w8z p1, float f) {
        FilterBean filterBean;
        IMomentFilterController iMomentFilterControllerLIZJ;
        IMomentFilterController iMomentFilterControllerLIZJ2;
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        MomentFilterWidget momentFilterWidget = (MomentFilterWidget) this.receiver;
        momentFilterWidget.getClass();
        FilterBean filterBean2 = p0.LIZ;
        FilterBean filterBean3 = p1.LIZ;
        if (filterBean2 != null) {
            if (filterBean3 != null) {
                IMomentFilterController iMomentFilterControllerLIZJ3 = momentFilterWidget.LIZJ();
                if (iMomentFilterControllerLIZJ3 != null) {
                    ((C1374660lld) iMomentFilterControllerLIZJ3).setLeftRightFilters(filterBean2, 1.0f, filterBean3, 1.0f, f);
                    return;
                }
                return;
            }
            FilterBean filterBean4 = momentFilterWidget.j;
            if (filterBean4 == null || (iMomentFilterControllerLIZJ2 = momentFilterWidget.LIZJ()) == null) {
                return;
            }
            ((C1374660lld) iMomentFilterControllerLIZJ2).setLeftRightFilters(filterBean2, 1.0f, filterBean4, 0.0f, f);
            return;
        }
        if (filterBean3 == null || (filterBean = momentFilterWidget.j) == null || (iMomentFilterControllerLIZJ = momentFilterWidget.LIZJ()) == null) {
            return;
        }
        ((C1374660lld) iMomentFilterControllerLIZJ).setLeftRightFilters(filterBean, 0.0f, filterBean3, 1.0f, f);
    }
}
