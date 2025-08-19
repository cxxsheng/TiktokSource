package com.ss.android.ugc.aweme.listen.v2.module.root;

import X.C0YTG;
import X.C1348320l59;
import X.C1348750l5q;
import X.C14KV;
import X.C20189513sQ;
import X.C2184841AVz;
import X.C853520XTn;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.listen.experiment.ListenAwemePlayerUIShootOptExperiment;
import com.ss.android.ugc.aweme.listen.experiment.ListenAwemePlayerUISimplityOptExperiment;
import com.ss.android.ugc.aweme.listen.utils.ListenAwemeCommonExtKt;
import com.ss.android.ugc.aweme.listen.v2.experiment.ListenPreRenderVideoExperiments;
import com.ss.android.ugc.aweme.listen.v2.module.sub.LAFavouriteModule;
import com.ss.android.ugc.aweme.listen.v2.module.sub.LAPlayAlarmModule;
import com.ss.android.ugc.aweme.listen.v2.module.sub.LAPlayModeModule;
import com.ss.android.ugc.aweme.listen.v2.module.sub.LAShootModule;
import com.ss.android.ugc.aweme.listen.v2.module.sub.LASpeedModule;
import com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeCompilationActionPresenter;
import com.ss.android.ugc.aweme.listen.v2.presenter.compilation.LACompilationDescPresenter;
import com.ss.android.ugc.aweme.listen.v2.presenter.compilation.LACompilationScrollPresenter;
import com.ss.android.ugc.aweme.listen.v2.presenter.compilation.LACompilationSeekBarPresenter;
import com.ss.android.ugc.aweme.listen.v2.presenter.compilation.LACompilationUpdateAwemePresenter;
import com.ss.android.ugc.aweme.listen.v2.presenter.compilation.LACompilationVideoPresenter;
import com.ss.android.ugc.aweme.listen.v2.presenter.control.ListenAwemeFastForwardPresenter;
import com.ss.android.ugc.aweme.listen.v2.presenter.control.ListenAwemePlayPresenter;
import com.ss.android.ugc.aweme.listen.v2.presenter.video.ListenAwemePreRenderPresenter;
import com.ss.android.ugc.aweme.listen.v2.view.ListenAwemeCompilationPageFragment;
import com.ss.android.ugc.aweme.listen.v2.viewmodel.ListenAwemeFragmentVM;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class LACompilationPageRootModule extends LABaseRootModule {
    public final Fragment b;
    public final Lazy c;
    public final ArrayList<QUIModule> d;

    @Override // com.ss.android.ugc.aweme.listen.v2.module.root.LABaseRootModule
    public final RootType LJIIZILJ() {
        throw null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LACompilationPageRootModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.d);
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter qGroupPresenter = new QGroupPresenter();
        qGroupPresenter.add(new LACompilationScrollPresenter(this.b));
        qGroupPresenter.add(new LACompilationSeekBarPresenter(this.b));
        qGroupPresenter.add(new ListenAwemeCompilationActionPresenter(this.b));
        if (!ListenAwemePlayerUISimplityOptExperiment.LIZ() && !ListenAwemePlayerUIShootOptExperiment.LIZIZ()) {
            qGroupPresenter.add(R.id.n41, new C1348750l5q(this.b));
        }
        qGroupPresenter.add(R.id.n5a, new C20189513sQ(this.b));
        qGroupPresenter.add(R.id.n4x, new ListenAwemePlayPresenter(this.b));
        qGroupPresenter.add(R.id.n4f, new ListenAwemeFastForwardPresenter(this.b));
        qGroupPresenter.add(new LACompilationVideoPresenter(this.b));
        qGroupPresenter.add(new LACompilationDescPresenter(this.b));
        qGroupPresenter.add(R.id.uwt, new C0YTG(this.b));
        qGroupPresenter.add(R.id.ch8, new C2184841AVz(this.b));
        qGroupPresenter.add(new LACompilationUpdateAwemePresenter(this.b, this.d));
        qGroupPresenter.add(new C1348320l59(this.b));
        if (ListenPreRenderVideoExperiments.LIZ()) {
            qGroupPresenter.add(new ListenAwemePreRenderPresenter(this.b));
        }
        return qGroupPresenter;
    }

    public LACompilationPageRootModule(ListenAwemeCompilationPageFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.b = fragment;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 436));
        this.c = lazy;
        ArrayList<QUIModule> arrayList = new ArrayList<>();
        arrayList.add(C14KV.LIZ((ListenAwemeFragmentVM) lazy.getValue()));
        arrayList.add(C14KV.LIZJ());
        arrayList.add(C14KV.LIZIZ((ListenAwemeFragmentVM) lazy.getValue()));
        RootType rootType = RootType.COMPILATION;
        arrayList.add(new LAFavouriteModule(fragment, rootType));
        arrayList.add(new LAPlayModeModule(fragment, rootType));
        arrayList.add(new LAPlayAlarmModule(fragment, rootType));
        arrayList.add(new LASpeedModule(fragment, rootType));
        if (ListenAwemePlayerUIShootOptExperiment.LIZ()) {
            arrayList.add(new LAShootModule(fragment, rootType));
        }
        this.d = arrayList;
    }

    @Override // com.ss.android.ugc.aweme.listen.v2.module.root.LABaseRootModule
    public final void LJIJ(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        if (view != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3_1_res_0x7f0ac430);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            C853520XTn.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n3__res_0x7f0a5e39);
            viewStub.setLayoutResource(R.layout.__res_0x7f0d21b2);
            viewStub.inflate();
            ViewStub viewStub2 = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n4s);
            viewStub2.setLayoutResource(R.layout.__res_0x7f0d21b4);
            viewStub2.inflate();
            ListenAwemeCommonExtKt.LIZ(view);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n3_);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    marginLayoutParams.leftMargin = 0;
                    marginLayoutParams.rightMargin = 0;
                }
            }
        }
    }
}
