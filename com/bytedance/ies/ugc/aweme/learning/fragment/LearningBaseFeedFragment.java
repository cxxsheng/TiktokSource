package com.bytedance.ies.ugc.aweme.learning.fragment;

import X.C1AHP;
import X.C1AHQ;
import X.InterfaceC20184313ra;
import X.InterfaceC2180701AGb;
import X.InterfaceC882380Ycj;
import Y.AObjectS182S0100000_46;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.learning.base.BaseFeedQuickFragment;
import com.bytedance.ies.ugc.aweme.learning.view.CustomFrameLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public abstract class LearningBaseFeedFragment extends BaseFeedQuickFragment implements InterfaceC882380Ycj {
    public RecyclerView o;
    public InterfaceC2180701AGb q;
    public final Lazy p = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS877S0100000_46(this, 79));
    public final String r = "key_container_learning";

    public abstract C1AHQ BV();

    public abstract C1AHP CV();

    public abstract AObjectS182S0100000_46 EV();

    @Override // X.InterfaceC882380Ycj
    public final void dh(Aweme curAweme) {
        Intrinsics.checkNotNullParameter(curAweme, "curAweme");
    }

    @Override // com.bytedance.ies.ugc.aweme.learning.base.BaseFeedQuickFragment, X.C10FU, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/ies/ugc/aweme/learning/fragment/LearningBaseFeedFragment";
    }

    @Override // com.bytedance.ies.ugc.aweme.learning.base.BaseFeedQuickFragment, X.C10FU, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "LearningBaseFeedFragment";
    }

    @Override // X.InterfaceC882380Ycj
    public final String getIdentifier() {
        return this.r;
    }

    @Override // X.InterfaceC882380Ycj
    public final InterfaceC20184313ra de() {
        return (InterfaceC20184313ra) this.p.getValue();
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.ies.uikit.base.IComponent
    public final boolean isActive() {
        if (this.mStatusActive && Intrinsics.areEqual(CV().h.getValue(), Boolean.TRUE)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC882380Ycj
    public final void Jy(Aweme aweme) {
        if (aweme == null) {
            return;
        }
        BV().b.postValue(aweme);
    }

    @Override // X.C1B2O, androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    @Deprecated(message = "Deprecated in Java")
    public final void setUserVisibleHint(boolean z) {
        Fragment fragment;
        View view;
        CustomFrameLayout customFrameLayout;
        RecyclerView recyclerView;
        super.setUserVisibleHint(z);
        if (z && (fragment = ((QUIManager) this.f7723m.getValue()).getFragment()) != null && (view = fragment.getView()) != null && (customFrameLayout = (CustomFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ol5)) != null && (recyclerView = this.o) != null) {
            customFrameLayout.setLearningRecyclerView(recyclerView);
        }
    }
}
