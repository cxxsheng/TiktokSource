package com.ss.android.ugc.aweme.detail.hubble;

import X.C0LMC;
import X.C0M1X;
import X.C0MDE;
import X.C1351240l9r;
import X.C1671410tUG;
import X.C554140LhZ;
import X.C554280Lhn;
import X.C565830M1a;
import X.InterfaceC1351250l9s;
import Y.AObjectS70S0200000_13;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.ug.Log;
import com.ss.android.ugc.aweme.ability.IC2FeedMobService;
import com.ss.android.ugc.aweme.c2feed.viewmodel.C2AcViewModel;
import com.ss.android.ugc.aweme.feed.event.DeleteAwemeEvent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2VariableStore;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.FixSizeExpirationLinkedList;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes6.dex */
public final class C2HubbleDetailPageFragment extends C1351240l9r {
    public ViewGroup T;
    public C565830M1a U;
    public final Lazy V = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 185));
    public final Lazy W = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(204));

    /* renamed from: X, reason: collision with root package name */
    public Integer f9310X;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f9311Y;

    @Override // X.C1351240l9r, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/detail/hubble/C2HubbleDetailPageFragment";
    }

    @Override // X.C1351240l9r, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "C2HubbleDetailPageFragment";
    }

    @Override // X.C1351240l9r
    public final C0LMC xV() {
        FeedParam param = this.q;
        Intrinsics.checkNotNullExpressionValue(param, "param");
        return new C2HubbleRelatedVideoDetailFragmentPanel(param);
    }

    @Override // X.C1351240l9r, X.InterfaceC928370a9o
    public final void onLoadMore() {
        List<Aweme> listNl1;
        C565830M1a c565830M1a = this.U;
        if (c565830M1a != null && (listNl1 = c565830M1a.nl1()) != null && ((ArrayList) listNl1).size() == 1) {
            ((IC2FeedMobService) this.W.getValue()).LIZIZ();
        }
        aW(4);
    }

    @Override // X.C1351240l9r, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        MutableStateFlow<Map<Integer, C0M1X>> mutableStateFlow;
        Map<Integer, C0M1X> value;
        C554280Lhn c554280Lhn;
        super.onDestroy();
        C2VariableStore.INSTANCE.getClass();
        AObjectS70S0200000_13 aObjectS70S0200000_13 = null;
        C2VariableStore.LJIJJ(null, "homepage_search_home", "");
        InterfaceC1351250l9s interfaceC1351250l9s = this.B;
        if ((interfaceC1351250l9s instanceof C554280Lhn) && (c554280Lhn = (C554280Lhn) interfaceC1351250l9s) != null) {
            MutableLiveData mutableLiveDataOl1 = c554280Lhn.a.ol1();
            AObjectS70S0200000_13 aObjectS70S0200000_132 = c554280Lhn.d;
            if (aObjectS70S0200000_132 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataObserver");
            } else {
                aObjectS70S0200000_13 = aObjectS70S0200000_132;
            }
            mutableLiveDataOl1.removeObserver(aObjectS70S0200000_13);
        }
        if (!this.f9311Y) {
            Log.d("C2HubbleDetailPageFragment", "清理内流flow本身数据");
            C565830M1a c565830M1a = this.U;
            if (c565830M1a != null) {
                c565830M1a.reset();
                c565830M1a.D = 0;
            }
        }
        C2AcViewModel c2AcViewModel = (C2AcViewModel) this.V.getValue();
        if (c2AcViewModel != null && (mutableStateFlow = c2AcViewModel.b) != null && (value = mutableStateFlow.getValue()) != null) {
            TypeIntrinsics.asMutableMap(value).remove(this.f9310X);
        }
    }

    @Override // X.C1351240l9r, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        EventBusWrapper.safeRegisterOnCreate(this, this);
        C0MDE.LIZ.getClass();
        this.f9310X = Integer.valueOf(C0MDE.LIZLLL);
    }

    @Override // X.C1351240l9r, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        this.f9311Y = true;
        C0MDE c0mde = C0MDE.LIZ;
        C565830M1a c565830M1a = this.U;
        c0mde.getClass();
        C0MDE.LJFF = c565830M1a;
    }

    @Subscribe
    public final void onAwemeDeleteEvent(DeleteAwemeEvent event) {
        Aweme aweme;
        String aid;
        String strLJFF;
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(this.q.getEventType(), event.LIZIZ) && (aweme = event.LIZ) != null && (aid = aweme.getAid()) != null) {
            C2VariableStore.INSTANCE.getClass();
            FixSizeExpirationLinkedList fixSizeExpirationLinkedListLJIILJJIL = C2VariableStore.LJIILJJIL("homepage_search_home");
            Aweme aweme2 = event.LIZ;
            if (aweme2 != null) {
                strLJFF = C1671410tUG.LJFF(aweme2);
            } else {
                strLJFF = null;
            }
            fixSizeExpirationLinkedListLJIILJJIL.add((FixSizeExpirationLinkedList) new C554140LhZ(aid, strLJFF));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0056  */
    @Override // X.C1351240l9r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.InterfaceC1351250l9s zV(X.AbstractC1023460cdB<?, ?> r5) {
        /*
            r4 = this;
            kotlin.Lazy r0 = r4.V
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.c2feed.viewmodel.C2AcViewModel r0 = (com.ss.android.ugc.aweme.c2feed.viewmodel.C2AcViewModel) r0
            r3 = 0
            if (r0 == 0) goto L80
            kotlinx.coroutines.flow.MutableStateFlow<java.util.Map<java.lang.Integer, X.0M1a>> r0 = r0.c
            if (r0 == 0) goto L80
            java.lang.Object r1 = r0.getValue()
            java.util.Map r1 = (java.util.Map) r1
            if (r1 == 0) goto L80
            java.lang.Integer r0 = r4.f9310X
            java.lang.Object r0 = r1.get(r0)
            X.0M1a r0 = (X.C565830M1a) r0
        L1f:
            r4.U = r0
            if (r0 != 0) goto L49
            X.0MDE r0 = X.C0MDE.LIZ
            r0.getClass()
            X.0M1a r0 = X.C0MDE.LJFF
            if (r0 == 0) goto L56
            java.util.List r0 = r0.nl1()
            if (r0 == 0) goto L54
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r0 = r0.size()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L3c:
            int r1 = X.C0G0D.LJI(r0)
            r0 = 1
            if (r1 < r0) goto L56
            X.0M1a r0 = X.C0MDE.LJFF
            r4.U = r0
            com.ss.android.ugc.aweme.c2feed.helper.C2GlobalVariable.LJ = r3
        L49:
            X.0Lhn r1 = new X.0Lhn
            X.0M1a r0 = r4.U
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r1.<init>(r0)
            return r1
        L54:
            r0 = r3
            goto L3c
        L56:
            X.1B9D r2 = new X.1B9D
            r2.<init>()
            kotlin.Lazy r0 = r4.V
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.c2feed.viewmodel.C2AcViewModel r0 = (com.ss.android.ugc.aweme.c2feed.viewmodel.C2AcViewModel) r0
            if (r0 == 0) goto L71
            kotlinx.coroutines.flow.MutableStateFlow<com.ss.android.ugc.aweme.feed.model.Aweme> r0 = r0.a
            if (r0 == 0) goto L71
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            if (r0 != 0) goto L72
        L71:
            r0 = r3
        L72:
            r2.b = r0
            X.0M1a r1 = new X.0M1a
            r0 = 6
            r1.<init>(r2, r0)
            r1.rl1(r3)
            r4.U = r1
            goto L49
        L80:
            r0 = r3
            goto L1f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.detail.hubble.C2HubbleDetailPageFragment.zV(X.0cdB):X.0l9s");
    }

    @Override // X.C1351240l9r, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewOnCreateView = super.onCreateView(inflater, viewGroup, bundle);
        Intrinsics.checkNotNull(viewOnCreateView, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup2 = (ViewGroup) viewOnCreateView;
        this.T = viewGroup2;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
            return null;
        }
        return viewGroup2;
    }
}
