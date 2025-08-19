package com.ss.android.ugc.aweme.rewarded_ad.feed;

import X.C19AD;
import X.C19AK;
import X.C21398218ht;
import X.C412490Fzg;
import X.C969403jt;
import X.C996003oB;
import X.InterfaceC1903800zX5;
import Y.AObjectS95S0200000_44;
import android.animation.ValueAnimator;
import androidx.lifecycle.MutableLiveData;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.reward.InspireInfo;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class FeedAdRewardNativePendantCenterPresenter extends QPresenter {
    public InspireInfo h;
    public AObjectS95S0200000_44 i;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 377));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 379));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 380));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 376));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 378));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 530));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 374));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 375));

    public final C996003oB T() {
        return (C996003oB) this.j.getValue();
    }

    public final LottieAnimationView U() {
        return (LottieAnimationView) this.c.getValue();
    }

    public static void V(final FeedAdRewardNativePendantCenterPresenter feedAdRewardNativePendantCenterPresenter) {
        if (C19AK.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            String anywhereChannelPath = GeckoUtils.getAnywhereChannelPath("aweme_lite_commerce_widget_resource");
            Intrinsics.checkNotNullExpressionValue(anywhereChannelPath, "getAnywhereChannelPath(...)");
            sb.append(anywhereChannelPath);
            sb.append("/commerce_coin_transfer_android");
            final String strRelease = StringBuilderCache.release(sb);
            if (feedAdRewardNativePendantCenterPresenter.U().getComposition() != null && Intrinsics.areEqual(feedAdRewardNativePendantCenterPresenter.U().getTag(), strRelease)) {
                feedAdRewardNativePendantCenterPresenter.U().setVisibility(0);
                feedAdRewardNativePendantCenterPresenter.U().playAnimation();
            } else {
                final ValueAnimator.AnimatorUpdateListener animatorUpdateListener = null;
                C21398218ht.LIZIZ(feedAdRewardNativePendantCenterPresenter.U(), strRelease, new InterfaceC1903800zX5() { // from class: X.19Al
                    @Override // X.InterfaceC1903800zX5
                    public final void LIZ(String str) {
                        this.LIZ.U().setVisibility(8);
                    }

                    @Override // X.InterfaceC1903800zX5
                    public final void LIZIZ(LottieComposition lottieComposition) {
                        if (lottieComposition == null) {
                            return;
                        }
                        this.LIZ.U().setTag(strRelease);
                        this.LIZ.U().setVisibility(0);
                        if (animatorUpdateListener != null) {
                            this.LIZ.U().removeAllUpdateListeners();
                            this.LIZ.U().addAnimatorUpdateListener(animatorUpdateListener);
                        }
                        this.LIZ.U().playAnimation();
                    }
                });
            }
            C19AD.LIZIZ(feedAdRewardNativePendantCenterPresenter.U().getContext());
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        MutableLiveData<FeedAdRewardNativePendantV2State> mutableLiveData;
        MutableLiveData<C412490Fzg> mutableLiveData2;
        MutableLiveData<FeedAdRewardPendantShowStyle> mutableLiveData3;
        MutableLiveData<InspireInfo> mutableLiveData4;
        C996003oB c996003oBT = T();
        if (c996003oBT != null && (mutableLiveData4 = c996003oBT.a) != null) {
            mutableLiveData4.observe(getQContext().lifecycleOwner(), new C969403jt(new ALambdaS928S0100000_44(this, 182)));
        }
        C996003oB c996003oBT2 = T();
        if (c996003oBT2 != null && (mutableLiveData3 = c996003oBT2.b) != null) {
            mutableLiveData3.observe(getQContext().lifecycleOwner(), new C969403jt(new ALambdaS928S0100000_44(this, 183)));
        }
        C996003oB c996003oBT3 = T();
        if (c996003oBT3 != null && (mutableLiveData2 = c996003oBT3.d) != null) {
            mutableLiveData2.observe(getQContext().lifecycleOwner(), new C969403jt(new ALambdaS928S0100000_44(this, 184)));
        }
        C996003oB c996003oBT4 = T();
        if (c996003oBT4 != null && (mutableLiveData = c996003oBT4.e) != null) {
            mutableLiveData.observe(getQContext().lifecycleOwner(), new C969403jt(new ALambdaS928S0100000_44(this, 185)));
        }
    }
}
