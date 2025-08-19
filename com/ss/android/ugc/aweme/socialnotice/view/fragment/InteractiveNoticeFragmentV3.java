package com.ss.android.ugc.aweme.socialnotice.view.fragment;

import X.C107D;
import X.C20280414Gx;
import X.C2241141Cgv;
import X.C2241441ChP;
import X.C2241511ChW;
import X.C2241841Ci3;
import X.C2242091CiS;
import X.C788130Up6;
import X.InterfaceC2241531ChY;
import X.InterfaceC2242071CiQ;
import X.InterfaceC2242101CiT;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.ViewModelProvider;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter;
import com.ss.android.ugc.aweme.socialnotice.quick.uimodule.NoticeRootModule;
import com.ss.android.ugc.aweme.socialnotice.utils.NoticeMobParams;
import com.ss.android.ugc.aweme.socialnotice.viewmodel.InteractiveNoticeSharedAVM;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.AFLambdaS407S0000000_48;
import kotlin.jvm.internal.ALambdaS58S0001000_48;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes44.dex */
public final class InteractiveNoticeFragmentV3 extends AmeBaseFragment implements LazyFragmentPagerAdapter.Laziable, InterfaceC2242071CiQ, QViewModelOwner {
    public IUserActiveViewModel c;
    public C107D g;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 552));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 553));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(556));
    public final QUIManager h = new QUIManager();
    public final C2241841Ci3 j = new InterfaceC2241531ChY() { // from class: X.1Ci3
        @Override // X.InterfaceC2241531ChY
        public final void Gi1(C2241601Chf listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            if (!((List) this.a.f.getValue()).contains(listener)) {
                ((List) this.a.f.getValue()).add(listener);
            }
        }
    };

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/socialnotice/view/fragment/InteractiveNoticeFragmentV3";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "InteractiveNoticeFragmentV3";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner
    public final ViewModelProvider.Factory getFactory() {
        return new ViewModelProvider.NewInstanceFactory();
    }

    @Override // X.InterfaceC2242071CiQ
    public final void c2() {
        uV(AFLambdaS407S0000000_48.get$arr$(155));
    }

    @Override // X.InterfaceC2242071CiQ
    public final void d1() {
        uV(AFLambdaS407S0000000_48.get$arr$(157));
        this.g = null;
    }

    @Override // X.InterfaceC2242071CiQ
    public final void LJLIIL() {
        uV(AFLambdaS407S0000000_48.get$arr$(156));
        this.g = new C107D(this);
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() throws JSONException {
        super.onDestroyView();
        IUserActiveViewModel iUserActiveViewModel = this.c;
        if (iUserActiveViewModel != null) {
            iUserActiveViewModel.Dz0();
        }
        this.h.unbind(NoticeRootModule.class);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x003d  */
    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.analysis.AnalysisProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.analysis.Analysis getAnalysis() {
        /*
            r3 = this;
            com.ss.android.ugc.aweme.analysis.Analysis r2 = new com.ss.android.ugc.aweme.analysis.Analysis
            r2.<init>()
            kotlin.Lazy r0 = r3.d
            java.lang.Object r0 = r0.getValue()
            X.1CiS r0 = (X.C2242091CiS) r0
            X.1Cgv r0 = r0.a
            int r1 = X.C2241431ChO.LIZ(r0)
            if (r1 == 0) goto L3d
            r0 = 1
            if (r1 == r0) goto L3a
            r0 = 2
            if (r1 == r0) goto L37
            r0 = 3
            if (r1 == r0) goto L34
            r0 = 5
            if (r1 == r0) goto L31
            r0 = 7
            if (r1 == r0) goto L2e
            r0 = 8
            if (r1 != r0) goto L3d
            java.lang.String r0 = "recommend"
        L2a:
            r2.setLabelName(r0)
            return r2
        L2e:
            java.lang.String r0 = "flame"
            goto L2a
        L31:
            java.lang.String r0 = "zanshang"
            goto L2a
        L34:
            java.lang.String r0 = "comment"
            goto L2a
        L37:
            java.lang.String r0 = "at"
            goto L2a
        L3a:
            java.lang.String r0 = "like"
            goto L2a
        L3d:
            java.lang.String r0 = "fans"
            goto L2a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.socialnotice.view.fragment.InteractiveNoticeFragmentV3.getAnalysis():com.ss.android.ugc.aweme.analysis.Analysis");
    }

    @Override // X.InterfaceC2242071CiQ
    public final void LLLL(int i) {
        uV(new ALambdaS58S0001000_48(i, 1));
        if (i == 0) {
            C107D c107d = this.g;
            if (c107d != null) {
                c107d.run();
            }
            this.g = null;
        }
    }

    public final void uV(Function1<? super InterfaceC2242101CiT, Unit> function1) {
        Iterator it = ((List) this.f.getValue()).iterator();
        while (it.hasNext()) {
            function1.invoke(it.next());
        }
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (this.c == null) {
            this.c = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getUserActiveStatusService().LIZJ(getActivity(), UserActiveFetchScene.SOCIAL_HEARTBEAT);
        }
        IUserActiveViewModel iUserActiveViewModel = this.c;
        if (iUserActiveViewModel != null) {
            iUserActiveViewModel.LLILZIL(z);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        C2241511ChW c2241511ChW;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        C2241841Ci3 c2241841Ci3 = this.j;
        c788130Up6.getClass();
        C788130Up6.LIZ(InterfaceC2241531ChY.class, c2241841Ci3, this);
        C2242091CiS c2242091CiS = (C2242091CiS) this.d.getValue();
        Bundle arguments = getArguments();
        InteractiveNoticeSharedAVM interactiveNoticeSharedAVM = (InteractiveNoticeSharedAVM) this.e.getValue();
        C2241141Cgv c2241141Cgv = null;
        if (interactiveNoticeSharedAVM != null) {
            c2241511ChW = interactiveNoticeSharedAVM.b;
        } else {
            c2241511ChW = null;
        }
        c2242091CiS.getClass();
        if (arguments != null) {
            int iLIZIZ = C20280414Gx.LIZIZ(-1, "key_interactive_tab_position", arguments);
            int iLIZIZ2 = C20280414Gx.LIZIZ(-1, "from_where", arguments);
            int iLIZIZ3 = C20280414Gx.LIZIZ(-1, "default_anchor_group", arguments);
            String string = arguments.getString("key_interactive_tab_name");
            NoticeMobParams.Companion.getClass();
            NoticeMobParams noticeMobParams = new NoticeMobParams();
            noticeMobParams.setTabName(string);
            c2241141Cgv = new C2241141Cgv(c2241511ChW, new C2241441ChP(iLIZIZ2, iLIZIZ3, iLIZIZ3, iLIZIZ, "", null, noticeMobParams));
            c2242091CiS.a = c2241141Cgv;
        }
        this.h.bind(NoticeRootModule.class, c2241141Cgv);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        QUIManager qUIManager = this.h;
        NoticeRootModule noticeRootModule = new NoticeRootModule(false, -1);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        qUIManager.init(noticeRootModule, contextRequireContext, this, true);
        return this.h.rootView();
    }
}
