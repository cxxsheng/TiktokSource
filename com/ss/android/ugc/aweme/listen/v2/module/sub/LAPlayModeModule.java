package com.ss.android.ugc.aweme.listen.v2.module.sub;

import Y.ACListenerS65S0100000_28;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.listen.experiment.ListenAwemeLargeFontExperiment;
import com.ss.android.ugc.aweme.listen.experiment.ListenAwemePlayerUIShootOptExperiment;
import com.ss.android.ugc.aweme.listen.experiment.ListenAwemePlayerUISimplityOptExperiment;
import com.ss.android.ugc.aweme.listen.utils.ListenAwemeCommonExtKt;
import com.ss.android.ugc.aweme.listen.v2.EntranceParam;
import com.ss.android.ugc.aweme.listen.v2.module.root.RootType;
import com.ss.android.ugc.aweme.listen.v2.presenter.control.ListenAwemePlayModePresenter;
import com.ss.android.ugc.aweme.listen.v2.util.ListenAwemePanelKt;
import com.ss.android.ugc.aweme.listen.v2.viewmodel.ListenAwemeFragmentVM;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes22.dex */
public class LAPlayModeModule extends QUIModule {
    public final Fragment a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LAPlayModeModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter qGroupPresenter = new QGroupPresenter();
        boolean z = false;
        if (!ListenAwemePlayerUIShootOptExperiment.LIZIZ() && !ListenAwemePlayerUISimplityOptExperiment.LIZ()) {
            qGroupPresenter.add(R.id.n45, new ListenAwemePlayModePresenter(this.a, false));
            return qGroupPresenter;
        }
        Fragment fragment = this.a;
        if (ListenAwemePlayerUIShootOptExperiment.LIZIZ() || ListenAwemePlayerUISimplityOptExperiment.LIZIZ()) {
            z = true;
        }
        qGroupPresenter.add(R.id.n45, new ListenAwemePlayModePresenter(fragment, z) { // from class: X.0l5p
            @Override // com.ss.android.ugc.aweme.listen.v2.presenter.control.ListenAwemePlayModePresenter, com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeBasePresenter
            public final void b0() {
                String str;
                super.b0();
                ListenAwemeFragmentVM listenAwemeFragmentVMU = U();
                if (listenAwemeFragmentVMU != null) {
                    EventMapBuilder eventMapBuilderLJIIIZ = C20139813kP.LJIIIZ(listenAwemeFragmentVMU, null);
                    int iIntValue = ((Number) ListenAwemePlayerUISimplityOptExperiment.LIZIZ.getValue()).intValue();
                    if (iIntValue != 1) {
                        if (iIntValue != 2) {
                            str = "order";
                        } else {
                            str = "play_order";
                        }
                    } else {
                        str = "play_list";
                    }
                    eventMapBuilderLJIIIZ.appendParam("text", str);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("listen_list_show", eventMapBuilderLJIIIZ.builder(), "com.ss.android.ugc.aweme.listen.v2.mob.MobKt", "com.ss.android.ugc.aweme.listen.v2.mob.MobKt", "listenListIconShowEvent", "(Lcom/ss/android/ugc/aweme/listen/v2/viewmodel/ListenAwemeFragmentVM;)V", ProfileManager.VERSION);
                }
            }

            @Override // com.ss.android.ugc.aweme.listen.v2.presenter.control.ListenAwemePlayModePresenter
            public final void onClick(View view) {
                Context context;
                EntranceParam entranceParam;
                FragmentManager supportFragmentManager;
                if (NoDoubleClickUtils.isDoubleClick(getView())) {
                    return;
                }
                ListenAwemeFragmentVM listenAwemeFragmentVMU = U();
                if (listenAwemeFragmentVMU != null) {
                    C20139813kP.LJIIJJI(listenAwemeFragmentVMU);
                }
                Fragment fragment2 = getFragment();
                if (fragment2 != null && (context = fragment2.getContext()) != null) {
                    C1042103vc c1042103vc = new C1042103vc(context);
                    DuxBasicPanel.Builder builder = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
                    builder.maxPanelHeight((int) (UIUtils.getScreenHeight(context) * 0.73d), true);
                    builder.content(c1042103vc);
                    builder.LJIJ = true;
                    C20140813kZ c20140813kZ = this.b;
                    ListenAwemeFragmentVM listenAwemeFragmentVMU2 = U();
                    if (listenAwemeFragmentVMU2 != null) {
                        entranceParam = listenAwemeFragmentVMU2.a;
                    } else {
                        entranceParam = null;
                    }
                    DuxBasicPanel duxBasicPanelLIZJ = ListenAwemePanelKt.LIZJ(builder, context, ListenAwemePanelKt.LIZ(c20140813kZ, entranceParam), X(), Y(), (C20174813q3) this.d.getValue(), new ACListenerS65S0100000_28(this, 50));
                    FragmentActivity fragmentActivityT = T();
                    if (fragmentActivityT != null && (supportFragmentManager = fragmentActivityT.getSupportFragmentManager()) != null) {
                        duxBasicPanelLIZJ.show(supportFragmentManager, "ListenAwemePlayListIconPresenter");
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(fragment, z);
                Intrinsics.checkNotNullParameter(fragment, "fragment");
            }
        });
        return qGroupPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LAPlayModeModule(Fragment fragment, RootType rootType) {
        super(R.id.n44);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(rootType, "rootType");
        this.a = fragment;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy lazy = ListenAwemePlayerUISimplityOptExperiment.LIZJ;
        if (((Boolean) lazy.getValue()).booleanValue()) {
            i = R.layout.__res_0x7f0d21cc;
        } else {
            i = R.layout.__res_0x7f0d21cb;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), i, viewGroup, false);
        float f = ListenAwemeCommonExtKt.LIZ;
        if (ListenAwemeLargeFontExperiment.LIZ() && !((Boolean) lazy.getValue()).booleanValue() && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.n46);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                ListenAwemeCommonExtKt.LJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, Float.valueOf(RangesKt___RangesKt.coerceAtMost(ListenAwemeCommonExtKt.LIZJ(), ListenAwemeCommonExtKt.LIZ)), null, null);
            }
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.n47);
            if (textView != null) {
                ListenAwemeCommonExtKt.LJI(textView, Float.valueOf(RangesKt___RangesKt.coerceAtMost(ListenAwemeCommonExtKt.LIZJ(), ListenAwemeCommonExtKt.LIZ)), null);
            }
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
