package com.ss.android.ugc.aweme.newui.mvideo.modules.relatedList;

import X.C093F;
import X.C093I;
import X.C093J;
import X.C093K;
import X.C093L;
import X.C093M;
import Y.AObjectS151S0100000_13;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import androidx.core.widget.NestedScrollView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.newui.base.relatedList.MLRelatedListFragment;
import com.ss.android.ugc.aweme.newui.mvideo.modules.relatedList.MVideoRelatedListFragment;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes45.dex */
public final class MVideoRelatedListFragment extends MLRelatedListFragment {
    public C093J r;
    public C093K s;

    /* renamed from: t, reason: collision with root package name */
    public C093M f11449t;
    public NestedScrollView v;
    public final Lazy u = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 592));
    public final AObjectS151S0100000_13 w = new AObjectS151S0100000_13(this, 100);

    @Override // com.ss.android.ugc.aweme.newui.base.relatedList.MLRelatedListFragment
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d2c60;
    }

    @Override // com.ss.android.ugc.aweme.newui.base.relatedList.MLRelatedListFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/newui/mvideo/modules/relatedList/MVideoRelatedListFragment";
    }

    @Override // com.ss.android.ugc.aweme.newui.base.relatedList.MLRelatedListFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "MVideoRelatedListFragment";
    }

    @Override // com.ss.android.ugc.aweme.newui.base.relatedList.MLRelatedListFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        vV().j.removeObserver(this.w);
        vV().getClass();
        vV().getClass();
    }

    @Override // com.ss.android.ugc.aweme.newui.base.relatedList.MLRelatedListFragment
    public final void wV(View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(view, "view");
        C093L.LIZ(this);
        zV(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 53, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
        View rootView = view.getRootView();
        if (rootView != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.b4__res_0x7f0a11da)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.092w
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    MVideoRelatedListFragment mVideoRelatedListFragment = this.a;
                    int i9 = i4 - i2;
                    if (mVideoRelatedListFragment.q != i9) {
                        mVideoRelatedListFragment.zV(Integer.valueOf(i9));
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.newui.base.relatedList.MLRelatedListFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.v = (NestedScrollView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4ge_res_0x7f0ac5ad);
        ((C093I) this.u.getValue()).a.observe(this, new C093F(new ALambdaS888S0100000_4(this, 608)));
        ((C093I) this.u.getValue()).c.observe(this, new C093F(new ALambdaS888S0100000_4(this, 609)));
    }
}
