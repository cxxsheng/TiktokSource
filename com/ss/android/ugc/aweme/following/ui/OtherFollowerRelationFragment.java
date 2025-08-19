package com.ss.android.ugc.aweme.following.ui;

import X.AbstractC19463110yY;
import X.AnonymousClass1110;
import X.C0FFS;
import X.C0G0D;
import X.C0XLY;
import X.C19334810dr;
import X.C19353610gt;
import X.C19461310yG;
import X.C194747111a;
import X.C194763111q;
import X.InterfaceC1512505pI;
import X.InterfaceC20123613hn;
import android.os.Bundle;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout;
import com.ss.android.ugc.aweme.following.ui.viewmodel.OtherFollowerRelationViewModel;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS451S0000000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes33.dex */
public final class OtherFollowerRelationFragment extends FollowerRelationFragment {
    public final Lazy v;
    public final Lazy w;
    public final Lazy x;
    public final int y;
    public final int z;

    @Override // X.AbstractC19459410xx
    public final String getEnterFrom() {
        return "other_fans";
    }

    @Override // X.AbstractC19459410xx
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d2ab8;
    }

    @Override // com.ss.android.ugc.aweme.following.ui.FollowerRelationFragment, X.AbstractC19459410xx, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/following/ui/OtherFollowerRelationFragment";
    }

    @Override // com.ss.android.ugc.aweme.following.ui.FollowerRelationFragment, X.AbstractC19459410xx, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "OtherFollowerRelationFragment";
    }

    @Override // X.AbstractC19459410xx
    public final int vV() {
        return this.z;
    }

    @Override // X.AbstractC19459410xx
    public final int wV() {
        return this.y;
    }

    @Override // com.ss.android.ugc.aweme.following.ui.FollowerRelationFragment
    public final AbstractC19463110yY RV() {
        return (AbstractC19463110yY) this.x.getValue();
    }

    @Override // com.ss.android.ugc.aweme.following.ui.FollowerRelationFragment
    /* renamed from: pW, reason: merged with bridge method [inline-methods] */
    public final OtherFollowerRelationViewModel SV() {
        return (OtherFollowerRelationViewModel) this.w.getValue();
    }

    @Override // com.ss.android.ugc.aweme.following.ui.FollowerRelationFragment
    public final void initAdapter() {
        UV().setAdapter(((C0FFS) this.v.getValue()).adapter());
        RV().o = new InterfaceC1512505pI() { // from class: X.110y
            @Override // X.InterfaceC1512505pI
            public final void loadMore() {
                if (this.a.SV().fl1().LJFF > 0 && this.a.RV().getBasicItemCount() > 0) {
                    this.a.onLoadMore();
                }
            }
        };
    }

    public OtherFollowerRelationFragment() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.v = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 304));
        this.w = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 303));
        this.x = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 302));
        this.y = R.string.__res_0x7f113272;
        this.z = R.string.__res_0x7f113273;
    }

    @Override // com.ss.android.ugc.aweme.following.ui.FollowerRelationFragment, X.AbstractC19459410xx
    public final void FV(int i) {
        super.FV(i);
        ((C0FFS) this.v.getValue()).LIZJ(false);
    }

    @Override // com.ss.android.ugc.aweme.following.ui.FollowerRelationFragment
    public final void cW(C0XLY it) throws Throwable {
        Intrinsics.checkNotNullParameter(it, "it");
        if (SV().d) {
            mW(it);
        } else {
            jW(it);
        }
    }

    @Override // com.ss.android.ugc.aweme.following.ui.FollowerRelationFragment
    public final void initView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.initView(view);
        SwipeRefreshLayout swipeRefreshLayout = (SwipeRefreshLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ywe);
        if (swipeRefreshLayout != null) {
            swipeRefreshLayout.setEnabled(false);
        }
    }

    @Override // X.AnonymousClass1111
    public final void Pj(boolean z) {
        if (z) {
            RV().resetLoadMoreState();
        } else if (XV()) {
            showEmpty();
        } else {
            nW();
            ((C0FFS) this.v.getValue()).LJIIJJI();
        }
    }

    @Override // com.ss.android.ugc.aweme.following.ui.FollowerRelationFragment
    public final void WV(Bundle bundle) {
        super.WV(bundle);
        SV().ml1(this, new ALambdaS869S0100000_38(this, 301));
        C19461310yG.LIZ(SV().n, this, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.following.ui.OtherFollowerRelationFragment$initViewModel$2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((AnonymousClass1110) obj).LJII();
            }
        }, true, AFLambdaS451S0000000_38.get$arr$(5), new ALambdaS922S0100000_38(this, 407));
    }

    @Override // com.ss.android.ugc.aweme.following.ui.FollowerRelationFragment
    public final void kW(C194747111a state) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(state, "state");
        UV().setVisibility(0);
        List<Object> listEl1 = SV().el1();
        RV().setData(listEl1);
        if (!CollectionUtils.isEmpty(listEl1)) {
            InterfaceC20123613hn interfaceC20123613hnLIZJ = C19353610gt.LIZJ("other_fans");
            Intrinsics.checkNotNull(listEl1);
            interfaceC20123613hnLIZJ.LJII(listEl1.size());
        }
        if (SV().d) {
            C0FFS c0ffs = (C0FFS) this.v.getValue();
            Boolean boolValueOf = null;
            if (listEl1 != null) {
                numValueOf = Integer.valueOf(listEl1.size());
            } else {
                numValueOf = null;
            }
            int iLJI = C0G0D.LJI(numValueOf);
            C194763111q value = SV().n.getValue();
            if (value != null) {
                boolValueOf = Boolean.valueOf(value.LIZ);
            }
            c0ffs.LJFF(new C19334810dr(true, iLJI, C0G0D.LIZLLL(boolValueOf), iLJI));
        } else {
            eW(state);
        }
        PV(listEl1);
        Pj(state.LIZ.LIZ());
    }
}
