package com.ss.android.ugc.aweme.listen.v2.module.root;

import X.C0YTG;
import X.C0YTN;
import X.C1348320l59;
import X.C1348750l5q;
import X.C1349420l6v;
import X.C1400380mR7;
import X.C14KV;
import X.C20189513sQ;
import X.C20199613u3;
import X.C2184841AVz;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.listen.experiment.ListenAwemePlayerUIShootOptExperiment;
import com.ss.android.ugc.aweme.listen.experiment.ListenAwemePlayerUISimplityOptExperiment;
import com.ss.android.ugc.aweme.listen.v2.experiment.ListenPreRenderVideoExperiments;
import com.ss.android.ugc.aweme.listen.v2.experiment.ManualRadioModeExperiment;
import com.ss.android.ugc.aweme.listen.v2.module.sub.LAFavouriteModule;
import com.ss.android.ugc.aweme.listen.v2.module.sub.LAPlayAlarmModule;
import com.ss.android.ugc.aweme.listen.v2.module.sub.LAPlayModeModule;
import com.ss.android.ugc.aweme.listen.v2.module.sub.LAShootModule;
import com.ss.android.ugc.aweme.listen.v2.module.sub.LASpeedModule;
import com.ss.android.ugc.aweme.listen.v2.presenter.control.ListenAwemeFastForwardPresenter;
import com.ss.android.ugc.aweme.listen.v2.presenter.control.ListenAwemePlayPresenter;
import com.ss.android.ugc.aweme.listen.v2.presenter.cover.LACommonCoverPresenter;
import com.ss.android.ugc.aweme.listen.v2.presenter.seekbar.LABaseSeekBarPresenter;
import com.ss.android.ugc.aweme.listen.v2.presenter.video.ListenAwemePreRenderPresenter;
import com.ss.android.ugc.aweme.listen.v2.view.ListenAwemePageFragment;
import com.ss.android.ugc.aweme.listen.v2.viewmodel.ListenAwemeFragmentVM;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public class LACommonPageRootModule extends LABaseRootModule {
    public final Fragment b;
    public final Lazy c;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(C14KV.LIZ((ListenAwemeFragmentVM) this.c.getValue()));
        arrayList.add(C14KV.LIZJ());
        arrayList.add(C14KV.LIZIZ((ListenAwemeFragmentVM) this.c.getValue()));
        arrayList.add(new LAFavouriteModule(this.b, LJIIZILJ()));
        arrayList.add(new LAPlayModeModule(this.b, LJIIZILJ()));
        arrayList.add(new LAPlayAlarmModule(this.b, LJIIZILJ()));
        arrayList.add(new LASpeedModule(this.b, LJIIZILJ()));
        if (ListenAwemePlayerUIShootOptExperiment.LIZ()) {
            arrayList.add(new LAShootModule(this.b, LJIIZILJ()));
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public QIPresenter presenter() {
        QGroupPresenter qGroupPresenter = new QGroupPresenter();
        qGroupPresenter.add(new LACommonCoverPresenter(this.b));
        qGroupPresenter.add(new C0YTN(this.b));
        qGroupPresenter.add(new LABaseSeekBarPresenter(this.b));
        qGroupPresenter.add(new C1349420l6v(this.b));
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
        if (ManualRadioModeExperiment.LIZ().LIZJ()) {
            qGroupPresenter.add(R.id.n3__res_0x7f0a5e39, new C1400380mR7(this.b));
        }
        return qGroupPresenter;
    }

    public LACommonPageRootModule(ListenAwemePageFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.b = fragment;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 435));
    }
}
