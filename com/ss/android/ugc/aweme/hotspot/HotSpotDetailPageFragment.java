package com.ss.android.ugc.aweme.hotspot;

import X.AbstractC1353760lDv;
import X.C0LMC;
import X.C0QWN;
import X.C1077980e37;
import X.C1222880hop;
import X.C1259590im2;
import X.C1319610kKq;
import X.C1319720kL1;
import X.C1320070kLa;
import X.C1320180kLl;
import X.C1320190kLm;
import X.C1321460kNp;
import X.C1351460lAD;
import X.C1655106Ti;
import X.C19281310Oq;
import X.C2002107m4;
import X.C554210Lhg;
import X.C786970UnE;
import X.InterfaceC1351250l9s;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.bytedance.mt.precisefuse.BusinessTagType;
import com.bytedance.nita.Nita;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.analysis.Analysis;
import com.ss.android.ugc.aweme.detail.ui.DetailActivity;
import com.ss.android.ugc.aweme.discover.model.HotSearchItem;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.widget.FeedSwipeRefreshLayout;
import com.ss.android.ugc.aweme.hotspot.quick.uimodule.HotSpotDetailPageRootModule;
import com.ss.android.ugc.aweme.hotspot.viewmodel.HotSpotMainViewModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import com.ss.android.ugc.aweme.search.MixFlowParam;
import com.ss.android.ugc.aweme.search.model.HotSpotParam;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import org.json.JSONException;

/* loaded from: classes22.dex */
public final class HotSpotDetailPageFragment extends AbstractC1353760lDv implements QViewModelOwner {

