package com.ss.android.ugc.aweme.following.ui;

import X.C0FFS;
import X.C19334810dr;
import X.C19353610gt;
import X.C19463210yZ;
import X.C194747111a;
import X.C194762111p;
import X.InterfaceC19334510do;
import X.InterfaceC20123613hn;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout;
import com.ss.android.ugc.aweme.following.ui.OtherFollowingRelationFragment;
import com.ss.android.ugc.aweme.following.ui.viewmodel.OtherFollowingRelationViewModel;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class OtherFollowingRelationFragment extends FollowingRelationFragment {

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f10233t;
    public final Lazy u;
    public final int v;
    public final int w;

    @Override // X.C111X
    public final void Og(C194747111a state) {
        Intrinsics.checkNotNullParameter(state, "state");
    }

    @Override // X.AbstractC19459410xx
    public final String getEnterFrom() {
        return "other_following";
    }

    @Override // X.AbstractC19459410xx
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d2aba;
    }

    @Override // com.ss.android.ugc.aweme.following.ui.FollowingRelationFragment, X.AbstractC19459410xx, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/following/ui/OtherFollowingRelationFragment";
    }

    @Override // com.ss.android.ugc.aweme.following.ui.FollowingRelationFragment, X.AbstractC19459410xx, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "OtherFollowingRelationFragment";
    }

    @Override // X.C111X
    public final void qa(C194747111a state) {
        Intrinsics.checkNotNullParameter(state, "state");
    }

    @Override // X.AbstractC19459410xx
    public final int vV() {
        return this.w;
    }

    @Override // X.AbstractC19459410xx
    public final int wV() {
        return this.v;
    }

    @Override // com.ss.android.ugc.aweme.following.ui.FollowingRelationFragment
    public final InterfaceC19334510do<Object> NV() {
        return new InterfaceC19334510do<Object>() { // from class: X.111A
            public final C104P LIZ;
            public final C19463210yZ LIZIZ;

            @Override // X.InterfaceC19334510do
            public final boolean LIZ() {
                return true;
            }

            @Override // X.InterfaceC19334510do
            public final void LIZLLL() {
            }

            @Override // X.InterfaceC19334510do
            public final void LJFF() {
            }

            @Override // X.InterfaceC19334510do
            public final void LJI() {
            }

            @Override // X.InterfaceC19334510do
            public final void LJII(boolean z) {
            }

            @Override // X.InterfaceC19334510do
            public final RecyclerView.Adapter<RecyclerView.ViewHolder> LJ() {
                return this.LIZIZ;
            }

            @Override // X.InterfaceC19334510do
            public final C104P LJIILJJIL() {
                return this.LIZ;
            }

            @Override // X.InterfaceC19334510do
            public final int LJIIL() {
                return C19435410u5.LIZ(this);
            }

            @Override // X.InterfaceC19334510do
            public final List<Object> LIZJ() {
                return this.LIZJ.SV().mItems;
            }

            @Override // X.InterfaceC19334510do
            public final boolean LJIIIIZZ(Object item) {
                Intrinsics.checkNotNullParameter(item, "item");
                return item instanceof AnonymousClass1106;
            }

            {
                this.LIZ = (C104P) this.LIZJ.o.getValue();
                this.LIZIZ = this.LIZJ.SV();
            }

            @Override // X.InterfaceC19334510do
            public final void LIZIZ(boolean z) {
                String strYV;
                this.LIZJ.XV().reset();
                if (z) {
                    if (!this.LIZJ.MV()) {
                        strYV = "";
                    } else {
                        strYV = this.LIZJ.YV();
                    }
                    C19463210yZ c19463210yZSV = this.LIZJ.SV();
                    OtherFollowingRelationFragment otherFollowingRelationFragment = this.LIZJ;
                    c19463210yZSV.clearData();
                    c19463210yZSV.LLLLLIL("");
                    otherFollowingRelationFragment.SV().setShowFooter(false);
                    OtherFollowingRelationViewModel otherFollowingRelationViewModelTV = this.LIZJ.TV();
                    otherFollowingRelationViewModelTV.Zk1();
                    otherFollowingRelationViewModelTV.kl1(strYV);
                    return;
                }
                this.LIZJ.TV().Zk1();
                this.LIZJ.SV().clearData();
                this.LIZJ.showEmpty();
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.following.ui.FollowingRelationFragment
    public final RecyclerView.Adapter<?> RV() {
        return VV().adapter();
    }

    @Override // com.ss.android.ugc.aweme.following.ui.FollowingRelationFragment
    public final C19463210yZ SV() {
        return (C19463210yZ) this.u.getValue();
    }

    @Override // com.ss.android.ugc.aweme.following.ui.FollowingRelationFragment
    public final void mW() {
        super.mW();
        VV().LIZJ(false);
    }

    @Override // com.ss.android.ugc.aweme.following.ui.FollowingRelationFragment
    /* renamed from: oW, reason: merged with bridge method [inline-methods] */
    public final OtherFollowingRelationViewModel TV() {
        return (OtherFollowingRelationViewModel) this.f10233t.getValue();
    }

    public OtherFollowingRelationFragment() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.f10233t = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 306));
        this.u = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 305));
        this.v = R.string.__res_0x7f113270;
        this.w = R.string.__res_0x7f113271;
    }

    @Override // com.ss.android.ugc.aweme.following.ui.FollowingRelationFragment, X.AbstractC19459410xx
    public final void FV(int i) {
        super.FV(i);
        VV().LIZJ(false);
    }

    @Override // com.ss.android.ugc.aweme.following.ui.FollowingRelationFragment
    public final void initView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.initView(view);
        SwipeRefreshLayout swipeRefreshLayout = (SwipeRefreshLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ywe);
        if (swipeRefreshLayout != null) {
            swipeRefreshLayout.setEnabled(false);
        }
        VV().LIZJ(false);
    }

    @Override // X.AnonymousClass1111
    public final void Pj(boolean z) {
        if (z) {
            SV().resetLoadMoreState();
            return;
        }
        List<Object> listCl1 = TV().cl1();
        if (listCl1 != null && !listCl1.isEmpty() && !this.q && MV()) {
            TV().ml1(YV());
            this.q = true;
        }
        if (ZV()) {
            showEmpty();
        } else {
            nW();
            VV().LJIIJJI();
        }
    }

    @Override // com.ss.android.ugc.aweme.following.ui.FollowingRelationFragment
    public final void jW(C194747111a state) {
        int size;
        Intrinsics.checkNotNullParameter(state, "state");
        List<Object> listCl1 = TV().cl1();
        boolean z = false;
        WV().setVisibility(0);
        SV().setData(listCl1);
        if (!CollectionUtils.isEmpty(listCl1)) {
            InterfaceC20123613hn interfaceC20123613hnLIZJ = C19353610gt.LIZJ("other_following");
            Intrinsics.checkNotNull(listCl1);
            interfaceC20123613hnLIZJ.LJII(listCl1.size());
        }
        if (TV().b) {
            gW(state);
            C0FFS c0ffsVV = VV();
            if (listCl1 != null) {
                size = listCl1.size();
            } else {
                size = 0;
            }
            C194762111p value = TV().f10246m.getValue();
            if (value != null) {
                z = value.LJIIL;
            }
            c0ffsVV.LJFF(new C19334810dr(true, size, z, size));
        } else {
            fW(state);
        }
        PV(listCl1);
        Pj(state.LIZ.LIZ());
        cW();
    }
}
