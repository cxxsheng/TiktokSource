package com.ss.android.ugc.aweme.social;

import X.C0XZV;
import X.C10MZ;
import Y.ACListenerS43S0100000_6;
import Y.ACListenerS61S0100000_24;
import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.vacant.DuxVacantView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.social.utils.PrivateTabViewModel;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes33.dex */
public final class PrivateMergeGuideFragment extends C10MZ {
    public final Lazy s = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 621));

    @Override // X.C10MZ, X.AbstractC2262411Da8, X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/social/PrivateMergeGuideFragment";
    }

    @Override // X.C10MZ, X.AbstractC2262411Da8, X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PrivateMergeGuideFragment";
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
        DuxVacantView duxVacantViewLJ = C0XZV.LJ(context, "私密迁移提醒", "你可以在「我-作品」中找到私密作品", "去看看", new ACListenerS61S0100000_24(this, 140));
        ViewGroup viewGroup = this.f4742m;
        if (viewGroup != null) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
            layoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 72, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            viewGroup.addView(duxVacantViewLJ, layoutParams);
        }
        duxVacantViewLJ.setVisibility(4);
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(context);
        Intrinsics.checkNotNullExpressionValue(builderCreateDefaultBuilder, "createDefaultBuilder(...)");
        String string = context.getString(R.string.__res_0x7f116ca8);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        DuxVacantView duxVacantViewLIZ = C0XZV.LIZ(context, string, BrandService.INSTANCE.getString(R.string.__res_0x7f116ca7), 0, false);
        DuxVacantView duxVacantViewLIZLLL = C0XZV.LIZLLL(context, new ACListenerS43S0100000_6(this, 586));
        builderCreateDefaultBuilder.setEmptyView(duxVacantViewLIZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxVacantViewLIZ, new FrameLayout.LayoutParams(-1, -2));
        builderCreateDefaultBuilder.setErrorView(duxVacantViewLIZLLL);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxVacantViewLIZLLL, new FrameLayout.LayoutParams(-1, -2));
        DmtStatusView dmtStatusView = this.l;
        if (dmtStatusView != null) {
            dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        }
        PrivateTabViewModel privateTabViewModel = (PrivateTabViewModel) this.s.getValue();
        if (privateTabViewModel != null) {
            privateTabViewModel.Yk1(new ALambdaS511S0200000_38(this, duxVacantViewLJ, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
        }
    }

    @Override // X.C10MZ, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(getLayoutInflater(), R.layout.__res_0x7f0d2ab2, viewGroup, false);
    }
}