    /* renamed from: Y, reason: collision with root package name */
    public final Lazy f10409Y = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 298));
    public final Lazy Z = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 297));
    public final Lazy H0 = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 300));
    public final Lazy L0 = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 299));
    public final Lazy P0 = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 588));
    public final QUIManager V0 = new QUIManager();
    public final Lazy b1 = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 589));
    public final Lazy g1 = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 96));
    public float p1 = 1.0f;
    public final C1222880hop u1 = new ViewModelProvider.Factory() { // from class: X.0hop
        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
            return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
            return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public final <T extends ViewModel> T create(Class<T> modelClass) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            if (modelClass.isAssignableFrom(C1319720kL1.class)) {
                return new C1319720kL1();
            }
            throw new IllegalArgumentException("Unknown ViewModel class");
        }
    };

    @Override // X.C1351240l9r
    public final LifecycleOwner MV() {
        return this;
    }

    @Override // X.AbstractC1353760lDv, X.C1351240l9r, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/hotspot/HotSpotDetailPageFragment";
    }

    @Override // X.AbstractC1353760lDv, X.C1351240l9r, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "HotSpotDetailPageFragment";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner
    public final ViewModelProvider.Factory getFactory() {
        return this.u1;
    }

    @Override // X.AbstractC1353760lDv
    public final MixFlowParam lW() {
        return new MixFlowParam("trending_page", "trending_page");
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.analysis.AnalysisProvider
    public final Analysis getAnalysis() {
        Analysis analysis = new Analysis();
        analysis.setLabelName("trending_page");
        return analysis;
    }

    public final C1320070kLa getFopViewModel() {
        return (C1320070kLa) this.Z.getValue();
    }

    public final HotSpotMainViewModel getMainViewModel() {
        return (HotSpotMainViewModel) this.f10409Y.getValue();
    }

    public final C1319610kKq getStateViewModel() {
        return (C1319610kKq) this.H0.getValue();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        C1259590im2.LIZIZ(BusinessTagType.HOTSPOT_ID.getName(), null);
    }

    public final HotSpotParam tW() {
        return (HotSpotParam) this.b1.getValue();
    }

    @Override // X.C1351240l9r
    public final C0LMC xV() {
        FeedParam param = this.q;
        Intrinsics.checkNotNullExpressionValue(param, "param");
        return new HotSpotDetailFragmentPanel(param);
    }

    @Override // X.C1351240l9r
    public final boolean fW() {
        boolean z;
        CopyOnWriteArrayList<HotSearchItem> copyOnWriteArrayList = getMainViewModel().y.LIZ;
        if (copyOnWriteArrayList != null && !copyOnWriteArrayList.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    @Override // X.AbstractC1353760lDv
    public final int mW() {
        if (C786970UnE.LIZ(tW()) && !tW().isFromWeakHotspot()) {
            return 0;
        }
        return tW().getFlowStartPositionInGeneralSearch();
    }

    @Override // X.C1351240l9r, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() throws JSONException {
        super.onDestroyView();
        this.V0.unbind(HotSpotDetailPageRootModule.class);
        C1077980e37.LIZ.clear();
        C1077980e37.LIZIZ = false;
    }

    @Override // X.C1351240l9r, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        BusinessTagType businessTagType = BusinessTagType.HOTSPOT_ID;
        C1259590im2.LIZIZ(businessTagType.getName(), tW().getSentenceId());
    }

    @Override // X.C1351240l9r, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        Iterator<Aweme> it = getMainViewModel().z.iterator();
        while (it.hasNext()) {
            it.next().setHiddenVideoInfoClicked(false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void sW() {
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) getFopViewModel().s.getValue();
        HotSearchItem value = getStateViewModel().w.getValue();
        FeedSwipeRefreshLayout feedSwipeRefreshLayout = this.l;
        boolean z = false;
        if (getMainViewModel().f10431t && copyOnWriteArrayList != null && !copyOnWriteArrayList.isEmpty() && !Intrinsics.areEqual(copyOnWriteArrayList.get(0), value) && copyOnWriteArrayList.contains(value)) {
            z = true;
        }
        feedSwipeRefreshLayout.setEnabled(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C1351240l9r
    public final void XV() {
        Integer num;
        FragmentActivity activity = getActivity();
        if (!(activity instanceof HotSpotDetailActivity)) {
            activity = null;
        }
        if (C786970UnE.LIZJ(C2002107m4.al1(activity)) && (num = (Integer) ((C1655106Ti) this.P0.getValue()).b.getValue()) != null && num.intValue() == 1) {
            ((C1655106Ti) this.P0.getValue()).Yk1(0);
            return;
        }
        Boolean value = getStateViewModel().r.getValue();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(value, bool)) {
            getStateViewModel().r.setValue(Boolean.FALSE);
        } else if (Intrinsics.areEqual(getStateViewModel().a.getValue(), bool)) {
            C0QWN.LIZ(getStateViewModel().a, Boolean.FALSE);
            getStateViewModel().s.setValue(bool);
        } else {
            super.XV();
        }
    }

    @Override // X.AbstractC1353760lDv
    public final void jW() {
        super.jW();
        if (!isAdded()) {
            return;
        }
        this.q.setHotEnterMethod(this.U.getHotEnterMethod());
        getStateViewModel().h.setValue(Boolean.FALSE);
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        C1320180kLl c1320180kLlLIZIZ = C1320190kLm.LIZIZ(fragmentActivityRequireActivity);
        String eventType = this.U.getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
        c1320180kLlLIZIZ.getClass();
        c1320180kLlLIZIZ.f = eventType;
        FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
        C1320190kLm.LJII(fragmentActivityRequireActivity2, getStateViewModel().w.getValue());
        PV();
    }

    @Override // X.AbstractC1353760lDv
    public final void oW() {
        super.oW();
        if (!isAdded()) {
            return;
        }
        this.q.setHotEnterMethod("slide");
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        C1320180kLl c1320180kLlLIZIZ = C1320190kLm.LIZIZ(fragmentActivityRequireActivity);
        String eventType = this.q.getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
        c1320180kLlLIZIZ.getClass();
        c1320180kLlLIZIZ.f = eventType;
        FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
        C1320190kLm.LJII(fragmentActivityRequireActivity2, new HotSearchItem());
        getStateViewModel().h.setValue(Boolean.TRUE);
        PV();
    }

    @Override // X.AbstractC1353760lDv
    public final List<Aweme> kW(InterfaceC1351250l9s operator) {
        Intrinsics.checkNotNullParameter(operator, "operator");
        return C1321460kNp.LIZJ;
    }

    @Override // X.C1351240l9r
    public final void EV(boolean z) {
        super.EV(z);
        if (getMainViewModel().G) {
            return;
        }
        getStateViewModel().p.setValue(Boolean.FALSE);
    }

    @Override // X.C1351240l9r
    public final boolean aW(int i) {
        ((C1319720kL1) this.L0.getValue()).i.postValue(Integer.valueOf(i));
        return super.aW(i);
    }

    @Override // X.C1351240l9r, androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (isAdded()) {
            ((C1319720kL1) this.L0.getValue()).h.setValue(Boolean.valueOf(z));
        }
    }

    @Override // X.C1351240l9r
    public final void ZV(float f) {
        super.ZV(f);
        boolean z = true;
        if (this.p1 == f) {
            return;
        }
        this.p1 = f;
        C1319610kKq stateViewModel = getStateViewModel();
        if (f != 0.0f) {
            z = false;
        }
        stateViewModel.j.setValue(Boolean.valueOf(z));
    }

    @Override // X.AbstractC1353760lDv
    public final void pW(int i, boolean z) {
        getStateViewModel().f3161m.postValue(new Pair<>(Boolean.valueOf(z), Integer.valueOf(i)));
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x005c  */
    /* JADX WARN: Type inference failed for: r0v37, types: [X.0kLI] */
    @Override // X.AbstractC1353760lDv, X.C1351240l9r, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r21, android.os.Bundle r22) {
        /*
            Method dump skipped, instructions count: 565
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.hotspot.HotSpotDetailPageFragment.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // X.C1351240l9r, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentActivity activity = getActivity();
        if (C554210Lhg.LIZ && (activity instanceof DetailActivity)) {
            return Nita.INSTANCE.getNitaView("DetailActOtherNitaView").getView(R.layout.__res_0x7f0d15df, activity, true);
        }
        return C19281310Oq.LIZJ(activity, R.layout.__res_0x7f0d15df, inflater, viewGroup);
    }

    @Override // X.C1351240l9r
    public final void CV(C1351460lAD event, float f, float f2, String enterMethod) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        super.CV(event, f, f2, enterMethod);
        if (getMainViewModel().G) {
            return;
        }
        getStateViewModel().p.setValue(Boolean.TRUE);
    }
}
