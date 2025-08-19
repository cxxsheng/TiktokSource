package com.ss.android.ugc.aweme.detail.ultra.ui;

import X.C1012910cMA;
import X.C20123413hl;
import X.C546350LOc;
import X.C549580LaD;
import X.InterfaceC1067450dm8;
import X.InterfaceC1079350e5K;
import X.InterfaceC1403770mWa;
import X.InterfaceC1688750twE;
import X.InterfaceC1700900uFp;
import X.InterfaceC1853410yDo;
import X.InterfaceC2396681IlD;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.android.btm.api.BtmSDKWrapper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.CommonPageFragment;
import com.ss.android.ugc.aweme.detail.ultra.component.arch.context.UltraDetailFeedContextImpl;
import com.ss.android.ugc.aweme.detail.ultra.component.arch.context.ViewContextComponent;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.NitaOptInflate;
import com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.widget.LoadMoreFrameLayout;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class UltraDetailFeedFragment extends CommonPageFragment implements InterfaceC1853410yDo, InterfaceC2396681IlD, InterfaceC1079350e5K, InterfaceC1688750twE {
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 227));

    @Override // com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/detail/ultra/ui/UltraDetailFeedFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "UltraDetailFeedFragment";
    }

    @Override // X.InterfaceC1853410yDo
    public final String getTetrisPageName() {
        return "page_feed";
    }

    @Override // X.InterfaceC2396681IlD
    public final View TL() {
        return uV().R90().getPlayButton();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        uV().onDestroyView();
    }

    @Override // X.InterfaceC1688750twE
    public final IBaseListFragmentPanel r2() {
        return uV().R90();
    }

    public final UltraDetailFeedContextImpl uV() {
        return (UltraDetailFeedContextImpl) this.c.getValue();
    }

    public UltraDetailFeedFragment() {
        BtmSDKWrapper.INSTANCE.registerPageClass(UltraDetailFeedFragment.class, "a1128.b7947", true);
    }

    @Override // X.InterfaceC1688750twE
    public final DmtStatusView getStatusView() {
        return ((ViewContextComponent) uV().k.getValue()).LJJII();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.ss.android.ugc.common.component.ComponentProvidor
    public final SparseArray<InterfaceC1403770mWa> registerComponents() {
        SparseArray<InterfaceC1403770mWa> sparseArrayRegisterComponents = super.registerComponents();
        Intrinsics.checkNotNullExpressionValue(sparseArrayRegisterComponents, "registerComponents(...)");
        sparseArrayRegisterComponents.append(C1012910cMA.LIZJ, uV().R90());
        return sparseArrayRegisterComponents;
    }

    @Override // X.InterfaceC1853410yDo
    public final Fragment getFragmentByName(String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        uV().LIZ(context);
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        BtmSDKWrapper.INSTANCE.registerBtmPageOnCreate(this, "a1128.b7947", uV().LJJIL().getSourceBtmToken());
    }

    @Override // X.InterfaceC1688750twE
    public final void xq(InterfaceC1700900uFp listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LoadMoreFrameLayout loadMoreFrameLayoutLJJ = ((ViewContextComponent) uV().k.getValue()).LJJ();
        if (loadMoreFrameLayoutLJJ != null) {
            loadMoreFrameLayoutLJJ.LIZ(listener);
        }
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        try {
            uV().setUserVisibleHint(z);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.de.ul.ui.UltraDetailFeedFragment", "seusvishin", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // X.InterfaceC1079350e5K
    public final InterfaceC1067450dm8 hQ0(String str, String str2) {
        IFeedViewHolder viewHolderByAwemeId;
        if (TextUtils.equals(C549580LaD.LIZ(uV()), str) && (viewHolderByAwemeId = uV().R90().getViewHolderByAwemeId(str2)) != null) {
            return viewHolderByAwemeId.getTrackNode();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C20123413hl.LJIIIZ(System.currentTimeMillis(), C549580LaD.LIZ(uV()), "detail_page_create_end");
        uV().onViewCreated(view, bundle);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        C546350LOc c546350LOcLIZIZ = NitaOptInflate.LIZIZ(R.layout.__res_0x7f0d0b53, getActivity());
        C20123413hl.LIZIZ(Boolean.valueOf(c546350LOcLIZIZ.LIZIZ), C549580LaD.LIZ(uV()), "detail_page_xml_cache");
        return c546350LOcLIZIZ.LIZ;
    }
}
