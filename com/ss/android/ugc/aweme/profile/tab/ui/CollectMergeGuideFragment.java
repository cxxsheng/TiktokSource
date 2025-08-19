package com.ss.android.ugc.aweme.profile.tab.ui;

import X.C0XZV;
import X.C10MZ;
import Y.ACListenerS75S0100000_38;
import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.vacant.DuxVacantView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.model.CollectTabViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes33.dex */
public final class CollectMergeGuideFragment extends C10MZ {
    public final Lazy s = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 597));

    /* renamed from: t, reason: collision with root package name */
    public String f11852t = "我的收藏";

    @Override // X.C10MZ, X.AbstractC2262411Da8, X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/profile/tab/ui/CollectMergeGuideFragment";
    }

    @Override // X.C10MZ, X.AbstractC2262411Da8, X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "CollectMergeGuideFragment";
    }

    @Override // X.C10MZ, X.AbstractC2262411Da8, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Context context = getContext();
        if (context == null) {
            return;
        }
        int i = C0XZV.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("你可以在上方「");
        sb.append(this.f11852t);
        sb.append("」中找到过去收藏的内容");
        DuxVacantView duxVacantViewLJ = C0XZV.LJ(context, "收藏迁移提醒", StringBuilderCache.release(sb), "去看看", new ACListenerS75S0100000_38(this, 28));
        ViewGroup viewGroup = this.f4742m;
        if (viewGroup != null) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
            layoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 56, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            float f = 75;
            layoutParams.setMarginStart(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            layoutParams.setMarginEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            viewGroup.addView(duxVacantViewLJ, layoutParams);
        }
        CollectTabViewModel collectTabViewModel = (CollectTabViewModel) this.s.getValue();
        if (collectTabViewModel != null) {
            collectTabViewModel.Yk1(new ALambdaS511S0200000_38(this, duxVacantViewLJ, 118));
        }
    }
}
