package com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule;

import X.C2383509Fm;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public abstract class BaseLVRecommendModule extends QUIModule {
    public int LJIIZILJ(C2383509Fm model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return 0;
    }

    public BaseLVRecommendModule(ConstraintLayout.LayoutParams layoutParams) {
        super(R.id.smu, layoutParams);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        if (qModel instanceof C2383509Fm) {
            return LJIIZILJ((C2383509Fm) qModel);
        }
        return super.visibility(qModel);
    }

    public BaseLVRecommendModule(int i, int i2) {
        super((i2 & 1) != 0 ? -1 : i, null);
    }
}
