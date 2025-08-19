package com.ss.android.ugc.aweme.discover.mixfeed.components.video.presenter;

import X.AbstractC870630Xys;
import X.C866660XsT;
import X.InterfaceC864550Xp4;
import Y.ACListenerS58S0100000_21;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.ui.LongPressLayout;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class VideoPressPresenter<S> extends AbstractC870630Xys<S, C866660XsT> {
    public final Lazy d;
    public final Lazy e;

    @Override // X.AbstractC870630Xys, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        LongPressLayout longPressLayout = (LongPressLayout) this.e.getValue();
        if (longPressLayout != null) {
            longPressLayout.setDisabilityOnClickListener(null);
        }
    }

    @Override // X.AbstractC870630Xys
    public final void T(C866660XsT moduleModel) {
        Intrinsics.checkNotNullParameter(moduleModel, "moduleModel");
        View view = (View) this.e.getValue();
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS58S0100000_21(this, 31));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoPressPresenter(InterfaceC864550Xp4<S, C866660XsT> modelProvider) {
        super(modelProvider);
        Intrinsics.checkNotNullParameter(modelProvider, "modelProvider");
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 362));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 361));
    }
}
