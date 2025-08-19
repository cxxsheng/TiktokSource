package com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.quick.presenter;

import X.C866560XsJ;
import X.C866570XsK;
import X.C866580XsL;
import X.C866590XsM;
import X.C938603ev;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.discover.absettings.SearchDoubleColumnCardAddCreateTime;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.model.SearchCardStaggerModel;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.presenter.SearchCardBasePresenter;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.DualColumnCoverStyleUi;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchIterationCodeSettings;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.MixMultiColumnExperiment;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class StaggerCardTextInfoContainerPresenter extends SearchCardBasePresenter {

    /* renamed from: m, reason: collision with root package name */
    public static final int f9466m;
    public static final int n;
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 485));

    static {
        int i;
        int i2;
        if (!SearchIterationCodeSettings.LIZIZ("fix_font_model_height_100_to_98")) {
            i = 84;
        } else {
            i = 86;
        }
        f9466m = i;
        if (!SearchIterationCodeSettings.LIZIZ("fix_font_model_height_100_to_98")) {
            i2 = 90;
        } else {
            i2 = 92;
        }
        n = i2;
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.presenter.SearchCardBasePresenter
    public final void Y(SearchCardStaggerModel model) {
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(model, "model");
        if (MixMultiColumnExperiment.LIZJ) {
            if (W()) {
                Object value = this.l.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                ViewGroup.LayoutParams layoutParams = ((View) value).getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.height = -2;
                    return;
                }
                return;
            }
            Object value2 = DualColumnCoverStyleUi.LIZ.getValue();
            if (!Intrinsics.areEqual(value2, C866560XsJ.LIZIZ) && !Intrinsics.areEqual(value2, C866590XsM.LIZIZ)) {
                if (Intrinsics.areEqual(value2, C866570XsK.LIZIZ)) {
                    i = f9466m;
                } else if (Intrinsics.areEqual(value2, C866580XsL.LIZIZ)) {
                    i = n;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                i = 80;
            }
            if (SearchDoubleColumnCardAddCreateTime.INSTANCE.isEnable()) {
                i2 = 8;
            } else {
                i2 = 0;
            }
            Object value3 = this.l.getValue();
            Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
            ViewGroup.LayoutParams layoutParams2 = ((View) value3).getLayoutParams();
            if (layoutParams2 == null) {
                return;
            }
            layoutParams2.height = (int) C938603ev.LIZ(i + i2);
            return;
        }
        Object value4 = this.l.getValue();
        Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
        ViewGroup.LayoutParams layoutParams3 = ((View) value4).getLayoutParams();
        if (layoutParams3 == null) {
            return;
        }
        layoutParams3.height = -2;
    }
}
