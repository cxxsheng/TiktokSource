package com.ss.android.ugc.aweme.teen.albumfeed.ui.view;

import X.AbstractC1309630k4k;
import X.C09BC;
import X.C1309640k4l;
import X.C1318760kJT;
import Y.ACListenerS42S0100000_4;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class TeenAlbumLandscapeBtnWidgetView extends AbstractC1309630k4k implements Observer<C09BC> {
    public final Lazy j;
    public View k;

    @Override // X.AbstractC1309630k4k
    public final void LJIIIZ(C1318760kJT c1318760kJT) {
    }

    @Override // X.AbstractC1309630k4k
    public final void LJIIJ() {
        C1318760kJT c1318760kJT = this.a;
        if (c1318760kJT != null) {
            c1318760kJT.dl1(this);
        }
    }

    @Override // androidx.lifecycle.Observer
    public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
    }

    @Override // X.AbstractC1309630k4k
    public final void LJIIIIZZ(View view) {
        if (view instanceof FrameLayout) {
            this.k = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z2s);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TeenAlbumLandscapeBtnWidgetView(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.j = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS835S0100000_4(this, 661));
    }

    @Override // X.AbstractC1309630k4k
    public final void LJII(C1309640k4l c1309640k4l) {
        Video video;
        super.LJII(c1309640k4l);
        Aweme aweme = this.d;
        if (aweme != null && (video = aweme.getVideo()) != null) {
            if (video.getWidth() > video.getHeight()) {
                View view = this.k;
                if (view != null) {
                    view.setVisibility(0);
                }
                View view2 = this.k;
                if (view2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS42S0100000_4(this, 537));
                    return;
                }
                return;
            }
            View view3 = this.k;
            if (view3 == null) {
                return;
            }
            view3.setVisibility(8);
        }
    }
}
