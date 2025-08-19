package com.ss.android.ugc.aweme.listen.v2.module.root;

import X.C0YTG;
import X.C0YTN;
import X.C1348320l59;
import X.C1348750l5q;
import X.C1349420l6v;
import X.C20189513sQ;
import X.C20199613u3;
import X.C2184841AVz;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.listen.experiment.ListenAwemePlayerUIShootOptExperiment;
import com.ss.android.ugc.aweme.listen.experiment.ListenAwemePlayerUISimplityOptExperiment;
import com.ss.android.ugc.aweme.listen.v2.experiment.ListenPreRenderVideoExperiments;
import com.ss.android.ugc.aweme.listen.v2.presenter.control.ListenAwemeFastForwardPresenter;
import com.ss.android.ugc.aweme.listen.v2.presenter.control.ListenAwemePlayPresenter;
import com.ss.android.ugc.aweme.listen.v2.presenter.cover.LACommonCoverPresenter;
import com.ss.android.ugc.aweme.listen.v2.presenter.seekbar.LABaseSeekBarPresenter;
import com.ss.android.ugc.aweme.listen.v2.presenter.video.ListenAwemePreRenderPresenter;
import com.ss.android.ugc.aweme.listen.v2.view.ListenAwemeMusicCardPageFragment;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class LAMusicCardPageRootModule extends LACommonPageRootModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LAMusicCardPageRootModule";
    }

    @Override // com.ss.android.ugc.aweme.listen.v2.module.root.LABaseRootModule
    public final RootType LJIIZILJ() {
        return RootType.MUSIC_CARD;
    }

    @Override // com.ss.android.ugc.aweme.listen.v2.module.root.LACommonPageRootModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        return super.subModules();
    }

    @Override // com.ss.android.ugc.aweme.listen.v2.module.root.LACommonPageRootModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter qGroupPresenter = new QGroupPresenter();
        qGroupPresenter.add(new LACommonCoverPresenter(this.b));
        qGroupPresenter.add(new C0YTN(this.b));
        qGroupPresenter.add(new LABaseSeekBarPresenter(this.b));
        qGroupPresenter.add(R.id.n4b, new C1349420l6v(this.b));
        qGroupPresenter.add(new C20199613u3(this.b));
        if (!ListenAwemePlayerUISimplityOptExperiment.LIZ() && !ListenAwemePlayerUIShootOptExperiment.LIZIZ()) {
            qGroupPresenter.add(R.id.n41, new C1348750l5q(this.b));
        }
        qGroupPresenter.add(R.id.n5a, new C20189513sQ(this.b));
        qGroupPresenter.add(R.id.n4x, new ListenAwemePlayPresenter(this.b));
        qGroupPresenter.add(R.id.n4f, new ListenAwemeFastForwardPresenter(this.b));
        qGroupPresenter.add(R.id.uwt, new C0YTG(this.b));
        qGroupPresenter.add(R.id.ch8, new C2184841AVz(this.b));
        qGroupPresenter.add(new C1348320l59(this.b));
        if (ListenPreRenderVideoExperiments.LIZ()) {
            qGroupPresenter.add(new ListenAwemePreRenderPresenter(this.b));
        }
        return qGroupPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LAMusicCardPageRootModule(ListenAwemeMusicCardPageFragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }
}
