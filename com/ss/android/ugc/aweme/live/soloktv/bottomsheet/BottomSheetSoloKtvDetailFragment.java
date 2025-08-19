package com.ss.android.ugc.aweme.live.soloktv.bottomsheet;

import X.C04A0;
import X.C1298830jnK;
import X.C1327100kWv;
import X.C1327110kWw;
import X.C1331950kek;
import X.C1342470kvi;
import X.C259960A0p;
import X.InterfaceC1228860hyT;
import X.InterfaceC1299620job;
import X.InterfaceC1342460kvh;
import X.InterfaceC1343020kwb;
import Y.AObjectS154S0100000_16;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.live.soloktv.fragment.SoloKtvDetailFragment;
import com.ss.android.ugc.aweme.live.soloktv.widget.SoloKtvHeaderInfoWidget;
import com.ss.android.ugc.aweme.live.soloktv.widget.SoloKtvTitleBarWidget;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class BottomSheetSoloKtvDetailFragment extends SoloKtvDetailFragment implements InterfaceC1343020kwb {
    public Map<Integer, View> s = new LinkedHashMap();

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f11059t = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 366));

    @Override // X.InterfaceC1343020kwb
    public final void LLJZIJLIL() {
    }

    @Override // X.AbstractC1330750kco
    public final int getResId() {
        return R.layout.__res_0x7f0d2223;
    }

    @Override // com.ss.android.ugc.aweme.live.soloktv.fragment.SoloKtvDetailFragment, com.ss.android.ugc.aweme.challenge.ui.BaseDetailFragment, X.AbstractC1330750kco, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/live/soloktv/bottomsheet/BottomSheetSoloKtvDetailFragment";
    }

    @Override // com.ss.android.ugc.aweme.live.soloktv.fragment.SoloKtvDetailFragment, com.ss.android.ugc.aweme.challenge.ui.BaseDetailFragment, X.AbstractC1330750kco, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "BottomSheetSoloKtvDetailFragment";
    }

    @Override // X.InterfaceC1343020kwb
    public final View D2() {
        return _$_findCachedViewById(R.id.hte);
    }

    @Override // com.ss.android.ugc.aweme.live.soloktv.fragment.SoloKtvDetailFragment
    public final void _$_clearFindViewByIdCache() {
        this.s.clear();
    }

    @Override // com.ss.android.ugc.aweme.live.soloktv.fragment.SoloKtvDetailFragment, X.AbstractC1330750kco, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.ss.android.ugc.aweme.live.soloktv.fragment.SoloKtvDetailFragment
    public final void xV() {
        C1331950kek c1331950kek = this.q;
        if (c1331950kek != null) {
            c1331950kek.v = this;
        }
    }

    @Override // X.InterfaceC1343020kwb
    public final AppBarLayout i2() {
        return (AppBarLayout) _$_findCachedViewById(R.id._81_res_0x7f0a05cc);
    }

    public final BottomSheetController zV() {
        return (BottomSheetController) this.f11059t.getValue();
    }

    @Override // com.ss.android.ugc.aweme.live.soloktv.fragment.SoloKtvDetailFragment
    public final DmtStatusView.Builder createStatusViewBuilder() {
        return zV().pa(null, null, new ALambdaS859S0100000_28(this, 367));
    }

    @Override // com.ss.android.ugc.aweme.live.soloktv.fragment.SoloKtvDetailFragment
    public final void refresh() {
        InterfaceC1342460kvh interfaceC1342460kvhLIZ;
        super.refresh();
        if (!this.l && (interfaceC1342460kvhLIZ = zV().LIZ()) != null) {
            interfaceC1342460kvhLIZ.setRecordViewEnable(false);
        }
    }

    @Override // X.InterfaceC1343020kwb
    public final View H() {
        Object next;
        InterfaceC1299620job interfaceC1299620job = this.n;
        Object obj = null;
        if (interfaceC1299620job == null) {
            Intrinsics.throwUninitializedPropertyAccessException("widgetInstaller");
            interfaceC1299620job = null;
        }
        Iterator<T> it = interfaceC1299620job.A5().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof SoloKtvHeaderInfoWidget) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (next instanceof SoloKtvHeaderInfoWidget) {
            obj = next;
        }
        SoloKtvHeaderInfoWidget soloKtvHeaderInfoWidget = (SoloKtvHeaderInfoWidget) obj;
        Intrinsics.checkNotNull(soloKtvHeaderInfoWidget);
        return soloKtvHeaderInfoWidget.v;
    }

    @Override // com.ss.android.ugc.aweme.live.soloktv.fragment.SoloKtvDetailFragment
    public final void installWidgets() {
        InterfaceC1342460kvh interfaceC1342460kvhLIZ = zV().LIZ();
        if (interfaceC1342460kvhLIZ != null) {
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            Lifecycle lifecycle = getLifecycle();
            Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
            C1327110kWw c1327110kWw = new C1327110kWw(fragmentActivityRequireActivity, lifecycle);
            C1327100kWv.LIZ(c1327110kWw, interfaceC1342460kvhLIZ.headerView(), new SoloKtvTitleBarWidget(c1327110kWw.b, wV(), new C04A0(c1327110kWw.a)));
            ViewGroup viewGroup = (ViewGroup) _$_findCachedViewById(R.id.hte);
            final ALambdaS912S0100000_28 aLambdaS912S0100000_28 = new ALambdaS912S0100000_28(c1327110kWw, 188);
            C1327100kWv.LIZ(c1327110kWw, viewGroup, new C1298830jnK(aLambdaS912S0100000_28) { // from class: X.0jnJ
                public final Function1<View, Unit> d;
                public ViewGroup e;

                {
                    this.d = aLambdaS912S0100000_28;
                }

                @Override // X.InterfaceC1298840jnL
                public final void LIZ(ViewGroup container) throws Throwable {
                    Intrinsics.checkNotNullParameter(container, "container");
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(container.getContext()), this.a, container, this.b);
                    if (!this.b) {
                        container.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    }
                    Function1<View, Unit> function1 = this.c;
                    if (function1 != null) {
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        function1.invoke(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    }
                    this.e = container;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(container.getContext()), R.layout.__res_0x7f0d223d, container, true);
                    Function1<View, Unit> function12 = this.d;
                    if (function12 != null) {
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                        function12.invoke(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                    }
                }
            });
            FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
            this.o = new SoloKtvHeaderInfoWidget(fragmentActivityRequireActivity2, wV(), c1327110kWw.b);
            ViewGroup viewGroup2 = (ViewGroup) _$_findCachedViewById(R.id.klr);
            MutableLiveData<C259960A0p> mutableLiveData = this.g;
            SoloKtvHeaderInfoWidget soloKtvHeaderInfoWidget = this.o;
            if (soloKtvHeaderInfoWidget == null) {
                FragmentActivity fragmentActivityRequireActivity3 = requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity3, "requireActivity(...)");
                soloKtvHeaderInfoWidget = new SoloKtvHeaderInfoWidget(fragmentActivityRequireActivity3, wV(), c1327110kWw.b);
            }
            C1327100kWv.LIZ(c1327110kWw, viewGroup2, soloKtvHeaderInfoWidget);
            mutableLiveData.observe(c1327110kWw, new AObjectS154S0100000_16(soloKtvHeaderInfoWidget, 4));
            this.n = c1327110kWw;
        }
    }

    @Override // com.ss.android.ugc.aweme.live.soloktv.fragment.SoloKtvDetailFragment, X.InterfaceC433090Gro
    public final void gH(C1342470kvi songInfo) {
        Intrinsics.checkNotNullParameter(songInfo, "songInfo");
        super.gH(songInfo);
        InterfaceC1342460kvh interfaceC1342460kvhLIZ = zV().LIZ();
        if (interfaceC1342460kvhLIZ != null) {
            interfaceC1342460kvhLIZ.setRecordViewEnable(true);
        }
        xV();
    }

    @Override // com.ss.android.ugc.aweme.live.soloktv.fragment.SoloKtvDetailFragment, X.InterfaceC433090Gro
    public final void i70(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        super.i70(e);
        InterfaceC1342460kvh interfaceC1342460kvhLIZ = zV().LIZ();
        if (interfaceC1342460kvhLIZ != null) {
            interfaceC1342460kvhLIZ.setRecordViewEnable(false);
        }
    }

    @Override // com.ss.android.ugc.aweme.live.soloktv.fragment.SoloKtvDetailFragment
    public final View _$_findCachedViewById(int i) {
        if (this.s == null) {
            this.s = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.s.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.s.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.ss.android.ugc.aweme.live.soloktv.fragment.SoloKtvDetailFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        final BottomSheetController bottomSheetControllerZV = zV();
        InterfaceC1342460kvh interfaceC1342460kvhLIZ = bottomSheetControllerZV.LIZ();
        if (interfaceC1342460kvhLIZ != null) {
            interfaceC1342460kvhLIZ.setBottomSheetExpandable(false);
        }
        InterfaceC1342460kvh interfaceC1342460kvhLIZ2 = bottomSheetControllerZV.LIZ();
        if (interfaceC1342460kvhLIZ2 != null) {
            AppBarLayout appBarLayoutI2 = bottomSheetControllerZV.b.i2();
            BottomSheetPanelBehavior<View> bottomSheetPanelBehaviorBottomSheetBehavior = interfaceC1342460kvhLIZ2.bottomSheetBehavior();
            Intrinsics.checkNotNull(bottomSheetPanelBehaviorBottomSheetBehavior);
            appBarLayoutI2.addOnOffsetChangedListener((AppBarLayout.OnOffsetChangedListener) bottomSheetControllerZV);
            InterfaceC1228860hyT interfaceC1228860hyT = new InterfaceC1228860hyT() { // from class: X.0kvg
                @Override // X.InterfaceC1228860hyT
                public final boolean LIZ(float f, MotionEvent event, boolean z) {
                    Intrinsics.checkNotNullParameter(event, "event");
                    if (f > 0.0f) {
                        if (!bottomSheetControllerZV.c) {
                            return true;
                        }
                        return false;
                    }
                    return z;
                }
            };
            bottomSheetPanelBehaviorBottomSheetBehavior.getClass();
            bottomSheetPanelBehaviorBottomSheetBehavior.A = interfaceC1228860hyT;
            interfaceC1342460kvhLIZ2.addBottomSheetStateChangedListener(bottomSheetControllerZV.r);
        }
        bottomSheetControllerZV.b.i2().addOnOffsetChangedListener((AppBarLayout.OnOffsetChangedListener) bottomSheetControllerZV);
    }

    @Override // com.ss.android.ugc.aweme.live.soloktv.fragment.SoloKtvDetailFragment, X.InterfaceC1331770keS
    public final void onLoadResult(boolean z, int i) {
        InterfaceC1342460kvh interfaceC1342460kvhLIZ;
        if (i == 0 && (interfaceC1342460kvhLIZ = zV().LIZ()) != null) {
            interfaceC1342460kvhLIZ.setBottomSheetExpandable(true);
        }
    }
}
