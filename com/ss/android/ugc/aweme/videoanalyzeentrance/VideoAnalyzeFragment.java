package com.ss.android.ugc.aweme.videoanalyzeentrance;

import X.AbstractC1330410kcG;
import X.C1318760kJT;
import X.C1669240tQl;
import X.C2002107m4;
import X.InterfaceC2137908Ja;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.WidgetManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class VideoAnalyzeFragment extends AbsFragment {
    public static final /* synthetic */ int f = 0;
    public C1318760kJT c;
    public WidgetManager d;
    public final Lazy e = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS859S0100000_28(this, 1016));

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/videoanalyzeentrance/VideoAnalyzeFragment";
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "VideoAnalyzeFragment";
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C2002107m4.Yk1(getActivity(), this, new InterfaceC2137908Ja() { // from class: X.0k8e
            @Override // X.InterfaceC2137908Ja
            public final void Uj(Aweme aweme) {
                C1318760kJT c1318760kJT;
                if (aweme != null && (c1318760kJT = this.a.c) != null) {
                    c1318760kJT.bl1(aweme, "aweme_changed");
                }
            }
        });
        this.c = C1318760kJT.Yk1(C1669240tQl.LIZ(this, this), this);
        WidgetManager widgetManagerOf = WidgetManager.of(this, view);
        this.d = widgetManagerOf;
        if (widgetManagerOf != null) {
            widgetManagerOf.setDataCenter(this.c);
        }
        AbstractC1330410kcG abstractC1330410kcG = new AbstractC1330410kcG() { // from class: X.0LaR
            public final InterfaceC2238708j8<C21629419e5> i = null;

            @Override // X.AbstractC1330370kcC
            public final int LJIILLIIL() {
                return R.layout.__res_0x7f0d0b1d;
            }

            @Override // X.AbstractC1330410kcG
            public final AbstractC550510Lbi LJIJJLI(View view2) {
                Intrinsics.checkNotNullParameter(view2, "view");
                InterfaceC550250LbI.u0.getClass();
                return new ViewOnClickListenerC549640LaJ(view2, new C547920LUd());
            }
        };
        WidgetManager widgetManager = this.d;
        if (widgetManager != null) {
            widgetManager.load(R.id.f0z, abstractC1330410kcG);
        }
        C1318760kJT c1318760kJT = this.c;
        if (c1318760kJT != null) {
            c1318760kJT.bl1(this.e.getValue(), "params");
            c1318760kJT.bl1(0, "init_index");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0b29, viewGroup, false);
    }
}
