package com.bytedance.android.shopping.store.shopfeed.presenter;

import X.C0NMO;
import X.C613810Nvc;
import Y.AObserverS244S0100000_14;
import Y.ATListenerS621S0100000_14;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECShopMomentFlowGuidePresenter extends QPresenter {
    public final Fragment a;
    public final Lazy b;
    public final TransmitHandler c;
    public FrameLayout d;
    public LottieAnimationView e;
    public TextView f;
    public final Lazy g;
    public final Lazy h;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        FrameLayout frameLayout = (FrameLayout) C0NMO.LIZ(getQuery().find(R.id.x8j));
        this.d = frameLayout;
        if (frameLayout != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(frameLayout, (ATListenerS621S0100000_14) this.h.getValue());
        }
        ((C613810Nvc) this.b.getValue()).e.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObserverS244S0100000_14(this, 2));
    }

    public ECShopMomentFlowGuidePresenter(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 525));
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ECShopMomentFlowGuidePresenter_<init>_mainHandler");
        this.c = transmitHandler;
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 524));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 523));
    }
}
