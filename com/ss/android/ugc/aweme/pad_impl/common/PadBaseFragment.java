package com.ss.android.ugc.aweme.pad_impl.common;

import X.C1B2O;
import android.content.Context;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.utils.FpsMonitor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes33.dex */
public abstract class PadBaseFragment extends C1B2O implements LazyFragmentPagerAdapter.Laziable {
    public final CoroutineScope l = CoroutineScopeKt.MainScope();

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f11504m = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, LivePhotoEditExperiments.DEFAULT));

    public abstract int getLayoutResId();

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/pad_impl/common/PadBaseFragment";
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "PadBaseFragment";
    }

    public abstract String getTabName();

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        CoroutineScopeKt.cancel$default(this.l, null, 1, null);
    }

    @Override // X.C1B2O
    public final void zV() {
        if (getUserVisibleHint() && this.c == -1) {
            this.c = System.currentTimeMillis();
        }
    }

    @Override // X.C1B2O, androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        ((FpsMonitor) this.f11504m.getValue()).LJIIIIZZ(PageSessionHandleDelay.DEFAULT);
    }
}
