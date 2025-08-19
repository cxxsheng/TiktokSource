package com.ss.android.ugc.aweme.longervideo.landscape.cast.uimodule;

import X.C1D7C;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.longervideo.landscape.cast.presenter.SVLandscapeCastUIPresenter;
import com.ss.android.ugc.aweme.projectscreen_api.experiment.SVCastIconShowExperiment;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class SVLandscapeCastUIModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "SVLandscapeCastUIModule";
    }

    public SVLandscapeCastUIModule() {
        super(-1, null);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        Fragment fragment = getUiManager().getFragment();
        Intrinsics.checkNotNull(fragment);
        return new SVLandscapeCastUIPresenter(fragment);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        if (!C1D7C.LIZIZ()) {
            return 8;
        }
        if (!SVCastIconShowExperiment.LIZ() && !C1D7C.LIZ()) {
            if ((!C1D7C.LJ() && !C1D7C.LJI()) || !C1D7C.LIZIZ()) {
                return 8;
            }
            return 0;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new FrameLayout(context);
    }
}
