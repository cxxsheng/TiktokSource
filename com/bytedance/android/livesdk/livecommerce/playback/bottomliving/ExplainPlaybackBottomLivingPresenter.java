package com.bytedance.android.livesdk.livecommerce.playback.bottomliving;

import X.C0OF1;
import X.C2308241FGp;
import X.C620230OEg;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.ec.core.arch.viewmodel.QStateViewModel;
import com.bytedance.android.livesdk.livecommerce.playback.video.ExplainPlaybackVideoViewModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS237S0300000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes7.dex */
public final class ExplainPlaybackBottomLivingPresenter extends QFragmentPresenter {
    public FrameLayout a;
    public ExplainPlaybackVideoViewModel b;
    public final Lazy c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExplainPlaybackBottomLivingPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 138));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        this.b = (ExplainPlaybackVideoViewModel) getQContext().vmOfFragment(ExplainPlaybackVideoViewModel.class);
        this.a = (FrameLayout) getQuery().find(R.id.egt).view();
        TextView textView = (TextView) getQuery().find(R.id.gxb).view();
        LottieAnimationView lottieAnimationView = (LottieAnimationView) getQuery().find(R.id.h3n).view();
        lottieAnimationView.setVisibility(0);
        lottieAnimationView.setAnimation("ec_live_explain_lottie.json");
        lottieAnimationView.setRepeatCount(-1);
        lottieAnimationView.playAnimation();
        FrameLayout frameLayout = this.a;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
            C2308241FGp.LIZ((QStateViewModel) this.c.getValue(), C620230OEg.LIZ(getQContext()), new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.livecommerce.playback.bottomliving.ExplainPlaybackBottomLivingPresenter$onBind$1$1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C0OF1) obj).LJIIJJI;
                }
            }, new ALambdaS237S0300000_14(frameLayout, textView, this, 13));
        }
    }
}
