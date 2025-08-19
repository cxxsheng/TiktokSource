package com.ss.android.ugc.aweme.mix.recommend.fragment;

import X.AbstractC1023460cdB;
import X.C03F9;
import X.C0LMC;
import X.C0MIB;
import X.C1351240l9r;
import X.C2002107m4;
import X.C554090LhU;
import X.C554280Lhn;
import X.InterfaceC1351250l9s;
import X.InterfaceC2137908Ja;
import Y.ACListenerS50S0100000_13;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.dux.theme.ThemeHelperKt;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.mix.flow.RecommendCompilationFlowV2;
import com.ss.android.ugc.aweme.mix.recommend.quick.fragment.module.RecommendFragmentV2RootModule;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes6.dex */
public final class RelatedCompilationPageFragment extends C1351240l9r {
    public final Lazy T = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 627));
    public final Lazy U = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 346));
    public final QUIManager V = new QUIManager();

    @Override // X.C1351240l9r
    public final String getEnterFrom() {
        return "compilation_play";
    }

    @Override // X.C1351240l9r, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/mix/recommend/fragment/RelatedCompilationPageFragment";
    }

    @Override // X.C1351240l9r, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "RelatedCompilationPageFragment";
    }

    public final C554090LhU jW() {
        return (C554090LhU) this.T.getValue();
    }

    @Override // X.C1351240l9r, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() throws JSONException {
        super.onDestroyView();
        this.V.unbind(RecommendFragmentV2RootModule.class);
    }

    @Override // X.C1351240l9r
    public final C0LMC xV() {
        final FeedParam param = this.q;
        Intrinsics.checkNotNullExpressionValue(param, "param");
        return new C0LMC(param) { // from class: X.0879
            @Override // X.C0LMC
            public final boolean LLLILZLLLI() {
                return true;
            }

            @Override // X.C0LMC
            public final void LLLLLLLZIL(ViewGroup viewGroup) {
            }

            @Override // X.C0LMC
            public final void LLLZI(boolean z) {
            }

            @Override // X.C0LMC
            public final void g() {
            }

            @Override // X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel, X.InterfaceC20053613Rr
            public /* bridge */ /* synthetic */ void onLogInfoEvent(long j, long j2, String str) {
                C1024360ced.LIZ(this, j, j2, str);
            }

            @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
            public final void handleTopAndBottomSpace() {
                this.mTopSpace.setVisibility(8);
                this.mBottomSpace.setVisibility(8);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(param);
                Intrinsics.checkNotNullParameter(param, "feedParam");
            }

            @Override // X.C0LMC
            public final boolean LLLLLL(View view, View view2) {
                if (view != null) {
                    ViewExtensionsKt.makeGone(view);
                }
                if (view2 != null) {
                    ViewExtensionsKt.makeGone(view2);
                    return true;
                }
                return true;
            }
        };
    }

    @Override // X.C1351240l9r
    public final HashMap JV() {
        String str;
        C0MIB c0mib;
        HashMap map = new HashMap();
        C554090LhU c554090LhUJW = jW();
        if (c554090LhUJW == null || (c0mib = c554090LhUJW.b) == null || (str = c0mib.LIZ) == null) {
            str = "compilation_play";
        }
        map.put("previous_page", str);
        map.put("is_more_compilation", "2");
        return map;
    }

    public final DmtDefaultStatus hW() {
        Drawable nightDrawable;
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getContext());
        Context context = getContext();
        if (context != null) {
            nightDrawable = ThemeHelperKt.getNightDrawable(context, R.drawable.__res_0x7f0816fe);
        } else {
            nightDrawable = null;
        }
        builder.placeHolderDrawable(nightDrawable);
        builder.LJFF(getString(R.string.__res_0x7f115d7e));
        builder.LIZJ(getString(R.string.__res_0x7f115d79));
        builder.LIZ(ButtonStyle.BORDER, getString(R.string.__res_0x7f115d7f), new ACListenerS50S0100000_13(this, 223));
        DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(dmtDefaultStatusBuild, "build(...)");
        return dmtDefaultStatusBuild;
    }

    @Override // X.C1351240l9r
    public final String NV(String str) {
        C0MIB c0mib;
        String str2;
        C554090LhU c554090LhUJW = jW();
        if (c554090LhUJW == null || (c0mib = c554090LhUJW.b) == null || (str2 = c0mib.LIZ) == null) {
            return "compilation_play";
        }
        return str2;
    }

    @Override // X.C1351240l9r
    public final InterfaceC1351250l9s zV(AbstractC1023460cdB<?, ?> abstractC1023460cdB) {
        RecommendCompilationFlowV2 recommendCompilationFlowV2;
        C554090LhU c554090LhUJW = jW();
        if (c554090LhUJW != null && (recommendCompilationFlowV2 = c554090LhUJW.a) != null) {
            return new C554280Lhn(recommendCompilationFlowV2);
        }
        InterfaceC1351250l9s interfaceC1351250l9sZV = super.zV(abstractC1023460cdB);
        Intrinsics.checkNotNullExpressionValue(interfaceC1351250l9sZV, "createOperator(...)");
        return interfaceC1351250l9sZV;
    }

    @Override // X.C1351240l9r, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        List<Aweme> listNl1;
        C554090LhU c554090LhUJW;
        RecommendCompilationFlowV2 recommendCompilationFlowV2;
        RecommendCompilationFlowV2 recommendCompilationFlowV22;
        BaseDataFlowViewModel<T, K>.a aVar;
        MutableLiveData<Boolean> mutableLiveData;
        RecommendCompilationFlowV2 recommendCompilationFlowV23;
        BaseDataFlowViewModel<T, K>.a aVar2;
        NextLiveData<Boolean> nextLiveData;
        RecommendCompilationFlowV2 recommendCompilationFlowV24;
        BaseDataFlowViewModel<T, K>.a aVar3;
        NextLiveData<Boolean> nextLiveData2;
        RecommendCompilationFlowV2 recommendCompilationFlowV25;
        BaseDataFlowViewModel<T, K>.a aVar4;
        MutableLiveData<Boolean> mutableLiveData2;
        RecommendCompilationFlowV2 recommendCompilationFlowV26;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.V.bind(RecommendFragmentV2RootModule.class, null);
        DmtStatusView dmtStatusView = this.c;
        DmtStatusView.Builder builder = new DmtStatusView.Builder(getContext());
        builder.useDefaultLoadingView();
        builder.setEmptyViewStatus(hW());
        builder.setErrorViewStatus(hW());
        builder.setColorMode(1);
        dmtStatusView.setBuilder(builder);
        DmtStatusView dmtStatusView2 = this.c;
        Boolean bool = Boolean.TRUE;
        dmtStatusView2.setForceDarkTheme(bool);
        C554090LhU c554090LhUJW2 = jW();
        if (c554090LhUJW2 != null && (recommendCompilationFlowV26 = c554090LhUJW2.a) != null) {
            listNl1 = recommendCompilationFlowV26.nl1();
        } else {
            listNl1 = null;
        }
        if (listNl1 == null || listNl1.isEmpty()) {
            C554090LhU c554090LhUJW3 = jW();
            if (c554090LhUJW3 != null && (recommendCompilationFlowV25 = c554090LhUJW3.a) != null && (aVar4 = recommendCompilationFlowV25.f10126t) != null && (mutableLiveData2 = BaseDataFlowViewModel.this.c) != null) {
                mutableLiveData2.observe(this, new C03F9(new ALambdaS897S0100000_13(this, 572)));
            }
            C554090LhU c554090LhUJW4 = jW();
            if (c554090LhUJW4 != null && (recommendCompilationFlowV24 = c554090LhUJW4.a) != null && (aVar3 = recommendCompilationFlowV24.f10126t) != null && (nextLiveData2 = BaseDataFlowViewModel.this.i) != null) {
                nextLiveData2.observe(this, new C03F9(new ALambdaS897S0100000_13(this, 573)));
            }
            C554090LhU c554090LhUJW5 = jW();
            if (c554090LhUJW5 != null && (recommendCompilationFlowV23 = c554090LhUJW5.a) != null && (aVar2 = recommendCompilationFlowV23.f10126t) != null && (nextLiveData = BaseDataFlowViewModel.this.j) != null) {
                nextLiveData.observe(this, new C03F9(new ALambdaS897S0100000_13(this, 574)));
            }
            C554090LhU c554090LhUJW6 = jW();
            if ((c554090LhUJW6 == null || (recommendCompilationFlowV22 = c554090LhUJW6.a) == null || (aVar = recommendCompilationFlowV22.f10126t) == null || (mutableLiveData = BaseDataFlowViewModel.this.c) == null || !Intrinsics.areEqual(mutableLiveData.getValue(), bool)) && (c554090LhUJW = jW()) != null && (recommendCompilationFlowV2 = c554090LhUJW.a) != null) {
                recommendCompilationFlowV2.qU(null);
            }
        }
    }

    @Override // X.C1351240l9r, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0a19, viewGroup, false);
        QUIManager qUIManager = this.V;
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        RecommendFragmentV2RootModule recommendFragmentV2RootModule = new RecommendFragmentV2RootModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        Context context = inflater.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        qUIManager.init(recommendFragmentV2RootModule, context, this);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            C2002107m4.Yk1(activity, this, new InterfaceC2137908Ja() { // from class: X.0Lgp
                @Override // X.InterfaceC2137908Ja
                public final void Uj(Aweme aweme) {
                    C846803Cl c846803Cl = (C846803Cl) this.a.U.getValue();
                    if (c846803Cl != null) {
                        c846803Cl.a = aweme;
                    }
                }
            });
        }
        return this.V.rootView();
    }
}
