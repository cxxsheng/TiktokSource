package com.ss.android.ugc.aweme.detail.c2recommend;

import X.C0LMC;
import X.C0M1X;
import X.C1351240l9r;
import X.C1671410tUG;
import X.C554140LhZ;
import X.C554280Lhn;
import X.InterfaceC1351250l9s;
import Y.AObjectS70S0200000_13;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.ug.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.IC2FeedMobService;
import com.ss.android.ugc.aweme.c2feed.helper.C2GlobalVariable;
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
public final class C2RecommendRelateVideoPlayDetailPageFragment extends C1351240l9r {
    public ViewGroup T;
    public C0M1X U;
    public final Lazy V = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 156));
    public final Lazy W = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(203));

    /* renamed from: X, reason: collision with root package name */
    public Integer f9306X;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f9307Y;

    @Override // X.C1351240l9r, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/detail/c2recommend/C2RecommendRelateVideoPlayDetailPageFragment";
    }

    @Override // X.C1351240l9r, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "C2RecommendRelateVideoPlayDetailPageFragment";
    }

    @Override // X.C1351240l9r
    public final C0LMC xV() {
        FeedParam param = this.q;
        Intrinsics.checkNotNullExpressionValue(param, "param");
        return new C2RecommendRelatedVideoDetailFragmentPanel(param);
    }

    @Override // X.C1351240l9r, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        Boolean boolValueOf;
        super.onDestroyView();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDestroyView ");
        FragmentActivity activity = getActivity();
        if (activity != null) {
            boolValueOf = Boolean.valueOf(activity.isFinishing());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        Log.d("zhang-debug", StringBuilderCache.release(sb));
    }

    @Override // X.C1351240l9r, X.InterfaceC928370a9o
    public final void onLoadMore() {
        List<Aweme> listNl1;
        C0M1X c0m1x = this.U;
        if (c0m1x != null && (listNl1 = c0m1x.nl1()) != null && ((ArrayList) listNl1).size() == 1) {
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
        C2VariableStore.LJIJJ(null, "homepage_square", "");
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
        if (!this.f9307Y) {
            Log.d("PageFragmentLayerMask", "清理内流flow本身数据");
            C0M1X c0m1x = this.U;
            if (c0m1x != null) {
                c0m1x.reset();
                c0m1x.D = 0;
            }
        }
        C2AcViewModel c2AcViewModel = (C2AcViewModel) this.V.getValue();
        if (c2AcViewModel != null && (mutableStateFlow = c2AcViewModel.b) != null && (value = mutableStateFlow.getValue()) != null) {
            TypeIntrinsics.asMutableMap(value).remove(this.f9306X);
        }
    }

    @Override // X.C1351240l9r, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCreate ");
        sb.append(this);
        Log.d("zhang-debug", StringBuilderCache.release(sb));
        EventBusWrapper.safeRegisterOnCreate(this, this);
        Lazy lazy = C2GlobalVariable.LIZ;
        this.f9306X = Integer.valueOf(C2GlobalVariable.LIZIZ);
    }

    @Override // X.C1351240l9r, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        this.f9307Y = true;
        Lazy lazy = C2GlobalVariable.LIZ;
        C2GlobalVariable.LJ = this.U;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSaveInstanceState ");
        sb.append(this.f9307Y);
        Log.d("zhang-debug", StringBuilderCache.release(sb));
    }

    @Subscribe
    public final void onAwemeDeleteEvent(DeleteAwemeEvent event) {
        Aweme aweme;
        String aid;
        String strLJFF;
        Intrinsics.checkNotNullParameter(event, "event");
        Log.d("zhang-debug", "dislike");
        if (Intrinsics.areEqual(this.q.getEventType(), event.LIZIZ) && (aweme = event.LIZ) != null && (aid = aweme.getAid()) != null) {
            C2VariableStore.INSTANCE.getClass();
            FixSizeExpirationLinkedList fixSizeExpirationLinkedListLJIILJJIL = C2VariableStore.LJIILJJIL("homepage_square");
            Aweme aweme2 = event.LIZ;
            if (aweme2 != null) {
                strLJFF = C1671410tUG.LJFF(aweme2);
            } else {
                strLJFF = null;
            }
            fixSizeExpirationLinkedListLJIILJJIL.add((FixSizeExpirationLinkedList) new C554140LhZ(aid, strLJFF));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0051  */
    @Override // X.C1351240l9r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.InterfaceC1351250l9s zV(X.AbstractC1023460cdB<?, ?> r6) {
        /*
            r5 = this;
            kotlin.Lazy r0 = r5.V
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.c2feed.viewmodel.C2AcViewModel r0 = (com.ss.android.ugc.aweme.c2feed.viewmodel.C2AcViewModel) r0
            r4 = 0
            if (r0 == 0) goto L87
            kotlinx.coroutines.flow.MutableStateFlow<java.util.Map<java.lang.Integer, X.0M1X>> r0 = r0.b
            if (r0 == 0) goto L87
            java.lang.Object r1 = r0.getValue()
            java.util.Map r1 = (java.util.Map) r1
            if (r1 == 0) goto L87
            java.lang.Integer r0 = r5.f9306X
            java.lang.Object r0 = r1.get(r0)
            X.0M1X r0 = (X.C0M1X) r0
        L1f:
            r5.U = r0
            if (r0 != 0) goto L44
            X.0M1X r0 = com.ss.android.ugc.aweme.c2feed.helper.C2GlobalVariable.LJ
            if (r0 == 0) goto L51
            java.util.List r0 = r0.nl1()
            if (r0 == 0) goto L4f
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r0 = r0.size()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L37:
            int r1 = X.C0G0D.LJI(r0)
            r0 = 1
            if (r1 < r0) goto L51
            X.0M1X r0 = com.ss.android.ugc.aweme.c2feed.helper.C2GlobalVariable.LJ
            r5.U = r0
            com.ss.android.ugc.aweme.c2feed.helper.C2GlobalVariable.LJ = r4
        L44:
            X.0Lhn r1 = new X.0Lhn
            X.0M1X r0 = r5.U
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r1.<init>(r0)
            return r1
        L4f:
            r0 = r4
            goto L37
        L51:
            X.1B9D r3 = new X.1B9D
            r3.<init>()
            kotlin.Lazy r0 = r5.V
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.c2feed.viewmodel.C2AcViewModel r0 = (com.ss.android.ugc.aweme.c2feed.viewmodel.C2AcViewModel) r0
            if (r0 == 0) goto L6c
            kotlinx.coroutines.flow.MutableStateFlow<com.ss.android.ugc.aweme.feed.model.Aweme> r0 = r0.a
            if (r0 == 0) goto L6c
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            if (r0 != 0) goto L6e
        L6c:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = com.ss.android.ugc.aweme.c2feed.helper.C2GlobalVariable.LIZLLL
        L6e:
            r3.b = r0
            com.ss.android.ugc.aweme.c2page.common.C2Scene r1 = com.ss.android.ugc.aweme.c2page.common.C2Scene.HOMEPAGE_SQUARE
            X.0M1X r2 = new X.0M1X
            r0 = 6
            r2.<init>(r3, r1, r0)
            java.lang.String r1 = r1.getValue()
            java.lang.String r0 = "error_restore_param"
            X.C553670Lgo.LIZ(r1, r0)
            r2.rl1(r4)
            r5.U = r2
            goto L44
        L87:
            r0 = r4
            goto L1f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.detail.c2recommend.C2RecommendRelateVideoPlayDetailPageFragment.zV(X.0cdB):X.0l9s");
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
